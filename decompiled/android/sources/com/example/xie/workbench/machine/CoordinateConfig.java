package com.example.xie.workbench.machine;

import com.example.xie.workbench.writing.PathDocument;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoordinateConfig.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u0000 12\u00020\u0001:\u00011B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\"\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012J2\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012J$\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0002J\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u0011J\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u0011J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fJK\u0010!\u001a \u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00110\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0000¢\u0006\u0002\b'J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J1\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010-\u001a\u00020\u00052\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020&HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u001c\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000b¨\u00062"}, m444d2 = {"Lcom/example/xie/workbench/machine/CoordinateConfig;", "", "origin", "", "invertX", "", "invertY", "swapXY", "<init>", "(Ljava/lang/String;ZZZ)V", "getOrigin", "()Ljava/lang/String;", "getInvertX", "()Z", "getInvertY", "getSwapXY", "paperOrigin", "Lkotlin/Pair;", "", "width", "height", "transform", "x", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "transformDelta", "xDirection", "", "yDirection", "description", "getDescription", "applyTo", "Lcom/example/xie/workbench/machine/MachineSafety;", "safety", "outputTransform", "Lkotlin/Function2;", "doc", "Lcom/example/xie/workbench/writing/PathDocument;", "page", "", "outputTransform$app", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class CoordinateConfig {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> origins = CollectionsKt.listOf((Object[]) new String[]{"左上", "左下", "右上", "右下"});
    private final boolean invertX;
    private final boolean invertY;
    private final String origin;
    private final boolean swapXY;

    public CoordinateConfig() {
        this(null, false, false, false, 15, null);
    }

    public static /* synthetic */ CoordinateConfig copy$default(CoordinateConfig coordinateConfig, String str, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = coordinateConfig.origin;
        }
        if ((i & 2) != 0) {
            z = coordinateConfig.invertX;
        }
        if ((i & 4) != 0) {
            z2 = coordinateConfig.invertY;
        }
        if ((i & 8) != 0) {
            z3 = coordinateConfig.swapXY;
        }
        return coordinateConfig.copy(str, z, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getInvertX() {
        return this.invertX;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getInvertY() {
        return this.invertY;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getSwapXY() {
        return this.swapXY;
    }

    public final CoordinateConfig copy(String origin, boolean invertX, boolean invertY, boolean swapXY) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        return new CoordinateConfig(origin, invertX, invertY, swapXY);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoordinateConfig)) {
            return false;
        }
        CoordinateConfig coordinateConfig = (CoordinateConfig) other;
        return Intrinsics.areEqual(this.origin, coordinateConfig.origin) && this.invertX == coordinateConfig.invertX && this.invertY == coordinateConfig.invertY && this.swapXY == coordinateConfig.swapXY;
    }

    public int hashCode() {
        return (((((this.origin.hashCode() * 31) + Boolean.hashCode(this.invertX)) * 31) + Boolean.hashCode(this.invertY)) * 31) + Boolean.hashCode(this.swapXY);
    }

    public String toString() {
        return "CoordinateConfig(origin=" + this.origin + ", invertX=" + this.invertX + ", invertY=" + this.invertY + ", swapXY=" + this.swapXY + ")";
    }

    public CoordinateConfig(String origin, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.origin = origin;
        this.invertX = z;
        this.invertY = z2;
        this.swapXY = z3;
        if (!origins.contains(origin)) {
            throw new IllegalArgumentException("请选择有效的纸张起点".toString());
        }
    }

    public /* synthetic */ CoordinateConfig(String str, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "左上" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3);
    }

    public final String getOrigin() {
        return this.origin;
    }

    public final boolean getInvertX() {
        return this.invertX;
    }

    public final boolean getInvertY() {
        return this.invertY;
    }

    public final boolean getSwapXY() {
        return this.swapXY;
    }

    public final Pair<Double, Double> paperOrigin(double width, double height) {
        if (Math.abs(width) > Double.MAX_VALUE || Math.abs(height) > Double.MAX_VALUE || width <= 0.0d || height <= 0.0d) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!Intrinsics.areEqual(this.origin, "右上") && !Intrinsics.areEqual(this.origin, "右下")) {
            width = 0.0d;
        }
        Double dValueOf = Double.valueOf(width);
        if (!Intrinsics.areEqual(this.origin, "左下") && !Intrinsics.areEqual(this.origin, "右下")) {
            height = 0.0d;
        }
        return TuplesKt.m451to(dValueOf, Double.valueOf(height));
    }

    public final Pair<Double, Double> transform(double x, double y, double width, double height) {
        if (Math.abs(x) > Double.MAX_VALUE || Math.abs(y) > Double.MAX_VALUE) {
            throw new IllegalArgumentException("路径包含无效坐标".toString());
        }
        Pair<Double, Double> pairPaperOrigin = paperOrigin(width, height);
        return transformDelta(x - pairPaperOrigin.component1().doubleValue(), y - pairPaperOrigin.component2().doubleValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Double, Double> transformDelta(double x, double y) {
        boolean z = this.swapXY;
        double d = z ? y : x;
        if (!z) {
            x = y;
        }
        if (this.invertX) {
            d = -d;
        }
        Double dValueOf = Double.valueOf(d);
        if (this.invertY) {
            x = -x;
        }
        return TuplesKt.m451to(dValueOf, Double.valueOf(x));
    }

    public final Pair<Float, Float> xDirection() {
        boolean z = this.swapXY;
        Float fValueOf = Float.valueOf(0.0f);
        if (z) {
            return TuplesKt.m451to(fValueOf, Float.valueOf(this.invertX ? -1.0f : 1.0f));
        }
        return TuplesKt.m451to(Float.valueOf(this.invertX ? -1.0f : 1.0f), fValueOf);
    }

    public final Pair<Float, Float> yDirection() {
        boolean z = this.swapXY;
        Float fValueOf = Float.valueOf(0.0f);
        if (z) {
            return TuplesKt.m451to(Float.valueOf(this.invertY ? -1.0f : 1.0f), fValueOf);
        }
        return TuplesKt.m451to(fValueOf, Float.valueOf(this.invertY ? -1.0f : 1.0f));
    }

    private static final String _get_description_$name(Pair<Float, Float> pair) {
        if (pair.getFirst().floatValue() > 0.0f) {
            return "右";
        }
        if (pair.getFirst().floatValue() < 0.0f) {
            return "左";
        }
        return pair.getSecond().floatValue() > 0.0f ? "下" : "上";
    }

    public final String getDescription() {
        return "笔起点：" + this.origin + " · X+向" + _get_description_$name(xDirection()) + " · Y+向" + _get_description_$name(yDirection());
    }

    public final MachineSafety applyTo(MachineSafety safety) {
        Intrinsics.checkNotNullParameter(safety, "safety");
        return MachineSafety.copy$default(safety, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, this.origin, this.invertX, this.invertY, this.swapXY, false, false, false, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, null, null, 67078143, null);
    }

    public final Function2<Double, Double, Pair<Double, Double>> outputTransform$app(PathDocument doc, int page, final double width, final double height) {
        Intrinsics.checkNotNullParameter(doc, "doc");
        final PenPoint penPoint = doc.getPages().get(page).getWritingOrigins().get(this.origin);
        if (penPoint != null) {
            if (Math.abs(penPoint.getX()) > Float.MAX_VALUE || Math.abs(penPoint.getY()) > Float.MAX_VALUE) {
                throw new IllegalArgumentException("书写起点坐标无效".toString());
            }
            return new Function2() { // from class: com.example.xie.workbench.machine.CoordinateConfig$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    CoordinateConfig coordinateConfig = this.f$0;
                    PenPoint penPoint2 = penPoint;
                    return coordinateConfig.transformDelta(((Double) obj).doubleValue() - ((double) penPoint2.getX()), ((Double) obj2).doubleValue() - ((double) penPoint2.getY()));
                }
            };
        }
        final PenPoint normalizedOutputOffset = doc.getNormalizedOutputOffset();
        if (normalizedOutputOffset == null) {
            return new Function2() { // from class: com.example.xie.workbench.machine.CoordinateConfig$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return this.f$0.transform(((Double) obj).doubleValue(), ((Double) obj2).doubleValue(), width, height);
                }
            };
        }
        if (Math.abs(normalizedOutputOffset.getX()) > Float.MAX_VALUE || Math.abs(normalizedOutputOffset.getY()) > Float.MAX_VALUE) {
            throw new IllegalArgumentException("加工原点无效".toString());
        }
        List<PenStroke> listOutputPage = doc.outputPage(page);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listOutputPage.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((PenStroke) it.next()).getPoints());
        }
        ArrayList<PenPoint> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (PenPoint penPoint2 : arrayList2) {
            arrayList3.add(transform(penPoint2.getX(), penPoint2.getY(), width, height));
        }
        ArrayList arrayList4 = arrayList3;
        if (arrayList4.isEmpty()) {
            throw new IllegalArgumentException("没有可加工路径".toString());
        }
        ArrayList arrayList5 = arrayList4;
        Iterator it2 = arrayList5.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        final double dDoubleValue = ((Number) ((Pair) it2.next()).getFirst()).doubleValue();
        while (it2.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, ((Number) ((Pair) it2.next()).getFirst()).doubleValue());
        }
        Iterator it3 = arrayList5.iterator();
        if (!it3.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue2 = ((Number) ((Pair) it3.next()).getSecond()).doubleValue();
        while (it3.hasNext()) {
            dDoubleValue2 = Math.min(dDoubleValue2, ((Number) ((Pair) it3.next()).getSecond()).doubleValue());
        }
        final double d = dDoubleValue2;
        return new Function2() { // from class: com.example.xie.workbench.machine.CoordinateConfig$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CoordinateConfig.outputTransform$lambda$11(this.f$0, width, height, dDoubleValue, normalizedOutputOffset, d, ((Double) obj).doubleValue(), ((Double) obj2).doubleValue());
            }
        };
    }

    static final Pair outputTransform$lambda$11(CoordinateConfig coordinateConfig, double d, double d2, double d3, PenPoint penPoint, double d4, double d5, double d6) {
        Pair<Double, Double> pairTransform = coordinateConfig.transform(d5, d6, d, d2);
        return TuplesKt.m451to(Double.valueOf((pairTransform.getFirst().doubleValue() - d3) + ((double) penPoint.getX())), Double.valueOf((pairTransform.getSecond().doubleValue() - d4) + ((double) penPoint.getY())));
    }

    /* JADX INFO: compiled from: CoordinateConfig.kt */
    @Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, m444d2 = {"Lcom/example/xie/workbench/machine/CoordinateConfig$Companion;", "", "<init>", "()V", "origins", "", "", "getOrigins", "()Ljava/util/List;", "from", "Lcom/example/xie/workbench/machine/CoordinateConfig;", "values", "", "toggles", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getOrigins() {
            return CoordinateConfig.origins;
        }

        public final CoordinateConfig from(Map<String, String> values, Map<String, Boolean> toggles) {
            Intrinsics.checkNotNullParameter(values, "values");
            Intrinsics.checkNotNullParameter(toggles, "toggles");
            String str = values.get("origin");
            if (str == null) {
                str = "左上";
            }
            return new CoordinateConfig(str, Intrinsics.areEqual((Object) toggles.get("reverseX"), (Object) true), Intrinsics.areEqual((Object) toggles.get("reverseY"), (Object) true), Intrinsics.areEqual((Object) toggles.get("swapXY"), (Object) true));
        }
    }
}
