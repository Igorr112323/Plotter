package com.example.xie.workbench.machine;

import androidx.compose.animation.core.AnimationKt;
import com.example.xie.workbench.SessionLog;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: MotionController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$prepareStopReturn$request$1", m455f = "MotionController.kt", m456i = {0, 1}, m457l = {850, 852}, m458m = "invokeSuspend", m459n = {"$i$a$-runCatching-MotionController$prepareStopReturn$request$1$1", "$i$a$-runCatching-MotionController$prepareStopReturn$request$1$1"}, m460s = {"I$0", "I$0"})
final class MotionController$prepareStopReturn$request$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends WritePermitVerifier.VerifiedPlan>>, Object> {
    final /* synthetic */ MotionAuthority.Lease $authorization;
    final /* synthetic */ long $generation;
    final /* synthetic */ MotionPlan $parent;

    /* JADX INFO: renamed from: $r */
    final /* synthetic */ GrblReadGateway f334$r;
    final /* synthetic */ MotionPlan $recovery;
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$prepareStopReturn$request$1(MotionAuthority.Lease lease, MotionPlan motionPlan, MotionController motionController, MotionPlan motionPlan2, GrblReadGateway grblReadGateway, long j, Continuation<? super MotionController$prepareStopReturn$request$1> continuation) {
        super(2, continuation);
        this.$authorization = lease;
        this.$recovery = motionPlan;
        this.this$0 = motionController;
        this.$parent = motionPlan2;
        this.f334$r = grblReadGateway;
        this.$generation = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MotionController$prepareStopReturn$request$1(this.$authorization, this.$recovery, this.this$0, this.$parent, this.f334$r, this.$generation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends WritePermitVerifier.VerifiedPlan>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<WritePermitVerifier.VerifiedPlan>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<WritePermitVerifier.VerifiedPlan>> continuation) {
        return ((MotionController$prepareStopReturn$request$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d9 A[Catch: all -> 0x010d, TryCatch #0 {all -> 0x010d, blocks: (B:7:0x0026, B:28:0x00c4, B:30:0x00d2, B:32:0x00d9, B:34:0x00df, B:35:0x00ea, B:36:0x00ef, B:37:0x00f8, B:12:0x004e, B:21:0x009b, B:24:0x00a9, B:38:0x00f9, B:39:0x0102, B:15:0x006c, B:17:0x0074, B:40:0x0103, B:41:0x010c), top: B:49:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00df A[Catch: all -> 0x010d, TryCatch #0 {all -> 0x010d, blocks: (B:7:0x0026, B:28:0x00c4, B:30:0x00d2, B:32:0x00d9, B:34:0x00df, B:35:0x00ea, B:36:0x00ef, B:37:0x00f8, B:12:0x004e, B:21:0x009b, B:24:0x00a9, B:38:0x00f9, B:39:0x0102, B:15:0x006c, B:17:0x0074, B:40:0x0103, B:41:0x010c), top: B:49:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ef A[Catch: all -> 0x010d, TryCatch #0 {all -> 0x010d, blocks: (B:7:0x0026, B:28:0x00c4, B:30:0x00d2, B:32:0x00d9, B:34:0x00df, B:35:0x00ea, B:36:0x00ef, B:37:0x00f8, B:12:0x004e, B:21:0x009b, B:24:0x00a9, B:38:0x00f9, B:39:0x0102, B:15:0x006c, B:17:0x0074, B:40:0x0103, B:41:0x010c), top: B:49:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0128 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0129  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM8696constructorimpl;
        Result resultM8695boximpl;
        Object value;
        MotionAuthority.Lease lease;
        MotionController motionController;
        MotionPlan motionPlan;
        GrblReadGateway grblReadGateway;
        long j;
        MotionPlan motionPlan2;
        int i;
        MotionPlan motionPlan3;
        MotionController motionController2;
        long j2;
        Object objIssue;
        long j3;
        GrblReadGateway grblReadGateway2;
        MotionPlan motionPlan4;
        MotionController motionController3;
        final MotionController motionController4;
        SessionLog sessionLog;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        WritePermitVerifier.VerifiedPlan verifiedPlan = null;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    i = this.I$0;
                    long j4 = this.J$0;
                    GrblReadGateway grblReadGateway3 = (GrblReadGateway) this.L$4;
                    MotionPlan motionPlan5 = (MotionPlan) this.L$3;
                    MotionController motionController5 = (MotionController) this.L$2;
                    MotionPlan motionPlan6 = (MotionPlan) this.L$1;
                    lease = (MotionAuthority.Lease) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    grblReadGateway = grblReadGateway3;
                    motionPlan2 = motionPlan6;
                    motionPlan = motionPlan5;
                    motionController = motionController5;
                    j = j4;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j3 = this.J$0;
                    grblReadGateway2 = (GrblReadGateway) this.L$3;
                    motionPlan4 = (MotionPlan) this.L$2;
                    motionController3 = (MotionController) this.L$1;
                    MotionAuthority.Lease lease2 = (MotionAuthority.Lease) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    lease = lease2;
                    objIssue = obj;
                }
                j2 = j3;
                grblReadGateway = grblReadGateway2;
                motionPlan3 = motionPlan4;
                motionController2 = motionController3;
                verifiedPlan = (WritePermitVerifier.VerifiedPlan) objIssue;
                motionController4 = motionController2;
                if (MotionController.prepareStopReturn$current$62(motionController2, motionPlan3, grblReadGateway, j2, lease)) {
                    sessionLog = motionController4.sessionLog;
                    if (sessionLog != null) {
                        sessionLog.recordDiagnostic$app("响应耗时", new Function0() { // from class: com.example.xie.workbench.machine.MotionController$prepareStopReturn$request$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MotionController$prepareStopReturn$request$1.invokeSuspend$lambda$5$lambda$4$lambda$3(motionController4);
                            }
                        });
                    }
                    objM8696constructorimpl = Result.m8696constructorimpl(verifiedPlan);
                    resultM8695boximpl = Result.m8695boximpl(objM8696constructorimpl);
                    value = resultM8695boximpl.getValue();
                    if (!(Result.m8699exceptionOrNullimpl(value) instanceof CancellationException)) {
                        return resultM8695boximpl;
                    }
                    Throwable thM8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(value);
                    Intrinsics.checkNotNull(thM8699exceptionOrNullimpl);
                    throw thM8699exceptionOrNullimpl;
                }
                throw new IllegalStateException("停止恢复已取消".toString());
            }
            ResultKt.throwOnFailure(obj);
            lease = this.$authorization;
            MotionPlan motionPlan7 = this.$recovery;
            motionController = this.this$0;
            motionPlan = this.$parent;
            grblReadGateway = this.f334$r;
            j = this.$generation;
            Result.Companion companion = Result.INSTANCE;
            if (!MotionController.prepareStopReturn$current$62(motionController, motionPlan, grblReadGateway, j, lease)) {
                throw new IllegalStateException("停止恢复已取消".toString());
            }
            CoroutineDispatcher io = Dispatchers.getIO();
            MotionController$prepareStopReturn$request$1$1$2 motionController$prepareStopReturn$request$1$1$2 = new MotionController$prepareStopReturn$request$1$1$2(motionController, motionPlan7, null);
            this.L$0 = lease;
            this.L$1 = motionPlan7;
            this.L$2 = motionController;
            this.L$3 = motionPlan;
            this.L$4 = grblReadGateway;
            this.J$0 = j;
            this.I$0 = 0;
            this.label = 1;
            if (BuildersKt.withContext(io, motionController$prepareStopReturn$request$1$1$2, this) != coroutine_suspended) {
                motionPlan2 = motionPlan7;
                i = 0;
            }
            return coroutine_suspended;
            boolean zPrepareStopReturn$current$62 = MotionController.prepareStopReturn$current$62(motionController, motionPlan, grblReadGateway, j, lease);
            long j5 = j;
            MotionController motionController6 = motionController;
            MotionPlan motionPlan8 = motionPlan;
            if (zPrepareStopReturn$current$62) {
                if (lease != null) {
                    this.L$0 = lease;
                    this.L$1 = motionController6;
                    this.L$2 = motionPlan8;
                    this.L$3 = grblReadGateway;
                    this.L$4 = null;
                    this.J$0 = j5;
                    this.I$0 = i;
                    this.label = 2;
                    objIssue = lease.issue(motionPlan2, this);
                    if (objIssue != coroutine_suspended) {
                        j3 = j5;
                        grblReadGateway2 = grblReadGateway;
                        motionPlan4 = motionPlan8;
                        motionController3 = motionController6;
                        j2 = j3;
                        grblReadGateway = grblReadGateway2;
                        motionPlan3 = motionPlan4;
                        motionController2 = motionController3;
                        verifiedPlan = (WritePermitVerifier.VerifiedPlan) objIssue;
                    }
                    return coroutine_suspended;
                }
                motionPlan3 = motionPlan8;
                motionController2 = motionController6;
                j2 = j5;
                motionController4 = motionController2;
                if (MotionController.prepareStopReturn$current$62(motionController2, motionPlan3, grblReadGateway, j2, lease)) {
                    sessionLog = motionController4.sessionLog;
                    if (sessionLog != null) {
                        sessionLog.recordDiagnostic$app("响应耗时", new Function0() { // from class: com.example.xie.workbench.machine.MotionController$prepareStopReturn$request$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MotionController$prepareStopReturn$request$1.invokeSuspend$lambda$5$lambda$4$lambda$3(motionController4);
                            }
                        });
                    }
                    objM8696constructorimpl = Result.m8696constructorimpl(verifiedPlan);
                    resultM8695boximpl = Result.m8695boximpl(objM8696constructorimpl);
                    value = resultM8695boximpl.getValue();
                    if (!(Result.m8699exceptionOrNullimpl(value) instanceof CancellationException)) {
                        return resultM8695boximpl;
                    }
                    Throwable thM8699exceptionOrNullimpl2 = Result.m8699exceptionOrNullimpl(value);
                    Intrinsics.checkNotNull(thM8699exceptionOrNullimpl2);
                    throw thM8699exceptionOrNullimpl2;
                }
                throw new IllegalStateException("停止恢复已取消".toString());
            }
            throw new IllegalStateException("停止恢复已取消".toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
    }

    static final String invokeSuspend$lambda$5$lambda$4$lambda$3(MotionController motionController) {
        return "停止回程准备完成；点击后" + ((System.nanoTime() - motionController.stopRequestedAt) / AnimationKt.MillisToNanos) + "ms";
    }
}
