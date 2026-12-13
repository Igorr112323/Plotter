using System.Windows.Media;

namespace GrblPilot.Handwriting;

/// <summary>Отрисовка одного символа шрифта Scribbler — только для предпросмотра.</summary>
public static class ScribblerRenderer
{
    public static void DrawCharacter(DrawingContext context, char character,
        double x, double y, double fontHeight)
    {
        var variants = ScribblerFont.Default.GetVariants(character);
        if (variants is not { Count: > 0 }) return;
        variants[0].Draw(context, x, y, fontHeight, Brushes.Black, 0.4);
    }
}
