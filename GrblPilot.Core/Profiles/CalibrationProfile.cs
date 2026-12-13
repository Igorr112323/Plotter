namespace GrblPilot.Profiles;

/// <summary>
/// Одна сохранённая калибровка: границы листа в координатах станка, настройка пера
/// и подтверждённое соответствие стрелок осям. У каждой калибровки свой файл,
/// поэтому правка одной не меняет другие.
/// </summary>
public sealed class CalibrationProfile
{
    public string Id { get; set; } = Guid.NewGuid().ToString("N");
    public string Name { get; set; } = "Лист";

    /// <summary>Верхний левый угол листа в координатах станка, мм.</summary>
    public double? OriginX { get; set; }
    public double? OriginY { get; set; }

    /// <summary>Нижний правый угол листа в координатах станка, мм.</summary>
    public double? EndX { get; set; }
    public double? EndY { get; set; }

    /// <summary>Размер листа, посчитанный из снятых углов.</summary>
    public double? WidthMm { get; set; }
    public double? HeightMm { get; set; }

    public PenSettings Pen { get; set; } = new();

    /// <summary>Что выяснили про направления стрелок (без этого движение не идёт).</summary>
    public AxisMapping? AxisMapping { get; set; }

    public string UpdatedAt { get; set; } = DateTime.Now.ToString("yyyy-MM-dd HH:mm");

    /// <summary>Строка для списка калибровок.</summary>
    public string Summary
    {
        get
        {
            var size = WidthMm is { } w && HeightMm is { } h
                ? $"Лист {w:0.#}×{h:0.#} мм"
                : "Границы не сняты";
            var origin = OriginX is { } x && OriginY is { } y
                ? $" · начало {x:0.#};{y:0.#}"
                : "";
            return size + origin;
        }
    }
}

/// <summary>Как поднимается и опускается перо. Значения задаёт пользователь.</summary>
public sealed class PenSettings
{
    public const string ModeUnknown = "unknown";
    public const string ModeZAxis = "z";
    public const string ModeCommand = "command";

    /// <summary>Тип механизма. Unknown — команды пера не отправляются.</summary>
    public string Mode { get; set; } = ModeUnknown;

    /// <summary>Положение «перо поднято» по Z, мм.</summary>
    public double? UpZ { get; set; }

    /// <summary>Положение «перо опущено» по Z, мм.</summary>
    public double? DownZ { get; set; }

    /// <summary>Подача при подъёме и опускании, мм/мин.</summary>
    public double ZFeed { get; set; } = 300;

    /// <summary>Команда «перо опустить» (соленоид/серво), например «M3 S1000».</summary>
    public string? DownCommand { get; set; }

    /// <summary>Команда «перо поднять», например «M5».</summary>
    public string? UpCommand { get; set; }

    public bool IsConfigured => Mode switch
    {
        ModeZAxis => UpZ.HasValue && DownZ.HasValue,
        ModeCommand => !string.IsNullOrWhiteSpace(UpCommand) &&
                       !string.IsNullOrWhiteSpace(DownCommand),
        _ => false
    };
}

/// <summary>
/// Соответствие «стрелка на экране → знак оси». Заполняется ответами пользователя
/// на пробные движения по 1 мм, а не предположениями.
/// </summary>
public sealed class AxisMapping
{
    /// <summary>Куда поехала каретка при команде X+: "right" или "left".</summary>
    public string XPlusIs { get; set; } = "";

    /// <summary>Куда поехала каретка при команде Y+ по картинке: "forward" (вверх) или "back" (вниз).</summary>
    public string YPlusIs { get; set; } = "";

    public bool Verified { get; set; }
    public string VerifiedAt { get; set; } = "";

    public int SignForX(bool wantRight) =>
        XPlusIs == "right" ? (wantRight ? 1 : -1) : (wantRight ? -1 : 1);

    /// <summary>Знак оси Y, чтобы каретка поехала вверх (вперёд) или вниз по картинке.</summary>
    public int SignForY(bool wantForward) =>
        YPlusIs == "forward" ? (wantForward ? 1 : -1) : (wantForward ? -1 : 1);
}
