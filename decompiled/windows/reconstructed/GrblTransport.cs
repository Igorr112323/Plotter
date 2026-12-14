// Реконструкция класса a.aq из WindowsFormsApp1.exe (IL: il/aaq-serial-transport.txt).
// Оригинальных имён не сохранилось (обфускация), поэтому имена методов/полей осмысленные.
// Восстановлено по телам методов основного типа; async-методы оригинала лежат в
// вложенных state machine (a.aq.a … a.aq.G) и здесь описаны по строкам лога и вызовам.
using System;
using System.Collections.Generic;
using System.IO.Ports;
using System.Threading;
using System.Threading.Tasks;

namespace PlotterReverse.Communication
{
    /// <summary>
    /// Транспорт: один SerialPort, весь обмен строками GRBL + realtime-символы.
    /// Ровно один экземпляр на приложение (поле SerialCommandGateway.OR).
    /// </summary>
    internal sealed class GrblTransport : IDisposable
    {
        private readonly SerialPort _port;
        private readonly object _sync = new object();          // oB
        private readonly SemaphoreSlim _opGate = new SemaphoreSlim(1, 1); // ob — «одна операция с портом»
        private bool _immediateStopRaised;                     // oC
        private bool _sessionOpened;                           // oc
        private bool _faulted;                                 // oD — порт в аварийном состоянии
        private bool _pinLost;                                 // od
        private bool _holdRequested;                           // oE — отправлен '!'

        /// <summary>oe: на каждую строку обмена (TX и RX) — в журнал UI.</summary>
        public event EventHandler<string> LogReceived;

        public GrblTransport()
        {
            _port = new SerialPort
            {
                BaudRate = 115200,
                DataBits = 8,
                Parity = Parity.None,
                StopBits = StopBits.One,
                NewLine = "\n",
                ReadTimeout = 1000,
                WriteTimeout = 1000
            };
            _port.ErrorReceived += (s, e) => WriteLog("SERIAL_ERROR event=" + e.EventType);
            _port.PinChanged += (s, e) => WriteLog("SERIAL_PIN event=" + e.EventType);
        }

        public bool IsOpen
        {
            get
            {
                try
                {
                    return !_faulted && _port.IsOpen;
                }
                catch (Exception ex)
                {
                    LogFault("state", ex, throws: false);
                    return false;
                }
            }
        }

        /// <summary>Диагностическая строка для журнала/отчёта об ошибке.</summary>
        public string Describe()
        {
            lock (_sync)
            {
                try
                {
                    return "open=" + _port.IsOpen
                         + ";port=" + _port.PortName
                         + ";bytesToRead=" + _port.BytesToRead
                         + ";faulted=" + _faulted
                         + ";immediateStop=" + _immediateStopRaised;
                }
                catch (Exception ex)
                {
                    return "open=" + SafeIsOpen()
                         + ";port=" + _port.PortName
                         + ";bytesToRead=-1;faulted=" + _faulted
                         + ";error=" + ex.GetType().Name;
                }
            }
        }

        public string[] GetPortNames() => SerialPort.GetPortNames();

        public void Open(string portName)
        {
            if (string.IsNullOrWhiteSpace(portName))
                throw new ArgumentException("串口名称不能为空。", nameof(portName)); // «имя порта не может быть пустым»

            if (!_opGate.Wait(2000))
                throw new TimeoutException("等待串口当前操作结束超时，未打开新串口。");

            try
            {
                lock (_sync)
                {
                    try
                    {
                        ClosePortCore();
                        _faulted = false;
                        _pinLost = false;
                        _holdRequested = false;
                        _port.PortName = portName;
                        _port.Open();
                        _port.DiscardInBuffer();
                        _sessionOpened = true;
                    }
                    catch (Exception ex)
                    {
                        LogFault("open", ex, throws: true); // → пробрасывает исходное исключение
                        throw;
                    }
                }
            }
            finally
            {
                _opGate.Release();
            }

            WriteLog("Connected to " + portName + " baud=115200 data=8 parity=None stop=One");
        }

        public void Close()
        {
            _immediateStopRaised = false;
            _opGate.Wait(2000);
            try
            {
                lock (_sync)
                {
                    if (!_port.IsOpen) return;
                    try
                    {
                        _port.Close();
                    }
                    catch (Exception ex)
                    {
                        LogFault("close", ex, throws: false);
                    }
                    _faulted = false;
                    _pinLost = false;
                    _holdRequested = false;
                    WriteLog("Disconnected");
                }
            }
            finally
            {
                _opGate.Release();
            }
        }

