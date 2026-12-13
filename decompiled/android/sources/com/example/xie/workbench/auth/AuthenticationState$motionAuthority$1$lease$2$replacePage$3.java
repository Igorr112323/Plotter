package com.example.xie.workbench.auth;

import com.example.xie.workbench.machine.MotionPlan;
import com.example.xie.workbench.machine.PendingPage;
import com.example.xie.workbench.machine.WritePermitVerifier;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AuthenticationState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$replacePage$3", m455f = "AuthenticationState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class AuthenticationState$motionAuthority$1$lease$2$replacePage$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WritePermitVerifier.VerifiedPlan>, Object> {
    final /* synthetic */ AuthorizationClient $api;
    final /* synthetic */ boolean $confirmedIdle;
    final /* synthetic */ AuthSession $original;
    final /* synthetic */ PendingPage $page;
    final /* synthetic */ MotionPlan $plan;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthenticationState$motionAuthority$1$lease$2$replacePage$3(AuthorizationClient authorizationClient, AuthSession authSession, MotionPlan motionPlan, PendingPage pendingPage, boolean z, Continuation<? super AuthenticationState$motionAuthority$1$lease$2$replacePage$3> continuation) {
        super(2, continuation);
        this.$api = authorizationClient;
        this.$original = authSession;
        this.$plan = motionPlan;
        this.$page = pendingPage;
        this.$confirmedIdle = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthenticationState$motionAuthority$1$lease$2$replacePage$3(this.$api, this.$original, this.$plan, this.$page, this.$confirmedIdle, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WritePermitVerifier.VerifiedPlan> continuation) {
        return ((AuthenticationState$motionAuthority$1$lease$2$replacePage$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return AuthorizationClient.permit$default(this.$api, this.$original, this.$plan.getId(), this.$plan.getSource(), this.$plan.getLines(), this.$plan.isPageWrite(), this.$plan.getEstimatedSeconds(), null, this.$page, this.$confirmedIdle, this.$plan.getSvipFeatures(), 64, null);
    }
}
