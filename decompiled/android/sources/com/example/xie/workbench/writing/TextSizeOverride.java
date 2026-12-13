package com.example.xie.workbench.writing;

import kotlin.Metadata;

/* JADX INFO: compiled from: GridFormatting.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m444d2 = {"Lcom/example/xie/workbench/writing/TextSizeOverride;", "", "start", "", "end", "percent", "<init>", "(III)V", "getStart", "()I", "getEnd", "getPercent", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class TextSizeOverride {
    public static final int $stable = 0;
    private final int end;
    private final int percent;
    private final int start;

    public static /* synthetic */ TextSizeOverride copy$default(TextSizeOverride textSizeOverride, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = textSizeOverride.start;
        }
        if ((i4 & 2) != 0) {
            i2 = textSizeOverride.end;
        }
        if ((i4 & 4) != 0) {
            i3 = textSizeOverride.percent;
        }
        return textSizeOverride.copy(i, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getEnd() {
        return this.end;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPercent() {
        return this.percent;
    }

    public final TextSizeOverride copy(int start, int end, int percent) {
        return new TextSizeOverride(start, end, percent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextSizeOverride)) {
            return false;
        }
        TextSizeOverride textSizeOverride = (TextSizeOverride) other;
        return this.start == textSizeOverride.start && this.end == textSizeOverride.end && this.percent == textSizeOverride.percent;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.start) * 31) + Integer.hashCode(this.end)) * 31) + Integer.hashCode(this.percent);
    }

    public String toString() {
        return "TextSizeOverride(start=" + this.start + ", end=" + this.end + ", percent=" + this.percent + ")";
    }

    public TextSizeOverride(int i, int i2, int i3) {
        this.start = i;
        this.end = i2;
        this.percent = i3;
    }

    public final int getEnd() {
        return this.end;
    }

    public final int getPercent() {
        return this.percent;
    }

    public final int getStart() {
        return this.start;
    }
}
