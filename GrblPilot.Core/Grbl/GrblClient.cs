using System.Globalization;
using System.IO.Ports;

namespace GrblPilot.Grbl;

/// <summary>
/// Клиент GRBL: подключение, опрос состояния, построчная отправка с подтверждением.
/// Все движения инициируются только явными вызовами из UI — никакой автоматики
/// при запуске (кроме read-only опроса: ?, $I, $$, $G).
/// </summary>
public sealed class GrblClient : IDisposable
{
    private readonly SemaphoreSlim _sendLock = new(1, 1);
    private readonly Func<string, int, GrblTransport> _transportFactory;
    private GrblTransport? _transport;
    private CancellationTokenSource? _pollerCts;
    private TaskCompletionSource<string?>? _ack;

    public GrblClient() : this((port, baud) => new GrblTransport(port, baud)) { }

    /// <summary>Конструктор для автотестов: подменяет физический порт виртуальным.</summary>
    public GrblClient(Func<string, int, GrblTransport> transportFactory)
        => _transportFactory = transportFactory;

    public GrblStatus? Status { get; private set; }
    public GrblSettings Settings { get; } = new();
    public List<string> FirmwareInfo { get; } = new();
    public List<string> ModalState { get; } = new();
    public bool IsConnected => _transport?.IsOpen == true;
    public string? PortName => _transport?.PortName;

    public event Action<GrblStatus>? StatusChanged;
    public event Action<string>? LogLine;
    public event Action<string>? Disconnected;

    public static string[] GetPorts() => SerialPort.GetPortNames().Distinct().OrderBy(p => p).ToArray();

    public async Task ConnectAsync(string portName, int baudRate, CancellationToken ct = default)
    {
        DisconnectQuietly();

        var transport = _transportFactory(portName, baudRate);
        transport.LineReceived += OnLine;
        transport.Faulted += OnFault;
        try
        {
            transport.Open();
        }
        catch
        {
            transport.Dispose();
            throw;
        }
        _transport = transport;

        // Arduino после открытия порта перезагружается: даём ей время и ждём приветствие.
        await Task.Delay(1200, ct);
        try
        {
            transport.SoftReset();
        }
        catch { /* не критично */ }
        await Task.Delay(700, ct);

        // Только read-only опрос. Никаких движений и Home.
        await QueryAsync("$I", 3000, ct).ConfigureAwait(false);
        await QueryAsync("$$", 4000, ct).ConfigureAwait(false);
        await QueryAsync("$G", 3000, ct).ConfigureAwait(false);
        await QueryAsync("?", 3000, ct).ConfigureAwait(false);

        _pollerCts = new CancellationTokenSource();
        _ = PollStatusLoopAsync(_pollerCts.Token);
    }

    private async Task PollStatusLoopAsync(CancellationToken ct)
    {
        while (!ct.IsCancellationRequested && IsConnected)
        {
            try
            {
                var status = Status;
                var interval = status?.State is GrblState.Run or GrblState.Jog ? 150 : 400;
                _transport?.WriteByte((byte)'?');
                await Task.Delay(interval, ct).ConfigureAwait(false);
            }
            catch (OperationCanceledException)
            {
                break;
            }
            catch
            {
                break;
            }
        }
    }

    /// <summary>Отправить команду и дождаться строкового ответа (ok/error или данных).</summary>
    public async Task<List<string>> QueryAsync(string command, int timeoutMs = 3000,
        CancellationToken ct = default)
    {
        var collected = new List<string>();
        await _sendLock.WaitAsync(ct).ConfigureAwait(false);
        try
        {
            if (_transport is not { IsOpen: true }) throw new InvalidOperationException("Порт не открыт");

            _ack = new TaskCompletionSource<string?>(TaskCreationOptions.RunContinuationsAsynchronously);
            _transport.WriteLine(command);

            using var timeoutCts = CancellationTokenSource.CreateLinkedTokenSource(ct);
            timeoutCts.CancelAfter(timeoutMs);
            try
            {
                while (true)
                {
                    var result = await _ack.Task.WaitAsync(timeoutCts.Token).ConfigureAwait(false);
                    if (result is null) break; // ok
                    collected.Add(result);
                    _ack = new TaskCompletionSource<string?>(
                        TaskCreationOptions.RunContinuationsAsynchronously);
                }
            }
            catch (OperationCanceledException) when (!ct.IsCancellationRequested)
            {
                collected.Add($"(таймаут ожидания ответа на «{command}»)");
            }
            catch (TaskCanceledException)
            {
                collected.Add($"(таймаут ожидания ответа на «{command}»)");
            }
        }
        finally
        {
            _ack = null;
            _sendLock.Release();
        }
        return collected;
    }

