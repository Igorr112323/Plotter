using System.Globalization;
using GrblPilot.Profiles;

namespace GrblPilot.Writing;

/// <summary>
/// Переводит штрихи (мм от левого верхнего угла листа) в G-code станка.
/// Лист — фактический прямоугольник калибровки, длинной стороной вправо
/// (см. <see cref="SheetGeometry"/>). Граница жёсткая: каждая выводимая координата
/// (уже округлённая до 0.001 мм, как в тексте G-code) должна лежать внутри
/// четырёхугольника калибровки. Точки, которые выходят за него, в программу не попадают.
/// </summary>
public static class GCodeWriter
{
    /// <summary>
    /// Предел хода пера по Z, мм. Глубина опускания задаётся конфигом профиля,
    /// но не больше этого значения (защита от записи в бумагу/стол).
    /// </summary>
    public const double MaxPenTravelMm = 20;

    /// <summary>
    /// Программа письма. Поля листа берутся из калибровки.
    /// Перо — ось Z, как в оригинальном WindowsFormsApp1: подъём G0 Z<PenUpZ>, опускание G1 Z<PenDownZ>,
    /// оба с ZFeedRate, без G4 и без M3/M4/M5. Переход к штриху —
    /// подача TravelFeedRate с поднятым пером; письмо — WriteFeedRate с опущенным.
    /// Команды шпинделя (M3/M4/M5) из профиля не используются.
    /// </summary>
    public static (List<string> Lines, string? Error) Build(
        CalibrationProfile profile,
        IReadOnlyList<PenStroke> strokes,
        double feedMmPerMin,
        string? penDownCommand,
        string? penUpCommand,
        bool penAlwaysDown)
    {
        var geometry = SheetGeometry.Landscape(profile);
        if (geometry is null)
            return (new List<string>(), "Сначала откалибруйте лист: нужны четыре угла.");

        var width = geometry.WidthMm;
        var height = geometry.HeightMm;
        if (width < 10 || height < 10)
            return (new List<string>(), "Снятые углы слишком близко друг к другу — откалибруйте лист заново.");

        var (x0, y0) = geometry.TopLeft;
        var rightX = geometry.TopRight.X - x0;     // «вправо по листу» в координатах станка
        var rightY = geometry.TopRight.Y - y0;
        var downX = geometry.BottomLeft.X - x0;    // «вниз по листу» в координатах станка
        var downY = geometry.BottomLeft.Y - y0;

        // Четырёхугольник калибровки в координатах станка (обход по часовой стрелке).
        var quad = new[] { geometry.TopLeft, geometry.TopRight, geometry.BottomRight, geometry.BottomLeft };

        var pen = PenCommands.From(profile, penAlwaysDown, penDownCommand, penUpCommand);
        if (pen.Mode == PenMode.ZAxis && Math.Abs(pen.DownZ - pen.UpZ) > MaxPenTravelMm)
            return (new List<string>(), $"Ход пера по Z больше {MaxPenTravelMm} мм — проверьте глубину опускания в профиле.");
        var lines = new List<string>
        {
            "G21 ; миллиметры",
            "G90 ; абсолютные координаты",
            $"F{feedMmPerMin.ToString("0", CultureInfo.InvariantCulture)} ; подача письма"
        };

        var writer = new Emitter(lines, pen, feedMmPerMin, profile.TravelFeedMmPerMin);
        writer.PenUp();

        var placed = false;
        foreach (var stroke in strokes)
        {
            var segment = new List<(double X, double Y)>();
            foreach (var point in stroke.Points)
            {
                if (SheetBounds.InsideRect(point.X, point.Y, width, height))
                {
                    var m = Map(point);
                    // Проверяем именно то, что уйдёт в G-code: значения после округления.
                    if (SheetBounds.InsideConvex(m.X, m.Y, quad))
                    {
                        segment.Add(m);
                        continue;
                    }
                }
                placed |= writer.Segment(segment);
                segment.Clear();
            }
            placed |= writer.Segment(segment);
        }

        writer.PenUp();

        if (!placed)
            return (new List<string>(), "Нет текста для письма.");

        return (lines, null);

        (double X, double Y) Map(StrokePoint point)
        {
            var u = point.X / width;    // 0..1 вправо по листу
            var v = point.Y / height;   // 0..1 вниз по листу
            return (
                Math.Round(x0 + rightX * u + downX * v, 3),
                Math.Round(y0 + rightY * u + downY * v, 3));
        }
    }

