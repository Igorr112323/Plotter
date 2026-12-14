using System.Globalization;
using System.Windows;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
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
/// «Загрузить Word», «Писать», «Стоп» — в верхней строке после статуса.
/// </summary>
public partial class MainWindow : Window
{
    private readonly GrblClient _client = new();
    private readonly ProfileStore _store = new();
    private readonly DispatcherTimer _portRefreshTimer;
    private readonly HandwritingEngine _engine = new();
    private CancellationTokenSource? _writing;
    private DispatcherTimer? _previewTimer;
    private HandwritingEngine.Result? _lastResult;
    private int _previewPage;
    private int _nextWritePage;
    private ImportedWordDocument? _importedWord;
    private string? _importedWordText;

    // Просмотр предпросмотра: колесо — масштаб, ЛКМ — перетаскивание. На G-code не влияет.
    private const double MaxPreviewZoom = 10.0;
    private readonly ScaleTransform _previewScale = new();
    private readonly TranslateTransform _previewPan = new();
    private double _previewZoom = 1.0;
    private Point? _panStart;
    private Vector _panOrigin;

    public MainWindow()
    {
        InitializeComponent();
        PreviewImage.RenderTransformOrigin = new Point(0.5, 0.5);
        PreviewImage.RenderTransform = new TransformGroup { Children = { _previewScale, _previewPan } };
        RefreshPorts();
        LoadProfiles();

        _portRefreshTimer = new DispatcherTimer { Interval = TimeSpan.FromSeconds(2) };
        _portRefreshTimer.Tick += (_, _) => { if (!_client.IsConnected) RefreshPorts(); };
        _portRefreshTimer.Start();

        _client.Disconnected += OnDisconnected;
        _client.LogLine += line =>
        {
            if (line.StartsWith("error", StringComparison.OrdinalIgnoreCase))
                Dispatcher.BeginInvoke(() => Status("Станок ответил ошибкой: " + line));
        };

        Loaded += (_, _) => UpdatePreview();
        Closed += (_, _) => _writing?.Cancel();
    }

