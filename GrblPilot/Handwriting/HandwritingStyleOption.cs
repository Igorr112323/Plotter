namespace GrblPilot.Handwriting;

/// <summary>Почерк, который можно выбрать в главном окне.</summary>
public sealed record HandwritingStyleOption(string Id, string Name)
{
    public override string ToString() => Name;
}
