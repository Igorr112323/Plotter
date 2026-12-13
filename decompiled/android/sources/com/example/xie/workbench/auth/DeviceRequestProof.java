package com.example.xie.workbench.auth;

import java.time.Instant;
import java.util.UUID;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DeviceRequestProof.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u000f"}, m444d2 = {"Lcom/example/xie/workbench/auth/DeviceRequestProof;", "", "<init>", "()V", "attach", "", "connection", "Ljavax/net/ssl/HttpsURLConnection;", "path", "", "token", "body", "", "identity", "Lcom/example/xie/workbench/auth/DeviceProof;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class DeviceRequestProof {
    public static final int $stable = 0;
    public static final DeviceRequestProof INSTANCE = new DeviceRequestProof();

    private DeviceRequestProof() {
    }

    public final void attach(HttpsURLConnection connection, String path, String token, byte[] body, DeviceProof identity) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(identity, "identity");
        String str = token;
        if (!StringsKt.isBlank(str) && token.length() <= 16384) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\r' && cCharAt != '\n') {
                }
            }
            String strValueOf = String.valueOf(Instant.now().getEpochSecond());
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strReplace$default = StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
            String[] strArr = new String[7];
            strArr[0] = "BtWriter.RequestProof.v1";
            strArr[1] = connection.getRequestMethod();
            strArr[2] = "/" + path;
            strArr[3] = strValueOf;
            strArr[4] = strReplace$default;
            DeviceProofEncoding deviceProofEncoding = DeviceProofEncoding.INSTANCE;
            byte[] bytes = token.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            strArr[5] = deviceProofEncoding.hash(bytes);
            strArr[6] = DeviceProofEncoding.INSTANCE.hash(body == null ? new byte[0] : body);
            String strSignRequest = identity.signRequest(CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) strArr), "\n", null, null, 0, null, null, 62, null));
            connection.setRequestProperty("X-BtWriter-Time", strValueOf);
            connection.setRequestProperty("X-BtWriter-Nonce", strReplace$default);
            connection.setRequestProperty("X-BtWriter-Proof", strSignRequest);
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }
}
