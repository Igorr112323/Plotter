package com.example.xie.workbench.machine;

import androidx.compose.animation.core.AnimationKt;
import com.example.xie.workbench.machine.MotionAuthority;
import com.example.xie.workbench.machine.WritePermitVerifier;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$prepareStopReturn$request$1", m455f = "MotionController.kt", m456i = {0, 1}, m457l = {850, 852}, m458m = "invokeSuspend", m459n = {"$i$a$-runCatching-MotionController$prepareStopReturn$request$1$1", "$i$a$-runCatching-MotionController$prepareStopReturn$request$1$1"}, m460s = {"I$0", "I$0"})
/* loaded from: classes2.dex */
final class MotionController$prepareStopReturn$request$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends WritePermitVerifier.VerifiedPlan>>, Object> {
    final /* synthetic */ MotionAuthority.Lease $authorization;
    final /* synthetic */ long $generation;
    final /* synthetic */ MotionPlan $parent;

    /* renamed from: $r */
    final /* synthetic */ GrblReadGateway f332$r;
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
        this.f332$r = grblReadGateway;
        this.$generation = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MotionController$prepareStopReturn$request$1(this.$authorization, this.$recovery, this.this$0, this.$parent, this.f332$r, this.$generation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends WritePermitVerifier.VerifiedPlan>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<WritePermitVerifier.VerifiedPlan>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<WritePermitVerifier.VerifiedPlan>> continuation) {
        return ((MotionController$prepareStopReturn$request$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00d9 A[Catch: all -> 0x010d, TryCatch #0 {all -> 0x010d, blocks: (B:7:0x0026, B:9:0x00c4, B:10:0x00d2, B:12:0x00d9, B:14:0x00df, B:15:0x00ea, B:22:0x00ef, B:23:0x00f8, B:27:0x004e, B:29:0x009b, B:32:0x00a9, B:37:0x00f9, B:38:0x0102, B:40:0x006c, B:42:0x0074, B:46:0x0103, B:47:0x010c), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ef A[Catch: all -> 0x010d, TryCatch #0 {all -> 0x010d, blocks: (B:7:0x0026, B:9:0x00c4, B:10:0x00d2, B:12:0x00d9, B:14:0x00df, B:15:0x00ea, B:22:0x00ef, B:23:0x00f8, B:27:0x004e, B:29:0x009b, B:32:0x00a9, B:37:0x00f9, B:38:0x0102, B:40:0x006c, B:42:0x0074, B:46:0x0103, B:47:0x010c), top: B:2:0x000e }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController$prepareStopReturn$request$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final String invokeSuspend$lambda$5$lambda$4$lambda$3(MotionController motionController) {
        long j;
        long nanoTime = System.nanoTime();
        j = motionController.stopRequestedAt;
        return "停止回程准备完成；点击后" + ((nanoTime - j) / AnimationKt.MillisToNanos) + "ms";
    }
}
