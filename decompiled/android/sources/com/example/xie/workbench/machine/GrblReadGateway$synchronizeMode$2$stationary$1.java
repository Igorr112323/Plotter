package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0}, m457l = {695}, m458m = "synchronizeMode$lambda$103$stationary$98", m459n = {"$stillCurrent", "this$0", "$laser"}, m460s = {"L$0", "L$1", "Z$0"})
/* loaded from: classes2.dex */
final class GrblReadGateway$synchronizeMode$2$stationary$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;

    GrblReadGateway$synchronizeMode$2$stationary$1(Continuation<? super GrblReadGateway$synchronizeMode$2$stationary$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object synchronizeMode$lambda$103$stationary$98;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        synchronizeMode$lambda$103$stationary$98 = GrblReadGateway.synchronizeMode$lambda$103$stationary$98(null, null, false, this);
        return synchronizeMode$lambda$103$stationary$98;
    }
}
