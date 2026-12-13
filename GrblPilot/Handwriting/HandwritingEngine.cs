using System.Windows;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using GrblPilot.Profiles;
using GrblPilot.Writing;

namespace GrblPilot.Handwriting;

/// <summary>
/// Обёртка над движком «Рукописи» (TextRenderer + Scribbler-шрифт, MIT © aizenbit).
/// Движок накладывает текст на страницу так, как в исходной программе — с её
/// переносами, дефисами, соединением букв и вариантностью; здесь только:
///   • размер страницы берётся из калибровки (никаких полей),
///   • шаг строк задаётся профилем,
///   • из готовых страниц вытаскиваются штрихи и переводятся в G-code.
/// </summary>
public sealed class HandwritingEngine
{
    /// <summary>Движок «Рукописи» считает сантиметры; калибровка — в миллиметрах.</summary>
    private const double MmPerUnit = 10.0;

    public sealed class Result
    {
        public List<PenStroke> Strokes { get; init; } = new();
        public BitmapSource? Preview { get; init; }
        public int LineCount => 0;
        public int Pages { get; init; }
        public string? Error { get; init; }
    }

    /// <summary>Текст → штрихи и предпросмотр, ровно движком «Рукописи».</summary>
    public Result Build(CalibrationProfile profile, string text, double lineStepMm)
    {
        if (text.Trim().Length == 0) return new Result();

        var widthMm = profile.WidthMm ?? 210;
        var heightMm = profile.HeightMm ?? 297;

        // Лист описывается в тех же единицах, что и в «Рукописи» (см), но без полей:
        // письмо начинается от левого верхнего снятого угла.
        var sheet = new Sheet
        {
            Width = widthMm / 10.0,
            Height = heightMm / 10.0,
            LeftMargin = 0.0,
            RightMargin = 0.0,
            FirstLineHeight = 0.0,
            DistBetweenLines = lineStepMm / 10.0,
            LineCount = Math.Max(1,
                (int)Math.Floor((heightMm / 10.0) / Math.Max(0.1, lineStepMm / 10.0)))
        };

        var renderer = new TextRenderer(text, new List<Sheet> { sheet }, false);
        var pages = renderer.PageDrawings;
        if (pages.Count == 0) return new Result { Error = "Не удалось разложить текст." };

        var strokes = ExtractStrokes(pages);
        var preview = RenderPreview(pages[0], widthMm, heightMm);

        return new Result
        {
            Strokes = strokes,
            Preview = preview,
            Pages = pages.Count
        };
    }

    /// <summary>
    /// Штрихи из рисунка страницы. DrawingGroup движка уже в «пиксельных» координатах
    /// (dotsPerMillimeter = 300 dpi / 25.4 около 11.8), переводим в миллиметры.
    /// </summary>
    private static List<PenStroke> ExtractStrokes(IReadOnlyList<DrawingGroup> pages)
    {
        const int scribblerDpi = 300;
        var dotsPerMillimeter = (int)(scribblerDpi / 25.4);
        var strokes = new List<PenStroke>();
        foreach (var page in pages)
            Collect(page, dotsPerMillimeter, strokes);
        return strokes;
    }

    private static void Collect(DrawingGroup group, int dotsPerMm, List<PenStroke> strokes)
    {
        foreach (var child in group.Children)
        {
            switch (child)
            {
                case DrawingGroup sub:
                    Collect(sub, dotsPerMm, strokes);
                    break;
                case GeometryDrawing geometryDrawing:
                    Flatten(geometryDrawing.Geometry, dotsPerMm, strokes);
                    break;
            }
        }
    }

    private static void Flatten(Geometry geometry, int dotsPerMm, List<PenStroke> strokes)
    {
        var flattened = geometry.GetFlattenedPathGeometry(0.02, ToleranceType.Absolute);
        foreach (var figure in flattened.Figures)
        {
            PenStroke? stroke = null;
            foreach (var segment in figure.Segments)
            {
                stroke ??= Start(figure.StartPoint, strokes);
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

        StrokePoint Pt(Point p) => new(p.X / dotsPerMm, p.Y / dotsPerMm);
    }

    private static PenStroke Start(Point start, List<PenStroke> strokes)
    {
        var stroke = new PenStroke();
        stroke.Points.Add(new StrokePoint(start.X / (300 / 25.4), start.Y / (300 / 25.4)));
        strokes.Add(stroke);
        return stroke;
    }

    /// <summary>
    /// Предпросмотр: та же страница, что нарисует движок (те же штрихи, те же переносы),
    /// отмасштабированная в пиксели окна.
    /// </summary>
    private static BitmapSource RenderPreview(DrawingGroup page, double widthMm, double heightMm)
    {
        const double pxPerMm = 3.2;
        const int dotsPerMm = 300 / 25;   // 11 — как в движке (int 300/25.4)
        var scale = pxPerMm / dotsPerMm;

        var visual = new DrawingVisual();
        using (var ctx = visual.RenderOpen())
        {
            ctx.DrawRectangle(Brushes.White, null,
                new Rect(0, 0, widthMm * pxPerMm, heightMm * pxPerMm));
            ctx.PushTransform(new ScaleTransform(scale, scale));
            ctx.DrawDrawing(page);
            ctx.Pop();
        }

        var bitmap = new RenderTargetBitmap(
            (int)(widthMm * pxPerMm), (int)(heightMm * pxPerMm), 96, 96, PixelFormats.Pbgra32);
        bitmap.Render(visual);
        bitmap.Freeze();
        return bitmap;
    }
}
