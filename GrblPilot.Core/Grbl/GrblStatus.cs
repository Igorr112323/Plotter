using System.Globalization;
using System.Text.RegularExpressions;

namespace GrblPilot.Grbl;

public enum GrblState
{
    Unknown,
    Idle,
    Run,
    Jog,
    Hold,
    Door,
    Home,
    Alarm,
    Check,
    Sleep
}

/// <summary>
/// Разобранный отчёт о состоянии GRBL 1.1:
/// &lt;Idle|MPos:0.000,0.000,0.000|FS:0,0|Pn:XYZ|WCO:0.000,0.000,0.000&gt;
/// </summary>
public sealed partial class GrblStatus
{
    public GrblState State { get; init; }
    public string RawState { get; init; } = "";
    public double[]? MachinePosition { get; init; }
    public double[]? WorkPosition { get; init; }
    public double[]? WorkOffset { get; init; }
    public string Pins { get; init; } = "";
    public string? FeedRate { get; init; }

    public double? X => MachinePosition is { Length: > 0 } p ? p[0] : null;
    public double? Y => MachinePosition is { Length: > 1 } p ? p[1] : null;
    public double? Z => MachinePosition is { Length: > 2 } p ? p[2] : null;

    public bool IsReadyForJog => State is GrblState.Idle or GrblState.Jog;

    public string StateTitle => State switch
    {
        GrblState.Idle => "Готов",
        GrblState.Run => "Выполняет движение",
        GrblState.Jog => "Ручное перемещение",
        GrblState.Hold => "Пауза",
        GrblState.Door => "Открыта дверца",
        GrblState.Home => "Поиск нуля",
        GrblState.Alarm => "Авария — движение заблокировано",
        GrblState.Check => "Проверка G-code",
        GrblState.Sleep => "Спит",
        _ => "Неизвестно"
    };

    public string StateExplanation => State switch
    {
        GrblState.Alarm => "Станок в состоянии ALARM: движение запрещено. Снимите аварию ($X) или выполните Home.",
        GrblState.Hold => "Станок на паузе. Нажмите «Продолжить», чтобы возобновить.",
        GrblState.Run => "Станок движется. Джог станет доступен после остановки.",
        GrblState.Home => "Идёт поиск нуля, дождитесь окончания.",
        GrblState.Unknown => "Состояние ещё не получено от станка.",
        _ => ""
    };

    [GeneratedRegex(@"^<(?<state>[A-Za-z]+)(?<rest>.*)>$")]
    private static partial Regex StatusRegex();

    [GeneratedRegex(@"(MPos|WPos|WCO):(?<values>-?\d+(?:\.\d+)?(?:,-?\d+(?:\.\d+)?)*)")]
    private static partial Regex PositionRegex();

    [GeneratedRegex(@"Pn:(?<pins>[A-Za-z]+)")]
    private static partial Regex PinsRegex();

    [GeneratedRegex(@"FS:(?<feed>-?\d+(?:\.\d+)?),\d+")]
    private static partial Regex FeedRegex();

    public static GrblStatus? TryParse(string line)
    {
        var m = StatusRegex().Match(line.Trim());
        if (!m.Success) return null;

        var rawState = m.Groups["state"].Value;
        GrblState state = rawState switch
        {
            "Idle" => GrblState.Idle,
            "Run" => GrblState.Run,
            "Jog" => GrblState.Jog,
            "Hold" => GrblState.Hold,
            "Door" => GrblState.Door,
            "Home" => GrblState.Home,
            "Alarm" => GrblState.Alarm,
            "Check" => GrblState.Check,
            "Sleep" => GrblState.Sleep,
            _ => GrblState.Unknown
        };

        var rest = m.Groups["rest"].Value;
        double[]? mpos = null, wpos = null, wco = null;
        foreach (Match pm in PositionRegex().Matches(rest))
        {
            var values = ParseValues(pm.Groups["values"].Value);
            switch (pm.Groups[1].Value)
            {
                case "MPos": mpos = values; break;
                case "WPos": wpos = values; break;
                case "WCO": wco = values; break;
            }
        }

        var pins = PinsRegex().Match(rest);
        var feed = FeedRegex().Match(rest);

        return new GrblStatus
        {
            State = state,
            RawState = rawState,
            MachinePosition = mpos,
            WorkPosition = wpos,
            WorkOffset = wco,
            Pins = pins.Success ? pins.Groups["pins"].Value : "",
            FeedRate = feed.Success ? feed.Groups["feed"].Value : null
        };
    }

    private static double[] ParseValues(string raw)
    {
        var parts = raw.Split(',', StringSplitOptions.RemoveEmptyEntries);
        var result = new double[parts.Length];
        for (int i = 0; i < parts.Length; i++)
        {
            double.TryParse(parts[i], NumberStyles.Float, CultureInfo.InvariantCulture, out result[i]);
        }
        return result;
    }
}
