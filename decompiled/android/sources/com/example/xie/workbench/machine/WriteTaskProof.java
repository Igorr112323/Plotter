package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: WritePermitVerifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u000b"}, m444d2 = {"Lcom/example/xie/workbench/machine/WriteTaskProof;", "", "deviceRecordId", "", "token", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDeviceRecordId", "()Ljava/lang/String;", "getToken", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class WriteTaskProof {
    public static final int $stable = 0;
    private final String deviceRecordId;
    private final String token;

    public WriteTaskProof(String deviceRecordId, String token) {
        Intrinsics.checkNotNullParameter(deviceRecordId, "deviceRecordId");
        Intrinsics.checkNotNullParameter(token, "token");
        this.deviceRecordId = deviceRecordId;
        this.token = token;
        if (!new Regex("[a-fA-F0-9]{32}").matches(deviceRecordId) || !new Regex("[a-fA-F0-9]{64}").matches(token)) {
            throw new IllegalArgumentException("书写回执凭证无效".toString());
        }
    }

    public final String getDeviceRecordId() {
        return this.deviceRecordId;
    }

    public final String getToken() {
        return this.token;
    }

    public String toString() {
        return "WriteTaskProof(redacted)";
    }
}
