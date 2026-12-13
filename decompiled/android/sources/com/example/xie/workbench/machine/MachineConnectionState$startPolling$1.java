package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.opencv.videoio.Videoio;

/* compiled from: MachineConnectionState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$startPolling$1", m455f = "MachineConnectionState.kt", m456i = {0, 1, 2, 2}, m457l = {Videoio.CAP_PROP_XI_IMAGE_IS_COLOR, Videoio.CAP_PROP_XI_CC_MATRIX_00, Videoio.CAP_PROP_XI_CC_MATRIX_10}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", "$this$launch", "fresh"}, m460s = {"L$0", "L$0", "L$0", "L$1"})
/* loaded from: classes2.dex */
final class MachineConnectionState$startPolling$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ GrblReadGateway $reader;
    final /* synthetic */ int $session;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MachineConnectionState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MachineConnectionState$startPolling$1(int i, MachineConnectionState machineConnectionState, GrblReadGateway grblReadGateway, Continuation<? super MachineConnectionState$startPolling$1> continuation) {
        super(2, continuation);
        this.$session = i;
        this.this$0 = machineConnectionState;
        this.$reader = grblReadGateway;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MachineConnectionState$startPolling$1 machineConnectionState$startPolling$1 = new MachineConnectionState$startPolling$1(this.$session, this.this$0, this.$reader, continuation);
        machineConnectionState$startPolling$1.L$0 = obj;
        return machineConnectionState$startPolling$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MachineConnectionState$startPolling$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007c, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(r7, r14) != r2) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b8, code lost:
    
        if (r15.getBusy() != true) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x014d, code lost:
    
        if (r15 == r2) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0150, code lost:
    
        if (0 == 0) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e3 A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:8:0x001b, B:9:0x0150, B:41:0x00ba, B:44:0x00d1, B:46:0x00e3, B:48:0x00f6, B:50:0x00fe, B:52:0x0110, B:54:0x0118, B:55:0x011e, B:57:0x0126, B:59:0x012e, B:61:0x0136, B:72:0x0158, B:76:0x0028), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0158 A[Catch: Exception -> 0x002d, TRY_LEAVE, TryCatch #0 {Exception -> 0x002d, blocks: (B:8:0x001b, B:9:0x0150, B:41:0x00ba, B:44:0x00d1, B:46:0x00e3, B:48:0x00f6, B:50:0x00fe, B:52:0x0110, B:54:0x0118, B:55:0x011e, B:57:0x0126, B:59:0x012e, B:61:0x0136, B:72:0x0158, B:76:0x0028), top: B:2:0x000f }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00b2 -> B:11:0x0038). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00b8 -> B:11:0x0038). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00e1 -> B:11:0x0038). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00f4 -> B:9:0x0150). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00fc -> B:9:0x0150). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x010e -> B:9:0x0150). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0124 -> B:9:0x0150). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x014d -> B:9:0x0150). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MachineConnectionState$startPolling$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final String invokeSuspend$lambda$0(Exception exc) {
        return "控制器拒绝查询，保留蓝牙连接：" + exc.getMessage();
    }
}
