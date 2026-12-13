package com.example.xie.workbench.auth;

import androidx.core.app.NotificationCompat;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AppUpdateClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0002J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/auth/AppUpdateClient;", "", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/example/xie/workbench/auth/AuthorizationTransport;", "serverUrl", "", "<init>", "(Lcom/example/xie/workbench/auth/AuthorizationTransport;Ljava/lang/String;)V", "server", "Ljava/net/URI;", "check", "Lcom/example/xie/workbench/auth/AppUpdate;", "currentVersion", "validateUrl", "", "download", "file", "versionParts", "", "", "version", "port", "uri", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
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
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r26v3, types: [com.example.xie.workbench.auth.AppUpdate] */
    /* JADX WARN: Type inference failed for: r26v8 */
    /* JADX WARN: Type inference failed for: r26v9 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.String] */
    public final AppUpdate check(String currentVersion) throws JSONException {
        ?? r26;
        ?? r16;
        Object objM8696constructorimpl;
        String str;
        boolean z;
        DeltaUpdate deltaUpdate;
        Intrinsics.checkNotNullParameter(currentVersion, "currentVersion");
        List<Integer> listVersionParts = versionParts(currentVersion);
        JSONObject jSONObjectCall$default = AuthorizationTransport.call$default(this.transport, MANIFEST_PATH, null, null, 4, null);
        String string = jSONObjectCall$default.getString("version");
        Intrinsics.checkNotNull(string);
        List<Integer> listVersionParts2 = versionParts(string);
        String strOptString = jSONObjectCall$default.optString("releaseNotes");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String string2 = StringsKt.trim((CharSequence) strOptString).toString();
        String string3 = jSONObjectCall$default.getString("packageUrl");
        if (string2.length() > 4000 || string3.length() > 2048) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Intrinsics.checkNotNull(string3);
        validateUrl(string3, "package\\.apk");
        Regex regex = new Regex("[a-fA-F0-9]{64}");
        String string4 = jSONObjectCall$default.getString("sha256");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        if (regex.matches(string4)) {
            long j = jSONObjectCall$default.getLong("bytes");
            ?? r17 = 1;
            if (1 <= j && j < 536870913) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    AppUpdateClient appUpdateClient = this;
                    JSONObject jSONObjectOptJSONObject = jSONObjectCall$default.optJSONObject("delta");
                    try {
                        if (jSONObjectOptJSONObject != null) {
                            currentVersion = null;
                            z = false;
                            try {
                                if (!Intrinsics.areEqual(jSONObjectOptJSONObject.getString("format"), AndroidDelta.FORMAT)) {
                                    throw new IllegalArgumentException("Failed requirement.".toString());
                                }
                                String string5 = jSONObjectOptJSONObject.getString("packageUrl");
                                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                                validateUrl(string5, "update\\.jgpatch");
                                Regex regex2 = new Regex("[a-fA-F0-9]{64}");
                                String string6 = jSONObjectOptJSONObject.getString("sha256");
                                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                                if (regex2.matches(string6)) {
                                    long j2 = jSONObjectCall$default.getLong("bytes");
                                    long j3 = jSONObjectOptJSONObject.getLong("bytes");
                                    if (1 <= j3 && j3 < j2) {
                                        JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray("baselines");
                                        int length = jSONArray.length();
                                        if (1 > length || length >= 17) {
                                            throw new IllegalArgumentException("Failed requirement.".toString());
                                        }
                                        IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
                                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                                        Iterator<Integer> it = intRangeUntil.iterator();
                                        while (it.hasNext()) {
                                            String string7 = jSONArray.getString(((IntIterator) it).nextInt());
                                            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                                            JSONArray jSONArray2 = jSONArray;
                                            Locale ROOT = Locale.ROOT;
                                            String str2 = string;
                                            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                                            String upperCase = string7.toUpperCase(ROOT);
                                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                            arrayList.add(upperCase);
                                            jSONArray = jSONArray2;
                                            string = str2;
                                        }
                                        str = string;
                                        ArrayList arrayList2 = arrayList;
                                        if (CollectionsKt.distinct(arrayList2).size() == arrayList2.size()) {
                                            ArrayList arrayList3 = arrayList2;
                                            if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                                                Iterator it2 = arrayList3.iterator();
                                                while (it2.hasNext()) {
                                                    if (new Regex("[A-F0-9]{64}").matches((String) it2.next())) {
                                                    }
                                                }
                                            }
                                            String string8 = jSONObjectOptJSONObject.getString("packageUrl");
                                            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                                            String string9 = jSONObjectOptJSONObject.getString("sha256");
                                            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                                            deltaUpdate = new DeltaUpdate(string8, string9, jSONObjectOptJSONObject.getLong("bytes"), CollectionsKt.toSet(arrayList2));
                                        }
                                        throw new IllegalArgumentException("Failed requirement.".toString());
                                    }
                                }
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            } catch (Throwable th) {
                                th = th;
                                r17 = string;
                                Result.Companion companion2 = Result.INSTANCE;
                                objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                                r16 = r17;
                                r26 = currentVersion;
                            }
                        } else {
                            str = string;
                            z = false;
                            deltaUpdate = null;
                        }
                        objM8696constructorimpl = Result.m8696constructorimpl(deltaUpdate);
                        r16 = str;
                        r26 = z;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r17 = string;
                    currentVersion = null;
                }
                boolean zM8702isFailureimpl = Result.m8702isFailureimpl(objM8696constructorimpl);
                ?? r0 = objM8696constructorimpl;
                if (zM8702isFailureimpl) {
                    r0 = r26;
                }
                DeltaUpdate deltaUpdate2 = (DeltaUpdate) r0;
                int size = listVersionParts.size();
                for (int i = 0; i < size; i++) {
                    if (listVersionParts2.get(i).intValue() > listVersionParts.get(i).intValue()) {
                        String string10 = jSONObjectCall$default.getString("sha256");
                        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                        return new AppUpdate(r16, string2, string3, string10, jSONObjectCall$default.getLong("bytes"), deltaUpdate2);
                    }
                    if (listVersionParts2.get(i).intValue() < listVersionParts.get(i).intValue()) {
                        return r26;
                    }
                }
                return r26;
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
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
        List listSplit$default = StringsKt.split$default((CharSequence) str, new char[]{'.'}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            int i = Integer.parseInt((String) it.next());
            if (i > 65534) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            arrayList.add(Integer.valueOf(i));
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        int size = 4 - arrayList2.size();
        ArrayList arrayList4 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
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
