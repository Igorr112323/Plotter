using System.Windows;
using System.Windows.Media;
using GrblPilot.Handwriting.DifferentHandwriting;

namespace GrblPilot.Handwriting;

/// <summary>
/// Adapter for the 16 trajectory-based styles from Different-handwriting.
/// It emits page-space DrawingGroups; HandwritingEngine then flattens those
/// once to PenStrokes, shared by the preview and the G-code writer.
/// </summary>
internal static class DifferentHandwritingRenderer
{
    private const int VariationSeed = 12345678;
    private static readonly double FontHeightMm = TextRenderer.DefaultFontSizeMm;
    // The source hand paths use a roughly 22-unit cap height. Keep their printed
    // size comparable to the legacy 5 mm font while line pitch remains user-set.
    private const double DesignUnitsPerFontHeight = 22.0;

    internal static IReadOnlyList<HandwritingStyleOption> Styles { get; } = Array.AsReadOnly(
        new[]
        {
            new HandwritingStyleOption("pen", "Связный"),
            new HandwritingStyleOption("caveat", "Беглый"),
            new HandwritingStyleOption("marckscript", "Размашистый"),
            new HandwritingStyleOption("neucha", "Прямой"),
            new HandwritingStyleOption("badscript", "Дневник"),
            new HandwritingStyleOption("playpensans", "Округлый"),
            new HandwritingStyleOption("comforter", "Набросок"),
            new HandwritingStyleOption("yomogi", "Заметки"),
            new HandwritingStyleOption("shantellsans", "Свободный"),
            new HandwritingStyleOption("greatvibes", "Наклонный"),
            new HandwritingStyleOption("pangolin", "Скоропись"),
            new HandwritingStyleOption("amaticsc", "Узкий"),
            new HandwritingStyleOption("pacifico", "Плавный"),
            new HandwritingStyleOption("kleeone", "Мелкий"),
            new HandwritingStyleOption("comicrelief", "Быстрый"),
            new HandwritingStyleOption("hachimarupop", "Широкий")
        });

    internal sealed class Page
    {
        internal DrawingGroup Drawing { get; init; } = new();
        internal string NormalizedText { get; init; } = string.Empty;
        internal int ConsumedLength { get; init; }
        internal string? Error { get; init; }
    }

