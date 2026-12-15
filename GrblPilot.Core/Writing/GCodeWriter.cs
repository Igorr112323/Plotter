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
    /// <summary>Контур отступает внутрь от снятой кромки, чтобы перо не ушло за бумагу.</summary>
    public const double OutlineInsetMm = 2.0;

    /// <summary>
    /// G-code для рамки по калибровке. Рисует внутри четырёхугольника, снятого
    /// по часовой стрелке, и проверяет геометрию до отправки команд станку.
    /// </summary>
    public static (List<string> Lines, string? Error) BuildOutline(CalibrationProfile profile)
    {
        if (profile.Corners.Count < 4)
            return (new List<string>(), "Сначала снимите четыре угла листа.");
        if (!double.IsFinite(profile.WriteFeedMmPerMin)
            || profile.WriteFeedMmPerMin < 1 || profile.WriteFeedMmPerMin > 12000)
            return (new List<string>(), "Подача пера должна быть от 1 до 12000 мм/мин.");
        if (!double.IsFinite(profile.PenHomeMm) || profile.PenHomeMm > 20)
            return (new List<string>(), "Ход поиска нуля Z должен быть конечным и не больше 20 мм.");
        if (!double.IsFinite(profile.PenPressMm) || profile.PenPressMm > 20)
            return (new List<string>(), "Прижим пера должен быть конечным и не больше 20 мм.");

        var corners = profile.Corners.Take(4)
            .Select(point => new StrokePoint(point.X, point.Y))
            .ToArray();
        if (corners.Any(point => !double.IsFinite(point.X) || !double.IsFinite(point.Y)))
            return (new List<string>(), "В калибровке есть некорректные координаты.");

        double signedArea = 0;
        for (int i = 0; i < corners.Length; i++)
        {
            StrokePoint a = corners[i];
            StrokePoint b = corners[(i + 1) % corners.Length];
            signedArea += a.X * b.Y - b.X * a.Y;
            if (Distance(a, b) < OutlineInsetMm * 2.5)
                return (new List<string>(), "Стороны листа слишком короткие для безопасной рамки.");
        }
        if (Math.Abs(signedArea) < 200.0)
            return (new List<string>(), "Калибровка образует слишком маленькую или вырожденную область.");

        double orientation = Math.Sign(signedArea);
        for (int i = 0; i < corners.Length; i++)
        {
            StrokePoint previous = corners[(i + corners.Length - 1) % corners.Length];
            StrokePoint current = corners[i];
            StrokePoint next = corners[(i + 1) % corners.Length];
            var incoming = new StrokePoint(current.X - previous.X, current.Y - previous.Y);
            var outgoing = new StrokePoint(next.X - current.X, next.Y - current.Y);
            double turn = Cross(incoming, outgoing);
            if (Math.Abs(turn) < 1e-6 || Math.Sign(turn) != orientation)
                return (new List<string>(), "Углы должны образовывать выпуклый контур в порядке обхода листа.");
        }

        var shiftedLines = new (StrokePoint Start, StrokePoint Direction)[corners.Length];
        for (int i = 0; i < corners.Length; i++)
        {
            StrokePoint start = corners[i];
            StrokePoint end = corners[(i + 1) % corners.Length];
            double dx = end.X - start.X;
            double dy = end.Y - start.Y;
            double length = Math.Sqrt(dx * dx + dy * dy);
            double nx = orientation > 0 ? -dy / length : dy / length;
            double ny = orientation > 0 ? dx / length : -dx / length;
            shiftedLines[i] = (
                new StrokePoint(start.X + nx * OutlineInsetMm, start.Y + ny * OutlineInsetMm),
                new StrokePoint(dx, dy));
        }

        var outline = new StrokePoint[corners.Length];
        for (int i = 0; i < corners.Length; i++)
        {
            var previous = shiftedLines[(i + corners.Length - 1) % corners.Length];
            var next = shiftedLines[i];
            double denominator = Cross(previous.Direction, next.Direction);
            if (Math.Abs(denominator) < 1e-8)
                return (new List<string>(), "Соседние стороны калибровки почти параллельны.");

            var between = new StrokePoint(
                next.Start.X - previous.Start.X,
                next.Start.Y - previous.Start.Y);
            double t = Cross(between, next.Direction) / denominator;
            outline[i] = new StrokePoint(
                previous.Start.X + t * previous.Direction.X,
                previous.Start.Y + t * previous.Direction.Y);
            if (!double.IsFinite(outline[i].X) || !double.IsFinite(outline[i].Y)
                || !IsInside(outline[i]))
                return (new List<string>(), "Не удалось построить безопасную рамку внутри контура.");
        }

        var lines = new List<string> { "G21 ; миллиметры", "G90 ; абсолютные координаты" };
        lines.AddRange(PenDrive.Start(
            profile.PenHomeMm >= 0 ? profile.PenHomeMm : PenDrive.DefaultHomeMm,
            profile.PenInvertZ));
        lines.Add($"F{profile.WriteFeedMmPerMin.ToString("0", CultureInfo.InvariantCulture)} ; подача контура");
        lines.Add($"G0 X{F(outline[0].X)} Y{F(outline[0].Y)} ; старт рамки");
        lines.Add(PenDrive.Down(
            profile.PenPressMm > 0 ? profile.PenPressMm : PenDrive.DefaultPressMm,
            profile.PenInvertZ));
        for (int i = 1; i <= outline.Length; i++)
        {
            StrokePoint point = outline[i % outline.Length];
            lines.Add($"G1 X{F(point.X)} Y{F(point.Y)} ; сторона рамки");
        }
        lines.Add(PenDrive.Up());
        lines.Add("G4 P0.1 ; дождаться завершения контура");
        return (lines, null);

        bool IsInside(StrokePoint point)
        {
            for (int edge = 0; edge < corners.Length; edge++)
            {
                StrokePoint a = corners[edge];
                StrokePoint b = corners[(edge + 1) % corners.Length];
                var direction = new StrokePoint(b.X - a.X, b.Y - a.Y);
                var relative = new StrokePoint(point.X - a.X, point.Y - a.Y);
                if (orientation * Cross(direction, relative) < 1e-6)
                    return false;
            }
            return true;
        }

        static double Cross(StrokePoint a, StrokePoint b) => a.X * b.Y - a.Y * b.X;
        static double Distance(StrokePoint a, StrokePoint b)
        {
            double dx = b.X - a.X;
            double dy = b.Y - a.Y;
            return Math.Sqrt(dx * dx + dy * dy);
        }
    }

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

        // Легаси-флаг PenAlwaysDown намеренно не применяется: штрихи символов и
        // пробелы разделены холостыми переездами, а перо обязано подниматься перед
        // каждым таким переездом. Иначе G0 рисует прямые линии между буквами/словами.
        _ = penAlwaysDown;

        var placed = false;
        StrokePoint? writingStart = null;
        foreach (var stroke in strokes)
        {
            if (stroke.Points.Count == 0) continue;

            var first = Map(stroke.Points[0]);
            writingStart ??= first;
            lines.Add($"G0 X{F(first.X)} Y{F(first.Y)}");
            // Каждый раздельный штрих начинается с поднятым пером на холостом ходе.
            lines.Add(PenDrive.Down(
                profile.PenPressMm > 0 ? profile.PenPressMm : PenDrive.DefaultPressMm,
                profile.PenInvertZ));

            // Точки подряд: непрерывное движение пера.
            for (var i = 1; i < stroke.Points.Count; i++)
            {
                var p = Map(stroke.Points[i]);
                lines.Add($"G1 X{F(p.X)} Y{F(p.Y)}");
            }

            lines.Add(PenDrive.Up());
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
