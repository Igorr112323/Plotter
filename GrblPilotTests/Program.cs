using System.Globalization;
using GrblPilot.Grbl;
using GrblPilot.Handwriting;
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
        TestCalibration();
        TestAxisMapping();
        EndToEnd();
        TestGCode();
        TestBoardGuard();
        TestSheetBoundary();
        TestEnginePages();
        TestPreviewSheet();
        TestAutoLayout();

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
        var jog = $"$J=G91 G21 X{1d.ToString("0.###", CultureInfo.InvariantCulture)} " +
                  $"F{1000d.ToString("0", CultureInfo.InvariantCulture)}";
        Check("джог с G91 и подачей", jog == "$J=G91 G21 X1 F1000");
        Check("минус сохраняет знак", (-10d).ToString("0.###", CultureInfo.InvariantCulture) == "-10");
        Check("дробный шаг через точку",
            (0.5).ToString("0.###", CultureInfo.InvariantCulture) == "0.5");

        var pen = "G90 G21 G1 Z" + (-0.5).ToString("0.###", CultureInfo.InvariantCulture) + " F300";
        Check("опускание пера по Z", pen == "G90 G21 G1 Z-0.5 F300");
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
        Check("команда джога в нужном формате", fake.Received.Contains("$J=G91 G21 X1 F500"));

        // $$ приходит пачкой: все строки должны дойти до запроса (раньше часть терялась).
        var settingLines = client.QueryAsync("$$").GetAwaiter().GetResult();
        Check("$$: все 10 строк ответа приняты пачкой", settingLines.Count(l => l.StartsWith("$")) == 10);
        Check("$$: строка $1 доступна для проверки перед записью", settingLines.Contains("$1=25"));
        var (okPen, _) = client.SendAsync("G90 G21 G1 Z-0.5 F300").GetAwaiter().GetResult();
        Check("команда по Z принята", okPen);
        Check("Z = -0.5", Math.Abs(fake.Z + 0.5) < 1e-9);

        // Потоковая отправка: строки уходят пачкой, без ожидания ok на каждую строку.
        var program = new List<string> { "G21", "G90" };
        for (var i = 0; i < 60; i++) program.Add($"G1 X{i * 0.5:0.000} Y1.000");
        var (streamed, streamError) = client.StreamAsync(program).GetAwaiter().GetResult();
        Check("потоковая отправка без ошибок", streamError is null, streamError);
        Check("потоковая отправка: все строки приняты станком",
            streamed == program.Count && fake.Received.Count(c => c.StartsWith("G1 X")) >= 60);
        Check("потоковая отправка: последняя точка доиграна", Math.Abs(fake.X - 29.5) < 1e-6);
        CheckNoSettingWrites("станок не получил ни одной записи $-настроек (подключение + письмо)", fake.Received);

        var (badOk, badError) = client.SendAsync("$Z").GetAwaiter().GetResult();
        Check("ошибка станка распознана", !badOk && badError == "error:3");

        var (okHome, _) = client.HomeAsync().GetAwaiter().GetResult();
        Check("Home только по явной команде", okHome && fake.Received.Count(c => c == "$H") == 1);

        client.DisconnectQuietly();
        Check("отключение", !client.IsConnected);
    }

    /// <summary>Проверка платы перед записью: только чтение $$, без записей.</summary>
    private static void TestBoardGuard()
    {
        Console.WriteLine("\n[плата перед записью]");
        var good = new List<string> { "$0=3", "$1=250", "$13=0", "$32=0", "$130=300.000", "ok" };
        Check("$1=250, $13=0 и $32=0 — запись разрешена", BoardGuard.Check(good) is null);
        Check("$13=1 (дюймы) — запись запрещена",
            BoardGuard.Check(new List<string> { "$1=250", "$13=1", "$32=0" }) is { } inch && inch.Contains("дюйм"));
        Check("нет $13 — запись запрещена",
            BoardGuard.Check(new List<string> { "$1=250", "$32=0" }) is not null);

        var motorsOn = new List<string> { "$1=255", "$32=0" };
        Check("$1=255 — запись запрещена с инструкцией про $1=250",
            BoardGuard.Check(motorsOn) is { } e1 && e1.Contains("$1=250"));

        var laser = new List<string> { "$1=250", "$32=1" };
        Check("$32=1 — запись запрещена", BoardGuard.Check(laser) is not null);

        Check("нет $1 — запись запрещена", BoardGuard.Check(new List<string> { "$32=0" }) is not null);
        Check("нет $32 — запись запрещена", BoardGuard.Check(new List<string> { "$1=250" }) is not null);

        var parsed = BoardGuard.Parse(new List<string> { "$130=300.000", "$1=250", "Grbl 1.3a" });
        Check("разбор $130 и $1", parsed[130] == 300 && parsed[1] == 250);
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
        var strokes = new List<PenStroke> { stroke };

        var (lines, error) = GCodeWriter.Build(profile, strokes, 1200, null, null, penAlwaysDown: true);
        Check("G-code построен", error is null, error);
        Check("есть команда движения", lines.Any(l => l.StartsWith("G1 ")));
        Check("начало письма — верхний левый угол листа (длинная сторона сверху)",
            lines.Contains("G1 X10.000 Y317.000 F5000"));
        // Калибровка 200×297 снята портретно: лист 297×200 длинной стороной вправо.
        // Точка (100;100) от угла листа = (110;217) на станке.
        Check("точка листа переводится в координаты станка",
            lines.Contains("G1 X110.000 Y217.000 F1200"));
        Check("подача в программе", lines.Any(l => l.StartsWith("F")));

        // Шпиндельные команды (M3/M4/M5) перо не двигают: перо едет по оси Z.
        var (withPen, withPenError) = GCodeWriter.Build(profile, strokes, 800, "M3 S1000", "M5", false);
        Check("перо по Z вместо M3/M5",
            withPenError is null && withPen.Any(l => l.StartsWith("G1 Z"))
            && !withPen.Any(l => l.StartsWith("M3") || l.StartsWith("M5")));
        Check("перо опускается по Z на dropHeight 5 мм", withPen.Contains("G1 Z5.000 F8000"));
        Check("перо поднимается по Z", withPen.Contains("G0 Z0.000 F8000"));
        var noReturn = GCodeWriter.BuildPenUpAndReturn(profile, false);
        Check("подъём без возврата: G21, G90, G0 Z", noReturn.Count == 3 && noReturn[2] == "G0 Z0.000 F8000");
        var withReturn = GCodeWriter.BuildPenUpAndReturn(profile, true);
        Check("возврат: ход к нулю задания (TopLeft) с подачей холостого хода",
            withReturn.Contains("G1 X10.000 Y317.000 F5000") && withReturn.Last() == "G1 Z0.000 F8000");
        CheckPenSequence("перо по Z: состояние пера", withPen, profile);

        // Граница жёсткая: лист 200×297 мм. Внутренний нижний правый угол пишется
        // и совпадает со снятым углом станка; точка за пределами листа не выводится.
        var corner = new PenStroke();
        corner.Points.Add(new StrokePoint(150, 100));
        corner.Points.Add(new StrokePoint(297, 200));
        var (cornerCode, cornerError) = GCodeWriter.Build(profile, new List<PenStroke> { corner },
            800, null, null, true);
        Check("правый нижний угол листа = правый нижний снятый угол",
            cornerError is null && cornerCode.Contains("G1 X210.000 Y20.000 F800"));

        var outside = new PenStroke();
        outside.Points.Add(new StrokePoint(300, 210));
        outside.Points.Add(new StrokePoint(305, 215));
        var (outsideCode, outsideError) = GCodeWriter.Build(profile, new List<PenStroke> { outside },
            800, null, null, true);
        Check("точка за пределами листа не попадает в G-code",
            outsideError is not null && !outsideCode.Any(l => l.StartsWith("G1 X")));

        var broken = new CalibrationProfile();
        var (_, brokenError) = GCodeWriter.Build(broken, strokes, 800, "M3", "M5", false);
        Check("без калибровки письмо не строится", brokenError is not null);

        // Последовательность пера (как в оригинале: только Z-ходы, без G4).
        var (penLines, penError) = GCodeWriter.Build(profile, strokes, 1200, null, null, false);
        Check("перо по Z: программа строится", penError is null, penError);
        CheckPenSequence("перо по Z: переход только с поднятым пером", penLines, profile);
        Check("подъём перед первым переходом",
            penLines.IndexOf("G0 Z0.000 F8000") is var up && up >= 0
            && up < penLines.FindIndex(l => l.StartsWith("G1 X") && l.EndsWith("F5000")));
        Check("опускание сразу перед штрихом (следующая строка — G1 X с подачей письма)",
            penLines.Select((l, i) => (l, i)).Where(t => t.l == "G1 Z5.000 F8000")
                .All(t => t.i + 1 < penLines.Count && penLines[t.i + 1].StartsWith("G1 X") && penLines[t.i + 1].EndsWith("F1200")));
        Check("задержек G4 в программе нет (как в оригинале)", penLines.All(l => !l.StartsWith("G4")));
        CheckNoSettingWrites("перо по Z: ни одной записи $-настроек", penLines);
        CheckNoSpindle("перо по Z: нет M3/M4/M5", penLines);
    }

    /// <summary>
    /// Переходы (подача TravelFeed) — только с поднятым пером; письмо (подача WriteFeed) — только с опущенным.
    /// Подъём/опускание — только Z-ходы с ZFeed. Перо на Z не уходит дальше PenUpZ/PenDownZ профиля.
    /// </summary>
    private static void CheckPenSequence(string name, IReadOnlyList<string> lines, CalibrationProfile profile)
    {
        var penDown = false;
        var ok = true;
        var travelFeed = $"F{profile.TravelFeedMmPerMin:0}";
        foreach (var raw in lines)
        {
            var line = raw.Split(';')[0].Trim();
            if (line == "G1 Z5.000 F8000") { penDown = true; continue; }
            if (line == "G0 Z0.000 F8000") { penDown = false; continue; }
            if (line.StartsWith("G0 Z") || line.StartsWith("G1 Z")) { ok = false; continue; }
            if (!line.StartsWith("G1 X")) continue;
            var isTravel = line.EndsWith(" " + travelFeed);
            if (isTravel && penDown) ok = false;      // переход с опущенным пером
            if (!isTravel && !penDown) ok = false;    // письмо с поднятым пером
        }
        Check(name + " (переход — только с поднятым пером, письмо — только с опущенным)", ok && !penDown);
    }

    /// <summary>В программе не должно быть записи $-настроек (ни $1, ни $1xx, ни $3x, ни $2x).</summary>
    private static void CheckNoSettingWrites(string name, IEnumerable<string> lines)
    {
        var bad = lines.Where(l => System.Text.RegularExpressions.Regex.IsMatch(l, @"\$\d+="))
            .ToList();
        Check(name, bad.Count == 0, bad.Count > 0 ? string.Join("; ", bad.Take(3)) : null);
    }

    /// <summary>Шпиндель/лазер (M3/M4/M5) не используется для пера.</summary>
    private static void CheckNoSpindle(string name, IEnumerable<string> lines)
    {
        var bad = lines.Where(l => System.Text.RegularExpressions.Regex.IsMatch(l, @"^M[345]\b"))
            .ToList();
        Check(name, bad.Count == 0, bad.Count > 0 ? string.Join("; ", bad.Take(3)) : null);
    }

    /// <summary>
    /// Перо не выходит за прямоугольник калибровки: ни одна точка штрихов и ни одна
    /// координата строки G-code не лежит вне четырёхугольника (включая округление до 0.001).
    /// Проверяется на прямоугольниках в разном положении, на кривом четырёхугольнике,
    /// на штрихах у самых краёв, на штрихах, пересекающих границу, и на длинных наборах.
    /// </summary>
    private static void TestSheetBoundary()
    {
        Console.WriteLine("\n[граница листа: перо не выходит за калибровку]");

        var profiles = BoundaryProfiles();
        var rnd = new Random(20261214);
        var strokeSets = new (string Name, List<PenStroke> Strokes)[]
        {
            ("случайные штрихи вокруг листа", RandomStrokes(rnd, 300, -20, 220, -20, 320)),
            ("штрихи у правого и нижнего краёв", EdgeStrokes(rnd, 200, 200, 297)),
            ("точки на углах и рёбрах", CornerAndEdgeStrokes()),
            ("точки в 0.001 мм за краем", JustOutsideStrokes()),
            ("длинный зигзаг через весь лист", ZigzagStrokes(200, 297)),
            ("пустые и однородные штрихи", DegenerateStrokes()),
            ("строка по нижнему краю (ё, у, ц, щ, д)", BottomLineStrokes(rnd, 200, 297)),
        };

        foreach (var (profileName, profile) in profiles)
        {
            foreach (var (setName, strokes) in strokeSets)
            {
                foreach (var penAlways in new[] { true, false })
                {
                    var (lines, error) = penAlways
                        ? GCodeWriter.Build(profile, strokes, 1000, null, null, true)
                        : GCodeWriter.Build(profile, strokes, 1000, "M3 S1000", "M5", false);
                    var outside = OutsideCoordinates(lines, profile);
                    var label = $"{profileName} · {setName} · {(penAlways ? "перо всегда опущено" : "перо поднимается")}";
                    Check($"G-code внутри калибровки: {label}", outside.Count == 0,
                        outside.Count > 0 ? string.Join("; ", outside.Take(3)) : null);
                    Check($"G-code без ошибок или пустой: {label}",
                        error is null || lines.All(l => !l.StartsWith("G1 X")));
                }
            }
        }

        // Точка ровно на ребре допустима; точка на 0.001 мм за ребром — нет.
        var sheet = SheetGeometry.Landscape(BoundaryProfiles()[0].Profile)!;
        var edge = new PenStroke();
        edge.Points.Add(new StrokePoint(0, 0));
        edge.Points.Add(new StrokePoint(sheet.WidthMm, 0));
        var (edgeLines, edgeError) = GCodeWriter.Build(BoundaryProfiles()[0].Profile,
            new List<PenStroke> { edge }, 1000, null, null, true);
        Check("ребро листа допустимо",
            edgeError is null && edgeLines.Any(l => l.StartsWith("G1 X")) && OutsideCoordinates(edgeLines, BoundaryProfiles()[0].Profile).Count == 0);

        var past = new PenStroke();
        past.Points.Add(new StrokePoint(0, 0));
        past.Points.Add(new StrokePoint(sheet.WidthMm + 0.001, 0));
        var (pastLines, _) = GCodeWriter.Build(BoundaryProfiles()[0].Profile,
            new List<PenStroke> { past }, 1000, null, null, true);
        Check("точка за ребром на 0.001 мм не выводится",
            pastLines.All(l => !l.StartsWith("G1 X")) && OutsideCoordinates(pastLines, BoundaryProfiles()[0].Profile).Count == 0);

        var edgeStroke = SheetBounds.ClipToRect(new List<PenStroke> { Line(0, 10, 200, 10) }, 200, 297);
        Check("штрих по самому краю листа сохраняется целиком",
            edgeStroke.Count == 1 && edgeStroke[0].Points.Count == 2);

        var leaving = new PenStroke();
        leaving.Points.Add(new StrokePoint(-5, 10));
        leaving.Points.Add(new StrokePoint(50, 10));
        leaving.Points.Add(new StrokePoint(150, 10));
        var trimmed = SheetBounds.ClipToRect(new List<PenStroke> { leaving }, 200, 297);
        Check("точка за левым краем отбрасывается, остаток штриха сохраняется",
            trimmed.Count == 1 && trimmed[0].Points.Min(p => p.X) >= 0);

        var crossing = new PenStroke();
        foreach (var x in new[] { 10.0, 100.0, 300.0, 150.0, 160.0 })
            crossing.Points.Add(new StrokePoint(x, 10));
        var pieces = SheetBounds.ClipToRect(new List<PenStroke> { crossing }, 200, 297);
        Check("штрих, пересекающий правый край, делится на куски внутри листа",
            pieces.Count == 2 && pieces.All(p => p.Points.All(q => q.X <= 200)));

        Check("внутренний прямоугольник допускает точку на углу",
            SheetBounds.InsideRect(200, 297, 200, 297) && !SheetBounds.InsideRect(200.001, 297, 200, 297));
    }

    private static (string Name, CalibrationProfile Profile)[] BoundaryProfiles()
    {
        CalibrationProfile Make(params (double X, double Y)[] corners)
        {
            var profile = new CalibrationProfile { Name = "граница" };
            profile.Corners = corners.Select(c => new CornerPoint { X = c.X, Y = c.Y }).ToList();
            profile.UpdateBounds();
            return profile;
        }

        (double X, double Y) Rotate((double X, double Y) p, double degrees)
        {
            var a = degrees * Math.PI / 180.0;
            return (p.X * Math.Cos(a) - p.Y * Math.Sin(a), p.X * Math.Sin(a) + p.Y * Math.Cos(a));
        }

        (double X, double Y)[] Rotated(double w, double h, double degrees, (double X, double Y) origin)
        {
            var local = new[] { (0.0, 0.0), (w, 0.0), (w, h), (0.0, h) };
            return local.Select(p =>
            {
                var r = Rotate(p, degrees);
                return (r.X + origin.X, r.Y + origin.Y);
            }).ToArray();
        }

        return new (string, CalibrationProfile)[]
        {
            ("прямой лист 200×297", Make((10, 20), (210, 20), (210, 317), (10, 317))),
            ("повёрнут на 30°", Make(Rotated(160, 240, 30, (50, 40)))),
            ("повёрнут на 135°", Make(Rotated(120, 90, 135, (300, 200)))),
            ("кривой четырёхугольник", Make((12, 22), (209.6, 19.4), (211.2, 316.5), (9.1, 317.8))),
        };
    }

    /// <summary>Независимая проверка строк G-code: возвращает строки с координатами вне листа.</summary>
    private static List<string> OutsideCoordinates(List<string> lines, CalibrationProfile profile)
    {
        var bad = new List<string>();
        var quad = new[]
        {
            (profile.Corners[0].X, profile.Corners[0].Y),
            (profile.Corners[1].X, profile.Corners[1].Y),
            (profile.Corners[2].X, profile.Corners[2].Y),
            (profile.Corners[3].X, profile.Corners[3].Y)
        };
        var rx = new System.Text.RegularExpressions.Regex(@"^G1 X(-?\d+\.\d{3}) Y(-?\d+\.\d{3})( F\d+)?$");
        foreach (var line in lines)
        {
            var m = rx.Match(line);
            if (!m.Success)
            {
                // Строки оси Z (перо) — не координаты листа, их проверяет CheckPenSequence.
                if (line.StartsWith("G1 X")) bad.Add("неразобранная строка: " + line);
                continue;
            }
            var x = double.Parse(m.Groups[1].Value, CultureInfo.InvariantCulture);
            var y = double.Parse(m.Groups[2].Value, CultureInfo.InvariantCulture);
            if (!InsideQuad(x, y, quad)) bad.Add(line);
        }
        return bad;
    }

    private static bool InsideQuad(double x, double y, (double X, double Y)[] quad)
    {
        var positive = false;
        var negative = false;
        for (var i = 0; i < quad.Length; i++)
        {
            var a = quad[i];
            var b = quad[(i + 1) % quad.Length];
            var cross = (b.X - a.X) * (y - a.Y) - (b.Y - a.Y) * (x - a.X);
            if (cross > 0) positive = true;
            if (cross < 0) negative = true;
        }
        return !(positive && negative);
    }

    private static PenStroke Line(double x1, double y1, double x2, double y2)
    {
        var stroke = new PenStroke();
        stroke.Points.Add(new StrokePoint(x1, y1));
        stroke.Points.Add(new StrokePoint(x2, y2));
        return stroke;
    }

    private static List<PenStroke> RandomStrokes(Random rnd, int count, double x0, double x1, double y0, double y1)
    {
        var list = new List<PenStroke>();
        for (var i = 0; i < count; i++)
        {
            var stroke = new PenStroke();
            var n = rnd.Next(2, 9);
            for (var k = 0; k < n; k++)
                stroke.Points.Add(new StrokePoint(x0 + rnd.NextDouble() * (x1 - x0), y0 + rnd.NextDouble() * (y1 - y0)));
            list.Add(stroke);
        }
        return list;
    }

    private static List<PenStroke> EdgeStrokes(Random rnd, double w, double h, double _)
    {
        var list = new List<PenStroke>();
        for (var i = 0; i < 200; i++)
        {
            var stroke = new PenStroke();
            var baseX = w - 1 + rnd.NextDouble() * 2;   // около правого края
            var baseY = h - 1 + rnd.NextDouble() * 2;   // около нижнего края
            for (var k = 0; k < 6; k++)
                stroke.Points.Add(new StrokePoint(baseX + rnd.NextDouble() - 0.3, baseY + rnd.NextDouble() - 0.3));
            list.Add(stroke);
        }
        return list;
    }

    private static List<PenStroke> CornerAndEdgeStrokes()
    {
        var list = new List<PenStroke>();
        var pts = new[] { (0.0, 0.0), (200.0, 0.0), (200.0, 297.0), (0.0, 297.0), (100.0, 0.0), (200.0, 148.5) };
        foreach (var (x, y) in pts)
            list.Add(Line(x, y, x, y));
        list.Add(Line(0, 0, 200, 297));
        list.Add(Line(200, 0, 0, 297));
        return list;
    }

    private static List<PenStroke> JustOutsideStrokes()
    {
        return new List<PenStroke>
        {
            Line(-0.001, 10, 50, 10),
            Line(10, 297.001, 60, 297.001),
            Line(199.999, 100, 200.001, 100),
            Line(100, -0.001, 150, 50)
        };
    }

    private static List<PenStroke> ZigzagStrokes(double w, double h)
    {
        var stroke = new PenStroke();
        for (var i = 0; i <= 80; i++)
        {
            var y = (i % 2 == 0) ? -2.0 : h + 2.0;
            stroke.Points.Add(new StrokePoint(w * i / 80.0, y));
        }
        return new List<PenStroke> { stroke };
    }

    private static List<PenStroke> DegenerateStrokes()
    {
        var single = new PenStroke();
        single.Points.Add(new StrokePoint(50, 50));
        var empty = new PenStroke();
        var same = Line(100, 100, 100, 100);
        return new List<PenStroke> { single, empty, same };
    }

    private static List<PenStroke> BottomLineStrokes(Random rnd, double w, double h)
    {
        var list = new List<PenStroke>();
        for (var x = 0.0; x < w; x += 4.5)
        {
            var stroke = new PenStroke();
            for (var k = 0; k < 5; k++)
                stroke.Points.Add(new StrokePoint(x + k * 0.8, h - 0.4 + rnd.NextDouble() * 1.2));
            list.Add(stroke);
        }
        return list;
    }

    /// <summary>
    /// Движок «Рукописи» на фактическом прямоугольнике: bitmap страницы имеет пропорции
    /// листа, весь лист целиком (без обрезки), а все штрихи всех страниц лежат внутри листа.
    /// </summary>
    private static void TestEnginePages()
    {
        Console.WriteLine("\n[движок: страницы и предпросмотр]");
        const string sample = "Конец первого листа. Начало второго листа. Эта строка должна появиться только после замены листа и нажатия кнопки «Продолжить».";
        var engine = new HandwritingEngine();

        foreach (var (name, profile) in BoundaryProfiles())
        {
            var sheet = SheetGeometry.Landscape(profile)!;
            var result = engine.Build(profile, sample, 8);
            Check($"{name}: раскладка построена", result.Error is null && result.PageCount >= 1, result.Error);
            Check($"{name}: лист длинной стороной горизонтально", sheet.WidthMm >= sheet.HeightMm);

            var bitmap = result.Renderer!.GetPage(0);
            Check($"{name}: bitmap страницы создан", bitmap is not null);
            if (bitmap is null) continue;

            var expectedRatio = sheet.WidthMm / sheet.HeightMm;
            var actualRatio = (double)bitmap.Width / bitmap.Height;
            Check($"{name}: пропорции bitmap = пропорции листа",
                Math.Abs(actualRatio - expectedRatio) / expectedRatio < 0.01,
                $"{actualRatio:0.000} против {expectedRatio:0.000}");
            Check($"{name}: bitmap охватывает весь лист",
                Math.Abs(bitmap.Width - sheet.WidthMm / 10.0 * FontMetrics.PixelsPerCmH) < 2
                && Math.Abs(bitmap.Height - sheet.HeightMm / 10.0 * FontMetrics.PixelsPerCmV) < 2);

            var outsidePoints = 0;
            var strokesTotal = 0;
            for (var p = 0; p < result.PageCount; p++)
            {
                var strokes = result.StrokesFor(p);
                strokesTotal += strokes.Count;
                foreach (var stroke in strokes)
                    foreach (var point in stroke.Points)
                        if (!SheetBounds.InsideRect(point.X, point.Y, sheet.WidthMm, sheet.HeightMm))
                            outsidePoints++;
            }
            Check($"{name}: все штрихи всех страниц внутри листа", outsidePoints == 0);
            Check($"{name}: на листе есть штрихи", strokesTotal > 0);
        }
    }

    /// <summary>
    /// Предпросмотр: белый лист с пропорциями прямоугольника калибровки (без растяжения),
    /// физический кегль 5 мм, штрихи внутри листа.
    /// </summary>
    private static void TestPreviewSheet()
    {
        Console.WriteLine("\n[предпросмотр: белый лист и физический кегль]");
        const double pxPerMm = 220.0 / 15.0; // 14.667 px/мм — растр «Рукописи»
        const string sample = "Конец первого листа. Начало второго листа.";
        var engine = new HandwritingEngine();

        foreach (var (name, profile) in BoundaryProfiles())
        {
            var sheet = SheetGeometry.Landscape(profile)!;
            var result = engine.Build(profile, sample, 8);
            using var preview = result.PreviewBitmap(0);
            Check($"{name}: предпросмотр построен", preview is not null);
            if (preview is null) continue;

            var expectedRatio = sheet.WidthMm / sheet.HeightMm;
            var actualRatio = (double)preview.Width / preview.Height;
            Check($"{name}: белый лист имеет пропорции калибровки (без растяжения)",
                Math.Abs(actualRatio - expectedRatio) / expectedRatio < 0.01,
                $"{actualRatio:0.000} против {expectedRatio:0.000}");
            Check($"{name}: лист = {sheet.WidthMm:0.0}×{sheet.HeightMm:0.0} мм в масштабе 14.667 px/мм",
                Math.Abs(preview.Width - sheet.WidthMm * pxPerMm) <= 2
                && Math.Abs(preview.Height - sheet.HeightMm * pxPerMm) <= 2,
                $"{preview.Width}×{preview.Height} px");

            var corners = new[] { (0, 0), (preview.Width - 1, 0), (0, preview.Height - 1), (preview.Width - 1, preview.Height - 1) };
            Check($"{name}: фон листа белый по всем углам",
                corners.All(c => preview.GetPixel(c.Item1, c.Item2).ToArgb() == System.Drawing.Color.White.ToArgb()));
        }

        // Кегль 5 мм — параметр движка «Рукописи»; чернила знака могут выходить за его коробку.
        // Проверяем: знак виден в разумных размерах и совпадает на растре и в штрихах.
        var glyph = engine.Build(BoundaryProfiles()[0].Profile, "Ш", 8);
        var glyphStrokes = glyph.StrokesFor(0);
        var strokeYs = glyphStrokes.SelectMany(st => st.Points).Select(q => q.Y).ToList();
        var strokeHeightMm = strokeYs.Count == 0 ? 0 : strokeYs.Max() - strokeYs.Min();
        Check("кегль: знак «Ш» есть на листе и в разумных размерах (4–10 мм)",
            strokeHeightMm >= 4.0 && strokeHeightMm <= 10.0,
            $"высота штрихов {strokeHeightMm:0.00} мм");

        using (var page = glyph.PreviewBitmap(0))
        {
            var ink = page is null ? null : InkBoxMm(page);
            var inkHeightMm = ink is { } box ? box.MaxY - box.MinY : 0;
            Check("предпросмотр и G-code: высота знака совпадает (±0.5 мм)",
                ink is not null && Math.Abs(inkHeightMm - strokeHeightMm) <= 0.5,
                $"чернила {inkHeightMm:0.00} мм, штрихи {strokeHeightMm:0.00} мм");
        }
        Check("кегль: FontSizeMm = 5 мм и 5 мм = 73.3 px при 14.667 px/мм",
            Math.Abs(TextRenderer.FontSizeMm - 5.0) < 1e-9
            && Math.Abs(TextRenderer.FontSizeMm * TextRenderer.PixelsPerMillimeter - 73.33) < 0.1);
    }

    /// <summary>Прямоугольник калибровки w×h мм (угол снят в точке (10;20)).</summary>
    private static CalibrationProfile RectProfile(double w, double h)
    {
        var profile = new CalibrationProfile { Name = "прямоугольник" };
        profile.Corners = new List<CornerPoint>
        {
            new() { X = 10, Y = 20 },
            new() { X = 10 + w, Y = 20 },
            new() { X = 10 + w, Y = 20 + h },
            new() { X = 10, Y = 20 + h }
        };
        profile.UpdateBounds();
        return profile;
    }

    private static bool AllInside(IEnumerable<PenStroke> strokes, SheetGeometry sheet) =>
        strokes.All(st => st.Points.All(p => SheetBounds.InsideRect(p.X, p.Y, sheet.WidthMm, sheet.HeightMm)));

    /// <summary>Границы чернил на bitmap страницы в миллиметрах (по пикселям растра).</summary>
    private static (double MinX, double MinY, double MaxX, double MaxY)? InkBoxMm(System.Drawing.Bitmap bitmap)
    {
        int minX = int.MaxValue, minY = int.MaxValue, maxX = -1, maxY = -1;
        for (var y = 0; y < bitmap.Height; y++)
            for (var x = 0; x < bitmap.Width; x++)
            {
                if (bitmap.GetPixel(x, y).R >= 128) continue;
                minX = Math.Min(minX, x); maxX = Math.Max(maxX, x);
                minY = Math.Min(minY, y); maxY = Math.Max(maxY, y);
            }
        if (maxX < 0) return null;
        const double pxPerMm = 220.0 / 15.0;
        return ((minX) / pxPerMm, (minY) / pxPerMm, (maxX + 1) / pxPerMm, (maxY + 1) / pxPerMm);
    }

    /// <summary>
    /// Авто-размещение: текст целиком внутри листа, перенос слов, переход на следующие листы;
    /// предпросмотр и штрихи G-code имеют общий origin.
    /// </summary>
    private static void TestAutoLayout()
    {
        Console.WriteLine("\n[авто-размещение: привет, переносы, страницы]");
        var engine = new HandwritingEngine();
        var halfPen = TextRenderer.PenWidthMm / 2.0;

        // Сценарий скриншота: «привет» на листе 100×50 мм, кегль 5 мм.
        var sheetProfile = RectProfile(100, 50);
        var sheet = SheetGeometry.Landscape(sheetProfile)!;
        var privet = engine.Build(sheetProfile, "привет", 8);
        Check("привет: раскладка построена", privet.Error is null && privet.PageCount == 1, privet.Error);
        if (privet.Error is null)
        {
            var unclipped = privet.UnclippedStrokesFor(0);
            var points = unclipped.SelectMany(st => st.Points).ToList();
            Check("привет: ВСЕ точки внутри листа 100×50 (верх первой строки включён)",
                AllInside(unclipped, sheet));
            Check("привет: при обрезке ничего не отброшено",
                SheetBounds.ClipToRect(unclipped, sheet.WidthMm, sheet.HeightMm).Sum(st => st.Points.Count) == points.Count);
            var minX = points.Min(q => q.X);
            var minY = points.Min(q => q.Y);
            Check("привет: верх первой строки касается верхнего края",
                minY >= 0 && minY <= halfPen + 0.1, $"верх {minY:0.000} мм");
            Check("привет: левый край касается левого края",
                minX >= 0 && minX <= halfPen + 0.1, $"лево {minX:0.000} мм");

            // Origin: чернила bitmap = штрихи G-code (с учётом половины ширины пера).
            using var bitmap = privet.PreviewBitmap(0);
            var ink = bitmap is null ? null : InkBoxMm(bitmap);
            Check("привет: чернила на белом листе есть", ink is not null);
            if (ink is { } box)
            {
                Check("привет: чернила на предпросмотре внутри листа",
                    box.MinX >= 0 && box.MinY >= 0 && box.MaxX <= sheet.WidthMm + 1e-6 && box.MaxY <= sheet.HeightMm + 1e-6,
                    $"чернила {box.MinX:0.00};{box.MinY:0.00} – {box.MaxX:0.00};{box.MaxY:0.00} мм");

                var strokeMinX = minX; var strokeMinY = minY;
                var strokeMaxX = points.Max(q => q.X); var strokeMaxY = points.Max(q => q.Y);
                Check("привет: предпросмотр и G-code совпадают по origin и размеру (±0.5 мм)",
                    Math.Abs(box.MinX - strokeMinX) <= 0.5 && Math.Abs(box.MinY - strokeMinY) <= 0.5
                    && Math.Abs(box.MaxX - strokeMaxX) <= 0.5 && Math.Abs(box.MaxY - strokeMaxY) <= 0.5,
                    $"чернила {box.MinX:0.00};{box.MinY:0.00}–{box.MaxX:0.00};{box.MaxY:0.00}, штрихи {strokeMinX:0.00};{strokeMinY:0.00}–{strokeMaxX:0.00};{strokeMaxY:0.00}");
            }
        }

        // Перенос: слово не влезает в строку 30 мм — текст переносится, но остаётся внутри.
        var narrowProfile = RectProfile(30, 20);
        var narrow = SheetGeometry.Landscape(narrowProfile)!;
        var wrapped = engine.Build(narrowProfile, "привет мир большой", 8);
        Check("перенос: раскладка построена", wrapped.Error is null, wrapped.Error);
        if (wrapped.Error is null)
        {
            var all = Enumerable.Range(0, wrapped.PageCount).SelectMany(i => wrapped.UnclippedStrokesFor(i)).ToList();
            Check("перенос: все точки внутри листа 30×20", AllInside(all, narrow));
            var spread = all.SelectMany(st => st.Points).Select(q => q.Y).ToList();
            Check("перенос: текст занимает несколько строк или листов",
                wrapped.PageCount > 1 || (spread.Count > 0 && spread.Max() - spread.Min() > 6.0));
        }

        // Страницы: длинный текст уходит на следующие листы, ничего не вылезает.
        var longText = string.Join(" ", Enumerable.Repeat("привет мир", 60));
        var longResult = engine.Build(sheetProfile, longText, 8);
        Check("страницы: длинный текст разбит на листы", longResult.Error is null && longResult.PageCount > 1,
            longResult.Error ?? $"листов {longResult.PageCount}");
        if (longResult.Error is null)
        {
            var allPages = Enumerable.Range(0, longResult.PageCount)
                .All(i => AllInside(longResult.UnclippedStrokesFor(i), sheet));
            Check("страницы: на каждом листе все точки внутри", allPages);
        }

        // Лист очень маленький: либо честная ошибка, либо всё внутри — но без вылезания.
        var tiny = RectProfile(4, 4);
        var tinySheet = SheetGeometry.Landscape(tiny)!;
        var tinyResult = engine.Build(tiny, "привет", 8);
        Check("крошечный лист: без исключения и без выхода за край",
            tinyResult.Error is not null || Enumerable.Range(0, tinyResult.PageCount)
                .All(i => AllInside(tinyResult.UnclippedStrokesFor(i), tinySheet)));
    }
}
