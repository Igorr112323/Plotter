package com.example.xie.workbench.machine;

import com.example.xie.workbench.ModePreferences;
import com.example.xie.workbench.SessionLog;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: MachineConnectionState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$applyModeSettings$1", m455f = "MachineConnectionState.kt", m456i = {0, 1, 1}, m457l = {124, 127}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", "current"}, m460s = {"L$0", "L$0", "L$1"})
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

    /* JADX WARN: Code duplicated, block: B:32:0x0093 A[Catch: all -> 0x002e, Exception -> 0x0031, TryCatch #1 {Exception -> 0x0031, blocks: (B:7:0x001e, B:30:0x0084, B:32:0x0093, B:36:0x00a4, B:38:0x00af, B:44:0x00d8, B:45:0x00df, B:11:0x002a, B:23:0x004d, B:25:0x0065, B:26:0x006b, B:18:0x0037, B:20:0x003f), top: B:68:0x0014, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x009d  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00af A[Catch: all -> 0x002e, Exception -> 0x0031, TRY_LEAVE, TryCatch #1 {Exception -> 0x0031, blocks: (B:7:0x001e, B:30:0x0084, B:32:0x0093, B:36:0x00a4, B:38:0x00af, B:44:0x00d8, B:45:0x00df, B:11:0x002a, B:23:0x004d, B:25:0x0065, B:26:0x006b, B:18:0x0037, B:20:0x003f), top: B:68:0x0014, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d8 A[Catch: all -> 0x002e, Exception -> 0x0031, TRY_ENTER, TryCatch #1 {Exception -> 0x0031, blocks: (B:7:0x001e, B:30:0x0084, B:32:0x0093, B:36:0x00a4, B:38:0x00af, B:44:0x00d8, B:45:0x00df, B:11:0x002a, B:23:0x004d, B:25:0x0065, B:26:0x006b, B:18:0x0037, B:20:0x003f), top: B:68:0x0014, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x013f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0<Boolean> function0;
        String str;
        SessionLog sessionLog;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Job job = this.this$0.poller;
                    if (job != null) {
                        this.L$0 = coroutineScope;
                        this.label = 1;
                        if (JobKt.cancelAndJoin(job, this) == coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    function0 = (Function0) this.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                CoroutineScopeKt.ensureActive(coroutineScope);
                if (function0.invoke().booleanValue()) {
                    throw new IllegalStateException("Check failed.");
                }
                MachineConnectionState machineConnectionState = this.this$0;
                if (this.$settings.getLaser()) {
                    str = "激光模式与功率刻度已同步";
                } else {
                    str = "书写模式已同步";
                }
                machineConnectionState.setModeMessage(str);
                sessionLog = this.this$0.sessionLog;
                if (sessionLog != null) {
                    String modeMessage = this.this$0.getModeMessage();
                    Intrinsics.checkNotNull(modeMessage);
                    sessionLog.record("模式同步", modeMessage);
                }
                if (this.$session == this.this$0.generation) {
                    this.this$0.setModeBusy(false);
                    this.this$0.modeJob = null;
                    if (this.this$0.getConnected()) {
                        this.this$0.startPolling(this.$reader, this.$session);
                    }
                }
                return Unit.INSTANCE;
                this.this$0.poller = null;
                final int i2 = this.$session;
                final MachineConnectionState machineConnectionState2 = this.this$0;
                final GrblReadGateway grblReadGateway = this.$reader;
                Function0<Boolean> function1 = new Function0() { // from class: com.example.xie.workbench.machine.MachineConnectionState$applyModeSettings$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(MachineConnectionState$applyModeSettings$1.invokeSuspend$lambda$0(i2, machineConnectionState2, grblReadGateway));
                    }
                };
                MotionController motion = this.this$0.getMotion();
                if (motion != null) {
                    motion.disconnected$app("工作模式更新，请重新确认笔位");
                }
                this.L$0 = coroutineScope;
                this.L$1 = function1;
                this.label = 2;
                if (this.$reader.synchronizeMode(this.$settings.getLaser(), function1, this) != coroutine_suspended) {
                    function0 = function1;
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    if (function0.invoke().booleanValue()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    MachineConnectionState machineConnectionState3 = this.this$0;
                    if (this.$settings.getLaser()) {
                        str = "激光模式与功率刻度已同步";
                    } else {
                        str = "书写模式已同步";
                    }
                    machineConnectionState3.setModeMessage(str);
                    sessionLog = this.this$0.sessionLog;
                    if (sessionLog != null) {
                        String modeMessage2 = this.this$0.getModeMessage();
                        Intrinsics.checkNotNull(modeMessage2);
                        sessionLog.record("模式同步", modeMessage2);
                    }
                    if (this.$session == this.this$0.generation) {
                        this.this$0.setModeBusy(false);
                        this.this$0.modeJob = null;
                        if (this.this$0.getConnected()) {
                            this.this$0.startPolling(this.$reader, this.$session);
                        }
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (Exception e) {
                if (!(e instanceof CancellationException)) {
                    if (this.$session == this.this$0.generation) {
                        this.this$0.setModeError(true);
                        this.this$0.setModeMessage("已保存，同步失败：" + e.getMessage());
                        SessionLog sessionLog2 = this.this$0.sessionLog;
                        if (sessionLog2 != null) {
                            sessionLog2.record("模式同步", "设备模式同步失败");
                        }
                        MachineConnectionState machineConnectionState4 = this.this$0;
                        String modeMessage3 = machineConnectionState4.getModeMessage();
                        Intrinsics.checkNotNull(modeMessage3);
                        machineConnectionState4.disconnect(modeMessage3);
                    }
                    if (this.$session == this.this$0.generation) {
                        this.this$0.setModeBusy(false);
                        this.this$0.modeJob = null;
                        if (this.this$0.getConnected()) {
                        }
                    }
                } else {
                    throw e;
                }
            }
        } catch (Throwable th) {
            if (this.$session == this.this$0.generation) {
                this.this$0.setModeBusy(false);
                this.this$0.modeJob = null;
                if (this.this$0.getConnected()) {
                    this.this$0.startPolling(this.$reader, this.$session);
                }
            }
            throw th;
        }
    }

    static final boolean invokeSuspend$lambda$0(int i, MachineConnectionState machineConnectionState, GrblReadGateway grblReadGateway) {
        return i == machineConnectionState.generation && machineConnectionState.gateway == grblReadGateway && machineConnectionState.getConnected();
    }
}
