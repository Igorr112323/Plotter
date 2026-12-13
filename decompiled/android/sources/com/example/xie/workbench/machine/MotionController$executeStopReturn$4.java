package com.example.xie.workbench.machine;

import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.SessionLog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$executeStopReturn$4", m455f = "MotionController.kt", m456i = {0, 1, 1}, m457l = {1063, 1065}, m458m = "invokeSuspend", m459n = {"completion", "completion", NotificationCompat.CATEGORY_STATUS}, m460s = {"L$0", "L$0", "L$1"})
/* loaded from: classes2.dex */
final class MotionController$executeStopReturn$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* renamed from: $r */
    final /* synthetic */ GrblReadGateway f327$r;
    final /* synthetic */ MotionPlan $recovery;
    final /* synthetic */ Function0<Boolean> $valid;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$executeStopReturn$4(MotionPlan motionPlan, Function0<Boolean> function0, GrblReadGateway grblReadGateway, MotionController motionController, Continuation<? super MotionController$executeStopReturn$4> continuation) {
        super(2, continuation);
        this.$recovery = motionPlan;
        this.$valid = function0;
        this.f327$r = grblReadGateway;
        this.this$0 = motionController;
    }

    static final String invokeSuspend$lambda$1$lambda$0(String str) {
        return str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MotionController$executeStopReturn$4(this.$recovery, this.$valid, this.f327$r, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MotionController$executeStopReturn$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0087, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(150, r10) == r0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0087 -> B:6:0x0019). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2b
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            java.lang.Object r1 = r10.L$1
            com.example.xie.workbench.machine.GrblStatus r1 = (com.example.xie.workbench.machine.GrblStatus) r1
            java.lang.Object r1 = r10.L$0
            com.example.xie.workbench.machine.MotionCompletion r1 = (com.example.xie.workbench.machine.MotionCompletion) r1
            kotlin.ResultKt.throwOnFailure(r11)
        L19:
            r4 = r1
            goto L3f
        L1b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L23:
            java.lang.Object r1 = r10.L$0
            com.example.xie.workbench.machine.MotionCompletion r1 = (com.example.xie.workbench.machine.MotionCompletion) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto L63
        L2b:
            kotlin.ResultKt.throwOnFailure(r11)
            com.example.xie.workbench.machine.MotionCompletion r4 = new com.example.xie.workbench.machine.MotionCompletion
            com.example.xie.workbench.machine.MotionPlan r5 = r10.$recovery
            com.example.xie.workbench.machine.MotionController r11 = r10.this$0
            com.example.xie.workbench.machine.MotionController$executeStopReturn$4$$ExternalSyntheticLambda1 r7 = new com.example.xie.workbench.machine.MotionController$executeStopReturn$4$$ExternalSyntheticLambda1
            r7.<init>()
            r8 = 2
            r9 = 0
            r6 = 0
            r4.<init>(r5, r6, r7, r8, r9)
        L3f:
            kotlin.jvm.functions.Function0<java.lang.Boolean> r11 = r10.$valid
            java.lang.Object r11 = r11.invoke()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L8d
            com.example.xie.workbench.machine.GrblReadGateway r11 = r10.f327$r
            com.example.xie.workbench.machine.MotionPlan r1 = r10.$recovery
            r5 = r10
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r10.L$0 = r4
            r6 = 0
            r10.L$1 = r6
            r10.label = r3
            java.lang.Object r11 = r11.queryCompletionStatus(r1, r5)
            if (r11 != r0) goto L62
            goto L89
        L62:
            r1 = r4
        L63:
            com.example.xie.workbench.machine.GrblStatus r11 = (com.example.xie.workbench.machine.GrblStatus) r11
            com.example.xie.workbench.machine.MotionController r4 = r10.this$0
            com.example.xie.workbench.machine.MotionController$Endpoint r4 = com.example.xie.workbench.machine.MotionController.access$getEndpoint$p(r4)
            r4.updateStatus(r11)
            boolean r4 = r1.observe(r11)
            if (r4 != 0) goto L8a
            r4 = r10
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r10.L$0 = r1
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r10.L$1 = r11
            r10.label = r2
            r5 = 150(0x96, double:7.4E-322)
            java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r5, r4)
            if (r11 != r0) goto L19
        L89:
            return r0
        L8a:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L8d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Check failed."
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController$executeStopReturn$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final Unit invokeSuspend$lambda$1(MotionController motionController, final String str) {
        SessionLog sessionLog;
        sessionLog = motionController.sessionLog;
        if (sessionLog != null) {
            sessionLog.recordDiagnostic$app("位置不符", new Function0() { // from class: com.example.xie.workbench.machine.MotionController$executeStopReturn$4$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MotionController$executeStopReturn$4.invokeSuspend$lambda$1$lambda$0(str);
                }
            });
        }
        return Unit.INSTANCE;
    }
}
