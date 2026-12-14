// Реконструкция класса a.ao (IL: il/aao-command-pipeline.txt).
// Роль: «возврат пера в ноль» (回笔同步) — перед превью/после работы приложение
// проверяет, что станок в допустимом состоянии, и отправляет последовательность
// команд возврата, ожидая подтверждения по каждой строке.
using System;
using System.Collections.Generic;
using System.Threading;
using System.Threading.Tasks;

namespace PlotterReverse.Communication
{
    internal sealed class OriginSyncRunner
    {
        /// <summary>
        /// Полный сценарий: список команд «туда» и «обратно», отправка по одной,
        /// пауза между командами, ожидание Idle, отчёт о прогрессе.
        /// </summary>
        public static async Task RunAsync(
            float pauseMs,
            Func<CancellationToken, Task<List<string>>> outbound,
            Func<CancellationToken, Task<List<string>>> inbound,
            Func<string, CancellationToken, Task<string>> sendOne,
            Func<CancellationToken, Task> waitIdle,
            CancellationToken ct,
            Func<int, CancellationToken, Task> onStep)
        {
            int step = 0;

            foreach (Func<CancellationToken, Task<List<string>>> provider in new[] { outbound, inbound })
            {
                List<string> commands = await provider(ct).ConfigureAwait(false);
                if (commands == null) continue;

                foreach (string command in commands)
                {
                    ct.ThrowIfCancellationRequested();

                    if (onStep != null)
                        await onStep(step, ct).ConfigureAwait(false);

                    await sendOne(command, ct).ConfigureAwait(false);

                    if (pauseMs > 0f)
                        await Task.Delay(TimeSpan.FromMilliseconds(pauseMs), ct).ConfigureAwait(false);

                    step++;
                }
            }

            if (waitIdle != null)
                await waitIdle(ct).ConfigureAwait(false);
        }

        /// <summary>Только получить набор команд (без отправки).</summary>
        public static Task<List<string>> CollectAsync(
            Func<CancellationToken, Task<List<string>>> provider,
            CancellationToken ct)
            => provider(ct);

        /// <summary>Выполнить список с ожиданием Idle и прогрессом.</summary>
        public static async Task RunAsync(
            Func<CancellationToken, Task<List<string>>> provider,
            Func<CancellationToken, Task> waitIdle,
            Func<int, CancellationToken, Task> onStep,
            CancellationToken ct)
        {
            List<string> commands = await provider(ct).ConfigureAwait(false);
            int step = 0;
            foreach (string command in commands ?? new List<string>())
            {
                if (onStep != null) await onStep(step++, ct).ConfigureAwait(false);
                ct.ThrowIfCancellationRequested();
            }
            if (waitIdle != null) await waitIdle(ct).ConfigureAwait(false);
        }

        /// <summary>
        /// Проверка «можно ли возвращать перо»: нужен валидный кадр статуса,
        /// подтверждённая позиция и состояние Idle/Run/Jog.
        /// </summary>
        public static string ValidateReturnAllowed(List<string> statusLines)
        {
            string frame = null;
            foreach (string line in statusLines ?? new List<string>())
            {
                if (line == null) continue;
                string s = line.Trim();
                if (s.Length > 2 && s[0] == '<' && s[s.Length - 1] == '>') { frame = s; break; }
            }

            if (frame == null)
                throw new InvalidOperationException("未取得有效设备状态，已停止当前操作。");

            if (ContainsAny(statusLines, "位置未确认", SyntheticStates.StopLock, SyntheticStates.RxFault))
                throw new InvalidOperationException(
                    "设备位置未确认或处于锁定状态，请重新连接并设置起点。");

            string state = frame.Substring(1, frame.Length - 2).Split('|')[0].Trim();
            if (state == "Idle" || state == "Run" || state == "Jog")
                return state;

            throw new InvalidOperationException(
                "设备状态不允许回笔同步：" + state + "。请检查设备并设置起点。");
        }

        private static bool ContainsAny(List<string> lines, params string[] markers)
        {
            if (lines == null) return false;
            foreach (string line in lines)
            {
                if (line == null) continue;
                foreach (string marker in markers)
                    if (line.IndexOf(marker, StringComparison.OrdinalIgnoreCase) >= 0)
                        return true;
            }
            return false;
        }
    }
}
