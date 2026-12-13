using System.Windows;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using GrblPilot.Profiles;

namespace GrblPilot.Handwriting;

/// <summary>Предпросмотр: как текст ляжет на лист тем же рукописным шрифтом.</summary>
public static class PreviewRenderer
{
    private const double PxPerMm = 3.2;

    public static BitmapSource? Render(CalibrationProfile profile, HandwritingLayout layout, string text)
    {
        if (text.Trim().Length == 0) return null;

        var width = profile.WidthMm ?? 210;
        var height = profile.HeightMm ?? 297;

        var visual = new DrawingVisual();
        using (var ctx = visual.RenderOpen())
        {
            ctx.DrawRectangle(Brushes.White, new Pen(new SolidColorBrush(Color.FromRgb(0xE3, 0xE3, 0xE8)), 1),
                new Rect(0, 0, width * PxPerMm, height * PxPerMm));

            var lines = layout.WrapText(text, out _);
            var y = HandwritingLayout.FontSizeMm;
            foreach (var line in lines)
            {
                for (var i = 0; i < line.Length; i++)
                {
                    var offset = layout.MeasurePrefix(line, i);
                    ScribblerRenderer.DrawCharacter(ctx, line[i],
                        offset * PxPerMm,
                        (y - HandwritingLayout.FontSizeMm) * PxPerMm,
                        HandwritingLayout.FontSizeMm * PxPerMm);
                }
                y += layout.LineStepMm;
                if (y > height) break;
            }
        }

        var bitmap = new RenderTargetBitmap(
            (int)(width * PxPerMm), (int)(height * PxPerMm), 96, 96, PixelFormats.Pbgra32);
        bitmap.Render(visual);
        bitmap.Freeze();
        return bitmap;
    }
}
