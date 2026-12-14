// Реконструкция статического класса a.ar (IL: il/aar-settings-parser.txt).
// Роль: запись настроек прошивки GRBL ($$) с проверкой ответа + переключение
// режима лазера. Оригинал — 5 методов, полей нет.
using System;
using System.Collections.Generic;
using System.Globalization;
using System.Threading;
using System.Threading.Tasks;

namespace PlotterReverse.Communication
{
    internal static class GrblSettingsWriter
    {
        /// <summary>Команды включения/выключения лазерного режима ($32 = laser mode).</summary>
        public static string[] ModeCommands(bool laserEnabled)
        {
            if (!laserEnabled)
                return new[] { "$32=0" };

            return new[]
            {
                "M5 S0",                    // сначала гарантированно гасим луч
                "$32=1",                    // GRBL: laser mode on
                "$Laser/FullPower=" + 1000.ToString(CultureInfo.InvariantCulture)
            };
        }

        /// <summary>
        /// Если прошивка не принимает калибровку мощности — откат на «шкалу по умолчанию»:
        /// $30 = макс. обороты шпинделя (в laser mode = полная мощность S), $31 = мин.
        /// </summary>
        public static string[] ScaleFallbackCommands => new[] { "$30=1000", "$31=0" };

        /// <summary>Записать режим лазера: каждая команда с подтверждением, с откатом.</summary>
        public static async Task ApplyModeAsync(
            bool laserEnabled,
            Func<string, CancellationToken, Task<string>> send,
            CancellationToken ct)
        {
            try
            {
                foreach (string cmd in ModeCommands(laserEnabled))
                {
                    ct.ThrowIfCancellationRequested();
                    string response = await send(cmd, ct).ConfigureAwait(false);
                    EnsureAck(cmd, response);
                }
            }
            catch (Exception) when (laserEnabled)
            {
                // плата не поняла $Laser/FullPower — пробуем $30/$31 и падаем, если и это нет
                foreach (string cmd in ScaleFallbackCommands)
                {
                    string response = await send(cmd, ct).ConfigureAwait(false);
                    EnsureAck(cmd, response);
                }
            }
        }

        /// <summary>Одиночная запись настройки с проверкой ответа.</summary>
        public static async Task WriteAsync(
            string command,
            Func<string, CancellationToken, Task<string>> send,
            CancellationToken ct)
        {
            string response = await send(command, ct).ConfigureAwait(false);
            EnsureAck(command, response);
        }

        /// <summary>Плата обязана ответить ровно "ok", иначе операция прерывается.</summary>
        public static void EnsureAck(string command, string response)
        {
            if (response != null && response.Trim().Equals("ok", StringComparison.Ordinal))
                return;

            throw new InvalidOperationException(
                "主板未接受 " + command + "：" +
                (string.IsNullOrWhiteSpace(response) ? "无有效应答" : response));
        }
    }
}
