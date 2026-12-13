package com.example.xie.workbench.fonts;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoImages.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m444d2 = {"Lcom/example/xie/workbench/fonts/PhotoSource;", "", "uri", "Landroid/net/Uri;", "rotation", "", "<init>", "(Landroid/net/Uri;I)V", "getUri", "()Landroid/net/Uri;", "getRotation", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class PhotoSource {
    public static final int $stable = 8;
    private final int rotation;
    private final Uri uri;

    public static /* synthetic */ PhotoSource copy$default(PhotoSource photoSource, Uri uri, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            uri = photoSource.uri;
        }
        if ((i2 & 2) != 0) {
            i = photoSource.rotation;
        }
        return photoSource.copy(uri, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRotation() {
        return this.rotation;
    }

    public final PhotoSource copy(Uri uri, int rotation) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new PhotoSource(uri, rotation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoSource)) {
            return false;
        }
        PhotoSource photoSource = (PhotoSource) other;
        return Intrinsics.areEqual(this.uri, photoSource.uri) && this.rotation == photoSource.rotation;
    }

    public int hashCode() {
        return (this.uri.hashCode() * 31) + Integer.hashCode(this.rotation);
    }

    public String toString() {
        return "PhotoSource(uri=" + this.uri + ", rotation=" + this.rotation + ")";
    }

    public PhotoSource(Uri uri, int i) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.uri = uri;
        this.rotation = i;
    }

    public /* synthetic */ PhotoSource(Uri uri, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(uri, (i2 & 2) != 0 ? 0 : i);
    }

    public final int getRotation() {
        return this.rotation;
    }

    public final Uri getUri() {
        return this.uri;
    }
}
