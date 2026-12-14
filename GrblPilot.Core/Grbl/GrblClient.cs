using System.Globalization;
using System.IO.Ports;
using System.Threading.Channels;

namespace GrblPilot.Grbl;

/// <summary>
/// Клиент GRBL: подключение, опрос состояния, построчная отправка с подтверждением.
/// Все движения инициируются только явными вызовами из UI — никакой автоматики
/// при запуске (кроме read-only опроса: $I и ?).
/// </summary>
public sealed class GrblClient : IDisposable
{
    private readonly SemaphoreSlim _sendLock = new(1, 1);
    private readonly Func<string, int, GrblTransport> _transportFactory;
    private GrblTransport? _transport;
    private CancellationTokenSource? _pollerCts;
    // Очередь ответов на текущий запрос: строки не теряются, даже если приходят пачкой.
    private Channel<string?>? _ackChannel;
    private StreamState? _stream;

    /// <summary>Буфер приёма GRBL — 128 байт; держим запас, чтобы не переполнить его.</summary>
    public const int StreamRxBudgetBytes = 120;

    /// <summary>Сколько ждать ok на строку потока (длинные движения могут занимать секунды).</summary>
    private const int StreamAckTimeoutMs = 60000;

    /// <summary>Состояние потоковой отправки: строки в полёте и первая ошибка.</summary>
    private sealed class StreamState
    {
        public readonly object Sync = new();
        public readonly Queue<int> Pending = new();
        public readonly SemaphoreSlim Signal = new(0);
        public int InFlightBytes;
        public string? Fault;
    }

    public GrblClient() : this((port, baud) => new GrblTransport(port, baud)) { }

    /// <summary>Конструктор для автотестов: подменяет физический порт виртуальным.</summary>
    public GrblClient(Func<string, int, GrblTransport> transportFactory)
        => _transportFactory = transportFactory;

    public GrblStatus? Status { get; private set; }

    /// <summary>Строка версии прошивки из $I, например «1.1f.20170801».</summary>
    public string? FirmwareVersion { get; private set; }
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

        // Плата после открытия порта может перезагрузиться: даём ей время на приветствие.
        // Soft reset (Ctrl-X) здесь не шлём: он сбрасывает состояние GRBL без нужды.
        await Task.Delay(1200, ct);

        // Только read-only опрос версии и состояния. Никаких движений и Home.
        await QueryAsync("$I", 3000, ct).ConfigureAwait(false);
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

            var channel = Channel.CreateUnbounded<string?>(new UnboundedChannelOptions { SingleReader = true });
            _ackChannel = channel;
            _transport.WriteLine(command);

