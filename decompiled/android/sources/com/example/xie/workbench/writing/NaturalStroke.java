package com.example.xie.workbench.writing;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: NaturalStroke.kt */
@Metadata(m443d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001/B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007H\u0002J \u0010\u0015\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\rH\u0002J$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0018\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0013H\u0002J \u0010 \u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0005H\u0002J \u0010\"\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0005H\u0002J\u001e\u0010$\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010%\u001a\u00020\u000bH\u0002J4\u0010&\u001a\u00020'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u000bH\u0002J \u0010,\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u0010H\u0002J\u0016\u0010.\u001a\u00020\u000b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u00060"}, m444d2 = {"Lcom/example/xie/workbench/writing/NaturalStroke;", "", "<init>", "()V", "EPS", "", "apply", "", "Lcom/example/xie/workbench/writing/PenStroke;", "strokes", "strength", "", "random", "Lcom/example/xie/workbench/writing/DesktopRandom;", "distance", PDPageLabelRange.STYLE_LETTERS_LOWER, "Lcom/example/xie/workbench/writing/PenPoint;", OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "arc", "", "points", "stroke", "slider", PDPageLabelRange.STYLE_ROMAN_LOWER, "subdivide", "step", "noise", "p", "Lcom/example/xie/workbench/writing/NaturalStroke$Noise;", "smooth", "", OperatorName.CURVE_TO_REPLICATE_INITIAL_POINT, "slope", "maxSlope", "curvature", "limit", "tangent", OperatorName.SET_FLATNESS, "readable", "", "source", "candidate", "maxDisplacement", "originalIntersections", "cross", OperatorName.CURVE_TO, "intersections", "Noise", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class NaturalStroke {
    public static final int $stable = 0;
    private static final float EPS = 1.0E-4f;
    public static final NaturalStroke INSTANCE = new NaturalStroke();

    private NaturalStroke() {
    }

    public final List<PenStroke> apply(List<PenStroke> strokes, int strength, DesktopRandom random) {
        Intrinsics.checkNotNullParameter(strokes, "strokes");
        Intrinsics.checkNotNullParameter(random, "random");
        if (strength <= 0) {
            return strokes;
        }
        List<PenStroke> list = strokes;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.stroke((PenStroke) it.next(), RangesKt.coerceIn(strength / 100.0f, 0.0f, 1.0f), random));
        }
        return arrayList;
    }

    private final float distance(PenPoint a, PenPoint b) {
        float x = b.getX() - a.getX();
        float y = b.getY() - a.getY();
        return (float) Math.sqrt((x * x) + (y * y));
    }

    private final float[] arc(List<PenPoint> points) {
        int size = points.size();
        float[] fArr = new float[size];
        for (int i = 1; i < size; i++) {
            int i2 = i - 1;
            fArr[i] = fArr[i2] + distance(points.get(i2), points.get(i));
        }
        return fArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final PenStroke stroke(PenStroke stroke, float slider, DesktopRandom r) {
        int i;
        Float valueOf;
        if (stroke.getPoints().size() >= 2) {
            float last = ArraysKt.last(arc(stroke.getPoints()));
            if (Math.abs(last) <= Float.MAX_VALUE && last >= 0.35f) {
                float min = Math.min(1.0f, slider * 2.0f);
                float coerceIn = RangesKt.coerceIn((slider - 0.5f) * 2.0f, 0.0f, 1.0f);
                float f = coerceIn * 0.1f;
                List<PenPoint> subdivide = subdivide(stroke.getPoints(), Math.max((0.9f - (min * 0.35f)) - f, last / 2400.0f));
                if (subdivide.size() >= 3) {
                    float[] arc = arc(subdivide);
                    float last2 = ArraysKt.last(arc);
                    if (last2 >= 0.35f) {
                        double d = min;
                        float pow = ((float) Math.pow(d, 0.95d)) * 1.35f;
                        float pow2 = (float) Math.pow(d, 4.0d);
                        float min2 = Math.min(2.6f, Math.min(1.55f, Math.max(0.055f, last2 * 0.025f) * pow * ((1.6f * pow2) + 1.0f)) * ((0.85f * coerceIn) + 1.0f));
                        float f2 = 0.05f * min;
                        float f3 = (f2 + 0.1f + (0.03f * coerceIn)) * min2;
                        Noise noise = new Noise(r, last2, min, 1.0f);
                        Noise noise2 = new Noise(r, last2, min, 1.37f);
                        float[] noise3 = noise(arc, noise);
                        float[] noise4 = noise(arc, noise2);
                        int size = subdivide.size();
                        int i2 = 0;
                        int i3 = 0;
                        while (i3 < size) {
                            double d2 = d;
                            float sin = (float) Math.sin((arc[i3] / last2) * 3.141592653589793d);
                            float f4 = sin * sin;
                            noise3[i3] = noise3[i3] * min2 * f4;
                            noise4[i3] = noise4[i3] * f4 * f3;
                            i3++;
                            d = d2;
                        }
                        double d3 = d;
                        float f5 = ((0.22f * min) + 0.28f + (0.2f * pow2) + (0.12f * coerceIn)) * min2;
                        int i4 = 1;
                        Iterator<Integer> it = RangesKt.until(1, ArraysKt.getLastIndex(noise3)).iterator();
                        if (it.hasNext()) {
                            IntIterator intIterator = (IntIterator) it;
                            float abs = Math.abs(noise3[intIterator.nextInt()]);
                            while (it.hasNext()) {
                                abs = Math.max(abs, Math.abs(noise3[intIterator.nextInt()]));
                                i4 = i4;
                            }
                            i = i4;
                            valueOf = Float.valueOf(abs);
                        } else {
                            valueOf = null;
                            i = 1;
                        }
                        float floatValue = valueOf != null ? valueOf.floatValue() : 0.0f;
                        if (floatValue > EPS && floatValue < f5) {
                            float min3 = Math.min(4.0f, f5 / floatValue);
                            int lastIndex = ArraysKt.getLastIndex(noise3);
                            for (int i5 = i; i5 < lastIndex; i5++) {
                                noise3[i5] = noise3[i5] * min3;
                            }
                        }
                        smooth(noise3);
                        smooth(noise4);
                        slope(noise3, arc, (float) Math.tan((((((10.0d * d3) + 3.0d) + (pow2 * 5.0d)) + (coerceIn * 6.0d)) * 3.141592653589793d) / 180.0d));
                        slope(noise4, arc, f2 + 0.06f + (0.025f * pow2) + (0.035f * coerceIn));
                        float f6 = (min * 0.085f) + 0.032f + (pow2 * 0.065f) + f;
                        curvature(noise3, arc, f6);
                        curvature(noise4, arc, f6 * 0.45f);
                        noise3[0] = 0.0f;
                        noise3[ArraysKt.getLastIndex(noise3)] = 0.0f;
                        noise4[0] = 0.0f;
                        noise4[ArraysKt.getLastIndex(noise4)] = 0.0f;
                        int intersections = subdivide.size() <= 320 ? intersections(subdivide) : 0;
                        Float[] fArr = new Float[4];
                        fArr[0] = Float.valueOf(1.0f);
                        fArr[i] = Float.valueOf(0.72f);
                        fArr[2] = Float.valueOf(0.5f);
                        fArr[3] = Float.valueOf(0.32f);
                        Iterator it2 = CollectionsKt.listOf((Object[]) fArr).iterator();
                        while (it2.hasNext()) {
                            float floatValue2 = ((Number) it2.next()).floatValue();
                            List<PenPoint> list = subdivide;
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            int i6 = i2;
                            for (Object obj : list) {
                                int i7 = i6 + 1;
                                if (i6 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                PenPoint penPoint = (PenPoint) obj;
                                PenPoint tangent = INSTANCE.tangent(subdivide, i6);
                                float f7 = noise3[i6] * floatValue2;
                                float f8 = noise4[i6] * floatValue2;
                                arrayList.add(new PenPoint((penPoint.getX() - (tangent.getY() * f7)) + (tangent.getX() * f8), penPoint.getY() + (tangent.getX() * f7) + (tangent.getY() * f8)));
                                noise3 = noise3;
                                i6 = i7;
                                it2 = it2;
                            }
                            float[] fArr2 = noise3;
                            Iterator it3 = it2;
                            List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
                            int i8 = i2;
                            mutableList.set(i8, subdivide.get(i8));
                            mutableList.set(CollectionsKt.getLastIndex(mutableList), CollectionsKt.last((List) subdivide));
                            if (readable(subdivide, mutableList, (min2 + f3) * floatValue2, intersections)) {
                                return PenStroke.copy$default(stroke, CollectionsKt.toList(mutableList), null, null, 0, 14, null);
                            }
                            noise3 = fArr2;
                            i2 = i8;
                            it2 = it3;
                        }
                    }
                }
            }
        }
        return stroke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<PenPoint> subdivide(List<PenPoint> points, float step) {
        int i;
        if (points.size() < 2400) {
            List<PenPoint> mutableListOf = CollectionsKt.mutableListOf(CollectionsKt.first((List) points));
            int size = points.size();
            for (int i2 = 1; i2 < size; i2++) {
                PenPoint penPoint = points.get(i2 - 1);
                PenPoint penPoint2 = points.get(i2);
                if (distance(penPoint, penPoint2) > EPS) {
                    int max = Math.max(1, (int) Math.ceil(r10 / Math.max(0.1f, step)));
                    if (max <= 2400 - mutableListOf.size()) {
                        if (1 <= max) {
                            while (true) {
                                float f = i / max;
                                mutableListOf.add(new PenPoint(penPoint.getX() + ((penPoint2.getX() - penPoint.getX()) * f), penPoint.getY() + ((penPoint2.getY() - penPoint.getY()) * f)));
                                i = i != max ? i + 1 : 1;
                            }
                        }
                    }
                }
            }
            if (distance((PenPoint) CollectionsKt.last((List) mutableListOf), (PenPoint) CollectionsKt.last((List) points)) > EPS) {
                if (mutableListOf.size() >= 2400) {
                    mutableListOf.set(CollectionsKt.getLastIndex(mutableListOf), CollectionsKt.last((List) points));
                    return mutableListOf;
                }
                mutableListOf.add(CollectionsKt.last((List) points));
            }
            return mutableListOf;
        }
        return points;
    }

    /* compiled from: NaturalStroke.kt */
    @Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0016\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\fR\u0011\u0010\u0015\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\fR\u0011\u0010\u0017\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\f¨\u0006\u001b"}, m444d2 = {"Lcom/example/xie/workbench/writing/NaturalStroke$Noise;", "", PDPageLabelRange.STYLE_ROMAN_LOWER, "Lcom/example/xie/workbench/writing/DesktopRandom;", "length", "", "strength", "variation", "<init>", "(Lcom/example/xie/workbench/writing/DesktopRandom;FFF)V", "response", "getResponse", "()F", "f1", "getF1", "f2", "getF2", "f3", "getF3", "p1", "getP1", "p2", "getP2", "p3", "getP3", "sample", OperatorName.SET_LINE_DASHPATTERN, "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final class Noise {
        private final float f1;
        private final float f2;
        private final float f3;
        private final float p1;
        private final float p2;
        private final float p3;
        private final float response;

        public Noise(DesktopRandom r, float f, float f2, float f3) {
            Intrinsics.checkNotNullParameter(r, "r");
            float coerceIn = RangesKt.coerceIn(f * 0.42f, 4.2f, 15.0f) * (1.08f - (f2 * 0.18f)) * ((((float) r.nextDouble()) * 0.24f) + 0.88f) * f3;
            this.response = Math.max(3.8f, 0.72f * coerceIn);
            float f4 = (float) (6.283185307179586d / coerceIn);
            this.f1 = f4;
            this.f2 = ((((float) r.nextDouble()) * 0.18f) + 1.57f) * f4;
            this.f3 = f4 * ((((float) r.nextDouble()) * 0.22f) + 2.21f);
            this.p1 = (float) (r.nextDouble() * 3.141592653589793d * 2.0d);
            this.p2 = (float) (r.nextDouble() * 3.141592653589793d * 2.0d);
            this.p3 = (float) (r.nextDouble() * 3.141592653589793d * 2.0d);
        }

        public final float getF1() {
            return this.f1;
        }

        public final float getF2() {
            return this.f2;
        }

        public final float getF3() {
            return this.f3;
        }

        public final float getP1() {
            return this.p1;
        }

        public final float getP2() {
            return this.p2;
        }

        public final float getP3() {
            return this.p3;
        }

        public final float getResponse() {
            return this.response;
        }

        public final float sample(float d) {
            return (float) ((Math.sin((this.f1 * d) + this.p1) * 0.62d) + (Math.sin((this.f2 * d) + this.p2) * 0.27d) + (Math.sin((d * this.f3) + this.p3) * 0.11d));
        }
    }

    private final float[] noise(float[] arc, Noise p) {
        int i;
        int length = arc.length;
        float[] fArr = new float[length];
        float f = 0.0f;
        float sample = p.sample(0.0f);
        int i2 = 0;
        fArr[0] = sample;
        float response = (float) (6.283185307179586d / p.getResponse());
        int length2 = arc.length;
        int i3 = 1;
        int i4 = 1;
        while (i4 < length2) {
            int i5 = i4 - 1;
            float max = Math.max(EPS, arc[i4] - arc[i5]);
            int max2 = Math.max(i3, (int) Math.ceil(max / 0.18f));
            float f2 = max / max2;
            if (i3 <= max2) {
                int i6 = i3;
                while (true) {
                    i = i2;
                    f = RangesKt.coerceIn(f + (RangesKt.coerceIn(((response * response) * (p.sample(arc[i5] + (i6 * f2)) - sample)) - ((1.84f * response) * f), -0.85f, 0.85f) * f2), -0.42f, 0.42f);
                    sample += f * f2;
                    if (i6 != max2) {
                        i6++;
                        i2 = i;
                    }
                }
            } else {
                i = i2;
            }
            fArr[i4] = sample;
            i4++;
            i3 = 1;
            i2 = i;
        }
        int i7 = i2;
        if (length == 0) {
            throw new NoSuchElementException();
        }
        float abs = Math.abs(fArr[i7]);
        int lastIndex = ArraysKt.getLastIndex(fArr);
        if (1 <= lastIndex) {
            int i8 = 1;
            while (true) {
                abs = Math.max(abs, Math.abs(fArr[i8]));
                if (i8 == lastIndex) {
                    break;
                }
                i8++;
            }
        }
        float max3 = Math.max(1.0f, abs);
        if (max3 > 1.0f) {
            for (int i9 = i7; i9 < length; i9++) {
                fArr[i9] = fArr[i9] / max3;
            }
        }
        return fArr;
    }

    private final void smooth(float[] v) {
        if (v.length < 3) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            float[] fArr = new float[v.length];
            int lastIndex = ArraysKt.getLastIndex(v);
            int i2 = 1;
            while (i2 < lastIndex) {
                int i3 = i2 + 1;
                fArr[i2] = (v[i2 - 1] * 0.25f) + (v[i2] * 0.5f) + (v[i3] * 0.25f);
                i2 = i3;
            }
            ArraysKt.copyInto$default(fArr, v, 0, 0, 0, 14, (Object) null);
        }
    }

    private final void slope(float[] v, float[] a, float maxSlope) {
        v[0] = 0.0f;
        v[ArraysKt.getLastIndex(v)] = 0.0f;
        for (int i = 0; i < 2; i++) {
            int length = v.length;
            for (int i2 = 1; i2 < length; i2++) {
                int i3 = i2 - 1;
                float max = Math.max(EPS, a[i2] - a[i3]) * maxSlope;
                float f = v[i2];
                float f2 = v[i3];
                v[i2] = RangesKt.coerceIn(f, f2 - max, f2 + max);
            }
            v[ArraysKt.getLastIndex(v)] = 0.0f;
            for (int lastIndex = ArraysKt.getLastIndex(v) - 1; -1 < lastIndex; lastIndex--) {
                int i4 = lastIndex + 1;
                float max2 = Math.max(EPS, a[i4] - a[lastIndex]) * maxSlope;
                float f3 = v[lastIndex];
                float f4 = v[i4];
                v[lastIndex] = RangesKt.coerceIn(f3, f4 - max2, f4 + max2);
            }
            v[0] = 0.0f;
        }
    }

    private final void curvature(float[] v, float[] a, float limit) {
        for (int i = 0; i < 4; i++) {
            int lastIndex = ArraysKt.getLastIndex(v);
            int i2 = 1;
            while (i2 < lastIndex) {
                int i3 = i2 - 1;
                float max = Math.max(EPS, a[i2] - a[i3]);
                int i4 = i2 + 1;
                float max2 = Math.max(EPS, a[i4] - a[i2]);
                float f = ((v[i3] * max2) + (v[i4] * max)) / (max + max2);
                float f2 = max * limit * max2 * 0.5f;
                v[i2] = RangesKt.coerceIn(v[i2], f - f2, f + f2);
                i2 = i4;
            }
            v[0] = 0.0f;
            v[ArraysKt.getLastIndex(v)] = 0.0f;
        }
    }

    private final PenPoint tangent(List<PenPoint> points, int i) {
        int i2 = i + 1;
        int i3 = i - 1;
        float x = points.get(Math.min(CollectionsKt.getLastIndex(points), i2)).getX() - points.get(Math.max(0, i3)).getX();
        float y = points.get(Math.min(CollectionsKt.getLastIndex(points), i2)).getY() - points.get(Math.max(0, i3)).getY();
        float sqrt = (float) Math.sqrt((x * x) + (y * y));
        if (sqrt <= EPS && i > 0) {
            x = points.get(i).getX() - points.get(i3).getX();
            y = points.get(i).getY() - points.get(i3).getY();
            sqrt = (float) Math.sqrt((x * x) + (y * y));
        }
        return sqrt <= EPS ? new PenPoint(1.0f, 0.0f) : new PenPoint(x / sqrt, y / sqrt);
    }

    private final boolean readable(List<PenPoint> source, List<PenPoint> candidate, float maxDisplacement, int originalIntersections) {
        float last = ArraysKt.last(arc(source));
        float last2 = ArraysKt.last(arc(candidate));
        if (Math.abs(last2) <= Float.MAX_VALUE && last2 >= 0.92f * last && last2 <= last * 1.14f) {
            List<PenPoint> list = candidate;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (PenPoint penPoint : list) {
                    if (Math.abs(penPoint.getX()) > Float.MAX_VALUE || Math.abs(penPoint.getY()) > Float.MAX_VALUE) {
                        return false;
                    }
                }
            }
            Iterable until = RangesKt.until(1, candidate.size());
            if (!(until instanceof Collection) || !((Collection) until).isEmpty()) {
                Iterator it = until.iterator();
                while (it.hasNext()) {
                    int nextInt = ((IntIterator) it).nextInt();
                    if (INSTANCE.distance(candidate.get(nextInt - 1), candidate.get(nextInt)) < EPS) {
                        return false;
                    }
                }
            }
            InkBounds bounds = GlyphGeometryKt.bounds(CollectionsKt.listOf(new PenStroke(source, null, null, 0, 14, null)));
            Intrinsics.checkNotNull(bounds);
            InkBounds bounds2 = GlyphGeometryKt.bounds(CollectionsKt.listOf(new PenStroke(candidate, null, null, 0, 14, null)));
            Intrinsics.checkNotNull(bounds2);
            float f = (1.15f * maxDisplacement) + 0.03f;
            if (bounds2.getLeft() >= bounds.getLeft() - f && bounds2.getTop() >= bounds.getTop() - f && bounds2.getRight() <= bounds.getRight() + f && bounds2.getBottom() <= bounds.getBottom() + f) {
                return candidate.size() > 320 || intersections(candidate) <= originalIntersections;
            }
        }
        return false;
    }

    private final float cross(PenPoint a, PenPoint b, PenPoint c) {
        return ((b.getX() - a.getX()) * (c.getY() - a.getY())) - ((b.getY() - a.getY()) * (c.getX() - a.getX()));
    }

    private final int intersections(List<PenPoint> p) {
        int lastIndex = CollectionsKt.getLastIndex(p);
        int i = 0;
        for (int i2 = 0; i2 < lastIndex; i2++) {
            int lastIndex2 = CollectionsKt.getLastIndex(p);
            for (int i3 = i2 + 2; i3 < lastIndex2; i3++) {
                if (i2 != 0 || i3 != CollectionsKt.getLastIndex(p) - 1 || distance((PenPoint) CollectionsKt.first((List) p), (PenPoint) CollectionsKt.last((List) p)) > EPS) {
                    int i4 = i2 + 1;
                    int i5 = i3 + 1;
                    if (cross(p.get(i2), p.get(i4), p.get(i3)) * cross(p.get(i2), p.get(i4), p.get(i5)) < -1.0E-4f && cross(p.get(i3), p.get(i5), p.get(i2)) * cross(p.get(i3), p.get(i5), p.get(i4)) < -1.0E-4f) {
                        i++;
                    }
                }
            }
        }
        return i;
    }
}
