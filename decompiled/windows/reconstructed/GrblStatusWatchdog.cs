// Реконструкция класса a.aR (IL: il/aaR-status-monitor.txt).
// Роль: разбор строки статуса GRBL ('?' → "<Idle|MPos:1,2,3|FS:0,0>") и «сторож
// движения»: если во время Run позиция не продвигается, работа считается
// неподтверждённой (шаги не идут, драйвер/питание/механика).
using System;
using System.Globalization;
using System.Threading;

namespace PlotterReverse.Communication
{
    internal sealed class GrblStatusWatchdog
    {
        private bool _enabled;        // oF
        private double _feed;         // of   — текущая подача из FS:/F:
        private double _lastX;        // oG   — позиция в прошлой контрольной точке
        private double _startX;       // og
        private int _stallCounter;    // oH   — сколько контрольных окон подряд не двигались
        private string _state;        // oh   — Run/Idle/Hold/...
        private double _x, _y, _z;    // oI, oi, oJ — последняя известная машинная позиция

        private const double StallWindowMm = 15.0; // порог продвижения за окно
        private const int StallWindows = 6;        // сколько окон терпим

        public GrblStatusWatchdog(string initialState)
        {
            _lastX = -1.0;
            _startX = -1.0;
            _state = initialState ?? string.Empty;
            _enabled = true;
        }

        public string State => _state;
        public double X => _x;
        public double Y => _y;
        public double Z => _z;
        public double Feed => _feed;

        /// <summary>Сбросить контрольную точку (после смены задачи/переподключения).</summary>
        public void Reset()
        {
            _lastX = -1.0;
            _startX = -1.0;
            _stallCounter = 0;
        }

        /// <summary>
        /// Разобрать кадр статуса. Возвращает false, если кадр битый/неполный
        /// (нет "&lt;…&gt;", нет MPos:/WPos: с тремя числами и т.п.).
        /// </summary>
        public bool TryParse(string frame, double now, bool idle)
        {
            if (string.IsNullOrEmpty(frame)) return false;

            string s = frame.Trim();
            if (!s.StartsWith("<") || !s.EndsWith(">")) return false;

            string[] parts = s.Substring(1, s.Length - 2).Split('|');
            _state = parts[0].Trim();

            bool havePos = false;
            double x = 0, y = 0, z = 0;

            for (int i = 1; i < parts.Length; i++)
            {
                string p = parts[i];

                if (p.StartsWith("MPos:") || p.StartsWith("WPos:"))
                {
                    string[] v = p.Substring(5).Split(',');
                    if (v.Length >= 3
                        && TryNumber(v[0], out x)
                        && TryNumber(v[1], out y)
                        && TryNumber(v[2], out z))
                    {
                        havePos = true;   // при WPos: обязателен также WCO: (см. ниже)
                    }
                }
                else if (p.StartsWith("FS:"))
                {
                    string[] v = p.Substring(3).Split(',');
                    if (v.Length >= 1) TryNumber(v[0], out _feed);
                }
                else if (p.StartsWith("F:"))
                {
                    TryNumber(p.Substring(2), out _feed);
                }
            }

            if (!havePos) return false;

            _x = x; _y = y; _z = z;
            return CheckProgress(x, now, idle);
        }

        /// <summary>
        /// Контроль «шаги реально идут». Работает только во время Run:
        /// если за окно из <see cref="StallWindows"/> опросов позиция не ушла вперёд
        /// хотя бы на <see cref="StallWindowMm"/> мм — движение не подтверждено.
        /// </summary>
        private bool CheckProgress(double x, double now, bool idle)
        {
            if (_state != "Run")   // Idle/Hold/Alarm/Door — прогресс не требуется
            {
                _lastX = x;
                _stallCounter = 0;
                return true;
            }

            if (_lastX < 0) { _lastX = x; return true; }

            bool advanced = x - _lastX >= StallWindowMm;
            if (advanced)
            {
                _lastX = x;
                _stallCounter = 0;
                return true;
            }

            _stallCounter++;
            if (_stallCounter >= StallWindows)
                return false;  // «位置未确认» — вызывающий обязан остановить работу

            return true;
        }

        private static bool TryNumber(string text, out double value)
        {
            value = -1.0;
            if (!double.TryParse(text, NumberStyles.Float, CultureInfo.InvariantCulture, out double parsed))
                return false;
            if (double.IsNaN(parsed) || double.IsInfinity(parsed))
                return false;
            value = parsed;
            return true;
        }

        // ── модальные состояния G-code ───────────────────────────────────────────
        // Конструктор оригинала дополнительно строит таблицу модальных групп
        // ("G0"/"G00"/"G1"/"G01" → номер группы, и т.д.) для разбора ответа $G —
        // чтобы понимать, в какой системе координат и каким движением сейчас
        // работает контроллер (см. il/aaR-status-monitor.txt, ctor [5795]).
    }
}
