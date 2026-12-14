package com.example.xie.workbench.machine;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MachineConnectionState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$1$1", m455f = "MachineConnectionState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class MachineConnectionState$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $id;
    int label;
    final /* synthetic */ MachineConnectionState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MachineConnectionState$1$1(MachineConnectionState machineConnectionState, int i, Continuation<? super MachineConnectionState$1$1> continuation) {
        super(2, continuation);
        this.this$0 = machineConnectionState;
        this.$id = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MachineConnectionState$1$1(this.this$0, this.$id, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MachineConnectionState$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UsbPortInfo selected;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        UsbPortInfo selected2 = this.this$0.getSelected();
        if ((selected2 != null ? selected2.getTransport() : null) == DeviceTransport.USB && (selected = this.this$0.getSelected()) != null && selected.getDeviceId() == this.$id) {
            this.this$0.disconnect("USB已拔出：连接失效，坐标与许可已作废，不自动重连或续写");
        }
        MachineConnectionState machineConnectionState = this.this$0;
        List<UsbPortInfo> ports = machineConnectionState.getPorts();
        int i = this.$id;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : ports) {
            UsbPortInfo usbPortInfo = (UsbPortInfo) obj2;
            if (usbPortInfo.getTransport() != DeviceTransport.USB || usbPortInfo.getDeviceId() != i) {
                arrayList.add(obj2);
            }
        }
        machineConnectionState.setPorts(arrayList);
        return Unit.INSTANCE;
    }
}
