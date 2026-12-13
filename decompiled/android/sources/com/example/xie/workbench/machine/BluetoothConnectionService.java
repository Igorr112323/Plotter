package com.example.xie.workbench.machine;

import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.IBinder;
import android.os.SystemClock;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.core.app.NotificationCompat;
import com.example.xie.C1825R;
import com.example.xie.MainActivity;
import com.example.xie.WorkbenchApplication;
import com.example.xie.WorkbenchSession;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.localization.UiLanguage;
import com.example.xie.workbench.localization.UiRuntime;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: BluetoothConnectionService.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\"\u0010\u0016\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\u0012\u0010\u001f\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010!\u001a\u00020\u001dH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006$"}, m444d2 = {"Lcom/example/xie/workbench/machine/BluetoothConnectionService;", "Landroid/app/Service;", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "owner", "Lcom/example/xie/WorkbenchSession;", "connectionKey", "", "observer", "Lkotlinx/coroutines/Job;", "cpuLease", "Lcom/example/xie/workbench/machine/WritingCpuLease;", "wakeLockHeld", "", "getWakeLockHeld$app", "()Z", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "", "flags", "startId", "idleNotification", "Landroid/app/Notification;", "handleAction", "", "release", "onTaskRemoved", "rootIntent", "onDestroy", "ConnectionObservation", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class BluetoothConnectionService extends Service {
    private static final String ACTION_KEEP = "com.example.xie.bluetooth.KEEP";
    public static final String CHANNEL = "bluetooth_connection";
    private static final String EXTRA_CONNECTION = "connection";
    private static final String EXTRA_JOB = "job";
    private static final String EXTRA_SESSION = "session";
    public static final int NOTIFICATION_ID = 2102;
    private String connectionKey;
    private WritingCpuLease cpuLease;
    private Job observer;
    private WorkbenchSession owner;
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    public final boolean getWakeLockHeld$app() {
        WritingCpuLease writingCpuLease = this.cpuLease;
        return writingCpuLease != null && writingCpuLease.getHeld();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        WorkbenchState state;
        if (!Intrinsics.areEqual(intent != null ? intent.getAction() : null, ACTION_KEEP)) {
            handleAction(intent);
            if (this.owner == null) {
                stopSelf();
            }
            return 2;
        }
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.example.xie.WorkbenchApplication");
        WorkbenchSession current = ((WorkbenchApplication) application).getSessions().getCurrent();
        String stringExtra = intent != null ? intent.getStringExtra(EXTRA_CONNECTION) : null;
        MachineConnectionState machine = (current == null || (state = current.getState()) == null) ? null : state.getMachine();
        if (current != null) {
            if (Intrinsics.areEqual(current.getId(), intent != null ? intent.getStringExtra(EXTRA_SESSION) : null) && stringExtra != null) {
                if (Intrinsics.areEqual(machine != null ? machine.getConnectionIdentity$app() : null, stringExtra)) {
                    if (this.owner == current && Intrinsics.areEqual(this.connectionKey, stringExtra)) {
                        return 2;
                    }
                    release();
                    try {
                        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
                        notificationManager.createNotificationChannel(new NotificationChannel(CHANNEL, UiRuntime.INSTANCE.text("蓝牙连接"), 2));
                        startForeground(NOTIFICATION_ID, idleNotification(), 16);
                        if (!current.acceptBluetoothConnection$app(stringExtra)) {
                            stopForeground(1);
                            stopSelf();
                            return 2;
                        }
                        this.owner = current;
                        this.connectionKey = stringExtra;
                        try {
                            this.observer = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C20941(current, this, machine, stringExtra, notificationManager, null), 3, null);
                        } catch (Exception e) {
                            e = e;
                            this = this;
                            final Exception exc = e;
                            current.getState().getSessionLog().recordDiagnostic$app("设备异常", new Function0() { // from class: com.example.xie.workbench.machine.BluetoothConnectionService$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BluetoothConnectionService.onStartCommand$lambda$0(exc);
                                }
                            });
                            this.release();
                            this.stopForeground(1);
                            this.stopSelf();
                        }
                        return 2;
                    } catch (Exception e2) {
                        e = e2;
                    }
                }
            }
        }
        if (this.owner == null) {
            stopSelf();
        }
        return 2;
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.BluetoothConnectionService$onStartCommand$1 */
    /* JADX INFO: compiled from: BluetoothConnectionService.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.BluetoothConnectionService$onStartCommand$1", m455f = "BluetoothConnectionService.kt", m456i = {0, 0, 0}, m457l = {63}, m458m = "invokeSuspend", m459n = {"previousPhase", "previousLanguage", "lastUpdate"}, m460s = {"L$0", "L$1", "L$2"})
    static final class C20941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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
        C20941(WorkbenchSession workbenchSession, BluetoothConnectionService bluetoothConnectionService, MachineConnectionState machineConnectionState, String str, NotificationManager notificationManager, Continuation<? super C20941> continuation) {
            super(2, continuation);
            this.$session = workbenchSession;
            this.this$0 = bluetoothConnectionService;
            this.$machine = machineConnectionState;
            this.$key = str;
            this.$notifications = notificationManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C20941(this.$session, this.this$0, this.$machine, this.$key, this.$notifications, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20941) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v8 */
        /* JADX WARN: Type inference failed for: r13v6, types: [T, com.example.xie.workbench.localization.UiLanguage] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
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
                    Object objCollect = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.example.xie.workbench.machine.BluetoothConnectionService$onStartCommand$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BluetoothConnectionService.C20941.invokeSuspend$lambda$0(machineConnectionState, workbenchSession);
                        }
                    }).collect(new AnonymousClass2(this.$key, this.this$0, this.$machine, objectRef, objectRef2, longRef, this.$notifications, this.$session), this);
                    this = objCollect;
                    if (objCollect == coroutine_suspended) {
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
                        return BluetoothConnectionService.C20941.invokeSuspend$lambda$1(e);
                    }
                });
                this.this$0.release();
                this.this$0.stopForeground(1);
                this.this$0.stopSelf();
            }
            return Unit.INSTANCE;
        }

        static final ConnectionObservation invokeSuspend$lambda$0(MachineConnectionState machineConnectionState, WorkbenchSession workbenchSession) {
            MotionController motion = machineConnectionState.getMotion();
            return new ConnectionObservation(machineConnectionState.getConnectionIdentity$app(), motion != null ? motion.getPhase() : null, motion != null ? WritingTaskNotification.INSTANCE.progress(motion) : 0, motion != null && motion.getCanKeepRunningInBackground$app(), workbenchSession.getServiceActive(), UiRuntime.INSTANCE.getLanguage());
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.BluetoothConnectionService$onStartCommand$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: BluetoothConnectionService.kt */
        @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        static final class AnonymousClass2<T> implements FlowCollector {
            final /* synthetic */ String $key;
            final /* synthetic */ Ref.LongRef $lastUpdate;
            final /* synthetic */ MachineConnectionState $machine;
            final /* synthetic */ NotificationManager $notifications;
            final /* synthetic */ Ref.ObjectRef<UiLanguage> $previousLanguage;
            final /* synthetic */ Ref.ObjectRef<MotionController.Phase> $previousPhase;
            final /* synthetic */ WorkbenchSession $session;
            final /* synthetic */ BluetoothConnectionService this$0;

            AnonymousClass2(String str, BluetoothConnectionService bluetoothConnectionService, MachineConnectionState machineConnectionState, Ref.ObjectRef<MotionController.Phase> objectRef, Ref.ObjectRef<UiLanguage> objectRef2, Ref.LongRef longRef, NotificationManager notificationManager, WorkbenchSession workbenchSession) {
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
                return emit((ConnectionObservation) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(ConnectionObservation connectionObservation, Continuation<? super Unit> continuation) {
                Notification notificationIdleNotification;
                if (!Intrinsics.areEqual(connectionObservation.getKey(), this.$key)) {
                    this.this$0.release();
                    this.this$0.stopForeground(1);
                    this.this$0.stopSelf();
                    return Unit.INSTANCE;
                }
                final MotionController motion = this.$machine.getMotion();
                boolean z = connectionObservation.getActive() && connectionObservation.getPhase() != MotionController.Phase.READY;
                if (!z || connectionObservation.getExplicitService()) {
                    WritingCpuLease writingCpuLease = this.this$0.cpuLease;
                    if (writingCpuLease != null) {
                        writingCpuLease.close();
                    }
                    this.this$0.cpuLease = null;
                } else if (this.this$0.cpuLease == null) {
                    BluetoothConnectionService bluetoothConnectionService = this.this$0;
                    BluetoothConnectionService bluetoothConnectionService2 = this.this$0;
                    BluetoothConnectionService bluetoothConnectionService3 = bluetoothConnectionService2;
                    CoroutineScope coroutineScope = bluetoothConnectionService2.scope;
                    final MachineConnectionState machineConnectionState = this.$machine;
                    final String str = this.$key;
                    Function0 function0 = new Function0() { // from class: com.example.xie.workbench.machine.BluetoothConnectionService$onStartCommand$1$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(BluetoothConnectionService.C20941.AnonymousClass2.emit$lambda$0(machineConnectionState, str, motion));
                        }
                    };
                    final WorkbenchSession workbenchSession = this.$session;
                    final BluetoothConnectionService bluetoothConnectionService4 = this.this$0;
                    bluetoothConnectionService.cpuLease = new WritingCpuLease(bluetoothConnectionService3, coroutineScope, function0, new Function1() { // from class: com.example.xie.workbench.machine.BluetoothConnectionService$onStartCommand$1$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BluetoothConnectionService.C20941.AnonymousClass2.emit$lambda$2(workbenchSession, bluetoothConnectionService4, (Exception) obj);
                        }
                    });
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (connectionObservation.getPhase() != this.$previousPhase.element || connectionObservation.getLanguage() != this.$previousLanguage.element || jElapsedRealtime - this.$lastUpdate.element >= 500) {
                    if (connectionObservation.getLanguage() != this.$previousLanguage.element) {
                        this.$notifications.createNotificationChannel(new NotificationChannel(BluetoothConnectionService.CHANNEL, UiRuntime.INSTANCE.text("蓝牙连接"), 2));
                    }
                    final String activeJobId$app = motion != null ? motion.getActiveJobId$app() : null;
                    if (!z || activeJobId$app == null) {
                        notificationIdleNotification = this.this$0.idleNotification();
                    } else {
                        WritingTaskNotification writingTaskNotification = WritingTaskNotification.INSTANCE;
                        final BluetoothConnectionService bluetoothConnectionService5 = this.this$0;
                        final WorkbenchSession workbenchSession2 = this.$session;
                        final String str2 = this.$key;
                        notificationIdleNotification = WritingTaskNotification.build$default(writingTaskNotification, bluetoothConnectionService5, BluetoothConnectionService.CHANNEL, motion, false, new Function1() { // from class: com.example.xie.workbench.machine.BluetoothConnectionService$onStartCommand$1$2$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BluetoothConnectionService.C20941.AnonymousClass2.emit$lambda$3(bluetoothConnectionService5, workbenchSession2, str2, activeJobId$app, (String) obj);
                            }
                        }, 8, null);
                    }
                    this.$notifications.notify(BluetoothConnectionService.NOTIFICATION_ID, notificationIdleNotification);
                    this.$previousPhase.element = (T) connectionObservation.getPhase();
                    this.$previousLanguage.element = (T) connectionObservation.getLanguage();
                    this.$lastUpdate.element = jElapsedRealtime;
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
                        return BluetoothConnectionService.C20941.AnonymousClass2.emit$lambda$2$lambda$1(e);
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

    static final String onStartCommand$lambda$0(Exception exc) {
        return "蓝牙保持服务失败：" + exc.getMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: BluetoothConnectionService.kt */
    @Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0082\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003JI\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0007HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006%"}, m444d2 = {"Lcom/example/xie/workbench/machine/BluetoothConnectionService$ConnectionObservation;", "", "key", "", "phase", "Lcom/example/xie/workbench/machine/MotionController$Phase;", NotificationCompat.CATEGORY_PROGRESS, "", "active", "", "explicitService", "language", "Lcom/example/xie/workbench/localization/UiLanguage;", "<init>", "(Ljava/lang/String;Lcom/example/xie/workbench/machine/MotionController$Phase;IZZLcom/example/xie/workbench/localization/UiLanguage;)V", "getKey", "()Ljava/lang/String;", "getPhase", "()Lcom/example/xie/workbench/machine/MotionController$Phase;", "getProgress", "()I", "getActive", "()Z", "getExplicitService", "getLanguage", "()Lcom/example/xie/workbench/localization/UiLanguage;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    static final /* data */ class ConnectionObservation {
        private final boolean active;
        private final boolean explicitService;
        private final String key;
        private final UiLanguage language;
        private final MotionController.Phase phase;
        private final int progress;

        public static /* synthetic */ ConnectionObservation copy$default(ConnectionObservation connectionObservation, String str, MotionController.Phase phase, int i, boolean z, boolean z2, UiLanguage uiLanguage, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = connectionObservation.key;
            }
            if ((i2 & 2) != 0) {
                phase = connectionObservation.phase;
            }
            if ((i2 & 4) != 0) {
                i = connectionObservation.progress;
            }
            if ((i2 & 8) != 0) {
                z = connectionObservation.active;
            }
            if ((i2 & 16) != 0) {
                z2 = connectionObservation.explicitService;
            }
            if ((i2 & 32) != 0) {
                uiLanguage = connectionObservation.language;
            }
            boolean z3 = z2;
            UiLanguage uiLanguage2 = uiLanguage;
            return connectionObservation.copy(str, phase, i, z, z3, uiLanguage2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MotionController.Phase getPhase() {
            return this.phase;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getProgress() {
            return this.progress;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getActive() {
            return this.active;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getExplicitService() {
            return this.explicitService;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final UiLanguage getLanguage() {
            return this.language;
        }

        public final ConnectionObservation copy(String key, MotionController.Phase phase, int progress, boolean active, boolean explicitService, UiLanguage language) {
            Intrinsics.checkNotNullParameter(language, "language");
            return new ConnectionObservation(key, phase, progress, active, explicitService, language);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConnectionObservation)) {
                return false;
            }
            ConnectionObservation connectionObservation = (ConnectionObservation) other;
            return Intrinsics.areEqual(this.key, connectionObservation.key) && this.phase == connectionObservation.phase && this.progress == connectionObservation.progress && this.active == connectionObservation.active && this.explicitService == connectionObservation.explicitService && this.language == connectionObservation.language;
        }

        public int hashCode() {
            String str = this.key;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            MotionController.Phase phase = this.phase;
            return ((((((((iHashCode + (phase != null ? phase.hashCode() : 0)) * 31) + Integer.hashCode(this.progress)) * 31) + Boolean.hashCode(this.active)) * 31) + Boolean.hashCode(this.explicitService)) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "ConnectionObservation(key=" + this.key + ", phase=" + this.phase + ", progress=" + this.progress + ", active=" + this.active + ", explicitService=" + this.explicitService + ", language=" + this.language + ")";
        }

        public ConnectionObservation(String str, MotionController.Phase phase, int i, boolean z, boolean z2, UiLanguage language) {
            Intrinsics.checkNotNullParameter(language, "language");
            this.key = str;
            this.phase = phase;
            this.progress = i;
            this.active = z;
            this.explicitService = z2;
            this.language = language;
        }

        public final String getKey() {
            return this.key;
        }

        public final MotionController.Phase getPhase() {
            return this.phase;
        }

        public final int getProgress() {
            return this.progress;
        }

        public final boolean getActive() {
            return this.active;
        }

        public final boolean getExplicitService() {
            return this.explicitService;
        }

        public final UiLanguage getLanguage() {
            return this.language;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Notification idleNotification() {
        BluetoothConnectionService bluetoothConnectionService = this;
        Notification notificationBuild = new Notification.Builder(bluetoothConnectionService, CHANNEL).setSmallIcon(C1825R.drawable.lucide_pen_line).setContentTitle(UiRuntime.INSTANCE.text("蓝牙已连接")).setContentText(UiRuntime.INSTANCE.text("点击返回软件")).setContentIntent(PendingIntent.getActivity(bluetoothConnectionService, 0, new Intent(bluetoothConnectionService, (Class<?>) MainActivity.class).addFlags(603979776), 201326592)).setOngoing(true).setOnlyAlertOnce(true).setCategory(NotificationCompat.CATEGORY_SERVICE).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    private final void handleAction(Intent intent) {
        MachineConnectionState machine;
        MotionController motion;
        String action;
        WorkbenchSession workbenchSession = this.owner;
        if (workbenchSession == null || (machine = workbenchSession.getState().getMachine()) == null || (motion = machine.getMotion()) == null) {
            return;
        }
        if (Intrinsics.areEqual(intent != null ? intent.getStringExtra(EXTRA_SESSION) : null, workbenchSession.getId()) && Intrinsics.areEqual(intent.getStringExtra(EXTRA_CONNECTION), this.connectionKey) && Intrinsics.areEqual(machine.getConnectionIdentity$app(), this.connectionKey) && Intrinsics.areEqual(intent.getStringExtra(EXTRA_JOB), motion.getActiveJobId$app()) && (action = intent.getAction()) != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == -105921607) {
                if (action.equals(WritingBackgroundService.ACTION_PAUSE) && motion.getCanPause()) {
                    motion.pause();
                    return;
                }
                return;
            }
            if (iHashCode == 273785279) {
                if (action.equals(WritingBackgroundService.ACTION_STOP) && motion.getCanStop()) {
                    motion.stopWriting();
                    return;
                }
                return;
            }
            if (iHashCode == 1072292522 && action.equals(WritingBackgroundService.ACTION_RESUME) && motion.getCanResume()) {
                motion.resume();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void release() {
        Job job = this.observer;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.observer = null;
        WritingCpuLease writingCpuLease = this.cpuLease;
        if (writingCpuLease != null) {
            writingCpuLease.close();
        }
        this.cpuLease = null;
        WorkbenchSession workbenchSession = this.owner;
        String str = this.connectionKey;
        this.owner = null;
        this.connectionKey = null;
        if (workbenchSession == null || str == null) {
            return;
        }
        workbenchSession.releaseBluetoothConnection$app(str);
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent rootIntent) {
        MotionController motion;
        WorkbenchState state;
        WorkbenchSession workbenchSession = this.owner;
        MachineConnectionState machine = (workbenchSession == null || (state = workbenchSession.getState()) == null) ? null : state.getMachine();
        if (machine != null) {
            machine.disconnect("APP已退出，蓝牙连接已断开");
        }
        if (machine == null || (motion = machine.getMotion()) == null || !motion.getExecuting$app()) {
            release();
            stopForeground(1);
            stopSelf();
        }
        super.onTaskRemoved(rootIntent);
    }

    /* JADX INFO: compiled from: BluetoothConnectionService.kt */
    @Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0012J5\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m444d2 = {"Lcom/example/xie/workbench/machine/BluetoothConnectionService$Companion;", "", "<init>", "()V", "CHANNEL", "", "NOTIFICATION_ID", "", "ACTION_KEEP", "EXTRA_SESSION", "EXTRA_CONNECTION", "EXTRA_JOB", "startIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", BluetoothConnectionService.EXTRA_SESSION, "key", "startIntent$app", "actionIntent", BluetoothConnectionService.EXTRA_JOB, "action", "actionIntent$app", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Intent startIntent$app(Context context, String session, String key) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(key, "key");
            Intent intentPutExtra = new Intent(context, (Class<?>) BluetoothConnectionService.class).setAction(BluetoothConnectionService.ACTION_KEEP).putExtra(BluetoothConnectionService.EXTRA_SESSION, session).putExtra(BluetoothConnectionService.EXTRA_CONNECTION, key);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }

        public final Intent actionIntent$app(Context context, String session, String key, String job, String action) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(job, "job");
            Intrinsics.checkNotNullParameter(action, "action");
            Intent intentPutExtra = new Intent(context, (Class<?>) BluetoothConnectionService.class).setAction(action).setData(Uri.parse("xie-bluetooth://" + session + "/" + key + "/" + job + "/" + StringsKt.substringAfterLast$default(action, '.', (String) null, 2, (Object) null))).putExtra(BluetoothConnectionService.EXTRA_SESSION, session).putExtra(BluetoothConnectionService.EXTRA_CONNECTION, key).putExtra(BluetoothConnectionService.EXTRA_JOB, job);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        release();
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        super.onDestroy();
    }
}
