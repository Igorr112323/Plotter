using System.Globalization;
using System.Windows.Controls;
using System.Windows;
using System.Windows.Media;
using System.Windows.Threading;
using GrblPilot.Dialogs;
using GrblPilot.Grbl;
using GrblPilot.Profiles;

namespace GrblPilot;

public partial class MainWindow : Window
{
    private readonly GrblClient _client = new();
    private readonly ProfileStore _store = new();
    private readonly List<CalibrationProfile> _profiles = new();
    private readonly DispatcherTimer _portRefreshTimer;

    private CalibrationProfile? _activeProfile;
    private GrblStatus? _lastStatus;
    private double _jogStep = 1;
    private double _jogFeed = 1000;
    private bool _busy;

    public MainWindow()
    {
        InitializeComponent();
        RefreshPorts();
        LoadProfiles();

        _client.StatusChanged += OnStatusChanged;
        _client.LogLine += OnLogLine;
        _client.Disconnected += OnDisconnected;

        _portRefreshTimer = new DispatcherTimer { Interval = TimeSpan.FromSeconds(3) };
        _portRefreshTimer.Tick += (_, _) => { if (!_client.IsConnected) RefreshPorts(); };
        _portRefreshTimer.Start();

        UpdateControls();
        AppendLog("Готово к подключению. Выберите COM-порт и нажмите «Подключить».");
    }

    // ---------- порты ----------

    private void RefreshPorts()
    {
        var current = PortCombo.SelectedItem as string;
        var ports = GrblClient.GetPorts();
        PortCombo.ItemsSource = ports.Length > 0
            ? ports
            : new[] { "портов не найдено" };
        PortCombo.IsEnabled = ports.Length > 0;
        if (current is not null && ports.Contains(current))
            PortCombo.SelectedItem = current;
        else if (ports.Length > 0)
            PortCombo.SelectedIndex = 0;
    }

    private void OnRefreshPorts(object sender, RoutedEventArgs e) => RefreshPorts();

    private void OnConnectClick(object sender, RoutedEventArgs e)
    {
        if (_client.IsConnected) { Disconnect(); return; }
        _ = ConnectAsync();
    }

    private async Task ConnectAsync()
    {
        ConnectionError(null);
        var port = PortCombo.SelectedItem as string;
        if (string.IsNullOrWhiteSpace(port) || port.Contains("не найдено"))
        {
            ConnectionError("COM-порт не выбран. Подключите плоттер USB-кабелем и обновите список (↻).");
            return;
        }
        if (BaudCombo.SelectedItem is not System.Windows.Controls.ComboBoxItem baudItem ||
            !int.TryParse(baudItem.Content?.ToString(), out var baud))
        {
            baud = 115200;
        }

        SetBusy(true, "Подключение…");
        try
        {
            await _client.ConnectAsync(port, baud);
            SetConnection(true);
            ConnectButton.Content = "Отключить";
            FirmwareText.Visibility = Visibility.Visible;
            var fw = _client.FirmwareInfo.FirstOrDefault(l => l.StartsWith("VER:"))
                     ?? _client.FirmwareInfo.FirstOrDefault()
                     ?? "прошивка не ответила";
            FirmwareText.Text = "Станок: " + fw;
            FillSettingsView();
            UpdateMachineInfo();
            AppendLog($"Подключено к {port} @ {baud}.");
        }
        catch (Exception ex)
        {
            _client.DisconnectQuietly();
            SetConnection(false);
            ConnectionError(ExplainPortError(ex, port));
        }
        finally
        {
            SetBusy(false);
            UpdateControls();
        }
    }

    private static string ExplainPortError(Exception ex, string port)
    {
        var message = ex.Message;
        if (ex is UnauthorizedAccessException)
            return $"Порт {port} занят другой программой. Закройте Candle/GRBL-Plotter/терминал и повторите.";
        if (message.Contains("not exist", StringComparison.OrdinalIgnoreCase) ||
            message.Contains("не существует", StringComparison.OrdinalIgnoreCase))
            return $"Порт {port} не найден. Проверьте кабель и драйвер USB-серийного адаптера (CH340/CP210x/FTDI).";
        return "Не удалось подключиться: " + message;
    }

