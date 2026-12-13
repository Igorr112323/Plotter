package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MotionController.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
final /* synthetic */ class MotionController$finishStoppedWriting$12 extends FunctionReferenceImpl implements Function0<Boolean> {
    final /* synthetic */ MotionPlan $parent;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$finishStoppedWriting$12(MotionController motionController, MotionPlan motionPlan) {
        super(0, Intrinsics.Kotlin.class, "valid", "finishStoppedWriting$valid(Lcom/example/xie/workbench/machine/MotionController;Lcom/example/xie/workbench/machine/MotionPlan;)Z", 0);
        this.this$0 = motionController;
        this.$parent = motionPlan;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean finishStoppedWriting$valid;
        finishStoppedWriting$valid = MotionController.finishStoppedWriting$valid(this.this$0, this.$parent);
        return Boolean.valueOf(finishStoppedWriting$valid);
    }
}
