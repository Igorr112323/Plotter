package com.example.xie.workbench.auth;

import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: WeChatAppPayment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0014\u001a\u00020\u0003H\u0016J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003JO\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006#"}, m444d2 = {"Lcom/example/xie/workbench/auth/WeChatAppPayment;", "", "appId", "", "partnerId", "prepayId", "packageValue", "nonceStr", "timeStamp", "sign", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppId", "()Ljava/lang/String;", "getPartnerId", "getPrepayId", "getPackageValue", "getNonceStr", "getTimeStamp", "getSign", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class WeChatAppPayment {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String appId;
    private final String nonceStr;
    private final String packageValue;
    private final String partnerId;
    private final String prepayId;
    private final String sign;
    private final String timeStamp;

    public static /* synthetic */ WeChatAppPayment copy$default(WeChatAppPayment weChatAppPayment, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = weChatAppPayment.appId;
        }
        if ((i & 2) != 0) {
            str2 = weChatAppPayment.partnerId;
        }
        if ((i & 4) != 0) {
            str3 = weChatAppPayment.prepayId;
        }
        if ((i & 8) != 0) {
            str4 = weChatAppPayment.packageValue;
        }
        if ((i & 16) != 0) {
            str5 = weChatAppPayment.nonceStr;
        }
        if ((i & 32) != 0) {
            str6 = weChatAppPayment.timeStamp;
        }
        if ((i & 64) != 0) {
            str7 = weChatAppPayment.sign;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return weChatAppPayment.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPartnerId() {
        return this.partnerId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrepayId() {
        return this.prepayId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPackageValue() {
        return this.packageValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNonceStr() {
        return this.nonceStr;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTimeStamp() {
        return this.timeStamp;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSign() {
        return this.sign;
    }

    public final WeChatAppPayment copy(String appId, String partnerId, String prepayId, String packageValue, String nonceStr, String timeStamp, String sign) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        Intrinsics.checkNotNullParameter(prepayId, "prepayId");
        Intrinsics.checkNotNullParameter(packageValue, "packageValue");
        Intrinsics.checkNotNullParameter(nonceStr, "nonceStr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(sign, "sign");
        return new WeChatAppPayment(appId, partnerId, prepayId, packageValue, nonceStr, timeStamp, sign);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WeChatAppPayment)) {
            return false;
        }
        WeChatAppPayment weChatAppPayment = (WeChatAppPayment) other;
        return Intrinsics.areEqual(this.appId, weChatAppPayment.appId) && Intrinsics.areEqual(this.partnerId, weChatAppPayment.partnerId) && Intrinsics.areEqual(this.prepayId, weChatAppPayment.prepayId) && Intrinsics.areEqual(this.packageValue, weChatAppPayment.packageValue) && Intrinsics.areEqual(this.nonceStr, weChatAppPayment.nonceStr) && Intrinsics.areEqual(this.timeStamp, weChatAppPayment.timeStamp) && Intrinsics.areEqual(this.sign, weChatAppPayment.sign);
    }

    public int hashCode() {
        return (((((((((((this.appId.hashCode() * 31) + this.partnerId.hashCode()) * 31) + this.prepayId.hashCode()) * 31) + this.packageValue.hashCode()) * 31) + this.nonceStr.hashCode()) * 31) + this.timeStamp.hashCode()) * 31) + this.sign.hashCode();
    }

    public WeChatAppPayment(String appId, String partnerId, String prepayId, String packageValue, String nonceStr, String timeStamp, String sign) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        Intrinsics.checkNotNullParameter(prepayId, "prepayId");
        Intrinsics.checkNotNullParameter(packageValue, "packageValue");
        Intrinsics.checkNotNullParameter(nonceStr, "nonceStr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(sign, "sign");
        this.appId = appId;
        this.partnerId = partnerId;
        this.prepayId = prepayId;
        this.packageValue = packageValue;
        this.nonceStr = nonceStr;
        this.timeStamp = timeStamp;
        this.sign = sign;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getPackageValue() {
        return this.packageValue;
    }

    public final String getPartnerId() {
        return this.partnerId;
    }

    public final String getPrepayId() {
        return this.prepayId;
    }

    public final String getNonceStr() {
        return this.nonceStr;
    }

    public final String getSign() {
        return this.sign;
    }

    public final String getTimeStamp() {
        return this.timeStamp;
    }

    /* JADX INFO: compiled from: WeChatAppPayment.kt */
    @Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m444d2 = {"Lcom/example/xie/workbench/auth/WeChatAppPayment$Companion;", "", "<init>", "()V", "parse", "Lcom/example/xie/workbench/auth/WeChatAppPayment;", "json", "Lorg/json/JSONObject;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WeChatAppPayment parse(JSONObject json) throws JSONException {
            Intrinsics.checkNotNullParameter(json, "json");
            String string = json.getString("appId");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = json.getString("partnerId");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = json.getString("prepayId");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = json.getString("packageValue");
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            String string5 = json.getString("nonceStr");
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            String string6 = json.getString("timeStamp");
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            String string7 = json.getString("sign");
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            WeChatAppPayment weChatAppPayment = new WeChatAppPayment(string, string2, string3, string4, string5, string6, string7);
            if (new Regex("wx[A-Za-z0-9]{16}").matches(weChatAppPayment.getAppId()) && new Regex("[0-9]{6,32}").matches(weChatAppPayment.getPartnerId()) && new Regex("[A-Za-z0-9_=-]{1,128}").matches(weChatAppPayment.getPrepayId()) && Intrinsics.areEqual(weChatAppPayment.getPackageValue(), "Sign=WXPay") && new Regex("[A-Za-z0-9]{1,32}").matches(weChatAppPayment.getNonceStr()) && new Regex("[0-9]{10}").matches(weChatAppPayment.getTimeStamp()) && new Regex("[A-Fa-f0-9]{32}").matches(weChatAppPayment.getSign())) {
                long epochSecond = Instant.now().getEpochSecond() - 1800;
                long epochSecond2 = Instant.now().getEpochSecond() + 300;
                long j = Long.parseLong(weChatAppPayment.getTimeStamp());
                if (epochSecond <= j && j <= epochSecond2) {
                    return weChatAppPayment;
                }
            }
            throw new IllegalArgumentException("微信支付参数无效，请刷新订单".toString());
        }
    }

    public String toString() {
        return "WeChatAppPayment(credentials=REDACTED)";
    }
}
