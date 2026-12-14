using System.Windows;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using GrblPilot.Profiles;
using GrblPilot.Writing;

namespace GrblPilot.Handwriting;

/// <summary>
/// Обёртка над движком «Рукописи» (TextRenderer + Scribbler-шрифт, MIT © aizenbit).
/// Раскладка, переносы, дефисы, соединение букв, вариативность и выравнивание абзацев —
/// тот же код, что в «Рукописи». Здесь только:
///   • лист = снятый прямоугольник калибровки, без полей;
///   • текст целиком внутри листа: раскладка подгоняется под фактический размер штрихов;
///   • bitmap предпросмотра и штрихи G-code используют один и тот же сдвиг и масштаб.
/// </summary>
public sealed class HandwritingEngine
{
    /// <summary>Движок «Рукописи» считает сантиметры; калибровка — в миллиметрах.</summary>
    private const double MmPerUnit = 10.0;

    /// <summary>Сколько раз можно пересчитать раскладку, чтобы текст влез на лист.</summary>
    private const int MaxLayoutAttempts = 200;

    public sealed class Result
    {
        internal TextRenderer? Renderer { get; init; }
        public string? Error { get; init; }
        internal double WidthMm { get; init; }
        internal double HeightMm { get; init; }

        /// <summary>Сколько листов займёт текст.</summary>
        public int PageCount => Renderer is null ? 0 : Renderer.GetPageCount();

        /// <summary>Страница предпросмотра: тот же bitmap, что рисует «Рукопись», на белом листе.</summary>
        internal System.Drawing.Bitmap? PreviewBitmap(int index)
        {
            var page = Renderer?.GetPage(index);
            return page is null ? null : BitmapUtils.OnPaper(page);
        }

        public ImageSource? Preview(int index)
        {
            using var bitmap = PreviewBitmap(index);
            return bitmap is null ? null : BitmapUtils.ImageSourceForBitmap(bitmap);
        }

        /// <summary>Штрихи страницы в мм от угла листа, без обрезки по границе.</summary>
        internal List<PenStroke> UnclippedStrokesFor(int index)
        {
            if (Renderer is null || index < 0 || index >= PageCount)
                return new List<PenStroke>();

            var (shiftX, shiftY) = Renderer.PageShiftMm(index);
            return PageGeometry.ExtractStrokes(Renderer.PageDrawings[index],
                (int)Math.Round(shiftX * TextRenderer.PixelsPerMillimeter),
                (int)Math.Round(shiftY * TextRenderer.PixelsPerMillimeter));
        }

        /// <summary>Штрихи страницы для станка: только то, что целиком внутри листа.</summary>
        public List<PenStroke> StrokesFor(int index)
        {
            return SheetBounds.ClipToRect(UnclippedStrokesFor(index), WidthMm, HeightMm);
        }
    }

    /// <summary>
    /// Текст (или импортированный документ Word с абзацами и разрывами) → страницы.
    /// Лист — прямоугольник калибровки: текст начинается в левом верхнем углу,
    /// верхний и левый край первой строки касаются края листа, ничего не выходит за край.
    /// </summary>
    internal Result Build(CalibrationProfile profile, string text, double lineStepMm,
        ImportedWordDocument? document = null)
    {
        if (document is null && text.Trim().Length == 0) return new Result();

        // Лист — фактический прямоугольник калибровки, длинная сторона горизонтально и сверху.
        if (SheetGeometry.Landscape(profile) is not { WidthMm: > 0, HeightMm: > 0 } geometry)
            return new Result { Error = "Сначала откалибруйте лист: нужны четыре угла." };

        var widthMm = geometry.WidthMm;
        var heightMm = geometry.HeightMm;

        // Шрифт и перо — как в «Рукописи»; отступов и случайного сдвига строк нет.
        var fontSizeMm = TextRenderer.DefaultFontSizeMm;
        TextRenderer.FontSizeMm = fontSizeMm;
        TextRenderer.LeftMarginRandomMm = 0.0;

        var step = Math.Max(1, lineStepMm);
        var lineCount = Math.Max(1, (int)Math.Floor((heightMm - fontSizeMm) / step) + 1);
        var layoutWidthMm = widthMm;

        for (var attempt = 0; attempt < MaxLayoutAttempts; attempt++)
        {
            var candidate = Layout(text, document, layoutWidthMm, lineCount, step, widthMm, heightMm);
            var (overX, overY) = Overflow(candidate, widthMm, heightMm);
            if (overX <= 0 && overY <= 0)
                return candidate;

            // Штрих вылез: сужаем строку (перенос уйдёт раньше) или убираем строку по высоте.
            if (overY > 0)
            {
                if (lineCount <= 1)
                    return Fail("Лист слишком мал для строки текста.", widthMm, heightMm);
                lineCount--;
            }

            if (overX > 0)
            {
                layoutWidthMm -= overX + 0.05;
                if (layoutWidthMm < fontSizeMm * 0.5)
                    return Fail("Лист слишком узкий для этого текста.", widthMm, heightMm);
            }
        }

        return Fail("Текст не удалось разместить на листе.", widthMm, heightMm);
    }

    private static Result Layout(string text, ImportedWordDocument? document, double layoutWidthMm,
        int lineCount, double step, double widthMm, double heightMm)
    {
        var fontSizeMm = TextRenderer.DefaultFontSizeMm;
        var sheet = new Sheet
        {
            // Лист остаётся настоящим (bitmap и граница), а строка сужается правым отступом:
            // правый край текста = Width − RightMargin.
            Width = widthMm / MmPerUnit,
            Height = heightMm / MmPerUnit,
            LeftMargin = 0.0,
            RightMargin = (widthMm - layoutWidthMm) / MmPerUnit,
            FirstLineHeight = fontSizeMm / MmPerUnit,
            DistBetweenLines = step / MmPerUnit,
            LineCount = lineCount
        };
        var notebook = new List<Sheet> { sheet };

        var renderer = document is null
            ? new TextRenderer(text, notebook, true)
            : new TextRenderer(document, notebook, true);

        return new Result
        {
            Renderer = renderer,
            WidthMm = widthMm,
            HeightMm = heightMm
        };
    }

    /// <summary>
    /// На сколько штрихы выходят за лист (мм). Точки считаются с половиной ширины пера,
    /// чтобы видимый след пера тоже оставался внутри листа.
    /// </summary>
    private static (double OverX, double OverY) Overflow(Result result, double widthMm, double heightMm)
    {
        var inset = TextRenderer.PenWidthMm / 2.0;
        double overX = 0.0;
        double overY = 0.0;
        for (var page = 0; page < result.PageCount; page++)
            foreach (var stroke in result.UnclippedStrokesFor(page))
                foreach (var point in stroke.Points)
                {
                    overX = Math.Max(overX, Math.Max(inset - point.X, point.X - (widthMm - inset)));
                    overY = Math.Max(overY, Math.Max(inset - point.Y, point.Y - (heightMm - inset)));
                }
        return (overX, overY);
    }

    private static Result Fail(string message, double widthMm, double heightMm) =>
        new() { Error = message, WidthMm = widthMm, HeightMm = heightMm };
}
