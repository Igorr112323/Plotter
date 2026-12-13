package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
final /* synthetic */ class GrblReadGateway$confirmStoppedInputBoundary$2$response$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    final /* synthetic */ long $generation;
    final /* synthetic */ MotionPlan $parent;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$confirmStoppedInputBoundary$2$response$1(GrblReadGateway grblReadGateway, MotionPlan motionPlan, long j) {
        super(0, Intrinsics.Kotlin.class, "current", "confirmStoppedInputBoundary$lambda$231$current$222(Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/machine/MotionPlan;J)Z", 0);
        this.this$0 = grblReadGateway;
        this.$parent = motionPlan;
        this.$generation = j;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean confirmStoppedInputBoundary$lambda$231$current$222;
        confirmStoppedInputBoundary$lambda$231$current$222 = GrblReadGateway.confirmStoppedInputBoundary$lambda$231$current$222(this.this$0, this.$parent, this.$generation);
        return Boolean.valueOf(confirmStoppedInputBoundary$lambda$231$current$222);
    }
}
