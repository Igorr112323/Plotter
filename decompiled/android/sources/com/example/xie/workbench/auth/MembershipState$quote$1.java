package com.example.xie.workbench.auth;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.opencv.imgproc.Imgproc;

/* compiled from: MembershipState.kt */
@Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.auth.MembershipState$quote$1", m455f = "MembershipState.kt", m456i = {}, m457l = {Imgproc.COLOR_RGB2YUV_YV12}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class MembershipState$quote$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ MembershipClient $api;
    Object L$0;
    int label;
    final /* synthetic */ MembershipState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MembershipState$quote$1(MembershipState membershipState, MembershipClient membershipClient, Continuation<? super MembershipState$quote$1> continuation) {
        super(1, continuation);
        this.this$0 = membershipState;
        this.$api = membershipClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MembershipState$quote$1(this.this$0, this.$api, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((MembershipState$quote$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object loadOffers;
        MembershipState membershipState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MembershipState membershipState2 = this.this$0;
            this.L$0 = membershipState2;
            this.label = 1;
            loadOffers = membershipState2.loadOffers(this.$api, this);
            if (loadOffers == coroutine_suspended) {
                return coroutine_suspended;
            }
            membershipState = membershipState2;
            obj = loadOffers;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            membershipState = (MembershipState) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        membershipState.setOffers((MemberOffers) obj);
        MembershipState membershipState3 = this.this$0;
        membershipState3.setPresentation(membershipState3.getOffers());
        this.this$0.selectDefaultMode();
        this.this$0.resetSelectionMessage();
        MembershipState membershipState4 = this.this$0;
        membershipState4.setMessage(membershipState4.getAutomatic() ? "" : this.this$0.text("Ready"));
        return Unit.INSTANCE;
    }
}
