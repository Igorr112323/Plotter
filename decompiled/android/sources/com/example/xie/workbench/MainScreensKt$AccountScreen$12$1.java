package com.example.xie.workbench;

import android.content.Context;
import com.example.xie.BuildConfig;
import com.example.xie.workbench.auth.AppUpdate;
import com.example.xie.workbench.auth.AppUpdateClient;
import com.example.xie.workbench.auth.AuthenticationState;
import com.example.xie.workbench.auth.HttpsAuthorizationTransport;
import com.example.xie.workbench.auth.ServerProfile;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: MainScreens.kt */
@Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/auth/AppUpdate;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.MainScreensKt$AccountScreen$12$1", m455f = "MainScreens.kt", m456i = {}, m457l = {171}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class MainScreensKt$AccountScreen$12$1 extends SuspendLambda implements Function1<Continuation<? super AppUpdate>, Object> {
    final /* synthetic */ AuthenticationState $auth;
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainScreensKt$AccountScreen$12$1(AuthenticationState authenticationState, Context context, Continuation<? super MainScreensKt$AccountScreen$12$1> continuation) {
        super(1, continuation);
        this.$auth = authenticationState;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MainScreensKt$AccountScreen$12$1(this.$auth, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super AppUpdate> continuation) {
        return ((MainScreensKt$AccountScreen$12$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: MainScreens.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/auth/AppUpdate;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.MainScreensKt$AccountScreen$12$1$1", m455f = "MainScreens.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.MainScreensKt$AccountScreen$12$1$1 */
    static final class C12051 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AppUpdate>, Object> {
        final /* synthetic */ AuthenticationState $auth;
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12051(AuthenticationState authenticationState, Context context, Continuation<? super C12051> continuation) {
            super(2, continuation);
            this.$auth = authenticationState;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12051(this.$auth, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AppUpdate> continuation) {
            return ((C12051) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ServerProfile bundled;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AuthenticationState authenticationState = this.$auth;
            if (authenticationState == null || (bundled = authenticationState.getProfile()) == null) {
                ServerProfile.Companion companion = ServerProfile.INSTANCE;
                Context applicationContext = this.$context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                bundled = companion.bundled(applicationContext);
            }
            return new AppUpdateClient(new HttpsAuthorizationTransport(bundled, null, 2, null), bundled.getUrl()).check(BuildConfig.VERSION_NAME);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        this.label = 1;
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new C12051(this.$auth, this.$context, null), this);
        return withContext == coroutine_suspended ? coroutine_suspended : withContext;
    }
}
