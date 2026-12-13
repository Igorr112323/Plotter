package com.example.xie.workbench.machine;

import com.example.xie.workbench.SessionLog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$completeQueuedStop$2", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class MotionController$completeQueuedStop$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Long $capture;
    final /* synthetic */ long $elapsed;
    final /* synthetic */ MotionPlan $parent;
    final /* synthetic */ MotionPlan $recovery;
    final /* synthetic */ String $snapshot;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$completeQueuedStop$2(MotionController motionController, Long l, MotionPlan motionPlan, long j, MotionPlan motionPlan2, String str, Continuation<? super MotionController$completeQueuedStop$2> continuation) {
        super(2, continuation);
        this.this$0 = motionController;
        this.$capture = l;
        this.$parent = motionPlan;
        this.$elapsed = j;
        this.$recovery = motionPlan2;
        this.$snapshot = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MotionController$completeQueuedStop$2 motionController$completeQueuedStop$2 = new MotionController$completeQueuedStop$2(this.this$0, this.$capture, this.$parent, this.$elapsed, this.$recovery, this.$snapshot, continuation);
        motionController$completeQueuedStop$2.L$0 = obj;
        return motionController$completeQueuedStop$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MotionController$completeQueuedStop$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SessionLog sessionLog;
        MotionJobStore motionJobStore;
        List list;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            sessionLog = this.this$0.sessionLog;
            if (Intrinsics.areEqual(sessionLog != null ? sessionLog.activeDiagnosticSession$app() : null, this.$capture)) {
                MotionController motionController = this.this$0;
                MotionPlan motionPlan = this.$parent;
                long j = this.$elapsed;
                MotionPlan motionPlan2 = this.$recovery;
                String str = this.$snapshot;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    motionJobStore = motionController.store;
                    int acknowledged = motionController.getAcknowledged();
                    list = motionController.writingTimings;
                    motionJobStore.recordDiagnostic(motionPlan, acknowledged, "书写分段耗时：" + CollectionsKt.joinToString$default(list, "；", null, null, 0, null, null, 62, null) + "\n停止分段耗时：停止处理结束=" + j + "ms\n回程任务=" + motionPlan2.getId() + "\n" + str);
                    Result.m8696constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m8696constructorimpl(ResultKt.createFailure(th));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
