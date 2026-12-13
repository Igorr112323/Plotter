package com.example.xie.workbench.auth;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MembershipState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/auth/MemberPaymentStatus;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.auth.MembershipState$watchOrder$1$status$1", m455f = "MembershipState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class MembershipState$watchOrder$1$status$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MemberPaymentStatus>, Object> {
    final /* synthetic */ MembershipClient $api;
    final /* synthetic */ MemberOrder $checkout;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MembershipState$watchOrder$1$status$1(MembershipClient membershipClient, MemberOrder memberOrder, Continuation<? super MembershipState$watchOrder$1$status$1> continuation) {
        super(2, continuation);
        this.$api = membershipClient;
        this.$checkout = memberOrder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MembershipState$watchOrder$1$status$1(this.$api, this.$checkout, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MemberPaymentStatus> continuation) {
        return ((MembershipState$watchOrder$1$status$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$api.status(this.$checkout);
    }
}
