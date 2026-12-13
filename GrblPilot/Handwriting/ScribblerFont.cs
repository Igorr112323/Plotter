using System;
using System.Collections.Concurrent;
using System.Collections.Generic;
using System.Globalization;
using System.IO;
using System.IO.Compression;
using System.Reflection;
using System.Text;
using System.Text.RegularExpressions;
using System.Windows;
using System.Windows.Media;
using System.Xml;
using System.Xml.Linq;

// Adapted from the Scribbler project; the full MIT notice is embedded in Resources/ScribblerFont.LICENSE.txt.
namespace GrblPilot.Handwriting
{
    internal sealed class ScribblerSvgGraphic
    {
        public Geometry Geometry { get; private set; }
        public Rect ViewBox { get; private set; }
        public double AspectRatio { get; private set; }

        public ScribblerSvgGraphic(Geometry geometry, Rect viewBox, double aspectRatio)
        {
            Geometry = geometry;
            ViewBox = viewBox;
            AspectRatio = aspectRatio;
        }
    }

    internal sealed class ScribblerGlyph
    {
        private readonly Lazy<ScribblerSvgGraphic> graphic;

        public char Character { get; private set; }
        public string Name { get; private set; }
        public Point Input { get; private set; }
        public Point Output { get; private set; }
        public Rect Bounds { get; private set; }

        internal ScribblerGlyph(char character, string name, Point input, Point output,
            Rect bounds, Lazy<ScribblerSvgGraphic> graphic)
        {
            Character = character;
            Name = name;
            Input = input;
            Output = output;
            Bounds = bounds;
            this.graphic = graphic;
        }

        public double GetAdvanceWidth(double fontHeight)
        {
            ScribblerSvgGraphic source = graphic.Value;
            double itemScale = GetScale(fontHeight);
            return source.AspectRatio * itemScale * Bounds.Width;
        }

        public double GetFullWidth(double fontHeight)
        {
            ScribblerSvgGraphic source = graphic.Value;
            return source.AspectRatio * GetScale(fontHeight);
        }

        public Point GetConnectionPoint(double cursorX, double cursorY, double fontHeight, bool useOutput)
        {
            ScribblerSvgGraphic source = graphic.Value;
            double itemScale = GetScale(fontHeight);
            double fullWidth = source.AspectRatio * itemScale;
            double fullHeight = itemScale;
            Point point = useOutput ? Output : Input;

            // Scribbler stores connection points and limits as fractions of the full
            // SVG item. The renderer's cursor marks the top-left of the limits box.
            return new Point(
                cursorX + (point.X - Bounds.X) * fullWidth,
                cursorY + (point.Y - Bounds.Y) * fullHeight);
        }

        public void Draw(DrawingContext context, double cursorX, double cursorY,
            double fontHeight, Brush brush, double strokeWidth)
        {
            if (context == null) throw new ArgumentNullException("context");
            ScribblerSvgGraphic source = graphic.Value;
            double itemScale = GetScale(fontHeight);
            double boxWidth = source.AspectRatio;
            double viewportScale = Math.Min(
                boxWidth / source.ViewBox.Width,
                1.0 / source.ViewBox.Height);
            double viewportOffsetX = (boxWidth - source.ViewBox.Width * viewportScale) / 2.0;
            double viewportOffsetY = (1.0 - source.ViewBox.Height * viewportScale) / 2.0;
            double geometryScale = viewportScale * itemScale;
            double translateX = cursorX - Bounds.X * boxWidth * itemScale
                + (viewportOffsetX - source.ViewBox.X * viewportScale) * itemScale;
            double translateY = cursorY - Bounds.Y * itemScale
                + (viewportOffsetY - source.ViewBox.Y * viewportScale) * itemScale;

            var transform = new MatrixTransform(new Matrix(
                geometryScale, 0.0, 0.0, geometryScale, translateX, translateY));
            if (transform.CanFreeze)
                transform.Freeze();

            // Scribbler rewrites each SVG stroke-width to the pen width in scene
            // units before QSvgRenderer scales the viewBox. Convert that same
            // scene-space width back to the SVG's local coordinates; passing the
            // final pixel width directly would make the rendered stroke far too thin.
            double localStrokeWidth = strokeWidth * source.ViewBox.Height * Bounds.Height / fontHeight;
            if (ScribblerFont.StrokeOnly)
                localStrokeWidth = 0.0;
            var pen = new Pen(brush, localStrokeWidth)
            {
                StartLineCap = PenLineCap.Round,
                EndLineCap = PenLineCap.Round,
                LineJoin = PenLineJoin.Round
            };
            if (pen.CanFreeze)
                pen.Freeze();

            context.PushTransform(transform);
            context.DrawGeometry(null, pen, source.Geometry);
            context.Pop();
        }

