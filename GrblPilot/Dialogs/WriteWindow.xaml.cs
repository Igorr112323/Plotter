using System.Globalization;
using System.IO;
using System.Windows;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using GrblPilot.Grbl;
using GrblPilot.Handwriting;
using GrblPilot.Writing;
using GrblPilot.Profiles;
using Microsoft.Win32;

namespace GrblPilot.Dialogs;

/// <summary>
/// Ввод текста и письмо им на плоттере. Слева — обычный текст, справа — как он
/// будет написан. Отступы и поля не используются: письмо начинается от левого
/// верхнего снятого угла листа.
/// </summary>
public partial class WriteWindow : Window
{
    private readonly GrblClient _client;
    private readonly ProfileStore _store;
    private readonly CalibrationProfile _profile;
    private readonly HandwritingLayout _layout = new();
    private List<PenStroke> _strokes = new();
    private CancellationTokenSource? _writing;

    public WriteWindow(CalibrationProfile profile, GrblClient client, ProfileStore store)
    {
        InitializeComponent();
        _profile = profile;
        _client = client;
        _store = store;

        ProfileText.Text = profile.WidthMm is { } w && profile.HeightMm is { } h
            ? $"{profile.Name} · {w:0.#}×{h:0.#} мм"
            : profile.Name;

        LineStepBox.Text = profile.LineStepMm.ToString("0.##", CultureInfo.InvariantCulture);
        FeedBox.Text = profile.WriteFeedMmPerMin.ToString("0", CultureInfo.InvariantCulture);
        PenDownBox.Text = profile.PenDownCommand ?? "";
        PenUpBox.Text = profile.PenUpCommand ?? "";
        PenAlwaysDown.IsChecked = profile.PenAlwaysDown;

        Closed += (_, _) => _writing?.Cancel();
        UpdatePreview();
    }

    // ---------- общий лист и шаг строк ----------

    private HandwritingLayout BuildLayout(out double lineStep)
    {
        lineStep = Number(LineStepBox.Text, _profile.LineStepMm);
        var pageWidth = _profile.WidthMm ?? 210;
        var pageHeight = _profile.HeightMm ?? 297;

        return new HandwritingLayout
        {
            LineStepMm = lineStep,
            PageWidthMm = pageWidth,
            // строки до нижнего края листа, без полей
            LineCount = Math.Max(1, (int)Math.Floor((pageHeight - HandwritingLayout.FontSizeMm) / lineStep))
        };
    }

    private static double Number(string text, double fallback) =>
        double.TryParse(text.Replace(',', '.'), NumberStyles.Float,
            CultureInfo.InvariantCulture, out var value) && value > 0
            ? value
            : fallback;

    // ---------- предпросмотр ----------

    private void UpdatePreview()
    {
        try
        {
            var layout = BuildLayout(out _);
            var text = PlainText.Text;
            _strokes = layout.Layout(text);
            PreviewTitle.Text = text.Trim().Length == 0
                ? "Рукописный текст"
                : $"Рукописный текст · строк: {_strokes.Count}";
            PreviewImage.Source = RenderPreview(layout, text);
            StatusText.Text = _strokes.Count == 0
                ? "Введите текст слева или откройте документ Word."
                : "";
        }
        catch (Exception ex)
        {
            StatusText.Text = "Не удалось построить предпросмотр: " + ex.Message;
        }
    }

    /// <summary>Простая отрисовка строк тем же шрифтом — чтобы видеть результат до письма.</summary>
    private BitmapSource? RenderPreview(HandwritingLayout layout, string text)
    {
        if (text.Trim().Length == 0) return null;

        var width = _profile.WidthMm ?? 210;
        var height = _profile.HeightMm ?? 297;
        const double pxPerMm = 3.2;

        var visual = new DrawingVisual();
        using (var ctx = visual.RenderOpen())
        {
            ctx.DrawRectangle(Brushes.White, null,
                new Rect(0, 0, width * pxPerMm, height * pxPerMm));

            var lines = layout.WrapText(text, out _);
            var step = layout.LineStepMm;
            var y = HandwritingLayout.FontSizeMm;
            foreach (var line in lines)
            {
                for (var i = 0; i < line.Length; i++)
                {
                    var offset = layout.MeasurePrefix(line, i);
                    ScribblerRenderer.DrawCharacter(ctx, line[i],
                        offset * pxPerMm, (y - HandwritingLayout.FontSizeMm) * pxPerMm,
                        HandwritingLayout.FontSizeMm * pxPerMm);
                }
                y += step;
                if (y > height) break;
            }
        }

        var bitmap = new RenderTargetBitmap(
            (int)(width * pxPerMm), (int)(height * pxPerMm), 96, 96, PixelFormats.Pbgra32);
        bitmap.Render(visual);
        bitmap.Freeze();
        return bitmap;
    }