    /// <summary>
    /// Подъём пера и (опционально) возврат в ноль задания: подъём → доп. подъём (0–3 мм) →
    /// ход в TopLeft листа с поднятым пером → опускание до PenUpZ. Для режима «перо всегда опущено»
    /// подъёма нет, поэтому строк пера не выводится.
    /// </summary>
    public static List<string> BuildPenUpAndReturn(CalibrationProfile profile, bool returnToOrigin)
    {
        var lines = new List<string> { "G21 ; миллиметры", "G90 ; абсолютные координаты" };
        var pen = PenCommands.From(profile, profile.PenAlwaysDown, profile.PenDownCommand, profile.PenUpCommand);
        if (pen.Mode == PenMode.AlwaysDown) return lines;

        var feed = profile.ZFeedMmPerMin.ToString("0", CultureInfo.InvariantCulture);
        var upZ = profile.PenUpZ.ToString("0.000", CultureInfo.InvariantCulture);
        lines.Add(pen.Mode == PenMode.ZAxis ? $"G0 Z{upZ} F{feed}" : pen.Up);
        if (!returnToOrigin) return lines;

        var geometry = SheetGeometry.Landscape(profile);
        if (geometry is null) return lines;

        var lift = Math.Clamp(profile.ReturnToOriginPenLiftMm, 0, 3);
        if (pen.Mode == PenMode.ZAxis && lift > 0)
            lines.Add($"G0 Z{(profile.PenUpZ + lift).ToString("0.000", CultureInfo.InvariantCulture)} F{feed}");

        var travel = profile.TravelFeedMmPerMin.ToString("0", CultureInfo.InvariantCulture);
        var (x0, y0) = geometry.TopLeft;
        lines.Add($"G1 X{x0.ToString("0.000", CultureInfo.InvariantCulture)} Y{y0.ToString("0.000", CultureInfo.InvariantCulture)} F{travel}");
        if (pen.Mode == PenMode.ZAxis)
            lines.Add($"G1 Z{upZ} F{feed}");
        return lines;
    }

    /// <summary>Перо — ось Z (как в оригинале), пользовательские команды или всегда опущено.</summary>
    internal enum PenMode { AlwaysDown, ZAxis, Custom }

    internal sealed record PenCommands(PenMode Mode, string Down, string Up, double DownZ, double UpZ, double ZFeed)
    {
        public static PenCommands From(CalibrationProfile profile, bool penAlwaysDown, string? down, string? up)
        {
            if (penAlwaysDown)
                return new PenCommands(PenMode.AlwaysDown, "", "", 0, 0, profile.ZFeedMmPerMin);

            var customDown = down?.Trim() ?? "";
            var customUp = up?.Trim() ?? "";
            if (customDown.Length > 0 && customUp.Length > 0 && !IsSpindle(customDown) && !IsSpindle(customUp))
                return new PenCommands(PenMode.Custom, customDown, customUp, 0, 0, profile.ZFeedMmPerMin);

            return new PenCommands(PenMode.ZAxis, "", "", profile.PenDownZ, profile.PenUpZ, profile.ZFeedMmPerMin);
        }

        /// <summary>M3/M4/M5 — команды шпинделя/лазера: перо на оси Z ими не двигается.</summary>
        private static bool IsSpindle(string command) =>
            command.StartsWith("M3", StringComparison.OrdinalIgnoreCase)
            || command.StartsWith("M4", StringComparison.OrdinalIgnoreCase)
            || command.StartsWith("M5", StringComparison.OrdinalIgnoreCase);
    }

    /// <summary>Выводит движения: перо поднято на переходах, опущено только на штрихе.</summary>
    private sealed class Emitter
    {
        private readonly List<string> _lines;
        private readonly PenCommands _pen;
        private readonly string _writeFeed;
        private readonly string _travelFeed;
        private bool _penDown;
        private bool _penStateKnown;

        public Emitter(List<string> lines, PenCommands pen, double writeFeed, double travelFeed)
        {
            _lines = lines;
            _pen = pen;
            _writeFeed = Feed(writeFeed);
            _travelFeed = Feed(travelFeed);
        }

        /// <summary>Подъём пера. Повторный подъём не выводится, если перо уже поднято.</summary>
        public void PenUp()
        {
            if (_pen.Mode == PenMode.AlwaysDown) return;
            if (_penStateKnown && !_penDown) return;

            _lines.Add(_pen.Mode == PenMode.ZAxis
                ? $"G0 Z{F(_pen.UpZ)} F{Feed(_pen.ZFeed)}"   // подъём: G0, как в WindowsFormsApp1
                : _pen.Up);
            _penDown = false;
            _penStateKnown = true;
        }

        private void PenDown()
        {
            if (_pen.Mode == PenMode.AlwaysDown) return;

            _lines.Add(_pen.Mode == PenMode.ZAxis
                ? $"G1 Z{F(_pen.DownZ)} F{Feed(_pen.ZFeed)}"
                : _pen.Down);
            _penDown = true;
            _penStateKnown = true;
        }

        /// <summary>Один штрих: переход к началу (перо поднято), опускание, точки, подъём.</summary>
        public bool Segment(List<(double X, double Y)> segment)
        {
            if (segment.Count < 2) return false;

            var first = segment[0];
            PenUp();
            _lines.Add($"G1 X{F(first.X)} Y{F(first.Y)} F{_travelFeed}");
            PenDown();

            for (var i = 1; i < segment.Count; i++)
                _lines.Add($"G1 X{F(segment[i].X)} Y{F(segment[i].Y)} F{_writeFeed}");

            PenUp();
            return true;
        }

        private static string Feed(double value) =>
            value.ToString("0", CultureInfo.InvariantCulture);

        private static string F(double value) =>
            value.ToString("0.000", CultureInfo.InvariantCulture);
    }
}
