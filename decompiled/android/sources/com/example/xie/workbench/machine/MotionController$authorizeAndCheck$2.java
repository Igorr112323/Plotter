package com.example.xie.workbench.machine;

import com.example.xie.workbench.machine.MotionAuthority;
import com.example.xie.workbench.machine.MotionController;
import com.example.xie.workbench.machine.WritePermitVerifier;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import org.opencv.videoio.Videoio;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "Lcom/example/xie/workbench/machine/MachineFrame;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$authorizeAndCheck$2", m455f = "MotionController.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 7, 8, 8, 8, 8, 9, 9, 9, 9}, m457l = {578, Videoio.CAP_PROP_XI_FREE_FFS_SIZE, Videoio.CAP_PROP_XI_SENSOR_FEATURE_SELECTOR, Videoio.CAP_PROP_XI_SENSOR_FEATURE_VALUE, Videoio.CAP_PROP_XI_TEST_PATTERN_GENERATOR_SELECTOR, 597, 597, Videoio.CAP_PROP_XI_REGION_MODE, Videoio.CAP_PROP_XI_SENSOR_BOARD_TEMP, Videoio.CAP_PROP_XI_SENSOR_BOARD_TEMP}, m458m = "invokeSuspend", m459n = {"$this$coroutineScope", "request", "inspection", "generation", "$this$coroutineScope", "request", "inspection", "verified", "generation", "grantedAt", "$this$coroutineScope", "request", "inspection", "verified", "checked", "generation", "grantedAt", "$this$coroutineScope", "request", "inspection", "verified", "checked", "generation", "grantedAt", "$this$coroutineScope", "request", "inspection", "verified", "checked", "generation", "grantedAt", "$this$coroutineScope", "request", "inspection", "generation", "$this$coroutineScope", "request", "inspection", "generation", "$this$coroutineScope", "request", "inspection", "e", "generation", "$this$coroutineScope", "request", "inspection", "generation", "$this$coroutineScope", "request", "inspection", "generation"}, m460s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0"})
/* loaded from: classes2.dex */
final class MotionController$authorizeAndCheck$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends WritePermitVerifier.VerifiedPlan, ? extends MachineFrame>>, Object> {
    final /* synthetic */ MotionAuthority.Lease $authorization;
    final /* synthetic */ MotionPlan $plan;
    final /* synthetic */ Deferred<Result<WritePermitVerifier.VerifiedPlan>> $preparedRequest;

    /* renamed from: $r */
    final /* synthetic */ GrblReadGateway f325$r;
    final /* synthetic */ MotionPlan $stoppedParent;
    long J$0;
    long J$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$authorizeAndCheck$2(MotionPlan motionPlan, MotionController motionController, GrblReadGateway grblReadGateway, Deferred<Result<WritePermitVerifier.VerifiedPlan>> deferred, MotionAuthority.Lease lease, MotionPlan motionPlan2, Continuation<? super MotionController$authorizeAndCheck$2> continuation) {
        super(2, continuation);
        this.$stoppedParent = motionPlan;
        this.this$0 = motionController;
        this.f325$r = grblReadGateway;
        this.$preparedRequest = deferred;
        this.$authorization = lease;
        this.$plan = motionPlan2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MotionController$authorizeAndCheck$2 motionController$authorizeAndCheck$2 = new MotionController$authorizeAndCheck$2(this.$stoppedParent, this.this$0, this.f325$r, this.$preparedRequest, this.$authorization, this.$plan, continuation);
        motionController$authorizeAndCheck$2.L$0 = obj;
        return motionController$authorizeAndCheck$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends WritePermitVerifier.VerifiedPlan, ? extends MachineFrame>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<WritePermitVerifier.VerifiedPlan, MachineFrame>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<WritePermitVerifier.VerifiedPlan, MachineFrame>> continuation) {
        return ((MotionController$authorizeAndCheck$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x03a6, code lost:
    
        if (kotlinx.coroutines.JobKt.cancelAndJoin(r5, r25) == r8) goto L145;
     */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00db: MOVE (r3 I:??[long, double]) = (r5 I:??[long, double]), block:B:136:0x00db */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00e1: MOVE (r3 I:??[long, double]) = (r5 I:??[long, double]), block:B:134:0x00e1 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x034c A[Catch: all -> 0x00da, Exception -> 0x00e0, TRY_ENTER, TryCatch #10 {Exception -> 0x00e0, all -> 0x00da, blocks: (B:48:0x00d3, B:50:0x01d2, B:94:0x01a2, B:97:0x01b4, B:101:0x034c, B:102:0x0358), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0169 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01f1 A[Catch: all -> 0x0346, Exception -> 0x0349, TryCatch #7 {Exception -> 0x0349, all -> 0x0346, blocks: (B:53:0x01e5, B:55:0x01f1, B:57:0x01fb, B:59:0x0203, B:63:0x023a, B:65:0x0248, B:68:0x0274, B:69:0x027c, B:72:0x032c, B:73:0x0338, B:74:0x0339, B:75:0x0345), top: B:52:0x01e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0339 A[Catch: all -> 0x0346, Exception -> 0x0349, TryCatch #7 {Exception -> 0x0349, all -> 0x0346, blocks: (B:53:0x01e5, B:55:0x01f1, B:57:0x01fb, B:59:0x0203, B:63:0x023a, B:65:0x0248, B:68:0x0274, B:69:0x027c, B:72:0x032c, B:73:0x0338, B:74:0x0339, B:75:0x0345), top: B:52:0x01e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 1008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController$authorizeAndCheck$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$current(MotionController motionController, MotionPlan motionPlan, MotionPlan motionPlan2) {
        MotionController.Endpoint endpoint;
        boolean z;
        boolean z2;
        endpoint = motionController.endpoint;
        if (Intrinsics.areEqual(endpoint.getConnectionKey(), motionPlan.getConnectionKey())) {
            if (motionPlan2 == null) {
                z2 = motionController.invalidated;
                z = !z2;
            } else {
                z = motionController.recoveryAllowed;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }
}
