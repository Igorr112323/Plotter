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
    /// <summary>Программа письма. Поля листа берутся из калибровки.</summary>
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

        var lines = new List<string>
        {
            "G21 ; миллиметры",
            "G90 ; абсолютные координаты",
            $"F{feedMmPerMin.ToString("0", CultureInfo.InvariantCulture)} ; подача письма"
        };

        if (!penAlwaysDown && string.IsNullOrWhiteSpace(penDownCommand))
            return (lines, "Укажите команду опускания пера или включите «перо опущено постоянно».");

        if (!penAlwaysDown && string.IsNullOrWhiteSpace(penUpCommand))
            return (lines, "Укажите команду подъёма пера или включите «перо опущено постоянно».");

        if (!penAlwaysDown)
            lines.Add(penUpCommand!.Trim());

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
                placed |= EmitSegment(lines, segment, penAlwaysDown, penDownCommand, penUpCommand);
                segment.Clear();
            }
            placed |= EmitSegment(lines, segment, penAlwaysDown, penDownCommand, penUpCommand);
        }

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

    private static bool EmitSegment(List<string> lines, List<(double X, double Y)> segment,
        bool penAlwaysDown, string? penDownCommand, string? penUpCommand)
    {
        if (segment.Count < 2) return false;

        var first = segment[0];
        lines.Add($"G0 X{F(first.X)} Y{F(first.Y)}");
        if (!penAlwaysDown) lines.Add(penDownCommand!.Trim());

        // Точки подряд: непрерывное движение пера.
        for (var i = 1; i < segment.Count; i++)
            lines.Add($"G1 X{F(segment[i].X)} Y{F(segment[i].Y)}");

        if (!penAlwaysDown) lines.Add(penUpCommand!.Trim());
        return true;
    }

    private static string F(double value) =>
        value.ToString("0.000", CultureInfo.InvariantCulture);
}
