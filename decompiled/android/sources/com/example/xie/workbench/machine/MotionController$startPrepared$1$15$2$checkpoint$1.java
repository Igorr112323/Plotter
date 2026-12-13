package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.opencv.videoio.Videoio;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2$checkpoint$1", m455f = "MotionController.kt", m456i = {0, 1, 1}, m457l = {Videoio.CAP_PROP_XI_DECIMATION_HORIZONTAL, Videoio.CAP_PROP_XI_SHUTTER_TYPE}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", "count"}, m460s = {"L$0", "L$0", "I$0"})
/* loaded from: classes2.dex */
final class MotionController$startPrepared$1$15$2$checkpoint$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.IntRef $persistedAck;
    final /* synthetic */ MotionPlan $plan;
    int I$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$startPrepared$1$15$2$checkpoint$1(MotionController motionController, Ref.IntRef intRef, MotionPlan motionPlan, Continuation<? super MotionController$startPrepared$1$15$2$checkpoint$1> continuation) {
        super(2, continuation);
        this.this$0 = motionController;
        this.$persistedAck = intRef;
        this.$plan = motionPlan;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MotionController$startPrepared$1$15$2$checkpoint$1 motionController$startPrepared$1$15$2$checkpoint$1 = new MotionController$startPrepared$1$15$2$checkpoint$1(this.this$0, this.$persistedAck, this.$plan, continuation);
        motionController$startPrepared$1$15$2$checkpoint$1.L$0 = obj;
        return motionController$startPrepared$1$15$2$checkpoint$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MotionController$startPrepared$1$15$2$checkpoint$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003a, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(2000, r9) == r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0068, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2$checkpoint$1.C13971(r9.this$0, r9.$plan, r2, null), r9) == r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006a, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0047 -> B:7:0x0027). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0068 -> B:6:0x006b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r9.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L24
            if (r2 == r4) goto L20
            if (r2 != r3) goto L18
            int r2 = r9.I$0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6b
        L18:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L20:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L3d
        L24:
            kotlin.ResultKt.throwOnFailure(r10)
        L27:
            boolean r10 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
            if (r10 == 0) goto L70
            r10 = r9
            kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
            r9.L$0 = r0
            r9.label = r4
            r5 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r5, r10)
            if (r10 != r1) goto L3d
            goto L6a
        L3d:
            com.example.xie.workbench.machine.MotionController r10 = r9.this$0
            int r2 = r10.getAcknowledged()
            kotlin.jvm.internal.Ref$IntRef r10 = r9.$persistedAck
            int r10 = r10.element
            if (r2 <= r10) goto L27
            kotlinx.coroutines.CoroutineDispatcher r10 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r10 = (kotlin.coroutines.CoroutineContext) r10
            com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2$checkpoint$1$1 r5 = new com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2$checkpoint$1$1
            com.example.xie.workbench.machine.MotionController r6 = r9.this$0
            com.example.xie.workbench.machine.MotionPlan r7 = r9.$plan
            r8 = 0
            r5.<init>(r6, r7, r2, r8)
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = r9
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r9.L$0 = r0
            r9.I$0 = r2
            r9.label = r3
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r10, r5, r6)
            if (r10 != r1) goto L6b
        L6a:
            return r1
        L6b:
            kotlin.jvm.internal.Ref$IntRef r10 = r9.$persistedAck
            r10.element = r2
            goto L27
        L70:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2$checkpoint$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2$checkpoint$1$1", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2$checkpoint$1$1 */
    static final class C13971 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $count;
        final /* synthetic */ MotionPlan $plan;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13971(MotionController motionController, MotionPlan motionPlan, int i, Continuation<? super C13971> continuation) {
            super(2, continuation);
            this.this$0 = motionController;
            this.$plan = motionPlan;
            this.$count = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13971(this.this$0, this.$plan, this.$count, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13971) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MotionJobStore motionJobStore;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                motionJobStore = this.this$0.store;
                MotionPlan motionPlan = this.$plan;
                int i = this.$count;
                motionJobStore.record(motionPlan, "SENDING", i, "控制器已接收" + i + "行，不等于运动完成；后续指令可能已发送，异常退出不得重发或续写");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
