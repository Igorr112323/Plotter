package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkbenchState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b@\b\u0087\b\u0018\u00002\u00020\u0001Bã\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0006HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\t\u0010<\u001a\u00020\u0006HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u000eHÆ\u0003J\t\u0010B\u001a\u00020\u000eHÆ\u0003J\t\u0010C\u001a\u00020\u0006HÆ\u0003J\t\u0010D\u001a\u00020\u0006HÆ\u0003J\t\u0010E\u001a\u00020\u0013HÆ\u0003J\t\u0010F\u001a\u00020\u0013HÆ\u0003J\t\u0010G\u001a\u00020\u0013HÆ\u0003J\t\u0010H\u001a\u00020\u0013HÆ\u0003J\t\u0010I\u001a\u00020\u0013HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0013HÆ\u0003J\t\u0010L\u001a\u00020\u0006HÆ\u0003J\t\u0010M\u001a\u00020\u0006HÆ\u0003Jå\u0001\u0010N\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010O\u001a\u00020\u00132\b\u0010P\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010Q\u001a\u00020\u0006HÖ\u0001J\t\u0010R\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\"R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0011\u0010\u0015\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b1\u0010/R\u0011\u0010\u0016\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b2\u0010/R\u0011\u0010\u0017\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b3\u0010/R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001fR\u0011\u0010\u0019\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b5\u0010/R\u0011\u0010\u001a\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\"R\u0011\u0010\u001b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\"¨\u0006S"}, m444d2 = {"Lcom/example/xie/workbench/PageParameters;", "", "width", "", "height", "rows", "", "columns", "fontScale", "letterSpacing", "rowSpacing", "columnSpacing", "doubleLine", "direction", "", "firstLine", "indent", "rotation", "lockRatio", "", "keepDigitRunsInOneCell", "outputBorders", "paragraphIndentEnabled", "doublePage", "pageGap", "mixedPageRows", "leftPageRows", "rightPageRows", "<init>", "(FFIIIFFFFLjava/lang/String;Ljava/lang/String;IIZZZZZFZII)V", "getWidth", "()F", "getHeight", "getRows", "()I", "getColumns", "getFontScale", "getLetterSpacing", "getRowSpacing", "getColumnSpacing", "getDoubleLine", "getDirection", "()Ljava/lang/String;", "getFirstLine", "getIndent", "getRotation", "getLockRatio", "()Z", "getKeepDigitRunsInOneCell", "getOutputBorders", "getParagraphIndentEnabled", "getDoublePage", "getPageGap", "getMixedPageRows", "getLeftPageRows", "getRightPageRows", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class PageParameters {
    public static final int $stable = 0;
    private final float columnSpacing;
    private final int columns;
    private final String direction;
    private final float doubleLine;
    private final boolean doublePage;
    private final String firstLine;
    private final int fontScale;
    private final float height;
    private final int indent;
    private final boolean keepDigitRunsInOneCell;
    private final int leftPageRows;
    private final float letterSpacing;
    private final boolean lockRatio;
    private final boolean mixedPageRows;
    private final boolean outputBorders;
    private final float pageGap;
    private final boolean paragraphIndentEnabled;
    private final int rightPageRows;
    private final int rotation;
    private final float rowSpacing;
    private final int rows;
    private final float width;

    public PageParameters() {
        this(0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4194303, null);
    }

    public static /* synthetic */ PageParameters copy$default(PageParameters pageParameters, float f, float f2, int i, int i2, int i3, float f3, float f4, float f5, float f6, String str, String str2, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, float f7, boolean z6, int i6, int i7, int i8, Object obj) {
        int i9;
        int i10;
        float f8 = (i8 & 1) != 0 ? pageParameters.width : f;
        float f9 = (i8 & 2) != 0 ? pageParameters.height : f2;
        int i11 = (i8 & 4) != 0 ? pageParameters.rows : i;
        int i12 = (i8 & 8) != 0 ? pageParameters.columns : i2;
        int i13 = (i8 & 16) != 0 ? pageParameters.fontScale : i3;
        float f10 = (i8 & 32) != 0 ? pageParameters.letterSpacing : f3;
        float f11 = (i8 & 64) != 0 ? pageParameters.rowSpacing : f4;
        float f12 = (i8 & 128) != 0 ? pageParameters.columnSpacing : f5;
        float f13 = (i8 & 256) != 0 ? pageParameters.doubleLine : f6;
        String str3 = (i8 & 512) != 0 ? pageParameters.direction : str;
        String str4 = (i8 & 1024) != 0 ? pageParameters.firstLine : str2;
        int i14 = (i8 & 2048) != 0 ? pageParameters.indent : i4;
        int i15 = (i8 & 4096) != 0 ? pageParameters.rotation : i5;
        boolean z7 = (i8 & 8192) != 0 ? pageParameters.lockRatio : z;
        float f14 = f8;
        boolean z8 = (i8 & 16384) != 0 ? pageParameters.keepDigitRunsInOneCell : z2;
        boolean z9 = (i8 & 32768) != 0 ? pageParameters.outputBorders : z3;
        boolean z10 = (i8 & 65536) != 0 ? pageParameters.paragraphIndentEnabled : z4;
        boolean z11 = (i8 & 131072) != 0 ? pageParameters.doublePage : z5;
        float f15 = (i8 & 262144) != 0 ? pageParameters.pageGap : f7;
        boolean z12 = (i8 & 524288) != 0 ? pageParameters.mixedPageRows : z6;
        int i16 = (i8 & 1048576) != 0 ? pageParameters.leftPageRows : i6;
        if ((i8 & 2097152) != 0) {
            i10 = i16;
            i9 = pageParameters.rightPageRows;
        } else {
            i9 = i7;
            i10 = i16;
        }
        return pageParameters.copy(f14, f9, i11, i12, i13, f10, f11, f12, f13, str3, str4, i14, i15, z7, z8, z9, z10, z11, f15, z12, i10, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFirstLine() {
        return this.firstLine;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getIndent() {
        return this.indent;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getRotation() {
        return this.rotation;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getLockRatio() {
        return this.lockRatio;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getKeepDigitRunsInOneCell() {
        return this.keepDigitRunsInOneCell;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getOutputBorders() {
        return this.outputBorders;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getParagraphIndentEnabled() {
        return this.paragraphIndentEnabled;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getDoublePage() {
        return this.doublePage;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final float getPageGap() {
        return this.pageGap;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getMixedPageRows() {
        return this.mixedPageRows;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getLeftPageRows() {
        return this.leftPageRows;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getRightPageRows() {
        return this.rightPageRows;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRows() {
        return this.rows;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getColumns() {
        return this.columns;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getFontScale() {
        return this.fontScale;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getLetterSpacing() {
        return this.letterSpacing;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getRowSpacing() {
        return this.rowSpacing;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getColumnSpacing() {
        return this.columnSpacing;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final float getDoubleLine() {
        return this.doubleLine;
    }

    public final PageParameters copy(float width, float height, int rows, int columns, int fontScale, float letterSpacing, float rowSpacing, float columnSpacing, float doubleLine, String direction, String firstLine, int indent, int rotation, boolean lockRatio, boolean keepDigitRunsInOneCell, boolean outputBorders, boolean paragraphIndentEnabled, boolean doublePage, float pageGap, boolean mixedPageRows, int leftPageRows, int rightPageRows) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(firstLine, "firstLine");
        return new PageParameters(width, height, rows, columns, fontScale, letterSpacing, rowSpacing, columnSpacing, doubleLine, direction, firstLine, indent, rotation, lockRatio, keepDigitRunsInOneCell, outputBorders, paragraphIndentEnabled, doublePage, pageGap, mixedPageRows, leftPageRows, rightPageRows);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageParameters)) {
            return false;
        }
        PageParameters pageParameters = (PageParameters) other;
        return Float.compare(this.width, pageParameters.width) == 0 && Float.compare(this.height, pageParameters.height) == 0 && this.rows == pageParameters.rows && this.columns == pageParameters.columns && this.fontScale == pageParameters.fontScale && Float.compare(this.letterSpacing, pageParameters.letterSpacing) == 0 && Float.compare(this.rowSpacing, pageParameters.rowSpacing) == 0 && Float.compare(this.columnSpacing, pageParameters.columnSpacing) == 0 && Float.compare(this.doubleLine, pageParameters.doubleLine) == 0 && Intrinsics.areEqual(this.direction, pageParameters.direction) && Intrinsics.areEqual(this.firstLine, pageParameters.firstLine) && this.indent == pageParameters.indent && this.rotation == pageParameters.rotation && this.lockRatio == pageParameters.lockRatio && this.keepDigitRunsInOneCell == pageParameters.keepDigitRunsInOneCell && this.outputBorders == pageParameters.outputBorders && this.paragraphIndentEnabled == pageParameters.paragraphIndentEnabled && this.doublePage == pageParameters.doublePage && Float.compare(this.pageGap, pageParameters.pageGap) == 0 && this.mixedPageRows == pageParameters.mixedPageRows && this.leftPageRows == pageParameters.leftPageRows && this.rightPageRows == pageParameters.rightPageRows;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((Float.hashCode(this.width) * 31) + Float.hashCode(this.height)) * 31) + Integer.hashCode(this.rows)) * 31) + Integer.hashCode(this.columns)) * 31) + Integer.hashCode(this.fontScale)) * 31) + Float.hashCode(this.letterSpacing)) * 31) + Float.hashCode(this.rowSpacing)) * 31) + Float.hashCode(this.columnSpacing)) * 31) + Float.hashCode(this.doubleLine)) * 31) + this.direction.hashCode()) * 31) + this.firstLine.hashCode()) * 31) + Integer.hashCode(this.indent)) * 31) + Integer.hashCode(this.rotation)) * 31) + Boolean.hashCode(this.lockRatio)) * 31) + Boolean.hashCode(this.keepDigitRunsInOneCell)) * 31) + Boolean.hashCode(this.outputBorders)) * 31) + Boolean.hashCode(this.paragraphIndentEnabled)) * 31) + Boolean.hashCode(this.doublePage)) * 31) + Float.hashCode(this.pageGap)) * 31) + Boolean.hashCode(this.mixedPageRows)) * 31) + Integer.hashCode(this.leftPageRows)) * 31) + Integer.hashCode(this.rightPageRows);
    }

    public String toString() {
        return "PageParameters(width=" + this.width + ", height=" + this.height + ", rows=" + this.rows + ", columns=" + this.columns + ", fontScale=" + this.fontScale + ", letterSpacing=" + this.letterSpacing + ", rowSpacing=" + this.rowSpacing + ", columnSpacing=" + this.columnSpacing + ", doubleLine=" + this.doubleLine + ", direction=" + this.direction + ", firstLine=" + this.firstLine + ", indent=" + this.indent + ", rotation=" + this.rotation + ", lockRatio=" + this.lockRatio + ", keepDigitRunsInOneCell=" + this.keepDigitRunsInOneCell + ", outputBorders=" + this.outputBorders + ", paragraphIndentEnabled=" + this.paragraphIndentEnabled + ", doublePage=" + this.doublePage + ", pageGap=" + this.pageGap + ", mixedPageRows=" + this.mixedPageRows + ", leftPageRows=" + this.leftPageRows + ", rightPageRows=" + this.rightPageRows + ")";
    }

    public PageParameters(float f, float f2, int i, int i2, int i3, float f3, float f4, float f5, float f6, String direction, String firstLine, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, float f7, boolean z6, int i6, int i7) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(firstLine, "firstLine");
        this.width = f;
        this.height = f2;
        this.rows = i;
        this.columns = i2;
        this.fontScale = i3;
        this.letterSpacing = f3;
        this.rowSpacing = f4;
        this.columnSpacing = f5;
        this.doubleLine = f6;
        this.direction = direction;
        this.firstLine = firstLine;
        this.indent = i4;
        this.rotation = i5;
        this.lockRatio = z;
        this.keepDigitRunsInOneCell = z2;
        this.outputBorders = z3;
        this.paragraphIndentEnabled = z4;
        this.doublePage = z5;
        this.pageGap = f7;
        this.mixedPageRows = z6;
        this.leftPageRows = i6;
        this.rightPageRows = i7;
    }

    public final float getWidth() {
        return this.width;
    }

    public final float getHeight() {
        return this.height;
    }

    public final int getRows() {
        return this.rows;
    }

    public final int getColumns() {
        return this.columns;
    }

    public final int getFontScale() {
        return this.fontScale;
    }

    public final float getLetterSpacing() {
        return this.letterSpacing;
    }

    public final float getRowSpacing() {
        return this.rowSpacing;
    }

    public final float getColumnSpacing() {
        return this.columnSpacing;
    }

    public final float getDoubleLine() {
        return this.doubleLine;
    }

    public /* synthetic */ PageParameters(float f, float f2, int i, int i2, int i3, float f3, float f4, float f5, float f6, String str, String str2, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, float f7, boolean z6, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? 148.0f : f, (i8 & 2) != 0 ? 210.0f : f2, (i8 & 4) != 0 ? 10 : i, (i8 & 8) != 0 ? 5 : i2, (i8 & 16) != 0 ? 100 : i3, (i8 & 32) != 0 ? 0.0f : f3, (i8 & 64) != 0 ? 2.9f : f4, (i8 & 128) != 0 ? 0.0f : f5, (i8 & 256) != 0 ? 0.0f : f6, (i8 & 512) != 0 ? "横向" : str, (i8 & 1024) != 0 ? "首行左对齐" : str2, (i8 & 2048) != 0 ? 0 : i4, (i8 & 4096) != 0 ? 0 : i5, (i8 & 8192) != 0 ? true : z, (i8 & 16384) != 0 ? false : z2, (i8 & 32768) != 0 ? false : z3, (i8 & 65536) == 0 ? z4 : true, (i8 & 131072) != 0 ? false : z5, (i8 & 262144) != 0 ? 0.0f : f7, (i8 & 524288) != 0 ? false : z6, (i8 & 1048576) != 0 ? 15 : i6, (i8 & 2097152) != 0 ? 15 : i7);
    }

    public final String getDirection() {
        return this.direction;
    }

    public final String getFirstLine() {
        return this.firstLine;
    }

    public final int getIndent() {
        return this.indent;
    }

    public final int getRotation() {
        return this.rotation;
    }

    public final boolean getLockRatio() {
        return this.lockRatio;
    }

    public final boolean getKeepDigitRunsInOneCell() {
        return this.keepDigitRunsInOneCell;
    }

    public final boolean getOutputBorders() {
        return this.outputBorders;
    }

    public final boolean getParagraphIndentEnabled() {
        return this.paragraphIndentEnabled;
    }

    public final boolean getDoublePage() {
        return this.doublePage;
    }

    public final float getPageGap() {
        return this.pageGap;
    }

    public final boolean getMixedPageRows() {
        return this.mixedPageRows;
    }

    public final int getLeftPageRows() {
        return this.leftPageRows;
    }

    public final int getRightPageRows() {
        return this.rightPageRows;
    }
}