        /// <summary>Сбросить накопленный входной буфер (перед новой задачей).</summary>
        public void DiscardInput()
        {
            lock (_sync)
            {
                try
                {
                    if (_port.IsOpen) _port.DiscardInBuffer();
                }
                catch (Exception ex)
                {
                    WriteLog("Discard input skipped: " + ex.Message);
                }
            }
        }

        /// <summary>Одна строка G-code: всегда с '\n', всегда с записью в журнал ">> ".</summary>
        public void WriteLine(string command)
        {
            if (!IsOpen) throw new InvalidOperationException("Serial port is not open.");
            _port.Write(command + "\n");
            WriteLog(">> " + command);
        }

        /// <summary>Realtime-символ без перевода строки: '?', '!', '~', 0x18.</summary>
        private void WriteRealtime(char c, string logText)
        {
            if (!_port.IsOpen) throw new InvalidOperationException("Serial port is not open.");
            _port.Write(c.ToString());
            WriteLog(logText);
        }

        public void FeedHold()
        {
            _holdRequested = true;
            WriteRealtime('!', ">> !");
        }

        public void CycleStart()
        {
            WriteRealtime('~', ">> ~");
            _holdRequested = false;
        }

        /// <summary>
        /// Аварийный стоп: Ctrl-X (0x18) + перевод всего приложения в состояние «нужно
        /// переподключение и новый ноль». Всегда завершается исключением — так
        /// вызывающий код не может «продолжить писать» после остановки.
        /// </summary>
        public void EmergencyStop()
        {
            if (!IsOpen)
                throw new InvalidOperationException("串口已断开，立即停止指令未送达设备。");

            WriteRealtime((char)24, ">> Ctrl-X"); // soft-reset GRBL
            _immediateStopRaised = false;
            throw new InvalidOperationException(
                "设备已立即停止，请断电重启、重新连接并重新定原点后再操作。");
        }

        /// <summary>Запрос статуса: одиночный '?' без '\n'.</summary>
        public void RequestStatus()
        {
            if (!_port.IsOpen) throw new InvalidOperationException("Serial port is not open.");
            WriteRealtime('?', ">> ?");
        }

        /// <summary>
        /// Классификация принятой строки. Всё, что не «ok / error: / alarm: / баннер Grbl»,
        /// считается мусором и в ответ не попадает.
        /// </summary>
        public static string Classify(string line)
        {
            if (line == null) return null;
            if (line.Contains("Grbl")) return "alarm:controller reset"; // контроллер перезагрузился
            string t = line.Trim();
            if (t == "ok") return "ok";
            if (t.StartsWith("error:")) return t;
            if (t.StartsWith("alarm:")) return t;
            return null; // шум, эхо, частичный кадр
        }

        // ── журнал ───────────────────────────────────────────────────────────────
        private void WriteLog(string text) => LogReceived?.Invoke(this, text);

        /// <summary>Единый формат фатальных ошибок транспорта (метод [5753]).</summary>
        private void LogFault(string phase, Exception ex, bool throws)
        {
            WriteLog("SERIAL_EXCEPTION phase=" + phase
                   + " type=" + ex.GetType().Name
                   + " hresult=0x" + ex.HResult.ToString("X8")
                   + " open=" + SafeIsOpen()
                   + " port=" + SafePortName()
                   + " message=" + ex.Message);
            if (throws) return; // вызывающий делает throw/rethrow
            ClosePortCore();
        }

        private bool SafeIsOpen() { try { return _port.IsOpen; } catch { return false; } }
        private string SafePortName() { try { return _port.PortName; } catch { return string.Empty; } }

        private void ClosePortCore()
        {
            if (!_port.IsOpen) return;
            try { _port.Close(); } catch (Exception ex) { WriteLog("close: " + ex.Message); }
        }

        public void Dispose()
        {
            Close();
            _port.Dispose();
            _opGate.Dispose();
        }

        // ── async-часть (в оригинале — state machine a.aq.a…a.aq.G) ───────────────
        // A(string, ct)               -> Task<string>          : отправка строки + ожидание ok/error,
        // A(string, ct, bool)         -> Task<List<string>>    : пакетный запрос ($$ / $G / $I), собирает
        //                                                        все строки до ok или до таймаута;
        // A(ct, int) / a(ct, int)     -> Task                  : цикл опроса с интервалом и пределом итераций;
        // A(ct)                       -> Task                  : фоновый цикл чтения (read loop),
        //                                                        каждая строка → Classify → LogReceived.
    }
}
