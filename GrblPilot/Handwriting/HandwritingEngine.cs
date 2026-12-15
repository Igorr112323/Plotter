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
        public int Pages { get; init; }
        public string? Error { get; init; }

        /// <summary>Текст, который не влез в лист: его печатают на следующем листе.</summary>
        public string RemainingText { get; init; } = string.Empty;
        public ImportedWordDocument? RemainingDocument { get; init; }

        /// <summary>Сколько страниц занял весь текст.</summary>
        public bool FitsOnOneSheet => Pages <= 1 && RemainingText.Length == 0;

        internal double WidthMm { get; init; }
        internal double HeightMm { get; init; }

        /// <summary>Предпросмотр ровно по размеру панели: тот же лист, те же штрихи.</summary>
        public BitmapSource? RenderPreview(double widthPx, double heightPx)
        {
            if (widthPx < 20 || heightPx < 20) return Preview;
            return HandwritingEngine.RenderStrokes(Strokes, WidthMm, HeightMm, widthPx, heightPx);
        }
    }

    /// <summary>
    /// Текст → штрихи и предпросмотр. Раскладка — ровно движком «Рукописи», но
    /// всегда на один лист: станок пишет лист, останавливается, а недописанный
    /// остаток возвращается вызывающей стороне (RemainingText) для следующего листа.
    /// </summary>
    public Result Build(CalibrationProfile profile, string text, double lineStepMm,
        ImportedWordDocument? wordDocument = null)
        => BuildSheet(profile, text, lineStepMm, TopInsetMm, wordDocument);

    /// <summary>Один лист с заданным отступом сверху, мм.</summary>
    public Result BuildSheet(CalibrationProfile profile, string text, double lineStepMm,
        double topInsetMm, ImportedWordDocument? wordDocument = null)
    {
        if (text.Trim().Length == 0) return new Result();

        // Размеры берём по реальным сторонам снятого четырёхугольника, а не по
        // его осевому bounding box: при повороте/трапеции эти значения различаются.
        if (profile.Corners.Count < 4)
            return new Result { Error = "Сначала откалибруйте лист: нужны четыре угла." };

        var topLeft = profile.Corners[0];
        var topRight = profile.Corners[1];
        var bottomLeft = profile.Corners[3];
        var widthMm = Distance(topLeft.X, topLeft.Y, topRight.X, topRight.Y);
        var heightMm = Distance(topLeft.X, topLeft.Y, bottomLeft.X, bottomLeft.Y);
        if (!double.IsFinite(widthMm) || !double.IsFinite(heightMm) || widthMm < 10 || heightMm < 10)
            return new Result { Error = "Размеры калиброванного листа некорректны." };
        if (!double.IsFinite(lineStepMm) || lineStepMm <= 0
            || !double.IsFinite(topInsetMm) || topInsetMm < 0)
            return new Result { Error = "Шаг строк или верхний отступ некорректен." };
        if (wordDocument is not null && !string.Equals(wordDocument.Text, text, StringComparison.Ordinal))
            return new Result { Error = "Разметка Word не соответствует текущему тексту." };

        // Шрифт — ровно как в «Рукописи»: 5 мм на строку, ничего не увеличиваем.
        // Он изначально меньше шага строк, поэтому буквы не наезжают друг на друга
        // и не выходят за лист.
        var fontSizeMm = TextRenderer.DefaultFontSizeMm;
        TextRenderer.FontSizeMm = fontSizeMm;
        var firstLineBottomMm = topInsetMm + fontSizeMm;
        var lastAllowedGlyphBottomMm = heightMm - ContentInsetMm;
        if (firstLineBottomMm > lastAllowedGlyphBottomMm)
            return new Result { Error = "Лист слишком короткий для безопасного поля текста." };
        TextRenderer.PenWidthMm = PenWidthMm;
        // Случайный сдвиг строки вправо убран: именно он выносил строки за край.
        TextRenderer.LeftMarginRandomMm = 0.0;

        // Последняя строка должна полностью остаться на безопасной стороне рамки.
        var lines = Math.Max(1,
            (int)Math.Floor((lastAllowedGlyphBottomMm - firstLineBottomMm)
                / Math.Max(1, lineStepMm)) + 1);

        // Письмо отступает от всех сторон рамки на 3 мм: рамка внутри листа ещё
        // на 2 мм, поэтому контуры букв не касаются и не пересекают чернила рамки.
        // FirstLineHeight — низ глифа первой строки от верхнего края листа.
        var sheet = new Sheet
        {
            Width = widthMm / 10.0,
            Height = heightMm / 10.0,
            LeftMargin = ContentInsetMm / 10.0,
            RightMargin = ContentInsetMm / 10.0,
            FirstLineHeight = firstLineBottomMm / MmPerUnit,
            DistBetweenLines = lineStepMm / MmPerUnit,
            LineCount = lines
        };

        var renderer = wordDocument is null
            ? new TextRenderer(text, new List<Sheet> { sheet }, false)
            : new TextRenderer(text, new List<Sheet> { sheet }, false,
                wordDocument.AlignmentPerCharacter, wordDocument.PageBreakBefore);
        var pages = renderer.PageDrawings;
        if (pages.Count == 0)
            return new Result { Error = "Не удалось разложить текст." };

        // Печатается ровно один лист: страницы друг на друга не накладываются.
        var drawing = pages[0];
        var (strokes, fitError) = StrokeFitter.FitToSheet(
            ExtractStrokes(new[] { drawing }), widthMm, heightMm, profile.Corners,
            ContentInsetMm, GCodeWriter.MinimumWritingBoundaryDistanceMm);
        if (fitError is not null)
            return new Result { Error = fitError };

        // Preview and machine code use the same complete, fitted strokes. No glyph
        // geometry is clipped away at the page/frame edge.
        var preview = RenderStrokes(strokes, widthMm, heightMm, 620, 900);

        // Остаток текста — с того символа, который не поместился на этот лист.
        var consumed = renderer.PageConsumedLengths.Count > 0
            ? renderer.PageConsumedLengths[0]
            : 0;
        var normalized = renderer.NormalizedText;
        int remainingStart = Math.Clamp(consumed, 0, normalized.Length);
        var rawRemaining = normalized.Substring(remainingStart);
        int skippedLeadingWhitespace = rawRemaining.Length - rawRemaining.TrimStart().Length;
        var remaining = rawRemaining.Substring(skippedLeadingWhitespace);

        // Перед остатком убираем висящий дефис переноса, чтобы на следующем листе
        // слово начиналось целиком, а не с «-хвоста».
        if (remaining.StartsWith('-') && remaining.Length > 1)
        {
            remaining = remaining.Substring(1);
            skippedLeadingWhitespace++;
            int extraWhitespace = remaining.Length - remaining.TrimStart().Length;
            remaining = remaining.Substring(extraWhitespace);
            skippedLeadingWhitespace += extraWhitespace;
        }

        ImportedWordDocument? remainingDocument = null;
        if (wordDocument is not null)
        {
            int metadataStart = Math.Min(remainingStart + skippedLeadingWhitespace, wordDocument.Text.Length);
            remainingDocument = new ImportedWordDocument(remaining,
                wordDocument.AlignmentPerCharacter.Skip(metadataStart).Take(remaining.Length).ToArray(),
                wordDocument.PageBreakBefore.Skip(metadataStart).Take(remaining.Length).ToArray());
        }

        return new Result
        {
            Strokes = strokes,
            Preview = preview,
            WidthMm = widthMm,
            HeightMm = heightMm,
            Pages = 1,
            RemainingText = remaining,
            RemainingDocument = remainingDocument
        };
    }

    /// <summary>
    /// Отступ сверху, мм. Верхушки букв и «й» выходят за рамку глифа, поэтому
    /// первая строка начинается не от самого края листа, а с запасом.
    /// </summary>
    public const double TopInsetMm = 6.0;

    /// <summary>Геометрическое поле текста от листа; чернильная рамка отступает на 2 мм.</summary>
    public const double ContentInsetMm = 5.0;

    private static double Distance(double x1, double y1, double x2, double y2)
    {
        double dx = x2 - x1;
        double dy = y2 - y1;
        return Math.Sqrt(dx * dx + dy * dy);
    }

    /// <summary>
    /// Толщина штриха на экране, мм. Перо плоттера оставляет линию ~0.3 мм, поэтому
    /// в предпросмотре — та же толщина, без заливки и пятен.
    /// </summary>
    private const double PenWidthMm = 0.3;

    /// <summary>Толщина линии в предпросмотре, мм — как след пера на бумаге.</summary>
    private const double PreviewPenMm = 0.4;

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
            Collect(page, strokes);
        return strokes;
    }

    /// <summary>
    /// Обход готовой страницы движка. Каждая буква рисуется со своим
    /// <c>PushTransform</c> (масштаб глифа + сдвиг курсора), поэтому трансформации
    /// обязательно применяются — без этого все глифы «сваливаются» в левый верхний
    /// угол в своих внутренних координатах SVG и предпросмотр превращается в кашу
    /// из гигантских петель.
    /// </summary>
    private static void Collect(DrawingGroup group, List<PenStroke> strokes)
        => Collect(group, Matrix.Identity, strokes);

    private static void Collect(DrawingGroup group, Matrix parent, List<PenStroke> strokes)
    {
        var matrix = parent;
        if (group.Transform is { } transform && !transform.Value.IsIdentity)
            matrix = Matrix.Multiply(transform.Value, matrix);   // сначала глиф, потом родитель

        foreach (var child in group.Children)
        {
            switch (child)
            {
                case DrawingGroup sub:
                    Collect(sub, matrix, strokes);
                    break;
                case GeometryDrawing geometryDrawing:
                    Flatten(geometryDrawing.Geometry, matrix, strokes);
                    break;
            }
        }
    }

    private static void Flatten(Geometry geometry, Matrix matrix, List<PenStroke> strokes)
    {
        // Flatten даёт уже сглаженную геометрию в её собственных координатах;
        // дальше переводим точки в координаты страницы (пиксели растра движка).
        // SVG outlines are in local viewBox units, then scaled down to page pixels.
        // Flatten to a quarter page-pixel of error (about 0.017 mm on the sheet),
        // rather than the old 0.02 local-unit tolerance which generated thousands
        // of unresolvable G1 micro-segments and made the plotter chatter and crawl.
        var xScale = Math.Sqrt(matrix.M11 * matrix.M11 + matrix.M12 * matrix.M12);
        var yScale = Math.Sqrt(matrix.M21 * matrix.M21 + matrix.M22 * matrix.M22);
        var pageScale = Math.Max(xScale, yScale);
        var flattenTolerance = pageScale > 1e-9 ? 0.25 / pageScale : 0.1;
        var flattened = geometry.GetFlattenedPathGeometry(flattenTolerance, ToleranceType.Absolute);

        foreach (var figure in flattened.Figures)
        {
            PenStroke? stroke = null;
            stroke ??= Start(Pt(figure.StartPoint), strokes);
            foreach (var segment in figure.Segments)
            {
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

        // Пиксели растра движка → миллиметры от левого верхнего угла листа.
        StrokePoint Pt(Point p)
        {
            Point page = matrix.IsIdentity ? p : matrix.Transform(p);
            return new StrokePoint(page.X / UnitsPerMm, page.Y / UnitsPerMm);
        }
    }

    private static PenStroke Start(StrokePoint start, List<PenStroke> strokes)
    {
        var stroke = new PenStroke();
        stroke.Points.Add(start);
        strokes.Add(stroke);
        return stroke;
    }

    /// <summary>
    /// Предпросмотр по штрихам в миллиметрах: ровно то, что пойдёт в G-code.
    /// Ничего «красивее» движка не рисуем — один в один с тем, что напишет перо.
    /// </summary>
    private static BitmapSource RenderStrokes(IReadOnlyList<PenStroke> strokes,
        double widthMm, double heightMm, double maxWidthPx, double maxHeightPx)
    {
        var pxPerMm = Math.Min(maxWidthPx / widthMm, maxHeightPx / heightMm);
        if (pxPerMm <= 0 || double.IsNaN(pxPerMm) || double.IsInfinity(pxPerMm)) pxPerMm = 3.2;

        var pixelWidth = Math.Max(1, (int)Math.Round(widthMm * pxPerMm));
        var pixelHeight = Math.Max(1, (int)Math.Round(heightMm * pxPerMm));

        var ink = new SolidColorBrush(Color.FromRgb(0x1F, 0x7A, 0xC8));
        ink.Freeze();
        var pen = new Pen(ink, Math.Max(1.0, PreviewPenMm * pxPerMm))
        {
            StartLineCap = PenLineCap.Round,
            EndLineCap = PenLineCap.Round,
            LineJoin = PenLineJoin.Round
        };
        pen.Freeze();

        var visual = new DrawingVisual();
        using (var ctx = visual.RenderOpen())
        {
            ctx.DrawRectangle(Brushes.White, null, new Rect(0, 0, pixelWidth, pixelHeight));
            ctx.PushClip(new RectangleGeometry(new Rect(0, 0, pixelWidth, pixelHeight)));
            foreach (var stroke in strokes)
            {
                if (stroke.Points.Count < 2) continue;
                var figure = new PathFigure
                {
                    StartPoint = new Point(stroke.Points[0].X * pxPerMm, stroke.Points[0].Y * pxPerMm),
                    IsClosed = false
                };
                var poly = new PolyLineSegment();
                for (var i = 1; i < stroke.Points.Count; i++)
                    poly.Points.Add(new Point(stroke.Points[i].X * pxPerMm, stroke.Points[i].Y * pxPerMm));
                figure.Segments.Add(poly);
                var geometry = new PathGeometry();
                geometry.Figures.Add(figure);
                ctx.DrawGeometry(null, pen, geometry);
            }
            ctx.Pop();
        }

        var bitmap = new RenderTargetBitmap(
            pixelWidth, pixelHeight, 96, 96, PixelFormats.Pbgra32);
        bitmap.Render(visual);
        bitmap.Freeze();
        return bitmap;
    }
}