        private double GetScale(double fontHeight)
        {
            if (Bounds.Height <= 0.0 || fontHeight <= 0.0
                || double.IsNaN(fontHeight) || double.IsInfinity(fontHeight))
                throw new InvalidDataException("The Scribbler glyph has invalid font metrics: " + Name);

            return fontHeight / Bounds.Height;
        }
    }

    /// <summary>
    /// Loads the original Scribbler DefaultFont.ini metrics and SVG glyph outlines
    /// from the embedded default-font archive.
    /// </summary>
    internal sealed class ScribblerFont
    {
        /// <summary>
        /// Рисовать только контур линии, без заливки. Иначе у плоттера перекрывающиеся
        /// штрихи (соединения букв, «заливка» толстого пера) превращались в чёрные
        /// пятна вместо тонкой линии — предпросмотр расходился с тем, что пишет перо.
        /// </summary>
        public static bool StrokeOnly { get; set; }

        private const string FontResourceName = "GrblPilot.Resources.ScribblerDefaultFont.zip";
        private const uint SymbolDataListType = 127;
        private const string SymbolDataListTypeName = "QList<SymbolData>";
        private static readonly Lazy<ScribblerFont> defaultFont = new Lazy<ScribblerFont>(LoadDefaultFont);
        private static readonly ConcurrentDictionary<string, Lazy<ScribblerSvgGraphic>> graphics
            = new ConcurrentDictionary<string, Lazy<ScribblerSvgGraphic>>(StringComparer.Ordinal);
        private static readonly Regex CoordinatePattern = new Regex(
            @"[-+]?(?:\d*\.\d+|\d+\.?\d*)(?:[eE][-+]?\d+)?", RegexOptions.Compiled);
        private static readonly Regex SvgLengthPattern = new Regex(
            @"^\s*([-+]?(?:\d+(?:\.\d*)?|\.\d+)(?:[eE][-+]?\d+)?)\s*([a-zA-Z%]*)\s*$",
            RegexOptions.Compiled);
        private readonly Dictionary<char, List<ScribblerGlyph>> symbols;

        private ScribblerFont(Dictionary<char, List<ScribblerGlyph>> symbols)
        {
            this.symbols = symbols;
        }

        public static ScribblerFont Default { get { return defaultFont.Value; } }

        public IEnumerable<char> Characters { get { return symbols.Keys; } }

        public IList<ScribblerGlyph> GetVariants(char character)
        {
            List<ScribblerGlyph> variants;
            return symbols.TryGetValue(character, out variants) ? variants : null;
        }

        public bool TryGetGlyph(char character, out ScribblerGlyph glyph)
        {
            List<ScribblerGlyph> variants;
            if (symbols.TryGetValue(character, out variants) && variants.Count != 0)
            {
                glyph = variants[0];
                return true;
            }

            glyph = null;
            return false;
        }

