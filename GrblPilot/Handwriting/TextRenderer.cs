using System;
using System.Collections.Generic;
using System.Drawing.Imaging;
using System.Globalization;
using System.Linq;
using System.Runtime.InteropServices;
using System.Text;
using System.Text.RegularExpressions;
using System.Windows;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using Bitmap = System.Drawing.Bitmap;
using WpfColor = System.Windows.Media.Color;
using Rectangle = System.Drawing.Rectangle;
using BitmapData = System.Drawing.Imaging.BitmapData;
using ImageLockMode = System.Drawing.Imaging.ImageLockMode;
using PixelFormat32 = System.Drawing.Imaging.PixelFormat;
using WpfPoint = System.Windows.Point;

namespace GrblPilot.Handwriting
{
    /// <summary>
    /// C# port of Scribbler's SvgView text-placement pipeline. SVG outlines and
    /// metrics are read from Scribbler's original DefaultFont.ini and SVG files;
    /// cursor movement, wrapping, hyphenation, seeded variation, and connections
    /// follow svgview.cpp.
    /// </summary>
    /// <summary>Плотность растра, в котором «Рукопись» считала страницы: 220×440 px на 1.5×3 см.</summary>
    internal static class FontMetrics
    {
        public const int ImagePixelW = 220;
        public const int ImagePixelH = 440;
        public const double ImageCmW = 1.5;
        public const double ImageCmH = 3.0;
        public const double PixelsPerCmH = ImagePixelW / ImageCmW;
        public const double PixelsPerCmV = ImagePixelH / ImageCmH;
    }

    public class TextRenderer
    {
        private sealed class GlyphPlacement
        {
            public char Character;
            public ScribblerGlyph Glyph;
            public double CursorX;
            public double CursorY;
            public double AdvanceWidth;
            public double FullWidth;
            public bool IsTextSymbol;
            public ImportedParagraphAlignment Alignment;
            public bool IsActive = true;
        }

        private sealed class PageRenderResult
        {
            public DrawingGroup Drawing;
            public int Consumed;
        }

        private sealed class PageState
        {
            public string Text;
            public QtRandom Random;
            public ImportedParagraphAlignment[]? CharacterAlignments;
            public bool[]? PageBreaksBefore;
            public int SourceOffset;
            public double InitialCursorY;
            public readonly List<GlyphPlacement> PlacedSymbols = new List<GlyphPlacement>();
            public readonly List<List<GlyphPlacement>> StoredWordItems = new List<List<GlyphPlacement>>();

            public double BaseLeftMargin;
            public double CurrentLeftMargin;
            public double RightMargin;
            public double CursorX;
            public double CursorY;
            public double PreviousSymbolCursorX;
            public double PreviousSymbolCursorY;
            public double PreviousSymbolWidth;
            public double CurrentLetterSpacing;
            public double FontHeight;
            public double LineStep;
            public double BottomY;
            public int ItemsToRemove;
            public int ProcessedCharacters;

            public ImportedParagraphAlignment GetAlignment(int localTextIndex)
            {
                int documentIndex = SourceOffset + localTextIndex;
                return CharacterAlignments != null
                    && documentIndex >= 0
                    && documentIndex < CharacterAlignments.Length
                    ? CharacterAlignments[documentIndex]
                    : ImportedParagraphAlignment.Left;
            }

            public bool HasPageBreakBefore(int localTextIndex)
            {
                int documentIndex = SourceOffset + localTextIndex;
                return PageBreaksBefore != null
                    && documentIndex >= 0
                    && documentIndex < PageBreaksBefore.Length
                    && PageBreaksBefore[documentIndex];
            }
        }

        /// <summary>
        /// Qt 5.7's Windows qrand() delegates to the Windows C runtime rand().
        /// MinGW's Windows runtime uses the same 15-bit MSVCRT sequence.
        /// </summary>
        private sealed class QtRandom
        {
            private uint state;

            public QtRandom(uint seed)
            {
                state = seed;
            }

            public int Next()
            {
                unchecked
                {
                    state = state * 214013u + 2531011u;
                }
                return (int)((state >> 16) & 0x7fffu);
            }
        }

        // Scribbler v1.1.1 Settings.ini defaults.
        /// <summary>Высота строки по умолчанию, мм (Scribbler v1.1.1).</summary>
        private const double defaultFontSizeMm = 5.0;
        // Narrower spacing lets this single-line font read as joined cursive even
        // without unsafe straight connector lines between glyphs.
        private const double letterSpacingMm = 0.2;
        // Make a word boundary unmistakable at this font's 5 mm line height.
        private const double wordSpacingMm = 5.0;
        /// <summary>
        /// Толщина штриха, мм. Это не только вид линий: перекрывающиеся штрихи
        /// в предпросмотре закрашиваются, а в G-code пера нет. Для плоттера берём
        /// тонкое перо, чтобы предпросмотр и лист совпадали один в один.
        /// </summary>
        public static double PenWidthMm { get; set; } = 0.5;
        /// <summary>
        /// Случайный сдвиг строки вправо, мм. В «Рукописи» строки гуляли на ±2 мм,
        /// от этого же края они и вылезали за лист. Для плоттера сдвиг выключен.
        /// </summary>
        public static double LeftMarginRandomMm { get; set; }
        private const double symbolJumpRandomMm = 0.3;
        private const double letterSpacingRandomMm = 0.1;
        private const int spacesInTab = 4;
        private const int scribblerDpi = 300;
        private const int dotsPerMillimeter = (int)(scribblerDpi / 25.4); // SvgView stores dpmm as int.
        private const int randomSeed = 12345678;
        private static bool leftMarginRandomEnabled => LeftMarginRandomMm > 0.0;
        // Disable per-glyph baseline/spacing jitter for predictable plotter joins.
        private const bool symbolJumpRandomEnabled = false;
        private const bool letterSpacingRandomEnabled = false;
        private const bool wordWrapEnabled = true;
        private const bool hyphenateWords = true;
        // Join nearby glyph anchors with a smooth forward curve, not a straight
        // line through the letter bodies. Spaces and line breaks split word groups.
        private const bool connectLetters = true;

