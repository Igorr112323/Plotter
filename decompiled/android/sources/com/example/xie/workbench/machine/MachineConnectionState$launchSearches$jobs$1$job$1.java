package com.example.xie.workbench.machine;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MachineConnectionState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$launchSearches$jobs$1$job$1", m455f = "MachineConnectionState.kt", m456i = {}, m457l = {287}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class MachineConnectionState$launchSearches$jobs$1$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $session;
    final /* synthetic */ DeviceTransport $transport;
    int label;
    final /* synthetic */ MachineConnectionState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MachineConnectionState$launchSearches$jobs$1$job$1(MachineConnectionState machineConnectionState, DeviceTransport deviceTransport, int i, Continuation<? super MachineConnectionState$launchSearches$jobs$1$job$1> continuation) {
        super(2, continuation);
        this.this$0 = machineConnectionState;
        this.$transport = deviceTransport;
        this.$session = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MachineConnectionState$launchSearches$jobs$1$job$1(this.this$0, this.$transport, this.$session, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MachineConnectionState$launchSearches$jobs$1$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x01a1, code lost:
    
        if (r10.this$0.getSearchingTransports().isEmpty() != false) goto L52;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MachineConnectionState$launchSearches$jobs$1$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final Unit invokeSuspend$lambda$0(MachineConnectionState machineConnectionState, int i, DeviceTransport deviceTransport, List list) {
        CoroutineScope coroutineScope;
        coroutineScope = machineConnectionState.scope;
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new MachineConnectionState$launchSearches$jobs$1$job$1$found$1$1(i, machineConnectionState, deviceTransport, list, null), 3, null);
        return Unit.INSTANCE;
    }
}
