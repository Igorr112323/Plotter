using System.Globalization;
using System.Windows;
using System.Windows.Controls;
using GrblPilot.Dialogs;
using GrblPilot.Grbl;
using GrblPilot.Profiles;

namespace GrblPilot.Dialogs;

public partial class CalibrationWindow : Window
{
    private readonly CalibrationProfile _profile;
    private readonly GrblClient _client;
    private readonly List<double> _rows = new();

    public CalibrationWindow(CalibrationProfile profile, GrblClient client)
    {
        InitializeComponent();
        _profile = profile;
        _client = client;

        TitleText.Text = "Калибровка · " + profile.Name;
        SubtitleText.Text = ProfileKind.Title(profile.Kind) +
                            (ProfileKind.PaperSize(profile.Kind) is { } paper
                                ? $" · стандарт {paper.Width:0}×{paper.Height:0} мм"
                                : " · размер задаётся вручную");
        _rows.AddRange(profile.RowLinesMm);
        JogFeedBox.Text = profile.Speeds.JogFeed.ToString("0", CultureInfo.InvariantCulture);
        FineFeedBox.Text = profile.Speeds.FineJogFeed.ToString("0", CultureInfo.InvariantCulture);
        NotesBox.Text = profile.Notes;

        _client.StatusChanged += OnStatusChanged;
        Closed += (_, _) => _client.StatusChanged -= OnStatusChanged;

        RowsCard.Visibility = profile.Kind == ProfileKind.Notebook
            ? Visibility.Visible
            : Visibility.Visible; // строки полезны и для A4 (разлиновка), но обязательны только для тетради
        RefreshView();
    }

    private void RefreshView()
    {
        OriginText.Text = _profile.OriginX is { } ox && _profile.OriginY is { } oy
            ? $"{ox:0.00}; {oy:0.00}"
            : "—";
        EndText.Text = _profile.OriginX is { } x0 && _profile.WidthMm is { } w &&
                       _profile.OriginY is { } y0 && _profile.HeightMm is { } h
            ? $"{x0 + w:0.00}; {y0 + h:0.00}"
            : "—";
        SizeText.Text = _profile.WidthMm is { } ww && _profile.HeightMm is { } hh
            ? $"{ww:0.##} × {hh:0.##} мм"
            : "—";

        AreaHint.Text = _client.IsConnected
            ? "Станок подключён. Сейчас записано: " + DescribeMachinePosition()
            : "Станок не подключён — снять координаты нельзя. Можно ввести размеры вручную ниже.";

        RowsCountText.Text = $"Строк: {_rows.Count}";
        RowsListBox.Text = _rows.Count == 0
            ? ""
            : string.Join(Environment.NewLine,
                _rows.Select((y, i) => $"строка {i + 1}: Y = {y:0.###} мм"));
        JogHint.Text = _client.IsConnected
            ? "Двигайте станок кнопками, шаг выбирается слева. Движение возможно только при проверенных " +
              "направлениях — иначе сначала пройдите мастер направлений на главном экране."
            : "Станок не подключён: подвести перо нельзя. Подключитесь на главном экране.";
        UpdateJogButtons();

        RowsHint.Text = _rows.Count >= 2
            ? $"Шаг строк по отметкам: {_profile.RowPitchMm:0.###} мм"
            : _rows.Count == 1
                ? "Для расчёта шага нужно минимум две отметки."
                : "Отметок пока нет.";
    }

    private void OnStatusChanged(GrblStatus status)
    {
        Dispatcher.BeginInvoke(() =>
        {
            LivePosText.Text = status.X is { } x && status.Y is { } y
                ? $"X {x:0.00}  ·  Y {y:0.00}  ·  Z {status.Z ?? 0:0.00}"
                : "—";
            UpdateJogButtons();
        });
    }

    private void UpdateJogButtons()
    {
        var ready = _client.IsConnected && _client.Status?.IsReadyForJog == true;
        var directions = _profile.AxisMapping?.Verified == true;
        var canJog = ready && directions;
        BtnXLeft.IsEnabled = canJog;
        BtnXRight.IsEnabled = canJog;
        BtnYBack.IsEnabled = canJog;
        BtnYForward.IsEnabled = canJog;
        BtnYFwd.IsEnabled = canJog;
        BtnXLeft.IsEnabled = canJog;
        BtnXRight.IsEnabled = canJog;
        StepBox.IsEnabled = canJog;
    }

