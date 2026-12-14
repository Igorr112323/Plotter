using System.IO;
using System.IO.Compression;
using System.Text;
using System.Xml.Linq;

namespace GrblPilot.Handwriting;

/// <summary>
/// Чтение текста из документа Word (.docx). Формат — это zip с word/document.xml,
/// поэтому внешние библиотеки не нужны. Абзацы сохраняются как переводы строк.
/// </summary>
public static class WordImporter
{
    public static string ReadText(string path)
    {
        using var stream = File.OpenRead(path);
        using var archive = new ZipArchive(stream, ZipArchiveMode.Read);
        var entry = archive.GetEntry("word/document.xml")
                    ?? throw new InvalidDataException("В файле нет word/document.xml — это не документ Word.");

        using var xml = entry.Open();
        var doc = XDocument.Load(xml);
        XNamespace w = "http://schemas.openxmlformats.org/wordprocessingml/2006/main";

        var builder = new StringBuilder();
        foreach (var paragraph in doc.Descendants(w + "p"))
        {
            foreach (var text in paragraph.Descendants(w + "t"))
                builder.Append(text.Value);
            builder.Append('\n');
        }

        return builder.ToString().TrimEnd();
    }
}
