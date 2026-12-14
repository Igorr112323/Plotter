namespace GrblPilot.Grbl;

/// <summary>
/// Снимок параметров прошивки GRBL (ответ на «$$»).
/// GRBL печатает строки вида «$0=10», «$1=25», «$100=800.000», «$32=0», и в конце «ok».
/// Некоторые платы добавляют собственные имена: «$Laser/FullPower=1000».
/// Разбор намеренно «мягкий»: что не распознано — просто не попадает в словарь,
/// а вызывающий код отдельно спрашивает, есть ли нужный параметр.
/// </summary>
public sealed class GrblSettings
{
    private readonly Dictionary<string, string> _values = new(StringComparer.OrdinalIgnoreCase);

    public GrblSettings(IEnumerable<string> rawLines)
    {
        RawLines = rawLines.ToList();

        foreach (var line in RawLines)
        {
            var text = line.Trim();
            if (text.Length < 3 || text[0] != '$') continue;

            var eq = text.IndexOf('=');
            if (eq < 2) continue;

            var name = text[..eq].Trim();
            var value = text[(eq + 1)..].Trim();
            if (name.Length == 0) continue;

            _values[name] = value;
        }
    }

    /// <summary>Все строки, как их прислала плата (для журнала/диагностики).</summary>
    public IReadOnlyList<string> RawLines { get; }

    public int Count => _values.Count;

    public bool Contains(string name) => _values.ContainsKey(name);

    public string? this[string name] => _values.TryGetValue(name, out var v) ? v : null;

    public IReadOnlyDictionary<string, string> Values => _values;

    public static GrblSettings Empty { get; } = new(Array.Empty<string>());

    /// <summary>«$1=25» → 25. false, если параметра нет или значение не целое.</summary>
    public bool TryGetInt(string name, out int value)
    {
        value = 0;
        if (!_values.TryGetValue(name, out var text)) return false;

        // Встречаются значения с точкой («$1=25.0») — принимаем и их.
        if (int.TryParse(text, System.Globalization.NumberStyles.Integer,
                System.Globalization.CultureInfo.InvariantCulture, out value))
            return true;

        if (double.TryParse(text, System.Globalization.NumberStyles.Float,
                System.Globalization.CultureInfo.InvariantCulture, out var d) &&
            !double.IsNaN(d) && !double.IsInfinity(d))
        {
            value = (int)Math.Round(d);
            return true;
        }

        return false;
    }

    public bool TryGetDouble(string name, out double value)
    {
        value = 0;
        return _values.TryGetValue(name, out var text)
               && double.TryParse(text, System.Globalization.NumberStyles.Float,
                   System.Globalization.CultureInfo.InvariantCulture, out value)
               && !double.IsNaN(value) && !double.IsInfinity(value);
    }

    /// <summary>Похоже ли это на настоящий ответ $$ (а не на «ok» и пустоту).</summary>
    public bool LooksLikeSettingsDump => _values.ContainsKey("$0") || _values.ContainsKey("$1")
                                        || _values.ContainsKey("$100");
}
