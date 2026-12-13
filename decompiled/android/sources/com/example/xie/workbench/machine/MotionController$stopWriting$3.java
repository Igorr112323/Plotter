package com.example.xie.workbench.machine;

import com.example.xie.workbench.SessionLog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$stopWriting$3", m455f = "MotionController.kt", m456i = {0}, m457l = {815}, m458m = "invokeSuspend", m459n = {"preparationAttempted"}, m460s = {"L$0"})
/* loaded from: classes2.dex */
final class MotionController$stopWriting$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MotionPlan $plan;

    /* renamed from: $r */
    final /* synthetic */ GrblReadGateway f343$r;
    Object L$0;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$stopWriting$3(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, Continuation<? super MotionController$stopWriting$3> continuation) {
        super(2, continuation);
        this.this$0 = motionController;
        this.$plan = motionPlan;
        this.f343$r = grblReadGateway;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MotionController$stopWriting$3(this.this$0, this.$plan, this.f343$r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MotionController$stopWriting$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MotionPlan motionPlan;
        SessionLog sessionLog;
        MotionPlan motionPlan2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                this.L$0 = SpillingKt.nullOutSpilledVariable(booleanRef);
                this.label = 1;
                if (TimeoutKt.withTimeout(12000L, new C14031(this.f343$r, this.this$0, this.$plan, booleanRef, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            motionPlan2 = this.this$0.preparingStopPlan;
            if (motionPlan2 == this.$plan) {
                this.this$0.abort("用户停止书写", true, true);
            }
        } catch (Exception unused) {
            motionPlan = this.this$0.preparingStopPlan;
            if (motionPlan == this.$plan) {
                sessionLog = this.this$0.sessionLog;
                if (sessionLog != null) {
                    sessionLog.recordDiagnostic$app("停止准备", new Function0() { // from class: com.example.xie.workbench.machine.MotionController$stopWriting$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MotionController$stopWriting$3.invokeSuspend$lambda$0();
                        }
                    });
                }
                MotionController.abort$default(this.this$0, "用户停止书写；正常抬笔未确认", false, true, 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$stopWriting$3$1", m455f = "MotionController.kt", m456i = {0}, m457l = {824}, m458m = "invokeSuspend", m459n = {"$this$withTimeout"}, m460s = {"L$0"})
    /* renamed from: com.example.xie.workbench.machine.MotionController$stopWriting$3$1 */
    static final class C14031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionPlan $plan;
        final /* synthetic */ Ref.BooleanRef $preparationAttempted;

        /* renamed from: $r */
        final /* synthetic */ GrblReadGateway f344$r;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14031(GrblReadGateway grblReadGateway, MotionController motionController, MotionPlan motionPlan, Ref.BooleanRef booleanRef, Continuation<? super C14031> continuation) {
            super(2, continuation);
            this.f344$r = grblReadGateway;
            this.this$0 = motionController;
            this.$plan = motionPlan;
            this.$preparationAttempted = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14031 c14031 = new C14031(this.f344$r, this.this$0, this.$plan, this.$preparationAttempted, continuation);
            c14031.L$0 = obj;
            return c14031;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14031) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
        
            r2 = r4.sessionLog;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = r7.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r7.label
                r3 = 1
                if (r2 == 0) goto L18
                if (r2 != r3) goto L10
                goto L18
            L10:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L18:
                kotlin.ResultKt.throwOnFailure(r8)
            L1b:
                com.example.xie.workbench.machine.GrblReadGateway r8 = r7.f344$r
                boolean r8 = r8.getPaused()
                if (r8 != 0) goto L9d
                com.example.xie.workbench.machine.MotionController r8 = r7.this$0
                com.example.xie.workbench.machine.MotionPlan r8 = com.example.xie.workbench.machine.MotionController.access$getPreparingStopPlan$p(r8)
                com.example.xie.workbench.machine.MotionPlan r2 = r7.$plan
                if (r8 != r2) goto L90
                com.example.xie.workbench.machine.MotionController r8 = r7.this$0
                boolean r8 = com.example.xie.workbench.machine.MotionController.access$taskStillValid(r8, r2)
                if (r8 == 0) goto L90
                kotlin.jvm.internal.Ref$BooleanRef r8 = r7.$preparationAttempted
                boolean r8 = r8.element
                if (r8 != 0) goto L80
                com.example.xie.workbench.machine.GrblReadGateway r8 = r7.f344$r
                com.example.xie.workbench.machine.MotionPlan r2 = r7.$plan
                com.example.xie.workbench.machine.MachineFrame r8 = r8.plannedStopReturnFrame$app(r2)
                if (r8 == 0) goto L80
                kotlin.jvm.internal.Ref$BooleanRef r2 = r7.$preparationAttempted
                com.example.xie.workbench.machine.MotionController r4 = r7.this$0
                com.example.xie.workbench.machine.GrblReadGateway r5 = r7.f344$r
                com.example.xie.workbench.machine.MotionPlan r6 = r7.$plan
                r2.element = r3
                kotlin.Result$Companion r2 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L5b
                com.example.xie.workbench.machine.MotionController.access$prepareStopReturn(r4, r5, r6, r8)     // Catch: java.lang.Throwable -> L5b
                kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L5b
                java.lang.Object r8 = kotlin.Result.m8696constructorimpl(r8)     // Catch: java.lang.Throwable -> L5b
                goto L66
            L5b:
                r8 = move-exception
                kotlin.Result$Companion r2 = kotlin.Result.INSTANCE
                java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
                java.lang.Object r8 = kotlin.Result.m8696constructorimpl(r8)
            L66:
                java.lang.Throwable r2 = kotlin.Result.m8699exceptionOrNullimpl(r8)
                if (r2 == 0) goto L7d
                com.example.xie.workbench.SessionLog r2 = com.example.xie.workbench.machine.MotionController.access$getSessionLog$p(r4)
                if (r2 == 0) goto L7d
                com.example.xie.workbench.machine.MotionController$stopWriting$3$1$$ExternalSyntheticLambda0 r4 = new com.example.xie.workbench.machine.MotionController$stopWriting$3$1$$ExternalSyntheticLambda0
                r4.<init>()
                java.lang.String r5 = "停止回程"
                r2.recordDiagnostic$app(r5, r4)
            L7d:
                kotlin.Result.m8695boximpl(r8)
            L80:
                r8 = r7
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r7.L$0 = r0
                r7.label = r3
                r4 = 10
                java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r4, r8)
                if (r8 != r1) goto L1b
                return r1
            L90:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "停止准备期间任务已失效"
                java.lang.String r8 = r8.toString()
                r7.<init>(r8)
                throw r7
            L9d:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController$stopWriting$3.C14031.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        static final String invokeSuspend$lambda$4$lambda$3$lambda$2() {
            return "提前准备未完成，收笔停稳后核对";
        }
    }

    static final String invokeSuspend$lambda$0() {
        return "正常抬笔未确认，禁止自动回程";
    }
}