        /// <summary>Высота строки по умолчанию, мм — такая же, как в «Рукописи».</summary>
        public static double DefaultFontSizeMm => defaultFontSizeMm;

        /// <summary>Высота строки, мм. Меняется из настроек плоттера.</summary>
        public static double FontSizeMm { get; set; } = defaultFontSizeMm;

        private static double fontSizeMm => FontSizeMm;
        private static double fontSizeCm => fontSizeMm / 10.0;
        private static double penWidthLogical => PenWidthMm * dotsPerMillimeter;
        private static double connectorWidthLogical => (int)(PenWidthMm * dotsPerMillimeter);
        // Как в «Рукописи»: логика считается в «точках» (11 на мм), а страница
        // рисуется в растр 220×440 px на 1.5×3 см, то есть в 14.667 px/мм.
        // Program.cs берёт из этого же масштаба штрихи, поэтому размеры совпадают.
        private static readonly double bitmapPixelsPerMillimeterX = FontMetrics.PixelsPerCmH / 10.0;
        private static readonly double bitmapPixelsPerMillimeterY = FontMetrics.PixelsPerCmV / 10.0;

        /// <summary>Пикселей растра страницы на миллиметр листа.</summary>
        public static double PixelsPerMillimeter => bitmapPixelsPerMillimeterX;
        private static readonly Brush inkBrush = new SolidColorBrush(WpfColor.FromRgb(0, 151, 255));
        private static readonly Regex nonLetterPattern = new Regex(@"[^\p{L}]", RegexOptions.Compiled);
        private static readonly Regex[] hyphenationRules = CreateHyphenationRules();

        private readonly string text;
        private readonly ImportedParagraphAlignment[]? characterAlignments;
        private readonly bool[]? pageBreaksBefore;
        private readonly List<Sheet> notebook;
        private readonly List<Sheet> sheetTemplates;
        private readonly bool autoGeneratePages;
        private readonly List<Bitmap> renderedText = new List<Bitmap>();
        private readonly List<DrawingGroup> pageDrawings = new List<DrawingGroup>();
        private readonly List<int> pageConsumedLengths = new List<int>();
        private bool done;

        /// <summary>
        /// Creates a renderer from the original input string. New UI callers should
        /// use this overload rather than TextConverter, which adds syllable markers
        /// that are not part of Scribbler's input stream. Single Enter breaks are
        /// soft-wrapped as spaces; blank lines remain explicit paragraph breaks.
        /// </summary>
        /// <summary>Рисунки страниц: из них программа вытаскивает штрихи для G-code.</summary>
        public IReadOnlyList<DrawingGroup> PageDrawings
        {
            get
            {
                Render();
                return pageDrawings;
            }
        }

        /// <summary>Текст после нормализации: по нему считается остаток после листа.</summary>
        public string NormalizedText => text;

        /// <summary>Сколько символов текста забрала каждая страница.</summary>
        public IReadOnlyList<int> PageConsumedLengths
        {
            get
            {
                Render();
                return pageConsumedLengths;
            }
        }

        /// <summary>Листы, по которым шла раскладка (размеры в сантиметрах).</summary>
        public IReadOnlyList<Sheet> Sheets
        {
            get
            {
                Render();
                return notebook;
            }
        }

        public TextRenderer(string text, List<Sheet> notebook, bool autoGeneratePages)
            : this(NormalizeAndTrimText(text), notebook, autoGeneratePages, null, null, true)
        {
        }

        /// <summary>Render Word text with its paragraph alignment and hard page breaks preserved.</summary>
        public TextRenderer(string text, List<Sheet> notebook, bool autoGeneratePages,
            ImportedParagraphAlignment[] characterAlignments, bool[] pageBreaksBefore)
            : this(text ?? string.Empty, notebook, autoGeneratePages,
                characterAlignments, pageBreaksBefore, true)
        {
        }

        private TextRenderer(string normalizedText, List<Sheet> notebook,
            bool autoGeneratePages, ImportedParagraphAlignment[]? characterAlignments,
            bool[]? pageBreaksBefore, bool inputIsNormalized)
        {
            _ = inputIsNormalized; // Distinguishes the raw imported-text overload from normalized plain input.
            text = normalizedText ?? string.Empty;
            this.characterAlignments = characterAlignments;
            this.pageBreaksBefore = pageBreaksBefore;
            this.autoGeneratePages = autoGeneratePages;

            if (autoGeneratePages)
            {
                if (notebook == null || notebook.Count == 0)
                    throw new ArgumentException("At least one page template is required.", "notebook");

                sheetTemplates = notebook.Select(sheet => sheet.Copy()).ToList();
                this.notebook = new List<Sheet>();
            }
            else
            {
                this.notebook = notebook ?? new List<Sheet>();
                sheetTemplates = null;
            }
        }

