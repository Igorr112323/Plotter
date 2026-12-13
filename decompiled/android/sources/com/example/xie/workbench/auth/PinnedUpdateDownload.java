package com.example.xie.workbench.auth;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyManagementException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AndroidUpdateInstaller.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ:\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m444d2 = {"Lcom/example/xie/workbench/auth/PinnedUpdateDownload;", "", Scopes.PROFILE, "Lcom/example/xie/workbench/auth/ServerProfile;", "check", "Lkotlin/Function0;", "", "<init>", "(Lcom/example/xie/workbench/auth/ServerProfile;Lkotlin/jvm/functions/Function0;)V", "download", ImagesContract.URL, "", "target", "Ljava/io/File;", "bytes", "", "hash", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function1;", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class PinnedUpdateDownload {
    public static final int $stable = 0;
    private final Function0<Unit> check;
    private final ServerProfile profile;

    public PinnedUpdateDownload(ServerProfile profile, Function0<Unit> check) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(check, "check");
        this.profile = profile;
        this.check = check;
    }

    public /* synthetic */ PinnedUpdateDownload(ServerProfile serverProfile, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(serverProfile, (i & 2) != 0 ? new Function0() { // from class: com.example.xie.workbench.auth.PinnedUpdateDownload$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0);
    }

    public final void download(String url, File target, long bytes, String hash, Function1<? super Integer, Unit> progress) throws NoSuchAlgorithmException, IOException, KeyManagementException {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(hash, "hash");
        Intrinsics.checkNotNullParameter(progress, "progress");
        if (1 > bytes || bytes >= 536870913) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        URI uri = new URI(url);
        URI uri2 = new URI(this.profile.validated().getUrl());
        if (!Intrinsics.areEqual(uri.getScheme(), "https") || !Intrinsics.areEqual(uri.getHost(), uri2.getHost()) || download$port(uri) != download$port(uri2) || uri.getRawUserInfo() != null || uri.getRawQuery() != null || uri.getRawFragment() != null) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        int i = 0;
        sSLContext.init(null, new PinnedServerTrust[]{new PinnedServerTrust(this.profile.getTlsCertificateSha256())}, new SecureRandom());
        httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
        httpsURLConnection.setInstanceFollowRedirects(false);
        httpsURLConnection.setConnectTimeout(8000);
        httpsURLConnection.setReadTimeout(8000);
        httpsURLConnection.setRequestProperty("Accept-Encoding", "identity");
        try {
            this.check.invoke();
            if (httpsURLConnection.getResponseCode() != 200) {
                throw new IOException("更新下载失败，请稍后重试");
            }
            long j = 0;
            if (httpsURLConnection.getContentLengthLong() >= 0 && httpsURLConnection.getContentLengthLong() != bytes) {
                throw new IllegalArgumentException("下载文件大小不匹配".toString());
            }
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bArr = new byte[131072];
            InputStream inputStream = httpsURLConnection.getInputStream();
            try {
                InputStream inputStream2 = inputStream;
                FileOutputStream fileOutputStream = new FileOutputStream(target);
                try {
                    FileOutputStream fileOutputStream2 = fileOutputStream;
                    while (true) {
                        this.check.invoke();
                        int i2 = inputStream2.read(bArr);
                        if (i2 < 0) {
                            long j2 = j;
                            fileOutputStream2.getFD().sync();
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(fileOutputStream, null);
                            Unit unit2 = Unit.INSTANCE;
                            CloseableKt.closeFinally(inputStream, null);
                            if (j2 == bytes) {
                                byte[] bArrDigest = messageDigest.digest();
                                Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                                if (StringsKt.equals(ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.xie.workbench.auth.PinnedUpdateDownload$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return PinnedUpdateDownload.download$lambda$5(((Byte) obj).byteValue());
                                    }
                                }, 30, (Object) null), hash, true)) {
                                    httpsURLConnection.disconnect();
                                    return;
                                }
                            }
                            throw new IllegalArgumentException("更新文件校验失败，请重试".toString());
                        }
                        j += (long) i2;
                        if (j > bytes) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        fileOutputStream2.write(bArr, i, i2);
                        messageDigest.update(bArr, i, i2);
                        progress.invoke(Integer.valueOf((int) ((100 * j) / bytes)));
                        i = 0;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(inputStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            httpsURLConnection.disconnect();
            throw th5;
        }
    }

    private static final int download$port(URI uri) {
        if (uri.getPort() == -1) {
            return 443;
        }
        return uri.getPort();
    }

    static final CharSequence download$lambda$5(byte b) {
        String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
