package com.example.xie.workbench.auth;

import androidx.autofill.HintConstants;
import com.example.xie.workbench.storage.FileWorkbenchStore;
import com.google.android.gms.common.Scopes;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.security.SecureRandom;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.ByteStreamsKt;
import kotlin.p010io.CloseableKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.bouncycastle.cms.CMSAttributeTableGenerator;
import org.json.JSONObject;

/* compiled from: FontCloudClient.kt */
@Metadata(m443d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0014\u001a\u00020\u0015H\u0016J0\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u0018\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020!H\u0002J\"\u0010\"\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010#2\u0006\u0010\u001a\u001a\u00020\u0005H\u0016J\u001a\u0010$\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010#H\u0016J4\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RN\u0010\u0011\u001aB\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u000e0\u000e\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\b0\b \u0013* \u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u000e0\u000e\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\b0\b\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u0013*\u0004\u0018\u00010\u00170\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, m444d2 = {"Lcom/example/xie/workbench/auth/HttpsFontCloudTransport;", "Lcom/example/xie/workbench/auth/FontCloudTransport;", Scopes.PROFILE, "Lcom/example/xie/workbench/auth/ServerProfile;", "token", "", "validSession", "Lkotlin/Function0;", "", "identity", "Lcom/example/xie/workbench/auth/DeviceProof;", "openConnection", "Lkotlin/Function1;", "Ljava/net/URL;", "Ljavax/net/ssl/HttpsURLConnection;", "<init>", "(Lcom/example/xie/workbench/auth/ServerProfile;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lcom/example/xie/workbench/auth/DeviceProof;Lkotlin/jvm/functions/Function1;)V", "active", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "kotlin.jvm.PlatformType", "cancelPendingRequests", "", "tls", "Ljavax/net/ssl/SSLContext;", "connection", "path", "method", CMSAttributeTableGenerator.CONTENT_TYPE, "body", "", "response", OperatorName.CURVE_TO, "limit", "", "json", "Lorg/json/JSONObject;", "binary", "upload", "fontName", "author", "file", "Ljava/io/File;", HintConstants.AUTOFILL_HINT_PASSWORD, "captureSessionId", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class HttpsFontCloudTransport implements FontCloudTransport {
    public static final int $stable = 8;
    private final ConcurrentHashMap.KeySetView<HttpsURLConnection, Boolean> active;
    private final DeviceProof identity;
    private final Function1<URL, HttpsURLConnection> openConnection;
    private final ServerProfile profile;
    private final SSLContext tls;
    private final String token;
    private final Function0<Boolean> validSession;

    /* JADX WARN: Multi-variable type inference failed */
    public HttpsFontCloudTransport(ServerProfile profile, String token, Function0<Boolean> validSession, DeviceProof deviceProof, Function1<? super URL, ? extends HttpsURLConnection> openConnection) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(validSession, "validSession");
        Intrinsics.checkNotNullParameter(openConnection, "openConnection");
        this.token = token;
        this.validSession = validSession;
        this.identity = deviceProof;
        this.openConnection = openConnection;
        this.profile = profile.validated();
        this.active = ConcurrentHashMap.newKeySet();
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, new PinnedServerTrust[]{new PinnedServerTrust(profile.getTlsCertificateSha256())}, new SecureRandom());
        this.tls = sSLContext;
    }

    public /* synthetic */ HttpsFontCloudTransport(ServerProfile serverProfile, String str, Function0 function0, DeviceProof deviceProof, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(serverProfile, str, function0, (i & 8) != 0 ? null : deviceProof, (i & 16) != 0 ? new Function1() { // from class: com.example.xie.workbench.auth.HttpsFontCloudTransport$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HttpsFontCloudTransport._init_$lambda$0((URL) obj);
            }
        } : function1);
    }

    static final HttpsURLConnection _init_$lambda$0(URL it) {
        Intrinsics.checkNotNullParameter(it, "it");
        URLConnection openConnection = it.openConnection();
        Intrinsics.checkNotNull(openConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
        return (HttpsURLConnection) openConnection;
    }

    @Override // com.example.xie.workbench.auth.FontCloudTransport
    public void cancelPendingRequests() {
        ConcurrentHashMap.KeySetView<HttpsURLConnection, Boolean> active = this.active;
        Intrinsics.checkNotNullExpressionValue(active, "active");
        List list = CollectionsKt.toList(active);
        this.active.removeAll(CollectionsKt.toSet(list));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new HttpsFontCloudTransport$cancelPendingRequests$1(list, null), 3, null);
    }

    static /* synthetic */ HttpsURLConnection connection$default(HttpsFontCloudTransport httpsFontCloudTransport, String str, String str2, String str3, byte[] bArr, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            bArr = null;
        }
        return httpsFontCloudTransport.connection(str, str2, str3, bArr);
    }

    private final HttpsURLConnection connection(String path, String method, String contentType, byte[] body) {
        String str = path;
        if (new Regex("api/(fonts(?:[/?].*)?|(?:ai-fonts|handwriting-batch|glyph-capture|cursive-capture|component-capture)/[A-Za-z0-9%_/?=&.~-]+)").matches(str)) {
            DeviceProof deviceProof = null;
            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "..", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) str, '#', false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) str, '\\', false, 2, (Object) null)) {
                if (!this.validSession.invoke().booleanValue()) {
                    throw new IllegalStateException("登录状态已失效，请重新登录".toString());
                }
                if (Thread.currentThread().isInterrupted()) {
                    throw new InterruptedException();
                }
                if (StringsKt.startsWith$default(path, "api/ai-fonts/", false, 2, (Object) null) && (deviceProof = this.identity) == null) {
                    throw new IllegalArgumentException("设备密钥不可用，请重新登录".toString());
                }
                DeviceProof deviceProof2 = deviceProof;
                HttpsURLConnection invoke = this.openConnection.invoke(new URL(this.profile.getUrl() + "/" + path));
                invoke.setSSLSocketFactory(this.tls.getSocketFactory());
                invoke.setInstanceFollowRedirects(false);
                invoke.setConnectTimeout(8000);
                invoke.setReadTimeout(120000);
                invoke.setRequestMethod(method);
                invoke.setRequestProperty("Authorization", "Bearer " + this.token);
                invoke.setRequestProperty("User-Agent", "BtWriter-Android/1.0");
                if (contentType != null) {
                    invoke.setDoOutput(true);
                    invoke.setRequestProperty("Content-Type", contentType);
                }
                if (deviceProof2 != null) {
                    DeviceRequestProof.INSTANCE.attach(invoke, path, this.token, body, deviceProof2);
                }
                this.active.add(invoke);
                if (!Thread.currentThread().isInterrupted()) {
                    return invoke;
                }
                this.active.remove(invoke);
                invoke.disconnect();
                throw new InterruptedException();
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006d, code lost:
    
        if (r15 == null) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final byte[] response(javax.net.ssl.HttpsURLConnection r14, int r15) {
        /*
            r13 = this;
            int r0 = r14.getResponseCode()
            r1 = 300(0x12c, float:4.2E-43)
            if (r1 > r0) goto L18
            r2 = 400(0x190, float:5.6E-43)
            if (r0 < r2) goto Ld
            goto L18
        Ld:
            com.example.xie.workbench.auth.AuthorizationFailure r13 = new com.example.xie.workbench.auth.AuthorizationFailure
            java.lang.String r14 = "REDIRECT_BLOCKED"
            java.lang.String r15 = "字体服务地址发生跳转"
            r13.<init>(r14, r15)
            throw r13
        L18:
            r2 = 200(0xc8, float:2.8E-43)
            if (r2 > r0) goto L23
            if (r0 >= r1) goto L23
            java.io.InputStream r14 = r14.getInputStream()
            goto L27
        L23:
            java.io.InputStream r14 = r14.getErrorStream()
        L27:
            r3 = 0
            r4 = 0
            if (r14 == 0) goto L80
            java.io.Closeable r14 = (java.io.Closeable) r14
            r5 = r14
            java.io.InputStream r5 = (java.io.InputStream) r5     // Catch: java.lang.Throwable -> L79
            java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L79
            r6.<init>()     // Catch: java.lang.Throwable -> L79
            r7 = 65536(0x10000, float:9.1835E-41)
            byte[] r7 = new byte[r7]     // Catch: java.lang.Throwable -> L79
        L39:
            java.lang.Thread r8 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L79
            boolean r8 = r8.isInterrupted()     // Catch: java.lang.Throwable -> L79
            if (r8 != 0) goto L70
            int r8 = r5.read(r7)     // Catch: java.lang.Throwable -> L79
            if (r8 < 0) goto L66
            int r9 = r6.size()     // Catch: java.lang.Throwable -> L79
            long r9 = (long) r9     // Catch: java.lang.Throwable -> L79
            long r11 = (long) r8     // Catch: java.lang.Throwable -> L79
            long r9 = r9 + r11
            long r11 = (long) r15     // Catch: java.lang.Throwable -> L79
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 > 0) goto L59
            r6.write(r7, r4, r8)     // Catch: java.lang.Throwable -> L79
            goto L39
        L59:
            java.lang.String r13 = "服务器回复超出大小限制"
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L79
            java.lang.String r13 = r13.toString()     // Catch: java.lang.Throwable -> L79
            r15.<init>(r13)     // Catch: java.lang.Throwable -> L79
            throw r15     // Catch: java.lang.Throwable -> L79
        L66:
            byte[] r15 = r6.toByteArray()     // Catch: java.lang.Throwable -> L79
            kotlin.p010io.CloseableKt.closeFinally(r14, r3)
            if (r15 != 0) goto L82
            goto L80
        L70:
            java.io.IOException r13 = new java.io.IOException     // Catch: java.lang.Throwable -> L79
            java.lang.String r15 = "操作已取消"
            r13.<init>(r15)     // Catch: java.lang.Throwable -> L79
            throw r13     // Catch: java.lang.Throwable -> L79
        L79:
            r13 = move-exception
            throw r13     // Catch: java.lang.Throwable -> L7b
        L7b:
            r15 = move-exception
            kotlin.p010io.CloseableKt.closeFinally(r14, r13)
            throw r15
        L80:
            byte[] r15 = new byte[r4]
        L82:
            kotlin.jvm.functions.Function0<java.lang.Boolean> r14 = r13.validSession
            java.lang.Object r14 = r14.invoke()
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto Ldb
            if (r2 > r0) goto L95
            if (r0 >= r1) goto L95
            return r15
        L95:
            kotlin.Result$Companion r14 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> Laa
            com.example.xie.workbench.auth.HttpsFontCloudTransport r13 = (com.example.xie.workbench.auth.HttpsFontCloudTransport) r13     // Catch: java.lang.Throwable -> Laa
            org.json.JSONObject r13 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Laa
            java.lang.String r14 = new java.lang.String     // Catch: java.lang.Throwable -> Laa
            java.nio.charset.Charset r1 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Throwable -> Laa
            r14.<init>(r15, r1)     // Catch: java.lang.Throwable -> Laa
            r13.<init>(r14)     // Catch: java.lang.Throwable -> Laa
            java.lang.Object r13 = kotlin.Result.m8696constructorimpl(r13)     // Catch: java.lang.Throwable -> Laa
            goto Lb5
        Laa:
            r13 = move-exception
            kotlin.Result$Companion r14 = kotlin.Result.INSTANCE
            java.lang.Object r13 = kotlin.ResultKt.createFailure(r13)
            java.lang.Object r13 = kotlin.Result.m8696constructorimpl(r13)
        Lb5:
            boolean r14 = kotlin.Result.m8702isFailureimpl(r13)
            if (r14 == 0) goto Lbc
            goto Lbd
        Lbc:
            r3 = r13
        Lbd:
            org.json.JSONObject r3 = (org.json.JSONObject) r3
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "字体服务请求失败（"
            r13.<init>(r14)
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r14 = "）"
            java.lang.StringBuilder r13 = r13.append(r14)
            java.lang.String r13 = r13.toString()
            com.example.xie.workbench.auth.AuthorizationFailure r13 = com.example.xie.workbench.auth.AuthorizationClientKt.serverAuthorizationFailure(r3, r0, r13)
            throw r13
        Ldb:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "登录状态已失效，请重新登录"
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.HttpsFontCloudTransport.response(javax.net.ssl.HttpsURLConnection, int):byte[]");
    }

    @Override // com.example.xie.workbench.auth.FontCloudTransport
    public JSONObject json(String path, JSONObject body, String method) {
        byte[] bArr;
        String jSONObject;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(method, "method");
        if (body == null || (jSONObject = body.toString()) == null) {
            bArr = null;
        } else {
            bArr = jSONObject.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bArr, "getBytes(...)");
        }
        HttpsURLConnection connection = connection(path, method, bArr == null ? null : "application/json; charset=utf-8", bArr);
        if (bArr != null) {
            try {
                connection.setFixedLengthStreamingMode(bArr.length);
                OutputStream outputStream = connection.getOutputStream();
                try {
                    outputStream.write(bArr);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, null);
                } finally {
                }
            } finally {
                this.active.remove(connection);
                connection.disconnect();
            }
        }
        byte[] response = response(connection, 4194304);
        return response.length == 0 ? new JSONObject() : new JSONObject(new String(response, Charsets.UTF_8));
    }

    @Override // com.example.xie.workbench.auth.FontCloudTransport
    public byte[] binary(String path, JSONObject body) {
        byte[] bArr;
        String jSONObject;
        Intrinsics.checkNotNullParameter(path, "path");
        if (body == null || (jSONObject = body.toString()) == null) {
            bArr = null;
        } else {
            bArr = jSONObject.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bArr, "getBytes(...)");
        }
        HttpsURLConnection connection = connection(path, bArr == null ? "GET" : "POST", bArr == null ? null : "application/json; charset=utf-8", bArr);
        if (bArr != null) {
            try {
                connection.setFixedLengthStreamingMode(bArr.length);
                OutputStream outputStream = connection.getOutputStream();
                try {
                    outputStream.write(bArr);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, null);
                } finally {
                }
            } finally {
                this.active.remove(connection);
                connection.disconnect();
            }
        }
        return response(connection, FileWorkbenchStore.MAX_BYTES);
    }

    @Override // com.example.xie.workbench.auth.FontCloudTransport
    public JSONObject upload(String fontName, String author, File file, String password, String captureSessionId) {
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(file, "file");
        long length = file.length();
        if (1 > length || length >= 33554433) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        String str = "Jinggan" + StringsKt.replace$default(uuid, "-", "", false, 4, (Object) null);
        HttpsURLConnection connection$default = connection$default(this, "api/fonts/upload", "POST", "multipart/form-data; boundary=" + str, null, 8, null);
        try {
            connection$default.setChunkedStreamingMode(65536);
            FileInputStream outputStream = connection$default.getOutputStream();
            try {
                OutputStream outputStream2 = outputStream;
                upload$lambda$12$field(outputStream2, str, "fontName", fontName);
                upload$lambda$12$field(outputStream2, str, "author", author);
                if (password != null) {
                    upload$lambda$12$field(outputStream2, str, "downloadPassword", password);
                }
                if (captureSessionId != null) {
                    upload$lambda$12$field(outputStream2, str, "captureSessionId", captureSessionId);
                }
                byte[] bytes = ("--" + str + "\r\nContent-Disposition: form-data; name=\"file\"; filename=\"font.gfont\"\r\nContent-Type: application/octet-stream\r\n\r\n").getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                outputStream2.write(bytes);
                outputStream = new FileInputStream(file);
                try {
                    Intrinsics.checkNotNull(outputStream2);
                    ByteStreamsKt.copyTo$default(outputStream, outputStream2, 0, 2, null);
                    CloseableKt.closeFinally(outputStream, null);
                    byte[] bytes2 = ("\r\n--" + str + "--\r\n").getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    outputStream2.write(bytes2);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, null);
                    return new JSONObject(new String(response(connection$default, 1048576), Charsets.UTF_8));
                } finally {
                }
            } finally {
            }
        } finally {
            this.active.remove(connection$default);
            connection$default.disconnect();
        }
    }

    private static final void upload$lambda$12$field(OutputStream outputStream, String str, String str2, String str3) {
        byte[] bytes = ("--" + str + "\r\nContent-Disposition: form-data; name=\"" + str2 + "\"\r\nContent-Type: text/plain; charset=utf-8\r\n\r\n" + str3 + "\r\n").getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        outputStream.write(bytes);
    }
}
