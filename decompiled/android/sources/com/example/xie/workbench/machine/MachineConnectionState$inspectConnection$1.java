package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.opencv.videoio.Videoio;

/* compiled from: MachineConnectionState.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState", m455f = "MachineConnectionState.kt", m456i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, m457l = {394, Videoio.CAP_PROP_XI_TRG_SOFTWARE, Videoio.CAP_PROP_XI_GPI_SELECTOR, Videoio.CAP_PROP_XI_GPO_SELECTOR, Videoio.CAP_PROP_XI_AE_MAX_LIMIT}, m458m = "inspectConnection", m459n = {"reader", "session", "reader", "initial", "fresh", "session", "reader", "initial", "fresh", "session", "reader", "initial", "fresh", "settings", "session", "reader", "initial", "fresh", "e", "session"}, m460s = {"L$0", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"})
/* loaded from: classes2.dex */
final class MachineConnectionState$inspectConnection$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MachineConnectionState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MachineConnectionState$inspectConnection$1(MachineConnectionState machineConnectionState, Continuation<? super MachineConnectionState$inspectConnection$1> continuation) {
        super(continuation);
        this.this$0 = machineConnectionState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object inspectConnection;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        inspectConnection = this.this$0.inspectConnection(null, 0, this);
        return inspectConnection;
    }
}
