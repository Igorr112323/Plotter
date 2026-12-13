package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, m457l = {1468, 873}, m458m = "sendBuffered", m459n = {"endExclusive", "onAcknowledged", "stopReturn", "$this$withLock_u24default$iv", "timeoutMs", "stopRecovery", "$i$f$withLock", "endExclusive", "onAcknowledged", "stopReturn", "$this$withLock_u24default$iv", "timeoutMs", "stopRecovery", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$sendBuffered$2"}, m460s = {"L$0", "L$1", "L$2", "L$3", "J$0", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "J$0", "Z$0", "I$0", "I$1"})
/* loaded from: classes2.dex */
final class GrblReadGateway$sendBuffered$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$sendBuffered$1(GrblReadGateway grblReadGateway, Continuation<? super GrblReadGateway$sendBuffered$1> continuation) {
        super(continuation);
        this.this$0 = grblReadGateway;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object sendBuffered;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        sendBuffered = this.this$0.sendBuffered(0L, null, false, null, null, this);
        return sendBuffered;
    }
}
