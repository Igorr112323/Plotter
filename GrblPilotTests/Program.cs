using System.Globalization;
using GrblPilot.Grbl;
using GrblPilot.Profiles;
using GrblPilot.Writing;

namespace GrblPilot.Tests;

/// <summary>
/// Проверки без железа: разбор состояния станка, формат команд, калибровки
/// (независимость и сохранение границ листа) и сквозной сценарий на виртуальном GRBL.
/// Запуск: dotnet run --project GrblPilotTests
/// </summary>
internal static class Program
{
    private static int _failed;

    private static int Main()
    {
        Console.WriteLine("GrblPilot — проверки");

        TestStatusParsing();
        TestCommands();
        TestPenDrive();
        TestCalibration();
        TestAxisMapping();
        EndToEnd();
        TestGCode();

        Console.WriteLine();
        Console.WriteLine(_failed == 0
            ? "Все проверки пройдены."
            : $"Провалено проверок: {_failed}");
        return _failed == 0 ? 0 : 1;
    }

    private static void Check(string name, bool condition, string? detail = null)
    {
        if (condition)
        {
            Console.WriteLine($"  OK   {name}");
            return;
        }
        _failed++;
        Console.WriteLine($"  FAIL {name}{(detail is null ? "" : ": " + detail)}");
    }

    private static void TestStatusParsing()
    {
        Console.WriteLine("\n[состояние станка]");
        var idle = GrblStatus.TryParse("<Idle|MPos:10.000,-2.500,1.000|FS:0,0|Pn:XYZ>");
        Check("Idle разобран", idle is { State: GrblState.Idle });
        Check("X = 10", idle!.X == 10);
        Check("Y = -2.5", idle.Y == -2.5);
        Check("Z = 1", idle.Z == 1);
        Check("входы XYZ", idle.Pins == "XYZ");
        Check("готов к движению", idle.IsReadyForJog);

        var alarm = GrblStatus.TryParse("<Alarm|MPos:0.000,0.000,0.000>");
        Check("Alarm распознан", alarm is { State: GrblState.Alarm });
        Check("в Alarm движение запрещено", !alarm!.IsReadyForJog);

        var jog = GrblStatus.TryParse("<Jog|MPos:1.000,1.000,0.000|FS:500,0>");
        Check("Jog распознан и не блокирует движение", jog is { State: GrblState.Jog } && jog.IsReadyForJog);

        Check("мусор не ломает парсер", GrblStatus.TryParse("ok") is null);
        Check("ошибка не считается состоянием", GrblStatus.TryParse("error:9") is null);
    }

    private static void TestCommands()
    {
        Console.WriteLine("\n[команды]");
        var move = $"G1 X{1d.ToString("0.###", CultureInfo.InvariantCulture)} " +
                   $"F{1000d.ToString("0", CultureInfo.InvariantCulture)}";
        Check("перемещение в нашем формате", move == "G1 X1 F1000");
        Check("минус сохраняет знак", (-10d).ToString("0.###", CultureInfo.InvariantCulture) == "-10");
        Check("дробный шаг через точку",
            (0.5).ToString("0.###", CultureInfo.InvariantCulture) == "0.5");

        var pen = "G90 G21 G1 Z" + (-0.5).ToString("0.###", CultureInfo.InvariantCulture) + " F300";
        Check("опускание пера по Z", pen == "G90 G21 G1 Z-0.5 F300");
    }

    private static void TestPenDrive()
    {
        Console.WriteLine("\n[привод пера WordPlotter-style]");
        var start = PenDrive.Start(2, invert: true);
        Check("начало удерживает моторы", start[0] == "$1=255");
        Check("начало пера переключает G91 → медленный ход Z → G90 → Z0",
            start.Count == 5 && start[1] == "G91" &&
            start[2].StartsWith("G1 Z-2.000 F180", StringComparison.Ordinal) &&
            start[3] == "G90" && start[4].StartsWith("G92 Z0", StringComparison.Ordinal));
        Check("вниз = +Z при invert", PenDrive.Down(5, invert: true).StartsWith("G1 Z5.000 F1000"));
        Check("вверх = Z0", PenDrive.Up().StartsWith("G1 Z0 F3000"));
        Check("после письма задаётся немедленное отпускание моторов",
            PenDrive.ReleaseMotors() == "$1=0");
        Check("invert меняет знак вниз", PenDrive.Down(5, invert: false).StartsWith("G1 Z-5.000 F1000"));
    }