        private static string NormalizeAndTrimText(string source)
        {
            string normalized = (source ?? string.Empty).Replace("\r\n", "\n").Replace('\r', '\n');
            normalized = ReflowSingleLineBreaks(normalized);

            int end = normalized.Length;
            while (end > 0 && char.IsWhiteSpace(normalized[end - 1]))
                end--;
            return end == normalized.Length ? normalized : normalized.Substring(0, end);
        }

        /// <summary>Нормализация ввода для всех вариантов почерка одинакова.</summary>
        internal static string NormalizeForWriting(string source) => NormalizeAndTrimText(source);

        private static string ReflowSingleLineBreaks(string value)
        {
            var result = new StringBuilder(value.Length);
            for (int position = 0; position < value.Length;)
            {
                if (value[position] != '\n')
                {
                    result.Append(value[position++]);
                    continue;
                }

                int lineBreakStart = position;
                while (position < value.Length && value[position] == '\n')
                    position++;
                int lineBreakCount = position - lineBreakStart;

                while (result.Length > 0
                    && (result[result.Length - 1] == ' ' || result[result.Length - 1] == '\t'))
                    result.Length--;
                while (position < value.Length && (value[position] == ' ' || value[position] == '\t'))
                    position++;

                if (lineBreakCount == 1)
                {
                    if (result.Length > 0 && position < value.Length)
                        result.Append(' ');
                }
                else
                {
                    // Keep empty-line paragraph breaks, but don't preserve indentation
                    // spaces that would otherwise create uneven word gaps.
                    result.Append('\n', lineBreakCount);
                }
            }

            return result.ToString();
        }

        private static Regex[] CreateHyphenationRules()
        {
            const string allRussianLetters = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
            const string vowels = "аеёиоуыэюя";
            const string consonants = "бвгджзклмнпрстфхцчшщ";
            const string sonorants = "йъь";

            return new Regex[]
            {
                new Regex("([" + allRussianLetters + "][" + sonorants + "])(["
                    + allRussianLetters + "][" + allRussianLetters + "])", RegexOptions.Compiled),
                new Regex("([" + allRussianLetters + "][" + vowels + "])(["
                    + vowels + "][" + allRussianLetters + "])", RegexOptions.Compiled),
                new Regex("([" + vowels + "][" + consonants + "])(["
                    + consonants + "][" + vowels + "])", RegexOptions.Compiled),
                new Regex("([" + consonants + "][" + vowels + "])(["
                    + consonants + "][" + vowels + "])", RegexOptions.Compiled),
                new Regex("([" + vowels + "][" + consonants + "])(["
                    + consonants + "][" + consonants + "][" + vowels + "])", RegexOptions.Compiled),
                new Regex("([" + vowels + "][" + consonants + "][" + consonants + "])(["
                    + consonants + "][" + consonants + "][" + vowels + "])", RegexOptions.Compiled)
            };
        }

        private void Render()
        {
            if (done)
                return;
            done = true;

            if (!autoGeneratePages)
                CreateSheetImages();

            if (text.Length == 0)
            {
                RenderPages();
                return;
            }

            ScribblerFont font = ScribblerFont.Default;
            int sourcePosition = 0;
            int sheetNumber = 0;

            while (sourcePosition < text.Length)
            {
                if (!autoGeneratePages && sheetNumber >= notebook.Count)
                    break;

                if (autoGeneratePages)
                    EnsureSheetImage(sheetNumber);

                PageRenderResult page = RenderTextOnSheet(
                    text.Substring(sourcePosition), sourcePosition, font, notebook[sheetNumber]);
                pageDrawings[sheetNumber].Children.Add(page.Drawing);
                pageConsumedLengths.Add(page.Consumed);
                sourcePosition += page.Consumed;
                sheetNumber++;

                // SvgView stops if it cannot consume even the first character. Avoid
                // manufacturing an unbounded sequence of identical empty pages.
                if (page.Consumed <= 0)
                    break;
            }

            RenderPages();
        }

        private void CreateSheetImages()
        {
            foreach (Sheet sheet in notebook)
            {
                renderedText.Add(null);
                pageDrawings.Add(new DrawingGroup());
            }
        }

        private void EnsureSheetImage(int sheetNumber)
        {
            while (notebook.Count <= sheetNumber)
            {
                Sheet sheet = sheetTemplates[notebook.Count % sheetTemplates.Count].Copy();
                notebook.Add(sheet);
                renderedText.Add(null);
                pageDrawings.Add(new DrawingGroup());
            }
        }

        private void RenderPages()
        {
            for (int i = 0; i < notebook.Count; i++)
                renderedText[i] = CreateSheetImage(notebook[i], pageDrawings[i]);
        }

