package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8}, m457l = {1468, 1383, 1385, 1401, 1401, 1402, 1403, 1406, 1406}, m458m = "recoverStoppedResetAlarm", m459n = {"parent", "stillCurrent", "$this$withLock_u24default$iv", "$i$f$withLock", "parent", "stillCurrent", "$this$withLock_u24default$iv", "original", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$recoverStoppedResetAlarm$2", "generation", "parent", "stillCurrent", "$this$withLock_u24default$iv", "original", "firmware", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$recoverStoppedResetAlarm$2", "generation", "parent", "stillCurrent", "$this$withLock_u24default$iv", "original", "firmware", "settings", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$recoverStoppedResetAlarm$2", "generation", "parent", "stillCurrent", "$this$withLock_u24default$iv", "original", "firmware", "settings", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$recoverStoppedResetAlarm$2", "generation", "parent", "stillCurrent", "$this$withLock_u24default$iv", "original", "firmware", "settings", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$recoverStoppedResetAlarm$2", "generation", "parent", "stillCurrent", "$this$withLock_u24default$iv", "original", "firmware", "settings", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$recoverStoppedResetAlarm$2", "generation", "parent", "stillCurrent", "$this$withLock_u24default$iv", "original", "firmware", "settings", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$recoverStoppedResetAlarm$2", "generation", "it", "$i$a$-repeat-GrblReadGateway$recoverStoppedResetAlarm$2$8", "parent", "stillCurrent", "$this$withLock_u24default$iv", "original", "firmware", "settings", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$recoverStoppedResetAlarm$2", "generation", "it", "$i$a$-repeat-GrblReadGateway$recoverStoppedResetAlarm$2$8"}, m460s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "I$4", "I$5"})
/* loaded from: classes2.dex */
final class GrblReadGateway$recoverStoppedResetAlarm$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$recoverStoppedResetAlarm$1(GrblReadGateway grblReadGateway, Continuation<? super GrblReadGateway$recoverStoppedResetAlarm$1> continuation) {
        super(continuation);
        this.this$0 = grblReadGateway;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.recoverStoppedResetAlarm(null, null, this);
    }
}
