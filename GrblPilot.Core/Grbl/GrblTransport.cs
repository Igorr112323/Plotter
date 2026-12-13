using System.IO.Ports;
using System.Text;

namespace GrblPilot.Grbl;

/// <summary>
/// Низкоуровневый обмен с GRBL по COM-порту.
/// GRBL отвечает на каждую строку «ok» или «error:N», поэтому строки отправляются
/// строго по одной, с ожиданием подтверждения. Realtime-байты (? ! ~ 0x18 0x85)
/// можно отправлять в любой момент — они не попадают в буфер строк.
/// </summary>
public sealed class GrblTransport : IDisposable
{
    private readonly SerialPort _port;
    private readonly Stream? _stream;
    private readonly object _lock = new();
    private readonly StringBuilder _line = new();
    private Thread? _streamReader;
    private CancellationTokenSource? _streamCts;
    private bool _disposed;

    /// <summary>Строка, пришедшая от станка (без \r\n).</summary>
    public event Action<string>? LineReceived;

    /// <summary>Неожиданное отключение/ошибка порта.</summary>
    public event Action<string>? Faulted;

    public bool IsOpen => !_disposed && (_stream is not null || _port.IsOpen);
    public string PortName { get; }

    public GrblTransport(string portName, int baudRate) : this(portName, baudRate, null) { }

    /// <summary>
    /// Второй конструктор позволяет подставить виртуальный поток: так тот же код
    /// обмена проверяется автотестами без реального плоттера.
    /// </summary>
    public GrblTransport(string portName, int baudRate, Stream? stream)
    {
        PortName = portName;
        _port = new SerialPort(portName, baudRate, Parity.None, 8, StopBits.One)
        {
            DtrEnable = false,
            RtsEnable = false,
            ReadTimeout = 500,
            WriteTimeout = 1000,
            Encoding = Encoding.ASCII,
            NewLine = "\n"
        };
        _stream = stream;
        if (_stream is null)
        {
            _port.DataReceived += OnData;
            _port.ErrorReceived += (_, e) => Faulted?.Invoke("Ошибка порта: " + e.EventType);
        }
    }

    public void Open()
    {
        ObjectDisposedException.ThrowIf(_disposed, this);
        if (_stream is null)
        {
            _port.Open();
            return;
        }

        _streamCts = new CancellationTokenSource();
        _streamReader = new Thread(() => ReadStreamLoop(_streamCts.Token))
        {
            IsBackground = true,
            Name = "GrblPilot virtual port"
        };
        _streamReader.Start();
    }

    private void ReadStreamLoop(CancellationToken ct)
    {
        var buffer = new byte[1024];
        while (!ct.IsCancellationRequested && _stream is not null)
        {
            int read;
            try
            {
                read = _stream.Read(buffer, 0, buffer.Length);
            }
            catch (Exception ex)
            {
                if (!_disposed) Faulted?.Invoke("Чтение порта прервано: " + ex.Message);
                return;
            }
            if (read > 0)
            {
                ProcessChunk(Encoding.ASCII.GetString(buffer, 0, read));
            }
            else
            {
                Thread.Sleep(2);
            }
        }
    }

    private void OnData(object sender, SerialDataReceivedEventArgs e)
    {
        try
        {
            while (_port.IsOpen && _port.BytesToRead > 0)
            {
                ProcessChunk(_port.ReadExisting());
            }
        }
        catch (Exception ex)
        {
            if (!_disposed) Faulted?.Invoke("Чтение порта прервано: " + ex.Message);
        }
    }

    /// <summary>Собрать строки из потока символов и отдать их подписчикам.</summary>
    private void ProcessChunk(string chunk)
    {
        foreach (var ch in chunk)
        {
            if (ch == '\n')
            {
                var text = _line.ToString().Trim('\r', ' ', '\t');
                _line.Clear();
                if (text.Length > 0) LineReceived?.Invoke(text);
            }
            else if (ch != '\r')
            {
                _line.Append(ch);
            }
        }
    }

    /// <summary>Отправить строку команд (добавляет \n).</summary>
    public void WriteLine(string command)
    {
        lock (_lock)
        {
            if (!IsOpen) throw new InvalidOperationException("Порт не открыт");
            if (_stream is not null)
            {
                var bytes = Encoding.ASCII.GetBytes(command + "\n");
                _stream.Write(bytes, 0, bytes.Length);
                _stream.Flush();
                return;
            }
            _port.Write(command + "\n");
        }
    }

    /// <summary>Отправить одиночный realtime-байт (без \n).</summary>
    public void WriteByte(byte value)
    {
        lock (_lock)
        {
            if (!IsOpen) throw new InvalidOperationException("Порт не открыт");
            if (_stream is not null)
            {
                _stream.Write(new[] { value }, 0, 1);
                _stream.Flush();
                return;
            }
            _port.Write(new[] { value }, 0, 1);
        }
    }

    /// <summary>Мягкий сброс контроллера (Ctrl-X).</summary>
    public void SoftReset() => WriteByte(0x18);

    public void Dispose()
    {
        if (_disposed) return;
        _disposed = true;
        try { _streamCts?.Cancel(); } catch { }
        _streamCts = null;
        try
        {
            if (_stream is null)
            {
                _port.DataReceived -= OnData;
                if (_port.IsOpen) _port.Close();
            }
        }
        catch { /* порт уже мог отвалиться физически */ }
        _port.Dispose();
    }
}
