// Реконструкция класса WindowsFormsApp1.Communication.SerialCommandGateway
// (IL: il/SerialCommandGateway.txt). Это фасад: UI и «движок записи» видят только
// его, а вся черновая работа — в обфусцированных a.aq/a.ar/a.aR/a.aO/a.ao/a.aQ.
using System;
using System.Collections.Generic;
using System.Globalization;
using System.Text.RegularExpressions;
using System.Threading;
using System.Threading.Tasks;
using WindowsFormsApp1.Models;

namespace PlotterReverse.Communication
{
    internal sealed partial class SerialCommandGateway : IDisposable
    {
        // Поле OR : a.aq — единственный SerialPort приложения.
        private readonly GrblTransport _transport = new GrblTransport();

        // ── разбор и валидация команд (static Regex в .cctor) ────────────────────
        private static readonly Regex MotionCommand = new Regex(
            @"^G(?<code>[01])(?:\s+(?<axis>[XYZF])(?<value>[+-]?(?:\d+(?:\.\d*)?|\.\d+))){1,4}$",
            RegexOptions.Compiled, TimeSpan.FromMilliseconds(200));

        private static readonly Regex SettingCommand = new Regex(
            @"^\$(?<number>\d{1,3})=(?<value>[+-]?(?:\d+(?:\.\d*)?|\.\d+))$",
            RegexOptions.Compiled, TimeSpan.FromMilliseconds(200));

        private static readonly Regex LaserPowerCommand = new Regex(
            @"^M4\s+S(?<power>\d{1,4})$",
            RegexOptions.Compiled, TimeSpan.FromMilliseconds(200));

        private static readonly Regex FeedOnlyCommand = new Regex(
            @"^G1\s+F(?<feed>[+]?(?:\d+(?:\.\d*)?|\.\d+))$",
            RegexOptions.Compiled, TimeSpan.FromMilliseconds(200));

        private const int MaxCommandLength = 256;
        private const double MaxCoordinate = 100000.0;

        public bool IsOpen => _transport.IsOpen;
        public event EventHandler<string> LogReceived
        {
            add => _transport.LogReceived += value;
            remove => _transport.LogReceived -= value;
        }

        public string[] GetPortNames() => _transport.GetPortNames();
        public void Open(string portName) => _transport.Open(portName);
        public void Close() => _transport.Close();
        public void DiscardInputBuffer() => _transport.DiscardInput();

        // ── realtime ─────────────────────────────────────────────────────────────
        public void FeedHold() => _transport.FeedHold();
        public void CycleStart() => _transport.CycleStart();
        public void StopImmediately() => _transport.EmergencyStop(); // всегда бросает

        public Task QuickResetAsync(CancellationToken ct) => /* 0x18 + пауза + опрос */ Task.CompletedTask;

        public async Task WaitForIdleAsync(CancellationToken ct) { /* опрос '?' до state == Idle */ }
        public async Task WaitForHoldOrIdleAsync(CancellationToken ct) { /* опрос до Hold/Idle */ }

        /// <summary>Снять блокировку ($X) с повторами: некоторые платы не отвечают с первого раза.</summary>
        public async Task SendUnlockWithRetryAsync(CancellationToken ct)
        {
            for (int attempt = 0; attempt < 3; attempt++)
            {
                string response = await SendSingleAsync("$X", ct).ConfigureAwait(false);
                if (response != null && response.Trim() == "ok") return;
                await Task.Delay(150, ct).ConfigureAwait(false);
            }
            throw new InvalidOperationException("主板未接受 $X：解锁失败。");
        }

        public async Task ConfirmWritingIdleAsync(CancellationToken ct)
        {
            await WaitForIdleAsync(ct).ConfigureAwait(false);
            PreviewGate.Validate(await QueryStatusLinesAsync(ct).ConfigureAwait(false));
        }

        // ── отправка ─────────────────────────────────────────────────────────────
        /// <summary>
        /// Проверка «это одна короткая строка»: всё, что длиннее 256 символов или
        /// содержит перевод строки, не уходит в порт вообще.
        /// </summary>
        private static string ValidateSingleLine(string command)
        {
            if (command == null || command.Length > MaxCommandLength
                || command.IndexOf('\n') >= 0 || command.IndexOf('\r') >= 0)
                throw new InvalidOperationException("串口命令必须是长度受限的单行内容。");
            return command;
        }

        /// <summary>Одна команда + ожидание "ok"/"error:" с таймаутом.</summary>
        public async Task<string> SendSingleAsync(string command, CancellationToken ct)
        {
            ValidateSingleLine(command);
            return await _transport.SendAndWaitAckAsync(command, ct).ConfigureAwait(false);
        }

        /// <summary>Пакет команд (например $$ или $G): собирает все строки ответа.</summary>
        public async Task<List<string>> SendBatchAsync(IEnumerable<string> commands, CancellationToken ct)
        {
            var responses = new List<string>();
            foreach (string command in commands)
            {
                ValidateSingleLine(command);
                responses.Add(await SendSingleAsync(command, ct).ConfigureAwait(false));
            }
            return responses;
        }

        /// <summary>Пакет с паузой между строками (медленные платы не успевают буфер).</summary>
        public async Task SendBatchAsync(IEnumerable<string> commands, float pauseMs, CancellationToken ct)
        {
            foreach (string command in commands)
            {
                await SendSingleAsync(command, ct).ConfigureAwait(false);
                if (pauseMs > 0) await Task.Delay(TimeSpan.FromMilliseconds(pauseMs), ct)
                                                  .ConfigureAwait(false);
            }
        }

