package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InterruptedTaskFinalizer.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/machine/InterruptedPageRecord;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishPending$1$record$1", m455f = "InterruptedTaskFinalizer.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class InterruptedTaskFinalizer$finishPending$1$record$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InterruptedPageRecord>, Object> {
    final /* synthetic */ String $key;
    int label;
    final /* synthetic */ InterruptedTaskFinalizer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InterruptedTaskFinalizer$finishPending$1$record$1(InterruptedTaskFinalizer interruptedTaskFinalizer, String str, Continuation<? super InterruptedTaskFinalizer$finishPending$1$record$1> continuation) {
        super(2, continuation);
        this.this$0 = interruptedTaskFinalizer;
        this.$key = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InterruptedTaskFinalizer$finishPending$1$record$1(this.this$0, this.$key, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InterruptedPageRecord> continuation) {
        return ((InterruptedTaskFinalizer$finishPending$1$record$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MotionJobStore motionJobStore;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        motionJobStore = this.this$0.store;
        return motionJobStore.pendingRecovery(this.$key);
    }
}