        private PageRenderResult RenderTextOnSheet(
            string pageText, int sourceOffset, ScribblerFont font, Sheet sheet)
        {
            if (sheet == null)
                throw new ArgumentNullException("sheet");
            if (sheet.Width <= 0.0 || sheet.Height <= 0.0)
                throw new ArgumentException("The page dimensions must be positive.", "sheet");

            double fontHeight = fontSizeMm * dotsPerMillimeter;
            double lineStep = sheet.DistBetweenLines * 10.0 * dotsPerMillimeter;
            if (lineStep <= 0.0)
                lineStep = (fontSizeMm + 5.0) * dotsPerMillimeter;

            double initialCursorY = (sheet.FirstLineHeight - fontSizeCm)
                * 10.0 * dotsPerMillimeter;
            int lineCount = Math.Max(1, sheet.LineCount);
            double bottomY = initialCursorY + fontHeight + (lineCount - 1) * lineStep;

            var state = new PageState
            {
                Text = pageText,
                CharacterAlignments = characterAlignments,
                PageBreaksBefore = pageBreaksBefore,
                SourceOffset = sourceOffset,
                InitialCursorY = initialCursorY,
                Random = new QtRandom((uint)randomSeed),
                BaseLeftMargin = sheet.LeftMargin * 10.0 * dotsPerMillimeter,
                RightMargin = (sheet.Width - sheet.RightMargin) * 10.0 * dotsPerMillimeter,
                FontHeight = fontHeight,
                LineStep = lineStep,
                BottomY = bottomY
            };
            state.StoredWordItems.Add(new List<GlyphPlacement>());

            // SvgView::prepareSceneToRender() seeds qrand(), randomizes the first
            // margin, and points the initial cursor at the first text line.
            RandomizeMargins(state);
            state.CursorX = state.CurrentLeftMargin;
            state.CursorY = initialCursorY;

            for (int currentSymbolNumber = 0; currentSymbolNumber < pageText.Length; currentSymbolNumber++)
            {
                // Imported hard page breaks stop immediately before the next glyph.
                // A break at the first character of a page is already satisfied.
                if (currentSymbolNumber > 0 && state.HasPageBreakBefore(currentSymbolNumber))
                    break;

                char symbol = pageText[currentSymbolNumber];
                RandomizeLetterSpacing(state);

                IList<ScribblerGlyph> variants = font.GetVariants(symbol);
                if (variants == null || variants.Count == 0)
                {
                    ProcessUnknownSymbol(state, symbol);
                    state.ProcessedCharacters++;

                    if (state.CursorX > state.RightMargin
                        - (fontSizeMm + state.CurrentLetterSpacing) * dotsPerMillimeter)
                    {
                        CursorToNewLine(state);
                        AddEmptyWord(state);
                    }

                    if (state.CursorY > state.BottomY - state.FontHeight)
                        break;

                    continue;
                }

                // SvgView chooses a variant before attempting to wrap the current
                // symbol, and consumes a random value even when wrapping moves it.
                int selectedVariant = state.Random.Next() % variants.Count;
                ScribblerGlyph glyph = variants[selectedVariant];
                if (symbol == 'П')
                {
                    // The seeded random choice selected UP_П.svg, whose wide flourishes
                    // make the initial capital look like a tangle. Use the clearer
                    // handwritten UP_П_3.svg variant shown in the requested reference.
                    for (int variantIndex = 0; variantIndex < variants.Count; variantIndex++)
                    {
                        if (string.Equals(variants[variantIndex].Name, "UP_П_3.svg", StringComparison.Ordinal))
                        {
                            glyph = variants[variantIndex];
                            break;
                        }
                    }
                }
                double symbolWidth = glyph.GetAdvanceWidth(state.FontHeight);
                PreventGoingBeyondRightMargin(state, symbolWidth, currentSymbolNumber, font);

                if (state.CursorY > state.BottomY - state.FontHeight)
                    break;

                double symbolJitter = GetSymbolPositionJitter(state);
                GlyphPlacement placement = CreatePlacement(symbol, glyph,
                    state.CursorX, state.CursorY + symbolJitter, state.FontHeight, true);
                placement.Alignment = state.GetAlignment(currentSymbolNumber);
                state.PlacedSymbols.Add(placement);

                state.PreviousSymbolCursorX = state.CursorX;
                state.PreviousSymbolCursorY = state.CursorY;
                state.PreviousSymbolWidth = symbolWidth;
                state.CursorX += symbolWidth + state.CurrentLetterSpacing * dotsPerMillimeter;
                state.ProcessedCharacters++;

                if (IsUnicodeLetter(symbol))
                    state.StoredWordItems[state.StoredWordItems.Count - 1].Add(placement);
                else
                    AddEmptyWord(state);
            }

            RemoveLastSymbols(state);
            AlignParagraphLines(state);
            int consumed = Math.Max(0, state.ProcessedCharacters - state.ItemsToRemove);
            DrawingGroup drawing = DrawPage(state);
            return new PageRenderResult { Drawing = drawing, Consumed = consumed };
        }

        private static GlyphPlacement CreatePlacement(char character, ScribblerGlyph glyph,
            double cursorX, double cursorY, double fontHeight, bool isTextSymbol)
        {
            double advance = glyph.GetAdvanceWidth(fontHeight);
            double fullWidth = glyph.Bounds.Width > 0.0 ? advance / glyph.Bounds.Width : 0.0;
            return new GlyphPlacement
            {
                Character = character,
                Glyph = glyph,
                CursorX = cursorX,
                CursorY = cursorY,
                AdvanceWidth = advance,
                FullWidth = fullWidth,
                IsTextSymbol = isTextSymbol
            };
        }

