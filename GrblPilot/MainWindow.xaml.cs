using System.Windows;
using System.Windows.Media;
using System.Windows.Threading;
using GrblPilot.Dialogs;
using GrblPilot.Grbl;
using GrblPilot.Profiles;

namespace GrblPilot;

/// <summary>
/// Главное окно: подключение к станку, выбор сохранённой калибровки и вход в калибровку.
/// Никаких движений здесь нет — только порт, «Подключить» и калибровка.
/// </summary>
public partial class MainWindow : Window
{
    private readonly GrblClient _client = new();
    private readonly ProfileStore _store = new();
    private readonly DispatcherTimer _portRefreshTimer;
    private CalibrationProfile? _selected;

    public MainWindow()
    {
        InitializeComponent();
        RefreshPorts();

        _portRefreshTimer = new DispatcherTimer { Interval = TimeSpan.FromSeconds(2) };
        _portRefreshTimer.Tick += (_, _) => { if (!_client.IsConnected) RefreshPorts(); };
        _portRefreshTimer.Start();

        _client.Disconnected += OnDisconnected;
        _client.LogLine += line =>
        {
            if (line.StartsWith("error", StringComparison.OrdinalIgnoreCase))
                Dispatcher.BeginInvoke(() => ShowError("Станок ответил ошибкой: " + line));
        };

        LoadProfiles();
    }

    // ---------- порты и подключение ----------

    private void RefreshPorts()
    {
        var ports = GrblClient.GetPorts();
        var current = PortCombo.SelectedItem as string;
        PortCombo.ItemsSource = ports;
        PortCombo.IsEnabled = ports.Length > 0;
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
            ShowError("COM-порт не выбран: подключите плоттер USB-кабелем и нажмите «Подключить» ещё раз.");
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
        var version = _client.FirmwareVersion;
        ConnectionText.Text = connected
            ? "Подключено" + (string.IsNullOrEmpty(version) ? "" : " · прошивка " + version)
            : "Станок не подключён";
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
        var profiles = _store.LoadAll();
        ProfileList.ItemsSource = profiles;
        var target = selectId is null
            ? profiles.FirstOrDefault(p => p.Id == _selected?.Id)
            : profiles.FirstOrDefault(p => p.Id == selectId);
        ProfileList.SelectedItem = target ?? profiles.FirstOrDefault();
    }

    private void OnCalibrateClick(object sender, RoutedEventArgs e)
    {
        if (!_client.IsConnected)
        {
            ShowError("Сначала подключитесь к станку: калибровка двигает каретку.");
            return;
        }

        // Выбранная калибровка открывается как есть, иначе начинается новая.
        if (ProfileList.SelectedItem is CalibrationProfile profile)
        {
            var existing = new CalibrationProfileWindow(profile, _client, _store) { Owner = this };
            existing.ShowDialog();
        }
        else
        {
            var fresh = new CalibrationProfileWindow(null, _client, _store) { Owner = this };
            fresh.ShowDialog();
        }

        _selected = ProfileList.SelectedItem as CalibrationProfile;
        LoadProfiles();
        ShowError(null);
    }
}
