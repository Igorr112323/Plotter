package com.example.xie.workbench.writing;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StrokeConnections.kt */
@Metadata(m443d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, m444d2 = {"Lcom/example/xie/workbench/writing/StrokeConnectionRule;", "", AnnotatedPrivateKey.LABEL, "", "desktopField", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getDesktopField", "ThreeDotWater", "TwoDotWater", "LeftToRight", "HorizontalToVertical", "HorizontalToHorizontal", "DotToHorizontal", "HookToRising", "VerticalToRising", "DoublePerson", "Wood", "FourDotBottom", "HeartBottom", "Grass", "Silk", "Other", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class StrokeConnectionRule {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StrokeConnectionRule[] $VALUES;
    private final String desktopField;
    private final String label;
    public static final StrokeConnectionRule ThreeDotWater = new StrokeConnectionRule("ThreeDotWater", 0, "三点水", "ConnectThreeDotWater");
    public static final StrokeConnectionRule TwoDotWater = new StrokeConnectionRule("TwoDotWater", 1, "两点水", "ConnectTwoDotWater");
    public static final StrokeConnectionRule LeftToRight = new StrokeConnectionRule("LeftToRight", 2, "撇接捺", "ConnectLeftFallingToRightFalling");
    public static final StrokeConnectionRule HorizontalToVertical = new StrokeConnectionRule("HorizontalToVertical", 3, "横接竖", "ConnectHorizontalToVertical");
    public static final StrokeConnectionRule HorizontalToHorizontal = new StrokeConnectionRule("HorizontalToHorizontal", 4, "横接横", "ConnectHorizontalToHorizontal");
    public static final StrokeConnectionRule DotToHorizontal = new StrokeConnectionRule("DotToHorizontal", 5, "点接横", "ConnectDotToHorizontal");
    public static final StrokeConnectionRule HookToRising = new StrokeConnectionRule("HookToRising", 6, "钩接提", "ConnectHookToRising");
    public static final StrokeConnectionRule VerticalToRising = new StrokeConnectionRule("VerticalToRising", 7, "竖接提", "ConnectVerticalToRising");
    public static final StrokeConnectionRule DoublePerson = new StrokeConnectionRule("DoublePerson", 8, "双人旁", "ConnectDoublePersonRadical");
    public static final StrokeConnectionRule Wood = new StrokeConnectionRule("Wood", 9, "木字旁", "ConnectWoodRadical");
    public static final StrokeConnectionRule FourDotBottom = new StrokeConnectionRule("FourDotBottom", 10, "四点底（灬）", "ConnectFourDotBottom");
    public static final StrokeConnectionRule HeartBottom = new StrokeConnectionRule("HeartBottom", 11, "心字底", "ConnectHeartBottom");
    public static final StrokeConnectionRule Grass = new StrokeConnectionRule("Grass", 12, "草字头", "ConnectGrassRadical");
    public static final StrokeConnectionRule Silk = new StrokeConnectionRule("Silk", 13, "绞丝旁", "ConnectSilkRadical");
    public static final StrokeConnectionRule Other = new StrokeConnectionRule("Other", 14, "其他相近笔画", "ConnectOtherNearbyStrokes");

    private static final /* synthetic */ StrokeConnectionRule[] $values() {
        return new StrokeConnectionRule[]{ThreeDotWater, TwoDotWater, LeftToRight, HorizontalToVertical, HorizontalToHorizontal, DotToHorizontal, HookToRising, VerticalToRising, DoublePerson, Wood, FourDotBottom, HeartBottom, Grass, Silk, Other};
    }

    public static EnumEntries<StrokeConnectionRule> getEntries() {
        return $ENTRIES;
    }

    public static StrokeConnectionRule valueOf(String str) {
        return (StrokeConnectionRule) Enum.valueOf(StrokeConnectionRule.class, str);
    }

    public static StrokeConnectionRule[] values() {
        return (StrokeConnectionRule[]) $VALUES.clone();
    }

    private StrokeConnectionRule(String str, int i, String str2, String str3) {
        this.label = str2;
        this.desktopField = str3;
    }

    public final String getDesktopField() {
        return this.desktopField;
    }

    public final String getLabel() {
        return this.label;
    }

    static {
        StrokeConnectionRule[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
