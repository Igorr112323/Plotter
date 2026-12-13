package com.example.xie.workbench.machine;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.SystemClock;
import androidx.compose.runtime.SnapshotStateKt;
import com.example.xie.WorkbenchSession;
import com.example.xie.workbench.localization.UiLanguage;
import com.example.xie.workbench.localization.UiRuntime;
import com.example.xie.workbench.machine.BluetoothConnectionService;
import com.example.xie.workbench.machine.BluetoothConnectionService$onStartCommand$1;
import com.example.xie.workbench.machine.MotionController;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: BluetoothConnectionService.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.BluetoothConnectionService$onStartCommand$1", m455f = "BluetoothConnectionService.kt", m456i = {0, 0, 0}, m457l = {63}, m458m = "invokeSuspend", m459n = {"previousPhase", "previousLanguage", "lastUpdate"}, m460s = {"L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
final class BluetoothConnectionService$onStartCommand$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $key;
    final /* synthetic */ MachineConnectionState $machine;
    final /* synthetic */ NotificationManager $notifications;
    final /* synthetic */ WorkbenchSession $session;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BluetoothConnectionService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BluetoothConnectionService$onStartCommand$1(WorkbenchSession workbenchSession, BluetoothConnectionService bluetoothConnectionService, MachineConnectionState machineConnectionState, String str, NotificationManager notificationManager, Continuation<? super BluetoothConnectionService$onStartCommand$1> continuation) {
        super(2, continuation);
        this.$session = workbenchSession;
        this.this$0 = bluetoothConnectionService;
        this.$machine = machineConnectionState;
        this.$key = str;
        this.$notifications = notificationManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BluetoothConnectionService$onStartCommand$1(this.$session, this.this$0, this.$machine, this.$key, this.$notifications, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BluetoothConnectionService$onStartCommand$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r13v6, types: [T, com.example.xie.workbench.localization.UiLanguage] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = UiRuntime.INSTANCE.getLanguage();
                Ref.LongRef longRef = new Ref.LongRef();
                final MachineConnectionState machineConnectionState = this.$machine;
                final WorkbenchSession workbenchSession = this.$session;
                this.L$0 = SpillingKt.nullOutSpilledVariable(objectRef);
                this.L$1 = SpillingKt.nullOutSpilledVariable(objectRef2);
                this.L$2 = SpillingKt.nullOutSpilledVariable(longRef);
                this.label = 1;
                Object collect = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.example.xie.workbench.machine.BluetoothConnectionService$onStartCommand$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BluetoothConnectionService$onStartCommand$1.invokeSuspend$lambda$0(MachineConnectionState.this, workbenchSession);
                    }
                }).collect(new C13622(this.$key, this.this$0, this.$machine, objectRef, objectRef2, longRef, this.$notifications, this.$session), this);
                this = collect;
                if (collect == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this = this;
            }
        } catch (Exception e) {
            if (e instanceof CancellationException) {
                throw e;
            }
            this.$session.getState().getSessionLog().recordDiagnostic$app("设备异常", new Function0() { // from class: com.example.xie.workbench.machine.BluetoothConnectionService$onStartCommand$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BluetoothConnectionService$onStartCommand$1.invokeSuspend$lambda$1(e);
                }
            });
            this.this$0.release();
            this.this$0.stopForeground(1);
            this.this$0.stopSelf();
        }
        return Unit.INSTANCE;
    }

    static final BluetoothConnectionService.ConnectionObservation invokeSuspend$lambda$0(MachineConnectionState machineConnectionState, WorkbenchSession workbenchSession) {
        MotionController motion = machineConnectionState.getMotion();
        return new BluetoothConnectionService.ConnectionObservation(machineConnectionState.getConnectionIdentity$app(), motion != null ? motion.getPhase() : null, motion != null ? WritingTaskNotification.INSTANCE.progress(motion) : 0, motion != null && motion.getCanKeepRunningInBackground$app(), workbenchSession.getServiceActive(), UiRuntime.INSTANCE.getLanguage());
    }

    /* compiled from: BluetoothConnectionService.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    /* renamed from: com.example.xie.workbench.machine.BluetoothConnectionService$onStartCommand$1$2 */
    static final class C13622<T> implements FlowCollector {
        final /* synthetic */ String $key;
        final /* synthetic */ Ref.LongRef $lastUpdate;
        final /* synthetic */ MachineConnectionState $machine;
        final /* synthetic */ NotificationManager $notifications;
        final /* synthetic */ Ref.ObjectRef<UiLanguage> $previousLanguage;
        final /* synthetic */ Ref.ObjectRef<MotionController.Phase> $previousPhase;
        final /* synthetic */ WorkbenchSession $session;
        final /* synthetic */ BluetoothConnectionService this$0;

        C13622(String str, BluetoothConnectionService bluetoothConnectionService, MachineConnectionState machineConnectionState, Ref.ObjectRef<MotionController.Phase> objectRef, Ref.ObjectRef<UiLanguage> objectRef2, Ref.LongRef longRef, NotificationManager notificationManager, WorkbenchSession workbenchSession) {
            this.$key = str;
            this.this$0 = bluetoothConnectionService;
            this.$machine = machineConnectionState;
            this.$previousPhase = objectRef;
            this.$previousLanguage = objectRef2;
            this.$lastUpdate = longRef;
            this.$notifications = notificationManager;
            this.$session = workbenchSession;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((BluetoothConnectionService.ConnectionObservation) obj, (Continuation<? super Unit>) continuation);
        }

        public final Object emit(BluetoothConnectionService.ConnectionObservation connectionObservation, Continuation<? super Unit> continuation) {
            WritingCpuLease writingCpuLease;
            Notification idleNotification;
            WritingCpuLease writingCpuLease2;
            CoroutineScope coroutineScope;
            if (!Intrinsics.areEqual(connectionObservation.getKey(), this.$key)) {
                this.this$0.release();
                this.this$0.stopForeground(1);
                this.this$0.stopSelf();
                return Unit.INSTANCE;
            }
            final MotionController motion = this.$machine.getMotion();
            boolean z = connectionObservation.getActive() && connectionObservation.getPhase() != MotionController.Phase.READY;
            if (!z || connectionObservation.getExplicitService()) {
                writingCpuLease = this.this$0.cpuLease;
                if (writingCpuLease != null) {
                    writingCpuLease.close();
                }
                this.this$0.cpuLease = null;
            } else {
                writingCpuLease2 = this.this$0.cpuLease;
                if (writingCpuLease2 == null) {
                    BluetoothConnectionService bluetoothConnectionService = this.this$0;
                    BluetoothConnectionService bluetoothConnectionService2 = this.this$0;
                    BluetoothConnectionService bluetoothConnectionService3 = bluetoothConnectionService2;
                    coroutineScope = bluetoothConnectionService2.scope;
                    final MachineConnectionState machineConnectionState = this.$machine;
                    final String str = this.$key;
                    Function0 function0 = new Function0() { // from class: com.example.xie.workbench.machine.BluetoothConnectionService$onStartCommand$1$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(BluetoothConnectionService$onStartCommand$1.C13622.emit$lambda$0(MachineConnectionState.this, str, motion));
                        }
                    };
                    final WorkbenchSession workbenchSession = this.$session;
                    final BluetoothConnectionService bluetoothConnectionService4 = this.this$0;
                    bluetoothConnectionService.cpuLease = new WritingCpuLease(bluetoothConnectionService3, coroutineScope, function0, new Function1() { // from class: com.example.xie.workbench.machine.BluetoothConnectionService$onStartCommand$1$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BluetoothConnectionService$onStartCommand$1.C13622.emit$lambda$2(WorkbenchSession.this, bluetoothConnectionService4, (Exception) obj);
                        }
                    });
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (connectionObservation.getPhase() != this.$previousPhase.element || connectionObservation.getLanguage() != this.$previousLanguage.element || elapsedRealtime - this.$lastUpdate.element >= 500) {
                if (connectionObservation.getLanguage() != this.$previousLanguage.element) {
                    this.$notifications.createNotificationChannel(new NotificationChannel(BluetoothConnectionService.CHANNEL, UiRuntime.INSTANCE.text("蓝牙连接"), 2));
                }
                final String activeJobId$app = motion != null ? motion.getActiveJobId$app() : null;
                if (!z || activeJobId$app == null) {
                    idleNotification = this.this$0.idleNotification();
                } else {
                    WritingTaskNotification writingTaskNotification = WritingTaskNotification.INSTANCE;
                    final BluetoothConnectionService bluetoothConnectionService5 = this.this$0;
                    final WorkbenchSession workbenchSession2 = this.$session;
                    final String str2 = this.$key;
                    idleNotification = WritingTaskNotification.build$default(writingTaskNotification, bluetoothConnectionService5, BluetoothConnectionService.CHANNEL, motion, false, new Function1() { // from class: com.example.xie.workbench.machine.BluetoothConnectionService$onStartCommand$1$2$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BluetoothConnectionService$onStartCommand$1.C13622.emit$lambda$3(BluetoothConnectionService.this, workbenchSession2, str2, activeJobId$app, (String) obj);
                        }
                    }, 8, null);
                }
                this.$notifications.notify(BluetoothConnectionService.NOTIFICATION_ID, idleNotification);
                this.$previousPhase.element = (T) connectionObservation.getPhase();
                this.$previousLanguage.element = (T) connectionObservation.getLanguage();
                this.$lastUpdate.element = elapsedRealtime;
            }
            return Unit.INSTANCE;
        }

        static final boolean emit$lambda$0(MachineConnectionState machineConnectionState, String str, MotionController motionController) {
            return Intrinsics.areEqual(machineConnectionState.getConnectionIdentity$app(), str) && motionController != null && motionController.getCanKeepRunningInBackground$app();
        }

        static final Unit emit$lambda$2(WorkbenchSession workbenchSession, BluetoothConnectionService bluetoothConnectionService, final Exception e) {
            Intrinsics.checkNotNullParameter(e, "e");
            workbenchSession.getState().getSessionLog().recordDiagnostic$app("后台运行异常", new Function0() { // from class: com.example.xie.workbench.machine.BluetoothConnectionService$onStartCommand$1$2$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BluetoothConnectionService$onStartCommand$1.C13622.emit$lambda$2$lambda$1(e);
                }
            });
            bluetoothConnectionService.release();
            bluetoothConnectionService.stopForeground(1);
            bluetoothConnectionService.stopSelf();
            return Unit.INSTANCE;
        }

        static final String emit$lambda$2$lambda$1(Exception exc) {
            return "无法保持书写运行：" + exc.getMessage();
        }

        static final Intent emit$lambda$3(BluetoothConnectionService bluetoothConnectionService, WorkbenchSession workbenchSession, String str, String str2, String action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return BluetoothConnectionService.INSTANCE.actionIntent$app(bluetoothConnectionService, workbenchSession.getId(), str, str2, action);
        }
    }

    static final String invokeSuspend$lambda$1(Exception exc) {
        return "蓝牙保持服务异常：" + exc.getMessage();
    }
}
