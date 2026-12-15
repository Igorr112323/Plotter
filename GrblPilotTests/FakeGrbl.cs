using System.Globalization;
using System.Text;
using GrblPilot.Grbl;

namespace GrblPilot.Tests;

/// <summary>
/// Мини-эмулятор GRBL 1.1 на Stream: разбирает команды так же, как прошивка
/// (ok/error, $J=, $$, $I, $G, realtime-байты), и двигает «координаты».
/// Нужен, чтобы проверить весь путь «нажал кнопку → ушла команда → пришло состояние»
/// без реального плоттера.
/// </summary>
internal sealed class FakeGrbl : Stream
{
    private readonly MemoryStream _out = new();
    private readonly List<char> _pending = new();
    private readonly StringBuilder _line = new();
    private readonly object _lock = new();

    public double X { get; private set; }
    public double Y { get; private set; }
    public double Z { get; private set; }
    public string State { get; private set; } = "Idle";

    /// <summary>$1 (step idle delay) — можно менять в тестах, чтобы проверить BoardGuard.</summary>
    public int StepIdleDelay { get; set; } = 25;
    public int SoftResetCount { get; private set; }

    /// <summary>$32 (laser mode).</summary>
    public int LaserMode { get; set; }
    public List<string> Received { get; } = new();

    /// <summary>Модальный режим: true после «G91» (приложение двигает относительно).</summary>
    private bool _relative;

    public FakeGrbl()
    {
        Write("Grbl 1.1f ['$' for help]\r\n");
    }

    private void Write(string text)
    {
        lock (_lock)
        {
            var bytes = Encoding.ASCII.GetBytes(text);
            _out.Write(bytes, 0, bytes.Length);
        }
    }

    public override bool CanRead => true;
    public override bool CanSeek => false;
    public override bool CanWrite => true;
    public override long Length => 0;
    public override long Position { get => 0; set { } }

    public override int Read(byte[] buffer, int offset, int count)
    {
        lock (_lock)
        {
            if (_pending.Count == 0)
            {
                var all = _out.ToArray();
                _out.SetLength(0);
                foreach (var b in all) _pending.Add((char)b);
            }
            if (_pending.Count == 0)
            {
                Thread.Sleep(2);
                return 0;
            }
            var n = Math.Min(count, _pending.Count);
            for (var i = 0; i < n; i++) buffer[offset + i] = (byte)_pending[i];
            _pending.RemoveRange(0, n);
            return n;
        }
    }

    public override void Write(byte[] buffer, int offset, int count)
    {
        for (var i = 0; i < count; i++)
        {
            var ch = (char)buffer[offset + i];
            HandleRealtime(ch);
        }
    }

    public override void Flush() { }
    public override long Seek(long offset, SeekOrigin origin) => 0;
    public override void SetLength(long value) { }

    private void HandleRealtime(char ch)
    {
        switch (ch)
        {
            case '?':
                Report();
                return;
            case '!':
                State = "Hold";
                return;
            case '~':
                State = "Idle";
                return;
            case (char)0x18:
                SoftResetCount++;
                State = "Idle";
                Write("\r\nGrbl 1.1f ['$' for help]\r\n");
                return;
            case (char)0x85:
                return;
            case '\r':
                return;
            case '\n':
                var command = _line.ToString().Trim();
                _line.Clear();
                if (command.Length > 0) Execute(command);
                return;
            default:
                _line.Append(ch);
                return;
        }
    }

    private void Report()
    {
        var feed = State == "Jog" ? "FS:500,0" : "FS:0,0";
        Write($"<{State}|MPos:{X:0.000},{Y:0.000},{Z:0.000}|{feed}>\r\n");
    }

    private void Execute(string command)
    {
        Received.Add(command);

        if (command == "G91") { _relative = true; Write("ok\r\n"); return; }
        if (command == "G90") { _relative = false; Write("ok\r\n"); return; }

        if (command == "$I")
        {
            Write("[VER:1.1f.20170801:]\r\n[OPT:V,15,128]\r\nok\r\n");
            return;
        }
        if (command == "$$")
        {
            foreach (var s in new[]
                     {
                         "$0=10", "$1=" + StepIdleDelay.ToString(CultureInfo.InvariantCulture),
                         "$13=0", "$20=0", "$22=0", "$32=" + LaserMode.ToString(CultureInfo.InvariantCulture),
                         "$100=800.000", "$101=800.000", "$102=1600.000",
                         "$130=210.000", "$131=297.000"
                     })
                Write(s + "\r\n");
            Write("ok\r\n");
            return;
        }
        if (command == "$G")
        {
            Write("[GC:G0 G54 G17 G21 G90 G94 M5 M9 T0 F0 S0]\r\nok\r\n");
            return;
        }
        if (command.StartsWith("$J=", StringComparison.Ordinal))
        {
            if (State is not ("Idle" or "Jog"))
            {
                Write("error:8\r\n");   // «система не в Idle»
                return;
            }
            if (!command.Contains("G91") || !command.Contains('F'))
            {
                Write("error:23\r\n");
                return;
            }
            ApplyMotion(command[3..]);
            Write("ok\r\n");
            return;
        }
        // приложение шлёт «G90 G21 G1 Z…» / «G90 G21 G0 X… Y…» — модальные слова впереди
        if (System.Text.RegularExpressions.Regex.IsMatch(command, @"\bG[01]\b"))
        {
            ApplyMotion(command);
            Write("ok\r\n");
            return;
        }
        if (command == "$H")
        {
            State = "Home";
            ApplyMotion("X0 Y0 Z0");
            State = "Idle";
            Write("ok\r\n");
            return;
        }
        if (command == "$X")
        {
            State = "Idle";
            Write("ok\r\n");
            return;
        }
        if (command.StartsWith('$'))
        {
            Write("error:3\r\n");
            return;
        }
        Write("ok\r\n");
    }

    private void ApplyMotion(string body)
    {
        State = "Jog";
        // G91-джоги приходят одним смещением: X<d> / Y<d>
        var relative = body.Contains("G91") || _relative;
        foreach (var token in body.Split(' ', StringSplitOptions.RemoveEmptyEntries))
        {
            if (token.Length < 2) continue;
            var axis = token[0];
            if (axis is not ('X' or 'Y' or 'Z')) continue;
            if (!double.TryParse(token[1..], System.Globalization.NumberStyles.Float,
                    System.Globalization.CultureInfo.InvariantCulture, out var v)) continue;
            if (relative)
            {
                switch (axis)
                {
                    case 'X': X += v; break;
                    case 'Y': Y += v; break;
                    case 'Z': Z += v; break;
                }
            }
            else
            {
                switch (axis)
                {
                    case 'X': X = v; break;
                    case 'Y': Y = v; break;
                    case 'Z': Z = v; break;
                }
            }
        }
        State = "Idle";
    }
}
