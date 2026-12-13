using System;
using System.Collections.Generic;
using System.Globalization;
using System.IO;
using System.IO.Compression;
using System.Text;
using System.Xml;
using System.Xml.Linq;

namespace Handwriting_Generator
{
    internal enum ImportedParagraphAlignment
    {
        Left,
        Center,
        Right
    }

    internal sealed class ImportedWordDocument
    {
        public string Text { get; private set; }
        public ImportedParagraphAlignment[] CharacterAlignments { get; private set; }
        public bool[] PageBreaksBefore { get; private set; }

        public ImportedWordDocument(string text,
            ImportedParagraphAlignment[] characterAlignments, bool[] pageBreaksBefore)
        {
            Text = text ?? string.Empty;
            CharacterAlignments = characterAlignments
                ?? new ImportedParagraphAlignment[Text.Length];
            PageBreaksBefore = pageBreaksBefore ?? new bool[Text.Length];
            if (CharacterAlignments.Length != Text.Length || PageBreaksBefore.Length != Text.Length)
                throw new ArgumentException("Paragraph formatting does not match the document text.");
        }
    }

    /// <summary>
    /// Reads DOCX paragraphs, paragraph alignment and hard page breaks for the renderer.
    /// Empty Word paragraphs are omitted so imported pages never get blank rows.
    /// </summary>
    internal static class WordDocumentImporter
    {
        private const long MaximumXmlCharacters = 32L * 1024L * 1024L;
        private static readonly XNamespace Word =
            "http://schemas.openxmlformats.org/wordprocessingml/2006/main";

        private sealed class WordStyle
        {
            public string BasedOn;
            public string Alignment;
            public bool? PageBreakBefore;
            public bool IsHeading;
        }

        private sealed class Paragraph
        {
            public string Text;
            public ImportedParagraphAlignment Alignment;
            public bool PageBreakBefore;
            public bool PageBreakAfter;
        }

        public static ImportedWordDocument Load(string path)
        {
            if (string.IsNullOrWhiteSpace(path))
                throw new ArgumentException("A document path is required.", "path");

            using (FileStream file = File.OpenRead(path))
            using (ZipArchive archive = new ZipArchive(file, ZipArchiveMode.Read, false))
            {
                ZipArchiveEntry documentEntry = archive.GetEntry("word/document.xml");
                if (documentEntry == null)
                    throw new InvalidDataException("The selected file is not a valid Word .docx document.");

                XDocument document = ReadXml(documentEntry);
                XElement body = document.Root == null ? null : document.Root.Element(Word + "body");
                if (body == null)
                    throw new InvalidDataException("The Word document has no main text body.");

                string defaultStyleId;
                string defaultAlignment;
                Dictionary<string, WordStyle> styles = ReadStyles(
                    archive, out defaultStyleId, out defaultAlignment);
                var paragraphs = new List<Paragraph>();
                foreach (XElement element in body.Descendants(Word + "p"))
                {
                    string paragraphText = ReadParagraphText(element);
                    XElement properties = element.Element(Word + "pPr");
                    bool pageBreakBefore = GetParagraphPageBreakBefore(
                        element, styles, defaultStyleId);
                    string visibleText = paragraphText.Replace("\f", string.Empty);
                    if (string.IsNullOrWhiteSpace(visibleText)
                        && !pageBreakBefore
                        && paragraphText.IndexOf('\f') < 0)
                        continue;

                    paragraphs.Add(new Paragraph
                    {
                        Text = paragraphText,
                        Alignment = GetParagraphAlignment(
                            element, styles, defaultStyleId, defaultAlignment),
                        PageBreakBefore = pageBreakBefore,
                        PageBreakAfter = HasNextPageSectionBreak(properties)
                    });
                }

                if (paragraphs.Count == 0)
                    throw new InvalidDataException("The Word document contains no readable text.");

                var text = new StringBuilder();
                var characterAlignments = new List<ImportedParagraphAlignment>();
                var pageBreaksBefore = new List<bool>();
                bool pendingPageBreak = false;
                bool hasWrittenParagraph = false;
                for (int paragraphIndex = 0; paragraphIndex < paragraphs.Count; paragraphIndex++)
                {
                    Paragraph paragraph = paragraphs[paragraphIndex];
                    if (paragraph.PageBreakBefore)
                        pendingPageBreak = true;

                    bool hasParagraphText = !string.IsNullOrWhiteSpace(
                        paragraph.Text.Replace("\f", string.Empty));
                    if (!hasParagraphText)
                    {
                        if (paragraph.Text.IndexOf('\f') >= 0 || paragraph.PageBreakAfter)
                            pendingPageBreak = true;
                        continue;
                    }

                    if (hasWrittenParagraph)
                    {
                        // One line break separates paragraphs; no empty row is inserted.
                        text.Append('\n');
                        characterAlignments.Add(ImportedParagraphAlignment.Left);
                        pageBreaksBefore.Add(false);
                    }

                    for (int i = 0; i < paragraph.Text.Length; i++)
                    {
                        char character = paragraph.Text[i];
                        if (character == '\f')
                        {
                            pendingPageBreak = true;
                            continue;
                        }

                        text.Append(character);
                        characterAlignments.Add(paragraph.Alignment);
                        pageBreaksBefore.Add(pendingPageBreak);
                        pendingPageBreak = false;
                    }
                    if (paragraph.PageBreakAfter)
                        pendingPageBreak = true;
                    hasWrittenParagraph = true;
                }

                if (text.Length == 0 || string.IsNullOrWhiteSpace(text.ToString()))
                    throw new InvalidDataException("The Word document contains no readable text.");

                return new ImportedWordDocument(text.ToString(),
                    characterAlignments.ToArray(), pageBreaksBefore.ToArray());
            }
        }

