package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: GrblProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0}, m457l = {669}, m458m = "unlockAlarm$lambda$91$readStatus", m459n = {"this$0", "$stillCurrent", "$timeoutMs"}, m460s = {"L$0", "L$1", "J$0"})
final class GrblReadGateway$unlockAlarm$2$readStatus$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    GrblReadGateway$unlockAlarm$2$readStatus$1(Continuation<? super GrblReadGateway$unlockAlarm$2$readStatus$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return GrblReadGateway.unlockAlarm$lambda$91$readStatus(null, 0L, null, this);
    }
}
