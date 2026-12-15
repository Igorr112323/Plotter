using System.Globalization;
using GrblPilot.Profiles;

namespace GrblPilot.Writing;

/// <summary>
/// Переводит штрихи (мм от левого верхнего угла листа) в G-code станка.
/// Лист может стоять криво и под любым углом: положение считается по четырём
/// снятым при калибровке углам, а не по предположению «X — вправо, Y — вверх».
/// </summary>
public static class GCodeWriter
{
    /// <summary>Программа письма. Поля листа берутся из калибровки.</summary>
    public static (List<string> Lines, string? Error) Build(
        CalibrationProfile profile,
        IReadOnlyList<PenStroke> strokes,
        double feedMmPerMin,
        string? penDownCommand,
        string? penUpCommand,
        bool penAlwaysDown)
    {
        if (profile.Corners.Count < 4)
            return (new List<string>(), "Сначала откалибруйте лист: нужны четыре угла.");

        var c1 = profile.Corners[0];   // верхний левый
        var c2 = profile.Corners[1];   // верхний правый
        var c3 = profile.Corners[3];   // нижний левый
        _ = profile.Corners[2];

        // Векторы «вправо по листу» и «вниз по листу» в координатах станка.
        var rightX = c2.X - c1.X;
        var rightY = c2.Y - c1.Y;
        var downX = c3.X - c1.X;
        var downY = c3.Y - c1.Y;

        var width = Math.Sqrt(rightX * rightX + rightY * rightY);
        var height = Math.Sqrt(downX * downX + downY * downY);
        if (width < 10 || height < 10)
            return (new List<string>(), "Снятые углы слишком близко друг к другу — откалибруйте лист заново.");

        var lines = new List<string>
        {
            "G21 ; миллиметры",
            "G90 ; абсолютные координаты"
        };

        // Привод пера: удержание моторов, верхний упор как Z0, прижим на press мм.
        // Команды пера из калибровки (M3/M5 и подобные) больше не используются:
        // на этом станке перо поднимает и опускает Z, а не шпиндель.
        _ = penDownCommand;
        _ = penUpCommand;

        // PenHomeMm = 0 → поиск упора выключен: Z0 берётся там, где перо стоит сейчас
        // (перо должно быть поднято). По умолчанию — 2 мм медленной доводки.
        lines.AddRange(PenDrive.Start(
            profile.PenHomeMm >= 0 ? profile.PenHomeMm : PenDrive.DefaultHomeMm,
            profile.PenInvertZ));

        lines.Add($"F{feedMmPerMin.ToString("0", CultureInfo.InvariantCulture)} ; подача письма");

        if (penAlwaysDown)
        {
            // Перо опущено постоянно: прижимаем один раз в начале и больше не трогаем Z.
            lines.Add(PenDrive.Down(
                profile.PenPressMm > 0 ? profile.PenPressMm : PenDrive.DefaultPressMm,
                profile.PenInvertZ));
        }

        var placed = false;
        StrokePoint? writingStart = null;
        foreach (var stroke in strokes)
        {
            if (stroke.Points.Count == 0) continue;

            var first = Map(stroke.Points[0]);
            writingStart ??= first;
            lines.Add($"G0 X{F(first.X)} Y{F(first.Y)}");
            // Перо уже прижато в начале программы; между штрихами поднимаем и опускаем.
            if (!penAlwaysDown)
                lines.Add(PenDrive.Down(
                    profile.PenPressMm > 0 ? profile.PenPressMm : PenDrive.DefaultPressMm,
                    profile.PenInvertZ));

            // Точки подряд: непрерывное движение пера.
            for (var i = 1; i < stroke.Points.Count; i++)
            {
                var p = Map(stroke.Points[i]);
                lines.Add($"G1 X{F(p.X)} Y{F(p.Y)}");
            }

            if (!penAlwaysDown) lines.Add(PenDrive.Up());
            placed = true;
        }

        if (!placed)
            return (new List<string>(), "Нет текста для письма.");

        // После последнего штриха всегда поднять перо, даже в режиме «перо постоянно
        // опущено»: возврат к первому месту письма должен пройти без следа на листе.
        lines.Add($"F{PenDrive.UpFeed.ToString("0", CultureInfo.InvariantCulture)} ; подача подъёма");
        lines.Add(PenDrive.Up());

        // Возвращаемся с поднятым пером к первой точке первого штриха (не к
        // машинному нулю и не к точке калибровки), затем опускаем перо там.
        if (writingStart is { } start)
        {
            lines.Add($"G0 X{F(start.X)} Y{F(start.Y)} ; возврат в начало письма");
            lines.Add(PenDrive.Down(
                profile.PenPressMm > 0 ? profile.PenPressMm : PenDrive.DefaultPressMm,
                profile.PenInvertZ));
        }

        // GRBL acknowledges buffered moves before they physically finish. A dwell
        // synchronizes with the planner, so end-of-job settings are sent only once
        // the return and final Z movement are actually complete.
        lines.Add("G4 P0.1 ; дождаться завершения движений перед освобождением моторов");

        return (lines, null);

        StrokePoint Map(StrokePoint page)
        {
            // Строго внутри снятого четырёхугольника: u и v ограничены 0..1.
            // Даже если лист стоит криво, ни одна точка не выйдет за калибровку.
            var u = Math.Clamp(page.X / width, 0.0, 1.0);    // 0..1 вправо по листу
            var v = Math.Clamp(page.Y / height, 0.0, 1.0);   // 0..1 вниз по листу
            return new StrokePoint(
                c1.X + rightX * u + downX * v,
                c1.Y + rightY * u + downY * v);
        }
    }

    private static string F(double value) =>
        value.ToString("0.000", CultureInfo.InvariantCulture);
}
