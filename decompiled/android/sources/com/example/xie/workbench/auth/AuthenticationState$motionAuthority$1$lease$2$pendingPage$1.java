package com.example.xie.workbench.auth;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthenticationState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2", m455f = "AuthenticationState.kt", m456i = {}, m457l = {183}, m458m = "pendingPage", m459n = {}, m460s = {})
final class AuthenticationState$motionAuthority$1$lease$2$pendingPage$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AuthenticationState$motionAuthority$1$lease$2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthenticationState$motionAuthority$1$lease$2$pendingPage$1(AuthenticationState$motionAuthority$1$lease$2 authenticationState$motionAuthority$1$lease$2, Continuation<? super AuthenticationState$motionAuthority$1$lease$2$pendingPage$1> continuation) {
        super(continuation);
        this.this$0 = authenticationState$motionAuthority$1$lease$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.pendingPage(this);
    }
}
