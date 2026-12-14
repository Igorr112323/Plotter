package com.example.xie.workbench.auth;

import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MembershipClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0014\u001a\u00020\u0003H\u0016J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003J?\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, m444d2 = {"Lcom/example/xie/workbench/auth/MemberOrder;", "", "id", "", "qr", "expires", "Ljava/time/Instant;", "purchaseToken", "weChatApp", "Lcom/example/xie/workbench/auth/WeChatAppPayment;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/Instant;Ljava/lang/String;Lcom/example/xie/workbench/auth/WeChatAppPayment;)V", "getId", "()Ljava/lang/String;", "getQr", "getExpires", "()Ljava/time/Instant;", "getPurchaseToken", "getWeChatApp", "()Lcom/example/xie/workbench/auth/WeChatAppPayment;", "toString", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class MemberOrder {
    public static final int $stable = 8;
    private final Instant expires;
    private final String id;
    private final String purchaseToken;
    private final String qr;
    private final WeChatAppPayment weChatApp;

    public static /* synthetic */ MemberOrder copy$default(MemberOrder memberOrder, String str, String str2, Instant instant, String str3, WeChatAppPayment weChatAppPayment, int i, Object obj) {
        if ((i & 1) != 0) {
            str = memberOrder.id;
        }
        if ((i & 2) != 0) {
            str2 = memberOrder.qr;
        }
        if ((i & 4) != 0) {
            instant = memberOrder.expires;
        }
        if ((i & 8) != 0) {
            str3 = memberOrder.purchaseToken;
        }
        if ((i & 16) != 0) {
            weChatAppPayment = memberOrder.weChatApp;
        }
        WeChatAppPayment weChatAppPayment2 = weChatAppPayment;
        Instant instant2 = instant;
        return memberOrder.copy(str, str2, instant2, str3, weChatAppPayment2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQr() {
        return this.qr;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Instant getExpires() {
        return this.expires;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final WeChatAppPayment getWeChatApp() {
        return this.weChatApp;
    }

    public final MemberOrder copy(String id, String qr, Instant expires, String purchaseToken, WeChatAppPayment weChatApp) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(qr, "qr");
        Intrinsics.checkNotNullParameter(expires, "expires");
        return new MemberOrder(id, qr, expires, purchaseToken, weChatApp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemberOrder)) {
            return false;
        }
        MemberOrder memberOrder = (MemberOrder) other;
        return Intrinsics.areEqual(this.id, memberOrder.id) && Intrinsics.areEqual(this.qr, memberOrder.qr) && Intrinsics.areEqual(this.expires, memberOrder.expires) && Intrinsics.areEqual(this.purchaseToken, memberOrder.purchaseToken) && Intrinsics.areEqual(this.weChatApp, memberOrder.weChatApp);
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.qr.hashCode()) * 31) + this.expires.hashCode()) * 31;
        String str = this.purchaseToken;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        WeChatAppPayment weChatAppPayment = this.weChatApp;
        return iHashCode2 + (weChatAppPayment != null ? weChatAppPayment.hashCode() : 0);
    }

    public MemberOrder(String id, String qr, Instant expires, String str, WeChatAppPayment weChatAppPayment) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(qr, "qr");
        Intrinsics.checkNotNullParameter(expires, "expires");
        this.id = id;
        this.qr = qr;
        this.expires = expires;
        this.purchaseToken = str;
        this.weChatApp = weChatAppPayment;
    }

    public /* synthetic */ MemberOrder(String str, String str2, Instant instant, String str3, WeChatAppPayment weChatAppPayment, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, instant, str3, (i & 16) != 0 ? null : weChatAppPayment);
    }

    public final Instant getExpires() {
        return this.expires;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    public final String getQr() {
        return this.qr;
    }

    public final WeChatAppPayment getWeChatApp() {
        return this.weChatApp;
    }

    public String toString() {
        return "MemberOrder(credentials=REDACTED)";
    }
}
