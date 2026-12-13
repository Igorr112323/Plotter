using System.Globalization;
using System.Windows;
using System.Windows.Media;
using System.Windows.Threading;
using GrblPilot.Dialogs;
using GrblPilot.Grbl;
using GrblPilot.Handwriting;
using GrblPilot.Profiles;
using GrblPilot.Writing;
using Microsoft.Win32;

namespace GrblPilot;

/// <summary>
/// Одно окно: подключение, калибровка и письмо. Текст слева, предпросмотр справа,
/// кнопки «Писать» и «Стоп» — в верхней строке рядом с калибровкой.
/// </summary>
public partial class MainWindow : Window
{
    private readonly GrblClient _client = new();
    private readonly ProfileStore _store = new();
    private readonly DispatcherTimer _portRefreshTimer;
    private List<PenStroke> _strokes = new();
    private CancellationTokenSource? _writing;

    public MainWindow()
    {
        InitializeComponent();
        RefreshPorts();
        LoadProfiles();

        _portRefreshTimer = new DispatcherTimer { Interval = TimeSpan.FromSeconds(2) };
        _portRefreshTimer.Tick += (_, _) => { if (!_client.IsConnected) RefreshPorts(); };
        _portRefreshTimer.Start();

        _client.Disconnected += OnDisconnected;
        _client.LogLine += line =>
        {
            if (line.StartsWith("error", StringComparison.OrdinalIgnoreCase))
                Dispatcher.BeginInvoke(() => StatusText.Text = "Станок ответил ошибкой: " + line);
        };

        Loaded += (_, _) => UpdatePreview();
        Closed += (_, _) => _writing?.Cancel();
    }

    /// <summary>Короткая подпись для выпадающего списка.</summary>
    private sealed record ProfileItem(CalibrationProfile Profile)
    {
        public string Title => Profile.WidthMm is { } w && Profile.HeightMm is { } h
            ? $"{Profile.Name} — {w:0.#}×{h:0.#} мм"
            : Profile.Name;
    }

    private CalibrationProfile? Selected => (ProfileCombo.SelectedItem as ProfileItem)?.Profile;

    // ---------- порт ----------

    private void RefreshPorts()
    {
        var ports = GrblClient.GetPorts();
        var current = PortCombo.SelectedItem as string;
        PortCombo.ItemsSource = ports;
        if (ports.Length == 0)
        {
            PortCombo.SelectedItem = null;
            PortCombo.Text = "Нет портов";
            return;
        }
        PortCombo.SelectedItem = current is not null && ports.Contains(current) ? current : ports[0];
    }

    private async void OnConnectClick(object sender, RoutedEventArgs e)
    {
        if (_client.IsConnected)
        {
            _client.DisconnectQuietly();
            SetConnection(false);
            ConnectButton.Content = "Подключить";
            return;
        }

        var port = PortCombo.SelectedItem as string;
        if (string.IsNullOrWhiteSpace(port))
        {
            StatusText.Text = "COM-порт не найден: подключите плоттер USB-кабелем.";
            return;
        }

        ConnectButton.IsEnabled = false;
        ConnectButton.Content = "Подключаю…";
        try
        {
            await _client.ConnectAsync(port, 115200);
            SetConnection(true);
            ConnectButton.Content = "Отключить";
        }
        catch (Exception ex)
        {
            _client.DisconnectQuietly();
            SetConnection(false);
            ConnectButton.Content = "Подключить";
            StatusText.Text = Explain(ex, port);
        }
        finally
        {
            ConnectButton.IsEnabled = true;
        }
    }

    private static string Explain(Exception ex, string port)
    {
        if (ex is UnauthorizedAccessException)
            return $"Порт {port} занят другой программой. Закройте Candle или терминал.";
        var message = ex.Message;
        if (message.Contains("not exist", StringComparison.OrdinalIgnoreCase) ||
            message.Contains("не существует", StringComparison.OrdinalIgnoreCase) ||
            message.Contains("denied", StringComparison.OrdinalIgnoreCase))
            return $"Не удалось открыть {port}. Проверьте кабель и драйвер USB-адаптера.";
        return "Не удалось подключиться: " + message;
    }