    private void Disconnect()
    {
        _client.DisconnectQuietly();
        SetConnection(false);
        ConnectButton.Content = "Подключить";
        FirmwareText.Visibility = Visibility.Collapsed;
        UpdateControls();
        AppendLog("Отключено.");
    }

    private void OnDisconnected(string reason)
    {
        Dispatcher.Invoke(() =>
        {
            SetConnection(false);
            ConnectButton.Content = "Подключить";
            ConnectionError("Связь потеряна: " + reason);
            UpdateControls();
            AppendLog("Связь потеряна: " + reason);
        });
    }

    private void ConnectionError(string? text)
    {
        if (string.IsNullOrEmpty(text))
        {
            ConnErrorBox.Visibility = Visibility.Collapsed;
            return;
        }
        ConnErrorText.Text = text;
        ConnErrorBox.Visibility = Visibility.Visible;
    }

    private void SetConnection(bool connected)
    {
        ConnectionDot.Fill = connected
            ? new SolidColorBrush(Color.FromRgb(0x34, 0xC7, 0x59))
            : new SolidColorBrush(Color.FromRgb(0xB0, 0xB0, 0xB5));
        ConnectionText.Text = connected ? "Подключено" : "Не подключено";
        PortCombo.IsEnabled = !connected;
        BaudCombo.IsEnabled = !connected;
    }

    // ---------- состояние ----------

    private void OnStatusChanged(GrblStatus status)
    {
        Dispatcher.Invoke(() =>
        {
            _lastStatus = status;
            StateText.Text = status.StateTitle;
            StatePill.Background = status.State switch
            {
                GrblState.Alarm => new SolidColorBrush(Color.FromRgb(0xFF, 0xE5, 0xE3)),
                GrblState.Idle => new SolidColorBrush(Color.FromRgb(0xE7, 0xF8, 0xEB)),
                GrblState.Run or GrblState.Jog => new SolidColorBrush(Color.FromRgb(0xE5, 0xF0, 0xFF)),
                GrblState.Hold => new SolidColorBrush(Color.FromRgb(0xFF, 0xF2, 0xDC)),
                _ => new SolidColorBrush(Color.FromRgb(0xED, 0xED, 0xF0))
            };
            StateHint.Text = status.StateExplanation;
            PosX.Text = Format(status.X);
            PosY.Text = Format(status.Y);
            PosZ.Text = Format(status.Z);
            PinsText.Text = string.IsNullOrEmpty(status.Pins)
                ? ""
                : "Сработали входы: " + status.Pins;
            UpdateControls();
        });
    }

    private static string Format(double? value) =>
        value is null ? "—" : value.Value.ToString("0.00", CultureInfo.InvariantCulture);

    private void OnLogLine(string line)
    {
        if (line.StartsWith('<')) return; // телеметрию в журнал не пишем, она частая
        Dispatcher.BeginInvoke(() => AppendLog("← " + line));
    }

    private void AppendLog(string text)
    {
        LogBox.AppendText($"[{DateTime.Now:HH:mm:ss}] {text}{Environment.NewLine}");
        LogBox.ScrollToEnd();
    }

    // ---------- обновление доступности ----------

