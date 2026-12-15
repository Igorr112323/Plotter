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
/// Одно окно: подключение, калибровка и письмо. Текст слева, предпросмотр справа,
/// «Загрузить Word», «Писать», «Стоп» — в верхней строке после статуса.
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
                return;
            }

            var step = profile.LineStepMm > 0 ? profile.LineStepMm : 8;
            var text = PlainText.Text;
            var result = _engine.Build(profile, text, step);
            _lastResult = result;
            _strokes = result.Strokes;

            PreviewTitle.Text = result.RemainingText.Length switch
            {
                0 => "Лист · весь текст влез",
                _ => "Лист · остаток перенесётся на следующий"
            };
            PreviewImage.Source = FitPreview(result);

            if (result.Error is not null) Status(result.Error);
        }
        catch (Exception ex)
        {
            Status("Предпросмотр: " + ex.Message);
        }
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

        // Никаких проверок платы и никаких «$$» перед письмом: управление станком
        // наше, все команды движения выдаёт PenDrive (удержание моторов, Z0, прижим).
        Status($"Пишу. Прижим {PressText(profile)} мм, Z0 — перо поднято.");
        if (_strokes.Count == 0)
        {
            Status("Нет текста для письма.");
            return;
        }

        var (lines, error) = GCodeWriter.Build(profile, _strokes,
            profile.WriteFeedMmPerMin, profile.PenDownCommand, profile.PenUpCommand,
            profile.PenAlwaysDown);
        if (error is not null)
        {
            Status(error);
            return;
        }

        var written = PlainText.Text;
        var remaining = _lastResult?.RemainingText ?? string.Empty;

        if (MessageBox.Show(
                "Пишется один лист — потом станок остановится."
                + (remaining.Length > 0
                    ? "\n\nОстаток текста останется в поле «Текст»: положите следующий лист и нажмите «Писать» ещё раз."
                    : string.Empty)
                + "\n\nВо время письма программа удерживает моторы. После полного завершения будет установлено $1=0 и отправлен мягкий reset GRBL (Ctrl-X), чтобы снять питание с драйверов. Контроллер перезапустится; перед следующим письмом проверьте его состояние и калибровку. При отмене или ошибке reset не отправляется, моторы остаются удерживаться. Проверьте физическую кнопку аварийной остановки."
                + "\n\nНачать?",
                "Письмо", MessageBoxButton.YesNo, MessageBoxImage.Warning) != MessageBoxResult.Yes)
            return;

        _writing = new CancellationTokenSource();
        WriteButton.IsEnabled = false;
        StopWriteButton.IsEnabled = true;
        PlainText.IsEnabled = false;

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
                if (remaining.Length > 0)
                {
                    // Пока писали, текст могли править — тогда поле не трогаем.
                    if (PlainText.Text == written)
                    {
                        // Написанное убираем из поля: остаток встанет на следующий лист
                        // ровно с того символа, где оборвался этот.
                        PlainText.Text = remaining;
                        _lastResult = null;
                        UpdatePreview();
                    }
                    Status("Лист написан. " + PenState() +
                           " В поле «Текст» — остаток для следующего листа.");
                }
                else
                {
                    Status("Готово: текст написан. " + PenState());
                }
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
            WriteButton.IsEnabled = true;
            StopWriteButton.IsEnabled = false;
            PlainText.IsEnabled = true;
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
