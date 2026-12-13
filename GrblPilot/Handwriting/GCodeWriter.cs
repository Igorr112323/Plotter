using System.Globalization;
using System.Windows;
using GrblPilot.Profiles;

namespace GrblPilot.Handwriting;

/// <summary>
/// Переводит штрихи (мм от левого верхнего угла листа) в G-code станка.
/// Лист может стоять криво и под любым углом: положение считается по четырём
/// снятым при калибровке углам, а не по предположению «X — вправо, Y — вверх».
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
        if (profile.Corners.Count < 4)
            return (new List<string>(), "Сначала откалибруйте лист: нужны четыре угла.");

        var c1 = profile.Corners[0];   // верхний левый
        var c2 = profile.Corners[1];   // верхний правый
        var c3 = profile.Corners[3];   // нижний левый
        _ = profile.Corners[2];

        // Векторы «вправо по листу» и «вниз по листу» в координатах станка.
        var rightX = c2.X - c1.X;
        var rightY = c2.Y - c1.Y;
        var downX = c3.X - c1.X;
        var downY = c3.Y - c1.Y;

        var width = Math.Sqrt(rightX * rightX + rightY * rightY);
        var height = Math.Sqrt(downX * downX + downY * downY);
        if (width < 10 || height < 10)
            return (new List<string>(), "Снятые углы слишком близко друг к другу — откалибруйте лист заново.");

        var lines = new List<string>
        {
            "G21 ; миллиметры",
            "G90 ; абсолютные координаты",
            $"F{feedMmPerMin.ToString("0", CultureInfo.InvariantCulture)} ; подача письма"
        };

        if (!penAlwaysDown && string.IsNullOrWhiteSpace(penDownCommand))
            return (lines, "Укажите команду опускания пера или включите «перо опущено постоянно».");

        if (!penAlwaysDown)
            lines.Add(penUpCommand!.Trim());

        var placed = false;
        foreach (var stroke in strokes)
        {
            if (stroke.Points.Count == 0) continue;

            var first = Map(stroke.Points[0]);
            lines.Add($"G0 X{F(first.X)} Y{F(first.Y)}");
            if (!penAlwaysDown) lines.Add(penDownCommand!.Trim());

            // Точки подряд: непрерывное движение пера.
            for (var i = 1; i < stroke.Points.Count; i++)
            {
                var p = Map(stroke.Points[i]);
                lines.Add($"G1 X{F(p.X)} Y{F(p.Y)}");
            }

            if (!penAlwaysDown) lines.Add(penUpCommand!.Trim());
            placed = true;
        }

        if (!placed)
            return (new List<string>(), "Нет текста для письма.");

        return (lines, null);

        Point Map(Point page)
        {
            var u = page.X / width;    // 0..1 вправо по листу
            var v = page.Y / height;   // 0..1 вниз по листу
            return new Point(
                c1.X + rightX * u + downX * v,
                c1.Y + rightY * u + downY * v);
        }
    }

    private static string F(double value) =>
        value.ToString("0.000", CultureInfo.InvariantCulture);
}
