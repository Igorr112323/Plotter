package com.example.xie.workbench;

import com.example.xie.workbench.machine.MotionSettings;
import com.example.xie.workbench.machine.StrokeDynamics;
import com.example.xie.workbench.machine.WritingProfile;
import java.math.BigDecimal;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: SpeedPreferences.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\rJ\u001a\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00050\u00050\u0012J\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00150\u0012J\u0016\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0005J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\rHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\""}, m444d2 = {"Lcom/example/xie/workbench/SpeedPreferences;", "", "motion", "Lcom/example/xie/workbench/machine/MotionSettings;", "preset", "", "<init>", "(Lcom/example/xie/workbench/machine/MotionSettings;Ljava/lang/String;)V", "getMotion", "()Lcom/example/xie/workbench/machine/MotionSettings;", "getPreset", "()Ljava/lang/String;", "mode", "", "getMode", "()I", "index", "values", "", "kotlin.jvm.PlatformType", "toggles", "", "field", "key", "value", "name", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class SpeedPreferences {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final MotionSettings motion;
    private final String preset;

    public static /* synthetic */ SpeedPreferences copy$default(SpeedPreferences speedPreferences, MotionSettings motionSettings, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            motionSettings = speedPreferences.motion;
        }
        if ((i & 2) != 0) {
            str = speedPreferences.preset;
        }
        return speedPreferences.copy(motionSettings, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MotionSettings getMotion() {
        return this.motion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPreset() {
        return this.preset;
    }

    public final SpeedPreferences copy(MotionSettings motion, String preset) {
        Intrinsics.checkNotNullParameter(motion, "motion");
        Intrinsics.checkNotNullParameter(preset, "preset");
        return new SpeedPreferences(motion, preset);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeedPreferences)) {
            return false;
        }
        SpeedPreferences speedPreferences = (SpeedPreferences) other;
        return Intrinsics.areEqual(this.motion, speedPreferences.motion) && Intrinsics.areEqual(this.preset, speedPreferences.preset);
    }

    public int hashCode() {
        return (this.motion.hashCode() * 31) + this.preset.hashCode();
    }

    public String toString() {
        return "SpeedPreferences(motion=" + this.motion + ", preset=" + this.preset + ")";
    }

    public SpeedPreferences(MotionSettings motion, String preset) {
        Intrinsics.checkNotNullParameter(motion, "motion");
        Intrinsics.checkNotNullParameter(preset, "preset");
        this.motion = motion;
        this.preset = preset;
    }

    public final MotionSettings getMotion() {
        return this.motion;
    }

    public final String getPreset() {
        return this.preset;
    }

    public final int getMode() {
        if (this.motion.getDynamics().getEnabled()) {
            return 2;
        }
        return this.motion.getVariationEnabled() ? 1 : 0;
    }

    public final SpeedPreferences mode(int index) {
        MotionSettings motionSettings = this.motion;
        return copy$default(this, motionSettings.copy((151 & 1) != 0 ? motionSettings.travelFeed : 0.0d, (151 & 2) != 0 ? motionSettings.writeFeed : 0.0d, (151 & 4) != 0 ? motionSettings.zFeed : 0.0d, (151 & 8) != 0 ? motionSettings.penDown : 0.0d, (151 & 16) != 0 ? motionSettings.variationEnabled : index == 1, (151 & 32) != 0 ? motionSettings.startZ : 0.0d, (151 & 64) != 0 ? motionSettings.endZ : 0.0d, (151 & 128) != 0 ? motionSettings.dynamics : StrokeDynamics.copy$default(motionSettings.getDynamics(), index == 2, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, Videoio.CAP_PROP_XI_DEBOUNCE_POL, null)), null, 2, null);
    }

    public final Map<String, String> values() {
        Companion companion = INSTANCE;
        return MapsKt.plus(MapsKt.mapOf(TuplesKt.m451to("travelSpeed", companion.number(this.motion.getTravelFeed())), TuplesKt.m451to("writeSpeed", companion.number(this.motion.getWriteFeed())), TuplesKt.m451to("dropSpeed", companion.number(this.motion.getZFeed())), TuplesKt.m451to("dropHeight", companion.number(this.motion.getPenDown())), TuplesKt.m451to("penDownStart", companion.number(this.motion.getStartZ())), TuplesKt.m451to("penDownEnd", companion.number(this.motion.getEndZ()))), this.motion.getDynamics().values());
    }

    public final Map<String, Boolean> toggles() {
        return MapsKt.mapOf(TuplesKt.m451to("penDownVariation", Boolean.valueOf(this.motion.getVariationEnabled())), TuplesKt.m451to("strokeDynamics", Boolean.valueOf(this.motion.getDynamics().getEnabled())));
    }

    public final SpeedPreferences field(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return copy$default(this, MotionSettings.INSTANCE.from(MapsKt.plus(values(), TuplesKt.m451to(key, value)), toggles()), null, 2, null);
    }

    /* JADX INFO: compiled from: SpeedPreferences.kt */
    @Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\u0007\u001a\u00020\bJ6\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000f\u001a\u00020\u0005¨\u0006\u0010"}, m444d2 = {"Lcom/example/xie/workbench/SpeedPreferences$Companion;", "", "<init>", "()V", "number", "", "kotlin.jvm.PlatformType", "value", "", "read", "Lcom/example/xie/workbench/SpeedPreferences;", "values", "", "toggles", "", "preset", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String number(double value) {
            return BigDecimal.valueOf(value).stripTrailingZeros().toPlainString();
        }

        public final SpeedPreferences read(Map<String, String> values, Map<String, Boolean> toggles, String preset) {
            Intrinsics.checkNotNullParameter(values, "values");
            Intrinsics.checkNotNullParameter(toggles, "toggles");
            Intrinsics.checkNotNullParameter(preset, "preset");
            MotionSettings motionSettingsFrom = MotionSettings.INSTANCE.from(values, toggles);
            MotionSettings motionSettingsCopy = motionSettingsFrom.copy((151 & 1) != 0 ? motionSettingsFrom.travelFeed : 0.0d, (151 & 2) != 0 ? motionSettingsFrom.writeFeed : 0.0d, (151 & 4) != 0 ? motionSettingsFrom.zFeed : 0.0d, (151 & 8) != 0 ? motionSettingsFrom.penDown : read$depth(motionSettingsFrom.getPenDown()), (151 & 16) != 0 ? motionSettingsFrom.variationEnabled : false, (151 & 32) != 0 ? motionSettingsFrom.startZ : read$depth(motionSettingsFrom.getStartZ()), (151 & 64) != 0 ? motionSettingsFrom.endZ : read$depth(motionSettingsFrom.getEndZ()), (151 & 128) != 0 ? motionSettingsFrom.dynamics : null);
            String str = WritingProfile.DEFAULT_PRESET;
            String str2 = CollectionsKt.listOf((Object[]) new String[]{"精细", WritingProfile.DEFAULT_PRESET, "快速"}).contains(preset) ? preset : null;
            if (str2 != null) {
                str = str2;
            }
            return new SpeedPreferences(motionSettingsCopy, str);
        }

        private static final double read$depth(double d) {
            return RangesKt.coerceIn(Math.floor(d + 0.5d), 3.0d, 10.0d);
        }
    }

    public final SpeedPreferences preset(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual(name, this.preset)) {
            return this;
        }
        MotionSettings.Companion companion = MotionSettings.INSTANCE;
        Map<String, String> mapValues = values();
        Map<String, String> mapPresetValues = WritingProfile.INSTANCE.presetValues(name);
        if (mapPresetValues != null) {
            return copy(companion.from(MapsKt.plus(mapValues, mapPresetValues), toggles()), name);
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }
}
