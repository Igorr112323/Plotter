package com.example.xie.workbench.machine;

import com.example.xie.workbench.ModePreferences;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MachineConnectionState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$applyModeSettings$1", m455f = "MachineConnectionState.kt", m456i = {0, 1, 1}, m457l = {124, 127}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", "current"}, m460s = {"L$0", "L$0", "L$1"})
/* loaded from: classes2.dex */
final class MachineConnectionState$applyModeSettings$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ GrblReadGateway $reader;
    final /* synthetic */ int $session;
    final /* synthetic */ ModePreferences $settings;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MachineConnectionState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MachineConnectionState$applyModeSettings$1(MachineConnectionState machineConnectionState, GrblReadGateway grblReadGateway, ModePreferences modePreferences, int i, Continuation<? super MachineConnectionState$applyModeSettings$1> continuation) {
        super(2, continuation);
        this.this$0 = machineConnectionState;
        this.$reader = grblReadGateway;
        this.$settings = modePreferences;
        this.$session = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MachineConnectionState$applyModeSettings$1 machineConnectionState$applyModeSettings$1 = new MachineConnectionState$applyModeSettings$1(this.this$0, this.$reader, this.$settings, this.$session, continuation);
        machineConnectionState$applyModeSettings$1.L$0 = obj;
        return machineConnectionState$applyModeSettings$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MachineConnectionState$applyModeSettings$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00d5, code lost:
    
        if (r11.this$0.getConnected() != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x013f, code lost:
    
        r11.this$0.startPolling(r11.$reader, r11.$session);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013d, code lost:
    
        if (r11.this$0.getConnected() != false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0093 A[Catch: all -> 0x002e, Exception -> 0x0031, TryCatch #1 {Exception -> 0x0031, blocks: (B:7:0x001e, B:8:0x0084, B:10:0x0093, B:13:0x00a4, B:15:0x00af, B:25:0x00d8, B:26:0x00df, B:29:0x002a, B:30:0x004d, B:32:0x0065, B:33:0x006b, B:38:0x0037, B:40:0x003f), top: B:2:0x0014, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d8 A[Catch: all -> 0x002e, Exception -> 0x0031, TRY_ENTER, TryCatch #1 {Exception -> 0x0031, blocks: (B:7:0x001e, B:8:0x0084, B:10:0x0093, B:13:0x00a4, B:15:0x00af, B:25:0x00d8, B:26:0x00df, B:29:0x002a, B:30:0x004d, B:32:0x0065, B:33:0x006b, B:38:0x0037, B:40:0x003f), top: B:2:0x0014, outer: #0 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MachineConnectionState$applyModeSettings$1.invokeSuspend(java.lang.Object):java.lang.Object");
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
}
