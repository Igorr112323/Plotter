using System.Globalization;
using System.Windows;
using System.Windows.Controls;
using GrblPilot.Grbl;
using GrblPilot.Profiles;

namespace GrblPilot.Dialogs;

/// <summary>
/// Окно калибровки: стрелки, снятие границ листа и сохранение под своим названием.
/// Движение выполняется только по нажатию стрелок.
/// </summary>
public partial class CalibrationWindow : Window
{
    private readonly GrblClient _client;
    private readonly ProfileStore _store;
    private readonly bool _isNew;
    private CalibrationProfile _profile;
    private bool _penDown;

    /// <summary>Id сохранённой калибровки — чтобы главное окно выбрало её в списке.</summary>
    public string? SavedProfileId { get; private set; }

    /// <summary>
    /// Направление стрелок. Спрашивать у пользователя ничего не нужно: если стрелка
    /// ведёт не туда, он нажимает «Поменять верх/низ» или «Поменять лево/право»,
    /// и выбор запоминается в калибровке.
    /// </summary>
    private bool _yFlipped;
    private bool _xFlipped;

    public CalibrationWindow(CalibrationProfile? profile, GrblClient client, ProfileStore store)
    {
        InitializeComponent();
        _client = client;
        _store = store;
        _isNew = profile is null;
        _profile = profile ?? new CalibrationProfile { Name = "Лист" };
        _yFlipped = _profile.AxisMapping?.YPlusIs == "back";
        _xFlipped = _profile.AxisMapping?.XPlusIs == "left";

        NameBox.Text = _isNew ? "Лист" : _profile.Name;
        DeleteButton.Visibility = _isNew ? Visibility.Collapsed : Visibility.Visible;

        _client.StatusChanged += OnStatusChanged;
        Closed += (_, _) => _client.StatusChanged -= OnStatusChanged;

        Refresh();
        Loaded += (_, _) =>
        {
            NameBox.Focus();
            NameBox.CaretIndex = NameBox.Text.Length;
            NameBox.SelectAll();
            OnStatusChanged(_client.Status ?? new GrblStatus());
        };
    }

    // ---------- состояние станка ----------

    private void OnStatusChanged(GrblStatus status) => Dispatcher.BeginInvoke(() =>
    {
        PositionText.Text = status.X is { } x && status.Y is { } y
            ? $"Координаты станка: X {x:0.00} · Y {y:0.00} мм" +
              (status.Z is { } z ? $" · Z {z:0.00}" : "")
            : "Координаты станка: —";

        var canMove = _client.IsConnected && status.IsReadyForJog;
        BtnXLeft.IsEnabled = canMove;
        BtnXRight.IsEnabled = canMove;
        BtnYForward.IsEnabled = canMove;
        BtnYBack.IsEnabled = canMove;
        BtnPen.IsEnabled = _client.IsConnected;
        StepCombo.IsEnabled = canMove;
        MoveHint = status.State switch
        {
            GrblState.Alarm => "Станок в аварии: движение заблокировано прошивкой.",
            GrblState.Hold => "Станок на паузе.",
            _ => canMove ? "Готов к движению." : "Ожидание состояния станка…"
        };
        PenHint.Text = MoveHint + (_penDown ? " Перо опущено." : " Перо поднято.");
    });

    private string MoveHint { get; set; } = "";

    private (double X, double Y)? Position =>
        _client.Status is { X: { } x, Y: { } y } ? (x, y) : null;

    // ---------- движение ----------

    private double Step => StepCombo.SelectedItem is ComboBoxItem item &&
                           item.Tag is string tag &&
                           double.TryParse(tag, NumberStyles.Float, CultureInfo.InvariantCulture, out var step)
        ? step
        : 10;

    private async void OnJogLeft(object sender, RoutedEventArgs e) =>
        await MoveScreenAsync(ScreenDirection.Left);

    private async void OnJogRight(object sender, RoutedEventArgs e) =>
        await MoveScreenAsync(ScreenDirection.Right);

    /// <summary>Куда должна ехать каретка при нажатии стрелки на экране.</summary>
    private enum ScreenDirection { Left, Right, Up, Down }
    // Обработчики названы по кнопке, а не по стороне: верхняя стрелка ведёт туда,
    // куда велел пользователь, без предположений о том, «где плюс».
    private async void OnJogUp(object sender, RoutedEventArgs e) =>
        await MoveScreenAsync(ScreenDirection.Up);

    private async void OnJogDown(object sender, RoutedEventArgs e) =>
        await MoveScreenAsync(ScreenDirection.Down);

    /// <summary>
    /// Стрелка на экране означает ровно то, что нарисовано: «↑» ведёт каретку вверх
    /// по картинке, «→» — вправо. Никаких проверок и диалогов: первое нажатие просто
    /// двигает каретку на выбранный шаг.
    /// </summary>
    private async Task MoveScreenAsync(ScreenDirection direction)
    {
        if (!_client.IsConnected) return;

        // Ось выбирается по стрелке. Знак уточняется один раз по фактическому движению:
        // пока он не известен, считаем, что «вверх» = плюс по Y, «вправо» = плюс по X.
        var axis = direction is ScreenDirection.Left or ScreenDirection.Right ? 'X' : 'Y';
        var sign = direction is ScreenDirection.Right or ScreenDirection.Up ? 1 : -1;
        sign *= AxisSign(axis);

        try
        {
            var (ok, error) = await _client.JogAsync(axis, Step * sign, 1000);
            if (!ok)
            {
                ShowHint("Станок отклонил движение: " + error);
                return;
            }
            ShowHint($"Шаг {Step:0.#} мм.");
        }
        catch (Exception ex)
        {
            ShowHint("Ошибка связи: " + ex.Message);
        }
    }

