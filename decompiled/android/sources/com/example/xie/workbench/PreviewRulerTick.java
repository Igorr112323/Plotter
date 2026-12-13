package com.example.xie.workbench;

import kotlin.Metadata;

/* JADX INFO: compiled from: PreviewRulers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, m444d2 = {"Lcom/example/xie/workbench/PreviewRulerTick;", "", "mm", "", "lengthDp", "major", "", "endpoint", "<init>", "(FFZZ)V", "getMm", "()F", "getLengthDp", "getMajor", "()Z", "getEndpoint", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class PreviewRulerTick {
    public static final int $stable = 0;
    private final boolean endpoint;
    private final float lengthDp;
    private final boolean major;
    private final float mm;

    public static /* synthetic */ PreviewRulerTick copy$default(PreviewRulerTick previewRulerTick, float f, float f2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = previewRulerTick.mm;
        }
        if ((i & 2) != 0) {
            f2 = previewRulerTick.lengthDp;
        }
        if ((i & 4) != 0) {
            z = previewRulerTick.major;
        }
        if ((i & 8) != 0) {
            z2 = previewRulerTick.endpoint;
        }
        return previewRulerTick.copy(f, f2, z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getMm() {
        return this.mm;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getLengthDp() {
        return this.lengthDp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getMajor() {
        return this.major;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEndpoint() {
        return this.endpoint;
    }

    public final PreviewRulerTick copy(float mm, float lengthDp, boolean major, boolean endpoint) {
        return new PreviewRulerTick(mm, lengthDp, major, endpoint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreviewRulerTick)) {
            return false;
        }
        PreviewRulerTick previewRulerTick = (PreviewRulerTick) other;
        return Float.compare(this.mm, previewRulerTick.mm) == 0 && Float.compare(this.lengthDp, previewRulerTick.lengthDp) == 0 && this.major == previewRulerTick.major && this.endpoint == previewRulerTick.endpoint;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.mm) * 31) + Float.hashCode(this.lengthDp)) * 31) + Boolean.hashCode(this.major)) * 31) + Boolean.hashCode(this.endpoint);
    }

    public String toString() {
        return "PreviewRulerTick(mm=" + this.mm + ", lengthDp=" + this.lengthDp + ", major=" + this.major + ", endpoint=" + this.endpoint + ")";
    }

    public PreviewRulerTick(float f, float f2, boolean z, boolean z2) {
        this.mm = f;
        this.lengthDp = f2;
        this.major = z;
        this.endpoint = z2;
    }

    public final boolean getEndpoint() {
        return this.endpoint;
    }

    public final float getLengthDp() {
        return this.lengthDp;
    }

    public final boolean getMajor() {
        return this.major;
    }

    public final float getMm() {
        return this.mm;
    }
}
