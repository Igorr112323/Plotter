package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, m457l = {855, 861, 863}, m458m = "reconcileBufferedCompletion", m459n = {"active", "generation", "missing", "timeoutMs", "timeout", "active", "replies", "completion", "generation", "missing", "timeoutMs", "timeout", "index", "$i$a$-repeat-GrblReadGateway$reconcileBufferedCompletion$6", "active", "replies", "completion", "generation", "missing", "timeoutMs", "timeout", "index", "$i$a$-repeat-GrblReadGateway$reconcileBufferedCompletion$6"}, m460s = {"L$0", "J$0", "I$0", "J$1", "J$2", "L$0", "L$1", "L$2", "J$0", "I$0", "J$1", "J$2", "I$3", "I$4", "L$0", "L$1", "L$2", "J$0", "I$0", "J$1", "J$2", "I$3", "I$4"})
/* loaded from: classes2.dex */
final class GrblReadGateway$reconcileBufferedCompletion$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    long J$0;
    long J$1;
    long J$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$reconcileBufferedCompletion$1(GrblReadGateway grblReadGateway, Continuation<? super GrblReadGateway$reconcileBufferedCompletion$1> continuation) {
        super(continuation);
        this.this$0 = grblReadGateway;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object reconcileBufferedCompletion;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        reconcileBufferedCompletion = this.this$0.reconcileBufferedCompletion(null, 0L, 0, 0L, this);
        return reconcileBufferedCompletion;
    }
}