        private static ScribblerFont LoadDefaultFont()
        {
            using (Stream stream = OpenFontResource())
            using (ZipArchive archive = new ZipArchive(stream, ZipArchiveMode.Read, false))
            {
                ZipArchiveEntry ini = archive.GetEntry("Font/DefaultFont.ini");
                if (ini == null)
                    throw new InvalidDataException("The embedded Scribbler font has no DefaultFont.ini.");

                var symbols = new Dictionary<char, List<ScribblerGlyph>>();
                using (var reader = new StreamReader(ini.Open(), Encoding.UTF8, true))
                {
                    string line;
                    while ((line = reader.ReadLine()) != null)
                    {
                        int equals = line.IndexOf('=');
                        if (equals <= 0 || line[0] == '[')
                            continue;

                        string key = DecodeIniKey(line.Substring(0, equals));
                        char character;
                        if (!TryResolveCharacter(key, out character))
                            continue;

                        List<ScribblerGlyph> glyphs = ParseGlyphRecords(line.Substring(equals + 1), character);
                        if (glyphs.Count == 0)
                            continue;

                        List<ScribblerGlyph> existing;
                        if (!symbols.TryGetValue(character, out existing))
                        {
                            existing = new List<ScribblerGlyph>();
                            symbols.Add(character, existing);
                        }
                        existing.AddRange(glyphs);
                    }
                }

                if (symbols.Count == 0)
                    throw new InvalidDataException("The embedded Scribbler font contains no usable glyphs.");

                // QMultiMap::insertMulti() puts a newly inserted duplicate before
                // earlier values, and values(key) iterates in key order. Match that
                // reverse insertion order so qrand() selects the same SVG variant.
                foreach (List<ScribblerGlyph> variants in symbols.Values)
                    variants.Reverse();

                return new ScribblerFont(symbols);
            }
        }

        private static Stream OpenFontResource()
        {
            Stream stream = Assembly.GetExecutingAssembly().GetManifestResourceStream(FontResourceName);
            if (stream == null)
                throw new InvalidOperationException("The embedded Scribbler font resource is missing: " + FontResourceName);
            return stream;
        }

        private static Lazy<ScribblerSvgGraphic> GetGraphic(string name)
        {
            return graphics.GetOrAdd(name, delegate(string key)
            {
                return new Lazy<ScribblerSvgGraphic>(delegate { return LoadGraphic(key); });
            });
        }

        private static ScribblerSvgGraphic LoadGraphic(string name)
        {
            using (Stream stream = OpenFontResource())
            using (ZipArchive archive = new ZipArchive(stream, ZipArchiveMode.Read, false))
            {
                ZipArchiveEntry entry = archive.GetEntry("Font/" + name);
                if (entry == null)
                    throw new InvalidDataException("The embedded Scribbler font is missing glyph " + name + ".");
                using (Stream svg = entry.Open())
                    return ParseSvg(svg);
            }
        }

        private static string DecodeIniKey(string key)
        {
            key = key.Replace("\\\\", "\\");
            if (key.StartsWith("UpperCase\\", StringComparison.Ordinal))
                key = key.Substring("UpperCase\\".Length);
            if (key == "slash") return "/";
            if (key == "backslash") return "\\";

            return Regex.Replace(key, @"%U([0-9A-Fa-f]{4})|%([0-9A-Fa-f]{2})", delegate(Match match)
            {
                string hex = match.Groups[1].Success ? match.Groups[1].Value : match.Groups[2].Value;
                return ((char)int.Parse(hex, NumberStyles.HexNumber, CultureInfo.InvariantCulture)).ToString();
            });
        }

        private static bool TryResolveCharacter(string name, out char character)
        {
            character = '\0';
            if (string.IsNullOrEmpty(name))
                return false;

            switch (name)
            {
                case "space": character = ' '; return true;
                case "tab": character = '\t'; return true;
                case "slash": character = '/'; return true;
                case "backslash": character = '\\'; return true;
                case "minus_1": character = '\u2013'; return true;
                case "minus_2": character = '\u2014'; return true;
                case "quotedblleft": character = '\u201c'; return true;
                case "quotedblright": character = '\u201d'; return true;
                case "guillemotleft": character = '\u00ab'; return true;
                case "guillemotright": character = '\u00bb'; return true;
                case "numero": character = '\u2116'; return true;
            }

            string cleaned = name;
            if (cleaned.EndsWith("_1", StringComparison.Ordinal)
                || cleaned.EndsWith("_2", StringComparison.Ordinal))
                cleaned = cleaned.Substring(0, cleaned.Length - 2);

            if (cleaned.Length == 1)
            {
                character = cleaned[0];
                return true;
            }

            if (cleaned.StartsWith("uni", StringComparison.OrdinalIgnoreCase) && cleaned.Length == 7)
            {
                int code;
                if (int.TryParse(cleaned.Substring(3), NumberStyles.HexNumber,
                    CultureInfo.InvariantCulture, out code))
                {
                    character = (char)code;
                    return true;
                }
            }
            if (cleaned.StartsWith("u", StringComparison.OrdinalIgnoreCase)
                && cleaned.Length >= 5 && cleaned.Length <= 7)
            {
                int code;
                if (int.TryParse(cleaned.Substring(1), NumberStyles.HexNumber,
                    CultureInfo.InvariantCulture, out code))
                {
                    character = (char)code;
                    return true;
                }
            }

            return false;
        }

