package com.example.xie.workbench.auth;

import android.content.Context;
import android.os.Build;
import androidx.autofill.HintConstants;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.example.xie.workbench.machine.MotionAuthority;
import com.example.xie.workbench.machine.PendingPage;
import com.example.xie.workbench.machine.WritePermitVerifier;
import com.google.android.gms.common.Scopes;
import java.io.File;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.time.Instant;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: compiled from: AuthenticationState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 z2\u00020\u0001:\u0001zBA\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010B\u001a\u00020CH\u0000¢\u0006\u0002\bDJ\u0010\u0010E\u001a\u00020FH\u0080@¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020JH\u0000¢\u0006\u0002\bKJ\u0010\u0010L\u001a\u00020MH\u0080@¢\u0006\u0004\bN\u0010HJ\u0006\u0010V\u001a\u00020FJ\u0012\u0010W\u001a\u0004\u0018\u00010%H\u0080@¢\u0006\u0004\bX\u0010HJ\u0015\u0010Y\u001a\u00020F2\u0006\u0010Z\u001a\u00020%H\u0000¢\u0006\u0002\b[J\u001f\u0010\\\u001a\u00020F2\u0006\u0010Z\u001a\u00020%2\b\b\u0002\u0010]\u001a\u00020\u0016H\u0000¢\u0006\u0002\b^J.\u0010_\u001a\u00020F2\u0006\u0010,\u001a\u00020%2\u0006\u0010`\u001a\u00020%2\b\b\u0002\u0010a\u001a\u00020\u00162\f\u0010b\u001a\b\u0012\u0004\u0012\u00020F0\u0005J \u0010c\u001a\u00020F2\u0006\u0010d\u001a\u00020\u000b2\u0006\u0010e\u001a\u0002052\u0006\u0010f\u001a\u00020UH\u0002J\u0006\u0010g\u001a\u00020FJ\r\u0010h\u001a\u00020iH\u0000¢\u0006\u0002\bjJ.\u0010k\u001a\u00020l2\u0006\u0010m\u001a\u00020%2\u0006\u0010n\u001a\u00020%2\f\u0010o\u001a\b\u0012\u0004\u0012\u00020%0pH\u0080@¢\u0006\u0004\bq\u0010rJ\u0012\u0010s\u001a\u00020F2\b\b\u0002\u0010t\u001a\u00020\u0016H\u0002J\u0006\u0010u\u001a\u00020FJ\u0014\u0010v\u001a\u00020%2\n\u0010w\u001a\u00060xj\u0002`yH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00068F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR+\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u0015\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR+\u0010!\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010\u0015\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR/\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u000e\u001a\u0004\u0018\u00010%8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010\u0015\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R/\u0010,\u001a\u0004\u0018\u00010%2\b\u0010\u000e\u001a\u0004\u0018\u00010%8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u0010\u0015\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R+\u00100\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010\u0015\u001a\u0004\b1\u0010\u0019\"\u0004\b2\u0010\u001bR\u0010\u00104\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R/\u00106\u001a\u0004\u0018\u0001052\b\u0010\u000e\u001a\u0004\u0018\u0001058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010\u0015\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0011\u0010<\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b=\u0010\u0019R\u0011\u0010>\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b?\u0010\u0019R\u0011\u0010@\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\bA\u0010\u0019R\u0010\u0010O\u001a\u0004\u0018\u00010PX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010PX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010R\u001a\u0004\u0018\u00010PX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010S\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020UX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006{"}, m444d2 = {"Lcom/example/xie/workbench/auth/AuthenticationState;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "loadProfile", "Lkotlin/Function0;", "Lcom/example/xie/workbench/auth/ServerProfile;", "pdfPickerSessions", "Lcom/example/xie/workbench/auth/PdfPickerSessionStore;", "clientFactory", "Lkotlin/Function1;", "Lcom/example/xie/workbench/auth/AuthorizationClient;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lcom/example/xie/workbench/auth/PdfPickerSessionStore;Lkotlin/jvm/functions/Function1;)V", "<set-?>", Scopes.PROFILE, "getProfile", "()Lcom/example/xie/workbench/auth/ServerProfile;", "setProfile", "(Lcom/example/xie/workbench/auth/ServerProfile;)V", "profile$delegate", "Landroidx/compose/runtime/MutableState;", "", "ready", "getReady", "()Z", "setReady", "(Z)V", "ready$delegate", "busy", "getBusy", "setBusy", "busy$delegate", "canReplaceOtherSessions", "getCanReplaceOtherSessions", "setCanReplaceOtherSessions", "canReplaceOtherSessions$delegate", "", "message", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "message$delegate", HintConstants.AUTOFILL_HINT_USERNAME, "getUsername", "setUsername", "username$delegate", "canWrite", "getCanWrite", "setCanWrite", "canWrite$delegate", "client", "Lcom/example/xie/workbench/auth/AuthSession;", "session", "getSession", "()Lcom/example/xie/workbench/auth/AuthSession;", "setSession", "(Lcom/example/xie/workbench/auth/AuthSession;)V", "session$delegate", "hasSvip", "getHasSvip", "svipExpired", "getSvipExpired", "baseRenewalRequired", "getBaseRenewalRequired", "membershipClient", "Lcom/example/xie/workbench/auth/MembershipClient;", "membershipClient$app", "refreshMembership", "", "refreshMembership$app", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fontClient", "Lcom/example/xie/workbench/auth/FontCloudClient;", "fontClient$app", "accountStatus", "Lcom/example/xie/workbench/auth/AccountStatus;", "accountStatus$app", "operation", "Lkotlinx/coroutines/Job;", "heartbeat", "pdfRecovery", "pdfPickerReference", "generation", "", "dismissLoginConflict", "savePdfPickerSession", "savePdfPickerSession$app", "restorePdfPickerSession", "reference", "restorePdfPickerSession$app", "discardPdfPickerSession", "waitForRecovery", "discardPdfPickerSession$app", "login", HintConstants.AUTOFILL_HINT_PASSWORD, "replaceOtherSessions", "onSuccess", "installSession", "api", "active", "epoch", "logout", "motionAuthority", "Lcom/example/xie/workbench/machine/MotionAuthority;", "motionAuthority$app", "requestPermit", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "jobId", "source", "program", "", "requestPermit$app", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearSession", "discardPickerSession", "close", "safeMessage", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class AuthenticationState {

    /* JADX INFO: renamed from: busy$delegate, reason: from kotlin metadata */
    private final MutableState busy;

    /* JADX INFO: renamed from: canReplaceOtherSessions$delegate, reason: from kotlin metadata */
    private final MutableState canReplaceOtherSessions;

    /* JADX INFO: renamed from: canWrite$delegate, reason: from kotlin metadata */
    private final MutableState canWrite;
    private AuthorizationClient client;
    private final Function1<ServerProfile, AuthorizationClient> clientFactory;
    private volatile int generation;
    private Job heartbeat;
    private final Function0<ServerProfile> loadProfile;

    /* JADX INFO: renamed from: message$delegate, reason: from kotlin metadata */
    private final MutableState message;
    private Job operation;
    private String pdfPickerReference;
    private final PdfPickerSessionStore pdfPickerSessions;
    private Job pdfRecovery;

    /* JADX INFO: renamed from: profile$delegate, reason: from kotlin metadata */
    private final MutableState profile;

    /* JADX INFO: renamed from: ready$delegate, reason: from kotlin metadata */
    private final MutableState ready;
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: session$delegate, reason: from kotlin metadata */
    private final MutableState session;

    /* JADX INFO: renamed from: username$delegate, reason: from kotlin metadata */
    private final MutableState username;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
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
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C19391(null), 3, null);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object refreshMembership$app(Continuation<? super Unit> continuation) {
        AuthenticationState$refreshMembership$1 authenticationState$refreshMembership$1;
        int i;
        if (continuation instanceof AuthenticationState$refreshMembership$1) {
            authenticationState$refreshMembership$1 = (AuthenticationState$refreshMembership$1) continuation;
            if ((authenticationState$refreshMembership$1.label & Integer.MIN_VALUE) != 0) {
                authenticationState$refreshMembership$1.label -= Integer.MIN_VALUE;
            } else {
                authenticationState$refreshMembership$1 = new AuthenticationState$refreshMembership$1(this, continuation);
            }
        } else {
            authenticationState$refreshMembership$1 = new AuthenticationState$refreshMembership$1(this, continuation);
        }
        Object objWithContext = authenticationState$refreshMembership$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = authenticationState$refreshMembership$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            AuthSession session = getSession();
            if (session == null) {
                return Unit.INSTANCE;
            }
            int i3 = this.generation;
            AuthorizationClient authorizationClient = this.client;
            if (authorizationClient == null) {
                return Unit.INSTANCE;
            }
            CoroutineDispatcher io = Dispatchers.getIO();
            AuthenticationState$refreshMembership$latest$1 authenticationState$refreshMembership$latest$1 = new AuthenticationState$refreshMembership$latest$1(authorizationClient, session, null);
            authenticationState$refreshMembership$1.L$0 = SpillingKt.nullOutSpilledVariable(session);
            authenticationState$refreshMembership$1.L$1 = SpillingKt.nullOutSpilledVariable(authorizationClient);
            authenticationState$refreshMembership$1.I$0 = i3;
            authenticationState$refreshMembership$1.label = 1;
            objWithContext = BuildersKt.withContext(io, authenticationState$refreshMembership$latest$1, authenticationState$refreshMembership$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = i3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = authenticationState$refreshMembership$1.I$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        AuthSession authSession = (AuthSession) objWithContext;
        if (i == this.generation) {
            setSession(authSession);
            setCanWrite(authSession.getCanWrite());
            setMessage(authSession.getMessage());
        }
        return Unit.INSTANCE;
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

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object accountStatus$app(Continuation<? super AccountStatus> continuation) {
        AuthenticationState$accountStatus$1 authenticationState$accountStatus$1;
        AuthSession authSession;
        int i;
        if (continuation instanceof AuthenticationState$accountStatus$1) {
            authenticationState$accountStatus$1 = (AuthenticationState$accountStatus$1) continuation;
            if ((authenticationState$accountStatus$1.label & Integer.MIN_VALUE) != 0) {
                authenticationState$accountStatus$1.label -= Integer.MIN_VALUE;
            } else {
                authenticationState$accountStatus$1 = new AuthenticationState$accountStatus$1(this, continuation);
            }
        } else {
            authenticationState$accountStatus$1 = new AuthenticationState$accountStatus$1(this, continuation);
        }
        Object obj = authenticationState$accountStatus$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = authenticationState$accountStatus$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            AuthSession session = getSession();
            if (session == null) {
                throw new IllegalStateException("请先登录".toString());
            }
            int i3 = this.generation;
            AuthorizationClient authorizationClient = this.client;
            if (authorizationClient == null) {
                throw new IllegalStateException("服务器配置异常，请更新应用".toString());
            }
            CoroutineDispatcher io = Dispatchers.getIO();
            AuthenticationState$accountStatus$result$1 authenticationState$accountStatus$result$1 = new AuthenticationState$accountStatus$result$1(authorizationClient, session, null);
            authenticationState$accountStatus$1.L$0 = session;
            authenticationState$accountStatus$1.L$1 = SpillingKt.nullOutSpilledVariable(authorizationClient);
            authenticationState$accountStatus$1.I$0 = i3;
            authenticationState$accountStatus$1.label = 1;
            Object objWithContext = BuildersKt.withContext(io, authenticationState$accountStatus$result$1, authenticationState$accountStatus$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            authSession = session;
            obj = objWithContext;
            i = i3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = authenticationState$accountStatus$1.I$0;
            authSession = (AuthSession) authenticationState$accountStatus$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        AccountStatus accountStatus = (AccountStatus) obj;
        if (i == this.generation) {
            AuthSession session2 = getSession();
            if (Intrinsics.areEqual(session2 != null ? session2.getToken() : null, authSession.getToken())) {
                return accountStatus;
            }
        }
        throw new IllegalStateException("登录状态已改变，请重新登录".toString());
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.auth.AuthenticationState$1 */
    /* JADX INFO: compiled from: AuthenticationState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState$1", m455f = "AuthenticationState.kt", m456i = {}, m457l = {61}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C19391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C19391(Continuation<? super C19391> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AuthenticationState.this.new C19391(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19391) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            AuthenticationState authenticationState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AuthenticationState authenticationState2 = AuthenticationState.this;
                    this.L$0 = authenticationState2;
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(AuthenticationState.this, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    authenticationState = authenticationState2;
                    obj = objWithContext;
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

        /* JADX INFO: renamed from: com.example.xie.workbench.auth.AuthenticationState$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: AuthenticationState.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/auth/ServerProfile;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState$1$1", m455f = "AuthenticationState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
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

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object savePdfPickerSession$app(Continuation<? super String> continuation) {
        AuthenticationState$savePdfPickerSession$1 authenticationState$savePdfPickerSession$1;
        int i;
        if (continuation instanceof AuthenticationState$savePdfPickerSession$1) {
            authenticationState$savePdfPickerSession$1 = (AuthenticationState$savePdfPickerSession$1) continuation;
            if ((authenticationState$savePdfPickerSession$1.label & Integer.MIN_VALUE) != 0) {
                authenticationState$savePdfPickerSession$1.label -= Integer.MIN_VALUE;
            } else {
                authenticationState$savePdfPickerSession$1 = new AuthenticationState$savePdfPickerSession$1(this, continuation);
            }
        } else {
            authenticationState$savePdfPickerSession$1 = new AuthenticationState$savePdfPickerSession$1(this, continuation);
        }
        Object objWithContext = authenticationState$savePdfPickerSession$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = authenticationState$savePdfPickerSession$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objWithContext);
                PdfPickerSessionStore pdfPickerSessionStore = this.pdfPickerSessions;
                if (pdfPickerSessionStore == null) {
                    return null;
                }
                AuthSession session = getSession();
                if (session == null) {
                    return this.pdfPickerReference;
                }
                ServerProfile profile = getProfile();
                if (profile == null) {
                    return null;
                }
                int i3 = this.generation;
                if (session.getExpires().compareTo(Instant.now()) <= 0) {
                    return null;
                }
                CoroutineDispatcher io = Dispatchers.getIO();
                AuthenticationState$savePdfPickerSession$reference$1 authenticationState$savePdfPickerSession$reference$1 = new AuthenticationState$savePdfPickerSession$reference$1(pdfPickerSessionStore, profile, session, null);
                authenticationState$savePdfPickerSession$1.L$0 = SpillingKt.nullOutSpilledVariable(pdfPickerSessionStore);
                authenticationState$savePdfPickerSession$1.L$1 = SpillingKt.nullOutSpilledVariable(session);
                authenticationState$savePdfPickerSession$1.L$2 = SpillingKt.nullOutSpilledVariable(profile);
                authenticationState$savePdfPickerSession$1.I$0 = i3;
                authenticationState$savePdfPickerSession$1.label = 1;
                objWithContext = BuildersKt.withContext(io, authenticationState$savePdfPickerSession$reference$1, authenticationState$savePdfPickerSession$1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = i3;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = authenticationState$savePdfPickerSession$1.I$0;
                ResultKt.throwOnFailure(objWithContext);
            }
            String str = (String) objWithContext;
            if (i != this.generation) {
                discardPdfPickerSession$app$default(this, str, false, 2, null);
                return null;
            }
            this.pdfPickerReference = str;
            return str;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void restorePdfPickerSession$app(String reference) {
        Intrinsics.checkNotNullParameter(reference, "reference");
        PdfPickerSessionStore pdfPickerSessionStore = this.pdfPickerSessions;
        if (pdfPickerSessionStore == null || getSession() != null || getBusy()) {
            return;
        }
        Job job = this.pdfRecovery;
        if (job == null || !job.isActive()) {
            int i = this.generation;
            this.pdfPickerReference = reference;
            this.pdfRecovery = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AuthenticationState$restorePdfPickerSession$1(this, i, reference, pdfPickerSessionStore, null), 3, null);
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
        this.operation = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C19411(i, this, authorizationClient, onSuccess, username, password, replaceOtherSessions, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.auth.AuthenticationState$login$1 */
    /* JADX INFO: compiled from: AuthenticationState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState$login$1", m455f = "AuthenticationState.kt", m456i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, m457l = {135, 143, 143, 143, 143}, m458m = "invokeSuspend", m459n = {"$this$launch", "received", "installed", "$this$launch", "received", "orphan", "installed", "$i$a$-let-AuthenticationState$login$1$1", "$this$launch", "received", "orphan", "installed", "$i$a$-let-AuthenticationState$login$1$1", "$this$launch", "received", "orphan", "installed", "$i$a$-let-AuthenticationState$login$1$1", "$this$launch", "received", "orphan", "installed", "$i$a$-let-AuthenticationState$login$1$1"}, m460s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$3", "I$0", "I$1"})
    static final class C19411 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AuthorizationClient $api;
        final /* synthetic */ int $current;
        final /* synthetic */ Function0<Unit> $onSuccess;
        final /* synthetic */ String $password;
        final /* synthetic */ boolean $replaceOtherSessions;
        final /* synthetic */ String $username;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ AuthenticationState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19411(int i, AuthenticationState authenticationState, AuthorizationClient authorizationClient, Function0<Unit> function0, String str, String str2, boolean z, Continuation<? super C19411> continuation) {
            super(2, continuation);
            this.$current = i;
            this.this$0 = authenticationState;
            this.$api = authorizationClient;
            this.$onSuccess = function0;
            this.$username = str;
            this.$password = str2;
            this.$replaceOtherSessions = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19411 c19411 = new C19411(this.$current, this.this$0, this.$api, this.$onSuccess, this.$username, this.$password, this.$replaceOtherSessions, continuation);
            c19411.L$0 = obj;
            return c19411;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19411) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00d0 A[Catch: all -> 0x0083, Exception -> 0x0087, TRY_LEAVE, TryCatch #1 {all -> 0x0083, blocks: (B:17:0x007d, B:30:0x00c1, B:32:0x00d0, B:44:0x0130, B:63:0x0163, B:65:0x0167, B:67:0x0171, B:69:0x0181, B:73:0x0192, B:86:0x01f2), top: B:98:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x012a  */
        /* JADX WARN: Code duplicated, block: B:44:0x0130 A[Catch: all -> 0x0083, Exception -> 0x0087, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0083, blocks: (B:17:0x007d, B:30:0x00c1, B:32:0x00d0, B:44:0x0130, B:63:0x0163, B:65:0x0167, B:67:0x0171, B:69:0x0181, B:73:0x0192, B:86:0x01f2), top: B:98:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0148  */
        /* JADX WARN: Code duplicated, block: B:65:0x0167 A[Catch: all -> 0x0083, TryCatch #1 {all -> 0x0083, blocks: (B:17:0x007d, B:30:0x00c1, B:32:0x00d0, B:44:0x0130, B:63:0x0163, B:65:0x0167, B:67:0x0171, B:69:0x0181, B:73:0x0192, B:86:0x01f2), top: B:98:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:67:0x0171 A[Catch: all -> 0x0083, TryCatch #1 {all -> 0x0083, blocks: (B:17:0x007d, B:30:0x00c1, B:32:0x00d0, B:44:0x0130, B:63:0x0163, B:65:0x0167, B:67:0x0171, B:69:0x0181, B:73:0x0192, B:86:0x01f2), top: B:98:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:69:0x0181 A[Catch: all -> 0x0083, TryCatch #1 {all -> 0x0083, blocks: (B:17:0x007d, B:30:0x00c1, B:32:0x00d0, B:44:0x0130, B:63:0x0163, B:65:0x0167, B:67:0x0171, B:69:0x0181, B:73:0x0192, B:86:0x01f2), top: B:98:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:72:0x0191  */
        /* JADX WARN: Code duplicated, block: B:75:0x01a0  */
        /* JADX WARN: Code duplicated, block: B:86:0x01f2 A[Catch: all -> 0x0083, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0083, blocks: (B:17:0x007d, B:30:0x00c1, B:32:0x00d0, B:44:0x0130, B:63:0x0163, B:65:0x0167, B:67:0x0171, B:69:0x0181, B:73:0x0192, B:86:0x01f2), top: B:98:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:96:0x0244  */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0113, code lost:
        
            if (r0 == r3) goto L92;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x01d7, code lost:
        
            if (r0 == r3) goto L92;
         */
        /* JADX WARN: Code restructure failed: missing block: B:91:0x022e, code lost:
        
            if (r2 == r3) goto L92;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 10, insn: 0x0084: MOVE (r8 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r10 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:20:0x0084 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 586
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.AuthenticationState.C19411.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void installSession(AuthorizationClient api, AuthSession active, int epoch) {
        setSession(active);
        setUsername(active.getUsername());
        setCanWrite(active.getCanWrite());
        setMessage(getCanWrite() ? "登录成功" : active.getMessage());
        this.heartbeat = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C19401(epoch, this, api, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.auth.AuthenticationState$installSession$1 */
    /* JADX INFO: compiled from: AuthenticationState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState$installSession$1", m455f = "AuthenticationState.kt", m456i = {0, 1, 1}, m457l = {Imgproc.COLOR_RGBA2YUV_YVYU, Imgproc.COLOR_BGRA2YUV_YVYU}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", "previous"}, m460s = {"L$0", "L$0", "L$1"})
    static final class C19401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AuthorizationClient $api;
        final /* synthetic */ int $epoch;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ AuthenticationState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19401(int i, AuthenticationState authenticationState, AuthorizationClient authorizationClient, Continuation<? super C19401> continuation) {
            super(2, continuation);
            this.$epoch = i;
            this.this$0 = authenticationState;
            this.$api = authorizationClient;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19401 c19401 = new C19401(this.$epoch, this.this$0, this.$api, continuation);
            c19401.L$0 = obj;
            return c19401;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19401) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0033  */
        /* JADX WARN: Code duplicated, block: B:22:0x004f A[Catch: Exception -> 0x001b, TRY_ENTER, TryCatch #0 {Exception -> 0x001b, blocks: (B:7:0x0017, B:28:0x007c, B:22:0x004f, B:25:0x0059, B:30:0x0088, B:32:0x009c), top: B:47:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0057  */
        /* JADX WARN: Code duplicated, block: B:25:0x0059 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:7:0x0017, B:28:0x007c, B:22:0x004f, B:25:0x0059, B:30:0x0088, B:32:0x009c), top: B:47:0x0017 }] */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
        
            if (r9 == r1) goto L27;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0079 -> B:28:0x007c). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 239
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.AuthenticationState.C19401.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void logout() {
        AuthSession session = getSession();
        AuthorizationClient authorizationClient = this.client;
        clearSession$default(this, false, 1, null);
        setMessage("已退出登录");
        if (session == null || authorizationClient == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new C19421(authorizationClient, session, null), 2, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.auth.AuthenticationState$logout$1 */
    /* JADX INFO: compiled from: AuthenticationState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState$logout$1", m455f = "AuthenticationState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C19421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AuthorizationClient $api;
        final /* synthetic */ AuthSession $previous;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19421(AuthorizationClient authorizationClient, AuthSession authSession, Continuation<? super C19421> continuation) {
            super(2, continuation);
            this.$api = authorizationClient;
            this.$previous = authSession;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19421 c19421 = new C19421(this.$api, this.$previous, continuation);
            c19421.L$0 = obj;
            return c19421;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19421) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AuthorizationClient authorizationClient = this.$api;
            AuthSession authSession = this.$previous;
            try {
                Result.Companion companion = Result.INSTANCE;
                authorizationClient.logout(authSession);
                Result.m8696constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    public final MotionAuthority motionAuthority$app() {
        return new MotionAuthority() { // from class: com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1
            @Override // com.example.xie.workbench.machine.MotionAuthority
            public boolean getAvailable() {
                return (!this.this$0.getCanWrite() || this.this$0.getSession() == null || this.this$0.getBusy()) ? false : true;
            }

            @Override // com.example.xie.workbench.machine.MotionAuthority
            public Object deferStoppedPage(PendingPage pendingPage, int i, Continuation<? super Unit> continuation) {
                AuthorizationClient authorizationClient = this.this$0.client;
                if (authorizationClient == null) {
                    throw new IllegalStateException("服务器配置尚未就绪，请稍后重试".toString());
                }
                Object objWithContext = BuildersKt.withContext(NonCancellable.INSTANCE.plus(Dispatchers.getIO()), new AuthenticationState$motionAuthority$1$deferStoppedPage$2(authorizationClient, pendingPage, i, null), continuation);
                return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
            }

            @Override // com.example.xie.workbench.machine.MotionAuthority
            public MotionAuthority.Lease lease() {
                if (getAvailable()) {
                    int i = this.this$0.generation;
                    AuthSession session = this.this$0.getSession();
                    Intrinsics.checkNotNull(session);
                    AuthorizationClient authorizationClient = this.this$0.client;
                    Intrinsics.checkNotNull(authorizationClient);
                    return new AuthenticationState$motionAuthority$1$lease$2(i, this.this$0, session, authorizationClient);
                }
                throw new IllegalStateException("请先真实登录并确认账号书写资格".toString());
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object requestPermit$app(String str, String str2, List<String> list, Continuation<? super WritePermitVerifier.VerifiedPlan> continuation) {
        AuthenticationState$requestPermit$1 authenticationState$requestPermit$1;
        int i;
        AuthSession authSession;
        if (continuation instanceof AuthenticationState$requestPermit$1) {
            authenticationState$requestPermit$1 = (AuthenticationState$requestPermit$1) continuation;
            if ((authenticationState$requestPermit$1.label & Integer.MIN_VALUE) != 0) {
                authenticationState$requestPermit$1.label -= Integer.MIN_VALUE;
            } else {
                authenticationState$requestPermit$1 = new AuthenticationState$requestPermit$1(this, continuation);
            }
        } else {
            authenticationState$requestPermit$1 = new AuthenticationState$requestPermit$1(this, continuation);
        }
        Object obj = authenticationState$requestPermit$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = authenticationState$requestPermit$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            AuthorizationClient authorizationClient = this.client;
            if (authorizationClient == null) {
                throw new IllegalStateException("服务器配置异常，请更新应用".toString());
            }
            AuthSession session = getSession();
            if (session == null) {
                throw new IllegalStateException("尚未登录".toString());
            }
            if (!getCanWrite() || getBusy()) {
                throw new IllegalStateException("账号书写资格未确认".toString());
            }
            int i3 = this.generation;
            CoroutineDispatcher io = Dispatchers.getIO();
            AuthenticationState$requestPermit$verified$1 authenticationState$requestPermit$verified$1 = new AuthenticationState$requestPermit$verified$1(authorizationClient, session, str, str2, list, null);
            authenticationState$requestPermit$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            authenticationState$requestPermit$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            authenticationState$requestPermit$1.L$2 = SpillingKt.nullOutSpilledVariable(list);
            authenticationState$requestPermit$1.L$3 = SpillingKt.nullOutSpilledVariable(authorizationClient);
            authenticationState$requestPermit$1.L$4 = session;
            authenticationState$requestPermit$1.I$0 = i3;
            authenticationState$requestPermit$1.label = 1;
            Object objWithContext = BuildersKt.withContext(io, authenticationState$requestPermit$verified$1, authenticationState$requestPermit$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objWithContext;
            i = i3;
            authSession = session;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = authenticationState$requestPermit$1.I$0;
            authSession = (AuthSession) authenticationState$requestPermit$1.L$4;
            ResultKt.throwOnFailure(obj);
        }
        WritePermitVerifier.VerifiedPlan verifiedPlan = (WritePermitVerifier.VerifiedPlan) obj;
        if (i == this.generation && getSession() == authSession && getCanWrite()) {
            return verifiedPlan;
        }
        throw new IllegalStateException("申请期间登录状态已改变，许可不可使用".toString());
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
        String strTake;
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
        return (message == null || (strTake = StringsKt.take(message, ProgressIndicatorKt.FirstLineTailDelay)) == null) ? "登录失败，请检查服务器与手机时间" : strTake;
    }

    /* JADX INFO: compiled from: AuthenticationState.kt */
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
                    return AuthenticationState.Companion.android$lambda$1(phoneDeviceIdentity, filePageCompletionStore, (ServerProfile) obj);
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
