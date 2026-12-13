package com.example.xie.workbench.writing;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: CursiveConnector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002'(B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00100\fJ\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J&\u0010\u0015\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0013H\u0002J0\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u000eH\u0002J8\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00172\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002¨\u0006)"}, m444d2 = {"Lcom/example/xie/workbench/writing/CursiveConnector;", "", "<init>", "()V", "apply", "Lcom/example/xie/workbench/writing/WritingPage;", "page", "e", "Lcom/example/xie/workbench/writing/WritingEffects;", "lineOffset", "", "size", "Lkotlin/Function1;", "Lcom/example/xie/workbench/writing/GlyphPlacement;", "", "fontData", "Lcom/example/xie/workbench/writing/GfontData;", "distance", PDPageLabelRange.STYLE_LETTERS_LOWER, "Lcom/example/xie/workbench/writing/PenPoint;", OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "tangent", "points", "", "end", "", "chord", "bezier", OperatorName.CURVE_TO, OperatorName.SET_LINE_DASHPATTERN, "t", "curve", "previous", "Lcom/example/xie/workbench/writing/PenStroke;", "current", "language", "Lcom/example/xie/workbench/writing/CursiveLanguage;", PDPageLabelRange.STYLE_ROMAN_LOWER, "Lcom/example/xie/workbench/writing/DesktopRandom;", "Stroke", "Tracked", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class CursiveConnector {
    public static final int $stable = 0;
    public static final CursiveConnector INSTANCE = new CursiveConnector();

    /* JADX INFO: compiled from: CursiveConnector.kt */
    @Metadata(m443d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m444d2 = {"Lcom/example/xie/workbench/writing/CursiveConnector$Stroke;", "", "stroke", "Lcom/example/xie/workbench/writing/PenStroke;", "owners", "", "", "<init>", "(Lcom/example/xie/workbench/writing/PenStroke;Ljava/util/Set;)V", "getStroke", "()Lcom/example/xie/workbench/writing/PenStroke;", "setStroke", "(Lcom/example/xie/workbench/writing/PenStroke;)V", "getOwners", "()Ljava/util/Set;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final class Stroke {
        private final Set<Integer> owners;
        private PenStroke stroke;

        public Stroke(PenStroke stroke, Set<Integer> owners) {
            Intrinsics.checkNotNullParameter(stroke, "stroke");
            Intrinsics.checkNotNullParameter(owners, "owners");
            this.stroke = stroke;
            this.owners = owners;
        }

        public final Set<Integer> getOwners() {
            return this.owners;
        }

        public final PenStroke getStroke() {
            return this.stroke;
        }

        public final void setStroke(PenStroke penStroke) {
            Intrinsics.checkNotNullParameter(penStroke, "<set-?>");
            this.stroke = penStroke;
        }
    }

    private CursiveConnector() {
    }

    /* JADX INFO: compiled from: CursiveConnector.kt */
    @Metadata(m443d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003Jq\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020,HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012¨\u0006-"}, m444d2 = {"Lcom/example/xie/workbench/writing/CursiveConnector$Tracked;", "", "index", "", "nodes", "", "Lcom/example/xie/workbench/writing/CursiveConnector$Stroke;", "entry", "exit", "exitPointStart", "entryPointEnd", "incomingStart", "bridge", "Lcom/example/xie/workbench/writing/PenPoint;", "lastColumn", "<init>", "(ILjava/util/List;Lcom/example/xie/workbench/writing/CursiveConnector$Stroke;Lcom/example/xie/workbench/writing/CursiveConnector$Stroke;IIILjava/util/List;I)V", "getIndex", "()I", "getNodes", "()Ljava/util/List;", "getEntry", "()Lcom/example/xie/workbench/writing/CursiveConnector$Stroke;", "getExit", "getExitPointStart", "getEntryPointEnd", "getIncomingStart", "getBridge", "getLastColumn", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class Tracked {
        private final List<PenPoint> bridge;
        private final Stroke entry;
        private final int entryPointEnd;
        private final Stroke exit;
        private final int exitPointStart;
        private final int incomingStart;
        private final int index;
        private final int lastColumn;
        private final List<Stroke> nodes;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Tracked copy$default(Tracked tracked, int i, List list, Stroke stroke, Stroke stroke2, int i2, int i3, int i4, List list2, int i5, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                i = tracked.index;
            }
            if ((i6 & 2) != 0) {
                list = tracked.nodes;
            }
            if ((i6 & 4) != 0) {
                stroke = tracked.entry;
            }
            if ((i6 & 8) != 0) {
                stroke2 = tracked.exit;
            }
            if ((i6 & 16) != 0) {
                i2 = tracked.exitPointStart;
            }
            if ((i6 & 32) != 0) {
                i3 = tracked.entryPointEnd;
            }
            if ((i6 & 64) != 0) {
                i4 = tracked.incomingStart;
            }
            if ((i6 & 128) != 0) {
                list2 = tracked.bridge;
            }
            if ((i6 & 256) != 0) {
                i5 = tracked.lastColumn;
            }
            List list3 = list2;
            int i7 = i5;
            int i8 = i3;
            int i9 = i4;
            int i10 = i2;
            Stroke stroke3 = stroke;
            return tracked.copy(i, list, stroke3, stroke2, i10, i8, i9, list3, i7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public final List<Stroke> component2() {
            return this.nodes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Stroke getEntry() {
            return this.entry;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Stroke getExit() {
            return this.exit;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getExitPointStart() {
            return this.exitPointStart;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getEntryPointEnd() {
            return this.entryPointEnd;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getIncomingStart() {
            return this.incomingStart;
        }

        public final List<PenPoint> component8() {
            return this.bridge;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int getLastColumn() {
            return this.lastColumn;
        }

        public final Tracked copy(int index, List<Stroke> nodes, Stroke entry, Stroke exit, int exitPointStart, int entryPointEnd, int incomingStart, List<PenPoint> bridge, int lastColumn) {
            Intrinsics.checkNotNullParameter(nodes, "nodes");
            Intrinsics.checkNotNullParameter(entry, "entry");
            Intrinsics.checkNotNullParameter(exit, "exit");
            return new Tracked(index, nodes, entry, exit, exitPointStart, entryPointEnd, incomingStart, bridge, lastColumn);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Tracked)) {
                return false;
            }
            Tracked tracked = (Tracked) other;
            return this.index == tracked.index && Intrinsics.areEqual(this.nodes, tracked.nodes) && Intrinsics.areEqual(this.entry, tracked.entry) && Intrinsics.areEqual(this.exit, tracked.exit) && this.exitPointStart == tracked.exitPointStart && this.entryPointEnd == tracked.entryPointEnd && this.incomingStart == tracked.incomingStart && Intrinsics.areEqual(this.bridge, tracked.bridge) && this.lastColumn == tracked.lastColumn;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((Integer.hashCode(this.index) * 31) + this.nodes.hashCode()) * 31) + this.entry.hashCode()) * 31) + this.exit.hashCode()) * 31) + Integer.hashCode(this.exitPointStart)) * 31) + Integer.hashCode(this.entryPointEnd)) * 31) + Integer.hashCode(this.incomingStart)) * 31;
            List<PenPoint> list = this.bridge;
            return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.lastColumn);
        }

        public String toString() {
            return "Tracked(index=" + this.index + ", nodes=" + this.nodes + ", entry=" + this.entry + ", exit=" + this.exit + ", exitPointStart=" + this.exitPointStart + ", entryPointEnd=" + this.entryPointEnd + ", incomingStart=" + this.incomingStart + ", bridge=" + this.bridge + ", lastColumn=" + this.lastColumn + ")";
        }

        public Tracked(int i, List<Stroke> nodes, Stroke entry, Stroke exit, int i2, int i3, int i4, List<PenPoint> list, int i5) {
            Intrinsics.checkNotNullParameter(nodes, "nodes");
            Intrinsics.checkNotNullParameter(entry, "entry");
            Intrinsics.checkNotNullParameter(exit, "exit");
            this.index = i;
            this.nodes = nodes;
            this.entry = entry;
            this.exit = exit;
            this.exitPointStart = i2;
            this.entryPointEnd = i3;
            this.incomingStart = i4;
            this.bridge = list;
            this.lastColumn = i5;
        }

        public /* synthetic */ Tracked(int i, List list, Stroke stroke, Stroke stroke2, int i2, int i3, int i4, List list2, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, list, stroke, stroke2, (i6 & 16) != 0 ? 0 : i2, (i6 & 32) != 0 ? Integer.MAX_VALUE : i3, (i6 & 64) != 0 ? 0 : i4, (i6 & 128) != 0 ? null : list2, i5);
        }

        public final Stroke getEntry() {
            return this.entry;
        }

        public final Stroke getExit() {
            return this.exit;
        }

        public final int getIndex() {
            return this.index;
        }

        public final List<Stroke> getNodes() {
            return this.nodes;
        }

        public final int getEntryPointEnd() {
            return this.entryPointEnd;
        }

        public final int getExitPointStart() {
            return this.exitPointStart;
        }

        public final int getIncomingStart() {
            return this.incomingStart;
        }

        public final List<PenPoint> getBridge() {
            return this.bridge;
        }

        public final int getLastColumn() {
            return this.lastColumn;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WritingPage apply$default(CursiveConnector cursiveConnector, WritingPage writingPage, WritingEffects writingEffects, int i, Function1 function1, Function1 function2, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            function2 = new Function1() { // from class: com.example.xie.workbench.writing.CursiveConnector.apply.1
                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(GlyphPlacement it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return null;
                }
            };
        }
        return cursiveConnector.apply(writingPage, writingEffects, i, function1, function2);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:128:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:129:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:132:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:133:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:136:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:137:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:139:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:140:0x04db  */
    /* JADX WARN: Code duplicated, block: B:145:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:148:0x050d  */
    /* JADX WARN: Code duplicated, block: B:149:0x0510  */
    /* JADX WARN: Code duplicated, block: B:51:0x018f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0191  */
    /* JADX WARN: Code duplicated, block: B:53:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:56:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:58:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x023d  */
    /* JADX WARN: Multi-variable type inference failed */
    public final WritingPage apply(WritingPage page, WritingEffects e, int lineOffset, Function1<? super GlyphPlacement, Float> size, Function1<? super GlyphPlacement, GfontData> fontData) {
        CursiveLanguage cursiveLanguageLanguage;
        CursiveSetting cursiveSetting;
        GlyphPlacement glyphPlacement;
        int i;
        List<PenPoint> list;
        int i2;
        Stroke stroke;
        int lastIndex;
        List listDrop;
        Stroke stroke2;
        Stroke stroke3;
        int lastIndex2;
        int i3;
        int i4;
        UserCursiveProfile cursiveProfile;
        Stroke stroke4;
        float f;
        List<PenPoint> listCurve;
        WritingPage page2 = page;
        WritingEffects e2 = e;
        Intrinsics.checkNotNullParameter(page2, "page");
        Intrinsics.checkNotNullParameter(e2, "e");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(fontData, "fontData");
        EnumEntries<CursiveLanguage> entries = CursiveLanguage.getEntries();
        if ((entries instanceof Collection) && entries.isEmpty()) {
            return page2;
        }
        Iterator<CursiveLanguage> it = entries.iterator();
        while (it.hasNext()) {
            CursiveSetting cursiveSetting2 = it.next().setting(e2);
            if (cursiveSetting2.getEnabled() && cursiveSetting2.getFrequency() > 0) {
                ArrayList arrayList = new ArrayList();
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                Tracked tracked = null;
                for (Object obj : page2.getGlyphs()) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    GlyphPlacement glyphPlacement2 = (GlyphPlacement) obj;
                    List<PenStroke> listSubList = page2.getStrokes().subList(glyphPlacement2.getFirstStroke(), glyphPlacement2.getFirstStroke() + glyphPlacement2.getStrokeCount());
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSubList, 10));
                    for (PenStroke penStroke : listSubList) {
                        Integer[] numArr = new Integer[1];
                        numArr[i5] = Integer.valueOf(i7);
                        arrayList2.add(new Stroke(penStroke, SetsKt.mutableSetOf(numArr)));
                    }
                    ArrayList arrayList3 = arrayList2;
                    GlyphPlacement glyphPlacement3 = tracked != null ? page2.getGlyphs().get(tracked.getIndex()) : null;
                    Stroke stroke5 = (Stroke) CollectionsKt.firstOrNull((List) arrayList3);
                    PenStroke stroke6 = stroke5 != null ? stroke5.getStroke() : null;
                    int i9 = (glyphPlacement3 != null && glyphPlacement3.getRow() == glyphPlacement2.getRow() && glyphPlacement2.getColumn() == tracked.getLastColumn() + 1 && stroke6 != null && tracked.getExit().getStroke().getColor() == stroke6.getColor() && Intrinsics.areEqual(tracked.getExit().getStroke().getInkArgb(), stroke6.getInkArgb())) ? 1 : i5;
                    char cCharAt = glyphPlacement2.getText().charAt(i5);
                    if (arrayList3.isEmpty()) {
                        i = i5;
                        tracked = null;
                    } else if (i9 != 0) {
                        CursiveRules cursiveRules = CursiveRules.INSTANCE;
                        Intrinsics.checkNotNull(glyphPlacement3);
                        if (cursiveRules.markOf(glyphPlacement3.getText().charAt(i5), cCharAt)) {
                            arrayList.addAll(arrayList3);
                            Intrinsics.checkNotNull(tracked);
                            tracked = Tracked.copy$default(tracked, 0, CollectionsKt.plus((Collection) tracked.getNodes(), (Iterable) arrayList3), null, null, 0, 0, 0, null, glyphPlacement2.getColumn(), 253, null);
                            i = i5;
                        } else {
                            if (i9 != 0) {
                                CursiveRules cursiveRules2 = CursiveRules.INSTANCE;
                                String str = page2.getLines().get(glyphPlacement2.getRow());
                                Intrinsics.checkNotNull(glyphPlacement3);
                                cursiveLanguageLanguage = cursiveRules2.language(str, glyphPlacement3.getColumn(), glyphPlacement2.getColumn());
                            } else {
                                cursiveLanguageLanguage = null;
                            }
                            if (cursiveLanguageLanguage != null) {
                                cursiveSetting = cursiveLanguageLanguage.setting(e2);
                            } else {
                                cursiveSetting = null;
                            }
                            if (cursiveLanguageLanguage != null) {
                                Intrinsics.checkNotNull(cursiveSetting);
                                if (cursiveSetting.getEnabled() || cursiveSetting.getFrequency() <= 0 || tracked == null) {
                                    glyphPlacement = glyphPlacement2;
                                    i = i5;
                                } else {
                                    int salt = ((((cursiveLanguageLanguage.getSalt() * 397) + glyphPlacement2.getRow()) * 397) + tracked.getLastColumn()) * 397;
                                    Intrinsics.checkNotNull(glyphPlacement3);
                                    int iCharAt = cCharAt + ((salt + glyphPlacement3.getText().charAt(i5)) * 397);
                                    DesktopRandom desktopRandom = new DesktopRandom(e2.effectSeed(iCharAt));
                                    float fMax = Math.max(0.1f, (size.invoke(glyphPlacement3).floatValue() + size.invoke(glyphPlacement2).floatValue()) * 0.5f);
                                    GfontData gfontDataInvoke = fontData.invoke(glyphPlacement3);
                                    GfontData gfontDataInvoke2 = fontData.invoke(glyphPlacement2);
                                    i = i5;
                                    if (gfontDataInvoke == null || (cursiveProfile = gfontDataInvoke.getCursiveProfile()) == null) {
                                        cursiveProfile = null;
                                    } else if (cursiveProfile != (gfontDataInvoke2 != null ? gfontDataInvoke2.getCursiveProfile() : null)) {
                                        cursiveProfile = null;
                                    }
                                    String str2 = glyphPlacement3.getText() + glyphPlacement2.getText();
                                    if ((cursiveLanguageLanguage != CursiveLanguage.Chinese || e2.getChineseCursiveStyle() != ChineseCursiveConnectionStyle.Auto || cursiveProfile == null || cursiveProfile.shouldConnect(str2, e2.effectSeed(iCharAt))) && (cursiveSetting.getFrequency() >= 100 || desktopRandom.next(100) < cursiveSetting.getFrequency())) {
                                        Stroke exit = tracked.getExit();
                                        PenStroke stroke7 = exit.getStroke();
                                        PenStroke stroke8 = ((Stroke) CollectionsKt.first((List) arrayList3)).getStroke();
                                        if (cursiveLanguageLanguage == CursiveLanguage.Chinese) {
                                            List listPlus = CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList3);
                                            ChineseJoinPlanner.Trace trace = new ChineseJoinPlanner.Trace(arrayList.indexOf(tracked.getEntry()), arrayList.size(), arrayList.indexOf(tracked.getEntry()), arrayList.indexOf(tracked.getExit()), tracked.getExitPointStart(), tracked.getEntryPointEnd(), tracked.getIncomingStart(), tracked.getBridge(), (gfontDataInvoke == null || gfontDataInvoke.getNative() || e2.getPathMode() != TextGlyphPathMode.Outline) ? i : 1, glyphPlacement3.getExitTangent(), null, 1024, null);
                                            ChineseJoinPlanner.Trace trace2 = new ChineseJoinPlanner.Trace(arrayList.size(), listPlus.size(), arrayList.size(), CollectionsKt.getLastIndex(listPlus), 0, 0, 0, null, (gfontDataInvoke2 == null || gfontDataInvoke2.getNative() || e2.getPathMode() != TextGlyphPathMode.Outline) ? i : 1, null, glyphPlacement2.getEntryTangent(), 752, null);
                                            ChineseJoinPlanner chineseJoinPlanner = ChineseJoinPlanner.INSTANCE;
                                            List list2 = listPlus;
                                            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                                            Iterator it2 = list2.iterator();
                                            while (it2.hasNext()) {
                                                arrayList4.add(((Stroke) it2.next()).getStroke());
                                            }
                                            ArrayList arrayList5 = arrayList4;
                                            glyphPlacement = glyphPlacement2;
                                            stroke4 = exit;
                                            UserCursiveProfile userCursiveProfile = cursiveProfile;
                                            f = fMax;
                                            i2 = 1;
                                            ChineseJoinPlanner.Plan plan = chineseJoinPlanner.plan(arrayList5, trace, trace2, f, iCharAt, e2, userCursiveProfile, str2);
                                            if (plan != null) {
                                                stroke7 = plan.getPrevious();
                                                stroke8 = plan.getCurrent();
                                                listCurve = plan.getConnector();
                                            } else {
                                                listCurve = null;
                                            }
                                        } else {
                                            stroke4 = exit;
                                            glyphPlacement = glyphPlacement2;
                                            f = fMax;
                                            i2 = 1;
                                            listCurve = INSTANCE.curve(stroke7, stroke8, fMax, cursiveLanguageLanguage, desktopRandom);
                                        }
                                        if (listCurve != null) {
                                            if (CollectionsKt.lastOrNull((List) arrayList) == stroke4) {
                                                stroke = stroke4;
                                            } else if (tracked.getEntry() != stroke4) {
                                                arrayList.remove(stroke4);
                                                arrayList.add(stroke4);
                                                stroke = stroke4;
                                            } else {
                                                List<PenPoint> points = stroke7.getPoints();
                                                PenPoint penPoint = (PenPoint) CollectionsKt.last((List) points);
                                                PenPoint penPoint2 = points.get(CollectionsKt.getLastIndex(points) - i2);
                                                float fMin = Math.min(1.0f, Math.max(0.02f, 0.06f * f) / Math.max(1.0E-4f, INSTANCE.distance(penPoint2, penPoint)));
                                                PenStroke stroke9 = stroke4.getStroke();
                                                PenPoint[] penPointArr = new PenPoint[2];
                                                penPointArr[i] = new PenPoint(penPoint.getX() + ((penPoint2.getX() - penPoint.getX()) * fMin), penPoint.getY() + ((penPoint2.getY() - penPoint.getY()) * fMin));
                                                penPointArr[i2] = penPoint;
                                                PenStroke penStrokeCopy$default = PenStroke.copy$default(stroke9, CollectionsKt.listOf((Object[]) penPointArr), null, null, 0, 14, null);
                                                Integer[] numArr2 = new Integer[i2];
                                                numArr2[i] = Integer.valueOf(tracked.getIndex());
                                                stroke = new Stroke(penStrokeCopy$default, SetsKt.mutableSetOf(numArr2));
                                                arrayList.add(stroke);
                                            }
                                            if (stroke != stroke4) {
                                                stroke7 = stroke.getStroke();
                                            }
                                            lastIndex = CollectionsKt.getLastIndex(stroke7.getPoints());
                                            stroke.setStroke(PenStroke.copy$default(stroke4.getStroke(), CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) stroke7.getPoints(), (Iterable) CollectionsKt.drop(listCurve, i2)), (Iterable) CollectionsKt.drop(stroke8.getPoints(), i2)), null, null, stroke4.getStroke().getSvipFeatures() | stroke8.getSvipFeatures() | 1, 6, null));
                                            stroke.getOwners().add(Integer.valueOf(i7));
                                            list = listCurve;
                                            i6 = i2;
                                        } else {
                                            list = listCurve;
                                            lastIndex = i;
                                            stroke = null;
                                        }
                                    } else {
                                        glyphPlacement = glyphPlacement2;
                                    }
                                }
                                i2 = 1;
                                lastIndex = i;
                                stroke = null;
                                list = null;
                            } else {
                                glyphPlacement = glyphPlacement2;
                                i = i5;
                                i2 = 1;
                                lastIndex = i;
                                stroke = null;
                                list = null;
                            }
                            if (stroke == null) {
                                listDrop = arrayList3;
                            } else {
                                listDrop = CollectionsKt.drop(arrayList3, i2);
                            }
                            arrayList.addAll(listDrop);
                            if (stroke == null) {
                                stroke2 = (Stroke) CollectionsKt.first((List) arrayList3);
                            } else {
                                stroke2 = stroke;
                            }
                            if (arrayList3.size() == i2) {
                                stroke3 = stroke2;
                            } else {
                                stroke3 = (Stroke) CollectionsKt.last((List) arrayList3);
                            }
                            if (list == null) {
                                lastIndex2 = i;
                            } else {
                                lastIndex2 = CollectionsKt.getLastIndex(list) + lastIndex;
                            }
                            List listPlus2 = CollectionsKt.plus((Collection) CollectionsKt.listOf(stroke2), (Iterable) CollectionsKt.drop(arrayList3, i2));
                            if (stroke3 == stroke2 || stroke == null) {
                                i3 = i;
                            } else {
                                i3 = lastIndex2;
                            }
                            int lastIndex3 = CollectionsKt.getLastIndex(stroke2.getStroke().getPoints());
                            if (stroke != null) {
                                i4 = lastIndex;
                            } else {
                                i4 = i;
                            }
                            tracked = new Tracked(i7, listPlus2, stroke2, stroke3, i3, lastIndex3, i4, list, glyphPlacement.getColumn());
                        }
                    } else {
                        if (i9 != 0) {
                            CursiveRules cursiveRules3 = CursiveRules.INSTANCE;
                            String str3 = page2.getLines().get(glyphPlacement2.getRow());
                            Intrinsics.checkNotNull(glyphPlacement3);
                            cursiveLanguageLanguage = cursiveRules3.language(str3, glyphPlacement3.getColumn(), glyphPlacement2.getColumn());
                        } else {
                            cursiveLanguageLanguage = null;
                        }
                        if (cursiveLanguageLanguage != null) {
                            cursiveSetting = cursiveLanguageLanguage.setting(e2);
                        } else {
                            cursiveSetting = null;
                        }
                        if (cursiveLanguageLanguage != null) {
                            Intrinsics.checkNotNull(cursiveSetting);
                            if (cursiveSetting.getEnabled()) {
                                glyphPlacement = glyphPlacement2;
                                i = i5;
                                i2 = 1;
                                lastIndex = i;
                                stroke = null;
                                list = null;
                            } else {
                                glyphPlacement = glyphPlacement2;
                                i = i5;
                                i2 = 1;
                                lastIndex = i;
                                stroke = null;
                                list = null;
                            }
                        } else {
                            glyphPlacement = glyphPlacement2;
                            i = i5;
                            i2 = 1;
                            lastIndex = i;
                            stroke = null;
                            list = null;
                        }
                        if (stroke == null) {
                            listDrop = arrayList3;
                        } else {
                            listDrop = CollectionsKt.drop(arrayList3, i2);
                        }
                        arrayList.addAll(listDrop);
                        if (stroke == null) {
                            stroke2 = (Stroke) CollectionsKt.first((List) arrayList3);
                        } else {
                            stroke2 = stroke;
                        }
                        if (arrayList3.size() == i2) {
                            stroke3 = stroke2;
                        } else {
                            stroke3 = (Stroke) CollectionsKt.last((List) arrayList3);
                        }
                        if (list == null) {
                            lastIndex2 = i;
                        } else {
                            lastIndex2 = CollectionsKt.getLastIndex(list) + lastIndex;
                        }
                        List listPlus3 = CollectionsKt.plus((Collection) CollectionsKt.listOf(stroke2), (Iterable) CollectionsKt.drop(arrayList3, i2));
                        if (stroke3 == stroke2) {
                            i3 = i;
                        } else {
                            i3 = i;
                        }
                        int lastIndex4 = CollectionsKt.getLastIndex(stroke2.getStroke().getPoints());
                        if (stroke != null) {
                            i4 = lastIndex;
                        } else {
                            i4 = i;
                        }
                        tracked = new Tracked(i7, listPlus3, stroke2, stroke3, i3, lastIndex4, i4, list, glyphPlacement.getColumn());
                    }
                    page2 = page;
                    e2 = e;
                    i5 = i;
                    i7 = i8;
                }
                int i10 = i5;
                if (i6 == 0) {
                    return page;
                }
                List<GlyphPlacement> glyphs = page.getGlyphs();
                ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(glyphs, 10));
                int i11 = i10;
                for (Object obj2 : glyphs) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    GlyphPlacement glyphPlacement4 = (GlyphPlacement) obj2;
                    IntRange indices = CollectionsKt.getIndices(arrayList);
                    ArrayList arrayList7 = new ArrayList();
                    for (Integer num : indices) {
                        if (((Stroke) arrayList.get(num.intValue())).getOwners().contains(Integer.valueOf(i11))) {
                            arrayList7.add(num);
                        }
                    }
                    ArrayList arrayList8 = arrayList7;
                    Iterator it3 = arrayList.iterator();
                    int i13 = i10;
                    while (true) {
                        if (!it3.hasNext()) {
                            i13 = -1;
                            break;
                        }
                        Set<Integer> owners = ((Stroke) it3.next()).getOwners();
                        if (!(owners instanceof Collection) || !owners.isEmpty()) {
                            Iterator<T> it4 = owners.iterator();
                            while (it4.hasNext()) {
                                if (((Number) it4.next()).intValue() > i11) {
                                    break;
                                }
                            }
                        }
                        i13++;
                    }
                    Integer numValueOf = Integer.valueOf(i13);
                    if (numValueOf.intValue() < 0) {
                        numValueOf = null;
                    }
                    int iIntValue = numValueOf != null ? numValueOf.intValue() : arrayList.size();
                    Integer num2 = (Integer) CollectionsKt.firstOrNull((List) arrayList8);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    }
                    arrayList6.add(GlyphPlacement.copy$default(glyphPlacement4, null, null, 0, 0, iIntValue, arrayList8.isEmpty() ? i10 : (((Number) CollectionsKt.last((List) arrayList8)).intValue() - ((Number) CollectionsKt.first((List) arrayList8)).intValue()) + 1, 0, null, null, null, 975, null));
                    i11 = i12;
                }
                ArrayList arrayList9 = arrayList6;
                ArrayList arrayList10 = arrayList;
                ArrayList arrayList11 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList10, 10));
                Iterator it5 = arrayList10.iterator();
                while (it5.hasNext()) {
                    arrayList11.add(((Stroke) it5.next()).getStroke());
                }
                return WritingPage.copy$default(page, null, arrayList11, arrayList9, null, null, null, null, 0, null, 505, null);
            }
            page2 = page;
            e2 = e;
        }
        return page;
    }

    private final float distance(PenPoint a, PenPoint b) {
        return (float) Math.hypot(b.getX() - a.getX(), b.getY() - a.getY());
    }

    private final PenPoint tangent(List<PenPoint> points, boolean end, PenPoint chord) {
        float x;
        float x2;
        PenPoint penPoint = (PenPoint) (end ? CollectionsKt.last((List) points) : CollectionsKt.first((List) points));
        for (PenPoint penPoint2 : end ? CollectionsKt.asReversed(CollectionsKt.dropLast(points, 1)) : CollectionsKt.drop(points, 1)) {
            if (end) {
                x = penPoint.getX();
                x2 = penPoint2.getX();
            } else {
                x = penPoint2.getX();
                x2 = penPoint.getX();
            }
            float f = x - x2;
            float y = end ? penPoint.getY() - penPoint2.getY() : penPoint2.getY() - penPoint.getY();
            float fHypot = (float) Math.hypot(f, y);
            if (fHypot > 1.0E-4f) {
                return new PenPoint(f / fHypot, y / fHypot);
            }
        }
        return chord;
    }

    private final PenPoint bezier(PenPoint a, PenPoint b, PenPoint c, PenPoint d, float t) {
        float f = 1.0f - t;
        float f2 = f * f * f;
        float f3 = 3.0f * f;
        float f4 = f * f3 * t;
        float f5 = f3 * t * t;
        float f6 = t * t * t;
        return new PenPoint((a.getX() * f2) + (b.getX() * f4) + (c.getX() * f5) + (d.getX() * f6), (f2 * a.getY()) + (f4 * b.getY()) + (f5 * c.getY()) + (f6 * d.getY()));
    }

    private final List<PenPoint> curve(PenStroke previous, PenStroke current, float size, CursiveLanguage language, DesktopRandom r) {
        PenPoint penPoint = (PenPoint) CollectionsKt.last((List) previous.getPoints());
        PenPoint penPoint2 = (PenPoint) CollectionsKt.first((List) current.getPoints());
        float x = penPoint2.getX() - penPoint.getX();
        float y = penPoint2.getY() - penPoint.getY();
        float fDistance = distance(penPoint, penPoint2);
        if (fDistance >= 0.015f) {
            if (fDistance <= (CollectionsKt.listOf((Object[]) new CursiveLanguage[]{CursiveLanguage.Japanese, CursiveLanguage.Korean}).contains(language) ? 2.35f : 2.4f) * size) {
                float f = -size;
                if (x >= 0.28f * f) {
                    if (language == CursiveLanguage.Chinese) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    if (CollectionsKt.listOf((Object[]) new CursiveLanguage[]{CursiveLanguage.Japanese, CursiveLanguage.Korean}).contains(language)) {
                        float fMin = Math.min(0.1f * size, Math.max(size * 0.018f, 0.075f * fDistance)) * ((((float) r.nextDouble()) * 0.46f) + 0.72f) * (r.next(2) == 0 ? -1 : 1);
                        float f2 = (y / fDistance) * fMin;
                        float f3 = (x / fDistance) * fMin;
                        PenPoint penPoint3 = new PenPoint((penPoint.getX() + (x * 0.34f)) - f2, penPoint.getY() + (0.34f * y) + f3);
                        PenPoint penPoint4 = new PenPoint((penPoint.getX() + (x * 0.7f)) - f2, penPoint.getY() + (y * 0.7f) + f3);
                        IntRange intRange = new IntRange(0, 12);
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
                        Iterator<Integer> it = intRange.iterator();
                        while (it.hasNext()) {
                            arrayList.add(INSTANCE.bezier(penPoint, penPoint3, penPoint4, penPoint2, ((IntIterator) it).nextInt() / 12.0f));
                        }
                        return arrayList;
                    }
                    if (x < f * 0.18f) {
                        return null;
                    }
                    float fMin2 = Math.min(penPoint.getY(), penPoint2.getY()) - (Math.min(0.13f * size, Math.max(size * 0.025f, fDistance * 0.16f)) * ((((float) r.nextDouble()) * 0.36f) + 0.82f));
                    PenPoint penPoint5 = new PenPoint(penPoint.getX() + (0.34f * x), penPoint.getY() + ((fMin2 - penPoint.getY()) * 0.88f));
                    PenPoint penPoint6 = new PenPoint(penPoint.getX() + (x * 0.7f), penPoint2.getY() + ((fMin2 - penPoint2.getY()) * 0.88f));
                    IntRange intRange2 = new IntRange(0, 10);
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange2, 10));
                    Iterator<Integer> it2 = intRange2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(INSTANCE.bezier(penPoint, penPoint5, penPoint6, penPoint2, ((IntIterator) it2).nextInt() / 10.0f));
                    }
                    return arrayList2;
                }
            }
        }
        return null;
    }
}
