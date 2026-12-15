using GrblPilot.Profiles;

namespace GrblPilot.Writing;

/// <summary>
/// Repositions and uniformly scales complete pen strokes to fit the calibrated
/// sheet's safe interior. Geometry is never clipped or discarded.
/// </summary>
public static class StrokeFitter
{
    public static (List<PenStroke> Strokes, string? Error) FitToSheet(
        IReadOnlyList<PenStroke> source,
        double widthMm,
        double heightMm,
        IReadOnlyList<CornerPoint> corners,
        double contentInsetMm,
        double minimumEdgeDistanceMm)
    {
        if (corners.Count < 4)
            return (new List<PenStroke>(), "Для размещения текста нужны четыре угла калибровки.");
        if (!double.IsFinite(widthMm) || !double.IsFinite(heightMm)
            || widthMm <= 0 || heightMm <= 0
            || !double.IsFinite(contentInsetMm) || contentInsetMm < 0
            || !double.IsFinite(minimumEdgeDistanceMm) || minimumEdgeDistanceMm < 0)
            return (new List<PenStroke>(), "Некорректные размеры или безопасные отступы листа.");

        var polygon = corners.Take(4).ToArray();
        if (polygon.Any(point => !double.IsFinite(point.X) || !double.IsFinite(point.Y)))
            return (new List<PenStroke>(), "В калибровке есть некорректные координаты.");

        double area = 0;
        for (int i = 0; i < 4; i++)
        {
            var a = polygon[i];
            var b = polygon[(i + 1) % 4];
            area += a.X * b.Y - b.X * a.Y;
        }
        if (!double.IsFinite(area))
            return (new List<PenStroke>(), "Площадь калибровки не является конечным числом.");
        double orientation = Math.Sign(area);
        if (orientation == 0)
            return (new List<PenStroke>(), "Калибровка образует вырожденную область.");
        for (int i = 0; i < 4; i++)
        {
            var previous = polygon[(i + 3) % 4];
            var current = polygon[i];
            var next = polygon[(i + 1) % 4];
            double turn = Cross(current.X - previous.X, current.Y - previous.Y,
                next.X - current.X, next.Y - current.Y);
            if (!double.IsFinite(turn) || Math.Abs(turn) < 1e-6 || Math.Sign(turn) != orientation)
                return (new List<PenStroke>(), "Калибровка должна задавать выпуклый контур в порядке обхода.");
        }

        var points = source.SelectMany(stroke => stroke.Points).ToList();
        if (points.Count == 0)
            return (source.Select(Clone).ToList(), null);
        if (points.Any(point => !double.IsFinite(point.X) || !double.IsFinite(point.Y)))
            return (new List<PenStroke>(), "В рисунке текста есть некорректные координаты.");

        double minX = points.Min(point => point.X);
        double maxX = points.Max(point => point.X);
        double minY = points.Min(point => point.Y);
        double maxY = points.Max(point => point.Y);
        double sourceWidth = maxX - minX;
        double sourceHeight = maxY - minY;
        double targetWidth = widthMm - 2 * contentInsetMm;
        double targetHeight = heightMm - 2 * contentInsetMm;
        if (targetWidth <= 0 || targetHeight <= 0)
            return (new List<PenStroke>(), "Лист слишком мал для безопасного размещения текста.");

        double scale = Math.Min(1.0, Math.Min(
            sourceWidth > 0 ? targetWidth / sourceWidth : 1.0,
            sourceHeight > 0 ? targetHeight / sourceHeight : 1.0));
        double offsetX;
        double offsetY;
        if (scale < 1.0)
        {
            // Scale from the left safe inset instead of centering the whole block.
            // Centering here created a fake paragraph indent (often ~2 cm) whenever
            // any dimension forced the text block to shrink.
            offsetX = contentInsetMm - minX * scale;
            // Keep the first row near the top inset; do not vertically center a
            // short or scaled text block deep down the page.
            offsetY = contentInsetMm - minY * scale;
        }
        else
        {
            offsetX = minX < contentInsetMm ? contentInsetMm - minX
                : maxX > widthMm - contentInsetMm ? widthMm - contentInsetMm - maxX : 0;
            offsetY = minY < contentInsetMm ? contentInsetMm - minY
                : maxY > heightMm - contentInsetMm ? heightMm - contentInsetMm - maxY : 0;
        }

        var fitted = source.Select(stroke => Transform(stroke,
            point => new StrokePoint(point.X * scale + offsetX, point.Y * scale + offsetY))).ToList();

        // A rectangular inset is conservative for normal sheets. On a skewed
        // quadrilateral shrink the whole composition until every point is safely
        // inside every edge half-plane. Since the safe region is convex, each
        // straight segment between these points remains inside it as well.
        for (int attempt = 0; attempt < 120; attempt++)
        {
            if (AllPointsClear(fitted, polygon, widthMm, heightMm, orientation, minimumEdgeDistanceMm))
                return (fitted, null);

            const double shrink = 0.95;
            for (int s = 0; s < fitted.Count; s++)
            for (int p = 0; p < fitted[s].Points.Count; p++)
            {
                var point = fitted[s].Points[p];
                fitted[s].Points[p] = new StrokePoint(
                    widthMm / 2 + (point.X - widthMm / 2) * shrink,
                    contentInsetMm + (point.Y - contentInsetMm) * shrink);
            }
        }

        return (new List<PenStroke>(),
            "Не удалось безопасно разместить полный текст внутри откалиброванной рамки.");
    }

    private static bool AllPointsClear(IReadOnlyList<PenStroke> strokes,
        IReadOnlyList<CornerPoint> corners, double widthMm, double heightMm,
        double orientation, double minimumDistanceMm)
    {
        foreach (var stroke in strokes)
        foreach (var point in stroke.Points)
        {
            var machine = MapToQuad(point, corners, widthMm, heightMm);
            if (!double.IsFinite(machine.X) || !double.IsFinite(machine.Y)) return false;
            for (int edge = 0; edge < 4; edge++)
            {
                var a = corners[edge];
                var b = corners[(edge + 1) % 4];
                double dx = b.X - a.X;
                double dy = b.Y - a.Y;
                double edgeLength = Math.Sqrt(dx * dx + dy * dy);
                if (!double.IsFinite(edgeLength) || edgeLength <= 1e-9) return false;
                double cross = Cross(dx, dy, machine.X - a.X, machine.Y - a.Y);
                if (orientation * cross / edgeLength < minimumDistanceMm) return false;
            }
        }
        return true;
    }

    private static StrokePoint MapToQuad(StrokePoint page, IReadOnlyList<CornerPoint> corners,
        double widthMm, double heightMm)
    {
        double u = Math.Clamp(page.X / widthMm, 0.0, 1.0);
        double v = Math.Clamp(page.Y / heightMm, 0.0, 1.0);
        double w1 = (1 - u) * (1 - v);
        double w2 = u * (1 - v);
        double w3 = u * v;
        double w4 = (1 - u) * v;
        return new StrokePoint(
            corners[0].X * w1 + corners[1].X * w2 + corners[2].X * w3 + corners[3].X * w4,
            corners[0].Y * w1 + corners[1].Y * w2 + corners[2].Y * w3 + corners[3].Y * w4);
    }

    private static PenStroke Clone(PenStroke source) => Transform(source, point => point);

    private static PenStroke Transform(PenStroke source, Func<StrokePoint, StrokePoint> transform)
    {
        var copy = new PenStroke();
        foreach (var point in source.Points) copy.Points.Add(transform(point));
        return copy;
    }

    private static double Cross(double ax, double ay, double bx, double by) => ax * by - ay * bx;
}
