package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MotionController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$withPermitRenewal$2$renewal$1", m455f = "MotionController.kt", m456i = {0, 0, 0, 1, 1, 1}, m457l = {611, 614}, m458m = "invokeSuspend", m459n = {"$this$launch", "current", "remaining", "$this$launch", "current", "remaining"}, m460s = {"L$0", "L$1", "J$0", "L$0", "L$1", "J$0"})
final class MotionController$withPermitRenewal$2$renewal$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MotionAuthority.Lease $authorization;
    final /* synthetic */ MotionPlan $plan;

    /* JADX INFO: renamed from: $r */
    final /* synthetic */ GrblReadGateway f348$r;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$withPermitRenewal$2$renewal$1(MotionController motionController, MotionPlan motionPlan, MotionAuthority.Lease lease, GrblReadGateway grblReadGateway, Continuation<? super MotionController$withPermitRenewal$2$renewal$1> continuation) {
        super(2, continuation);
        this.this$0 = motionController;
        this.$plan = motionPlan;
        this.$authorization = lease;
        this.f348$r = grblReadGateway;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MotionController$withPermitRenewal$2$renewal$1 motionController$withPermitRenewal$2$renewal$1 = new MotionController$withPermitRenewal$2$renewal$1(this.this$0, this.$plan, this.$authorization, this.f348$r, continuation);
        motionController$withPermitRenewal$2$renewal$1.L$0 = obj;
        return motionController$withPermitRenewal$2$renewal$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MotionController$withPermitRenewal$2$renewal$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0084 A[PHI: r2 r5
      0x0084: PHI (r2v3 com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan) = 
      (r2v5 com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan)
      (r2v9 com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan)
     binds: [B:22:0x0081, B:13:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r5v0 long) = (r5v3 long), (r5v9 long) binds: [B:22:0x0081, B:13:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x0155  */
    /* JADX WARN: Code duplicated, block: B:63:0x0162  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c2, code lost:
    
        if (r12 == r1) goto L34;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00c2 -> B:35:0x00c5). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController$withPermitRenewal$2$renewal$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
