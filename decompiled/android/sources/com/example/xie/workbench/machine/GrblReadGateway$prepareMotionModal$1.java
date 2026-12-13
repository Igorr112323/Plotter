package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.opencv.videoio.Videoio;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5}, m457l = {1468, 500, 514, Videoio.CAP_PROP_XI_LENS_FOCUS_DISTANCE, Videoio.CAP_PROP_XI_LENS_FEATURE_SELECTOR, 519}, m458m = "prepareMotionModal", m459n = {"stillCurrent", "stoppedParent", "observed", "$this$withLock_u24default$iv", "synchronize", "$i$f$withLock", "stillCurrent", "stoppedParent", "observed", "$this$withLock_u24default$iv", "synchronize", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$prepareMotionModal$3", "generation", "stillCurrent", "stoppedParent", "observed", "$this$withLock_u24default$iv", "initial", "commands", "command", "synchronize", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$prepareMotionModal$3", "generation", "stillCurrent", "stoppedParent", "observed", "$this$withLock_u24default$iv", "initial", "commands", "command", "synchronize", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$prepareMotionModal$3", "generation", "stillCurrent", "stoppedParent", "observed", "$this$withLock_u24default$iv", "initial", "commands", "synchronize", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$prepareMotionModal$3", "generation", "stillCurrent", "stoppedParent", "observed", "$this$withLock_u24default$iv", "initial", "commands", "verified", "synchronize", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$prepareMotionModal$3", "generation"}, m460s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "Z$0", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "Z$0", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "I$0", "I$1", "J$0"})
/* loaded from: classes2.dex */
final class GrblReadGateway$prepareMotionModal$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$prepareMotionModal$1(GrblReadGateway grblReadGateway, Continuation<? super GrblReadGateway$prepareMotionModal$1> continuation) {
        super(continuation);
        this.this$0 = grblReadGateway;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.prepareMotionModal(false, null, null, null, this);
    }
}
