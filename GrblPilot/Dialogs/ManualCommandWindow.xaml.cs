using System.Windows;
using GrblPilot.Grbl;

namespace GrblPilot.Dialogs;

public partial class ManualCommandWindow : Window
{
    private readonly GrblClient _client;

    public ManualCommandWindow(GrblClient client)
    {
        InitializeComponent();
        _client = client;
    }

    private async void OnSend(object sender, RoutedEventArgs e)
    {
        var command = CommandBox.Text.Trim();
        if (command.Length == 0) return;
        if (!_client.IsConnected)
        {
            OutputBox.AppendText("Нет связи со станком." + Environment.NewLine);
            return;
        }
        try
        {
            var lines = await _client.QueryAsync(command, 5000);
            OutputBox.AppendText($"> {command}{Environment.NewLine}");
            foreach (var line in lines) OutputBox.AppendText("  " + line + Environment.NewLine);
            if (lines.Count == 0) OutputBox.AppendText("  (ответ не получен)" + Environment.NewLine);
            OutputBox.ScrollToEnd();
        }
        catch (Exception ex)
        {
            OutputBox.AppendText("Ошибка: " + ex.Message + Environment.NewLine);
        }
    }

    private void OnClose(object sender, RoutedEventArgs e) => Close();
}
