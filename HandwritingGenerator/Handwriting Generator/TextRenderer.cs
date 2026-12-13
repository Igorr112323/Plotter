using System;
using System.Collections.Generic;
using System.Drawing.Imaging;
using System.Linq;
using System.Runtime.InteropServices;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using Bitmap = System.Drawing.Bitmap;
using Rectangle = System.Drawing.Rectangle;
using WpfColor = System.Windows.Media.Color;
using WpfPoint = System.Windows.Point;

namespace Handwriting_Generator
{
    /// <summary>
    /// Lays out the embedded Scribbler SVG font on the application's existing page
    /// templates. Glyph outlines, measured limits, and connection points come from
    /// Scribbler's original DefaultFont.ini and SVG files.
    /// </summary>
    public class TextRenderer
    {
        private sealed class RenderUnit
        {
            public FChar corrCharacter;
            public ScribblerGlyph glyph;
            public double x;
            public double yOffset;
            public double rightBorderX;
        }

        private sealed class Paragraph
        {
            public readonly List<FChar> text = new List<FChar>();
            public bool centered;
        }

        // Original Scribbler defaults, converted from millimetres to centimetres.
        private const double fontSizeCm = 0.5;        // 5 mm
        private const double letterDistanceCm = 0.1; // 1 mm
        private const double spaceSizeCm = 0.2;      // 3 mm word gap minus 1 mm letter gap
        private const double tabSizeCm = 1.1;        // 4 * 3 mm word spacing minus 1 mm
        private const double penWidthCm = 0.05;      // 0.5 mm
        private const double leftMarginRandomMm = 2.0;
        private const double symbolJumpRandomMm = 0.3;
        private const int scribblerDpi = 300;
        private static readonly double dotsPerMillimeter = scribblerDpi / 25.4;
        private static readonly Brush inkBrush = new SolidColorBrush(WpfColor.FromRgb(0, 151, 255));

        private readonly List<FChar> text;
        private readonly List<Sheet> notebook;
        private readonly List<Sheet> sheetTemplates;
        private readonly bool autoGeneratePages;
        private readonly Random random = new Random(12345678);
        private readonly List<Bitmap> renderedText = new List<Bitmap>();
        private readonly List<DrawingGroup> pageDrawings = new List<DrawingGroup>();
        private bool done;

        /// <summary>
        /// Compatibility overload retained for the existing callers. The Scribbler
        /// engine uses its embedded original default font instead of the old bitmap font.
        /// </summary>
        public TextRenderer(List<FChar> text, List<Sheet> notebook, Font font)
            : this(text, notebook, font, false)
        {
        }

