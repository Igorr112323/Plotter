using System.Windows;
using System.Windows.Threading;

namespace GrblPilot;

public partial class App : Application
{
    protected override void OnStartup(StartupEventArgs e)
    {
        base.OnStartup(e);
        DispatcherUnhandledException += OnUnhandled;

        // Первый запуск: создаём A4 и тетрадный лист. Никаких движений станка здесь нет.
        try
        {
            new Profiles.ProfileStore().EnsureDefaults();
        }
        catch (Exception ex)
        {
            MessageBox.Show("Не удалось создать папку профилей: " + ex.Message,
                "GrblPilot", MessageBoxButton.OK, MessageBoxImage.Warning);
        }
    }

    private void OnUnhandled(object sender, DispatcherUnhandledExceptionEventArgs e)
    {
        MessageBox.Show(
            "Произошла непредвиденная ошибка:\n\n" + e.Exception.Message +
            "\n\nПодключение к станку будет закрыто.",
            "GrblPilot", MessageBoxButton.OK, MessageBoxImage.Error);
        e.Handled = true;
    }
}
