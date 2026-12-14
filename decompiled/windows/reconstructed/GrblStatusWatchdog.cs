// Реконструкция класса a.aR (IL: il/aaR-status-monitor.txt).
// Роль: разбор кадра статуса GRBL и «сторож зависания».
//
// Проверено по вызову: a.aq.D::MoveNext (rid 5779) передаёт в
// a.aR::Abool(string status, double now, bool feedHold) значение
// Stopwatch.Elapsed.TotalSeconds — то есть второй аргумент это ВРЕМЯ, а не позиция.
// Отсюда пороги: 3 с и 15 с (а не миллиметры).
using System;
using System.Globalization;

namespace PlotterReverse.Communication
{
    internal sealed class GrblStatusWatchdog
    {
        private bool _enabled;        // oF
        private double _feed;         // of   — подача из FS:/F:
        private double _checkpoint;   // oG   — время последней контрольной точки, с
        private double _previous;     // og   — время предыдущей контрольной точки, с
        private int _stallCount;      // oH   — сколько опросов подряд «ничего не менялось»
        private string _state;        // oh   — Run/Idle/Hold/...
        private double _x, _y, _z;    // oI, oi, oJ — последняя машинная позиция

        private const double ProgressWindowSeconds = 15.0; // 15 с без изменений — зависание
        private const double RecheckSeconds = 3.0;         // 3 с — «то же самое состояние»
        private const int StallSamples = 6;                // 6 пустых опросов подряд

        public GrblStatusWatchdog(string initialState)
        {
            _checkpoint = -1.0;
            _previous = -1.0;
            _state = initialState ?? string.Empty;
            _enabled = true;
        }

        public string State => _state;
        public double X => _x;
        public double Y => _y;
        public double Z => _z;
        public double Feed => _feed;

        public void Reset()
        {
            _checkpoint = -1.0;
            _previous = -1.0;
            _stallCount = 0;
        }

        /// <summary>
        /// Разобрать кадр статуса. Возвращает false, если кадр битый ИЛИ станок в Run
        /// и движение не подтверждается (зависание).
        /// </summary>
        /// <param name="frame">строка вида &lt;Run|MPos:1,2,3|FS:500,0&gt;</param>
        /// <param name="nowSeconds">время с запуска (Stopwatch.Elapsed.TotalSeconds)</param>
        /// <param name="feedHold">нажата пауза (тогда «зависание» не считается)</param>
        public bool TryParse(string frame, double nowSeconds, bool feedHold)
        {
            if (string.IsNullOrEmpty(frame)) return false;

            string s = frame.Trim();
            if (!s.StartsWith("<") || !s.EndsWith(">")) return false;

            string[] parts = s.Substring(1, s.Length - 2).Split('|');
            _state = parts[0].Trim();

            double x = 0, y = 0, z = 0;
            bool havePosition = false;

            for (int i = 1; i < parts.Length; i++)
            {
                string p = parts[i];

                if (p.StartsWith("MPos:") || p.StartsWith("WPos:"))
                {
                    string[] v = p.Substring(5).Split(',');
                    if (v.Length >= 3 && TryNumber(v[0], out x) && TryNumber(v[1], out y)
                        && TryNumber(v[2], out z))
                        havePosition = true;
                    // при WPos: обязателен ещё WCO: — иначе координаты не машинные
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

            if (!havePosition) return false;

            _x = x; _y = y; _z = z;

            return CheckProgress(x, y, z, nowSeconds, feedHold);
        }

        /// <summary>
        /// Контроль «шаги реально идут». Считается только в состоянии Run и не на паузе:
        /// если позиция и состояние не менялись <see cref="StallSamples"/> опросов, а от
        /// контрольной точки прошло ≥ <see cref="ProgressWindowSeconds"/> секунд —
        /// движение не подтверждено.
        /// </summary>
        private bool CheckProgress(double x, double y, double z, double nowSeconds, bool feedHold)
        {
            bool running = _state == "Run";

            if (!running || feedHold)
            {
                _checkpoint = nowSeconds;
                _previous = nowSeconds;
                _stallCount = 0;
                return true;
            }

            if (_checkpoint < 0)
            {
                _checkpoint = nowSeconds;
                _previous = nowSeconds;
                return true;
            }

            bool stateChanged = nowSeconds - _previous > RecheckSeconds;
            bool moved = !NearlyEqual(_x, x) || !NearlyEqual(_y, y) || !NearlyEqual(_z, z);

            if (moved || stateChanged)
            {
                _checkpoint = nowSeconds;
                _previous = nowSeconds;
                _stallCount = 0;
                return true;
            }

            _stallCount++;
            if (_stallCount < StallSamples)
                return true;

            // 6 опросов без изменений: смотрим, сколько прошло с контрольной точки
            return nowSeconds - _checkpoint < ProgressWindowSeconds;
        }

        private static bool NearlyEqual(double a, double b) => Math.Abs(a - b) <= 0.001;

        private static bool TryNumber(string text, out double value)
        {
            value = -1.0;
            if (!double.TryParse(text, NumberStyles.Float, CultureInfo.InvariantCulture, out double parsed))
                return false;
            if (double.IsNaN(parsed) || double.IsInfinity(parsed)) return false;
            value = parsed;
            return true;
        }
    }
}
