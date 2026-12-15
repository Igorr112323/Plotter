using System.Globalization;

namespace GrblPilot.Writing;

/// <summary>
/// Привод пера, проверенный на реальном станке (класс BtWriter: каретка на рессоре,
/// прижим через язычок). Ровное письмо без линий между буквами даёт только такая
/// последовательность:
///
///   1. во время письма моторы держат каретку (<c>$1=255</c>), чтобы оси не
///      сместились под нагрузкой; после штатного завершения <c>$1=250</c> возвращает
///      короткий idle timeout, и моторы отпускаются через 250 мс простоя;
///   2. ноль Z — верхний упор, найденный медленной доводкой (<c>F180</c>).
///      В этом положении перо свободно (не касается бумаги);
///   3. перо вверх — <c>G1 Z0</c>, перо вниз — <c>G1 Z±press</c>. Никаких пауз
///      (<c>G4</c>) и никаких возвратов «до упора» на каждой букве: перебег в упор
///      заставляет мотор терять шаги, и прижим постепенно слабеет.
/// </summary>
public static class PenDrive
{
    /// <summary>Глубина прижима по умолчанию, мм (подбирается под бумагу/перо).</summary>
    public const double DefaultPressMm = 5.0;

    /// <summary>Доводка до верхнего упора при поиске нуля, мм.</summary>
    public const double DefaultHomeMm = 2.0;

    public const double UpFeed = 3000;
    public const double DownFeed = 1000;
    public const double HomeFeed = 180;
    /// <summary>После штатного письма отпустить моторы через 250 мс простоя.</summary>
    public const int MotorIdleDelayMs = 250;
    public static string ReleaseMotors() => $"$1={MotorIdleDelayMs}";

    /// <summary>Координата прижима: при invert «вниз» — это плюс Z.</summary>
    public static double DownZ(double pressMm, bool invert) =>
        invert ? Math.Abs(pressMm) : -Math.Abs(pressMm);

    /// <summary>Смещение к верхнему упору (в сторону подъёма пера).</summary>
    public static double HomeDelta(double homeMm, bool invert) =>
        invert ? -Math.Abs(homeMm) : Math.Abs(homeMm);

    /// <summary>
    /// Начало работы: включить удержание моторов, найти верхний упор, объявить его Z0.
    /// </summary>
    public static IReadOnlyList<string> Start(double homeMm, bool invert)
    {
        var lines = new List<string>
        {
            // ВАЖНО: у $-команд GRBL не допускает хвостовых пояснений — только «$1=255»,
            // иначе «error:2» и печать не начинается.
            "$1=255"
        };

        if (homeMm > 0.05)
        {
            // Ищем верхний упор: это движение ТОЛЬКО по Z (перо вверх-вниз).
            // Каретка по XY при этом стоит на месте, за границы листа ничего не уходит.
            lines.Add("G91");
            lines.Add($"G1 Z{N(HomeDelta(homeMm, invert))} F{N(HomeFeed)} ; перо к верхнему упору (только Z)");
            lines.Add("G90");
        }

        lines.Add("G92 Z0 ; здесь перо свободно");
        return lines;
    }

    public static string Down(double pressMm, bool invert) =>
        $"G1 Z{N(DownZ(pressMm, invert))} F{N(DownFeed)} ; перо вниз";

    public static string Up() => $"G1 Z0 F{N(UpFeed)} ; перо вверх";

    private static string N(double value) =>
        value.ToString("0.000", CultureInfo.InvariantCulture);
}
