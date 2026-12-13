using System.Globalization;
using System.Windows;
using GrblPilot.Grbl;
using GrblPilot.Profiles;

namespace GrblPilot.Dialogs;

/// <summary>
/// Настройка пера: высоты по Z (захватываются с реального станка) или команды.
/// Ничего не угадывается: значения берутся из станка или вводятся вручную.
/// </summary>
public partial class PenSetupWindow : Window
{
    private readonly CalibrationProfile _profile;
    private readonly GrblClient _client;

    public PenSetupWindow(CalibrationProfile profile, GrblClient client)
    {
        InitializeComponent();
        _profile = profile;
        _client = client;

        var pen = profile.Pen;
        ModeZ.IsChecked = pen.Mode == PenSettings.ModeZAxis;
        ModeCmd.IsChecked = pen.Mode == PenSettings.ModeCommand;
        UpZBox.Text = Format(pen.UpZ);
        DownZBox.Text = Format(pen.DownZ);
        FeedBox.Text = pen.ZFeed.ToString("0", CultureInfo.InvariantCulture);
        UpCommandBox.Text = pen.UpCommand ?? "";
        DownCommandBox.Text = pen.DownCommand ?? "";
    }

    private static string Format(double? value) =>
        value?.ToString("0.###", CultureInfo.InvariantCulture) ?? "";

    private void OnModeChanged(object sender, RoutedEventArgs e) { }

    private void OnCaptureUp(object sender, RoutedEventArgs e) => Capture(up: true);
    private void OnCaptureDown(object sender, RoutedEventArgs e) => Capture(up: false);

    private void Capture(bool up)
    {
        if (_client.Status?.Z is not { } z)
        {
            ErrorText.Text = "Координата Z ещё не получена от станка.";
            return;
        }
        if (up) UpZBox.Text = Format(z);
        else DownZBox.Text = Format(z);
        ErrorText.Text = "";
    }

    private void OnSave(object sender, RoutedEventArgs e)
    {
        var pen = _profile.Pen;

        if (ModeZ.IsChecked == true)
        {
            if (!TryNumber(UpZBox.Text, out var up) || !TryNumber(DownZBox.Text, out var down))
            {
                ErrorText.Text = "Укажите оба положения Z: поднято и опущено.";
                return;
            }
            if (Math.Abs(up - down) < 0.05)
            {
                ErrorText.Text = "Положения отличаются меньше чем на 0.05 мм — проверьте значения.";
                return;
            }
            pen.Mode = PenSettings.ModeZAxis;
            pen.UpZ = up;
            pen.DownZ = down;
            pen.UpCommand = null;
            pen.DownCommand = null;
        }
        else if (ModeCmd.IsChecked == true)
        {
            if (string.IsNullOrWhiteSpace(UpCommandBox.Text) ||
                string.IsNullOrWhiteSpace(DownCommandBox.Text))
            {
                ErrorText.Text = "Укажите обе команды пера.";
                return;
            }
            pen.Mode = PenSettings.ModeCommand;
            pen.UpCommand = UpCommandBox.Text.Trim();
            pen.DownCommand = DownCommandBox.Text.Trim();
            pen.UpZ = null;
            pen.DownZ = null;
        }
        else
        {
            ErrorText.Text = "Выберите, как опускается перо.";
            return;
        }

        if (TryNumber(FeedBox.Text, out var feed) && feed is > 0 and <= 10000)
            pen.ZFeed = feed;

        DialogResult = true;
    }

    private static bool TryNumber(string text, out double value) =>
        double.TryParse(text.Replace(',', '.'), NumberStyles.Float,
            CultureInfo.InvariantCulture, out value);

    private void OnCancel(object sender, RoutedEventArgs e) => DialogResult = false;
}
