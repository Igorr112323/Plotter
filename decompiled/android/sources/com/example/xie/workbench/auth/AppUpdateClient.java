package com.example.xie.workbench.auth;

import androidx.core.app.NotificationCompat;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: AppUpdateClient.kt */
@Metadata(m443d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0002J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/auth/AppUpdateClient;", "", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/example/xie/workbench/auth/AuthorizationTransport;", "serverUrl", "", "<init>", "(Lcom/example/xie/workbench/auth/AuthorizationTransport;Ljava/lang/String;)V", "server", "Ljava/net/URI;", "check", "Lcom/example/xie/workbench/auth/AppUpdate;", "currentVersion", "validateUrl", "", "download", "file", "versionParts", "", "", "version", "port", "uri", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class AppUpdateClient {
    public static final String MANIFEST_PATH = "api/update/channels/android/manifest";
    private final URI server;
    private final AuthorizationTransport transport;
    public static final int $stable = 8;

    public AppUpdateClient(AuthorizationTransport transport, String serverUrl) {
        Intrinsics.checkNotNullParameter(transport, "transport");
        Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
        this.transport = transport;
        this.server = new URI(serverUrl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01ff  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.example.xie.workbench.auth.AppUpdate check(java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.AppUpdateClient.check(java.lang.String):com.example.xie.workbench.auth.AppUpdate");
    }

    private final void validateUrl(String download, String file) {
        URI uri = new URI(download);
        if (download.length() <= 2048 && Intrinsics.areEqual(uri.getScheme(), "https") && uri.getHost() != null && StringsKt.equals(uri.getHost(), this.server.getHost(), true) && port(uri) == port(this.server) && uri.getRawUserInfo() == null && uri.getRawQuery() == null && uri.getRawFragment() == null) {
            Regex regex = new Regex("/api/update/channels/android/packages/(?:[a-fA-F0-9]{32}|[a-fA-F0-9]{8}(?:-[a-fA-F0-9]{4}){3}-[a-fA-F0-9]{12})/" + file);
            String rawPath = uri.getRawPath();
            if (rawPath == null) {
                rawPath = "";
            }
            if (regex.matches(rawPath)) {
                return;
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private final List<Integer> versionParts(String version) {
        String str = version;
        if (!new Regex("[0-9]{1,5}(?:\\.[0-9]{1,5}){1,3}").matches(str)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        List split$default = StringsKt.split$default((CharSequence) str, new char[]{'.'}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(split$default, 10));
        Iterator it = split$default.iterator();
        while (it.hasNext()) {
            int parseInt = Integer.parseInt((String) it.next());
            if (parseInt > 65534) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            arrayList.add(Integer.valueOf(parseInt));
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        int size = 4 - arrayList2.size();
        ArrayList arrayList4 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList4.add(0);
        }
        return CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList4);
    }

    private final int port(URI uri) {
        if (uri.getPort() == -1) {
            return 443;
        }
        return uri.getPort();
    }
}
