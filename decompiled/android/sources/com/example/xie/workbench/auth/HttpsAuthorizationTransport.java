package com.example.xie.workbench.auth;

import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.CustomerSupportSync;
import com.google.android.gms.common.Scopes;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bouncycastle.cms.CMSAttributeTableGenerator;
import org.json.JSONObject;

/* JADX INFO: compiled from: AuthorizationClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010\u0011\u001a\u00020\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0013J,\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/auth/HttpsAuthorizationTransport;", "Lcom/example/xie/workbench/auth/AuthorizationTransport;", Scopes.PROFILE, "Lcom/example/xie/workbench/auth/ServerProfile;", "identity", "Lcom/example/xie/workbench/auth/DeviceProof;", "<init>", "(Lcom/example/xie/workbench/auth/ServerProfile;Lcom/example/xie/workbench/auth/DeviceProof;)V", "socketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "kotlin.jvm.PlatformType", NotificationCompat.CATEGORY_CALL, "Lorg/json/JSONObject;", "path", "", "body", "token", "submitFeedback", "fields", "", "request", "bodyBytes", "", CMSAttributeTableGenerator.CONTENT_TYPE, "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class HttpsAuthorizationTransport implements AuthorizationTransport {
    public static final int $stable = 8;
    private final DeviceProof identity;
    private final ServerProfile profile;
    private final SSLSocketFactory socketFactory;

    public HttpsAuthorizationTransport(ServerProfile profile, DeviceProof deviceProof) throws NoSuchAlgorithmException, KeyManagementException {
        Intrinsics.checkNotNullParameter(profile, "profile");
        this.profile = profile;
        this.identity = deviceProof;
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, new PinnedServerTrust[]{new PinnedServerTrust(profile.validated().getTlsCertificateSha256())}, new SecureRandom());
        this.socketFactory = sSLContext.getSocketFactory();
    }

    public /* synthetic */ HttpsAuthorizationTransport(ServerProfile serverProfile, DeviceProof deviceProof, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(serverProfile, (i & 2) != 0 ? null : deviceProof);
    }

    @Override // com.example.xie.workbench.auth.AuthorizationTransport
    public JSONObject call(String path, JSONObject body, String token) {
        byte[] bytes;
        String string;
        Intrinsics.checkNotNullParameter(path, "path");
        if (!Intrinsics.areEqual(path, AppUpdateClient.MANIFEST_PATH) && !Intrinsics.areEqual(path, CustomerSupportSync.PATH) && !SetsKt.setOf((Object[]) new String[]{"api/auth/device-challenge", "api/auth/login", "api/auth/login-replacing-session", "api/auth/logout", "api/license/status", "api/license/heartbeat", "api/license/write-permit", "api/license/write-start", "api/license/write-completion", "api/license/write-task-report", "api/license/active-page", "api/web-account/options", "api/membership/offers", "api/membership/offers?svip=true", "api/membership/orders", "api/vip-purchases/offers", "api/vip-purchases/orders"}).contains(path)) {
            String str = path;
            if (!new Regex("api/membership/orders/[A-Za-z0-9]{1,32}").matches(str) && !new Regex("api/vip-purchases/orders/[A-Za-z0-9]{1,32}/status").matches(str)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        }
        if (body == null || (string = body.toString()) == null) {
            bytes = null;
        } else {
            bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        }
        return request(path, bytes, "application/json; charset=utf-8", token);
    }

    public final JSONObject submitFeedback(Map<String, String> fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        FeedbackMultipart feedbackMultipart = FeedbackClientKt.feedbackMultipart(fields);
        return request("api/feedback", feedbackMultipart.getBytes(), feedbackMultipart.getContentType(), null);
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01ec A[Catch: all -> 0x0044, SSLException -> 0x022b, EDGE_INSN: B:116:0x01ec->B:117:0x01ee BREAK  A[LOOP:1: B:98:0x01bf->B:102:0x01cc], TryCatch #0 {SSLException -> 0x022b, blocks: (B:4:0x0034, B:7:0x003a, B:8:0x0043, B:11:0x0048, B:14:0x0060, B:18:0x006a, B:20:0x0081, B:22:0x008d, B:24:0x0095, B:25:0x0099, B:27:0x009f, B:31:0x00ab, B:32:0x00ae, B:33:0x00c7, B:34:0x00d0, B:37:0x00d5, B:39:0x00de, B:41:0x00f7, B:43:0x00fd, B:48:0x0114, B:50:0x012e, B:57:0x0137, B:58:0x013a, B:59:0x013b, B:61:0x0143, B:64:0x014a, B:65:0x0154, B:68:0x0159, B:71:0x0162, B:72:0x016a, B:74:0x016d, B:77:0x0176, B:78:0x017e, B:84:0x0188, B:85:0x0192, B:89:0x0199, B:91:0x01a2, B:96:0x01b1, B:106:0x01dd, B:117:0x01ee, B:119:0x01f1, B:125:0x020b, B:126:0x022a, B:120:0x01f7, B:114:0x01e8, B:115:0x01eb, B:116:0x01ec, B:90:0x019e, B:44:0x0104, B:45:0x010f), top: B:131:0x0034, outer: #3 }] */
    private final JSONObject request(String path, byte[] bodyBytes, String contentType, String token) throws IOException {
        String str;
        byte[] bArr;
        byte[] byteArray;
        URLConnection uRLConnectionOpenConnection = new URL(this.profile.getUrl() + "/" + path).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
        try {
            if (bodyBytes != null) {
                try {
                    if (bodyBytes.length > 65536) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                } catch (SSLException unused) {
                    throw new AuthorizationFailure("TLS_UNTRUSTED", "服务器证书无法验证，请检查手机时间或更新应用");
                }
            }
            httpsURLConnection.setSSLSocketFactory(this.socketFactory);
            httpsURLConnection.setInstanceFollowRedirects(false);
            httpsURLConnection.setConnectTimeout(8000);
            httpsURLConnection.setReadTimeout(Intrinsics.areEqual(path, "api/feedback") ? 30000 : 8000);
            httpsURLConnection.setRequestMethod(bodyBytes == null ? "GET" : "POST");
            httpsURLConnection.setRequestProperty("Accept", "application/json");
            httpsURLConnection.setRequestProperty("User-Agent", "BtWriter-Android/1.0.34");
            if (Intrinsics.areEqual(path, AppUpdateClient.MANIFEST_PATH)) {
                httpsURLConnection.setUseCaches(false);
                httpsURLConnection.setRequestProperty("Cache-Control", "no-cache");
            }
            if (token != null) {
                if (token.length() <= 16384) {
                    String str2 = token;
                    for (int i = 0; i < str2.length(); i++) {
                        char cCharAt = str2.charAt(i);
                        if (cCharAt != '\n' && cCharAt != '\r') {
                        }
                    }
                    httpsURLConnection.setRequestProperty("Authorization", "Bearer " + token);
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (token == null || !(StringsKt.startsWith$default(path, "api/membership/", false, 2, (Object) null) || SetsKt.setOf((Object[]) new String[]{"api/license/write-permit", "api/license/write-start", "api/license/write-completion"}).contains(path))) {
                str = path;
                bArr = bodyBytes;
            } else {
                DeviceRequestProof deviceRequestProof = DeviceRequestProof.INSTANCE;
                DeviceProof deviceProof = this.identity;
                if (deviceProof == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                str = path;
                bArr = bodyBytes;
                deviceRequestProof.attach(httpsURLConnection, str, token, bArr, deviceProof);
            }
            if (bArr != null) {
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setFixedLengthStreamingMode(bArr.length);
                httpsURLConnection.setRequestProperty("Content-Type", contentType);
                OutputStream outputStream = httpsURLConnection.getOutputStream();
                try {
                    outputStream.write(bArr);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(outputStream, th);
                        throw th2;
                    }
                }
            }
            int responseCode = httpsURLConnection.getResponseCode();
            if (responseCode == 404 && Intrinsics.areEqual(str, AppUpdateClient.MANIFEST_PATH)) {
                throw new AuthorizationFailure("UPDATE_UNAVAILABLE", "暂未发布安卓版本，请稍后再试");
            }
            if (responseCode == 404 && Intrinsics.areEqual(str, "api/auth/login-replacing-session")) {
                throw new AuthorizationFailure("UPDATE_REQUIRED", "服务器暂不支持退出其他设备，请联系管理员更新服务端");
            }
            if (responseCode == 404 && Intrinsics.areEqual(str, "api/license/active-page")) {
                throw new AuthorizationFailure("UPDATE_REQUIRED", "电脑后台尚不支持异常任务恢复，请更新并重启后台");
            }
            if (300 <= responseCode && responseCode < 400) {
                throw new AuthorizationFailure("REDIRECT_BLOCKED", "授权地址发生跳转，已停止发送登录信息");
            }
            InputStream errorStream = (200 > responseCode || responseCode >= 300) ? httpsURLConnection.getErrorStream() : httpsURLConnection.getInputStream();
            int i2 = Intrinsics.areEqual(str, CustomerSupportSync.PATH) ? 8388608 : 1048576;
            if (errorStream == null) {
                byteArray = new byte[0];
                break;
            }
            InputStream inputStream = errorStream;
            try {
                InputStream inputStream2 = inputStream;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr2 = new byte[4096];
                while (true) {
                    int i3 = inputStream2.read(bArr2);
                    if (i3 < 0) {
                        byteArray = byteArrayOutputStream.toByteArray();
                        CloseableKt.closeFinally(inputStream, null);
                        if (byteArray != null) {
                            break;
                        }
                        byteArray = new byte[0];
                        break;
                    }
                    if (byteArrayOutputStream.size() + i3 > i2) {
                        throw new IOException("服务器回复过长");
                    }
                    byteArrayOutputStream.write(bArr2, 0, i3);
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(inputStream, th3);
                    throw th4;
                }
            }
            JSONObject jSONObject = byteArray.length == 0 ? new JSONObject() : new JSONObject(new String(byteArray, Charsets.UTF_8));
            if (200 > responseCode || responseCode >= 300) {
                throw AuthorizationClientKt.serverAuthorizationFailure(jSONObject, responseCode, "授权请求失败（" + responseCode + "）");
            }
            httpsURLConnection.disconnect();
            return jSONObject;
        } catch (Throwable th5) {
            httpsURLConnection.disconnect();
            throw th5;
        }
    }
}
