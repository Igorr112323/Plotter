package com.example.xie.workbench;

import com.example.xie.workbench.auth.AuthenticationState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AccountScreens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.AccountScreensKt$MembershipScreen$member$1$2", m455f = "AccountScreens.kt", m456i = {}, m457l = {74}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class AccountScreensKt$MembershipScreen$member$1$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ AuthenticationState $auth;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AccountScreensKt$MembershipScreen$member$1$2(AuthenticationState authenticationState, Continuation<? super AccountScreensKt$MembershipScreen$member$1$2> continuation) {
        super(1, continuation);
        this.$auth = authenticationState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AccountScreensKt$MembershipScreen$member$1$2(this.$auth, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((AccountScreensKt$MembershipScreen$member$1$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AuthenticationState authenticationState = this.$auth;
            if (authenticationState != null) {
                this.label = 1;
                if (authenticationState.refreshMembership$app(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
