package com.example.xie.workbench.writing;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: GridPagination.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b;\b\u0081\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0006HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\tHÆ\u0003J\t\u0010@\u001a\u00020\tHÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0010HÆ\u0003J\t\u0010F\u001a\u00020\u0012HÆ\u0003J\u000f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0006HÆ\u0003J§\u0001\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010K\u001a\u00020\u00102\b\u0010L\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010M\u001a\u00020\u0003HÖ\u0001J\t\u0010N\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001a\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001a\"\u0004\b)\u0010\u001dR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u0010\u0015\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001a\"\u0004\b7\u0010\u001dR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u001fR\u0011\u00109\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b:\u0010\u001a¨\u0006O"}, m444d2 = {"Lcom/example/xie/workbench/writing/GridCell;", "", "row", "", "column", TextBundle.TEXT_ENTRY, "", "sequence", "start", "", "end", "digitRunLength", "sourceIndex", "sourceLength", "columnSpan", "formula", "", "alignment", "Lcom/example/xie/workbench/writing/GridAlignment;", "sourceIndices", "", "characterRunLength", "formulaError", "<init>", "(IILjava/lang/String;IFFIIIIZLcom/example/xie/workbench/writing/GridAlignment;Ljava/util/List;ILjava/lang/String;)V", "getRow", "()I", "getColumn", "setColumn", "(I)V", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "getSequence", "getStart", "()F", "getEnd", "getDigitRunLength", "getSourceIndex", "getSourceLength", "setSourceLength", "getColumnSpan", "setColumnSpan", "getFormula", "()Z", "getAlignment", "()Lcom/example/xie/workbench/writing/GridAlignment;", "setAlignment", "(Lcom/example/xie/workbench/writing/GridAlignment;)V", "getSourceIndices", "()Ljava/util/List;", "setSourceIndices", "(Ljava/util/List;)V", "getCharacterRunLength", "setCharacterRunLength", "getFormulaError", "runLength", "getRunLength", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class GridCell {
    public static final int $stable = 8;
    private GridAlignment alignment;
    private int characterRunLength;
    private int column;
    private int columnSpan;
    private final int digitRunLength;
    private final float end;
    private final boolean formula;
    private final String formulaError;
    private final int row;
    private final int sequence;
    private final int sourceIndex;
    private List<Integer> sourceIndices;
    private int sourceLength;
    private final float start;
    private String text;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRow() {
        return this.row;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getColumnSpan() {
        return this.columnSpan;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getFormula() {
        return this.formula;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final GridAlignment getAlignment() {
        return this.alignment;
    }

    public final List<Integer> component13() {
        return this.sourceIndices;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getCharacterRunLength() {
        return this.characterRunLength;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getFormulaError() {
        return this.formulaError;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getColumn() {
        return this.column;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSequence() {
        return this.sequence;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getEnd() {
        return this.end;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getDigitRunLength() {
        return this.digitRunLength;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getSourceIndex() {
        return this.sourceIndex;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getSourceLength() {
        return this.sourceLength;
    }

    public final GridCell copy(int row, int column, String text, int sequence, float start, float end, int digitRunLength, int sourceIndex, int sourceLength, int columnSpan, boolean formula, GridAlignment alignment, List<Integer> sourceIndices, int characterRunLength, String formulaError) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        Intrinsics.checkNotNullParameter(sourceIndices, "sourceIndices");
        return new GridCell(row, column, text, sequence, start, end, digitRunLength, sourceIndex, sourceLength, columnSpan, formula, alignment, sourceIndices, characterRunLength, formulaError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridCell)) {
            return false;
        }
        GridCell gridCell = (GridCell) other;
        return this.row == gridCell.row && this.column == gridCell.column && Intrinsics.areEqual(this.text, gridCell.text) && this.sequence == gridCell.sequence && Float.compare(this.start, gridCell.start) == 0 && Float.compare(this.end, gridCell.end) == 0 && this.digitRunLength == gridCell.digitRunLength && this.sourceIndex == gridCell.sourceIndex && this.sourceLength == gridCell.sourceLength && this.columnSpan == gridCell.columnSpan && this.formula == gridCell.formula && this.alignment == gridCell.alignment && Intrinsics.areEqual(this.sourceIndices, gridCell.sourceIndices) && this.characterRunLength == gridCell.characterRunLength && Intrinsics.areEqual(this.formulaError, gridCell.formulaError);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((Integer.hashCode(this.row) * 31) + Integer.hashCode(this.column)) * 31) + this.text.hashCode()) * 31) + Integer.hashCode(this.sequence)) * 31) + Float.hashCode(this.start)) * 31) + Float.hashCode(this.end)) * 31) + Integer.hashCode(this.digitRunLength)) * 31) + Integer.hashCode(this.sourceIndex)) * 31) + Integer.hashCode(this.sourceLength)) * 31) + Integer.hashCode(this.columnSpan)) * 31) + Boolean.hashCode(this.formula)) * 31) + this.alignment.hashCode()) * 31) + this.sourceIndices.hashCode()) * 31) + Integer.hashCode(this.characterRunLength)) * 31;
        String str = this.formulaError;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "GridCell(row=" + this.row + ", column=" + this.column + ", text=" + this.text + ", sequence=" + this.sequence + ", start=" + this.start + ", end=" + this.end + ", digitRunLength=" + this.digitRunLength + ", sourceIndex=" + this.sourceIndex + ", sourceLength=" + this.sourceLength + ", columnSpan=" + this.columnSpan + ", formula=" + this.formula + ", alignment=" + this.alignment + ", sourceIndices=" + this.sourceIndices + ", characterRunLength=" + this.characterRunLength + ", formulaError=" + this.formulaError + ")";
    }

    public GridCell(int i, int i2, String text, int i3, float f, float f2, int i4, int i5, int i6, int i7, boolean z, GridAlignment alignment, List<Integer> sourceIndices, int i8, String str) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        Intrinsics.checkNotNullParameter(sourceIndices, "sourceIndices");
        this.row = i;
        this.column = i2;
        this.text = text;
        this.sequence = i3;
        this.start = f;
        this.end = f2;
        this.digitRunLength = i4;
        this.sourceIndex = i5;
        this.sourceLength = i6;
        this.columnSpan = i7;
        this.formula = z;
        this.alignment = alignment;
        this.sourceIndices = sourceIndices;
        this.characterRunLength = i8;
        this.formulaError = str;
    }

    public final int getColumn() {
        return this.column;
    }

    public final int getDigitRunLength() {
        return this.digitRunLength;
    }

    public final float getEnd() {
        return this.end;
    }

    public final int getRow() {
        return this.row;
    }

    public final int getSequence() {
        return this.sequence;
    }

    public final float getStart() {
        return this.start;
    }

    public final String getText() {
        return this.text;
    }

    public final void setColumn(int i) {
        this.column = i;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    public /* synthetic */ GridCell(int i, int i2, String str, int i3, float f, float f2, int i4, int i5, int i6, int i7, boolean z, GridAlignment gridAlignment, List list, int i8, String str2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, i3, f, f2, (i9 & 64) != 0 ? 0 : i4, (i9 & 128) != 0 ? -1 : i5, (i9 & 256) != 0 ? str.length() : i6, (i9 & 512) != 0 ? 1 : i7, (i9 & 1024) != 0 ? false : z, (i9 & 2048) != 0 ? GridAlignment.Left : gridAlignment, (i9 & 4096) != 0 ? CollectionsKt.emptyList() : list, (i9 & 8192) != 0 ? 0 : i8, (i9 & 16384) != 0 ? null : str2);
    }

    public final int getColumnSpan() {
        return this.columnSpan;
    }

    public final boolean getFormula() {
        return this.formula;
    }

    public final int getSourceIndex() {
        return this.sourceIndex;
    }

    public final int getSourceLength() {
        return this.sourceLength;
    }

    public final void setColumnSpan(int i) {
        this.columnSpan = i;
    }

    public final void setSourceLength(int i) {
        this.sourceLength = i;
    }

    public final GridAlignment getAlignment() {
        return this.alignment;
    }

    public final int getCharacterRunLength() {
        return this.characterRunLength;
    }

    public final String getFormulaError() {
        return this.formulaError;
    }

    public final List<Integer> getSourceIndices() {
        return this.sourceIndices;
    }

    public final void setAlignment(GridAlignment gridAlignment) {
        Intrinsics.checkNotNullParameter(gridAlignment, "<set-?>");
        this.alignment = gridAlignment;
    }

    public final void setCharacterRunLength(int i) {
        this.characterRunLength = i;
    }

    public final void setSourceIndices(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sourceIndices = list;
    }

    public final int getRunLength() {
        return Math.max(this.digitRunLength, this.characterRunLength);
    }
}
