namespace GrblPilot.Grbl;

public enum BoardIssueSeverity
{
    /// <summary>Запись запрещена.</summary>
    Blocking,

    /// <summary>Записать можно, но пользователь должен знать.</summary>
    Warning
}

public sealed record BoardProblem(string Code, BoardIssueSeverity Severity, string Message);

public sealed record BoardCheckResult(bool CanWrite, IReadOnlyList<BoardProblem> Problems)
{
    public IEnumerable<string> BlockingMessages =>
        Problems.Where(p => p.Severity == BoardIssueSeverity.Blocking).Select(p => p.Message);

    public string? FirstBlocking => Problems
        .FirstOrDefault(p => p.Severity == BoardIssueSeverity.Blocking)?.Message;

    public static BoardCheckResult Ok { get; } = new(true, Array.Empty<BoardProblem>());
}

/// <summary>
/// Проверки платы ПЕРЕД записью — только чтение «$$», ничего не меняем.
/// Правило проекта: GrblPilot не пишет «$»-настройки. Если плата не в том режиме —
/// останавливаемся и объясняем, что поправить руками.
///
/// Набор правил повторяет эталон (WindowsFormsApp1) плюс одно наше дополнение:
///   • $1 (step idle delay) должен существовать и быть &lt; 255;
///   • $32 (laser mode) должен быть 0 — иначе это лазерный режим, а не перо;
///   • $13 (report inches) должен быть 0 — иначе координаты в дюймах (наше правило).
/// </summary>
public static class BoardGuard
{
    /// <summary>Значение $1, при котором двигатели не отпускаются (GRBL: 255 = всегда включены).</summary>
    public const int StepIdleDelayAlwaysOn = 255;

    public static BoardCheckResult Check(GrblSettings? settings)
    {
        if (settings is null || settings.Count == 0)
        {
            return new BoardCheckResult(false, new[]
            {
                new BoardProblem("no-settings", BoardIssueSeverity.Blocking,
                    "Плата не ответила на «$$»: параметры прошивки не прочитаны, $1 неизвестен. " +
                    "Запись отменена, плата не изменена.")
            });
        }

        var problems = new List<BoardProblem>();

        // $1 — сколько миллисекунд двигатели держат ток после последнего шага.
        if (!settings.TryGetInt("$1", out var stepIdleDelay))
        {
            problems.Add(new BoardProblem("no-$1", BoardIssueSeverity.Blocking,
                "В ответе на «$$» нет строки «$1=…» (step idle delay). " +
                "Запись отменена, плата не изменена."));
        }
        else if (stepIdleDelay >= StepIdleDelayAlwaysOn)
        {
            // Раньше это блокировало запись. Проверено на станке: для привода с
            // рессорой всё наоборот — моторы ДОЛЖНЫ держать каретку, иначе перо
            // падает в паузах. Поэтому теперь это не запрет, а пояснение.
            problems.Add(new BoardProblem("$1-always-on", BoardIssueSeverity.Warning,
                $"$1={stepIdleDelay}: двигатели не отпускаются. Для привода с рессорой это " +
                "правильно — прижим не «съезжает» в паузах. Начало письма выставит $1=255."));
        }

        // $32 — режим лазера. Для пера должен быть 0.
        if (!settings.TryGetInt("$32", out var laserMode))
        {
            problems.Add(new BoardProblem("no-$32", BoardIssueSeverity.Warning,
                "Плата не сообщила $32 (laser mode). Если это GRBL 0.9 — параметра нет, это нормально; " +
                "проверьте, что перо/лазер управляются так, как ожидается."));
        }
        else if (laserMode != 0)
        {
            problems.Add(new BoardProblem("$32-on", BoardIssueSeverity.Blocking,
                $"$32={laserMode}: включён режим лазера. Для письма пером нужен $32=0 " +
                "(программа режим не переключает)."));
        }

        // $13 — отчёт в дюймах. Наше дополнение: G-code и калибровка у нас в мм.
        if (settings.TryGetInt("$13", out var reportInches) && reportInches != 0)
        {
            problems.Add(new BoardProblem("$13-inches", BoardIssueSeverity.Blocking,
                "$13=1: плата отчитывается в дюймах, а программа считает в миллиметрах. " +
                "Поставьте $13=0 вручную."));
        }

        var canWrite = problems.All(p => p.Severity != BoardIssueSeverity.Blocking);
        return new BoardCheckResult(canWrite, problems);
    }
}
