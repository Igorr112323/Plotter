package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: MachineConnectionState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$enableMotion$3", m455f = "MachineConnectionState.kt", m456i = {}, m457l = {59}, m458m = "acquire", m459n = {}, m460s = {})
final class MachineConnectionState$enableMotion$3$acquire$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MachineConnectionState$enableMotion$3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MachineConnectionState$enableMotion$3$acquire$1(MachineConnectionState$enableMotion$3 machineConnectionState$enableMotion$3, Continuation<? super MachineConnectionState$enableMotion$3$acquire$1> continuation) {
        super(continuation);
        this.this$0 = machineConnectionState$enableMotion$3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.acquire(this);
    }
}
