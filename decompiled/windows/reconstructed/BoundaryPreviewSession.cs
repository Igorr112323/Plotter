// Реконструкция класса a.aQ (и точки a.ap) — «сессия превью границ».
// IL: il/aap-motion-plan.txt (точка), a.aQ — методы [5666]…[5695] (см. тот же дамп
// gateway: SerialCommandGateway.A(MachineSettings, bool) создаёт этот объект).
//
// Что делает: берёт два набора готовых команд (рисование рамки и возврат в ноль),
// прогоняет их через станок по одной, применяя к координатам преобразование осей
// (swap XY / invert X / invert Y), и накапливает фактически достигнутые точки.
using System;
using System.Collections.Generic;
using System.Globalization;
using System.Threading;
using System.Threading.Tasks;

namespace PlotterReverse.Communication
{
    /// <summary>Одна точка траектории (оригинал a.ap: X, Y, Z, Basis).</summary>
    internal sealed class MachinePoint
    {
        public MachinePoint(double x, double y, double z, string basis)
        {
            X = x; Y = y; Z = z; Basis = basis;   // Or, OS, Os, OT
        }

        public double X { get; }
        public double Y { get; }
        public double Z { get; }

        /// <summary>Откуда взята точка: "MPos", "WPos+WCO" или "план".</summary>
        public string Basis { get; }

        /// <summary>Совпадение точек с точностью 0.001 мм (метод a.ap::A(a.ap)).</summary>
        public bool SameAs(MachinePoint other)
        {
            if (other == null) return false;
            if (!string.Equals(Basis, other.Basis, StringComparison.Ordinal)) return false;
            return Math.Abs(X - other.X) <= 0.001
                && Math.Abs(Y - other.Y) <= 0.001
                && Math.Abs(Z - other.Z) <= 0.001;
        }

        public override string ToString() =>
            X.ToString("0.###", CultureInfo.InvariantCulture) + "," +
            Y.ToString("0.###", CultureInfo.InvariantCulture) + "," +
            Z.ToString("0.###", CultureInfo.InvariantCulture) + " (" + Basis + ")";
    }

    internal sealed class BoundaryPreviewSession
    {
        private readonly Func<CancellationToken, Task<List<string>>> _drawCommands;   // Ot
        private readonly Func<CancellationToken, Task<List<string>>> _returnCommands; // OU
        private readonly Func<string, CancellationToken, Task<string>> _send;         // Ou
        private readonly bool _swapXY;      // OV
        private readonly bool _invertX;     // Ov
        private readonly bool _invertY;     // OW
        private readonly bool _laserMode;   // Ow (4-й флаг режима)
        private readonly List<MachinePoint> _points = new List<MachinePoint>(); // OX

        public BoundaryPreviewSession(
            Func<CancellationToken, Task<List<string>>> drawCommands,
            Func<CancellationToken, Task<List<string>>> returnCommands,
            Func<string, CancellationToken, Task<string>> send,
            bool swapXY, bool invertX, bool invertY, bool laserMode)
        {
            _drawCommands = drawCommands;
            _returnCommands = returnCommands;
            _send = send;
            _swapXY = swapXY; _invertX = invertX; _invertY = invertY; _laserMode = laserMode;
        }

        public bool Faulted { get; set; }            // Ox
        public bool MotionUnconfirmed { get; set; }  // OY
        public double WidthMm { get; set; }          // OZ
        public double HeightMm { get; set; }         // Oz
        public MachinePoint Current { get; set; }    // oA

        public int PointCount => _points.Count;
        public IReadOnlyList<MachinePoint> Points => _points;

        /// <summary>
        /// Преобразование координат перед отправкой (метод [5691]):
        ///   x' = (swap ? y : x) * (invertX ? -1 : +1)
        ///   y' = (swap ? x : y) * (invertY ? -1 : +1)
        /// Инверсия — это именно отрицание, а не отражение относительно листа;
        /// привязка к углу листа делается отдельно (PenOriginCorner в настройках).
        /// </summary>
        public void Transform(double x, double y, out double tx, out double ty)
        {
            tx = (_swapXY ? y : x) * (_invertX ? -1d : 1d);
            ty = (_swapXY ? x : y) * (_invertY ? -1d : 1d);
        }

        public async Task RunAsync(CancellationToken ct)
            => await RunAsync(WidthMm, HeightMm, ct, 0).ConfigureAwait(false);

        /// <summary>Превью прямоугольника width × height.</summary>
        public async Task RunAsync(double widthMm, double heightMm, CancellationToken ct)
            => await RunAsync(widthMm, heightMm, ct, 0).ConfigureAwait(false);

        public async Task RunAsync(double widthMm, double heightMm, CancellationToken ct, int _)
        {
            Faulted = false;
            MotionUnconfirmed = false;
            _points.Clear();

            List<string> commands = await _drawCommands(ct).ConfigureAwait(false);
            if (commands == null || commands.Count == 0)
                throw new InvalidOperationException("边界预览命令数量无效，已阻止发送。");

            foreach (string command in commands)
            {
                ct.ThrowIfCancellationRequested();
                await _send(command, ct).ConfigureAwait(false);
            }

            // Возврат в ноль — отдельным набором, чтобы можно было прервать превью
            // и всё равно вернуть каретку.
            List<string> back = await _returnCommands(ct).ConfigureAwait(false);
            foreach (string command in back ?? new List<string>())
            {
                ct.ThrowIfCancellationRequested();
                await _send(command, ct).ConfigureAwait(false);
            }
        }

        /// <summary>Зафиксировать достигнутую точку (вызывается после подтверждения движения).</summary>
        public void Record(MachinePoint point)
        {
            if (point == null) return;
            if (Current != null && point.SameAs(Current)) { MotionUnconfirmed = true; }
            Current = point;
            _points.Add(point);

            if (point.X > WidthMm) WidthMm = point.X;
            if (point.Y > HeightMm) HeightMm = point.Y;
        }

        public void Abort(Exception ex)
        {
            Faulted = true;
            Current = null;
            _points.Clear();
        }
    }
}
