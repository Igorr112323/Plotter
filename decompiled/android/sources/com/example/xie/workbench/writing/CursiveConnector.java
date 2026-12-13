package com.example.xie.workbench.writing;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: CursiveConnector.kt */
@Metadata(m443d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002'(B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00100\fJ\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J&\u0010\u0015\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0013H\u0002J0\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u000eH\u0002J8\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00172\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002¨\u0006)"}, m444d2 = {"Lcom/example/xie/workbench/writing/CursiveConnector;", "", "<init>", "()V", "apply", "Lcom/example/xie/workbench/writing/WritingPage;", "page", "e", "Lcom/example/xie/workbench/writing/WritingEffects;", "lineOffset", "", "size", "Lkotlin/Function1;", "Lcom/example/xie/workbench/writing/GlyphPlacement;", "", "fontData", "Lcom/example/xie/workbench/writing/GfontData;", "distance", PDPageLabelRange.STYLE_LETTERS_LOWER, "Lcom/example/xie/workbench/writing/PenPoint;", OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "tangent", "points", "", "end", "", "chord", "bezier", OperatorName.CURVE_TO, OperatorName.SET_LINE_DASHPATTERN, "t", "curve", "previous", "Lcom/example/xie/workbench/writing/PenStroke;", "current", "language", "Lcom/example/xie/workbench/writing/CursiveLanguage;", PDPageLabelRange.STYLE_ROMAN_LOWER, "Lcom/example/xie/workbench/writing/DesktopRandom;", "Stroke", "Tracked", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class CursiveConnector {
    public static final int $stable = 0;
    public static final CursiveConnector INSTANCE = new CursiveConnector();

    /* compiled from: CursiveConnector.kt */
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

    /* compiled from: CursiveConnector.kt */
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

        /* renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public final List<Stroke> component2() {
            return this.nodes;
        }

        /* renamed from: component3, reason: from getter */
        public final Stroke getEntry() {
            return this.entry;
        }

        /* renamed from: component4, reason: from getter */
        public final Stroke getExit() {
            return this.exit;
        }

        /* renamed from: component5, reason: from getter */
        public final int getExitPointStart() {
            return this.exitPointStart;
        }

        /* renamed from: component6, reason: from getter */
        public final int getEntryPointEnd() {
            return this.entryPointEnd;
        }

        /* renamed from: component7, reason: from getter */
        public final int getIncomingStart() {
            return this.incomingStart;
        }

        public final List<PenPoint> component8() {
            return this.bridge;
        }

        /* renamed from: component9, reason: from getter */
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
            int hashCode = ((((((((((((Integer.hashCode(this.index) * 31) + this.nodes.hashCode()) * 31) + this.entry.hashCode()) * 31) + this.exit.hashCode()) * 31) + Integer.hashCode(this.exitPointStart)) * 31) + Integer.hashCode(this.entryPointEnd)) * 31) + Integer.hashCode(this.incomingStart)) * 31;
            List<PenPoint> list = this.bridge;
            return ((hashCode + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.lastColumn);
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

    public static /* synthetic */ WritingPage apply$default(CursiveConnector cursiveConnector, WritingPage writingPage, WritingEffects writingEffects, int i, Function1 function1, Function1 function12, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            function12 = new Function1() { // from class: com.example.xie.workbench.writing.CursiveConnector$apply$1
                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(GlyphPlacement it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return null;
                }
            };
        }
        return cursiveConnector.apply(writingPage, writingEffects, i, function1, function12);
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x023a, code lost:
    
        if (r15 == (r14 != null ? r14.getCursiveProfile() : null)) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x04f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0510  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.example.xie.workbench.writing.WritingPage apply(com.example.xie.workbench.writing.WritingPage r48, com.example.xie.workbench.writing.WritingEffects r49, int r50, kotlin.jvm.functions.Function1<? super com.example.xie.workbench.writing.GlyphPlacement, java.lang.Float> r51, kotlin.jvm.functions.Function1<? super com.example.xie.workbench.writing.GlyphPlacement, com.example.xie.workbench.writing.GfontData> r52) {
        /*
            Method dump skipped, instructions count: 1673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.CursiveConnector.apply(com.example.xie.workbench.writing.WritingPage, com.example.xie.workbench.writing.WritingEffects, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):com.example.xie.workbench.writing.WritingPage");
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
            float hypot = (float) Math.hypot(f, y);
            if (hypot > 1.0E-4f) {
                return new PenPoint(f / hypot, y / hypot);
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
        float distance = distance(penPoint, penPoint2);
        if (distance >= 0.015f) {
            if (distance <= (CollectionsKt.listOf((Object[]) new CursiveLanguage[]{CursiveLanguage.Japanese, CursiveLanguage.Korean}).contains(language) ? 2.35f : 2.4f) * size) {
                float f = -size;
                if (x >= 0.28f * f) {
                    if (language == CursiveLanguage.Chinese) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    if (CollectionsKt.listOf((Object[]) new CursiveLanguage[]{CursiveLanguage.Japanese, CursiveLanguage.Korean}).contains(language)) {
                        float min = Math.min(0.1f * size, Math.max(size * 0.018f, 0.075f * distance)) * ((((float) r.nextDouble()) * 0.46f) + 0.72f) * (r.next(2) == 0 ? -1 : 1);
                        float f2 = (y / distance) * min;
                        float f3 = (x / distance) * min;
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
                    float min2 = Math.min(penPoint.getY(), penPoint2.getY()) - (Math.min(0.13f * size, Math.max(size * 0.025f, distance * 0.16f)) * ((((float) r.nextDouble()) * 0.36f) + 0.82f));
                    PenPoint penPoint5 = new PenPoint(penPoint.getX() + (0.34f * x), penPoint.getY() + ((min2 - penPoint.getY()) * 0.88f));
                    PenPoint penPoint6 = new PenPoint(penPoint.getX() + (x * 0.7f), penPoint2.getY() + ((min2 - penPoint2.getY()) * 0.88f));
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