    internal static Page Build(string styleId, string text, double widthMm, double heightMm,
        double lineStepMm, double topInsetMm, double contentInsetMm,
        ImportedWordDocument? wordDocument)
    {
        string sourceText = wordDocument?.Text ?? TextRenderer.NormalizeForWriting(text);
        if (sourceText.Length == 0)
            return new Page { NormalizedText = sourceText };

        int hardPageBreak = -1;
        if (wordDocument is not null)
        {
            // A page break at offset zero is already satisfied: this text starts
            // on a fresh sheet. Later breaks end the current physical sheet.
            for (int i = 1; i < wordDocument.PageBreakBefore.Length; i++)
            {
                if (!wordDocument.PageBreakBefore[i]) continue;
                hardPageBreak = i;
                break;
            }
        }

        string sheetText = hardPageBreak >= 0 ? sourceText[..hardPageBreak] : sourceText;
        if (sheetText.Length == 0)
            sheetText = sourceText;

        Hand.Load();
        Hand? hand = Hand.All.FirstOrDefault(candidate => candidate.Id == styleId);
        if (hand is null)
            return new Page { NormalizedText = sourceText, Error = "Выбранный почерк не найден." };

        var manuscript = new Manuscript(hand, sheetText, VariationSeed, CancellationToken.None);
        List<int> rowStarts = manuscript.Wrap((widthMm - 2 * contentInsetMm)
            / (FontHeightMm / DesignUnitsPerFontHeight));
        int availableRows = rowStarts.Count - 1;

        double mmPerUnit = FontHeightMm / DesignUnitsPerFontHeight;
        double firstBaselineMm = topInsetMm + FontHeightMm;
        // Reserve room below the baseline for descenders (д, р, у, f, g, p, q, y).
        double descenderMm = 10.0 * mmPerUnit;
        double lastBaselineMm = heightMm - contentInsetMm - descenderMm;
        if (firstBaselineMm > lastBaselineMm)
            return new Page
            {
                NormalizedText = sourceText,
                Error = "Лист слишком короткий для безопасного поля текста."
            };

        int maxRows = Math.Max(1, (int)Math.Min(10000,
            Math.Floor((lastBaselineMm - firstBaselineMm) / lineStepMm) + 1));
        int rowsToDraw = Math.Min(availableRows, maxRows);
        if (rowsToDraw <= 0)
            return new Page { NormalizedText = sourceText, Error = "Не удалось разложить текст." };

        double usableWidthMm = widthMm - 2 * contentInsetMm;
        double usableWidthUnits = usableWidthMm / mmPerUnit;
        double pixelsPerMm = TextRenderer.PixelsPerMillimeter;
        double pageScale = mmPerUnit * pixelsPerMm;
        var pageDrawing = new DrawingGroup();
        ImportedParagraphAlignment[]? alignments = wordDocument?.AlignmentPerCharacter;

        for (int row = 0; row < rowsToDraw; row++)
        {
            int start = rowStarts[row];
            int end = rowStarts[row + 1];
            double rowWidth = MeasureRowWidth(manuscript, start, end);
            double leftUnits = AlignmentShift(manuscript, start, end, alignments, usableWidthUnits, rowWidth);
            double baselineMm = firstBaselineMm + row * lineStepMm;

            var rowDrawing = new DrawingGroup();
            using (DrawingContext context = rowDrawing.Open())
            {
                context.PushTransform(new MatrixTransform(new Matrix(
                    pageScale, 0, 0, pageScale,
                    contentInsetMm * pixelsPerMm,
                    baselineMm * pixelsPerMm)));
                Ink.Row(context, manuscript, start, end, leftUnits, 0, null);
                context.Pop();
            }
            pageDrawing.Children.Add(rowDrawing);
        }

        int endMark = rowStarts[rowsToDraw];
        int consumed = rowsToDraw >= availableRows
            ? sheetText.Length
            : endMark > 0
                ? manuscript.Marks[endMark - 1].SourceEnd
                : 0;
        consumed = Math.Clamp(consumed, 0, sheetText.Length);
        if (consumed == 0 && sheetText.Length > 0)
            return new Page
            {
                NormalizedText = sourceText,
                Error = "Не удалось продвинуть перенос текста на следующий лист."
            };

        return new Page
        {
            Drawing = pageDrawing,
            NormalizedText = sourceText,
            ConsumedLength = consumed
        };
    }

    private static double MeasureRowWidth(Manuscript manuscript, int start, int end)
    {
        double cursor = 0;
        double right = 0;
        for (int i = start; i < end; i++)
        {
            Mark mark = manuscript.Marks[i];
            right = Math.Max(right, cursor + Math.Max(mark.Advance, mark.Right));
            cursor += mark.Advance;
        }
        return Math.Max(cursor, right);
    }

    private static double AlignmentShift(Manuscript manuscript, int start, int end,
        ImportedParagraphAlignment[]? alignments, double availableWidth, double rowWidth)
    {
        if (alignments is null || rowWidth >= availableWidth) return 0;

        ImportedParagraphAlignment alignment = ImportedParagraphAlignment.Left;
        for (int i = start; i < end; i++)
        {
            Mark mark = manuscript.Marks[i];
            if (mark.SourceLength <= 0 || mark.SourceStart < 0 || mark.SourceStart >= alignments.Length)
                continue;
            alignment = alignments[mark.SourceStart];
            if (mark.Shape is not null || mark.Space)
                break;
        }

        double spare = availableWidth - rowWidth;
        return alignment switch
        {
            ImportedParagraphAlignment.Center => spare / 2,
            ImportedParagraphAlignment.Right => spare,
            _ => 0
        };
    }
}
