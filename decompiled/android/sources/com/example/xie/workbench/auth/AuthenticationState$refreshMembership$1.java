package com.example.xie.workbench.auth;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthenticationState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState", m455f = "AuthenticationState.kt", m456i = {0, 0, 0}, m457l = {37}, m458m = "refreshMembership$app", m459n = {"previous", "api", "epoch"}, m460s = {"L$0", "L$1", "I$0"})
final class AuthenticationState$refreshMembership$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AuthenticationState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthenticationState$refreshMembership$1(AuthenticationState authenticationState, Continuation<? super AuthenticationState$refreshMembership$1> continuation) {
        super(continuation);
        this.this$0 = authenticationState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.refreshMembership$app(this);
    }
}
