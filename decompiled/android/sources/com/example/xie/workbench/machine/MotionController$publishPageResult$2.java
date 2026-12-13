package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$publishPageResult$2", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class MotionController$publishPageResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
    final /* synthetic */ MotionPlan $plan;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$publishPageResult$2(MotionController motionController, MotionPlan motionPlan, Continuation<? super MotionController$publishPageResult$2> continuation) {
        super(2, continuation);
        this.this$0 = motionController;
        this.$plan = motionPlan;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MotionController$publishPageResult$2 motionController$publishPageResult$2 = new MotionController$publishPageResult$2(this.this$0, this.$plan, continuation);
        motionController$publishPageResult$2.L$0 = obj;
        return motionController$publishPageResult$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
        return ((MotionController$publishPageResult$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0059, code lost:
    
        r11 = r11.sessionLog;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            if (r0 != 0) goto L6f
            kotlin.ResultKt.throwOnFailure(r12)
            com.example.xie.workbench.machine.MotionController r12 = r11.this$0
            com.example.xie.workbench.machine.MotionPlan r0 = r11.$plan
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L45
            com.example.xie.workbench.machine.MotionJobStore r1 = com.example.xie.workbench.machine.MotionController.access$getStore$p(r12)     // Catch: java.lang.Throwable -> L45
            com.example.xie.workbench.machine.MotionJobStore r12 = com.example.xie.workbench.machine.MotionController.access$getStore$p(r12)     // Catch: java.lang.Throwable -> L45
            com.example.xie.workbench.machine.PendingPage r2 = new com.example.xie.workbench.machine.PendingPage     // Catch: java.lang.Throwable -> L45
            java.lang.String r3 = r0.getId()     // Catch: java.lang.Throwable -> L45
            java.lang.String r4 = r0.getHash()     // Catch: java.lang.Throwable -> L45
            java.util.List r0 = r0.getLines()     // Catch: java.lang.Throwable -> L45
            int r5 = r0.size()     // Catch: java.lang.Throwable -> L45
            r9 = 56
            r10 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L45
            com.example.xie.workbench.machine.InterruptedPageRecord r12 = r12.recoveryRecord(r2)     // Catch: java.lang.Throwable -> L45
            r1.finishRecovery(r12)     // Catch: java.lang.Throwable -> L45
            kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L45
            java.lang.Object r12 = kotlin.Result.m8696constructorimpl(r12)     // Catch: java.lang.Throwable -> L45
            goto L51
        L45:
            r0 = move-exception
            r12 = r0
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r12 = kotlin.ResultKt.createFailure(r12)
            java.lang.Object r12 = kotlin.Result.m8696constructorimpl(r12)
        L51:
            com.example.xie.workbench.machine.MotionController r11 = r11.this$0
            java.lang.Throwable r0 = kotlin.Result.m8699exceptionOrNullimpl(r12)
            if (r0 == 0) goto L6a
            com.example.xie.workbench.SessionLog r11 = com.example.xie.workbench.machine.MotionController.access$getSessionLog$p(r11)
            if (r11 == 0) goto L6a
            com.example.xie.workbench.machine.MotionController$publishPageResult$2$$ExternalSyntheticLambda0 r0 = new com.example.xie.workbench.machine.MotionController$publishPageResult$2$$ExternalSyntheticLambda0
            r0.<init>()
            java.lang.String r1 = "本机结束状态"
            r11.recordDiagnostic$app(r1, r0)
        L6a:
            kotlin.Result r11 = kotlin.Result.m8695boximpl(r12)
            return r11
        L6f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController$publishPageResult$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final String invokeSuspend$lambda$2$lambda$1() {
        return "保存未完成，下次自动核对";
    }
}
