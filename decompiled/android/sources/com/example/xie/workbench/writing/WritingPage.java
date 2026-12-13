package com.example.xie.workbench.writing;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PathDocument.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u0003\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0015\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0\u0003HÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003J\u0015\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\u0097\u0001\u0010*\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\b\b\u0002\u0010\u000e\u001a\u00020\f2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\fHÖ\u0001J\t\u0010/\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00060"}, m444d2 = {"Lcom/example/xie/workbench/writing/WritingPage;", "", "lines", "", "", "strokes", "Lcom/example/xie/workbench/writing/PenStroke;", "glyphs", "Lcom/example/xie/workbench/writing/GlyphPlacement;", "missingCharacters", "validationError", "sourceLines", "", "sourceAnchors", "borderStrokeCount", "writingOrigins", "", "Lcom/example/xie/workbench/writing/PenPoint;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILjava/util/Map;)V", "getLines", "()Ljava/util/List;", "getStrokes", "getGlyphs", "getMissingCharacters", "()Ljava/lang/String;", "getValidationError", "getSourceLines", "getSourceAnchors", "getBorderStrokeCount", "()I", "getWritingOrigins", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class WritingPage {
    public static final int $stable = 8;
    private final int borderStrokeCount;
    private final List<GlyphPlacement> glyphs;
    private final List<String> lines;
    private final String missingCharacters;
    private final List<Integer> sourceAnchors;
    private final List<List<Integer>> sourceLines;
    private final List<PenStroke> strokes;
    private final String validationError;
    private final Map<String, PenPoint> writingOrigins;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WritingPage copy$default(WritingPage writingPage, List list, List list2, List list3, String str, String str2, List list4, List list5, int i, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = writingPage.lines;
        }
        if ((i2 & 2) != 0) {
            list2 = writingPage.strokes;
        }
        if ((i2 & 4) != 0) {
            list3 = writingPage.glyphs;
        }
        if ((i2 & 8) != 0) {
            str = writingPage.missingCharacters;
        }
        if ((i2 & 16) != 0) {
            str2 = writingPage.validationError;
        }
        if ((i2 & 32) != 0) {
            list4 = writingPage.sourceLines;
        }
        if ((i2 & 64) != 0) {
            list5 = writingPage.sourceAnchors;
        }
        if ((i2 & 128) != 0) {
            i = writingPage.borderStrokeCount;
        }
        if ((i2 & 256) != 0) {
            map = writingPage.writingOrigins;
        }
        int i3 = i;
        Map map2 = map;
        List list6 = list4;
        List list7 = list5;
        String str3 = str2;
        List list8 = list3;
        return writingPage.copy(list, list2, list8, str, str3, list6, list7, i3, map2);
    }

    public final List<String> component1() {
        return this.lines;
    }

    public final List<PenStroke> component2() {
        return this.strokes;
    }

    public final List<GlyphPlacement> component3() {
        return this.glyphs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMissingCharacters() {
        return this.missingCharacters;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getValidationError() {
        return this.validationError;
    }

    public final List<List<Integer>> component6() {
        return this.sourceLines;
    }

    public final List<Integer> component7() {
        return this.sourceAnchors;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getBorderStrokeCount() {
        return this.borderStrokeCount;
    }

    public final Map<String, PenPoint> component9() {
        return this.writingOrigins;
    }

    public final WritingPage copy(List<String> lines, List<PenStroke> strokes, List<GlyphPlacement> glyphs, String missingCharacters, String validationError, List<? extends List<Integer>> sourceLines, List<Integer> sourceAnchors, int borderStrokeCount, Map<String, PenPoint> writingOrigins) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        Intrinsics.checkNotNullParameter(strokes, "strokes");
        Intrinsics.checkNotNullParameter(glyphs, "glyphs");
        Intrinsics.checkNotNullParameter(sourceLines, "sourceLines");
        Intrinsics.checkNotNullParameter(sourceAnchors, "sourceAnchors");
        Intrinsics.checkNotNullParameter(writingOrigins, "writingOrigins");
        return new WritingPage(lines, strokes, glyphs, missingCharacters, validationError, sourceLines, sourceAnchors, borderStrokeCount, writingOrigins);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WritingPage)) {
            return false;
        }
        WritingPage writingPage = (WritingPage) other;
        return Intrinsics.areEqual(this.lines, writingPage.lines) && Intrinsics.areEqual(this.strokes, writingPage.strokes) && Intrinsics.areEqual(this.glyphs, writingPage.glyphs) && Intrinsics.areEqual(this.missingCharacters, writingPage.missingCharacters) && Intrinsics.areEqual(this.validationError, writingPage.validationError) && Intrinsics.areEqual(this.sourceLines, writingPage.sourceLines) && Intrinsics.areEqual(this.sourceAnchors, writingPage.sourceAnchors) && this.borderStrokeCount == writingPage.borderStrokeCount && Intrinsics.areEqual(this.writingOrigins, writingPage.writingOrigins);
    }

    public int hashCode() {
        int iHashCode = ((((this.lines.hashCode() * 31) + this.strokes.hashCode()) * 31) + this.glyphs.hashCode()) * 31;
        String str = this.missingCharacters;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.validationError;
        return ((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.sourceLines.hashCode()) * 31) + this.sourceAnchors.hashCode()) * 31) + Integer.hashCode(this.borderStrokeCount)) * 31) + this.writingOrigins.hashCode();
    }

    public String toString() {
        return "WritingPage(lines=" + this.lines + ", strokes=" + this.strokes + ", glyphs=" + this.glyphs + ", missingCharacters=" + this.missingCharacters + ", validationError=" + this.validationError + ", sourceLines=" + this.sourceLines + ", sourceAnchors=" + this.sourceAnchors + ", borderStrokeCount=" + this.borderStrokeCount + ", writingOrigins=" + this.writingOrigins + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WritingPage(List<String> lines, List<PenStroke> strokes, List<GlyphPlacement> glyphs, String str, String str2, List<? extends List<Integer>> sourceLines, List<Integer> sourceAnchors, int i, Map<String, PenPoint> writingOrigins) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        Intrinsics.checkNotNullParameter(strokes, "strokes");
        Intrinsics.checkNotNullParameter(glyphs, "glyphs");
        Intrinsics.checkNotNullParameter(sourceLines, "sourceLines");
        Intrinsics.checkNotNullParameter(sourceAnchors, "sourceAnchors");
        Intrinsics.checkNotNullParameter(writingOrigins, "writingOrigins");
        this.lines = lines;
        this.strokes = strokes;
        this.glyphs = glyphs;
        this.missingCharacters = str;
        this.validationError = str2;
        this.sourceLines = sourceLines;
        this.sourceAnchors = sourceAnchors;
        this.borderStrokeCount = i;
        this.writingOrigins = writingOrigins;
    }

    public final List<GlyphPlacement> getGlyphs() {
        return this.glyphs;
    }

    public final List<String> getLines() {
        return this.lines;
    }

    public final String getMissingCharacters() {
        return this.missingCharacters;
    }

    public final List<PenStroke> getStrokes() {
        return this.strokes;
    }

    public final String getValidationError() {
        return this.validationError;
    }

    public /* synthetic */ WritingPage(List list, List list2, List list3, String str, String str2, List list4, List list5, int i, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list4, (i2 & 64) != 0 ? CollectionsKt.emptyList() : list5, (i2 & 128) != 0 ? 0 : i, (i2 & 256) != 0 ? MapsKt.emptyMap() : map);
    }

    public final List<Integer> getSourceAnchors() {
        return this.sourceAnchors;
    }

    public final List<List<Integer>> getSourceLines() {
        return this.sourceLines;
    }

    public final int getBorderStrokeCount() {
        return this.borderStrokeCount;
    }

    public final Map<String, PenPoint> getWritingOrigins() {
        return this.writingOrigins;
    }
}