    private void UpdateControls()
    {
        var connected = _client.IsConnected;
        var status = _lastStatus;
        var ready = connected && status?.IsReadyForJog == true;
        var mapping = _activeProfile?.AxisMapping;
        var directionsVerified = mapping?.Verified == true;

        var canJog = ready && directionsVerified && !_busy;
        BtnXLeft.IsEnabled = canJog;
        BtnXRight.IsEnabled = canJog;
        BtnYBack.IsEnabled = canJog;
        BtnYForward.IsEnabled = canJog;
        BtnStop.IsEnabled = connected;
        BtnPenUp.IsEnabled = ready && !_busy && PenConfigured;
        BtnPenDown.IsEnabled = ready && !_busy && PenConfigured;
        HomeButton.IsEnabled = connected && !_busy;

        DirectionWarning.Visibility = directionsVerified ? Visibility.Collapsed : Visibility.Visible;
        DirectionOkBox.Visibility = directionsVerified ? Visibility.Visible : Visibility.Collapsed;
        if (directionsVerified && mapping is not null)
        {
            DirectionOkText.Text =
                $"Направления проверены {mapping.VerifiedAt}. " +
                $"Команда X+ ведёт {(mapping.XPlusIs == "right" ? "вправо" : "влево")}, " +
                $"Y+ — {(mapping.YPlusIs == "back" ? "от оператора" : "к оператору")}.";
        }

        var penMode = _activeProfile?.Pen.Mode ?? PenMode.Unknown;
        PenStatusText.Text = PenConfigured
            ? $"Режим: {PenMode.Title(penMode)}" +
              (penMode == PenMode.ZAxis
                  ? $", Z вверх {_activeProfile!.Pen.UpZ:0.##} мм, вниз {_activeProfile.Pen.DownZ:0.##} мм"
                  : $", команды: «{_activeProfile!.Pen.UpCommand}» / «{_activeProfile.Pen.DownCommand}»")
            : "Механизм пера не настроен. Пока не задан, кнопки пера отключены — программа не угадывает высоты и команды.";

        HomingHint.Text = !connected
            ? "Home недоступен: нет связи."
            : _client.Settings.HomingEnabled
                ? "Функция homing включена ($22=1). Home отправит $H и запустит поиск концевиков."
                : "По настройкам станка homing не включён ($22=0). Home может привести к аварии — уточните поддержку концевиков.";
    }

    private bool PenConfigured => _activeProfile?.Pen.IsConfigured == true;

    private void SetBusy(bool busy, string? statusText = null)
    {
        _busy = busy;
        if (statusText is not null) AppendLog(statusText);
        ConnectButton.IsEnabled = !busy;
    }

    // ---------- движение ----------

    private void OnStepChanged(object sender, System.Windows.Controls.SelectionChangedEventArgs e)
    {
        if (StepCombo.SelectedItem is System.Windows.Controls.ComboBoxItem item &&
            item.Tag is string tag && double.TryParse(tag, NumberStyles.Float,
                CultureInfo.InvariantCulture, out var step))
            _jogStep = step;
    }

    private void OnFeedChanged(object sender, System.Windows.Controls.SelectionChangedEventArgs e)
    {
        if (FeedCombo.SelectedItem is System.Windows.Controls.ComboBoxItem item &&
            item.Tag is string tag && double.TryParse(tag, NumberStyles.Float,
                CultureInfo.InvariantCulture, out var feed))
            _jogFeed = feed;
    }

    private void OnJogXLeft(object sender, RoutedEventArgs e) => _ = JogAsync('X', wantPositive: false);
    private void OnJogXRight(object sender, RoutedEventArgs e) => _ = JogAsync('X', wantPositive: true);
    private void OnJogYBack(object sender, RoutedEventArgs e) => _ = JogAsync('Y', wantPositive: true);
    private void OnJogYForward(object sender, RoutedEventArgs e) => _ = JogAsync('Y', wantPositive: false);

    /// <summary>
    /// Джог с учётом проверенного соответствия: «вправо» — это не обязательно X+.
    /// Если направления не проверены, кнопки и так заблокированы.
    /// </summary>
    private async Task JogAsync(char axis, bool wantPositive)
    {
        var mapping = _activeProfile?.AxisMapping;
        if (mapping?.Verified != true)
        {
            AppendLog("Направления не проверены — движение отменено.");
            return;
        }
        if (!_client.IsConnected)
        {
            ConnectionError("Нет связи со станком.");
            return;
        }
        if (_lastStatus?.IsReadyForJog != true)
        {
            AppendLog($"Станок не готов к джогу: {_lastStatus?.StateTitle ?? "состояние неизвестно"}.");
            return;
        }

        var sign = axis == 'X' ? mapping.SignForX(wantPositive) : mapping.SignForY(wantPositive);
        var distance = _jogStep * sign;
        try
        {
            var (accepted, error) = await _client.JogAsync(axis, distance, _jogFeed);
            if (!accepted)
            {
                AppendLog($"Джог отклонён станком: {error}");
                if (error?.Contains("ALARM", StringComparison.OrdinalIgnoreCase) == true)
                    ConnectionError("Станок в аварии. Снимите аварию или выполните Home.");
            }
        }
        catch (Exception ex)
        {
            AppendLog("Ошибка отправки: " + ex.Message);
        }
    }