        private static XDocument ReadXml(ZipArchiveEntry entry)
        {
            if (entry.Length > MaximumXmlCharacters)
                throw new InvalidDataException("The Word document contains an XML part that is too large to import.");

            var settings = new XmlReaderSettings
            {
                DtdProcessing = DtdProcessing.Prohibit,
                XmlResolver = null,
                MaxCharactersInDocument = MaximumXmlCharacters
            };
            using (Stream stream = entry.Open())
            using (XmlReader reader = XmlReader.Create(stream, settings))
                return XDocument.Load(reader);
        }

        private static Dictionary<string, WordStyle> ReadStyles(
            ZipArchive archive, out string defaultStyleId, out string defaultAlignment)
        {
            defaultStyleId = null;
            defaultAlignment = null;
            var styles = new Dictionary<string, WordStyle>(StringComparer.OrdinalIgnoreCase);
            ZipArchiveEntry entry = archive.GetEntry("word/styles.xml");
            if (entry == null)
                return styles;

            XDocument document = ReadXml(entry);
            if (document.Root == null)
                return styles;

            XElement documentDefaults = document.Root.Element(Word + "docDefaults");
            XElement paragraphDefaults = documentDefaults == null
                ? null : documentDefaults.Element(Word + "pPrDefault");
            XElement defaultParagraphProperties = paragraphDefaults == null
                ? null : paragraphDefaults.Element(Word + "pPr");
            defaultAlignment = GetWordAttribute(
                defaultParagraphProperties == null
                    ? null : defaultParagraphProperties.Element(Word + "jc"), "val");

            foreach (XElement element in document.Root.Elements(Word + "style"))
            {
                string id = GetWordAttribute(element, "styleId");
                string type = GetWordAttribute(element, "type");
                if (string.IsNullOrWhiteSpace(id)
                    || (!string.IsNullOrEmpty(type)
                        && !string.Equals(type, "paragraph", StringComparison.OrdinalIgnoreCase)))
                    continue;

                XElement paragraphProperties = element.Element(Word + "pPr");
                string styleName = GetWordAttribute(element.Element(Word + "name"), "val");
                styles[id] = new WordStyle
                {
                    BasedOn = GetWordAttribute(element.Element(Word + "basedOn"), "val"),
                    Alignment = GetWordAttribute(
                        paragraphProperties == null ? null : paragraphProperties.Element(Word + "jc"), "val"),
                    PageBreakBefore = GetOnOffValue(
                        paragraphProperties == null
                            ? null : paragraphProperties.Element(Word + "pageBreakBefore")),
                    IsHeading = IsHeadingName(id)
                        || IsHeadingName(styleName)
                        || HasOutlineLevel(paragraphProperties)
                };

                if (string.Equals(type, "paragraph", StringComparison.OrdinalIgnoreCase)
                    && IsOn(GetWordAttribute(element, "default")))
                    defaultStyleId = id;
            }

            return styles;
        }

