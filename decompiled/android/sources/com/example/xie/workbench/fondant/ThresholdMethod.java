package com.example.xie.workbench.fondant;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: compiled from: FondantWorkspace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m444d2 = {"Lcom/example/xie/workbench/fondant/ThresholdMethod;", "", AnnotatedPrivateKey.LABEL, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "AUTO", "OTSU", "ADAPTIVE", "MANUAL", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public enum ThresholdMethod {
    AUTO("自动优选"),
    OTSU("Otsu"),
    ADAPTIVE("局部光照"),
    MANUAL("手动");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String label;

    public static EnumEntries<ThresholdMethod> getEntries() {
        return $ENTRIES;
    }

    ThresholdMethod(String str) {
        this.label = str;
    }

    public final String getLabel() {
        return this.label;
    }
}
