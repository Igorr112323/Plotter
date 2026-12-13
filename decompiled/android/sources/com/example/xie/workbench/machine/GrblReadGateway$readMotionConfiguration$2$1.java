package com.example.xie.workbench.machine;

import com.example.xie.workbench.machine.GrblReadGateway;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GrblProtocol.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/machine/GrblReadGateway$MotionConfiguration;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway$readMotionConfiguration$2$1", m455f = "GrblProtocol.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class GrblReadGateway$readMotionConfiguration$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GrblReadGateway.MotionConfiguration>, Object> {
    final /* synthetic */ Function0<Boolean> $stillCurrent;
    final /* synthetic */ long $timeoutMs;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$readMotionConfiguration$2$1(GrblReadGateway grblReadGateway, long j, Function0<Boolean> function0, Continuation<? super GrblReadGateway$readMotionConfiguration$2$1> continuation) {
        super(2, continuation);
        this.this$0 = grblReadGateway;
        this.$timeoutMs = j;
        this.$stillCurrent = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GrblReadGateway$readMotionConfiguration$2$1 grblReadGateway$readMotionConfiguration$2$1 = new GrblReadGateway$readMotionConfiguration$2$1(this.this$0, this.$timeoutMs, this.$stillCurrent, continuation);
        grblReadGateway$readMotionConfiguration$2$1.L$0 = obj;
        return grblReadGateway$readMotionConfiguration$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GrblReadGateway.MotionConfiguration> continuation) {
        return ((GrblReadGateway$readMotionConfiguration$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00cf, code lost:
    
        if (r18.longValue() != r15) goto L40;
     */
    /* JADX WARN: Incorrect condition in loop: B:66:0x019b */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 810
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway$readMotionConfiguration$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