        private static string ReadParagraphText(XElement paragraph)
        {
            var result = new StringBuilder();
            foreach (XElement element in paragraph.Descendants())
            {
                if (element.Name == Word + "t")
                    result.Append(element.Value);
                else if (element.Name == Word + "tab")
                    result.Append('\t');
                else if (element.Name == Word + "br")
                {
                    string breakType = GetWordAttribute(element, "type");
                    result.Append(string.Equals(breakType, "page", StringComparison.OrdinalIgnoreCase)
                        ? '\f' : '\n');
                }
                else if (element.Name == Word + "cr")
                    result.Append('\n');
            }

            return NormalizeParagraphText(result.ToString());
        }

        private static string NormalizeParagraphText(string value)
        {
            string normalized = (value ?? string.Empty).Replace("\r\n", "\n").Replace('\r', '\n');
            var result = new StringBuilder(normalized.Length);
            bool pendingLineBreak = false;

            for (int i = 0; i < normalized.Length; i++)
            {
                char current = normalized[i];
                if (current == '\n')
                {
                    pendingLineBreak = true;
                    continue;
                }

                if (pendingLineBreak)
                {
                    if (current == ' ' || current == '\t')
                        continue;

                    while (result.Length > 0
                        && (result[result.Length - 1] == ' ' || result[result.Length - 1] == '\t'))
                        result.Length--;
                    if (result.Length > 0)
                        result.Append('\n');
                    pendingLineBreak = false;
                }

                result.Append(current);
            }

            return result.ToString().TrimEnd(' ', '\t', '\r', '\n');
        }

        private static ImportedParagraphAlignment GetParagraphAlignment(XElement paragraph,
            IDictionary<string, WordStyle> styles, string defaultStyleId, string defaultAlignment)
        {
            XElement properties = paragraph.Element(Word + "pPr");
            string directAlignment = GetWordAttribute(
                properties == null ? null : properties.Element(Word + "jc"), "val");
            string styleId = GetWordAttribute(
                properties == null ? null : properties.Element(Word + "pStyle"), "val");
            if (string.IsNullOrWhiteSpace(styleId))
                styleId = defaultStyleId;

            bool isHeading = IsHeadingName(styleId) || HasOutlineLevel(properties);
            string inheritedAlignment = null;
            var visited = new HashSet<string>(StringComparer.OrdinalIgnoreCase);
            WordStyle style;
            while (!string.IsNullOrWhiteSpace(styleId)
                && visited.Add(styleId)
                && styles.TryGetValue(styleId, out style))
            {
                isHeading = isHeading || style.IsHeading;
                // The nearest style that defines alignment overrides its ancestors.
                if (inheritedAlignment == null && !string.IsNullOrWhiteSpace(style.Alignment))
                    inheritedAlignment = style.Alignment;
                styleId = style.BasedOn;
            }

            ImportedParagraphAlignment alignment;
            if (!string.IsNullOrWhiteSpace(directAlignment))
                return TryParseAlignment(directAlignment, out alignment)
                    ? alignment : ImportedParagraphAlignment.Left;
            if (!string.IsNullOrWhiteSpace(inheritedAlignment))
                return TryParseAlignment(inheritedAlignment, out alignment)
                    ? alignment : ImportedParagraphAlignment.Left;
            if (!string.IsNullOrWhiteSpace(defaultAlignment))
                return TryParseAlignment(defaultAlignment, out alignment)
                    ? alignment : ImportedParagraphAlignment.Left;

            // Heading styles without an explicit alignment still get a distinct,
            // centered treatment; explicit Word left/right alignment always wins.
            return isHeading ? ImportedParagraphAlignment.Center : ImportedParagraphAlignment.Left;
        }