    private void OnDisconnected(string reason) => Dispatcher.BeginInvoke(() =>
    {
        SetConnection(false);
        ConnectButton.Content = "Подключить";
        StatusText.Text = "Связь потеряна: " + reason;
    });

    private void SetConnection(bool connected)
    {
        ConnectionDot.Fill = new SolidColorBrush(connected
            ? Color.FromRgb(0x34, 0xC7, 0x59)
            : Color.FromRgb(0xB0, 0xB0, 0xB5));
        ConnectionText.Text = connected ? "Подключено" : "Не подключено";
        ConnectionText.Foreground = new SolidColorBrush(connected
            ? Color.FromRgb(0x1D, 0x1D, 0x1F)
            : Color.FromRgb(0x9A, 0x9A, 0x9F));
        PortCombo.IsEnabled = !connected;
    }

    // ---------- калибровки ----------

    private void LoadProfiles(string? selectId = null)
    {
        var items = _store.LoadAll().Select(p => new ProfileItem(p)).ToList();
        var previous = selectId ?? Selected?.Id;
        ProfileCombo.ItemsSource = items;
        ProfileCombo.SelectedItem = items.FirstOrDefault(i => i.Profile.Id == previous)
                                    ?? items.FirstOrDefault();
        ProfileCombo.IsEnabled = items.Count > 0;
        LoadProfileSettings();
        UpdatePreview();
    }

    private void OnProfileChanged(object sender, System.Windows.Controls.SelectionChangedEventArgs e)
    {
        LoadProfileSettings();
        UpdatePreview();
    }

    private void OnCalibrateClick(object sender, RoutedEventArgs e)
    {
        if (!_client.IsConnected)
        {
            StatusText.Text = "Сначала подключитесь к станку: калибровка двигает каретку.";
            return;
        }

        var window = new CalibrationWindow(Selected, _client, _store) { Owner = this };
        window.ShowDialog();
        LoadProfiles(window.SavedProfileId);
    }

    // ---------- параметры письма ----------

    private void LoadProfileSettings()
    {
        if (Selected is not { } profile) return;
        LineStepBox.Text = profile.LineStepMm.ToString("0.##", CultureInfo.InvariantCulture);
        FeedBox.Text = profile.WriteFeedMmPerMin.ToString("0", CultureInfo.InvariantCulture);
        PenDownBox.Text = profile.PenDownCommand ?? "";
        PenUpBox.Text = profile.PenUpCommand ?? "";
        PenAlwaysDown.IsChecked = profile.PenAlwaysDown;
    }

    private void SaveProfileSettings()
    {
        if (Selected is not { } profile) return;
        profile.LineStepMm = Number(LineStepBox.Text, profile.LineStepMm);
        profile.WriteFeedMmPerMin = Number(FeedBox.Text, profile.WriteFeedMmPerMin);
        profile.PenDownCommand = string.IsNullOrWhiteSpace(PenDownBox.Text) ? null : PenDownBox.Text.Trim();
        profile.PenUpCommand = string.IsNullOrWhiteSpace(PenUpBox.Text) ? null : PenUpBox.Text.Trim();
        profile.PenAlwaysDown = PenAlwaysDown.IsChecked == true;
        _store.Save(profile);

        LineStepBox.Text = profile.LineStepMm.ToString("0.##", CultureInfo.InvariantCulture);
        FeedBox.Text = profile.WriteFeedMmPerMin.ToString("0", CultureInfo.InvariantCulture);
    }

    private static double Number(string text, double fallback) =>
        double.TryParse(text.Replace(',', '.'), NumberStyles.Float,
            CultureInfo.InvariantCulture, out var value) && value > 0
            ? value
            : fallback;