    /// <summary>Короткая подпись для выпадающего списка.</summary>
    private sealed record ProfileItem(CalibrationProfile Profile)
    {
        public string Title => SheetGeometry.Landscape(Profile) is { } g
            ? $"{Profile.Name} — {g.WidthMm:0.#}×{g.HeightMm:0.#} мм"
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
            Status("COM-порт не найден: подключите плоттер USB-кабелем.");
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
            Status(Explain(ex, port));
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
        Status("Связь потеряна: " + reason);
    });

    /// <summary>Короткое сообщение в заголовке окна: отдельной строки статуса в окне нет.</summary>
    private void Status(string message) => Title = "GrblPilot — " + message;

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
        UpdateWriteButtons();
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
            Status("Сначала подключитесь к станку: калибровка двигает каретку.");
            return;
        }

        var window = new CalibrationWindow(Selected, _client, _store) { Owner = this };
        window.ShowDialog();
        LoadProfiles(window.SavedProfileId);
    }

    // ---------- параметры письма ----------

    private void LoadProfileSettings()
    {
        // Поля параметров убраны из окна: берём сохранённые значения калибровки
        // (шаг строк, подача, команды пера), которые задаются один раз в профиле.
        if (Selected is not { } profile) return;
        if (profile.LineStepMm <= 0) profile.LineStepMm = 8;
        if (profile.WriteFeedMmPerMin <= 0) profile.WriteFeedMmPerMin = 1200;
    }

    // ---------- предпросмотр и текст ----------

    private void UpdatePreview()
    {
        try
        {
            if (Selected is not { } profile)
            {
                PreviewImage.Source = null;
                _lastResult = null;
                PreviewTitle.Text = "Предпросмотр";
                UpdatePageNavigation();
                UpdateWriteButtons();
                return;
            }

            var step = profile.LineStepMm > 0 ? profile.LineStepMm : 8;
            var text = PlainText.Text;
            // Абзацы, выравнивание и разрывы страниц сохраняются, пока текст не правили.
            var document = _importedWord is not null && text == _importedWordText ? _importedWord : null;
            var result = _engine.Build(profile, text, step, document);
            _lastResult = result;

            var pages = result.PageCount;
            _previewPage = Math.Clamp(_previewPage, 0, Math.Max(0, pages - 1));
            ResetPreviewView();
            PreviewTitle.Text = pages switch
            {
                0 => "Предпросмотр",
                1 => "Лист · весь текст влез",
                _ => $"Листов: {pages}"
            };
            ShowPreviewPage();
            UpdatePageNavigation();
            UpdateWriteButtons();

            if (result.Error is not null) Status(result.Error);
        }
        catch (Exception ex)
        {
            Status("Предпросмотр: " + ex.Message);
        }
    }

    private void ShowPreviewPage()
    {
        PreviewImage.Source = _lastResult?.Preview(_previewPage);
    }

    /// <summary>Состояние по умолчанию: весь лист вписан в область, по центру.</summary>
    private void ResetPreviewView()
    {
        _previewZoom = 1.0;
        SetPreviewView(1.0, new Vector(0, 0));
    }

    private void SetPreviewView(double zoom, Vector pan)
    {
        if (zoom <= 1.0)
        {
            zoom = 1.0;
            pan = new Vector(0, 0);
        }
        _previewZoom = zoom;
        _previewScale.ScaleX = zoom;
        _previewScale.ScaleY = zoom;
        _previewPan.X = pan.X;
        _previewPan.Y = pan.Y;
        PreviewHost.Cursor = zoom > 1.0 ? Cursors.SizeAll : null;
    }

    private Vector PreviewPan => new(_previewPan.X, _previewPan.Y);

    private void OnPreviewWheel(object sender, MouseWheelEventArgs e)
    {
        if (_lastResult is null || _lastResult.PageCount == 0) return;
        e.Handled = true;

        var factor = e.Delta > 0 ? 1.2 : 1 / 1.2;
        var zoom = Math.Clamp(_previewZoom * factor, 1.0, MaxPreviewZoom);
        if (Math.Abs(zoom - _previewZoom) < 1e-9) return;

        // Точка под курсором остаётся на месте: m = C + pan + zoom·(u − C).
        var center = new Point(PreviewHost.ActualWidth / 2, PreviewHost.ActualHeight / 2);
        var rel = e.GetPosition(PreviewHost) - center;
        var pan = rel - (rel - PreviewPan) * (zoom / _previewZoom);
        SetPreviewView(zoom, pan);
        ClampPreviewPan();
    }

    private void OnPreviewMouseDown(object sender, MouseButtonEventArgs e)
    {
        if (e.ClickCount == 2)
        {
            ResetPreviewView();
            e.Handled = true;
            return;
        }
        if (_previewZoom <= 1.0) return;

        _panStart = e.GetPosition(PreviewHost);
        _panOrigin = PreviewPan;
        PreviewHost.CaptureMouse();
        e.Handled = true;
    }

    private void OnPreviewMouseMove(object sender, MouseEventArgs e)
    {
        if (_panStart is not { } start) return;
        var now = e.GetPosition(PreviewHost);
        SetPreviewView(_previewZoom, _panOrigin + (now - start));
        ClampPreviewPan();
    }

    private void OnPreviewMouseUp(object sender, MouseButtonEventArgs e)
    {
        _panStart = null;
        if (PreviewHost.IsMouseCaptured) PreviewHost.ReleaseMouseCapture();
    }

    /// <summary>Не даём увести лист слишком далеко за область предпросмотра.</summary>
    private void ClampPreviewPan()
    {
        var limitX = (_previewZoom - 1.0) * PreviewImage.ActualWidth / 2 + PreviewImage.ActualWidth / 4;
        var limitY = (_previewZoom - 1.0) * PreviewImage.ActualHeight / 2 + PreviewImage.ActualHeight / 4;
        var pan = PreviewPan;
        var clamped = new Vector(Math.Clamp(pan.X, -limitX, limitX), Math.Clamp(pan.Y, -limitY, limitY));
        if (clamped != pan) SetPreviewView(_previewZoom, clamped);
    }

    private void UpdatePageNavigation()
    {
        var pages = _lastResult?.PageCount ?? 0;
        PrevPageButton.IsEnabled = pages > 1 && _previewPage > 0;
        NextPageButton.IsEnabled = pages > 1 && _previewPage < pages - 1;
        PageNumberText.Text = pages == 0
            ? "— / —"
            : $"{_previewPage + 1} / {pages}";
    }

    private void OnPrevPage(object sender, RoutedEventArgs e)
    {
        if (_previewPage <= 0) return;
        _previewPage--;
        ShowPreviewPage();
        UpdatePageNavigation();
    }

    private void OnNextPage(object sender, RoutedEventArgs e)
    {
        if (_lastResult is null || _previewPage >= _lastResult.PageCount - 1) return;
        _previewPage++;
        ShowPreviewPage();
        UpdatePageNavigation();
    }

    private void OnTextChanged(object sender, System.Windows.Controls.TextChangedEventArgs e)
    {
        // Текст изменён — документ Word больше не действует, письмо начнётся с первого листа.
        if (_importedWord is not null && PlainText.Text != _importedWordText)
            _importedWord = null;
        if (_writing is null) _nextWritePage = 0;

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
            var document = WordDocumentImporter.Load(dialog.FileName);
            _importedWord = document;
            _importedWordText = document.Text;
            _nextWritePage = 0;
            PlainText.Text = document.Text;
            UpdatePreview();
        }
        catch (Exception ex)
        {
            _importedWord = null;
            Status("Не удалось прочитать документ: " + ex.Message);
        }
    }

    // ---------- письмо ----------

    private async void OnWriteClick(object sender, RoutedEventArgs e)
    {
        UpdatePreview();

        if (Selected is not { } profile)
        {
            Status("Нет калибровки листа.");
            return;
        }
        if (profile.Corners.Count < 4)
        {
            Status("Сначала откалибруйте лист: нужны четыре угла.");
            return;
        }
        if (!_client.IsConnected)
        {
            Status("Нет связи со станком.");
            return;
        }
        if (_lastResult is not { PageCount: > 0 } result)
        {
            Status("Нет текста для письма.");
            return;
        }

        if (MessageBox.Show(
                $"Текст займёт листов: {result.PageCount}.\n\n"
                + "Каждый лист пишется отдельно: после листа станок останавливается. "
                + "Замените лист и нажмите «Продолжить».\n\nНачать?",
                "Письмо", MessageBoxButton.YesNo, MessageBoxImage.Question) != MessageBoxResult.Yes)
            return;

        await WriteFromAsync(profile, _nextWritePage);
    }

    private async void OnContinueWrite(object sender, RoutedEventArgs e)
    {
        if (Selected is not { } profile)
        {
            Status("Нет калибровки листа.");
            return;
        }
        if (!_client.IsConnected)
        {
            Status("Нет связи со станком.");
            return;
        }
        await WriteFromAsync(profile, _nextWritePage);
    }

    /// <summary>
    /// Пишет листы, начиная с startPage. После каждого листа станок стоит, и программа
    /// ждёт «Продолжить», пока пользователь не заменит лист.
    /// </summary>
    private async Task WriteFromAsync(CalibrationProfile profile, int startPage)
    {
        var result = _lastResult;
        if (result is null || result.PageCount == 0) return;

        var pages = result.PageCount;
        var writing = new CancellationTokenSource();
        _writing = writing;
        WriteButton.IsEnabled = false;
        ContinueWriteButton.IsEnabled = false;
        StopWriteButton.IsEnabled = true;
        PlainText.IsEnabled = false;

        try
        {
            // После «Стоп» станок стоит на паузе: снимаем её перед письмом.
            _client.Resume();

            // Только чтение: $$ — проверяем $1 (отпускание моторов) и $32 (режим письма).
            // Программа ничего не пишет на плату; при несоответствии запись не начинается.
            var boardLines = await _client.QueryAsync("$$");
            var boardError = BoardGuard.Check(boardLines);
            if (boardError is not null)
            {
                Status(boardError);
                return;
            }

            // Перед письмом станок должен стоять в Idle; Z пера задаётся через G92 Z<PenUpZ>
            // (смещение рабочей СК, настройки платы не меняются). Повторяется при каждом старте.
            var stateLine = await ReadStateLineAsync();
            if (stateLine is not null && stateLine.StartsWith("<Hold", StringComparison.Ordinal))
            {
                // Остаток от старой паузы (Стоп старой версии слал «!»): снимаем её один раз.
                _client.Resume();
                await Task.Delay(500);
                stateLine = await ReadStateLineAsync();
            }
            if (stateLine is null || !stateLine.StartsWith("<Idle", StringComparison.Ordinal))
            {
                Status("Запись отменена: станок не в Idle. Ответ платы: " + (stateLine ?? "нет ответа на «?»")
                       + ". Alarm — разблокируйте станок; Run — дождитесь остановки.");
                return;
            }
            var upZText = profile.PenUpZ.ToString("0.000", CultureInfo.InvariantCulture);
            var (zOk, zError) = await _client.SendAsync("G92 Z" + upZText);
            if (!zOk)
            {
                Status("Не удалось задать Z пера (G92): " + zError);
                return;
            }

            for (var page = startPage; page < pages; page++)
            {
                _nextWritePage = page;

                var lines = new List<string>();
                var strokes = result.StrokesFor(page);
                if (strokes.Count > 0)
                {
                    var (built, error) = GCodeWriter.Build(profile, strokes,
                        profile.WriteFeedMmPerMin, profile.PenDownCommand, profile.PenUpCommand,
                        profile.PenAlwaysDown);
                    if (error is not null)
                    {
                        Status(error);
                        return;
                    }
                    lines = built;
                }

                var progress = new Progress<int>(n =>
                {
                    if (n % 25 == 0)
                        Status($"Лист {page + 1} из {pages}: отправлено {n} из {lines.Count}");
                });
                var (_, streamError) = await _client.StreamAsync(lines, progress, CancellationToken.None,
                    () => writing.IsCancellationRequested);

                if (writing.IsCancellationRequested)
                {
                    await FinishAfterStopAsync(profile);
                    return;
                }

                if (streamError is not null)
                {
                    Status($"Станок остановился: {streamError}");
                    return;
                }

                if (page + 1 < pages)
                {
                    _nextWritePage = page + 1;
                    Status($"Лист {page + 1} из {pages} написан. Замените лист и нажмите «Продолжить».");
                    return;
                }
            }

            _nextWritePage = 0;
            if (profile.ReturnToOriginAfterWrite)
                await FinishReturnAsync(profile, profile.ReturnToOriginAfterWrite);
            Status($"Готово: текст написан на {pages} листах.");
        }
        catch (Exception ex)
        {
            Status("Ошибка письма: " + ex.Message);
        }
        finally
        {
            _writing = null;
            WriteButton.IsEnabled = true;
            StopWriteButton.IsEnabled = false;
            PlainText.IsEnabled = true;
            UpdateWriteButtons();
        }
    }

    /// <summary>Одна строка состояния GRBL вида «&lt;Idle|…&gt;» или null, если ответа нет.</summary>
    private async Task<string?> ReadStateLineAsync()
    {
        var lines = await _client.QueryAsync("?");
        return lines.FirstOrDefault(l => l.StartsWith("<", StringComparison.Ordinal));
    }

    /// <summary>После «Стоп»: поднять перо и при включённой опции вернуться в ноль задания.</summary>
    private async Task FinishAfterStopAsync(CalibrationProfile profile)
    {
        var ok = await FinishReturnAsync(profile, profile.ReturnToOriginAfterWrite);
        Status(ok
            ? "Остановлено. Перо поднято" + (profile.ReturnToOriginAfterWrite ? ", станок в нуле задания." : ".")
            : "Остановлено, но поднять перо не удалось — проверьте станок вручную.");
    }

    /// <summary>Поднять перо и (по флагу) вернуться в ноль задания. Возвращает true при успехе.</summary>
    private async Task<bool> FinishReturnAsync(CalibrationProfile profile, bool returnToOrigin)
    {
        var lines = GCodeWriter.BuildPenUpAndReturn(profile, returnToOrigin);
        var (_, error) = await _client.StreamAsync(lines);
        if (error is not null)
        {
            Status("Не удалось поднять перо/вернуться: " + error);
            return false;
        }
        return true;
    }

    private void UpdateWriteButtons()
    {
        var pending = _lastResult is { } r && _nextWritePage > 0 && _nextWritePage < r.PageCount;
        ContinueWriteButton.IsEnabled = _writing is null && pending && _client.IsConnected;
    }

    private void OnStopWrite(object sender, RoutedEventArgs e)
    {
        // Мягкий Стоп: без «!» и без Ctrl-X. Новые строки не отправляются, текущая доигрывается до ok,
        // затем перо поднимается и (если включено в профиле) станок возвращается в ноль.
        _writing?.Cancel();
        _client.CancelJog();
        Status("Останавливаю: дождусь ok текущей строки, подниму перо…");
    }
}
