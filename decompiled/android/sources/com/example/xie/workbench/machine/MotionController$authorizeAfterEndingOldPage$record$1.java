package com.example.xie.workbench.machine;

import com.example.xie.workbench.machine.MotionAuthority;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MotionController.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
final /* synthetic */ class MotionController$authorizeAfterEndingOldPage$record$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    final /* synthetic */ MotionAuthority.Lease $authorization;
    final /* synthetic */ long $generation;
    final /* synthetic */ MotionPlan $plan;

    /* renamed from: $r */
    final /* synthetic */ GrblReadGateway f324$r;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$authorizeAfterEndingOldPage$record$1(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, long j, MotionAuthority.Lease lease) {
        super(0, Intrinsics.Kotlin.class, "current", "authorizeAfterEndingOldPage$current(Lcom/example/xie/workbench/machine/MotionController;Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/GrblReadGateway;JLcom/example/xie/workbench/machine/MotionAuthority$Lease;)Z", 0);
        this.this$0 = motionController;
        this.$plan = motionPlan;
        this.f324$r = grblReadGateway;
        this.$generation = j;
        this.$authorization = lease;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean authorizeAfterEndingOldPage$current;
        authorizeAfterEndingOldPage$current = MotionController.authorizeAfterEndingOldPage$current(this.this$0, this.$plan, this.f324$r, this.$generation, this.$authorization);
        return Boolean.valueOf(authorizeAfterEndingOldPage$current);
    }
}
