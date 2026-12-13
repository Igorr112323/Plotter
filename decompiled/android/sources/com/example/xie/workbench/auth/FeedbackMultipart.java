package com.example.xie.workbench.auth;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.cms.CMSAttributeTableGenerator;

/* JADX INFO: compiled from: FeedbackClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m444d2 = {"Lcom/example/xie/workbench/auth/FeedbackMultipart;", "", CMSAttributeTableGenerator.CONTENT_TYPE, "", "bytes", "", "<init>", "(Ljava/lang/String;[B)V", "getContentType", "()Ljava/lang/String;", "getBytes", "()[B", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class FeedbackMultipart {
    public static final int $stable = 8;
    private final byte[] bytes;
    private final String contentType;

    public static /* synthetic */ FeedbackMultipart copy$default(FeedbackMultipart feedbackMultipart, String str, byte[] bArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = feedbackMultipart.contentType;
        }
        if ((i & 2) != 0) {
            bArr = feedbackMultipart.bytes;
        }
        return feedbackMultipart.copy(str, bArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final byte[] getBytes() {
        return this.bytes;
    }

    public final FeedbackMultipart copy(String contentType, byte[] bytes) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return new FeedbackMultipart(contentType, bytes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackMultipart)) {
            return false;
        }
        FeedbackMultipart feedbackMultipart = (FeedbackMultipart) other;
        return Intrinsics.areEqual(this.contentType, feedbackMultipart.contentType) && Intrinsics.areEqual(this.bytes, feedbackMultipart.bytes);
    }

    public int hashCode() {
        return (this.contentType.hashCode() * 31) + Arrays.hashCode(this.bytes);
    }

    public String toString() {
        return "FeedbackMultipart(contentType=" + this.contentType + ", bytes=" + Arrays.toString(this.bytes) + ")";
    }

    public FeedbackMultipart(String contentType, byte[] bytes) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.contentType = contentType;
        this.bytes = bytes;
    }

    public final byte[] getBytes() {
        return this.bytes;
    }

    public final String getContentType() {
        return this.contentType;
    }
}
