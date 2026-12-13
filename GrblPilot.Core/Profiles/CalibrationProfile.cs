using System.Text.Json.Serialization;

namespace GrblPilot.Profiles;

/// <summary>
/// Один профиль калибровки. Профили полностью независимы: каждый хранит свои
/// размеры, строки, настройки пера и скоростей.
/// </summary>
public sealed class CalibrationProfile
{
    public string Id { get; set; } = Guid.NewGuid().ToString("N");
    public string Name { get; set; } = "Новый профиль";
    public string Kind { get; set; } = ProfileKind.A4;

    /// <summary>Рабочая область в машинных координатах (что реально снято на станке).</summary>
    public double? OriginX { get; set; }
    public double? OriginY { get; set; }
    public double? WidthMm { get; set; }
    public double? HeightMm { get; set; }

    /// <summary>Отметки строк для тетрадного листа — Y каждой строки, мм.</summary>
    public List<double> RowLinesMm { get; set; } = new();

    /// <summary>
    /// Шаг строки, мм. Вычисляется из отметок, но может быть задан вручную.
    /// null означает «не известно».
    /// </summary>
    public double? RowPitchMm => RowLinesMm.Count >= 2
        ? Math.Round(RowLinesMm.Zip(RowLinesMm.Skip(1), (a, b) => b - a)
            .Average(), 3)
        : null;

    /// <summary>Заметки пользователя по этому профилю.</summary>
    public string Notes { get; set; } = "";

    public PenSettings Pen { get; set; } = new();
    public SpeedSettings Speeds { get; set; } = new();

    /// <summary>Как пользователь проверил соответствие стрелок и осей.</summary>
    public AxisMapping? AxisMapping { get; set; }

    public string CreatedAt { get; set; } = DateTime.Now.ToString("yyyy-MM-dd HH:mm");
    public string UpdatedAt { get; set; } = DateTime.Now.ToString("yyyy-MM-dd HH:mm");

    [JsonIgnore]
    public string Summary
    {
        get
        {
            var size = WidthMm is { } w && HeightMm is { } h
                ? $"{w:0.#}×{h:0.#} мм"
                : "размер не снят";
            var rows = RowLinesMm.Count > 0 ? $", строк: {RowLinesMm.Count}" : "";
            return $"{ProfileKind.Title(Kind)} · {size}{rows}";
        }
    }

    public CalibrationProfile Clone() => new()
    {
        Id = Guid.NewGuid().ToString("N"),
        Name = Name + " (копия)",
        Kind = Kind,
        OriginX = OriginX,
        OriginY = OriginY,
        WidthMm = WidthMm,
        HeightMm = HeightMm,
        RowLinesMm = new List<double>(RowLinesMm),
        Notes = Notes,
        Pen = Pen.Clone(),
        Speeds = Speeds.Clone(),
        AxisMapping = AxisMapping?.Clone(),
        CreatedAt = DateTime.Now.ToString("yyyy-MM-dd HH:mm"),
        UpdatedAt = DateTime.Now.ToString("yyyy-MM-dd HH:mm")
    };
}

public static class ProfileKind
{
    public const string A4 = "a4";
    public const string Notebook = "notebook";
    public const string Custom = "custom";

    public static string Title(string kind) => kind switch
    {
        A4 => "Лист A4",
        Notebook => "Тетрадный лист",
        _ => "Свой размер"
    };

    public static (double Width, double Height)? PaperSize(string kind) => kind switch
    {
        A4 => (210d, 297d),      // стандарт ISO 216, не догадка о вашем станке
        _ => null                 // для тетради размер узнаём у пользователя
    };
}

/// <summary>Настройки пера. Значения появляются только после ручного захвата.</summary>
public sealed class PenSettings
{
    /// <summary>Тип механизма пера. Unknown = ничего не отправляем.</summary>
    public string Mode { get; set; } = PenMode.Unknown;

    /// <summary>Положение «перо поднято» для Z-оси, мм. null — не задано.</summary>
    public double? UpZ { get; set; }

    /// <summary>Положение «перо опущено» для Z-оси, мм. null — не задано.</summary>
    public double? DownZ { get; set; }

    /// <summary>Подача при подъёме/опускании, мм/мин.</summary>
    public double ZFeed { get; set; } = 300;

    /// <summary>Команда включения пера (соленоид/серво), например «M3 S1000».</summary>
    public string? DownCommand { get; set; }

    /// <summary>Команда выключения пера, например «M5».</summary>
    public string? UpCommand { get; set; }

    public bool IsConfigured => Mode switch
    {
        PenMode.ZAxis => UpZ.HasValue && DownZ.HasValue,
        PenMode.Command => !string.IsNullOrWhiteSpace(UpCommand) &&
                           !string.IsNullOrWhiteSpace(DownCommand),
        _ => false
    };

    public PenSettings Clone() => (PenSettings)MemberwiseClone();
}

public static class PenMode
{
    public const string Unknown = "unknown";
    public const string ZAxis = "z";
    public const string Command = "command";

    public static string Title(string mode) => mode switch
    {
        ZAxis => "Ось Z (винт/сервопривод как ось)",
        Command => "Команда M3/M5 (соленоид, серво)",
        _ => "Не выбран"
    };
}

public sealed class SpeedSettings
{
    /// <summary>Скорость ручного перемещения (переездов), мм/мин.</summary>
    public double JogFeed { get; set; } = 1000;
    public double FineJogFeed { get; set; } = 200;

    public SpeedSettings Clone() => (SpeedSettings)MemberwiseClone();
}

/// <summary>
/// Проверенное соответствие «кнопка на экране → ось и знак».
/// Заполняется мастером проверки направлений, а не догадкой.
/// </summary>
public sealed class AxisMapping
{
    /// <summary>Куда поехала каретка при команде X+.</summary>
    public string XPlusIs { get; set; } = "";   // "right" | "left"
    /// <summary>Куда поехала каретка при команде Y+.</summary>
    public string YPlusIs { get; set; } = "";   // "back" | "forward"
    public bool Verified { get; set; }
    public string VerifiedAt { get; set; } = "";

    public int SignForX(bool wantRight) => XPlusIs == "right" ? (wantRight ? 1 : -1) : (wantRight ? -1 : 1);
    public int SignForY(bool wantBack) => YPlusIs == "back" ? (wantBack ? 1 : -1) : (wantBack ? -1 : 1);

    public AxisMapping Clone() => (AxisMapping)MemberwiseClone();
}
