package com.example.xie.workbench.machine;

import com.example.xie.workbench.ModePreferences;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001*\u00020\u0005H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "Lkotlin/Pair;", "Lcom/example/xie/workbench/machine/MachineFrame;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$authorizeAndCheck$2$inspection$1", m455f = "MotionController.kt", m456i = {0, 0, 0}, m457l = {570}, m458m = "invokeSuspend", m459n = {"$this$async", "$this$invokeSuspend_u24lambda_u241", "$i$a$-runCatching-MotionController$authorizeAndCheck$2$inspection$1$1"}, m460s = {"L$0", "L$2", "I$0"})
/* loaded from: classes2.dex */
final class MotionController$authorizeAndCheck$2$inspection$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Pair<? extends MachineFrame, ? extends Long>>>, Object> {
    final /* synthetic */ MotionPlan $plan;

    /* renamed from: $r */
    final /* synthetic */ GrblReadGateway f326$r;
    final /* synthetic */ MotionPlan $stoppedParent;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$authorizeAndCheck$2$inspection$1(MotionController motionController, GrblReadGateway grblReadGateway, MotionPlan motionPlan, MotionPlan motionPlan2, Continuation<? super MotionController$authorizeAndCheck$2$inspection$1> continuation) {
        super(2, continuation);
        this.this$0 = motionController;
        this.f326$r = grblReadGateway;
        this.$plan = motionPlan;
        this.$stoppedParent = motionPlan2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MotionController$authorizeAndCheck$2$inspection$1 motionController$authorizeAndCheck$2$inspection$1 = new MotionController$authorizeAndCheck$2$inspection$1(this.this$0, this.f326$r, this.$plan, this.$stoppedParent, continuation);
        motionController$authorizeAndCheck$2$inspection$1.L$0 = obj;
        return motionController$authorizeAndCheck$2$inspection$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Pair<? extends MachineFrame, ? extends Long>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<Pair<MachineFrame, Long>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Pair<MachineFrame, Long>>> continuation) {
        return ((MotionController$authorizeAndCheck$2$inspection$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m8696constructorimpl;
        boolean invokeSuspend$current;
        GrblReadGateway grblReadGateway;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MotionController motionController = this.this$0;
                GrblReadGateway grblReadGateway2 = this.f326$r;
                MotionPlan motionPlan = this.$plan;
                MotionPlan motionPlan2 = this.$stoppedParent;
                Result.Companion companion = Result.INSTANCE;
                invokeSuspend$current = MotionController$authorizeAndCheck$2.invokeSuspend$current(motionController, motionPlan, motionPlan2);
                if (!invokeSuspend$current) {
                    throw new IllegalStateException("连接或任务已改变".toString());
                }
                ModePreferences mode = motionPlan.getSafety().getMode();
                Boolean boxBoolean = Boxing.boxBoolean(motionPlan.getFrame().getCoordinateReportInches());
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = grblReadGateway2;
                this.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.I$0 = 0;
                this.label = 1;
                obj = MotionController.preflight$default(motionController, grblReadGateway2, mode, false, false, boxBoolean, false, false, motionPlan2, this, 100, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                grblReadGateway = grblReadGateway2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                grblReadGateway = (GrblReadGateway) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            m8696constructorimpl = Result.m8696constructorimpl(TuplesKt.m451to((MachineFrame) obj, Boxing.boxLong(grblReadGateway.getLastStatusQueryStartedAt())));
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
