package com.example.xie.workbench.writing;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: compiled from: StrokeConnections.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, m444d2 = {"Lcom/example/xie/workbench/writing/StrokeConnectionRule;", "", AnnotatedPrivateKey.LABEL, "", "desktopField", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getDesktopField", "ThreeDotWater", "TwoDotWater", "LeftToRight", "HorizontalToVertical", "HorizontalToHorizontal", "DotToHorizontal", "HookToRising", "VerticalToRising", "DoublePerson", "Wood", "FourDotBottom", "HeartBottom", "Grass", "Silk", "Other", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public enum StrokeConnectionRule {
    ThreeDotWater("三点水", "ConnectThreeDotWater"),
    TwoDotWater("两点水", "ConnectTwoDotWater"),
    LeftToRight("撇接捺", "ConnectLeftFallingToRightFalling"),
    HorizontalToVertical("横接竖", "ConnectHorizontalToVertical"),
    HorizontalToHorizontal("横接横", "ConnectHorizontalToHorizontal"),
    DotToHorizontal("点接横", "ConnectDotToHorizontal"),
    HookToRising("钩接提", "ConnectHookToRising"),
    VerticalToRising("竖接提", "ConnectVerticalToRising"),
    DoublePerson("双人旁", "ConnectDoublePersonRadical"),
    Wood("木字旁", "ConnectWoodRadical"),
    FourDotBottom("四点底（灬）", "ConnectFourDotBottom"),
    HeartBottom("心字底", "ConnectHeartBottom"),
    Grass("草字头", "ConnectGrassRadical"),
    Silk("绞丝旁", "ConnectSilkRadical"),
    Other("其他相近笔画", "ConnectOtherNearbyStrokes");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String desktopField;
    private final String label;

    public static EnumEntries<StrokeConnectionRule> getEntries() {
        return $ENTRIES;
    }

    StrokeConnectionRule(String str, String str2) {
        this.label = str;
        this.desktopField = str2;
    }

    public final String getDesktopField() {
        return this.desktopField;
    }

    public final String getLabel() {
        return this.label;
    }
}