        private static void ProcessUnknownSymbol(PageState state, char symbol)
        {
            switch (symbol)
            {
                case '\t':
                    state.CursorX += wordSpacingMm * dotsPerMillimeter * spacesInTab
                        - state.CurrentLetterSpacing * dotsPerMillimeter;
                    break;
                case '\n':
                    CursorToNewLine(state);
                    break;
                case ' ':
                    state.CursorX += (wordSpacingMm - state.CurrentLetterSpacing) * dotsPerMillimeter;
                    break;
                default:
                    state.CursorX += (fontSizeMm + state.CurrentLetterSpacing) * dotsPerMillimeter;
                    break;
            }

            AddEmptyWord(state);
        }

        private static void PreventGoingBeyondRightMargin(PageState state, double symbolWidth,
            int currentSymbolIndex, ScribblerFont font)
        {
            if (state.CursorX <= state.RightMargin - symbolWidth)
                return;

            bool hyphenateHappened = Hyphenate(state, currentSymbolIndex, font);
            bool wrapWordHappened = false;
            if (!hyphenateHappened)
                wrapWordHappened = WrapWords(state, currentSymbolIndex);

            if (!hyphenateHappened && !wrapWordHappened
                && !IsUnicodePunctuation(state.Text[currentSymbolIndex]))
            {
                CursorToNewLine(state);
                AddEmptyWord(state);
            }
        }

        private static bool WrapWords(PageState state, int currentSymbolIndex)
        {
            int previousSymbolIndex = currentSymbolIndex - 1;
            if (!wordWrapEnabled
                || previousSymbolIndex < 0 || previousSymbolIndex >= state.Text.Length
                || !(IsUnicodeLetterOrNumber(state.Text[currentSymbolIndex])
                    || IsUnicodePunctuation(state.Text[currentSymbolIndex]))
                || !(IsUnicodeLetterOrNumber(state.Text[previousSymbolIndex])
                    || IsUnicodePunctuation(state.Text[previousSymbolIndex])))
                return false;

            int lastNonLetter = FindLastNonLetter(state.Text, currentSymbolIndex);
            int symbolsToWrap = currentSymbolIndex - lastNonLetter - 1;
            if (!WrapLastSymbols(state, symbolsToWrap))
                return false;

            state.CursorX = state.PreviousSymbolCursorX + state.PreviousSymbolWidth;
            state.CursorY += state.LineStep;
            // BottomY is the lower edge of the last allowed glyph. Use the same
            // fit threshold as the render loop so the final row is not discarded.
            if (state.CursorY > state.BottomY - state.FontHeight)
                state.ItemsToRemove = symbolsToWrap;

            return true;
        }

        private static bool Hyphenate(PageState state, int currentSymbolIndex, ScribblerFont font)
        {
            int previousSymbolIndex = currentSymbolIndex - 1;
            if (!hyphenateWords
                || previousSymbolIndex < 0
                || previousSymbolIndex >= state.Text.Length
                || !IsUnicodeLetterOrNumber(state.Text[currentSymbolIndex])
                || !IsUnicodeLetterOrNumber(state.Text[previousSymbolIndex])
                || state.CursorY - state.PreviousSymbolCursorY > 0.0000001)
                return false;

            int lastNonLetter = FindLastNonLetter(state.Text, currentSymbolIndex);
            int nextNonLetter = FindNextNonLetter(state.Text, currentSymbolIndex);
            string word;
            if (nextNonLetter > 0)
            {
                int wordStart = lastNonLetter + 1;
                int wordLength = Math.Min(state.Text.Length - wordStart, nextNonLetter - lastNonLetter);
                word = state.Text.Substring(wordStart, Math.Max(0, wordLength));
            }
            else
            {
                int wordStart = lastNonLetter + 1;
                int wordLength = Math.Max(0, state.Text.Length - 1);
                wordLength = Math.Min(wordLength, state.Text.Length - wordStart);
                word = state.Text.Substring(wordStart, wordLength);
            }

            string hyphenWord = word;
            for (int i = 0; i < hyphenationRules.Length; i++)
                hyphenWord = hyphenationRules[i].Replace(hyphenWord, "$1-$2");

            int currentSymbolInWord = currentSymbolIndex - lastNonLetter - 1;
            for (int i = 0; i <= currentSymbolInWord && currentSymbolInWord < hyphenWord.Length; i++)
            {
                if (hyphenWord[i] == '-')
                    currentSymbolInWord++;
            }

            int indexOfLastHyphen = LastIndexOf(hyphenWord, '-', currentSymbolInWord);
            int symbolsToWrap = currentSymbolInWord - indexOfLastHyphen - 1;
            if (indexOfLastHyphen <= 0 || symbolsToWrap < 0)
                return false;

            GlyphPlacement hyphen = GenerateHyphen(state, symbolsToWrap, font);
            if (!WrapLastSymbols(state, symbolsToWrap))
            {
                RandomizeMargins(state);
                state.PreviousSymbolCursorX = state.CurrentLeftMargin - state.PreviousSymbolWidth;
                state.PreviousSymbolCursorY += state.LineStep;
                AddEmptyWord(state);
            }

            if (hyphen != null)
            {
                hyphen.Alignment = state.GetAlignment(currentSymbolIndex);
                state.PlacedSymbols.Add(hyphen);
            }

            state.CursorX = state.PreviousSymbolCursorX + state.PreviousSymbolWidth;
            state.CursorY = state.PreviousSymbolCursorY;
            if (state.CursorY > state.BottomY - state.FontHeight)
                state.ItemsToRemove = symbolsToWrap;

            return true;
        }

