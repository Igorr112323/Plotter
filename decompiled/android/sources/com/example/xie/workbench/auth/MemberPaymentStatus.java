package com.example.xie.workbench.auth;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MembershipClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001d"}, m444d2 = {"Lcom/example/xie/workbench/auth/MemberPaymentStatus;", "", "paid", "", "ended", "message", "", "registrationCode", "registrationUrl", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPaid", "()Z", "getEnded", "getMessage", "()Ljava/lang/String;", "getRegistrationCode", "getRegistrationUrl", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class MemberPaymentStatus {
    public static final int $stable = 0;
    private final boolean ended;
    private final String message;
    private final boolean paid;
    private final String registrationCode;
    private final String registrationUrl;

    public static /* synthetic */ MemberPaymentStatus copy$default(MemberPaymentStatus memberPaymentStatus, boolean z, boolean z2, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = memberPaymentStatus.paid;
        }
        if ((i & 2) != 0) {
            z2 = memberPaymentStatus.ended;
        }
        if ((i & 4) != 0) {
            str = memberPaymentStatus.message;
        }
        if ((i & 8) != 0) {
            str2 = memberPaymentStatus.registrationCode;
        }
        if ((i & 16) != 0) {
            str3 = memberPaymentStatus.registrationUrl;
        }
        String str4 = str3;
        String str5 = str;
        return memberPaymentStatus.copy(z, z2, str5, str2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getPaid() {
        return this.paid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEnded() {
        return this.ended;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRegistrationCode() {
        return this.registrationCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRegistrationUrl() {
        return this.registrationUrl;
    }

    public final MemberPaymentStatus copy(boolean paid, boolean ended, String message, String registrationCode, String registrationUrl) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(registrationCode, "registrationCode");
        Intrinsics.checkNotNullParameter(registrationUrl, "registrationUrl");
        return new MemberPaymentStatus(paid, ended, message, registrationCode, registrationUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemberPaymentStatus)) {
            return false;
        }
        MemberPaymentStatus memberPaymentStatus = (MemberPaymentStatus) other;
        return this.paid == memberPaymentStatus.paid && this.ended == memberPaymentStatus.ended && Intrinsics.areEqual(this.message, memberPaymentStatus.message) && Intrinsics.areEqual(this.registrationCode, memberPaymentStatus.registrationCode) && Intrinsics.areEqual(this.registrationUrl, memberPaymentStatus.registrationUrl);
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.paid) * 31) + Boolean.hashCode(this.ended)) * 31) + this.message.hashCode()) * 31) + this.registrationCode.hashCode()) * 31) + this.registrationUrl.hashCode();
    }

    public String toString() {
        return "MemberPaymentStatus(paid=" + this.paid + ", ended=" + this.ended + ", message=" + this.message + ", registrationCode=" + this.registrationCode + ", registrationUrl=" + this.registrationUrl + ")";
    }

    public MemberPaymentStatus(boolean z, boolean z2, String message, String registrationCode, String registrationUrl) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(registrationCode, "registrationCode");
        Intrinsics.checkNotNullParameter(registrationUrl, "registrationUrl");
        this.paid = z;
        this.ended = z2;
        this.message = message;
        this.registrationCode = registrationCode;
        this.registrationUrl = registrationUrl;
    }

    public /* synthetic */ MemberPaymentStatus(boolean z, boolean z2, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, str, (i & 8) != 0 ? "" : str2, (i & 16) != 0 ? "" : str3);
    }

    public final boolean getEnded() {
        return this.ended;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getPaid() {
        return this.paid;
    }

    public final String getRegistrationCode() {
        return this.registrationCode;
    }

    public final String getRegistrationUrl() {
        return this.registrationUrl;
    }
}
