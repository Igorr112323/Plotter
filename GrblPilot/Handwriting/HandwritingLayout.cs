using System.Globalization;
using System.Text;
using System.Windows;
using System.Windows.Media;

namespace GrblPilot.Handwriting;

/// <summary>Один штрих пера: точка старта, конец и точки в миллиметрах от левого верхнего угла листа.</summary>
public sealed class PenStroke
{
    public List<Point> Points { get; } = new();
}

/// <summary>
/// Раскладывает рукописный текст по строкам листа и превращает штрихи в G-code.
/// Используется тот же шрифт Scribbler, что и в «Рукописи» (лицензия MIT),
/// но без полей: письмо начинается от левого верхнего снятого угла листа.
/// </summary>
public sealed class HandwritingLayout
{
    public const double FontSizeMm = 4.2;      // высота строчных букв
    public const double LetterSpacingMm = 0.35;
    public const double WordSpacingMm = 1.6;
    public const double PenWidthMm = 0.4;

    private readonly ScribblerFont _font = ScribblerFont.Default;

    /// <summary>Высота строки задаётся пользователем (шаг строк тетради).</summary>
    public double LineStepMm { get; init; } = 8;

    /// <summary>Сколько строк помещается на листе — считается по высоте листа.</summary>
    public int LineCount { get; init; } = 30;

    public double MarginMm { get; init; } = 0;

    /// <summary>Ширина листа — по ней делаются переносы слов.</summary>
    public double PageWidthMm { get; init; } = 210;

    /// <summary>
    /// Разложить текст. Возвращает штрихи в порядке письма: строка за строкой,
    /// слева направо. Перенос — по словам, длинные слова переносятся с дефисом.
    /// </summary>
    public List<PenStroke> Layout(string text)
    {
        var strokes = new List<PenStroke>();
        var lines = WrapText(text ?? string.Empty, out var _);

        var lineIndex = 0;
        foreach (var line in lines)
        {
            if (lineIndex >= LineCount) break;
            // Базовая линия строки: первая строка — на высоте шрифта от начала листа.
            var baselineY = MarginMm + FontSizeMm + lineIndex * LineStepMm;
            DrawLine(line, baselineY, strokes);
            lineIndex++;
        }

        return strokes;
    }

    /// <summary>Разбить текст на строки по ширине листа (без полей, «от угла»).</summary>
    public List<string> WrapText(string text, out double width)
    {
        width = PageWidthMm;
        MaxWidthMm = PageWidthMm;
        var result = new List<string>();
        foreach (var paragraph in text.Replace("\r\n", "\n").Replace('\r', '\n').Split('\n'))
        {
            if (paragraph.Trim().Length == 0)
            {
                result.Add(string.Empty);
                continue;
            }
            result.AddRange(WrapParagraph(paragraph));
        }
        return result;
    }

    private IEnumerable<string> WrapParagraph(string paragraph)
    {
        var words = paragraph.Split(' ', StringSplitOptions.RemoveEmptyEntries);
        var current = new StringBuilder();
        foreach (var word in words)
        {
            var candidate = current.Length == 0 ? word : current + " " + word;
            // ширина ограничена листом
            if (MeasureWidth(candidate) <= MaxWidthMm || current.Length == 0)
            {
                current.Clear();
                current.Append(candidate);
                continue;
            }

            yield return current.ToString();
            current.Clear();
            current.Append(word);
        }
        if (current.Length > 0) yield return current.ToString();
    }

    /// <summary>Ширина строки в миллиметрах — оценивается по метрикам шрифта.</summary>
    private double MaxWidthMm { get; set; } = double.MaxValue;

    public double MeasureWidth(string line)
    {
        var width = 0.0;
        foreach (var ch in line)
        {
            var variants = _font.GetVariants(ch);
            if (variants is { Count: > 0 })
                width += variants[0].GetAdvanceWidth(FontSizeMm * 10) / 10
                         + LetterSpacingMm;
            else if (ch == ' ')
                width += WordSpacingMm;
            else
                width += FontSizeMm * 0.5;
        }
        return width;
    }

    /// <summary>Ширина первых count символов строки — для предпросмотра.</summary>
    public double MeasurePrefix(string line, int count) => MeasureWidth(line[..Math.Min(count, line.Length)]);

    /// <summary>Уложить одну строку и получить штрихи (мм от левого верхнего угла листа).</summary>
    private void DrawLine(string line, double baselineY, List<PenStroke> strokes)
    {
        if (line.Length == 0) return;

        var draw = new DrawingGroup();
        using (var context = draw.Open())
        {
            var cursorX = 0.0;
            foreach (var ch in line)
            {
                var variants = _font.GetVariants(ch);
                if (variants is not { Count: > 0 })
                {
                    cursorX += ch == ' ' ? WordSpacingMm : FontSizeMm * 0.5;
                    continue;
                }

                var glyph = variants[0];
                var fontSize = FontSizeMm * 10; // Scribbler считает в «единицах» — 1 мм = 10
                glyph.Draw(context, cursorX * 10,
                    (baselineY - FontSizeMm) * 10,
                    fontSize, Brushes.Black, PenWidthMm * 10);
                cursorX += glyph.GetAdvanceWidth(fontSize) / 10 + LetterSpacingMm;
            }
        }

        CollectStrokes(draw, strokes);
    }

    /// <summary>Вытащить из рисунка отдельные ломаные (каждая — непрерывное движение пера).</summary>
    private static void CollectStrokes(DrawingGroup group, List<PenStroke> strokes)
    {
        foreach (var child in group.Children)
        {
            switch (child)
            {
                case DrawingGroup sub:
                    CollectStrokes(sub, strokes);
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
            var start = figure.StartPoint;
            foreach (var segment in figure.Segments)
            {
                switch (segment)
                {
                    case LineSegment line:
                        stroke ??= Start(stroke, strokes, start);
                        stroke.Points.Add(ToMm(line.Point));
                        break;
                    case PolyLineSegment poly:
                        stroke ??= Start(stroke, strokes, start);
                        foreach (var p in poly.Points) stroke.Points.Add(ToMm(p));
                        break;
                    case BezierSegment bezier:
                        stroke ??= Start(stroke, strokes, start);
                        stroke.Points.Add(ToMm(bezier.Point3));
                        break;
                    case PolyBezierSegment polyBezier:
                        stroke ??= Start(stroke, strokes, start);
                        foreach (var p in polyBezier.Points) stroke.Points.Add(ToMm(p));
                        break;
                    case QuadraticBezierSegment quadratic:
                        stroke ??= Start(stroke, strokes, start);
                        stroke.Points.Add(ToMm(quadratic.Point2));
                        break;
                    case PolyQuadraticBezierSegment polyQuadratic:
                        stroke ??= Start(stroke, strokes, start);
                        foreach (var p in polyQuadratic.Points) stroke.Points.Add(ToMm(p));
                        break;
                }
            }
        }
    }

    private static PenStroke Start(PenStroke? existing, List<PenStroke> strokes, Point start)
    {
        if (existing is not null) return existing;
        var stroke = new PenStroke();
        stroke.Points.Add(ToMm(start));
        strokes.Add(stroke);
        return stroke;
    }

    /// <summary>Scribbler рисует в «десятых долях миллиметра» — переводим в мм.</summary>
    private static Point ToMm(Point p) => new(p.X / 10.0, p.Y / 10.0);
}
