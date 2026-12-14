package com.example.xie.workbench;

import kotlin.Metadata;

/* JADX INFO: compiled from: PreviewRulers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003JE\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0012\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\fR\u0011\u0010\u0014\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\fR\u0011\u0010\u0016\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\fR\u0011\u0010\u0018\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\f¨\u0006("}, m444d2 = {"Lcom/example/xie/workbench/PreviewPaperLayout;", "", "left", "", "top", "widthMm", "heightMm", "scale", "labelSize", "<init>", "(FFFFFF)V", "getLeft", "()F", "getTop", "getWidthMm", "getHeightMm", "getScale", "getLabelSize", "width", "getWidth", "height", "getHeight", "right", "getRight", "bottom", "getBottom", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class PreviewPaperLayout {
    public static final int $stable = 0;
    private final float heightMm;
    private final float labelSize;
    private final float left;
    private final float scale;
    private final float top;
    private final float widthMm;

    public static /* synthetic */ PreviewPaperLayout copy$default(PreviewPaperLayout previewPaperLayout, float f, float f2, float f3, float f4, float f5, float f6, int i, Object obj) {
        if ((i & 1) != 0) {
            f = previewPaperLayout.left;
        }
        if ((i & 2) != 0) {
            f2 = previewPaperLayout.top;
        }
        if ((i & 4) != 0) {
            f3 = previewPaperLayout.widthMm;
        }
        if ((i & 8) != 0) {
            f4 = previewPaperLayout.heightMm;
        }
        if ((i & 16) != 0) {
            f5 = previewPaperLayout.scale;
        }
        if ((i & 32) != 0) {
            f6 = previewPaperLayout.labelSize;
        }
        float f7 = f5;
        float f8 = f6;
        return previewPaperLayout.copy(f, f2, f3, f4, f7, f8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getLeft() {
        return this.left;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getWidthMm() {
        return this.widthMm;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getHeightMm() {
        return this.heightMm;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getScale() {
        return this.scale;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getLabelSize() {
        return this.labelSize;
    }

    public final PreviewPaperLayout copy(float left, float top, float widthMm, float heightMm, float scale, float labelSize) {
        return new PreviewPaperLayout(left, top, widthMm, heightMm, scale, labelSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreviewPaperLayout)) {
            return false;
        }
        PreviewPaperLayout previewPaperLayout = (PreviewPaperLayout) other;
        return Float.compare(this.left, previewPaperLayout.left) == 0 && Float.compare(this.top, previewPaperLayout.top) == 0 && Float.compare(this.widthMm, previewPaperLayout.widthMm) == 0 && Float.compare(this.heightMm, previewPaperLayout.heightMm) == 0 && Float.compare(this.scale, previewPaperLayout.scale) == 0 && Float.compare(this.labelSize, previewPaperLayout.labelSize) == 0;
    }

    public int hashCode() {
        return (((((((((Float.hashCode(this.left) * 31) + Float.hashCode(this.top)) * 31) + Float.hashCode(this.widthMm)) * 31) + Float.hashCode(this.heightMm)) * 31) + Float.hashCode(this.scale)) * 31) + Float.hashCode(this.labelSize);
    }

    public String toString() {
        return "PreviewPaperLayout(left=" + this.left + ", top=" + this.top + ", widthMm=" + this.widthMm + ", heightMm=" + this.heightMm + ", scale=" + this.scale + ", labelSize=" + this.labelSize + ")";
    }

    public PreviewPaperLayout(float f, float f2, float f3, float f4, float f5, float f6) {
        this.left = f;
        this.top = f2;
        this.widthMm = f3;
        this.heightMm = f4;
        this.scale = f5;
        this.labelSize = f6;
    }

    public final float getLeft() {
        return this.left;
    }

    public final float getTop() {
        return this.top;
    }

    public final float getWidthMm() {
        return this.widthMm;
    }

    public final float getHeightMm() {
        return this.heightMm;
    }

    public final float getScale() {
        return this.scale;
    }

    public final float getLabelSize() {
        return this.labelSize;
    }

    public final float getWidth() {
        return this.widthMm * this.scale;
    }

    public final float getHeight() {
        return this.heightMm * this.scale;
    }

    public final float getRight() {
        return this.left + getWidth();
    }

    public final float getBottom() {
        return this.top + getHeight();
    }
}
