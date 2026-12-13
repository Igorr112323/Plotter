package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7}, m457l = {1468, 700, 701, 704, 705, 705, 707, 711}, m458m = "synchronizeMode", m459n = {"stillCurrent", "$this$withLock_u24default$iv", "laser", "$i$f$withLock", "stillCurrent", "$this$withLock_u24default$iv", "laser", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$synchronizeMode$2", "stillCurrent", "$this$withLock_u24default$iv", "laser", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$synchronizeMode$2", "stillCurrent", "$this$withLock_u24default$iv", "laser", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$synchronizeMode$2", "fallback", "stillCurrent", "$this$withLock_u24default$iv", "laser", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$synchronizeMode$2", "fallback", "stillCurrent", "$this$withLock_u24default$iv", "laser", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$synchronizeMode$2", "fallback", "stillCurrent", "$this$withLock_u24default$iv", "laser", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$synchronizeMode$2", "fallback", "stillCurrent", "$this$withLock_u24default$iv", "settings", "laser", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$synchronizeMode$2", "fallback"}, m460s = {"L$0", "L$1", "Z$0", "I$0", "L$0", "L$1", "Z$0", "I$0", "I$1", "L$0", "L$1", "Z$0", "I$0", "I$1", "L$0", "L$1", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "Z$0", "I$0", "I$1", "Z$1", "L$0", "L$1", "Z$0", "I$0", "I$1", "Z$1", "L$0", "L$1", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "I$2"})
/* loaded from: classes2.dex */
final class GrblReadGateway$synchronizeMode$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$synchronizeMode$1(GrblReadGateway grblReadGateway, Continuation<? super GrblReadGateway$synchronizeMode$1> continuation) {
        super(continuation);
        this.this$0 = grblReadGateway;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.synchronizeMode(false, null, this);
    }
}
