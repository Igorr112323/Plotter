package com.example.xie.workbench.auth;

import androidx.autofill.HintConstants;
import java.io.File;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: FontCloudClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u0007H&J\u001c\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005H&J6\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007H&¨\u0006\u0013À\u0006\u0003"}, m444d2 = {"Lcom/example/xie/workbench/auth/FontCloudTransport;", "", "cancelPendingRequests", "", "json", "Lorg/json/JSONObject;", "path", "", "body", "method", "binary", "", "upload", "fontName", "author", "file", "Ljava/io/File;", HintConstants.AUTOFILL_HINT_PASSWORD, "captureSessionId", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public interface FontCloudTransport {
    byte[] binary(String path, JSONObject body);

    default void cancelPendingRequests() {
    }

    JSONObject json(String path, JSONObject body, String method);

    JSONObject upload(String fontName, String author, File file, String password, String captureSessionId);

    /* JADX INFO: compiled from: FontCloudClient.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void cancelPendingRequests(FontCloudTransport fontCloudTransport) {
            FontCloudTransport.super.cancelPendingRequests();
        }
    }

    static /* synthetic */ JSONObject json$default(FontCloudTransport fontCloudTransport, String str, JSONObject jSONObject, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: json");
        }
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        if ((i & 4) != 0) {
            str2 = jSONObject == null ? "GET" : "POST";
        }
        return fontCloudTransport.json(str, jSONObject, str2);
    }

    static /* synthetic */ byte[] binary$default(FontCloudTransport fontCloudTransport, String str, JSONObject jSONObject, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: binary");
        }
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        return fontCloudTransport.binary(str, jSONObject);
    }

    static /* synthetic */ JSONObject upload$default(FontCloudTransport fontCloudTransport, String str, String str2, File file, String str3, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: upload");
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        return fontCloudTransport.upload(str, str2, file, str3, str4);
    }
}
