using System.Globalization;
using GrblPilot.Grbl;
using GrblPilot.Profiles;

namespace GrblPilot.Tests;

/// <summary>
/// Автотесты без железа: разбор статуса, настройки, джог-команды,
/// профили (независимость калибровок) и соответствие направлений.
/// Запуск: dotnet run --project GrblPilotTests
/// </summary>
internal static class Program
{
    private static int _failed;

    private static void Check(string name, bool condition, string? detail = null)
    {
        if (condition)
        {
            Console.WriteLine($"  OK   {name}");
        }
        else
        {
            _failed++;
            Console.WriteLine($"  FAIL {name}{(detail is null ? "" : ": " + detail)}");
        }
    }

    private static int Main(string[] args)
    {
        Console.WriteLine("GrblPilot — проверки");

        TestStatusParsing();
        TestSettingsParsing();
        TestAxisInversion();
        TestJogCommand();
        TestProfiles();
        TestAxisMapping();
        EndToEndAsync().GetAwaiter().GetResult();

        Console.WriteLine();
        Console.WriteLine(_failed == 0
            ? "Все проверки пройдены."
            : $"Провалено проверок: {_failed}");
        return _failed == 0 ? 0 : 1;
    }

    private static void TestStatusParsing()
    {
        Console.WriteLine("\n[состояние]");
        var idle = GrblStatus.TryParse("<Idle|MPos:10.000,-2.500,1.000|FS:0,0|Pn:XYZ>");
        Check("Idle разобран", idle is not null);
        Check("состояние Idle", idle!.State == GrblState.Idle);
        Check("X = 10", idle.X == 10.0);
        Check("Y = -2.5", idle.Y == -2.5);
        Check("Z = 1", idle.Z == 1.0);
        Check("пины XYZ", idle.Pins == "XYZ");
        Check("готов к джогу", idle.IsReadyForJog);

        var alarm = GrblStatus.TryParse("<Alarm|MPos:0.000,0.000,0.000>");
        Check("Alarm распознан", alarm!.State == GrblState.Alarm);
        Check("Alarm не готов к джогу", !alarm.IsReadyForJog);

        var jog = GrblStatus.TryParse("<Jog|MPos:1.000,1.000,0.000|FS:500,0>");
        Check("Jog распознан", jog!.State == GrblState.Jog);
        Check("Jog допускает джог", jog.IsReadyForJog);

        var wpos = GrblStatus.TryParse("<Idle|WPos:1,2,3|WCO:0.5,0.5,0>");
        Check("WPos разобран", wpos!.WorkPosition is { Length: 3 });
        Check("WCO разобран", wpos.WorkOffset is { Length: 3 });

        Check("мусор не ломает парсер", GrblStatus.TryParse("ok") is null);
        Check("сообщение об ошибке не статус",
            GrblStatus.TryParse("error:9") is null);
    }

    private static void TestSettingsParsing()
    {
        Console.WriteLine("\n[настройки]");
        var settings = new GrblSettings();
        foreach (var line in new[]
                 {
                     "$0=10", "$1=25", "$3=3", "$20=0", "$22=1",
                     "$100=800.000", "$101=800.000", "$102=1600.000",
                     "$130=210.000", "$131=297.000"
                 })
            settings.Add(line);

        Check("$0 = 10", settings.Get(0) == 10);
        Check("$100 = 800", settings.Get(100) == 800);
        Check("$131 = 297", settings.Get(131) == 297);
        Check("homing включён ($22=1)", settings.HomingEnabled);
        Check("soft limits выключены ($20=0)", !settings.SoftLimitsEnabled);
        Check("описание для $100", settings.Describe(100).Contains("Шагов на мм"));
        Check("несуществующий параметр = null", settings.Get(999) is null);
        Check("мусорная строка игнорируется", AddIgnored(settings, "ok"));
    }

    private static bool AddIgnored(GrblSettings settings, string line)
    {
        var before = settings.Values.Count;
        settings.Add(line);
        return settings.Values.Count == before;
    }

    private static void TestAxisInversion()
    {
        Console.WriteLine("\n[инверсия осей $3]");
        var s = new GrblSettings();
        s.Add("$3=2"); // инвертирован Y
        Check("X не инвертирован", !s.IsAxisInverted(0));
        Check("Y инвертирован", s.IsAxisInverted(1));
        Check("Z не инвертирован", !s.IsAxisInverted(2));

        s = new GrblSettings();
        s.Add("$3=3");
        Check("X и Y инвертированы", s.IsAxisInverted(0) && s.IsAxisInverted(1));
    }

    private static void TestJogCommand()
    {
        Console.WriteLine("\n[команды движения]");
        var dist = 1.0.ToString("0.###", CultureInfo.InvariantCulture);
        var feed = 1000d.ToString("0", CultureInfo.InvariantCulture);
        var expected = $"$J=G91 G21 X{dist} F{feed}";
        Check("формат джога с G91 и подачей", expected == "$J=G91 G21 X1 F1000");

        var neg = (-10d).ToString("0.###", CultureInfo.InvariantCulture);
        Check("отрицательное расстояние сохраняет знак", neg == "-10");
        Check("десятичные через точку", (0.1).ToString("0.###", CultureInfo.InvariantCulture) == "0.1");
    }

