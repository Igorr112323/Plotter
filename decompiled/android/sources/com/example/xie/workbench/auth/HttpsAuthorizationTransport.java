package com.example.xie.workbench.auth;

import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.CustomerSupportSync;
import com.google.android.gms.common.Scopes;
import java.security.SecureRandom;
import java.util.Map;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.bouncycastle.cms.CMSAttributeTableGenerator;
import org.json.JSONObject;

/* compiled from: AuthorizationClient.kt */
@Metadata(m443d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010\u0011\u001a\u00020\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0013J,\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/auth/HttpsAuthorizationTransport;", "Lcom/example/xie/workbench/auth/AuthorizationTransport;", Scopes.PROFILE, "Lcom/example/xie/workbench/auth/ServerProfile;", "identity", "Lcom/example/xie/workbench/auth/DeviceProof;", "<init>", "(Lcom/example/xie/workbench/auth/ServerProfile;Lcom/example/xie/workbench/auth/DeviceProof;)V", "socketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "kotlin.jvm.PlatformType", NotificationCompat.CATEGORY_CALL, "Lorg/json/JSONObject;", "path", "", "body", "token", "submitFeedback", "fields", "", "request", "bodyBytes", "", CMSAttributeTableGenerator.CONTENT_TYPE, "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class HttpsAuthorizationTransport implements AuthorizationTransport {
    public static final int $stable = 8;
    private final DeviceProof identity;
    private final ServerProfile profile;
    private final SSLSocketFactory socketFactory;

    public HttpsAuthorizationTransport(ServerProfile profile, DeviceProof deviceProof) {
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
        byte[] bArr;
        String jSONObject;
        Intrinsics.checkNotNullParameter(path, "path");
        if (!Intrinsics.areEqual(path, AppUpdateClient.MANIFEST_PATH) && !Intrinsics.areEqual(path, CustomerSupportSync.PATH) && !SetsKt.setOf((Object[]) new String[]{"api/auth/device-challenge", "api/auth/login", "api/auth/login-replacing-session", "api/auth/logout", "api/license/status", "api/license/heartbeat", "api/license/write-permit", "api/license/write-start", "api/license/write-completion", "api/license/write-task-report", "api/license/active-page", "api/web-account/options", "api/membership/offers", "api/membership/offers?svip=true", "api/membership/orders", "api/vip-purchases/offers", "api/vip-purchases/orders"}).contains(path)) {
            String str = path;
            if (!new Regex("api/membership/orders/[A-Za-z0-9]{1,32}").matches(str) && !new Regex("api/vip-purchases/orders/[A-Za-z0-9]{1,32}/status").matches(str)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        }
        if (body == null || (jSONObject = body.toString()) == null) {
            bArr = null;
        } else {
            bArr = jSONObject.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bArr, "getBytes(...)");
        }
        return request(path, bArr, "application/json; charset=utf-8", token);
    }

    public final JSONObject submitFeedback(Map<String, String> fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        FeedbackMultipart feedbackMultipart = FeedbackClientKt.feedbackMultipart(fields);
        return request("api/feedback", feedbackMultipart.getBytes(), feedbackMultipart.getContentType(), null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x01e0, code lost:
    
        if (r14 == null) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0173, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5, "api/license/active-page") != false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x017e, code lost:
    
        throw new com.example.xie.workbench.auth.AuthorizationFailure("UPDATE_REQUIRED", "电脑后台尚不支持异常任务恢复，请更新并重启后台");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final org.json.JSONObject request(java.lang.String r11, byte[] r12, java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.HttpsAuthorizationTransport.request(java.lang.String, byte[], java.lang.String, java.lang.String):org.json.JSONObject");
    }
}
