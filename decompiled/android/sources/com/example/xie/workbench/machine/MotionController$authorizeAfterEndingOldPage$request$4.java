package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$authorizeAfterEndingOldPage$request$4", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class MotionController$authorizeAfterEndingOldPage$request$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterruptedPageRecord $record;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$authorizeAfterEndingOldPage$request$4(MotionController motionController, InterruptedPageRecord interruptedPageRecord, Continuation<? super MotionController$authorizeAfterEndingOldPage$request$4> continuation) {
        super(2, continuation);
        this.this$0 = motionController;
        this.$record = interruptedPageRecord;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MotionController$authorizeAfterEndingOldPage$request$4 motionController$authorizeAfterEndingOldPage$request$4 = new MotionController$authorizeAfterEndingOldPage$request$4(this.this$0, this.$record, continuation);
        motionController$authorizeAfterEndingOldPage$request$4.L$0 = obj;
        return motionController$authorizeAfterEndingOldPage$request$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MotionController$authorizeAfterEndingOldPage$request$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MotionJobStore motionJobStore;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MotionController motionController = this.this$0;
        InterruptedPageRecord interruptedPageRecord = this.$record;
        try {
            Result.Companion companion = Result.INSTANCE;
            motionJobStore = motionController.store;
            motionJobStore.finishRecovery(interruptedPageRecord);
            Result.m8696constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
