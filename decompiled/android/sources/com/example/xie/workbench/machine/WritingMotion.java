package com.example.xie.workbench.machine;

import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: StrokeDynamics.kt */
@Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J2\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b¨\u0006\u000e"}, m444d2 = {"Lcom/example/xie/workbench/machine/WritingMotion;", "", "<init>", "()V", "prepare", "Lcom/example/xie/workbench/writing/PenStroke;", "stroke", "limitFeed", "", "previous", "", "next", "requested", "zFeed", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class WritingMotion {
    public static final int $stable = 0;
    public static final WritingMotion INSTANCE = new WritingMotion();

    private WritingMotion() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final PenStroke prepare(PenStroke stroke) {
        Intrinsics.checkNotNullParameter(stroke, "stroke");
        List<PenPoint> points = stroke.getPoints();
        ArrayList<PenPoint> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(points, 10));
        for (PenPoint penPoint : points) {
            if (Math.abs(penPoint.getX()) > Float.MAX_VALUE || Math.abs(penPoint.getY()) > Float.MAX_VALUE) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            arrayList.add(new PenPoint(Float.parseFloat(MotionPlan.INSTANCE.format(penPoint.getX())), Float.parseFloat(MotionPlan.INSTANCE.format(penPoint.getY()))));
        }
        ArrayList arrayList2 = new ArrayList();
        for (PenPoint penPoint2 : arrayList) {
            if (!Intrinsics.areEqual(CollectionsKt.lastOrNull((List) arrayList2), penPoint2)) {
                arrayList2.add(penPoint2);
            }
        }
        if (arrayList2.size() < 3) {
            return PenStroke.copy$default(stroke, arrayList2, null, null, 0, 14, null);
        }
        boolean[] zArr = new boolean[arrayList2.size()];
        int i = 0;
        boolean z = true;
        zArr[0] = true;
        zArr[ArraysKt.getLastIndex(zArr)] = true;
        int lastIndex = CollectionsKt.getLastIndex(arrayList2);
        double d = 0.0d;
        int i2 = 0;
        int i3 = 1;
        while (i3 < lastIndex) {
            int i4 = i3 - 1;
            double x = ((PenPoint) arrayList2.get(i3)).getX() - ((PenPoint) arrayList2.get(i4)).getX();
            double y = ((PenPoint) arrayList2.get(i3)).getY() - ((PenPoint) arrayList2.get(i4)).getY();
            int i5 = i3 + 1;
            boolean z2 = z;
            int i6 = lastIndex;
            double x2 = ((PenPoint) arrayList2.get(i5)).getX() - ((PenPoint) arrayList2.get(i3)).getX();
            double y2 = ((PenPoint) arrayList2.get(i5)).getY() - ((PenPoint) arrayList2.get(i3)).getY();
            if ((x * x2) + (y * y2) <= Math.sqrt(((x * x) + (y * y)) * ((x2 * x2) + (y2 * y2))) * 0.5d) {
                zArr[i3] = z2;
            }
            i = 0;
            double prepare$d2 = prepare$d2((PenPoint) arrayList2.get(0), (PenPoint) arrayList2.get(i3));
            if (prepare$d2 > d) {
                d = prepare$d2;
                i2 = i3;
            }
            z = z2;
            i3 = i5;
            lastIndex = i6;
        }
        boolean z3 = z;
        if (Intrinsics.areEqual(CollectionsKt.first((List) arrayList2), CollectionsKt.last((List) arrayList2))) {
            if (d <= 0.0064d) {
                return PenStroke.copy$default(stroke, arrayList2, null, null, 0, 14, null);
            }
            zArr[i2] = z3;
        }
        int lastIndex2 = CollectionsKt.getLastIndex(arrayList2);
        ?? r4 = z3;
        if (r4 <= lastIndex2) {
            int i7 = i;
            int i8 = r4;
            while (true) {
                if (zArr[i8]) {
                    prepare$simplify(arrayList2, zArr, i7, i8);
                    i7 = i8;
                }
                if (i8 == lastIndex2) {
                    break;
                }
                i8++;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            int i9 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (zArr[i]) {
                arrayList3.add(obj);
            }
            i = i9;
        }
        return PenStroke.copy$default(stroke, arrayList3, null, null, 0, 14, null);
    }

    private static final double prepare$d2(PenPoint penPoint, PenPoint penPoint2) {
        return Math.pow(penPoint2.getX() - penPoint.getX(), 2.0d) + Math.pow(penPoint2.getY() - penPoint.getY(), 2.0d);
    }

    private static final void prepare$simplify(List<PenPoint> list, boolean[] zArr, int i, int i2) {
        int i3;
        int i4;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(TuplesKt.m451to(Integer.valueOf(i), Integer.valueOf(i2)));
        while (!arrayDeque.isEmpty()) {
            Pair pair = (Pair) arrayDeque.removeLast();
            int intValue = ((Number) pair.component1()).intValue();
            int intValue2 = ((Number) pair.component2()).intValue();
            double x = list.get(intValue2).getX() - list.get(intValue).getX();
            double y = list.get(intValue2).getY() - list.get(intValue).getY();
            double d = (x * x) + (y * y);
            int i5 = intValue + 1;
            double d2 = 4.0E-4d;
            int i6 = -1;
            double d3 = 0.0d;
            while (true) {
                if (i5 >= intValue2) {
                    i3 = intValue2;
                    i4 = intValue;
                    i5 = i6;
                    break;
                }
                i3 = intValue2;
                double d4 = x;
                double x2 = list.get(i5).getX() - list.get(intValue).getX();
                i4 = intValue;
                double y2 = list.get(i5).getY() - list.get(intValue).getY();
                double d5 = d > 0.0d ? ((x2 * d4) + (y2 * y)) / d : 0.0d;
                if (d5 < d3 || d5 > 1.0d) {
                    break;
                }
                double coerceIn = RangesKt.coerceIn(d5, 0.0d, 1.0d);
                double pow = Math.pow(x2 - (coerceIn * d4), 2.0d) + Math.pow(y2 - (coerceIn * y), 2.0d);
                if (pow > d2) {
                    i6 = i5;
                    d2 = pow;
                }
                i5++;
                intValue = i4;
                intValue2 = i3;
                x = d4;
                d3 = d5;
            }
            if (i5 >= 0) {
                zArr[i5] = true;
                arrayDeque.add(TuplesKt.m451to(Integer.valueOf(i4), Integer.valueOf(i5)));
                arrayDeque.add(TuplesKt.m451to(Integer.valueOf(i5), Integer.valueOf(i3)));
            }
        }
    }

    public final double limitFeed(List<Double> previous, List<Double> next, double requested, double zFeed) {
        double d;
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(next, "next");
        List<Double> list = next;
        List<Double> list2 = previous;
        Iterator<T> it = list.iterator();
        Iterator<T> it2 = list2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(list, 10), CollectionsKt.collectionSizeOrDefault(list2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(Double.valueOf(Double.parseDouble(MotionPlan.INSTANCE.format(((Number) it.next()).doubleValue())) - Double.parseDouble(MotionPlan.INSTANCE.format(((Number) it2.next()).doubleValue()))));
        }
        ArrayList arrayList2 = arrayList;
        Iterator it3 = arrayList2.iterator();
        double d2 = 0.0d;
        while (it3.hasNext()) {
            double doubleValue = ((Number) it3.next()).doubleValue();
            d2 += doubleValue * doubleValue;
        }
        double sqrt = Math.sqrt(d2);
        if (sqrt < 1.0E-7d) {
            return 0.0d;
        }
        double d3 = (float) requested;
        if (Math.abs(((Number) arrayList2.get(2)).doubleValue()) > 0.0d) {
            d3 = Math.min(d3, (zFeed * sqrt) / Math.abs(((Number) arrayList2.get(2)).doubleValue()));
        }
        double floor = Math.floor(d3 * 1000.0d) / 1000.0d;
        while (true) {
            d = (float) floor;
            if (d <= 0.0d || Double.parseDouble(MotionPlan.INSTANCE.format(d)) <= d3) {
                break;
            }
            floor = Math.min(floor - 0.001d, d3 - Math.max(0.001d, Math.abs(d3) * 1.0E-6d));
        }
        if (d <= 0.0d || Double.parseDouble(MotionPlan.INSTANCE.format(d)) <= 0.0d) {
            throw new IllegalArgumentException("当前笔画速度低于指令精度，请调整书写或抬落笔速度".toString());
        }
        return d;
    }
}
