package com.example.xie.workbench.auth;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: MembershipState.kt */
@Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.auth.MembershipState$initialize$1", m455f = "MembershipState.kt", m456i = {}, m457l = {75}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class MembershipState$initialize$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ MembershipClient $api;
    Object L$0;
    int label;
    final /* synthetic */ MembershipState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MembershipState$initialize$1(MembershipState membershipState, MembershipClient membershipClient, Continuation<? super MembershipState$initialize$1> continuation) {
        super(1, continuation);
        this.this$0 = membershipState;
        this.$api = membershipClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MembershipState$initialize$1(this.this$0, this.$api, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((MembershipState$initialize$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: MembershipState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/auth/MemberOffers;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.auth.MembershipState$initialize$1$1", m455f = "MembershipState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.auth.MembershipState$initialize$1$1 */
    static final class C12361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MemberOffers>, Object> {
        final /* synthetic */ MembershipClient $api;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12361(MembershipClient membershipClient, Continuation<? super C12361> continuation) {
            super(2, continuation);
            this.$api = membershipClient;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12361(this.$api, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MemberOffers> continuation) {
            return ((C12361) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$api.presentation();
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MembershipState membershipState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MembershipState membershipState2 = this.this$0;
            this.L$0 = membershipState2;
            this.label = 1;
            Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new C12361(this.$api, null), this);
            if (withContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            membershipState = membershipState2;
            obj = withContext;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            membershipState = (MembershipState) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        membershipState.setPresentation((MemberOffers) obj);
        this.this$0.selectDefaultMode();
        this.this$0.setMessage("");
        return Unit.INSTANCE;
    }
}