        private static bool WrapLastSymbols(PageState state, int symbolsToWrap)
        {
            int sceneItemCount = state.PlacedSymbols.Count + 2; // page and margin rectangles
            if (symbolsToWrap <= 0 || symbolsToWrap >= sceneItemCount
                || symbolsToWrap > state.PlacedSymbols.Count)
                return false;

            GlyphPlacement firstItemToWrap = state.PlacedSymbols[
                state.PlacedSymbols.Count - symbolsToWrap];

            RandomizeMargins(state);
            double itemPosX = firstItemToWrap.CursorX
                - firstItemToWrap.FullWidth * firstItemToWrap.Glyph.Bounds.X;
            double leftOffset = itemPosX - state.CurrentLeftMargin;

            List<GlyphPlacement> currentWord = state.StoredWordItems[state.StoredWordItems.Count - 1];
            if (currentWord.Count - symbolsToWrap >= 0)
                leftOffset += firstItemToWrap.FullWidth * firstItemToWrap.Glyph.Bounds.X;

            state.PreviousSymbolCursorX -= leftOffset;
            state.PreviousSymbolCursorY += state.LineStep;
            AddEmptyWord(state);

            // SvgView transfers the moved suffix to the new word group so that the
            // new line is connected internally, but never to the previous line.
            for (int i = symbolsToWrap; i > 0; i--)
            {
                int wordSize = currentWord.Count;
                if (wordSize <= i)
                    break;

                int movedIndex = wordSize - i;
                GlyphPlacement moved = currentWord[movedIndex];
                currentWord.RemoveAt(movedIndex);
                state.StoredWordItems[state.StoredWordItems.Count - 1].Add(moved);
            }

            for (int i = symbolsToWrap; i > 0; i--)
            {
                GlyphPlacement placement = state.PlacedSymbols[state.PlacedSymbols.Count - i];
                placement.CursorX -= leftOffset;
                placement.CursorY += state.LineStep;
            }

            return true;
        }

        private static GlyphPlacement GenerateHyphen(PageState state, int symbolsToWrap, ScribblerFont font)
        {
            IList<ScribblerGlyph> hyphenVariants = font.GetVariants('-');
            if (hyphenVariants == null || hyphenVariants.Count == 0)
                return null;

            symbolsToWrap++;
            if (symbolsToWrap <= 0)
                return null;

            ScribblerGlyph hyphenGlyph = hyphenVariants[state.Random.Next() % hyphenVariants.Count];
            int nearestIndex = state.PlacedSymbols.Count - symbolsToWrap;
            if (nearestIndex < 0 || nearestIndex >= state.PlacedSymbols.Count)
                return null;

            GlyphPlacement nearestLetter = state.PlacedSymbols[nearestIndex];
            double hyphenItemX = nearestLetter.CursorX + nearestLetter.AdvanceWidth;
            double hyphenCursorX = hyphenItemX
                + hyphenGlyph.GetFullWidth(state.FontHeight) * hyphenGlyph.Bounds.X;
            return CreatePlacement('-', hyphenGlyph, hyphenCursorX, state.CursorY,
                state.FontHeight, false);
        }

        private static void RemoveLastSymbols(PageState state)
        {
            int sceneItemCount = state.PlacedSymbols.Count + 2;
            if (sceneItemCount < state.ItemsToRemove)
                return;

            for (int i = 0; i < state.ItemsToRemove; i++)
            {
                while (state.StoredWordItems.Count > 0
                    && state.StoredWordItems[state.StoredWordItems.Count - 1].Count == 0)
                    state.StoredWordItems.RemoveAt(state.StoredWordItems.Count - 1);
                if (state.StoredWordItems.Count == 0)
                    break;

                List<GlyphPlacement> lastWord = state.StoredWordItems[state.StoredWordItems.Count - 1];
                GlyphPlacement last = lastWord[lastWord.Count - 1];
                lastWord.RemoveAt(lastWord.Count - 1);
                last.IsActive = false;
                state.PlacedSymbols.Remove(last);
            }
        }

        private static void RandomizeMargins(PageState state)
        {
            state.CurrentLeftMargin = state.BaseLeftMargin;
            if (!leftMarginRandomEnabled || LeftMarginRandomMm == 0.0)
                return;

            int randomRange = (int)(LeftMarginRandomMm * dotsPerMillimeter);
            if (randomRange <= 0)
                return;

            int random = state.Random.Next() % randomRange;
            if (state.Random.Next() % 2 != 0)
                random = -random;

            state.CurrentLeftMargin += randomRange + random;
        }

