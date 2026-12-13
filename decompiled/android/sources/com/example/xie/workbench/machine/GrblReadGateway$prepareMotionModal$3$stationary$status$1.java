package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
final /* synthetic */ class GrblReadGateway$prepareMotionModal$3$stationary$status$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    final /* synthetic */ long $generation;
    final /* synthetic */ Function0<Boolean> $stillCurrent;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$prepareMotionModal$3$stationary$status$1(Function0<Boolean> function0, GrblReadGateway grblReadGateway, long j) {
        super(0, Intrinsics.Kotlin.class, "current", "prepareMotionModal$lambda$55$current(Lkotlin/jvm/functions/Function0;Lcom/example/xie/workbench/machine/GrblReadGateway;J)Z", 0);
        this.$stillCurrent = function0;
        this.this$0 = grblReadGateway;
        this.$generation = j;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean prepareMotionModal$lambda$55$current;
        prepareMotionModal$lambda$55$current = GrblReadGateway.prepareMotionModal$lambda$55$current(this.$stillCurrent, this.this$0, this.$generation);
        return Boolean.valueOf(prepareMotionModal$lambda$55$current);
    }
}
