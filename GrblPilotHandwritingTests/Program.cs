using System.Windows;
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
                return Fail($"{style.Name}: получено {result.Strokes.Count} штрихов / {pointCount} точек, "
                    + "но нет ни одного рисуемого штриха.");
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