    private double JogStep()
    {
        if (StepBox.SelectedItem is ComboBoxItem item && item.Tag is string tag &&
            double.TryParse(tag, NumberStyles.Float, CultureInfo.InvariantCulture, out var step))
            return step;
        return 10;
    }

    private Task JogAxisAsync(char axis, bool positive)
    {
        var mapping = _profile.AxisMapping;
        if (mapping?.Verified != true)
        {
            ValidationText.Text = "Направления не проверены: пройдите мастер направлений на главном экране.";
            return Task.CompletedTask;
        }
        var sign = axis == 'X' ? mapping.SignForX(positive) : mapping.SignForY(positive);
        return _client.JogAsync(axis, JogStep() * sign, _profile.Speeds.JogFeed)
            .ContinueWith(t =>
            {
                if (t.IsFaulted) Dispatcher.BeginInvoke(() => ValidationText.Text =
                    "Ошибка движения: " + t.Exception?.GetBaseException().Message);
            });
    }

    private void OnJogXLeft(object sender, RoutedEventArgs e) => _ = JogAxisAsync('X', false);
    private void OnJogXRight(object sender, RoutedEventArgs e) => _ = JogAxisAsync('X', true);
    private void OnJogYForward(object sender, RoutedEventArgs e) => _ = JogAxisAsync('Y', false);
    private void OnJogYBack(object sender, RoutedEventArgs e) => _ = JogAxisAsync('Y', true);

    private async void OnPenUp(object sender, RoutedEventArgs e) => await MovePenAsync(down: false);
    private async void OnPenDown(object sender, RoutedEventArgs e) => await MovePenAsync(down: true);

    private async Task MovePenAsync(bool down)
    {
        var pen = _profile.Pen;
        if (!pen.IsConfigured)
        {
            ValidationText.Text = "Перо не настроено: на главном экране нажмите «Настроить перо…».";
            return;
        }
        if (!_client.IsConnected)
        {
            ValidationText.Text = "Нет связи со станком.";
            return;
        }
        string command;
        if (pen.Mode == PenMode.ZAxis)
            command = "G90 G21 G1 Z" +
                      (down ? pen.DownZ!.Value : pen.UpZ!.Value)
                      .ToString("0.###", CultureInfo.InvariantCulture) +
                      " F" + pen.ZFeed.ToString("0", CultureInfo.InvariantCulture);
        else
            command = (down ? pen.DownCommand : pen.UpCommand)!;
        var (ok, error) = await _client.SendAsync(command);
        ValidationText.Text = ok ? "" : "Перо не переехало: " + error;
        RefreshView();
    }

    private string DescribeMachinePosition()
    {
        // позиция приходит из последнего статуса; если её нет — честно об этом говорим
        var status = _client.Status;
        return status?.X is { } x && status.Y is { } y
            ? $"X = {x:0.00} мм, Y = {y:0.00} мм"
            : "координаты ещё не получены от станка";
    }

    private (double X, double Y)? CurrentPosition()
    {
        var status = _client.Status;
        if (status?.X is { } x && status.Y is { } y) return (x, y);
        return null;
    }

    private void OnCaptureOrigin(object sender, RoutedEventArgs e)
    {
        var position = CurrentPosition();
        if (position is null)
        {
            ValidationText.Text = "Нет координат станка. Подключитесь и дождитесь статуса.";
            return;
        }
        _profile.OriginX = Math.Round(position.Value.X, 3);
        if (_profile.WidthMm is null)
            _profile.OriginY = Math.Round(position.Value.Y, 3);
        else
            _profile.OriginY = Math.Round(position.Value.Y, 3);

        // если конец уже снят — пересчитываем размер
        ValidationText.Text = "";
        RefreshView();
    }