        /// <summary>
        /// Compatibility overload retained for the existing callers. The font argument
        /// is no longer needed because the Scribbler font is embedded in the assembly.
        /// </summary>
        public TextRenderer(List<FChar> text, List<Sheet> notebook, Font font, bool autoGeneratePages)
        {
            this.text = text ?? new List<FChar>();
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

        private void Render()
        {
            if (done)
                return;
            done = true;

            ScribblerFont font = ScribblerFont.Default;
            if (!autoGeneratePages)
                CreateSheetImages();

            List<Paragraph> paragraphs = SplitIntoParagraphs(text);
            int curSheet = 0;
            int curLine = 0;

            foreach (Paragraph paragraph in paragraphs)
            {
                int pos = 0;
                while (pos < paragraph.text.Count)
                {
                    if (!autoGeneratePages && curSheet >= notebook.Count)
                        goto renderend;

                    if (autoGeneratePages)
                        EnsureSheetImage(curSheet);

                    double baseLineWidth = (notebook[curSheet].Width
                        - notebook[curSheet].LeftMargin - notebook[curSheet].RightMargin)
                        * Font.pixelsPerCmH;
                    double leftIndent = NextLineIndent();
                    int lineWidth = Math.Max(1, (int)(baseLineWidth - leftIndent));

                    int endPos;
                    List<RenderUnit> line = MakeLineRenderSequence(
                        paragraph, font, pos, out endPos, lineWidth);

                    if (endPos < pos)
                        endPos = pos;
                    pos = endPos + 1;

                    RenderLine(line, curSheet, curLine, leftIndent);
                    curLine++;

                    if (curLine >= notebook[curSheet].LineCount)
                    {
                        curSheet++;
                        curLine = 0;
                    }
                }
            }

        renderend:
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

        private void RenderLine(List<RenderUnit> line, int sheetNumber, int lineNumber, double leftIndent)
        {
            Sheet sheet = notebook[sheetNumber];
            double xOffset = (sheet.LeftMargin * Font.pixelsPerCmH) + leftIndent;
            double fontHeight = fontSizeCm * Font.pixelsPerCmV;
            double yOffset = (sheet.FirstLineHeight - fontSizeCm
                + sheet.DistBetweenLines * lineNumber) * Font.pixelsPerCmV;
            double strokeWidth = penWidthCm * Font.pixelsPerCmH;

            DrawingGroup lineDrawing = new DrawingGroup();
            using (DrawingContext context = lineDrawing.Open())
            {
                foreach (RenderUnit unit in line)
                {
                    if (unit.glyph == null)
                        continue;

                    unit.glyph.Draw(context, xOffset + unit.x, yOffset + unit.yOffset,
                        fontHeight, inkBrush, strokeWidth);
                }

                DrawConnections(context, line, xOffset, yOffset, fontHeight, strokeWidth);
            }

            pageDrawings[sheetNumber].Children.Add(lineDrawing);
        }

        private static void DrawConnections(DrawingContext context, List<RenderUnit> line,
            double xOffset, double yOffset, double fontHeight, double strokeWidth)
        {
            Pen connectorPen = new Pen(inkBrush, strokeWidth)
            {
                StartLineCap = PenLineCap.Round,
                EndLineCap = PenLineCap.Round,
                LineJoin = PenLineJoin.Round
            };
            if (connectorPen.CanFreeze)
                connectorPen.Freeze();

            RenderUnit previousLetter = null;
            foreach (RenderUnit unit in line)
            {
                if (unit.glyph == null || !IsLetter(unit.corrCharacter))
                {
                    previousLetter = null;
                    continue;
                }

                if (previousLetter != null)
                {
                    WpfPoint from = previousLetter.glyph.GetConnectionPoint(
                        xOffset + previousLetter.x,
                        yOffset + previousLetter.yOffset,
                        fontHeight,
                        true);
                    WpfPoint to = unit.glyph.GetConnectionPoint(
                        xOffset + unit.x,
                        yOffset + unit.yOffset,
                        fontHeight,
                        false);
                    context.DrawLine(connectorPen, from, to);
                }

                previousLetter = unit;
            }
        }

        private double NextLineIndent()
        {
            int randomPixels = random.Next((int)(leftMarginRandomMm * dotsPerMillimeter));
            if (random.Next(2) == 1)
                randomPixels = -randomPixels;

            double indentCm = leftMarginRandomMm / 10.0
                + randomPixels / dotsPerMillimeter / 10.0;
            return indentCm * Font.pixelsPerCmH;
        }

        private double NextSymbolPositionJitter()
        {
            int maximumPixels = (int)(symbolJumpRandomMm * dotsPerMillimeter);
            int randomPixels = random.Next(Math.Max(1, maximumPixels));
            if (random.Next(2) == 1)
                randomPixels = -randomPixels;

            return randomPixels / dotsPerMillimeter / 10.0 * Font.pixelsPerCmV;
        }

        private static bool IsLetter(FChar character)
        {
            int value = (int)character;
            return value >= (int)FChar.rus_1 && value <= (int)FChar.rus_33_cap;
        }

        private static List<Paragraph> SplitIntoParagraphs(List<FChar> text)
        {
            List<Paragraph> result = new List<Paragraph>();
            int pos = 0;
            while (pos < text.Count)
            {
                int endPos;
                Paragraph paragraph = FillOneParagraph(text, pos, out endPos);
                result.Add(paragraph);
                pos = endPos + 1;
            }

            return result;
        }

        /// <summary>Isolates one paragraph from text.</summary>
        private static Paragraph FillOneParagraph(List<FChar> text, int startPos, out int endPos)
        {
            Paragraph paragraph = new Paragraph();
            while (startPos < text.Count
                && (text[startPos] == FChar.nextline || text[startPos] == FChar.align_center))
            {
                if (text[startPos] == FChar.align_center)
                    paragraph.centered = true;

                startPos++;
            }

            endPos = startPos - 1;
            for (int i = startPos; i < text.Count; i++)
            {
                if (text[i] == FChar.nextline || text[i] == FChar.align_center)
                    break;

                paragraph.text.Add(text[i]);
                endPos = i;
            }

            // Consume the paragraph separator as well. This also protects the caller
            // from looping forever on consecutive newline/center markers.
            if (endPos + 1 < text.Count
                && (text[endPos + 1] == FChar.nextline || text[endPos + 1] == FChar.align_center))
                endPos++;

            return paragraph;
        }

        /// <param name="startFrom">First character to process.</param>
        /// <param name="end">Last processed character.</param>
        /// <param name="lineWidth">Line width in page pixels.</param>
        private List<RenderUnit> MakeLineRenderSequence(Paragraph paragraph, ScribblerFont font,
            int startFrom, out int end, int lineWidth)
        {
            int fullWidth = lineWidth;
            if (paragraph.centered)
                lineWidth = Math.Max(1, lineWidth * 2 / 3);

            List<RenderUnit> generatedLine = new List<RenderUnit>();
            end = startFrom - 1;
            int x = 0;
            double fontHeight = fontSizeCm * Font.pixelsPerCmV;
            int letterDistance = (int)(letterDistanceCm * Font.pixelsPerCmH);
            int spaceSize = (int)(spaceSizeCm * Font.pixelsPerCmH);
            int tabSize = (int)(tabSizeCm * Font.pixelsPerCmH);

            for (int i = startFrom; i < paragraph.text.Count; i++)
            {
                FChar character = paragraph.text[i];

                switch (character)
                {
                    case FChar.space:
                        if (i == startFrom)
                            break;

                        RenderUnit space = new RenderUnit
                        {
                            corrCharacter = FChar.space,
                            x = x
                        };
                        x += spaceSize;
                        space.rightBorderX = x;
                        generatedLine.Add(space);
                        break;

                    case FChar.tab:
                        RenderUnit tab = new RenderUnit
                        {
                            corrCharacter = FChar.tab,
                            x = x
                        };
                        x += tabSize;
                        tab.rightBorderX = x;
                        generatedLine.Add(tab);
                        break;

                    case FChar.linebreak:
                        generatedLine.Add(new RenderUnit
                        {
                            corrCharacter = FChar.linebreak,
                            x = x
                        });
                        break;

                    default:
                        InsertRenderUnit(generatedLine, character, font, x, out x, fontHeight);
                        break;
                }

                end = i;
                if (generatedLine.Count > 0 && generatedLine[generatedLine.Count - 1].rightBorderX >= lineWidth)
                {
                    bool notFirstIteration = false;
                    bool keepOversizedFirstUnit = false;
                    while (generatedLine.Count > 0
                        && generatedLine[generatedLine.Count - 1].rightBorderX >= lineWidth)
                    {
                        bool needsWrapping;
                        int breakPos = FindBreakPos(generatedLine, out needsWrapping);

                        if (breakPos == -1)
                        {
                            for (int j = generatedLine.Count - 1; j >= 0; j--)
                            {
                                if (generatedLine[j].rightBorderX < lineWidth)
                                {
                                    breakPos = j;
                                    needsWrapping = false;
                                    break;
                                }
                            }

                            if (breakPos == -1)
                            {
                                // A single unusually wide Scribbler glyph cannot fit
                                // within the page width. Keep it and continue on the next
                                // character instead of dropping text or looping forever.
                                int removed = generatedLine.Count - 1;
                                if (removed > 0)
                                {
                                    generatedLine.RemoveRange(1, removed);
                                    end -= removed;
                                }
                                keepOversizedFirstUnit = true;
                                break;
                            }
                        }

                        int count = generatedLine.Count - breakPos - 1;
                        generatedLine.RemoveRange(breakPos + 1, count);
                        end -= count;
                        if (notFirstIteration && needsWrapping)
                            end++;

                        if (needsWrapping && generatedLine.Count > 0)
                        {
                            int unusedX;
                            InsertRenderUnit(generatedLine, FChar.minus, font,
                                (int)generatedLine[generatedLine.Count - 1].rightBorderX,
                                out unusedX, fontHeight);
                        }

                        notFirstIteration = true;
                    }

                    if (keepOversizedFirstUnit)
                        break;
                    break;
                }
            }

            if (paragraph.centered && generatedLine.Count > 0)
            {
                int rightDistance = fullWidth - (int)generatedLine[generatedLine.Count - 1].rightBorderX;
                foreach (RenderUnit unit in generatedLine)
                    unit.x += rightDistance / 2;
            }

            return generatedLine;
        }

        private void InsertRenderUnit(List<RenderUnit> list, FChar character, ScribblerFont font,
            int x, out int newX, double fontHeight)
        {
            char symbol = ToScribblerCharacter(character);
            IList<ScribblerGlyph> variants = symbol == '\0' ? null : font.GetVariants(symbol);
            if (variants == null || variants.Count == 0)
            {
                int unknownWidth = (int)((fontSizeCm + letterDistanceCm) * Font.pixelsPerCmH);
                RenderUnit unknown = new RenderUnit
                {
                    x = x,
                    corrCharacter = character,
                    rightBorderX = x + unknownWidth
                };
                list.Add(unknown);
                newX = x + unknownWidth;
                return;
            }

            ScribblerGlyph glyph = variants[random.Next(variants.Count)];
            double advance = glyph.GetAdvanceWidth(fontHeight);
            RenderUnit unit = new RenderUnit
            {
                x = x,
                yOffset = NextSymbolPositionJitter(),
                glyph = glyph,
                corrCharacter = character,
                rightBorderX = x + advance + letterDistanceCm * Font.pixelsPerCmH
            };
            list.Add(unit);
            newX = x + (int)advance + (int)(letterDistanceCm * Font.pixelsPerCmH);
        }

        private static char ToScribblerCharacter(FChar character)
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
                case FChar.en_dash: return '–';
                case FChar.em_dash: return '—';
                default: return '\0';
            }
        }

        /// <summary>
        /// Finds a place where a line could be broken, starting from the end.
        /// Returns the last character that should remain on the current line.
        /// </summary>
        private static int FindBreakPos(List<RenderUnit> line, out bool needsWrapping)
        {
            int breakPos = -1;
            needsWrapping = false;
            for (int i = line.Count - 1; i >= 0; i--)
            {
                if (line[i].corrCharacter == FChar.space || line[i].corrCharacter == FChar.tab)
                {
                    breakPos = i - 1;
                    break;
                }
                if (line[i].corrCharacter == FChar.linebreak)
                {
                    breakPos = i - 1;
                    needsWrapping = true;
                    break;
                }
            }

            return breakPos;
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
