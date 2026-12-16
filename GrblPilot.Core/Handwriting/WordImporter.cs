using System.IO.Compression;
using System.Text;
using System.Xml.Linq;

namespace GrblPilot.Handwriting;

/// <summary>Paragraph alignment imported from a Word document.</summary>
public enum ImportedParagraphAlignment
{
    Left,
    Center,
    Right
}

/// <summary>Text and layout metadata imported from a DOCX file.</summary>
public sealed class ImportedWordDocument
{
    public string Text { get; }
    public ImportedParagraphAlignment[] AlignmentPerCharacter { get; }
    public bool[] PageBreakBefore { get; }

    public string FormatKey => string.Concat(
        string.Join(",", AlignmentPerCharacter.Select(value => (int)value)), "|",
        string.Join(",", PageBreakBefore.Select((value, index) => value ? index : -1)
            .Where(index => index >= 0)));

    public ImportedWordDocument(string text, ImportedParagraphAlignment[] alignments,
        bool[] pageBreakBefore)
    {
        ArgumentNullException.ThrowIfNull(text);
        ArgumentNullException.ThrowIfNull(alignments);
        ArgumentNullException.ThrowIfNull(pageBreakBefore);
        if (text.Length != alignments.Length || text.Length != pageBreakBefore.Length)
            throw new ArgumentException("Word layout arrays must match the imported text length.");
        Text = text;
        AlignmentPerCharacter = alignments;
        PageBreakBefore = pageBreakBefore;
    }
}

/// <summary>
/// Reads DOCX paragraphs without losing their left/center/right alignment or hard
/// page breaks. Handwriting keeps the plotter's own glyphs and wrapping algorithm.
/// </summary>
public static class WordImporter
{
    public static string ReadText(string path) => ReadDocument(path).Text;

    public static ImportedWordDocument ReadDocument(string path)
    {
        using var stream = File.OpenRead(path);
        using var archive = new ZipArchive(stream, ZipArchiveMode.Read);
        var documentEntry = archive.GetEntry("word/document.xml")
            ?? throw new InvalidDataException("В файле нет word/document.xml — это не документ Word.");

        XDocument document;
        using (var xml = documentEntry.Open())
            document = XDocument.Load(xml);

        XNamespace w = "http://schemas.openxmlformats.org/wordprocessingml/2006/main";
        var styleAlignments = ReadStyleAlignments(archive, w);
        var paragraphs = document.Descendants(w + "p").ToList();
        var text = new StringBuilder();
        var alignments = new List<ImportedParagraphAlignment>();
        var pageBreakBefore = new List<bool>();
        bool pendingPageBreak = false;
        ImportedParagraphAlignment previousAlignment = ImportedParagraphAlignment.Left;

        void Append(char character, ImportedParagraphAlignment alignment)
        {
            text.Append(character);
            alignments.Add(alignment);
            pageBreakBefore.Add(pendingPageBreak);
            pendingPageBreak = false;
        }

        for (int paragraphIndex = 0; paragraphIndex < paragraphs.Count; paragraphIndex++)
        {
            XElement paragraph = paragraphs[paragraphIndex];
            ImportedParagraphAlignment alignment = GetParagraphAlignment(paragraph, w, styleAlignments);

            if (paragraphIndex > 0)
                Append('\n', previousAlignment);

            XElement? paragraphProperties = paragraph.Element(w + "pPr");
            if (paragraphProperties?.Element(w + "pageBreakBefore") is not null)
                pendingPageBreak = true;

            foreach (XElement element in paragraph.Descendants())
            {
                if (element.Name == w + "t")
                {
                    foreach (char character in element.Value)
                        Append(character, alignment);
                }
                else if (element.Name == w + "tab")
                    Append('\t', alignment);
                else if (element.Name == w + "cr")
                    Append('\n', alignment);
                else if (element.Name == w + "br")
                {
                    string? breakType = (string?)element.Attribute(w + "type");
                    if (string.Equals(breakType, "page", StringComparison.OrdinalIgnoreCase))
                        pendingPageBreak = true;
                    else
                        Append('\n', alignment);
                }
                else if (element.Name == w + "lastRenderedPageBreak")
                    pendingPageBreak = true;
            }

            previousAlignment = alignment;
        }

        // Preserve historical behavior: discard trailing blank paragraphs and whitespace.
        while (text.Length > 0 && char.IsWhiteSpace(text[^1]))
        {
            text.Length--;
            alignments.RemoveAt(alignments.Count - 1);
            pageBreakBefore.RemoveAt(pageBreakBefore.Count - 1);
        }

        return new ImportedWordDocument(text.ToString(), alignments.ToArray(), pageBreakBefore.ToArray());
    }

    private static Dictionary<string, ImportedParagraphAlignment> ReadStyleAlignments(
        ZipArchive archive, XNamespace w)
    {
        var result = new Dictionary<string, ImportedParagraphAlignment>(StringComparer.Ordinal);
        var entry = archive.GetEntry("word/styles.xml");
        if (entry is null) return result;

        using var xml = entry.Open();
        var styles = XDocument.Load(xml);
        var definitions = new Dictionary<string, (string? BasedOn, ImportedParagraphAlignment? Alignment)>(StringComparer.Ordinal);
        foreach (XElement style in styles.Descendants(w + "style"))
        {
            string? id = (string?)style.Attribute(w + "styleId");
            if (string.IsNullOrWhiteSpace(id)) continue;
            string? value = (string?)style.Element(w + "pPr")?.Element(w + "jc")?.Attribute(w + "val");
            ImportedParagraphAlignment? alignment = TryParseAlignment(value, out var parsed)
                ? parsed
                : null;
            definitions[id] = ((string?)style.Element(w + "basedOn")?.Attribute(w + "val"), alignment);
        }

        foreach (string id in definitions.Keys)
        {
            var visited = new HashSet<string>(StringComparer.Ordinal);
            string? current = id;
            while (!string.IsNullOrWhiteSpace(current) && visited.Add(current)
                && definitions.TryGetValue(current, out var definition))
            {
                if (definition.Alignment is { } alignment)
                {
                    result[id] = alignment;
                    break;
                }
                current = definition.BasedOn;
            }
        }
        return result;
    }

    private static ImportedParagraphAlignment GetParagraphAlignment(XElement paragraph,
        XNamespace w, IReadOnlyDictionary<string, ImportedParagraphAlignment> styles)
    {
        XElement? properties = paragraph.Element(w + "pPr");
        string? directValue = (string?)properties?.Element(w + "jc")?.Attribute(w + "val");
        if (TryParseAlignment(directValue, out var direct)) return direct;

        string? styleId = (string?)properties?.Element(w + "pStyle")?.Attribute(w + "val");
        if (!string.IsNullOrWhiteSpace(styleId)
            && styles.TryGetValue(styleId, out var styleAlignment))
            return styleAlignment;
        return ImportedParagraphAlignment.Left;
    }

    private static bool TryParseAlignment(string? value, out ImportedParagraphAlignment alignment)
    {
        string? normalized = value?.ToLowerInvariant();
        alignment = normalized switch
        {
            "center" => ImportedParagraphAlignment.Center,
            "right" => ImportedParagraphAlignment.Right,
            _ => ImportedParagraphAlignment.Left
        };
        return normalized is "left" or "center" or "right";
    }
}