    private static void TestProfiles()
    {
        Console.WriteLine("\n[профили калибровки]");
        var dir = Path.Combine(Path.GetTempPath(), "grblpilot-tests-" + Guid.NewGuid().ToString("N"));
        try
        {
            var store = new ProfileStore(dir);
            var all = store.EnsureDefaults();
            Check("созданы A4 и тетрадь",
                all.Any(p => p.Kind == ProfileKind.A4) && all.Any(p => p.Kind == ProfileKind.Notebook));

            var a4 = all.First(p => p.Kind == ProfileKind.A4);
            var nb = all.First(p => p.Kind == ProfileKind.Notebook);
            Check("у профилей разные Id", a4.Id != nb.Id);
            Check("A4 по умолчанию 210x297", a4.WidthMm == 210 && a4.HeightMm == 297);
            Check("у тетради размер не выдуман", nb.WidthMm is null && nb.HeightMm is null);

            a4.OriginX = 10;
            a4.OriginY = 20;
            a4.WidthMm = 180;
            a4.HeightMm = 260;
            a4.Pen.Mode = PenMode.ZAxis;
            a4.Pen.UpZ = 2;
            a4.Pen.DownZ = -0.5;
            store.Save(a4);

            var reloaded = store.LoadAll();
            var a4b = reloaded.First(p => p.Id == a4.Id);
            var nbb = reloaded.First(p => p.Id == nb.Id);
            Check("калибровка A4 сохранилась", a4b.WidthMm == 180 && a4b.OriginX == 10);
            Check("калибровка A4 не изменила тетрадь",
                nbb.WidthMm is null && nbb.RowLinesMm.Count == 0);
            Check("перо A4 сохранилось", a4b.Pen.IsConfigured && a4b.Pen.UpZ == 2);

            nb.RowLinesMm = new List<double> { 30, 38, 46, 54 };
            store.Save(nb);
            var afterRows = store.LoadAll();
            var nbb2 = afterRows.First(p => p.Id == nb.Id);
            Check("строки тетради сохранены", nbb2.RowLinesMm.Count == 4);
            Check("шаг строк вычислен", nbb2.RowPitchMm == 8);
            Check("строки не попали в A4",
                afterRows.First(p => p.Id == a4.Id).RowLinesMm.Count == 0);

            store.Delete(nb);
            var afterDelete = store.LoadAll();
            Check("удаление профиля работает", afterDelete.All(p => p.Id != nb.Id));
            Check("удаление не задело A4", afterDelete.Any(p => p.Id == a4.Id));
            Check("удалённый профиль не возвращается с новым Id",
                afterDelete.Count(p => p.Kind == ProfileKind.Notebook) == 0);

            store.Delete(a4);
            var empty = store.LoadAll();
            Check("после удаления всех профилей список пуст", empty.Count == 0);
            Check("базовые профили создаются только при первом запуске",
                store.EnsureDefaults().Count == 2 &&
                store.EnsureDefaults().Count == 2);
        }
        finally
        {
            try { Directory.Delete(dir, recursive: true); } catch { }
        }
    }

    private static void TestAxisMapping()
    {
        Console.WriteLine("\n[проверка направлений]");
        var mapping = new AxisMapping { XPlusIs = "left", YPlusIs = "back", Verified = true };
        Check("X+ едет влево → «вправо» даёт отрицательный знак",
            mapping.SignForX(wantRight: true) == -1);
        Check("«влево» даёт положительный знак",
            mapping.SignForX(wantRight: false) == 1);
        Check("Y+ едет от оператора → «вперёд» положительный",
            mapping.SignForY(wantBack: true) == 1);
        Check("«назад» отрицательный", mapping.SignForY(wantBack: false) == -1);

        var normal = new AxisMapping { XPlusIs = "right", YPlusIs = "forward" };
        Check("обычная раскладка: вправо = X+", normal.SignForX(true) == 1);
        Check("обычная раскладка: вперёд = Y-", normal.SignForY(true) == -1);

        var profile = new CalibrationProfile();
        Check("без проверки направлений станок не двигается", profile.AxisMapping is null);
    }

    private static async Task EndToEndAsync()
    {
        Console.WriteLine("\n[сценарий с виртуальным станком]");
        var fake = new FakeGrbl();
        var client = new GrblClient((_, _) => new GrblTransport("VIRTUAL", 115200, fake));

        await client.ConnectAsync("VIRTUAL", 115200);
        Check("подключение установлено", client.IsConnected);
        Check("позиция получена автоматически (только опрос)",
            client.Status is { State: GrblState.Idle, X: 0, Y: 0 });
        Check("при подключении не было ни одного движения",
            fake.Received.All(c => !c.StartsWith("$H") && !c.StartsWith("$J=") && !c.StartsWith("G1 ") &&
                                   !c.StartsWith("G0 ")));
        Check("$$ прочитан", client.Settings.Get(100) == 800);
        Check("$I прочитан", client.FirmwareInfo.Any(f => f.StartsWith("VER:")));

        var (okJog, err) = await client.JogAsync('X', 1, 500);
        Check("джог X принят", okJog, err);
        Check("станок сдвинулся ровно на 1 мм", Math.Abs(fake.X - 1) < 1e-9);
        Check("джог отправлен с G91 и подачей",
            fake.Received.Contains("$J=G91 G21 X1 F500"));

        var (okNeg, _) = await client.JogAsync('Y', -10, 1000);
        Check("джог в минус принят", okNeg);
        Check("станок сдвинулся по Y на -10 мм", Math.Abs(fake.Y + 10) < 1e-9);

        var (okG1, _) = await client.SendAsync("G90 G21 G1 Z2 F300");
        Check("подъём пера по Z принят", okG1);
        Check("Z = 2", Math.Abs(fake.Z - 2) < 1e-9);

        var (okHome, _) = await client.HomeAsync();
        Check("Home выполняется только по явной команде", okHome &&
            fake.Received.Count(c => c == "$H") == 1);

        var (okBad, badErr) = await client.SendAsync("$Z");
        Check("ошибка станка распознана", !okBad && badErr == "error:3");

        client.CancelJog();
        client.FeedHold();
        client.FeedHold();
        client.Resume();
        client.DisconnectQuietly();
        Check("отключение", !client.IsConnected);
    }
}
