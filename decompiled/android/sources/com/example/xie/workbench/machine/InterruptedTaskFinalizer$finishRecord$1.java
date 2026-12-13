package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: InterruptedTaskFinalizer.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.InterruptedTaskFinalizer", m455f = "InterruptedTaskFinalizer.kt", m456i = {0, 0, 1, 1}, m457l = {55, 56}, m458m = "finishRecord", m459n = {"record", "stillCurrent", "record", "stillCurrent"}, m460s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes2.dex */
final class InterruptedTaskFinalizer$finishRecord$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InterruptedTaskFinalizer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InterruptedTaskFinalizer$finishRecord$1(InterruptedTaskFinalizer interruptedTaskFinalizer, Continuation<? super InterruptedTaskFinalizer$finishRecord$1> continuation) {
        super(continuation);
        this.this$0 = interruptedTaskFinalizer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object finishRecord;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        finishRecord = this.this$0.finishRecord(null, null, this);
        return finishRecord;
    }
}
