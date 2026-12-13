package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MachineConnectionState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$confirmRetainedConnection$1", m455f = "MachineConnectionState.kt", m456i = {}, m457l = {370, 372}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class MachineConnectionState$confirmRetainedConnection$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ UsbPortInfo $port;
    final /* synthetic */ GrblReadGateway $reader;
    final /* synthetic */ int $session;
    int label;
    final /* synthetic */ MachineConnectionState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MachineConnectionState$confirmRetainedConnection$1(MachineConnectionState machineConnectionState, GrblReadGateway grblReadGateway, int i, UsbPortInfo usbPortInfo, Continuation<? super MachineConnectionState$confirmRetainedConnection$1> continuation) {
        super(2, continuation);
        this.this$0 = machineConnectionState;
        this.$reader = grblReadGateway;
        this.$session = i;
        this.$port = usbPortInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MachineConnectionState$confirmRetainedConnection$1(this.this$0, this.$reader, this.$session, this.$port, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MachineConnectionState$confirmRetainedConnection$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x011a, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
    
        if (r8 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0114, code lost:
    
        if (r8 == r0) goto L33;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MachineConnectionState$confirmRetainedConnection$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final String invokeSuspend$lambda$0(MachineConnectionState machineConnectionState) {
        GrblStatus status = machineConnectionState.getStatus();
        return "返回前台，机器状态已确认：" + (status != null ? status.getRaw() : null);
    }

    static final String invokeSuspend$lambda$1(Exception exc, GrblReadGateway grblReadGateway) {
        return "返回前台确认失败：" + exc.getMessage() + "；" + GrblReadGateway.diagnosticSnapshot$default(grblReadGateway, 0, 1, null);
    }
}
