using System.Windows;
using GrblPilot.Grbl;
using GrblPilot.Profiles;

namespace GrblPilot.Dialogs;

public partial class DirectionWizardWindow : Window
{
    private readonly GrblClient _client;
    private bool _xTested;
    private bool _yTested;

    public AxisMapping? Mapping { get; private set; }

    public DirectionWizardWindow(GrblClient client)
    {
        InitializeComponent();
        _client = client;

        var settings = client.Settings;
        var parts = new List<string>();
        parts.Add($"Текущее $3 = {(int)(settings.Get(3) ?? 0)} " +
                  $"(X {(settings.IsAxisInverted(0) ? "инвертирован" : "прямой")}, " +
                  $"Y {(settings.IsAxisInverted(1) ? "инвертирован" : "прямой")}).");
        if (settings.Get(130) is { } mx) parts.Add($"Ход X: {mx:0.#} мм.");
        if (settings.Get(131) is { } my) parts.Add($"Ход Y: {my:0.#} мм.");
        StatusText.Text = string.Join(" ", parts);
    }

    private async void OnTestX(object sender, RoutedEventArgs e) => await TestAxisAsync('X');
    private async void OnTestY(object sender, RoutedEventArgs e) => await TestAxisAsync('Y');

    private async Task TestAxisAsync(char axis)
    {
        var busy = axis == 'X' ? TestXButton : TestYButton;
        busy.IsEnabled = false;
        ValidationText.Text = "";
        try
        {
            var feed = 500d;
            var (ok, error) = await _client.JogAsync(axis, 1.0, feed);
            if (!ok)
            {
                ValidationText.Text = $"Станок отклонил команду: {error}";
                return;
            }
            if (axis == 'X') _xTested = true; else _yTested = true;
            ValidationText.Text = "Команда принята. Отметьте, куда реально поехала каретка.";
        }
        catch (Exception ex)
        {
            ValidationText.Text = "Ошибка связи: " + ex.Message;
        }
        finally
        {
            busy.IsEnabled = true;
        }
    }

    private void OnSave(object sender, RoutedEventArgs e)
    {
        if (!_xTested || !_yTested)
        {
            ValidationText.Text = "Сначала выполните обе проверки (X и Y).";
            return;
        }
        if (XRight.IsChecked != true && XLeft.IsChecked != true)
        {
            ValidationText.Text = "Отметьте, куда поехала каретка по X.";
            return;
        }
        if (YBack.IsChecked != true && YForward.IsChecked != true)
        {
            ValidationText.Text = "Отметьте, куда поехала каретка по Y.";
            return;
        }

        Mapping = new AxisMapping
        {
            XPlusIs = XRight.IsChecked == true ? "right" : "left",
            YPlusIs = YBack.IsChecked == true ? "back" : "forward",
            Verified = true,
            VerifiedAt = DateTime.Now.ToString("yyyy-MM-dd HH:mm")
        };
        DialogResult = true;
    }

    private void OnCancel(object sender, RoutedEventArgs e) => DialogResult = false;
}
