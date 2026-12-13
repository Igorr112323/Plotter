using System.Windows;
using GrblPilot.Profiles;

namespace GrblPilot.Dialogs;

public partial class ProfileNameWindow : Window
{
    public string ProfileName => NameBox.Text.Trim();
    public string Kind { get; private set; }

    public ProfileNameWindow(string header, string initialName, IEnumerable<string> kinds)
    {
        InitializeComponent();
        HeaderText.Text = header;
        NameBox.Text = initialName;
        Kind = kinds.FirstOrDefault() ?? ProfileKind.Custom;

        KindCombo.ItemsSource = kinds.Select(k => new { Value = k, Label = ProfileKind.Title(k) }).ToList();
        KindCombo.SelectedValue = Kind;
        if (kinds.Count() == 1) KindCombo.IsEnabled = false;
        Loaded += (_, _) => { NameBox.Focus(); NameBox.SelectAll(); };
    }

    private void OnOk(object sender, RoutedEventArgs e)
    {
        if (string.IsNullOrWhiteSpace(NameBox.Text))
        {
            MessageBox.Show("Введите название профиля.", "Профиль");
            return;
        }
        if (KindCombo.SelectedValue is string kind) Kind = kind;
        DialogResult = true;
    }

    private void OnCancel(object sender, RoutedEventArgs e) => DialogResult = false;
}
