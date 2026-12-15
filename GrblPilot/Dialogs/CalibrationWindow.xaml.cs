using System.Globalization;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Media;
using GrblPilot.Grbl;
using GrblPilot.Profiles;
using GrblPilot.Writing;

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
    private bool _isTracingOutline;
    private bool _calibrationChanged;

    /// <summary>Id сохранённой калибровки — чтобы главное окно выбрало её в списке.</summary>
    public string? SavedProfileId { get; private set; }

    public CalibrationWindow(CalibrationProfile? profile, GrblClient client, ProfileStore store)
    {
        InitializeComponent();
        _client = client;
        _store = store;
        _isNew = profile is null;
        _profile = profile ?? new CalibrationProfile { Name = "Лист" };

        _corners.AddRange(_profile.Corners.Select(c => new CornerPoint { X = c.X, Y = c.Y }));

        NameBox.Text = _isNew ? "Лист" : _profile.Name;
        DeleteButton.Visibility = _isNew ? Visibility.Collapsed : Visibility.Visible;

        _client.StatusChanged += OnStatusChanged;
        Closing += OnClosing;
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

        UpdateControls(status);
    });

    private void UpdateControls(GrblStatus status)
    {
        var canMove = _client.IsConnected && status.IsReadyForJog && !_isTracingOutline;
        BtnXLeft.IsEnabled = canMove;
        BtnXRight.IsEnabled = canMove;
        BtnYForward.IsEnabled = canMove;
        BtnYBack.IsEnabled = canMove;
        StepCombo.IsEnabled = canMove;
        CaptureCornerButton.IsEnabled = canMove && _corners.Count < 4;
        UndoCornerButton.IsEnabled = !_isTracingOutline && _corners.Count > 0;
        ResetCornersButton.IsEnabled = !_isTracingOutline && _corners.Count > 0;
        SaveProfileButton.IsEnabled = !_isTracingOutline;
        TraceOutlineButton.IsEnabled = canMove && _corners.Count == 4;
    }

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
    // Верхняя и нижняя стрелки поменяны местами по просьбе пользователя.
    private async void OnJogUp(object sender, RoutedEventArgs e) => await MoveAsync('Y', -1);
    private async void OnJogDown(object sender, RoutedEventArgs e) => await MoveAsync('Y', 1);

    /// <summary>Стрелка означает ровно то, что нарисовано: «↑» — плюс по Y, «→» — плюс по X.</summary>
    private async Task MoveAsync(char axis, int direction)
    {
        if (!_client.IsConnected) return;
        var sign = direction;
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

    private void OnClosing(object? sender, System.ComponentModel.CancelEventArgs e)
    {
        if (!_isTracingOutline) return;
        e.Cancel = true;
        ShowError("Станок ещё обводит контур. Дождитесь завершения команды и затем закройте окно.");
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
        _calibrationChanged = true;
        RefreshCorners();
        UpdateControls(_client.Status ?? new GrblStatus());
        ShowHint(_corners.Count == 4
            ? "Четыре угла сняты — проверьте размер и нажмите «Сохранить»."
            : $"Снято {_corners.Count} из 4. Дальше — {CornerHints[_corners.Count]} угол.");
    }

    private async void OnTraceOutline(object sender, RoutedEventArgs e)
    {
        if (_isTracingOutline) return;
        if (!_client.IsConnected || _client.Status is not { IsReadyForJog: true })
        {
            ShowError("Для обводки станок должен быть подключён и неподвижен.");
            return;
        }

        var outlineProfile = new CalibrationProfile
        {
            Corners = _corners.Select(c => new CornerPoint { X = c.X, Y = c.Y }).ToList(),
            WriteFeedMmPerMin = _profile.WriteFeedMmPerMin,
            PenHomeMm = _profile.PenHomeMm,
            PenPressMm = _profile.PenPressMm,
            PenInvertZ = _profile.PenInvertZ
        };
        var (lines, error) = GCodeWriter.BuildOutline(outlineProfile);
        if (error is not null)
        {
            ShowError(error);
            return;
        }

        if (MessageBox.Show(
                $"Перо нарисует чернильную рамку внутри снятого контура (отступ {GCodeWriter.OutlineInsetMm:0.#} мм). После замыкания рамки перо останется опущенным в конечной точке, а моторы будут отпущены. Уберите посторонние предметы со стола и убедитесь, что перо установлено.\n\nНачать обводку?",
                "Обвести края листа", MessageBoxButton.YesNo, MessageBoxImage.Warning)
            != MessageBoxResult.Yes)
            return;

        _isTracingOutline = true;
        UpdateControls(_client.Status ?? new GrblStatus());
        ShowHint("Обводка выполняется. Не перемещайте лист и не закрывайте окно…");
        int acceptedContourSides = 0;
        int motionTimeoutMs = EstimateOutlineMotionTimeoutMs(outlineProfile);
        try
        {
            foreach (string line in lines)
            {
                if (!_client.IsConnected)
                    throw new InvalidOperationException("Связь со станком потеряна во время обводки.");
                if (line.StartsWith(';')) continue;

                int timeoutMs = line.StartsWith("G4 P0.1", StringComparison.Ordinal)
                    ? motionTimeoutMs
                    : 6000;
                var (accepted, commandError) = await _client.SendAsync(line, timeoutMs);
                if (!accepted)
                    throw new InvalidOperationException($"Команда «{line}» отклонена: {commandError}");
                if (line.StartsWith("G53 G1 X", StringComparison.Ordinal))
                    acceptedContourSides++;
            }

            string? releaseError = await ReleaseOutlineMotorsAsync();
            ShowHint(releaseError is null
                ? "Контур обведён. Перо не поднималось; моторы отпущены после сброса GRBL."
                : "Контур обведён, но моторы не удалось гарантированно отпустить: " + releaseError);
        }
        catch (Exception ex)
        {
            string recoveryNote = string.Empty;
            if (acceptedContourSides == 4 && _client.IsConnected
                && await WaitForIdleAsync(motionTimeoutMs))
            {
                string? releaseError = await ReleaseOutlineMotorsAsync();
                recoveryNote = releaseError is null
                    ? " Станок завершил контур; моторы отпущены после сброса GRBL."
                    : " Моторы не удалось отпустить: " + releaseError + ".";
            }
            else
                recoveryNote = " Движение не подтверждено как завершённое; моторы не отпускались, проверьте станок вручную.";

            ShowError("Обводка: " + ex.Message + recoveryNote
                + " Перо автоматически не поднималось.");
        }
        finally
        {
            _isTracingOutline = false;
            UpdateControls(_client.Status ?? new GrblStatus());
        }
    }

    private async Task<string?> ReleaseOutlineMotorsAsync()
    {
        var (released, releaseError) = await _client.SendAsync(PenDrive.ReleaseMotors(), 6000);
        if (!released)
            return releaseError ?? "команда $1=0 не подтверждена";

        var settingReply = await _client.QueryAsync("$1", 4000);
        if (!settingReply.Any(line => line.Trim() == "$1=0"))
            return "GRBL не подтвердил $1=0: " + string.Join("; ", settingReply);

        // На используемой плате одного $1=0 недостаточно для отключения драйверов;
        // мягкий reset снимает их enable. Перо вверх командой не двигаем.
        _client.SoftReset();
        await Task.Delay(300);
        return null;
    }

    private int EstimateOutlineMotionTimeoutMs(CalibrationProfile profile)
    {
        double perimeter = 0;
        for (int i = 0; i < 4; i++)
        {
            var a = _corners[i];
            var b = _corners[(i + 1) % 4];
            double dx = b.X - a.X;
            double dy = b.Y - a.Y;
            perimeter += Math.Sqrt(dx * dx + dy * dy);
        }

        double feed = profile.WriteFeedMmPerMin > 0 ? profile.WriteFeedMmPerMin : 1200;
        double estimatedMs = perimeter / feed * 60_000 + 30_000;
        return (int)Math.Clamp(estimatedMs, 30_000, 600_000);
    }

    private async Task<bool> WaitForIdleAsync(int timeoutMs)
    {
        // Let the periodic GRBL status poll observe the final queued motion first.
        await Task.Delay(500);
        var deadline = DateTime.UtcNow.AddMilliseconds(timeoutMs);
        while (DateTime.UtcNow < deadline)
        {
            if (!_client.IsConnected || _client.Status?.State == GrblState.Alarm)
                return false;
            if (_client.Status?.State == GrblState.Idle)
                return true;
            await Task.Delay(250);
        }
        return false;
    }

    private void OnUndoCorner(object sender, RoutedEventArgs e)
    {
        if (_corners.Count == 0) return;
        _corners.RemoveAt(_corners.Count - 1);
        _calibrationChanged = true;
        RefreshCorners();
        ShowHint("Последний угол отменён.");
    }

    private void OnResetCorners(object sender, RoutedEventArgs e)
    {
        if (_corners.Count == 0) return;
        _corners.Clear();
        _calibrationChanged = true;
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

        SheetSizeText.Text = _corners.Count == 4
            ? $"Область {Distance(_corners[0], _corners[1]):0.#} × {Distance(_corners[0], _corners[3]):0.#} мм"
            : $"Размер области: {_corners.Count}/4 угла";

        StepProgressText.Text = _corners.Count == 4
            ? "все четыре угла сняты"
            : $"угол {_corners.Count + 1} из 4";

        if (_corners.Count >= 4)
        {
            CenterTitle.Text = _calibrationChanged ? "Не сохранено" : "Сохранено";
            CenterHint.Text = _calibrationChanged
                ? "нажмите «Сохранить», чтобы обновить предпросмотр"
                : "это активные сохранённые границы листа";
        }
        else
        {
            CenterTitle.Text = $"Угол {_corners.Count + 1}";
            CenterHint.Text = CornerHints[_corners.Count];
        }
    }

    private static double Distance(CornerPoint first, CornerPoint second)
    {
        double dx = second.X - first.X;
        double dy = second.Y - first.Y;
        return Math.Sqrt(dx * dx + dy * dy);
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
        _store.Save(_profile);
        _calibrationChanged = false;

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