    private static void TestCalibration()
    {
        Console.WriteLine("\n[калибровки]");
        var dir = Path.Combine(Path.GetTempPath(), "grblpilot-tests-" + Guid.NewGuid().ToString("N"));
        try
        {
            var store = new ProfileStore(dir);
            Check("новая папка пуста", store.LoadAll().Count == 0);

            var a4 = new CalibrationProfile { Name = "A4" };
            var notebook = new CalibrationProfile { Name = "Тетрадь" };
            store.Save(a4);
            store.Save(notebook);
            Check("записи без границ листа в списке не показываются", store.LoadAll().Count == 0);

            a4.Corners = new List<CornerPoint>
            {
                new() { X = 10, Y = 20 },
                new() { X = 220, Y = 20 },
                new() { X = 220, Y = 317 },
                new() { X = 10, Y = 317 }
            };
            a4.UpdateBounds();
            store.Save(a4);

            notebook.Corners = new List<CornerPoint>
            {
                new() { X = 0, Y = 0 },
                new() { X = 165, Y = 0 },
                new() { X = 165, Y = 240 },
                new() { X = 0, Y = 240 }
            };
            notebook.UpdateBounds();
            store.Save(notebook);

            var afterA4 = store.LoadAll();
            Check("две калибровки с границами видны", afterA4.Count == 2);
            Check("у калибровок разные Id", a4.Id != notebook.Id);
            var savedA4 = afterA4.First(p => p.Id == a4.Id);
            var savedNb = afterA4.First(p => p.Id == notebook.Id);
            Check("границы A4 сохранены", savedA4.OriginX == 10 && savedA4.EndX == 220);
            Check("размер посчитан", savedA4.WidthMm == 210 && savedA4.HeightMm == 297);
            Check("четыре угла сохранены", savedA4.Corners.Count == 4);
            Check("размер из углов: 210×297",
                savedA4.WidthMm == 210 && savedA4.HeightMm == 297);
            Check("границы тетради из углов", savedNb.WidthMm == 165 && savedNb.HeightMm == 240);
            Check("калибровка A4 не изменила размеры тетради",
                savedNb.WidthMm == 165 && savedNb.HeightMm == 240);

            savedNb.OriginX = 0;
            savedNb.WidthMm = 165;
            store.Save(savedNb);
            var afterNb = store.LoadAll();
            Check("правка тетради не сбросила A4",
                afterNb.First(p => p.Id == a4.Id).WidthMm == 210);
            Check("свои данные у тетради",
                afterNb.First(p => p.Id == notebook.Id).WidthMm == 165);

            Check("строка списка содержит лист",
                savedA4.Summary.Contains("210") && savedA4.Summary.Contains("297"));

            store.Delete(notebook);
            var afterDelete = store.LoadAll();
            Check("удаление работает", afterDelete.All(p => p.Id != notebook.Id));
            Check("удалённая калибровка не возвращается",
                afterDelete.Count == 1 && afterDelete[0].Id == a4.Id);
        }
        finally
        {
            try { Directory.Delete(dir, recursive: true); } catch { }
        }
    }

    private static void TestAxisMapping()
    {
        Console.WriteLine("\n[направления стрелок]");
        var mapped = new AxisMapping { XPlusIs = "left", YPlusIs = "back", Verified = true };
        Check("X+ едет влево → «вправо» даёт минус", mapped.SignForX(wantRight: true) == -1);
        Check("«влево» даёт плюс", mapped.SignForX(wantRight: false) == 1);
        Check("Y+ едет вниз → «вверх» даёт минус", mapped.SignForY(wantForward: true) == -1);
        Check("«вниз» даёт плюс", mapped.SignForY(wantForward: false) == 1);

        var normal = new AxisMapping { XPlusIs = "right", YPlusIs = "forward" };
        Check("обычная раскладка: вправо = X+", normal.SignForX(true) == 1);
        Check("обычная раскладка: вверх = Y+", normal.SignForY(true) == 1);

        // Стрелки больше не переворачиваются вручную: шлём плюс/минус как есть.
        var raw = new AxisMapping { XPlusIs = "right", YPlusIs = "forward" };
        Check("«→» отправляет плюс по X", raw.SignForX(true) == 1);
        Check("«←» отправляет минус по X", raw.SignForX(false) == -1);
        Check("«↑» отправляет плюс по Y", raw.SignForY(true) == 1);
        Check("«↓» отправляет минус по Y", raw.SignForY(false) == -1);
        Check("без проверки движение не разрешено",
            new CalibrationProfile().AxisMapping?.Verified != true);
    }

