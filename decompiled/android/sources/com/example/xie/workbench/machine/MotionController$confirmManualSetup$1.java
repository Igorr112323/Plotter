package com.example.xie.workbench.machine;

import com.example.xie.workbench.machine.MotionController;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.bouncycastle.asn1.BERTags;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$confirmManualSetup$1", m455f = "MotionController.kt", m456i = {0}, m457l = {BERTags.FLAGS}, m458m = "invokeSuspend", m459n = {"$this$launch"}, m460s = {"L$0"})
/* loaded from: classes2.dex */
final class MotionController$confirmManualSetup$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $connection;
    final /* synthetic */ MachineFrame $initial;
    final /* synthetic */ MotionRequest $request;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$confirmManualSetup$1(MotionController motionController, String str, MachineFrame machineFrame, MotionRequest motionRequest, Continuation<? super MotionController$confirmManualSetup$1> continuation) {
        super(2, continuation);
        this.this$0 = motionController;
        this.$connection = str;
        this.$initial = machineFrame;
        this.$request = motionRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MotionController$confirmManualSetup$1 motionController$confirmManualSetup$1 = new MotionController$confirmManualSetup$1(this.this$0, this.$connection, this.$initial, this.$request, continuation);
        motionController$confirmManualSetup$1.L$0 = obj;
        return motionController$confirmManualSetup$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MotionController$confirmManualSetup$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MotionController.Endpoint endpoint;
        boolean z;
        GrblReadGateway grblReadGateway;
        Object preflight$default;
        MotionController.Endpoint endpoint2;
        boolean z2;
        MotionSettings motionSettings;
        Function0 function0;
        MotionController.Endpoint endpoint3;
        Function0 function02;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                endpoint = this.this$0.endpoint;
                if (Intrinsics.areEqual(endpoint.getConnectionKey(), this.$connection)) {
                    z = this.this$0.invalidated;
                    if (!z) {
                        MotionController motionController = this.this$0;
                        grblReadGateway = motionController.reader;
                        if (grblReadGateway == null) {
                            throw new IllegalStateException("设备连接失效".toString());
                        }
                        this.L$0 = coroutineScope;
                        this.label = 1;
                        preflight$default = MotionController.preflight$default(motionController, grblReadGateway, null, false, false, null, false, false, null, this, 254, null);
                        if (preflight$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                throw new IllegalStateException("Check failed.");
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            preflight$default = obj;
        } catch (Exception e) {
            if (!(e instanceof CancellationException)) {
                MotionController motionController2 = this.this$0;
                String message = e.getMessage();
                if (message == null) {
                    message = "启用失败";
                }
                motionController2.failBeforeSend(message, e instanceof IOException);
            } else {
                throw e;
            }
        }
        if (!MachineFrame.unchanged$default(this.$initial, (MachineFrame) preflight$default, 0.0d, 2, null)) {
            throw new IllegalStateException("确认期间笔位改变，请重新启用并检查空间".toString());
        }
        CoroutineScopeKt.ensureActive(coroutineScope);
        endpoint2 = this.this$0.endpoint;
        if (Intrinsics.areEqual(endpoint2.getConnectionKey(), this.$connection)) {
            z2 = this.this$0.invalidated;
            if (!z2) {
                motionSettings = this.this$0.pendingManualSettings;
                if (motionSettings != null) {
                    function0 = this.this$0.speedSettings;
                    if (function0 != null) {
                        function02 = this.this$0.speedSettings;
                        if (!Intrinsics.areEqual(function02.invoke(), motionSettings)) {
                            throw new IllegalStateException("速度设置已改变，请重新启用手动控制".toString());
                        }
                    }
                    this.this$0.setManualSession(ManualMotionSession.INSTANCE.fromConfirmedReference(this.$initial, this.$connection, motionSettings));
                    this.this$0.setConfiguredSafety(null);
                    this.this$0.resetStages();
                    this.this$0.setPhase(MotionController.Phase.IDLE);
                    this.this$0.reader = null;
                    endpoint3 = this.this$0.endpoint;
                    endpoint3.release();
                    this.this$0.setMessage("小步手动已启用，方向速度" + MotionPlan.INSTANCE.format(motionSettings.getTravelFeed()) + "mm/min；落笔到Z=" + MotionPlan.INSTANCE.format(motionSettings.getPenDown()) + "mm，抬笔回到启用时高度。");
                    this.this$0.pendingManualFrame = null;
                    this.this$0.pendingManualConnection = null;
                    this.this$0.setPendingManualRequest(null);
                    MotionRequest motionRequest = this.$request;
                    if (motionRequest != null) {
                        MotionController.prepare$app$default(this.this$0, motionRequest, null, null, 6, null);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalArgumentException("Required value was null.".toString());
            }
        }
        throw new IllegalStateException("Check failed.");
    }
}
