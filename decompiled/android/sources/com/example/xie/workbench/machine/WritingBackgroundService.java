package com.example.xie.workbench.machine;

import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.IBinder;
import android.os.SystemClock;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.core.app.NotificationCompat;
import com.example.xie.WorkbenchApplication;
import com.example.xie.WorkbenchSession;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.localization.DeviceLanguageStore;
import com.example.xie.workbench.localization.UiLanguage;
import com.example.xie.workbench.localization.UiRuntime;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: WritingBackgroundService.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\"\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001eH\u0016J\u0010\u0010!\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0012\u0010\"\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%H\u0002J*\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\t2\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010*\u001a\u00020\u000fH\u0002J \u0010+\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\t2\u0006\u0010$\u001a\u00020%H\u0002J\b\u0010,\u001a\u00020\u0018H\u0002J\b\u0010-\u001a\u00020\u0018H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006/"}, m444d2 = {"Lcom/example/xie/workbench/machine/WritingBackgroundService;", "Landroid/app/Service;", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", WritingBackgroundService.EXTRA_SESSION, "Lcom/example/xie/WorkbenchSession;", "jobId", "", "observer", "Lkotlinx/coroutines/Job;", "cpuLease", "Lcom/example/xie/workbench/machine/WritingCpuLease;", "wakeLockHeld", "", "getWakeLockHeld$app", "()Z", "notifications", "Landroid/app/NotificationManager;", "kotlin.jvm.PlatformType", "getNotifications", "()Landroid/app/NotificationManager;", "onCreate", "", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "", "flags", "startId", "startWritingService", "handleAction", NotificationCompat.CATEGORY_PROGRESS, "motion", "Lcom/example/xie/workbench/machine/MotionController;", "notification", "Landroid/app/Notification;", "owner", "activeJob", "finished", "finishWritingService", "releaseResources", "onDestroy", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class WritingBackgroundService extends Service {
    public static final String ACTION_PAUSE = "com.example.xie.writing.PAUSE";
    public static final String ACTION_RESUME = "com.example.xie.writing.RESUME";
    public static final String ACTION_START = "com.example.xie.writing.BACKGROUND";
    public static final String ACTION_STOP = "com.example.xie.writing.STOP";
    public static final String CHANNEL = "writing_tasks";
    private static final String EXTRA_JOB = "job";
    private static final String EXTRA_REQUEST = "request";
    private static final String EXTRA_SESSION = "session";
    public static final int NOTIFICATION_ID = 2101;
    public static final long WAKE_LOCK_TIMEOUT_MS = 600000;
    private WritingCpuLease cpuLease;
    private String jobId;
    private Job observer;
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
    private WorkbenchSession session;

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

    /* JADX INFO: Access modifiers changed from: private */
    public final NotificationManager getNotifications() {
        return (NotificationManager) getSystemService(NotificationManager.class);
    }

    @Override // android.app.Service
    public void onCreate() {
        Object objM8696constructorimpl;
        super.onCreate();
        UiRuntime.INSTANCE.initialize(this);
        try {
            Result.Companion companion = Result.INSTANCE;
            WritingBackgroundService writingBackgroundService = this;
            objM8696constructorimpl = Result.m8696constructorimpl(new DeviceLanguageStore(this).load());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8703isSuccessimpl(objM8696constructorimpl)) {
            UiRuntime.INSTANCE.use((UiLanguage) objM8696constructorimpl);
        }
        getNotifications().createNotificationChannel(new NotificationChannel(CHANNEL, UiRuntime.INSTANCE.text("书写任务"), 2));
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, ACTION_START)) {
            startWritingService(intent);
            return 2;
        }
        handleAction(intent);
        return 2;
    }

    private final void startWritingService(Intent intent) {
        final MotionController motion;
        final WritingBackgroundService writingBackgroundService = this;
        Application application = writingBackgroundService.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.example.xie.WorkbenchApplication");
        final WorkbenchSession current = ((WorkbenchApplication) application).getSessions().getCurrent();
        String stringExtra = intent.getStringExtra(EXTRA_REQUEST);
        final String stringExtra2 = intent.getStringExtra(EXTRA_JOB);
        if (current == null || !Intrinsics.areEqual(current.getId(), intent.getStringExtra(EXTRA_SESSION)) || !current.matchesRequest(stringExtra, stringExtra2) || stringExtra == null || stringExtra2 == null) {
            if (Intrinsics.areEqual(current != null ? current.getId() : null, intent.getStringExtra(EXTRA_SESSION)) && current != null) {
                current.rejectBackground(stringExtra, "当前任务已结束或不能转入后台");
            }
            if (writingBackgroundService.session == null) {
                writingBackgroundService.stopSelf();
                return;
            }
            return;
        }
        if (writingBackgroundService.session != null) {
            writingBackgroundService.releaseResources();
        }
        MachineConnectionState machine = current.getState().getMachine();
        if (machine == null || (motion = machine.getMotion()) == null) {
            writingBackgroundService.stopSelf();
            return;
        }
        try {
            writingBackgroundService.startForeground(NOTIFICATION_ID, notification$default(writingBackgroundService, current, stringExtra2, motion, false, 8, null), 16);
            writingBackgroundService.cpuLease = new WritingCpuLease(writingBackgroundService, writingBackgroundService.scope, new Function0() { // from class: com.example.xie.workbench.machine.WritingBackgroundService$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(WritingBackgroundService.startWritingService$lambda$3(this.f$0, current, stringExtra2, motion));
                }
            }, new Function1() { // from class: com.example.xie.workbench.machine.WritingBackgroundService$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WritingBackgroundService.startWritingService$lambda$5(current, writingBackgroundService, (Exception) obj);
                }
            });
            if (!current.acceptBackground(stringExtra, stringExtra2)) {
                writingBackgroundService.releaseResources();
                writingBackgroundService.stopForeground(1);
                writingBackgroundService.stopSelf();
                return;
            }
            writingBackgroundService.session = current;
            writingBackgroundService.jobId = stringExtra2;
            try {
                writingBackgroundService.observer = BuildersKt__Builders_commonKt.launch$default(writingBackgroundService.scope, null, null, new C21853(current, writingBackgroundService, motion, stringExtra2, null), 3, null);
            } catch (Exception e) {
                e = e;
                current = current;
                writingBackgroundService = writingBackgroundService;
                String message = e.getMessage();
                if (message == null) {
                    message = "后台服务启动失败";
                }
                current.rejectBackground(stringExtra, message);
                writingBackgroundService.releaseResources();
                writingBackgroundService.stopForeground(1);
                writingBackgroundService.stopSelf();
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    static final boolean startWritingService$lambda$3(WritingBackgroundService writingBackgroundService, WorkbenchSession workbenchSession, String str, MotionController motionController) {
        return writingBackgroundService.session == workbenchSession && Intrinsics.areEqual(writingBackgroundService.jobId, str) && Intrinsics.areEqual(motionController.getActiveJobId$app(), str) && motionController.getBusy();
    }

    static final Unit startWritingService$lambda$5(WorkbenchSession workbenchSession, WritingBackgroundService writingBackgroundService, final Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        workbenchSession.getState().getSessionLog().recordDiagnostic$app("后台运行异常", new Function0() { // from class: com.example.xie.workbench.machine.WritingBackgroundService$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WritingBackgroundService.startWritingService$lambda$5$lambda$4(e);
            }
        });
        writingBackgroundService.releaseResources();
        writingBackgroundService.stopForeground(1);
        writingBackgroundService.stopSelf();
        return Unit.INSTANCE;
    }

    static final String startWritingService$lambda$5$lambda$4(Exception exc) {
        String message = exc.getMessage();
        return message == null ? "无法保持后台运行" : message;
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.WritingBackgroundService$startWritingService$3 */
    /* JADX INFO: compiled from: WritingBackgroundService.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.WritingBackgroundService$startWritingService$3", m455f = "WritingBackgroundService.kt", m456i = {0, 0, 0}, m457l = {71}, m458m = "invokeSuspend", m459n = {"previousPhase", "lastUpdate", "previousLanguage"}, m460s = {"L$0", "L$1", "L$2"})
    static final class C21853 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionController $motion;
        final /* synthetic */ WorkbenchSession $owner;
        final /* synthetic */ String $requestedJob;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ WritingBackgroundService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21853(WorkbenchSession workbenchSession, WritingBackgroundService writingBackgroundService, MotionController motionController, String str, Continuation<? super C21853> continuation) {
            super(2, continuation);
            this.$owner = workbenchSession;
            this.this$0 = writingBackgroundService;
            this.$motion = motionController;
            this.$requestedJob = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C21853(this.$owner, this.this$0, this.$motion, this.$requestedJob, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21853) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v8 */
        /* JADX WARN: Type inference failed for: r12v6, types: [T, com.example.xie.workbench.localization.UiLanguage] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    final Ref.LongRef longRef = new Ref.LongRef();
                    final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    objectRef2.element = UiRuntime.INSTANCE.getLanguage();
                    final MotionController motionController = this.$motion;
                    final WritingBackgroundService writingBackgroundService = this.this$0;
                    final String str = this.$requestedJob;
                    Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.example.xie.workbench.machine.WritingBackgroundService$startWritingService$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            MotionController motionController2 = motionController;
                            return TuplesKt.m451to(new Triple(motionController2.getPhase(), Integer.valueOf(writingBackgroundService.progress(motionController2)), Boolean.valueOf(Intrinsics.areEqual(motionController2.getActiveJobId$app(), str) && motionController2.getBusy())), UiRuntime.INSTANCE.getLanguage());
                        }
                    });
                    final WritingBackgroundService writingBackgroundService2 = this.this$0;
                    final WorkbenchSession workbenchSession = this.$owner;
                    final String str2 = this.$requestedJob;
                    final MotionController motionController2 = this.$motion;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(objectRef);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(longRef);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(objectRef2);
                    this.label = 1;
                    Object objCollect = flowSnapshotFlow.collect(new FlowCollector() { // from class: com.example.xie.workbench.machine.WritingBackgroundService.startWritingService.3.2
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((Pair<? extends Triple<? extends MotionController.Phase, Integer, Boolean>, ? extends UiLanguage>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(Pair<? extends Triple<? extends MotionController.Phase, Integer, Boolean>, ? extends UiLanguage> pair, Continuation<? super Unit> continuation) {
                            Triple<? extends MotionController.Phase, Integer, Boolean> tripleComponent1 = pair.component1();
                            T t = (T) ((UiLanguage) pair.component2());
                            T t2 = (T) ((MotionController.Phase) tripleComponent1.component1());
                            if (!tripleComponent1.component3().booleanValue()) {
                                writingBackgroundService2.finishWritingService(workbenchSession, str2, motionController2);
                            } else {
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                if (t2 != objectRef.element || t != objectRef2.element || jElapsedRealtime - longRef.element >= 500) {
                                    if (t != objectRef2.element) {
                                        writingBackgroundService2.getNotifications().createNotificationChannel(new NotificationChannel(WritingBackgroundService.CHANNEL, UiRuntime.INSTANCE.text("书写任务"), 2));
                                    }
                                    writingBackgroundService2.getNotifications().notify(WritingBackgroundService.NOTIFICATION_ID, WritingBackgroundService.notification$default(writingBackgroundService2, workbenchSession, str2, motionController2, false, 8, null));
                                    objectRef.element = t2;
                                    objectRef2.element = t;
                                    longRef.element = jElapsedRealtime;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }, this);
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
                this.$owner.getState().getSessionLog().recordDiagnostic$app("后台运行异常", new Function0() { // from class: com.example.xie.workbench.machine.WritingBackgroundService$startWritingService$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WritingBackgroundService.C21853.invokeSuspend$lambda$1(e);
                    }
                });
                this.this$0.releaseResources();
                this.this$0.stopForeground(1);
                this.this$0.stopSelf();
            }
            return Unit.INSTANCE;
        }

        static final String invokeSuspend$lambda$1(Exception exc) {
            String message = exc.getMessage();
            return message == null ? "后台服务异常" : message;
        }
    }

    private final void handleAction(Intent intent) {
        String action;
        WorkbenchState state;
        MachineConnectionState machine;
        WorkbenchSession workbenchSession = this.session;
        MotionController motion = (workbenchSession == null || (state = workbenchSession.getState()) == null || (machine = state.getMachine()) == null) ? null : machine.getMotion();
        if (workbenchSession == null || motion == null) {
            stopSelf();
            return;
        }
        if (Intrinsics.areEqual(intent != null ? intent.getStringExtra(EXTRA_SESSION) : null, workbenchSession.getId()) && Intrinsics.areEqual(intent.getStringExtra(EXTRA_JOB), this.jobId) && Intrinsics.areEqual(motion.getActiveJobId$app(), this.jobId) && (action = intent.getAction()) != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == -105921607) {
                if (action.equals(ACTION_PAUSE) && motion.getCanPause()) {
                    motion.pause();
                    return;
                }
                return;
            }
            if (iHashCode == 273785279) {
                if (action.equals(ACTION_STOP) && motion.getCanStop()) {
                    motion.stopWriting();
                    return;
                }
                return;
            }
            if (iHashCode == 1072292522 && action.equals(ACTION_RESUME) && motion.getCanResume()) {
                motion.resume();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int progress(MotionController motion) {
        return WritingTaskNotification.INSTANCE.progress(motion);
    }

    static /* synthetic */ Notification notification$default(WritingBackgroundService writingBackgroundService, WorkbenchSession workbenchSession, String str, MotionController motionController, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return writingBackgroundService.notification(workbenchSession, str, motionController, z);
    }

    private final Notification notification(final WorkbenchSession owner, final String activeJob, MotionController motion, boolean finished) {
        return WritingTaskNotification.INSTANCE.build(this, CHANNEL, motion, finished, new Function1() { // from class: com.example.xie.workbench.machine.WritingBackgroundService$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WritingBackgroundService.notification$lambda$6(this.f$0, owner, activeJob, (String) obj);
            }
        });
    }

    static final Intent notification$lambda$6(WritingBackgroundService writingBackgroundService, WorkbenchSession workbenchSession, String str, String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return INSTANCE.actionIntent$app(writingBackgroundService, workbenchSession.getId(), str, action);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishWritingService(WorkbenchSession owner, String activeJob, MotionController motion) {
        Notification notification = notification(owner, activeJob, motion, true);
        releaseResources();
        stopForeground(1);
        getNotifications().notify(NOTIFICATION_ID, notification);
        stopSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void releaseResources() {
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
        WorkbenchSession workbenchSession = this.session;
        String str = this.jobId;
        this.session = null;
        this.jobId = null;
        if (workbenchSession == null || str == null) {
            return;
        }
        workbenchSession.releaseBackground(str);
    }

    @Override // android.app.Service
    public void onDestroy() {
        releaseResources();
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        super.onDestroy();
    }

    /* JADX INFO: compiled from: WritingBackgroundService.kt */
    @Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0018J-\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m444d2 = {"Lcom/example/xie/workbench/machine/WritingBackgroundService$Companion;", "", "<init>", "()V", "CHANNEL", "", "NOTIFICATION_ID", "", "WAKE_LOCK_TIMEOUT_MS", "", "ACTION_START", "ACTION_PAUSE", "ACTION_RESUME", "ACTION_STOP", "EXTRA_SESSION", "EXTRA_REQUEST", "EXTRA_JOB", "startIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", WritingBackgroundService.EXTRA_SESSION, WritingBackgroundService.EXTRA_REQUEST, WritingBackgroundService.EXTRA_JOB, "startIntent$app", "actionIntent", "action", "actionIntent$app", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Intent startIntent$app(Context context, String session, String request, String job) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(job, "job");
            Intent intentPutExtra = actionIntent$app(context, session, job, WritingBackgroundService.ACTION_START).putExtra(WritingBackgroundService.EXTRA_REQUEST, request);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }

        public final Intent actionIntent$app(Context context, String session, String job, String action) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(job, "job");
            Intrinsics.checkNotNullParameter(action, "action");
            Intent intentPutExtra = new Intent(context, (Class<?>) WritingBackgroundService.class).setAction(action).setData(Uri.parse("xie-writing://" + session + "/" + job + "/" + StringsKt.substringAfterLast$default(action, '.', (String) null, 2, (Object) null))).putExtra(WritingBackgroundService.EXTRA_SESSION, session).putExtra(WritingBackgroundService.EXTRA_JOB, job);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }
    }
}
