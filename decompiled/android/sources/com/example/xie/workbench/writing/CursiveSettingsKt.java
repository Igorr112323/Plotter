package com.example.xie.workbench.writing;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: compiled from: CursiveSettings.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u0007"}, m444d2 = {AnnotatedPrivateKey.LABEL, "", "Lcom/example/xie/workbench/writing/TextGlyphPathMode;", "getLabel", "(Lcom/example/xie/workbench/writing/TextGlyphPathMode;)Ljava/lang/String;", "Lcom/example/xie/workbench/writing/ChineseCursiveConnectionStyle;", "(Lcom/example/xie/workbench/writing/ChineseCursiveConnectionStyle;)Ljava/lang/String;", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class CursiveSettingsKt {

    /* JADX INFO: compiled from: CursiveSettings.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TextGlyphPathMode.values().length];
            try {
                iArr[TextGlyphPathMode.Auto.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextGlyphPathMode.Centerline.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TextGlyphPathMode.Outline.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TextGlyphPathMode.NativeSingleLine.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TextGlyphPathMode.CursiveCenterline.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ChineseCursiveConnectionStyle.values().length];
            try {
                iArr2[ChineseCursiveConnectionStyle.Auto.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ChineseCursiveConnectionStyle.DownwardDipAndLift.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ChineseCursiveConnectionStyle.UpwardLiftAndFall.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[ChineseCursiveConnectionStyle.ShortLink.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[ChineseCursiveConnectionStyle.LongArc.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[ChineseCursiveConnectionStyle.GentleS.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[ChineseCursiveConnectionStyle.SmoothTransition.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[ChineseCursiveConnectionStyle.LowSweep.ordinal()] = 8;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[ChineseCursiveConnectionStyle.HighSkim.ordinal()] = 9;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[ChineseCursiveConnectionStyle.OutwardSwingReturn.ordinal()] = 10;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[ChineseCursiveConnectionStyle.InwardThenOutward.ordinal()] = 11;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[ChineseCursiveConnectionStyle.LightBackstroke.ordinal()] = 12;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[ChineseCursiveConnectionStyle.DiagonalLead.ordinal()] = 13;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[ChineseCursiveConnectionStyle.RandomMix.ordinal()] = 14;
            } catch (NoSuchFieldError unused19) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final String getLabel(TextGlyphPathMode textGlyphPathMode) {
        Intrinsics.checkNotNullParameter(textGlyphPathMode, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[textGlyphPathMode.ordinal()];
        if (i == 1) {
            return "日常书写";
        }
        if (i == 2) {
            return "中心单线";
        }
        if (i == 3) {
            return "轮廓描边";
        }
        if (i == 4) {
            return "仅原生单线";
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return "行草书写";
    }

    public static final String getLabel(ChineseCursiveConnectionStyle chineseCursiveConnectionStyle) {
        Intrinsics.checkNotNullParameter(chineseCursiveConnectionStyle, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$1[chineseCursiveConnectionStyle.ordinal()]) {
            case 1:
                return "尾首相连";
            case 2:
                return "下探回挑";
            case 3:
                return "上挑回落";
            case 4:
                return "短接";
            case 5:
                return "长弧";
            case 6:
                return "轻微 S 形";
            case 7:
                return "平顺过渡";
            case 8:
                return "低位扫接";
            case 9:
                return "高位掠接";
            case 10:
                return "外摆回收";
            case 11:
                return "内收外放";
            case 12:
                return "轻回锋";
            case 13:
                return "顺势斜牵";
            case 14:
                return "随机混合";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
