package com.example.xie.workbench.writing;

import com.example.xie.workbench.PageParameters;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.PDTableAttributeObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: NotePaperLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0003\u000e\u000f\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r¨\u0006\u0011"}, m444d2 = {"Lcom/example/xie/workbench/writing/NotePaperLayout;", "", "<init>", "()V", "fit", "", "Lcom/example/xie/workbench/writing/WritingPage;", "pages", "p", "Lcom/example/xie/workbench/PageParameters;", "e", "Lcom/example/xie/workbench/writing/WritingEffects;", "note", "Lcom/example/xie/workbench/writing/NoteFormatting;", "Glyph", PDTableAttributeObject.SCOPE_ROW, "Fragment", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class NotePaperLayout {
    public static final int $stable = 0;
    public static final NotePaperLayout INSTANCE = new NotePaperLayout();

    /* JADX INFO: compiled from: NotePaperLayout.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GridAlignment.values().length];
            try {
                iArr[GridAlignment.Center.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GridAlignment.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: NotePaperLayout.kt */
    @Metadata(m443d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m444d2 = {"Lcom/example/xie/workbench/writing/NotePaperLayout$Glyph;", "", "placement", "Lcom/example/xie/workbench/writing/GlyphPlacement;", "strokes", "", "Lcom/example/xie/workbench/writing/PenStroke;", "<init>", "(Lcom/example/xie/workbench/writing/GlyphPlacement;Ljava/util/List;)V", "getPlacement", "()Lcom/example/xie/workbench/writing/GlyphPlacement;", "getStrokes", "()Ljava/util/List;", "bounds", "Lcom/example/xie/workbench/writing/InkBounds;", "getBounds", "()Lcom/example/xie/workbench/writing/InkBounds;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class Glyph {
        private final InkBounds bounds;
        private final GlyphPlacement placement;
        private final List<PenStroke> strokes;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Glyph copy$default(Glyph glyph, GlyphPlacement glyphPlacement, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                glyphPlacement = glyph.placement;
            }
            if ((i & 2) != 0) {
                list = glyph.strokes;
            }
            return glyph.copy(glyphPlacement, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GlyphPlacement getPlacement() {
            return this.placement;
        }

        public final List<PenStroke> component2() {
            return this.strokes;
        }

        public final Glyph copy(GlyphPlacement placement, List<PenStroke> strokes) {
            Intrinsics.checkNotNullParameter(placement, "placement");
            Intrinsics.checkNotNullParameter(strokes, "strokes");
            return new Glyph(placement, strokes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Glyph)) {
                return false;
            }
            Glyph glyph = (Glyph) other;
            return Intrinsics.areEqual(this.placement, glyph.placement) && Intrinsics.areEqual(this.strokes, glyph.strokes);
        }

        public int hashCode() {
            return (this.placement.hashCode() * 31) + this.strokes.hashCode();
        }

        public String toString() {
            return "Glyph(placement=" + this.placement + ", strokes=" + this.strokes + ")";
        }

        public Glyph(GlyphPlacement placement, List<PenStroke> strokes) {
            Intrinsics.checkNotNullParameter(placement, "placement");
            Intrinsics.checkNotNullParameter(strokes, "strokes");
            this.placement = placement;
            this.strokes = strokes;
            this.bounds = GlyphGeometryKt.bounds(strokes);
        }

        public final GlyphPlacement getPlacement() {
            return this.placement;
        }

        public final List<PenStroke> getStrokes() {
            return this.strokes;
        }

        public final InkBounds getBounds() {
            return this.bounds;
        }
    }

    private NotePaperLayout() {
    }

    /* JADX INFO: compiled from: NotePaperLayout.kt */
    @Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006 "}, m444d2 = {"Lcom/example/xie/workbench/writing/NotePaperLayout$Row;", "", TextBundle.TEXT_ENTRY, "", "sourceRow", "", "glyphs", "", "Lcom/example/xie/workbench/writing/NotePaperLayout$Glyph;", "sources", "anchor", "<init>", "(Ljava/lang/String;ILjava/util/List;Ljava/util/List;I)V", "getText", "()Ljava/lang/String;", "getSourceRow", "()I", "getGlyphs", "()Ljava/util/List;", "getSources", "getAnchor", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class Row {
        private final int anchor;
        private final List<Glyph> glyphs;
        private final int sourceRow;
        private final List<Integer> sources;
        private final String text;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Row copy$default(Row row, String str, int i, List list, List list2, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = row.text;
            }
            if ((i3 & 2) != 0) {
                i = row.sourceRow;
            }
            if ((i3 & 4) != 0) {
                list = row.glyphs;
            }
            if ((i3 & 8) != 0) {
                list2 = row.sources;
            }
            if ((i3 & 16) != 0) {
                i2 = row.anchor;
            }
            int i4 = i2;
            List list3 = list;
            return row.copy(str, i, list3, list2, i4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSourceRow() {
            return this.sourceRow;
        }

        public final List<Glyph> component3() {
            return this.glyphs;
        }

        public final List<Integer> component4() {
            return this.sources;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getAnchor() {
            return this.anchor;
        }

        public final Row copy(String text, int sourceRow, List<Glyph> glyphs, List<Integer> sources, int anchor) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(glyphs, "glyphs");
            Intrinsics.checkNotNullParameter(sources, "sources");
            return new Row(text, sourceRow, glyphs, sources, anchor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Row)) {
                return false;
            }
            Row row = (Row) other;
            return Intrinsics.areEqual(this.text, row.text) && this.sourceRow == row.sourceRow && Intrinsics.areEqual(this.glyphs, row.glyphs) && Intrinsics.areEqual(this.sources, row.sources) && this.anchor == row.anchor;
        }

        public int hashCode() {
            return (((((((this.text.hashCode() * 31) + Integer.hashCode(this.sourceRow)) * 31) + this.glyphs.hashCode()) * 31) + this.sources.hashCode()) * 31) + Integer.hashCode(this.anchor);
        }

        public String toString() {
            return "Row(text=" + this.text + ", sourceRow=" + this.sourceRow + ", glyphs=" + this.glyphs + ", sources=" + this.sources + ", anchor=" + this.anchor + ")";
        }

        public Row(String text, int i, List<Glyph> glyphs, List<Integer> sources, int i2) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(glyphs, "glyphs");
            Intrinsics.checkNotNullParameter(sources, "sources");
            this.text = text;
            this.sourceRow = i;
            this.glyphs = glyphs;
            this.sources = sources;
            this.anchor = i2;
        }

        public final int getAnchor() {
            return this.anchor;
        }

        public final List<Glyph> getGlyphs() {
            return this.glyphs;
        }

        public final int getSourceRow() {
            return this.sourceRow;
        }

        public final List<Integer> getSources() {
            return this.sources;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: NotePaperLayout.kt */
    @Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006 "}, m444d2 = {"Lcom/example/xie/workbench/writing/NotePaperLayout$Fragment;", "", "row", "Lcom/example/xie/workbench/writing/NotePaperLayout$Row;", "start", "", "end", "shift", "", "extraGap", "<init>", "(Lcom/example/xie/workbench/writing/NotePaperLayout$Row;IIFF)V", "getRow", "()Lcom/example/xie/workbench/writing/NotePaperLayout$Row;", "getStart", "()I", "getEnd", "getShift", "()F", "getExtraGap", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class Fragment {
        private final int end;
        private final float extraGap;
        private final Row row;
        private final float shift;
        private final int start;

        public static /* synthetic */ Fragment copy$default(Fragment fragment, Row row, int i, int i2, float f, float f2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                row = fragment.row;
            }
            if ((i3 & 2) != 0) {
                i = fragment.start;
            }
            if ((i3 & 4) != 0) {
                i2 = fragment.end;
            }
            if ((i3 & 8) != 0) {
                f = fragment.shift;
            }
            if ((i3 & 16) != 0) {
                f2 = fragment.extraGap;
            }
            float f3 = f2;
            int i4 = i2;
            return fragment.copy(row, i, i4, f, f3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Row getRow() {
            return this.row;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final float getShift() {
            return this.shift;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final float getExtraGap() {
            return this.extraGap;
        }

        public final Fragment copy(Row row, int start, int end, float shift, float extraGap) {
            Intrinsics.checkNotNullParameter(row, "row");
            return new Fragment(row, start, end, shift, extraGap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Fragment)) {
                return false;
            }
            Fragment fragment = (Fragment) other;
            return Intrinsics.areEqual(this.row, fragment.row) && this.start == fragment.start && this.end == fragment.end && Float.compare(this.shift, fragment.shift) == 0 && Float.compare(this.extraGap, fragment.extraGap) == 0;
        }

        public int hashCode() {
            return (((((((this.row.hashCode() * 31) + Integer.hashCode(this.start)) * 31) + Integer.hashCode(this.end)) * 31) + Float.hashCode(this.shift)) * 31) + Float.hashCode(this.extraGap);
        }

        public String toString() {
            return "Fragment(row=" + this.row + ", start=" + this.start + ", end=" + this.end + ", shift=" + this.shift + ", extraGap=" + this.extraGap + ")";
        }

        public Fragment(Row row, int i, int i2, float f, float f2) {
            Intrinsics.checkNotNullParameter(row, "row");
            this.row = row;
            this.start = i;
            this.end = i2;
            this.shift = f;
            this.extraGap = f2;
        }

        public /* synthetic */ Fragment(Row row, int i, int i2, float f, float f2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(row, i, i2, f, (i3 & 16) != 0 ? 0.0f : f2);
        }

        public final int getEnd() {
            return this.end;
        }

        public final float getExtraGap() {
            return this.extraGap;
        }

        public final Row getRow() {
            return this.row;
        }

        public final float getShift() {
            return this.shift;
        }

        public final int getStart() {
            return this.start;
        }
    }

    public static /* synthetic */ List fit$default(NotePaperLayout notePaperLayout, List list, PageParameters pageParameters, WritingEffects writingEffects, NoteFormatting noteFormatting, int i, Object obj) {
        if ((i & 8) != 0) {
            noteFormatting = new NoteFormatting(null, null, null, 0.0f, 0.0f, 0.0f, null, 127, null);
        }
        return notePaperLayout.fit(list, pageParameters, writingEffects, noteFormatting);
    }

    public final List<WritingPage> fit(List<WritingPage> pages, PageParameters p, WritingEffects e, NoteFormatting note) {
        List<Row> listEmptyList;
        Glyph glyph;
        List<PenStroke> listTransform;
        InkBounds bounds;
        float fStart;
        WritingEffects writingEffects;
        boolean z;
        float fCoerceIn;
        float f;
        boolean z2;
        List<WritingPage> pages2 = pages;
        PageParameters p2 = p;
        Intrinsics.checkNotNullParameter(pages2, "pages");
        Intrinsics.checkNotNullParameter(p2, "p");
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(note, "note");
        List<WritingPage> list = pages2;
        boolean z3 = list instanceof Collection;
        if (!z3 || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((WritingPage) it.next()).getValidationError() != null) {
                    return pages2;
                }
            }
        }
        boolean zAreEqual = Intrinsics.areEqual(p2.getDirection(), "横向");
        boolean z4 = !zAreEqual;
        float height = !zAreEqual ? p2.getHeight() : p2.getWidth();
        if (z3 && list.isEmpty()) {
            return pages2;
        }
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            InkBounds inkBoundsBounds = GlyphGeometryKt.bounds(((WritingPage) it2.next()).getStrokes());
            if (inkBoundsBounds != null && fit$end(z4, inkBoundsBounds) > height) {
                if (!z3 || !list.isEmpty()) {
                    for (WritingPage writingPage : list) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        List<GlyphPlacement> glyphs = writingPage.getGlyphs();
                        if (!(glyphs instanceof Collection) || !glyphs.isEmpty()) {
                            for (GlyphPlacement glyphPlacement : glyphs) {
                                Iterable iterableUntil = RangesKt.until(glyphPlacement.getFirstStroke(), glyphPlacement.getFirstStroke() + glyphPlacement.getStrokeCount());
                                if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
                                    Iterator it3 = iterableUntil.iterator();
                                    while (it3.hasNext()) {
                                        if (!linkedHashSet.add(Integer.valueOf(((IntIterator) it3).nextInt()))) {
                                            return pages2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList = new ArrayList();
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    WritingPage writingPage2 = (WritingPage) it4.next();
                    List<String> lines = writingPage2.getLines();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(lines, 10));
                    int i = 0;
                    for (Object obj : lines) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        String str = (String) obj;
                        List<GlyphPlacement> glyphs2 = writingPage2.getGlyphs();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj2 : glyphs2) {
                            Iterator it5 = it4;
                            if (((GlyphPlacement) obj2).getRow() == i) {
                                arrayList3.add(obj2);
                            }
                            it4 = it5;
                        }
                        Iterator it6 = it4;
                        ArrayList arrayList4 = arrayList3;
                        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                        Iterator it7 = arrayList4.iterator();
                        while (it7.hasNext()) {
                            GlyphPlacement glyphPlacement2 = (GlyphPlacement) it7.next();
                            arrayList5.add(new Glyph(glyphPlacement2, writingPage2.getStrokes().subList(glyphPlacement2.getFirstStroke(), glyphPlacement2.getFirstStroke() + glyphPlacement2.getStrokeCount())));
                            it7 = it7;
                            writingPage2 = writingPage2;
                        }
                        WritingPage writingPage3 = writingPage2;
                        ArrayList arrayList6 = arrayList5;
                        List<List<Integer>> sourceLines = writingPage3.getSourceLines();
                        List<Integer> listEmptyList2 = (i < 0 || i >= sourceLines.size()) ? CollectionsKt.emptyList() : sourceLines.get(i);
                        List<Integer> sourceAnchors = writingPage3.getSourceAnchors();
                        arrayList2.add(new Row(str, i, arrayList6, listEmptyList2, ((i < 0 || i >= sourceAnchors.size()) ? 0 : sourceAnchors.get(i)).intValue()));
                        i = i2;
                        it4 = it6;
                        writingPage2 = writingPage3;
                    }
                    CollectionsKt.addAll(arrayList, arrayList2);
                }
                ArrayList arrayList7 = arrayList;
                boolean z5 = true;
                if (arrayList7.isEmpty()) {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
                ListIterator listIterator = arrayList7.listIterator(arrayList7.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        listEmptyList = CollectionsKt.emptyList();
                        break;
                    }
                    if (!StringsKt.isBlank(((Row) listIterator.previous()).getText())) {
                        listEmptyList = CollectionsKt.take(arrayList7, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                ArrayList arrayList8 = new ArrayList();
                for (Row row : listEmptyList) {
                    if (row.getGlyphs().isEmpty()) {
                        arrayList8.add(new Fragment(row, 0, row.getText().length(), 0.0f, 0.0f, 16, null));
                    } else {
                        List<Glyph> glyphs3 = row.getGlyphs();
                        ArrayList arrayList9 = new ArrayList();
                        Iterator<T> it8 = glyphs3.iterator();
                        while (it8.hasNext()) {
                            InkBounds bounds2 = ((Glyph) it8.next()).getBounds();
                            if (bounds2 != null) {
                                arrayList9.add(bounds2);
                            }
                        }
                        ArrayList arrayList10 = arrayList9;
                        if ((arrayList10 instanceof Collection) && arrayList10.isEmpty()) {
                            f = height;
                            z2 = z5;
                            arrayList8.add(new Fragment(row, 0, row.getText().length(), 0.0f, 0.0f, 16, null));
                        } else {
                            Iterator it9 = arrayList10.iterator();
                            while (true) {
                                if (!it9.hasNext()) {
                                    f = height;
                                    z2 = z5;
                                    arrayList8.add(new Fragment(row, 0, row.getText().length(), 0.0f, 0.0f, 16, null));
                                } else if (fit$end(z4, (InkBounds) it9.next()) > height) {
                                    Ref.IntRef intRef = new Ref.IntRef();
                                    while (true) {
                                        if (intRef.element < row.getText().length()) {
                                            List<Glyph> glyphs4 = row.getGlyphs();
                                            ArrayList arrayList11 = new ArrayList();
                                            for (Object obj3 : glyphs4) {
                                                if (((Glyph) obj3).getPlacement().getColumn() >= intRef.element) {
                                                    arrayList11.add(obj3);
                                                }
                                            }
                                            ArrayList arrayList12 = arrayList11;
                                            if (!arrayList12.isEmpty()) {
                                                ArrayList arrayList13 = arrayList12;
                                                Iterator it10 = arrayList13.iterator();
                                                do {
                                                    if (!it10.hasNext()) {
                                                        bounds = null;
                                                        break;
                                                    }
                                                    bounds = ((Glyph) it10.next()).getBounds();
                                                } while (bounds == null);
                                                if (bounds == null) {
                                                    arrayList8.add(new Fragment(row, intRef.element, row.getText().length(), 0.0f, 0.0f, 16, null));
                                                } else {
                                                    int size = arrayList8.size();
                                                    List<Integer> sources = row.getSources();
                                                    int i3 = intRef.element;
                                                    NoteTextStyle noteTextStyleM327at = note.m327at(((i3 < 0 || i3 >= sources.size()) ? Integer.valueOf(row.getAnchor()) : sources.get(i3)).intValue());
                                                    Float fLineIndent = NotePagination.INSTANCE.lineIndent(p2, noteTextStyleM327at);
                                                    if (zAreEqual) {
                                                        noteTextStyleM327at = noteTextStyleM327at;
                                                        bounds = bounds;
                                                        fStart = NotePagination.INSTANCE.start(p2, size % p2.getRows(), false, e, size, fLineIndent);
                                                        writingEffects = e;
                                                    } else {
                                                        fStart = fLineIndent != null ? fLineIndent.floatValue() : 0.0f;
                                                        writingEffects = e;
                                                    }
                                                    Float layoutStart = ((Glyph) CollectionsKt.first((List) arrayList12)).getPlacement().getLayoutStart();
                                                    float fFloatValue = intRef.element == 0 ? 0.0f : fStart - (layoutStart != null ? layoutStart.floatValue() : fit$start(z4, bounds));
                                                    if (zAreEqual) {
                                                        z = false;
                                                        fCoerceIn = RangesKt.coerceIn(writingEffects.lineSpacing(size, z5), 0.0f, height);
                                                    } else {
                                                        fCoerceIn = 0.0f;
                                                        z = false;
                                                    }
                                                    float f2 = height - fCoerceIn;
                                                    ArrayList arrayList14 = arrayList8;
                                                    f = height;
                                                    boolean z6 = z5;
                                                    Ref.IntRef intRef2 = intRef;
                                                    Integer numFit$lambda$24$breakAt = fit$lambda$24$breakAt(row, intRef2, arrayList12, fFloatValue, f2, z4, false);
                                                    if (numFit$lambda$24$breakAt == null) {
                                                        numFit$lambda$24$breakAt = fit$lambda$24$breakAt(row, intRef2, arrayList12, fFloatValue, f2, z4, true);
                                                    }
                                                    Integer num = numFit$lambda$24$breakAt;
                                                    if (num == null) {
                                                        arrayList14.add(new Fragment(row, intRef2.element, row.getText().length(), fFloatValue, 0.0f, 16, null));
                                                        arrayList8 = arrayList14;
                                                        z2 = z6;
                                                    } else {
                                                        GridAlignment alignment = noteTextStyleM327at.getAlignment();
                                                        if (intRef2.element <= 0 || !noteTextStyleM327at.getLineLayout()) {
                                                            alignment = null;
                                                        }
                                                        ArrayList arrayList15 = new ArrayList();
                                                        for (Object obj4 : arrayList13) {
                                                            if (((Glyph) obj4).getPlacement().getColumn() >= num.intValue()) {
                                                                break;
                                                            }
                                                            arrayList15.add(obj4);
                                                        }
                                                        ArrayList arrayList16 = arrayList15;
                                                        ArrayList arrayList17 = new ArrayList();
                                                        Iterator it11 = arrayList16.iterator();
                                                        while (it11.hasNext()) {
                                                            InkBounds bounds3 = ((Glyph) it11.next()).getBounds();
                                                            if (bounds3 != null) {
                                                                arrayList17.add(bounds3);
                                                            }
                                                        }
                                                        Iterator it12 = arrayList17.iterator();
                                                        if (!it12.hasNext()) {
                                                            throw new NoSuchElementException();
                                                        }
                                                        float fFit$end = fit$end(z4, (InkBounds) it12.next());
                                                        while (it12.hasNext()) {
                                                            fFit$end = Math.max(fFit$end, fit$end(z4, (InkBounds) it12.next()));
                                                        }
                                                        float fCoerceAtLeast = RangesKt.coerceAtLeast(f2 - (fFit$end + fFloatValue), 0.0f);
                                                        int i4 = alignment == null ? -1 : WhenMappings.$EnumSwitchMapping$0[alignment.ordinal()];
                                                        arrayList8 = arrayList14;
                                                        arrayList8.add(new Fragment(row, intRef2.element, num.intValue(), (i4 != 1 ? i4 != 2 ? 0.0f : fCoerceAtLeast : fCoerceAtLeast / 2.0f) + fFloatValue, (alignment != GridAlignment.Justify || arrayList16.size() <= 1) ? 0.0f : fCoerceAtLeast / (arrayList16.size() - 1)));
                                                        intRef2.element = num.intValue();
                                                        intRef = intRef2;
                                                        z5 = true;
                                                        p2 = p;
                                                        height = f;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    p2 = p;
                                }
                            }
                        }
                        p2 = p;
                        z5 = z2;
                        height = f;
                    }
                    f = height;
                    z2 = z5;
                    p2 = p;
                    z5 = z2;
                    height = f;
                }
                List listChunked = CollectionsKt.chunked(arrayList8, p.getRows());
                ArrayList arrayList18 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listChunked, 10));
                Iterator it13 = listChunked.iterator();
                while (it13.hasNext()) {
                    List list2 = (List) it13.next();
                    ArrayList arrayList19 = new ArrayList();
                    ArrayList arrayList20 = new ArrayList();
                    int rows = p.getRows();
                    ArrayList arrayList21 = new ArrayList(rows);
                    for (int i5 = 0; i5 < rows; i5++) {
                        arrayList21.add("");
                    }
                    ArrayList arrayList22 = arrayList21;
                    int rows2 = p.getRows();
                    ArrayList arrayList23 = new ArrayList(rows2);
                    for (int i6 = 0; i6 < rows2; i6++) {
                        arrayList23.add(CollectionsKt.emptyList());
                    }
                    ArrayList arrayList24 = arrayList23;
                    int rows3 = p.getRows();
                    ArrayList arrayList25 = new ArrayList(rows3);
                    for (int i7 = 0; i7 < rows3; i7++) {
                        arrayList25.add(0);
                    }
                    ArrayList arrayList26 = arrayList25;
                    Iterator it14 = list2.iterator();
                    int i8 = 0;
                    while (it14.hasNext()) {
                        Object next = it14.next();
                        int i9 = i8 + 1;
                        if (i8 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Fragment fragment = (Fragment) next;
                        Row row2 = fragment.getRow();
                        Iterator it15 = it13;
                        String strSubstring = row2.getText().substring(fragment.getStart(), fragment.getEnd());
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        arrayList22.set(i8, strSubstring);
                        arrayList24.set(i8, CollectionsKt.take(CollectionsKt.drop(row2.getSources(), fragment.getStart()), fragment.getEnd() - fragment.getStart()));
                        Integer num2 = (Integer) CollectionsKt.firstOrNull((List) arrayList24.get(i8));
                        arrayList26.set(i8, Integer.valueOf(num2 != null ? num2.intValue() : row2.getAnchor()));
                        float sourceRow = (i8 - row2.getSourceRow()) * ((!zAreEqual ? p.getWidth() : p.getHeight()) / p.getRows()) * ((zAreEqual || !Intrinsics.areEqual(p.getDirection(), "竖向右向左")) ? 1.0f : -1.0f);
                        List<Glyph> glyphs5 = row2.getGlyphs();
                        ArrayList arrayList27 = new ArrayList();
                        Iterator it16 = glyphs5.iterator();
                        while (it16.hasNext()) {
                            Object next2 = it16.next();
                            Iterator it17 = it16;
                            int start = fragment.getStart();
                            Iterator it18 = it14;
                            int end = fragment.getEnd();
                            int i10 = i8;
                            int column = ((Glyph) next2).getPlacement().getColumn();
                            if (start <= column && column < end) {
                                arrayList27.add(next2);
                            }
                            it16 = it17;
                            it14 = it18;
                            i8 = i10;
                        }
                        Iterator it19 = it14;
                        int i11 = i8;
                        Iterator it20 = arrayList27.iterator();
                        int i12 = 0;
                        while (it20.hasNext()) {
                            Object next3 = it20.next();
                            int i13 = i12 + 1;
                            if (i12 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            Glyph glyph2 = (Glyph) next3;
                            float shift = fragment.getShift() + (i12 * fragment.getExtraGap());
                            final float f3 = !zAreEqual ? sourceRow : shift;
                            Iterator it21 = it20;
                            final float f4 = !zAreEqual ? shift : sourceRow;
                            int size2 = arrayList19.size();
                            if (f3 == 0.0f && f4 == 0.0f) {
                                listTransform = glyph2.getStrokes();
                                glyph = glyph2;
                            } else {
                                glyph = glyph2;
                                listTransform = GlyphGeometryKt.transform(glyph.getStrokes(), new Function1() { // from class: com.example.xie.workbench.writing.NotePaperLayout$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj5) {
                                        return NotePaperLayout.fit$lambda$34$lambda$31$lambda$30$lambda$29(f3, f4, (PenPoint) obj5);
                                    }
                                });
                            }
                            arrayList19.addAll(listTransform);
                            GlyphPlacement placement = glyph.getPlacement();
                            int column2 = glyph.getPlacement().getColumn() - fragment.getStart();
                            Float layoutStart2 = glyph.getPlacement().getLayoutStart();
                            arrayList20.add(GlyphPlacement.copy$default(placement, null, null, i11, column2, size2, 0, 0, null, null, layoutStart2 != null ? Float.valueOf(layoutStart2.floatValue() + shift) : null, Videoio.CAP_PROP_XI_CC_MATRIX_10, null));
                            it20 = it21;
                            i12 = i13;
                            arrayList22 = arrayList22;
                        }
                        it13 = it15;
                        it14 = it19;
                        i8 = i9;
                    }
                    Iterator it22 = it13;
                    List list3 = CollectionsKt.toList(arrayList22);
                    List list4 = CollectionsKt.toList(arrayList19);
                    ArrayList arrayList28 = arrayList20;
                    List list5 = CollectionsKt.toList(arrayList28);
                    ArrayList arrayList29 = new ArrayList();
                    for (Object obj5 : arrayList28) {
                        if (((GlyphPlacement) obj5).getStrokeCount() == 0) {
                            arrayList29.add(obj5);
                        }
                    }
                    arrayList18.add(new WritingPage(list3, list4, list5, CollectionsKt.joinToString$default(CollectionsKt.distinct(StringsKt.toList(CollectionsKt.joinToString$default(arrayList29, "", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.writing.NotePaperLayout$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            return NotePaperLayout.fit$lambda$34$lambda$33((GlyphPlacement) obj6);
                        }
                    }, 30, null))), "", null, null, 0, null, null, 62, null), null, arrayList24, arrayList26, 0, null, 400, null));
                    it13 = it22;
                }
                ArrayList arrayList30 = arrayList18;
                if (arrayList30.isEmpty()) {
                    arrayList30 = pages;
                }
                return arrayList30;
            }
            pages2 = pages;
            p2 = p;
            height = height;
        }
        return pages;
    }

    private static final float fit$end(boolean z, InkBounds inkBounds) {
        return z ? inkBounds.getBottom() : inkBounds.getRight();
    }

    private static final float fit$start(boolean z, InkBounds inkBounds) {
        return z ? inkBounds.getTop() : inkBounds.getLeft();
    }

    private static final boolean fit$lambda$24$fits(List<Glyph> list, float f, float f2, boolean z, int i) {
        boolean z2 = false;
        for (Glyph glyph : list) {
            if (glyph.getPlacement().getColumn() >= i) {
                break;
            }
            InkBounds bounds = glyph.getBounds();
            if (bounds != null) {
                if (fit$end(z, bounds) + f > f2) {
                    return false;
                }
                z2 = true;
            }
        }
        return z2;
    }

    private static final Integer fit$lambda$24$breakAt(Row row, Ref.IntRef intRef, List<Glyph> list, float f, float f2, boolean z, boolean z2) {
        Object next;
        Iterator it = CollectionsKt.asReversed(NotePagination.INSTANCE.wrapEnds(row.getText(), z2)).iterator();
        while (it.hasNext()) {
            next = it.next();
            int iIntValue = ((Number) next).intValue();
            if (iIntValue > intRef.element && fit$lambda$24$fits(list, f, f2, z, iIntValue)) {
                return (Integer) next;
            }
        }
        next = null;
        return (Integer) next;
    }

    static final PenPoint fit$lambda$34$lambda$31$lambda$30$lambda$29(float f, float f2, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint(it.getX() + f, it.getY() + f2);
    }

    static final CharSequence fit$lambda$34$lambda$33(GlyphPlacement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }
}
