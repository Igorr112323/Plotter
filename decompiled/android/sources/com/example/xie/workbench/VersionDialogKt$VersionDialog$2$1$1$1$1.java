package com.example.xie.workbench;

import androidx.compose.runtime.MutableState;
import com.example.xie.workbench.auth.AppUpdate;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VersionDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.VersionDialogKt$VersionDialog$2$1$1$1$1", m455f = "VersionDialog.kt", m456i = {}, m457l = {74}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class VersionDialogKt$VersionDialog$2$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<Boolean> $failed$delegate;
    final /* synthetic */ MutableState<String> $message$delegate;
    final /* synthetic */ Function3<AppUpdate, Function1<? super String, Unit>, Continuation<? super Unit>, Object> $prepare;
    final /* synthetic */ MutableState<AppUpdate> $update$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    VersionDialogKt$VersionDialog$2$1$1$1$1(Function3<? super AppUpdate, ? super Function1<? super String, Unit>, ? super Continuation<? super Unit>, ? extends Object> function3, MutableState<AppUpdate> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super VersionDialogKt$VersionDialog$2$1$1$1$1> continuation) {
        super(2, continuation);
        this.$prepare = function3;
        this.$update$delegate = mutableState;
        this.$message$delegate = mutableState2;
        this.$failed$delegate = mutableState3;
        this.$busy$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VersionDialogKt$VersionDialog$2$1$1$1$1(this.$prepare, this.$update$delegate, this.$message$delegate, this.$failed$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VersionDialogKt$VersionDialog$2$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0081  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strTake;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function3<AppUpdate, Function1<? super String, Unit>, Continuation<? super Unit>, Object> function3 = this.$prepare;
                    AppUpdate appUpdateVersionDialog$lambda$6 = VersionDialogKt.VersionDialog$lambda$6(this.$update$delegate);
                    Intrinsics.checkNotNull(appUpdateVersionDialog$lambda$6);
                    final MutableState<String> mutableState = this.$message$delegate;
                    Function1<? super String, Unit> function1 = new Function1() { // from class: com.example.xie.workbench.VersionDialogKt$VersionDialog$2$1$1$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VersionDialogKt$VersionDialog$2$1$1$1$1.invokeSuspend$lambda$0(mutableState, (String) obj2);
                        }
                    };
                    this.label = 1;
                    if (function3.invoke(appUpdateVersionDialog$lambda$6, function1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.$message$delegate.setValue("请在系统窗口确认安装");
            } catch (Exception e) {
                if (!(e instanceof CancellationException)) {
                    VersionDialogKt.VersionDialog$lambda$13(this.$failed$delegate, true);
                    MutableState<String> mutableState2 = this.$message$delegate;
                    String message = e.getMessage();
                    if (message != null) {
                        String str = message;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= str.length()) {
                                message = null;
                                break;
                            }
                            char cCharAt = str.charAt(i2);
                            if (19968 <= cCharAt && cCharAt < 40960) {
                                break;
                            }
                            i2++;
                        }
                        if (message == null || (strTake = StringsKt.take(message, 180)) == null) {
                            strTake = "更新失败，请重试";
                        }
                    } else {
                        strTake = "更新失败，请重试";
                    }
                    mutableState2.setValue(strTake);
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

    static final Unit invokeSuspend$lambda$0(MutableState mutableState, String str) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }
}