        private static List<ScribblerGlyph> ParseGlyphRecords(string value, char character)
        {
            var glyphs = new List<ScribblerGlyph>();
            byte[] bytes = DecodeVariantBytes(value);
            if (bytes == null)
                return glyphs;

            int offset = 0;
            uint type = ReadUInt32(bytes, ref offset);
            int typeNameLength = ReadLength(bytes, ref offset);
            EnsureAvailable(bytes, offset, typeNameLength);
            string typeName = Encoding.ASCII.GetString(bytes, offset, typeNameLength).TrimEnd('\0');
            offset += typeNameLength;
            int count = ReadLength(bytes, ref offset);

            if (type != SymbolDataListType || typeName != SymbolDataListTypeName)
                throw new InvalidDataException("The embedded Scribbler font contains an unsupported metadata record.");
            if (count > 1000)
                throw new InvalidDataException("The embedded Scribbler font contains an unreasonable glyph count.");

            for (int i = 0; i < count; i++)
            {
                int nameLength = ReadLength(bytes, ref offset);
                if (nameLength <= 0 || nameLength % 2 != 0)
                    throw new InvalidDataException("A Scribbler glyph has an invalid SVG filename.");
                EnsureAvailable(bytes, offset, nameLength);
                string name = Encoding.BigEndianUnicode.GetString(bytes, offset, nameLength);
                offset += nameLength;
                if (name.IndexOf('/') >= 0 || name.IndexOf('\\') >= 0)
                    throw new InvalidDataException("A Scribbler glyph contains an invalid SVG filename.");

                double inputX = ReadDouble(bytes, ref offset);
                double inputY = ReadDouble(bytes, ref offset);
                double outputX = ReadDouble(bytes, ref offset);
                double outputY = ReadDouble(bytes, ref offset);
                double boundsX = ReadDouble(bytes, ref offset);
                double boundsY = ReadDouble(bytes, ref offset);
                double boundsWidth = ReadDouble(bytes, ref offset);
                double boundsHeight = ReadDouble(bytes, ref offset);

                if (!IsFinite(inputX) || !IsFinite(inputY) || !IsFinite(outputX) || !IsFinite(outputY)
                    || !IsFinite(boundsX) || !IsFinite(boundsY) || !IsFinite(boundsWidth)
                    || !IsFinite(boundsHeight) || boundsWidth <= 0.0 || boundsHeight <= 0.0)
                    continue;

                var bounds = new Rect(boundsX, boundsY, boundsWidth, boundsHeight);
                glyphs.Add(new ScribblerGlyph(character, name,
                    new Point(inputX, inputY), new Point(outputX, outputY), bounds, GetGraphic(name)));
            }

            if (offset != bytes.Length)
                throw new InvalidDataException("The embedded Scribbler font metadata has trailing data.");
            return glyphs;
        }

