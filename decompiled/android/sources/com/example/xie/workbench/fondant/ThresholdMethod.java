package com.example.xie.workbench.fondant;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FondantWorkspace.kt */
@Metadata(m443d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m444d2 = {"Lcom/example/xie/workbench/fondant/ThresholdMethod;", "", AnnotatedPrivateKey.LABEL, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "AUTO", "OTSU", "ADAPTIVE", "MANUAL", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class ThresholdMethod {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ThresholdMethod[] $VALUES;
    private final String label;
    public static final ThresholdMethod AUTO = new ThresholdMethod("AUTO", 0, "自动优选");
    public static final ThresholdMethod OTSU = new ThresholdMethod("OTSU", 1, "Otsu");
    public static final ThresholdMethod ADAPTIVE = new ThresholdMethod("ADAPTIVE", 2, "局部光照");
    public static final ThresholdMethod MANUAL = new ThresholdMethod("MANUAL", 3, "手动");

    private static final /* synthetic */ ThresholdMethod[] $values() {
        return new ThresholdMethod[]{AUTO, OTSU, ADAPTIVE, MANUAL};
    }

    public static EnumEntries<ThresholdMethod> getEntries() {
        return $ENTRIES;
    }

    public static ThresholdMethod valueOf(String str) {
        return (ThresholdMethod) Enum.valueOf(ThresholdMethod.class, str);
    }

    public static ThresholdMethod[] values() {
        return (ThresholdMethod[]) $VALUES.clone();
    }

    static {
        ThresholdMethod[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ThresholdMethod(String str, int i, String str2) {
        this.label = str2;
    }

    public final String getLabel() {
        return this.label;
    }
}