    private static void EndToEnd()
    {
        Console.WriteLine("\n[сценарий с виртуальным станком]");
        var fake = new FakeGrbl();
        var client = new GrblClient((_, _) => new GrblTransport("VIRTUAL", 115200, fake));

        client.ConnectAsync("VIRTUAL", 115200).GetAwaiter().GetResult();
        Check("подключение установлено", client.IsConnected);
        Check("состояние получено автоматически", client.Status is { State: GrblState.Idle, X: 0 });
        Check("версия прошивки прочитана", client.FirmwareVersion?.StartsWith("1.1f") == true);
        Check("при подключении не было движений",
            fake.Received.All(c => !c.StartsWith("$H") && !c.StartsWith("$J=") &&
                                   !c.StartsWith("G1") && !c.StartsWith("G0")));

        var (okX, errX) = client.JogAsync('X', 1, 500).GetAwaiter().GetResult();
        Check("шаг по X принят", okX, errX);
        Check("каретка сдвинулась на 1 мм", Math.Abs(fake.X - 1) < 1e-9);
        Check("перемещение наше: относительный блок, без $J=",
            fake.Received.Contains("G91") &&
            fake.Received.Any(c => c.StartsWith("G1 X1", StringComparison.Ordinal)) &&
            !fake.Received.Any(c => c.StartsWith("$J=", StringComparison.Ordinal)));
        Check("после относительного перемещения восстановлен G90",
            fake.Received.Last() == "G90");
        var beforeInvalidAxis = fake.Received.Count;
        var (badAxisAccepted, _) = client.JogAsync('Z', 10, 500).GetAwaiter().GetResult();
        Check("ручной джог Z не допускается", !badAxisAccepted && fake.Received.Count == beforeInvalidAxis);

        var (okPen, _) = client.SendAsync("G90 G21 G1 Z-0.5 F300").GetAwaiter().GetResult();
        Check("команда по Z принята", okPen);
        Check("Z = -0.5", Math.Abs(fake.Z + 0.5) < 1e-9);

        var (badOk, badError) = client.SendAsync("$Z").GetAwaiter().GetResult();
        Check("ошибка станка распознана", !badOk && badError == "error:3");

        Check("команда $H (homing платы) не отправляется никогда", !fake.Received.Contains("$H"));
        client.SoftReset();
        Check("мягкий Ctrl-X reset отправлен один раз", fake.SoftResetCount == 1);

        client.DisconnectQuietly();
        Check("отключение", !client.IsConnected);
    }

