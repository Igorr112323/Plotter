package com.example.xie.workbench.machine;

import com.example.xie.workbench.machine.MotionPlan;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MotionPlan.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
final /* synthetic */ class MotionPlan$Companion$build$17$1 extends FunctionReferenceImpl implements Function2<Double, Double, Pair<? extends Double, ? extends Double>> {
    final /* synthetic */ MachineSafety $safety;
    final /* synthetic */ Function2<Double, Double, Pair<Double, Double>> $transform;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MotionPlan$Companion$build$17$1(Function2<? super Double, ? super Double, Pair<Double, Double>> function2, MachineSafety machineSafety) {
        super(2, Intrinsics.Kotlin.class, "target", "build$target(Lkotlin/jvm/functions/Function2;Lcom/example/xie/workbench/machine/MachineSafety;DD)Lkotlin/Pair;", 0);
        this.$transform = function2;
        this.$safety = machineSafety;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Pair<? extends Double, ? extends Double> invoke(Double d, Double d2) {
        return invoke(d.doubleValue(), d2.doubleValue());
    }

    public final Pair<Double, Double> invoke(double d, double d2) {
        Pair<Double, Double> build$target;
        build$target = MotionPlan.Companion.build$target(this.$transform, this.$safety, d, d2);
        return build$target;
    }
}
