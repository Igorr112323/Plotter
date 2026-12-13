using System.Globalization;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Media;
using GrblPilot.Grbl;
using GrblPilot.Profiles;

namespace GrblPilot.Dialogs;

/// <summary>
/// Окно калибровки: обход листа по часовой стрелке четырьмя углами.
/// Движение — только по нажатию стрелок; перо программой не управляется.
/// </summary>
public partial class CalibrationWindow : Window
{
    private readonly GrblClient _client;
    private readonly ProfileStore _store;
    private readonly bool _isNew;
    private readonly CalibrationProfile _profile;
    private readonly List<CornerPoint> _corners = new();

    private bool _yFlipped;
    private bool _xFlipped;

    /// <summary>Id сохранённой калибровки — чтобы главное окно выбрало её в списке.</summary>
    public string? SavedProfileId { get; private set; }

    public CalibrationWindow(CalibrationProfile? profile, GrblClient client, ProfileStore store)
    {
        InitializeComponent();
        _client = client;
        _store = store;
        _isNew = profile is null;
        _profile = profile ?? new CalibrationProfile { Name = "Лист" };

        _yFlipped = _profile.AxisMapping?.YPlusIs == "back";
        _xFlipped = _profile.AxisMapping?.XPlusIs == "left";
        _corners.AddRange(_profile.Corners.Select(c => new CornerPoint { X = c.X, Y = c.Y }));

        NameBox.Text = _isNew ? "Лист" : _profile.Name;
        DeleteButton.Visibility = _isNew ? Visibility.Collapsed : Visibility.Visible;

        _client.StatusChanged += OnStatusChanged;
        Closed += (_, _) => _client.StatusChanged -= OnStatusChanged;

        RefreshCorners();
        Loaded += (_, _) =>
        {
            NameBox.Focus();
            NameBox.SelectAll();
            OnStatusChanged(_client.Status ?? new GrblStatus());
        };
    }

    // ---------- состояние станка ----------

    private void OnStatusChanged(GrblStatus status) => Dispatcher.BeginInvoke(() =>
    {
        PositionText.Text = status.X is { } x && status.Y is { } y
            ? $"Координаты станка: X {x:0.00} · Y {y:0.00} мм"
            : "Координаты станка: —";

        var canMove = _client.IsConnected && status.IsReadyForJog;
        BtnXLeft.IsEnabled = canMove;
        BtnXRight.IsEnabled = canMove;
        BtnYForward.IsEnabled = canMove;
        BtnYBack.IsEnabled = canMove;
        StepCombo.IsEnabled = canMove;
    });

    private (double X, double Y)? Position =>
        _client.Status is { X: { } x, Y: { } y } ? (x, y) : null;

    // ---------- движение ----------

    private double Step => StepCombo.SelectedItem is ComboBoxItem item &&
                           item.Tag is string tag &&
                           double.TryParse(tag, NumberStyles.Float, CultureInfo.InvariantCulture, out var step)
        ? step
        : 10;

    private async void OnJogLeft(object sender, RoutedEventArgs e) => await MoveAsync('X', -1);
    private async void OnJogRight(object sender, RoutedEventArgs e) => await MoveAsync('X', 1);
    private async void OnJogUp(object sender, RoutedEventArgs e) => await MoveAsync('Y', 1);
    private async void OnJogDown(object sender, RoutedEventArgs e) => await MoveAsync('Y', -1);

    /// <summary>
    /// Стрелка означает ровно то, что нарисовано: «↑» — вверх по картинке.
    /// Знак оси поправляется кнопками «Поменять верх/низ» и «Поменять лево/право».
    /// </summary>
    private async Task MoveAsync(char axis, int direction)
    {
        if (!_client.IsConnected) return;
        var sign = direction * (axis == 'X' ? (_xFlipped ? -1 : 1) : (_yFlipped ? -1 : 1));
        try
        {
            var (ok, error) = await _client.JogAsync(axis, Step * sign, 1000);
            if (!ok) ShowHint("Станок отклонил движение: " + error);
        }
        catch (Exception ex)
        {
            ShowHint("Ошибка связи: " + ex.Message);
        }
    }

    private void OnFlipY(object sender, RoutedEventArgs e)
    {
        _yFlipped = !_yFlipped;
        SaveMapping();
        ShowHint(_yFlipped ? "Верх и низ поменяны." : "Направление по Y вернулось.");
    }

    private void OnFlipX(object sender, RoutedEventArgs e)
    {
        _xFlipped = !_xFlipped;
        SaveMapping();
        ShowHint(_xFlipped ? "Лево и право поменяны." : "Направление по X вернулось.");
    }

    private void SaveMapping() => _profile.AxisMapping = new AxisMapping
    {
        XPlusIs = _xFlipped ? "left" : "right",
        YPlusIs = _yFlipped ? "back" : "forward",
        Verified = true,
        VerifiedAt = DateTime.Now.ToString("yyyy-MM-dd HH:mm")
    };

