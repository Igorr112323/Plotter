package com.example.xie.workbench.machine;

import com.example.xie.workbench.machine.GrblReadGateway;
import com.example.xie.workbench.machine.MotionAuthority;
import com.example.xie.workbench.machine.MotionController;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/machine/GrblReadGateway$QueuedStopReturn;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$claimQueuedStopReturn$2", m455f = "MotionController.kt", m456i = {0, 0, 1, 1, 1, 1}, m457l = {866, 871}, m458m = "invokeSuspend", m459n = {"prepared", PDPageLabelRange.STYLE_ROMAN_LOWER, "prepared", PDPageLabelRange.STYLE_ROMAN_LOWER, "grant", "recovery"}, m460s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes2.dex */
final class MotionController$claimQueuedStopReturn$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GrblReadGateway.QueuedStopReturn>, Object> {
    final /* synthetic */ MotionPlan $parent;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$claimQueuedStopReturn$2(MotionController motionController, MotionPlan motionPlan, Continuation<? super MotionController$claimQueuedStopReturn$2> continuation) {
        super(2, continuation);
        this.this$0 = motionController;
        this.$parent = motionPlan;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MotionController$claimQueuedStopReturn$2(this.this$0, this.$parent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GrblReadGateway.QueuedStopReturn> continuation) {
        return ((MotionController$claimQueuedStopReturn$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0043, code lost:
    
        r1 = r12.this$0.reader;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0072, code lost:
    
        r5 = r12.this$0.permit;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0102  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController$claimQueuedStopReturn$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    private static final boolean invokeSuspend$current(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, MotionController.PreparedStopReturn preparedStopReturn) {
        MotionPlan motionPlan2;
        MotionController.Endpoint endpoint;
        motionPlan2 = motionController.candidate;
        if (motionPlan2 != motionPlan) {
            return false;
        }
        endpoint = motionController.endpoint;
        if (!Intrinsics.areEqual(endpoint.getConnectionKey(), motionPlan.getConnectionKey()) || grblReadGateway.getControllerGeneration() != preparedStopReturn.getGeneration()) {
            return false;
        }
        MotionAuthority.Lease authorization = preparedStopReturn.getAuthorization();
        return authorization != null ? authorization.getValid() : true;
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$claimQueuedStopReturn$2$1", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.machine.MotionController$claimQueuedStopReturn$2$1 */
    static final class C13871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionPlan $parent;
        final /* synthetic */ MotionPlan $recovery;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13871(MotionController motionController, MotionPlan motionPlan, MotionPlan motionPlan2, Continuation<? super C13871> continuation) {
            super(2, continuation);
            this.this$0 = motionController;
            this.$parent = motionPlan;
            this.$recovery = motionPlan2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13871(this.this$0, this.$parent, this.$recovery, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13871) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MotionJobStore motionJobStore;
            MotionJobStore motionJobStore2;
            MotionJobStore motionJobStore3;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                motionJobStore = this.this$0.store;
                motionJobStore.record(this.$parent, "INTERRUPTED", this.this$0.getAcknowledged(), "用户停止，剩余笔画已作废，已接收运动与收笔仍按原顺序执行");
                motionJobStore2 = this.this$0.store;
                motionJobStore2.verify(this.$recovery);
                motionJobStore3 = this.this$0.store;
                motionJobStore3.record(this.$recovery, "DISPATCHING", 0, "接续已确认收笔的回程");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    static final boolean invokeSuspend$lambda$1(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, MotionController.PreparedStopReturn preparedStopReturn) {
        boolean z;
        if (!invokeSuspend$current(motionController, motionPlan, grblReadGateway, preparedStopReturn)) {
            return false;
        }
        z = motionController.recoveryAllowed;
        return z;
    }
}
