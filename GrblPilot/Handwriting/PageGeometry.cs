using System.Collections.Generic;
using System.Windows;
using System.Windows.Media;
using GrblPilot.Writing;

namespace GrblPilot.Handwriting;

/// <summary>
/// Штрихи страницы для G-code — из того же рисунка, что рисует bitmap предпросмотра.
/// Каждая точка проходит все трансформации групп (PushTransform у глифов), поэтому
/// координаты совпадают с тем, что видно на белом листе.
/// </summary>
internal static class PageGeometry
{
    /// <summary>Пикселей растра на миллиметр (14.667 — как в «Рукописи»).</summary>
    private static double UnitsPerMm => TextRenderer.PixelsPerMillimeter;

    /// <summary>
    /// Штрихи страницы в миллиметрах от левого верхнего угла листа.
    /// <paramref name="shiftPxX"/>/<paramref name="shiftPxY"/> — целочисленный сдвиг в пикселях растра;
    /// тот же сдвиг применяется к bitmap, поэтому origin совпадает.
    /// </summary>
    public static List<PenStroke> ExtractStrokes(DrawingGroup page, int shiftPxX = 0, int shiftPxY = 0)
    {
        var strokes = new List<PenStroke>();
        var root = new Matrix(1, 0, 0, 1, shiftPxX, shiftPxY);
        Collect(page, root, strokes);
        return strokes;
    }

    private static void Collect(DrawingGroup group, Matrix parent, List<PenStroke> strokes)
    {
        var local = group.Transform is { } transform ? transform.Value : Matrix.Identity;
        var total = local * parent;
        foreach (var child in group.Children)
        {
            switch (child)
            {
                case DrawingGroup sub:
                    Collect(sub, total, strokes);
                    break;
                case GeometryDrawing geometryDrawing:
                    Flatten(geometryDrawing.Geometry, total, strokes);
                    break;
            }
        }
    }

    private static void Flatten(Geometry geometry, Matrix matrix, List<PenStroke> strokes)
    {
        var flattened = geometry.GetFlattenedPathGeometry(0.02, ToleranceType.Absolute);
        foreach (var figure in flattened.Figures)
        {
            PenStroke? stroke = null;
            foreach (var segment in figure.Segments)
            {
                stroke ??= Start(figure.StartPoint, matrix, strokes);
                switch (segment)
                {
                    case LineSegment line:
                        stroke.Points.Add(ToMm(line.Point, matrix));
                        break;
                    case PolyLineSegment poly:
                        foreach (var p in poly.Points) stroke.Points.Add(ToMm(p, matrix));
                        break;
                    case BezierSegment bezier:
                        stroke.Points.Add(ToMm(bezier.Point3, matrix));
                        break;
                    case PolyBezierSegment polyBezier:
                        foreach (var p in polyBezier.Points) stroke.Points.Add(ToMm(p, matrix));
                        break;
                    case QuadraticBezierSegment quad:
                        stroke.Points.Add(ToMm(quad.Point2, matrix));
                        break;
                    case PolyQuadraticBezierSegment polyQuad:
                        foreach (var p in polyQuad.Points) stroke.Points.Add(ToMm(p, matrix));
                        break;
                }
            }
        }
    }

    private static StrokePoint ToMm(Point p, Matrix matrix)
    {
        var q = matrix.Transform(p);
        return new StrokePoint(q.X / UnitsPerMm, q.Y / UnitsPerMm);
    }

    private static PenStroke Start(Point start, Matrix matrix, List<PenStroke> strokes)
    {
        var stroke = new PenStroke();
        stroke.Points.Add(ToMm(start, matrix));
        strokes.Add(stroke);
        return stroke;
    }
}
