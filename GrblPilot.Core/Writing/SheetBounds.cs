namespace GrblPilot.Writing;

/// <summary>
/// Жёсткая граница письма: прямоугольник калибровки. Точка допускается только если она
/// целиком внутри (на границе — допустимо, за границей — нет). Нарушающие точки не
/// «прижимаются» к краю, а отбрасываются вместе с отрезком, который в них упирается.
/// </summary>
public static class SheetBounds
{
    /// <summary>Лист в миллиметрах от левого верхнего угла: 0..Width × 0..Height.</summary>
    public static bool InsideRect(double x, double y, double widthMm, double heightMm) =>
        x >= 0 && y >= 0 && x <= widthMm && y <= heightMm;

    /// <summary>
    /// Точка внутри выпуклого четырёхугольника (обход по или против часовой стрелки),
    /// включая границы. Допуск нулевой: 0.0 не считается внутри при выходе за край.
    /// </summary>
    public static bool InsideConvex(double x, double y, IReadOnlyList<(double X, double Y)> polygon)
    {
        var sign = 0;
        for (var i = 0; i < polygon.Count; i++)
        {
            var a = polygon[i];
            var b = polygon[(i + 1) % polygon.Count];
            var cross = (b.X - a.X) * (y - a.Y) - (b.Y - a.Y) * (x - a.X);
            if (cross == 0) continue;
            var s = cross > 0 ? 1 : -1;
            if (sign == 0) sign = s;
            else if (sign != s) return false;
        }
        return true;
    }

    /// <summary>
    /// Обрезка штрихов по листу: точки вне листа удаляются, штрих делится на куски.
    /// Отрезок между двумя внутренними точками прямоугольника всегда внутри (выпуклость),
    /// поэтому после обрезки ни одна точка результата не выходит за край.
    /// </summary>
    public static List<PenStroke> ClipToRect(IReadOnlyList<PenStroke> strokes, double widthMm, double heightMm)
    {
        var result = new List<PenStroke>(strokes.Count);
        foreach (var stroke in strokes)
        {
            PenStroke? current = null;
            foreach (var p in stroke.Points)
            {
                if (!InsideRect(p.X, p.Y, widthMm, heightMm))
                {
                    if (current is not null && current.Points.Count > 1) result.Add(current);
                    current = null;
                    continue;
                }

                current ??= new PenStroke();
                current.Points.Add(p);
            }

            if (current is not null && current.Points.Count > 1) result.Add(current);
        }
        return result;
    }
}
