using System.Windows;
using System.Windows.Media;
using System.Windows.Threading;
using GrblPilot.Dialogs;
using GrblPilot.Grbl;
using GrblPilot.Profiles;

namespace GrblPilot;

/// <summary>
/// Всё управление — в одной строке сверху: порт, «Подключить», выбор калибровки,
/// «Калибровка». Остальное окно пустое; движения — только в окне калибровки.
/// </summary>
public partial class MainWindow : Window
{
    private readonly GrblClient _client = new();
    private readonly ProfileStore _store = new();
    private readonly DispatcherTimer _portRefreshTimer;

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
                Dispatcher.BeginInvoke(() => ShowError("Станок ответил ошибкой: " + line));
        };
    }

    /// <summary>Короткая подпись для выпадающего списка.</summary>
    private sealed record ProfileItem(CalibrationProfile Profile)
    {
        public string Title => Profile.WidthMm is { } w && Profile.HeightMm is { } h
            ? $"{Profile.Name} — {w:0.#}×{h:0.#} мм"
            : Profile.Name;
        public override string ToString() => Title;
    }

    // ---------- порт ----------

    private void RefreshPorts()
    {
        var ports = GrblClient.GetPorts();
        var current = PortCombo.SelectedItem as string;
        PortCombo.ItemsSource = ports;
        if (ports.Length == 0)
        {
            PortCombo.SelectedItem = null;
            PortCombo.Text = "COM-порт не найден";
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
            ShowError(null);
            return;
        }

        ShowError(null);
        var port = PortCombo.SelectedItem as string;
        if (string.IsNullOrWhiteSpace(port))
        {
            ShowError("COM-порт не найден: подключите плоттер USB-кабелем.");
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
            ShowError(Explain(ex, port));
        }
        finally
        {
            ConnectButton.IsEnabled = true;
        }
    }

    private static string Explain(Exception ex, string port)
    {
        if (ex is UnauthorizedAccessException)
            return $"Порт {port} занят другой программой. Закройте Candle или терминал, которые держат порт.";
        var message = ex.Message;
        if (message.Contains("not exist", StringComparison.OrdinalIgnoreCase) ||
            message.Contains("не существует", StringComparison.OrdinalIgnoreCase) ||
            message.Contains("denied", StringComparison.OrdinalIgnoreCase))
            return $"Не удалось открыть {port}. Проверьте кабель и драйвер USB-адаптера (CH340/CP210x/FTDI).";
        return "Не удалось подключиться: " + message;
    }

    private void OnDisconnected(string reason) => Dispatcher.BeginInvoke(() =>
    {
        SetConnection(false);
        ConnectButton.Content = "Подключить";
        ShowError("Связь потеряна: " + reason);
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

    private void ShowError(string? text)
    {
        if (string.IsNullOrEmpty(text))
        {
            ErrorBox.Visibility = Visibility.Collapsed;
            return;
        }
        ErrorText.Text = text;
        ErrorBox.Visibility = Visibility.Visible;
    }

    // ---------- калибровки ----------

    private void LoadProfiles(string? selectId = null)
    {
        var items = _store.LoadAll().Select(p => new ProfileItem(p)).ToList();
        var previous = selectId ?? (ProfileCombo.SelectedItem as ProfileItem)?.Profile.Id;
        ProfileCombo.ItemsSource = items;
        ProfileCombo.SelectedItem = items.FirstOrDefault(i => i.Profile.Id == previous)
                                    ?? items.FirstOrDefault();
        ProfileCombo.IsEnabled = items.Count > 0;
    }

    private void OnCalibrateClick(object sender, RoutedEventArgs e)
    {
        if (!_client.IsConnected)
        {
            ShowError("Сначала подключитесь к станку: калибровка двигает каретку.");
            return;
        }

        var selected = (ProfileCombo.SelectedItem as ProfileItem)?.Profile;
        var window = new CalibrationWindow(selected, _client, _store) { Owner = this };
        window.ShowDialog();

        LoadProfiles(window.SavedProfileId);
        ShowError(null);
    }

    private void OnWriteClick(object sender, RoutedEventArgs e)
    {
        if (!_client.IsConnected)
        {
            ShowError("Сначала подключитесь к станку: письмо двигает каретку.");
            return;
        }

        var selected = (ProfileCombo.SelectedItem as ProfileItem)?.Profile;
        if (selected is null || selected.Corners.Count < 4)
        {
            ShowError("Сначала откалибруйте лист: нужны четыре угла.");
            return;
        }

        var window = new WriteWindow(selected, _client, _store) { Owner = this };
        window.ShowDialog();
        LoadProfiles(selected.Id);
    }
}
