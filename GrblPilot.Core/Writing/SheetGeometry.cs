using GrblPilot.Profiles;

namespace GrblPilot.Writing;

/// <summary>
/// Фактический прямоугольник листа по четырём снятым углам (станок, мм).
/// Длинная сторона всегда горизонтальна и расположена сверху: если калибровка
/// снята «портретно», обозначение углов поворачивается на 90°. Поэтому и предпросмотр,
/// и раскладка, и G-code работают с одним и тем же прямоугольником.
/// </summary>
public sealed record SheetGeometry(
    double WidthMm,
    double HeightMm,
    (double X, double Y) TopLeft,
    (double X, double Y) TopRight,
    (double X, double Y) BottomRight,
    (double X, double Y) BottomLeft)
{
    /// <summary>Геометрия листа или null, если углы ещё не сняты.</summary>
    public static SheetGeometry? Landscape(CalibrationProfile profile)
    {
        if (profile.Corners.Count < 4) return null;

        // Углы в порядке обхода по часовой стрелке, как их снимает калибровка.
        var tl = (profile.Corners[0].X, profile.Corners[0].Y);
        var tr = (profile.Corners[1].X, profile.Corners[1].Y);
        var br = (profile.Corners[2].X, profile.Corners[2].Y);
        var bl = (profile.Corners[3].X, profile.Corners[3].Y);

        if (Distance(tl, bl) > Distance(tl, tr))
        {
            // Портретный лист: поворачиваем обозначение углов, длинная сторона становится верхней.
            (tl, tr, br, bl) = (bl, tl, tr, br);
        }

        return new SheetGeometry(Distance(tl, tr), Distance(tl, bl), tl, tr, br, bl);
    }

    private static double Distance((double X, double Y) a, (double X, double Y) b) =>
        Math.Sqrt((b.X - a.X) * (b.X - a.X) + (b.Y - a.Y) * (b.Y - a.Y));
}
