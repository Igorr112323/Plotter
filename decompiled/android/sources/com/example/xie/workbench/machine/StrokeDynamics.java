package com.example.xie.workbench.machine;

import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.writing.PenPoint;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: StrokeDynamics.kt */
@Metadata(m443d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0002>?Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u001a\u001a\u00020\u0000J\u001a\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001c2\u0006\u0010\u001d\u001a\u00020\u0005J+\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0000¢\u0006\u0002\b%J\u0016\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0005J\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,0+J\u000e\u0010-\u001a\n /*\u0004\u0018\u00010.0.J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003Jc\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u0005HÆ\u0001J\u0013\u0010:\u001a\u00020\u00032\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020(HÖ\u0001J\t\u0010=\u001a\u00020,HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012¨\u0006@"}, m444d2 = {"Lcom/example/xie/workbench/machine/StrokeDynamics;", "", "enabled", "", "startDepth", "", "bodyDepth", "endDepth", "startSpeed", "bodySpeed", "endSpeed", "startLength", "endLength", "<init>", "(ZDDDDDDDD)V", "getEnabled", "()Z", "getStartDepth", "()D", "getBodyDepth", "getEndDepth", "getStartSpeed", "getBodySpeed", "getEndSpeed", "getStartLength", "getEndLength", "validate", "evaluate", "Lkotlin/Pair;", NotificationCompat.CATEGORY_PROGRESS, "plan", "", "Lcom/example/xie/workbench/machine/StrokeDynamics$Point;", "stroke", "Lcom/example/xie/workbench/writing/PenStroke;", "writeFeed", "zFeed", "plan$app", "preset", "index", "", "base", "values", "", "", "json", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "Point", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class StrokeDynamics {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> keys = CollectionsKt.listOf((Object[]) new String[]{"strokeStartDepth", "strokeBodyDepth", "strokeEndDepth", "strokeStartSpeed", "strokeBodySpeed", "strokeEndSpeed", "strokeStartLength", "strokeEndLength"});
    private final double bodyDepth;
    private final double bodySpeed;
    private final boolean enabled;
    private final double endDepth;
    private final double endLength;
    private final double endSpeed;
    private final double startDepth;
    private final double startLength;
    private final double startSpeed;

    public StrokeDynamics() {
        this(false, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 511, null);
    }

    public static /* synthetic */ StrokeDynamics copy$default(StrokeDynamics strokeDynamics, boolean z, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, int i, Object obj) {
        double d9;
        double d10;
        double d11;
        double d12;
        boolean z2;
        StrokeDynamics strokeDynamics2;
        double d13;
        double d14;
        double d15;
        double d16;
        double d17;
        double d18;
        boolean z3 = (i & 1) != 0 ? strokeDynamics.enabled : z;
        double d19 = (i & 2) != 0 ? strokeDynamics.startDepth : d;
        double d20 = (i & 4) != 0 ? strokeDynamics.bodyDepth : d2;
        double d21 = (i & 8) != 0 ? strokeDynamics.endDepth : d3;
        double d22 = (i & 16) != 0 ? strokeDynamics.startSpeed : d4;
        double d23 = (i & 32) != 0 ? strokeDynamics.bodySpeed : d5;
        double d24 = (i & 64) != 0 ? strokeDynamics.endSpeed : d6;
        boolean z4 = z3;
        if ((i & 128) != 0) {
            d9 = d19;
            d10 = strokeDynamics.startLength;
        } else {
            d9 = d19;
            d10 = d7;
        }
        if ((i & 256) != 0) {
            d12 = d10;
            d11 = strokeDynamics.endLength;
            d13 = d20;
            d14 = d21;
            d15 = d22;
            d16 = d23;
            d17 = d24;
            d18 = d9;
            z2 = z4;
            strokeDynamics2 = strokeDynamics;
        } else {
            d11 = d8;
            d12 = d10;
            z2 = z4;
            strokeDynamics2 = strokeDynamics;
            d13 = d20;
            d14 = d21;
            d15 = d22;
            d16 = d23;
            d17 = d24;
            d18 = d9;
        }
        return strokeDynamics2.copy(z2, d18, d13, d14, d15, d16, d17, d12, d11);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: component2, reason: from getter */
    public final double getStartDepth() {
        return this.startDepth;
    }

    /* renamed from: component3, reason: from getter */
    public final double getBodyDepth() {
        return this.bodyDepth;
    }

    /* renamed from: component4, reason: from getter */
    public final double getEndDepth() {
        return this.endDepth;
    }

    /* renamed from: component5, reason: from getter */
    public final double getStartSpeed() {
        return this.startSpeed;
    }

    /* renamed from: component6, reason: from getter */
    public final double getBodySpeed() {
        return this.bodySpeed;
    }

    /* renamed from: component7, reason: from getter */
    public final double getEndSpeed() {
        return this.endSpeed;
    }

    /* renamed from: component8, reason: from getter */
    public final double getStartLength() {
        return this.startLength;
    }

    /* renamed from: component9, reason: from getter */
    public final double getEndLength() {
        return this.endLength;
    }

    public final StrokeDynamics copy(boolean enabled, double startDepth, double bodyDepth, double endDepth, double startSpeed, double bodySpeed, double endSpeed, double startLength, double endLength) {
        return new StrokeDynamics(enabled, startDepth, bodyDepth, endDepth, startSpeed, bodySpeed, endSpeed, startLength, endLength);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StrokeDynamics)) {
            return false;
        }
        StrokeDynamics strokeDynamics = (StrokeDynamics) other;
        return this.enabled == strokeDynamics.enabled && Double.compare(this.startDepth, strokeDynamics.startDepth) == 0 && Double.compare(this.bodyDepth, strokeDynamics.bodyDepth) == 0 && Double.compare(this.endDepth, strokeDynamics.endDepth) == 0 && Double.compare(this.startSpeed, strokeDynamics.startSpeed) == 0 && Double.compare(this.bodySpeed, strokeDynamics.bodySpeed) == 0 && Double.compare(this.endSpeed, strokeDynamics.endSpeed) == 0 && Double.compare(this.startLength, strokeDynamics.startLength) == 0 && Double.compare(this.endLength, strokeDynamics.endLength) == 0;
    }

    public int hashCode() {
        return (((((((((((((((Boolean.hashCode(this.enabled) * 31) + Double.hashCode(this.startDepth)) * 31) + Double.hashCode(this.bodyDepth)) * 31) + Double.hashCode(this.endDepth)) * 31) + Double.hashCode(this.startSpeed)) * 31) + Double.hashCode(this.bodySpeed)) * 31) + Double.hashCode(this.endSpeed)) * 31) + Double.hashCode(this.startLength)) * 31) + Double.hashCode(this.endLength);
    }

    public String toString() {
        return "StrokeDynamics(enabled=" + this.enabled + ", startDepth=" + this.startDepth + ", bodyDepth=" + this.bodyDepth + ", endDepth=" + this.endDepth + ", startSpeed=" + this.startSpeed + ", bodySpeed=" + this.bodySpeed + ", endSpeed=" + this.endSpeed + ", startLength=" + this.startLength + ", endLength=" + this.endLength + ")";
    }

    public StrokeDynamics(boolean z, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8) {
        this.enabled = z;
        this.startDepth = d;
        this.bodyDepth = d2;
        this.endDepth = d3;
        this.startSpeed = d4;
        this.bodySpeed = d5;
        this.endSpeed = d6;
        this.startLength = d7;
        this.endLength = d8;
    }

    public /* synthetic */ StrokeDynamics(boolean z, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? 3.0d : d, (i & 4) != 0 ? 5.0d : d2, (i & 8) == 0 ? d3 : 3.0d, (i & 16) != 0 ? 70.0d : d4, (i & 32) != 0 ? 100.0d : d5, (i & 64) != 0 ? 85.0d : d6, (i & 128) != 0 ? 18.0d : d7, (i & 256) != 0 ? 20.0d : d8);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final double getBodyDepth() {
        return this.bodyDepth;
    }

    public final double getEndDepth() {
        return this.endDepth;
    }

    public final double getStartDepth() {
        return this.startDepth;
    }

    public final double getBodySpeed() {
        return this.bodySpeed;
    }

    public final double getEndSpeed() {
        return this.endSpeed;
    }

    public final double getStartSpeed() {
        return this.startSpeed;
    }

    public final double getEndLength() {
        return this.endLength;
    }

    public final double getStartLength() {
        return this.startLength;
    }

    public final StrokeDynamics validate() {
        List listOf = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(this.startDepth), Double.valueOf(this.bodyDepth), Double.valueOf(this.endDepth)});
        if (!(listOf instanceof Collection) || !listOf.isEmpty()) {
            Iterator it = listOf.iterator();
            while (it.hasNext()) {
                double doubleValue = ((Number) it.next()).doubleValue();
                if (Math.abs(doubleValue) > Double.MAX_VALUE || 3.0d > doubleValue || doubleValue > 10.0d) {
                    throw new IllegalArgumentException("三阶段深度需为3–10 mm".toString());
                }
            }
        }
        List listOf2 = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(this.startSpeed), Double.valueOf(this.bodySpeed), Double.valueOf(this.endSpeed)});
        if (!(listOf2 instanceof Collection) || !listOf2.isEmpty()) {
            Iterator it2 = listOf2.iterator();
            while (it2.hasNext()) {
                double doubleValue2 = ((Number) it2.next()).doubleValue();
                if (Math.abs(doubleValue2) > Double.MAX_VALUE || 10.0d > doubleValue2 || doubleValue2 > 100.0d) {
                    throw new IllegalArgumentException("三阶段速度比例需为10–100%".toString());
                }
            }
        }
        List listOf3 = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(this.startLength), Double.valueOf(this.endLength)});
        if ((listOf3 instanceof Collection) && listOf3.isEmpty()) {
            return this;
        }
        Iterator it3 = listOf3.iterator();
        while (it3.hasNext()) {
            double doubleValue3 = ((Number) it3.next()).doubleValue();
            if (Math.abs(doubleValue3) > Double.MAX_VALUE || 5.0d > doubleValue3 || doubleValue3 > 40.0d) {
                throw new IllegalArgumentException("起笔、收笔长度需为5–40%".toString());
            }
        }
        return this;
    }

    public final Pair<Double, Double> evaluate(double progress) {
        double coerceIn = Double.isNaN(progress) ? 0.0d : RangesKt.coerceIn(progress, 0.0d, 1.0d);
        double d = this.startLength / 100.0d;
        double d2 = 1.0d - (this.endLength / 100.0d);
        if (coerceIn < d) {
            return evaluate$blend(this.startDepth, this.bodyDepth, this.startSpeed, this.bodySpeed, coerceIn / d);
        }
        double d3 = this.bodyDepth;
        return coerceIn > d2 ? evaluate$blend(d3, this.endDepth, this.bodySpeed, this.endSpeed, (coerceIn - d2) / (1.0d - d2)) : TuplesKt.m451to(Double.valueOf(d3), Double.valueOf(this.bodySpeed));
    }

    private static final Pair<Double, Double> evaluate$blend(double d, double d2, double d3, double d4, double d5) {
        double d6 = d5 * d5 * (3.0d - (2.0d * d5));
        return TuplesKt.m451to(Double.valueOf((float) (d + ((d2 - d) * d6))), Double.valueOf((float) (d3 + ((d4 - d3) * d6))));
    }

    /* compiled from: StrokeDynamics.kt */
    @Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, m444d2 = {"Lcom/example/xie/workbench/machine/StrokeDynamics$Point;", "", "position", "Lcom/example/xie/workbench/writing/PenPoint;", "depth", "", "feed", "<init>", "(Lcom/example/xie/workbench/writing/PenPoint;DD)V", "getPosition", "()Lcom/example/xie/workbench/writing/PenPoint;", "getDepth", "()D", "getFeed", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Point {
        public static final int $stable = 0;
        private final double depth;
        private final double feed;
        private final PenPoint position;

        public static /* synthetic */ Point copy$default(Point point, PenPoint penPoint, double d, double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                penPoint = point.position;
            }
            if ((i & 2) != 0) {
                d = point.depth;
            }
            if ((i & 4) != 0) {
                d2 = point.feed;
            }
            return point.copy(penPoint, d, d2);
        }

        /* renamed from: component1, reason: from getter */
        public final PenPoint getPosition() {
            return this.position;
        }

        /* renamed from: component2, reason: from getter */
        public final double getDepth() {
            return this.depth;
        }

        /* renamed from: component3, reason: from getter */
        public final double getFeed() {
            return this.feed;
        }

        public final Point copy(PenPoint position, double depth, double feed) {
            Intrinsics.checkNotNullParameter(position, "position");
            return new Point(position, depth, feed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Point)) {
                return false;
            }
            Point point = (Point) other;
            return Intrinsics.areEqual(this.position, point.position) && Double.compare(this.depth, point.depth) == 0 && Double.compare(this.feed, point.feed) == 0;
        }

        public int hashCode() {
            return (((this.position.hashCode() * 31) + Double.hashCode(this.depth)) * 31) + Double.hashCode(this.feed);
        }

        public String toString() {
            return "Point(position=" + this.position + ", depth=" + this.depth + ", feed=" + this.feed + ")";
        }

        public Point(PenPoint position, double d, double d2) {
            Intrinsics.checkNotNullParameter(position, "position");
            this.position = position;
            this.depth = d;
            this.feed = d2;
        }

        public final double getDepth() {
            return this.depth;
        }

        public final double getFeed() {
            return this.feed;
        }

        public final PenPoint getPosition() {
            return this.position;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01b0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.example.xie.workbench.machine.StrokeDynamics.Point> plan$app(com.example.xie.workbench.writing.PenStroke r34, double r35, double r37) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.StrokeDynamics.plan$app(com.example.xie.workbench.writing.PenStroke, double, double):java.util.List");
    }

    private static final double plan$distance(PenPoint penPoint, PenPoint penPoint2) {
        return Math.hypot(penPoint2.getX() - penPoint.getX(), penPoint2.getY() - penPoint.getY());
    }

    private static final void plan$sample(SortedSet<Double> sortedSet, double d, StrokeDynamics strokeDynamics, double d2, double d3, int i) {
        sortedSet.add(Double.valueOf(d2 * d));
        sortedSet.add(Double.valueOf(d3 * d));
        Pair<Double, Double> evaluate = strokeDynamics.evaluate(d2);
        Pair<Double, Double> evaluate2 = strokeDynamics.evaluate(d3);
        Iterable intRange = new IntRange(1, 3);
        if ((intRange instanceof Collection) && ((Collection) intRange).isEmpty()) {
            return;
        }
        Iterator it = intRange.iterator();
        while (it.hasNext()) {
            double nextInt = ((IntIterator) it).nextInt() / 4.0d;
            Pair<Double, Double> evaluate3 = strokeDynamics.evaluate(d2 + ((d3 - d2) * nextInt));
            if (Math.abs(evaluate3.getFirst().doubleValue() - (evaluate.getFirst().doubleValue() + ((evaluate2.getFirst().doubleValue() - evaluate.getFirst().doubleValue()) * nextInt))) > 0.03d || Math.abs(evaluate3.getSecond().doubleValue() - (evaluate.getSecond().doubleValue() + ((evaluate2.getSecond().doubleValue() - evaluate.getSecond().doubleValue()) * nextInt))) > 2.0d) {
                if (i >= 4 || (d3 - d2) * d <= 0.08d) {
                    return;
                }
                double d4 = (d2 + d3) * 0.5d;
                int i2 = i + 1;
                plan$sample(sortedSet, d, strokeDynamics, d2, d4, i2);
                plan$sample(sortedSet, d, strokeDynamics, d4, d3, i2);
                return;
            }
        }
    }

    public final StrokeDynamics preset(int index, double base) {
        int i;
        Object obj;
        boolean z;
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        double coerceIn = RangesKt.coerceIn(base, 3.0d, 10.0d);
        double max = Math.max(3.0d, coerceIn - 1.5d);
        StrokeDynamics strokeDynamics = new StrokeDynamics(this.enabled, max, coerceIn, max, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 496, null);
        if (index == 1) {
            i = 13;
            obj = null;
            z = false;
            d = 0.0d;
            d2 = 0.0d;
            d3 = 40.0d;
            d4 = 90.0d;
            d5 = 60.0d;
            d6 = 12.0d;
            d7 = 28.0d;
        } else {
            if (index != 2) {
                return strokeDynamics;
            }
            i = 389;
            obj = null;
            z = false;
            d = 0.0d;
            d3 = 100.0d;
            d4 = 100.0d;
            d5 = 100.0d;
            d6 = 0.0d;
            d7 = 0.0d;
            d2 = coerceIn;
        }
        return copy$default(strokeDynamics, z, coerceIn, d, d2, d3, d4, d5, d6, d7, i, obj);
    }

    public final Map<String, String> values() {
        List<String> list = keys;
        List listOf = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(this.startDepth), Double.valueOf(this.bodyDepth), Double.valueOf(this.endDepth), Double.valueOf(this.startSpeed), Double.valueOf(this.bodySpeed), Double.valueOf(this.endSpeed), Double.valueOf(this.startLength), Double.valueOf(this.endLength)});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOf, 10));
        Iterator it = listOf.iterator();
        while (it.hasNext()) {
            arrayList.add(MotionPlan.INSTANCE.format(((Number) it.next()).doubleValue()));
        }
        return MapsKt.toMap(CollectionsKt.zip(list, arrayList));
    }

    /* compiled from: StrokeDynamics.kt */
    @Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, m444d2 = {"Lcom/example/xie/workbench/machine/StrokeDynamics$Companion;", "", "<init>", "()V", "keys", "", "", "getKeys", "()Ljava/util/List;", "read", "Lcom/example/xie/workbench/machine/StrokeDynamics;", "values", "", "toggles", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getKeys() {
            return StrokeDynamics.keys;
        }

        public final StrokeDynamics read(Map<String, String> values, Map<String, Boolean> toggles) {
            double doubleValue;
            Intrinsics.checkNotNullParameter(values, "values");
            Intrinsics.checkNotNullParameter(toggles, "toggles");
            Double valueOf = Double.valueOf(3.0d);
            List listOf = CollectionsKt.listOf((Object[]) new Double[]{valueOf, Double.valueOf(5.0d), valueOf, Double.valueOf(70.0d), Double.valueOf(100.0d), Double.valueOf(85.0d), Double.valueOf(18.0d), Double.valueOf(20.0d)});
            List<String> keys = getKeys();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(keys, 10));
            int i = 0;
            for (Object obj : keys) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str = values.get((String) obj);
                if (str != null) {
                    Double doubleOrNull = StringsKt.toDoubleOrNull(str);
                    if (doubleOrNull == null) {
                        throw new IllegalStateException("请检查三阶段笔触参数".toString());
                    }
                    doubleValue = doubleOrNull.doubleValue();
                } else {
                    doubleValue = ((Number) listOf.get(i)).doubleValue();
                }
                arrayList.add(Double.valueOf(doubleValue));
                i = i2;
            }
            ArrayList arrayList2 = arrayList;
            return new StrokeDynamics(Intrinsics.areEqual((Object) toggles.get("strokeDynamics"), (Object) true), ((Number) arrayList2.get(0)).doubleValue(), ((Number) arrayList2.get(1)).doubleValue(), ((Number) arrayList2.get(2)).doubleValue(), ((Number) arrayList2.get(3)).doubleValue(), ((Number) arrayList2.get(4)).doubleValue(), ((Number) arrayList2.get(5)).doubleValue(), ((Number) arrayList2.get(6)).doubleValue(), ((Number) arrayList2.get(7)).doubleValue()).validate();
        }
    }

    public final JSONObject json() {
        return new JSONObject(values()).put("enabled", this.enabled);
    }
}