    /// <summary>
    /// Отправить команду движения с ожиданием ok/error.
    /// Возвращает true, если станок принял команду.
    /// </summary>
    public async Task<(bool Accepted, string? Error)> SendAsync(string command,
        int timeoutMs = 4000, CancellationToken ct = default)
    {
        var lines = await QueryAsync(command, timeoutMs, ct).ConfigureAwait(false);
        var error = lines.FirstOrDefault(l => l.StartsWith("error", StringComparison.OrdinalIgnoreCase));
        var alarm = lines.FirstOrDefault(l => l.Contains("ALARM", StringComparison.OrdinalIgnoreCase));
        if (error is not null) return (false, error);
        if (alarm is not null) return (false, alarm);
        var timeout = lines.FirstOrDefault(l => l.StartsWith("(таймаут", StringComparison.Ordinal));
        if (timeout is not null) return (false, timeout);
        return (true, null);
    }

    /// <summary>Джог по одной оси. Использует $J= (GRBL 1.1) с явным G91.</summary>
    public Task<(bool Accepted, string? Error)> JogAsync(char axis, double distanceMm,
        double feedMmPerMin, CancellationToken ct = default)
    {
        var dist = distanceMm.ToString("0.###", CultureInfo.InvariantCulture);
        var feed = feedMmPerMin.ToString("0", CultureInfo.InvariantCulture);
        var command = $"$J=G91 G21 {axis}{dist} F{feed}";
        return SendAsync(command, 4000, ct);
    }

    /// <summary>Отмена джога (0x85) — работает мгновенно.</summary>
    public void CancelJog() => _transport?.WriteByte(0x85);

    public void FeedHold() => _transport?.WriteByte((byte)'!');
    public void Resume() => _transport?.WriteByte((byte)'~');
    public void SoftReset() => _transport?.SoftReset();

    public Task<(bool Accepted, string? Error)> UnlockAlarmAsync(CancellationToken ct = default)
        => SendAsync("$X", 4000, ct);

    public Task<(bool Accepted, string? Error)> HomeAsync(CancellationToken ct = default)
        => SendAsync("$H", 120000, ct);

    public Task<(bool Accepted, string? Error)> ClearModalAsync(CancellationToken ct = default)
        => SendAsync("G10 L2 P1 X0 Y0 Z0", 4000, ct);

    private void OnLine(string line)
    {
        LogLine?.Invoke(line);

        if (line.StartsWith('<'))
        {
            var status = GrblStatus.TryParse(line);
            if (status is not null)
            {
                Status = status;
                StatusChanged?.Invoke(status);
            }
            return;
        }

        if (line.StartsWith("Grbl ", StringComparison.OrdinalIgnoreCase))
        {
            FirmwareInfo.Add(line);
            return;
        }

        if (line.StartsWith("[VER:", StringComparison.OrdinalIgnoreCase) ||
            line.StartsWith("[OPT:", StringComparison.OrdinalIgnoreCase))
        {
            // $I отдаёт «[VER:1.1f.20170801:]» — в интерфейсе нужен чистый текст
            FirmwareInfo.Add(line.Trim('[', ']'));
            return;
        }

        if (line.StartsWith('$'))
        {
            Settings.Add(line);
            return;
        }

        if (line.StartsWith('['))
        {
            ModalState.Add(line);
            return;
        }

        // ok / error / alarm — закрывают ожидание
        if (line.StartsWith("ok", StringComparison.OrdinalIgnoreCase))
        {
            _ack?.TrySetResult(null);
            return;
        }

        if (line.StartsWith("error", StringComparison.OrdinalIgnoreCase) ||
            line.StartsWith("ALARM", StringComparison.OrdinalIgnoreCase))
        {
            _ack?.TrySetResult(line);
            return;
        }

        // всё остальное (данные $$/$I/…) отдаём ожидающему запросу
        _ack?.TrySetResult(line);
    }

    private void OnFault(string message)
    {
        if (_transport is null) return;
        Disconnected?.Invoke(message);
    }

    public void DisconnectQuietly()
    {
        try { _pollerCts?.Cancel(); } catch { }
        _pollerCts = null;
        try
        {
            if (_transport is not null)
            {
                _transport.LineReceived -= OnLine;
                _transport.Faulted -= OnFault;
                _transport.Dispose();
            }
        }
        catch { }
        _transport = null;
    }

    public void Dispose()
    {
        DisconnectQuietly();
        _sendLock.Dispose();
    }
}
