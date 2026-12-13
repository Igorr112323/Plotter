package com.example.xie.workbench.auth;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import org.opencv.videoio.Videoio;

/* compiled from: AndroidBrowserIdentityHost.kt */
@Metadata(m443d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 #2\u00020\u0001:\u0001#B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0013H\u0002J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J0\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00072\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0002J\b\u0010\"\u001a\u00020\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, m444d2 = {"Lcom/example/xie/workbench/auth/AndroidBrowserIdentityHost;", "Ljava/io/Closeable;", "bindingCode", "", "identity", "Lcom/example/xie/workbench/auth/DeviceProof;", "port", "", "clock", "Lkotlin/Function0;", "Ljava/time/Instant;", "<init>", "(Ljava/lang/String;Lcom/example/xie/workbench/auth/DeviceProof;ILkotlin/jvm/functions/Function0;)V", "server", "Ljava/net/ServerSocket;", "localPort", "getLocalPort$app", "()I", "handling", "Ljava/net/Socket;", "serve", "", "handle", "client", "readHeader", "input", "Ljava/io/InputStream;", "deadline", "", "reply", NotificationCompat.CATEGORY_STATUS, "origin", "value", "Lorg/json/JSONObject;", "close", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class AndroidBrowserIdentityHost implements Closeable {
    private static final String REVISION = "BtWriter.ComputerProof.v1";
    private final String bindingCode;
    private final Function0<Instant> clock;
    private volatile Socket handling;
    private final DeviceProof identity;
    private final int localPort;
    private final ServerSocket server;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex bindingCodePattern = new Regex("[0-9a-f]{32}");
    private static final Regex deviceKeyPattern = new Regex("[0-9A-F]{64}");

    public AndroidBrowserIdentityHost(String bindingCode, DeviceProof identity, int i, Function0<Instant> clock) {
        Intrinsics.checkNotNullParameter(bindingCode, "bindingCode");
        Intrinsics.checkNotNullParameter(identity, "identity");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.bindingCode = bindingCode;
        this.identity = identity;
        this.clock = clock;
        ServerSocket serverSocket = new ServerSocket();
        try {
            serverSocket.setReuseAddress(true);
            serverSocket.bind(new InetSocketAddress(InetAddress.getByName("127.0.0.1"), i), 4);
            this.server = serverSocket;
            this.localPort = serverSocket.getLocalPort();
        } catch (IOException e) {
            serverSocket.close();
            throw e;
        }
    }

    /* compiled from: AndroidBrowserIdentityHost.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    /* renamed from: com.example.xie.workbench.auth.AndroidBrowserIdentityHost$1 */
    static final /* synthetic */ class C12311 extends FunctionReferenceImpl implements Function0<Instant> {
        public static final C12311 INSTANCE = new C12311();

        C12311() {
            super(0, Instant.class, "now", "now()Ljava/time/Instant;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Instant invoke() {
            return Instant.now();
        }
    }

    public /* synthetic */ AndroidBrowserIdentityHost(String str, DeviceProof deviceProof, int i, C12311 c12311, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, deviceProof, (i2 & 4) != 0 ? 17843 : i, (i2 & 8) != 0 ? C12311.INSTANCE : c12311);
    }

    /* renamed from: getLocalPort$app, reason: from getter */
    public final int getLocalPort() {
        return this.localPort;
    }

    public final void serve() {
        while (!this.server.isClosed()) {
            try {
                Socket accept = this.server.accept();
                try {
                    Socket socket = accept;
                    this.handling = socket;
                    try {
                        if (!this.server.isClosed()) {
                            Intrinsics.checkNotNull(socket);
                            handle(socket);
                        }
                        this.handling = null;
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(accept, null);
                    } finally {
                    }
                } finally {
                }
            } catch (IOException unused) {
                close();
                return;
            }
        }
    }

    private final void handle(Socket client) {
        String str;
        Integer intOrNull;
        String str2;
        try {
            try {
                client.setSoTimeout(1000);
                long nanoTime = System.nanoTime() + 3000000000L;
                BufferedInputStream bufferedInputStream = new BufferedInputStream(client.getInputStream());
                int i = 0;
                List split$default = StringsKt.split$default((CharSequence) readHeader(bufferedInputStream, nanoTime), new String[]{"\r\n"}, false, 0, 6, (Object) null);
                List split$default2 = StringsKt.split$default((CharSequence) CollectionsKt.first(split$default), new char[]{' '}, false, 0, 6, (Object) null);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                List drop = CollectionsKt.drop(split$default, 1);
                ArrayList<String> arrayList = new ArrayList();
                for (Object obj : drop) {
                    if (((String) obj).length() <= 0) {
                        break;
                    } else {
                        arrayList.add(obj);
                    }
                }
                for (String str3 : arrayList) {
                    int indexOf$default = StringsKt.indexOf$default((CharSequence) str3, ':', 0, false, 6, (Object) null);
                    if (indexOf$default <= 0) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    String substring = str3.substring(i, indexOf$default);
                    Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = substring.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String substring2 = str3.substring(indexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                    if (linkedHashMap.put(lowerCase, StringsKt.trim((CharSequence) substring2).toString()) != null) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    i = 0;
                }
                str = (String) linkedHashMap.get("origin");
                if (str == null || !INSTANCE.allowedOrigin(str)) {
                    str = null;
                }
                if (str != null) {
                    try {
                        if (split$default2.size() == 3 && Intrinsics.areEqual(split$default2.get(2), "HTTP/1.1") && Intrinsics.areEqual(linkedHashMap.get("host"), "127.0.0.1:" + this.localPort) && !linkedHashMap.containsKey("transfer-encoding")) {
                            String str4 = (String) split$default2.get(1);
                            if (!Intrinsics.areEqual(str4, "/v1/identity")) {
                                try {
                                    if (!Intrinsics.areEqual(str4, "/v1/proof")) {
                                        reply$default(this, client, Videoio.CAP_PROP_XI_TRG_SOURCE, str, null, 8, null);
                                        return;
                                    }
                                } catch (Exception unused) {
                                    reply$default(this, client, 400, str, null, 8, null);
                                }
                            }
                            if (Intrinsics.areEqual(split$default2.get(0), "OPTIONS")) {
                                try {
                                    if (Intrinsics.areEqual(linkedHashMap.get("access-control-request-method"), "POST")) {
                                        try {
                                            reply$default(this, client, 204, str, null, 8, null);
                                            return;
                                        } catch (Exception unused2) {
                                            reply$default(this, client, 400, str, null, 8, null);
                                        }
                                    }
                                } catch (Exception unused3) {
                                }
                            }
                            int i2 = 0;
                            if (Intrinsics.areEqual(split$default2.get(0), "POST") && Intrinsics.areEqual(linkedHashMap.get("x-jgsx-local-identity"), this.bindingCode) && StringsKt.equals((String) linkedHashMap.get("content-type"), "application/json", true)) {
                                String str5 = (String) linkedHashMap.get("content-length");
                                int intValue = (str5 == null || (intOrNull = StringsKt.toIntOrNull(str5)) == null) ? 0 : intOrNull.intValue();
                                if (2 > intValue || intValue >= 4097) {
                                    throw new IllegalArgumentException("Failed requirement.".toString());
                                }
                                byte[] bArr = new byte[intValue];
                                while (i2 < intValue) {
                                    if (System.nanoTime() >= nanoTime) {
                                        throw new IllegalArgumentException("Failed requirement.".toString());
                                    }
                                    int read = bufferedInputStream.read(bArr, i2, intValue - i2);
                                    if (read <= 0) {
                                        throw new IllegalArgumentException("Failed requirement.".toString());
                                    }
                                    i2 += read;
                                }
                                JSONObject jSONObject = new JSONObject(StringsKt.decodeToString$default(bArr, 0, 0, true, 3, null));
                                String deviceId = this.identity.getDeviceId();
                                Locale ROOT2 = Locale.ROOT;
                                Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                                String upperCase = deviceId.toUpperCase(ROOT2);
                                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                JSONObject put = new JSONObject().put("deviceId", upperCase);
                                if (Intrinsics.areEqual(str4, "/v1/identity")) {
                                    put.put("protocol", REVISION).put("publicKey", this.identity.getPublicKeyBase64());
                                } else {
                                    put.put("signature", this.identity.signRequest(INSTANCE.canonical(jSONObject, upperCase, str, this.clock.invoke())));
                                }
                                reply(client, 200, str, put);
                                return;
                            }
                            reply$default(this, client, Videoio.CAP_PROP_XI_OFFSET_Y, str, null, 8, null);
                            return;
                        }
                    } catch (Exception unused4) {
                    }
                }
                str2 = str;
            } catch (Exception unused5) {
                str = null;
            }
            try {
                reply$default(this, client, Videoio.CAP_PROP_XI_OFFSET_Y, null, null, 12, null);
            } catch (Exception unused6) {
                str = str2;
                reply$default(this, client, 400, str, null, 8, null);
            }
        } catch (IOException unused7) {
        }
    }

    private final String readHeader(InputStream input, long deadline) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        while (byteArrayOutputStream.size() < 8192 && System.nanoTime() < deadline) {
            int read = input.read();
            if (1 > read || read >= 128) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            byteArrayOutputStream.write(read);
            i = (i << 8) | read;
            if (i == 218762506) {
                String byteArrayOutputStream2 = byteArrayOutputStream.toString(Charsets.US_ASCII.name());
                Intrinsics.checkNotNullExpressionValue(byteArrayOutputStream2, "toString(...)");
                return byteArrayOutputStream2;
            }
        }
        throw new IOException("Incomplete local HTTP headers");
    }

    static /* synthetic */ void reply$default(AndroidBrowserIdentityHost androidBrowserIdentityHost, Socket socket, int i, String str, JSONObject jSONObject, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        if ((i2 & 8) != 0) {
            jSONObject = null;
        }
        androidBrowserIdentityHost.reply(socket, i, str, jSONObject);
    }

    private final void reply(Socket client, int status, String origin, JSONObject value) {
        byte[] bArr;
        String str;
        String jSONObject;
        if (value == null || (jSONObject = value.toString()) == null || (bArr = StringsKt.encodeToByteArray(jSONObject)) == null) {
            bArr = new byte[0];
        }
        if (status == 200) {
            str = "OK";
        } else if (status == 204) {
            str = "No Content";
        } else {
            str = "Rejected";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("HTTP/1.1 " + status + " " + str + "\r\nConnection: close\r\nCache-Control: no-store\r\n");
        sb.append("Content-Type: application/json; charset=utf-8\r\nX-Content-Type-Options: nosniff\r\n");
        sb.append("Content-Length: " + bArr.length + "\r\n");
        if (origin != null) {
            sb.append("Access-Control-Allow-Origin: " + origin + "\r\nVary: Origin\r\n");
            sb.append("Access-Control-Allow-Methods: POST\r\nAccess-Control-Allow-Headers: Content-Type, X-JGSX-Local-Identity\r\nAccess-Control-Allow-Private-Network: true\r\n");
        }
        sb.append("\r\n");
        String sb2 = sb.toString();
        OutputStream outputStream = client.getOutputStream();
        byte[] bytes = sb2.getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        outputStream.write(bytes);
        outputStream.write(bArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.server.close();
        } finally {
            Socket socket = this.handling;
            if (socket != null) {
                socket.close();
            }
        }
    }

    /* compiled from: AndroidBrowserIdentityHost.kt */
    @Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0002J(\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m444d2 = {"Lcom/example/xie/workbench/auth/AndroidBrowserIdentityHost$Companion;", "", "<init>", "()V", "REVISION", "", "bindingCodePattern", "Lkotlin/text/Regex;", "getBindingCodePattern$app", "()Lkotlin/text/Regex;", "deviceKeyPattern", "allowedOrigin", "", "origin", "canonical", "body", "Lorg/json/JSONObject;", "deviceId", "now", "Ljava/time/Instant;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getBindingCodePattern$app() {
            return AndroidBrowserIdentityHost.bindingCodePattern;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean allowedOrigin(String origin) {
            return Intrinsics.areEqual(origin, "https://write.jgxzj.com") || Intrinsics.areEqual(origin, "https://test-api.jgxzj.com");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String canonical(JSONObject body, String deviceId, String origin, Instant now) {
            Instant parse = Instant.parse(body.getString("expiresAtUtc"));
            String string = body.getString(HintConstants.AUTOFILL_HINT_USERNAME);
            String string2 = body.getString("appVersion");
            String string3 = body.getString("deviceId");
            if (parse.compareTo(now) > 0 && parse.compareTo(now.plusSeconds(180L)) <= 0 && Intrinsics.areEqual(body.getString("computerDeviceId"), deviceId)) {
                Regex regex = AndroidBrowserIdentityHost.deviceKeyPattern;
                Intrinsics.checkNotNull(string3);
                if (regex.matches(string3)) {
                    Intrinsics.checkNotNull(string);
                    if (!StringsKt.isBlank(string) && string.length() <= 32) {
                        Intrinsics.checkNotNull(string2);
                        if (!StringsKt.isBlank(string2) && string2.length() <= 32) {
                            String str = string + string2;
                            for (int i = 0; i < str.length(); i++) {
                                if (!Character.isISOControl(str.charAt(i))) {
                                }
                            }
                            DeviceProofEncoding deviceProofEncoding = DeviceProofEncoding.INSTANCE;
                            String string4 = body.getString("challengeId");
                            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                            String string5 = body.getString("nonce");
                            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                            Intrinsics.checkNotNull(string);
                            Intrinsics.checkNotNull(string2);
                            return "BtWriter.ComputerProof.v1\n" + StringsKt.substringAfter$default(StringsKt.decodeToString(deviceProofEncoding.canonical(string4, string5, string, string3, string2)), '\n', (String) null, 2, (Object) null) + "\n" + deviceId + "\n" + origin;
                        }
                    }
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }
}
