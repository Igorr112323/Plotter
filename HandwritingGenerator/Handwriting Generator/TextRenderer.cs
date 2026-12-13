using System;
using System.Collections.Generic;
using System.Drawing;
using System.Drawing.Drawing2D;
using System.Drawing.Imaging;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace Handwriting_Generator
{
    public class TextRenderer
    {
        class RenderUnit
        {
            public FChar corrCharacter;
            public Bitmap image;
            public int x;
            public int yOffset;
            public int rightBorderX;
            public PointF entryPoint;
            public PointF exitPoint;
            public bool canConnect;
        }

        struct GlyphAnchors
        {
            public PointF entryPoint;
            public PointF exitPoint;
            public bool hasEntryPoint;
            public bool hasExitPoint;
        }

        class Paragraph
        {
            public List<FChar> text = new List<FChar>();
            public bool centered = false;
        }

        // Scribbler's default spacing is 1 mm between letters and 3 mm between words.
        // Distances in this renderer are measured in centimetres.
        private const double letterDistance = 0.1;
        private const double spaceSize = 0.2;
        private const double tabSize = 1.1;
        private const double letterSpacingJitter = 0.01;
        private const double symbolPositionJitter = 0.03;
        private const float connectionPenWidth = 2.5f;
        private static readonly Color inkColor = Color.FromArgb(0, 151, 255);

        private List<FChar> text;
        private List<Sheet> notebook;
        private List<Sheet> sheetTemplates;
        private Font font;
        private bool autoGeneratePages;
        private Random random = new Random();
        private Dictionary<Bitmap, GlyphAnchors> glyphAnchorCache = new Dictionary<Bitmap, GlyphAnchors>();

        private List<RenderUnit> renderSequence = new List<RenderUnit>();

        private List<Bitmap> renderedText = new List<Bitmap>();
        private bool done = false;

        public TextRenderer(List<FChar> text, List<Sheet> notebook, Font font)
            : this(text, notebook, font, false)
        {
        }

        public TextRenderer(List<FChar> text, List<Sheet> notebook, Font font, bool autoGeneratePages)
        {
            this.text = text;
            this.font = font;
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
                this.notebook = notebook;
            }
        }

        private void Render()
        {
            if (done)
                return;
            done = true;

            if (!autoGeneratePages)
                CreateSheetImages();

            using (ImageAttributes glyphAttributes = CreateGlyphImageAttributes())
            using (Pen connectorPen = CreateConnectionPen())
            {
                List<Paragraph> paragraphs = SplitIntoParagraphs(text);

                int curSheet = 0;
                int curLine = 0;
                foreach (Paragraph paragraph in paragraphs)
                {
                    int pos = 0;
                    while (pos < paragraph.text.Count)
                    {
                        if (autoGeneratePages)
                            EnsureSheetImage(curSheet);

                        int endPos;
                        int lineWidth = (int)((notebook[curSheet].Width - notebook[curSheet].LeftMargin - notebook[curSheet].RightMargin) * Font.pixelsPerCmH);
                        List<RenderUnit> line = MakeLineRenderSequence(paragraph, font, random, pos, out endPos, lineWidth);
                        pos = endPos + 1;

                        RenderLine(line, curSheet, curLine, glyphAttributes, connectorPen);
                        curLine++;

                        int totalLines = notebook[curSheet].LineCount;
                        if (curLine >= totalLines)
                        {
                            curSheet++;
                            curLine = 0;
                        }

                        if (!autoGeneratePages && curSheet >= notebook.Count)
                            goto renderend;
                    }
                }
            }
        renderend:;
        }

        private void CreateSheetImages()
        {
            foreach (Sheet sheet in notebook)
                renderedText.Add(CreateSheetImage(sheet));
        }

        private void EnsureSheetImage(int sheetNumber)
        {
            while (notebook.Count <= sheetNumber)
            {
                Sheet sheet = sheetTemplates[notebook.Count % sheetTemplates.Count].Copy();
                notebook.Add(sheet);
                renderedText.Add(CreateSheetImage(sheet));
            }
        }

        private static Bitmap CreateSheetImage(Sheet sheet)
        {
            Bitmap image = new Bitmap((int)(sheet.Width * Font.pixelsPerCmH), (int)(sheet.Height * Font.pixelsPerCmV));
            using (Graphics gr = Graphics.FromImage(image))
            {
                gr.Clear(Color.Transparent);
            }
            return image;
        }

        private void RenderLine(List<RenderUnit> line, int sheetNumber, int lineNumber,
            ImageAttributes glyphAttributes, Pen connectorPen)
        {
            int xOff = (int)(notebook[sheetNumber].LeftMargin * Font.pixelsPerCmH);
            int yOff = (int)((notebook[sheetNumber].FirstLineHeight + notebook[sheetNumber].DistBetweenLines * lineNumber - Font.lineHeight) * Font.pixelsPerCmV);

            using (Graphics gr = Graphics.FromImage(renderedText[sheetNumber]))
            {
                gr.SmoothingMode = SmoothingMode.AntiAlias;

                foreach (RenderUnit unit in line)
                {
                    if (unit.image == null)
                        continue;

                    Rectangle destination = new Rectangle(
                        unit.x + xOff,
                        yOff + unit.yOffset,
                        unit.image.Width,
                        unit.image.Height);
                    gr.DrawImage(unit.image, destination,
                        0, 0, unit.image.Width, unit.image.Height,
                        GraphicsUnit.Pixel, glyphAttributes);
                }

                DrawConnections(gr, line, xOff, yOff, connectorPen);
            }
        }

        private static ImageAttributes CreateGlyphImageAttributes()
        {
            float red = inkColor.R / 255f;
            float green = inkColor.G / 255f;
            float blue = inkColor.B / 255f;
            ColorMatrix colorMatrix = new ColorMatrix(new float[][]
            {
                new float[] { 0, 0, 0, 0, 0 },
                new float[] { 0, 0, 0, 0, 0 },
                new float[] { 0, 0, 0, 0, 0 },
                new float[] { 0, 0, 0, 1, 0 },
                new float[] { red, green, blue, 0, 1 }
            });

            ImageAttributes attributes = new ImageAttributes();
            attributes.SetColorMatrix(colorMatrix, ColorMatrixFlag.Default, ColorAdjustType.Bitmap);
            return attributes;
        }

        private static Pen CreateConnectionPen()
        {
            Pen pen = new Pen(inkColor, connectionPenWidth);
            pen.StartCap = LineCap.Round;
            pen.EndCap = LineCap.Round;
            pen.LineJoin = LineJoin.Round;
            return pen;
        }

        private static void DrawConnections(Graphics gr, List<RenderUnit> line,
            int xOff, int yOff, Pen connectorPen)
        {
            RenderUnit previousLetter = null;
            foreach (RenderUnit unit in line)
            {
                if (unit.image == null || !unit.canConnect || !IsLetter(unit.corrCharacter))
                {
                    previousLetter = null;
                    continue;
                }

                if (previousLetter != null)
                {
                    PointF from = new PointF(
                        previousLetter.x + xOff + previousLetter.exitPoint.X,
                        yOff + previousLetter.yOffset + previousLetter.exitPoint.Y);
                    PointF to = new PointF(
                        unit.x + xOff + unit.entryPoint.X,
                        yOff + unit.yOffset + unit.entryPoint.Y);

                    if (Math.Abs(from.X - to.X) > 0.5f || Math.Abs(from.Y - to.Y) > 0.5f)
                        gr.DrawLine(connectorPen, from, to);
                }

                previousLetter = unit;
            }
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
            int endPos;
            while (pos < text.Count)
            {
                Paragraph paragraph = FillOneParagraph(text, pos, out endPos);
                result.Add(paragraph);
                pos = endPos + 1;
            }

            return result;
        }

        /// <summary>
        /// Isolates one paragraph from text
        /// </summary>
        /// <param name="text">Text</param>
        /// <param name="startPos">first character to process</param>
        /// <param name="endPos">last processed character</param>
        /// <returns></returns>
        private static Paragraph FillOneParagraph(List<FChar> text, int startPos, out int endPos)
        {
            Paragraph paragraph = new Paragraph();

            while (text[startPos] == FChar.nextline || text[startPos] == FChar.align_center)
            {
                if (text[startPos] == FChar.align_center)
                    paragraph.centered = true;

                startPos++;

                if (startPos >= text.Count)
                    break;
            }
            endPos = startPos - 1;
            for (int i = startPos; i < text.Count; i++)
            {
                if (text[i] == FChar.nextline || text[i] == FChar.align_center)
                {
                    break;
                }
                paragraph.text.Add(text[i]);
                endPos = i;
            }

            return paragraph;
        }

        /// <param name="startFrom">First char to process</param>
        /// <param name="end">Last processed character</param>
        /// <param name="lineWidth">in pixels</param>
        private List<RenderUnit> MakeLineRenderSequence(Paragraph text, Font font, Random random, int startFrom, out int end, int lineWidth)
        {
            int fullWidth = lineWidth;
            if (text.centered)
                lineWidth = lineWidth * 2 / 3;

            List<RenderUnit> generatedLine = new List<RenderUnit>();
            end = startFrom - 1;
            int x = 0;
            for (int i = startFrom; i < text.text.Count; i++)
            {
                FChar character = text.text[i];

                switch (character)
                {
                    case FChar.space:
                        if (i == startFrom)
                            break;
                        RenderUnit space = new RenderUnit();
                        space.corrCharacter = FChar.space;
                        space.image = null;
                        space.x = x;
                        x += (int)(spaceSize * Font.pixelsPerCmH);
                        space.rightBorderX = x;
                        generatedLine.Add(space);
                        break;
                    case FChar.tab:
                        x += (int)(tabSize * Font.pixelsPerCmH);
                        break;
                    case FChar.linebreak:
                        RenderUnit linebreak = new RenderUnit();
                        linebreak.corrCharacter = FChar.linebreak;
                        linebreak.x = x;
                        linebreak.image = null;
                        generatedLine.Add(linebreak);
                        break;
                    default:
                        InsertRenderUnit(generatedLine, character, random, x, out x, font);
                        break;
                }
                end = i;

                if (generatedLine.Count > 0 && generatedLine.Last().rightBorderX >= lineWidth)
                {
                    bool notFirstIteration = false;
                    while (generatedLine.Last().rightBorderX >= lineWidth)
                    {
                        bool needsWrapping;
                        int breakPos = FindBreakPos(generatedLine, out needsWrapping); //index of the last character on a line

                        if (breakPos == -1) //proper wrapping is not possible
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
                        }

                        int count = generatedLine.Count - breakPos - 1;
                        generatedLine.RemoveRange(breakPos + 1, count);
                        end -= count;
                        if (notFirstIteration && needsWrapping)
                        {
                            end++;//compensate for prev. inserted minus
                        }

                        int uselessX;
                        if (needsWrapping)
                            InsertRenderUnit(generatedLine, FChar.minus, random, generatedLine.Last().rightBorderX, out uselessX, font);
                        notFirstIteration = true;
                    }
                    break;
                }
            }

            if (text.centered && generatedLine.Count > 0)
            {
                int rightDist = fullWidth - generatedLine.Last().rightBorderX;
                foreach (RenderUnit unit in generatedLine)
                {
                    unit.x += rightDist / 2;
                }
            }

            return generatedLine;
        }

        private void InsertRenderUnit(List<RenderUnit> list, FChar character, Random random, int x, out int newX, Font font)
        {
            RenderUnit unit = new RenderUnit();

            if (!font.images.ContainsKey(character))
            {
                unit.x = x;
                unit.image = null;
                unit.corrCharacter = character;
                unit.rightBorderX = unit.x + (int)(0.3 * Font.pixelsPerCmH);
                list.Add(unit);

                newX = x + (int)(0.3 * Font.pixelsPerCmV);
                return;
            }

            int selectedImageIndex = random.Next(font.images[character].Count());
            double leftMargin = font.leftMargins[character][selectedImageIndex];
            double rightMargin = font.rightMargins[character][selectedImageIndex];

            unit.x = (int)(x - leftMargin * Font.pixelsPerCmV);
            unit.image = font.images[character][selectedImageIndex];
            unit.corrCharacter = character;

            int spacingJitterPixels = (int)Math.Round(letterSpacingJitter * Font.pixelsPerCmH);
            int spacingJitter = random.Next(-spacingJitterPixels, spacingJitterPixels + 1);
            int letterAdvance = (int)((rightMargin - leftMargin + letterDistance) * Font.pixelsPerCmV)
                + spacingJitter;
            unit.rightBorderX = unit.x + (int)(rightMargin * Font.pixelsPerCmH) + spacingJitter;
            unit.rightBorderX += (int)(letterDistance * Font.pixelsPerCmH);

            int verticalJitterPixels = (int)Math.Round(symbolPositionJitter * Font.pixelsPerCmV);
            unit.yOffset = random.Next(-verticalJitterPixels, verticalJitterPixels + 1);

            if (IsLetter(character))
            {
                GlyphAnchors anchors;
                if (!glyphAnchorCache.TryGetValue(unit.image, out anchors))
                {
                    anchors = FindGlyphAnchors(unit.image, leftMargin, rightMargin);
                    glyphAnchorCache.Add(unit.image, anchors);
                }

                unit.entryPoint = anchors.entryPoint;
                unit.exitPoint = anchors.exitPoint;
                unit.canConnect = anchors.hasEntryPoint && anchors.hasExitPoint;
            }

            list.Add(unit);
            newX = x + letterAdvance;
        }

        private static GlyphAnchors FindGlyphAnchors(Bitmap image, double leftMargin, double rightMargin)
        {
            GlyphAnchors anchors = new GlyphAnchors();
            anchors.hasEntryPoint = TryFindConnectionPoint(image, leftMargin, true, out anchors.entryPoint);
            anchors.hasExitPoint = TryFindConnectionPoint(image, rightMargin, false, out anchors.exitPoint);
            return anchors;
        }

        private static bool TryFindConnectionPoint(Bitmap image, double margin, bool isEntry, out PointF point)
        {
            int baseline = Math.Min(image.Height - 1, Font.imagePixelH / 2);
            int edgeX = (int)Math.Round(margin * Font.pixelsPerCmH);
            edgeX = Math.Max(0, Math.Min(image.Width - 1, edgeX));

            int minY = Math.Max(0, baseline - (int)(image.Height * 0.13));
            int maxY = Math.Min(image.Height - 1, baseline + (int)(image.Height * 0.09));
            int edgeRadius = Math.Max(6, image.Width / 28);
            int minX = Math.Max(0, edgeX - edgeRadius);
            int maxX = Math.Min(image.Width - 1, edgeX + edgeRadius);

            int bestX = -1;
            int bestY = -1;
            double bestScore = double.MaxValue;
            for (int y = minY; y <= maxY; y++)
            {
                for (int x = minX; x <= maxX; x++)
                {
                    if (!IsInkPixel(image, x, y))
                        continue;

                    double score = Math.Abs(y - baseline) + 2.0 * Math.Abs(x - edgeX);
                    if (score < bestScore)
                    {
                        bestScore = score;
                        bestX = x;
                        bestY = y;
                    }
                }
            }

            if (bestX < 0)
            {
                // Some forms have a short stroke that does not reach the measured margin.
                // Fall back to the nearest ink at the normal writing height on that side.
                int halfWidth = image.Width / 2;
                int fallbackMinX = isEntry ? 0 : halfWidth;
                int fallbackMaxX = isEntry ? halfWidth : image.Width - 1;
                for (int y = minY; y <= maxY; y++)
                {
                    for (int x = fallbackMinX; x <= fallbackMaxX; x++)
                    {
                        if (!IsInkPixel(image, x, y))
                            continue;

                        double score = Math.Abs(y - baseline)
                            + 2.0 * (isEntry ? x : image.Width - 1 - x);
                        if (score < bestScore)
                        {
                            bestScore = score;
                            bestX = x;
                            bestY = y;
                        }
                    }
                }
            }

            if (bestX < 0)
            {
                point = PointF.Empty;
                return false;
            }

            point = new PointF(bestX + 0.5f, bestY + 0.5f);
            return true;
        }

        private static bool IsInkPixel(Bitmap image, int x, int y)
        {
            Color pixel = image.GetPixel(x, y);
            return pixel.A > 160 && BitmapUtils.GetGrayscale(pixel) < 200;
        }

        /// <summary>
        /// Finds a place where a line could be broken, starting from the end.
        /// Returns an index of a last character that should stay in the fist part of a line.
        /// </summary>
        private static int FindBreakPos(List<RenderUnit> line, out bool needsWrapping)
        {
            int breakPos = -1; //index of the last character on a line
            needsWrapping = false;
            for (int j = line.Count - 1; j >= 0; j--)
            {
                if (line[j].corrCharacter == FChar.space)
                {
                    breakPos = j - 1;
                    break;
                }
                else if (line[j].corrCharacter == FChar.linebreak)
                {
                    breakPos = j - 1;
                    needsWrapping = true;
                    break;
                }
            }
            return breakPos;
        }

        public Bitmap GetPage(int number)
        {
            Render();
            if (number >= renderedText.Count)
                return null;
            if (number < 0)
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
