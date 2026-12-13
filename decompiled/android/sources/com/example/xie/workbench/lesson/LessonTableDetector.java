package com.example.xie.workbench.lesson;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.opencv.core.Mat;
import org.opencv.core.MatOfPoint2f;
import org.opencv.core.Point;
import org.opencv.core.Size;
import org.opencv.imgproc.Imgproc;
import org.opencv.imgproc.LineSegmentDetector;

/* compiled from: LessonTableDetector.kt */
@Metadata(m443d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0018\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003\"#$B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0016\u0010\n\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0002J0\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000e0\f2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015J]\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b \u0010!¨\u0006%"}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonTableDetector;", "", "<init>", "()V", "cross", "", PDPageLabelRange.STYLE_LETTERS_LOWER, "Lorg/opencv/core/Point;", OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "minus", "median", "values", "", "clusters", "Lkotlin/Pair;", "gap", "detect", "Lcom/example/xie/workbench/lesson/LessonTableDetector$Result;", "bitmap", "Landroid/graphics/Bitmap;", "width", "", "height", "cells", "Lcom/example/xie/workbench/lesson/LessonElement;", "xs", "", "ys", OperatorName.CLOSE_PATH, "", "", OperatorName.CURVE_TO_REPLICATE_INITIAL_POINT, "cells$app", "(Ljava/util/List;Ljava/util/List;[[Z[[ZFF)Ljava/util/List;", "Result", "Segment", "Line", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class LessonTableDetector {
    public static final int $stable = 0;
    public static final LessonTableDetector INSTANCE = new LessonTableDetector();

    /* compiled from: LessonTableDetector.kt */
    @Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonTableDetector$Result;", "Ljava/io/Closeable;", "elements", "", "Lcom/example/xie/workbench/lesson/LessonElement;", "background", "Landroid/graphics/Bitmap;", "sourceCorners", "Landroid/graphics/PointF;", "<init>", "(Ljava/util/List;Landroid/graphics/Bitmap;Ljava/util/List;)V", "getElements", "()Ljava/util/List;", "getBackground", "()Landroid/graphics/Bitmap;", "getSourceCorners", "crop", "Landroid/graphics/Rect;", "getCrop", "()Landroid/graphics/Rect;", "close", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Result implements Closeable {
        public static final int $stable = 8;
        private final Bitmap background;
        private final Rect crop;
        private final List<LessonElement> elements;
        private final List<PointF> sourceCorners;

        /* JADX WARN: Multi-variable type inference failed */
        public Result(List<LessonElement> elements, Bitmap background, List<? extends PointF> sourceCorners) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            Intrinsics.checkNotNullParameter(background, "background");
            Intrinsics.checkNotNullParameter(sourceCorners, "sourceCorners");
            this.elements = elements;
            this.background = background;
            this.sourceCorners = sourceCorners;
            Iterator it = sourceCorners.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            float f = ((PointF) it.next()).x;
            while (it.hasNext()) {
                f = Math.min(f, ((PointF) it.next()).x);
            }
            int floor = (int) Math.floor(f);
            Iterator<T> it2 = this.sourceCorners.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            float f2 = ((PointF) it2.next()).y;
            while (it2.hasNext()) {
                f2 = Math.min(f2, ((PointF) it2.next()).y);
            }
            int floor2 = (int) Math.floor(f2);
            Iterator<T> it3 = this.sourceCorners.iterator();
            if (!it3.hasNext()) {
                throw new NoSuchElementException();
            }
            float f3 = ((PointF) it3.next()).x;
            while (it3.hasNext()) {
                f3 = Math.max(f3, ((PointF) it3.next()).x);
            }
            int ceil = (int) Math.ceil(f3);
            Iterator<T> it4 = this.sourceCorners.iterator();
            if (it4.hasNext()) {
                float f4 = ((PointF) it4.next()).y;
                while (it4.hasNext()) {
                    f4 = Math.max(f4, ((PointF) it4.next()).y);
                }
                this.crop = new Rect(floor, floor2, ceil, (int) Math.ceil(f4));
                return;
            }
            throw new NoSuchElementException();
        }

        public final Bitmap getBackground() {
            return this.background;
        }

        public final List<LessonElement> getElements() {
            return this.elements;
        }

        public final List<PointF> getSourceCorners() {
            return this.sourceCorners;
        }

        public final Rect getCrop() {
            return this.crop;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.background.recycle();
        }
    }

    private LessonTableDetector() {
    }

    /* compiled from: LessonTableDetector.kt */
    @Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0014\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\r¨\u0006 "}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonTableDetector$Segment;", "", PDPageLabelRange.STYLE_LETTERS_LOWER, "Lorg/opencv/core/Point;", OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "<init>", "(Lorg/opencv/core/Point;Lorg/opencv/core/Point;)V", "getA", "()Lorg/opencv/core/Point;", "getB", "dx", "", "getDx", "()D", "dy", "getDy", "length", "getLength", "x", "getX", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "getY", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class Segment {
        private final Point a;
        private final Point b;

        public static /* synthetic */ Segment copy$default(Segment segment, Point point, Point point2, int i, Object obj) {
            if ((i & 1) != 0) {
                point = segment.a;
            }
            if ((i & 2) != 0) {
                point2 = segment.b;
            }
            return segment.copy(point, point2);
        }

        /* renamed from: component1, reason: from getter */
        public final Point getA() {
            return this.a;
        }

        /* renamed from: component2, reason: from getter */
        public final Point getB() {
            return this.b;
        }

        public final Segment copy(Point a, Point b) {
            Intrinsics.checkNotNullParameter(a, "a");
            Intrinsics.checkNotNullParameter(b, "b");
            return new Segment(a, b);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Segment)) {
                return false;
            }
            Segment segment = (Segment) other;
            return Intrinsics.areEqual(this.a, segment.a) && Intrinsics.areEqual(this.b, segment.b);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            return "Segment(a=" + this.a + ", b=" + this.b + ")";
        }

        public Segment(Point a, Point b) {
            Intrinsics.checkNotNullParameter(a, "a");
            Intrinsics.checkNotNullParameter(b, "b");
            this.a = a;
            this.b = b;
        }

        public final Point getA() {
            return this.a;
        }

        public final Point getB() {
            return this.b;
        }

        public final double getDx() {
            return Math.abs(this.b.f1907x - this.a.f1907x);
        }

        public final double getDy() {
            return Math.abs(this.b.f1908y - this.a.f1908y);
        }

        public final double getLength() {
            return Math.hypot(getDx(), getDy());
        }

        public final double getX() {
            return (this.a.f1907x + this.b.f1907x) / 2.0d;
        }

        public final double getY() {
            return (this.a.f1908y + this.b.f1908y) / 2.0d;
        }
    }

    /* compiled from: LessonTableDetector.kt */
    @Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonTableDetector$Line;", "", "p", "Lorg/opencv/core/Point;", OperatorName.SET_LINE_DASHPATTERN, "<init>", "(Lorg/opencv/core/Point;Lorg/opencv/core/Point;)V", "getP", "()Lorg/opencv/core/Point;", "getD", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class Line {
        private final Point d;
        private final Point p;

        public static /* synthetic */ Line copy$default(Line line, Point point, Point point2, int i, Object obj) {
            if ((i & 1) != 0) {
                point = line.p;
            }
            if ((i & 2) != 0) {
                point2 = line.d;
            }
            return line.copy(point, point2);
        }

        /* renamed from: component1, reason: from getter */
        public final Point getP() {
            return this.p;
        }

        /* renamed from: component2, reason: from getter */
        public final Point getD() {
            return this.d;
        }

        public final Line copy(Point p, Point d) {
            Intrinsics.checkNotNullParameter(p, "p");
            Intrinsics.checkNotNullParameter(d, "d");
            return new Line(p, d);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Line)) {
                return false;
            }
            Line line = (Line) other;
            return Intrinsics.areEqual(this.p, line.p) && Intrinsics.areEqual(this.d, line.d);
        }

        public int hashCode() {
            return (this.p.hashCode() * 31) + this.d.hashCode();
        }

        public String toString() {
            return "Line(p=" + this.p + ", d=" + this.d + ")";
        }

        public Line(Point p, Point d) {
            Intrinsics.checkNotNullParameter(p, "p");
            Intrinsics.checkNotNullParameter(d, "d");
            this.p = p;
            this.d = d;
        }

        public final Point getD() {
            return this.d;
        }

        public final Point getP() {
            return this.p;
        }
    }

    private final double cross(Point a, Point b) {
        return (a.f1907x * b.f1908y) - (a.f1908y * b.f1907x);
    }

    private final Point minus(Point a, Point b) {
        return new Point(a.f1907x - b.f1907x, a.f1908y - b.f1908y);
    }

    private final double median(List<Double> values) {
        List sorted = CollectionsKt.sorted(values);
        if (sorted.isEmpty()) {
            return 0.0d;
        }
        return sorted.size() % 2 == 0 ? (((Number) sorted.get((sorted.size() / 2) - 1)).doubleValue() + ((Number) sorted.get(sorted.size() / 2)).doubleValue()) / 2.0d : ((Number) sorted.get(sorted.size() / 2)).doubleValue();
    }

    private final List<Double> clusters(List<Pair<Double, Double>> values, double gap) {
        ArrayList arrayList = new ArrayList();
        Iterator it = CollectionsKt.sortedWith(values, new Comparator() { // from class: com.example.xie.workbench.lesson.LessonTableDetector$clusters$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Double) ((Pair) t).getFirst(), (Double) ((Pair) t2).getFirst());
            }
        }).iterator();
        while (true) {
            double d = 0.0d;
            if (!it.hasNext()) {
                break;
            }
            Pair pair = (Pair) it.next();
            List list = (List) CollectionsKt.lastOrNull((List) arrayList);
            if (list != null) {
                double doubleValue = ((Number) pair.getFirst()).doubleValue();
                List<Pair> list2 = list;
                double d2 = 0.0d;
                for (Pair pair2 : list2) {
                    d2 += ((Number) pair2.getFirst()).doubleValue() * ((Number) pair2.getSecond()).doubleValue();
                }
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    d += ((Number) ((Pair) it2.next()).getSecond()).doubleValue();
                }
                if (doubleValue - (d2 / d) <= gap) {
                    list.add(pair);
                }
            }
            arrayList.add(CollectionsKt.mutableListOf(pair));
        }
        ArrayList<List> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (List<Pair> list3 : arrayList2) {
            double d3 = 0.0d;
            for (Pair pair3 : list3) {
                d3 += ((Number) pair3.getFirst()).doubleValue() * ((Number) pair3.getSecond()).doubleValue();
            }
            Iterator it3 = list3.iterator();
            double d4 = 0.0d;
            while (it3.hasNext()) {
                d4 += ((Number) ((Pair) it3.next()).getSecond()).doubleValue();
            }
            arrayList3.add(Double.valueOf(d3 / d4));
        }
        return arrayList3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x037f, code lost:
    
        r29 = r3;
        r26 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0399, code lost:
    
        r10 = r10;
        r1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(r10, 10));
        r2 = r10.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x03b0, code lost:
    
        if (r2.hasNext() == false) goto L448;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03b2, code lost:
    
        r3 = (kotlin.Pair) r2.next();
        r1.add(new kotlin.Triple(java.lang.Integer.valueOf(detect$junctions(r7, r12, r19, (java.util.List) r3.getSecond())), r3.getFirst(), r3.getSecond()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x03d7, code lost:
    
        r2 = new com.example.xie.workbench.lesson.LessonTableDetector$detect$$inlined$compareBy$1();
        r1 = (kotlin.Triple) kotlin.collections.CollectionsKt.maxWithOrNull(r1, new com.example.xie.workbench.lesson.LessonTableDetector$detect$$inlined$thenBy$1(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x03ef, code lost:
    
        if (r1 == null) goto L400;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x03f1, code lost:
    
        r1 = (java.util.List) r1.getThird();
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x03f7, code lost:
    
        if (r1 == null) goto L400;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x03f9, code lost:
    
        r2 = kotlin.collections.CollectionsKt.getIndices(r1);
        r3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, 10));
        r2 = r2.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0415, code lost:
    
        if (r2.hasNext() == false) goto L449;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0417, code lost:
    
        r4 = ((kotlin.collections.IntIterator) r2).nextInt();
        r10 = (org.opencv.core.Point) r1.get(r4);
        r4 = com.example.xie.workbench.lesson.LessonTableDetector.INSTANCE.minus((org.opencv.core.Point) r1.get((r4 + 1) % 4), r10);
        r5 = java.lang.Math.hypot(r4.f1907x, r4.f1908y);
        r11 = new org.opencv.core.Point(r4.f1907x / r5, r4.f1908y / r5);
        r4 = new java.util.ArrayList();
        r5 = r12.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x045e, code lost:
    
        if (r5.hasNext() == false) goto L451;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0460, code lost:
    
        r6 = (com.example.xie.workbench.lesson.LessonTableDetector.Segment) r5.next();
        r9 = com.example.xie.workbench.lesson.LessonTableDetector.INSTANCE;
        r10 = r9.minus(r6.getB(), r6.getA());
        r13 = java.lang.Math.abs(r9.cross(r11, r9.minus(r6.getA(), r10)));
        r34 = r1;
        r35 = r9.cross(r11, r9.minus(r6.getB(), r10));
        r9 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x04ac, code lost:
    
        if (java.lang.Math.max(r13, java.lang.Math.abs(r35)) >= java.lang.Math.max(6.0d, 0.01d * r24)) goto L452;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x04cc, code lost:
    
        if (java.lang.Math.abs(((r10.f1907x * r11.f1907x) + (r10.f1908y * r11.f1908y)) / r6.getLength()) <= 0.99d) goto L453;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x04ce, code lost:
    
        r1 = java.lang.Math.max(r26, (int) (r6.getLength() / 8.0d));
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x04dc, code lost:
    
        if (r2 >= r1) goto L454;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x04de, code lost:
    
        r13 = r2 / (r35 - 1);
        r38 = r6;
        r4.add(new org.opencv.core.Point(r6.getA().f1907x + (r10.f1907x * r13), r38.getA().f1908y + (r13 * r10.f1908y)));
        r2 = r2 + 1;
        r1 = r1;
        r5 = r5;
        r6 = r38;
        r12 = r12;
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x051e, code lost:
    
        r2 = r9;
        r1 = r34;
        r5 = r5;
        r12 = r12;
        r11 = r11;
        r26 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0531, code lost:
    
        r34 = r1;
        r9 = r2;
        r39 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x053b, code lost:
    
        if (r4.size() < 2) goto L450;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x053d, code lost:
    
        r2 = (org.opencv.core.Point[]) r4.toArray(new org.opencv.core.Point[0]);
        r1 = new org.opencv.core.MatOfPoint2f((org.opencv.core.Point[]) java.util.Arrays.copyOf(r2, r2.length));
        r7.add(r1);
        r41 = detect$mat(r7);
        org.opencv.imgproc.Imgproc.fitLine(r1, r41, 7, 0.0d, 0.01d, 0.01d);
        r41.get(0, 0, new float[4]);
        r3.add(new com.example.xie.workbench.lesson.LessonTableDetector.Line(new org.opencv.core.Point(r4[2], r4[r23]), new org.opencv.core.Point(r4[0], r4[1])));
        r2 = r9;
        r1 = r34;
        r12 = r39;
        r26 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x05b7, code lost:
    
        throw new java.lang.IllegalArgumentException("表格外框不清晰，请重新拍摄".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x05b8, code lost:
    
        r3 = r3;
        r2 = 4;
        r1 = new java.util.ArrayList(4);
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x05c3, code lost:
    
        if (r4 >= r2) goto L455;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x05c5, code lost:
    
        r1.add(detect$intersection((com.example.xie.workbench.lesson.LessonTableDetector.Line) r3.get((r4 + 3) % r2), (com.example.xie.workbench.lesson.LessonTableDetector.Line) r3.get(r4)));
        r4 = r4 + 1;
        r2 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x05df, code lost:
    
        r9 = r1;
        r1 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x05e9, code lost:
    
        if ((r1 instanceof java.util.Collection) == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x05f2, code lost:
    
        if (r1.isEmpty() == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x064f, code lost:
    
        r1 = kotlin.ranges.RangesKt.coerceAtLeast(kotlin.math.MathKt.roundToInt((detect$distance((org.opencv.core.Point) r9.get(0), (org.opencv.core.Point) r9.get(1)) + detect$distance((org.opencv.core.Point) r9.get(r23), (org.opencv.core.Point) r9.get(2))) / 2.0d), 32);
        r2 = kotlin.ranges.RangesKt.coerceAtLeast(kotlin.math.MathKt.roundToInt((detect$distance((org.opencv.core.Point) r9.get(0), (org.opencv.core.Point) r9.get(3)) + detect$distance((org.opencv.core.Point) r9.get(1), (org.opencv.core.Point) r9.get(2))) / 2.0d), 32);
        r6 = (org.opencv.core.Point[]) r9.toArray(new org.opencv.core.Point[0]);
        r5 = new org.opencv.core.MatOfPoint2f((org.opencv.core.Point[]) java.util.Arrays.copyOf(r6, r6.length));
        r7.add(r5);
        r14 = r1;
        r3 = r14 - 1.0d;
        r12 = r2;
        r38 = r1;
        r44 = r2;
        r1 = r12 - 1.0d;
        r42 = r3;
        r6 = new org.opencv.core.MatOfPoint2f(new org.opencv.core.Point(0.0d, 0.0d), new org.opencv.core.Point(r3, 0.0d), new org.opencv.core.Point(r3, r1), new org.opencv.core.Point(0.0d, r1));
        r7.add(r6);
        r1 = org.opencv.imgproc.Imgproc.getPerspectiveTransform(r5, r6);
        r7.add(r1);
        r11 = detect$mat(r7);
        r5 = r14;
        org.opencv.imgproc.Imgproc.warpPerspective(r29, r11, r1, new org.opencv.core.Size(r14, r12), 1, 1);
        r10 = detect$mat(r7);
        org.opencv.imgproc.Imgproc.cvtColor(r11, r10, 11);
        r12 = detect$segments(r8, r7, r10);
        r14 = new java.util.ArrayList();
        r13 = r12.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x075b, code lost:
    
        if (r13.hasNext() == false) goto L456;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x075d, code lost:
    
        r15 = r13.next();
        r16 = (com.example.xie.workbench.lesson.LessonTableDetector.Segment) r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0773, code lost:
    
        if (r16.getDx() <= java.lang.Math.max(20.0d, r5 * 0.03d)) goto L458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0786, code lost:
    
        if (r16.getDy() >= (r16.getDx() * 0.035d)) goto L459;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0788, code lost:
    
        r14.add(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0793, code lost:
    
        r14 = r14;
        r1 = new java.util.ArrayList();
        r2 = r12.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x07a6, code lost:
    
        if (r2.hasNext() == false) goto L460;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x07a8, code lost:
    
        r3 = r2.next();
        r4 = (com.example.xie.workbench.lesson.LessonTableDetector.Segment) r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x07b3, code lost:
    
        r21 = r5;
        r15 = r8;
        r16 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x07c9, code lost:
    
        if (r4.getDy() <= java.lang.Math.max(16.0d, r12 * 0.015d)) goto L462;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x07db, code lost:
    
        if (r4.getDx() >= (r4.getDy() * 0.06d)) goto L463;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x07dd, code lost:
    
        r1.add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x07e0, code lost:
    
        r8 = r15;
        r9 = r16;
        r5 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x07e6, code lost:
    
        r21 = r5;
        r15 = r8;
        r16 = r9;
        r1 = r1;
        r2 = new byte[r38 * r44];
        r10.get(0, 0, r2);
        r4 = new java.util.ArrayList();
        r3 = r14.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0807, code lost:
    
        if (r3.hasNext() == false) goto L464;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0809, code lost:
    
        r5 = r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x081d, code lost:
    
        if (((com.example.xie.workbench.lesson.LessonTableDetector.Segment) r5).getDx() <= (0.1d * r21)) goto L467;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x081f, code lost:
    
        r4.add(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0823, code lost:
    
        r4 = r4;
        r3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, 10));
        r4 = r4.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x083c, code lost:
    
        if (r4.hasNext() == false) goto L469;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x083e, code lost:
    
        r6 = r38;
        r8 = r44;
        r3.add(java.lang.Double.valueOf(detect$contrast(r2, r8, r6, (com.example.xie.workbench.lesson.LessonTableDetector.Segment) r4.next(), false)));
        r38 = r6;
        r44 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0859, code lost:
    
        r6 = r38;
        r8 = r44;
        r3 = java.lang.Math.max(8.0d, median(r3));
        r5 = org.opencv.core.Mat.zeros(r8, r6, org.opencv.core.CvType.CV_8UC1);
        r7.add(r5);
        r9 = r14.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x087e, code lost:
    
        if (r9.hasNext() == false) goto L470;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0880, code lost:
    
        r12 = (com.example.xie.workbench.lesson.LessonTableDetector.Segment) r9.next();
        org.opencv.imgproc.Imgproc.line(r5, r12.getA(), r12.getB(), new org.opencv.core.Scalar(255.0d));
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x08a1, code lost:
    
        r31 = r3;
        r9 = java.lang.Math.max(3.0d, r12 * 0.0067d);
        r45 = java.lang.Math.max(3.0d, 0.0095d * r21);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r5);
        r36 = detect$bytes(r6, r8, r5);
        r3 = java.lang.Math.max(5.0d, 0.008d * r12);
        r13 = new java.util.ArrayList();
        r12 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x08e3, code lost:
    
        if (r12.hasNext() == false) goto L471;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x08e5, code lost:
    
        r56 = r1;
        r1 = r12.next();
        r47 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0902, code lost:
    
        if (detect$contrast(r2, r8, r6, (com.example.xie.workbench.lesson.LessonTableDetector.Segment) r1, true) >= ((1.6d * r31) + 10.0d)) goto L473;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0904, code lost:
    
        r13.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0907, code lost:
    
        r1 = r56;
        r3 = r47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x090c, code lost:
    
        r56 = r1;
        r47 = r3;
        r13 = r13;
        r1 = r14;
        r3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, 10));
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x092a, code lost:
    
        if (r1.hasNext() == false) goto L474;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x092c, code lost:
    
        r4 = (com.example.xie.workbench.lesson.LessonTableDetector.Segment) r1.next();
        r3.add(kotlin.TuplesKt.m451to(java.lang.Double.valueOf(r4.getY()), java.lang.Double.valueOf(r4.getDx())));
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x094a, code lost:
    
        r1 = clusters(r3, r9);
        r3 = new java.util.ArrayList();
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0961, code lost:
    
        if (r1.hasNext() == false) goto L475;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0963, code lost:
    
        r4 = r1.next();
        r37 = ((java.lang.Number) r4).doubleValue();
        r34 = r6;
        r35 = r8;
        r6 = r36;
        r51 = r42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x0987, code lost:
    
        if (detect$coverage(r34, r35, r36, r37, 3, 0.0d, r42, true) > 0.42d) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0989, code lost:
    
        r39 = r47;
        r43 = r2;
        r39 = r9;
        r36 = r14;
        r35 = r13;
        r14 = r1;
        r8 = r34;
        r47 = r39;
        r12 = r39;
        r10 = r43;
        r9 = r35;
        r1 = r45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x09ae, code lost:
    
        if (detect$partialRow(r34, r35, r36, r39, r39, r31, r43, r35, r45, r37) == false) goto L476;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x09cf, code lost:
    
        r3.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x09b1, code lost:
    
        r45 = r1;
        r2 = r10;
        r1 = r14;
        r14 = r36;
        r42 = r51;
        r36 = r6;
        r6 = r8;
        r8 = r9;
        r9 = r12;
        r13 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x09c1, code lost:
    
        r35 = r13;
        r12 = r9;
        r9 = r35;
        r10 = r2;
        r36 = r14;
        r8 = r34;
        r14 = r1;
        r1 = r45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x09d3, code lost:
    
        r35 = r13;
        r36 = r14;
        r12 = r9;
        r10 = r2;
        r9 = r8;
        r1 = r45;
        r8 = r6;
        r3 = detect$bounded(r3, r9 - 1, r12);
        r4 = new java.util.ArrayList();
        r6 = r35.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x09f8, code lost:
    
        if (r6.hasNext() == false) goto L480;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x09fa, code lost:
    
        r12 = r6.next();
        r13 = (com.example.xie.workbench.lesson.LessonTableDetector.Segment) r12;
        r27 = r6;
        r45 = r10;
        r29 = r11;
        r10 = java.lang.Math.min(r13.getA().f1908y, r13.getB().f1908y);
        r10 = java.lang.Math.max(r13.getA().f1908y, r13.getB().f1908y);
        r6 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0a36, code lost:
    
        if (r6.hasNext() == false) goto L479;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0a38, code lost:
    
        r13 = r6.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0a40, code lost:
    
        if (r6.hasNext() != false) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0a42, code lost:
    
        r39 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0a80, code lost:
    
        r10 = ((java.lang.Number) r13).doubleValue();
        r6 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0a91, code lost:
    
        if (r6.hasNext() == false) goto L478;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x0a93, code lost:
    
        r13 = r6.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0a9b, code lost:
    
        if (r6.hasNext() != false) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0a9d, code lost:
    
        r41 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0adb, code lost:
    
        r10 = ((java.lang.Number) r13).doubleValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x0ae3, code lost:
    
        if (r41 != r10) goto L254;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0afd, code lost:
    
        r6 = r27;
        r11 = r29;
        r10 = r45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x0aee, code lost:
    
        if (java.lang.Math.abs(r41 - r10) >= r47) goto L483;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x0af8, code lost:
    
        if (java.lang.Math.abs(r10 - r39) >= r47) goto L484;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x0afa, code lost:
    
        r4.add(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x0aa0, code lost:
    
        r41 = r10;
        r10 = java.lang.Math.abs(((java.lang.Number) r13).doubleValue() - r39);
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x0ab3, code lost:
    
        r14 = r6.next();
        r17 = r13;
        r13 = java.lang.Math.abs(((java.lang.Number) r14).doubleValue() - r39);
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x0acd, code lost:
    
        if (java.lang.Double.compare(r10, r13) <= 0) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x0acf, code lost:
    
        r10 = r13;
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0ad9, code lost:
    
        if (r6.hasNext() != false) goto L486;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0ad3, code lost:
    
        r13 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0b0a, code lost:
    
        throw new java.util.NoSuchElementException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0a45, code lost:
    
        r39 = r10;
        r10 = java.lang.Math.abs(((java.lang.Number) r13).doubleValue() - r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0a58, code lost:
    
        r14 = r6.next();
        r17 = r13;
        r13 = java.lang.Math.abs(((java.lang.Number) r14).doubleValue() - r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0a72, code lost:
    
        if (java.lang.Double.compare(r10, r13) <= 0) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0a74, code lost:
    
        r10 = r13;
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0a7e, code lost:
    
        if (r6.hasNext() != false) goto L488;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0a78, code lost:
    
        r13 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0b10, code lost:
    
        throw new java.util.NoSuchElementException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0b11, code lost:
    
        r45 = r10;
        r29 = r11;
        r4 = r4;
        r6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, 10));
        r4 = r4.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0b2e, code lost:
    
        if (r4.hasNext() == false) goto L489;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x0b30, code lost:
    
        r10 = (com.example.xie.workbench.lesson.LessonTableDetector.Segment) r4.next();
        r6.add(kotlin.TuplesKt.m451to(java.lang.Double.valueOf(r10.getX()), java.lang.Double.valueOf(r10.getDy())));
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x0b4e, code lost:
    
        r4 = clusters(r6, r1);
        r6 = r8 - 1;
        r4 = detect$bounded(r4, r6, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x0b5f, code lost:
    
        if (r3.size() < 2) goto L398;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x0b65, code lost:
    
        if (r4.size() < 2) goto L398;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x0b6f, code lost:
    
        if (r36.isEmpty() != false) goto L398;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x0b79, code lost:
    
        if (r56.isEmpty() != false) goto L398;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0b81, code lost:
    
        if (r3.size() > 301) goto L396;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x0b89, code lost:
    
        if (r4.size() > 101) goto L396;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x0b9c, code lost:
    
        if (((r3.size() - 1) * (r4.size() - 1)) > 3000) goto L396;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x0b9e, code lost:
    
        r10 = org.opencv.core.Mat.zeros(r9, r8, org.opencv.core.CvType.CV_8UC1);
        r7.add(r10);
        r11 = new java.util.ArrayList();
        r12 = r35.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x0bba, code lost:
    
        if (r12.hasNext() == false) goto L490;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x0bbc, code lost:
    
        r13 = r12.next();
        r14 = (com.example.xie.workbench.lesson.LessonTableDetector.Segment) r13;
        r34 = r1;
        r1 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x0bca, code lost:
    
        if ((r1 instanceof java.util.Collection) == false) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0bd3, code lost:
    
        if (r1.isEmpty() == false) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0bfb, code lost:
    
        r1 = r34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x0bd6, code lost:
    
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0bde, code lost:
    
        if (r1.hasNext() == false) goto L493;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x0bf6, code lost:
    
        if (java.lang.Math.abs(((java.lang.Number) r1.next()).doubleValue() - r14.getX()) >= r34) goto L495;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x0bf8, code lost:
    
        r11.add(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x0bfe, code lost:
    
        r1 = r11.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x0c0a, code lost:
    
        if (r1.hasNext() == false) goto L496;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x0c0c, code lost:
    
        r2 = (com.example.xie.workbench.lesson.LessonTableDetector.Segment) r1.next();
        org.opencv.imgproc.Imgproc.line(r10, r2.getA(), r2.getB(), new org.opencv.core.Scalar(255.0d));
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x0c28, code lost:
    
        org.opencv.imgproc.Imgproc.dilate(r5, r5, detect$kernel(r7, 1, 5));
        org.opencv.imgproc.Imgproc.morphologyEx(r5, r5, 3, detect$kernel(r7, java.lang.Math.max(9, kotlin.math.MathKt.roundToInt(0.08d * r21)), 1));
        org.opencv.imgproc.Imgproc.dilate(r10, r10, detect$kernel(r7, 5, 1));
        org.opencv.imgproc.Imgproc.morphologyEx(r10, r10, 3, detect$kernel(r7, 1, java.lang.Math.max(9, kotlin.math.MathKt.roundToInt(0.025d * r12))));
        r36 = detect$bytes(r8, r9, r5);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r10);
        r1 = detect$bytes(r8, r9, r10);
        r2 = r3.size() - 2;
        r5 = new boolean[r2][];
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x0c7f, code lost:
    
        if (r14 >= r2) goto L497;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x0c81, code lost:
    
        r10 = r4.size() - 1;
        r11 = new boolean[r10];
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x0c8c, code lost:
    
        if (r12 >= r10) goto L498;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x0c8e, code lost:
    
        r13 = r12 + 1;
        r34 = r8;
        r35 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x0cc4, code lost:
    
        if (detect$coverage(r34, r35, r36, r3.get(r14 + 1).doubleValue(), 4, r4.get(r12).doubleValue() + 3.0d, r4.get(r13).doubleValue() - 3.0d, true) <= 0.5d) goto L308;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x0cc6, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x0cc9, code lost:
    
        r11[r12] = r8;
        r12 = r13;
        r8 = r34;
        r9 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x0cc8, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x0cd1, code lost:
    
        r5[r14] = r11;
        r14 = r14 + 1;
        r8 = r8;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x0cde, code lost:
    
        r34 = r8;
        r35 = r9;
        r2 = r3.size() - 1;
        r8 = new boolean[r2][];
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x0ced, code lost:
    
        if (r14 >= r2) goto L501;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x0cef, code lost:
    
        r11 = r4.size() - 2;
        r12 = new boolean[r11];
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x0cfa, code lost:
    
        if (r13 >= r11) goto L502;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x0cfc, code lost:
    
        r9 = r13 + 1;
        r36 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x0d33, code lost:
    
        if (detect$coverage(r34, r35, r36, r4.get(r9).doubleValue(), 5, r3.get(r14).doubleValue() + 3.0d, r3.get(r14 + 1).doubleValue() - 3.0d, false) <= 0.6d) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x0d35, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x0d38, code lost:
    
        r12[r13] = r1;
        r13 = r9;
        r1 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x0d37, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0d3e, code lost:
    
        r8[r14] = r12;
        r14 = r14 + 1;
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x0d47, code lost:
    
        r1 = r8;
        r2 = new java.util.ArrayList(r1.length);
        r9 = r1.length;
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x0d59, code lost:
    
        if (r14 >= r9) goto L505;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x0d5b, code lost:
    
        r2.add((boolean[]) r1[r14].clone());
        r14 = r14 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0d6b, code lost:
    
        r2 = r2;
        r1 = kotlin.collections.ArraysKt.getLastIndex(r8);
        r11 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x0d75, code lost:
    
        if (r11 >= r1) goto L506;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x0d77, code lost:
    
        r9 = r8[r11].length;
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x0d7b, code lost:
    
        if (r14 >= r9) goto L507;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x0d87, code lost:
    
        if (((boolean[]) r2.get(r11 - 1))[r14] == false) goto L335;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x0d89, code lost:
    
        r10 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x0d93, code lost:
    
        if (((boolean[]) r2.get(r10))[r14] == false) goto L335;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x0d95, code lost:
    
        r36 = r45;
        r38 = r34;
        r37 = r35;
        r35 = r37;
        r34 = r38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x0dce, code lost:
    
        if (detect$ink(r31, r36, r37, r38, r4.get(r14 + 1).doubleValue(), r3.get(r11).doubleValue(), r3.get(r10).doubleValue(), true) <= 0.7d) goto L509;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x0dd0, code lost:
    
        r8[r11][r14] = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x0dd9, code lost:
    
        r14 = r14 + 1;
        r45 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0dd7, code lost:
    
        r36 = r45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0dde, code lost:
    
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x0de3, code lost:
    
        r36 = r45;
        r1 = kotlin.collections.ArraysKt.getIndices(r5).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:406:0x0df6, code lost:
    
        if (r1.hasNext() == false) goto L511;
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x0df8, code lost:
    
        r2 = ((kotlin.collections.IntIterator) r1).nextInt();
        r9 = kotlin.collections.ArraysKt.getIndices(r5[r2]);
        r10 = new java.util.ArrayList();
        r9 = r9.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x0e16, code lost:
    
        if (r9.hasNext() == false) goto L514;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x0e18, code lost:
    
        r11 = r9.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x0e27, code lost:
    
        if (r5[r2][r11.intValue()] == false) goto L517;
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x0e29, code lost:
    
        r10.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x0e2d, code lost:
    
        r9 = r10.iterator();
        r12 = 0.0d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:420:0x0e3b, code lost:
    
        if (r9.hasNext() == false) goto L519;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x0e3d, code lost:
    
        r10 = ((java.lang.Number) r9.next()).intValue();
        r12 = r12 + (r4.get(r10 + 1).doubleValue() - r4.get(r10).doubleValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x0e66, code lost:
    
        if ((r12 / r6) <= 0.6d) goto L512;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x0e68, code lost:
    
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x0e69, code lost:
    
        r9 = r5[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x0e6c, code lost:
    
        if (r14 >= r9.length) goto L513;
     */
    /* JADX WARN: Code restructure failed: missing block: B:429:0x0e70, code lost:
    
        if (r9[r14] == false) goto L520;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x0e75, code lost:
    
        r9 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x0e76, code lost:
    
        r10 = r5[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x0e79, code lost:
    
        if (r9 >= r10.length) goto L525;
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x0e7d, code lost:
    
        if (r10[r9] != false) goto L526;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x0e7f, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x0ea0, code lost:
    
        if ((r4.get(r9).doubleValue() - r4.get(r14).doubleValue()) >= (0.3d * r21)) goto L371;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x0ea2, code lost:
    
        r38 = r34;
        r37 = r35;
        r13 = r37;
        r12 = r38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x0ed9, code lost:
    
        if (detect$ink(r31, r36, r37, r38, r3.get(r2 + 1).doubleValue(), r4.get(r14).doubleValue(), r4.get(r9).doubleValue(), false) <= 0.8d) goto L372;
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x0edb, code lost:
    
        if (r14 >= r9) goto L527;
     */
    /* JADX WARN: Code restructure failed: missing block: B:443:0x0edd, code lost:
    
        r5[r2][r14] = true;
        r14 = r14 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:445:0x0eea, code lost:
    
        r14 = r9;
        r34 = r12;
        r35 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x0ee6, code lost:
    
        r12 = r34;
        r13 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x0e72, code lost:
    
        r14 = r14 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x0ef3, code lost:
    
        r34 = r34;
        r35 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x0eff, code lost:
    
        r12 = r34;
        r13 = r35;
        r4 = r4;
        r1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, 10));
        r2 = r4.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:459:0x0f1a, code lost:
    
        if (r2.hasNext() == false) goto L528;
     */
    /* JADX WARN: Code restructure failed: missing block: B:460:0x0f1c, code lost:
    
        r1.add(java.lang.Integer.valueOf(kotlin.math.MathKt.roundToInt(((java.lang.Number) r2.next()).doubleValue())));
     */
    /* JADX WARN: Code restructure failed: missing block: B:462:0x0f32, code lost:
    
        r1 = r1;
        r3 = r3;
        r2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, 10));
        r3 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x0f4b, code lost:
    
        if (r3.hasNext() == false) goto L529;
     */
    /* JADX WARN: Code restructure failed: missing block: B:465:0x0f4d, code lost:
    
        r2.add(java.lang.Integer.valueOf(kotlin.math.MathKt.roundToInt(((java.lang.Number) r3.next()).doubleValue())));
     */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x0f63, code lost:
    
        r0 = cells$app(r1, r2, r5, r8, r57, r58);
        r9 = android.graphics.Bitmap.createBitmap(r12, r13, android.graphics.Bitmap.Config.ARGB_8888);
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x0f77, code lost:
    
        org.opencv.android.Utils.matToBitmap(r29, r9);
        r1 = r16;
        r2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, 10));
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x0f93, code lost:
    
        if (r1.hasNext() == false) goto L530;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x0f95, code lost:
    
        r3 = (org.opencv.core.Point) r1.next();
        r2.add(new android.graphics.PointF((float) r3.f1907x, (float) r3.f1908y));
     */
    /* JADX WARN: Code restructure failed: missing block: B:475:0x0faa, code lost:
    
        r1 = new com.example.xie.workbench.lesson.LessonTableDetector.Result(r0, r9, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:476:0x0fb1, code lost:
    
        r15.clear();
        r0 = r7.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x0fbe, code lost:
    
        if (r0.hasNext() == false) goto L531;
     */
    /* JADX WARN: Code restructure failed: missing block: B:479:0x0fc0, code lost:
    
        ((org.opencv.core.Mat) r0.next()).release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x0fca, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x0fcb, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x1018, code lost:
    
        r9.recycle();
        r1 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:490:0x102c, code lost:
    
        ((org.opencv.core.Mat) r1.next()).release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:494:0x0fd9, code lost:
    
        throw new java.lang.IllegalArgumentException("格子过多，请先裁剪图片".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:496:0x0fe6, code lost:
    
        throw new java.lang.IllegalArgumentException("未识别到完整格子，请重拍清晰框线".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:497:0x05f6, code lost:
    
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:499:0x05fe, code lost:
    
        if (r1.hasNext() == false) goto L538;
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x0600, code lost:
    
        r2 = (org.opencv.core.Point) r1.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:501:0x0613, code lost:
    
        if (java.lang.Math.abs(r2.f1907x) > Double.MAX_VALUE) goto L535;
     */
    /* JADX WARN: Code restructure failed: missing block: B:503:0x061d, code lost:
    
        if (java.lang.Math.abs(r2.f1908y) > Double.MAX_VALUE) goto L537;
     */
    /* JADX WARN: Code restructure failed: missing block: B:504:0x061f, code lost:
    
        r5 = r56.getWidth() + 5.0d;
        r10 = r2.f1907x;
     */
    /* JADX WARN: Code restructure failed: missing block: B:505:0x062b, code lost:
    
        if ((-5.0d) > r10) goto L533;
     */
    /* JADX WARN: Code restructure failed: missing block: B:507:0x062f, code lost:
    
        if (r10 > r5) goto L534;
     */
    /* JADX WARN: Code restructure failed: missing block: B:508:0x0631, code lost:
    
        r5 = r56.getHeight() + 5.0d;
        r10 = r2.f1908y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x063b, code lost:
    
        if ((-5.0d) > r10) goto L536;
     */
    /* JADX WARN: Code restructure failed: missing block: B:511:0x063f, code lost:
    
        if (r10 > r5) goto L539;
     */
    /* JADX WARN: Code restructure failed: missing block: B:515:0x064e, code lost:
    
        throw new java.lang.IllegalArgumentException("请拍全表格四周框线".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:523:0x0ff4, code lost:
    
        throw new java.lang.IllegalStateException("未识别到完整表格，请拍清四周框线".toString());
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:486:0x1018  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x102c A[LOOP:46: B:488:0x1026->B:490:0x102c, LOOP_END] */
    /* JADX WARN: Type inference failed for: r15v30 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.example.xie.workbench.lesson.LessonTableDetector.Result detect(android.graphics.Bitmap r56, float r57, float r58) {
        /*
            Method dump skipped, instructions count: 4177
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.lesson.LessonTableDetector.detect(android.graphics.Bitmap, float, float):com.example.xie.workbench.lesson.LessonTableDetector$Result");
    }

    private static final Mat detect$mat(List<Mat> list) {
        Mat mat = new Mat();
        list.add(mat);
        return mat;
    }

    private static final Mat detect$kernel(List<Mat> list, int i, int i2) {
        Mat structuringElement = Imgproc.getStructuringElement(0, new Size(i, i2));
        list.add(structuringElement);
        return structuringElement;
    }

    private static final List<Segment> detect$segments(LineSegmentDetector lineSegmentDetector, List<Mat> list, Mat mat) {
        Mat detect$mat = detect$mat(list);
        lineSegmentDetector.detect(mat, detect$mat);
        int channels = (int) (detect$mat.total() * detect$mat.channels());
        float[] fArr = new float[channels];
        if (!(channels == 0)) {
            detect$mat.get(0, 0, fArr);
        }
        List<List> chunked = CollectionsKt.chunked(ArraysKt.toList(fArr), 4);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(chunked, 10));
        for (List list2 : chunked) {
            arrayList.add(new Segment(new Point(((Number) list2.get(0)).floatValue(), ((Number) list2.get(1)).floatValue()), new Point(((Number) list2.get(2)).floatValue(), ((Number) list2.get(3)).floatValue())));
        }
        return arrayList;
    }

    private static final int detect$junctions(List<Mat> list, List<Segment> list2, int i, List<? extends Point> list3) {
        MatOfPoint2f matOfPoint2f;
        Iterator<Integer> it;
        List<? extends Point> list4 = list3;
        List<? extends Point> list5 = list4;
        boolean z = false;
        Point[] pointArr = (Point[]) list5.toArray(new Point[0]);
        MatOfPoint2f matOfPoint2f2 = new MatOfPoint2f((Point[]) Arrays.copyOf(pointArr, pointArr.length));
        list.add(matOfPoint2f2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<Integer> it2 = CollectionsKt.getIndices(list5).iterator();
        while (it2.hasNext()) {
            int nextInt = ((IntIterator) it2).nextInt();
            Point point = list4.get(nextInt);
            Point minus = INSTANCE.minus(list4.get((nextInt + 1) % 4), point);
            double hypot = Math.hypot(minus.f1907x, minus.f1908y);
            Point point2 = new Point(minus.f1907x / hypot, minus.f1908y / hypot);
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                Segment segment = (Segment) it3.next();
                Iterator it4 = it3;
                double d = hypot;
                if (Imgproc.pointPolygonTest(matOfPoint2f2, new Point(segment.getX(), segment.getY()), z) >= 0.0d) {
                    LessonTableDetector lessonTableDetector = INSTANCE;
                    if (Math.abs(lessonTableDetector.cross(point2, lessonTableDetector.minus(segment.getB(), segment.getA()))) / segment.getLength() >= 0.6d) {
                        Point[] pointArr2 = new Point[2];
                        pointArr2[z ? 1 : 0] = segment.getA();
                        pointArr2[1] = segment.getB();
                        for (Point point3 : CollectionsKt.listOf((Object[]) pointArr2)) {
                            LessonTableDetector lessonTableDetector2 = INSTANCE;
                            Point minus2 = lessonTableDetector2.minus(point3, point);
                            LinkedHashSet linkedHashSet2 = linkedHashSet;
                            double d2 = (minus2.f1907x * point2.f1907x) + (minus2.f1908y * point2.f1908y);
                            if (d2 <= 0.03d * d || d2 >= 0.97d * d) {
                                matOfPoint2f = matOfPoint2f2;
                                it = it2;
                            } else {
                                double abs = Math.abs(lessonTableDetector2.cross(point2, minus2));
                                double d3 = i;
                                matOfPoint2f = matOfPoint2f2;
                                it = it2;
                                if (abs < Math.max(7.0d, d3 * 0.011d)) {
                                    linkedHashSet = linkedHashSet2;
                                    linkedHashSet.add(TuplesKt.m451to(Integer.valueOf(nextInt), Integer.valueOf(MathKt.roundToInt(d2 / Math.max(7.0d, d3 * 0.012d)))));
                                    matOfPoint2f2 = matOfPoint2f;
                                    it2 = it;
                                }
                            }
                            linkedHashSet = linkedHashSet2;
                            matOfPoint2f2 = matOfPoint2f;
                            it2 = it;
                        }
                    }
                }
                it3 = it4;
                matOfPoint2f2 = matOfPoint2f2;
                hypot = d;
                it2 = it2;
                z = false;
            }
            list4 = list3;
        }
        return linkedHashSet.size();
    }

    private static final Point detect$intersection(Line line, Line line2) {
        LessonTableDetector lessonTableDetector = INSTANCE;
        double cross = lessonTableDetector.cross(line.getD(), line2.getD());
        if (Math.abs(cross) <= 0.2d) {
            throw new IllegalArgumentException("拍摄角度过大，请正对表格".toString());
        }
        double cross2 = lessonTableDetector.cross(lessonTableDetector.minus(line2.getP(), line.getP()), line2.getD()) / cross;
        return new Point(line.getP().f1907x + (line.getD().f1907x * cross2), line.getP().f1908y + (cross2 * line.getD().f1908y));
    }

    private static final double detect$distance(Point point, Point point2) {
        return Math.hypot(point.f1907x - point2.f1907x, point.f1908y - point2.f1908y);
    }

    private static final int detect$tone(byte[] bArr, int i, int i2, int i3, int i4) {
        return bArr[(RangesKt.coerceIn(i4, 0, i - 1) * i2) + RangesKt.coerceIn(i3, 0, i2 - 1)] & UByte.MAX_VALUE;
    }

    private static final double detect$contrast(byte[] bArr, int i, int i2, Segment segment, boolean z) {
        LessonTableDetector lessonTableDetector = INSTANCE;
        ArrayList arrayList = new ArrayList(15);
        for (int i3 = 0; i3 < 15; i3++) {
            double d = ((i3 * 0.8d) / 14.0d) + 0.1d;
            int roundToInt = MathKt.roundToInt(segment.getA().f1907x + ((segment.getB().f1907x - segment.getA().f1907x) * d));
            int roundToInt2 = MathKt.roundToInt(segment.getA().f1908y + (d * (segment.getB().f1908y - segment.getA().f1908y)));
            Iterator<Integer> it = new IntRange(-7, 7).iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            IntIterator intIterator = (IntIterator) it;
            int detect$contrast$lambda$47$sample = detect$contrast$lambda$47$sample(z, roundToInt, roundToInt2, bArr, i, i2, intIterator.nextInt());
            while (it.hasNext()) {
                int detect$contrast$lambda$47$sample2 = detect$contrast$lambda$47$sample(z, roundToInt, roundToInt2, bArr, i, i2, intIterator.nextInt());
                if (detect$contrast$lambda$47$sample < detect$contrast$lambda$47$sample2) {
                    detect$contrast$lambda$47$sample = detect$contrast$lambda$47$sample2;
                }
            }
            Iterator<Integer> it2 = new IntRange(-2, 2).iterator();
            if (it2.hasNext()) {
                IntIterator intIterator2 = (IntIterator) it2;
                int detect$contrast$lambda$47$sample3 = detect$contrast$lambda$47$sample(z, roundToInt, roundToInt2, bArr, i, i2, intIterator2.nextInt());
                while (it2.hasNext()) {
                    int detect$contrast$lambda$47$sample4 = detect$contrast$lambda$47$sample(z, roundToInt, roundToInt2, bArr, i, i2, intIterator2.nextInt());
                    if (detect$contrast$lambda$47$sample3 > detect$contrast$lambda$47$sample4) {
                        detect$contrast$lambda$47$sample3 = detect$contrast$lambda$47$sample4;
                    }
                }
                arrayList.add(Double.valueOf(detect$contrast$lambda$47$sample - detect$contrast$lambda$47$sample3));
            } else {
                throw new NoSuchElementException();
            }
        }
        return lessonTableDetector.median(arrayList);
    }

    private static final int detect$contrast$lambda$47$sample(boolean z, int i, int i2, byte[] bArr, int i3, int i4, int i5) {
        if (z) {
            i += i5;
        } else {
            i2 += i5;
        }
        return detect$tone(bArr, i3, i4, i, i2);
    }

    private static final byte[] detect$bytes(int i, int i2, Mat mat) {
        byte[] bArr = new byte[i * i2];
        mat.get(0, 0, bArr);
        return bArr;
    }

    private static final double detect$coverage(int i, int i2, byte[] bArr, double d, int i3, double d2, double d3, boolean z) {
        int i4 = 0;
        int max = Math.max(0, (int) Math.ceil(d2));
        int min = Math.min(z ? i - 1 : i2 - 1, (int) Math.floor(d3));
        if (min < max) {
            return 0.0d;
        }
        int max2 = Math.max(0, MathKt.roundToInt(d) - i3);
        int min2 = Math.min(z ? i2 - 1 : i - 1, MathKt.roundToInt(d) + i3);
        Iterable intRange = new IntRange(max, min);
        if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
            Iterator it = intRange.iterator();
            while (it.hasNext()) {
                int nextInt = ((IntIterator) it).nextInt();
                Iterable intRange2 = new IntRange(max2, min2);
                if (!(intRange2 instanceof Collection) || !((Collection) intRange2).isEmpty()) {
                    Iterator it2 = intRange2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            int nextInt2 = ((IntIterator) it2).nextInt();
                            if (bArr[z ? (nextInt2 * i) + nextInt : nextInt2 + (nextInt * i)] != 0) {
                                i4++;
                                if (i4 < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                    }
                }
            }
        }
        return i4 / ((min - max) + 1);
    }

    private static final List<Double> detect$bounded(List<Double> list, int i, double d) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            double doubleValue = ((Number) obj).doubleValue();
            if (doubleValue > d && doubleValue < i - d) {
                arrayList.add(obj);
            }
        }
        List<Double> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        mutableList.add(0, Double.valueOf(0.0d));
        mutableList.add(Double.valueOf(i));
        return mutableList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x00f5, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final boolean detect$partialRow(int r19, java.util.List<com.example.xie.workbench.lesson.LessonTableDetector.Segment> r20, java.util.List<com.example.xie.workbench.lesson.LessonTableDetector.Segment> r21, double r22, double r24, double r26, byte[] r28, int r29, double r30, double r32) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.lesson.LessonTableDetector.detect$partialRow(int, java.util.List, java.util.List, double, double, double, byte[], int, double, double):boolean");
    }

    private static final double detect$ink(double d, byte[] bArr, int i, int i2, double d2, double d3, double d4, boolean z) {
        int i3;
        int i4;
        int roundToInt = MathKt.roundToInt(d3) + 3;
        int roundToInt2 = MathKt.roundToInt(d4) - 3;
        if (roundToInt2 < roundToInt) {
            return 0.0d;
        }
        int roundToInt3 = MathKt.roundToInt(d2);
        Iterable intRange = new IntRange(roundToInt, roundToInt2);
        int i5 = 0;
        if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
            Iterator it = intRange.iterator();
            int i6 = 0;
            while (it.hasNext()) {
                int nextInt = ((IntIterator) it).nextInt();
                Iterator<Integer> it2 = new IntRange(-9, 9).iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                IntIterator intIterator = (IntIterator) it2;
                int detect$ink$lambda$78$sample$75 = detect$ink$lambda$78$sample$75(z, roundToInt3, nextInt, bArr, i, i2, intIterator.nextInt());
                while (true) {
                    i3 = detect$ink$lambda$78$sample$75;
                    while (it2.hasNext()) {
                        detect$ink$lambda$78$sample$75 = detect$ink$lambda$78$sample$75(z, roundToInt3, nextInt, bArr, i, i2, intIterator.nextInt());
                        if (i3 < detect$ink$lambda$78$sample$75) {
                            break;
                        }
                    }
                }
                Iterator<Integer> it3 = new IntRange(-3, 3).iterator();
                if (!it3.hasNext()) {
                    throw new NoSuchElementException();
                }
                IntIterator intIterator2 = (IntIterator) it3;
                int detect$ink$lambda$78$sample$752 = detect$ink$lambda$78$sample$75(z, roundToInt3, nextInt, bArr, i, i2, intIterator2.nextInt());
                while (true) {
                    i4 = detect$ink$lambda$78$sample$752;
                    while (it3.hasNext()) {
                        detect$ink$lambda$78$sample$752 = detect$ink$lambda$78$sample$75(z, roundToInt3, nextInt, bArr, i, i2, intIterator2.nextInt());
                        if (i4 > detect$ink$lambda$78$sample$752) {
                            break;
                        }
                    }
                }
                if (i3 - i4 > 0.4d * d && (i6 = i6 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            i5 = i6;
        }
        return i5 / ((roundToInt2 - roundToInt) + 1);
    }

    private static final int detect$ink$lambda$78$sample$75(boolean z, int i, int i2, byte[] bArr, int i3, int i4, int i5) {
        int i6 = i + i5;
        return z ? detect$tone(bArr, i3, i4, i6, i2) : detect$tone(bArr, i3, i4, i2, i6);
    }

    public final List<LessonElement> cells$app(List<Integer> xs, List<Integer> ys, boolean[][] h, boolean[][] v, float width, float height) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean[][] zArr;
        int i8;
        int i9;
        int i10;
        boolean[][] v2 = v;
        Intrinsics.checkNotNullParameter(xs, "xs");
        Intrinsics.checkNotNullParameter(ys, "ys");
        Intrinsics.checkNotNullParameter(h, "h");
        Intrinsics.checkNotNullParameter(v2, "v");
        int size = ys.size();
        int i11 = size - 1;
        int size2 = xs.size();
        int i12 = size2 - 1;
        boolean[][] zArr2 = new boolean[i11][];
        for (int i13 = 0; i13 < i11; i13++) {
            zArr2[i13] = new boolean[i12];
        }
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        while (i14 < i11) {
            int i15 = 0;
            while (i15 < i12) {
                if (zArr2[i14][i15]) {
                    i = i14;
                    i2 = i15;
                } else {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    ArrayDeque arrayDeque = new ArrayDeque();
                    cells$add$88(i11, i12, zArr2, arrayDeque, i14, i15);
                    i = i14;
                    i2 = i15;
                    while (!arrayDeque.isEmpty()) {
                        Pair pair = (Pair) arrayDeque.removeFirst();
                        int intValue = ((Number) pair.component1()).intValue();
                        int intValue2 = ((Number) pair.component2()).intValue();
                        linkedHashSet.add(TuplesKt.m451to(Integer.valueOf(intValue), Integer.valueOf(intValue2)));
                        if (intValue2 > 0) {
                            boolean[] zArr3 = v2[intValue];
                            i8 = intValue2;
                            i9 = intValue;
                            int i16 = i8 - 1;
                            if (!zArr3[i16]) {
                                cells$add$88(i11, i12, zArr2, arrayDeque, i9, i16);
                            }
                        } else {
                            i8 = intValue2;
                            i9 = intValue;
                        }
                        if (i8 < size2 - 2 && !v2[i9][i8]) {
                            cells$add$88(i11, i12, zArr2, arrayDeque, i9, i8 + 1);
                        }
                        int i17 = i9;
                        if (i17 > 0) {
                            int i18 = i17 - 1;
                            if (!h[i18][i8]) {
                                i10 = i8;
                                cells$add$88(i11, i12, zArr2, arrayDeque, i18, i10);
                                if (i17 < size - 2 && !h[i17][i10]) {
                                    cells$add$88(i11, i12, zArr2, arrayDeque, i17 + 1, i10);
                                }
                            }
                        }
                        i10 = i8;
                        if (i17 < size - 2) {
                            cells$add$88(i11, i12, zArr2, arrayDeque, i17 + 1, i10);
                        }
                    }
                    while (!linkedHashSet.isEmpty()) {
                        final Comparator comparator = new Comparator() { // from class: com.example.xie.workbench.lesson.LessonTableDetector$cells$$inlined$compareBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return ComparisonsKt.compareValues((Comparable) ((Pair) t).getFirst(), (Comparable) ((Pair) t2).getFirst());
                            }
                        };
                        Pair pair2 = (Pair) CollectionsKt.minWithOrThrow(linkedHashSet, new Comparator() { // from class: com.example.xie.workbench.lesson.LessonTableDetector$cells$$inlined$thenBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                int compare = comparator.compare(t, t2);
                                return compare != 0 ? compare : ComparisonsKt.compareValues((Comparable) ((Pair) t).getSecond(), (Comparable) ((Pair) t2).getSecond());
                            }
                        });
                        int intValue3 = ((Number) pair2.component1()).intValue();
                        int intValue4 = ((Number) pair2.component2()).intValue();
                        int i19 = intValue4;
                        while (true) {
                            i3 = i19 + 1;
                            if (!linkedHashSet.contains(TuplesKt.m451to(Integer.valueOf(intValue3), Integer.valueOf(i3)))) {
                                break;
                            }
                            i19 = i3;
                        }
                        int i20 = intValue3;
                        while (true) {
                            i4 = i20 + 1;
                            i5 = size;
                            if (i4 >= i11) {
                                i6 = i11;
                                break;
                            }
                            Iterable intRange = new IntRange(intValue4, i19);
                            i6 = i11;
                            if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
                                Iterator it = intRange.iterator();
                                while (it.hasNext()) {
                                    Iterator it2 = it;
                                    if (!linkedHashSet.contains(TuplesKt.m451to(Integer.valueOf(i4), Integer.valueOf(((IntIterator) it).nextInt())))) {
                                        break;
                                    }
                                    it = it2;
                                }
                            }
                            i20 = i4;
                            size = i5;
                            i11 = i6;
                        }
                        if (intValue3 <= i20) {
                            int i21 = intValue3;
                            while (true) {
                                if (intValue4 <= i19) {
                                    int i22 = intValue4;
                                    i7 = i12;
                                    while (true) {
                                        zArr = zArr2;
                                        linkedHashSet.remove(TuplesKt.m451to(Integer.valueOf(i21), Integer.valueOf(i22)));
                                        if (i22 == i19) {
                                            break;
                                        }
                                        i22++;
                                        zArr2 = zArr;
                                    }
                                } else {
                                    i7 = i12;
                                    zArr = zArr2;
                                }
                                if (i21 == i20) {
                                    break;
                                }
                                i21++;
                                i12 = i7;
                                zArr2 = zArr;
                            }
                        } else {
                            i7 = i12;
                            zArr = zArr2;
                        }
                        float intValue5 = ((xs.get(intValue4).intValue() - ((Number) CollectionsKt.first((List) xs)).intValue()) / (((Number) CollectionsKt.last((List) xs)).intValue() - ((Number) CollectionsKt.first((List) xs)).intValue())) * width;
                        float intValue6 = ((ys.get(intValue3).intValue() - ((Number) CollectionsKt.first((List) ys)).intValue()) / (((Number) CollectionsKt.last((List) ys)).intValue() - ((Number) CollectionsKt.first((List) ys)).intValue())) * height;
                        float intValue7 = ((xs.get(i3).intValue() - xs.get(intValue4).intValue()) / (((Number) CollectionsKt.last((List) xs)).intValue() - ((Number) CollectionsKt.first((List) xs)).intValue())) * width;
                        float intValue8 = ((ys.get(i4).intValue() - ys.get(intValue3).intValue()) / (((Number) CollectionsKt.last((List) ys)).intValue() - ((Number) CollectionsKt.first((List) ys)).intValue())) * height;
                        int i23 = (i20 - intValue3) + 1;
                        int i24 = (i19 - intValue4) + 1;
                        IntRange intRange2 = new IntRange(intValue4, i3);
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange2, 10));
                        Iterator<Integer> it3 = intRange2.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(Float.valueOf((xs.get(((IntIterator) it3).nextInt()).intValue() - xs.get(intValue4).intValue()) / (xs.get(i3).intValue() - xs.get(intValue4).intValue())));
                        }
                        ArrayList arrayList3 = arrayList2;
                        IntRange intRange3 = new IntRange(intValue3, i4);
                        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange3, 10));
                        Iterator<Integer> it4 = intRange3.iterator();
                        while (it4.hasNext()) {
                            arrayList4.add(Float.valueOf((ys.get(((IntIterator) it4).nextInt()).intValue() - ys.get(intValue3).intValue()) / (ys.get(i4).intValue() - ys.get(intValue3).intValue())));
                        }
                        arrayList.add(new LessonElement(null, intValue5, intValue6, intValue7, intValue8, intValue3, intValue4, i23, i24, 0, 0.0f, false, null, null, arrayList3, arrayList4, null, 0, 212481, null));
                        size = i5;
                        i11 = i6;
                        i12 = i7;
                        zArr2 = zArr;
                    }
                }
                i15 = i2 + 1;
                v2 = v;
                i14 = i;
                size = size;
                i11 = i11;
                i12 = i12;
                zArr2 = zArr2;
            }
            i14++;
            v2 = v;
        }
        return arrayList;
    }

    private static final void cells$add$88(int i, int i2, boolean[][] zArr, ArrayDeque<Pair<Integer, Integer>> arrayDeque, int i3, int i4) {
        if (i3 < 0 || i3 >= i || i4 < 0 || i4 >= i2) {
            return;
        }
        boolean[] zArr2 = zArr[i3];
        if (zArr2[i4]) {
            return;
        }
        zArr2[i4] = true;
        arrayDeque.add(TuplesKt.m451to(Integer.valueOf(i3), Integer.valueOf(i4)));
    }
}
