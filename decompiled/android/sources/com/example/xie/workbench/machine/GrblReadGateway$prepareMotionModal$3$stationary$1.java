package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.opencv.videoio.Videoio;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0}, m457l = {Videoio.CAP_PROP_XI_DEBOUNCE_EN}, m458m = "prepareMotionModal$lambda$55$stationary", m459n = {"this$0", "$stillCurrent", "generation"}, m460s = {"L$0", "L$1", "J$0"})
/* loaded from: classes2.dex */
final class GrblReadGateway$prepareMotionModal$3$stationary$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    GrblReadGateway$prepareMotionModal$3$stationary$1(Continuation<? super GrblReadGateway$prepareMotionModal$3$stationary$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object prepareMotionModal$lambda$55$stationary;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        prepareMotionModal$lambda$55$stationary = GrblReadGateway.prepareMotionModal$lambda$55$stationary(null, null, 0L, this);
        return prepareMotionModal$lambda$55$stationary;
    }
}
