package com.example.xie.workbench.auth;

import android.content.Context;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URI;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.p010io.TextStreamsKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ServerProfile.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\u0000J\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001b"}, m444d2 = {"Lcom/example/xie/workbench/auth/ServerProfile;", "", ImagesContract.URL, "", "tlsCertificateSha256", "permitPublicKeySha256", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getTlsCertificateSha256", "getPermitPublicKeySha256", "validated", "json", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class ServerProfile {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String permitPublicKeySha256;
    private final String tlsCertificateSha256;
    private final String url;

    public static /* synthetic */ ServerProfile copy$default(ServerProfile serverProfile, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = serverProfile.url;
        }
        if ((i & 2) != 0) {
            str2 = serverProfile.tlsCertificateSha256;
        }
        if ((i & 4) != 0) {
            str3 = serverProfile.permitPublicKeySha256;
        }
        return serverProfile.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTlsCertificateSha256() {
        return this.tlsCertificateSha256;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPermitPublicKeySha256() {
        return this.permitPublicKeySha256;
    }

    public final ServerProfile copy(String url, String tlsCertificateSha256, String permitPublicKeySha256) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(tlsCertificateSha256, "tlsCertificateSha256");
        Intrinsics.checkNotNullParameter(permitPublicKeySha256, "permitPublicKeySha256");
        return new ServerProfile(url, tlsCertificateSha256, permitPublicKeySha256);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServerProfile)) {
            return false;
        }
        ServerProfile serverProfile = (ServerProfile) other;
        return Intrinsics.areEqual(this.url, serverProfile.url) && Intrinsics.areEqual(this.tlsCertificateSha256, serverProfile.tlsCertificateSha256) && Intrinsics.areEqual(this.permitPublicKeySha256, serverProfile.permitPublicKeySha256);
    }

    public int hashCode() {
        return (((this.url.hashCode() * 31) + this.tlsCertificateSha256.hashCode()) * 31) + this.permitPublicKeySha256.hashCode();
    }

    public String toString() {
        return "ServerProfile(url=" + this.url + ", tlsCertificateSha256=" + this.tlsCertificateSha256 + ", permitPublicKeySha256=" + this.permitPublicKeySha256 + ")";
    }

    public ServerProfile(String url, String tlsCertificateSha256, String permitPublicKeySha256) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(tlsCertificateSha256, "tlsCertificateSha256");
        Intrinsics.checkNotNullParameter(permitPublicKeySha256, "permitPublicKeySha256");
        this.url = url;
        this.tlsCertificateSha256 = tlsCertificateSha256;
        this.permitPublicKeySha256 = permitPublicKeySha256;
    }

    public final String getPermitPublicKeySha256() {
        return this.permitPublicKeySha256;
    }

    public final String getTlsCertificateSha256() {
        return this.tlsCertificateSha256;
    }

    public final String getUrl() {
        return this.url;
    }

    public final ServerProfile validated() {
        String host;
        int port;
        URI uri = new URI(StringsKt.trim((CharSequence) this.url).toString());
        if (!Intrinsics.areEqual(uri.getScheme(), "https") || (host = uri.getHost()) == null || StringsKt.isBlank(host) || uri.getRawUserInfo() != null || uri.getRawQuery() != null || uri.getRawFragment() != null || !CollectionsKt.listOf((Object[]) new String[]{"", "/"}).contains(uri.getRawPath())) {
            throw new IllegalArgumentException("服务器地址必须是无账号、参数和路径的HTTPS地址".toString());
        }
        if (uri.getPort() == -1 || (1 <= (port = uri.getPort()) && port < 65536)) {
            return new ServerProfile(StringsKt.trimEnd(StringsKt.trim((CharSequence) this.url).toString(), '/'), validated$pin(this.tlsCertificateSha256), validated$pin(this.permitPublicKeySha256));
        }
        throw new IllegalArgumentException("服务器端口无效".toString());
    }

    private static final String validated$pin(String str) {
        String string = StringsKt.trim((CharSequence) str).toString();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String upperCase = string.toUpperCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (new Regex("[0-9A-F]{64}").matches(upperCase)) {
            return upperCase;
        }
        throw new IllegalArgumentException("请填写电脑提供的64位SHA-256可信指纹".toString());
    }

    /* JADX INFO: compiled from: ServerProfile.kt */
    @Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, m444d2 = {"Lcom/example/xie/workbench/auth/ServerProfile$Companion;", "", "<init>", "()V", "bundled", "Lcom/example/xie/workbench/auth/ServerProfile;", "context", "Landroid/content/Context;", "parse", TextBundle.TEXT_ENTRY, "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ServerProfile bundled(Context context) throws IOException {
            Intrinsics.checkNotNullParameter(context, "context");
            InputStream inputStreamOpen = context.getAssets().open("auth/default-server.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                ServerProfile serverProfile = ServerProfile.INSTANCE.parse(TextStreamsKt.readText(bufferedReader));
                CloseableKt.closeFinally(bufferedReader, null);
                return serverProfile;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        }

        public final ServerProfile parse(String text) throws JSONException {
            Intrinsics.checkNotNullParameter(text, "text");
            if (text.length() > 8192) {
                throw new IllegalArgumentException("连接配置过长".toString());
            }
            JSONObject jSONObject = new JSONObject(text);
            String string = jSONObject.getString(ImagesContract.URL);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = jSONObject.getString("tlsCertificateSha256");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = jSONObject.getString("permitPublicKeySha256");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return new ServerProfile(string, string2, string3).validated();
        }
    }

    public final JSONObject json() {
        return new JSONObject().put(ImagesContract.URL, this.url).put("tlsCertificateSha256", this.tlsCertificateSha256).put("permitPublicKeySha256", this.permitPublicKeySha256);
    }
}
