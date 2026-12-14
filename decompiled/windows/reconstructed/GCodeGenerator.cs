// Реконструкция класса WindowsFormsApp1.GCode.GCodeGenerator
// (IL: il/GCodeGenerator.txt). Это то самое место, где приложение решает,
// ЧТО именно уйдёт на станок.
using System;
using System.Collections.Generic;
using System.Globalization;
using System.Text;
using WindowsFormsApp1.Models;

namespace PlotterReverse.GCode
{
    internal sealed class GCodeGenerator
    {
        private const string NumberFormat = "0.###";   // литерал "0.###"

        // ── перегрузки-обёртки ───────────────────────────────────────────────────
        public string Generate(IReadOnlyList<PathStroke> strokes, MachineSettings settings)
            => Generate(strokes, settings, omitUnlock: false, useMillimeters: true);

        public string Generate(IReadOnlyList<PathStroke> strokes, MachineSettings settings,
                               bool omitUnlock, bool useMillimeters)
            => GenerateCore(strokes, settings, profile: 0, colorBoundaries: false,
                            returnToOrigin: false, liftMm: 0f, omitUnlock);

        // profile: 0 — абсолютные координаты (G90), 1 — со сбросом нуля (G92 X0 Y0),
        //          2 — относительные (G91), но с обязательным G90 в конце.
        public string GenerateCore(IReadOnlyList<PathStroke> strokes, MachineSettings settings,
                                   int profile, bool colorBoundaries, bool returnToOrigin,
                                   float liftMm, bool omitUnlock = false)
        {
            Validate(settings);

            var sb = new StringBuilder();

            // ── заголовок ───────────────────────────────────────────────────────
            if (!omitUnlock)
                sb.Append("$X").Append('\n');          // снять блокировку/аварию

            sb.Append("G21").Append('\n');             // миллиметры
            sb.Append("G90").Append('\n');             // абсолютные координаты

            if (profile == 1) sb.Append("G92 X0 Y0").Append('\n'); // объявить текущую точку нулём
            if (profile == 2) sb.Append("G91").Append('\n');       // относительный режим

            bool laser = settings.OperationMode == MachineOperationMode.Laser;

            // ── вывод газа/пера в безопасное состояние ──────────────────────────
            if (laser) sb.Append("M5 S0").Append('\n');
            else sb.Append(Move("G0", z: settings.PenUpZ, f: settings.ZFeedRate)).Append('\n');

            // ── штрихи ──────────────────────────────────────────────────────────
            foreach (PathStroke stroke in strokes ?? Array.Empty<PathStroke>())
            {
                if (stroke == null || stroke.Points == null || stroke.Points.Count == 0) continue;

                if (colorBoundaries)
                    sb.Append(";NOTE_PEN_COLOR=").Append(stroke.ColorKey).Append('\n');

                PointF start = stroke.Points[0];

                // холостой ход к началу штриха — всегда с поднятым пером / выключенным лучом
                if (laser) sb.Append("M5 S0").Append('\n');
                else sb.Append(Move("G0", z: settings.PenUpZ, f: settings.ZFeedRate)).Append('\n');

                sb.Append(Move("G0", x: start.X, y: start.Y, f: settings.TravelFeedRate)).Append('\n');

                // опускание пера / включение лазера
                if (laser)
                {
                    sb.Append("M4 S").Append(settings.EngravingPower.ToString(CultureInfo.InvariantCulture))
                      .Append('\n');                                  // M4 = «динамический» режим мощности
                }
                else if (settings.PenDownVariationEnabled)
                {
                    // «живой» штрих: Z плавно идёт от PenDownStartZ к PenDownEndZ по длине линии
                    sb.Append(Move("G1", z: settings.PenDownStartZ, f: settings.ZFeedRate)).Append('\n');
                }
                else
                {
                    sb.Append(Move("G1", z: settings.PenDownZ, f: settings.ZFeedRate)).Append('\n');
                }

                // сам штрих
                if (settings.StrokeDynamics != null && settings.StrokeDynamics.Enabled)
                {
                    // перо/скорость меняются по точкам (StrokeDynamicsProfile.Plan)
                    foreach (StrokeMotionPoint p in StrokeDynamicsProfile.Plan(
                                 stroke, settings.WriteFeedRate, settings.ZFeedRate))
                    {
                        sb.Append(Move("G1", x: p.X, y: p.Y, f: p.Feed, z: p.Z)).Append('\n');
                    }
                }
                else
                {
                    for (int i = 1; i < stroke.Points.Count; i++)
                        sb.Append(Move("G1", x: stroke.Points[i].X, y: stroke.Points[i].Y,
                                       f: settings.WriteFeedRate)).Append('\n');
                }

                // подъём пера / выключение лазера
                if (laser) sb.Append("M5 S0").Append('\n');
                else if (settings.PenDownVariationEnabled)
                    sb.Append(Move("G1", z: settings.PenDownEndZ, f: settings.ZFeedRate)).Append('\n');
                else
                    sb.Append(Move("G1", z: settings.PenUpZ, f: settings.ZFeedRate)).Append('\n');
            }

            // ── хвост ───────────────────────────────────────────────────────────
            if (laser) sb.Append("M5 S0").Append('\n');
            else sb.Append(Move("G0", z: settings.PenUpZ, f: settings.ZFeedRate)).Append('\n');

            if (returnToOrigin)
            {
                double lift = Math.Max(0f, Math.Min(liftMm, 3f));   // 0…3 мм, проверяется при валидации
                if (!laser && lift > 0)
                    sb.Append(Move("G1", z: settings.PenUpZ + lift, f: settings.ZFeedRate)).Append('\n');

                sb.Append("G0 X0 Y0").Append('\n');
            }

            if (profile == 2) sb.Append("G90").Append('\n');        // вернуть абсолютный режим

            return sb.ToString();
        }

