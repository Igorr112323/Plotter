// Реконструкция класса a.aO (IL: il/aaO-machine-guard.txt).
// Роль: «предохранитель перед превью/движением». Спрашивает у контроллера статус,
// ищет в нём признаки аварии/сна/незавершённого движения и либо пропускает
// операцию, либо бросает исключение с конкретным текстом для пользователя.
using System;
using System.Collections.Generic;
using System.Threading;
using System.Threading.Tasks;

namespace PlotterReverse.Communication
{
    /// <summary>
    /// Синтетические состояния, которые приложение добавляет в список строк статуса
    /// само (в прошивке GRBL их нет): аварийный стоп, сбой чтения, «проснулись».
    /// </summary>
    internal static class SyntheticStates
    {
        public const string StopLock = "StopLock";     // нажат «стоп» / Ctrl-X
        public const string RxFault = "RXFault";       // обмен сломался
        public const string SleepWake = "SleepWake";   // устройство проснулось
    }

    internal static class PreviewGate
    {
        /// <summary>Проверка состояния + попытка восстановления связи.</summary>
        public static async Task EnsureReadyAsync(
            Func<CancellationToken, Task<List<string>>> readStatus,
            Func<CancellationToken, Task> recover,
            CancellationToken ct)
        {
            List<string> raw = await ReadOnceAsync(readStatus, recover, ct).ConfigureAwait(false);
            Validate(raw);
        }

        /// <summary>Проверка состояния без восстановления; возвращает нормализованное состояние.</summary>
        public static async Task<string> EnsureReadyAsync(
            Func<CancellationToken, Task<List<string>>> readStatus,
            CancellationToken ct)
        {
            List<string> raw = await readStatus(ct).ConfigureAwait(false);
            return Validate(raw);
        }

        private static async Task<List<string>> ReadOnceAsync(
            Func<CancellationToken, Task<List<string>>> readStatus,
            Func<CancellationToken, Task> recover,
            CancellationToken ct)
        {
            List<string> raw = await readStatus(ct).ConfigureAwait(false);
            if (Contains(raw, SyntheticStates.Sleep) || Contains(raw, SyntheticStates.RxFault)
                || Contains(raw, SyntheticStates.StopLock))
            {
                await recover(ct).ConfigureAwait(false);  // переподключение / повторный опрос
                return await readStatus(ct).ConfigureAwait(false);
            }
            return raw;
        }

        /// <summary>Возвращает состояние ("Idle"), если работать можно; иначе — исключение.</summary>
        public static string Validate(List<string> statusLines)
        {
            if (Contains(statusLines, SyntheticStates.StopLock))
                throw new InvalidOperationException(
                    "设备急停锁定。请断开 USB 和电源，重新连接并设置起点。");

            if (Contains(statusLines, SyntheticStates.RxFault))
                throw new InvalidOperationException(
                    "设备通信故障锁定。请断开 USB 和电源，重新连接并设置起点。");

            if (Contains(statusLines, SyntheticStates.Sleep))
                throw new InvalidOperationException(
                    "设备处于休眠状态，请唤醒并重新设置起点。");

            if (Contains(statusLines, "位置未确认"))
                throw new InvalidOperationException(
                    "设备位置未确认，请重新设置起点后再预览。");

            string state = FindState(statusLines);   // первое слово внутри <...>

            switch (state)
            {
                case "Idle":
                    return state;

                case "Alarm":
                    throw new InvalidOperationException(
                        "设备仍处于报警状态，请检查设备。");

                case "Run":
                case "Jog":
                case "Home":
                case "Hold":
                case "Door":
                    throw new InvalidOperationException(
                        "设备尚未空闲，请结束当前操作后再预览。");

                default:
                    throw new InvalidOperationException(
                        "设备状态不支持预览，请检查设备。");
            }
        }

        /// <summary>Поиск маркера в любой из принятых строк (без учёта регистра).</summary>
        private static bool Contains(List<string> lines, string marker)
        {
            if (lines == null) return false;
            foreach (string line in lines)
            {
                if (line != null &&
                    line.IndexOf(marker, StringComparison.OrdinalIgnoreCase) >= 0)
                    return true;
            }
            return false;
        }

        private static string FindState(List<string> lines)
        {
            if (lines == null) return string.Empty;
            foreach (string line in lines)
            {
                if (line == null) continue;
                string s = line.Trim();
                if (s.Length < 2 || s[0] != '<' || s[s.Length - 1] != '>') continue;
                string body = s.Substring(1, s.Length - 2);
                int bar = body.IndexOf('|');
                return (bar < 0 ? body : body.Substring(0, bar)).Trim();
            }
            return string.Empty;
        }
    }
}
