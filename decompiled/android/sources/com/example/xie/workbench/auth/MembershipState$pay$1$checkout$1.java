package com.example.xie.workbench.auth;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MembershipState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/auth/MemberOrder;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.auth.MembershipState$pay$1$checkout$1", m455f = "MembershipState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class MembershipState$pay$1$checkout$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MemberOrder>, Object> {
    final /* synthetic */ MembershipClient $api;
    final /* synthetic */ MemberOffers $latest;
    final /* synthetic */ boolean $refresh;
    int label;
    final /* synthetic */ MembershipState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MembershipState$pay$1$checkout$1(MembershipClient membershipClient, MemberOffers memberOffers, MembershipState membershipState, boolean z, Continuation<? super MembershipState$pay$1$checkout$1> continuation) {
        super(2, continuation);
        this.$api = membershipClient;
        this.$latest = memberOffers;
        this.this$0 = membershipState;
        this.$refresh = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MembershipState$pay$1$checkout$1(this.$api, this.$latest, this.this$0, this.$refresh, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MemberOrder> continuation) {
        return ((MembershipState$pay$1$checkout$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$api.create(this.$latest, this.this$0.getSelected(), this.this$0.getProvider(), StringsKt.trim((CharSequence) this.this$0.getPhone()).toString(), StringsKt.trim((CharSequence) this.this$0.getEmail()).toString(), this.$refresh);
    }
}
