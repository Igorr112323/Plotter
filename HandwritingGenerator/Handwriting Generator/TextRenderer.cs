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
using Rectangle = System.Drawing.Rectangle;
using WpfColor = System.Windows.Media.Color;
using WpfPoint = System.Windows.Point;

namespace Handwriting_Generator
{
    /// <summary>
    /// C# port of Scribbler's SvgView text-placement pipeline. SVG outlines and
    /// metrics are read from Scribbler's original DefaultFont.ini and SVG files;
    /// cursor movement, wrapping, hyphenation, seeded variation, and connections
    /// follow svgview.cpp.
    /// </summary>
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
            public ImportedParagraphAlignment[] CharacterAlignments;
            public bool[] PageBreaksBefore;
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
        private const double fontSizeMm = 5.0;
        private const double letterSpacingMm = 1.0;
        private const double wordSpacingMm = 3.0;
        private const double penWidthMm = 0.5;
        private const double leftMarginRandomMm = 2.0;
        private const double symbolJumpRandomMm = 0.3;
        private const double letterSpacingRandomMm = 0.1;
        private const int spacesInTab = 4;
        private const int scribblerDpi = 300;
        private const int dotsPerMillimeter = (int)(scribblerDpi / 25.4); // SvgView stores dpmm as int.
        private const int randomSeed = 12345678;
        private const bool leftMarginRandomEnabled = true;
        private const bool symbolJumpRandomEnabled = true;
        private const bool letterSpacingRandomEnabled = true;
        private const bool wordWrapEnabled = true;
        private const bool hyphenateWords = true;
        private const bool connectLetters = true;

        private static readonly double fontSizeCm = fontSizeMm / 10.0;
        private static readonly double penWidthLogical = penWidthMm * dotsPerMillimeter;
        private static readonly double connectorWidthLogical = (int)(penWidthMm * dotsPerMillimeter);
        private static readonly double bitmapPixelsPerMillimeterX = Font.pixelsPerCmH / 10.0;
        private static readonly double bitmapPixelsPerMillimeterY = Font.pixelsPerCmV / 10.0;
        private static readonly Brush inkBrush = new SolidColorBrush(WpfColor.FromRgb(0, 151, 255));
        private static readonly Regex nonLetterPattern = new Regex(@"[^\p{L}]", RegexOptions.Compiled);
        private static readonly Regex[] hyphenationRules = CreateHyphenationRules();

        private readonly string text;
        private readonly ImportedParagraphAlignment[] characterAlignments;
        private readonly bool[] pageBreaksBefore;
        private readonly List<Sheet> notebook;
        private readonly List<Sheet> sheetTemplates;
        private readonly bool autoGeneratePages;
        private readonly List<Bitmap> renderedText = new List<Bitmap>();
        private readonly List<DrawingGroup> pageDrawings = new List<DrawingGroup>();
        private bool done;

        /// <summary>
        /// Compatibility overload for older callers. The legacy FChar converter's
        /// syllable markers are discarded; line breaking is handled by Scribbler's
        /// own page engine now.
        /// </summary>
        public TextRenderer(List<FChar> text, List<Sheet> notebook, Font font)
            : this(ConvertLegacyText(text), notebook, false)
        {
        }

        /// <summary>Compatibility overload retained for the existing callers.</summary>
        public TextRenderer(List<FChar> text, List<Sheet> notebook, Font font, bool autoGeneratePages)
            : this(ConvertLegacyText(text), notebook, autoGeneratePages)
        {
        }

        /// <summary>
        /// Creates a renderer from the original input string. New UI callers should
        /// use this overload rather than TextConverter, which adds syllable markers
        /// that are not part of Scribbler's input stream. Single Enter breaks are
        /// soft-wrapped as spaces; blank lines remain explicit paragraph breaks.
        /// </summary>
        public TextRenderer(string text, List<Sheet> notebook, bool autoGeneratePages)
            : this(NormalizeAndTrimText(text), notebook, autoGeneratePages, null, null)
        {
        }

        /// <summary>Creates a renderer retaining imported paragraphs, alignment and page breaks.</summary>
        internal TextRenderer(ImportedWordDocument document, List<Sheet> notebook, bool autoGeneratePages)
            : this(document == null ? string.Empty : document.Text, notebook, autoGeneratePages,
                document == null ? null : document.CharacterAlignments,
                document == null ? null : document.PageBreaksBefore)
        {
            if (document == null)
                throw new ArgumentNullException("document");
        }

