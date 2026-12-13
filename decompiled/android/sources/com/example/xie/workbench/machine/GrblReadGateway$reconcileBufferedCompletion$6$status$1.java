package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
final /* synthetic */ class GrblReadGateway$reconcileBufferedCompletion$6$status$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    final /* synthetic */ MotionPlan $active;
    final /* synthetic */ long $generation;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$reconcileBufferedCompletion$6$status$1(GrblReadGateway grblReadGateway, MotionPlan motionPlan, long j) {
        super(0, Intrinsics.Kotlin.class, "current", "reconcileBufferedCompletion$current$154(Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/machine/MotionPlan;J)Z", 0);
        this.this$0 = grblReadGateway;
        this.$active = motionPlan;
        this.$generation = j;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean reconcileBufferedCompletion$current$154;
        reconcileBufferedCompletion$current$154 = GrblReadGateway.reconcileBufferedCompletion$current$154(this.this$0, this.$active, this.$generation);
        return Boolean.valueOf(reconcileBufferedCompletion$current$154);
    }
}
