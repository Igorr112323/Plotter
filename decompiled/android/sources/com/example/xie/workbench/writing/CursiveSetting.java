package com.example.xie.workbench.writing;

import kotlin.Metadata;

/* JADX INFO: compiled from: CursiveSettings.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, m444d2 = {"Lcom/example/xie/workbench/writing/CursiveSetting;", "", "enabled", "", "frequency", "", "<init>", "(ZI)V", "getEnabled", "()Z", "getFrequency", "()I", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class CursiveSetting {
    public static final int $stable = 0;
    private final boolean enabled;
    private final int frequency;

    public static /* synthetic */ CursiveSetting copy$default(CursiveSetting cursiveSetting, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = cursiveSetting.enabled;
        }
        if ((i2 & 2) != 0) {
            i = cursiveSetting.frequency;
        }
        return cursiveSetting.copy(z, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFrequency() {
        return this.frequency;
    }

    public final CursiveSetting copy(boolean enabled, int frequency) {
        return new CursiveSetting(enabled, frequency);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CursiveSetting)) {
            return false;
        }
        CursiveSetting cursiveSetting = (CursiveSetting) other;
        return this.enabled == cursiveSetting.enabled && this.frequency == cursiveSetting.frequency;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.enabled) * 31) + Integer.hashCode(this.frequency);
    }

    public String toString() {
        return "CursiveSetting(enabled=" + this.enabled + ", frequency=" + this.frequency + ")";
    }

    public CursiveSetting(boolean z, int i) {
        this.enabled = z;
        this.frequency = i;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final int getFrequency() {
        return this.frequency;
    }
}
