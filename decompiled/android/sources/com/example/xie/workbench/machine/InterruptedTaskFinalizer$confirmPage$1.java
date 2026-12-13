package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: InterruptedTaskFinalizer.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.InterruptedTaskFinalizer", m455f = "InterruptedTaskFinalizer.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, m457l = {73, 75}, m458m = "confirmPage", m459n = {"reader", "page", "key", "stillCurrent", "reader", "page", "key", "stillCurrent", "record"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes2.dex */
final class InterruptedTaskFinalizer$confirmPage$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InterruptedTaskFinalizer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InterruptedTaskFinalizer$confirmPage$1(InterruptedTaskFinalizer interruptedTaskFinalizer, Continuation<? super InterruptedTaskFinalizer$confirmPage$1> continuation) {
        super(continuation);
        this.this$0 = interruptedTaskFinalizer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.confirmPage(null, null, null, null, this);
    }
}