    private void OnStopMotion(object sender, RoutedEventArgs e)
    {
        _client.CancelJog();
        _client.FeedHold();
        AppendLog("Стоп: отправлена отмена джога (0x85) и пауза (!).");
    }

    private void OnHold(object sender, RoutedEventArgs e)
    {
        _client.FeedHold();
        AppendLog("Пауза (!).");
    }

    private void OnResume(object sender, RoutedEventArgs e)
    {
        _client.Resume();
        AppendLog("Продолжение (~).");
    }

    private async void OnUnlockAlarm(object sender, RoutedEventArgs e)
    {
        if (!_client.IsConnected) return;
        var (ok, error) = await _client.UnlockAlarmAsync();
        AppendLog(ok ? "Авария снята ($X)." : "Не удалось снять аварию: " + error);
        if (ok) ConnectionError(null);
    }

    private void OnSoftReset(object sender, RoutedEventArgs e)
    {
        if (!_client.IsConnected) return;
        var answer = MessageBox.Show(
            "Сбросить контроллер (Ctrl-X)?\n\nТекущая позиция и состояние будут потеряны," +
            " каретка останется на месте.", "Сброс", MessageBoxButton.YesNo, MessageBoxImage.Warning);
        if (answer != MessageBoxResult.Yes) return;
        _client.SoftReset();
        AppendLog("Отправлен мягкий сброс (Ctrl-X).");
    }

    private async void OnHomeClick(object sender, RoutedEventArgs e)
    {
        if (!_client.IsConnected) return;
        var homing = _client.Settings.HomingEnabled;
        var text = homing
            ? "Выполнить Home ($H)?\n\nСтанок поедет к концевикам. Убедитесь, что рабочая зона свободна."
            : "По настройкам станка homing не включён ($22=0).\n\n" +
              "Если концевиков нет, Home приведёт к аварии. Выполнить всё равно?";
        if (MessageBox.Show(text, "Home", MessageBoxButton.YesNo, MessageBoxImage.Warning)
            != MessageBoxResult.Yes) return;

        AppendLog("Отправлен Home ($H).");
        var (ok, error) = await _client.HomeAsync();
        AppendLog(ok ? "Home завершён." : "Home не выполнен: " + error);
    }

    private async void OnGotoXY(object sender, RoutedEventArgs e)
    {
        if (!_client.IsConnected) return;
        if (!double.TryParse(GotoX.Text.Replace(',', '.'), NumberStyles.Float,
                CultureInfo.InvariantCulture, out var x) ||
            !double.TryParse(GotoY.Text.Replace(',', '.'), NumberStyles.Float,
                CultureInfo.InvariantCulture, out var y))
        {
            MessageBox.Show("Введите числа в поля X и Y.", "Переезд",
                MessageBoxButton.OK, MessageBoxImage.Information);
            return;
        }
        var feed = _jogFeed.ToString("0", CultureInfo.InvariantCulture);
        var command = $"G90 G21 G0 X{x.ToString("0.###", CultureInfo.InvariantCulture)} " +
                      $"Y{y.ToString("0.###", CultureInfo.InvariantCulture)} F{feed}";
        if (MessageBox.Show($"Отправить: {command}\n\nСтанок поедет сразу.", "Переезд",
                MessageBoxButton.YesNo, MessageBoxImage.Warning) != MessageBoxResult.Yes) return;
        var (ok, error) = await _client.SendAsync(command);
        AppendLog(ok ? $"Переезд: {command}" : $"Переезд отклонён: {error}");
    }

