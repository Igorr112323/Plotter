package com.example.xie.workbench.writing;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: PathDocument.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\u001fJx\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0006HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001f¨\u00062"}, m444d2 = {"Lcom/example/xie/workbench/writing/GlyphPlacement;", "", TextBundle.TEXT_ENTRY, "", "font", "row", "", "column", "firstStroke", "strokeCount", "sourceOffset", "entryTangent", "Lcom/example/xie/workbench/writing/PenPoint;", "exitTangent", "layoutStart", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIIIILcom/example/xie/workbench/writing/PenPoint;Lcom/example/xie/workbench/writing/PenPoint;Ljava/lang/Float;)V", "getText", "()Ljava/lang/String;", "getFont", "getRow", "()I", "getColumn", "getFirstStroke", "getStrokeCount", "getSourceOffset", "getEntryTangent", "()Lcom/example/xie/workbench/writing/PenPoint;", "getExitTangent", "getLayoutStart", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;IIIIILcom/example/xie/workbench/writing/PenPoint;Lcom/example/xie/workbench/writing/PenPoint;Ljava/lang/Float;)Lcom/example/xie/workbench/writing/GlyphPlacement;", "equals", "", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class GlyphPlacement {
    public static final int $stable = 0;
    private final int column;
    private final PenPoint entryTangent;
    private final PenPoint exitTangent;
    private final int firstStroke;
    private final String font;
    private final Float layoutStart;
    private final int row;
    private final int sourceOffset;
    private final int strokeCount;
    private final String text;

    public static /* synthetic */ GlyphPlacement copy$default(GlyphPlacement glyphPlacement, String str, String str2, int i, int i2, int i3, int i4, int i5, PenPoint penPoint, PenPoint penPoint2, Float f, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = glyphPlacement.text;
        }
        if ((i6 & 2) != 0) {
            str2 = glyphPlacement.font;
        }
        if ((i6 & 4) != 0) {
            i = glyphPlacement.row;
        }
        if ((i6 & 8) != 0) {
            i2 = glyphPlacement.column;
        }
        if ((i6 & 16) != 0) {
            i3 = glyphPlacement.firstStroke;
        }
        if ((i6 & 32) != 0) {
            i4 = glyphPlacement.strokeCount;
        }
        if ((i6 & 64) != 0) {
            i5 = glyphPlacement.sourceOffset;
        }
        if ((i6 & 128) != 0) {
            penPoint = glyphPlacement.entryTangent;
        }
        if ((i6 & 256) != 0) {
            penPoint2 = glyphPlacement.exitTangent;
        }
        if ((i6 & 512) != 0) {
            f = glyphPlacement.layoutStart;
        }
        PenPoint penPoint3 = penPoint2;
        Float f2 = f;
        int i7 = i5;
        PenPoint penPoint4 = penPoint;
        int i8 = i3;
        int i9 = i4;
        return glyphPlacement.copy(str, str2, i, i2, i8, i9, i7, penPoint4, penPoint3, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Float getLayoutStart() {
        return this.layoutStart;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFont() {
        return this.font;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRow() {
        return this.row;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getColumn() {
        return this.column;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getFirstStroke() {
        return this.firstStroke;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getStrokeCount() {
        return this.strokeCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getSourceOffset() {
        return this.sourceOffset;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final PenPoint getEntryTangent() {
        return this.entryTangent;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final PenPoint getExitTangent() {
        return this.exitTangent;
    }

    public final GlyphPlacement copy(String text, String font, int row, int column, int firstStroke, int strokeCount, int sourceOffset, PenPoint entryTangent, PenPoint exitTangent, Float layoutStart) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(font, "font");
        return new GlyphPlacement(text, font, row, column, firstStroke, strokeCount, sourceOffset, entryTangent, exitTangent, layoutStart);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlyphPlacement)) {
            return false;
        }
        GlyphPlacement glyphPlacement = (GlyphPlacement) other;
        return Intrinsics.areEqual(this.text, glyphPlacement.text) && Intrinsics.areEqual(this.font, glyphPlacement.font) && this.row == glyphPlacement.row && this.column == glyphPlacement.column && this.firstStroke == glyphPlacement.firstStroke && this.strokeCount == glyphPlacement.strokeCount && this.sourceOffset == glyphPlacement.sourceOffset && Intrinsics.areEqual(this.entryTangent, glyphPlacement.entryTangent) && Intrinsics.areEqual(this.exitTangent, glyphPlacement.exitTangent) && Intrinsics.areEqual((Object) this.layoutStart, (Object) glyphPlacement.layoutStart);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.text.hashCode() * 31) + this.font.hashCode()) * 31) + Integer.hashCode(this.row)) * 31) + Integer.hashCode(this.column)) * 31) + Integer.hashCode(this.firstStroke)) * 31) + Integer.hashCode(this.strokeCount)) * 31) + Integer.hashCode(this.sourceOffset)) * 31;
        PenPoint penPoint = this.entryTangent;
        int iHashCode2 = (iHashCode + (penPoint == null ? 0 : penPoint.hashCode())) * 31;
        PenPoint penPoint2 = this.exitTangent;
        int iHashCode3 = (iHashCode2 + (penPoint2 == null ? 0 : penPoint2.hashCode())) * 31;
        Float f = this.layoutStart;
        return iHashCode3 + (f != null ? f.hashCode() : 0);
    }

    public String toString() {
        return "GlyphPlacement(text=" + this.text + ", font=" + this.font + ", row=" + this.row + ", column=" + this.column + ", firstStroke=" + this.firstStroke + ", strokeCount=" + this.strokeCount + ", sourceOffset=" + this.sourceOffset + ", entryTangent=" + this.entryTangent + ", exitTangent=" + this.exitTangent + ", layoutStart=" + this.layoutStart + ")";
    }

    public GlyphPlacement(String text, String font, int i, int i2, int i3, int i4, int i5, PenPoint penPoint, PenPoint penPoint2, Float f) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(font, "font");
        this.text = text;
        this.font = font;
        this.row = i;
        this.column = i2;
        this.firstStroke = i3;
        this.strokeCount = i4;
        this.sourceOffset = i5;
        this.entryTangent = penPoint;
        this.exitTangent = penPoint2;
        this.layoutStart = f;
    }

    public /* synthetic */ GlyphPlacement(String str, String str2, int i, int i2, int i3, int i4, int i5, PenPoint penPoint, PenPoint penPoint2, Float f, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, i2, i3, i4, (i6 & 64) != 0 ? -1 : i5, (i6 & 128) != 0 ? null : penPoint, (i6 & 256) != 0 ? null : penPoint2, (i6 & 512) != 0 ? null : f);
    }

    public final int getColumn() {
        return this.column;
    }

    public final String getFont() {
        return this.font;
    }

    public final int getRow() {
        return this.row;
    }

    public final String getText() {
        return this.text;
    }

    public final int getFirstStroke() {
        return this.firstStroke;
    }

    public final int getSourceOffset() {
        return this.sourceOffset;
    }

    public final int getStrokeCount() {
        return this.strokeCount;
    }

    public final PenPoint getEntryTangent() {
        return this.entryTangent;
    }

    public final PenPoint getExitTangent() {
        return this.exitTangent;
    }

    public final Float getLayoutStart() {
        return this.layoutStart;
    }
}
