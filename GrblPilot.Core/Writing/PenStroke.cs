namespace GrblPilot.Writing;

/// <summary>Точка в миллиметрах от левого верхнего угла листа.</summary>
public readonly record struct StrokePoint(double X, double Y);

/// <summary>Непрерывный штрих пера на листе.</summary>
public sealed class PenStroke
{
    public List<StrokePoint> Points { get; } = new();
}