    /// <summary>
    /// Знак оси, который пользователь поправил кнопкой «Поменять верх/низ» (для Y)
    /// или «Поменять лево/право» (для X). Хранится в калибровке.
    /// </summary>
    private int AxisSign(char axis) => axis == 'X'
        ? (_xFlipped ? -1 : 1)
        : (_yFlipped ? -1 : 1);

    private void OnFlipY(object sender, RoutedEventArgs e)
    {
        _yFlipped = !_yFlipped;
        SaveMapping();
        ShowHint(_yFlipped
            ? "Верх и низ поменяны: «↑» теперь ведёт в другую сторону."
            : "Стрелки по Y вернулись в исходное направление.");
    }

    private void OnFlipX(object sender, RoutedEventArgs e)
    {
        _xFlipped = !_xFlipped;
        SaveMapping();
        ShowHint(_xFlipped
            ? "Лево и право поменяны: «→» теперь ведёт в другую сторону."
            : "Стрелки по X вернулись в исходное направление.");
    }

    private void SaveMapping()
    {
        _profile.AxisMapping = new AxisMapping
        {
            XPlusIs = _xFlipped ? "left" : "right",
            YPlusIs = _yFlipped ? "back" : "forward",
            Verified = true,
            VerifiedAt = DateTime.Now.ToString("yyyy-MM-dd HH:mm")
        };
    }

    private async void OnPenToggle(object sender, RoutedEventArgs e)
    {
        var pen = _profile.Pen;
        if (!pen.IsConfigured)
        {
            ShowHint("Перо не настроено: нажмите «Настроить перо» и укажите высоту Z или команду.");
            var setup = new PenSetupWindow(_profile, _client) { Owner = this };
            setup.ShowDialog();
            ShowHint(_profile.Pen.IsConfigured
                ? "Перо настроено — нажмите ✎, чтобы опустить."
                : "Перо всё ещё не настроено.");
            Refresh();
            return;
        }

        _penDown = !_penDown;
        var command = pen.Mode == PenSettings.ModeZAxis
            ? "G90 G21 G1 Z" +
              (_penDown ? pen.DownZ!.Value : pen.UpZ!.Value)
              .ToString("0.###", CultureInfo.InvariantCulture) +
              " F" + pen.ZFeed.ToString("0", CultureInfo.InvariantCulture)
            : (_penDown ? pen.DownCommand : pen.UpCommand)!;

        var (ok, error) = await _client.SendAsync(command);
        if (!ok)
        {
            _penDown = !_penDown;
            ShowHint("Перо не переехало: " + error);
        }
        ShowHint(_penDown ? "Перо опущено." : "Перо поднято.");
    }

    private void OnConfigurePen(object sender, RoutedEventArgs e)
    {
        var setup = new PenSetupWindow(_profile, _client) { Owner = this };
        if (setup.ShowDialog() == true)
        {
            Refresh();
            ShowHint("Перо настроено. Нажмите «Сохранить», чтобы записать это в калибровку.");
        }
    }

    private void ShowHint(string text)
    {
        MoveHint = text;
        PenHint.Text = text;
    }

    // ---------- границы листа ----------

    private void OnCaptureOrigin(object sender, RoutedEventArgs e)
    {
        if (Position is not { } p)
        {
            ShowHint("Координаты станка ещё не получены.");
            return;
        }
        _profile.OriginX = Math.Round(p.X, 3);
        _profile.OriginY = Math.Round(p.Y, 3);
        RecomputeSize();
        Refresh();
    }

    private void OnCaptureEnd(object sender, RoutedEventArgs e)
    {
        if (Position is not { } p)
        {
            ShowHint("Координаты станка ещё не получены.");
            return;
        }
        if (_profile.OriginX is null || _profile.OriginY is null)
        {
            _profile.EndX = Math.Round(p.X, 3);
            _profile.EndY = Math.Round(p.Y, 3);
            RecomputeSize();
            Refresh();
            ShowHint("Сначала лучше снять начало листа: программа посчитает размер сама.");
            return;
        }
        _profile.EndX = Math.Round(p.X, 3);
        _profile.EndY = Math.Round(p.Y, 3);
        RecomputeSize();
        Refresh();
    }

    private void RecomputeSize()
    {
        if (_profile.OriginX is { } x0 && _profile.EndX is { } x1 &&
            _profile.OriginY is { } y0 && _profile.EndY is { } y1)
        {
            _profile.WidthMm = Math.Round(Math.Abs(x1 - x0), 3);
            _profile.HeightMm = Math.Round(Math.Abs(y1 - y0), 3);
        }
    }

    private void Refresh()
    {
        OriginText.Text = _profile.OriginX is { } ox && _profile.OriginY is { } oy
            ? $"{ox:0.00} ; {oy:0.00} мм"
            : "не снято";
        EndText.Text = _profile.EndX is { } ex && _profile.EndY is { } ey
            ? $"{ex:0.00} ; {ey:0.00} мм"
            : "не снято";

        var size = _profile.WidthMm is { } w && _profile.HeightMm is { } h
            ? $" · лист {w:0.#}×{h:0.#} мм"
            : "";
        Title = "Калибровка" + size;
    }

    // ---------- сохранение ----------

    private void OnSave(object sender, RoutedEventArgs e)
    {
        var name = NameBox.Text.Trim();
        if (name.Length == 0)
        {
            ShowHint("Введите название калибровки.");
            NameBox.Focus();
            return;
        }
        if (_profile.OriginX is null || _profile.OriginY is null ||
            _profile.EndX is null || _profile.EndY is null)
        {
            ShowHint("Снимите начало и конец листа — без границ калибровка бессмысленна.");
            return;
        }

        _profile.Name = name;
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
