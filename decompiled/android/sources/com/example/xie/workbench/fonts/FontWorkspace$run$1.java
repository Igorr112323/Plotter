package com.example.xie.workbench.fonts;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$run$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {1061}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class FontWorkspace$run$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super Unit>, Object> $action;
    final /* synthetic */ Function1<Boolean, Unit> $onFinished;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FontWorkspace$run$1(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Function1<? super Boolean, Unit> function12, FontWorkspace fontWorkspace, Continuation<? super FontWorkspace$run$1> continuation) {
        super(2, continuation);
        this.$action = function1;
        this.$onFinished = function12;
        this.this$0 = fontWorkspace;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FontWorkspace$run$1(this.$action, this.$onFinished, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FontWorkspace$run$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function1<Continuation<? super Unit>, Object> function1 = this.$action;
                    this.label = 1;
                    if (function1.invoke(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Function1<Boolean, Unit> function12 = this.$onFinished;
                if (function12 != null) {
                    function12.invoke(Boxing.boxBoolean(true));
                }
            } catch (Exception e) {
                if (!(e instanceof CancellationException)) {
                    FontWorkspace fontWorkspace = this.this$0;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "操作失败";
                    }
                    fontWorkspace.setError(message);
                    this.this$0.setStatus(null);
                    Function1<Boolean, Unit> function13 = this.$onFinished;
                    if (function13 != null) {
                        function13.invoke(Boxing.boxBoolean(false));
                    }
                } else {
                    throw e;
                }
            }
            return Unit.INSTANCE;
        } finally {
            this.this$0.setBusy(false);
        }
    }
}
