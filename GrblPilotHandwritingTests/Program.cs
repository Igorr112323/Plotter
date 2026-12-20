using System.Reflection;
using System.Windows;
using System.Windows.Media;
using GrblPilot.Handwriting;
using GrblPilot.Profiles;
using GrblPilot.Writing;

namespace GrblPilot.HandwritingTests;

internal static class Program
{
    [STAThread]
    private static int Main()
    {
        var application = new Application();
        var profile = new CalibrationProfile
        {
            Corners = new List<CornerPoint>
            {
                new() { X = 10, Y = 20 }, new() { X = 220, Y = 20 },
                new() { X = 220, Y = 317 }, new() { X = 10, Y = 317 }
            }
        };
        var engine = new HandwritingEngine();
        var signatures = new HashSet<string>(StringComparer.Ordinal);
        const string sample = "Привет, мир! Hello 123.";

        Console.WriteLine("Проверка предпросмотра и G-code для всех стилей");
        foreach (HandwritingStyleOption style in HandwritingEngine.AvailableStyles)
        {
            HandwritingEngine.Result result = engine.Build(profile, sample, 8,
                styleId: style.Id);
            if (result.Error is not null)
                return Fail(style.Name + ": " + result.Error);
            int pointCount = result.Strokes.Sum(stroke => stroke.Points.Count);
            int drawableStrokeCount = result.Strokes.Count(stroke => stroke.Points.Count >= 2);
            if (result.Strokes.Count == 0 || drawableStrokeCount == 0)
            {
                string drawingDetails = DescribeDifferentHandwritingDrawing(style.Id, sample);
                return Fail($"{style.Name}: получено {result.Strokes.Count} штрихов / {pointCount} точек, "
                    + "но нет ни одного рисуемого штриха. " + drawingDetails);
            }
            if (result.Preview is null || result.RenderPreview(320, 440) is null)
                return Fail(style.Name + ": предпросмотр не сформирован.");

            var (gcode, gcodeError) = GCodeWriter.Build(profile, result.Strokes,
                profile.WriteFeedMmPerMin, profile.PenDownCommand, profile.PenUpCommand,
                profile.PenAlwaysDown, GCodeWriter.MinimumWritingBoundaryDistanceMm);
            if (gcodeError is not null)
                return Fail(style.Name + ": G-code: " + gcodeError);
            if (!gcode.Any(line => line.StartsWith("G53 G1 X", StringComparison.Ordinal)))
                return Fail(style.Name + ": G-code не содержит рисующих перемещений.");

            signatures.Add(Signature(result.Strokes));
            Console.WriteLine($"  OK  {style.Name}: {result.Strokes.Count} штрихов, {gcode.Count} команд");
        }

        if (HandwritingEngine.AvailableStyles.Count != 17)
            return Fail("Список должен включать Scribbler по умолчанию и 16 новых стилей.");
        if (signatures.Count < 16)
            return Fail("Геометрия стилей не отличается друг от друга.");

        application.Shutdown();
        Console.WriteLine("Все стили сформировали предпросмотр и G-code.");
        return 0;
    }

    private static string DescribeDifferentHandwritingDrawing(string styleId, string text)
    {
        try
        {
            Type rendererType = typeof(HandwritingEngine).Assembly.GetType(
                "GrblPilot.Handwriting.DifferentHandwritingRenderer", throwOnError: true)!;
            MethodInfo build = rendererType.GetMethod("Build",
                BindingFlags.Static | BindingFlags.NonPublic)!;
            object page = build.Invoke(null, new object?[]
            {
                styleId, text, 210.0, 297.0, 8.0,
                HandwritingEngine.TopInsetMm, HandwritingEngine.ContentInsetMm, null
            })!;
            Type pageType = page.GetType();
            BindingFlags flags = BindingFlags.Instance | BindingFlags.Public | BindingFlags.NonPublic;
            string? error = (string?)pageType.GetProperty("Error", flags)?.GetValue(page);
            string? normalizedText = (string?)pageType.GetProperty("NormalizedText", flags)?.GetValue(page);
            int consumedLength = (int)(pageType.GetProperty("ConsumedLength", flags)?.GetValue(page) ?? 0);
            var drawing = (DrawingGroup?)pageType.GetProperty("Drawing", flags)?.GetValue(page);
            if (drawing is null)
                return $"renderer drawing missing; error={error ?? "none"}; textLength={normalizedText?.Length ?? -1}; consumed={consumedLength}.";

            int groups = 0, geometryDrawings = 0, figures = 0, segments = 0;
            Rect bounds = Rect.Empty;
            var geometrySamples = new List<string>();
            void Visit(Drawing current)
            {
                if (current is DrawingGroup group)
                {
                    groups++;
                    foreach (Drawing child in group.Children) Visit(child);
                }
                else if (current is GeometryDrawing geometryDrawing)
                {
                    geometryDrawings++;
                    bounds.Union(geometryDrawing.Bounds);
                    Geometry geometry = geometryDrawing.Geometry;
                    PathGeometry path = geometry.GetFlattenedPathGeometry();
                    figures += path.Figures.Count;
                    segments += path.Figures.Sum(figure => figure.Segments.Count);
                    if (geometrySamples.Count < 2)
                    {
                        string value = geometry.ToString();
                        geometrySamples.Add($"{geometry.GetType().Name}(empty={geometry.IsEmpty}, "
                            + $"bounds={geometry.Bounds}, flattened={path.Figures.Count}, "
                            + $"text={value[..Math.Min(value.Length, 100)]})");
                    }
                }
            }

            Visit(drawing);
            return $"renderer: error={error ?? "none"}; textLength={normalizedText?.Length ?? -1}; "
                + $"consumed={consumedLength}; groups={groups}; drawings={geometryDrawings}; "
                + $"figures={figures}; segments={segments}; bounds={bounds}; "
                + string.Join("; ", geometrySamples);
        }
        catch (Exception exception)
        {
            return "renderer diagnostics failed: " + (exception.InnerException ?? exception).Message;
        }
    }

    private static string Signature(IReadOnlyList<PenStroke> strokes)
    {
        var values = new List<string>();
        foreach (PenStroke stroke in strokes)
        foreach (StrokePoint point in stroke.Points.Take(24))
            values.Add($"{point.X:0.###},{point.Y:0.###}");
        return string.Join(";", values);
    }

    private static int Fail(string message)
    {
        Console.Error.WriteLine("FAIL: " + message);
        return 1;
    }
}