    // ---------- перо ----------

    private void OnPenUp(object sender, RoutedEventArgs e) => _ = MovePenAsync(down: false);
    private void OnPenDown(object sender, RoutedEventArgs e) => _ = MovePenAsync(down: true);

    private async Task MovePenAsync(bool down)
    {
        var pen = _activeProfile?.Pen;
        if (pen is null || !pen.IsConfigured)
        {
            AppendLog("Перо не настроено — команда не отправлена.");
            return;
        }
        try
        {
            if (pen.Mode == PenMode.ZAxis)
            {
                var target = down ? pen.DownZ!.Value : pen.UpZ!.Value;
                var command = $"G90 G21 G1 Z{target.ToString("0.###", CultureInfo.InvariantCulture)} " +
                              $"F{pen.ZFeed.ToString("0", CultureInfo.InvariantCulture)}";
                var (ok, error) = await _client.SendAsync(command);
                AppendLog(ok ? $"Перо {(down ? "опущено" : "поднято")}: {command}"
                             : $"Перо: ошибка — {error}");
            }
            else
            {
                var command = down ? pen.DownCommand! : pen.UpCommand!;
                var (ok, error) = await _client.SendAsync(command);
                AppendLog(ok ? $"Перо {(down ? "опущено" : "поднято")}: {command}"
                             : $"Перо: ошибка — {error}");
            }
        }
        catch (Exception ex)
        {
            AppendLog("Перо: " + ex.Message);
        }
    }

    private void OnConfigurePen(object sender, RoutedEventArgs e)
    {
        if (_activeProfile is null)
        {
            MessageBox.Show("Сначала выберите профиль калибровки.", "Перо");
            return;
        }
        var dialog = new PenSetupWindow(_activeProfile, _client) { Owner = this };
        if (dialog.ShowDialog() == true)
        {
            PersistActiveProfile();
            UpdateControls();
        }
    }

    // ---------- профили ----------

    private void LoadProfiles(string? selectId = null)
    {
        _profiles.Clear();
        _profiles.AddRange(_store.LoadAll(ensureDefaults: false));
        ProfileList.ItemsSource = null;
        ProfileList.ItemsSource = _profiles;
        var target = selectId is null ? _activeProfile : _profiles.FirstOrDefault(p => p.Id == selectId);
        ProfileList.SelectedItem = target ?? _profiles.FirstOrDefault();
    }

    private void OnProfileSelected(object sender, System.Windows.Controls.SelectionChangedEventArgs e)
    {
        if (ProfileList.SelectedItem is CalibrationProfile profile)
        {
            _activeProfile = profile;
            ActiveProfileText.Text = $"Активный: {profile.Name} · {profile.Summary}";
            UpdateControls();
        }
    }

    private void PersistActiveProfile()
    {
        if (_activeProfile is null) return;
        _store.Save(_activeProfile);
        LoadProfiles(_activeProfile.Id);
    }

    private void OnNewProfile(object sender, RoutedEventArgs e)
    {
        var dialog = new ProfileNameWindow("Новый профиль", "Свой лист",
            new[] { ProfileKind.A4, ProfileKind.Notebook, ProfileKind.Custom }) { Owner = this };
        if (dialog.ShowDialog() != true) return;
        var profile = new CalibrationProfile
        {
            Name = dialog.ProfileName,
            Kind = dialog.Kind,
            WidthMm = ProfileKind.PaperSize(dialog.Kind)?.Width,
            HeightMm = ProfileKind.PaperSize(dialog.Kind)?.Height
        };
        _store.Save(profile);
        _activeProfile = profile;
        LoadProfiles(profile.Id);
        UpdateControls();
    }

    private void OnOpenCalibration(object sender, RoutedEventArgs e)
    {
        if (_activeProfile is null)
        {
            MessageBox.Show("Выберите профиль в списке.", "Калибровка");
            return;
        }
        var window = new GrblPilot.Dialogs.CalibrationWindow(_activeProfile, _client) { Owner = this };
        if (window.ShowDialog() == true)
        {
            PersistActiveProfile();
            UpdateControls();
        }
    }