    private static void TestGCode()
    {
        Console.WriteLine("\n[письмо: G-code]");
        var profile = new CalibrationProfile { Name = "Тест" };
        profile.Corners = new List<CornerPoint>
        {
            new() { X = 10, Y = 20 },    // верхний левый
            new() { X = 210, Y = 20 },   // верхний правый
            new() { X = 210, Y = 317 },  // нижний правый
            new() { X = 10, Y = 317 }    // нижний левый
        };
        profile.UpdateBounds();

        var stroke = new PenStroke();
        stroke.Points.Add(new StrokePoint(0, 0));
        stroke.Points.Add(new StrokePoint(100, 100));
        var secondStroke = new PenStroke();
        secondStroke.Points.Add(new StrokePoint(20, 20));
        secondStroke.Points.Add(new StrokePoint(30, 30));
        var strokes = new List<PenStroke> { stroke, secondStroke };

        var (lines, error) = GCodeWriter.Build(profile, strokes, 1200, null, null, penAlwaysDown: true);
        Check("G-code построен", error is null, error);
        Check("даже legacy penAlwaysDown поднимает перо между отдельными штрихами",
            lines.Count(l => l.Contains("; перо вниз")) == strokes.Count + 1 &&
            lines.Count(l => l.Contains("; перо вверх")) == strokes.Count + 1);
        var rapidMoves = lines.Select((line, index) => (line, index))
            .Where(item => item.line.StartsWith("G0 X", StringComparison.Ordinal))
            .Select(item => item.index)
            .ToList();
        Check("между первым и вторым штрихом G0 идёт только после подъёма пера",
            rapidMoves.Count >= 3 &&
            lines[rapidMoves[1] - 1].StartsWith("G1 Z0 F3000", StringComparison.Ordinal) &&
            lines[rapidMoves[1] + 1].StartsWith("G1 Z5.000 F1000", StringComparison.Ordinal));
        Check("перед возвратом перо поднимается",
            lines[^4].StartsWith("G1 Z0 F3000", StringComparison.Ordinal));
        Check("после письма возвращается к началу первого штриха",
            lines[^3].StartsWith("G0 X10.000 Y20.000", StringComparison.Ordinal));
        Check("после возврата перо опускается в начальной точке",
            lines[^2].StartsWith("G1 Z5.000 F1000", StringComparison.Ordinal));
        Check("в конце есть синхронизация завершения движений GRBL",
            lines[^1].StartsWith("G4 P0.1", StringComparison.Ordinal));
        Check("есть команда движения", lines.Any(l => l.StartsWith("G1 ")));
        Check("начало письма — верхний левый угол",
            lines.Contains("G0 X10.000 Y20.000"));
        // Лист 210×297 от угла (10;20): точка (100;100) от угла = (110;120) на станке.
        Check("точка листа переводится в координаты станка",
            lines.Contains("G1 X110.000 Y120.000"));
        Check("подача в программе", lines.Any(l => l.StartsWith("F")));

        var (withPen, _) = GCodeWriter.Build(profile, strokes, 800, "M3 S1000", "M5", false);
        Check("перо: удержание моторов в начале",
            withPen.Any(l => l.StartsWith("$1=255", StringComparison.Ordinal)));
        Check("перо: ноль Z — верхний упор", withPen.Any(l => l.StartsWith("G92 Z0", StringComparison.Ordinal)));
        Check("перо: прижим на 5 мм от упора",
            withPen.Any(l => l.StartsWith("G1 Z5.000 F1000", StringComparison.Ordinal)));
        Check("перо: подъём в ноль",
            withPen.Any(l => l.StartsWith("G1 Z0 F3000", StringComparison.Ordinal)));
        Check("перо: шпиндельные команды больше не используются",
            !withPen.Contains("M3 S1000") && !withPen.Contains("M5"));

        // G-code строится только из точек внутри листа: клип делается в движке,
        // а здесь проверяем, что точка ровно в правом нижнем углу листа не выходит за него.
        var corner = new PenStroke();
        corner.Points.Add(new StrokePoint(210, 297));
        var (cornerCode, cornerError) = GCodeWriter.Build(profile, new List<PenStroke> { corner },
            800, null, null, true);
        // Точка ровно в правом нижнем углу листа; за калибровку выходить нельзя,
        // поэтому ожидаем снятый угол (210;317), а не «на 10 мм правее».
        Check("правый нижний угол листа не выходит за калибровку",
            cornerError is null && cornerCode.Contains("G0 X210.000 Y317.000"));

        var broken = new CalibrationProfile();
        var (_, brokenError) = GCodeWriter.Build(broken, strokes, 800, "M3", "M5", false);
        Check("без калибровки письмо не строится", brokenError is not null);

        Console.WriteLine("\n[чернильная рамка по калибровке]");
        var (outline, outlineError) = GCodeWriter.BuildOutline(profile);
        Check("рамка строится по четырём углам", outlineError is null, outlineError);
        Check("рамка начинает на 2 мм внутри верхнего левого угла",
            outline.Contains("G0 X12.000 Y22.000 ; старт рамки"));
        Check("рамка проходит внутри правого и нижнего краёв",
            outline.Contains("G1 X208.000 Y22.000 ; сторона рамки") &&
            outline.Contains("G1 X208.000 Y315.000 ; сторона рамки"));
        Check("рамка замыкается чернилами и не поднимает перо после обводки",
            outline.Count(l => l.StartsWith("G1 X", StringComparison.Ordinal)) == 4 &&
            !outline.SkipWhile(l => !l.StartsWith("G1 X", StringComparison.Ordinal))
                .Skip(4).Any(l => l.StartsWith("G1 Z0", StringComparison.Ordinal)) &&
            outline[^1].StartsWith("G4 P0.1", StringComparison.Ordinal));
        Check("рамка включает установку Z0",
            outline.Any(l => l.StartsWith("G92 Z0", StringComparison.Ordinal)));

        var (unsafeTextCode, unsafeTextError) = GCodeWriter.Build(profile,
            new List<PenStroke> { stroke }, 800, null, null, false,
            minimumBoundaryDistanceMm: GCodeWriter.MinimumWritingBoundaryDistanceMm);
        Check("строки за пределами безопасного поля отклоняются",
            unsafeTextError is not null && unsafeTextCode.Count == 0);

        var trapezoid = new CalibrationProfile
        {
            Corners = new List<CornerPoint>
            {
                new() { X = 10, Y = 20 }, new() { X = 210, Y = 20 },
                new() { X = 190, Y = 317 }, new() { X = 10, Y = 317 }
            }
        };
        var trapezoidStroke = new PenStroke();
        trapezoidStroke.Points.Add(new StrokePoint(100, 100));
        trapezoidStroke.Points.Add(new StrokePoint(101, 101));
        var (trapezoidCode, trapezoidError) = GCodeWriter.Build(trapezoid,
            new List<PenStroke> { trapezoidStroke }, 800, null, null, false);
        Check("трапециевидная калибровка отображается билинейно",
            trapezoidError is null && trapezoidCode.Contains("G0 X106.633 Y120.000"));

        var smallPaper = new List<CornerPoint>
        {
            new() { X = 0, Y = 0 }, new() { X = 100, Y = 0 },
            new() { X = 100, Y = 50 }, new() { X = 0, Y = 50 }
        };
        var oversizedWord = new PenStroke();
        oversizedWord.Points.Add(new StrokePoint(-10, 10));
        oversizedWord.Points.Add(new StrokePoint(110, 10));
        var (fittedStrokes, fitError) = StrokeFitter.FitToSheet(
            new List<PenStroke> { oversizedWord }, 100, 50, smallPaper, 5,
            GCodeWriter.MinimumWritingBoundaryDistanceMm);
        Check("слово за границами страницы целиком масштабируется и переносится, не обрезается",
            fitError is null && fittedStrokes.Count == 1 && fittedStrokes[0].Points.Count == 2
            && fittedStrokes[0].Points.Min(p => p.X) >= 5
            && fittedStrokes[0].Points.Max(p => p.X) <= 95
            && fittedStrokes[0].Points[0] != oversizedWord.Points[0]);

        var smallTrapezoid = new List<CornerPoint>
        {
            new() { X = 0, Y = 0 }, new() { X = 100, Y = 0 },
            new() { X = 80, Y = 50 }, new() { X = 0, Y = 50 }
        };
        var allEdgesWord = new PenStroke();
        allEdgesWord.Points.Add(new StrokePoint(5, 5));
        allEdgesWord.Points.Add(new StrokePoint(95, 5));
        allEdgesWord.Points.Add(new StrokePoint(95, 45));
        allEdgesWord.Points.Add(new StrokePoint(5, 45));
        var (trapezoidFit, trapezoidFitError) = StrokeFitter.FitToSheet(
            new List<PenStroke> { allEdgesWord }, 100, 50, smallTrapezoid, 5,
            GCodeWriter.MinimumWritingBoundaryDistanceMm);
        var (safeTrapezoidGCode, safeTrapezoidError) = GCodeWriter.Build(
            new CalibrationProfile { Corners = smallTrapezoid }, trapezoidFit,
            800, null, null, false, GCodeWriter.MinimumWritingBoundaryDistanceMm);
        Check("перекошенная калибровка сдвигает целый текст внутрь и проходит safety-проверку",
            trapezoidFitError is null && safeTrapezoidError is null
            && trapezoidFit[0].Points.Count == allEdgesWord.Points.Count
            && safeTrapezoidGCode.Count > 0);

        var concave = new CalibrationProfile
        {
            Corners = new List<CornerPoint>
            {
                new() { X = 0, Y = 0 }, new() { X = 210, Y = 0 },
                new() { X = 100, Y = 100 }, new() { X = 0, Y = 297 }
            }
        };
        var (_, concaveError) = GCodeWriter.BuildOutline(concave);
        Check("невыпуклый контур отклоняется до отправки станку", concaveError is not null);
    }
}
