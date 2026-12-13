package com.example.xie.workbench.auth;

import androidx.autofill.HintConstants;
import com.example.xie.workbench.storage.FileWorkbenchStore;
import com.google.android.gms.common.Scopes;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.ByteStreamsKt;
import kotlin.p010io.CloseableKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.bouncycastle.cms.CMSAttributeTableGenerator;
import org.json.JSONObject;

/* JADX INFO: compiled from: FontCloudClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0014\u001a\u00020\u0015H\u0016J0\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u0018\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020!H\u0002J\"\u0010\"\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010#2\u0006\u0010\u001a\u001a\u00020\u0005H\u0016J\u001a\u0010$\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010#H\u0016J4\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RN\u0010\u0011\u001aB\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u000e0\u000e\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\b0\b \u0013* \u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u000e0\u000e\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\b0\b\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u0013*\u0004\u0018\u00010\u00170\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, m444d2 = {"Lcom/example/xie/workbench/auth/HttpsFontCloudTransport;", "Lcom/example/xie/workbench/auth/FontCloudTransport;", Scopes.PROFILE, "Lcom/example/xie/workbench/auth/ServerProfile;", "token", "", "validSession", "Lkotlin/Function0;", "", "identity", "Lcom/example/xie/workbench/auth/DeviceProof;", "openConnection", "Lkotlin/Function1;", "Ljava/net/URL;", "Ljavax/net/ssl/HttpsURLConnection;", "<init>", "(Lcom/example/xie/workbench/auth/ServerProfile;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lcom/example/xie/workbench/auth/DeviceProof;Lkotlin/jvm/functions/Function1;)V", "active", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "kotlin.jvm.PlatformType", "cancelPendingRequests", "", "tls", "Ljavax/net/ssl/SSLContext;", "connection", "path", "method", CMSAttributeTableGenerator.CONTENT_TYPE, "body", "", "response", OperatorName.CURVE_TO, "limit", "", "json", "Lorg/json/JSONObject;", "binary", "upload", "fontName", "author", "file", "Ljava/io/File;", HintConstants.AUTOFILL_HINT_PASSWORD, "captureSessionId", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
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
    public HttpsFontCloudTransport(ServerProfile profile, String token, Function0<Boolean> validSession, DeviceProof deviceProof, Function1<? super URL, ? extends HttpsURLConnection> openConnection) throws NoSuchAlgorithmException, KeyManagementException {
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

    static final HttpsURLConnection _init_$lambda$0(URL it) throws IOException {
        Intrinsics.checkNotNullParameter(it, "it");
        URLConnection uRLConnectionOpenConnection = it.openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
        return (HttpsURLConnection) uRLConnectionOpenConnection;
    }

    @Override // com.example.xie.workbench.auth.FontCloudTransport
    public void cancelPendingRequests() {
        ConcurrentHashMap.KeySetView<HttpsURLConnection, Boolean> active = this.active;
        Intrinsics.checkNotNullExpressionValue(active, "active");
        List list = CollectionsKt.toList(active);
        this.active.removeAll(CollectionsKt.toSet(list));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C19451(list, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.auth.HttpsFontCloudTransport$cancelPendingRequests$1 */
    /* JADX INFO: compiled from: FontCloudClient.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.auth.HttpsFontCloudTransport$cancelPendingRequests$1", m455f = "FontCloudClient.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C19451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<HttpsURLConnection> $pending;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C19451(List<? extends HttpsURLConnection> list, Continuation<? super C19451> continuation) {
            super(2, continuation);
            this.$pending = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19451 c19451 = new C19451(this.$pending, continuation);
            c19451.L$0 = obj;
            return c19451;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19451) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            for (HttpsURLConnection httpsURLConnection : this.$pending) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    httpsURLConnection.disconnect();
                    Result.m8696constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m8696constructorimpl(ResultKt.createFailure(th));
                }
            }
            return Unit.INSTANCE;
        }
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

    private final HttpsURLConnection connection(String path, String method, String contentType, byte[] body) throws InterruptedException {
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
                HttpsURLConnection httpsURLConnectionInvoke = this.openConnection.invoke(new URL(this.profile.getUrl() + "/" + path));
                httpsURLConnectionInvoke.setSSLSocketFactory(this.tls.getSocketFactory());
                httpsURLConnectionInvoke.setInstanceFollowRedirects(false);
                httpsURLConnectionInvoke.setConnectTimeout(8000);
                httpsURLConnectionInvoke.setReadTimeout(120000);
                httpsURLConnectionInvoke.setRequestMethod(method);
                httpsURLConnectionInvoke.setRequestProperty("Authorization", "Bearer " + this.token);
                httpsURLConnectionInvoke.setRequestProperty("User-Agent", "BtWriter-Android/1.0");
                if (contentType != null) {
                    httpsURLConnectionInvoke.setDoOutput(true);
                    httpsURLConnectionInvoke.setRequestProperty("Content-Type", contentType);
                }
                if (deviceProof2 != null) {
                    DeviceRequestProof.INSTANCE.attach(httpsURLConnectionInvoke, path, this.token, body, deviceProof2);
                }
                this.active.add(httpsURLConnectionInvoke);
                if (!Thread.currentThread().isInterrupted()) {
                    return httpsURLConnectionInvoke;
                }
                this.active.remove(httpsURLConnectionInvoke);
                httpsURLConnectionInvoke.disconnect();
                throw new InterruptedException();
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0080 A[EDGE_INSN: B:38:0x0080->B:39:0x0082 BREAK  A[LOOP:0: B:18:0x0039->B:24:0x0055]] */
    private final byte[] response(HttpsURLConnection c, int limit) throws IOException {
        byte[] byteArray;
        Object objM8696constructorimpl;
        int responseCode = c.getResponseCode();
        if (300 <= responseCode && responseCode < 400) {
            throw new AuthorizationFailure("REDIRECT_BLOCKED", "字体服务地址发生跳转");
        }
        InputStream errorStream = (200 > responseCode || responseCode >= 300) ? c.getErrorStream() : c.getInputStream();
        if (errorStream == null) {
            byteArray = new byte[0];
            break;
        }
        InputStream inputStream = errorStream;
        try {
            InputStream inputStream2 = inputStream;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[65536];
            while (true) {
                if (!Thread.currentThread().isInterrupted()) {
                    int i = inputStream2.read(bArr);
                    if (i < 0) {
                        byteArray = byteArrayOutputStream.toByteArray();
                        CloseableKt.closeFinally(inputStream, null);
                        if (byteArray != null) {
                            break;
                        }
                        byteArray = new byte[0];
                        break;
                    }
                    if (((long) byteArrayOutputStream.size()) + ((long) i) > limit) {
                        throw new IllegalArgumentException("服务器回复超出大小限制".toString());
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    throw new IOException("操作已取消");
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStream, th);
                throw th2;
            }
        }
        if (!this.validSession.invoke().booleanValue()) {
            throw new IllegalStateException("登录状态已失效，请重新登录".toString());
        }
        if (200 <= responseCode && responseCode < 300) {
            return byteArray;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            HttpsFontCloudTransport httpsFontCloudTransport = this;
            objM8696constructorimpl = Result.m8696constructorimpl(new JSONObject(new String(byteArray, Charsets.UTF_8)));
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th3));
        }
        throw AuthorizationClientKt.serverAuthorizationFailure((JSONObject) (Result.m8702isFailureimpl(objM8696constructorimpl) ? null : objM8696constructorimpl), responseCode, "字体服务请求失败（" + responseCode + "）");
    }

    @Override // com.example.xie.workbench.auth.FontCloudTransport
    public JSONObject json(String path, JSONObject body, String method) throws InterruptedException {
        byte[] bytes;
        String string;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(method, "method");
        if (body == null || (string = body.toString()) == null) {
            bytes = null;
        } else {
            bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        }
        HttpsURLConnection httpsURLConnectionConnection = connection(path, method, bytes == null ? null : "application/json; charset=utf-8", bytes);
        if (bytes != null) {
            try {
                httpsURLConnectionConnection.setFixedLengthStreamingMode(bytes.length);
                OutputStream outputStream = httpsURLConnectionConnection.getOutputStream();
                try {
                    outputStream.write(bytes);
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
            } catch (Throwable th3) {
                this.active.remove(httpsURLConnectionConnection);
                httpsURLConnectionConnection.disconnect();
                throw th3;
            }
        }
        byte[] bArrResponse = response(httpsURLConnectionConnection, 4194304);
        JSONObject jSONObject = bArrResponse.length == 0 ? new JSONObject() : new JSONObject(new String(bArrResponse, Charsets.UTF_8));
        this.active.remove(httpsURLConnectionConnection);
        httpsURLConnectionConnection.disconnect();
        return jSONObject;
    }

    @Override // com.example.xie.workbench.auth.FontCloudTransport
    public byte[] binary(String path, JSONObject body) throws InterruptedException {
        byte[] bytes;
        String string;
        Intrinsics.checkNotNullParameter(path, "path");
        if (body == null || (string = body.toString()) == null) {
            bytes = null;
        } else {
            bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        }
        HttpsURLConnection httpsURLConnectionConnection = connection(path, bytes == null ? "GET" : "POST", bytes == null ? null : "application/json; charset=utf-8", bytes);
        if (bytes != null) {
            try {
                httpsURLConnectionConnection.setFixedLengthStreamingMode(bytes.length);
                OutputStream outputStream = httpsURLConnectionConnection.getOutputStream();
                try {
                    outputStream.write(bytes);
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
            } catch (Throwable th3) {
                this.active.remove(httpsURLConnectionConnection);
                httpsURLConnectionConnection.disconnect();
                throw th3;
            }
        }
        byte[] bArrResponse = response(httpsURLConnectionConnection, FileWorkbenchStore.MAX_BYTES);
        this.active.remove(httpsURLConnectionConnection);
        httpsURLConnectionConnection.disconnect();
        return bArrResponse;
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
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String str = "Jinggan" + StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
        HttpsURLConnection httpsURLConnectionConnection$default = connection$default(this, "api/fonts/upload", "POST", "multipart/form-data; boundary=" + str, null, 8, null);
        try {
            httpsURLConnectionConnection$default.setChunkedStreamingMode(65536);
            OutputStream outputStream = httpsURLConnectionConnection$default.getOutputStream();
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
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    Intrinsics.checkNotNull(outputStream2);
                    ByteStreamsKt.copyTo$default(fileInputStream, outputStream2, 0, 2, null);
                    CloseableKt.closeFinally(fileInputStream, null);
                    byte[] bytes2 = ("\r\n--" + str + "--\r\n").getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    outputStream2.write(bytes2);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, null);
                    JSONObject jSONObject = new JSONObject(new String(response(httpsURLConnectionConnection$default, 1048576), Charsets.UTF_8));
                    this.active.remove(httpsURLConnectionConnection$default);
                    httpsURLConnectionConnection$default.disconnect();
                    return jSONObject;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(fileInputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(outputStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            this.active.remove(httpsURLConnectionConnection$default);
            httpsURLConnectionConnection$default.disconnect();
            throw th5;
        }
    }

    private static final void upload$lambda$12$field(OutputStream outputStream, String str, String str2, String str3) throws IOException {
        byte[] bytes = ("--" + str + "\r\nContent-Disposition: form-data; name=\"" + str2 + "\"\r\nContent-Type: text/plain; charset=utf-8\r\n\r\n" + str3 + "\r\n").getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        outputStream.write(bytes);
    }
}
