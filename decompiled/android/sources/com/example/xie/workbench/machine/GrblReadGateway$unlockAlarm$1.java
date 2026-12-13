package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5}, m457l = {1468, 673, 676, 677, 682, 683}, m458m = "unlockAlarm", m459n = {"stillCurrent", "$this$withLock_u24default$iv", "timeoutMs", "$i$f$withLock", "stillCurrent", "$this$withLock_u24default$iv", "timeoutMs", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$unlockAlarm$2", "stillCurrent", "$this$withLock_u24default$iv", "initial", "timeoutMs", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$unlockAlarm$2", "stillCurrent", "$this$withLock_u24default$iv", "initial", "timeoutMs", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$unlockAlarm$2", "stillCurrent", "$this$withLock_u24default$iv", "initial", "before", "timeoutMs", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$unlockAlarm$2", "stillCurrent", "$this$withLock_u24default$iv", "initial", "before", "timeoutMs", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$unlockAlarm$2"}, m460s = {"L$0", "L$1", "J$0", "I$0", "L$0", "L$1", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "J$0", "I$0", "I$1"})
/* loaded from: classes2.dex */
final class GrblReadGateway$unlockAlarm$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$unlockAlarm$1(GrblReadGateway grblReadGateway, Continuation<? super GrblReadGateway$unlockAlarm$1> continuation) {
        super(continuation);
        this.this$0 = grblReadGateway;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.unlockAlarm(null, 0L, this);
    }
}
