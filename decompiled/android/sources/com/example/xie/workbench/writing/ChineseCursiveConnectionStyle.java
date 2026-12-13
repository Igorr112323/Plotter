package com.example.xie.workbench.writing;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PathDocument.kt */
@Metadata(m443d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m444d2 = {"Lcom/example/xie/workbench/writing/ChineseCursiveConnectionStyle;", "", "<init>", "(Ljava/lang/String;I)V", "Auto", "DownwardDipAndLift", "UpwardLiftAndFall", "ShortLink", "LongArc", "GentleS", "SmoothTransition", "LowSweep", "HighSkim", "OutwardSwingReturn", "InwardThenOutward", "LightBackstroke", "DiagonalLead", "RandomMix", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class ChineseCursiveConnectionStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ChineseCursiveConnectionStyle[] $VALUES;
    public static final ChineseCursiveConnectionStyle Auto = new ChineseCursiveConnectionStyle("Auto", 0);
    public static final ChineseCursiveConnectionStyle DownwardDipAndLift = new ChineseCursiveConnectionStyle("DownwardDipAndLift", 1);
    public static final ChineseCursiveConnectionStyle UpwardLiftAndFall = new ChineseCursiveConnectionStyle("UpwardLiftAndFall", 2);
    public static final ChineseCursiveConnectionStyle ShortLink = new ChineseCursiveConnectionStyle("ShortLink", 3);
    public static final ChineseCursiveConnectionStyle LongArc = new ChineseCursiveConnectionStyle("LongArc", 4);
    public static final ChineseCursiveConnectionStyle GentleS = new ChineseCursiveConnectionStyle("GentleS", 5);
    public static final ChineseCursiveConnectionStyle SmoothTransition = new ChineseCursiveConnectionStyle("SmoothTransition", 6);
    public static final ChineseCursiveConnectionStyle LowSweep = new ChineseCursiveConnectionStyle("LowSweep", 7);
    public static final ChineseCursiveConnectionStyle HighSkim = new ChineseCursiveConnectionStyle("HighSkim", 8);
    public static final ChineseCursiveConnectionStyle OutwardSwingReturn = new ChineseCursiveConnectionStyle("OutwardSwingReturn", 9);
    public static final ChineseCursiveConnectionStyle InwardThenOutward = new ChineseCursiveConnectionStyle("InwardThenOutward", 10);
    public static final ChineseCursiveConnectionStyle LightBackstroke = new ChineseCursiveConnectionStyle("LightBackstroke", 11);
    public static final ChineseCursiveConnectionStyle DiagonalLead = new ChineseCursiveConnectionStyle("DiagonalLead", 12);
    public static final ChineseCursiveConnectionStyle RandomMix = new ChineseCursiveConnectionStyle("RandomMix", 13);

    private static final /* synthetic */ ChineseCursiveConnectionStyle[] $values() {
        return new ChineseCursiveConnectionStyle[]{Auto, DownwardDipAndLift, UpwardLiftAndFall, ShortLink, LongArc, GentleS, SmoothTransition, LowSweep, HighSkim, OutwardSwingReturn, InwardThenOutward, LightBackstroke, DiagonalLead, RandomMix};
    }

    public static EnumEntries<ChineseCursiveConnectionStyle> getEntries() {
        return $ENTRIES;
    }

    public static ChineseCursiveConnectionStyle valueOf(String str) {
        return (ChineseCursiveConnectionStyle) Enum.valueOf(ChineseCursiveConnectionStyle.class, str);
    }

    public static ChineseCursiveConnectionStyle[] values() {
        return (ChineseCursiveConnectionStyle[]) $VALUES.clone();
    }

    private ChineseCursiveConnectionStyle(String str, int i) {
    }

    static {
        ChineseCursiveConnectionStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
