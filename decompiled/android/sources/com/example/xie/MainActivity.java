package com.example.xie;

import android.app.Application;
import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.activity.compose.ComponentActivityKt;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.example.xie.p003ui.theme.ThemeKt;
import com.example.xie.workbench.DeviceLoginPreferences;
import com.example.xie.workbench.LoginState;
import com.example.xie.workbench.WorkbenchAppKt;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.fonts.FontWorkspace;
import com.example.xie.workbench.fonts.FormulaGlyphSettings;
import com.example.xie.workbench.localization.DeviceLanguageStore;
import com.example.xie.workbench.localization.UiRuntime;
import com.example.xie.workbench.machine.BluetoothConnectionService;
import com.example.xie.workbench.machine.DeviceTransport;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.MotionController;
import com.example.xie.workbench.machine.UsbPortInfo;
import com.example.xie.workbench.storage.FileWorkbenchStore;
import com.example.xie.workbench.writing.BundledFonts;
import com.example.xie.workbench.writing.WritingEngine;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\tH\u0014J\b\u0010!\u001a\u00020\u0011H\u0014J\b\u0010\"\u001a\u00020\u001fH\u0002J\b\u0010#\u001a\u00020\u001fH\u0002J\u0012\u0010$\u001a\u00020\u001f2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\b\u0010'\u001a\u00020\u001fH\u0014J\b\u0010(\u001a\u00020\u001fH\u0014J\b\u0010)\u001a\u00020\u001fH\u0014R\u0014\u0010\u0004\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00118B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u001a0\u001a0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, m444d2 = {"Lcom/example/xie/MainActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "workbenchSession", "Lcom/example/xie/WorkbenchSession;", "getWorkbenchSession$app", "()Lcom/example/xie/WorkbenchSession;", "workbenchState", "Lcom/example/xie/workbench/WorkbenchState;", "getWorkbenchState", "()Lcom/example/xie/workbench/WorkbenchState;", "loginState", "Lcom/example/xie/workbench/LoginState;", "getLoginState", "()Lcom/example/xie/workbench/LoginState;", "<set-?>", "", "requestingBackground", "getRequestingBackground", "()Z", "setRequestingBackground", "(Z)V", "requestingBackground$delegate", "Landroidx/compose/runtime/MutableState;", "requestedJobId", "", "notificationPermission", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "initializeMachine", "", "state", "moveWritingToBackground", "requestBackground", "beginBackground", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "onStop", "onDestroy", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public class MainActivity extends ComponentActivity {
    public static final int $stable = 8;
    private final ActivityResultLauncher<String> notificationPermission;
    private String requestedJobId;

    /* JADX INFO: renamed from: requestingBackground$delegate, reason: from kotlin metadata */
    private final MutableState requestingBackground = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    public MainActivity() {
        ActivityResultLauncher<String> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.example.xie.MainActivity$$ExternalSyntheticLambda1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                this.f$0.beginBackground();
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.notificationPermission = activityResultLauncherRegisterForActivityResult;
    }

    public final WorkbenchSession getWorkbenchSession$app() {
        return ((WorkbenchSessionLease) new ViewModelProvider(this, new ViewModelProvider.Factory() { // from class: com.example.xie.MainActivity$workbenchSession$1
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public <T extends ViewModel> T create(Class<T> cls, CreationExtras creationExtras) {
                return (T) super.create(cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public <T extends ViewModel> T create(KClass<T> kClass, CreationExtras creationExtras) {
                return (T) super.create(kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                Application application = this.this$0.getApplication();
                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.example.xie.WorkbenchApplication");
                return new WorkbenchSessionLease(((WorkbenchApplication) application).getSessions().acquireUi());
            }
        }).get(WorkbenchSessionLease.class)).getSession();
    }

    public final WorkbenchState getWorkbenchState() {
        return getWorkbenchSession$app().getState();
    }

    public final LoginState getLoginState() {
        return getWorkbenchSession$app().getLogin();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getRequestingBackground() {
        return ((Boolean) this.requestingBackground.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRequestingBackground(boolean z) {
        this.requestingBackground.setValue(Boolean.valueOf(z));
    }

    protected void initializeMachine(WorkbenchState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        state.initializeMachine(applicationContext);
    }

    protected boolean moveWritingToBackground() {
        return moveTaskToBack(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestBackground() {
        MachineConnectionState machine;
        MotionController motion;
        MotionController motion2;
        if (getRequestingBackground() || getWorkbenchSession$app().getBackgroundStarting() || (machine = getWorkbenchState().getMachine()) == null || (motion = machine.getMotion()) == null || !motion.getCanRunInBackground()) {
            return;
        }
        MachineConnectionState machine2 = getWorkbenchState().getMachine();
        this.requestedJobId = (machine2 == null || (motion2 = machine2.getMotion()) == null) ? null : motion2.getActiveJobId$app();
        setRequestingBackground(true);
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") != 0 && !getPreferences(0).getBoolean("writingNotificationRequested", false)) {
            getPreferences(0).edit().putBoolean("writingNotificationRequested", true).apply();
            this.notificationPermission.launch("android.permission.POST_NOTIFICATIONS");
        } else {
            beginBackground();
        }
    }

    /* JADX INFO: renamed from: com.example.xie.MainActivity$beginBackground$1 */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.MainActivity$beginBackground$1", m455f = "MainActivity.kt", m456i = {0}, m457l = {60}, m458m = "invokeSuspend", m459n = {"session"}, m460s = {"L$0"})
    static final class C18231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C18231(Continuation<? super C18231> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivity.this.new C18231(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18231) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WorkbenchSession workbenchSession;
            MotionController motion;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    WorkbenchSession workbenchSession$app = MainActivity.this.getWorkbenchSession$app();
                    if (MainActivity.this.requestedJobId != null) {
                        String str = MainActivity.this.requestedJobId;
                        MachineConnectionState machine = workbenchSession$app.getState().getMachine();
                        if (Intrinsics.areEqual(str, (machine == null || (motion = machine.getMotion()) == null) ? null : motion.getActiveJobId$app())) {
                            this.L$0 = workbenchSession$app;
                            this.label = 1;
                            Object objStartBackground = workbenchSession$app.startBackground(MainActivity.this, this);
                            if (objStartBackground == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            workbenchSession = workbenchSession$app;
                            obj = objStartBackground;
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    MainActivity.this.setRequestingBackground(false);
                    MainActivity.this.requestedJobId = null;
                    return unit;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                workbenchSession = (WorkbenchSession) this.L$0;
                ResultKt.throwOnFailure(obj);
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                MainActivity mainActivity = MainActivity.this;
                if (zBooleanValue) {
                    Boxing.boxBoolean(mainActivity.moveWritingToBackground());
                } else {
                    MainActivity mainActivity2 = mainActivity;
                    UiRuntime uiRuntime = UiRuntime.INSTANCE;
                    String backgroundError = workbenchSession.getBackgroundError();
                    if (backgroundError == null) {
                        backgroundError = "当前任务不能转入后台";
                    }
                    Toast.makeText(mainActivity2, uiRuntime.text(backgroundError), 0).show();
                }
                MainActivity.this.setRequestingBackground(false);
                MainActivity.this.requestedJobId = null;
                return Unit.INSTANCE;
            } catch (Throwable th) {
                MainActivity.this.setRequestingBackground(false);
                MainActivity.this.requestedJobId = null;
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginBackground() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C18231(null), 3, null);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MainActivity mainActivity = this;
        EdgeToEdge.enable(mainActivity, SystemBarStyle.INSTANCE.light(0, 0), SystemBarStyle.INSTANCE.light(0, 0));
        final WorkbenchState workbenchState = getWorkbenchState();
        UiRuntime uiRuntime = UiRuntime.INSTANCE;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        uiRuntime.initialize(applicationContext);
        Context applicationContext2 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        workbenchState.initializeLanguage(new DeviceLanguageStore(applicationContext2));
        Context applicationContext3 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
        workbenchState.initializeFonts(applicationContext3);
        workbenchState.initializeStorage(new FileWorkbenchStore(new File(getFilesDir(), "workbench")));
        workbenchState.initializeFondant(new File(getFilesDir(), "fondant-sources"));
        initializeMachine(workbenchState);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C18241(workbenchState, this, null), 3, null);
        final AssetManager assets = getApplicationContext().getAssets();
        workbenchState.initializeWritingEngine(new Function0() { // from class: com.example.xie.MainActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainActivity.onCreate$lambda$2(assets, workbenchState);
            }
        });
        final LoginState loginState = getLoginState();
        Context applicationContext4 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
        loginState.initialize(new DeviceLoginPreferences(applicationContext4));
        final ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.OpenMultipleDocuments(), new ActivityResultCallback() { // from class: com.example.xie.MainActivity$$ExternalSyntheticLambda5
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                MainActivity.onCreate$lambda$3(workbenchState, this, (List) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        ComponentActivityKt.setContent$default(mainActivity, null, ComposableLambdaKt.composableLambdaInstance(-1614276331, true, new Function2() { // from class: com.example.xie.MainActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MainActivity.onCreate$lambda$8(this.f$0, workbenchState, loginState, activityResultLauncherRegisterForActivityResult, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    /* JADX INFO: renamed from: com.example.xie.MainActivity$onCreate$1 */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.MainActivity$onCreate$1", m455f = "MainActivity.kt", m456i = {0}, m457l = {86}, m458m = "invokeSuspend", m459n = {"$this$launch"}, m460s = {"L$0"})
    static final class C18241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkbenchState $state;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MainActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18241(WorkbenchState workbenchState, MainActivity mainActivity, Continuation<? super C18241> continuation) {
            super(2, continuation);
            this.$state = workbenchState;
            this.this$0 = mainActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C18241 c18241 = new C18241(this.$state, this.this$0, continuation);
            c18241.L$0 = obj;
            return c18241;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final WorkbenchState workbenchState = this.$state;
                final MainActivity mainActivity = this.this$0;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                if (SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.example.xie.MainActivity$onCreate$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivity.C18241.invokeSuspend$lambda$2(workbenchState, mainActivity);
                    }
                }).collect(new AnonymousClass2(coroutineScope, this.this$0, this.$state), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        static final String invokeSuspend$lambda$2(WorkbenchState workbenchState, MainActivity mainActivity) {
            String connectionIdentity$app;
            MachineConnectionState machine = workbenchState.getMachine();
            if (machine != null && (connectionIdentity$app = machine.getConnectionIdentity$app()) != null && machine.isForeground$app()) {
                UsbPortInfo selected = machine.getSelected();
                if ((selected != null ? selected.getTransport() : null) == DeviceTransport.BLUETOOTH && !mainActivity.getWorkbenchSession$app().getBluetoothServiceActive()) {
                    return connectionIdentity$app;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: com.example.xie.MainActivity$onCreate$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        static final class AnonymousClass2<T> implements FlowCollector {
            final /* synthetic */ CoroutineScope $$this$launch;
            final /* synthetic */ WorkbenchState $state;
            final /* synthetic */ MainActivity this$0;

            AnonymousClass2(CoroutineScope coroutineScope, MainActivity mainActivity, WorkbenchState workbenchState) {
                this.$$this$launch = coroutineScope;
                this.this$0 = mainActivity;
                this.$state = workbenchState;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((String) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(String str, Continuation<? super Unit> continuation) {
                Object objM8696constructorimpl;
                if (str != null) {
                    MainActivity mainActivity = this.this$0;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        ContextCompat.startForegroundService(mainActivity, BluetoothConnectionService.INSTANCE.startIntent$app(mainActivity, mainActivity.getWorkbenchSession$app().getId(), str));
                        objM8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                    }
                    WorkbenchState workbenchState = this.$state;
                    final Throwable thM8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(objM8696constructorimpl);
                    if (thM8699exceptionOrNullimpl != null) {
                        workbenchState.getSessionLog().recordDiagnostic$app("设备异常", new Function0() { // from class: com.example.xie.MainActivity$onCreate$1$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivity.C18241.AnonymousClass2.emit$lambda$2$lambda$1(thM8699exceptionOrNullimpl);
                            }
                        });
                    }
                }
                return Unit.INSTANCE;
            }

            static final String emit$lambda$2$lambda$1(Throwable th) {
                return "无法保持后台蓝牙：" + th.getMessage();
            }
        }
    }

    static final WritingEngine onCreate$lambda$2(AssetManager assetManager, final WorkbenchState workbenchState) {
        Intrinsics.checkNotNull(assetManager);
        return new BundledFonts(assetManager).engine(new Function0() { // from class: com.example.xie.MainActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainActivity.onCreate$lambda$2$lambda$1(workbenchState);
            }
        });
    }

    static final FormulaGlyphSettings onCreate$lambda$2$lambda$1(WorkbenchState workbenchState) {
        FormulaGlyphSettings formulaSettings;
        FontWorkspace fontWorkspace = workbenchState.getFontWorkspace();
        return (fontWorkspace == null || (formulaSettings = fontWorkspace.getFormulaSettings()) == null) ? new FormulaGlyphSettings(null, null, 3, null) : formulaSettings;
    }

    static final void onCreate$lambda$3(WorkbenchState workbenchState, MainActivity mainActivity, List list) {
        Intrinsics.checkNotNull(list);
        if (list.isEmpty()) {
            return;
        }
        Context applicationContext = mainActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        workbenchState.importFonts(applicationContext, list);
    }

    static final Unit onCreate$lambda$8(final MainActivity mainActivity, final WorkbenchState workbenchState, final LoginState loginState, final ActivityResultLauncher activityResultLauncher, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C99@5660L226,99@5651L235:MainActivity.kt#bw2l9f");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1614276331, i, -1, "com.example.xie.MainActivity.onCreate.<anonymous> (MainActivity.kt:99)");
            }
            ThemeKt.XieTheme(ComposableLambdaKt.rememberComposableLambda(-1404391629, true, new Function2() { // from class: com.example.xie.MainActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivity.onCreate$lambda$8$lambda$7(this.f$0, workbenchState, loginState, activityResultLauncher, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$8$lambda$7(MainActivity mainActivity, WorkbenchState workbenchState, LoginState loginState, final ActivityResultLauncher activityResultLauncher, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C99@5712L19,100@5758L35,99@5662L222:MainActivity.kt#bw2l9f");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1404391629, i, -1, "com.example.xie.MainActivity.onCreate.<anonymous>.<anonymous> (MainActivity.kt:99)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1000622842, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(mainActivity);
            MainActivity$onCreate$3$1$1$1 mainActivity$onCreate$3$1$1$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance || mainActivity$onCreate$3$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                mainActivity$onCreate$3$1$1$1RememberedValue = new MainActivity$onCreate$3$1$1$1(mainActivity);
                composer.updateRememberedValue(mainActivity$onCreate$3$1$1$1RememberedValue);
            }
            KFunction kFunction = (KFunction) mainActivity$onCreate$3$1$1$1RememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            boolean z = mainActivity.getRequestingBackground() || mainActivity.getWorkbenchSession$app().getBackgroundStarting();
            Function0 function0 = (Function0) kFunction;
            ComposerKt.sourceInformationMarkerStart(composer, -1000621354, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(activityResultLauncher);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.MainActivity$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivity.onCreate$lambda$8$lambda$7$lambda$6$lambda$5(activityResultLauncher);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            WorkbenchAppKt.WorkbenchApp(workbenchState, loginState, function0, z, (Function0) objRememberedValue, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$8$lambda$7$lambda$6$lambda$5(ActivityResultLauncher activityResultLauncher) {
        activityResultLauncher.launch(new String[]{"*/*"});
        return Unit.INSTANCE;
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        MachineConnectionState machine = getWorkbenchState().getMachine();
        if (machine != null) {
            machine.onForegroundChanged(true);
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        MachineConnectionState machine;
        WorkbenchState.persistChanges$default(getWorkbenchState(), null, null, 3, null);
        if (!isChangingConfigurations() && (machine = getWorkbenchState().getMachine()) != null) {
            machine.onForegroundChanged(false);
        }
        super.onStop();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        MachineConnectionState machine;
        UsbPortInfo selected;
        if (isFinishing() && !isChangingConfigurations()) {
            MachineConnectionState machine2 = getWorkbenchState().getMachine();
            if (((machine2 == null || (selected = machine2.getSelected()) == null) ? null : selected.getTransport()) == DeviceTransport.BLUETOOTH && (machine = getWorkbenchState().getMachine()) != null) {
                machine.disconnect("APP已退出，蓝牙连接已断开");
            }
        }
        super.onDestroy();
    }
}
