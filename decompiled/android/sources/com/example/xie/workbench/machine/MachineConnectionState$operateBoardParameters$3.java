package com.example.xie.workbench.machine;

import java.util.List;
import java.util.Map;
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
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$operateBoardParameters$3", m455f = "MachineConnectionState.kt", m456i = {0, 1, 1, 2, 2}, m457l = {201, 206, 206}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", "current", "$this$launch", "current"}, m460s = {"L$0", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes2.dex */
final class MachineConnectionState$operateBoardParameters$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<Integer, String> $edited;
    final /* synthetic */ List<BoardParameter> $original;
    final /* synthetic */ GrblReadGateway $reader;
    final /* synthetic */ int $session;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MachineConnectionState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MachineConnectionState$operateBoardParameters$3(MachineConnectionState machineConnectionState, GrblReadGateway grblReadGateway, Map<Integer, String> map, List<BoardParameter> list, int i, Continuation<? super MachineConnectionState$operateBoardParameters$3> continuation) {
        super(2, continuation);
        this.this$0 = machineConnectionState;
        this.$reader = grblReadGateway;
        this.$edited = map;
        this.$original = list;
        this.$session = i;
    }

    static final String invokeSuspend$lambda$3(String str) {
        return str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MachineConnectionState$operateBoardParameters$3 machineConnectionState$operateBoardParameters$3 = new MachineConnectionState$operateBoardParameters$3(this.this$0, this.$reader, this.$edited, this.$original, this.$session, continuation);
        machineConnectionState$operateBoardParameters$3.L$0 = obj;
        return machineConnectionState$operateBoardParameters$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MachineConnectionState$operateBoardParameters$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x01e6, code lost:
    
        if (r12.this$0.getConnected() != false) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00d2 A[Catch: all -> 0x003b, Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:8:0x0021, B:9:0x00c1, B:10:0x00c3, B:12:0x00d2, B:14:0x00dd, B:15:0x00f8, B:17:0x0103, B:27:0x013b, B:28:0x0142, B:32:0x0032, B:33:0x00ab, B:34:0x0037, B:35:0x005a, B:37:0x0076, B:39:0x0086, B:41:0x008e, B:42:0x0094, B:45:0x009a, B:50:0x00ae, B:53:0x0143, B:54:0x014f, B:56:0x0044, B:58:0x004c), top: B:2:0x0015, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x013b A[Catch: all -> 0x003b, Exception -> 0x003e, TRY_ENTER, TryCatch #0 {Exception -> 0x003e, blocks: (B:8:0x0021, B:9:0x00c1, B:10:0x00c3, B:12:0x00d2, B:14:0x00dd, B:15:0x00f8, B:17:0x0103, B:27:0x013b, B:28:0x0142, B:32:0x0032, B:33:0x00ab, B:34:0x0037, B:35:0x005a, B:37:0x0076, B:39:0x0086, B:41:0x008e, B:42:0x0094, B:45:0x009a, B:50:0x00ae, B:53:0x0143, B:54:0x014f, B:56:0x0044, B:58:0x004c), top: B:2:0x0015, outer: #1 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MachineConnectionState$operateBoardParameters$3.invokeSuspend(java.lang.Object):java.lang.Object");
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
