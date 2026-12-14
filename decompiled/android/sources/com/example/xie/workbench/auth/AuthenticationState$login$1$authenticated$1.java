package com.example.xie.workbench.auth;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

/* JADX INFO: compiled from: AuthenticationState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/auth/AuthSession;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState$login$1$authenticated$1", m455f = "AuthenticationState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class AuthenticationState$login$1$authenticated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AuthSession>, Object> {
    final /* synthetic */ AuthorizationClient $api;
    final /* synthetic */ String $password;
    final /* synthetic */ Ref.ObjectRef<AuthSession> $received;
    final /* synthetic */ boolean $replaceOtherSessions;
    final /* synthetic */ String $username;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthenticationState$login$1$authenticated$1(AuthorizationClient authorizationClient, String str, String str2, boolean z, Ref.ObjectRef<AuthSession> objectRef, Continuation<? super AuthenticationState$login$1$authenticated$1> continuation) {
        super(2, continuation);
        this.$api = authorizationClient;
        this.$username = str;
        this.$password = str2;
        this.$replaceOtherSessions = z;
        this.$received = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthenticationState$login$1$authenticated$1(this.$api, this.$username, this.$password, this.$replaceOtherSessions, this.$received, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AuthSession> continuation) {
        return ((AuthenticationState$login$1$authenticated$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [T, com.example.xie.workbench.auth.AuthSession, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ?? Login = this.$api.login(this.$username, this.$password, this.$replaceOtherSessions);
        this.$received.element = Login;
        return Login;
    }
}