        private static byte[] DecodeVariantBytes(string value)
        {
            value = value.Trim();
            if (value.Length >= 2 && value[0] == '"' && value[value.Length - 1] == '"')
                value = value.Substring(1, value.Length - 2);

            const string prefix = "@Variant(";
            if (!value.StartsWith(prefix, StringComparison.Ordinal) || value.Length <= prefix.Length
                || value[value.Length - 1] != ')')
                return null;

            var bytes = new List<byte>(value.Length);
            int end = value.Length - 1;
            for (int i = prefix.Length; i < end; i++)
            {
                char current = value[i];
                if (current != '\\')
                {
                    if (current > byte.MaxValue)
                        throw new InvalidDataException("The Scribbler font metadata contains a non-byte character.");
                    bytes.Add((byte)current);
                    continue;
                }

                i++;
                if (i >= end)
                    throw new InvalidDataException("The Scribbler font metadata ends with an incomplete escape.");

                char escape = value[i];
                if (escape == 'x')
                {
                    int hexStart = i + 1;
                    int hexEnd = hexStart;
                    while (hexEnd < end && hexEnd - hexStart < 2 && IsHexDigit(value[hexEnd]))
                        hexEnd++;
                    if (hexEnd == hexStart)
                        throw new InvalidDataException("The Scribbler font metadata contains an invalid hex escape.");
                    bytes.Add((byte)int.Parse(value.Substring(hexStart, hexEnd - hexStart),
                        NumberStyles.HexNumber, CultureInfo.InvariantCulture));
                    i = hexEnd - 1;
                    continue;
                }

                byte decoded;
                switch (escape)
                {
                    case '0': decoded = 0; break;
                    case 'a': decoded = 7; break;
                    case 'b': decoded = 8; break;
                    case 't': decoded = 9; break;
                    case 'n': decoded = 10; break;
                    case 'v': decoded = 11; break;
                    case 'f': decoded = 12; break;
                    case 'r': decoded = 13; break;
                    case '\\': decoded = 92; break;
                    case '"': decoded = 34; break;
                    case '\'': decoded = 39; break;
                    default:
                        if (escape >= '1' && escape <= '7')
                        {
                            int octalStart = i;
                            int octalEnd = i + 1;
                            while (octalEnd < end && octalEnd - octalStart < 3
                                && value[octalEnd] >= '0' && value[octalEnd] <= '7')
                                octalEnd++;
                            decoded = (byte)Convert.ToInt32(value.Substring(octalStart, octalEnd - octalStart), 8);
                            i = octalEnd - 1;
                        }
                        else
                        {
                            throw new InvalidDataException("The Scribbler font metadata contains an unknown escape.");
                        }
                        break;
                }
                bytes.Add(decoded);
            }
            return bytes.ToArray();
        }

        private static bool IsHexDigit(char value)
        {
            return value >= '0' && value <= '9'
                || value >= 'a' && value <= 'f'
                || value >= 'A' && value <= 'F';
        }

        private static uint ReadUInt32(byte[] bytes, ref int offset)
        {
            EnsureAvailable(bytes, offset, 4);
            uint value = ((uint)bytes[offset] << 24)
                | ((uint)bytes[offset + 1] << 16)
                | ((uint)bytes[offset + 2] << 8)
                | bytes[offset + 3];
            offset += 4;
            return value;
        }

        private static int ReadLength(byte[] bytes, ref int offset)
        {
            uint length = ReadUInt32(bytes, ref offset);
            if (length > int.MaxValue)
                throw new InvalidDataException("The Scribbler font metadata contains an invalid length.");
            return (int)length;
        }

        private static double ReadDouble(byte[] bytes, ref int offset)
        {
            EnsureAvailable(bytes, offset, 8);
            byte[] value = new byte[8];
            Buffer.BlockCopy(bytes, offset, value, 0, value.Length);
            if (BitConverter.IsLittleEndian)
                Array.Reverse(value);
            offset += value.Length;
            return BitConverter.ToDouble(value, 0);
        }

        private static void EnsureAvailable(byte[] bytes, int offset, int count)
        {
            if (offset < 0 || count < 0 || offset > bytes.Length - count)
                throw new InvalidDataException("The embedded Scribbler font metadata is truncated.");
        }

        private static bool IsFinite(double value)
        {
            return !double.IsNaN(value) && !double.IsInfinity(value);
        }

