package com.example.xie.workbench.auth;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: AuthorizationClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&¨\u0006\bÀ\u0006\u0003"}, m444d2 = {"Lcom/example/xie/workbench/auth/AuthorizationTransport;", "", NotificationCompat.CATEGORY_CALL, "Lorg/json/JSONObject;", "path", "", "body", "token", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public interface AuthorizationTransport {
    JSONObject call(String path, JSONObject body, String token);

    /* JADX INFO: compiled from: AuthorizationClient.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ JSONObject call$default(AuthorizationTransport authorizationTransport, String str, JSONObject jSONObject, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: call");
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return authorizationTransport.call(str, jSONObject, str2);
    }
}
