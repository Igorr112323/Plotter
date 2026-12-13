package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FontSelection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, m444d2 = {"Lcom/example/xie/workbench/FontChoice;", "", "name", "", "priority", "", "sizePercent", "<init>", "(Ljava/lang/String;II)V", "getName", "()Ljava/lang/String;", "getPriority", "()I", "getSizePercent", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class FontChoice {
    public static final int $stable = 0;
    private final String name;
    private final int priority;
    private final int sizePercent;

    public static /* synthetic */ FontChoice copy$default(FontChoice fontChoice, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = fontChoice.name;
        }
        if ((i3 & 2) != 0) {
            i = fontChoice.priority;
        }
        if ((i3 & 4) != 0) {
            i2 = fontChoice.sizePercent;
        }
        return fontChoice.copy(str, i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSizePercent() {
        return this.sizePercent;
    }

    public final FontChoice copy(String name, int priority, int sizePercent) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new FontChoice(name, priority, sizePercent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FontChoice)) {
            return false;
        }
        FontChoice fontChoice = (FontChoice) other;
        return Intrinsics.areEqual(this.name, fontChoice.name) && this.priority == fontChoice.priority && this.sizePercent == fontChoice.sizePercent;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + Integer.hashCode(this.priority)) * 31) + Integer.hashCode(this.sizePercent);
    }

    public String toString() {
        return "FontChoice(name=" + this.name + ", priority=" + this.priority + ", sizePercent=" + this.sizePercent + ")";
    }

    public FontChoice(String name, int i, int i2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.priority = i;
        this.sizePercent = i2;
    }

    public /* synthetic */ FontChoice(String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 100 : i, (i3 & 4) != 0 ? 100 : i2);
    }

    public final String getName() {
        return this.name;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final int getSizePercent() {
        return this.sizePercent;
    }
}
