package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 1, 1, 1, 1}, m457l = {1468, 1262}, m458m = "freshStopStatus", m459n = {"$this$withLock_u24default$iv", "timeoutMs", "$i$f$withLock", "$this$withLock_u24default$iv", "timeoutMs", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$freshStopStatus$2"}, m460s = {"L$0", "J$0", "I$0", "L$0", "J$0", "I$0", "I$1"})
/* loaded from: classes2.dex */
final class GrblReadGateway$freshStopStatus$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$freshStopStatus$1(GrblReadGateway grblReadGateway, Continuation<? super GrblReadGateway$freshStopStatus$1> continuation) {
        super(continuation);
        this.this$0 = grblReadGateway;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object freshStopStatus;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        freshStopStatus = this.this$0.freshStopStatus(0L, this);
        return freshStopStatus;
    }
}
