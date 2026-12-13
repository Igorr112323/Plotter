package com.example.xie.workbench.auth;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppUpdateClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, m444d2 = {"Lcom/example/xie/workbench/auth/AppUpdate;", "", "version", "", "notes", "downloadUrl", "sha256", "bytes", "", "delta", "Lcom/example/xie/workbench/auth/DeltaUpdate;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLcom/example/xie/workbench/auth/DeltaUpdate;)V", "getVersion", "()Ljava/lang/String;", "getNotes", "getDownloadUrl", "getSha256", "getBytes", "()J", "getDelta", "()Lcom/example/xie/workbench/auth/DeltaUpdate;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class AppUpdate {
    public static final int $stable = 8;
    private final long bytes;
    private final DeltaUpdate delta;
    private final String downloadUrl;
    private final String notes;
    private final String sha256;
    private final String version;

    public static /* synthetic */ AppUpdate copy$default(AppUpdate appUpdate, String str, String str2, String str3, String str4, long j, DeltaUpdate deltaUpdate, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appUpdate.version;
        }
        if ((i & 2) != 0) {
            str2 = appUpdate.notes;
        }
        if ((i & 4) != 0) {
            str3 = appUpdate.downloadUrl;
        }
        if ((i & 8) != 0) {
            str4 = appUpdate.sha256;
        }
        if ((i & 16) != 0) {
            j = appUpdate.bytes;
        }
        if ((i & 32) != 0) {
            deltaUpdate = appUpdate.delta;
        }
        DeltaUpdate deltaUpdate2 = deltaUpdate;
        long j2 = j;
        return appUpdate.copy(str, str2, str3, str4, j2, deltaUpdate2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSha256() {
        return this.sha256;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getBytes() {
        return this.bytes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DeltaUpdate getDelta() {
        return this.delta;
    }

    public final AppUpdate copy(String version, String notes, String downloadUrl, String sha256, long bytes, DeltaUpdate delta) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        return new AppUpdate(version, notes, downloadUrl, sha256, bytes, delta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppUpdate)) {
            return false;
        }
        AppUpdate appUpdate = (AppUpdate) other;
        return Intrinsics.areEqual(this.version, appUpdate.version) && Intrinsics.areEqual(this.notes, appUpdate.notes) && Intrinsics.areEqual(this.downloadUrl, appUpdate.downloadUrl) && Intrinsics.areEqual(this.sha256, appUpdate.sha256) && this.bytes == appUpdate.bytes && Intrinsics.areEqual(this.delta, appUpdate.delta);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.version.hashCode() * 31) + this.notes.hashCode()) * 31) + this.downloadUrl.hashCode()) * 31) + this.sha256.hashCode()) * 31) + Long.hashCode(this.bytes)) * 31;
        DeltaUpdate deltaUpdate = this.delta;
        return iHashCode + (deltaUpdate == null ? 0 : deltaUpdate.hashCode());
    }

    public String toString() {
        return "AppUpdate(version=" + this.version + ", notes=" + this.notes + ", downloadUrl=" + this.downloadUrl + ", sha256=" + this.sha256 + ", bytes=" + this.bytes + ", delta=" + this.delta + ")";
    }

    public AppUpdate(String version, String notes, String downloadUrl, String sha256, long j, DeltaUpdate deltaUpdate) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        this.version = version;
        this.notes = notes;
        this.downloadUrl = downloadUrl;
        this.sha256 = sha256;
        this.bytes = j;
        this.delta = deltaUpdate;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final String getVersion() {
        return this.version;
    }

    public /* synthetic */ AppUpdate(String str, String str2, String str3, String str4, long j, DeltaUpdate deltaUpdate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? 0L : j, (i & 32) != 0 ? null : deltaUpdate);
    }

    public final long getBytes() {
        return this.bytes;
    }

    public final DeltaUpdate getDelta() {
        return this.delta;
    }

    public final String getSha256() {
        return this.sha256;
    }
}