        private TextRenderer(string normalizedText, List<Sheet> notebook,
            bool autoGeneratePages, ImportedParagraphAlignment[] characterAlignments,
            bool[] pageBreaksBefore)
        {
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

        private static string ConvertLegacyText(List<FChar> source)
        {
            if (source == null || source.Count == 0)
                return string.Empty;

            var result = new StringBuilder(source.Count);
            for (int i = 0; i < source.Count; i++)
            {
                char character = LegacyCharacter(source[i]);
                if (character != '\0')
                    result.Append(character);
            }
            return result.ToString();
        }

        private static char LegacyCharacter(FChar character)
        {
            int value = (int)character;
            int lowerStart = (int)FChar.rus_1;
            int lowerEnd = (int)FChar.rus_33;
            int upperStart = (int)FChar.rus_1_cap;
            int upperEnd = (int)FChar.rus_33_cap;
            const string lowerLetters = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
            const string upperLetters = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ";

            if (value >= lowerStart && value <= lowerEnd)
                return lowerLetters[value - lowerStart];
            if (value >= upperStart && value <= upperEnd)
                return upperLetters[value - upperStart];

            switch (character)
            {
                case FChar.period: return '.';
                case FChar.exclamation_mark: return '!';
                case FChar.question_mark: return '?';
                case FChar.number: return '№';
                case FChar.lower_quote: return '”';
                case FChar.upper_quote: return '“';
                case FChar.minus: return '-';
                case FChar.plus: return '+';
                case FChar.equals: return '=';
                case FChar.slash: return '/';
                case FChar.open_parenthesis: return '(';
                case FChar.close_parenthesis: return ')';
                case FChar.colon: return ':';
                case FChar.semicolon: return ';';
                case FChar.email: return '@';
                case FChar.hash: return '#';
                case FChar.dollar: return '$';
                case FChar.ampersand: return '&';
                case FChar.backslash: return '\\';
                case FChar.open_square_bracket: return '[';
                case FChar.close_square_bracket: return ']';
                case FChar.open_curly_bracket: return '{';
                case FChar.close_curly_bracket: return '}';
                case FChar.less_than: return '<';
                case FChar.greater_than: return '>';
                case FChar.percent: return '%';
                case FChar.tilde: return '~';
                case FChar.underscore: return '_';
                case FChar.comma: return ',';
                case FChar.digit_0: return '0';
                case FChar.digit_1: return '1';
                case FChar.digit_2: return '2';
                case FChar.digit_3: return '3';
                case FChar.digit_4: return '4';
                case FChar.digit_5: return '5';
                case FChar.digit_6: return '6';
                case FChar.digit_7: return '7';
                case FChar.digit_8: return '8';
                case FChar.digit_9: return '9';
                case FChar.space: return ' ';
                case FChar.nextline: return '\n';
                case FChar.tab: return '\t';
                case FChar.en_dash: return '\u2013';
                case FChar.em_dash: return '\u2014';
                default: return '\0';
            }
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
                ScribblerGlyph glyph = variants[state.Random.Next() % variants.Count];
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
            if (!leftMarginRandomEnabled || leftMarginRandomMm == 0.0)
                return;

            int randomRange = (int)(leftMarginRandomMm * dotsPerMillimeter);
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
                }

                if (connectLetters)
                    DrawConnections(context, state, scaleX, scaleY, fontHeight);
            }
            return drawing;
        }

        private static void DrawConnections(DrawingContext context, PageState state,
            double scaleX, double scaleY, double fontHeight)
        {
            var connectorPen = new Pen(inkBrush, connectorWidthLogical * scaleY)
            {
                StartLineCap = PenLineCap.Round,
                EndLineCap = PenLineCap.Round,
                LineJoin = PenLineJoin.Round
            };
            if (connectorPen.CanFreeze)
                connectorPen.Freeze();

            for (int wordIndex = 0; wordIndex < state.StoredWordItems.Count; wordIndex++)
            {
                List<GlyphPlacement> word = state.StoredWordItems[wordIndex];
                for (int symbolIndex = 1; symbolIndex < word.Count; symbolIndex++)
                {
                    GlyphPlacement previous = word[symbolIndex - 1];
                    GlyphPlacement current = word[symbolIndex];
                    if (!previous.IsActive || !current.IsActive)
                        continue;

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
                    context.DrawLine(connectorPen, output, input);
                }
            }
        }

        private static Bitmap CreateSheetImage(Sheet sheet, DrawingGroup pageDrawing)
        {
            int width = (int)(sheet.Width * Font.pixelsPerCmH);
            int height = (int)(sheet.Height * Font.pixelsPerCmV);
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
