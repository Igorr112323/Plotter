package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6}, m457l = {1468, 740, 741, 752, 753, 755, 759}, m458m = "boardSettingsTransaction", m459n = {"original", "edited", "stillCurrent", "$this$withLock_u24default$iv", "$i$f$withLock", "original", "edited", "stillCurrent", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$boardSettingsTransaction$2", "original", "edited", "stillCurrent", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$boardSettingsTransaction$2", "original", "edited", "stillCurrent", "$this$withLock_u24default$iv", "fresh", "before", "now", "changes", "id", "value", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$boardSettingsTransaction$2", "original", "edited", "stillCurrent", "$this$withLock_u24default$iv", "fresh", "before", "now", "changes", "id", "value", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$boardSettingsTransaction$2", "original", "edited", "stillCurrent", "$this$withLock_u24default$iv", "fresh", "before", "now", "changes", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$boardSettingsTransaction$2", "original", "edited", "stillCurrent", "$this$withLock_u24default$iv", "fresh", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$boardSettingsTransaction$2"}, m460s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1"})
/* loaded from: classes2.dex */
final class GrblReadGateway$boardSettingsTransaction$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$boardSettingsTransaction$1(GrblReadGateway grblReadGateway, Continuation<? super GrblReadGateway$boardSettingsTransaction$1> continuation) {
        super(continuation);
        this.this$0 = grblReadGateway;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object boardSettingsTransaction;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        boardSettingsTransaction = this.this$0.boardSettingsTransaction(null, null, null, this);
        return boardSettingsTransaction;
    }
}
