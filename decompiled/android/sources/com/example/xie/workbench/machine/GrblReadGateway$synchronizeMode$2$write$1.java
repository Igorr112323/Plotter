package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, m457l = {699, 699}, m458m = "synchronizeMode$lambda$103$write", m459n = {"this$0", "$stillCurrent", "command", "$laser", "scale", "this$0", "$stillCurrent", "command", "$laser", "scale"}, m460s = {"L$0", "L$1", "L$2", "Z$0", "Z$1", "L$0", "L$1", "L$2", "Z$0", "Z$1"})
/* loaded from: classes2.dex */
final class GrblReadGateway$synchronizeMode$2$write$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;

    GrblReadGateway$synchronizeMode$2$write$1(Continuation<? super GrblReadGateway$synchronizeMode$2$write$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object synchronizeMode$lambda$103$write;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        synchronizeMode$lambda$103$write = GrblReadGateway.synchronizeMode$lambda$103$write(null, null, false, null, false, this);
        return synchronizeMode$lambda$103$write;
    }
}