        private static void RandomizeLetterSpacing(PageState state)
        {
            state.CurrentLetterSpacing = letterSpacingMm;
            if (!letterSpacingRandomEnabled || letterSpacingRandomMm == 0.0)
                return;

            int randomRange = (int)(letterSpacingRandomMm * dotsPerMillimeter);
            if (randomRange <= 0)
                return;

            int random = state.Random.Next() % randomRange;
            if (state.Random.Next() % 2 != 0)
                random = -random;

            // SvgView adds this pixel-valued deviation to the millimetre value before
            // multiplying by dpmm; preserving that conversion keeps qrand behavior exact.
            state.CurrentLetterSpacing += random;
        }

        private static double GetSymbolPositionJitter(PageState state)
        {
            if (!symbolJumpRandomEnabled || symbolJumpRandomMm == 0.0)
                return 0.0;

            int randomRange = (int)(symbolJumpRandomMm * dotsPerMillimeter);
            if (randomRange <= 0)
                return 0.0;

            double randomY = state.Random.Next() % randomRange;
            if (state.Random.Next() % 2 != 0)
                randomY = -randomY;
            return randomY;
        }

        private static void CursorToNewLine(PageState state)
        {
            RandomizeMargins(state);
            state.CursorX = state.CurrentLeftMargin;
            state.CursorY += state.LineStep;
        }

        private static void AddEmptyWord(PageState state)
        {
            state.StoredWordItems.Add(new List<GlyphPlacement>());
        }

        private static int FindLastNonLetter(string value, int from)
        {
            if (from < 0)
                return -1;

            int result = -1;
            MatchCollection matches = nonLetterPattern.Matches(value);
            for (int i = 0; i < matches.Count; i++)
            {
                if (matches[i].Index > from)
                    break;
                result = matches[i].Index;
            }
            return result;
        }

        private static int FindNextNonLetter(string value, int from)
        {
            if (from < 0)
                from = 0;
            MatchCollection matches = nonLetterPattern.Matches(value);
            for (int i = 0; i < matches.Count; i++)
                if (matches[i].Index >= from)
                    return matches[i].Index;
            return -1;
        }

        private static int LastIndexOf(string value, char character, int from)
        {
            if (value.Length == 0 || from < 0)
                return -1;
            if (from >= value.Length)
                from = value.Length - 1;
            return value.LastIndexOf(character, from);
        }

        private static bool IsUnicodeLetter(char character)
        {
            UnicodeCategory category = char.GetUnicodeCategory(character);
            return category == UnicodeCategory.UppercaseLetter
                || category == UnicodeCategory.LowercaseLetter
                || category == UnicodeCategory.TitlecaseLetter
                || category == UnicodeCategory.ModifierLetter
                || category == UnicodeCategory.OtherLetter;
        }

        private static bool IsUnicodeLetterOrNumber(char character)
        {
            UnicodeCategory category = char.GetUnicodeCategory(character);
            return IsUnicodeLetter(character)
                || category == UnicodeCategory.DecimalDigitNumber
                || category == UnicodeCategory.LetterNumber
                || category == UnicodeCategory.OtherNumber;
        }

        private static bool IsUnicodePunctuation(char character)
        {
            UnicodeCategory category = char.GetUnicodeCategory(character);
            return category == UnicodeCategory.ConnectorPunctuation
                || category == UnicodeCategory.DashPunctuation
                || category == UnicodeCategory.OpenPunctuation
                || category == UnicodeCategory.ClosePunctuation
                || category == UnicodeCategory.InitialQuotePunctuation
                || category == UnicodeCategory.FinalQuotePunctuation
                || category == UnicodeCategory.OtherPunctuation;
        }

        private static void AlignParagraphLines(PageState state)
        {
            if (state.PlacedSymbols.Count == 0)
                return;

            double contentCenter = (state.BaseLeftMargin + state.RightMargin) / 2.0;
            var alignedLines = state.PlacedSymbols
                .Where(placement => placement.IsActive
                    && placement.Alignment != ImportedParagraphAlignment.Left)
                .GroupBy(placement => new
                {
                    Line = (int)Math.Round(
                        (placement.CursorY - state.InitialCursorY) / state.LineStep),
                    Alignment = placement.Alignment
                });

            foreach (var line in alignedLines)
            {
                double left = line.Min(placement => placement.CursorX);
                double right = line.Max(placement => placement.CursorX + placement.AdvanceWidth);
                if (right <= left)
                    continue;

                double horizontalShift;
                if (line.Key.Alignment == ImportedParagraphAlignment.Center)
                    horizontalShift = contentCenter - (left + right) / 2.0;
                else if (line.Key.Alignment == ImportedParagraphAlignment.Right)
                    horizontalShift = state.RightMargin - right;
                else
                    continue;

                foreach (GlyphPlacement placement in line)
                    placement.CursorX += horizontalShift;
            }
        }

