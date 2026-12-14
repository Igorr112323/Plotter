package com.example.xie.workbench;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.auth.AndroidUpdateInstaller;
import com.example.xie.workbench.auth.AppUpdate;
import com.example.xie.workbench.auth.AuthenticationState;
import com.example.xie.workbench.auth.ServerProfile;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.MotionController;
import com.google.android.gms.common.Scopes;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: MainScreens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\n"}, m444d2 = {"<anonymous>", "", "release", "Lcom/example/xie/workbench/auth/AppUpdate;", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function1;", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.MainScreensKt$AccountScreen$14$1", m455f = "MainScreens.kt", m456i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, m457l = {199, 180}, m458m = "invokeSuspend", m459n = {"release", NotificationCompat.CATEGORY_PROGRESS, Scopes.PROFILE, "task", "$this$withLock_u24default$iv", "$i$f$withLock", "release", NotificationCompat.CATEGORY_PROGRESS, Scopes.PROFILE, "task", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-MainScreensKt$AccountScreen$14$1$file$1"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1"})
final class MainScreensKt$AccountScreen$14$1 extends SuspendLambda implements Function3<AppUpdate, Function1<? super String, ? extends Unit>, Continuation<? super Unit>, Object> {
    final /* synthetic */ AuthenticationState $auth;
    final /* synthetic */ Context $context;
    final /* synthetic */ WorkbenchState $state;
    int I$0;
    int I$1;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainScreensKt$AccountScreen$14$1(WorkbenchState workbenchState, AuthenticationState authenticationState, Context context, Continuation<? super MainScreensKt$AccountScreen$14$1> continuation) {
        super(3, continuation);
        this.$state = workbenchState;
        this.$auth = authenticationState;
        this.$context = context;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(AppUpdate appUpdate, Function1<? super String, Unit> function1, Continuation<? super Unit> continuation) {
        MainScreensKt$AccountScreen$14$1 mainScreensKt$AccountScreen$14$1 = new MainScreensKt$AccountScreen$14$1(this.$state, this.$auth, this.$context, continuation);
        mainScreensKt$AccountScreen$14$1.L$0 = appUpdate;
        mainScreensKt$AccountScreen$14$1.L$1 = function1;
        return mainScreensKt$AccountScreen$14$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(AppUpdate appUpdate, Function1<? super String, ? extends Unit> function1, Continuation<? super Unit> continuation) {
        return invoke2(appUpdate, (Function1<? super String, Unit>) function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0112  */
    /* JADX WARN: Code duplicated, block: B:48:0x011c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ServerProfile serverProfileBundled;
        ServerProfile serverProfile;
        CoroutineContext coroutineContext;
        Context context;
        Mutex mutex;
        int i;
        MotionController motion;
        Context context2;
        ServerProfile serverProfile2;
        Mutex mutex2;
        Object objWithContext;
        File file;
        MachineConnectionState machine;
        MotionController motion2;
        AppUpdate appUpdate = (AppUpdate) this.L$0;
        Function1 function1 = (Function1) this.L$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        boolean z = false;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                MachineConnectionState machine2 = this.$state.getMachine();
                if ((machine2 == null || (motion = machine2.getMotion()) == null || !motion.getBusy()) ? false : true) {
                    throw new IllegalStateException("请先结束书写任务再升级".toString());
                }
                AuthenticationState authenticationState = this.$auth;
                if (authenticationState == null || (serverProfileBundled = authenticationState.getProfile()) == null) {
                    ServerProfile.Companion companion = ServerProfile.INSTANCE;
                    Context applicationContext = this.$context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    serverProfileBundled = companion.bundled(applicationContext);
                }
                serverProfile = serverProfileBundled;
                coroutineContext = get$context();
                Mutex preparing = AndroidUpdateInstaller.INSTANCE.getPreparing();
                context = this.$context;
                this.L$0 = appUpdate;
                this.L$1 = function1;
                this.L$2 = serverProfile;
                this.L$3 = coroutineContext;
                this.L$4 = preparing;
                this.L$5 = context;
                this.I$0 = 0;
                this.label = 1;
                if (preparing.lock(null, this) != coroutine_suspended) {
                    mutex = preparing;
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) this.L$4;
                try {
                    ResultKt.throwOnFailure(obj);
                    objWithContext = obj;
                    file = (File) objWithContext;
                    mutex2.unlock(null);
                    machine = this.$state.getMachine();
                    if (machine != null && (motion2 = machine.getMotion()) != null && motion2.getBusy()) {
                        z = true;
                    }
                    if (!z) {
                        throw new IllegalStateException("请先结束书写任务再升级".toString());
                    }
                    AndroidUpdateInstaller.INSTANCE.install(this.$context, file);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            int i3 = this.I$0;
            context = (Context) this.L$5;
            Mutex mutex3 = (Mutex) this.L$4;
            coroutineContext = (CoroutineContext) this.L$3;
            serverProfile = (ServerProfile) this.L$2;
            ResultKt.throwOnFailure(obj);
            i = i3;
            mutex = mutex3;
            CoroutineDispatcher io = Dispatchers.getIO();
            MainScreensKt$AccountScreen$14$1$file$1$1 mainScreensKt$AccountScreen$14$1$file$1$1 = new MainScreensKt$AccountScreen$14$1$file$1$1(serverProfile2, context2, appUpdate, function1, coroutineContext, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(appUpdate);
            this.L$1 = SpillingKt.nullOutSpilledVariable(function1);
            this.L$2 = SpillingKt.nullOutSpilledVariable(serverProfile2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(coroutineContext);
            this.L$4 = mutex;
            this.L$5 = null;
            this.I$0 = i;
            this.I$1 = 0;
            this.label = 2;
            objWithContext = BuildersKt.withContext(io, mainScreensKt$AccountScreen$14$1$file$1$1, this);
            if (objWithContext != coroutine_suspended) {
                mutex2 = mutex;
                file = (File) objWithContext;
                mutex2.unlock(null);
                machine = this.$state.getMachine();
                if (machine != null) {
                    z = true;
                }
                if (!z) {
                    throw new IllegalStateException("请先结束书写任务再升级".toString());
                }
                AndroidUpdateInstaller.INSTANCE.install(this.$context, file);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
        context2 = context;
        serverProfile2 = serverProfile;
    }
}
