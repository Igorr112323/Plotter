package com.example.xie.workbench.auth;

import androidx.core.app.NotificationCompat;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.StandardStructureTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: AuthorizationClient.kt */
@Metadata(m443d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¨\u0006\b"}, m444d2 = {"serverAuthorizationFailure", "Lcom/example/xie/workbench/auth/AuthorizationFailure;", "json", "Lorg/json/JSONObject;", NotificationCompat.CATEGORY_STATUS, "", "fallback", "", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class AuthorizationClientKt {
    private static final String serverAuthorizationFailure$value(JSONObject jSONObject, String str, String str2) {
        String optString;
        String optString2;
        if (jSONObject != null && (optString2 = jSONObject.optString(str)) != null) {
            if (StringsKt.isBlank(optString2)) {
                optString2 = null;
            }
            if (optString2 != null) {
                return optString2;
            }
        }
        if (jSONObject == null || (optString = jSONObject.optString(str2)) == null || StringsKt.isBlank(optString)) {
            return null;
        }
        return optString;
    }

    public static final AuthorizationFailure serverAuthorizationFailure(JSONObject jSONObject, int i, String fallback) {
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        String serverAuthorizationFailure$value = serverAuthorizationFailure$value(jSONObject, "code", StandardStructureTypes.CODE);
        if (serverAuthorizationFailure$value == null) {
            serverAuthorizationFailure$value = "HTTP_" + i;
        }
        String serverAuthorizationFailure$value2 = serverAuthorizationFailure$value(jSONObject, "message", "Message");
        if (serverAuthorizationFailure$value2 != null) {
            fallback = serverAuthorizationFailure$value2;
        }
        return new AuthorizationFailure(serverAuthorizationFailure$value, StringsKt.take(fallback, 300));
    }
}
