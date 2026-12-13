package com.example.xie.workbench.auth;

import android.content.Context;
import android.os.Build;
import androidx.autofill.HintConstants;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.example.xie.workbench.auth.AuthenticationState;
import com.example.xie.workbench.auth.ServerProfile;
import com.example.xie.workbench.machine.MotionAuthority;
import com.example.xie.workbench.machine.PendingPage;
import com.google.android.gms.common.Scopes;
import java.io.File;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.time.Instant;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;

/* compiled from: AuthenticationState.kt */
@Metadata(m443d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 z2\u00020\u0001:\u0001zBA\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010B\u001a\u00020CH\u0000¢\u0006\u0002\bDJ\u0010\u0010E\u001a\u00020FH\u0080@¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020JH\u0000¢\u0006\u0002\bKJ\u0010\u0010L\u001a\u00020MH\u0080@¢\u0006\u0004\bN\u0010HJ\u0006\u0010V\u001a\u00020FJ\u0012\u0010W\u001a\u0004\u0018\u00010%H\u0080@¢\u0006\u0004\bX\u0010HJ\u0015\u0010Y\u001a\u00020F2\u0006\u0010Z\u001a\u00020%H\u0000¢\u0006\u0002\b[J\u001f\u0010\\\u001a\u00020F2\u0006\u0010Z\u001a\u00020%2\b\b\u0002\u0010]\u001a\u00020\u0016H\u0000¢\u0006\u0002\b^J.\u0010_\u001a\u00020F2\u0006\u0010,\u001a\u00020%2\u0006\u0010`\u001a\u00020%2\b\b\u0002\u0010a\u001a\u00020\u00162\f\u0010b\u001a\b\u0012\u0004\u0012\u00020F0\u0005J \u0010c\u001a\u00020F2\u0006\u0010d\u001a\u00020\u000b2\u0006\u0010e\u001a\u0002052\u0006\u0010f\u001a\u00020UH\u0002J\u0006\u0010g\u001a\u00020FJ\r\u0010h\u001a\u00020iH\u0000¢\u0006\u0002\bjJ.\u0010k\u001a\u00020l2\u0006\u0010m\u001a\u00020%2\u0006\u0010n\u001a\u00020%2\f\u0010o\u001a\b\u0012\u0004\u0012\u00020%0pH\u0080@¢\u0006\u0004\bq\u0010rJ\u0012\u0010s\u001a\u00020F2\b\b\u0002\u0010t\u001a\u00020\u0016H\u0002J\u0006\u0010u\u001a\u00020FJ\u0014\u0010v\u001a\u00020%2\n\u0010w\u001a\u00060xj\u0002`yH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00068F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR+\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u0015\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR+\u0010!\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010\u0015\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR/\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u000e\u001a\u0004\u0018\u00010%8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010\u0015\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R/\u0010,\u001a\u0004\u0018\u00010%2\b\u0010\u000e\u001a\u0004\u0018\u00010%8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u0010\u0015\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R+\u00100\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010\u0015\u001a\u0004\b1\u0010\u0019\"\u0004\b2\u0010\u001bR\u0010\u00104\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R/\u00106\u001a\u0004\u0018\u0001052\b\u0010\u000e\u001a\u0004\u0018\u0001058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010\u0015\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0011\u0010<\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b=\u0010\u0019R\u0011\u0010>\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b?\u0010\u0019R\u0011\u0010@\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\bA\u0010\u0019R\u0010\u0010O\u001a\u0004\u0018\u00010PX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010PX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010R\u001a\u0004\u0018\u00010PX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010S\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020UX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006{"}, m444d2 = {"Lcom/example/xie/workbench/auth/AuthenticationState;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "loadProfile", "Lkotlin/Function0;", "Lcom/example/xie/workbench/auth/ServerProfile;", "pdfPickerSessions", "Lcom/example/xie/workbench/auth/PdfPickerSessionStore;", "clientFactory", "Lkotlin/Function1;", "Lcom/example/xie/workbench/auth/AuthorizationClient;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lcom/example/xie/workbench/auth/PdfPickerSessionStore;Lkotlin/jvm/functions/Function1;)V", "<set-?>", Scopes.PROFILE, "getProfile", "()Lcom/example/xie/workbench/auth/ServerProfile;", "setProfile", "(Lcom/example/xie/workbench/auth/ServerProfile;)V", "profile$delegate", "Landroidx/compose/runtime/MutableState;", "", "ready", "getReady", "()Z", "setReady", "(Z)V", "ready$delegate", "busy", "getBusy", "setBusy", "busy$delegate", "canReplaceOtherSessions", "getCanReplaceOtherSessions", "setCanReplaceOtherSessions", "canReplaceOtherSessions$delegate", "", "message", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "message$delegate", HintConstants.AUTOFILL_HINT_USERNAME, "getUsername", "setUsername", "username$delegate", "canWrite", "getCanWrite", "setCanWrite", "canWrite$delegate", "client", "Lcom/example/xie/workbench/auth/AuthSession;", "session", "getSession", "()Lcom/example/xie/workbench/auth/AuthSession;", "setSession", "(Lcom/example/xie/workbench/auth/AuthSession;)V", "session$delegate", "hasSvip", "getHasSvip", "svipExpired", "getSvipExpired", "baseRenewalRequired", "getBaseRenewalRequired", "membershipClient", "Lcom/example/xie/workbench/auth/MembershipClient;", "membershipClient$app", "refreshMembership", "", "refreshMembership$app", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fontClient", "Lcom/example/xie/workbench/auth/FontCloudClient;", "fontClient$app", "accountStatus", "Lcom/example/xie/workbench/auth/AccountStatus;", "accountStatus$app", "operation", "Lkotlinx/coroutines/Job;", "heartbeat", "pdfRecovery", "pdfPickerReference", "generation", "", "dismissLoginConflict", "savePdfPickerSession", "savePdfPickerSession$app", "restorePdfPickerSession", "reference", "restorePdfPickerSession$app", "discardPdfPickerSession", "waitForRecovery", "discardPdfPickerSession$app", "login", HintConstants.AUTOFILL_HINT_PASSWORD, "replaceOtherSessions", "onSuccess", "installSession", "api", "active", "epoch", "logout", "motionAuthority", "Lcom/example/xie/workbench/machine/MotionAuthority;", "motionAuthority$app", "requestPermit", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "jobId", "source", "program", "", "requestPermit$app", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearSession", "discardPickerSession", "close", "safeMessage", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class AuthenticationState {

    /* renamed from: busy$delegate, reason: from kotlin metadata */
    private final MutableState busy;

    /* renamed from: canReplaceOtherSessions$delegate, reason: from kotlin metadata */
    private final MutableState canReplaceOtherSessions;

    /* renamed from: canWrite$delegate, reason: from kotlin metadata */
    private final MutableState canWrite;
    private AuthorizationClient client;
    private final Function1<ServerProfile, AuthorizationClient> clientFactory;
    private volatile int generation;
    private Job heartbeat;
    private final Function0<ServerProfile> loadProfile;

    /* renamed from: message$delegate, reason: from kotlin metadata */
    private final MutableState message;
    private Job operation;
    private String pdfPickerReference;
    private final PdfPickerSessionStore pdfPickerSessions;
    private Job pdfRecovery;

    /* renamed from: profile$delegate, reason: from kotlin metadata */
    private final MutableState profile;

    /* renamed from: ready$delegate, reason: from kotlin metadata */
    private final MutableState ready;
    private final CoroutineScope scope;

    /* renamed from: session$delegate, reason: from kotlin metadata */
    private final MutableState session;

    /* renamed from: username$delegate, reason: from kotlin metadata */
    private final MutableState username;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public AuthenticationState(CoroutineScope scope, Function0<ServerProfile> loadProfile, PdfPickerSessionStore pdfPickerSessionStore, Function1<? super ServerProfile, AuthorizationClient> clientFactory) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(loadProfile, "loadProfile");
        Intrinsics.checkNotNullParameter(clientFactory, "clientFactory");
        this.scope = scope;
        this.loadProfile = loadProfile;
        this.pdfPickerSessions = pdfPickerSessionStore;
        this.clientFactory = clientFactory;
        this.profile = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.ready = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.busy = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.canReplaceOtherSessions = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.message = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.username = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.canWrite = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.session = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C12331(null), 3, null);
    }

    public /* synthetic */ AuthenticationState(CoroutineScope coroutineScope, Function0 function0, PdfPickerSessionStore pdfPickerSessionStore, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, function0, (i & 4) != 0 ? null : pdfPickerSessionStore, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setProfile(ServerProfile serverProfile) {
        this.profile.setValue(serverProfile);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ServerProfile getProfile() {
        return (ServerProfile) this.profile.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setReady(boolean z) {
        this.ready.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getReady() {
        return ((Boolean) this.ready.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBusy(boolean z) {
        this.busy.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getBusy() {
        return ((Boolean) this.busy.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCanReplaceOtherSessions(boolean z) {
        this.canReplaceOtherSessions.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getCanReplaceOtherSessions() {
        return ((Boolean) this.canReplaceOtherSessions.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMessage(String str) {
        this.message.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getMessage() {
        return (String) this.message.getValue();
    }

    private final void setUsername(String str) {
        this.username.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getUsername() {
        return (String) this.username.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCanWrite(boolean z) {
        this.canWrite.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getCanWrite() {
        return ((Boolean) this.canWrite.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final AuthSession getSession() {
        return (AuthSession) this.session.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSession(AuthSession authSession) {
        this.session.setValue(authSession);
    }

    public final boolean getHasSvip() {
        Instant svipExpiresAt;
        AuthSession session = getSession();
        return session != null && session.getHasSvip() && ((svipExpiresAt = session.getSvipExpiresAt()) == null || svipExpiresAt.isAfter(Instant.now()));
    }

    public final boolean getSvipExpired() {
        AuthSession session;
        AuthSession session2 = getSession();
        return Intrinsics.areEqual(session2 != null ? session2.getAuthorizationCode() : null, "SVIP_EXPIRED") || !((session = getSession()) == null || !session.getRequiresSvipForWriting() || getHasSvip());
    }

    public final boolean getBaseRenewalRequired() {
        Set of = SetsKt.setOf((Object[]) new String[]{"MEMBERSHIP_EXPIRED", "RENEWAL_PENDING"});
        AuthSession session = getSession();
        return CollectionsKt.contains(of, session != null ? session.getAuthorizationCode() : null);
    }

    public final MembershipClient membershipClient$app() {
        final ServerProfile profile = getProfile();
        if (profile == null) {
            throw new IllegalStateException("服务器配置异常，请更新应用".toString());
        }
        final AuthSession session = getSession();
        final int i = this.generation;
        if (session != null && session.getExpires().compareTo(Instant.now()) <= 0) {
            throw new IllegalStateException("登录已过期，请重新登录".toString());
        }
        AuthorizationClient authorizationClient = this.client;
        Intrinsics.checkNotNull(authorizationClient);
        return authorizationClient.membership(session, (session == null || getBaseRenewalRequired()) ? false : true, new Function0() { // from class: com.example.xie.workbench.auth.AuthenticationState$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AuthenticationState.membershipClient$lambda$2(i, this, profile, session));
            }
        });
    }

    static final boolean membershipClient$lambda$2(int i, AuthenticationState authenticationState, ServerProfile serverProfile, AuthSession authSession) {
        if (i == authenticationState.generation && Intrinsics.areEqual(authenticationState.getProfile(), serverProfile)) {
            return authSession == null || authSession.getExpires().compareTo(Instant.now()) > 0;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refreshMembership$app(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.example.xie.workbench.auth.AuthenticationState$refreshMembership$1
            if (r0 == 0) goto L14
            r0 = r9
            com.example.xie.workbench.auth.AuthenticationState$refreshMembership$1 r0 = (com.example.xie.workbench.auth.AuthenticationState$refreshMembership$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.example.xie.workbench.auth.AuthenticationState$refreshMembership$1 r0 = new com.example.xie.workbench.auth.AuthenticationState$refreshMembership$1
            r0.<init>(r8, r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            int r1 = r0.I$0
            java.lang.Object r2 = r0.L$1
            com.example.xie.workbench.auth.AuthorizationClient r2 = (com.example.xie.workbench.auth.AuthorizationClient) r2
            java.lang.Object r0 = r0.L$0
            com.example.xie.workbench.auth.AuthSession r0 = (com.example.xie.workbench.auth.AuthSession) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L77
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            kotlin.ResultKt.throwOnFailure(r9)
            com.example.xie.workbench.auth.AuthSession r9 = r8.getSession()
            if (r9 != 0) goto L48
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L48:
            int r2 = r8.generation
            com.example.xie.workbench.auth.AuthorizationClient r4 = r8.client
            if (r4 != 0) goto L51
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L51:
            kotlinx.coroutines.CoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            com.example.xie.workbench.auth.AuthenticationState$refreshMembership$latest$1 r6 = new com.example.xie.workbench.auth.AuthenticationState$refreshMembership$latest$1
            r7 = 0
            r6.<init>(r4, r9, r7)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r0.L$1 = r9
            r0.I$0 = r2
            r0.label = r3
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r0)
            if (r9 != r1) goto L76
            return r1
        L76:
            r1 = r2
        L77:
            com.example.xie.workbench.auth.AuthSession r9 = (com.example.xie.workbench.auth.AuthSession) r9
            int r0 = r8.generation
            if (r1 != r0) goto L8e
            r8.setSession(r9)
            boolean r0 = r9.getCanWrite()
            r8.setCanWrite(r0)
            java.lang.String r9 = r9.getMessage()
            r8.setMessage(r9)
        L8e:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.AuthenticationState.refreshMembership$app(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final FontCloudClient fontClient$app() {
        final AuthSession session = getSession();
        if (session == null) {
            throw new IllegalStateException("请先登录".toString());
        }
        final ServerProfile profile = getProfile();
        if (profile == null) {
            throw new IllegalStateException("服务器配置异常，请更新应用".toString());
        }
        if (session.getExpires().compareTo(Instant.now()) <= 0) {
            throw new IllegalStateException("登录已过期，请重新登录".toString());
        }
        final int i = this.generation;
        AuthorizationClient authorizationClient = this.client;
        Intrinsics.checkNotNull(authorizationClient);
        return authorizationClient.fontClient(session, new Function0() { // from class: com.example.xie.workbench.auth.AuthenticationState$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AuthenticationState.fontClient$lambda$4(i, this, session, profile));
            }
        });
    }

    static final boolean fontClient$lambda$4(int i, AuthenticationState authenticationState, AuthSession authSession, ServerProfile serverProfile) {
        if (i != authenticationState.generation) {
            return false;
        }
        AuthSession session = authenticationState.getSession();
        return Intrinsics.areEqual(session != null ? session.getToken() : null, authSession.getToken()) && Intrinsics.areEqual(authenticationState.getProfile(), serverProfile) && authSession.getExpires().compareTo(Instant.now()) > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object accountStatus$app(kotlin.coroutines.Continuation<? super com.example.xie.workbench.auth.AccountStatus> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.example.xie.workbench.auth.AuthenticationState$accountStatus$1
            if (r0 == 0) goto L14
            r0 = r9
            com.example.xie.workbench.auth.AuthenticationState$accountStatus$1 r0 = (com.example.xie.workbench.auth.AuthenticationState$accountStatus$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.example.xie.workbench.auth.AuthenticationState$accountStatus$1 r0 = new com.example.xie.workbench.auth.AuthenticationState$accountStatus$1
            r0.<init>(r8, r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 != r4) goto L35
            int r1 = r0.I$0
            java.lang.Object r2 = r0.L$1
            com.example.xie.workbench.auth.AuthorizationClient r2 = (com.example.xie.workbench.auth.AuthorizationClient) r2
            java.lang.Object r0 = r0.L$0
            com.example.xie.workbench.auth.AuthSession r0 = (com.example.xie.workbench.auth.AuthSession) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L70
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3d:
            kotlin.ResultKt.throwOnFailure(r9)
            com.example.xie.workbench.auth.AuthSession r9 = r8.getSession()
            if (r9 == 0) goto La5
            int r2 = r8.generation
            com.example.xie.workbench.auth.AuthorizationClient r5 = r8.client
            if (r5 == 0) goto L98
            kotlinx.coroutines.CoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            com.example.xie.workbench.auth.AuthenticationState$accountStatus$result$1 r7 = new com.example.xie.workbench.auth.AuthenticationState$accountStatus$result$1
            r7.<init>(r5, r9, r3)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r0.L$0 = r9
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$1 = r5
            r0.I$0 = r2
            r0.label = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r6, r7, r0)
            if (r0 != r1) goto L6c
            return r1
        L6c:
            r1 = r0
            r0 = r9
            r9 = r1
            r1 = r2
        L70:
            com.example.xie.workbench.auth.AccountStatus r9 = (com.example.xie.workbench.auth.AccountStatus) r9
            int r2 = r8.generation
            if (r1 != r2) goto L8b
            com.example.xie.workbench.auth.AuthSession r8 = r8.getSession()
            if (r8 == 0) goto L80
            java.lang.String r3 = r8.getToken()
        L80:
            java.lang.String r8 = r0.getToken()
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r8)
            if (r8 == 0) goto L8b
            return r9
        L8b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "登录状态已改变，请重新登录"
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L98:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "服务器配置异常，请更新应用"
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        La5:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "请先登录"
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.AuthenticationState.accountStatus$app(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* compiled from: AuthenticationState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState$1", m455f = "AuthenticationState.kt", m456i = {}, m457l = {61}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.auth.AuthenticationState$1 */
    static final class C12331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C12331(Continuation<? super C12331> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AuthenticationState.this.new C12331(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12331) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AuthenticationState authenticationState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AuthenticationState authenticationState2 = AuthenticationState.this;
                    this.L$0 = authenticationState2;
                    this.label = 1;
                    Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(AuthenticationState.this, null), this);
                    if (withContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    authenticationState = authenticationState2;
                    obj = withContext;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    authenticationState = (AuthenticationState) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                authenticationState.setProfile((ServerProfile) obj);
                AuthenticationState authenticationState3 = AuthenticationState.this;
                ServerProfile profile = authenticationState3.getProfile();
                authenticationState3.client = profile != null ? (AuthorizationClient) AuthenticationState.this.clientFactory.invoke(profile) : null;
                if (AuthenticationState.this.getProfile() == null) {
                    AuthenticationState.this.setMessage("服务器配置异常，请更新应用");
                }
                AuthorizationClient authorizationClient = AuthenticationState.this.client;
                if (authorizationClient != null) {
                    BuildersKt__Builders_commonKt.launch$default(AuthenticationState.this.scope, Dispatchers.getIO(), null, new AuthenticationState$1$2$1(authorizationClient, null), 2, null);
                }
            } catch (Exception e) {
                if (!(e instanceof CancellationException)) {
                    AuthenticationState.this.setMessage("服务器配置异常，请更新应用");
                } else {
                    throw e;
                }
            }
            AuthenticationState.this.setReady(true);
            return Unit.INSTANCE;
        }

        /* compiled from: AuthenticationState.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/auth/ServerProfile;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState$1$1", m455f = "AuthenticationState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        /* renamed from: com.example.xie.workbench.auth.AuthenticationState$1$1, reason: invalid class name */
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ServerProfile>, Object> {
            int label;
            final /* synthetic */ AuthenticationState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AuthenticationState authenticationState, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = authenticationState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ServerProfile> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ServerProfile serverProfile = (ServerProfile) this.this$0.loadProfile.invoke();
                if (serverProfile != null) {
                    return serverProfile.validated();
                }
                return null;
            }
        }
    }

    public final void dismissLoginConflict() {
        if (getCanReplaceOtherSessions()) {
            setCanReplaceOtherSessions(false);
            setMessage(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object savePdfPickerSession$app(kotlin.coroutines.Continuation<? super java.lang.String> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.example.xie.workbench.auth.AuthenticationState$savePdfPickerSession$1
            if (r0 == 0) goto L14
            r0 = r10
            com.example.xie.workbench.auth.AuthenticationState$savePdfPickerSession$1 r0 = (com.example.xie.workbench.auth.AuthenticationState$savePdfPickerSession$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 - r2
            r0.label = r10
            goto L19
        L14:
            com.example.xie.workbench.auth.AuthenticationState$savePdfPickerSession$1 r0 = new com.example.xie.workbench.auth.AuthenticationState$savePdfPickerSession$1
            r0.<init>(r9, r10)
        L19:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L41
            if (r2 != r3) goto L39
            int r1 = r0.I$0
            java.lang.Object r2 = r0.L$2
            com.example.xie.workbench.auth.ServerProfile r2 = (com.example.xie.workbench.auth.ServerProfile) r2
            java.lang.Object r2 = r0.L$1
            com.example.xie.workbench.auth.AuthSession r2 = (com.example.xie.workbench.auth.AuthSession) r2
            java.lang.Object r0 = r0.L$0
            com.example.xie.workbench.auth.PdfPickerSessionStore r0 = (com.example.xie.workbench.auth.PdfPickerSessionStore) r0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> La5
            goto L95
        L39:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L41:
            kotlin.ResultKt.throwOnFailure(r10)
            com.example.xie.workbench.auth.PdfPickerSessionStore r10 = r9.pdfPickerSessions
            if (r10 != 0) goto L49
            return r4
        L49:
            com.example.xie.workbench.auth.AuthSession r2 = r9.getSession()
            if (r2 != 0) goto L52
            java.lang.String r9 = r9.pdfPickerReference
            return r9
        L52:
            com.example.xie.workbench.auth.ServerProfile r5 = r9.getProfile()
            if (r5 != 0) goto L59
            return r4
        L59:
            int r6 = r9.generation
            java.time.Instant r7 = r2.getExpires()
            java.time.Instant r8 = java.time.Instant.now()
            int r7 = r7.compareTo(r8)
            if (r7 > 0) goto L6a
            return r4
        L6a:
            kotlinx.coroutines.CoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> La5
            kotlin.coroutines.CoroutineContext r7 = (kotlin.coroutines.CoroutineContext) r7     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> La5
            com.example.xie.workbench.auth.AuthenticationState$savePdfPickerSession$reference$1 r8 = new com.example.xie.workbench.auth.AuthenticationState$savePdfPickerSession$reference$1     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> La5
            r8.<init>(r10, r5, r2, r4)     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> La5
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> La5
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> La5
            r0.L$0 = r10     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> La5
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> La5
            r0.L$1 = r10     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> La5
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> La5
            r0.L$2 = r10     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> La5
            r0.I$0 = r6     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> La5
            r0.label = r3     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> La5
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r7, r8, r0)     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> La5
            if (r10 != r1) goto L94
            return r1
        L94:
            r1 = r6
        L95:
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> La5
            int r0 = r9.generation
            if (r1 == r0) goto La1
            r0 = 0
            r1 = 2
            discardPdfPickerSession$app$default(r9, r10, r0, r1, r4)
            return r4
        La1:
            r9.pdfPickerReference = r10
            return r10
        La4:
            return r4
        La5:
            r9 = move-exception
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.AuthenticationState.savePdfPickerSession$app(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void restorePdfPickerSession$app(String reference) {
        Job launch$default;
        Intrinsics.checkNotNullParameter(reference, "reference");
        PdfPickerSessionStore pdfPickerSessionStore = this.pdfPickerSessions;
        if (pdfPickerSessionStore == null || getSession() != null || getBusy()) {
            return;
        }
        Job job = this.pdfRecovery;
        if (job == null || !job.isActive()) {
            int i = this.generation;
            this.pdfPickerReference = reference;
            launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AuthenticationState$restorePdfPickerSession$1(this, i, reference, pdfPickerSessionStore, null), 3, null);
            this.pdfRecovery = launch$default;
        }
    }

    public static /* synthetic */ void discardPdfPickerSession$app$default(AuthenticationState authenticationState, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        authenticationState.discardPdfPickerSession$app(str, z);
    }

    public final void discardPdfPickerSession$app(String reference, boolean waitForRecovery) {
        Intrinsics.checkNotNullParameter(reference, "reference");
        PdfPickerSessionStore pdfPickerSessionStore = this.pdfPickerSessions;
        if (pdfPickerSessionStore == null) {
            return;
        }
        Job job = this.pdfRecovery;
        if (job == null || !waitForRecovery || !Intrinsics.areEqual(reference, this.pdfPickerReference)) {
            job = null;
        }
        if (Intrinsics.areEqual(reference, this.pdfPickerReference)) {
            this.pdfPickerReference = null;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new AuthenticationState$discardPdfPickerSession$1(job, pdfPickerSessionStore, reference, null), 2, null);
    }

    public static /* synthetic */ void login$default(AuthenticationState authenticationState, String str, String str2, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        authenticationState.login(str, str2, z, function0);
    }

    public final void login(String username, String password, boolean replaceOtherSessions, Function0<Unit> onSuccess) {
        Job launch$default;
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (getBusy() || !getReady()) {
            return;
        }
        AuthorizationClient authorizationClient = this.client;
        if (authorizationClient == null) {
            setMessage("服务器配置异常，请更新应用");
            return;
        }
        clearSession$default(this, false, 1, null);
        this.generation++;
        int i = this.generation;
        setBusy(true);
        setMessage("登录中…");
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AuthenticationState$login$1(i, this, authorizationClient, onSuccess, username, password, replaceOtherSessions, null), 3, null);
        this.operation = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void installSession(AuthorizationClient api, AuthSession active, int epoch) {
        Job launch$default;
        setSession(active);
        setUsername(active.getUsername());
        setCanWrite(active.getCanWrite());
        setMessage(getCanWrite() ? "登录成功" : active.getMessage());
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AuthenticationState$installSession$1(epoch, this, api, null), 3, null);
        this.heartbeat = launch$default;
    }

    public final void logout() {
        AuthSession session = getSession();
        AuthorizationClient authorizationClient = this.client;
        clearSession$default(this, false, 1, null);
        setMessage("已退出登录");
        if (session == null || authorizationClient == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new AuthenticationState$logout$1(authorizationClient, session, null), 2, null);
    }

    public final MotionAuthority motionAuthority$app() {
        return new MotionAuthority() { // from class: com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1
            @Override // com.example.xie.workbench.machine.MotionAuthority
            public boolean getAvailable() {
                AuthSession session;
                if (!AuthenticationState.this.getCanWrite()) {
                    return false;
                }
                session = AuthenticationState.this.getSession();
                return (session == null || AuthenticationState.this.getBusy()) ? false : true;
            }

            @Override // com.example.xie.workbench.machine.MotionAuthority
            public Object deferStoppedPage(PendingPage pendingPage, int i, Continuation<? super Unit> continuation) {
                AuthorizationClient authorizationClient = AuthenticationState.this.client;
                if (authorizationClient == null) {
                    throw new IllegalStateException("服务器配置尚未就绪，请稍后重试".toString());
                }
                Object withContext = BuildersKt.withContext(NonCancellable.INSTANCE.plus(Dispatchers.getIO()), new AuthenticationState$motionAuthority$1$deferStoppedPage$2(authorizationClient, pendingPage, i, null), continuation);
                return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
            }

            @Override // com.example.xie.workbench.machine.MotionAuthority
            public MotionAuthority.Lease lease() {
                int i;
                AuthSession session;
                if (getAvailable()) {
                    i = AuthenticationState.this.generation;
                    session = AuthenticationState.this.getSession();
                    Intrinsics.checkNotNull(session);
                    AuthorizationClient authorizationClient = AuthenticationState.this.client;
                    Intrinsics.checkNotNull(authorizationClient);
                    return new AuthenticationState$motionAuthority$1$lease$2(i, AuthenticationState.this, session, authorizationClient);
                }
                throw new IllegalStateException("请先真实登录并确认账号书写资格".toString());
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object requestPermit$app(java.lang.String r12, java.lang.String r13, java.util.List<java.lang.String> r14, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.WritePermitVerifier.VerifiedPlan> r15) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.AuthenticationState.requestPermit$app(java.lang.String, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ void clearSession$default(AuthenticationState authenticationState, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        authenticationState.clearSession(z);
    }

    private final void clearSession(boolean discardPickerSession) {
        String str;
        this.generation++;
        Job job = this.operation;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.heartbeat;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        Job job3 = this.pdfRecovery;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        if (discardPickerSession && (str = this.pdfPickerReference) != null) {
            discardPdfPickerSession$app(str, false);
        }
        setSession(null);
        setUsername(null);
        setCanWrite(false);
        setBusy(false);
        setCanReplaceOtherSessions(false);
    }

    public final void close() {
        clearSession(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String safeMessage(Exception e) {
        String take;
        if (e instanceof AuthorizationFailure) {
            AuthorizationFailure authorizationFailure = (AuthorizationFailure) e;
            String code = authorizationFailure.getCode();
            if (Intrinsics.areEqual(code, "ACCOUNT_ALREADY_ONLINE")) {
                return "账号已在其他设备登录";
            }
            if (Intrinsics.areEqual(code, "ACCOUNT_HAS_ACTIVE_WRITE")) {
                return "其他设备仍有书写任务，请先停止并同步";
            }
            return authorizationFailure.getCode() + "：" + e.getMessage();
        }
        if ((e instanceof ConnectException) || (e instanceof SocketTimeoutException)) {
            return "无法连接服务器，请检查网络后重试";
        }
        String message = e.getMessage();
        return (message == null || (take = StringsKt.take(message, ProgressIndicatorKt.FirstLineTailDelay)) == null) ? "登录失败，请检查服务器与手机时间" : take;
    }

    /* compiled from: AuthenticationState.kt */
    @Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\n¨\u0006\u000b"}, m444d2 = {"Lcom/example/xie/workbench/auth/AuthenticationState$Companion;", "", "<init>", "()V", "android", "Lcom/example/xie/workbench/auth/AuthenticationState;", "context", "Landroid/content/Context;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "android$app", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AuthenticationState android$app(Context context, CoroutineScope scope) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(scope, "scope");
            final Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext);
            final PhoneDeviceIdentity phoneDeviceIdentity = new PhoneDeviceIdentity(applicationContext);
            File noBackupFilesDir = applicationContext.getNoBackupFilesDir();
            Intrinsics.checkNotNullExpressionValue(noBackupFilesDir, "getNoBackupFilesDir(...)");
            final FilePageCompletionStore filePageCompletionStore = new FilePageCompletionStore(noBackupFilesDir);
            return new AuthenticationState(scope, new Function0() { // from class: com.example.xie.workbench.auth.AuthenticationState$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AuthenticationState.Companion.android$lambda$0(applicationContext);
                }
            }, new PdfPickerSessionStore(applicationContext), new Function1() { // from class: com.example.xie.workbench.auth.AuthenticationState$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AuthenticationState.Companion.android$lambda$1(PhoneDeviceIdentity.this, filePageCompletionStore, (ServerProfile) obj);
                }
            });
        }

        static final ServerProfile android$lambda$0(Context context) {
            ServerProfile.Companion companion = ServerProfile.INSTANCE;
            Intrinsics.checkNotNull(context);
            return companion.bundled(context);
        }

        static final AuthorizationClient android$lambda$1(PhoneDeviceIdentity phoneDeviceIdentity, FilePageCompletionStore filePageCompletionStore, ServerProfile profile) {
            Intrinsics.checkNotNullParameter(profile, "profile");
            PhoneDeviceIdentity phoneDeviceIdentity2 = phoneDeviceIdentity;
            return new AuthorizationClient(new HttpsAuthorizationTransport(profile, phoneDeviceIdentity2), phoneDeviceIdentity2, profile, "Android " + Build.MANUFACTURER + " " + Build.MODEL, null, filePageCompletionStore, 16, null);
        }
    }
}
