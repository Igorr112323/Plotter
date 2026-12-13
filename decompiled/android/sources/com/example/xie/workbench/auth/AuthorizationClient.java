package com.example.xie.workbench.auth;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.example.xie.BuildConfig;
import com.example.xie.workbench.machine.PendingPage;
import com.example.xie.workbench.machine.WritePermitVerifier;
import com.example.xie.workbench.machine.WriteTaskProof;
import com.google.android.gms.common.Scopes;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: AuthorizationClient.kt */
@Metadata(m443d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u000bJ\u001c\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u000bJ \u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\t2\b\b\u0002\u0010 \u001a\u00020\u0019J\u000e\u0010!\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0017J\u0012\u0010\"\u001a\u0004\u0018\u00010\f2\u0006\u0010#\u001a\u00020$H\u0002J\u000e\u0010%\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010'\u001a\u00020(2\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010+\u001a\u00020&2\u0006\u0010,\u001a\u00020*2\u0006\u0010-\u001a\u00020.J\u000e\u0010/\u001a\b\u0012\u0004\u0012\u00020100H\u0002J\u0018\u00102\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u00103\u001a\u00020\u0019J:\u00104\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u00105\u001a\u00020\t2\u0006\u00106\u001a\u00020\t2\u0006\u00107\u001a\u00020\t2\u0006\u0010-\u001a\u00020.2\n\b\u0002\u00108\u001a\u0004\u0018\u000109J\u0016\u0010:\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010;\u001a\u00020<J%\u0010=\u001a\u00020&2\u0006\u0010;\u001a\u00020<2\u0006\u0010-\u001a\u00020.2\b\u0010>\u001a\u0004\u0018\u00010.¢\u0006\u0002\u0010?J;\u0010@\u001a\u00020&2\u0006\u00105\u001a\u00020\t2\u0006\u00108\u001a\u0002092\u0006\u0010-\u001a\u00020.2\b\u00107\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0002\u0010AJ\u0006\u0010B\u001a\u00020&Jl\u0010;\u001a\u00020<2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u00105\u001a\u00020\t2\u0006\u0010C\u001a\u00020\t2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\t002\b\b\u0002\u0010,\u001a\u00020\u00192\b\b\u0002\u0010E\u001a\u00020F2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010*2\b\b\u0002\u0010I\u001a\u00020\u00192\b\b\u0002\u0010J\u001a\u00020.R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006K"}, m444d2 = {"Lcom/example/xie/workbench/auth/AuthorizationClient;", "", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/example/xie/workbench/auth/AuthorizationTransport;", "identity", "Lcom/example/xie/workbench/auth/DeviceProof;", Scopes.PROFILE, "Lcom/example/xie/workbench/auth/ServerProfile;", "deviceName", "", "now", "Lkotlin/Function0;", "Ljava/time/Instant;", "completions", "Lcom/example/xie/workbench/auth/PageCompletionStore;", "<init>", "(Lcom/example/xie/workbench/auth/AuthorizationTransport;Lcom/example/xie/workbench/auth/DeviceProof;Lcom/example/xie/workbench/auth/ServerProfile;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lcom/example/xie/workbench/auth/PageCompletionStore;)V", "version", "reporting", "Ljava/util/concurrent/atomic/AtomicBoolean;", "membership", "Lcom/example/xie/workbench/auth/MembershipClient;", "session", "Lcom/example/xie/workbench/auth/AuthSession;", "svip", "", "valid", "fontClient", "Lcom/example/xie/workbench/auth/FontCloudClient;", "login", HintConstants.AUTOFILL_HINT_USERNAME, HintConstants.AUTOFILL_HINT_PASSWORD, "replaceOtherSessions", "heartbeat", "svipExpiry", "result", "Lorg/json/JSONObject;", "logout", "", "accountStatus", "Lcom/example/xie/workbench/auth/AccountStatus;", "pendingPage", "Lcom/example/xie/workbench/machine/PendingPage;", "deferStoppedPage", "page", "acknowledged", "", "localReceipts", "", "Lcom/example/xie/workbench/auth/PageCompletion;", "flushCompletions", "includeLocalRecovery", "recordCompletion", "jobId", "hash", "outcome", "proof", "Lcom/example/xie/workbench/machine/WriteTaskProof;", "startPage", "permit", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "reportProgress", "remainingSeconds", "(Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;ILjava/lang/Integer;)V", "report", "(Ljava/lang/String;Lcom/example/xie/workbench/machine/WriteTaskProof;ILjava/lang/String;Ljava/lang/Integer;)V", "flushTaskReports", "source", "program", "estimatedSeconds", "", "recoveryFor", "replacement", "confirmedIdle", "svipFeatures", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class AuthorizationClient {
    public static final int $stable = 8;
    private final PageCompletionStore completions;
    private final String deviceName;
    private final DeviceProof identity;
    private final Function0<Instant> now;
    private final ServerProfile profile;
    private final AtomicBoolean reporting;
    private final AuthorizationTransport transport;
    private final String version;

    public AuthorizationClient(AuthorizationTransport transport, DeviceProof identity, ServerProfile profile, String deviceName, Function0<Instant> now, PageCompletionStore completions) {
        Intrinsics.checkNotNullParameter(transport, "transport");
        Intrinsics.checkNotNullParameter(identity, "identity");
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(now, "now");
        Intrinsics.checkNotNullParameter(completions, "completions");
        this.transport = transport;
        this.identity = identity;
        this.profile = profile;
        this.deviceName = deviceName;
        this.now = now;
        this.completions = completions;
        this.version = BuildConfig.VERSION_NAME;
        this.reporting = new AtomicBoolean();
    }

    public /* synthetic */ AuthorizationClient(AuthorizationTransport authorizationTransport, DeviceProof deviceProof, ServerProfile serverProfile, String str, Function0 function0, MemoryPageCompletionStore memoryPageCompletionStore, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(authorizationTransport, deviceProof, serverProfile, str, (i & 16) != 0 ? new Function0() { // from class: com.example.xie.workbench.auth.AuthorizationClient$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Instant now;
                now = Instant.now();
                return now;
            }
        } : function0, (i & 32) != 0 ? new MemoryPageCompletionStore() : memoryPageCompletionStore);
    }

    public final MembershipClient membership(AuthSession session, boolean svip, Function0<Boolean> valid) {
        Intrinsics.checkNotNullParameter(valid, "valid");
        return new MembershipClient(this.transport, session != null ? session.getToken() : null, this.profile.getUrl(), svip, valid);
    }

    public final FontCloudClient fontClient(AuthSession session, Function0<Boolean> valid) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(valid, "valid");
        return new FontCloudClient(new HttpsFontCloudTransport(this.profile, session.getToken(), valid, this.identity, null, 16, null));
    }

    public static /* synthetic */ AuthSession login$default(AuthorizationClient authorizationClient, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return authorizationClient.login(str, str2, z);
    }

    public final AuthSession login(String username, String password, boolean replaceOtherSessions) {
        int length;
        int i;
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        String obj = StringsKt.trim((CharSequence) username).toString();
        int length2 = obj.length();
        if (4 > length2 || length2 >= 33 || 1 > (length = password.length()) || length >= 129) {
            throw new IllegalArgumentException("用户名需4–32字符，密码最多128字符".toString());
        }
        String deviceId = this.identity.getDeviceId();
        String publicKeyBase64 = this.identity.getPublicKeyBase64();
        JSONObject call$default = AuthorizationTransport.call$default(this.transport, "api/auth/device-challenge", new JSONObject().put(HintConstants.AUTOFILL_HINT_USERNAME, obj).put("deviceId", deviceId).put("devicePublicKey", publicKeyBase64).put("appVersion", this.version), null, 4, null);
        if (!Intrinsics.areEqual(call$default.getString("algorithm"), "ECDSA_P256_SHA256")) {
            throw new IllegalArgumentException("设备挑战算法不受支持".toString());
        }
        Instant parse = Instant.parse(call$default.getString("expiresAtUtc"));
        if (parse.compareTo(this.now.invoke()) <= 0 || parse.compareTo(this.now.invoke().plusSeconds(300L)) > 0) {
            throw new IllegalArgumentException("设备挑战已过期或时间异常".toString());
        }
        DeviceProof deviceProof = this.identity;
        String string = call$default.getString("challengeId");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = call$default.getString("nonce");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        JSONObject call$default2 = AuthorizationTransport.call$default(this.transport, replaceOtherSessions ? "api/auth/login-replacing-session" : "api/auth/login", new JSONObject().put(HintConstants.AUTOFILL_HINT_USERNAME, obj).put(HintConstants.AUTOFILL_HINT_PASSWORD, password).put("deviceId", deviceId).put("deviceName", StringsKt.take(this.deviceName, 80)).put("appVersion", this.version).put("devicePublicKey", publicKeyBase64).put("challengeId", call$default.getString("challengeId")).put("challengeSignature", deviceProof.sign(string, string2, obj, this.version)), null, 4, null);
        String string3 = call$default2.getString("accessToken");
        Intrinsics.checkNotNull(string3);
        String str = string3;
        if (!StringsKt.isBlank(str) && string3.length() <= 16384) {
            while (i < str.length()) {
                char charAt = str.charAt(i);
                i = (charAt == '\r' || charAt == '\n') ? 0 : i + 1;
            }
            if (!StringsKt.equals(call$default2.getString(HintConstants.AUTOFILL_HINT_USERNAME), obj, true)) {
                throw new IllegalArgumentException("服务器返回账号与登录请求不一致".toString());
            }
            Instant parse2 = Instant.parse(call$default2.getString("sessionExpiresAtUtc"));
            if (parse2.compareTo(this.now.invoke()) <= 0) {
                throw new IllegalArgumentException("登录会话已过期".toString());
            }
            String string4 = call$default2.getString(HintConstants.AUTOFILL_HINT_USERNAME);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            String optString = call$default2.optString("displayName", obj);
            Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
            Intrinsics.checkNotNull(parse2);
            boolean z = call$default2.getBoolean("canWrite");
            String optString2 = call$default2.optString("authorizationMessage");
            Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
            boolean optBoolean = call$default2.optBoolean("hasSvip", call$default2.getBoolean("canWrite"));
            Instant svipExpiry = svipExpiry(call$default2);
            String optString3 = call$default2.optString("authorizationCode");
            Intrinsics.checkNotNullExpressionValue(optString3, "optString(...)");
            return new AuthSession(string4, optString, string3, parse2, z, optString2, optBoolean, svipExpiry, optString3, call$default2.optBoolean("requiresSvipForWriting"));
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final AuthSession heartbeat(AuthSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (session.getExpires().compareTo(this.now.invoke()) <= 0) {
            throw new IllegalStateException("登录会话已过期，请重新登录".toString());
        }
        JSONObject call = this.transport.call("api/license/heartbeat", new JSONObject(), session.getToken());
        if (!call.getBoolean("authenticated") || !StringsKt.equals(call.getString(HintConstants.AUTOFILL_HINT_USERNAME), session.getUsername(), true)) {
            throw new IllegalArgumentException("服务器会话不匹配".toString());
        }
        String username = session.getUsername();
        String displayName = session.getDisplayName();
        String token = session.getToken();
        Instant expires = session.getExpires();
        boolean z = call.getBoolean("canWrite");
        String optString = call.optString("message");
        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        boolean optBoolean = call.optBoolean("hasSvip", call.getBoolean("canWrite"));
        Instant svipExpiry = svipExpiry(call);
        String optString2 = call.optString("authorizationCode");
        Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
        return new AuthSession(username, displayName, token, expires, z, optString, optBoolean, svipExpiry, optString2, call.optBoolean("requiresSvipForWriting"));
    }

    private final Instant svipExpiry(JSONObject result) {
        if (result.isNull("svipExpiresAtUtc")) {
            return null;
        }
        return Instant.parse(result.getString("svipExpiresAtUtc"));
    }

    public final void logout(AuthSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.transport.call("api/auth/logout", new JSONObject(), session.getToken());
    }

    public final AccountStatus accountStatus(AuthSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (session.getExpires().compareTo(this.now.invoke()) <= 0) {
            throw new IllegalStateException("登录会话已过期，请重新登录".toString());
        }
        JSONObject call = this.transport.call("api/license/status", null, session.getToken());
        if (!call.getBoolean("authenticated") || !StringsKt.equals(call.getString(HintConstants.AUTOFILL_HINT_USERNAME), session.getUsername(), true)) {
            throw new IllegalArgumentException("服务器会话不匹配".toString());
        }
        if (call.has("accountExpiresAtUtc")) {
            Instant parse = call.isNull("accountExpiresAtUtc") ? null : Instant.parse(call.getString("accountExpiresAtUtc"));
            int i = call.getInt("remainingDays");
            Instant svipExpiry = svipExpiry(call);
            boolean optBoolean = call.optBoolean("hasSvip");
            String optString = call.optString("authorizationCode");
            Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
            return new AccountStatus(i, parse, svipExpiry, optBoolean, optString);
        }
        throw new IllegalArgumentException("服务器未返回账户到期时间".toString());
    }

    public final PendingPage pendingPage(AuthSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        JSONObject call = this.transport.call("api/license/active-page", null, session.getToken());
        if (!call.has("task")) {
            throw new IllegalStateException("电脑后台未返回旧任务状态，请更新后台".toString());
        }
        if (call.isNull("task")) {
            return null;
        }
        JSONObject jSONObject = call.getJSONObject("task");
        String string = jSONObject.getString("jobId");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String string2 = jSONObject.getString("programSha256");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new PendingPage(lowerCase, string2, jSONObject.getInt("totalLineCount"), jSONObject.optBoolean("canReplaceAtomically"), jSONObject.optBoolean("waitingForStart"), jSONObject.optBoolean("tracksLifecycle"));
    }

    public final void deferStoppedPage(PendingPage page, int acknowledged) {
        Intrinsics.checkNotNullParameter(page, "page");
        if (acknowledged < 0 || acknowledged > page.getTotal()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this.completions.add(new PageCompletion(this.profile.getUrl(), this.profile.getPermitPublicKeySha256(), "", this.identity.getDeviceId(), page.getJobId(), page.getHash(), "STOPPED", acknowledged, null, null, 768, null));
    }

    private final List<PageCompletion> localReceipts() {
        List<PageCompletion> list = this.completions.list();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            PageCompletion pageCompletion = (PageCompletion) obj;
            if (Intrinsics.areEqual(pageCompletion.getServer(), this.profile.getUrl()) && Intrinsics.areEqual(pageCompletion.getPin(), this.profile.getPermitPublicKeySha256()) && Intrinsics.areEqual(pageCompletion.getDevice(), this.identity.getDeviceId())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void flushCompletions$default(AuthorizationClient authorizationClient, AuthSession authSession, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        authorizationClient.flushCompletions(authSession, z);
    }

    public final void flushCompletions(AuthSession session, boolean includeLocalRecovery) {
        Intrinsics.checkNotNullParameter(session, "session");
        List<PageCompletion> localReceipts = localReceipts();
        ArrayList arrayList = new ArrayList();
        for (Object obj : localReceipts) {
            PageCompletion pageCompletion = (PageCompletion) obj;
            if (pageCompletion.getTaskProof() == null && (pageCompletion.getUsername().length() > 0 || includeLocalRecovery)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        PendingPage pendingPage = null;
        if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((PageCompletion) it.next()).getUsername().length() == 0) {
                    try {
                        pendingPage = pendingPage(session);
                        break;
                    } catch (AuthorizationFailure e) {
                        if (!Intrinsics.areEqual(e.getCode(), "WRITE_TASK_OTHER_DEVICE")) {
                            throw e;
                        }
                    }
                }
            }
        }
        ArrayList<PageCompletion> arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            PageCompletion pageCompletion2 = (PageCompletion) obj2;
            if (StringsKt.equals(pageCompletion2.getUsername(), session.getUsername(), true) || (pageCompletion2.getUsername().length() == 0 && pendingPage != null && !pendingPage.getCanReplaceAtomically() && Intrinsics.areEqual(pendingPage.getJobId(), pageCompletion2.getJobId()) && StringsKt.equals(pendingPage.getHash(), pageCompletion2.getHash(), true))) {
                arrayList3.add(obj2);
            }
        }
        for (PageCompletion pageCompletion3 : arrayList3) {
            JSONObject body = pageCompletion3.body();
            if (pageCompletion3.getUsername().length() == 0 && pendingPage != null && pendingPage.getTracksLifecycle()) {
                body.put("outcome", "INTERRUPTED").put("acknowledged", 0);
            }
            if (!this.transport.call("api/license/write-completion", body, session.getToken()).getBoolean("accepted")) {
                throw new IllegalStateException("上一页书写结果未确认".toString());
            }
            this.completions.remove(pageCompletion3);
        }
    }

    public static /* synthetic */ void recordCompletion$default(AuthorizationClient authorizationClient, AuthSession authSession, String str, String str2, String str3, int i, WriteTaskProof writeTaskProof, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            writeTaskProof = null;
        }
        authorizationClient.recordCompletion(authSession, str, str2, str3, i, writeTaskProof);
    }

    public final void recordCompletion(AuthSession session, String jobId, String hash, String outcome, int acknowledged, WriteTaskProof proof) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(hash, "hash");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        if (!SetsKt.setOf((Object[]) new String[]{"COMPLETED", "STOPPED", "NOT_STARTED"}).contains(outcome)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this.completions.add(new PageCompletion(this.profile.getUrl(), this.profile.getPermitPublicKeySha256(), session.getUsername(), this.identity.getDeviceId(), jobId, hash, outcome, acknowledged, proof != null ? proof.getDeviceRecordId() : null, proof != null ? proof.getToken() : null));
    }

    public final void startPage(AuthSession session, WritePermitVerifier.VerifiedPlan permit) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(permit, "permit");
        if (permit.getTaskProof() == null) {
            return;
        }
        if (!permit.startValid()) {
            throw new IllegalStateException("本页许可超过开始时限，请重新准备".toString());
        }
        if (permit.getDispatchAuthorized()) {
            return;
        }
        if (!this.transport.call("api/license/write-start", new JSONObject().put("jobId", permit.getBinding().getJobId()).put("programSha256", permit.getProgramSha256()), session.getToken()).getBoolean("accepted")) {
            throw new IllegalStateException("后台未确认本页启动".toString());
        }
    }

    public final void reportProgress(WritePermitVerifier.VerifiedPlan permit, int acknowledged, Integer remainingSeconds) {
        Intrinsics.checkNotNullParameter(permit, "permit");
        WriteTaskProof taskProof = permit.getTaskProof();
        if (taskProof == null) {
            return;
        }
        report(permit.getBinding().getJobId(), taskProof, acknowledged, null, remainingSeconds);
    }

    static /* synthetic */ void report$default(AuthorizationClient authorizationClient, String str, WriteTaskProof writeTaskProof, int i, String str2, Integer num, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            num = null;
        }
        authorizationClient.report(str, writeTaskProof, i, str2, num);
    }

    private final void report(String jobId, WriteTaskProof proof, int acknowledged, String outcome, Integer remainingSeconds) {
        if (!AuthorizationTransport.call$default(this.transport, "api/license/write-task-report", new JSONObject().put("deviceRecordId", proof.getDeviceRecordId()).put("jobId", jobId).put("taskReportToken", proof.getToken()).put("acknowledged", acknowledged).put("outcome", outcome).put("remainingSeconds", remainingSeconds), null, 4, null).getBoolean("accepted")) {
            throw new IllegalStateException("后台未确认书写结果".toString());
        }
    }

    public final void flushTaskReports() {
        AuthorizationClient authorizationClient;
        if (!this.reporting.compareAndSet(false, true)) {
            return;
        }
        try {
            for (PageCompletion pageCompletion : localReceipts()) {
                WriteTaskProof taskProof = pageCompletion.getTaskProof();
                if (taskProof != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        AuthorizationClient authorizationClient2 = this;
                        authorizationClient = this;
                        try {
                            report$default(authorizationClient, pageCompletion.getJobId(), taskProof, pageCompletion.getAcknowledged(), pageCompletion.getOutcome(), null, 16, null);
                            authorizationClient.completions.remove(pageCompletion);
                            Result.m8696constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            try {
                                Result.Companion companion2 = Result.INSTANCE;
                                Result.m8696constructorimpl(ResultKt.createFailure(th2));
                                this = authorizationClient;
                            } catch (Throwable th3) {
                                th = th3;
                                Throwable th4 = th;
                                authorizationClient.reporting.set(false);
                                throw th4;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        authorizationClient = this;
                    }
                    this = authorizationClient;
                }
            }
            this.reporting.set(false);
        } catch (Throwable th6) {
            th = th6;
            authorizationClient = this;
        }
    }

    public static /* synthetic */ WritePermitVerifier.VerifiedPlan permit$default(AuthorizationClient authorizationClient, AuthSession authSession, String str, String str2, List list, boolean z, double d, String str3, PendingPage pendingPage, boolean z2, int i, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            z = false;
        }
        if ((i2 & 32) != 0) {
            d = 0.0d;
        }
        if ((i2 & 64) != 0) {
            str3 = null;
        }
        if ((i2 & 128) != 0) {
            pendingPage = null;
        }
        if ((i2 & 256) != 0) {
            z2 = false;
        }
        if ((i2 & 512) != 0) {
            i = 0;
        }
        return authorizationClient.permit(authSession, str, str2, list, z, d, str3, pendingPage, z2, i);
    }

    public final WritePermitVerifier.VerifiedPlan permit(AuthSession session, String jobId, String source, List<String> program, boolean page, double estimatedSeconds, String recoveryFor, PendingPage replacement, boolean confirmedIdle, int svipFeatures) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(program, "program");
        if (!session.getCanWrite() || session.getExpires().compareTo(this.now.invoke()) <= 0) {
            throw new IllegalArgumentException("没有有效的书写会话".toString());
        }
        if (replacement == null) {
            flushCompletions(session, true);
        }
        List<String> list = CollectionsKt.toList(program);
        JSONObject put = new JSONObject().put("svipFeatures", svipFeatures).put("jobId", jobId).put("source", source).put("programSha256", WritePermitVerifier.INSTANCE.programHash(list)).put("totalLineCount", list.size());
        List<String> list2 = list;
        int i = 0;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (!StringsKt.isBlank((String) it.next()) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        JSONObject put2 = put.put("totalCommandCount", i).put("deviceId", this.identity.getDeviceId()).put("appVersion", this.version);
        if (page) {
            put2.put("permitVersion", 2).put("estimatedDurationSeconds", estimatedSeconds).put("trackTaskLifecycle", true).put("shortStartReservation", true).put("authorizeDispatch", true);
        }
        if (recoveryFor != null) {
            put2.put("recoveryForJobId", recoveryFor);
        }
        if (replacement != null) {
            if (page && recoveryFor == null && replacement.getCanReplaceAtomically() && (confirmedIdle || replacement.getWaitingForStart())) {
                put2.put("recoveryForJobId", replacement.getJobId()).put("recoveryConfirmedIdle", confirmedIdle);
            } else {
                throw new IllegalStateException("Check failed.");
            }
        }
        WritePermitVerifier.VerifiedPlan verify = new WritePermitVerifier(SetsKt.setOf(this.profile.getPermitPublicKeySha256()), this.now).verify(this.transport.call("api/license/write-permit", put2, session.getToken()), list, new WritePermitVerifier.Binding(jobId, source, session.getUsername(), this.identity.getDeviceId()));
        if (verify.getPageScoped() != page) {
            throw new IllegalStateException("电脑后台尚不支持整页授权，请更新后台后再书写".toString());
        }
        if (replacement != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                AuthorizationClient authorizationClient = this;
                List<PageCompletion> localReceipts = localReceipts();
                ArrayList arrayList = new ArrayList();
                for (Object obj : localReceipts) {
                    PageCompletion pageCompletion = (PageCompletion) obj;
                    if (pageCompletion.getUsername().length() == 0 && Intrinsics.areEqual(pageCompletion.getJobId(), replacement.getJobId()) && StringsKt.equals(pageCompletion.getHash(), replacement.getHash(), true)) {
                        arrayList.add(obj);
                    }
                }
                PageCompletionStore pageCompletionStore = this.completions;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    pageCompletionStore.remove((PageCompletion) it2.next());
                }
                Result.m8696constructorimpl(Unit.INSTANCE);
                return verify;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
        }
        return verify;
    }
}
