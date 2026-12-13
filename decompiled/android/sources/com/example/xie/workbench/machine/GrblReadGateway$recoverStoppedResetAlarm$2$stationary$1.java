package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 0}, m457l = {1389}, m458m = "recoverStoppedResetAlarm$lambda$254$stationary$250", m459n = {"this$0", "$parent", "$stillCurrent", "generation", "allowAlarm"}, m460s = {"L$0", "L$1", "L$2", "J$0", "Z$0"})
/* loaded from: classes2.dex */
final class GrblReadGateway$recoverStoppedResetAlarm$2$stationary$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;

    GrblReadGateway$recoverStoppedResetAlarm$2$stationary$1(Continuation<? super GrblReadGateway$recoverStoppedResetAlarm$2$stationary$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object recoverStoppedResetAlarm$lambda$254$stationary$250;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        recoverStoppedResetAlarm$lambda$254$stationary$250 = GrblReadGateway.recoverStoppedResetAlarm$lambda$254$stationary$250(null, null, null, 0L, false, this);
        return recoverStoppedResetAlarm$lambda$254$stationary$250;
    }
}