    private void OnApplyProfile(object sender, RoutedEventArgs e)
    {
        if (_activeProfile is null) return;
        PersistActiveProfile();
        UpdateControls();
        MessageBox.Show(
            $"Профиль «{_activeProfile.Name}» применён.\n\n{_activeProfile.Summary}",
            "Профиль", MessageBoxButton.OK, MessageBoxImage.Information);
    }

    private void OnOpenProfileFolder(object sender, RoutedEventArgs e)
    {
        try
        {
            System.Diagnostics.Process.Start(new System.Diagnostics.ProcessStartInfo
            {
                FileName = _store.FolderPath,
                UseShellExecute = true
            });
        }
        catch (Exception ex)
        {
            MessageBox.Show("Не удалось открыть папку: " + ex.Message);
        }
    }

    // ---------- направления ----------

    private void OnDirectionWizard(object sender, RoutedEventArgs e)
    {
        if (_activeProfile is null)
        {
            MessageBox.Show("Сначала выберите профиль.", "Проверка направлений");
            return;
        }
        if (!_client.IsConnected)
        {
            MessageBox.Show("Сначала подключитесь к станку: проверка требует движения.",
                "Проверка направлений", MessageBoxButton.OK, MessageBoxImage.Information);
            return;
        }
        if (_lastStatus?.State == GrblState.Alarm)
        {
            MessageBox.Show("Станок в аварии. Снимите аварию ($X) или выполните Home.",
                "Проверка направлений", MessageBoxButton.OK, MessageBoxImage.Warning);
            return;
        }

        var wizard = new DirectionWizardWindow(_client) { Owner = this };
        if (wizard.ShowDialog() != true || wizard.Mapping is null) return;

        _activeProfile.AxisMapping = wizard.Mapping;
        _activeProfile.AxisMapping.Verified = true;
        _activeProfile.AxisMapping.VerifiedAt = DateTime.Now.ToString("yyyy-MM-dd HH:mm");
        PersistActiveProfile();
        UpdateControls();
    }

    // ---------- прочее ----------

    private void OnSendManualCommand(object sender, RoutedEventArgs e)
    {
        var dialog = new ManualCommandWindow(_client) { Owner = this };
        dialog.ShowDialog();
    }

    private void FillSettingsView()
    {
        var lines = _client.Settings.Values.Keys.OrderBy(k => k)
            .Select(k => _client.Settings.Describe(k));
        SettingsBox.Text = string.Join(Environment.NewLine, lines);
        if (string.IsNullOrEmpty(SettingsBox.Text))
            SettingsBox.Text = "Станок не прислал настройки ($$).";
    }

    private void UpdateMachineInfo()
    {
        var s = _client.Settings;
        var parts = new List<string>();
        var fw = _client.FirmwareInfo.FirstOrDefault(l => l.StartsWith("VER:"));
        if (fw is not null) parts.Add("Прошивка: " + fw.Replace("VER:", "").Trim());
        if (s.Get(100) is { } sx) parts.Add($"Шагов/мм X: {sx:0.###}");
        if (s.Get(101) is { } sy) parts.Add($"Шагов/мм Y: {sy:0.###}");
        if (s.Get(102) is { } sz) parts.Add($"Шагов/мм Z: {sz:0.###}");
        if (s.Get(130) is { } mx) parts.Add($"Ход X: {mx:0.#} мм");
        if (s.Get(131) is { } my) parts.Add($"Ход Y: {my:0.#} мм");
        if (s.Get(132) is { } mz) parts.Add($"Ход Z: {mz:0.#} мм");
        parts.Add($"Soft limits: {(s.SoftLimitsEnabled ? "вкл" : "выкл")}");
        parts.Add($"Homing: {(s.HomingEnabled ? "вкл" : "выкл")}");
        parts.Add($"$3 (инверсия направлений): {(int)(s.Get(3) ?? 0)}");
        MachineInfoText.Text = string.Join(Environment.NewLine, parts);
    }
}
