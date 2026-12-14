package com.example.xie.workbench.auth;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MembershipClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m444d2 = {"Lcom/example/xie/workbench/auth/MemberTerms;", "", "version", "", "membership", "payment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVersion", "()Ljava/lang/String;", "getMembership", "getPayment", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class MemberTerms {
    public static final int $stable = 0;
    private final String membership;
    private final String payment;
    private final String version;

    public static /* synthetic */ MemberTerms copy$default(MemberTerms memberTerms, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = memberTerms.version;
        }
        if ((i & 2) != 0) {
            str2 = memberTerms.membership;
        }
        if ((i & 4) != 0) {
            str3 = memberTerms.payment;
        }
        return memberTerms.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMembership() {
        return this.membership;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPayment() {
        return this.payment;
    }

    public final MemberTerms copy(String version, String membership, String payment) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(membership, "membership");
        Intrinsics.checkNotNullParameter(payment, "payment");
        return new MemberTerms(version, membership, payment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemberTerms)) {
            return false;
        }
        MemberTerms memberTerms = (MemberTerms) other;
        return Intrinsics.areEqual(this.version, memberTerms.version) && Intrinsics.areEqual(this.membership, memberTerms.membership) && Intrinsics.areEqual(this.payment, memberTerms.payment);
    }

    public int hashCode() {
        return (((this.version.hashCode() * 31) + this.membership.hashCode()) * 31) + this.payment.hashCode();
    }

    public String toString() {
        return "MemberTerms(version=" + this.version + ", membership=" + this.membership + ", payment=" + this.payment + ")";
    }

    public MemberTerms(String version, String membership, String payment) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(membership, "membership");
        Intrinsics.checkNotNullParameter(payment, "payment");
        this.version = version;
        this.membership = membership;
        this.payment = payment;
    }

    public final String getMembership() {
        return this.membership;
    }

    public final String getPayment() {
        return this.payment;
    }

    public final String getVersion() {
        return this.version;
    }
}
