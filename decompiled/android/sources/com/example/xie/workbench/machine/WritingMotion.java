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

/* JADX INFO: compiled from: StrokeDynamics.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J2\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b¨\u0006\u000e"}, m444d2 = {"Lcom/example/xie/workbench/machine/WritingMotion;", "", "<init>", "()V", "prepare", "Lcom/example/xie/workbench/writing/PenStroke;", "stroke", "limitFeed", "", "previous", "", "next", "requested", "zFeed", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class WritingMotion {
    public static final int $stable = 0;
    public static final WritingMotion INSTANCE = new WritingMotion();

    private WritingMotion() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v8, types: [int] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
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
            double x = ((double) ((PenPoint) arrayList2.get(i3)).getX()) - ((double) ((PenPoint) arrayList2.get(i4)).getX());
            double y = ((double) ((PenPoint) arrayList2.get(i3)).getY()) - ((double) ((PenPoint) arrayList2.get(i4)).getY());
            int i5 = i3 + 1;
            boolean z2 = z;
            int i6 = lastIndex;
            double x2 = ((double) ((PenPoint) arrayList2.get(i5)).getX()) - ((double) ((PenPoint) arrayList2.get(i3)).getX());
            double y2 = ((double) ((PenPoint) arrayList2.get(i5)).getY()) - ((double) ((PenPoint) arrayList2.get(i3)).getY());
            if ((x * x2) + (y * y2) <= Math.sqrt(((x * x) + (y * y)) * ((x2 * x2) + (y2 * y2))) * 0.5d) {
                zArr[i3] = z2;
            }
            i = 0;
            double dPrepare$d2 = prepare$d2((PenPoint) arrayList2.get(0), (PenPoint) arrayList2.get(i3));
            if (dPrepare$d2 > d) {
                d = dPrepare$d2;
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
            ?? r5 = i;
            ?? r6 = r4;
            while (true) {
                ?? r7 = r5;
                if (zArr[r6]) {
                    prepare$simplify(arrayList2, zArr, r5 == true ? 1 : 0, r6);
                    r7 = r6;
                }
                if (r6 == lastIndex2) {
                    break;
                }
                r6++;
                r5 = r7;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            int i7 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (zArr[i]) {
                arrayList3.add(obj);
            }
            i = i7;
        }
        return PenStroke.copy$default(stroke, arrayList3, null, null, 0, 14, null);
    }

    private static final double prepare$d2(PenPoint penPoint, PenPoint penPoint2) {
        return Math.pow(((double) penPoint2.getX()) - ((double) penPoint.getX()), 2.0d) + Math.pow(((double) penPoint2.getY()) - ((double) penPoint.getY()), 2.0d);
    }

    private static final void prepare$simplify(List<PenPoint> list, boolean[] zArr, int i, int i2) {
        int i3;
        int i4;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(TuplesKt.m451to(Integer.valueOf(i), Integer.valueOf(i2)));
        while (!arrayDeque.isEmpty()) {
            Pair pair = (Pair) arrayDeque.removeLast();
            int iIntValue = ((Number) pair.component1()).intValue();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            double x = ((double) list.get(iIntValue2).getX()) - ((double) list.get(iIntValue).getX());
            double y = ((double) list.get(iIntValue2).getY()) - ((double) list.get(iIntValue).getY());
            double d = (x * x) + (y * y);
            int i5 = iIntValue + 1;
            double d2 = 4.0E-4d;
            int i6 = -1;
            double d3 = 0.0d;
            while (true) {
                if (i5 >= iIntValue2) {
                    i3 = iIntValue2;
                    i4 = iIntValue;
                    i5 = i6;
                    break;
                }
                i3 = iIntValue2;
                double d4 = x;
                double x2 = ((double) list.get(i5).getX()) - ((double) list.get(iIntValue).getX());
                i4 = iIntValue;
                double y2 = ((double) list.get(i5).getY()) - ((double) list.get(iIntValue).getY());
                double d5 = d > 0.0d ? ((x2 * d4) + (y2 * y)) / d : 0.0d;
                if (d5 < d3 || d5 > 1.0d) {
                    break;
                }
                double dCoerceIn = RangesKt.coerceIn(d5, 0.0d, 1.0d);
                double dPow = Math.pow(x2 - (dCoerceIn * d4), 2.0d) + Math.pow(y2 - (dCoerceIn * y), 2.0d);
                if (dPow > d2) {
                    i6 = i5;
                    d2 = dPow;
                }
                i5++;
                iIntValue = i4;
                iIntValue2 = i3;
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
            double dDoubleValue = ((Number) it3.next()).doubleValue();
            d2 += dDoubleValue * dDoubleValue;
        }
        double dSqrt = Math.sqrt(d2);
        if (dSqrt < 1.0E-7d) {
            return 0.0d;
        }
        double dMin = (float) requested;
        if (Math.abs(((Number) arrayList2.get(2)).doubleValue()) > 0.0d) {
            dMin = Math.min(dMin, (zFeed * dSqrt) / Math.abs(((Number) arrayList2.get(2)).doubleValue()));
        }
        double dFloor = Math.floor(dMin * 1000.0d) / 1000.0d;
        while (true) {
            d = (float) dFloor;
            if (d <= 0.0d || Double.parseDouble(MotionPlan.INSTANCE.format(d)) <= dMin) {
                break;
            }
            dFloor = Math.min(dFloor - 0.001d, dMin - Math.max(0.001d, Math.abs(dMin) * 1.0E-6d));
        }
        if (d <= 0.0d || Double.parseDouble(MotionPlan.INSTANCE.format(d)) <= 0.0d) {
            throw new IllegalArgumentException("当前笔画速度低于指令精度，请调整书写或抬落笔速度".toString());
        }
        return d;
    }
}