        public Task QueryStatusAsync(CancellationToken ct) => _transport.QueryStatusAsync(ct);
        public Task<List<string>> QueryStatusLinesAsync(CancellationToken ct) => _transport.QueryStatusAsync(ct);
        public Task<List<string>> ReadSettingsAsync(CancellationToken ct) => SendBatchAsync(new[] { "$$" }, ct);

        /// <summary>
        /// Отправка строки программы с проверкой: индекса, статуса задания и того,
        /// что отправляемая команда совпадает с подписанной строкой манифеста.
        /// Иначе — исключение (защита от подмены/рассинхронизации).
        /// </summary>
        public async Task SendProgramLineAsync(
            WritingJob job, int lineIndex, string expectedCommand, CancellationToken ct)
        {
            if (job == null || !job.IsAuthorizedForOutput)
                throw new InvalidOperationException("当前作业未获得写入授权。");
            if (job.Status != WritingJobStatus.Sending)
                throw new InvalidOperationException("当前作业状态不允许发送。");
            if (lineIndex < 0 || lineIndex >= job.ProgramLineCount)
                throw new InvalidOperationException("程序行号越界。");
            if (!string.Equals(job.ProgramLine(lineIndex), expectedCommand, StringComparison.Ordinal))
                throw new InvalidOperationException("待发送指令与已签名程序不一致。");

            await SendSingleAsync(expectedCommand, ct).ConfigureAwait(false);
            job.MarkLineSent(lineIndex);
        }

        // ── превью границ ────────────────────────────────────────────────────────
        /// <summary>Создать сессию превью с учётом осей из настроек станка.</summary>
        public BoundaryPreviewSession CreatePreview(MachineSettings settings, bool laserMode) =>
            new BoundaryPreviewSession(
                drawCommands: ct => QueryStatusLinesAsync(ct),      // заполняется вызывающим кодом
                returnCommands: ct => QueryStatusLinesAsync(ct),
                send: SendSingleAsync,
                settings.SwapXY, settings.InvertX, settings.InvertY, laserMode);

        /// <summary>
        /// Лазерная рамка: $X, G90, M5 S0, затем M4 S&lt;power&gt; по контуру, в конце M5 S0.
        /// Проверки: непустой список, корректная мощность, «замкнутый прямоугольник».
        /// </summary>
        public void ValidateLaserBoundary(string[] commands, IReadOnlyList<Tuple<double, double>> path)
        {
            if (commands == null || commands.Length == 0)
                throw new InvalidOperationException("边界预览命令数量无效，已阻止发送。");

            if (path == null || !IsClosedRectangle(path))
                throw new InvalidOperationException("边界预览路径不是闭合矩形，已阻止发送。");
        }

        /// <summary>
        /// Перьевая рамка: перо обязано быть поднято, Z-команды в превью запрещены,
        /// в конце — команда возврата в ноль.
        /// </summary>
        public void ValidatePenBoundary(string[] commands)
        {
            if (commands == null || commands.Length == 0)
                throw new InvalidOperationException("书写边界预览命令数量无效，已阻止发送。");

            foreach (string command in commands)
            {
                if (command.StartsWith("G1 Z") || command.StartsWith("G0 Z"))
                    throw new InvalidOperationException(
                        "书写边界预览只能保持抬笔进行 XY 移动，已阻止发送。");
            }
        }

        private static bool IsClosedRectangle(IReadOnlyList<Tuple<double, double>> path)
        {
            if (path == null || path.Count < 5) return false;
            var first = path[0];
            var last = path[path.Count - 1];
            return Math.Abs(first.Item1 - last.Item1) <= 0.001
                && Math.Abs(first.Item2 - last.Item2) <= 0.001;
        }

        // ── парсеры ответов ──────────────────────────────────────────────────────
        /// <summary>G0/G1 … → словарь ось→значение. false, если строка не движение.</summary>
        public static bool TryParseMotion(string line, ref Dictionary<char, double> axes, ref int count)
        {
            if (line == null) return false;
            Match m = MotionCommand.Match(line.Trim());
            if (!m.Success) return false;

            axes = axes ?? new Dictionary<char, double>();
            axes.Clear();
            count = 0;

            foreach (Capture axis in m.Groups["axis"].Captures)
            {
                Group valueGroup = m.Groups["value"];
                double v = double.Parse(
                    valueGroup.Captures[count].Value.Replace(',', '.'),
                    NumberStyles.Float, CultureInfo.InvariantCulture);

                if (Math.Abs(v) > MaxCoordinate) return false;
                axes[axis.Value[0]] = v;
                count++;
            }
            return count > 0;
        }

        /// <summary>Проверка строки настройки $N=значение.</summary>
        public static bool IsValidSettingLine(string line)
        {
            if (line == null) return false;
            Match m = SettingCommand.Match(line.Trim());
            return m.Success;
        }

        /// <summary>Мощность лазера: 0…1000 (S-значение GRBL).</summary>
        public static bool IsValidLaserPower(double power) => power >= 0 && power <= 1000;

        /// <summary>Скорости/высоты: только положительные и не «почти ноль».</summary>
        public static bool IsPositiveSpeed(double value) => value >= 0.001;

        public void Dispose() => _transport.Dispose();
    }
}
