using System.Globalization;
using System.Windows;
using GrblPilot.Grbl;
using GrblPilot.Profiles;

namespace GrblPilot.Dialogs;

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
        ModeZ.IsChecked = pen.Mode == PenMode.ZAxis;
        ModeCmd.IsChecked = pen.Mode == PenMode.Command;
        UpZBox.Text = pen.UpZ?.ToString("0.###", CultureInfo.InvariantCulture) ?? "";
        DownZBox.Text = pen.DownZ?.ToString("0.###", CultureInfo.InvariantCulture) ?? "";
        ZFeedBox.Text = pen.ZFeed.ToString("0", CultureInfo.InvariantCulture);
        UpCommandBox.Text = pen.UpCommand ?? "";
        DownCommandBox.Text = pen.DownCommand ?? "";
        ModeHint.Text = "Выберите один вариант — от него зависит, какие поля используются.";
        UpdateModeVisibility();
    }

    private void OnModeChanged(object sender, RoutedEventArgs e) => UpdateModeVisibility();

    private void UpdateModeVisibility()
    {
        if (ZCard is null || CmdCard is null) return;
        ZCard.Visibility = ModeZ.IsChecked == true ? Visibility.Visible : Visibility.Collapsed;
        CmdCard.Visibility = ModeCmd.IsChecked == true ? Visibility.Visible : Visibility.Collapsed;
    }

    private void OnCaptureUp(object sender, RoutedEventArgs e) => Capture(true);
    private void OnCaptureDown(object sender, RoutedEventArgs e) => Capture(false);

    private void Capture(bool up)
    {
        if (_client.Status?.Z is not { } z)
        {
            ValidationText.Text = "Координата Z ещё не получена от станка.";
            return;
        }
        if (up) UpZBox.Text = z.ToString("0.###", CultureInfo.InvariantCulture);
        else DownZBox.Text = z.ToString("0.###", CultureInfo.InvariantCulture);
        ValidationText.Text = "";
    }

    private void OnSave(object sender, RoutedEventArgs e)
    {
        var pen = _profile.Pen;
        if (ModeZ.IsChecked == true)
        {
            if (!TryNumber(UpZBox.Text, out var up) || !TryNumber(DownZBox.Text, out var down))
            {
                ValidationText.Text = "Укажите оба положения Z (поднято и опущено).";
                return;
            }
            if (Math.Abs(up - down) < 0.05)
            {
                ValidationText.Text = "Положения пера отличаются меньше чем на 0.05 мм — проверьте значения.";
                return;
            }
            pen.Mode = PenMode.ZAxis;
            pen.UpZ = up;
            pen.DownZ = down;
        }
        else if (ModeCmd.IsChecked == true)
        {
            if (string.IsNullOrWhiteSpace(UpCommandBox.Text) ||
                string.IsNullOrWhiteSpace(DownCommandBox.Text))
            {
                ValidationText.Text = "Укажите обе команды пера.";
                return;
            }
            pen.Mode = PenMode.Command;
            pen.UpCommand = UpCommandBox.Text.Trim();
            pen.DownCommand = DownCommandBox.Text.Trim();
        }
        else
        {
            ValidationText.Text = "Выберите тип механизма пера.";
            return;
        }

        if (TryNumber(ZFeedBox.Text, out var feed) && feed is > 0 and <= 10000)
            pen.ZFeed = feed;

        new ProfileStore().Save(_profile);
        DialogResult = true;
    }

    private static bool TryNumber(string text, out double value) =>
        double.TryParse(text.Replace(',', '.'), NumberStyles.Float,
            CultureInfo.InvariantCulture, out value);

    private void OnCancel(object sender, RoutedEventArgs e) => DialogResult = false;
}
