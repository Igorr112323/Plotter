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
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.opencv.android.OpenCVLoader;
import org.opencv.android.Utils;
import org.opencv.core.CvType;
import org.opencv.core.Mat;
import org.opencv.core.MatOfInt;
import org.opencv.core.MatOfPoint;
import org.opencv.core.MatOfPoint2f;
import org.opencv.core.Point;
import org.opencv.core.Scalar;
import org.opencv.core.Size;
import org.opencv.imgproc.Imgproc;
import org.opencv.imgproc.LineSegmentDetector;

/* JADX INFO: compiled from: LessonTableDetector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0018\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003\"#$B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0016\u0010\n\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0002J0\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000e0\f2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015J]\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b \u0010!¨\u0006%"}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonTableDetector;", "", "<init>", "()V", "cross", "", PDPageLabelRange.STYLE_LETTERS_LOWER, "Lorg/opencv/core/Point;", OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "minus", "median", "values", "", "clusters", "Lkotlin/Pair;", "gap", "detect", "Lcom/example/xie/workbench/lesson/LessonTableDetector$Result;", "bitmap", "Landroid/graphics/Bitmap;", "width", "", "height", "cells", "Lcom/example/xie/workbench/lesson/LessonElement;", "xs", "", "ys", OperatorName.CLOSE_PATH, "", "", OperatorName.CURVE_TO_REPLICATE_INITIAL_POINT, "cells$app", "(Ljava/util/List;Ljava/util/List;[[Z[[ZFF)Ljava/util/List;", "Result", "Segment", "Line", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class LessonTableDetector {
    public static final int $stable = 0;
    public static final LessonTableDetector INSTANCE = new LessonTableDetector();

    /* JADX INFO: compiled from: LessonTableDetector.kt */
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
            float fMin = ((PointF) it.next()).x;
            while (it.hasNext()) {
                fMin = Math.min(fMin, ((PointF) it.next()).x);
            }
            int iFloor = (int) Math.floor(fMin);
            Iterator<T> it2 = this.sourceCorners.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            float fMin2 = ((PointF) it2.next()).y;
            while (it2.hasNext()) {
                fMin2 = Math.min(fMin2, ((PointF) it2.next()).y);
            }
            int iFloor2 = (int) Math.floor(fMin2);
            Iterator<T> it3 = this.sourceCorners.iterator();
            if (!it3.hasNext()) {
                throw new NoSuchElementException();
            }
            float fMax = ((PointF) it3.next()).x;
            while (it3.hasNext()) {
                fMax = Math.max(fMax, ((PointF) it3.next()).x);
            }
            int iCeil = (int) Math.ceil(fMax);
            Iterator<T> it4 = this.sourceCorners.iterator();
            if (it4.hasNext()) {
                float fMax2 = ((PointF) it4.next()).y;
                while (it4.hasNext()) {
                    fMax2 = Math.max(fMax2, ((PointF) it4.next()).y);
                }
                this.crop = new Rect(iFloor, iFloor2, iCeil, (int) Math.ceil(fMax2));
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

    /* JADX INFO: compiled from: LessonTableDetector.kt */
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

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Point getA() {
            return this.a;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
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
            return Math.abs(this.b.f1909x - this.a.f1909x);
        }

        public final double getDy() {
            return Math.abs(this.b.f1910y - this.a.f1910y);
        }

        public final double getLength() {
            return Math.hypot(getDx(), getDy());
        }

        public final double getX() {
            return (this.a.f1909x + this.b.f1909x) / 2.0d;
        }

        public final double getY() {
            return (this.a.f1910y + this.b.f1910y) / 2.0d;
        }
    }

    /* JADX INFO: compiled from: LessonTableDetector.kt */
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

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Point getP() {
            return this.p;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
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
        return (a.f1909x * b.f1910y) - (a.f1910y * b.f1909x);
    }

    private final Point minus(Point a, Point b) {
        return new Point(a.f1909x - b.f1909x, a.f1910y - b.f1910y);
    }

    private final double median(List<Double> values) {
        List listSorted = CollectionsKt.sorted(values);
        if (listSorted.isEmpty()) {
            return 0.0d;
        }
        return listSorted.size() % 2 == 0 ? (((Number) listSorted.get((listSorted.size() / 2) - 1)).doubleValue() + ((Number) listSorted.get(listSorted.size() / 2)).doubleValue()) / 2.0d : ((Number) listSorted.get(listSorted.size() / 2)).doubleValue();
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
            double dDoubleValue = 0.0d;
            if (!it.hasNext()) {
                break;
            }
            Pair pair = (Pair) it.next();
            List list = (List) CollectionsKt.lastOrNull((List) arrayList);
            if (list != null) {
                double dDoubleValue2 = ((Number) pair.getFirst()).doubleValue();
                List<Pair> list2 = list;
                double dDoubleValue3 = 0.0d;
                for (Pair pair2 : list2) {
                    dDoubleValue3 += ((Number) pair2.getFirst()).doubleValue() * ((Number) pair2.getSecond()).doubleValue();
                }
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    dDoubleValue += ((Number) ((Pair) it2.next()).getSecond()).doubleValue();
                }
                if (dDoubleValue2 - (dDoubleValue3 / dDoubleValue) <= gap) {
                    list.add(pair);
                }
            }
            arrayList.add(CollectionsKt.mutableListOf(pair));
        }
        ArrayList<List> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (List<Pair> list3 : arrayList2) {
            double dDoubleValue4 = 0.0d;
            for (Pair pair3 : list3) {
                dDoubleValue4 += ((Number) pair3.getFirst()).doubleValue() * ((Number) pair3.getSecond()).doubleValue();
            }
            Iterator it3 = list3.iterator();
            double dDoubleValue5 = 0.0d;
            while (it3.hasNext()) {
                dDoubleValue5 += ((Number) ((Pair) it3.next()).getSecond()).doubleValue();
            }
            arrayList3.add(Double.valueOf(dDoubleValue4 / dDoubleValue5));
        }
        return arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00be A[Catch: all -> 0x1010, TryCatch #0 {all -> 0x1010, blocks: (B:13:0x0033, B:14:0x0060, B:16:0x0066, B:18:0x0090, B:26:0x00cc, B:22:0x00a1, B:24:0x00be, B:28:0x00d9, B:29:0x00f4, B:31:0x0100, B:32:0x0117, B:111:0x0383, B:112:0x0389, B:114:0x038f, B:115:0x0399, B:116:0x03ac, B:118:0x03b2, B:119:0x03d7, B:121:0x03f1, B:123:0x03f9, B:124:0x0411, B:126:0x0417, B:127:0x045a, B:129:0x0460, B:131:0x04ae, B:133:0x04ce, B:135:0x04de, B:137:0x0531, B:139:0x053d, B:140:0x05ab, B:141:0x05b7, B:142:0x05b8, B:144:0x05c5, B:145:0x05df, B:147:0x05eb, B:168:0x064f, B:169:0x0757, B:171:0x075d, B:173:0x0775, B:175:0x0788, B:177:0x0793, B:178:0x07a2, B:180:0x07a8, B:150:0x05f6, B:151:0x05fa, B:153:0x0600, B:155:0x0615, B:157:0x061f, B:161:0x0631, B:166:0x0642, B:167:0x064e), top: B:425:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:335:0x0dd7  */
    /* JADX WARN: Code duplicated, block: B:415:0x1018  */
    /* JADX WARN: Code duplicated, block: B:419:0x102c A[LOOP:46: B:417:0x1026->B:419:0x102c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:432:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:433:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [org.opencv.imgproc.LineSegmentDetector] */
    /* JADX WARN: Type inference failed for: r15v35 */
    /* JADX WARN: Type inference failed for: r15v36 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v9, types: [org.opencv.imgproc.LineSegmentDetector] */
    /* JADX WARN: Type inference failed for: r6v69, types: [java.lang.Object[], org.opencv.core.Point[]] */
    public final Result detect(Bitmap bitmap, float width, float height) throws Throwable {
        ?? r15;
        Bitmap bitmapCreateBitmap;
        Iterator it;
        int i;
        List list;
        int i2;
        int i3;
        byte[] bArr;
        ArrayList arrayList;
        double d;
        int i4;
        byte[] bArr2;
        ArrayList arrayList2;
        int i5;
        Iterator it2;
        double d2;
        Mat mat;
        Iterator it3;
        double d3;
        double dy;
        Mat mat2;
        Bitmap bitmap2 = bitmap;
        Intrinsics.checkNotNullParameter(bitmap2, "bitmap");
        if (width <= 0.0f || height <= 0.0f || bitmap2.getWidth() < 32 || bitmap2.getHeight() < 32) {
            throw new IllegalArgumentException("图片尺寸无效".toString());
        }
        if (!OpenCVLoader.initLocal()) {
            throw new IllegalStateException("表格识别引擎无法加载".toString());
        }
        ArrayList arrayList3 = new ArrayList();
        LineSegmentDetector lineSegmentDetectorCreateLineSegmentDetector = Imgproc.createLineSegmentDetector(1);
        try {
            Mat matDetect$mat = detect$mat(arrayList3);
            Utils.bitmapToMat(bitmap2, matDetect$mat);
            Mat matDetect$mat2 = detect$mat(arrayList3);
            Imgproc.cvtColor(matDetect$mat, matDetect$mat2, 11);
            int iMin = Math.min(bitmap2.getWidth(), bitmap2.getHeight());
            List<Segment> listDetect$segments = detect$segments(lineSegmentDetectorCreateLineSegmentDetector, arrayList3, matDetect$mat2);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : listDetect$segments) {
                Segment segment = (Segment) obj;
                Mat mat3 = matDetect$mat2;
                int i6 = iMin;
                if (segment.getDx() > Math.max(30.0d, ((double) bitmap2.getWidth()) * 0.055d)) {
                    double dy2 = segment.getDy();
                    if (dy2 >= segment.getDx() * 0.45d) {
                        dy = segment.getDy();
                        mat2 = matDetect$mat;
                        if (dy > Math.max(25.0d, ((double) bitmap2.getHeight()) * 0.027d)) {
                            dy = dy;
                            if (segment.getDx() < segment.getDy() * 0.45d) {
                            }
                        }
                    } else {
                        mat2 = matDetect$mat;
                        dy = dy2;
                    }
                    arrayList4.add(obj);
                } else {
                    dy = segment.getDy();
                    mat2 = matDetect$mat;
                    if (dy > Math.max(25.0d, ((double) bitmap2.getHeight()) * 0.027d)) {
                        dy = dy;
                        if (segment.getDx() < segment.getDy() * 0.45d) {
                            arrayList4.add(obj);
                        }
                    }
                }
                matDetect$mat = mat2;
                matDetect$mat2 = mat3;
                iMin = i6;
            }
            int i7 = iMin;
            Mat mat4 = matDetect$mat;
            ArrayList arrayList5 = arrayList4;
            Mat matZeros = Mat.zeros(matDetect$mat2.size(), CvType.CV_8UC1);
            arrayList3.add(matZeros);
            Iterator it4 = arrayList5.iterator();
            r15 = dy;
            while (true) {
                i = 3;
                if (!it4.hasNext()) {
                    try {
                        break;
                    } catch (Throwable th) {
                        th = th;
                        bitmapCreateBitmap = null;
                        if (bitmapCreateBitmap != null) {
                            bitmapCreateBitmap.recycle();
                            Unit unit = Unit.INSTANCE;
                        }
                        r15.clear();
                        it = arrayList3.iterator();
                        while (it.hasNext()) {
                            ((Mat) it.next()).release();
                        }
                        throw th;
                    }
                }
                Segment segment2 = (Segment) it4.next();
                Point a = segment2.getA();
                Point b = segment2.getB();
                Scalar scalar = new Scalar(255.0d);
                Imgproc.line(matZeros, a, b, scalar, 3);
                r15 = scalar;
            }
            double d4 = i7;
            int iMax = Math.max(5, MathKt.roundToInt(0.009d * d4)) | 1;
            Imgproc.morphologyEx(matZeros, matZeros, 3, detect$kernel(arrayList3, iMax, iMax));
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            try {
                int i8 = 2;
                Imgproc.findContours(matZeros, arrayList6, detect$mat(arrayList3), 1, 2);
                Iterator it5 = arrayList6.iterator();
                while (true) {
                    int i9 = i;
                    double d5 = d4;
                    if (!it5.hasNext()) {
                        Mat mat5 = mat4;
                        int i10 = i8;
                        Iterator it6 = arrayList6.iterator();
                        while (it6.hasNext()) {
                            ((MatOfPoint) it6.next()).release();
                        }
                        ArrayList<Pair> arrayList8 = arrayList7;
                        ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList8, 10));
                        for (Pair pair : arrayList8) {
                            arrayList9.add(new Triple(Integer.valueOf(detect$junctions(arrayList3, arrayList5, i7, (List) pair.getSecond())), pair.getFirst(), pair.getSecond()));
                        }
                        final Comparator comparator = new Comparator() { // from class: com.example.xie.workbench.lesson.LessonTableDetector$detect$$inlined$compareBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return ComparisonsKt.compareValues((Comparable) ((Triple) t).getFirst(), (Comparable) ((Triple) t2).getFirst());
                            }
                        };
                        Triple triple = (Triple) CollectionsKt.maxWithOrNull(arrayList9, new Comparator() { // from class: com.example.xie.workbench.lesson.LessonTableDetector$detect$$inlined$thenBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                int iCompare = comparator.compare(t, t2);
                                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues((Comparable) ((Triple) t).getSecond(), (Comparable) ((Triple) t2).getSecond());
                            }
                        });
                        if (triple == null || (list = (List) triple.getThird()) == null) {
                            throw new IllegalStateException("未识别到完整表格，请拍清四周框线".toString());
                        }
                        IntRange indices = CollectionsKt.getIndices(list);
                        ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
                        Iterator<Integer> it7 = indices.iterator();
                        while (it7.hasNext()) {
                            int iNextInt = ((IntIterator) it7).nextInt();
                            Point point = (Point) list.get(iNextInt);
                            Point pointMinus = INSTANCE.minus((Point) list.get((iNextInt + 1) % 4), point);
                            double dHypot = Math.hypot(pointMinus.f1909x, pointMinus.f1910y);
                            Point point2 = new Point(pointMinus.f1909x / dHypot, pointMinus.f1910y / dHypot);
                            ArrayList arrayList11 = new ArrayList();
                            Iterator it8 = arrayList5.iterator();
                            while (it8.hasNext()) {
                                Segment segment3 = (Segment) it8.next();
                                LessonTableDetector lessonTableDetector = INSTANCE;
                                Point pointMinus2 = lessonTableDetector.minus(segment3.getB(), segment3.getA());
                                double dAbs = Math.abs(lessonTableDetector.cross(point2, lessonTableDetector.minus(segment3.getA(), point)));
                                List list2 = list;
                                double dCross = lessonTableDetector.cross(point2, lessonTableDetector.minus(segment3.getB(), point));
                                Iterator<Integer> it9 = it7;
                                if (Math.max(dAbs, Math.abs(dCross)) < Math.max(6.0d, 0.01d * d5) && Math.abs(((pointMinus2.f1909x * point2.f1909x) + (pointMinus2.f1910y * point2.f1910y)) / segment3.getLength()) > 0.99d) {
                                    int iMax2 = Math.max(i10, (int) (segment3.getLength() / 8.0d));
                                    int i11 = 0;
                                    while (i11 < iMax2) {
                                        int i12 = iMax2;
                                        double d6 = ((double) i11) / ((double) (i12 - 1));
                                        Segment segment4 = segment3;
                                        arrayList11.add(new Point(segment3.getA().f1909x + (pointMinus2.f1909x * d6), segment4.getA().f1910y + (d6 * pointMinus2.f1910y)));
                                        i11++;
                                        iMax2 = i12;
                                        it8 = it8;
                                        segment3 = segment4;
                                        arrayList5 = arrayList5;
                                        point2 = point2;
                                    }
                                }
                                it7 = it9;
                                list = list2;
                                it8 = it8;
                                arrayList5 = arrayList5;
                                point2 = point2;
                                i10 = 2;
                            }
                            List list3 = list;
                            Iterator<Integer> it10 = it7;
                            ArrayList arrayList12 = arrayList5;
                            if (arrayList11.size() < 2) {
                                throw new IllegalArgumentException("表格外框不清晰，请重新拍摄".toString());
                            }
                            Point[] pointArr = (Point[]) arrayList11.toArray(new Point[0]);
                            MatOfPoint2f matOfPoint2f = new MatOfPoint2f((Point[]) Arrays.copyOf(pointArr, pointArr.length));
                            arrayList3.add(matOfPoint2f);
                            Mat matDetect$mat3 = detect$mat(arrayList3);
                            Imgproc.fitLine(matOfPoint2f, matDetect$mat3, 7, 0.0d, 0.01d, 0.01d);
                            float[] fArr = new float[4];
                            matDetect$mat3.get(0, 0, fArr);
                            arrayList10.add(new Line(new Point(fArr[2], fArr[i9]), new Point(fArr[0], fArr[1])));
                            it7 = it10;
                            list = list3;
                            arrayList5 = arrayList12;
                            i10 = 2;
                        }
                        ArrayList arrayList13 = arrayList10;
                        ArrayList arrayList14 = new ArrayList(4);
                        int i13 = 0;
                        for (int i14 = 4; i13 < i14; i14 = 4) {
                            arrayList14.add(detect$intersection((Line) arrayList13.get((i13 + 3) % i14), (Line) arrayList13.get(i13)));
                            i13++;
                        }
                        ArrayList arrayList15 = arrayList14;
                        ArrayList<Point> arrayList16 = arrayList15;
                        if (!(arrayList16 instanceof Collection) || !arrayList16.isEmpty()) {
                            for (Point point3 : arrayList16) {
                                if (Math.abs(point3.f1909x) <= Double.MAX_VALUE && Math.abs(point3.f1910y) <= Double.MAX_VALUE) {
                                    double width2 = ((double) bitmap.getWidth()) + 5.0d;
                                    double d7 = point3.f1909x;
                                    if (-5.0d <= d7 && d7 <= width2) {
                                        double height2 = ((double) bitmap.getHeight()) + 5.0d;
                                        double d8 = point3.f1910y;
                                        if (-5.0d > d8 || d8 > height2) {
                                        }
                                    }
                                }
                                throw new IllegalArgumentException("请拍全表格四周框线".toString());
                            }
                        }
                        int iCoerceAtLeast = RangesKt.coerceAtLeast(MathKt.roundToInt((detect$distance((Point) arrayList15.get(0), (Point) arrayList15.get(1)) + detect$distance((Point) arrayList15.get(i9), (Point) arrayList15.get(2))) / 2.0d), 32);
                        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(MathKt.roundToInt((detect$distance((Point) arrayList15.get(0), (Point) arrayList15.get(3)) + detect$distance((Point) arrayList15.get(1), (Point) arrayList15.get(2))) / 2.0d), 32);
                        Point[] pointArr2 = (Point[]) arrayList15.toArray(new Point[0]);
                        MatOfPoint2f matOfPoint2f2 = new MatOfPoint2f((Point[]) Arrays.copyOf(pointArr2, pointArr2.length));
                        arrayList3.add(matOfPoint2f2);
                        double d9 = iCoerceAtLeast;
                        double d10 = d9 - 1.0d;
                        double d11 = iCoerceAtLeast2;
                        int i15 = iCoerceAtLeast;
                        int i16 = iCoerceAtLeast2;
                        double d12 = d11 - 1.0d;
                        double d13 = d10;
                        MatOfPoint2f matOfPoint2f3 = new MatOfPoint2f(new Point(0.0d, 0.0d), new Point(d10, 0.0d), new Point(d10, d12), new Point(0.0d, d12));
                        arrayList3.add(matOfPoint2f3);
                        Mat perspectiveTransform = Imgproc.getPerspectiveTransform(matOfPoint2f2, matOfPoint2f3);
                        arrayList3.add(perspectiveTransform);
                        Mat matDetect$mat4 = detect$mat(arrayList3);
                        double d14 = d9;
                        Imgproc.warpPerspective(mat5, matDetect$mat4, perspectiveTransform, new Size(d9, d11), 1, 1);
                        Mat matDetect$mat5 = detect$mat(arrayList3);
                        Imgproc.cvtColor(matDetect$mat4, matDetect$mat5, 11);
                        List<Segment> listDetect$segments2 = detect$segments(lineSegmentDetectorCreateLineSegmentDetector, arrayList3, matDetect$mat5);
                        ArrayList arrayList17 = new ArrayList();
                        for (Object obj2 : listDetect$segments2) {
                            Segment segment5 = (Segment) obj2;
                            if (segment5.getDx() > Math.max(20.0d, d14 * 0.03d) && segment5.getDy() < segment5.getDx() * 0.035d) {
                                arrayList17.add(obj2);
                            }
                        }
                        ArrayList<Segment> arrayList18 = arrayList17;
                        ArrayList arrayList19 = new ArrayList();
                        for (Object obj3 : listDetect$segments2) {
                            Segment segment6 = (Segment) obj3;
                            double d15 = d14;
                            LineSegmentDetector lineSegmentDetector = lineSegmentDetectorCreateLineSegmentDetector;
                            ArrayList arrayList20 = arrayList15;
                            if (segment6.getDy() > Math.max(16.0d, d11 * 0.015d) && segment6.getDx() < segment6.getDy() * 0.06d) {
                                arrayList19.add(obj3);
                            }
                            lineSegmentDetectorCreateLineSegmentDetector = lineSegmentDetector;
                            arrayList15 = arrayList20;
                            d14 = d15;
                        }
                        double d16 = d14;
                        r15 = lineSegmentDetectorCreateLineSegmentDetector;
                        ArrayList arrayList21 = arrayList15;
                        ArrayList arrayList22 = arrayList19;
                        byte[] bArr3 = new byte[i15 * i16];
                        matDetect$mat5.get(0, 0, bArr3);
                        ArrayList arrayList23 = new ArrayList();
                        for (Object obj4 : arrayList18) {
                            if (((Segment) obj4).getDx() > 0.1d * d16) {
                                arrayList23.add(obj4);
                            }
                        }
                        ArrayList arrayList24 = arrayList23;
                        ArrayList arrayList25 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList24, 10));
                        Iterator it11 = arrayList24.iterator();
                        while (it11.hasNext()) {
                            int i17 = i15;
                            int i18 = i16;
                            arrayList25.add(Double.valueOf(detect$contrast(bArr3, i18, i17, (Segment) it11.next(), false)));
                            i15 = i17;
                            i16 = i18;
                        }
                        int i19 = i15;
                        int i20 = i16;
                        double dMax = Math.max(8.0d, median(arrayList25));
                        Mat matZeros2 = Mat.zeros(i20, i19, CvType.CV_8UC1);
                        arrayList3.add(matZeros2);
                        for (Segment segment7 : arrayList18) {
                            Imgproc.line(matZeros2, segment7.getA(), segment7.getB(), new Scalar(255.0d));
                            dMax = dMax;
                        }
                        double d17 = dMax;
                        double dMax2 = Math.max(3.0d, d11 * 0.0067d);
                        double dMax3 = Math.max(3.0d, 0.0095d * d16);
                        Intrinsics.checkNotNull(matZeros2);
                        byte[] bArrDetect$bytes = detect$bytes(i19, i20, matZeros2);
                        double dMax4 = Math.max(5.0d, 0.008d * d11);
                        ArrayList arrayList26 = new ArrayList();
                        for (Object obj5 : arrayList22) {
                            ArrayList arrayList27 = arrayList22;
                            double d18 = dMax4;
                            if (detect$contrast(bArr3, i20, i19, (Segment) obj5, true) < (1.6d * d17) + 10.0d) {
                                arrayList26.add(obj5);
                            }
                            arrayList22 = arrayList27;
                            dMax4 = d18;
                        }
                        ArrayList arrayList28 = arrayList22;
                        double d19 = dMax4;
                        ArrayList arrayList29 = arrayList26;
                        ArrayList<Segment> arrayList30 = arrayList18;
                        ArrayList arrayList31 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList30, 10));
                        for (Segment segment8 : arrayList30) {
                            arrayList31.add(TuplesKt.m451to(Double.valueOf(segment8.getY()), Double.valueOf(segment8.getDx())));
                        }
                        List<Double> listClusters = clusters(arrayList31, dMax2);
                        ArrayList arrayList32 = new ArrayList();
                        Iterator it12 = listClusters.iterator();
                        while (it12.hasNext()) {
                            Object next = it12.next();
                            double dDoubleValue = ((Number) next).doubleValue();
                            int i21 = i19;
                            int i22 = i20;
                            byte[] bArr4 = bArrDetect$bytes;
                            double d20 = d13;
                            if (detect$coverage(i21, i22, bArrDetect$bytes, dDoubleValue, 3, 0.0d, d13, true) <= 0.42d) {
                                double d21 = d19;
                                byte[] bArr5 = bArr3;
                                double d22 = dMax2;
                                arrayList2 = arrayList18;
                                arrayList = arrayList29;
                                it2 = it12;
                                i5 = i21;
                                d19 = d21;
                                d = d22;
                                bArr2 = bArr5;
                                i4 = i22;
                                d2 = dMax3;
                                if (detect$partialRow(i21, arrayList, arrayList2, d21, d22, d17, bArr5, i22, dMax3, dDoubleValue)) {
                                }
                                dMax3 = d2;
                                bArr3 = bArr2;
                                it12 = it2;
                                arrayList18 = arrayList2;
                                d13 = d20;
                                bArrDetect$bytes = bArr4;
                                i19 = i5;
                                i20 = i4;
                                dMax2 = d;
                                arrayList29 = arrayList;
                            } else {
                                arrayList = arrayList29;
                                d = dMax2;
                                i4 = i22;
                                bArr2 = bArr3;
                                arrayList2 = arrayList18;
                                i5 = i21;
                                it2 = it12;
                                d2 = dMax3;
                            }
                            arrayList32.add(next);
                            dMax3 = d2;
                            bArr3 = bArr2;
                            it12 = it2;
                            arrayList18 = arrayList2;
                            d13 = d20;
                            bArrDetect$bytes = bArr4;
                            i19 = i5;
                            i20 = i4;
                            dMax2 = d;
                            arrayList29 = arrayList;
                        }
                        ArrayList arrayList33 = arrayList29;
                        ArrayList arrayList34 = arrayList18;
                        double d23 = dMax2;
                        byte[] bArr6 = bArr3;
                        int i23 = i20;
                        double d24 = dMax3;
                        int i24 = i19;
                        List<Double> listDetect$bounded = detect$bounded(arrayList32, i23 - 1, d23);
                        ArrayList arrayList35 = new ArrayList();
                        Iterator it13 = arrayList33.iterator();
                        while (it13.hasNext()) {
                            Object next2 = it13.next();
                            Segment segment9 = (Segment) next2;
                            Iterator it14 = it13;
                            byte[] bArr7 = bArr6;
                            Mat mat6 = matDetect$mat4;
                            double dMin = Math.min(segment9.getA().f1910y, segment9.getB().f1910y);
                            double dMax5 = Math.max(segment9.getA().f1910y, segment9.getB().f1910y);
                            Iterator it15 = listDetect$bounded.iterator();
                            if (!it15.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            Object next3 = it15.next();
                            if (it15.hasNext()) {
                                double dAbs2 = Math.abs(((Number) next3).doubleValue() - dMin);
                                do {
                                    Object next4 = it15.next();
                                    Object obj6 = next3;
                                    double dAbs3 = Math.abs(((Number) next4).doubleValue() - dMin);
                                    if (Double.compare(dAbs2, dAbs3) > 0) {
                                        dAbs2 = dAbs3;
                                        next3 = next4;
                                    } else {
                                        next3 = obj6;
                                    }
                                } while (it15.hasNext());
                            }
                            double dDoubleValue2 = ((Number) next3).doubleValue();
                            Iterator it16 = listDetect$bounded.iterator();
                            if (!it16.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            Object next5 = it16.next();
                            if (it16.hasNext()) {
                                double dAbs4 = Math.abs(((Number) next5).doubleValue() - dMax5);
                                do {
                                    Object next6 = it16.next();
                                    Object obj7 = next5;
                                    double dAbs5 = Math.abs(((Number) next6).doubleValue() - dMax5);
                                    if (Double.compare(dAbs4, dAbs5) > 0) {
                                        dAbs4 = dAbs5;
                                        next5 = next6;
                                    } else {
                                        next5 = obj7;
                                    }
                                } while (it16.hasNext());
                            }
                            double dDoubleValue3 = ((Number) next5).doubleValue();
                            if (dDoubleValue2 != dDoubleValue3 && Math.abs(dDoubleValue2 - dMin) < d19 && Math.abs(dDoubleValue3 - dMax5) < d19) {
                                arrayList35.add(next2);
                            }
                            it13 = it14;
                            matDetect$mat4 = mat6;
                            bArr6 = bArr7;
                        }
                        byte[] bArr8 = bArr6;
                        Mat mat7 = matDetect$mat4;
                        ArrayList<Segment> arrayList36 = arrayList35;
                        ArrayList arrayList37 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList36, 10));
                        for (Segment segment10 : arrayList36) {
                            arrayList37.add(TuplesKt.m451to(Double.valueOf(segment10.getX()), Double.valueOf(segment10.getDy())));
                        }
                        List<Double> listClusters2 = clusters(arrayList37, d24);
                        int i25 = i24 - 1;
                        List<Double> listDetect$bounded2 = detect$bounded(listClusters2, i25, d24);
                        if (listDetect$bounded.size() < 2 || listDetect$bounded2.size() < 2 || arrayList34.isEmpty() || arrayList28.isEmpty()) {
                            throw new IllegalArgumentException("未识别到完整格子，请重拍清晰框线".toString());
                        }
                        if (listDetect$bounded.size() > 301 || listDetect$bounded2.size() > 101 || (listDetect$bounded.size() - 1) * (listDetect$bounded2.size() - 1) > 3000) {
                            throw new IllegalArgumentException("格子过多，请先裁剪图片".toString());
                        }
                        Mat matZeros3 = Mat.zeros(i23, i24, CvType.CV_8UC1);
                        arrayList3.add(matZeros3);
                        ArrayList<Segment> arrayList38 = new ArrayList();
                        for (Object obj8 : arrayList33) {
                            Segment segment11 = (Segment) obj8;
                            double d25 = d24;
                            List<Double> list4 = listDetect$bounded2;
                            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                Iterator it17 = list4.iterator();
                                while (it17.hasNext()) {
                                    if (Math.abs(((Number) it17.next()).doubleValue() - segment11.getX()) < d25) {
                                        arrayList38.add(obj8);
                                        break;
                                    }
                                }
                            }
                            d24 = d25;
                        }
                        for (Segment segment12 : arrayList38) {
                            Imgproc.line(matZeros3, segment12.getA(), segment12.getB(), new Scalar(255.0d));
                        }
                        Imgproc.dilate(matZeros2, matZeros2, detect$kernel(arrayList3, 1, 5));
                        Imgproc.morphologyEx(matZeros2, matZeros2, 3, detect$kernel(arrayList3, Math.max(9, MathKt.roundToInt(0.08d * d16)), 1));
                        Imgproc.dilate(matZeros3, matZeros3, detect$kernel(arrayList3, 5, 1));
                        Imgproc.morphologyEx(matZeros3, matZeros3, 3, detect$kernel(arrayList3, 1, Math.max(9, MathKt.roundToInt(0.025d * d11))));
                        byte[] bArrDetect$bytes2 = detect$bytes(i24, i23, matZeros2);
                        Intrinsics.checkNotNull(matZeros3);
                        byte[] bArrDetect$bytes3 = detect$bytes(i24, i23, matZeros3);
                        int size = listDetect$bounded.size() - 2;
                        boolean[][] zArr = new boolean[size][];
                        int i26 = 0;
                        while (i26 < size) {
                            int size2 = listDetect$bounded2.size() - 1;
                            boolean[] zArr2 = new boolean[size2];
                            int i27 = 0;
                            while (i27 < size2) {
                                int i28 = i27 + 1;
                                int i29 = i24;
                                int i30 = i23;
                                zArr2[i27] = detect$coverage(i29, i30, bArrDetect$bytes2, listDetect$bounded.get(i26 + 1).doubleValue(), 4, listDetect$bounded2.get(i27).doubleValue() + 3.0d, listDetect$bounded2.get(i28).doubleValue() - 3.0d, true) > 0.5d;
                                i27 = i28;
                                i24 = i29;
                                i23 = i30;
                            }
                            zArr[i26] = zArr2;
                            i26++;
                            i24 = i24;
                            i23 = i23;
                        }
                        int i31 = i24;
                        int i32 = i23;
                        int size3 = listDetect$bounded.size() - 1;
                        boolean[][] zArr3 = new boolean[size3][];
                        int i33 = 0;
                        while (i33 < size3) {
                            int size4 = listDetect$bounded2.size() - 2;
                            boolean[] zArr4 = new boolean[size4];
                            int i34 = 0;
                            while (i34 < size4) {
                                int i35 = i34 + 1;
                                byte[] bArr9 = bArrDetect$bytes3;
                                zArr4[i34] = detect$coverage(i31, i32, bArr9, listDetect$bounded2.get(i35).doubleValue(), 5, listDetect$bounded.get(i33).doubleValue() + 3.0d, listDetect$bounded.get(i33 + 1).doubleValue() - 3.0d, false) > 0.6d;
                                i34 = i35;
                                bArrDetect$bytes3 = bArr9;
                            }
                            zArr3[i33] = zArr4;
                            i33++;
                            bArrDetect$bytes3 = bArrDetect$bytes3;
                        }
                        boolean[][] zArr5 = zArr3;
                        ArrayList arrayList39 = new ArrayList(zArr5.length);
                        for (boolean[] zArr6 : zArr5) {
                            arrayList39.add((boolean[]) zArr6.clone());
                        }
                        ArrayList arrayList40 = arrayList39;
                        int lastIndex = ArraysKt.getLastIndex(zArr3);
                        for (int i36 = 1; i36 < lastIndex; i36++) {
                            int length = zArr3[i36].length;
                            int i37 = 0;
                            while (i37 < length) {
                                if (((boolean[]) arrayList40.get(i36 - 1))[i37]) {
                                    int i38 = i36 + 1;
                                    if (((boolean[]) arrayList40.get(i38))[i37]) {
                                        bArr = bArr8;
                                        int i39 = i31;
                                        int i40 = i32;
                                        i32 = i40;
                                        i31 = i39;
                                        if (detect$ink(d17, bArr, i40, i39, listDetect$bounded2.get(i37 + 1).doubleValue(), listDetect$bounded.get(i36).doubleValue(), listDetect$bounded.get(i38).doubleValue(), true) > 0.7d) {
                                            zArr3[i36][i37] = true;
                                        }
                                    } else {
                                        bArr = bArr8;
                                    }
                                } else {
                                    bArr = bArr8;
                                }
                                i37++;
                                bArr8 = bArr;
                            }
                        }
                        byte[] bArr10 = bArr8;
                        Iterator<Integer> it18 = ArraysKt.getIndices(zArr).iterator();
                        while (it18.hasNext()) {
                            int iNextInt2 = ((IntIterator) it18).nextInt();
                            IntRange indices2 = ArraysKt.getIndices(zArr[iNextInt2]);
                            ArrayList arrayList41 = new ArrayList();
                            for (Integer num : indices2) {
                                if (zArr[iNextInt2][num.intValue()]) {
                                    arrayList41.add(num);
                                }
                            }
                            Iterator it19 = arrayList41.iterator();
                            double dDoubleValue4 = 0.0d;
                            while (it19.hasNext()) {
                                int iIntValue = ((Number) it19.next()).intValue();
                                dDoubleValue4 += listDetect$bounded2.get(iIntValue + 1).doubleValue() - listDetect$bounded2.get(iIntValue).doubleValue();
                            }
                            if (dDoubleValue4 / ((double) i25) > 0.6d) {
                                int i41 = 0;
                                while (true) {
                                    boolean[] zArr7 = zArr[iNextInt2];
                                    if (i41 < zArr7.length) {
                                        if (zArr7[i41]) {
                                            i41++;
                                        } else {
                                            int i42 = i41;
                                            while (true) {
                                                boolean[] zArr8 = zArr[iNextInt2];
                                                if (i42 >= zArr8.length || zArr8[i42]) {
                                                    break;
                                                }
                                                i42++;
                                            }
                                            if (listDetect$bounded2.get(i42).doubleValue() - listDetect$bounded2.get(i41).doubleValue() < 0.3d * d16) {
                                                int i43 = i31;
                                                int i44 = i32;
                                                i3 = i44;
                                                i2 = i43;
                                                if (detect$ink(d17, bArr10, i44, i43, listDetect$bounded.get(iNextInt2 + 1).doubleValue(), listDetect$bounded2.get(i41).doubleValue(), listDetect$bounded2.get(i42).doubleValue(), false) > 0.8d) {
                                                    while (i41 < i42) {
                                                        zArr[iNextInt2][i41] = true;
                                                        i41++;
                                                    }
                                                }
                                            } else {
                                                i2 = i31;
                                                i3 = i32;
                                            }
                                            i41 = i42;
                                            i31 = i2;
                                            i32 = i3;
                                        }
                                    }
                                }
                            }
                            i31 = i31;
                            i32 = i32;
                        }
                        int i45 = i31;
                        int i46 = i32;
                        List<Double> list5 = listDetect$bounded2;
                        ArrayList arrayList42 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                        Iterator it20 = list5.iterator();
                        while (it20.hasNext()) {
                            arrayList42.add(Integer.valueOf(MathKt.roundToInt(((Number) it20.next()).doubleValue())));
                        }
                        ArrayList arrayList43 = arrayList42;
                        List<Double> list6 = listDetect$bounded;
                        ArrayList arrayList44 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                        Iterator it21 = list6.iterator();
                        while (it21.hasNext()) {
                            arrayList44.add(Integer.valueOf(MathKt.roundToInt(((Number) it21.next()).doubleValue())));
                        }
                        List<LessonElement> listCells$app = cells$app(arrayList43, arrayList44, zArr, zArr3, width, height);
                        bitmapCreateBitmap = Bitmap.createBitmap(i45, i46, Bitmap.Config.ARGB_8888);
                        try {
                            Utils.matToBitmap(mat7, bitmapCreateBitmap);
                            ArrayList<Point> arrayList45 = arrayList21;
                            ArrayList arrayList46 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList45, 10));
                            for (Point point4 : arrayList45) {
                                arrayList46.add(new PointF((float) point4.f1909x, (float) point4.f1910y));
                            }
                            Result result = new Result(listCells$app, bitmapCreateBitmap, arrayList46);
                            r15.clear();
                            Iterator it22 = arrayList3.iterator();
                            while (it22.hasNext()) {
                                ((Mat) it22.next()).release();
                            }
                            return result;
                        } catch (Throwable th2) {
                            th = th2;
                            if (bitmapCreateBitmap != null) {
                                bitmapCreateBitmap.recycle();
                                Unit unit2 = Unit.INSTANCE;
                            }
                            r15.clear();
                            it = arrayList3.iterator();
                            while (it.hasNext()) {
                                ((Mat) it.next()).release();
                            }
                            throw th;
                        }
                    }
                    MatOfPoint matOfPoint = (MatOfPoint) it5.next();
                    MatOfInt matOfInt = new MatOfInt();
                    int i47 = i8;
                    arrayList3.add(matOfInt);
                    Imgproc.convexHull(matOfPoint, matOfInt);
                    Point[] array = matOfPoint.toArray();
                    int[] array2 = matOfInt.toArray();
                    Intrinsics.checkNotNullExpressionValue(array2, "toArray(...)");
                    ArrayList arrayList47 = new ArrayList(array2.length);
                    for (int i48 : array2) {
                        arrayList47.add(array[i48]);
                    }
                    Point[] pointArr3 = (Point[]) arrayList47.toArray(new Point[0]);
                    MatOfPoint2f matOfPoint2f4 = new MatOfPoint2f((Point[]) Arrays.copyOf(pointArr3, pointArr3.length));
                    arrayList3.add(matOfPoint2f4);
                    MatOfPoint2f matOfPoint2f5 = new MatOfPoint2f();
                    arrayList3.add(matOfPoint2f5);
                    Imgproc.approxPolyDP(matOfPoint2f4, matOfPoint2f5, Imgproc.arcLength(matOfPoint2f4, true) * 0.02d, true);
                    double dContourArea = Imgproc.contourArea(matOfPoint2f5);
                    if (matOfPoint2f5.total() != 4 || dContourArea <= ((double) bitmap.getHeight()) * ((double) bitmap2.getWidth()) * 0.03d) {
                        mat = mat4;
                        it3 = it5;
                    } else {
                        List<Point> list7 = matOfPoint2f5.toList();
                        ?? r6 = new Point[4];
                        Intrinsics.checkNotNull(list7);
                        Iterator it23 = list7.iterator();
                        if (!it23.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        Object next7 = it23.next();
                        if (it23.hasNext()) {
                            Point point5 = (Point) next7;
                            double d26 = point5.f1909x + point5.f1910y;
                            while (true) {
                                Object next8 = it23.next();
                                mat = mat4;
                                Point point6 = (Point) next8;
                                d3 = dContourArea;
                                it3 = it5;
                                double d27 = point6.f1909x + point6.f1910y;
                                if (Double.compare(d26, d27) > 0) {
                                    d26 = d27;
                                    next7 = next8;
                                }
                                if (!it23.hasNext()) {
                                    break;
                                }
                                mat4 = mat;
                                dContourArea = d3;
                                it5 = it3;
                            }
                        } else {
                            mat = mat4;
                            it3 = it5;
                            d3 = dContourArea;
                        }
                        r6[0] = next7;
                        Iterator it24 = list7.iterator();
                        if (!it24.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        Object next9 = it24.next();
                        if (it24.hasNext()) {
                            Point point7 = (Point) next9;
                            double d28 = point7.f1909x - point7.f1910y;
                            while (true) {
                                Object next10 = it24.next();
                                Point point8 = (Point) next10;
                                Iterator it25 = it24;
                                Object obj9 = next9;
                                double d29 = point8.f1909x - point8.f1910y;
                                if (Double.compare(d28, d29) < 0) {
                                    d28 = d29;
                                    next9 = next10;
                                } else {
                                    next9 = obj9;
                                }
                                if (!it25.hasNext()) {
                                    break;
                                }
                                it24 = it25;
                            }
                        }
                        r6[1] = next9;
                        Iterator it26 = list7.iterator();
                        if (!it26.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        Object next11 = it26.next();
                        if (it26.hasNext()) {
                            Point point9 = (Point) next11;
                            double d30 = point9.f1909x + point9.f1910y;
                            while (true) {
                                Object next12 = it26.next();
                                Point point10 = (Point) next12;
                                Iterator it27 = it26;
                                Object obj10 = next11;
                                double d31 = point10.f1909x + point10.f1910y;
                                if (Double.compare(d30, d31) < 0) {
                                    d30 = d31;
                                    next11 = next12;
                                } else {
                                    next11 = obj10;
                                }
                                if (!it27.hasNext()) {
                                    break;
                                }
                                it26 = it27;
                            }
                        }
                        r6[i47] = next11;
                        Iterator it28 = list7.iterator();
                        if (!it28.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        Object next13 = it28.next();
                        if (it28.hasNext()) {
                            Point point11 = (Point) next13;
                            double d32 = point11.f1909x - point11.f1910y;
                            while (true) {
                                Object next14 = it28.next();
                                Point point12 = (Point) next14;
                                Iterator it29 = it28;
                                Object obj11 = next13;
                                double d33 = point12.f1909x - point12.f1910y;
                                if (Double.compare(d32, d33) > 0) {
                                    d32 = d33;
                                    next13 = next14;
                                } else {
                                    next13 = obj11;
                                }
                                if (!it29.hasNext()) {
                                    break;
                                }
                                it28 = it29;
                            }
                        }
                        r6[i9] = next13;
                        List listListOf = CollectionsKt.listOf((Object[]) r6);
                        if (CollectionsKt.distinct(listListOf).size() == 4) {
                            arrayList7.add(TuplesKt.m451to(Double.valueOf(d3), listListOf));
                        }
                    }
                    bitmap2 = bitmap;
                    i = i9;
                    d4 = d5;
                    i8 = i47;
                    mat4 = mat;
                    it5 = it3;
                }
            } catch (Throwable th3) {
                Iterator it30 = arrayList6.iterator();
                while (it30.hasNext()) {
                    ((MatOfPoint) it30.next()).release();
                }
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
            r15 = lineSegmentDetectorCreateLineSegmentDetector;
        }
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
        Mat matDetect$mat = detect$mat(list);
        lineSegmentDetector.detect(mat, matDetect$mat);
        int iChannels = (int) (matDetect$mat.total() * ((long) matDetect$mat.channels()));
        float[] fArr = new float[iChannels];
        if (!(iChannels == 0)) {
            matDetect$mat.get(0, 0, fArr);
        }
        List<List> listChunked = CollectionsKt.chunked(ArraysKt.toList(fArr), 4);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listChunked, 10));
        for (List list2 : listChunked) {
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
            int iNextInt = ((IntIterator) it2).nextInt();
            Point point = list4.get(iNextInt);
            Point pointMinus = INSTANCE.minus(list4.get((iNextInt + 1) % 4), point);
            double dHypot = Math.hypot(pointMinus.f1909x, pointMinus.f1910y);
            Point point2 = new Point(pointMinus.f1909x / dHypot, pointMinus.f1910y / dHypot);
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                Segment segment = (Segment) it3.next();
                Iterator it4 = it3;
                double d = dHypot;
                if (Imgproc.pointPolygonTest(matOfPoint2f2, new Point(segment.getX(), segment.getY()), z) >= 0.0d) {
                    LessonTableDetector lessonTableDetector = INSTANCE;
                    if (Math.abs(lessonTableDetector.cross(point2, lessonTableDetector.minus(segment.getB(), segment.getA()))) / segment.getLength() >= 0.6d) {
                        Point[] pointArr2 = new Point[2];
                        pointArr2[z ? 1 : 0] = segment.getA();
                        pointArr2[1] = segment.getB();
                        for (Point point3 : CollectionsKt.listOf((Object[]) pointArr2)) {
                            LessonTableDetector lessonTableDetector2 = INSTANCE;
                            Point pointMinus2 = lessonTableDetector2.minus(point3, point);
                            LinkedHashSet linkedHashSet2 = linkedHashSet;
                            double d2 = (pointMinus2.f1909x * point2.f1909x) + (pointMinus2.f1910y * point2.f1910y);
                            if (d2 <= 0.03d * d || d2 >= 0.97d * d) {
                                matOfPoint2f = matOfPoint2f2;
                                it = it2;
                            } else {
                                double dAbs = Math.abs(lessonTableDetector2.cross(point2, pointMinus2));
                                double d3 = i;
                                matOfPoint2f = matOfPoint2f2;
                                it = it2;
                                if (dAbs < Math.max(7.0d, d3 * 0.011d)) {
                                    linkedHashSet = linkedHashSet2;
                                    linkedHashSet.add(TuplesKt.m451to(Integer.valueOf(iNextInt), Integer.valueOf(MathKt.roundToInt(d2 / Math.max(7.0d, d3 * 0.012d)))));
                                }
                                matOfPoint2f2 = matOfPoint2f;
                                it2 = it;
                            }
                            linkedHashSet = linkedHashSet2;
                            matOfPoint2f2 = matOfPoint2f;
                            it2 = it;
                        }
                    }
                }
                it3 = it4;
                matOfPoint2f2 = matOfPoint2f2;
                dHypot = d;
                it2 = it2;
                z = false;
            }
            list4 = list3;
        }
        return linkedHashSet.size();
    }

    private static final Point detect$intersection(Line line, Line line2) {
        LessonTableDetector lessonTableDetector = INSTANCE;
        double dCross = lessonTableDetector.cross(line.getD(), line2.getD());
        if (Math.abs(dCross) <= 0.2d) {
            throw new IllegalArgumentException("拍摄角度过大，请正对表格".toString());
        }
        double dCross2 = lessonTableDetector.cross(lessonTableDetector.minus(line2.getP(), line.getP()), line2.getD()) / dCross;
        return new Point(line.getP().f1909x + (line.getD().f1909x * dCross2), line.getP().f1910y + (dCross2 * line.getD().f1910y));
    }

    private static final double detect$distance(Point point, Point point2) {
        return Math.hypot(point.f1909x - point2.f1909x, point.f1910y - point2.f1910y);
    }

    private static final int detect$tone(byte[] bArr, int i, int i2, int i3, int i4) {
        return bArr[(RangesKt.coerceIn(i4, 0, i - 1) * i2) + RangesKt.coerceIn(i3, 0, i2 - 1)] & UByte.MAX_VALUE;
    }

    private static final double detect$contrast(byte[] bArr, int i, int i2, Segment segment, boolean z) {
        LessonTableDetector lessonTableDetector = INSTANCE;
        ArrayList arrayList = new ArrayList(15);
        for (int i3 = 0; i3 < 15; i3++) {
            double d = ((((double) i3) * 0.8d) / 14.0d) + 0.1d;
            int iRoundToInt = MathKt.roundToInt(segment.getA().f1909x + ((segment.getB().f1909x - segment.getA().f1909x) * d));
            int iRoundToInt2 = MathKt.roundToInt(segment.getA().f1910y + (d * (segment.getB().f1910y - segment.getA().f1910y)));
            Iterator<Integer> it = new IntRange(-7, 7).iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            IntIterator intIterator = (IntIterator) it;
            int iDetect$contrast$lambda$47$sample = detect$contrast$lambda$47$sample(z, iRoundToInt, iRoundToInt2, bArr, i, i2, intIterator.nextInt());
            while (it.hasNext()) {
                int iDetect$contrast$lambda$47$sample2 = detect$contrast$lambda$47$sample(z, iRoundToInt, iRoundToInt2, bArr, i, i2, intIterator.nextInt());
                if (iDetect$contrast$lambda$47$sample < iDetect$contrast$lambda$47$sample2) {
                    iDetect$contrast$lambda$47$sample = iDetect$contrast$lambda$47$sample2;
                }
            }
            Iterator<Integer> it2 = new IntRange(-2, 2).iterator();
            if (it2.hasNext()) {
                IntIterator intIterator2 = (IntIterator) it2;
                int iDetect$contrast$lambda$47$sample3 = detect$contrast$lambda$47$sample(z, iRoundToInt, iRoundToInt2, bArr, i, i2, intIterator2.nextInt());
                while (it2.hasNext()) {
                    int iDetect$contrast$lambda$47$sample4 = detect$contrast$lambda$47$sample(z, iRoundToInt, iRoundToInt2, bArr, i, i2, intIterator2.nextInt());
                    if (iDetect$contrast$lambda$47$sample3 > iDetect$contrast$lambda$47$sample4) {
                        iDetect$contrast$lambda$47$sample3 = iDetect$contrast$lambda$47$sample4;
                    }
                }
                arrayList.add(Double.valueOf(iDetect$contrast$lambda$47$sample - iDetect$contrast$lambda$47$sample3));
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
        int iMax = Math.max(0, (int) Math.ceil(d2));
        int iMin = Math.min(z ? i - 1 : i2 - 1, (int) Math.floor(d3));
        if (iMin < iMax) {
            return 0.0d;
        }
        int iMax2 = Math.max(0, MathKt.roundToInt(d) - i3);
        int iMin2 = Math.min(z ? i2 - 1 : i - 1, MathKt.roundToInt(d) + i3);
        Iterable intRange = new IntRange(iMax, iMin);
        if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
            Iterator it = intRange.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                Iterable intRange2 = new IntRange(iMax2, iMin2);
                if (!(intRange2 instanceof Collection) || !((Collection) intRange2).isEmpty()) {
                    Iterator it2 = intRange2.iterator();
                    while (it2.hasNext()) {
                        int iNextInt2 = ((IntIterator) it2).nextInt();
                        if (bArr[z ? (iNextInt2 * i) + iNextInt : iNextInt2 + (iNextInt * i)] != 0) {
                            i4++;
                            if (i4 >= 0) {
                                break;
                            }
                            CollectionsKt.throwCountOverflow();
                            break;
                        }
                    }
                }
            }
        }
        return ((double) i4) / ((double) ((iMin - iMax) + 1));
    }

    private static final List<Double> detect$bounded(List<Double> list, int i, double d) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            double dDoubleValue = ((Number) obj).doubleValue();
            if (dDoubleValue > d && dDoubleValue < ((double) i) - d) {
                arrayList.add(obj);
            }
        }
        List<Double> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        mutableList.add(0, Double.valueOf(0.0d));
        mutableList.add(Double.valueOf(i));
        return mutableList;
    }

    private static final boolean detect$partialRow(int i, List<Segment> list, List<Segment> list2, double d, double d2, double d3, byte[] bArr, int i2, double d4, double d5) {
        List list3;
        boolean z;
        double d6 = i;
        List listListOf = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(0.0d), Double.valueOf(d6 - 1.0d)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Segment segment = (Segment) obj;
            if (Math.min(Math.abs(segment.getA().f1910y - d5), Math.abs(segment.getB().f1910y - d5)) < d) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Double.valueOf(((Segment) it.next()).getX()));
        }
        List listPlus = CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : list2) {
            Segment segment2 = (Segment) obj2;
            if (Math.abs(segment2.getY() - d5) < d2 && detect$contrast(bArr, i2, i, segment2, false) < (1.6d * d3) + 10.0d) {
                arrayList4.add(obj2);
            }
        }
        ArrayList<Segment> arrayList5 = arrayList4;
        if ((arrayList5 instanceof Collection) && arrayList5.isEmpty()) {
            return false;
        }
        for (Segment segment3 : arrayList5) {
            double dMin = Math.min(segment3.getA().f1909x, segment3.getB().f1909x);
            double dMax = Math.max(segment3.getA().f1909x, segment3.getB().f1909x);
            if (segment3.getDx() > 0.12d * d6 && (!((z = (list3 = listPlus) instanceof Collection)) || !list3.isEmpty())) {
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    if (Math.abs(((Number) it2.next()).doubleValue() - dMin) < d4 * 1.5d) {
                        if (!z || !list3.isEmpty()) {
                            Iterator it3 = list3.iterator();
                            while (it3.hasNext()) {
                                if (Math.abs(((Number) it3.next()).doubleValue() - dMax) < d4 * 1.5d) {
                                    return true;
                                }
                            }
                            break;
                        }
                        break;
                    }
                }
            }
        }
        return false;
    }

    private static final double detect$ink(double d, byte[] bArr, int i, int i2, double d2, double d3, double d4, boolean z) {
        int i3;
        int i4;
        int iRoundToInt = MathKt.roundToInt(d3) + 3;
        int iRoundToInt2 = MathKt.roundToInt(d4) - 3;
        if (iRoundToInt2 < iRoundToInt) {
            return 0.0d;
        }
        int iRoundToInt3 = MathKt.roundToInt(d2);
        Iterable intRange = new IntRange(iRoundToInt, iRoundToInt2);
        int i5 = 0;
        if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
            Iterator it = intRange.iterator();
            int i6 = 0;
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                Iterator<Integer> it2 = new IntRange(-9, 9).iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                IntIterator intIterator = (IntIterator) it2;
                int iDetect$ink$lambda$78$sample$75 = detect$ink$lambda$78$sample$75(z, iRoundToInt3, iNextInt, bArr, i, i2, intIterator.nextInt());
                while (true) {
                    i3 = iDetect$ink$lambda$78$sample$75;
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        iDetect$ink$lambda$78$sample$75 = detect$ink$lambda$78$sample$75(z, iRoundToInt3, iNextInt, bArr, i, i2, intIterator.nextInt());
                        if (i3 < iDetect$ink$lambda$78$sample$75) {
                        }
                    }
                }
                Iterator<Integer> it3 = new IntRange(-3, 3).iterator();
                if (!it3.hasNext()) {
                    throw new NoSuchElementException();
                }
                IntIterator intIterator2 = (IntIterator) it3;
                int iDetect$ink$lambda$78$sample$76 = detect$ink$lambda$78$sample$75(z, iRoundToInt3, iNextInt, bArr, i, i2, intIterator2.nextInt());
                while (true) {
                    i4 = iDetect$ink$lambda$78$sample$76;
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        iDetect$ink$lambda$78$sample$76 = detect$ink$lambda$78$sample$75(z, iRoundToInt3, iNextInt, bArr, i, i2, intIterator2.nextInt());
                        if (i4 > iDetect$ink$lambda$78$sample$76) {
                        }
                    }
                }
                if (i3 - i4 > 0.4d * d && (i6 = i6 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            i5 = i6;
        }
        return ((double) i5) / ((double) ((iRoundToInt2 - iRoundToInt) + 1));
    }

    private static final int detect$ink$lambda$78$sample$75(boolean z, int i, int i2, byte[] bArr, int i3, int i4, int i5) {
        int i6 = i + i5;
        return z ? detect$tone(bArr, i3, i4, i6, i2) : detect$tone(bArr, i3, i4, i2, i6);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c1  */
    public final List<LessonElement> cells$app(List<Integer> xs, List<Integer> ys, boolean[][] h, boolean[][] v, float width, float height) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean[][] zArr;
        int i5;
        int i6;
        int i7;
        boolean[][] v2 = v;
        Intrinsics.checkNotNullParameter(xs, "xs");
        Intrinsics.checkNotNullParameter(ys, "ys");
        Intrinsics.checkNotNullParameter(h, "h");
        Intrinsics.checkNotNullParameter(v2, "v");
        int size = ys.size();
        int i8 = size - 1;
        int size2 = xs.size();
        int i9 = size2 - 1;
        boolean[][] zArr2 = new boolean[i8][];
        for (int i10 = 0; i10 < i8; i10++) {
            zArr2[i10] = new boolean[i9];
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < i8) {
            int i12 = 0;
            while (i12 < i9) {
                if (!zArr2[i11][i12]) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    ArrayDeque arrayDeque = new ArrayDeque();
                    cells$add$88(i8, i9, zArr2, arrayDeque, i11, i12);
                    while (!arrayDeque.isEmpty()) {
                        Pair pair = (Pair) arrayDeque.removeFirst();
                        int iIntValue = ((Number) pair.component1()).intValue();
                        int iIntValue2 = ((Number) pair.component2()).intValue();
                        linkedHashSet.add(TuplesKt.m451to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)));
                        if (iIntValue2 > 0) {
                            boolean[] zArr3 = v2[iIntValue];
                            i5 = iIntValue2;
                            i6 = iIntValue;
                            int i13 = i5 - 1;
                            if (!zArr3[i13]) {
                                cells$add$88(i8, i9, zArr2, arrayDeque, i6, i13);
                            }
                        } else {
                            i5 = iIntValue2;
                            i6 = iIntValue;
                        }
                        if (i5 < size2 - 2 && !v2[i6][i5]) {
                            cells$add$88(i8, i9, zArr2, arrayDeque, i6, i5 + 1);
                        }
                        int i14 = i6;
                        if (i14 > 0) {
                            int i15 = i14 - 1;
                            if (h[i15][i5]) {
                                i7 = i5;
                            } else {
                                i7 = i5;
                                cells$add$88(i8, i9, zArr2, arrayDeque, i15, i7);
                            }
                        } else {
                            i7 = i5;
                        }
                        if (i14 < size - 2 && !h[i14][i7]) {
                            cells$add$88(i8, i9, zArr2, arrayDeque, i14 + 1, i7);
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
                                int iCompare = comparator.compare(t, t2);
                                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues((Comparable) ((Pair) t).getSecond(), (Comparable) ((Pair) t2).getSecond());
                            }
                        });
                        int iIntValue3 = ((Number) pair2.component1()).intValue();
                        int iIntValue4 = ((Number) pair2.component2()).intValue();
                        int i16 = iIntValue4;
                        while (true) {
                            i = i16 + 1;
                            if (!linkedHashSet.contains(TuplesKt.m451to(Integer.valueOf(iIntValue3), Integer.valueOf(i)))) {
                                break;
                            }
                            i16 = i;
                        }
                        int i17 = iIntValue3;
                        while (true) {
                            i2 = i17 + 1;
                            i3 = size;
                            if (i2 >= i8) {
                                i4 = i8;
                                break;
                            }
                            Iterable intRange = new IntRange(iIntValue4, i16);
                            i4 = i8;
                            if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
                                Iterator it = intRange.iterator();
                                while (it.hasNext()) {
                                    Iterator it2 = it;
                                    if (!linkedHashSet.contains(TuplesKt.m451to(Integer.valueOf(i2), Integer.valueOf(((IntIterator) it).nextInt())))) {
                                        break;
                                    }
                                    it = it2;
                                }
                            }
                            i17 = i2;
                            size = i3;
                            i8 = i4;
                        }
                        if (iIntValue3 <= i17) {
                            int i18 = iIntValue3;
                            while (true) {
                                if (iIntValue4 <= i16) {
                                    int i19 = iIntValue4;
                                    while (true) {
                                        zArr = zArr2;
                                        linkedHashSet.remove(TuplesKt.m451to(Integer.valueOf(i18), Integer.valueOf(i19)));
                                        if (i19 == i16) {
                                            break;
                                        }
                                        i19++;
                                        zArr2 = zArr;
                                    }
                                } else {
                                    zArr = zArr2;
                                }
                                if (i18 == i17) {
                                    break;
                                }
                                i18++;
                                i9 = i9;
                                zArr2 = zArr;
                            }
                        } else {
                            i9 = i9;
                            zArr = zArr2;
                        }
                        float fIntValue = ((xs.get(iIntValue4).intValue() - ((Number) CollectionsKt.first((List) xs)).intValue()) / (((Number) CollectionsKt.last((List) xs)).intValue() - ((Number) CollectionsKt.first((List) xs)).intValue())) * width;
                        float fIntValue2 = ((ys.get(iIntValue3).intValue() - ((Number) CollectionsKt.first((List) ys)).intValue()) / (((Number) CollectionsKt.last((List) ys)).intValue() - ((Number) CollectionsKt.first((List) ys)).intValue())) * height;
                        float fIntValue3 = ((xs.get(i).intValue() - xs.get(iIntValue4).intValue()) / (((Number) CollectionsKt.last((List) xs)).intValue() - ((Number) CollectionsKt.first((List) xs)).intValue())) * width;
                        float fIntValue4 = ((ys.get(i2).intValue() - ys.get(iIntValue3).intValue()) / (((Number) CollectionsKt.last((List) ys)).intValue() - ((Number) CollectionsKt.first((List) ys)).intValue())) * height;
                        int i20 = (i17 - iIntValue3) + 1;
                        int i21 = (i16 - iIntValue4) + 1;
                        IntRange intRange2 = new IntRange(iIntValue4, i);
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange2, 10));
                        Iterator<Integer> it3 = intRange2.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(Float.valueOf((xs.get(((IntIterator) it3).nextInt()).intValue() - xs.get(iIntValue4).intValue()) / (xs.get(i).intValue() - xs.get(iIntValue4).intValue())));
                        }
                        ArrayList arrayList3 = arrayList2;
                        IntRange intRange3 = new IntRange(iIntValue3, i2);
                        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange3, 10));
                        Iterator<Integer> it4 = intRange3.iterator();
                        while (it4.hasNext()) {
                            arrayList4.add(Float.valueOf((ys.get(((IntIterator) it4).nextInt()).intValue() - ys.get(iIntValue3).intValue()) / (ys.get(i2).intValue() - ys.get(iIntValue3).intValue())));
                        }
                        arrayList.add(new LessonElement(null, fIntValue, fIntValue2, fIntValue3, fIntValue4, iIntValue3, iIntValue4, i20, i21, 0, 0.0f, false, null, null, arrayList3, arrayList4, null, 0, 212481, null));
                        size = i3;
                        i8 = i4;
                        i9 = i9;
                        zArr2 = zArr;
                    }
                }
                i12++;
                v2 = v;
                i11 = i11;
                size = size;
                i8 = i8;
                i9 = i9;
                zArr2 = zArr2;
            }
            i11++;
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
