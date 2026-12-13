package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FontSelection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0019"}, m444d2 = {"Lcom/example/xie/workbench/FontSelectionRow;", "", "name", "", "priority", "sizePercent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "choice", "Lcom/example/xie/workbench/FontChoice;", "(Lcom/example/xie/workbench/FontChoice;)V", "getName", "()Ljava/lang/String;", "getPriority", "getSizePercent", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class FontSelectionRow {
    public static final int $stable = 0;
    private final String name;
    private final String priority;
    private final String sizePercent;

    public static /* synthetic */ FontSelectionRow copy$default(FontSelectionRow fontSelectionRow, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fontSelectionRow.name;
        }
        if ((i & 2) != 0) {
            str2 = fontSelectionRow.priority;
        }
        if ((i & 4) != 0) {
            str3 = fontSelectionRow.sizePercent;
        }
        return fontSelectionRow.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSizePercent() {
        return this.sizePercent;
    }

    public final FontSelectionRow copy(String name, String priority, String sizePercent) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(sizePercent, "sizePercent");
        return new FontSelectionRow(name, priority, sizePercent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FontSelectionRow)) {
            return false;
        }
        FontSelectionRow fontSelectionRow = (FontSelectionRow) other;
        return Intrinsics.areEqual(this.name, fontSelectionRow.name) && Intrinsics.areEqual(this.priority, fontSelectionRow.priority) && Intrinsics.areEqual(this.sizePercent, fontSelectionRow.sizePercent);
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.priority.hashCode()) * 31) + this.sizePercent.hashCode();
    }

    public String toString() {
        return "FontSelectionRow(name=" + this.name + ", priority=" + this.priority + ", sizePercent=" + this.sizePercent + ")";
    }

    public FontSelectionRow(String name, String priority, String sizePercent) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(sizePercent, "sizePercent");
        this.name = name;
        this.priority = priority;
        this.sizePercent = sizePercent;
    }

    public /* synthetic */ FontSelectionRow(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "100" : str2, (i & 4) != 0 ? "100" : str3);
    }

    public final String getName() {
        return this.name;
    }

    public final String getPriority() {
        return this.priority;
    }

    public final String getSizePercent() {
        return this.sizePercent;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontSelectionRow(FontChoice choice) {
        this(choice.getName(), String.valueOf(choice.getPriority()), String.valueOf(choice.getSizePercent()));
        Intrinsics.checkNotNullParameter(choice, "choice");
    }
}
