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

        // Плата после открытия порта перезагружается сама — ждём приветствие.
        // Сброс 0x18 не отправляем: он перезапускает GRBL, теряет Z0 и обесточивает
        // двигатели (перо падает). Управление станком наше — без сбросов.
        await Task.Delay(1500, ct);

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
    /// Мягкий reset GRBL (Ctrl-X). Используется только после завершённого задания,
    /// чтобы физически снять enable с драйверов на платах, где одного $1=0 недостаточно.
    /// Перезапуск может сбросить состояние координат/режимов контроллера.
    /// </summary>
    public void SoftReset()
    {
        if (_transport is not { IsOpen: true })
            throw new InvalidOperationException("Порт не открыт");
        _transport.WriteByte(0x18);
    }

    /// <summary>
    /// Перемещение по одной оси — наше: относительный блок <c>G91</c>, движение,
    /// возврат в <c>G90</c>. Команда <c>$J=</c> не используется: джог живёт своей
    /// жизнью (сбрасывается, требует Idle, умеет «отмену»), а нам нужно ровно
    /// «сдвинуть каретку на N мм» теми же командами, что и при письме.
    /// </summary>
    public async Task<(bool Accepted, string? Error)> JogAsync(char axis, double distanceMm,
        double feedMmPerMin, CancellationToken ct = default)
    {
        if (axis is not ('X' or 'Y'))
            return (false, "Для ручного перемещения разрешены только оси X и Y.");
        if (!double.IsFinite(distanceMm) || !double.IsFinite(feedMmPerMin) || feedMmPerMin <= 0)
            return (false, "Некорректная дистанция или подача перемещения.");

        var dist = distanceMm.ToString("0.###", CultureInfo.InvariantCulture);
        var feed = feedMmPerMin.ToString("0", CultureInfo.InvariantCulture);

        var (relative, relativeError) = await SendAsync("G91", 4000, ct).ConfigureAwait(false);
        if (!relative) return (false, relativeError);

        var result = await SendAsync($"G1 {axis}{dist} F{feed}", 4000, ct).ConfigureAwait(false);
        var (absolute, absoluteError) = await SendAsync("G90", 4000, ct).ConfigureAwait(false);
        if (!absolute)
            return (false, "Не удалось восстановить абсолютный режим G90: " + absoluteError);
        return result;
    }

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
