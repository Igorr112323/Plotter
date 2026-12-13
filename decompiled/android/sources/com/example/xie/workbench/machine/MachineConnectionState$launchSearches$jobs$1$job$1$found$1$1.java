package com.example.xie.workbench.machine;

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

/* compiled from: MachineConnectionState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$launchSearches$jobs$1$job$1$found$1$1", m455f = "MachineConnectionState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class MachineConnectionState$launchSearches$jobs$1$job$1$found$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<UsbPortInfo> $discovered;
    final /* synthetic */ int $session;
    final /* synthetic */ DeviceTransport $transport;
    int label;
    final /* synthetic */ MachineConnectionState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MachineConnectionState$launchSearches$jobs$1$job$1$found$1$1(int i, MachineConnectionState machineConnectionState, DeviceTransport deviceTransport, List<UsbPortInfo> list, Continuation<? super MachineConnectionState$launchSearches$jobs$1$job$1$found$1$1> continuation) {
        super(2, continuation);
        this.$session = i;
        this.this$0 = machineConnectionState;
        this.$transport = deviceTransport;
        this.$discovered = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MachineConnectionState$launchSearches$jobs$1$job$1$found$1$1(this.$session, this.this$0, this.$transport, this.$discovered, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MachineConnectionState$launchSearches$jobs$1$job$1$found$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int i2 = this.$session;
        i = this.this$0.searchGeneration;
        if (i2 == i && this.this$0.getSearchingTransports().contains(this.$transport)) {
            this.this$0.replacePorts(this.$transport, this.$discovered);
        }
        return Unit.INSTANCE;
    }
}
