package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MachineConnectionState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/machine/SerialBytes;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$connectPort$1$serial$1", m455f = "MachineConnectionState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class MachineConnectionState$connectPort$1$serial$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SerialBytes>, Object> {
    final /* synthetic */ UsbPortInfo $port;
    final /* synthetic */ int $session;
    int label;
    final /* synthetic */ MachineConnectionState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MachineConnectionState$connectPort$1$serial$1(MachineConnectionState machineConnectionState, UsbPortInfo usbPortInfo, int i, Continuation<? super MachineConnectionState$connectPort$1$serial$1> continuation) {
        super(2, continuation);
        this.this$0 = machineConnectionState;
        this.$port = usbPortInfo;
        this.$session = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MachineConnectionState$connectPort$1$serial$1(this.this$0, this.$port, this.$session, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SerialBytes> continuation) {
        return ((MachineConnectionState$connectPort$1$serial$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    static final boolean invokeSuspend$lambda$0(int i, MachineConnectionState machineConnectionState) {
        int i2;
        i2 = machineConnectionState.generation;
        return i == i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UsbBackend usbBackend;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        usbBackend = this.this$0.backend;
        UsbPortInfo usbPortInfo = this.$port;
        final int i = this.$session;
        final MachineConnectionState machineConnectionState = this.this$0;
        return usbBackend.open(usbPortInfo, new Function0() { // from class: com.example.xie.workbench.machine.MachineConnectionState$connectPort$1$serial$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(MachineConnectionState$connectPort$1$serial$1.invokeSuspend$lambda$0(i, machineConnectionState));
            }
        });
    }
}
