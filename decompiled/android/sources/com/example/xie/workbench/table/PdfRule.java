package com.example.xie.workbench.table;

import kotlin.Metadata;

/* JADX INFO: compiled from: TablePdfImport.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, m444d2 = {"Lcom/example/xie/workbench/table/PdfRule;", "", "horizontal", "", "position", "", "start", "end", "<init>", "(ZFFF)V", "getHorizontal", "()Z", "getPosition", "()F", "getStart", "getEnd", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class PdfRule {
    public static final int $stable = 0;
    private final float end;
    private final boolean horizontal;
    private final float position;
    private final float start;

    public static /* synthetic */ PdfRule copy$default(PdfRule pdfRule, boolean z, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = pdfRule.horizontal;
        }
        if ((i & 2) != 0) {
            f = pdfRule.position;
        }
        if ((i & 4) != 0) {
            f2 = pdfRule.start;
        }
        if ((i & 8) != 0) {
            f3 = pdfRule.end;
        }
        return pdfRule.copy(z, f, f2, f3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHorizontal() {
        return this.horizontal;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getEnd() {
        return this.end;
    }

    public final PdfRule copy(boolean horizontal, float position, float start, float end) {
        return new PdfRule(horizontal, position, start, end);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PdfRule)) {
            return false;
        }
        PdfRule pdfRule = (PdfRule) other;
        return this.horizontal == pdfRule.horizontal && Float.compare(this.position, pdfRule.position) == 0 && Float.compare(this.start, pdfRule.start) == 0 && Float.compare(this.end, pdfRule.end) == 0;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.horizontal) * 31) + Float.hashCode(this.position)) * 31) + Float.hashCode(this.start)) * 31) + Float.hashCode(this.end);
    }

    public String toString() {
        return "PdfRule(horizontal=" + this.horizontal + ", position=" + this.position + ", start=" + this.start + ", end=" + this.end + ")";
    }

    public PdfRule(boolean z, float f, float f2, float f3) {
        this.horizontal = z;
        this.position = f;
        this.start = f2;
        this.end = f3;
    }

    public final float getEnd() {
        return this.end;
    }

    public final boolean getHorizontal() {
        return this.horizontal;
    }

    public final float getPosition() {
        return this.position;
    }

    public final float getStart() {
        return this.start;
    }
}
