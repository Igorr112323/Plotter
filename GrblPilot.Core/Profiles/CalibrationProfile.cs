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

    /// <summary>Углы листа в координатах станка в порядке обхода по часовой стрелке.</summary>
    public List<CornerPoint> Corners { get; set; } = new();

    /// <summary>Верхний левый угол листа в координатах станка, мм.</summary>
    public double? OriginX { get; set; }
    public double? OriginY { get; set; }

    /// <summary>Нижний правый угол листа в координатах станка, мм.</summary>
    public double? EndX { get; set; }
    public double? EndY { get; set; }

    /// <summary>Размер листа, посчитанный из снятых углов.</summary>
    public double? WidthMm { get; set; }
    public double? HeightMm { get; set; }

    /// <summary>Что выяснили про направления стрелок (без этого движение не идёт).</summary>
    public AxisMapping? AxisMapping { get; set; }

    public string UpdatedAt { get; set; } = DateTime.Now.ToString("yyyy-MM-dd HH:mm");

    /// <summary>
    /// Пересчитать границы по снятым углам: начало — минимум по осям, конец — максимум.
    /// Так размер листа берётся из реальных замеров, а не из предположений.
    /// </summary>
    public void UpdateBounds()
    {
        if (Corners.Count == 0) return;
        OriginX = Math.Round(Corners.Min(c => c.X), 3);
        OriginY = Math.Round(Corners.Min(c => c.Y), 3);
        EndX = Math.Round(Corners.Max(c => c.X), 3);
        EndY = Math.Round(Corners.Max(c => c.Y), 3);
        WidthMm = Math.Round(EndX.Value - OriginX.Value, 3);
        HeightMm = Math.Round(EndY.Value - OriginY.Value, 3);
    }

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

/// <summary>Угол листа, снятый кареткой. Координаты — в системе станка, мм.</summary>
public sealed class CornerPoint
{
    public double X { get; set; }
    public double Y { get; set; }
}
