package com.example.xie.workbench.machine;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: MotionSettings.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0001-BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u001a\u001a\u00020\u0000J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003JY\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010'\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020,HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006."}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionSettings;", "", "travelFeed", "", "writeFeed", "zFeed", "penDown", "variationEnabled", "", "startZ", "endZ", "dynamics", "Lcom/example/xie/workbench/machine/StrokeDynamics;", "<init>", "(DDDDZDDLcom/example/xie/workbench/machine/StrokeDynamics;)V", "getTravelFeed", "()D", "getWriteFeed", "getZFeed", "getPenDown", "getVariationEnabled", "()Z", "getStartZ", "getEndZ", "getDynamics", "()Lcom/example/xie/workbench/machine/StrokeDynamics;", "validate", "applyTo", "Lcom/example/xie/workbench/machine/MachineSafety;", "safety", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class MotionSettings {
    public static final int $stable = 0;
    public static final double MAX_FEED = 10000.0d;
    private final StrokeDynamics dynamics;
    private final double endZ;
    private final double penDown;
    private final double startZ;
    private final double travelFeed;
    private final boolean variationEnabled;
    private final double writeFeed;
    private final double zFeed;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> VALUE_KEYS = SetsKt.plus(SetsKt.setOf((Object[]) new String[]{"travelSpeed", "writeSpeed", "dropSpeed", "dropHeight", "penDownStart", "penDownEnd"}), (Iterable) StrokeDynamics.INSTANCE.getKeys());

    public MotionSettings() {
        this(0.0d, 0.0d, 0.0d, 0.0d, false, 0.0d, 0.0d, null, 255, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getTravelFeed() {
        return this.travelFeed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getWriteFeed() {
        return this.writeFeed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getZFeed() {
        return this.zFeed;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getPenDown() {
        return this.penDown;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getVariationEnabled() {
        return this.variationEnabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getStartZ() {
        return this.startZ;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getEndZ() {
        return this.endZ;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final StrokeDynamics getDynamics() {
        return this.dynamics;
    }

    public final MotionSettings copy(double travelFeed, double writeFeed, double zFeed, double penDown, boolean variationEnabled, double startZ, double endZ, StrokeDynamics dynamics) {
        Intrinsics.checkNotNullParameter(dynamics, "dynamics");
        return new MotionSettings(travelFeed, writeFeed, zFeed, penDown, variationEnabled, startZ, endZ, dynamics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MotionSettings)) {
            return false;
        }
        MotionSettings motionSettings = (MotionSettings) other;
        return Double.compare(this.travelFeed, motionSettings.travelFeed) == 0 && Double.compare(this.writeFeed, motionSettings.writeFeed) == 0 && Double.compare(this.zFeed, motionSettings.zFeed) == 0 && Double.compare(this.penDown, motionSettings.penDown) == 0 && this.variationEnabled == motionSettings.variationEnabled && Double.compare(this.startZ, motionSettings.startZ) == 0 && Double.compare(this.endZ, motionSettings.endZ) == 0 && Intrinsics.areEqual(this.dynamics, motionSettings.dynamics);
    }

    public int hashCode() {
        return (((((((((((((Double.hashCode(this.travelFeed) * 31) + Double.hashCode(this.writeFeed)) * 31) + Double.hashCode(this.zFeed)) * 31) + Double.hashCode(this.penDown)) * 31) + Boolean.hashCode(this.variationEnabled)) * 31) + Double.hashCode(this.startZ)) * 31) + Double.hashCode(this.endZ)) * 31) + this.dynamics.hashCode();
    }

    public String toString() {
        return "MotionSettings(travelFeed=" + this.travelFeed + ", writeFeed=" + this.writeFeed + ", zFeed=" + this.zFeed + ", penDown=" + this.penDown + ", variationEnabled=" + this.variationEnabled + ", startZ=" + this.startZ + ", endZ=" + this.endZ + ", dynamics=" + this.dynamics + ")";
    }

    public MotionSettings(double d, double d2, double d3, double d4, boolean z, double d5, double d6, StrokeDynamics dynamics) {
        Intrinsics.checkNotNullParameter(dynamics, "dynamics");
        this.travelFeed = d;
        this.writeFeed = d2;
        this.zFeed = d3;
        this.penDown = d4;
        this.variationEnabled = z;
        this.startZ = d5;
        this.endZ = d6;
        this.dynamics = dynamics;
    }

    public final double getTravelFeed() {
        return this.travelFeed;
    }

    public final double getWriteFeed() {
        return this.writeFeed;
    }

    public final double getZFeed() {
        return this.zFeed;
    }

    public final double getEndZ() {
        return this.endZ;
    }

    public final double getPenDown() {
        return this.penDown;
    }

    public final double getStartZ() {
        return this.startZ;
    }

    public final boolean getVariationEnabled() {
        return this.variationEnabled;
    }

    public /* synthetic */ MotionSettings(double d, double d2, double d3, double d4, boolean z, double d5, double d6, StrokeDynamics strokeDynamics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 5000.0d : d, (i & 2) == 0 ? d2 : 5000.0d, (i & 4) != 0 ? 8000.0d : d3, (i & 8) != 0 ? 5.0d : d4, (i & 16) != 0 ? false : z, (i & 32) != 0 ? 3.0d : d5, (i & 64) != 0 ? 4.0d : d6, (i & 128) != 0 ? new StrokeDynamics(false, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 511, null) : strokeDynamics);
    }

    public final StrokeDynamics getDynamics() {
        return this.dynamics;
    }

    public final MotionSettings validate() {
        List listListOf = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(this.travelFeed), Double.valueOf(this.writeFeed), Double.valueOf(this.zFeed)});
        if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                double dDoubleValue = ((Number) it.next()).doubleValue();
                if (Math.abs(dDoubleValue) > Double.MAX_VALUE || 1.0d > dDoubleValue || dDoubleValue > 10000.0d) {
                    throw new IllegalArgumentException("运动速度必须为1–10000 mm/min".toString());
                }
            }
        }
        List listListOf2 = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(this.penDown), Double.valueOf(this.startZ), Double.valueOf(this.endZ)});
        if (!(listListOf2 instanceof Collection) || !listListOf2.isEmpty()) {
            Iterator it2 = listListOf2.iterator();
            while (it2.hasNext()) {
                double dDoubleValue2 = ((Number) it2.next()).doubleValue();
                if (Math.abs(dDoubleValue2) > Double.MAX_VALUE || 0.05d > dDoubleValue2 || dDoubleValue2 > 10.0d) {
                    throw new IllegalArgumentException("落笔高度、起笔和收笔力度必须为0.05–10 mm".toString());
                }
            }
        }
        this.dynamics.validate();
        if (this.variationEnabled && this.dynamics.getEnabled()) {
            throw new IllegalArgumentException("落笔模式只能启用一种".toString());
        }
        return this;
    }

    public final MachineSafety applyTo(MachineSafety safety) {
        Intrinsics.checkNotNullParameter(safety, "safety");
        validate();
        double d = this.travelFeed;
        double d2 = this.writeFeed;
        double d3 = this.zFeed;
        double d4 = this.penDown;
        boolean z = this.variationEnabled && !safety.getDirectManual();
        double d5 = this.startZ;
        double d6 = this.endZ;
        StrokeDynamics strokeDynamics = this.dynamics;
        return MachineSafety.copy$default(safety, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, d4, d, d2, d3, null, false, false, false, false, false, false, 0.0d, z, d5, d6, 0.0d, 0.0d, StrokeDynamics.copy$default(strokeDynamics, strokeDynamics.getEnabled() && !safety.getDirectManual(), 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, Videoio.CAP_PROP_XI_DEBOUNCE_POL, null), null, 46659711, null).validate();
    }

    /* JADX INFO: compiled from: MotionSettings.kt */
    @Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionSettings$Companion;", "", "<init>", "()V", "MAX_FEED", "", "VALUE_KEYS", "", "", "getVALUE_KEYS", "()Ljava/util/Set;", "from", "Lcom/example/xie/workbench/machine/MotionSettings;", "values", "", "toggles", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getVALUE_KEYS() {
            return MotionSettings.VALUE_KEYS;
        }

        private static final double from$n(Map<String, String> map, String str, double d) {
            String str2 = map.get(str);
            if (str2 == null) {
                return d;
            }
            Double doubleOrNull = StringsKt.toDoubleOrNull(str2);
            if (doubleOrNull != null) {
                return doubleOrNull.doubleValue();
            }
            throw new IllegalStateException(("请检查速度设置：" + str).toString());
        }

        public final MotionSettings from(Map<String, String> values, Map<String, Boolean> toggles) {
            Intrinsics.checkNotNullParameter(values, "values");
            Intrinsics.checkNotNullParameter(toggles, "toggles");
            StrokeDynamics strokeDynamics = StrokeDynamics.INSTANCE.read(values, toggles);
            return new MotionSettings(from$n(values, "travelSpeed", 5000.0d), from$n(values, "writeSpeed", 5000.0d), from$n(values, "dropSpeed", 8000.0d), from$n(values, "dropHeight", 5.0d), Intrinsics.areEqual((Object) toggles.get("penDownVariation"), (Object) true) && !strokeDynamics.getEnabled(), from$n(values, "penDownStart", 3.0d), from$n(values, "penDownEnd", 4.0d), strokeDynamics).validate();
        }
    }
}