    // ---------- текст ----------

    private void OnOpenWord(object sender, RoutedEventArgs e)
    {
        var dialog = new OpenFileDialog
        {
            Title = "Открыть документ Word",
            Filter = "Документ Word (*.docx)|*.docx"
        };
        if (dialog.ShowDialog(this) != true) return;

        try
        {
            PlainText.Text = WordImporter.ReadText(dialog.FileName);
            UpdatePreview();
        }
        catch (Exception ex)
        {
            StatusText.Text = "Не удалось прочитать документ: " + ex.Message;
        }
    }

    private void OnClear(object sender, RoutedEventArgs e)
    {
        PlainText.Clear();
        UpdatePreview();
    }

    // ---------- письмо ----------

    private async void OnWrite(object sender, RoutedEventArgs e)
    {
        UpdatePreview();
        if (_strokes.Count == 0)
        {
            StatusText.Text = "Нет текста для письма.";
            return;
        }

        _profile.LineStepMm = Number(LineStepBox.Text, _profile.LineStepMm);
        _profile.WriteFeedMmPerMin = Number(FeedBox.Text, _profile.WriteFeedMmPerMin);
        _profile.PenDownCommand = string.IsNullOrWhiteSpace(PenDownBox.Text) ? null : PenDownBox.Text.Trim();
        _profile.PenUpCommand = string.IsNullOrWhiteSpace(PenUpBox.Text) ? null : PenUpBox.Text.Trim();
        _profile.PenAlwaysDown = PenAlwaysDown.IsChecked == true;
        _store.Save(_profile);

        if (!_client.IsConnected)
        {
            StatusText.Text = "Нет связи со станком.";
            return;
        }

        var (lines, error) = GCodeWriter.Build(_profile, _strokes,
            _profile.WriteFeedMmPerMin, _profile.PenDownCommand, _profile.PenUpCommand,
            _profile.PenAlwaysDown);
        if (error is not null)
        {
            StatusText.Text = error;
            return;
        }

        if (MessageBox.Show(
                $"Станок начнёт писать сразу.\n\nСтрок: {CountLines()}, команд: {lines.Count}.\n\nНачать?",
                "Письмо", MessageBoxButton.YesNo, MessageBoxImage.Question) != MessageBoxResult.Yes)
            return;

        _writing = new CancellationTokenSource();
        SetWriting(true);
        try
        {
            var sent = 0;
            foreach (var line in lines)
            {
                if (_writing.IsCancellationRequested) break;
                if (line.StartsWith(';')) continue;

                var (ok, err) = await _client.SendAsync(line);
                sent++;
                if (!ok)
                {
                    StatusText.Text = $"Станок остановился на команде «{line}»: {err}";
                    break;
                }

                if (sent % 25 == 0)
                    StatusText.Text = $"Пишу… отправлено {sent} из {lines.Count}";
            }

            if (!_writing.IsCancellationRequested && sent >= lines.Count)
                StatusText.Text = "Готово: текст написан.";
        }
        catch (Exception ex)
        {
            StatusText.Text = "Ошибка письма: " + ex.Message;
        }
        finally
        {
            SetWriting(false);
        }
    }

    private int CountLines() => _strokes.Count;

    private void OnStop(object sender, RoutedEventArgs e)
    {
        _writing?.Cancel();
        _client.CancelJog();
        _client.FeedHold();
        StatusText.Text = "Остановлено.";
    }

    private void SetWriting(bool writing)
    {
        _writing ??= writing ? new CancellationTokenSource() : null;
        if (!writing) _writing = null;
        StopButton.IsEnabled = writing;
        PlainText.IsEnabled = !writing;
    }
}
