package com.example.xie.workbench.machine;

import com.example.xie.workbench.machine.MotionAuthority;
import com.example.xie.workbench.machine.WritePermitVerifier;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.opencv.videoio.Videoio;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$authorizeAndCheck$2$request$1$1", m455f = "MotionController.kt", m456i = {0}, m457l = {Videoio.CAP_PROP_XI_KNEEPOINT1}, m458m = "invokeSuspend", m459n = {"$i$a$-runCatching-MotionController$authorizeAndCheck$2$request$1$1$1"}, m460s = {"I$0"})
/* loaded from: classes2.dex */
final class MotionController$authorizeAndCheck$2$request$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends WritePermitVerifier.VerifiedPlan>>, Object> {
    final /* synthetic */ MotionAuthority.Lease $lease;
    final /* synthetic */ MotionPlan $plan;
    int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$authorizeAndCheck$2$request$1$1(MotionAuthority.Lease lease, MotionPlan motionPlan, Continuation<? super MotionController$authorizeAndCheck$2$request$1$1> continuation) {
        super(2, continuation);
        this.$lease = lease;
        this.$plan = motionPlan;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MotionController$authorizeAndCheck$2$request$1$1(this.$lease, this.$plan, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends WritePermitVerifier.VerifiedPlan>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<WritePermitVerifier.VerifiedPlan>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<WritePermitVerifier.VerifiedPlan>> continuation) {
        return ((MotionController$authorizeAndCheck$2$request$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m8696constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MotionAuthority.Lease lease = this.$lease;
                MotionPlan motionPlan = this.$plan;
                Result.Companion companion = Result.INSTANCE;
                this.I$0 = 0;
                this.label = 1;
                obj = lease.issue(motionPlan, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            m8696constructorimpl = Result.m8696constructorimpl((WritePermitVerifier.VerifiedPlan) obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        Result m8695boximpl = Result.m8695boximpl(m8696constructorimpl);
        Object value = m8695boximpl.getValue();
        if (!(Result.m8699exceptionOrNullimpl(value) instanceof CancellationException)) {
            return m8695boximpl;
        }
        Throwable m8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(value);
        Intrinsics.checkNotNull(m8699exceptionOrNullimpl);
        throw m8699exceptionOrNullimpl;
    }
}
