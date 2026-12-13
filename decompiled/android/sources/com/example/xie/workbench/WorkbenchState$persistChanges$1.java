package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.Result;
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
import kotlinx.coroutines.Deferred;

/* compiled from: WorkbenchState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchState$persistChanges$1", m455f = "WorkbenchState.kt", m456i = {}, m457l = {670}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class WorkbenchState$persistChanges$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $onSaved;
    final /* synthetic */ Deferred<Result<Unit>> $pending;
    final /* synthetic */ long $serial;
    final /* synthetic */ String $success;
    int label;
    final /* synthetic */ WorkbenchState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    WorkbenchState$persistChanges$1(Deferred<Result<Unit>> deferred, long j, WorkbenchState workbenchState, String str, Function1<? super Boolean, Unit> function1, Continuation<? super WorkbenchState$persistChanges$1> continuation) {
        super(2, continuation);
        this.$pending = deferred;
        this.$serial = j;
        this.this$0 = workbenchState;
        this.$success = str;
        this.$onSaved = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkbenchState$persistChanges$1(this.$pending, this.$serial, this.this$0, this.$success, this.$onSaved, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkbenchState$persistChanges$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$pending.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Object value = ((Result) obj).getValue();
        long j2 = this.$serial;
        j = this.this$0.saveSerial;
        if (j2 == j) {
            this.this$0.setStorageBusy(false);
            this.this$0.setStorageError(Result.m8702isFailureimpl(value) ? "保存失败：请检查手机空间后重试。当前内容仍在页面中，尚未确认写入。" : null);
        }
        if (Result.m8703isSuccessimpl(value) && (str = this.$success) != null) {
            this.this$0.setSnackbar(str);
        }
        Function1<Boolean, Unit> function1 = this.$onSaved;
        if (function1 != null) {
            function1.invoke(Boxing.boxBoolean(Result.m8703isSuccessimpl(value)));
        }
        return Unit.INSTANCE;
    }
}