        private static ScribblerSvgGraphic ParseSvg(Stream stream)
        {
            var settings = new XmlReaderSettings
            {
                DtdProcessing = DtdProcessing.Ignore,
                XmlResolver = null
            };
            XDocument document;
            using (XmlReader reader = XmlReader.Create(stream, settings))
                document = XDocument.Load(reader);

            XElement root = document.Root;
            if (root == null)
                throw new InvalidDataException("A Scribbler SVG has no root element.");

            MatchCollection viewBoxValues = CoordinatePattern.Matches((string)root.Attribute("viewBox") ?? string.Empty);
            if (viewBoxValues.Count != 4)
                throw new InvalidDataException("A Scribbler SVG has an invalid viewBox.");

            Rect originalViewBox = new Rect(
                ParseNumber(viewBoxValues[0].Value), ParseNumber(viewBoxValues[1].Value),
                ParseNumber(viewBoxValues[2].Value), ParseNumber(viewBoxValues[3].Value));
            if (originalViewBox.Width <= 0.0 || originalViewBox.Height <= 0.0)
                throw new InvalidDataException("A Scribbler SVG has an empty viewBox.");

            double defaultWidth = ParseSvgLengthInMillimeters((string)root.Attribute("width"));
            double defaultHeight = ParseSvgLengthInMillimeters((string)root.Attribute("height"));
            if (defaultWidth <= 0.0 || defaultHeight <= 0.0)
                throw new InvalidDataException("A Scribbler SVG has invalid default dimensions.");
            double aspectRatio = defaultWidth / defaultHeight;

            // Match Scribbler's scaleViewBox(): adding half a viewport of padding
            // around the original artwork keeps widened pen strokes from clipping.
            Rect viewBox = new Rect(
                originalViewBox.X - originalViewBox.Width / 2.0,
                originalViewBox.Y - originalViewBox.Height / 2.0,
                originalViewBox.Width * 2.0,
                originalViewBox.Height * 2.0);

            var group = new GeometryGroup { FillRule = FillRule.Nonzero };
            foreach (XElement element in root.DescendantsAndSelf())
            {
                string name = element.Name.LocalName;
                if (name == "path")
                {
                    string data = (string)element.Attribute("d");
                    if (!string.IsNullOrWhiteSpace(data))
                        group.Children.Add(Geometry.Parse(data));
                }
                else if (name == "line")
                {
                    var line = new StreamGeometry();
                    using (StreamGeometryContext context = line.Open())
                    {
                        context.BeginFigure(new Point(GetDouble(element, "x1"), GetDouble(element, "y1")), false, false);
                        context.LineTo(new Point(GetDouble(element, "x2"), GetDouble(element, "y2")), true, false);
                    }
                    group.Children.Add(line);
                }
                else if (name == "polyline" || name == "polygon")
                {
                    string points = (string)element.Attribute("points");
                    MatchCollection matches = CoordinatePattern.Matches(points ?? string.Empty);
                    if (matches.Count < 4 || matches.Count % 2 != 0)
                        continue;

                    var polyline = new StreamGeometry();
                    using (StreamGeometryContext context = polyline.Open())
                    {
                        context.BeginFigure(new Point(ParseNumber(matches[0].Value), ParseNumber(matches[1].Value)),
                            false, name == "polygon");
                        for (int i = 2; i < matches.Count; i += 2)
                            context.LineTo(new Point(ParseNumber(matches[i].Value), ParseNumber(matches[i + 1].Value)), true, false);
                    }
                    group.Children.Add(polyline);
                }
            }

            if (group.Children.Count == 0)
                throw new InvalidDataException("A Scribbler SVG has no drawable geometry.");
            if (group.CanFreeze)
                group.Freeze();
            return new ScribblerSvgGraphic(group, viewBox, aspectRatio);
        }

        private static double ParseSvgLengthInMillimeters(string value)
        {
            Match match = SvgLengthPattern.Match(value ?? string.Empty);
            if (!match.Success)
                throw new InvalidDataException("A Scribbler SVG has an invalid width or height.");

            double number = ParseNumber(match.Groups[1].Value);
            string unit = match.Groups[2].Value.ToLowerInvariant();
            switch (unit)
            {
                case "mm": return number;
                case "cm": return number * 10.0;
                case "in": return number * 25.4;
                case "pt": return number * 25.4 / 72.0;
                case "pc": return number * 25.4 / 6.0;
                case "":
                case "px": return number * 25.4 / 96.0;
                default:
                    throw new InvalidDataException("A Scribbler SVG uses an unsupported dimension unit: " + unit);
            }
        }

        private static double GetDouble(XElement element, string attribute)
        {
            string value = (string)element.Attribute(attribute);
            return string.IsNullOrEmpty(value) ? 0.0 : ParseNumber(value);
        }

        private static double ParseNumber(string value)
        {
            double number;
            return double.TryParse(value, NumberStyles.Float, CultureInfo.InvariantCulture, out number) ? number : 0.0;
        }
    }
}
