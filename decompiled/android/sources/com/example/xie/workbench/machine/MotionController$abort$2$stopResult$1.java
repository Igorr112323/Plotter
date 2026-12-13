package com.example.xie.workbench.machine;

import com.google.zxing.pdf417.PDF417Common;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MotionController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$abort$2$stopResult$1", m455f = "MotionController.kt", m456i = {0, 0, 0}, m457l = {PDF417Common.NUMBER_OF_CODEWORDS}, m458m = "invokeSuspend", m459n = {"$this$withContext", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-MotionController$abort$2$stopResult$1$1"}, m460s = {"L$0", "L$1", "I$0"})
final class MotionController$abort$2$stopResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Boolean>>, Object> {

    /* JADX INFO: renamed from: $r */
    final /* synthetic */ GrblReadGateway f324$r;
    final /* synthetic */ boolean $stoppedByUser;
    final /* synthetic */ boolean $wasSending;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$abort$2$stopResult$1(boolean z, boolean z2, GrblReadGateway grblReadGateway, Continuation<? super MotionController$abort$2$stopResult$1> continuation) {
        super(2, continuation);
        this.$stoppedByUser = z;
        this.$wasSending = z2;
        this.f324$r = grblReadGateway;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MotionController$abort$2$stopResult$1 motionController$abort$2$stopResult$1 = new MotionController$abort$2$stopResult$1(this.$stoppedByUser, this.$wasSending, this.f324$r, continuation);
        motionController$abort$2$stopResult$1.L$0 = obj;
        return motionController$abort$2$stopResult$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Boolean>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<Boolean>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Boolean>> continuation) {
        return ((MotionController$abort$2$stopResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM8696constructorimpl;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean zAbort = true;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z = this.$stoppedByUser;
                boolean z2 = this.$wasSending;
                GrblReadGateway grblReadGateway = this.f324$r;
                Result.Companion companion = Result.INSTANCE;
                if (!z || z2) {
                    if (z) {
                        if (grblReadGateway != null) {
                            long j = grblReadGateway.getRequiresCommandBoundaryStop() ? 12000L : 4000L;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.I$0 = 0;
                            this.label = 1;
                            obj = grblReadGateway.stopAfterHold(j, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else if (grblReadGateway != null) {
                        zAbort = grblReadGateway.abort();
                    }
                }
                objM8696constructorimpl = Result.m8696constructorimpl(Boxing.boxBoolean(zAbort));
                return Result.m8695boximpl(objM8696constructorimpl);
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            zAbort = ((Boolean) obj).booleanValue();
            objM8696constructorimpl = Result.m8696constructorimpl(Boxing.boxBoolean(zAbort));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m8695boximpl(objM8696constructorimpl);
    }
}
