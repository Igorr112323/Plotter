using System.Globalization;
using System.Windows;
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
/// Одно окно: подключение, калибровка и письмо. Текст и выбор почерка слева,
/// предпросмотр справа; «Загрузить Word», «Писать», «Стоп» — в верхней строке.
/// </summary>
public partial class MainWindow : Window
{
    private readonly GrblClient _client = new();
    private readonly ProfileStore _store = new();
    private readonly DispatcherTimer _portRefreshTimer;
    private List<PenStroke> _strokes = new();
    private readonly HandwritingEngine _engine = new();
    private CancellationTokenSource? _writing;
    private DispatcherTimer? _previewTimer;
    private HandwritingEngine.Result? _lastResult;
    private ImportedWordDocument? _importedWordDocument;
    private readonly List<HandwritingEngine.Result> _pageResults = new();
    private int _previewPageIndex;
    private int _nextPageToWrite;
    private string? _pageSetKey;

    public MainWindow()
    {
        InitializeComponent();
        HandwritingStyleCombo.ItemsSource = HandwritingEngine.AvailableStyles;
        HandwritingStyleCombo.SelectedValue = HandwritingEngine.DefaultStyleId;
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
        public string Title => Profile.WidthMm is { } w && Profile.HeightMm is { } h
            ? $"{Profile.Name} — {w:0.#}×{h:0.#} мм"
            : Profile.Name;
    }

    private CalibrationProfile? Selected => (ProfileCombo.SelectedItem as ProfileItem)?.Profile;
    private string SelectedHandwritingStyleId =>
        HandwritingStyleCombo.SelectedValue as string ?? HandwritingEngine.DefaultStyleId;

    // ---------- порт ----------

