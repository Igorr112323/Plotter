// Реконструкция класса WindowsFormsApp1.Communication.Ch340PortFinder
// (IL: il/Ch340PortFinder.txt). Роль: найти «правильный» COM-порт станка,
// чтобы кнопка «авто-подключение» не попала в Bluetooth-модем или в порт,
// который Windows пометил как нерабочий.
using System;
using System.Collections.Generic;
using System.Management;
using System.Text.RegularExpressions;

namespace PlotterReverse.Communication
{
    internal static class Ch340PortFinder
    {
        private static readonly Regex ComPortInCaption = new Regex(@"\(COM(\d+)\)");

        /// <summary>Первый рабочий порт CH340 (или null).</summary>
        public static string FindFirstPort()
        {
            string[] ports = FindAllSupportedPorts();
            return ports.Length > 0 ? ports[0] : null;
        }

        /// <summary>Все COM-порты системы.</summary>
        public static string[] FindAllPorts()
            => Enumerate((caption, pnpId) => true);

        /// <summary>Только порты CH340/CH341 с VID_1A86, без Bluetooth и без ошибок драйвера.</summary>
        public static string[] FindAllSupportedPorts()
            => Enumerate(IsSupported);

        public static bool IsSupportedPort(string portName)
        {
            foreach (string port in FindAllSupportedPorts())
                if (string.Equals(port, portName, StringComparison.OrdinalIgnoreCase))
                    return true;
            return false;
        }

        /// <summary>
        /// Перебор устройств через WMI: берём только те, что действительно являются
        /// COM-портом в рабочем состоянии (ConfigManagerErrorCode == 0).
        /// </summary>
        private static string[] Enumerate(Func<string, string, bool> predicate)
        {
            var result = new List<string>();

            using (var searcher = new ManagementObjectSearcher(
                "SELECT Caption, PNPDeviceID, ConfigManagerErrorCode FROM Win32_PnPEntity WHERE Caption LIKE '%(COM%'"))
            using (ManagementObjectCollection items = searcher.Get())
            {
                foreach (ManagementObject item in items)
                {
                    object code = item["ConfigManagerErrorCode"];
                    if (code == null || Convert.ToInt32(code) != 0)
                        continue;   // устройство с ошибкой драйвера — пропускаем

                    string caption = item["Caption"] as string;
                    string pnpId = item["PNPDeviceID"] as string;
                    if (caption == null || pnpId == null) continue;

                    Match m = ComPortInCaption.Match(caption);
                    if (!m.Success) continue;

                    string port = "COM" + m.Groups[1].Value;

                    if (IsBluetooth(caption, pnpId)) continue;   // «COM-порт» Bluetooth-модема
                    if (!predicate(caption, pnpId)) continue;

                    if (!result.Contains(port)) result.Add(port);
                }
            }

            return result.ToArray();
        }

        /// <summary>Это CH340/CH341 (USB-сериализатор на платах станка)?</summary>
        private static bool IsCh340(string caption, string pnpId)
        {
            if (caption != null && (caption.Contains("CH340") || caption.Contains("CH341")))
                return true;

            return pnpId != null
                && (pnpId.Contains("USB\\VID_1A86&PID_7523") || pnpId.Contains("USB\\VID_1A86&PID_5523"));
        }

        private static bool IsSupported(string caption, string pnpId) => IsCh340(caption, pnpId);

        private static bool IsBluetooth(string caption, string pnpId)
        {
            if (caption != null && (caption.Contains("Bluetooth") || caption.Contains("蓝牙")))
                return true;
            if (pnpId == null) return false;
            return pnpId.Contains("BTHENUM") || pnpId.Contains("BTHMODEM") || pnpId.Contains("BTH");
        }
    }
}