        private static bool TryParseAlignment(string value, out ImportedParagraphAlignment alignment)
        {
            if (string.Equals(value, "center", StringComparison.OrdinalIgnoreCase)
                || string.Equals(value, "centerGroup", StringComparison.OrdinalIgnoreCase))
            {
                alignment = ImportedParagraphAlignment.Center;
                return true;
            }
            if (string.Equals(value, "right", StringComparison.OrdinalIgnoreCase)
                || string.Equals(value, "end", StringComparison.OrdinalIgnoreCase))
            {
                alignment = ImportedParagraphAlignment.Right;
                return true;
            }
            if (string.Equals(value, "left", StringComparison.OrdinalIgnoreCase)
                || string.Equals(value, "start", StringComparison.OrdinalIgnoreCase))
            {
                alignment = ImportedParagraphAlignment.Left;
                return true;
            }

            alignment = ImportedParagraphAlignment.Left;
            return false;
        }

        private static bool? GetOnOffValue(XElement element)
        {
            if (element == null)
                return null;
            string value = GetWordAttribute(element, "val");
            return string.IsNullOrWhiteSpace(value) || IsOn(value);
        }

        private static bool GetParagraphPageBreakBefore(XElement paragraph,
            IDictionary<string, WordStyle> styles, string defaultStyleId)
        {
            XElement properties = paragraph.Element(Word + "pPr");
            bool? directValue = GetOnOffValue(
                properties == null ? null : properties.Element(Word + "pageBreakBefore"));
            if (directValue.HasValue)
                return directValue.Value;

            string styleId = GetWordAttribute(
                properties == null ? null : properties.Element(Word + "pStyle"), "val");
            if (string.IsNullOrWhiteSpace(styleId))
                styleId = defaultStyleId;

            var visited = new HashSet<string>(StringComparer.OrdinalIgnoreCase);
            WordStyle style;
            while (!string.IsNullOrWhiteSpace(styleId)
                && visited.Add(styleId)
                && styles.TryGetValue(styleId, out style))
            {
                if (style.PageBreakBefore.HasValue)
                    return style.PageBreakBefore.Value;
                styleId = style.BasedOn;
            }

            return false;
        }

        private static bool HasNextPageSectionBreak(XElement paragraphProperties)
        {
            XElement sectionProperties = paragraphProperties == null
                ? null : paragraphProperties.Element(Word + "sectPr");
            if (sectionProperties == null)
                return false;

            string type = GetWordAttribute(sectionProperties.Element(Word + "type"), "val");
            return string.IsNullOrWhiteSpace(type)
                || string.Equals(type, "nextPage", StringComparison.OrdinalIgnoreCase)
                || string.Equals(type, "evenPage", StringComparison.OrdinalIgnoreCase)
                || string.Equals(type, "oddPage", StringComparison.OrdinalIgnoreCase);
        }

        private static bool IsHeadingName(string value)
        {
            if (string.IsNullOrWhiteSpace(value))
                return false;

            return value.IndexOf("heading", StringComparison.OrdinalIgnoreCase) >= 0
                || value.IndexOf("title", StringComparison.OrdinalIgnoreCase) >= 0
                || value.IndexOf("subtitle", StringComparison.OrdinalIgnoreCase) >= 0
                || value.IndexOf("заголов", StringComparison.OrdinalIgnoreCase) >= 0
                || value.IndexOf("название", StringComparison.OrdinalIgnoreCase) >= 0;
        }

        private static bool HasOutlineLevel(XElement properties)
        {
            if (properties == null)
                return false;

            XElement outline = properties.Element(Word + "outlineLvl");
            if (outline == null)
                return false;

            int level;
            return int.TryParse(GetWordAttribute(outline, "val"), NumberStyles.Integer,
                CultureInfo.InvariantCulture, out level) && level >= 0 && level < 9;
        }

        private static bool IsOn(string value)
        {
            return string.Equals(value, "1", StringComparison.OrdinalIgnoreCase)
                || string.Equals(value, "true", StringComparison.OrdinalIgnoreCase)
                || string.Equals(value, "on", StringComparison.OrdinalIgnoreCase);
        }

        private static string GetWordAttribute(XElement element, string attributeName)
        {
            if (element == null)
                return null;
            XAttribute attribute = element.Attribute(Word + attributeName);
            return attribute == null ? null : attribute.Value;
        }
    }
}
