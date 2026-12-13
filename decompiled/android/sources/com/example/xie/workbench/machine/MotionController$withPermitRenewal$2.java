package com.example.xie.workbench.machine;

import com.example.xie.workbench.machine.MotionAuthority;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$withPermitRenewal$2", m455f = "MotionController.kt", m456i = {0, 0, 1, 1, 2, 2}, m457l = {626, 626, 626}, m458m = "invokeSuspend", m459n = {"$this$coroutineScope", "renewal", "$this$coroutineScope", "renewal", "$this$coroutineScope", "renewal"}, m460s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes2.dex */
final class MotionController$withPermitRenewal$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MotionAuthority.Lease $authorization;
    final /* synthetic */ MotionPlan $plan;

    /* renamed from: $r */
    final /* synthetic */ GrblReadGateway f345$r;
    final /* synthetic */ Function1<Continuation<? super Unit>, Object> $send;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MotionController$withPermitRenewal$2(MotionAuthority.Lease lease, MotionPlan motionPlan, MotionController motionController, Function1<? super Continuation<? super Unit>, ? extends Object> function1, GrblReadGateway grblReadGateway, Continuation<? super MotionController$withPermitRenewal$2> continuation) {
        super(2, continuation);
        this.$authorization = lease;
        this.$plan = motionPlan;
        this.this$0 = motionController;
        this.$send = function1;
        this.f345$r = grblReadGateway;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MotionController$withPermitRenewal$2 motionController$withPermitRenewal$2 = new MotionController$withPermitRenewal$2(this.$authorization, this.$plan, this.this$0, this.$send, this.f345$r, continuation);
        motionController$withPermitRenewal$2.L$0 = obj;
        return motionController$withPermitRenewal$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MotionController$withPermitRenewal$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00bb, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.NonCancellable.INSTANCE, new com.example.xie.workbench.machine.MotionController$withPermitRenewal$2.C14041(r3, null), r19) == r8) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00e5, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        r0 = r19.this$0.permit;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0098, code lost:
    
        if (r0.invoke(r19) == r8) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlinx.coroutines.CoroutineScope] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController$withPermitRenewal$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$withPermitRenewal$2$1", m455f = "MotionController.kt", m456i = {}, m457l = {626}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.machine.MotionController$withPermitRenewal$2$1 */
    static final class C14041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Job $renewal;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14041(Job job, Continuation<? super C14041> continuation) {
            super(2, continuation);
            this.$renewal = job;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14041(this.$renewal, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14041) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Job job = this.$renewal;
                if (job == null) {
                    return null;
                }
                this.label = 1;
                if (JobKt.cancelAndJoin(job, this) == coroutine_suspended) {
                    return coroutine_suspended;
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
}
