package com.example.xie.workbench.writing;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoteFormatting.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u00100\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\t\u00103\u001a\u00020\u0012HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0092\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00106J\u0013\u00107\u001a\u00020\u00122\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0003HÖ\u0001J\t\u0010:\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b!\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b&\u0010\u001cR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b)\u0010\u001c¨\u0006;"}, m444d2 = {"Lcom/example/xie/workbench/writing/NoteTextStyle;", "", "start", "", "end", "fonts", "", "", "size", "spacing", "", "baseline", "color", "Lcom/example/xie/workbench/writing/NotePenColor;", "alignment", "Lcom/example/xie/workbench/writing/GridAlignment;", "indent", "lineLayout", "", "inkArgb", "<init>", "(IILjava/util/List;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;Lcom/example/xie/workbench/writing/NotePenColor;Lcom/example/xie/workbench/writing/GridAlignment;Ljava/lang/Integer;ZLjava/lang/Integer;)V", "getStart", "()I", "getEnd", "getFonts", "()Ljava/util/List;", "getSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSpacing", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getBaseline", "getColor", "()Lcom/example/xie/workbench/writing/NotePenColor;", "getAlignment", "()Lcom/example/xie/workbench/writing/GridAlignment;", "getIndent", "getLineLayout", "()Z", "getInkArgb", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(IILjava/util/List;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;Lcom/example/xie/workbench/writing/NotePenColor;Lcom/example/xie/workbench/writing/GridAlignment;Ljava/lang/Integer;ZLjava/lang/Integer;)Lcom/example/xie/workbench/writing/NoteTextStyle;", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class NoteTextStyle {
    public static final int $stable = 8;
    private final GridAlignment alignment;
    private final Integer baseline;
    private final NotePenColor color;
    private final int end;
    private final List<String> fonts;
    private final Integer indent;
    private final Integer inkArgb;
    private final boolean lineLayout;
    private final Integer size;
    private final Float spacing;
    private final int start;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NoteTextStyle copy$default(NoteTextStyle noteTextStyle, int i, int i2, List list, Integer num, Float f, Integer num2, NotePenColor notePenColor, GridAlignment gridAlignment, Integer num3, boolean z, Integer num4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = noteTextStyle.start;
        }
        if ((i3 & 2) != 0) {
            i2 = noteTextStyle.end;
        }
        if ((i3 & 4) != 0) {
            list = noteTextStyle.fonts;
        }
        if ((i3 & 8) != 0) {
            num = noteTextStyle.size;
        }
        if ((i3 & 16) != 0) {
            f = noteTextStyle.spacing;
        }
        if ((i3 & 32) != 0) {
            num2 = noteTextStyle.baseline;
        }
        if ((i3 & 64) != 0) {
            notePenColor = noteTextStyle.color;
        }
        if ((i3 & 128) != 0) {
            gridAlignment = noteTextStyle.alignment;
        }
        if ((i3 & 256) != 0) {
            num3 = noteTextStyle.indent;
        }
        if ((i3 & 512) != 0) {
            z = noteTextStyle.lineLayout;
        }
        if ((i3 & 1024) != 0) {
            num4 = noteTextStyle.inkArgb;
        }
        boolean z2 = z;
        Integer num5 = num4;
        GridAlignment gridAlignment2 = gridAlignment;
        Integer num6 = num3;
        Integer num7 = num2;
        NotePenColor notePenColor2 = notePenColor;
        Float f2 = f;
        List list2 = list;
        return noteTextStyle.copy(i, i2, list2, num, f2, num7, notePenColor2, gridAlignment2, num6, z2, num5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getLineLayout() {
        return this.lineLayout;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getInkArgb() {
        return this.inkArgb;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getEnd() {
        return this.end;
    }

    public final List<String> component3() {
        return this.fonts;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getSpacing() {
        return this.spacing;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getBaseline() {
        return this.baseline;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final NotePenColor getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final GridAlignment getAlignment() {
        return this.alignment;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getIndent() {
        return this.indent;
    }

    public final NoteTextStyle copy(int start, int end, List<String> fonts, Integer size, Float spacing, Integer baseline, NotePenColor color, GridAlignment alignment, Integer indent, boolean lineLayout, Integer inkArgb) {
        return new NoteTextStyle(start, end, fonts, size, spacing, baseline, color, alignment, indent, lineLayout, inkArgb);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoteTextStyle)) {
            return false;
        }
        NoteTextStyle noteTextStyle = (NoteTextStyle) other;
        return this.start == noteTextStyle.start && this.end == noteTextStyle.end && Intrinsics.areEqual(this.fonts, noteTextStyle.fonts) && Intrinsics.areEqual(this.size, noteTextStyle.size) && Intrinsics.areEqual((Object) this.spacing, (Object) noteTextStyle.spacing) && Intrinsics.areEqual(this.baseline, noteTextStyle.baseline) && this.color == noteTextStyle.color && this.alignment == noteTextStyle.alignment && Intrinsics.areEqual(this.indent, noteTextStyle.indent) && this.lineLayout == noteTextStyle.lineLayout && Intrinsics.areEqual(this.inkArgb, noteTextStyle.inkArgb);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.start) * 31) + Integer.hashCode(this.end)) * 31;
        List<String> list = this.fonts;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.size;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.spacing;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num2 = this.baseline;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        NotePenColor notePenColor = this.color;
        int iHashCode6 = (iHashCode5 + (notePenColor == null ? 0 : notePenColor.hashCode())) * 31;
        GridAlignment gridAlignment = this.alignment;
        int iHashCode7 = (iHashCode6 + (gridAlignment == null ? 0 : gridAlignment.hashCode())) * 31;
        Integer num3 = this.indent;
        int iHashCode8 = (((iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31) + Boolean.hashCode(this.lineLayout)) * 31;
        Integer num4 = this.inkArgb;
        return iHashCode8 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        return "NoteTextStyle(start=" + this.start + ", end=" + this.end + ", fonts=" + this.fonts + ", size=" + this.size + ", spacing=" + this.spacing + ", baseline=" + this.baseline + ", color=" + this.color + ", alignment=" + this.alignment + ", indent=" + this.indent + ", lineLayout=" + this.lineLayout + ", inkArgb=" + this.inkArgb + ")";
    }

    public NoteTextStyle(int i, int i2, List<String> list, Integer num, Float f, Integer num2, NotePenColor notePenColor, GridAlignment gridAlignment, Integer num3, boolean z, Integer num4) {
        this.start = i;
        this.end = i2;
        this.fonts = list;
        this.size = num;
        this.spacing = f;
        this.baseline = num2;
        this.color = notePenColor;
        this.alignment = gridAlignment;
        this.indent = num3;
        this.lineLayout = z;
        this.inkArgb = num4;
    }

    public /* synthetic */ NoteTextStyle(int i, int i2, List list, Integer num, Float f, Integer num2, NotePenColor notePenColor, GridAlignment gridAlignment, Integer num3, boolean z, Integer num4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i3 & 4) != 0 ? null : list, (i3 & 8) != 0 ? null : num, (i3 & 16) != 0 ? null : f, (i3 & 32) != 0 ? null : num2, (i3 & 64) != 0 ? null : notePenColor, (i3 & 128) != 0 ? null : gridAlignment, (i3 & 256) != 0 ? null : num3, (i3 & 512) != 0 ? false : z, (i3 & 1024) != 0 ? null : num4);
    }

    public final int getEnd() {
        return this.end;
    }

    public final List<String> getFonts() {
        return this.fonts;
    }

    public final Integer getSize() {
        return this.size;
    }

    public final int getStart() {
        return this.start;
    }

    public final Integer getBaseline() {
        return this.baseline;
    }

    public final NotePenColor getColor() {
        return this.color;
    }

    public final Float getSpacing() {
        return this.spacing;
    }

    public final GridAlignment getAlignment() {
        return this.alignment;
    }

    public final Integer getIndent() {
        return this.indent;
    }

    public final Integer getInkArgb() {
        return this.inkArgb;
    }

    public final boolean getLineLayout() {
        return this.lineLayout;
    }
}
