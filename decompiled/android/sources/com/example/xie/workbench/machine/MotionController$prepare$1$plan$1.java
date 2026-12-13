package com.example.xie.workbench.machine;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MotionController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/machine/MotionPlan;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$prepare$1$plan$1", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class MotionController$prepare$1$plan$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MotionPlan>, Object> {
    final /* synthetic */ MachineSafety $configured;
    final /* synthetic */ String $connection;
    final /* synthetic */ MachineFrame $frame;
    final /* synthetic */ ManualMotionSession $manual;
    final /* synthetic */ Pair<Double, Double> $origin;
    final /* synthetic */ WritingProfile $profile;
    final /* synthetic */ MotionRequest $request;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$prepare$1$plan$1(ManualMotionSession manualMotionSession, MotionRequest motionRequest, MachineFrame machineFrame, String str, WritingProfile writingProfile, Pair<Double, Double> pair, MachineSafety machineSafety, MotionController motionController, Continuation<? super MotionController$prepare$1$plan$1> continuation) {
        super(2, continuation);
        this.$manual = manualMotionSession;
        this.$request = motionRequest;
        this.$frame = machineFrame;
        this.$connection = str;
        this.$profile = writingProfile;
        this.$origin = pair;
        this.$configured = machineSafety;
        this.this$0 = motionController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MotionController$prepare$1$plan$1 motionController$prepare$1$plan$1 = new MotionController$prepare$1$plan$1(this.$manual, this.$request, this.$frame, this.$connection, this.$profile, this.$origin, this.$configured, this.this$0, continuation);
        motionController$prepare$1$plan$1.L$0 = obj;
        return motionController$prepare$1$plan$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MotionPlan> continuation) {
        return ((MotionController$prepare$1$plan$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MachineSafety machineSafetyLimits;
        MotionPlan motionPlanPlan;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ManualMotionSession manualMotionSession = this.$manual;
        if (manualMotionSession != null && (motionPlanPlan = manualMotionSession.plan(this.$request, this.$frame, this.$connection)) != null) {
            return motionPlanPlan;
        }
        WritingProfile writingProfile = this.$profile;
        MotionRequest motionRequest = this.$request;
        MachineFrame machineFrame = this.$frame;
        Pair<Double, Double> pair = this.$origin;
        MachineSafety machineSafety = this.$configured;
        MotionController motionController = this.this$0;
        String str = this.$connection;
        if (writingProfile == null || (machineSafetyLimits = writingProfile.limits(motionRequest, machineFrame, pair)) == null) {
            Intrinsics.checkNotNull(machineSafety);
        } else {
            machineSafety = machineSafetyLimits;
        }
        Map map = motionController.diagnosticContext;
        Intrinsics.checkNotNullExpressionValue(map, "access$getDiagnosticContext$p(...)");
        map.put("任务参数", machineSafety.toString());
        return MotionPlan.INSTANCE.build(motionRequest, machineFrame, machineSafety, str);
    }
}
