package com.example.xie.workbench;

import com.example.xie.workbench.auth.AccountStatus;
import com.example.xie.workbench.auth.AuthenticationState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: compiled from: MainScreens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/auth/AccountStatus;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.MainScreensKt$AccountScreen$3$1", m455f = "MainScreens.kt", m456i = {}, m457l = {Imgproc.COLOR_RGBA2YUV_YVYU}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class MainScreensKt$AccountScreen$3$1 extends SuspendLambda implements Function1<Continuation<? super AccountStatus>, Object> {
    final /* synthetic */ AuthenticationState $auth;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainScreensKt$AccountScreen$3$1(AuthenticationState authenticationState, Continuation<? super MainScreensKt$AccountScreen$3$1> continuation) {
        super(1, continuation);
        this.$auth = authenticationState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MainScreensKt$AccountScreen$3$1(this.$auth, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super AccountStatus> continuation) {
        return ((MainScreensKt$AccountScreen$3$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
        Object objAccountStatus$app = this.$auth.accountStatus$app(this);
        return objAccountStatus$app == coroutine_suspended ? coroutine_suspended : objAccountStatus$app;
    }
}
