package com.example.xie.workbench;

import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ModePreferences.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/ModePreferences;", "", "laser", "", "engravingPower", "", "boundaryPower", "<init>", "(ZII)V", "getLaser", "()Z", "getEngravingPower", "()I", "getBoundaryPower", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class ModePreferences {
    public static final int $stable = 0;
    private final int boundaryPower;
    private final int engravingPower;
    private final boolean laser;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<Integer> engravingOptions = CollectionsKt.listOf((Object[]) new Integer[]{10, 100, 200, 300, 400, 500, 600, 700, 800, 900, 1000});
    private static final List<Integer> boundaryOptions = CollectionsKt.toList(RangesKt.step(new IntRange(10, 100), 10));

    public ModePreferences() {
        this(false, 0, 0, 7, null);
    }

    public static /* synthetic */ ModePreferences copy$default(ModePreferences modePreferences, boolean z, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = modePreferences.laser;
        }
        if ((i3 & 2) != 0) {
            i = modePreferences.engravingPower;
        }
        if ((i3 & 4) != 0) {
            i2 = modePreferences.boundaryPower;
        }
        return modePreferences.copy(z, i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getLaser() {
        return this.laser;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getEngravingPower() {
        return this.engravingPower;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBoundaryPower() {
        return this.boundaryPower;
    }

    public final ModePreferences copy(boolean laser, int engravingPower, int boundaryPower) {
        return new ModePreferences(laser, engravingPower, boundaryPower);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModePreferences)) {
            return false;
        }
        ModePreferences modePreferences = (ModePreferences) other;
        return this.laser == modePreferences.laser && this.engravingPower == modePreferences.engravingPower && this.boundaryPower == modePreferences.boundaryPower;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.laser) * 31) + Integer.hashCode(this.engravingPower)) * 31) + Integer.hashCode(this.boundaryPower);
    }

    public String toString() {
        return "ModePreferences(laser=" + this.laser + ", engravingPower=" + this.engravingPower + ", boundaryPower=" + this.boundaryPower + ")";
    }

    public ModePreferences(boolean z, int i, int i2) {
        this.laser = z;
        this.engravingPower = i;
        this.boundaryPower = i2;
        if (!engravingOptions.contains(Integer.valueOf(i)) || !boundaryOptions.contains(Integer.valueOf(i2))) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public /* synthetic */ ModePreferences(boolean z, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? 1000 : i, (i3 & 4) != 0 ? 100 : i2);
    }

    public final int getBoundaryPower() {
        return this.boundaryPower;
    }

    public final int getEngravingPower() {
        return this.engravingPower;
    }

    public final boolean getLaser() {
        return this.laser;
    }

    /* JADX INFO: compiled from: ModePreferences.kt */
    @Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\"\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0013R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m444d2 = {"Lcom/example/xie/workbench/ModePreferences$Companion;", "", "<init>", "()V", "engravingOptions", "", "", "getEngravingOptions", "()Ljava/util/List;", "boundaryOptions", "getBoundaryOptions", "normalize", "value", "options", "read", "Lcom/example/xie/workbench/ModePreferences;", "laser", "", "values", "", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<Integer> getEngravingOptions() {
            return ModePreferences.engravingOptions;
        }

        public final List<Integer> getBoundaryOptions() {
            return ModePreferences.boundaryOptions;
        }

        public final ModePreferences read(boolean laser, Map<String, String> values) {
            Integer intOrNull;
            Integer intOrNull2;
            Intrinsics.checkNotNullParameter(values, "values");
            String str = values.get("laserPower");
            int iNormalize = normalize((str == null || (intOrNull2 = StringsKt.toIntOrNull(str)) == null) ? 1000 : intOrNull2.intValue(), getEngravingOptions());
            String str2 = values.get("boundaryPower");
            return new ModePreferences(laser, iNormalize, normalize((str2 == null || (intOrNull = StringsKt.toIntOrNull(str2)) == null) ? 100 : intOrNull.intValue(), getBoundaryOptions()));
        }

        public final int normalize(int value, List<Integer> options) {
            Integer numPrevious;
            Intrinsics.checkNotNullParameter(options, "options");
            ListIterator<Integer> listIterator = options.listIterator(options.size());
            do {
                if (!listIterator.hasPrevious()) {
                    numPrevious = null;
                    break;
                }
                numPrevious = listIterator.previous();
            } while (numPrevious.intValue() > value);
            Integer num = numPrevious;
            return num != null ? num.intValue() : ((Number) CollectionsKt.first((List) options)).intValue();
        }
    }
}
