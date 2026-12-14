// Реконструкция модели WindowsFormsApp1.Models.MachineSettings
// (IL: il/MachineSettings.txt — 102 типа в Models, это главный «конфиг станка»).
// Здесь только поля, которые реально участвуют в управлении станком и в G-code:
// остальное (шрифты, страницы, поля текста) — вёрстка, к движению не относится.
using System.Collections.Generic;

namespace WindowsFormsApp1.Models
{
    /// <summary>0 — перо по Z, 1 — лазер (M4/M5).</summary>
    public enum MachineOperationMode { PenZ = 0, Laser = 1 }

    /// <summary>Постоянная/переменная скорость: влияет на подачу в G1.</summary>
    public enum MotionSpeedMode { Constant, Dynamic }

    /// <summary>Угол листа, относительно которого задан ноль станка.</summary>
    public enum PenOriginCorner { TopLeft, TopRight, BottomRight, BottomLeft }

    public sealed class MachineSettings
    {
        // ── лист и область ──────────────────────────────────────────────────────
        public float PaperWidthMm { get; set; }
        public float PaperHeightMm { get; set; }
        public PenOriginCorner PenOrigin { get; set; }
        public int ContentRotationDegrees { get; set; }

        // ── геометрия осей ──────────────────────────────────────────────────────
        public bool SwapXY { get; set; }        // поменять X и Y местами
        public bool InvertX { get; set; }       // X → −X
        public bool InvertY { get; set; }       // Y → −Y

        // ── режим и скорости ────────────────────────────────────────────────────
        public MachineOperationMode OperationMode { get; set; }   // перо или лазер
        public MotionSpeedMode SpeedMode { get; set; }
        public float TravelFeedRate { get; set; }  // мм/мин, холостой ход
        public float WriteFeedRate { get; set; }   // мм/мин, письмо
        public float ZFeedRate { get; set; }       // мм/мин, подъём/опускание пера

        // ── перо ────────────────────────────────────────────────────────────────
        public float PenUpZ { get; set; }
        public float PenDownZ { get; set; }
        public bool PenDownVariationEnabled { get; set; }  // «живой» штрих
        public float PenDownStartZ { get; set; }
        public float PenDownEndZ { get; set; }
        public StrokeDynamicsSettings StrokeDynamics { get; set; } // модуляция подачи/Z по штриху

        // ── лазер ───────────────────────────────────────────────────────────────
        public int EngravingPower { get; set; }             // S при M4 (0…1000)
        public int BoundaryPreviewPower { get; set; }       // S для рамки
        public IReadOnlyList<int> EngravingPowerOptions { get; }
        public IReadOnlyList<int> BoundaryPreviewPowerOptions { get; }

        // ── точность ────────────────────────────────────────────────────────────
        public float FlattenToleranceMm { get; set; }   // упрощение кривых перед G-code

        // ── вёрстка (не влияет на движение, но задаёт координаты штрихов) ───────
        public float TextSizeMm { get; set; }
        public int TextSizePercent { get; set; }
        public float LineSpacingMm { get; set; }
        public int LayoutLineCount { get; set; }
        public bool DoublePageEnabled { get; set; }
        public float PageGapMm { get; set; }
        public bool MixedPageLineCounts { get; set; }
        public int LeftPageLineCount { get; set; }
        public int RightPageLineCount { get; set; }
        public NoteTextDirection TextDirection { get; set; }
        public float DoubleLineSpacingMm { get; set; }
        public bool NormalizeGfontVisibleHeight { get; set; }
        public float[] LineOffsetXMm { get; set; }
        public float[] LineEndOffsetXMm { get; set; }
        public LineAlignment[] LineAlignments { get; set; }
        public bool ParagraphIndentEnabled { get; set; }
        public int ParagraphIndentChars { get; set; }
        public FirstLineFormat FirstLineFormat { get; set; }
        public float ContentMarginLeftMm { get; set; }
        public float ContentMarginRightMm { get; set; }
        public float LetterSpacingMm { get; set; }
        public float FormulaNormalBaselineOffsetMm { get; set; }
        public float FormulaSuperscriptBaselineOffsetMm { get; set; }
        public float FormulaSubscriptBaselineOffsetMm { get; set; }
    }

    public sealed class StrokeDynamicsSettings
    {
        public bool Enabled { get; set; }
        // + амплитуды/частоты модуляции подачи и нажима (см. StrokeDynamicsProfile.Plan)
    }
}