        // ── предпросмотр рамки (без записи) ─────────────────────────────────────
        /// <summary>
        /// Рамка «где будет писать»: 4 угла листа, затем возврат в ноль.
        /// Лазером рамка рисуется лучом на малой мощности, пером — вхолостую.
        /// </summary>
        public string GenerateBoundaryPreview(MachineSettings settings, bool laserBox)
        {
            var sb = new StringBuilder();
            sb.Append("G21").Append('\n').Append("G90").Append('\n');

            float w = settings.PaperWidthMm, h = settings.PaperHeightMm;

            if (laserBox)
            {
                sb.Append("M5 S0").Append('\n');
                sb.Append(Move("G0", x: 0, y: 0, f: settings.TravelFeedRate)).Append('\n');
                sb.Append("M4 S").Append(settings.BoundaryPreviewPower
                          .ToString(CultureInfo.InvariantCulture)).Append('\n');
                sb.Append(Move("G1", x: w, y: 0, f: settings.WriteFeedRate)).Append('\n');
                sb.Append(Move("G1", x: w, y: h, f: settings.WriteFeedRate)).Append('\n');
                sb.Append(Move("G1", x: 0, y: h, f: settings.WriteFeedRate)).Append('\n');
                sb.Append(Move("G1", x: 0, y: 0, f: settings.WriteFeedRate)).Append('\n');
                sb.Append("M5 S0").Append('\n');
            }
            else
            {
                sb.Append(Move("G0", z: settings.PenUpZ, f: settings.ZFeedRate)).Append('\n');
                sb.Append(Move("G0", x: 0, y: 0, f: settings.TravelFeedRate)).Append('\n');
                sb.Append(Move("G0", x: w, y: 0, f: settings.TravelFeedRate)).Append('\n');
                sb.Append(Move("G0", x: w, y: h, f: settings.TravelFeedRate)).Append('\n');
                sb.Append(Move("G0", x: 0, y: h, f: settings.TravelFeedRate)).Append('\n');
                sb.Append(Move("G0", x: 0, y: 0, f: settings.TravelFeedRate)).Append('\n');
            }

            sb.Append("G0 X0 Y0").Append('\n');
            return sb.ToString();
        }

        // ── построение строки движения ──────────────────────────────────────────
        /// <summary>
        /// "G0"/"G1" + " X…" + " Y…" + " Z…" + " F…".
        /// Числа — всегда через InvariantCulture и формат 0.### (три знака).
        /// </summary>
        private static string Move(string code, double? x = null, double? y = null,
                                   double? z = null, double? f = null)
        {
            var sb = new StringBuilder(code);
            if (x.HasValue) sb.Append(" X").Append(Format(x.Value));
            if (y.HasValue) sb.Append(" Y").Append(Format(y.Value));
            if (z.HasValue) sb.Append(" Z").Append(Format(z.Value));
            if (f.HasValue) sb.Append(" F").Append(Format(f.Value));
            return sb.ToString();
        }

        private static string Format(double v) => v.ToString(NumberFormat, CultureInfo.InvariantCulture);

        // ── проверки настроек (тексты — из оригинала) ───────────────────────────
        private static void Validate(MachineSettings s)
        {
            if (!(s.WriteFeedRate >= 0.001f) || !(s.TravelFeedRate >= 0.001f) || !(s.ZFeedRate >= 0.001f))
                throw new InvalidOperationException(
                    "书写、空移及抬落笔速度必须为有效正数，且不小于 0.001。");

            if (float.IsNaN(s.PenUpZ) || float.IsInfinity(s.PenUpZ)
                || float.IsNaN(s.PenDownZ) || float.IsInfinity(s.PenDownZ))
                throw new InvalidOperationException("抬落笔高度必须为有效数值。");
        }
    }
}
