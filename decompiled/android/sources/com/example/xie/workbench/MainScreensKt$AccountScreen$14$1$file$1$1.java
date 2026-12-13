package com.example.xie.workbench;

import android.content.Context;
import android.content.pm.PackageManager;
import com.example.xie.workbench.auth.AndroidUpdateInstaller;
import com.example.xie.workbench.auth.AndroidUpdatePreparer;
import com.example.xie.workbench.auth.AppUpdate;
import com.example.xie.workbench.auth.PinnedUpdateDownload;
import com.example.xie.workbench.auth.ServerProfile;
import java.io.File;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: MainScreens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.MainScreensKt$AccountScreen$14$1$file$1$1", m455f = "MainScreens.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class MainScreensKt$AccountScreen$14$1$file$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ ServerProfile $profile;
    final /* synthetic */ Function1<String, Unit> $progress;
    final /* synthetic */ AppUpdate $release;
    final /* synthetic */ CoroutineContext $task;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MainScreensKt$AccountScreen$14$1$file$1$1(ServerProfile serverProfile, Context context, AppUpdate appUpdate, Function1<? super String, Unit> function1, CoroutineContext coroutineContext, Continuation<? super MainScreensKt$AccountScreen$14$1$file$1$1> continuation) {
        super(2, continuation);
        this.$profile = serverProfile;
        this.$context = context;
        this.$release = appUpdate;
        this.$progress = function1;
        this.$task = coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainScreensKt$AccountScreen$14$1$file$1$1(this.$profile, this.$context, this.$release, this.$progress, this.$task, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
        return ((MainScreensKt$AccountScreen$14$1$file$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ServerProfile serverProfile = this.$profile;
        final CoroutineContext coroutineContext = this.$task;
        PinnedUpdateDownload pinnedUpdateDownload = new PinnedUpdateDownload(serverProfile, new Function0() { // from class: com.example.xie.workbench.MainScreensKt$AccountScreen$14$1$file$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainScreensKt$AccountScreen$14$1$file$1$1.invokeSuspend$lambda$0(coroutineContext);
            }
        });
        File file = new File(this.$context.getApplicationInfo().sourceDir);
        File file2 = new File(this.$context.getCacheDir(), "app-updates");
        String packageName = this.$context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        C19051 c19051 = new C19051(pinnedUpdateDownload);
        final Context context = this.$context;
        final AppUpdate appUpdate = this.$release;
        AndroidUpdatePreparer androidUpdatePreparer = new AndroidUpdatePreparer(file, file2, packageName, c19051, new Function1() { // from class: com.example.xie.workbench.MainScreensKt$AccountScreen$14$1$file$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return MainScreensKt$AccountScreen$14$1$file$1$1.invokeSuspend$lambda$1(context, appUpdate, (File) obj2);
            }
        });
        AppUpdate appUpdate2 = this.$release;
        final CoroutineContext coroutineContext2 = this.$task;
        return androidUpdatePreparer.prepare(appUpdate2, new Function0() { // from class: com.example.xie.workbench.MainScreensKt$AccountScreen$14$1$file$1$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainScreensKt$AccountScreen$14$1$file$1$1.invokeSuspend$lambda$2(coroutineContext2);
            }
        }, this.$progress);
    }

    static final Unit invokeSuspend$lambda$0(CoroutineContext coroutineContext) {
        JobKt.ensureActive(coroutineContext);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.MainScreensKt$AccountScreen$14$1$file$1$1$1 */
    /* JADX INFO: compiled from: MainScreens.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    static final /* synthetic */ class C19051 extends FunctionReferenceImpl implements Function5<String, File, Long, String, Function1<? super Integer, ? extends Unit>, Unit> {
        C19051(Object obj) {
            super(5, obj, PinnedUpdateDownload.class, "download", "download(Ljava/lang/String;Ljava/io/File;JLjava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(String str, File file, Long l, String str2, Function1<? super Integer, ? extends Unit> function1) throws NoSuchAlgorithmException, IOException, KeyManagementException {
            invoke(str, file, l.longValue(), str2, (Function1<? super Integer, Unit>) function1);
            return Unit.INSTANCE;
        }

        public final void invoke(String p0, File p1, long j, String p3, Function1<? super Integer, Unit> p4) throws NoSuchAlgorithmException, IOException, KeyManagementException {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            Intrinsics.checkNotNullParameter(p3, "p3");
            Intrinsics.checkNotNullParameter(p4, "p4");
            ((PinnedUpdateDownload) this.receiver).download(p0, p1, j, p3, p4);
        }
    }

    static final Unit invokeSuspend$lambda$1(Context context, AppUpdate appUpdate, File file) throws PackageManager.NameNotFoundException {
        AndroidUpdateInstaller.INSTANCE.verify(context, file, appUpdate.getVersion());
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$2(CoroutineContext coroutineContext) {
        JobKt.ensureActive(coroutineContext);
        return Unit.INSTANCE;
    }
}
