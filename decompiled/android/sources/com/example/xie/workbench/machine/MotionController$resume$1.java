package com.example.xie.workbench.machine;

import com.example.xie.workbench.machine.MotionController;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$resume$1", m455f = "MotionController.kt", m456i = {}, m457l = {787}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class MotionController$resume$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MotionPlan $plan;

    /* renamed from: $r */
    final /* synthetic */ GrblReadGateway f333$r;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$resume$1(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, Continuation<? super MotionController$resume$1> continuation) {
        super(2, continuation);
        this.this$0 = motionController;
        this.$plan = motionPlan;
        this.f333$r = grblReadGateway;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MotionController$resume$1(this.this$0, this.$plan, this.f333$r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MotionController$resume$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        MotionPlan motionPlan;
        boolean taskStillValid;
        GrblStatus grblStatus;
        boolean z2;
        MotionPlan motionPlan2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                taskStillValid = this.this$0.taskStillValid(this.$plan);
                if (taskStillValid) {
                    List listOf = CollectionsKt.listOf((Object[]) new String[]{"Hold:0", "Idle"});
                    grblStatus = this.this$0.lastStatus;
                    if (CollectionsKt.contains(listOf, grblStatus != null ? grblStatus.getState() : null)) {
                        this.label = 1;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new C13931(this.this$0, this.$plan, this.f333$r, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                throw new IllegalStateException("Check failed.");
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            z2 = this.this$0.invalidated;
        } catch (Exception unused) {
            z = this.this$0.invalidated;
            if (!z) {
                motionPlan = this.this$0.candidate;
                if (motionPlan == this.$plan) {
                    MotionController.abort$default(this.this$0, "不能恢复：任务许可已失效或连接异常", false, false, 6, null);
                }
            }
        }
        if (!z2) {
            motionPlan2 = this.this$0.candidate;
            if (motionPlan2 == this.$plan && this.this$0.getPhase() == MotionController.Phase.RESUMING) {
                this.this$0.pausedRequested = false;
                this.this$0.confirmResumed(this.f333$r);
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$resume$1$1", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.machine.MotionController$resume$1$1 */
    static final class C13931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        final /* synthetic */ MotionPlan $plan;

        /* renamed from: $r */
        final /* synthetic */ GrblReadGateway f334$r;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13931(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, Continuation<? super C13931> continuation) {
            super(2, continuation);
            this.this$0 = motionController;
            this.$plan = motionPlan;
            this.f334$r = grblReadGateway;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13931(this.this$0, this.$plan, this.f334$r, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, (Continuation<Object>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
            return ((C13931) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean taskStillValid;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            taskStillValid = this.this$0.taskStillValid(this.$plan);
            if (taskStillValid) {
                return this.f334$r.resumeVerified();
            }
            throw new IllegalStateException("Check failed.");
        }
    }
}
