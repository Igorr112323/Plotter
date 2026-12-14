using System.Globalization;
using System.IO.Ports;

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

    // Приём строк от станка: очередь, а не «одно ожидание».
    // Раньше строка терялась, если приходила между await'ами (ответ «$$» — это
    // тридцать строк подряд), из-за чего $1 «не читался».
    private readonly Queue<string> _inbox = new();
    private readonly SemaphoreSlim _inboxSignal = new(0);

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

        // Arduino после открытия порта перезагружается: даём ей время и ждём приветствие.
        await Task.Delay(1200, ct);
        try
        {
            transport.SoftReset();
        }
        catch { /* не критично */ }
        await Task.Delay(700, ct);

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

    /// <summary>
    /// Отправить команду и собрать ответ до «ok»/«error»/«alarm».
    /// Строки складываются в очередь приёмника, поэтому «$$» (десятки строк подряд)
    /// не теряет середину — именно из-за такой потери раньше не находился «$1».
    /// </summary>
    public async Task<List<string>> QueryAsync(string command, int timeoutMs = 3000,
        CancellationToken ct = default)
    {
        var collected = new List<string>();
        await _sendLock.WaitAsync(ct).ConfigureAwait(false);
        try
        {
            if (_transport is not { IsOpen: true }) throw new InvalidOperationException("Порт не открыт");

            DrainInbox();
            _transport.WriteLine(command);

            using var timeoutCts = CancellationTokenSource.CreateLinkedTokenSource(ct);
            timeoutCts.CancelAfter(timeoutMs);
            try
            {
                while (true)
                {
                    await _inboxSignal.WaitAsync(timeoutCts.Token).ConfigureAwait(false);

                    string line;
                    lock (_inbox) line = _inbox.Dequeue();

                    if (line == "ok") break;

                    collected.Add(line);

                    if (line.StartsWith("error", StringComparison.OrdinalIgnoreCase) ||
                        line.StartsWith("ALARM", StringComparison.OrdinalIgnoreCase))
                        break;   // отказ: ждать «ok» бессмысленно
                }
            }
            catch (OperationCanceledException) when (!ct.IsCancellationRequested)
            {
                collected.Add($"(таймаут ожидания ответа на «{command}»)");
            }
        }
        finally
        {
            DrainInbox();
            _sendLock.Release();
        }

        return collected;
    }

    /// <summary>Выбросить всё, что осталось в приёмнике от прошлых команд.</summary>
    private void DrainInbox()
    {
        lock (_inbox) _inbox.Clear();
        while (_inboxSignal.Wait(0))
        {
            // пусто — просто сбрасываем счётчик сигналов
        }
    }

    private void Enqueue(string line)
    {
        lock (_inbox) _inbox.Enqueue(line);
        _inboxSignal.Release();
    }

    /// <summary>Прочитать «$$» — параметры прошивки. Ничего не пишет в плату.</summary>
    public async Task<GrblSettings> ReadSettingsAsync(int timeoutMs = 5000, CancellationToken ct = default)
    {
        var lines = await QueryAsync("$$", timeoutMs, ct).ConfigureAwait(false);
        return new GrblSettings(lines);
    }

    /// <summary>Проверка платы перед записью: «$$» + правила BoardGuard (только чтение).</summary>
    public async Task<BoardCheckResult> CheckBoardAsync(CancellationToken ct = default)
    {
        var settings = await ReadSettingsAsync(5000, ct).ConfigureAwait(false);
        return BoardGuard.Check(settings);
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

        // ok / error / alarm — закрывают ожидание
        if (line.StartsWith("ok", StringComparison.OrdinalIgnoreCase))
        {
            Enqueue("ok");
            return;
        }

        // error/ALARM и данные ($$/$I/$G/…) — в очередь ожидающего запроса
        Enqueue(line);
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
