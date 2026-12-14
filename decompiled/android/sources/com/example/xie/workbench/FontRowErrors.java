package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FontSelection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m444d2 = {"Lcom/example/xie/workbench/FontRowErrors;", "", "priority", "", "sizePercent", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPriority", "()Ljava/lang/String;", "getSizePercent", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class FontRowErrors {
    public static final int $stable = 0;
    private final String priority;
    private final String sizePercent;

    /* JADX WARN: Multi-variable type inference failed */
    public FontRowErrors() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ FontRowErrors copy$default(FontRowErrors fontRowErrors, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fontRowErrors.priority;
        }
        if ((i & 2) != 0) {
            str2 = fontRowErrors.sizePercent;
        }
        return fontRowErrors.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSizePercent() {
        return this.sizePercent;
    }

    public final FontRowErrors copy(String priority, String sizePercent) {
        return new FontRowErrors(priority, sizePercent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FontRowErrors)) {
            return false;
        }
        FontRowErrors fontRowErrors = (FontRowErrors) other;
        return Intrinsics.areEqual(this.priority, fontRowErrors.priority) && Intrinsics.areEqual(this.sizePercent, fontRowErrors.sizePercent);
    }

    public int hashCode() {
        String str = this.priority;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sizePercent;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "FontRowErrors(priority=" + this.priority + ", sizePercent=" + this.sizePercent + ")";
    }

    public FontRowErrors(String str, String str2) {
        this.priority = str;
        this.sizePercent = str2;
    }

    public /* synthetic */ FontRowErrors(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public final String getPriority() {
        return this.priority;
    }

    public final String getSizePercent() {
        return this.sizePercent;
    }
}
