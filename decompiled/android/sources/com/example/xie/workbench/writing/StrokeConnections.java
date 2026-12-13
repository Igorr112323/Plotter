package com.example.xie.workbench.writing;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StrokeConnections.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0011\u001a\u00020\u0000J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m444d2 = {"Lcom/example/xie/workbench/writing/StrokeConnections;", "", "enabled", "", "frequency", "", "rules", "", "Lcom/example/xie/workbench/writing/StrokeConnectionRule;", "<init>", "(ZILjava/util/Set;)V", "getEnabled", "()Z", "getFrequency", "()I", "getRules", "()Ljava/util/Set;", "selectAll", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class StrokeConnections {
    public static final int $stable = 8;
    private final boolean enabled;
    private final int frequency;
    private final Set<StrokeConnectionRule> rules;

    public StrokeConnections() {
        this(false, 0, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StrokeConnections copy$default(StrokeConnections strokeConnections, boolean z, int i, Set set, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = strokeConnections.enabled;
        }
        if ((i2 & 2) != 0) {
            i = strokeConnections.frequency;
        }
        if ((i2 & 4) != 0) {
            set = strokeConnections.rules;
        }
        return strokeConnections.copy(z, i, set);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFrequency() {
        return this.frequency;
    }

    public final Set<StrokeConnectionRule> component3() {
        return this.rules;
    }

    public final StrokeConnections copy(boolean enabled, int frequency, Set<? extends StrokeConnectionRule> rules) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        return new StrokeConnections(enabled, frequency, rules);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StrokeConnections)) {
            return false;
        }
        StrokeConnections strokeConnections = (StrokeConnections) other;
        return this.enabled == strokeConnections.enabled && this.frequency == strokeConnections.frequency && Intrinsics.areEqual(this.rules, strokeConnections.rules);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.enabled) * 31) + Integer.hashCode(this.frequency)) * 31) + this.rules.hashCode();
    }

    public String toString() {
        return "StrokeConnections(enabled=" + this.enabled + ", frequency=" + this.frequency + ", rules=" + this.rules + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StrokeConnections(boolean z, int i, Set<? extends StrokeConnectionRule> rules) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        this.enabled = z;
        this.frequency = i;
        this.rules = rules;
        if (i < 0 || i >= 101) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final int getFrequency() {
        return this.frequency;
    }

    public /* synthetic */ StrokeConnections(boolean z, int i, Set set, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? 100 : i, (i2 & 4) != 0 ? SetsKt.emptySet() : set);
    }

    public final Set<StrokeConnectionRule> getRules() {
        return this.rules;
    }

    public final StrokeConnections selectAll() {
        return copy$default(this, true, 0, CollectionsKt.toSet(StrokeConnectionRule.getEntries()), 2, null);
    }
}
