package com.example.xie.workbench;

import androidx.compose.runtime.MutableState;
import com.example.xie.workbench.auth.AppUpdate;
import com.example.xie.workbench.auth.AuthorizationFailure;
import java.io.IOException;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.CoroutineScope;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: compiled from: VersionDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.VersionDialogKt$VersionDialog$2$1$2$1$1", m455f = "VersionDialog.kt", m456i = {}, m457l = {Imgproc.COLOR_YUV2BGR}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class VersionDialogKt$VersionDialog$2$1$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ Function1<Continuation<? super AppUpdate>, Object> $check;
    final /* synthetic */ MutableState<Boolean> $failed$delegate;
    final /* synthetic */ MutableState<String> $message$delegate;
    final /* synthetic */ MutableState<AppUpdate> $update$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    VersionDialogKt$VersionDialog$2$1$2$1$1(Function1<? super Continuation<? super AppUpdate>, ? extends Object> function1, MutableState<AppUpdate> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super VersionDialogKt$VersionDialog$2$1$2$1$1> continuation) {
        super(2, continuation);
        this.$check = function1;
        this.$update$delegate = mutableState;
        this.$message$delegate = mutableState2;
        this.$failed$delegate = mutableState3;
        this.$busy$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VersionDialogKt$VersionDialog$2$1$2$1$1(this.$check, this.$update$delegate, this.$message$delegate, this.$failed$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VersionDialogKt$VersionDialog$2$1$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        MutableState<AppUpdate> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableState<AppUpdate> mutableState2 = this.$update$delegate;
                    Function1<Continuation<? super AppUpdate>, Object> function1 = this.$check;
                    this.L$0 = mutableState2;
                    this.label = 1;
                    Object objInvoke = function1.invoke(this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableState = mutableState2;
                    obj = objInvoke;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutableState = (MutableState) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                mutableState.setValue((AppUpdate) obj);
                if (VersionDialogKt.VersionDialog$lambda$6(this.$update$delegate) == null) {
                    this.$message$delegate.setValue("已经是最新版");
                }
            } catch (Exception e) {
                if (!(e instanceof CancellationException)) {
                    VersionDialogKt.VersionDialog$lambda$13(this.$failed$delegate, true);
                    MutableState<String> mutableState3 = this.$message$delegate;
                    if ((e instanceof AuthorizationFailure) && Intrinsics.areEqual(((AuthorizationFailure) e).getCode(), "UPDATE_UNAVAILABLE")) {
                        str = "暂未发布安卓版本，请稍后再试";
                    } else if ((e instanceof AuthorizationFailure) && Intrinsics.areEqual(((AuthorizationFailure) e).getCode(), "TLS_UNTRUSTED")) {
                        str = "服务器验证失败，请稍后重试";
                    } else {
                        str = e instanceof IOException ? "检测失败，请检查网络后重试" : "更新信息无效，请稍后重试";
                    }
                    mutableState3.setValue(str);
                } else {
                    throw e;
                }
            }
            VersionDialogKt.VersionDialog$lambda$4(this.$busy$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            VersionDialogKt.VersionDialog$lambda$4(this.$busy$delegate, false);
            throw th;
        }
    }
}
