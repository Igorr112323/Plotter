package com.example.xie.workbench.writing;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: NoteFormatting.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00030\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 J\u001c\u0010!\u001a\u00020\u00002\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00032\u0006\u0010$\u001a\u00020\u0004J\u000e\u0010%\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u0004J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003HÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\u001b\u0010,\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00030\u000eHÆ\u0003Jo\u0010-\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00030\u000eHÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020 HÖ\u0001J\t\u00102\u001a\u000203HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R#\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00064"}, m444d2 = {"Lcom/example/xie/workbench/writing/NoteFormatting;", "", "spans", "", "Lcom/example/xie/workbench/writing/NoteTextStyle;", "alignments", "Lcom/example/xie/workbench/writing/GridAlignment;", "formulaMode", "Lcom/example/xie/workbench/writing/NoteFormulaMode;", "normalOffset", "", "superscriptOffset", "subscriptOffset", "glyphs", "", "", "Lcom/example/xie/workbench/writing/PenStroke;", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/example/xie/workbench/writing/NoteFormulaMode;FFFLjava/util/Map;)V", "getSpans", "()Ljava/util/List;", "getAlignments", "getFormulaMode", "()Lcom/example/xie/workbench/writing/NoteFormulaMode;", "getNormalOffset", "()F", "getSuperscriptOffset", "getSubscriptOffset", "getGlyphs", "()Ljava/util/Map;", "at", "index", "", "apply", "ranges", "Lkotlin/ranges/IntRange;", "style", "clearFields", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class NoteFormatting {
    public static final int $stable = 8;
    private final List<GridAlignment> alignments;
    private final NoteFormulaMode formulaMode;
    private final Map<Character, List<PenStroke>> glyphs;
    private final float normalOffset;
    private final List<NoteTextStyle> spans;
    private final float subscriptOffset;
    private final float superscriptOffset;

    public NoteFormatting() {
        this(null, null, null, 0.0f, 0.0f, 0.0f, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NoteFormatting copy$default(NoteFormatting noteFormatting, List list, List list2, NoteFormulaMode noteFormulaMode, float f, float f2, float f3, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            list = noteFormatting.spans;
        }
        if ((i & 2) != 0) {
            list2 = noteFormatting.alignments;
        }
        if ((i & 4) != 0) {
            noteFormulaMode = noteFormatting.formulaMode;
        }
        if ((i & 8) != 0) {
            f = noteFormatting.normalOffset;
        }
        if ((i & 16) != 0) {
            f2 = noteFormatting.superscriptOffset;
        }
        if ((i & 32) != 0) {
            f3 = noteFormatting.subscriptOffset;
        }
        if ((i & 64) != 0) {
            map = noteFormatting.glyphs;
        }
        float f4 = f3;
        Map map2 = map;
        float f5 = f2;
        NoteFormulaMode noteFormulaMode2 = noteFormulaMode;
        return noteFormatting.copy(list, list2, noteFormulaMode2, f, f5, f4, map2);
    }

    public final List<NoteTextStyle> component1() {
        return this.spans;
    }

    public final List<GridAlignment> component2() {
        return this.alignments;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final NoteFormulaMode getFormulaMode() {
        return this.formulaMode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getNormalOffset() {
        return this.normalOffset;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getSuperscriptOffset() {
        return this.superscriptOffset;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getSubscriptOffset() {
        return this.subscriptOffset;
    }

    public final Map<Character, List<PenStroke>> component7() {
        return this.glyphs;
    }

    public final NoteFormatting copy(List<NoteTextStyle> spans, List<? extends GridAlignment> alignments, NoteFormulaMode formulaMode, float normalOffset, float superscriptOffset, float subscriptOffset, Map<Character, ? extends List<PenStroke>> glyphs) {
        Intrinsics.checkNotNullParameter(spans, "spans");
        Intrinsics.checkNotNullParameter(alignments, "alignments");
        Intrinsics.checkNotNullParameter(formulaMode, "formulaMode");
        Intrinsics.checkNotNullParameter(glyphs, "glyphs");
        return new NoteFormatting(spans, alignments, formulaMode, normalOffset, superscriptOffset, subscriptOffset, glyphs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoteFormatting)) {
            return false;
        }
        NoteFormatting noteFormatting = (NoteFormatting) other;
        return Intrinsics.areEqual(this.spans, noteFormatting.spans) && Intrinsics.areEqual(this.alignments, noteFormatting.alignments) && this.formulaMode == noteFormatting.formulaMode && Float.compare(this.normalOffset, noteFormatting.normalOffset) == 0 && Float.compare(this.superscriptOffset, noteFormatting.superscriptOffset) == 0 && Float.compare(this.subscriptOffset, noteFormatting.subscriptOffset) == 0 && Intrinsics.areEqual(this.glyphs, noteFormatting.glyphs);
    }

    public int hashCode() {
        return (((((((((((this.spans.hashCode() * 31) + this.alignments.hashCode()) * 31) + this.formulaMode.hashCode()) * 31) + Float.hashCode(this.normalOffset)) * 31) + Float.hashCode(this.superscriptOffset)) * 31) + Float.hashCode(this.subscriptOffset)) * 31) + this.glyphs.hashCode();
    }

    public String toString() {
        return "NoteFormatting(spans=" + this.spans + ", alignments=" + this.alignments + ", formulaMode=" + this.formulaMode + ", normalOffset=" + this.normalOffset + ", superscriptOffset=" + this.superscriptOffset + ", subscriptOffset=" + this.subscriptOffset + ", glyphs=" + this.glyphs + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NoteFormatting(List<NoteTextStyle> spans, List<? extends GridAlignment> alignments, NoteFormulaMode formulaMode, float f, float f2, float f3, Map<Character, ? extends List<PenStroke>> glyphs) {
        Intrinsics.checkNotNullParameter(spans, "spans");
        Intrinsics.checkNotNullParameter(alignments, "alignments");
        Intrinsics.checkNotNullParameter(formulaMode, "formulaMode");
        Intrinsics.checkNotNullParameter(glyphs, "glyphs");
        this.spans = spans;
        this.alignments = alignments;
        this.formulaMode = formulaMode;
        this.normalOffset = f;
        this.superscriptOffset = f2;
        this.subscriptOffset = f3;
        this.glyphs = glyphs;
    }

    public /* synthetic */ NoteFormatting(List list, List list2, NoteFormulaMode noteFormulaMode, float f, float f2, float f3, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? NoteFormulaMode.Plain : noteFormulaMode, (i & 8) != 0 ? 0.0f : f, (i & 16) != 0 ? 0.0f : f2, (i & 32) != 0 ? 0.0f : f3, (i & 64) != 0 ? MapsKt.emptyMap() : map);
    }

    public final List<GridAlignment> getAlignments() {
        return this.alignments;
    }

    public final List<NoteTextStyle> getSpans() {
        return this.spans;
    }

    public final NoteFormulaMode getFormulaMode() {
        return this.formulaMode;
    }

    public final float getNormalOffset() {
        return this.normalOffset;
    }

    public final float getSubscriptOffset() {
        return this.subscriptOffset;
    }

    public final float getSuperscriptOffset() {
        return this.superscriptOffset;
    }

    public final Map<Character, List<PenStroke>> getGlyphs() {
        return this.glyphs;
    }

    /* JADX INFO: renamed from: at */
    public final NoteTextStyle m327at(int index) {
        NoteTextStyle noteTextStyle = new NoteTextStyle(index, index + 1, null, null, null, null, null, null, null, false, null, 2044, null);
        while (true) {
            NoteTextStyle noteTextStyle2 = noteTextStyle;
            for (NoteTextStyle noteTextStyle3 : this.spans) {
                int start = noteTextStyle3.getStart();
                if (index < noteTextStyle3.getEnd() && start <= index) {
                    List<String> fonts = noteTextStyle3.getFonts();
                    if (fonts == null) {
                        fonts = noteTextStyle2.getFonts();
                    }
                    List<String> list = fonts;
                    Integer size = noteTextStyle3.getSize();
                    if (size == null) {
                        size = noteTextStyle2.getSize();
                    }
                    Integer num = size;
                    Float spacing = noteTextStyle3.getSpacing();
                    if (spacing == null) {
                        spacing = noteTextStyle2.getSpacing();
                    }
                    Float f = spacing;
                    Integer baseline = noteTextStyle3.getBaseline();
                    if (baseline == null) {
                        baseline = noteTextStyle2.getBaseline();
                    }
                    Integer num2 = baseline;
                    NotePenColor color = noteTextStyle3.getColor();
                    if (color == null) {
                        color = noteTextStyle2.getColor();
                    }
                    NotePenColor notePenColor = color;
                    Integer inkArgb = noteTextStyle3.getColor() != null ? noteTextStyle3.getInkArgb() : noteTextStyle2.getInkArgb();
                    GridAlignment alignment = noteTextStyle3.getAlignment();
                    if (alignment == null) {
                        alignment = noteTextStyle2.getAlignment();
                    }
                    GridAlignment gridAlignment = alignment;
                    Integer indent = noteTextStyle3.getIndent();
                    if (indent == null) {
                        indent = noteTextStyle2.getIndent();
                    }
                    noteTextStyle = NoteTextStyle.copy$default(noteTextStyle2, 0, 0, list, num, f, num2, notePenColor, gridAlignment, indent, noteTextStyle3.getIndent() != null ? noteTextStyle3.getLineLayout() : noteTextStyle2.getLineLayout(), inkArgb, 3, null);
                }
            }
            return noteTextStyle2;
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, java.util.List<com.example.xie.workbench.writing.NoteTextStyle>] */
    public final NoteFormatting apply(List<IntRange> ranges, NoteTextStyle style) {
        Intrinsics.checkNotNullParameter(ranges, "ranges");
        NoteTextStyle style2 = style;
        Intrinsics.checkNotNullParameter(style2, "style");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = this.spans;
        Iterator it = ranges.iterator();
        while (it.hasNext()) {
            IntRange intRange = (IntRange) it.next();
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            for (NoteTextStyle noteTextStyle : (Iterable) objectRef.element) {
                if (noteTextStyle.getEnd() <= intRange.getFirst() || noteTextStyle.getStart() > intRange.getLast()) {
                    listCreateListBuilder.add(noteTextStyle);
                } else {
                    if (noteTextStyle.getStart() < intRange.getFirst()) {
                        listCreateListBuilder.add(NoteTextStyle.copy$default(noteTextStyle, 0, intRange.getFirst(), null, null, null, null, null, null, null, false, null, 2045, null));
                    }
                    NoteTextStyle noteTextStyleCopy = noteTextStyle.copy(Math.max(noteTextStyle.getStart(), intRange.getFirst()), Math.min(noteTextStyle.getEnd(), intRange.getLast() + 1), style2.getFonts() != null ? null : noteTextStyle.getFonts(), style2.getSize() != null ? null : noteTextStyle.getSize(), style2.getSpacing() != null ? null : noteTextStyle.getSpacing(), style2.getBaseline() != null ? null : noteTextStyle.getBaseline(), style2.getColor() != null ? null : noteTextStyle.getColor(), style2.getAlignment() != null ? null : noteTextStyle.getAlignment(), style2.getIndent() == null ? noteTextStyle.getIndent() : null, style2.getIndent() == null && noteTextStyle.getLineLayout(), style2.getColor() != null ? null : noteTextStyle.getInkArgb());
                    if (NoteFormattingKt.hasValues(noteTextStyleCopy)) {
                        listCreateListBuilder.add(noteTextStyleCopy);
                    }
                    if (noteTextStyle.getEnd() > intRange.getLast() + 1) {
                        listCreateListBuilder.add(NoteTextStyle.copy$default(noteTextStyle, intRange.getLast() + 1, 0, null, null, null, null, null, null, null, false, null, 2046, null));
                    }
                }
            }
            listCreateListBuilder.add(NoteTextStyle.copy$default(style2, intRange.getFirst(), intRange.getLast() + 1, null, null, null, null, null, null, null, false, null, 2044, null));
            objectRef.element = CollectionsKt.build(listCreateListBuilder);
            it = it;
            style2 = style;
        }
        return copy$default(this, (List) objectRef.element, null, null, 0.0f, 0.0f, 0.0f, null, 126, null);
    }

    public final NoteFormatting clearFields(NoteTextStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        List<NoteTextStyle> list = this.spans;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (NoteTextStyle noteTextStyle : list) {
            arrayList.add(NoteTextStyle.copy$default(noteTextStyle, 0, 0, style.getFonts() != null ? null : noteTextStyle.getFonts(), style.getSize() != null ? null : noteTextStyle.getSize(), style.getSpacing() != null ? null : noteTextStyle.getSpacing(), style.getBaseline() != null ? null : noteTextStyle.getBaseline(), style.getColor() != null ? null : noteTextStyle.getColor(), style.getAlignment() != null ? null : noteTextStyle.getAlignment(), style.getIndent() == null ? noteTextStyle.getIndent() : null, style.getIndent() == null && noteTextStyle.getLineLayout(), style.getColor() != null ? null : noteTextStyle.getInkArgb(), 3, null));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (NoteFormattingKt.hasValues((NoteTextStyle) obj)) {
                arrayList2.add(obj);
            }
        }
        return copy$default(this, arrayList2, null, null, 0.0f, 0.0f, 0.0f, null, 126, null);
    }
}
