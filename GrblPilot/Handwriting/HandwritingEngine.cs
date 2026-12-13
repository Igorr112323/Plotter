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
        // Поля обнулены: письмо начинается от левого верхнего снятого угла.
        // Первая строка сдвинута вниз на высоту шрифта, чтобы верх букв не вылезал
        // за границу листа; дальше строки идут с шагом из калибровки.
        var sheet = new Sheet
        {
            Width = widthMm / 10.0,
            Height = heightMm / 10.0,
            LeftMargin = 0.0,
            RightMargin = 0.0,
            FirstLineHeight = FontSizeMm / 10.0,
            DistBetweenLines = lineStepMm / 10.0,
            LineCount = Math.Max(1,
                (int)Math.Floor((heightMm - FontSizeMm) / Math.Max(1, lineStepMm)))
        };

        var renderer = new TextRenderer(text, new List<Sheet> { sheet }, false);
        var pages = renderer.PageDrawings;
        if (pages.Count == 0) return new Result { Error = "Не удалось разложить текст." };

        var strokes = Clamp(ExtractStrokes(pages), widthMm, heightMm);
        var preview = RenderPreview(pages[0], widthMm, heightMm);

        return new Result
        {
            Strokes = strokes,
            Preview = preview,
            Pages = pages.Count
        };
    }

    /// <summary>
    /// Жёсткая страховка: ни одна точка не выходит за снятые границы листа.
    /// Если движок что-то поставил за край, точка прижимается к краю, а не уходит
    /// за калибровку. Пустые после прижатия штрихи отбрасываются.
    /// </summary>
    private static List<PenStroke> Clamp(List<PenStroke> strokes, double widthMm, double heightMm)
    {
        var result = new List<PenStroke>(strokes.Count);
        foreach (var stroke in strokes)
        {
            var clamped = new PenStroke();
            foreach (var p in stroke.Points)
            {
                clamped.Points.Add(new StrokePoint(
                    Math.Clamp(p.X, 0, widthMm),
                    Math.Clamp(p.Y, 0, heightMm)));
            }
            if (clamped.Points.Count > 0) result.Add(clamped);
        }
        return result;
    }

    /// <summary>
    /// Одна единица рисунка движка — «десятая доля миллиметра» (dotsPerMillimeter = 11).
    /// Переводим штрихи в миллиметры от левого верхнего угла листа.
    /// </summary>
    /// <summary>Высота шрифта в миллиметрах: у Scribbler 5 мм на строку.</summary>
    private const double FontSizeMm = 5.0;

    private const double UnitsPerMm = 11.0;

    private static List<PenStroke> ExtractStrokes(IReadOnlyList<DrawingGroup> pages)
    {
        var strokes = new List<PenStroke>();
        foreach (var page in pages)
            Collect(page, strokes);
        return strokes;
    }

    private static void Collect(DrawingGroup group, List<PenStroke> strokes)
    {
        foreach (var child in group.Children)
        {
            switch (child)
            {
                case DrawingGroup sub:
                    Collect(sub, strokes);
                    break;
                case GeometryDrawing geometryDrawing:
                    Flatten(geometryDrawing.Geometry, strokes);
                    break;
            }
        }
    }

    private static void Flatten(Geometry geometry, List<PenStroke> strokes)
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

        StrokePoint Pt(Point p) => new(p.X / UnitsPerMm, p.Y / UnitsPerMm);
    }

    private static PenStroke Start(Point start, List<PenStroke> strokes)
    {
        var stroke = new PenStroke();
        stroke.Points.Add(new StrokePoint(start.X / UnitsPerMm, start.Y / UnitsPerMm));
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
        var scale = pxPerMm / UnitsPerMm;

        var visual = new DrawingVisual();
        using (var ctx = visual.RenderOpen())
        {
            ctx.DrawRectangle(Brushes.White, null,
                new Rect(0, 0, widthMm * pxPerMm, heightMm * pxPerMm));
            // Клип по листу: всё, что вылезло за границы калибровки, в предпросмотре
            // не рисуется — сразу видно, если текст не влезает.
            ctx.PushClip(new RectangleGeometry(new Rect(0, 0, widthMm * pxPerMm, heightMm * pxPerMm)));
            ctx.PushTransform(new ScaleTransform(scale, scale));
            ctx.DrawDrawing(page);
            ctx.Pop();
            ctx.Pop();
        }

        var bitmap = new RenderTargetBitmap(
            (int)(widthMm * pxPerMm), (int)(heightMm * pxPerMm), 96, 96, PixelFormats.Pbgra32);
        bitmap.Render(visual);
        bitmap.Freeze();
        return bitmap;
    }
}
