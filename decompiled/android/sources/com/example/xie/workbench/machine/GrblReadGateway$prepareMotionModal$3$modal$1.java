package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.opencv.videoio.Videoio;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0}, m457l = {Videoio.CAP_PROP_XI_TRG_SELECTOR}, m458m = "prepareMotionModal$lambda$55$modal", m459n = {"this$0", "$stillCurrent", "$observed", "generation"}, m460s = {"L$0", "L$1", "L$2", "J$0"})
/* loaded from: classes2.dex */
final class GrblReadGateway$prepareMotionModal$3$modal$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    GrblReadGateway$prepareMotionModal$3$modal$1(Continuation<? super GrblReadGateway$prepareMotionModal$3$modal$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object prepareMotionModal$lambda$55$modal;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        prepareMotionModal$lambda$55$modal = GrblReadGateway.prepareMotionModal$lambda$55$modal(null, null, 0L, null, this);
        return prepareMotionModal$lambda$55$modal;
    }
}
