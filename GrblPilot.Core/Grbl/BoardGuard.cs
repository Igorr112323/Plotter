using System.Globalization;

namespace GrblPilot.Grbl;

/// <summary>
/// Проверка настроек платы ПЕРЕД записью. Только чтение: программа никогда не пишет $-настройки.
/// Вход: строки ответа на «$$». Если плата не готова, запись не начинается, а пользователь
/// получает инструкцию. Значения платы программа сама не меняет.
/// </summary>
public static class BoardGuard
{
    /// <summary>Вернуть текст ошибки или null, если плата готова к записи.</summary>
    public static string? Check(IReadOnlyList<string> settingsLines)
    {
        var values = Parse(settingsLines);

        if (!values.TryGetValue(1, out var idle))
            return "Не удалось прочитать $1 у платы — запись отменена, плата не изменена.";

        if (idle >= 255)
            return "На плате $1=255: моторы не отключаются после движения. Запись отменена, плата не изменена. " +
                   "Вручную отправьте $1=250 (см. README, раздел «Вернуть моторы»), затем запустите запись снова.";

        if (!values.TryGetValue(13, out var inches))
            return "Не удалось прочитать $13 у платы — запись отменена, плата не изменена. " +
                   "Проверьте, что станок работает в миллиметрах.";

        if (inches != 0)
            return "Плата в дюймах ($13=1). Запись отменена, плата не изменена. " +
                   "Переключите станок в миллиметры вручную, программа параметры не меняет.";

        if (!values.TryGetValue(32, out var laser))
            return "Не удалось прочитать $32 у платы — запись отменена, плата не изменена.";

        if (laser != 0)
            return "Плата не в режиме письма ($32 не равно 0). Запись отменена, плата не изменена. " +
                   "Переключите режим вручную, программа параметры не меняет.";

        return null;
    }

    /// <summary>Разбор строк вида «$1=250» в словарь номер → значение.</summary>
    public static Dictionary<int, double> Parse(IReadOnlyList<string> lines)
    {
        var result = new Dictionary<int, double>();
        foreach (var raw in lines)
        {
            var line = raw.Trim();
            if (!line.StartsWith('$')) continue;
            var eq = line.IndexOf('=');
            if (eq <= 1) continue;
            if (!int.TryParse(line.AsSpan(1, eq - 1), NumberStyles.None, CultureInfo.InvariantCulture, out var id)) continue;
            if (!double.TryParse(line.AsSpan(eq + 1), NumberStyles.Float, CultureInfo.InvariantCulture, out var value)) continue;
            result[id] = value;
        }
        return result;
    }
}