            using var timeoutCts = CancellationTokenSource.CreateLinkedTokenSource(ct);
            timeoutCts.CancelAfter(timeoutMs);
            try
            {
                while (true)
                {
                    var result = await channel.Reader.ReadAsync(timeoutCts.Token).ConfigureAwait(false);
                    if (result is null) break; // ok
                    collected.Add(result);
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
            _ackChannel = null;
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

    /// <summary>
    /// Потоковая отправка программы (как «sendBuffered» в оригинале): строки уходят, пока
    /// в буфере станка есть место, а не по одной с ожиданием ok. Так движение идёт
    /// непрерывно, без остановок между точками (меньше рывков и скрипа моторов).
    /// Возвращает число принятых строк и первую ошибку (или null).
    /// </summary>
    public const string StoppedByUserMessage = "(остановлено пользователем)";

    /// <summary>
    /// Потоковая отправка. <paramref name="stopRequested"/> — мягкая остановка: новые строки
    /// не отправляются, уже отправленные доигрываются до ok (без «!» и без Ctrl-X).
    /// </summary>
    public async Task<(int Sent, string? Error)> StreamAsync(IReadOnlyList<string> lines,
        IProgress<int>? progress = null, CancellationToken ct = default, Func<bool>? stopRequested = null)
    {
        await _sendLock.WaitAsync(ct).ConfigureAwait(false);
        var state = new StreamState();
        try
        {
            if (_transport is not { IsOpen: true }) return (0, "Порт не открыт");
            _stream = state;

            var sent = 0;
            var stopped = false;
            foreach (var line in lines)
            {
                if (line.Length == 0 || line.StartsWith(';')) continue;
                if (stopRequested?.Invoke() == true) { stopped = true; break; }   // доигрываем уже отправленное
                var cost = line.Length + 1;   // + перевод строки

                // Ждём место в буфере станка.
                while (true)
                {
                    string? fault;
                    bool fits;
                    lock (state.Sync)
                    {
                        fault = state.Fault;
                        fits = state.InFlightBytes + cost <= StreamRxBudgetBytes;
                    }
                    if (fault is not null) return (sent, fault);
                    if (fits) break;

                    if (!await WaitSignalAsync(state, ct).ConfigureAwait(false))
                        return (sent, "(таймаут ожидания ok во время письма)");
                }

                lock (state.Sync)
                {
                    state.Pending.Enqueue(cost);
                    state.InFlightBytes += cost;
                }
                _transport.WriteLine(line);
                sent++;
                progress?.Report(sent);
            }

            // Ждём ok на все строки (станок доиграл программу до конца буфера).
            while (true)
            {
                string? fault;
                bool drained;
                lock (state.Sync)
                {
                    fault = state.Fault;
                    drained = state.InFlightBytes == 0;
                }
                if (fault is not null) return (sent, fault);
                if (drained) return (sent, stopped ? StoppedByUserMessage : null);

                if (!await WaitSignalAsync(state, ct).ConfigureAwait(false))
                    return (sent, "(таймаут ожидания ok в конце письма)");
            }
        }
        finally
        {
            _stream = null;
            state.Signal.Dispose();
            _sendLock.Release();
        }
    }

    private static async Task<bool> WaitSignalAsync(StreamState state, CancellationToken ct)
    {
        try
        {
            return await state.Signal.WaitAsync(StreamAckTimeoutMs, ct).ConfigureAwait(false);
        }
        catch (OperationCanceledException) when (!ct.IsCancellationRequested)
        {
            return false;
        }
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

        if (line.StartsWith("[VER:", StringComparison.OrdinalIgnoreCase))
        {
            // «[VER:1.1f.20170801:]» → «1.1f.20170801»
            var inner = line.Trim('[', ']');
            FirmwareVersion = inner.Length > 4 ? inner[4..].TrimEnd(':') : inner;
            return;
        }

        if (line.StartsWith('['))
        {
            return; // [OPT:…] — для программы не нужно
        }

        // Потоковая отправка: каждый ok освобождает место в буфере станка.
        if (_stream is { } stream
            && (line.StartsWith("ok", StringComparison.OrdinalIgnoreCase)
                || line.StartsWith("error", StringComparison.OrdinalIgnoreCase)
                || line.StartsWith("ALARM", StringComparison.OrdinalIgnoreCase)))
        {
            lock (stream.Sync)
            {
                if (line.StartsWith("ok", StringComparison.OrdinalIgnoreCase))
                {
                    if (stream.Pending.Count > 0)
                        stream.InFlightBytes -= stream.Pending.Dequeue();
                }
                else
                {
                    stream.Fault ??= line;
                }
            }
            stream.Signal.Release();
            return;
        }

        // ok / error / alarm — закрывают ожидание
        if (line.StartsWith("ok", StringComparison.OrdinalIgnoreCase))
        {
            _ackChannel?.Writer.TryWrite(null);
            return;
        }

        if (line.StartsWith("error", StringComparison.OrdinalIgnoreCase) ||
            line.StartsWith("ALARM", StringComparison.OrdinalIgnoreCase))
        {
            _ackChannel?.Writer.TryWrite(line);
            return;
        }

        // всё остальное (данные $$/$I/…) отдаём ожидающему запросу
        _ackChannel?.Writer.TryWrite(line);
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