    private void ShowHint(string text)
    {
        ErrorText.Text = text;
        ErrorText.Foreground = new SolidColorBrush(Color.FromRgb(0x6E, 0x6E, 0x73));
    }

    private void ShowError(string text)
    {
        ErrorText.Text = text;
        ErrorText.Foreground = new SolidColorBrush(Color.FromRgb(0x9B, 0x1C, 0x1C));
    }

    // ---------- углы листа ----------

    private void OnCaptureCorner(object sender, RoutedEventArgs e)
    {
        if (_corners.Count >= 4)
        {
            ShowError("Все четыре угла уже сняты. Снимите последний или начните заново.");
            return;
        }
        if (Position is not { } p)
        {
            ShowError("Координаты станка ещё не получены — подождите секунду.");
            return;
        }

        _corners.Add(new CornerPoint { X = Math.Round(p.X, 3), Y = Math.Round(p.Y, 3) });
        RefreshCorners();
        ShowHint(_corners.Count == 4
            ? "Четыре угла сняты — проверьте размер и нажмите «Сохранить»."
            : $"Снято {_corners.Count} из 4. Дальше — {CornerHints[_corners.Count]} угол.");
    }

    private void OnUndoCorner(object sender, RoutedEventArgs e)
    {
        if (_corners.Count == 0) return;
        _corners.RemoveAt(_corners.Count - 1);
        RefreshCorners();
        ShowHint("Последний угол отменён.");
    }

    private void OnResetCorners(object sender, RoutedEventArgs e)
    {
        if (_corners.Count == 0) return;
        _corners.Clear();
        RefreshCorners();
        ShowHint("Углы очищены, обойдите лист заново.");
    }

    /// <summary>
    /// Рисуем состояние прямо на схеме листа: снятые углы — зелёные, следующий —
    /// синий и пульсирует надписью «тут», остальные серые.
    /// </summary>
    private void RefreshCorners()
    {
        var boxes = new[] { Corner1, Corner2, Corner3, Corner4 };
        var texts = new[] { Corner1Text, Corner2Text, Corner3Text, Corner4Text };

        for (var i = 0; i < 4; i++)
        {
            var captured = i < _corners.Count;
            var isNext = i == _corners.Count;

            boxes[i].BorderBrush = new SolidColorBrush(captured
                ? Color.FromRgb(0x34, 0xC7, 0x59)          // снят — зелёный
                : isNext
                    ? Color.FromRgb(0x0A, 0x84, 0xFF)      // следующий — синий
                    : Color.FromRgb(0xD8, 0xD8, 0xDE));    // ещё не снимали — серый
            boxes[i].Background = new SolidColorBrush(captured
                ? Color.FromRgb(0xF0, 0xFB, 0xF2)
                : isNext
                    ? Color.FromRgb(0xEE, 0xF6, 0xFF)
                    : Colors.White);

            texts[i].Text = captured
                ? $"{_corners[i].X:0.0} ; {_corners[i].Y:0.0}"
                : isNext ? "тут →" : "не снят";
        }

        StepProgressText.Text = _corners.Count == 4
            ? "все четыре угла сняты"
            : $"угол {_corners.Count + 1} из 4";

        if (_corners.Count >= 4)
        {
            CenterTitle.Text = "Готово";
            CenterHint.Text = "нажмите «Сохранить»";
        }
        else
        {
            CenterTitle.Text = $"Угол {_corners.Count + 1}";
            CenterHint.Text = CornerHints[_corners.Count];
        }
    }

    private static readonly string[] CornerHints =
    {
        "верхний левый",
        "верхний правый",
        "нижний правый",
        "нижний левый"
    };

    // ---------- сохранение ----------

    private void OnSave(object sender, RoutedEventArgs e)
    {
        var name = NameBox.Text.Trim();
        if (name.Length == 0)
        {
            ShowError("Введите название калибровки.");
            NameBox.Focus();
            return;
        }
        if (_corners.Count < 4)
        {
            ShowError($"Снято {_corners.Count} из 4 углов. Нужны все четыре, чтобы знать границы листа.");
            return;
        }

        _profile.Name = name;
        _profile.Corners = _corners
            .Select(c => new CornerPoint { X = c.X, Y = c.Y })
            .ToList();
        _profile.UpdateBounds();
        SaveMapping();
        _store.Save(_profile);

        SavedProfileId = _profile.Id;
        DialogResult = true;
        Close();
    }

    private void OnDelete(object sender, RoutedEventArgs e)
    {
        if (MessageBox.Show($"Удалить калибровку «{_profile.Name}»?", "Удаление",
                MessageBoxButton.YesNo, MessageBoxImage.Warning) != MessageBoxResult.Yes)
            return;
        _store.Delete(_profile);
        DialogResult = true;
        Close();
    }
}
