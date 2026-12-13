package com.example.xie.workbench.machine;

import com.example.xie.workbench.MachineOperationDemoKt;
import com.example.xie.workbench.SessionLog;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MachineConnectionState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$launchSearches$jobs$1$job$1", m455f = "MachineConnectionState.kt", m456i = {}, m457l = {287}, m458m = "invokeSuspend", m459n = {}, m460s = {})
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

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    UsbBackend usbBackend = this.this$0.backend;
                    final DeviceTransport deviceTransport = this.$transport;
                    final MachineConnectionState machineConnectionState = this.this$0;
                    final int i3 = this.$session;
                    this.label = 1;
                    obj = usbBackend.discover(deviceTransport, new Function1() { // from class: com.example.xie.workbench.machine.MachineConnectionState$launchSearches$jobs$1$job$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return MachineConnectionState$launchSearches$jobs$1$job$1.invokeSuspend$lambda$0(machineConnectionState, i3, deviceTransport, (List) obj2);
                        }
                    }, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                List list = (List) obj;
                if (this.$session == this.this$0.searchGeneration) {
                    this.this$0.replacePorts(this.$transport, list);
                    MachineConnectionState machineConnectionState2 = this.this$0;
                    machineConnectionState2.setSearchedTransports(SetsKt.plus(machineConnectionState2.getSearchedTransports(), this.$transport));
                    SessionLog sessionLog = this.this$0.sessionLog;
                    if (sessionLog != null) {
                        String label = this.$transport.getLabel();
                        int size = list.size();
                        List list2 = list;
                        int i4 = 0;
                        if ((list2 instanceof Collection) && list2.isEmpty()) {
                            i = 0;
                        } else {
                            Iterator it = list2.iterator();
                            i = 0;
                            while (it.hasNext()) {
                                if (((UsbPortInfo) it.next()).getSupported() && (i = i + 1) < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                        List list3 = list;
                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                            Iterator it2 = list3.iterator();
                            while (it2.hasNext()) {
                                if (StringsKt.equals(StringsKt.trim((CharSequence) ((UsbPortInfo) it2.next()).getLabel()).toString(), MachineOperationDemoKt.DemoMachineName, true) && (i4 = i4 + 1) < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                        sessionLog.record("设备搜索", label + "搜索完成，发现" + size + "个，支持连接" + i + "个，BtWriter " + i4 + "个");
                    }
                }
                if (this.$session == this.this$0.searchGeneration) {
                    MachineConnectionState machineConnectionState3 = this.this$0;
                    machineConnectionState3.setSearchingTransports(SetsKt.minus(machineConnectionState3.getSearchingTransports(), this.$transport));
                    this.this$0.searchJobs.remove(this.$transport);
                    if (this.this$0.getSearchingTransports().isEmpty()) {
                        this.this$0.setMessage("设备搜索完成");
                    }
                }
            } catch (Exception e) {
                if (e instanceof CancellationException) {
                    throw e;
                }
                if (this.$session == this.this$0.searchGeneration) {
                    MachineConnectionState machineConnectionState4 = this.this$0;
                    DeviceTransport deviceTransport2 = this.$transport;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "搜索失败，请重试";
                    }
                    machineConnectionState4.reportConnectionError(deviceTransport2, message);
                }
                if (this.$session == this.this$0.searchGeneration) {
                    MachineConnectionState machineConnectionState5 = this.this$0;
                    machineConnectionState5.setSearchingTransports(SetsKt.minus(machineConnectionState5.getSearchingTransports(), this.$transport));
                    this.this$0.searchJobs.remove(this.$transport);
                    if (this.this$0.getSearchingTransports().isEmpty()) {
                    }
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            if (this.$session == this.this$0.searchGeneration) {
                MachineConnectionState machineConnectionState6 = this.this$0;
                machineConnectionState6.setSearchingTransports(SetsKt.minus(machineConnectionState6.getSearchingTransports(), this.$transport));
                this.this$0.searchJobs.remove(this.$transport);
                if (this.this$0.getSearchingTransports().isEmpty()) {
                    this.this$0.setMessage("设备搜索完成");
                }
            }
            throw th;
        }
    }

    static final Unit invokeSuspend$lambda$0(MachineConnectionState machineConnectionState, int i, DeviceTransport deviceTransport, List list) {
        BuildersKt__Builders_commonKt.launch$default(machineConnectionState.scope, null, null, new MachineConnectionState$launchSearches$jobs$1$job$1$found$1$1(i, machineConnectionState, deviceTransport, list, null), 3, null);
        return Unit.INSTANCE;
    }
}
