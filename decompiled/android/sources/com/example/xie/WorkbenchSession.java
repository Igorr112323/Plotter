package com.example.xie;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.example.xie.workbench.LoginState;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.MotionController;
import com.example.xie.workbench.machine.WritingBackgroundService;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.TimeoutKt;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: compiled from: WorkbenchApplication.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001:\u0001IB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u000bH\u0000¢\u0006\u0002\b,J\u0015\u0010-\u001a\u00020.2\u0006\u0010+\u001a\u00020\u000bH\u0000¢\u0006\u0002\b/J\u0016\u0010=\u001a\u00020\u001d2\u0006\u0010>\u001a\u00020?H\u0086@¢\u0006\u0002\u0010@J\u001a\u0010A\u001a\u00020\u001d2\b\u0010B\u001a\u0004\u0018\u00010\u000b2\b\u0010C\u001a\u0004\u0018\u00010\u000bJ\u0016\u0010D\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u000bJ\u0018\u0010E\u001a\u00020.2\b\u0010B\u001a\u0004\u0018\u00010\u000b2\u0006\u0010F\u001a\u00020\u000bJ\u000e\u0010G\u001a\u00020.2\u0006\u0010C\u001a\u00020\u000bJ\u0006\u0010H\u001a\u00020.R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR+\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R+\u0010%\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010$\u001a\u0004\b&\u0010 \"\u0004\b'\u0010\"R\u0010\u0010)\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R+\u00100\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010$\u001a\u0004\b1\u0010 \"\u0004\b2\u0010\"R\"\u00105\u001a\u0004\u0018\u00010\u000b2\b\u00104\u001a\u0004\u0018\u00010\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\rR\"\u00107\u001a\u0004\u0018\u00010\u000b2\b\u00104\u001a\u0004\u0018\u00010\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\rR\"\u0010:\u001a\u0004\u0018\u0001092\b\u00104\u001a\u0004\u0018\u000109@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<¨\u0006J"}, m444d2 = {"Lcom/example/xie/WorkbenchSession;", "Landroidx/lifecycle/ViewModelStoreOwner;", "sessions", "Lcom/example/xie/WorkbenchSessions;", "<init>", "(Lcom/example/xie/WorkbenchSessions;)V", "viewModelStore", "Landroidx/lifecycle/ViewModelStore;", "getViewModelStore", "()Landroidx/lifecycle/ViewModelStore;", "id", "", "getId", "()Ljava/lang/String;", "state", "Lcom/example/xie/workbench/WorkbenchState;", "getState", "()Lcom/example/xie/workbench/WorkbenchState;", "login", "Lcom/example/xie/workbench/LoginState;", "getLogin", "()Lcom/example/xie/workbench/LoginState;", "uiOwners", "", "getUiOwners", "()I", "setUiOwners", "(I)V", "<set-?>", "", "serviceActive", "getServiceActive", "()Z", "setServiceActive", "(Z)V", "serviceActive$delegate", "Landroidx/compose/runtime/MutableState;", "bluetoothServiceActive", "getBluetoothServiceActive", "setBluetoothServiceActive", "bluetoothServiceActive$delegate", "bluetoothConnectionKey", "acceptBluetoothConnection", "key", "acceptBluetoothConnection$app", "releaseBluetoothConnection", "", "releaseBluetoothConnection$app", "backgroundStarting", "getBackgroundStarting", "setBackgroundStarting", "backgroundStarting$delegate", "value", "backgroundError", "getBackgroundError", "backgroundJobId", "getBackgroundJobId", "Lcom/example/xie/WorkbenchSession$BackgroundRequest;", "pending", "getPending$app", "()Lcom/example/xie/WorkbenchSession$BackgroundRequest;", "startBackground", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "matchesRequest", "requestId", "jobId", "acceptBackground", "rejectBackground", "detail", "releaseBackground", "releaseUi", "BackgroundRequest", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class WorkbenchSession implements ViewModelStoreOwner {
    public static final int $stable = 8;
    private String backgroundError;
    private String backgroundJobId;

    /* JADX INFO: renamed from: backgroundStarting$delegate, reason: from kotlin metadata */
    private final MutableState backgroundStarting;
    private String bluetoothConnectionKey;

    /* JADX INFO: renamed from: bluetoothServiceActive$delegate, reason: from kotlin metadata */
    private final MutableState bluetoothServiceActive;
    private final String id;
    private final LoginState login;
    private BackgroundRequest pending;

    /* JADX INFO: renamed from: serviceActive$delegate, reason: from kotlin metadata */
    private final MutableState serviceActive;
    private final WorkbenchSessions sessions;
    private final WorkbenchState state;
    private int uiOwners;
    private final ViewModelStore viewModelStore;

    /* JADX INFO: renamed from: com.example.xie.WorkbenchSession$startBackground$1 */
    /* JADX INFO: compiled from: WorkbenchApplication.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.WorkbenchSession", m455f = "WorkbenchApplication.kt", m456i = {0, 0, 0, 0}, m457l = {Imgproc.COLOR_RGB2YUV}, m458m = "startBackground", m459n = {"context", "motion", "jobId", "request"}, m460s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C18261 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C18261(Continuation<? super C18261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkbenchSession.this.startBackground(null, this);
        }
    }

    static final String rejectBackground$lambda$1(String str) {
        return str;
    }

    public WorkbenchSession(WorkbenchSessions sessions) {
        Intrinsics.checkNotNullParameter(sessions, "sessions");
        this.sessions = sessions;
        this.viewModelStore = new ViewModelStore();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.id = string;
        WorkbenchSession workbenchSession = this;
        this.state = (WorkbenchState) new ViewModelProvider(workbenchSession, new ViewModelProvider.NewInstanceFactory()).get(WorkbenchState.class);
        this.login = (LoginState) new ViewModelProvider(workbenchSession, new ViewModelProvider.NewInstanceFactory()).get(LoginState.class);
        this.serviceActive = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.bluetoothServiceActive = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.backgroundStarting = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        return this.viewModelStore;
    }

    public final String getId() {
        return this.id;
    }

    public final WorkbenchState getState() {
        return this.state;
    }

    public final LoginState getLogin() {
        return this.login;
    }

    public final int getUiOwners() {
        return this.uiOwners;
    }

    public final void setUiOwners(int i) {
        this.uiOwners = i;
    }

    private final void setServiceActive(boolean z) {
        this.serviceActive.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getServiceActive() {
        return ((Boolean) this.serviceActive.getValue()).booleanValue();
    }

    private final void setBluetoothServiceActive(boolean z) {
        this.bluetoothServiceActive.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getBluetoothServiceActive() {
        return ((Boolean) this.bluetoothServiceActive.getValue()).booleanValue();
    }

    public final boolean acceptBluetoothConnection$app(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        MachineConnectionState machine = this.state.getMachine();
        if (machine == null || !machine.retainBluetoothConnection$app(key)) {
            return false;
        }
        this.bluetoothConnectionKey = key;
        setBluetoothServiceActive(true);
        return true;
    }

    public final void releaseBluetoothConnection$app(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(this.bluetoothConnectionKey, key)) {
            this.bluetoothConnectionKey = null;
            setBluetoothServiceActive(false);
            MachineConnectionState machine = this.state.getMachine();
            if (machine != null) {
                machine.releaseBluetoothConnection$app(key);
            }
            this.sessions.releaseIfUnused(this);
        }
    }

    private final void setBackgroundStarting(boolean z) {
        this.backgroundStarting.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getBackgroundStarting() {
        return ((Boolean) this.backgroundStarting.getValue()).booleanValue();
    }

    public final String getBackgroundError() {
        return this.backgroundError;
    }

    /* JADX INFO: compiled from: WorkbenchApplication.kt */
    @Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/WorkbenchSession$BackgroundRequest;", "", "id", "", "jobId", "ready", "Lkotlinx/coroutines/CompletableDeferred;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/coroutines/CompletableDeferred;)V", "getId", "()Ljava/lang/String;", "getJobId", "getReady", "()Lkotlinx/coroutines/CompletableDeferred;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class BackgroundRequest {
        public static final int $stable = 8;
        private final String id;
        private final String jobId;
        private final CompletableDeferred<Boolean> ready;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BackgroundRequest copy$default(BackgroundRequest backgroundRequest, String str, String str2, CompletableDeferred completableDeferred, int i, Object obj) {
            if ((i & 1) != 0) {
                str = backgroundRequest.id;
            }
            if ((i & 2) != 0) {
                str2 = backgroundRequest.jobId;
            }
            if ((i & 4) != 0) {
                completableDeferred = backgroundRequest.ready;
            }
            return backgroundRequest.copy(str, str2, completableDeferred);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getJobId() {
            return this.jobId;
        }

        public final CompletableDeferred<Boolean> component3() {
            return this.ready;
        }

        public final BackgroundRequest copy(String id, String jobId, CompletableDeferred<Boolean> ready) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(jobId, "jobId");
            Intrinsics.checkNotNullParameter(ready, "ready");
            return new BackgroundRequest(id, jobId, ready);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BackgroundRequest)) {
                return false;
            }
            BackgroundRequest backgroundRequest = (BackgroundRequest) other;
            return Intrinsics.areEqual(this.id, backgroundRequest.id) && Intrinsics.areEqual(this.jobId, backgroundRequest.jobId) && Intrinsics.areEqual(this.ready, backgroundRequest.ready);
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.jobId.hashCode()) * 31) + this.ready.hashCode();
        }

        public String toString() {
            return "BackgroundRequest(id=" + this.id + ", jobId=" + this.jobId + ", ready=" + this.ready + ")";
        }

        public BackgroundRequest(String id, String jobId, CompletableDeferred<Boolean> ready) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(jobId, "jobId");
            Intrinsics.checkNotNullParameter(ready, "ready");
            this.id = id;
            this.jobId = jobId;
            this.ready = ready;
        }

        public final String getId() {
            return this.id;
        }

        public final String getJobId() {
            return this.jobId;
        }

        public final CompletableDeferred<Boolean> getReady() {
            return this.ready;
        }
    }

    public final String getBackgroundJobId() {
        return this.backgroundJobId;
    }

    /* JADX INFO: renamed from: getPending$app, reason: from getter */
    public final BackgroundRequest getPending() {
        return this.pending;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0147  */
    /* JADX WARN: Code duplicated, block: B:75:0x0150  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code duplicated, block: B:83:0x015f A[Catch: all -> 0x003d, TryCatch #3 {all -> 0x003d, blocks: (B:12:0x0038, B:58:0x0114, B:60:0x011e, B:62:0x0122, B:64:0x012e, B:66:0x0134, B:68:0x0140, B:72:0x0148, B:81:0x015b, B:83:0x015f, B:86:0x016c, B:91:0x017d), top: B:98:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0169  */
    /* JADX WARN: Code duplicated, block: B:89:0x0177  */
    /* JADX WARN: Code duplicated, block: B:91:0x017d A[Catch: all -> 0x003d, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x003d, blocks: (B:12:0x0038, B:58:0x0114, B:60:0x011e, B:62:0x0122, B:64:0x012e, B:66:0x0134, B:68:0x0140, B:72:0x0148, B:81:0x015b, B:83:0x015f, B:86:0x016c, B:91:0x017d), top: B:98:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0182  */
    public final Object startBackground(Context context, Continuation<? super Boolean> continuation) throws Throwable {
        C18261 c18261;
        MotionController motion;
        String activeJobId$app;
        BackgroundRequest backgroundRequest;
        MotionController motionController;
        String message;
        boolean zAreEqual;
        if (continuation instanceof C18261) {
            c18261 = (C18261) continuation;
            if ((c18261.label & Integer.MIN_VALUE) != 0) {
                c18261.label -= Integer.MIN_VALUE;
            } else {
                c18261 = new C18261(continuation);
            }
        } else {
            c18261 = new C18261(continuation);
        }
        Object obj = c18261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c18261.label;
        boolean z = true;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            backgroundRequest = (BackgroundRequest) c18261.L$3;
            motionController = (MotionController) c18261.L$1;
            try {
                try {
                    ResultKt.throwOnFailure(obj);
                    zAreEqual = Intrinsics.areEqual(obj, Boxing.boxBoolean(true));
                    if (!zAreEqual && this.backgroundError == null) {
                        rejectBackground(backgroundRequest.getId(), "后台服务未就绪，请重试");
                    }
                    if (zAreEqual || !getServiceActive() || !Intrinsics.areEqual(this.backgroundJobId, motionController.getActiveJobId$app()) || !motionController.getBusy()) {
                        z = false;
                    }
                    Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                    if (this.pending == backgroundRequest) {
                        this.pending = null;
                        setBackgroundStarting(false);
                    }
                    return boolBoxBoolean;
                } catch (Exception e) {
                    e = e;
                    if (!(e instanceof CancellationException)) {
                        throw e;
                    }
                    String id = backgroundRequest.getId();
                    message = e.getMessage();
                    if (message == null) {
                        message = "后台服务无法启动";
                    }
                    rejectBackground(id, message);
                    Boolean boolBoxBoolean2 = Boxing.boxBoolean(false);
                    if (this.pending == backgroundRequest) {
                        this.pending = null;
                        setBackgroundStarting(false);
                    }
                    return boolBoxBoolean2;
                }
            } catch (Throwable th) {
                th = th;
                if (this.pending == backgroundRequest) {
                    this.pending = null;
                    setBackgroundStarting(false);
                }
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        MachineConnectionState machine = this.state.getMachine();
        if (machine == null || (motion = machine.getMotion()) == null) {
            return Boxing.boxBoolean(false);
        }
        if (motion.getCanRunInBackground() && (activeJobId$app = motion.getActiveJobId$app()) != null) {
            if (getBluetoothServiceActive()) {
                MachineConnectionState machine2 = this.state.getMachine();
                if (Intrinsics.areEqual(machine2 != null ? machine2.getConnectionIdentity$app() : null, this.bluetoothConnectionKey)) {
                    return Boxing.boxBoolean(true);
                }
            }
            if (getServiceActive() && Intrinsics.areEqual(this.backgroundJobId, activeJobId$app)) {
                return Boxing.boxBoolean(true);
            }
            if (getBackgroundStarting()) {
                return Boxing.boxBoolean(false);
            }
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            BackgroundRequest backgroundRequest2 = new BackgroundRequest(string, activeJobId$app, CompletableDeferredKt.CompletableDeferred$default(null, 1, null));
            this.pending = backgroundRequest2;
            setBackgroundStarting(true);
            this.backgroundError = null;
            this.state.getSessionLog().record("后台运行", "点击后台运行");
            try {
                ContextCompat.startForegroundService(context, WritingBackgroundService.INSTANCE.startIntent$app(context, this.id, backgroundRequest2.getId(), activeJobId$app));
                WorkbenchSession$startBackground$ready$1 workbenchSession$startBackground$ready$1 = new WorkbenchSession$startBackground$ready$1(backgroundRequest2, null);
                c18261.L$0 = SpillingKt.nullOutSpilledVariable(context);
                c18261.L$1 = motion;
                c18261.L$2 = SpillingKt.nullOutSpilledVariable(activeJobId$app);
                c18261.L$3 = backgroundRequest2;
                c18261.label = 1;
                Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(8000L, workbenchSession$startBackground$ready$1, c18261);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                motionController = motion;
                obj = objWithTimeoutOrNull;
                backgroundRequest = backgroundRequest2;
                zAreEqual = Intrinsics.areEqual(obj, Boxing.boxBoolean(true));
                if (!zAreEqual) {
                    rejectBackground(backgroundRequest.getId(), "后台服务未就绪，请重试");
                }
                if (zAreEqual) {
                    z = false;
                } else {
                    z = false;
                }
                Boolean boolBoxBoolean3 = Boxing.boxBoolean(z);
                if (this.pending == backgroundRequest) {
                    this.pending = null;
                    setBackgroundStarting(false);
                }
                return boolBoxBoolean3;
            } catch (Exception e2) {
                e = e2;
                backgroundRequest = backgroundRequest2;
                if (!(e instanceof CancellationException)) {
                    throw e;
                }
                String id2 = backgroundRequest.getId();
                message = e.getMessage();
                if (message == null) {
                    message = "后台服务无法启动";
                }
                rejectBackground(id2, message);
                Boolean boolBoxBoolean4 = Boxing.boxBoolean(false);
                if (this.pending == backgroundRequest) {
                    this.pending = null;
                    setBackgroundStarting(false);
                }
                return boolBoxBoolean4;
            } catch (Throwable th2) {
                th = th2;
                backgroundRequest = backgroundRequest2;
                if (this.pending == backgroundRequest) {
                    this.pending = null;
                    setBackgroundStarting(false);
                }
                throw th;
            }
        }
        return Boxing.boxBoolean(false);
    }

    public final boolean matchesRequest(String requestId, String jobId) {
        MachineConnectionState machine;
        MotionController motion;
        MotionController motion2;
        BackgroundRequest backgroundRequest = this.pending;
        if (backgroundRequest != null && Intrinsics.areEqual(backgroundRequest.getId(), requestId) && Intrinsics.areEqual(backgroundRequest.getJobId(), jobId)) {
            MachineConnectionState machine2 = this.state.getMachine();
            if (Intrinsics.areEqual((machine2 == null || (motion2 = machine2.getMotion()) == null) ? null : motion2.getActiveJobId$app(), jobId) && (machine = this.state.getMachine()) != null && (motion = machine.getMotion()) != null && motion.getCanRunInBackground()) {
                return true;
            }
        }
        return false;
    }

    public final boolean acceptBackground(String requestId, String jobId) {
        MachineConnectionState machine;
        CompletableDeferred<Boolean> ready;
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        if (!matchesRequest(requestId, jobId) || (machine = this.state.getMachine()) == null || !machine.retainForBackground$app(jobId)) {
            return false;
        }
        setServiceActive(true);
        this.backgroundJobId = jobId;
        BackgroundRequest backgroundRequest = this.pending;
        if (backgroundRequest != null && (ready = backgroundRequest.getReady()) != null) {
            ready.complete(true);
        }
        return true;
    }

    public final void rejectBackground(String requestId, final String detail) {
        CompletableDeferred<Boolean> ready;
        Intrinsics.checkNotNullParameter(detail, "detail");
        BackgroundRequest backgroundRequest = this.pending;
        if (Intrinsics.areEqual(backgroundRequest != null ? backgroundRequest.getId() : null, requestId)) {
            this.backgroundError = detail;
            this.state.getSessionLog().recordDiagnostic$app("后台运行异常", new Function0() { // from class: com.example.xie.WorkbenchSession$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WorkbenchSession.rejectBackground$lambda$1(detail);
                }
            });
            BackgroundRequest backgroundRequest2 = this.pending;
            if (backgroundRequest2 == null || (ready = backgroundRequest2.getReady()) == null) {
                return;
            }
            ready.complete(false);
        }
    }

    public final void releaseBackground(String jobId) {
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        if (Intrinsics.areEqual(this.backgroundJobId, jobId)) {
            MachineConnectionState machine = this.state.getMachine();
            if (machine != null) {
                machine.releaseBackground$app(jobId);
            }
            setServiceActive(false);
            this.backgroundJobId = null;
            this.sessions.releaseIfUnused(this);
        }
    }

    public final void releaseUi() {
        this.sessions.releaseUi(this);
    }
}
