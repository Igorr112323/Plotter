using System.Windows;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using GrblPilot.Profiles;
using GrblPilot.Writing;

namespace GrblPilot.Handwriting;

/// <summary>
/// Обёртка над движком «Рукописи» (TextRenderer + Scribbler-шрифт, MIT © aizenbit).
/// Раскладка, переносы, дефисы, соединение букв, вариативность и выравнивание абзацев —
/// тот же код, что в «Рукописи». Здесь только:
///   • лист = снятый прямоугольник калибровки, без полей и отступов;
///   • страницы делятся по листам тем же механизмом, что в «Рукописи»;
///   • штрихи каждой страницы обрезаются по границе калибровки и переводятся в G-code.
/// </summary>
public sealed class HandwritingEngine
{
    /// <summary>Движок «Рукописи» считает сантиметры; калибровка — в миллиметрах.</summary>
    private const double MmPerUnit = 10.0;

    public sealed class Result
    {
        internal TextRenderer? Renderer { get; init; }
        public string? Error { get; init; }
        internal double WidthMm { get; init; }
        internal double HeightMm { get; init; }

        /// <summary>Сколько листов займёт текст.</summary>
        public int PageCount => Renderer is null ? 0 : Renderer.GetPageCount();

        /// <summary>Страница предпросмотра: тот же bitmap, что рисует «Рукопись», на белом листе.</summary>
        internal System.Drawing.Bitmap? PreviewBitmap(int index)
        {
            var page = Renderer?.GetPage(index);
            return page is null ? null : BitmapUtils.OnPaper(page);
        }

        public ImageSource? Preview(int index)
        {
            using var bitmap = PreviewBitmap(index);
            return bitmap is null ? null : BitmapUtils.ImageSourceForBitmap(bitmap);
        }

        /// <summary>Штрихи страницы для станка: только то, что целиком внутри листа.</summary>
        public List<PenStroke> StrokesFor(int index)
        {
            if (Renderer is null || index < 0 || index >= Renderer.PageDrawings.Count)
                return new List<PenStroke>();

            var strokes = ExtractStrokes(new[] { Renderer.PageDrawings[index] });
            return SheetBounds.ClipToRect(strokes, WidthMm, HeightMm);
        }
    }

    /// <summary>
    /// Текст (или импортированный документ Word с абзацами и разрывами) → страницы.
    /// Лист — прямоугольник калибровки целиком: отступы нулевые, случайного сдвига строк нет.
    /// </summary>
    internal Result Build(CalibrationProfile profile, string text, double lineStepMm,
        ImportedWordDocument? document = null)
    {
        if (document is null && text.Trim().Length == 0) return new Result();

        // Лист — фактический прямоугольник калибровки, длинная сторона горизонтально и сверху.
        if (SheetGeometry.Landscape(profile) is not { WidthMm: > 0, HeightMm: > 0 } geometry)
            return new Result { Error = "Сначала откалибруйте лист: нужны четыре угла." };

        var widthMm = geometry.WidthMm;
        var heightMm = geometry.HeightMm;

        // Шрифт и перо — как в «Рукописи»; отступов и случайного сдвига строк нет.
        var fontSizeMm = TextRenderer.DefaultFontSizeMm;
        TextRenderer.FontSizeMm = fontSizeMm;
        TextRenderer.LeftMarginRandomMm = 0.0;

        // Строк на листе столько, чтобы низ последней строки оставался внутри прямоугольника.
        var step = Math.Max(1, lineStepMm);
        var lineCount = Math.Max(1, (int)Math.Floor((heightMm - fontSizeMm) / step) + 1);

        var sheet = new Sheet
        {
            Width = widthMm / MmPerUnit,
            Height = heightMm / MmPerUnit,
            LeftMargin = 0.0,
            RightMargin = 0.0,
            FirstLineHeight = fontSizeMm / MmPerUnit,
            DistBetweenLines = step / MmPerUnit,
            LineCount = lineCount
        };
        var notebook = new List<Sheet> { sheet };

        var renderer = document is null
            ? new TextRenderer(text, notebook, true)
            : new TextRenderer(document, notebook, true);

        return new Result
        {
            Renderer = renderer,
            WidthMm = widthMm,
            HeightMm = heightMm
        };
    }

    /// <summary>
    /// Страница движка нарисована в 14.667 px на миллиметр (220×440 px на 1.5×3 см).
    /// Именно на этот масштаб делим штрихи, чтобы получить миллиметры от левого
    /// верхнего угла листа — независимо от «точек» логики движка.
    /// </summary>
    private static readonly double UnitsPerMm = TextRenderer.PixelsPerMillimeter;

    private static List<PenStroke> ExtractStrokes(IReadOnlyList<DrawingGroup> pages)
    {
        var strokes = new List<PenStroke>();
        foreach (var page in pages)
            Collect(page, Matrix.Identity, strokes);
        return strokes;
    }

    /// <summary>
    /// Обходит рисунок и переводит каждую точку тем же преобразованием, что и при отрисовке
    /// (PushTransform у глифов). Без этого штрихи остаются в сырых координатах SVG,
    /// а на экране буквы стоят правильно.
    /// </summary>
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
                        stroke.Points.Add(Pt(line.Point));
                        break;
                    case PolyLineSegment poly:
                        foreach (var p in poly.Points) stroke.Points.Add(Pt(p));
                        break;
                    case BezierSegment bezier:
                        stroke.Points.Add(Pt(bezier.Point3));
                        break;
                    case PolyBezierSegment polyBezier:
                        foreach (var p in polyBezier.Points) stroke.Points.Add(Pt(p));
                        break;
                    case QuadraticBezierSegment quad:
                        stroke.Points.Add(Pt(quad.Point2));
                        break;
                    case PolyQuadraticBezierSegment polyQuad:
                        foreach (var p in polyQuad.Points) stroke.Points.Add(Pt(p));
                        break;
                }
            }
        }

        StrokePoint Pt(Point p) => ToMm(p, matrix);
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