    private HandwritingLayout BuildLayout(CalibrationProfile profile)
    {
        var step = Number(LineStepBox.Text, profile.LineStepMm);
        var pageWidth = profile.WidthMm ?? 210;
        var pageHeight = profile.HeightMm ?? 297;
        return new HandwritingLayout
        {
            LineStepMm = step,
            PageWidthMm = pageWidth,
            LineCount = Math.Max(1,
                (int)Math.Floor((pageHeight - HandwritingLayout.FontSizeMm) / step))
        };
    }

    // ---------- предпросмотр и текст ----------

    private void UpdatePreview()
    {
        try
        {
            if (Selected is not { } profile)
            {
                PreviewImage.Source = null;
                PreviewTitle.Text = "Предпросмотр";
                return;
            }

            var layout = BuildLayout(profile);
            var text = PlainText.Text;
            _strokes = layout.Layout(text);
            PreviewTitle.Text = text.Trim().Length == 0
                ? "Предпросмотр"
                : $"Предпросмотр · строк: {_strokes.Count}";
            PreviewImage.Source = PreviewRenderer.Render(profile, layout, text);

            if (text.Trim().Length == 0)
                StatusText.Text = "Введите текст слева или загрузите документ Word.";
        }
        catch (Exception ex)
        {
            StatusText.Text = "Предпросмотр: " + ex.Message;
        }
    }

    /// <summary>Предпросмотр обновляется при вводе, но не чаще 400 мс.</summary>
    private DispatcherTimer? _previewTimer;

    private void OnTextChanged(object sender, System.Windows.Controls.TextChangedEventArgs e)
    {
        if (_previewTimer is null)
        {
            _previewTimer = new DispatcherTimer { Interval = TimeSpan.FromMilliseconds(400) };
            _previewTimer.Tick += (_, _) =>
            {
                _previewTimer?.Stop();
                UpdatePreview();
            };
        }
        _previewTimer.Stop();
        _previewTimer.Start();
    }

    private void OnLoadWord(object sender, RoutedEventArgs e)
    {
        var dialog = new OpenFileDialog
        {
            Title = "Загрузить документ Word",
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

    // ---------- письмо ----------

    private async void OnWriteClick(object sender, RoutedEventArgs e)
    {
        SaveProfileSettings();
        UpdatePreview();

        if (Selected is not { } profile)
        {
            StatusText.Text = "Нет калибровки листа.";
            return;
        }
        if (profile.Corners.Count < 4)
        {
            StatusText.Text = "Сначала откалибруйте лист: нужны четыре угла.";
            return;
        }
        if (!_client.IsConnected)
        {
            StatusText.Text = "Нет связи со станком.";
            return;
        }
        if (_strokes.Count == 0)
        {
            StatusText.Text = "Нет текста для письма.";
            return;
        }

        var (lines, error) = GCodeWriter.Build(profile, _strokes,
            profile.WriteFeedMmPerMin, profile.PenDownCommand, profile.PenUpCommand,
            profile.PenAlwaysDown);
        if (error is not null)
        {
            StatusText.Text = error;
            return;
        }

        if (MessageBox.Show(
                $"Станок начнёт писать сразу.\n\nСтрок: {_strokes.Count}, команд: {lines.Count}.\n\nНачать?",
                "Письмо", MessageBoxButton.YesNo, MessageBoxImage.Question) != MessageBoxResult.Yes)
            return;

        _writing = new CancellationTokenSource();
        WriteButton.IsEnabled = false;
        StopWriteButton.IsEnabled = true;
        PlainText.IsEnabled = false;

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
                    StatusText.Text = $"Станок остановился на «{line}»: {err}";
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
            _writing = null;
            WriteButton.IsEnabled = true;
            StopWriteButton.IsEnabled = false;
            PlainText.IsEnabled = true;
        }
    }

    private void OnStopWrite(object sender, RoutedEventArgs e)
    {
        _writing?.Cancel();
        _client.CancelJog();
        _client.FeedHold();
        StatusText.Text = "Остановлено.";
    }
}
