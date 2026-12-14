package com.example.xie.workbench.table;

import android.graphics.RectF;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: TablePdfImport.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\r¨\u0006#"}, m444d2 = {"Lcom/example/xie/workbench/table/PdfImportOptions;", "", "table", "", TextBundle.TEXT_ENTRY, "redOnly", "originalLines", "autoFit", "selection", "Landroid/graphics/RectF;", "<init>", "(ZZZZZLandroid/graphics/RectF;)V", "getTable", "()Z", "getText", "getRedOnly", "getOriginalLines", "getAutoFit", "getSelection", "()Landroid/graphics/RectF;", "extractText", "getExtractText", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class PdfImportOptions {
    public static final int $stable = 8;
    private final boolean autoFit;
    private final boolean originalLines;
    private final boolean redOnly;
    private final RectF selection;
    private final boolean table;
    private final boolean text;

    public PdfImportOptions() {
        this(false, false, false, false, false, null, 63, null);
    }

    public static /* synthetic */ PdfImportOptions copy$default(PdfImportOptions pdfImportOptions, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, RectF rectF, int i, Object obj) {
        if ((i & 1) != 0) {
            z = pdfImportOptions.table;
        }
        if ((i & 2) != 0) {
            z2 = pdfImportOptions.text;
        }
        if ((i & 4) != 0) {
            z3 = pdfImportOptions.redOnly;
        }
        if ((i & 8) != 0) {
            z4 = pdfImportOptions.originalLines;
        }
        if ((i & 16) != 0) {
            z5 = pdfImportOptions.autoFit;
        }
        if ((i & 32) != 0) {
            rectF = pdfImportOptions.selection;
        }
        boolean z6 = z5;
        RectF rectF2 = rectF;
        return pdfImportOptions.copy(z, z2, z3, z4, z6, rectF2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getTable() {
        return this.table;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getRedOnly() {
        return this.redOnly;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getOriginalLines() {
        return this.originalLines;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAutoFit() {
        return this.autoFit;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final RectF getSelection() {
        return this.selection;
    }

    public final PdfImportOptions copy(boolean table, boolean text, boolean redOnly, boolean originalLines, boolean autoFit, RectF selection) {
        return new PdfImportOptions(table, text, redOnly, originalLines, autoFit, selection);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PdfImportOptions)) {
            return false;
        }
        PdfImportOptions pdfImportOptions = (PdfImportOptions) other;
        return this.table == pdfImportOptions.table && this.text == pdfImportOptions.text && this.redOnly == pdfImportOptions.redOnly && this.originalLines == pdfImportOptions.originalLines && this.autoFit == pdfImportOptions.autoFit && Intrinsics.areEqual(this.selection, pdfImportOptions.selection);
    }

    public int hashCode() {
        int iHashCode = ((((((((Boolean.hashCode(this.table) * 31) + Boolean.hashCode(this.text)) * 31) + Boolean.hashCode(this.redOnly)) * 31) + Boolean.hashCode(this.originalLines)) * 31) + Boolean.hashCode(this.autoFit)) * 31;
        RectF rectF = this.selection;
        return iHashCode + (rectF == null ? 0 : rectF.hashCode());
    }

    public String toString() {
        return "PdfImportOptions(table=" + this.table + ", text=" + this.text + ", redOnly=" + this.redOnly + ", originalLines=" + this.originalLines + ", autoFit=" + this.autoFit + ", selection=" + this.selection + ")";
    }

    public PdfImportOptions(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, RectF rectF) {
        this.table = z;
        this.text = z2;
        this.redOnly = z3;
        this.originalLines = z4;
        this.autoFit = z5;
        this.selection = rectF;
    }

    public /* synthetic */ PdfImportOptions(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, RectF rectF, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4, (i & 16) != 0 ? true : z5, (i & 32) != 0 ? null : rectF);
    }

    public final boolean getRedOnly() {
        return this.redOnly;
    }

    public final boolean getTable() {
        return this.table;
    }

    public final boolean getText() {
        return this.text;
    }

    public final boolean getAutoFit() {
        return this.autoFit;
    }

    public final boolean getOriginalLines() {
        return this.originalLines;
    }

    public final RectF getSelection() {
        return this.selection;
    }

    public final boolean getExtractText() {
        return this.text || this.redOnly;
    }
}
