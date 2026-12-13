package com.example.xie.workbench.auth;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

/* JADX INFO: compiled from: AuthenticationState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/auth/AuthSession;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState$installSession$1$latest$1", m455f = "AuthenticationState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class AuthenticationState$installSession$1$latest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AuthSession>, Object> {
    final /* synthetic */ AuthorizationClient $api;
    final /* synthetic */ AuthSession $previous;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthenticationState$installSession$1$latest$1(AuthorizationClient authorizationClient, AuthSession authSession, Continuation<? super AuthenticationState$installSession$1$latest$1> continuation) {
        super(2, continuation);
        this.$api = authorizationClient;
        this.$previous = authSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AuthenticationState$installSession$1$latest$1 authenticationState$installSession$1$latest$1 = new AuthenticationState$installSession$1$latest$1(this.$api, this.$previous, continuation);
        authenticationState$installSession$1$latest$1.L$0 = obj;
        return authenticationState$installSession$1$latest$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AuthSession> continuation) {
        return ((AuthenticationState$installSession$1$latest$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        AuthSession authSessionHeartbeat = this.$api.heartbeat(this.$previous);
        AuthorizationClient authorizationClient = this.$api;
        try {
            Result.Companion companion = Result.INSTANCE;
            AuthorizationClient.flushCompletions$default(authorizationClient, authSessionHeartbeat, false, 2, null);
            Result.m8696constructorimpl(Unit.INSTANCE);
            return authSessionHeartbeat;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m8696constructorimpl(ResultKt.createFailure(th));
            return authSessionHeartbeat;
        }
    }
}
