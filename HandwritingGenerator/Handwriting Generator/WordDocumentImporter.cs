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
    internal sealed class ImportedWordDocument
    {
        public string Text { get; private set; }
        public bool[] CenteredCharacters { get; private set; }

        public ImportedWordDocument(string text, bool[] centeredCharacters)
        {
            Text = text ?? string.Empty;
            CenteredCharacters = centeredCharacters ?? new bool[Text.Length];
            if (CenteredCharacters.Length != Text.Length)
                throw new ArgumentException("Paragraph formatting does not match the document text.", "centeredCharacters");
        }
    }

    /// <summary>
    /// Reads DOCX paragraphs and the formatting needed by the handwriting renderer.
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
            public bool IsHeading;
        }

        private sealed class Paragraph
        {
            public string Text;
            public bool IsCentered;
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
                    if (string.IsNullOrWhiteSpace(paragraphText))
                        continue;

                    paragraphs.Add(new Paragraph
                    {
                        Text = paragraphText,
                        IsCentered = IsCenteredParagraph(
                            element, styles, defaultStyleId, defaultAlignment)
                    });
                }

                if (paragraphs.Count == 0)
                    throw new InvalidDataException("The Word document contains no readable text.");

                var text = new StringBuilder();
                var centeredCharacters = new List<bool>();
                for (int paragraphIndex = 0; paragraphIndex < paragraphs.Count; paragraphIndex++)
                {
                    if (paragraphIndex > 0)
                    {
                        // One line break separates paragraphs; no empty row is inserted.
                        text.Append('\n');
                        centeredCharacters.Add(false);
                    }

                    Paragraph paragraph = paragraphs[paragraphIndex];
                    text.Append(paragraph.Text);
                    for (int i = 0; i < paragraph.Text.Length; i++)
                        centeredCharacters.Add(paragraph.IsCentered);
                }

                return new ImportedWordDocument(text.ToString(), centeredCharacters.ToArray());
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
                else if (element.Name == Word + "br" || element.Name == Word + "cr")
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

            return result.ToString().TrimEnd();
        }

        private static bool IsCenteredParagraph(XElement paragraph,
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

            if (!string.IsNullOrWhiteSpace(directAlignment))
                return string.Equals(directAlignment, "center", StringComparison.OrdinalIgnoreCase);
            if (!string.IsNullOrWhiteSpace(inheritedAlignment))
                return string.Equals(inheritedAlignment, "center", StringComparison.OrdinalIgnoreCase);
            if (!string.IsNullOrWhiteSpace(defaultAlignment))
                return string.Equals(defaultAlignment, "center", StringComparison.OrdinalIgnoreCase);

            // Heading styles without an explicit alignment still get a distinct,
            // centered treatment; a Word-authored left/right alignment always wins.
            return isHeading;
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
