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
    /// Соответствие стрелок осям. Программа не догадывается, куда едут «+X» и «+Y»:
    /// при первом движении она делает 1 мм, показывает результат и спрашивает
    /// подтверждение; ответ запоминается в калибровке.
    /// </summary>
    private bool _orientationVerified;

    public CalibrationWindow(CalibrationProfile? profile, GrblClient client, ProfileStore store)
    {
        InitializeComponent();
        _client = client;
        _store = store;
        _isNew = profile is null;
        _profile = profile ?? new CalibrationProfile { Name = "Лист" };
        _orientationVerified = _profile.AxisMapping?.Verified == true;

        NameBox.Text = _isNew ? "Лист" : _profile.Name;
        DeleteButton.Visibility = _isNew ? Visibility.Collapsed : Visibility.Visible;

        _client.StatusChanged += OnStatusChanged;
        Closed += (_, _) => _client.StatusChanged -= OnStatusChanged;

        Refresh();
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

    private async void OnJogLeft(object sender, RoutedEventArgs e) => await MoveAsync('X', wantPositive: false);
    private async void OnJogRight(object sender, RoutedEventArgs e) => await MoveAsync('X', wantPositive: true);
    private async void OnJogForward(object sender, RoutedEventArgs e) => await MoveAsync('Y', wantPositive: true);
    private async void OnJogBack(object sender, RoutedEventArgs e) => await MoveAsync('Y', wantPositive: false);

    /// <summary>
    /// «→» — вправо по листу, «↑» — вперёд по листу. Куда это по осям станка,
    /// выясняется один раз на ось вопросом «куда поехала каретка» — без догадок.
    /// </summary>
    private async Task MoveAsync(char axis, bool wantPositive)
    {
        if (!_client.IsConnected) return;
        try
        {
            if (!_orientationVerified) await AskOrientationAsync(axis);

            var mapping = _profile.AxisMapping;
            if (mapping?.Verified != true)
            {
                ShowHint("Направление не подтверждено — движение отменено.");
                return;
            }
            var sign = axis == 'X' ? mapping.SignForX(wantPositive) : mapping.SignForY(wantPositive);
            var (ok, error) = await _client.JogAsync(axis, Step * sign, 1000);
            if (!ok) ShowHint("Станок отклонил движение: " + error);
        }
        catch (Exception ex)
        {
            ShowHint("Ошибка связи: " + ex.Message);
        }
    }

    /// <summary>1 мм по оси + один вопрос пользователю. Ответ сохраняется в калибровке.</summary>
    private async Task AskOrientationAsync(char axis)
    {
        var (tested, error) = await _client.JogAsync(axis, 1, 500);
        if (!tested)
        {
            ShowHint("Проверка направления: станок отклонил движение — " + error);
            return;
        }

        var question = axis == 'X'
            ? "Каретка сдвинулась на 1 мм. Куда она поехала?"
            : "Каретка сдвинулась на 1 мм. Куда она поехала?";
        var answer = MessageBox.Show(
            question + "\n\n«Да» — вправо/вперёд по листу.  «Нет» — влево/назад.",
            "Проверка направления " + axis, MessageBoxButton.YesNo, MessageBoxImage.Question);
        var positiveIsForward = answer == MessageBoxResult.Yes;

        var mapping = _profile.AxisMapping ?? new AxisMapping();
        if (axis == 'X')
            mapping.XPlusIs = positiveIsForward ? "right" : "left";
        else
            mapping.YPlusIs = positiveIsForward ? "back" : "forward";

        var bothKnown = !string.IsNullOrEmpty(mapping.XPlusIs) &&
                        !string.IsNullOrEmpty(mapping.YPlusIs);
        mapping.Verified = bothKnown;
        mapping.VerifiedAt = DateTime.Now.ToString("yyyy-MM-dd HH:mm");
        _profile.AxisMapping = mapping;
        _orientationVerified = bothKnown;

        if (bothKnown)
        {
            _store.Save(_profile);
            ShowHint("Направления запомнены. Стрелки теперь соответствуют листу.");
        }
        else
        {
            ShowHint("Осталось проверить вторую ось — нажмите любую стрелку по ней.");
        }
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
