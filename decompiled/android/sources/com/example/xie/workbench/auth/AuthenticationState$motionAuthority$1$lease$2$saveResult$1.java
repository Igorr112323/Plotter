package com.example.xie.workbench.auth;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: AuthenticationState.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2", m455f = "AuthenticationState.kt", m456i = {0, 0, 0, 0}, m457l = {215}, m458m = "saveResult", m459n = {"plan", "outcome", "proof", "acknowledged"}, m460s = {"L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes2.dex */
final class AuthenticationState$motionAuthority$1$lease$2$saveResult$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AuthenticationState$motionAuthority$1$lease$2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthenticationState$motionAuthority$1$lease$2$saveResult$1(AuthenticationState$motionAuthority$1$lease$2 authenticationState$motionAuthority$1$lease$2, Continuation<? super AuthenticationState$motionAuthority$1$lease$2$saveResult$1> continuation) {
        super(continuation);
        this.this$0 = authenticationState$motionAuthority$1$lease$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object saveResult;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        saveResult = this.this$0.saveResult(null, null, 0, null, this);
        return saveResult;
    }
}
