package com.example.xie.workbench;

import androidx.compose.runtime.MutableState;
import com.example.xie.workbench.auth.AuthorizationFailure;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FeedbackDialog.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.FeedbackDialogKt$FeedbackDialog$send$1$1$1", m455f = "FeedbackDialog.kt", m456i = {}, m457l = {48}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class FeedbackDialogKt$FeedbackDialog$send$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<String> $contact$delegate;
    final /* synthetic */ MutableState<String> $description$delegate;
    final /* synthetic */ MutableState<String> $message$delegate;
    final /* synthetic */ Function0<Unit> $onSubmitted;
    final /* synthetic */ Function3<String, String, Continuation<? super Unit>, Object> $submit;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FeedbackDialogKt$FeedbackDialog$send$1$1$1(Function3<? super String, ? super String, ? super Continuation<? super Unit>, ? extends Object> function3, Function0<Unit> function0, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super FeedbackDialogKt$FeedbackDialog$send$1$1$1> continuation) {
        super(2, continuation);
        this.$submit = function3;
        this.$onSubmitted = function0;
        this.$description$delegate = mutableState;
        this.$contact$delegate = mutableState2;
        this.$message$delegate = mutableState3;
        this.$busy$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedbackDialogKt$FeedbackDialog$send$1$1$1(this.$submit, this.$onSubmitted, this.$description$delegate, this.$contact$delegate, this.$message$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FeedbackDialogKt$FeedbackDialog$send$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String FeedbackDialog$lambda$2;
        String FeedbackDialog$lambda$6;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function3<String, String, Continuation<? super Unit>, Object> function3 = this.$submit;
                    FeedbackDialog$lambda$2 = FeedbackDialogKt.FeedbackDialog$lambda$2(this.$description$delegate);
                    String obj2 = StringsKt.trim((CharSequence) FeedbackDialog$lambda$2).toString();
                    FeedbackDialog$lambda$6 = FeedbackDialogKt.FeedbackDialog$lambda$6(this.$contact$delegate);
                    String obj3 = StringsKt.trim((CharSequence) FeedbackDialog$lambda$6).toString();
                    this.label = 1;
                    if (function3.invoke(obj2, obj3, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.$onSubmitted.invoke();
            } catch (Exception e) {
                if (e instanceof CancellationException) {
                    throw e;
                }
                MutableState<String> mutableState = this.$message$delegate;
                if ((e instanceof AuthorizationFailure) && Intrinsics.areEqual(((AuthorizationFailure) e).getCode(), "HTTP_429")) {
                    str = "提交过于频繁，请稍后重试";
                } else {
                    str = ((e instanceof AuthorizationFailure) && Intrinsics.areEqual(((AuthorizationFailure) e).getCode(), "TLS_UNTRUSTED")) ? "服务器验证失败，请稍后重试" : "提交失败，请检查网络后重试";
                }
                mutableState.setValue(str);
            }
            return Unit.INSTANCE;
        } finally {
            FeedbackDialogKt.FeedbackDialog$lambda$13(this.$busy$delegate, false);
        }
    }
}
