package com.example.xie.workbench;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: SoftwarePreferences.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001 B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000b¨\u0006!"}, m444d2 = {"Lcom/example/xie/workbench/SoftwarePreferences;", "", "prompt", "", "sound", "returnHome", "liftText", "", "<init>", "(ZZZLjava/lang/String;)V", "getPrompt", "()Z", "getSound", "getReturnHome", "getLiftText", "()Ljava/lang/String;", "lift", "", "getLift", "()Ljava/lang/Double;", "valid", "getValid", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class SoftwarePreferences {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String liftText;
    private final boolean prompt;
    private final boolean returnHome;
    private final boolean sound;

    public SoftwarePreferences() {
        this(false, false, false, null, 15, null);
    }

    public static /* synthetic */ SoftwarePreferences copy$default(SoftwarePreferences softwarePreferences, boolean z, boolean z2, boolean z3, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = softwarePreferences.prompt;
        }
        if ((i & 2) != 0) {
            z2 = softwarePreferences.sound;
        }
        if ((i & 4) != 0) {
            z3 = softwarePreferences.returnHome;
        }
        if ((i & 8) != 0) {
            str = softwarePreferences.liftText;
        }
        return softwarePreferences.copy(z, z2, z3, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getPrompt() {
        return this.prompt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSound() {
        return this.sound;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getReturnHome() {
        return this.returnHome;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLiftText() {
        return this.liftText;
    }

    public final SoftwarePreferences copy(boolean prompt, boolean sound, boolean returnHome, String liftText) {
        Intrinsics.checkNotNullParameter(liftText, "liftText");
        return new SoftwarePreferences(prompt, sound, returnHome, liftText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SoftwarePreferences)) {
            return false;
        }
        SoftwarePreferences softwarePreferences = (SoftwarePreferences) other;
        return this.prompt == softwarePreferences.prompt && this.sound == softwarePreferences.sound && this.returnHome == softwarePreferences.returnHome && Intrinsics.areEqual(this.liftText, softwarePreferences.liftText);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.prompt) * 31) + Boolean.hashCode(this.sound)) * 31) + Boolean.hashCode(this.returnHome)) * 31) + this.liftText.hashCode();
    }

    public String toString() {
        return "SoftwarePreferences(prompt=" + this.prompt + ", sound=" + this.sound + ", returnHome=" + this.returnHome + ", liftText=" + this.liftText + ")";
    }

    public SoftwarePreferences(boolean z, boolean z2, boolean z3, String liftText) {
        Intrinsics.checkNotNullParameter(liftText, "liftText");
        this.prompt = z;
        this.sound = z2;
        this.returnHome = z3;
        this.liftText = liftText;
    }

    public final boolean getPrompt() {
        return this.prompt;
    }

    public final boolean getReturnHome() {
        return this.returnHome;
    }

    public final boolean getSound() {
        return this.sound;
    }

    public /* synthetic */ SoftwarePreferences(boolean z, boolean z2, boolean z3, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? true : z3, (i & 8) != 0 ? "0.0" : str);
    }

    public final String getLiftText() {
        return this.liftText;
    }

    public final Double getLift() {
        Double doubleOrNull = StringsKt.toDoubleOrNull(this.liftText);
        if (doubleOrNull != null) {
            double dDoubleValue = doubleOrNull.doubleValue();
            if (Math.abs(dDoubleValue) <= Double.MAX_VALUE && 0.0d <= dDoubleValue && dDoubleValue <= 3.0d && new Regex("(?:\\d+(?:\\.\\d?)?|\\.\\d)").matches(this.liftText)) {
                return doubleOrNull;
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: SoftwarePreferences.kt */
    @Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J.\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u000b¨\u0006\u000e"}, m444d2 = {"Lcom/example/xie/workbench/SoftwarePreferences$Companion;", "", "<init>", "()V", "storedLift", "", TextBundle.TEXT_ENTRY, "", "read", "Lcom/example/xie/workbench/SoftwarePreferences;", "values", "", "toggles", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0030  */
        public final double storedLift(String text) {
            float fFloatValue;
            String string;
            Float floatOrNull;
            if (text == null || (string = StringsKt.trim((CharSequence) text).toString()) == null || (floatOrNull = StringsKt.toFloatOrNull(string)) == null) {
                fFloatValue = 0.0f;
            } else {
                if (Math.abs(floatOrNull.floatValue()) > Float.MAX_VALUE) {
                    floatOrNull = null;
                }
                if (floatOrNull != null) {
                    fFloatValue = floatOrNull.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
            }
            return Math.floor((((double) RangesKt.coerceIn(fFloatValue, 0.0f, 3.0f)) * 10.0d) + 0.5d) / 10.0d;
        }

        public final SoftwarePreferences read(Map<String, String> values, Map<String, Boolean> toggles) {
            Intrinsics.checkNotNullParameter(values, "values");
            Intrinsics.checkNotNullParameter(toggles, "toggles");
            return new SoftwarePreferences(Intrinsics.areEqual((Object) toggles.get("completionPrompt"), (Object) true), Intrinsics.areEqual((Object) toggles.get("completionSound"), (Object) true), !Intrinsics.areEqual((Object) toggles.get("returnHome"), (Object) false), String.valueOf(storedLift(values.get("liftHeight"))));
        }
    }

    public final boolean getValid() {
        return (this.returnHome && getLift() == null) ? false : true;
    }
}
