package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: MotionAuthority.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0081\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006!"}, m444d2 = {"Lcom/example/xie/workbench/machine/PendingPage;", "", "jobId", "", "hash", "total", "", "canReplaceAtomically", "", "waitingForStart", "tracksLifecycle", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZZZ)V", "getJobId", "()Ljava/lang/String;", "getHash", "getTotal", "()I", "getCanReplaceAtomically", "()Z", "getWaitingForStart", "getTracksLifecycle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class PendingPage {
    public static final int $stable = 0;
    private final boolean canReplaceAtomically;
    private final String hash;
    private final String jobId;
    private final int total;
    private final boolean tracksLifecycle;
    private final boolean waitingForStart;

    public static /* synthetic */ PendingPage copy$default(PendingPage pendingPage, String str, String str2, int i, boolean z, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pendingPage.jobId;
        }
        if ((i2 & 2) != 0) {
            str2 = pendingPage.hash;
        }
        if ((i2 & 4) != 0) {
            i = pendingPage.total;
        }
        if ((i2 & 8) != 0) {
            z = pendingPage.canReplaceAtomically;
        }
        if ((i2 & 16) != 0) {
            z2 = pendingPage.waitingForStart;
        }
        if ((i2 & 32) != 0) {
            z3 = pendingPage.tracksLifecycle;
        }
        boolean z4 = z2;
        boolean z5 = z3;
        return pendingPage.copy(str, str2, i, z, z4, z5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getJobId() {
        return this.jobId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHash() {
        return this.hash;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getCanReplaceAtomically() {
        return this.canReplaceAtomically;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getWaitingForStart() {
        return this.waitingForStart;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getTracksLifecycle() {
        return this.tracksLifecycle;
    }

    public final PendingPage copy(String jobId, String hash, int total, boolean canReplaceAtomically, boolean waitingForStart, boolean tracksLifecycle) {
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(hash, "hash");
        return new PendingPage(jobId, hash, total, canReplaceAtomically, waitingForStart, tracksLifecycle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingPage)) {
            return false;
        }
        PendingPage pendingPage = (PendingPage) other;
        return Intrinsics.areEqual(this.jobId, pendingPage.jobId) && Intrinsics.areEqual(this.hash, pendingPage.hash) && this.total == pendingPage.total && this.canReplaceAtomically == pendingPage.canReplaceAtomically && this.waitingForStart == pendingPage.waitingForStart && this.tracksLifecycle == pendingPage.tracksLifecycle;
    }

    public int hashCode() {
        return (((((((((this.jobId.hashCode() * 31) + this.hash.hashCode()) * 31) + Integer.hashCode(this.total)) * 31) + Boolean.hashCode(this.canReplaceAtomically)) * 31) + Boolean.hashCode(this.waitingForStart)) * 31) + Boolean.hashCode(this.tracksLifecycle);
    }

    public String toString() {
        return "PendingPage(jobId=" + this.jobId + ", hash=" + this.hash + ", total=" + this.total + ", canReplaceAtomically=" + this.canReplaceAtomically + ", waitingForStart=" + this.waitingForStart + ", tracksLifecycle=" + this.tracksLifecycle + ")";
    }

    public PendingPage(String jobId, String hash, int i, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(hash, "hash");
        this.jobId = jobId;
        this.hash = hash;
        this.total = i;
        this.canReplaceAtomically = z;
        this.waitingForStart = z2;
        this.tracksLifecycle = z3;
        if (!new Regex("[a-f0-9]{32}").matches(jobId) || !new Regex("[a-fA-F0-9]{64}").matches(hash) || 1 > i || i >= 10000001) {
            throw new IllegalArgumentException("后台旧任务记录无效".toString());
        }
    }

    public /* synthetic */ PendingPage(String str, String str2, int i, boolean z, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? false : z3);
    }

    public final String getHash() {
        return this.hash;
    }

    public final String getJobId() {
        return this.jobId;
    }

    public final int getTotal() {
        return this.total;
    }

    public final boolean getCanReplaceAtomically() {
        return this.canReplaceAtomically;
    }

    public final boolean getTracksLifecycle() {
        return this.tracksLifecycle;
    }

    public final boolean getWaitingForStart() {
        return this.waitingForStart;
    }
}
