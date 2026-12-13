package com.example.xie.workbench.machine;

import com.example.xie.workbench.machine.MotionAuthority;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$withPermitRenewal$2$renewal$1", m455f = "MotionController.kt", m456i = {0, 0, 0, 1, 1, 1}, m457l = {611, 614}, m458m = "invokeSuspend", m459n = {"$this$launch", "current", "remaining", "$this$launch", "current", "remaining"}, m460s = {"L$0", "L$1", "J$0", "L$0", "L$1", "J$0"})
/* loaded from: classes2.dex */
final class MotionController$withPermitRenewal$2$renewal$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MotionAuthority.Lease $authorization;
    final /* synthetic */ MotionPlan $plan;

    /* renamed from: $r */
    final /* synthetic */ GrblReadGateway f346$r;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$withPermitRenewal$2$renewal$1(MotionController motionController, MotionPlan motionPlan, MotionAuthority.Lease lease, GrblReadGateway grblReadGateway, Continuation<? super MotionController$withPermitRenewal$2$renewal$1> continuation) {
        super(2, continuation);
        this.this$0 = motionController;
        this.$plan = motionPlan;
        this.$authorization = lease;
        this.f346$r = grblReadGateway;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MotionController$withPermitRenewal$2$renewal$1 motionController$withPermitRenewal$2$renewal$1 = new MotionController$withPermitRenewal$2$renewal$1(this.this$0, this.$plan, this.$authorization, this.f346$r, continuation);
        motionController$withPermitRenewal$2$renewal$1.L$0 = obj;
        return motionController$withPermitRenewal$2$renewal$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MotionController$withPermitRenewal$2$renewal$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(kotlin.ranges.RangesKt.coerceAtLeast(r5 - java.lang.Math.min(30000L, r5 / 2), 1L), r11) == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c2, code lost:
    
        if (r12 == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c4, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0162  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00c2 -> B:8:0x00c5). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController$withPermitRenewal$2$renewal$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
