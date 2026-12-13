package com.example.xie.workbench.lesson;

import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.PageParameters;
import com.example.xie.workbench.writing.GridAlignment;
import com.example.xie.workbench.writing.PenStroke;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LessonDocument.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b5\b\u0087\b\u0018\u00002\u00020\u0001BÍ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\nHÆ\u0003J\t\u0010>\u001a\u00020\nHÆ\u0003J\t\u0010?\u001a\u00020\nHÆ\u0003J\t\u0010@\u001a\u00020\nHÆ\u0003J\t\u0010A\u001a\u00020\nHÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0011HÆ\u0003J\t\u0010D\u001a\u00020\u0013HÆ\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015HÆ\u0003J\u000f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015HÆ\u0003J\u000f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015HÆ\u0003J\t\u0010H\u001a\u00020\u001aHÆ\u0003J\t\u0010I\u001a\u00020\nHÆ\u0003JÏ\u0001\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\nHÆ\u0001J\u0013\u0010K\u001a\u00020\u00112\b\u0010L\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010M\u001a\u00020\nHÖ\u0001J\t\u0010N\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\b\n\u0000\u001a\u0004\b3\u00101R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u001b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b6\u0010&R\u0011\u00107\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b7\u0010-¨\u0006O"}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonElement;", "", "id", "", "x", "", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "width", "height", "row", "", "column", "rowSpan", "columnSpan", "lines", "padding", "autoFit", "", "draft", "Lcom/example/xie/workbench/EditorDraft;", "vector", "", "Lcom/example/xie/workbench/writing/PenStroke;", "columnCuts", "rowCuts", "alignment", "Lcom/example/xie/workbench/writing/GridAlignment;", "rotation", "<init>", "(Ljava/lang/String;FFFFIIIIIFZLcom/example/xie/workbench/EditorDraft;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/example/xie/workbench/writing/GridAlignment;I)V", "getId", "()Ljava/lang/String;", "getX", "()F", "getY", "getWidth", "getHeight", "getRow", "()I", "getColumn", "getRowSpan", "getColumnSpan", "getLines", "getPadding", "getAutoFit", "()Z", "getDraft", "()Lcom/example/xie/workbench/EditorDraft;", "getVector", "()Ljava/util/List;", "getColumnCuts", "getRowCuts", "getAlignment", "()Lcom/example/xie/workbench/writing/GridAlignment;", "getRotation", "isCell", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class LessonElement {
    public static final int $stable = 8;
    private final GridAlignment alignment;
    private final boolean autoFit;
    private final int column;
    private final List<Float> columnCuts;
    private final int columnSpan;
    private final EditorDraft draft;
    private final float height;
    private final String id;
    private final int lines;
    private final float padding;
    private final int rotation;
    private final int row;
    private final List<Float> rowCuts;
    private final int rowSpan;
    private final List<PenStroke> vector;
    private final float width;
    private final float x;
    private final float y;

    public LessonElement() {
        this(null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, false, null, null, null, null, null, 0, 262143, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LessonElement copy$default(LessonElement lessonElement, String str, float f, float f2, float f3, float f4, int i, int i2, int i3, int i4, int i5, float f5, boolean z, EditorDraft editorDraft, List list, List list2, List list3, GridAlignment gridAlignment, int i6, int i7, Object obj) {
        int i8;
        GridAlignment gridAlignment2;
        String str2 = (i7 & 1) != 0 ? lessonElement.id : str;
        float f6 = (i7 & 2) != 0 ? lessonElement.x : f;
        float f7 = (i7 & 4) != 0 ? lessonElement.y : f2;
        float f8 = (i7 & 8) != 0 ? lessonElement.width : f3;
        float f9 = (i7 & 16) != 0 ? lessonElement.height : f4;
        int i9 = (i7 & 32) != 0 ? lessonElement.row : i;
        int i10 = (i7 & 64) != 0 ? lessonElement.column : i2;
        int i11 = (i7 & 128) != 0 ? lessonElement.rowSpan : i3;
        int i12 = (i7 & 256) != 0 ? lessonElement.columnSpan : i4;
        int i13 = (i7 & 512) != 0 ? lessonElement.lines : i5;
        float f10 = (i7 & 1024) != 0 ? lessonElement.padding : f5;
        boolean z2 = (i7 & 2048) != 0 ? lessonElement.autoFit : z;
        EditorDraft editorDraft2 = (i7 & 4096) != 0 ? lessonElement.draft : editorDraft;
        List list4 = (i7 & 8192) != 0 ? lessonElement.vector : list;
        String str3 = str2;
        List list5 = (i7 & 16384) != 0 ? lessonElement.columnCuts : list2;
        List list6 = (i7 & 32768) != 0 ? lessonElement.rowCuts : list3;
        GridAlignment gridAlignment3 = (i7 & 65536) != 0 ? lessonElement.alignment : gridAlignment;
        if ((i7 & 131072) != 0) {
            gridAlignment2 = gridAlignment3;
            i8 = lessonElement.rotation;
        } else {
            i8 = i6;
            gridAlignment2 = gridAlignment3;
        }
        return lessonElement.copy(str3, f6, f7, f8, f9, i9, i10, i11, i12, i13, f10, z2, editorDraft2, list4, list5, list6, gridAlignment2, i8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getLines() {
        return this.lines;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final float getPadding() {
        return this.padding;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getAutoFit() {
        return this.autoFit;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final EditorDraft getDraft() {
        return this.draft;
    }

    public final List<PenStroke> component14() {
        return this.vector;
    }

    public final List<Float> component15() {
        return this.columnCuts;
    }

    public final List<Float> component16() {
        return this.rowCuts;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final GridAlignment getAlignment() {
        return this.alignment;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getRotation() {
        return this.rotation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRow() {
        return this.row;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getColumn() {
        return this.column;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getRowSpan() {
        return this.rowSpan;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getColumnSpan() {
        return this.columnSpan;
    }

    public final LessonElement copy(String id, float x, float y, float width, float height, int row, int column, int rowSpan, int columnSpan, int lines, float padding, boolean autoFit, EditorDraft draft, List<PenStroke> vector, List<Float> columnCuts, List<Float> rowCuts, GridAlignment alignment, int rotation) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(vector, "vector");
        Intrinsics.checkNotNullParameter(columnCuts, "columnCuts");
        Intrinsics.checkNotNullParameter(rowCuts, "rowCuts");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        return new LessonElement(id, x, y, width, height, row, column, rowSpan, columnSpan, lines, padding, autoFit, draft, vector, columnCuts, rowCuts, alignment, rotation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LessonElement)) {
            return false;
        }
        LessonElement lessonElement = (LessonElement) other;
        return Intrinsics.areEqual(this.id, lessonElement.id) && Float.compare(this.x, lessonElement.x) == 0 && Float.compare(this.y, lessonElement.y) == 0 && Float.compare(this.width, lessonElement.width) == 0 && Float.compare(this.height, lessonElement.height) == 0 && this.row == lessonElement.row && this.column == lessonElement.column && this.rowSpan == lessonElement.rowSpan && this.columnSpan == lessonElement.columnSpan && this.lines == lessonElement.lines && Float.compare(this.padding, lessonElement.padding) == 0 && this.autoFit == lessonElement.autoFit && Intrinsics.areEqual(this.draft, lessonElement.draft) && Intrinsics.areEqual(this.vector, lessonElement.vector) && Intrinsics.areEqual(this.columnCuts, lessonElement.columnCuts) && Intrinsics.areEqual(this.rowCuts, lessonElement.rowCuts) && this.alignment == lessonElement.alignment && this.rotation == lessonElement.rotation;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((this.id.hashCode() * 31) + Float.hashCode(this.x)) * 31) + Float.hashCode(this.y)) * 31) + Float.hashCode(this.width)) * 31) + Float.hashCode(this.height)) * 31) + Integer.hashCode(this.row)) * 31) + Integer.hashCode(this.column)) * 31) + Integer.hashCode(this.rowSpan)) * 31) + Integer.hashCode(this.columnSpan)) * 31) + Integer.hashCode(this.lines)) * 31) + Float.hashCode(this.padding)) * 31) + Boolean.hashCode(this.autoFit)) * 31) + this.draft.hashCode()) * 31) + this.vector.hashCode()) * 31) + this.columnCuts.hashCode()) * 31) + this.rowCuts.hashCode()) * 31) + this.alignment.hashCode()) * 31) + Integer.hashCode(this.rotation);
    }

    public String toString() {
        return "LessonElement(id=" + this.id + ", x=" + this.x + ", y=" + this.y + ", width=" + this.width + ", height=" + this.height + ", row=" + this.row + ", column=" + this.column + ", rowSpan=" + this.rowSpan + ", columnSpan=" + this.columnSpan + ", lines=" + this.lines + ", padding=" + this.padding + ", autoFit=" + this.autoFit + ", draft=" + this.draft + ", vector=" + this.vector + ", columnCuts=" + this.columnCuts + ", rowCuts=" + this.rowCuts + ", alignment=" + this.alignment + ", rotation=" + this.rotation + ")";
    }

    public LessonElement(String id, float f, float f2, float f3, float f4, int i, int i2, int i3, int i4, int i5, float f5, boolean z, EditorDraft draft, List<PenStroke> vector, List<Float> columnCuts, List<Float> rowCuts, GridAlignment alignment, int i6) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(vector, "vector");
        Intrinsics.checkNotNullParameter(columnCuts, "columnCuts");
        Intrinsics.checkNotNullParameter(rowCuts, "rowCuts");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        this.id = id;
        this.x = f;
        this.y = f2;
        this.width = f3;
        this.height = f4;
        this.row = i;
        this.column = i2;
        this.rowSpan = i3;
        this.columnSpan = i4;
        this.lines = i5;
        this.padding = f5;
        this.autoFit = z;
        this.draft = draft;
        this.vector = vector;
        this.columnCuts = columnCuts;
        this.rowCuts = rowCuts;
        this.alignment = alignment;
        this.rotation = i6;
    }

    public /* synthetic */ LessonElement(String str, float f, float f2, float f3, float f4, int i, int i2, int i3, int i4, int i5, float f5, boolean z, EditorDraft editorDraft, List list, List list2, List list3, GridAlignment gridAlignment, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? LessonDocumentKt.lessonId() : str, (i7 & 2) != 0 ? 0.0f : f, (i7 & 4) == 0 ? f2 : 0.0f, (i7 & 8) != 0 ? 50.0f : f3, (i7 & 16) != 0 ? 20.0f : f4, (i7 & 32) != 0 ? -1 : i, (i7 & 64) == 0 ? i2 : -1, (i7 & 128) != 0 ? 1 : i3, (i7 & 256) == 0 ? i4 : 1, (i7 & 512) != 0 ? 0 : i5, (i7 & 1024) != 0 ? 1.0f : f5, (i7 & 2048) != 0 ? false : z, (i7 & 4096) != 0 ? new EditorDraft(CreationMode.NOTE, "", new PageParameters(0.0f, 0.0f, 0, 0, 100, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4192175, null), 0, null, null, false, null, null, null, null, null, null, null, 16376, null) : editorDraft, (i7 & 8192) != 0 ? CollectionsKt.emptyList() : list, (i7 & 16384) != 0 ? CollectionsKt.emptyList() : list2, (i7 & 32768) != 0 ? CollectionsKt.emptyList() : list3, (i7 & 65536) != 0 ? GridAlignment.Left : gridAlignment, (i7 & 131072) != 0 ? 0 : i6);
    }

    public final String getId() {
        return this.id;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getWidth() {
        return this.width;
    }

    public final int getColumn() {
        return this.column;
    }

    public final int getColumnSpan() {
        return this.columnSpan;
    }

    public final int getRow() {
        return this.row;
    }

    public final int getRowSpan() {
        return this.rowSpan;
    }

    public final boolean getAutoFit() {
        return this.autoFit;
    }

    public final int getLines() {
        return this.lines;
    }

    public final float getPadding() {
        return this.padding;
    }

    public final EditorDraft getDraft() {
        return this.draft;
    }

    public final List<PenStroke> getVector() {
        return this.vector;
    }

    public final List<Float> getColumnCuts() {
        return this.columnCuts;
    }

    public final List<Float> getRowCuts() {
        return this.rowCuts;
    }

    public final GridAlignment getAlignment() {
        return this.alignment;
    }

    public final int getRotation() {
        return this.rotation;
    }

    public final boolean isCell() {
        return this.row >= 0;
    }
}
