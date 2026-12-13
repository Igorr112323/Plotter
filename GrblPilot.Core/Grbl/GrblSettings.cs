using System.Globalization;
using System.Text.RegularExpressions;

namespace GrblPilot.Grbl;

/// <summary>
/// Настройки GRBL из ответа на «$$». Ничего не выдумываем: что станок не прислал,
/// того в словаре нет. Описания — по документации GRBL (settings.md).
/// </summary>
public sealed partial class GrblSettings
{
    public Dictionary<int, double> Values { get; } = new();

    public static readonly Dictionary<int, string> Descriptions = new()
    {
        [0] = "Длительность шага (мкс)",
        [1] = "Задержка шага (мс)",
        [2] = "Инверсия импульсов шага (маска)",
        [3] = "Инверсия направления осей (маска: 1=X, 2=Y, 4=Z)",
        [4] = "Инверсия выхода enable",
        [5] = "Инверсия контактов лимитов",
        [6] = "Инверсия пробника",
        [10] = "Маска отчёта состояния",
        [11] = "Допуск отклонения (мм)",
        [12] = "Точность дуги (мм)",
        [13] = "Отчёт в дюймах",
        [20] = "Мягкие лимиты",
        [21] = "Жёсткие лимиты",
        [22] = "Поиск нуля (homing) включён",
        [23] = "Маска направления homing",
        [24] = "Скорость поиска нуля (мм/мин)",
        [25] = "Скорость подхода при homing (мм/мин)",
        [26] = "Антидребезг концевиков (мс)",
        [27] = "Отход от концевика при homing (мм)",
        [30] = "Обороты шпинделя, максимум",
        [31] = "Обороты шпинделя, минимум",
        [32] = "Лазерный режим",
        [100] = "Шагов на мм — X",
        [101] = "Шагов на мм — Y",
        [102] = "Шагов на мм — Z",
        [110] = "Максимальная скорость X (мм/мин)",
        [111] = "Максимальная скорость Y (мм/мин)",
        [112] = "Максимальная скорость Z (мм/мин)",
        [120] = "Ускорение X (мм/с²)",
        [121] = "Ускорение Y (мм/с²)",
        [122] = "Ускорение Z (мм/с²)",
        [130] = "Максимальный ход X (мм)",
        [131] = "Максимальный ход Y (мм)",
        [132] = "Максимальный ход Z (мм)"
    };

    [GeneratedRegex(@"^\$(?<num>\d+)=(?<val>-?\d+(?:\.\d+)?)")]
    private static partial Regex SettingRegex();

    public void Add(string line)
    {
        var m = SettingRegex().Match(line);
        if (!m.Success) return;
        if (!int.TryParse(m.Groups["num"].Value, out var number)) return;
        if (!double.TryParse(m.Groups["val"].Value, NumberStyles.Float,
                CultureInfo.InvariantCulture, out var value)) return;
        Values[number] = value;
    }

    public double? Get(int number) => Values.TryGetValue(number, out var v) ? v : null;

    public string Describe(int number)
    {
        var desc = Descriptions.TryGetValue(number, out var d) ? d : "(параметр прошивки)";
        return Get(number) is { } value
            ? $"${number} = {value.ToString(CultureInfo.InvariantCulture)} — {desc}"
            : $"${number} — {desc}";
    }

    /// <summary>Инверсия направления по оси из $3 — как её понимает прошивка.</summary>
    public bool IsAxisInverted(int axisIndex)
    {
        var mask = (int)(Get(3) ?? 0);
        return (mask & (1 << axisIndex)) != 0;
    }

    public bool SoftLimitsEnabled => (Get(20) ?? 0) >= 1;
    public bool HardLimitsEnabled => (Get(21) ?? 0) >= 1;
    public bool HomingEnabled => (Get(22) ?? 0) >= 1;
}
