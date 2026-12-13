package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MachineConnectionState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$unlockAlarm$1", m455f = "MachineConnectionState.kt", m456i = {0, 1, 1}, m457l = {152, 157}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", "current"}, m460s = {"L$0", "L$0", "L$1"})
/* loaded from: classes2.dex */
final class MachineConnectionState$unlockAlarm$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ GrblReadGateway $reader;
    final /* synthetic */ int $session;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MachineConnectionState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MachineConnectionState$unlockAlarm$1(MachineConnectionState machineConnectionState, GrblReadGateway grblReadGateway, int i, Continuation<? super MachineConnectionState$unlockAlarm$1> continuation) {
        super(2, continuation);
        this.this$0 = machineConnectionState;
        this.$reader = grblReadGateway;
        this.$session = i;
    }

    static final String invokeSuspend$lambda$3(String str) {
        return str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MachineConnectionState$unlockAlarm$1 machineConnectionState$unlockAlarm$1 = new MachineConnectionState$unlockAlarm$1(this.this$0, this.$reader, this.$session, continuation);
        machineConnectionState$unlockAlarm$1.L$0 = obj;
        return machineConnectionState$unlockAlarm$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MachineConnectionState$unlockAlarm$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0189, code lost:
    
        if (r19.this$0.getConnected() != false) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00b7 A[Catch: all -> 0x0033, Exception -> 0x0036, TRY_LEAVE, TryCatch #1 {Exception -> 0x0036, blocks: (B:7:0x0020, B:9:0x00a2, B:11:0x00b7, B:15:0x00c3, B:17:0x00ce, B:27:0x00fd, B:28:0x0104, B:31:0x002f, B:32:0x0052, B:34:0x006e, B:36:0x0082, B:37:0x0088, B:41:0x0105, B:42:0x0111, B:44:0x003c, B:46:0x0044), top: B:2:0x0016, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00fd A[Catch: all -> 0x0033, Exception -> 0x0036, TRY_ENTER, TryCatch #1 {Exception -> 0x0036, blocks: (B:7:0x0020, B:9:0x00a2, B:11:0x00b7, B:15:0x00c3, B:17:0x00ce, B:27:0x00fd, B:28:0x0104, B:31:0x002f, B:32:0x0052, B:34:0x006e, B:36:0x0082, B:37:0x0088, B:41:0x0105, B:42:0x0111, B:44:0x003c, B:46:0x0044), top: B:2:0x0016, outer: #0 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MachineConnectionState$unlockAlarm$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final boolean invokeSuspend$lambda$0(int i, MachineConnectionState machineConnectionState, GrblReadGateway grblReadGateway) {
        int i2;
        GrblReadGateway grblReadGateway2;
        i2 = machineConnectionState.generation;
        if (i != i2) {
            return false;
        }
        grblReadGateway2 = machineConnectionState.gateway;
        return grblReadGateway2 == grblReadGateway && machineConnectionState.getConnected();
    }

    static final Unit invokeSuspend$lambda$2(Function0 function0, MachineConnectionState machineConnectionState, GrblStatus grblStatus) {
        if (((Boolean) function0.invoke()).booleanValue()) {
            machineConnectionState.setStatus(grblStatus);
        }
        return Unit.INSTANCE;
    }
}
