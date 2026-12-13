package com.example.xie.workbench.auth;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhoneDeviceIdentity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b`\u0018\u00002\u00020\u0001J(\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\u000fÀ\u0006\u0003"}, m444d2 = {"Lcom/example/xie/workbench/auth/DeviceProof;", "", "deviceId", "", "getDeviceId", "()Ljava/lang/String;", "publicKeyBase64", "getPublicKeyBase64", "sign", "challengeId", "nonce", HintConstants.AUTOFILL_HINT_USERNAME, "appVersion", "signRequest", "canonical", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public interface DeviceProof {
    String getDeviceId();

    String getPublicKeyBase64();

    String sign(String challengeId, String nonce, String username, String appVersion);

    /* JADX INFO: compiled from: PhoneDeviceIdentity.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String signRequest(DeviceProof deviceProof, String canonical) {
            Intrinsics.checkNotNullParameter(canonical, "canonical");
            return DeviceProof.super.signRequest(canonical);
        }
    }

    default String signRequest(String canonical) {
        Intrinsics.checkNotNullParameter(canonical, "canonical");
        throw new IllegalStateException("设备请求签名不可用，请更新应用".toString());
    }
}
