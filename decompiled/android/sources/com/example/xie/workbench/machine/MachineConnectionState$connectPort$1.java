package com.example.xie.workbench.machine;

import com.example.xie.workbench.SessionLog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.opencv.videoio.Videoio;

/* compiled from: MachineConnectionState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$connectPort$1", m455f = "MachineConnectionState.kt", m456i = {0, 1, 2, 3, 4, 4, 4, 5, 5}, m457l = {Videoio.CAP_PROP_XI_DECIMATION_PATTERN, Videoio.CAP_PROP_XI_IMAGE_DATA_FORMAT, 446, 453, Videoio.CAP_PROP_XI_LIMIT_BANDWIDTH, Videoio.CAP_PROP_XI_CHIP_TEMP}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", "$this$launch", "$this$launch", "$this$launch", "serial", "reader", "$this$launch", "e"}, m460s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$1", "L$2", "L$0", "L$1"})
/* loaded from: classes2.dex */
final class MachineConnectionState$connectPort$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ UsbPortInfo $port;
    final /* synthetic */ int $session;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ MachineConnectionState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MachineConnectionState$connectPort$1(MachineConnectionState machineConnectionState, UsbPortInfo usbPortInfo, int i, Continuation<? super MachineConnectionState$connectPort$1> continuation) {
        super(2, continuation);
        this.this$0 = machineConnectionState;
        this.$port = usbPortInfo;
        this.$session = i;
    }

    static final String invokeSuspend$lambda$4$lambda$3(String str) {
        return str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MachineConnectionState$connectPort$1 machineConnectionState$connectPort$1 = new MachineConnectionState$connectPort$1(this.this$0, this.$port, this.$session, continuation);
        machineConnectionState$connectPort$1.L$0 = obj;
        return machineConnectionState$connectPort$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MachineConnectionState$connectPort$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x0300, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.example.xie.workbench.machine.MachineConnectionState$connectPort$1.C13796(r11.this$0, null), r11) == r1) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0327, code lost:
    
        if (r11 != null) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0329, code lost:
    
        r11.finishInterruptedTasks$app();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0246, code lost:
    
        if (r11 != null) goto L107;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0199 A[Catch: all -> 0x0043, Exception -> 0x0046, TRY_LEAVE, TryCatch #1 {Exception -> 0x0046, blocks: (B:17:0x002c, B:18:0x018f, B:20:0x0199, B:27:0x01c5, B:29:0x01d8, B:30:0x01dd, B:32:0x01e5, B:33:0x0206, B:35:0x020e, B:36:0x021b, B:41:0x0031, B:42:0x0140, B:46:0x0036, B:47:0x0108, B:48:0x0112, B:51:0x003b, B:52:0x00a0, B:54:0x00a8, B:57:0x00b3, B:58:0x00b9, B:60:0x00cb, B:62:0x00e0, B:63:0x00e9, B:66:0x003f, B:67:0x0063, B:69:0x006b, B:72:0x007d, B:73:0x0080, B:75:0x0081, B:79:0x004c), top: B:2:0x0010, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01c5 A[Catch: all -> 0x0043, Exception -> 0x0046, TRY_ENTER, TryCatch #1 {Exception -> 0x0046, blocks: (B:17:0x002c, B:18:0x018f, B:20:0x0199, B:27:0x01c5, B:29:0x01d8, B:30:0x01dd, B:32:0x01e5, B:33:0x0206, B:35:0x020e, B:36:0x021b, B:41:0x0031, B:42:0x0140, B:46:0x0036, B:47:0x0108, B:48:0x0112, B:51:0x003b, B:52:0x00a0, B:54:0x00a8, B:57:0x00b3, B:58:0x00b9, B:60:0x00cb, B:62:0x00e0, B:63:0x00e9, B:66:0x003f, B:67:0x0063, B:69:0x006b, B:72:0x007d, B:73:0x0080, B:75:0x0081, B:79:0x004c), top: B:2:0x0010, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a8 A[Catch: all -> 0x0043, Exception -> 0x0046, TRY_LEAVE, TryCatch #1 {Exception -> 0x0046, blocks: (B:17:0x002c, B:18:0x018f, B:20:0x0199, B:27:0x01c5, B:29:0x01d8, B:30:0x01dd, B:32:0x01e5, B:33:0x0206, B:35:0x020e, B:36:0x021b, B:41:0x0031, B:42:0x0140, B:46:0x0036, B:47:0x0108, B:48:0x0112, B:51:0x003b, B:52:0x00a0, B:54:0x00a8, B:57:0x00b3, B:58:0x00b9, B:60:0x00cb, B:62:0x00e0, B:63:0x00e9, B:66:0x003f, B:67:0x0063, B:69:0x006b, B:72:0x007d, B:73:0x0080, B:75:0x0081, B:79:0x004c), top: B:2:0x0010, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x006b A[Catch: all -> 0x0043, Exception -> 0x0046, TryCatch #1 {Exception -> 0x0046, blocks: (B:17:0x002c, B:18:0x018f, B:20:0x0199, B:27:0x01c5, B:29:0x01d8, B:30:0x01dd, B:32:0x01e5, B:33:0x0206, B:35:0x020e, B:36:0x021b, B:41:0x0031, B:42:0x0140, B:46:0x0036, B:47:0x0108, B:48:0x0112, B:51:0x003b, B:52:0x00a0, B:54:0x00a8, B:57:0x00b3, B:58:0x00b9, B:60:0x00cb, B:62:0x00e0, B:63:0x00e9, B:66:0x003f, B:67:0x0063, B:69:0x006b, B:72:0x007d, B:73:0x0080, B:75:0x0081, B:79:0x004c), top: B:2:0x0010, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0081 A[Catch: all -> 0x0043, Exception -> 0x0046, TryCatch #1 {Exception -> 0x0046, blocks: (B:17:0x002c, B:18:0x018f, B:20:0x0199, B:27:0x01c5, B:29:0x01d8, B:30:0x01dd, B:32:0x01e5, B:33:0x0206, B:35:0x020e, B:36:0x021b, B:41:0x0031, B:42:0x0140, B:46:0x0036, B:47:0x0108, B:48:0x0112, B:51:0x003b, B:52:0x00a0, B:54:0x00a8, B:57:0x00b3, B:58:0x00b9, B:60:0x00cb, B:62:0x00e0, B:63:0x00e9, B:66:0x003f, B:67:0x0063, B:69:0x006b, B:72:0x007d, B:73:0x0080, B:75:0x0081, B:79:0x004c), top: B:2:0x0010, outer: #0 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 876
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MachineConnectionState$connectPort$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final Unit invokeSuspend$lambda$0(MachineConnectionState machineConnectionState) {
        SessionLog sessionLog;
        machineConnectionState.setAwaitingBluetoothPairing(true);
        machineConnectionState.setMessage("请在系统提示中完成蓝牙配对");
        sessionLog = machineConnectionState.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("蓝牙配对", "等待用户确认系统配对");
        }
        return Unit.INSTANCE;
    }

    /* compiled from: MachineConnectionState.kt */
    @Metadata(m443d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", "", "it"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$connectPort$1$2", m455f = "MachineConnectionState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.machine.MachineConnectionState$connectPort$1$2 */
    static final class C13782 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
        /* synthetic */ boolean Z$0;
        int label;

        C13782(Continuation<? super C13782> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13782 c13782 = new C13782(continuation);
            c13782.Z$0 = ((Boolean) obj).booleanValue();
            return c13782;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
            return ((C13782) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(z);
        }
    }

    static final Long invokeSuspend$lambda$1(MachineConnectionState machineConnectionState) {
        SessionLog sessionLog;
        sessionLog = machineConnectionState.sessionLog;
        if (sessionLog != null) {
            return sessionLog.activeDiagnosticSession$app();
        }
        return null;
    }

    static final Unit invokeSuspend$lambda$2(MachineConnectionState machineConnectionState, UsbPortInfo usbPortInfo, boolean z, String str) {
        SessionLog sessionLog;
        sessionLog = machineConnectionState.sessionLog;
        if (sessionLog != null) {
            sessionLog.recordWire(z, str, usbPortInfo.getTransport().getLabel());
        }
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$4(MachineConnectionState machineConnectionState, final String str) {
        SessionLog sessionLog;
        sessionLog = machineConnectionState.sessionLog;
        if (sessionLog != null) {
            sessionLog.recordDiagnostic$app("暂停核对", new Function0() { // from class: com.example.xie.workbench.machine.MachineConnectionState$connectPort$1$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MachineConnectionState$connectPort$1.invokeSuspend$lambda$4$lambda$3(str);
                }
            });
        }
        return Unit.INSTANCE;
    }

    static final String invokeSuspend$lambda$5(GrblReadGateway grblReadGateway, MachineConnectionState machineConnectionState) {
        String label = grblReadGateway.getDialect().getLabel();
        GrblStatus status = machineConnectionState.getStatus();
        return "协议=" + label + "，状态=" + (status != null ? status.getState() : null) + "，固件=" + CollectionsKt.joinToString$default(machineConnectionState.getFirmware(), null, null, null, 0, null, null, 63, null) + "，" + grblReadGateway.getStatusUnitDescription();
    }

    /* compiled from: MachineConnectionState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$connectPort$1$6", m455f = "MachineConnectionState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.machine.MachineConnectionState$connectPort$1$6 */
    static final class C13796 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ MachineConnectionState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13796(MachineConnectionState machineConnectionState, Continuation<? super C13796> continuation) {
            super(2, continuation);
            this.this$0 = machineConnectionState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13796(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13796) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            usbBackend.closePort();
            return Unit.INSTANCE;
        }
    }

    static final String invokeSuspend$lambda$6(Exception exc, MachineConnectionState machineConnectionState) {
        GrblReadGateway grblReadGateway;
        String message = exc.getMessage();
        grblReadGateway = machineConnectionState.gateway;
        return "连接失败：" + message + "；" + (grblReadGateway != null ? GrblReadGateway.diagnosticSnapshot$default(grblReadGateway, 0, 1, null) : null);
    }
}
