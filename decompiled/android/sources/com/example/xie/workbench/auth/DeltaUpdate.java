package com.example.xie.workbench.auth;

import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppUpdateClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, m444d2 = {"Lcom/example/xie/workbench/auth/DeltaUpdate;", "", "downloadUrl", "", "sha256", "bytes", "", "baselines", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;)V", "getDownloadUrl", "()Ljava/lang/String;", "getSha256", "getBytes", "()J", "getBaselines", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class DeltaUpdate {
    public static final int $stable = 8;
    private final Set<String> baselines;
    private final long bytes;
    private final String downloadUrl;
    private final String sha256;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeltaUpdate copy$default(DeltaUpdate deltaUpdate, String str, String str2, long j, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deltaUpdate.downloadUrl;
        }
        if ((i & 2) != 0) {
            str2 = deltaUpdate.sha256;
        }
        if ((i & 4) != 0) {
            j = deltaUpdate.bytes;
        }
        if ((i & 8) != 0) {
            set = deltaUpdate.baselines;
        }
        Set set2 = set;
        return deltaUpdate.copy(str, str2, j, set2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSha256() {
        return this.sha256;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getBytes() {
        return this.bytes;
    }

    public final Set<String> component4() {
        return this.baselines;
    }

    public final DeltaUpdate copy(String downloadUrl, String sha256, long bytes, Set<String> baselines) {
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Intrinsics.checkNotNullParameter(baselines, "baselines");
        return new DeltaUpdate(downloadUrl, sha256, bytes, baselines);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeltaUpdate)) {
            return false;
        }
        DeltaUpdate deltaUpdate = (DeltaUpdate) other;
        return Intrinsics.areEqual(this.downloadUrl, deltaUpdate.downloadUrl) && Intrinsics.areEqual(this.sha256, deltaUpdate.sha256) && this.bytes == deltaUpdate.bytes && Intrinsics.areEqual(this.baselines, deltaUpdate.baselines);
    }

    public int hashCode() {
        return (((((this.downloadUrl.hashCode() * 31) + this.sha256.hashCode()) * 31) + Long.hashCode(this.bytes)) * 31) + this.baselines.hashCode();
    }

    public String toString() {
        return "DeltaUpdate(downloadUrl=" + this.downloadUrl + ", sha256=" + this.sha256 + ", bytes=" + this.bytes + ", baselines=" + this.baselines + ")";
    }

    public DeltaUpdate(String downloadUrl, String sha256, long j, Set<String> baselines) {
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Intrinsics.checkNotNullParameter(baselines, "baselines");
        this.downloadUrl = downloadUrl;
        this.sha256 = sha256;
        this.bytes = j;
        this.baselines = baselines;
    }

    public final Set<String> getBaselines() {
        return this.baselines;
    }

    public final long getBytes() {
        return this.bytes;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final String getSha256() {
        return this.sha256;
    }
}