    private void RefreshPorts()
    {
        // COM1/COM2 — порты материнской платы, плоттера там не бывает:
        // ставим их в конец, чтобы первым выбирался реальный адаптер станка.
        var ports = GrblClient.GetPorts()
            .OrderBy(p => p is "COM1" or "COM2" ? 1 : 0)
            .ThenBy(p => p)
            .ToArray();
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

    private void OnHandwritingStyleChanged(object sender, System.Windows.Controls.SelectionChangedEventArgs e)
    {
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
        if (window.SavedProfileId is not null)
            Status("Калибровка сохранена; предпросмотр пересчитан по новым углам.");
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
                _pageResults.Clear();
                _pageSetKey = null;
                _nextPageToWrite = 0;
                _previewPageIndex = 0;
                _lastResult = null;
                _strokes.Clear();
                PreviewImage.Source = null;
                PreviewTitle.Text = "Предпросмотр";
                UpdatePageControls();
                return;
            }

            var step = profile.LineStepMm > 0 ? profile.LineStepMm : 8;
            var text = PlainText.Text;
            var wordDocument = _importedWordDocument?.Text == text ? _importedWordDocument : null;
            var handwritingStyleId = SelectedHandwritingStyleId;
            var pageSetKey = BuildPageSetKey(profile, text, step, wordDocument, handwritingStyleId);
            if (!string.Equals(pageSetKey, _pageSetKey, StringComparison.Ordinal))
            {
                _pageSetKey = pageSetKey;
                _nextPageToWrite = 0;
                _previewPageIndex = 0;
                _pageResults.Clear();

                const int maxPreviewPages = 100;
                var remaining = text;
                var remainingDocument = wordDocument;
                for (int pageNumber = 0; pageNumber < maxPreviewPages
                    && !string.IsNullOrWhiteSpace(remaining); pageNumber++)
                {
                    HandwritingEngine.Result page = _engine.Build(profile, remaining, step,
                        remainingDocument, handwritingStyleId);
                    _pageResults.Add(page);
                    if (page.Error is not null)
                    {
                        Status(page.Error);
                        break;
                    }
                    if (string.IsNullOrWhiteSpace(page.RemainingText))
                        break;
                    if (string.Equals(page.RemainingText, remaining, StringComparison.Ordinal))
                    {
                        Status("Не удалось разбить текст на страницы: следующий лист не продвинул текст.");
                        break;
                    }
                    remaining = page.RemainingText;
                    remainingDocument = page.RemainingDocument;
                }

                if (_pageResults.Count == maxPreviewPages
                    && !string.IsNullOrWhiteSpace(_pageResults[^1].RemainingText))
                    Status("Предпросмотр ограничен 100 листами. Разделите документ на части.");
            }

            if (_pageResults.Count == 0)
            {
                _lastResult = null;
                _strokes.Clear();
                PreviewImage.Source = null;
                PreviewTitle.Text = "Предпросмотр";
                UpdatePageControls();
                return;
            }

            _previewPageIndex = Math.Clamp(_previewPageIndex, 0, _pageResults.Count - 1);
            ShowPreviewPage();
        }
        catch (Exception ex)
        {
            Status("Предпросмотр: " + ex.Message);
        }
    }

    private static string BuildPageSetKey(CalibrationProfile profile, string text, double lineStepMm,
        ImportedWordDocument? wordDocument, string handwritingStyleId)
    {
        static string Number(double? value) =>
            value?.ToString("R", CultureInfo.InvariantCulture) ?? string.Empty;

        var corners = string.Join(";", profile.Corners.Select(c =>
            Number(c.X) + "," + Number(c.Y)));
        return string.Join("\\n", profile.Id, text, Number(profile.WidthMm),
            Number(profile.HeightMm), Number(lineStepMm), corners,
            wordDocument?.FormatKey ?? string.Empty, handwritingStyleId);
    }

    private void ShowPreviewPage()
    {
        if (_pageResults.Count == 0)
            return;

        _previewPageIndex = Math.Clamp(_previewPageIndex, 0, _pageResults.Count - 1);
        _lastResult = _pageResults[_previewPageIndex];
        _strokes = _lastResult.Strokes;
        PreviewImage.Source = FitPreview(_lastResult);
        PreviewTitle.Text = _lastResult.Error is not null
            ? $"Лист {_previewPageIndex + 1} · ошибка"
            : $"Лист {_previewPageIndex + 1} из {_pageResults.Count}";
        PreviewPageCountText.Text = $"{_previewPageIndex + 1} / {_pageResults.Count}";
        UpdatePageControls();
    }

    private void UpdatePageControls()
    {
        var hasPages = _pageResults.Count > 0;
        PreviousPreviewPageButton.IsEnabled = hasPages && _previewPageIndex > 0 && _writing is null;
        NextPreviewPageButton.IsEnabled = hasPages
            && _previewPageIndex < _pageResults.Count - 1 && _writing is null;
        PreviewPageCountText.Text = hasPages ? $"{_previewPageIndex + 1} / {_pageResults.Count}" : "0 / 0";

        bool hasUnwrittenNextPage = _nextPageToWrite > 0 && _nextPageToWrite < _pageResults.Count;
        HandwritingStyleCombo.IsEnabled = _writing is null && !hasUnwrittenNextPage;
        NextSheetButton.Visibility = hasUnwrittenNextPage ? Visibility.Visible : Visibility.Collapsed;
        NextSheetButton.IsEnabled = hasUnwrittenNextPage && _writing is null;
        WriteButton.IsEnabled = _writing is null && _nextPageToWrite == 0 && hasPages;
        if (_nextPageToWrite == _pageResults.Count && _pageResults.Count > 0)
        {
            WriteButton.Content = "Заново";
            WriteButton.IsEnabled = _writing is null;
        }
        else
            WriteButton.Content = "Писать";
    }

    private void OnPreviousPreviewPage(object sender, RoutedEventArgs e)
    {
        if (_previewPageIndex <= 0) return;
        _previewPageIndex--;
        ShowPreviewPage();
    }

    private void OnNextPreviewPage(object sender, RoutedEventArgs e)
    {
        if (_previewPageIndex >= _pageResults.Count - 1) return;
        _previewPageIndex++;
        ShowPreviewPage();
    }

    /// <summary>Предпросмотр подгоняется под панель: лист вписан целиком, без каши в углу.</summary>
    private BitmapSource? FitPreview(HandwritingEngine.Result result)
    {
        var width = PreviewHost.ActualWidth - 24;
        var height = PreviewHost.ActualHeight - 24;
        return result.RenderPreview(width, height);
    }

    private void OnPreviewSizeChanged(object sender, SizeChangedEventArgs e)
    {
        if (_lastResult is null) return;
        PreviewImage.Source = FitPreview(_lastResult);
    }

    private void OnTextChanged(object sender, System.Windows.Controls.TextChangedEventArgs e)
    {
        if (_importedWordDocument is not null
            && !string.Equals(PlainText.Text, _importedWordDocument.Text, StringComparison.Ordinal))
            _importedWordDocument = null;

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
            _importedWordDocument = WordImporter.ReadDocument(dialog.FileName);
            PlainText.Text = _importedWordDocument.Text;
            UpdatePreview();
        }
        catch (Exception ex)
        {
            Status("Не удалось прочитать документ: " + ex.Message);
        }
    }

    // ---------- письмо ----------

    private async void OnWriteClick(object sender, RoutedEventArgs e)
    {
        UpdatePreview();
        if (_pageResults.Count == 0)
        {
            Status("Нет готовых страниц для письма.");
            return;
        }
        if (_nextPageToWrite > 0 && _nextPageToWrite < _pageResults.Count)
        {
            Status("Лист уже написан. Замените бумагу и нажмите «Дальше».");
            return;
        }
        if (_nextPageToWrite >= _pageResults.Count && _pageResults.Count > 0)
        {
            if (MessageBox.Show("Все листы уже написаны. Начать заново с первого листа?",
                    "Повторная печать", MessageBoxButton.YesNo, MessageBoxImage.Question)
                != MessageBoxResult.Yes)
                return;
            _nextPageToWrite = 0;
            _previewPageIndex = 0;
        }

        await WritePageAsync(_nextPageToWrite);
    }

    private async void OnNextSheetClick(object sender, RoutedEventArgs e)
    {
        UpdatePreview();
        if (_nextPageToWrite <= 0 || _nextPageToWrite >= _pageResults.Count)
            return;

        await WritePageAsync(_nextPageToWrite);
    }

    private async Task WritePageAsync(int pageIndex)
    {
        if (pageIndex < 0 || pageIndex >= _pageResults.Count)
        {
            Status("Номер листа вне диапазона.");
            return;
        }

        var pageResult = _pageResults[pageIndex];
        if (pageResult.Error is not null)
        {
            Status(pageResult.Error);
            return;
        }
        _previewPageIndex = pageIndex;
        ShowPreviewPage();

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

        // Никаких проверок платы и никаких «$$» перед письмом: управление станком
        // наше, все команды движения выдаёт PenDrive (удержание моторов, Z0, прижим).
        Status($"Пишу. Прижим {PressText(profile)} мм, Z0 — перо поднято.");
        if (_strokes.Count == 0)
        {
            Status("Нет текста для письма.");
            return;
        }

        var (lines, error) = GCodeWriter.Build(profile, pageResult.Strokes,
            profile.WriteFeedMmPerMin, profile.PenDownCommand, profile.PenUpCommand,
            profile.PenAlwaysDown, GCodeWriter.MinimumWritingBoundaryDistanceMm);
        if (error is not null)
        {
            Status(error);
            return;
        }

        var nextPageHint = pageIndex + 1 < _pageResults.Count
            ? " После листа станок остановится; замените бумагу в том же положении и нажмите «Дальше»."
            : string.Empty;
        var paperHint = pageIndex > 0
            ? "\n\nУстановите чистый лист точно в ту же калиброванную позицию."
            : string.Empty;
        if (MessageBox.Show(
                $"Печатается лист {pageIndex + 1} из {_pageResults.Count}." + nextPageHint + paperHint
                + "\n\nВо время письма программа удерживает моторы. После завершения будет установлено $1=0 и отправлен мягкий reset GRBL, чтобы снять питание с драйверов. Перед следующим листом контроллер проверит Z0 заново. При отмене или ошибке reset не отправляется; проверьте физическую кнопку аварийной остановки."
                + "\n\nНачать?",
                "Письмо", MessageBoxButton.YesNo, MessageBoxImage.Warning) != MessageBoxResult.Yes)
            return;

        _writing = new CancellationTokenSource();
        UpdatePageControls();
        StopWriteButton.IsEnabled = true;
        PlainText.IsEnabled = false;
        ProfileCombo.IsEnabled = false;
        LoadWordButton.IsEnabled = false;
        CalibrationButton.IsEnabled = false;

        var penCoordinateEstablished = false;
        var writeFailed = false;
        var completed = false;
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
                    writeFailed = true;
                    // После таймаута неизвестно, успела ли плата выполнить движение.
                    // Повтор G91/G1 мог бы сдвинуть ось второй раз и ударить в упор.
                    var uncertain = err is not null && err.StartsWith("(таймаут", StringComparison.Ordinal);
                    Status(uncertain
                        ? $"Нет подтверждения на «{line}»: команда могла выполниться. Повторять движение небезопасно; проверьте станок вручную. Состояние: {_client.Status?.State}."
                        : $"Станок остановился на «{line}»: {err}");
                    break;
                }
                if (line.StartsWith("G92 Z0", StringComparison.Ordinal))
                    penCoordinateEstablished = true;
                if (sent % 25 == 0)
                    Status($"Пишу… отправлено {sent} из {lines.Count}");
            }

            if (!_writing.IsCancellationRequested && !writeFailed)
            {
                completed = true;
                Status($"Лист {pageIndex + 1} из {_pageResults.Count} написан. " + PenState());
            }
        }
        catch (Exception ex)
        {
            Status("Ошибка письма: " + ex.Message);
        }
        finally
        {
            // Поднимать Z командой «абсолютный ноль» можно только после того,
            // как программа успешно установила Z0. Иначе движение может быть непредсказуемым.
            // При штатном завершении пера оставляем его опущенным в начальной точке,
            // как задано последней командой G-code. Поднимаем только при отмене/ошибке.
            if (!completed && penCoordinateEstablished && _client.IsConnected)
            {
                try
                {
                    var (lifted, liftErr) = await _client.SendAsync(PenDrive.Up());
                    if (!lifted)
                        Status("Не удалось подтвердить подъём пера: " + (liftErr ?? "нет ответа") +
                               ". Проверьте положение и поднимите перо вручную перед следующим движением.");
                }
                catch (Exception ex)
                {
                    Status("Не удалось проверить подъём пера: " + ex.Message +
                           ". Проверьте положение вручную перед следующим движением.");
                }
            }
            else if (!penCoordinateEstablished)
            {
                Status("Z0 не подтверждён; автоматический подъём не отправлен. Проверьте перо вручную.");
            }

            // $1=255 нужен во время письма, чтобы оси не сдвинулись под нагрузкой.
            // После полностью подтверждённого задания сначала снимаем настройку удержания,
            // затем выполняем мягкий reset: на плате пользователя только reset физически
            // снимает питание с драйверов. Reset не делаем при ошибке/отмене.
            if (completed && _client.IsConnected)
            {
                try
                {
                    var (released, releaseErr) = await _client.SendAsync(PenDrive.ReleaseMotors());
                    if (!released)
                        Status("Письмо завершено, но не удалось подтвердить $1=0: " +
                               (releaseErr ?? "нет ответа") +
                               ". Моторы могут остаться под током; проверьте плату вручную.");
                    else
                    {
                        var settingReply = await _client.QueryAsync("$1");
                        if (settingReply.Any(line => line.Trim() == "$1=0"))
                        {
                            _client.SoftReset();
                            await Task.Delay(300);
                            Status("Письмо завершено. GRBL подтвердил $1=0; отправлен мягкий reset для снятия питания с моторов. Проверьте состояние и калибровку перед следующим письмом.");
                        }
                        else
                            Status("Письмо завершено, но GRBL не подтвердил значение $1=0. Мягкий reset не отправлен. Ответ: " +
                                   string.Join("; ", settingReply));
                    }
                }
                catch (Exception ex)
                {
                    Status("Письмо завершено, но не удалось установить $1=0: " + ex.Message +
                           ". Моторы могут остаться под током.");
                }
            }

            _writing = null;
            StopWriteButton.IsEnabled = false;

            if (completed)
            {
                _nextPageToWrite = pageIndex + 1;
                if (_nextPageToWrite < _pageResults.Count)
                {
                    _previewPageIndex = _nextPageToWrite;
                    ShowPreviewPage();
                    Status($"Лист {pageIndex + 1} из {_pageResults.Count} готов. Замените лист и нажмите «Дальше». " + PenState());
                }
                else
                {
                    _previewPageIndex = Math.Min(pageIndex, _pageResults.Count - 1);
                    ShowPreviewPage();
                    Status($"Готово: все {_pageResults.Count} листов написаны. " + PenState());
                }
            }

            bool waitingForNextSheet = _nextPageToWrite > 0 && _nextPageToWrite < _pageResults.Count;
            PlainText.IsEnabled = !waitingForNextSheet;
            ProfileCombo.IsEnabled = !waitingForNextSheet && _store.LoadAll().Count > 0;
            LoadWordButton.IsEnabled = !waitingForNextSheet;
            CalibrationButton.IsEnabled = !waitingForNextSheet && _client.IsConnected;
            UpdatePageControls();
        }
    }

    /// <summary>Что сейчас с пером: Z по данным станка. Z=0 — перо поднято.</summary>
    private string PenState()
    {
        var z = _client.Status?.MachinePosition is { Length: > 2 } mpos ? mpos[2] : (double?)null;
        if (z is null) return "Положение Z станок не сообщил.";
        return Math.Abs(z.Value) < 0.05
            ? "Z=0.000 — перо поднято."
            : $"Z={z.Value.ToString("0.000", CultureInfo.InvariantCulture)} — перо НЕ в нуле, поднимите ручным пультом.";
    }

    private void OnStopWrite(object sender, RoutedEventArgs e)
    {
        // Остановить выдачу следующих строк. Текущая строка сначала получит ответ,
        // после чего основной цикл выполнит безопасную очистку и подъём только при установленном Z0.
        // Это не аппаратный E-stop и не мгновенная остановка движения.
        _writing?.Cancel();
        Status("Останавливаю после текущей команды…");
    }

    private static string PressText(CalibrationProfile profile) =>
        (profile.PenPressMm > 0 ? profile.PenPressMm : PenDrive.DefaultPressMm)
            .ToString("0.##", CultureInfo.InvariantCulture);
}