    private void OnCaptureEnd(object sender, RoutedEventArgs e)
    {
        var position = CurrentPosition();
        if (position is null)
        {
            ValidationText.Text = "Нет координат станка. Подключитесь и дождитесь статуса.";
            return;
        }
        if (_profile.OriginX is null || _profile.OriginY is null)
        {
            ValidationText.Text = "Сначала снимите начало области.";
            return;
        }
        _profile.WidthMm = Math.Round(Math.Abs(position.Value.X - _profile.OriginX.Value), 3);
        _profile.HeightMm = Math.Round(Math.Abs(position.Value.Y - _profile.OriginY.Value), 3);
        _profile.OriginX = Math.Round(Math.Min(_profile.OriginX.Value, position.Value.X), 3);
        _profile.OriginY = Math.Round(Math.Min(_profile.OriginY.Value, position.Value.Y), 3);
        ValidationText.Text = "";
        RefreshView();
    }

    private void OnClearArea(object sender, RoutedEventArgs e)
    {
        _profile.OriginX = null;
        _profile.OriginY = null;
        _profile.WidthMm = ProfileKind.PaperSize(_profile.Kind)?.Width;
        _profile.HeightMm = ProfileKind.PaperSize(_profile.Kind)?.Height;
        RefreshView();
    }

    private void OnAddRow(object sender, RoutedEventArgs e)
    {
        var position = CurrentPosition();
        if (position is null)
        {
            ValidationText.Text = "Строку нельзя отметить без координат станка: подключитесь.";
            return;
        }
        var y = Math.Round(position.Value.Y, 3);
        if (_rows.Contains(y))
        {
            ValidationText.Text = "Такая отметка уже есть.";
            return;
        }
        _rows.Add(y);
        _rows.Sort();
        ValidationText.Text = "";
        _profile.RowLinesMm = new List<double>(_rows);
        RefreshView();
    }

    private void OnRemoveRow(object sender, RoutedEventArgs e)
    {
        if (_rows.Count == 0) return;
        _rows.RemoveAt(_rows.Count - 1);
        _profile.RowLinesMm = new List<double>(_rows);
        RefreshView();
    }

    private void OnClearRows(object sender, RoutedEventArgs e)
    {
        if (_rows.Count == 0) return;
        if (MessageBox.Show("Удалить все отметки строк?", "Строки", MessageBoxButton.YesNo,
                MessageBoxImage.Question) != MessageBoxResult.Yes) return;
        _rows.Clear();
        _profile.RowLinesMm.Clear();
        RefreshView();
    }

    private void OnRename(object sender, RoutedEventArgs e)
    {
        var dialog = new ProfileNameWindow("Переименовать профиль", _profile.Name,
            new[] { _profile.Kind }) { Owner = this };
        if (dialog.ShowDialog() != true) return;
        _profile.Name = dialog.ProfileName;
        TitleText.Text = "Калибровка · " + _profile.Name;
    }

    private void OnDelete(object sender, RoutedEventArgs e)
    {
        if (MessageBox.Show($"Удалить профиль «{_profile.Name}»? Действие необратимо.",
                "Удаление", MessageBoxButton.YesNo, MessageBoxImage.Warning) != MessageBoxResult.Yes)
            return;
        new ProfileStore().Delete(_profile);
        DialogResult = true;
        Close();
    }

    private void OnSave(object sender, RoutedEventArgs e)
    {
        if (double.TryParse(JogFeedBox.Text.Replace(',', '.'), NumberStyles.Float,
                CultureInfo.InvariantCulture, out var jogFeed) && jogFeed is > 0 and <= 20000)
            _profile.Speeds.JogFeed = jogFeed;
        if (double.TryParse(FineFeedBox.Text.Replace(',', '.'), NumberStyles.Float,
                CultureInfo.InvariantCulture, out var fineFeed) && fineFeed is > 0 and <= 20000)
            _profile.Speeds.FineJogFeed = fineFeed;
        _profile.Notes = NotesBox.Text;
        _profile.RowLinesMm = new List<double>(_rows);

        if (_profile.Kind == ProfileKind.Notebook && _profile.RowLinesMm.Count == 0)
        {
            var answer = MessageBox.Show(
                "У тетрадного листа не отмечено ни одной строки. Сохранить всё равно?",
                "Калибровка", MessageBoxButton.YesNo, MessageBoxImage.Question);
            if (answer != MessageBoxResult.Yes) return;
        }

        new ProfileStore().Save(_profile);
        DialogResult = true;
    }

    private void OnCancel(object sender, RoutedEventArgs e) => DialogResult = false;
}
