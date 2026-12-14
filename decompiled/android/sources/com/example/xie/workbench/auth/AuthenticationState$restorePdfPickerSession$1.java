package com.example.xie.workbench.auth;

import androidx.compose.runtime.SnapshotStateKt;
import java.io.IOException;
import java.time.Instant;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: AuthenticationState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState$restorePdfPickerSession$1", m455f = "AuthenticationState.kt", m456i = {1, 1, 2, 2, 2, 3, 3, 3, 3}, m457l = {99, 102, 105, Videoio.CAP_PROP_OPENNI2_SYNC}, m458m = "invokeSuspend", m459n = {"server", "api", "server", "api", "saved", "server", "api", "saved", "error"}, m460s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
final class AuthenticationState$restorePdfPickerSession$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $epoch;
    final /* synthetic */ String $reference;
    final /* synthetic */ PdfPickerSessionStore $store;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ AuthenticationState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthenticationState$restorePdfPickerSession$1(AuthenticationState authenticationState, int i, String str, PdfPickerSessionStore pdfPickerSessionStore, Continuation<? super AuthenticationState$restorePdfPickerSession$1> continuation) {
        super(2, continuation);
        this.this$0 = authenticationState;
        this.$epoch = i;
        this.$reference = str;
        this.$store = pdfPickerSessionStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthenticationState$restorePdfPickerSession$1(this.this$0, this.$epoch, this.$reference, this.$store, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AuthenticationState$restorePdfPickerSession$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bb A[Catch: Exception -> 0x0145, CancellationException -> 0x015a, TryCatch #3 {CancellationException -> 0x015a, Exception -> 0x0145, blocks: (B:9:0x0025, B:43:0x00c1, B:45:0x00cb, B:47:0x00d9, B:50:0x00fe, B:52:0x010a, B:54:0x0118, B:55:0x011f, B:14:0x003e, B:57:0x0122, B:59:0x0126, B:62:0x0144, B:19:0x004e, B:38:0x00b7, B:40:0x00bb, B:20:0x0052, B:26:0x0078, B:28:0x0080, B:30:0x0083, B:32:0x008b, B:34:0x008e, B:23:0x0059), top: B:70:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cb A[Catch: Exception -> 0x0145, CancellationException -> 0x015a, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x015a, Exception -> 0x0145, blocks: (B:9:0x0025, B:43:0x00c1, B:45:0x00cb, B:47:0x00d9, B:50:0x00fe, B:52:0x010a, B:54:0x0118, B:55:0x011f, B:14:0x003e, B:57:0x0122, B:59:0x0126, B:62:0x0144, B:19:0x004e, B:38:0x00b7, B:40:0x00bb, B:20:0x0052, B:26:0x0078, B:28:0x0080, B:30:0x0083, B:32:0x008b, B:34:0x008e, B:23:0x0059), top: B:70:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.example.xie.workbench.auth.AuthorizationClient] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0141 -> B:43:0x00c1). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AuthSession authSession;
        Object obj2;
        AuthorizationClient authorizationClient;
        AuthSession authSession2;
        AuthorizationClient authorizationClient2;
        Object obj3;
        AuthSession authSession3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object obj4 = this.label;
        Object obj5 = 2;
        Object obj6 = 1;
        try {
            try {
                if (obj4 != 0) {
                    if (obj4 == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (obj4 == 2) {
                            authorizationClient2 = (AuthorizationClient) this.L$1;
                            obj3 = (ServerProfile) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            authSession3 = (AuthSession) obj;
                            if (authSession3 == null) {
                                return Unit.INSTANCE;
                            }
                            obj2 = obj3;
                            authorizationClient = authorizationClient2;
                            authSession2 = authSession3;
                            if (this.$epoch == this.this$0.generation) {
                                this.L$0 = SpillingKt.nullOutSpilledVariable(obj2);
                                this.L$1 = authorizationClient;
                                this.L$2 = authSession2;
                                this.L$3 = null;
                                this.label = 3;
                                obj = BuildersKt.withContext(Dispatchers.getIO(), new AuthenticationState$restorePdfPickerSession$1$verified$1(authorizationClient, authSession2, null), this);
                                obj4 = authSession2;
                                obj5 = authorizationClient;
                                obj6 = obj2;
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        if (obj4 != 3) {
                            if (obj4 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AuthSession authSession4 = (AuthSession) this.L$2;
                            AuthorizationClient authorizationClient3 = (AuthorizationClient) this.L$1;
                            Object obj7 = (ServerProfile) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            authSession2 = authSession4;
                            authorizationClient = authorizationClient3;
                            obj2 = obj7;
                            if (this.$epoch == this.this$0.generation && authSession2.getExpires().compareTo(Instant.now()) > 0) {
                                this.L$0 = SpillingKt.nullOutSpilledVariable(obj2);
                                this.L$1 = authorizationClient;
                                this.L$2 = authSession2;
                                this.L$3 = null;
                                this.label = 3;
                                obj = BuildersKt.withContext(Dispatchers.getIO(), new AuthenticationState$restorePdfPickerSession$1$verified$1(authorizationClient, authSession2, null), this);
                                obj4 = authSession2;
                                obj5 = authorizationClient;
                                obj6 = obj2;
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        AuthSession authSession5 = (AuthSession) this.L$2;
                        AuthorizationClient authorizationClient4 = (AuthorizationClient) this.L$1;
                        ServerProfile serverProfile = (ServerProfile) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        obj4 = authSession5;
                        obj5 = authorizationClient4;
                        obj6 = serverProfile;
                    }
                    authSession = (AuthSession) obj;
                    if (this.$epoch == this.this$0.generation && authSession.getExpires().compareTo(Instant.now()) > 0) {
                        this.this$0.installSession(obj5, authSession, this.$epoch);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                final AuthenticationState authenticationState = this.this$0;
                this.label = 1;
                if (FlowKt.first(SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.example.xie.workbench.auth.AuthenticationState$restorePdfPickerSession$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(authenticationState.getReady());
                    }
                }), new C19442(null), this) == coroutine_suspended) {
                }
                return coroutine_suspended;
                ServerProfile profile = this.this$0.getProfile();
                if (profile != null && (authorizationClient2 = this.this$0.client) != null) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(profile);
                    this.L$1 = authorizationClient2;
                    this.label = 2;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AuthenticationState$restorePdfPickerSession$1$saved$1(this.$store, this.$reference, profile, null), this);
                    if (objWithContext != coroutine_suspended) {
                        obj3 = profile;
                        obj = objWithContext;
                        authSession3 = (AuthSession) obj;
                        if (authSession3 == null) {
                            return Unit.INSTANCE;
                        }
                        obj2 = obj3;
                        authorizationClient = authorizationClient2;
                        authSession2 = authSession3;
                        if (this.$epoch == this.this$0.generation) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(obj2);
                            this.L$1 = authorizationClient;
                            this.L$2 = authSession2;
                            this.L$3 = null;
                            this.label = 3;
                            obj = BuildersKt.withContext(Dispatchers.getIO(), new AuthenticationState$restorePdfPickerSession$1$verified$1(authorizationClient, authSession2, null), this);
                            obj4 = authSession2;
                            obj5 = authorizationClient;
                            obj6 = obj2;
                            if (obj == coroutine_suspended) {
                            }
                            authSession = (AuthSession) obj;
                            if (this.$epoch == this.this$0.generation) {
                                this.this$0.installSession(obj5, authSession, this.$epoch);
                            }
                            return Unit.INSTANCE;
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            } catch (IOException e) {
                if (e instanceof AuthorizationFailure) {
                    throw e;
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(obj6);
                this.L$1 = obj5;
                this.L$2 = obj4;
                this.L$3 = SpillingKt.nullOutSpilledVariable(e);
                this.label = 4;
                authSession2 = obj4;
                authorizationClient = obj5;
                obj2 = obj6;
                if (DelayKt.delay(25000L, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
            if (this.$epoch == this.this$0.generation) {
                this.this$0.discardPdfPickerSession$app(this.$reference, false);
            }
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.auth.AuthenticationState$restorePdfPickerSession$1$2 */
    /* JADX INFO: compiled from: AuthenticationState.kt */
    @Metadata(m443d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", "", "it"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState$restorePdfPickerSession$1$2", m455f = "AuthenticationState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C19442 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
        /* synthetic */ boolean Z$0;
        int label;

        C19442(Continuation<? super C19442> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19442 c19442 = new C19442(continuation);
            c19442.Z$0 = ((Boolean) obj).booleanValue();
            return c19442;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
            return ((C19442) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(z);
        }
    }
}