        private static DrawingGroup DrawPage(PageState state)
        {
            var drawing = new DrawingGroup();
            using (DrawingContext context = drawing.Open())
            {
                double scaleX = bitmapPixelsPerMillimeterX / dotsPerMillimeter;
                double scaleY = bitmapPixelsPerMillimeterY / dotsPerMillimeter;
                double fontHeight = state.FontHeight * scaleY;
                double glyphStrokeWidth = penWidthLogical * scaleY;
                var connectorPen = new Pen(inkBrush, connectorWidthLogical * scaleY)
                {
                    StartLineCap = PenLineCap.Round,
                    EndLineCap = PenLineCap.Round,
                    LineJoin = PenLineJoin.Round
                };
                if (connectorPen.CanFreeze)
                    connectorPen.Freeze();

                var connectionAfter = new Dictionary<GlyphPlacement, GlyphPlacement>();
                if (connectLetters)
                {
                    foreach (List<GlyphPlacement> word in state.StoredWordItems)
                    {
                        for (int symbolIndex = 1; symbolIndex < word.Count; symbolIndex++)
                            connectionAfter[word[symbolIndex - 1]] = word[symbolIndex];
                    }
                }

                // Emit glyphs and their outgoing cursive joins in reading order.
                // Previously every glyph was drawn first and all joins were appended
                // afterward, making the plotter traverse the page a second time.
                for (int i = 0; i < state.PlacedSymbols.Count; i++)
                {
                    GlyphPlacement placement = state.PlacedSymbols[i];
                    if (!placement.IsActive)
                        continue;

                    placement.Glyph.Draw(context,
                        placement.CursorX * scaleX,
                        placement.CursorY * scaleY,
                        fontHeight,
                        inkBrush,
                        glyphStrokeWidth);

                    if (connectionAfter.TryGetValue(placement, out var next))
                        DrawConnection(context, placement, next, connectorPen,
                            scaleX, scaleY, fontHeight);
                }
            }
            return drawing;
        }

        private static void DrawConnection(DrawingContext context, GlyphPlacement previous,
            GlyphPlacement current, Pen connectorPen, double scaleX, double scaleY, double fontHeight)
        {
            if (!previous.IsActive || !current.IsActive)
                return;

            WpfPoint output = previous.Glyph.GetConnectionPoint(
                previous.CursorX * scaleX,
                previous.CursorY * scaleY,
                fontHeight,
                true);
            WpfPoint input = current.Glyph.GetConnectionPoint(
                current.CursorX * scaleX,
                current.CursorY * scaleY,
                fontHeight,
                false);

            // Join in reading direction only. Long/backwards links can cross
            // a glyph or bridge a word, so leave those as separate strokes.
            double dx = input.X - output.X;
            double dy = input.Y - output.Y;
            double maxLength = fontHeight * 1.25;
            if (dx <= 0.0 || dx * dx + dy * dy > maxLength * maxLength)
                return;

            // A cubic with mostly horizontal end tangents follows a cursive
            // connector through the inter-glyph gap instead of slicing across
            // the letter bodies like a direct anchor-to-anchor line.
            double lead = Math.Min(dx * 0.35, fontHeight * 0.2);
            var figure = new PathFigure { StartPoint = output, IsClosed = false };
            figure.Segments.Add(new BezierSegment(
                new WpfPoint(output.X + lead, output.Y + dy * 0.08),
                new WpfPoint(input.X - lead, input.Y - dy * 0.08),
                input,
                true));
            var connector = new PathGeometry();
            connector.Figures.Add(figure);
            context.DrawGeometry(null, connectorPen, connector);
        }

        private static Bitmap CreateSheetImage(Sheet sheet, DrawingGroup pageDrawing)
        {
            int width = (int)(sheet.Width * FontMetrics.PixelsPerCmH);
            int height = (int)(sheet.Height * FontMetrics.PixelsPerCmV);
            if (width <= 0 || height <= 0)
                throw new ArgumentException("The page dimensions must be positive.", "sheet");

            DrawingVisual visual = new DrawingVisual();
            using (DrawingContext context = visual.RenderOpen())
                context.DrawDrawing(pageDrawing);

            RenderTargetBitmap rendered = new RenderTargetBitmap(
                width, height, 96, 96, PixelFormats.Pbgra32);
            rendered.Render(visual);

            const int bytesPerPixel = 4;
            int stride = width * bytesPerPixel;
            byte[] pixels = new byte[height * stride];
            rendered.CopyPixels(pixels, stride, 0);

            Bitmap bitmap = new Bitmap(width, height, System.Drawing.Imaging.PixelFormat.Format32bppPArgb);
            BitmapData bitmapData = bitmap.LockBits(
                new Rectangle(0, 0, width, height),
                ImageLockMode.WriteOnly,
                System.Drawing.Imaging.PixelFormat.Format32bppPArgb);
            try
            {
                int targetStride = Math.Abs(bitmapData.Stride);
                for (int y = 0; y < height; y++)
                {
                    IntPtr row = bitmapData.Stride >= 0
                        ? IntPtr.Add(bitmapData.Scan0, y * bitmapData.Stride)
                        : IntPtr.Add(bitmapData.Scan0, (height - 1 - y) * targetStride);
                    Marshal.Copy(pixels, y * stride, row, stride);
                }
            }
            finally
            {
                bitmap.UnlockBits(bitmapData);
            }

            return bitmap;
        }

        public Bitmap GetPage(int number)
        {
            Render();
            if (number < 0 || number >= renderedText.Count)
                return null;
            return renderedText[number];
        }

        public int GetPageCount()
        {
            Render();
            return renderedText.Count;
        }
    }
}
