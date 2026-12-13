package com.example.xie.workbench.fonts;

import com.example.xie.workbench.writing.PenPoint;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: NaturalInkStroke.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001:\u0002+,B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u0010J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0006H\u0002J*\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J>\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010#\u001a\u00020\u0006H\u0002J$\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J$\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010'\u001a\u00020\u0003H\u0002J\u0018\u0010(\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000bH\u0002J\u0018\u0010)\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000bH\u0002J \u0010*\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000bH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, m444d2 = {"Lcom/example/xie/workbench/fonts/NaturalInkStroke;", "", "width", "", "height", "maximum", "", "<init>", "(DDI)V", "points", "", "Lcom/example/xie/workbench/fonts/NaturalInkStroke$Point;", "cached", "", "Lcom/example/xie/workbench/writing/PenPoint;", "add", "", "point", "force", "snapshot", "tangent", "Lcom/example/xie/workbench/fonts/NaturalInkStroke$Tangent;", OperatorName.SET_FLATNESS, "control", "p", "other", "direction", "sign", "flatten", "", PDPageLabelRange.STYLE_LETTERS_LOWER, OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, OperatorName.CURVE_TO, OperatorName.SET_LINE_DASHPATTERN, "result", "depth", "fitBudget", "source", "simplify", "tolerance", "distance", "midpoint", "segmentDistanceSquared", "Point", "Tangent", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class NaturalInkStroke {
    public static final int $stable = 8;
    private List<PenPoint> cached;
    private final double height;
    private final int maximum;
    private List<Point> points;
    private final double width;

    /* JADX INFO: compiled from: NaturalInkStroke.kt */
    @Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m444d2 = {"Lcom/example/xie/workbench/fonts/NaturalInkStroke$Point;", "", "x", "", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "<init>", "(DD)V", "getX", "()D", "getY", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class Point {
        private final double x;
        private final double y;

        public static /* synthetic */ Point copy$default(Point point, double d, double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                d = point.x;
            }
            if ((i & 2) != 0) {
                d2 = point.y;
            }
            return point.copy(d, d2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getY() {
            return this.y;
        }

        public final Point copy(double x, double y) {
            return new Point(x, y);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Point)) {
                return false;
            }
            Point point = (Point) other;
            return Double.compare(this.x, point.x) == 0 && Double.compare(this.y, point.y) == 0;
        }

        public int hashCode() {
            return (Double.hashCode(this.x) * 31) + Double.hashCode(this.y);
        }

        public String toString() {
            return "Point(x=" + this.x + ", y=" + this.y + ")";
        }

        public Point(double d, double d2) {
            this.x = d;
            this.y = d2;
        }

        public final double getX() {
            return this.x;
        }

        public final double getY() {
            return this.y;
        }
    }

    public NaturalInkStroke(double d, double d2, int i) {
        this.maximum = i;
        this.width = Math.max(1.0d, d);
        this.height = Math.max(1.0d, d2);
        this.points = new ArrayList();
    }

    public /* synthetic */ NaturalInkStroke(double d, double d2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, (i2 & 4) != 0 ? 1200 : i);
    }

    /* JADX INFO: compiled from: NaturalInkStroke.kt */
    @Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, m444d2 = {"Lcom/example/xie/workbench/fonts/NaturalInkStroke$Tangent;", "", "x", "", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "reach", "<init>", "(DDD)V", "getX", "()D", "getY", "getReach", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class Tangent {
        private final double reach;
        private final double x;
        private final double y;

        public static /* synthetic */ Tangent copy$default(Tangent tangent, double d, double d2, double d3, int i, Object obj) {
            if ((i & 1) != 0) {
                d = tangent.x;
            }
            double d4 = d;
            if ((i & 2) != 0) {
                d2 = tangent.y;
            }
            double d5 = d2;
            if ((i & 4) != 0) {
                d3 = tangent.reach;
            }
            return tangent.copy(d4, d5, d3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getY() {
            return this.y;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getReach() {
            return this.reach;
        }

        public final Tangent copy(double x, double y, double reach) {
            return new Tangent(x, y, reach);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Tangent)) {
                return false;
            }
            Tangent tangent = (Tangent) other;
            return Double.compare(this.x, tangent.x) == 0 && Double.compare(this.y, tangent.y) == 0 && Double.compare(this.reach, tangent.reach) == 0;
        }

        public int hashCode() {
            return (((Double.hashCode(this.x) * 31) + Double.hashCode(this.y)) * 31) + Double.hashCode(this.reach);
        }

        public String toString() {
            return "Tangent(x=" + this.x + ", y=" + this.y + ", reach=" + this.reach + ")";
        }

        public Tangent(double d, double d2, double d3) {
            this.x = d;
            this.y = d2;
            this.reach = d3;
        }

        public final double getReach() {
            return this.reach;
        }

        public final double getX() {
            return this.x;
        }

        public final double getY() {
            return this.y;
        }
    }

    public static /* synthetic */ boolean add$default(NaturalInkStroke naturalInkStroke, PenPoint penPoint, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return naturalInkStroke.add(penPoint, z);
    }

    public final boolean add(PenPoint point, boolean force) {
        Intrinsics.checkNotNullParameter(point, "point");
        if (Math.abs(point.getX()) > Float.MAX_VALUE || Math.abs(point.getY()) > Float.MAX_VALUE) {
            return false;
        }
        Point point2 = new Point(RangesKt.coerceIn(point.getX(), 0.0d, 1.0d) * this.width, RangesKt.coerceIn(point.getY(), 0.0d, 1.0d) * this.height);
        Point point3 = (Point) CollectionsKt.lastOrNull((List) this.points);
        if (point3 != null) {
            if (distance(point3, point2) < (force ? 1.0E-8d : 0.35d)) {
                return false;
            }
        }
        this.points.add(point2);
        this.cached = null;
        if (this.points.size() <= 4096) {
            return true;
        }
        this.points = CollectionsKt.toMutableList((Collection) fitBudget(this.points, 3072));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<PenPoint> snapshot() {
        List<PenPoint> list = this.cached;
        if (list != null) {
            return list;
        }
        int size = this.points.size();
        List<Point> listFitBudget = this.points;
        if (size >= 3) {
            IntRange indices = CollectionsKt.getIndices(listFitBudget);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
            Iterator<Integer> it = indices.iterator();
            while (it.hasNext()) {
                arrayList.add(tangent(((IntIterator) it).nextInt()));
            }
            ArrayList arrayList2 = arrayList;
            List<Point> listMutableListOf = CollectionsKt.mutableListOf(CollectionsKt.first((List) this.points));
            int size2 = this.points.size();
            for (int i = 1; i < size2; i++) {
                int i2 = i - 1;
                Point point = this.points.get(i2);
                Point point2 = this.points.get(i);
                if (distance(point, point2) >= 1.0E-8d) {
                    flatten(point, control(point, point2, (Tangent) arrayList2.get(i2), 1), control(point2, point, (Tangent) arrayList2.get(i), -1), point2, listMutableListOf, 0);
                }
            }
            listFitBudget = fitBudget(listMutableListOf, RangesKt.coerceAtLeast(this.maximum, 2));
        }
        List<Point> list2 = listFitBudget;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (Point point3 : list2) {
            arrayList3.add(new PenPoint((float) RangesKt.coerceIn(point3.getX() / this.width, 0.0d, 1.0d), (float) RangesKt.coerceIn(point3.getY() / this.height, 0.0d, 1.0d)));
        }
        ArrayList arrayListListOf = arrayList3;
        if (arrayListListOf.size() == 1) {
            arrayListListOf = CollectionsKt.listOf((Object[]) new PenPoint[]{arrayListListOf.get(0), arrayListListOf.get(0)});
        }
        this.cached = arrayListListOf;
        return arrayListListOf;
    }

    private final Tangent tangent(int i) {
        if (i == 0 || i == CollectionsKt.getLastIndex(this.points)) {
            return null;
        }
        Point point = this.points.get(i - 1);
        Point point2 = this.points.get(i);
        Point point3 = this.points.get(i + 1);
        double dDistance = distance(point, point2);
        double dDistance2 = distance(point2, point3);
        if (dDistance == 0.0d || dDistance2 == 0.0d) {
            return null;
        }
        double x = (point2.getX() - point.getX()) / dDistance;
        double y = (point2.getY() - point.getY()) / dDistance;
        double x2 = (point3.getX() - point2.getX()) / dDistance2;
        double y2 = (point3.getY() - point2.getY()) / dDistance2;
        if ((x * x2) + (y * y2) < Math.cos(0.9599310885968813d)) {
            return null;
        }
        double d = x + x2;
        double d2 = y + y2;
        double dHypot = Math.hypot(d, d2);
        return new Tangent(d / dHypot, d2 / dHypot, Math.min(dDistance, dDistance2));
    }

    private final Point control(Point p, Point other, Tangent direction, int sign) {
        if (direction == null) {
            return new Point(p.getX() + ((other.getX() - p.getX()) / 3.0d), p.getY() + ((other.getY() - p.getY()) / 3.0d));
        }
        double dDistance = distance(p, other);
        double dMin = Math.min(dDistance, direction.getReach()) / 3.0d;
        double dAbs = Math.abs((direction.getX() * (other.getY() - p.getY())) - (direction.getY() * (other.getX() - p.getX()))) / dDistance;
        if (dAbs != 0.0d) {
            dMin = Math.min(dMin, 2.0d / dAbs);
        }
        double d = sign;
        return new Point(p.getX() + (direction.getX() * dMin * d), p.getY() + (direction.getY() * dMin * d));
    }

    private final void flatten(Point a, Point b, Point c, Point d, List<Point> result, int depth) {
        if (depth >= 8 || Math.max(segmentDistanceSquared(b, a, d), segmentDistanceSquared(c, a, d)) <= 0.0225d) {
            result.add(d);
            return;
        }
        Point pointMidpoint = midpoint(a, b);
        Point pointMidpoint2 = midpoint(b, c);
        Point pointMidpoint3 = midpoint(c, d);
        Point pointMidpoint4 = midpoint(pointMidpoint, pointMidpoint2);
        Point pointMidpoint5 = midpoint(pointMidpoint2, pointMidpoint3);
        Point pointMidpoint6 = midpoint(pointMidpoint4, pointMidpoint5);
        int i = depth + 1;
        flatten(a, pointMidpoint, pointMidpoint4, pointMidpoint6, result, i);
        flatten(pointMidpoint6, pointMidpoint5, pointMidpoint3, d, result, i);
    }

    private final List<Point> fitBudget(List<Point> source, int maximum) {
        double d = 0.12d;
        List<Point> listSimplify = source;
        while (listSimplify.size() > maximum) {
            listSimplify = simplify(source, d);
            d *= 2.0d;
        }
        return listSimplify;
    }

    private final List<Point> simplify(List<Point> source, double tolerance) {
        if (source.size() <= 2) {
            return source;
        }
        boolean[] zArr = new boolean[source.size()];
        int i = 0;
        zArr[0] = true;
        zArr[CollectionsKt.getLastIndex(source)] = true;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.addLast(TuplesKt.m451to(0, Integer.valueOf(CollectionsKt.getLastIndex(source))));
        while (!arrayDeque.isEmpty()) {
            Pair pair = (Pair) arrayDeque.removeLast();
            int iIntValue = ((Number) pair.component1()).intValue();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            double d = tolerance * tolerance;
            int i2 = -1;
            for (int i3 = iIntValue + 1; i3 < iIntValue2; i3++) {
                double dSegmentDistanceSquared = segmentDistanceSquared(source.get(i3), source.get(iIntValue), source.get(iIntValue2));
                if (dSegmentDistanceSquared > d) {
                    i2 = i3;
                    d = dSegmentDistanceSquared;
                }
            }
            if (i2 >= 0) {
                zArr[i2] = true;
                arrayDeque.addLast(TuplesKt.m451to(Integer.valueOf(iIntValue), Integer.valueOf(i2)));
                arrayDeque.addLast(TuplesKt.m451to(Integer.valueOf(i2), Integer.valueOf(iIntValue2)));
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : source) {
            int i4 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (zArr[i]) {
                arrayList.add(obj);
            }
            i = i4;
        }
        return arrayList;
    }

    private final double distance(Point a, Point b) {
        return Math.hypot(b.getX() - a.getX(), b.getY() - a.getY());
    }

    private final Point midpoint(Point a, Point b) {
        return new Point((a.getX() + b.getX()) / 2.0d, (a.getY() + b.getY()) / 2.0d);
    }

    private final double segmentDistanceSquared(Point p, Point a, Point b) {
        double x = b.getX() - a.getX();
        double y = b.getY() - a.getY();
        double dCoerceIn = (x == 0.0d && y == 0.0d) ? 0.0d : RangesKt.coerceIn((((p.getX() - a.getX()) * x) + ((p.getY() - a.getY()) * y)) / ((x * x) + (y * y)), 0.0d, 1.0d);
        return Math.pow((p.getX() - a.getX()) - (x * dCoerceIn), 2.0d) + Math.pow((p.getY() - a.getY()) - (dCoerceIn * y), 2.0d);
    }
}
