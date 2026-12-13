package com.example.xie.workbench.machine;

import androidx.core.app.NotificationCompat;
import androidx.core.view.PointerIconCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$finishStoppedWriting$4", m455f = "MotionController.kt", m456i = {1, 2}, m457l = {PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW, PointerIconCompat.TYPE_ZOOM_OUT, 1025}, m458m = "invokeSuspend", m459n = {NotificationCompat.CATEGORY_STATUS, NotificationCompat.CATEGORY_STATUS}, m460s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
final class MotionController$finishStoppedWriting$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<MachineFrame> $frame;
    final /* synthetic */ MotionPlan $parent;

    /* renamed from: $r */
    final /* synthetic */ GrblReadGateway f329$r;
    Object L$0;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$finishStoppedWriting$4(Ref.ObjectRef<MachineFrame> objectRef, GrblReadGateway grblReadGateway, MotionController motionController, MotionPlan motionPlan, Continuation<? super MotionController$finishStoppedWriting$4> continuation) {
        super(2, continuation);
        this.$frame = objectRef;
        this.f329$r = grblReadGateway;
        this.this$0 = motionController;
        this.$parent = motionPlan;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MotionController$finishStoppedWriting$4(this.$frame, this.f329$r, this.this$0, this.$parent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MotionController$finishStoppedWriting$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a2, code lost:
    
        if (r12.f329$r.recoverStoppedResetAlarm(r12.$parent, new com.example.xie.workbench.machine.MotionController$finishStoppedWriting$4.C13893(r12.this$0, r12.$parent), r12) == r0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0138, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(150, r12) == r0) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0159  */
    /* JADX WARN: Type inference failed for: r5v8, types: [T, com.example.xie.workbench.machine.MachineFrame] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x00ac -> B:13:0x0032). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0125 -> B:13:0x0032). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0138 -> B:13:0x0032). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00ae -> B:13:0x0032). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController$finishStoppedWriting$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: MotionController.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    /* renamed from: com.example.xie.workbench.machine.MotionController$finishStoppedWriting$4$3 */
    static final /* synthetic */ class C13893 extends FunctionReferenceImpl implements Function0<Boolean> {
        final /* synthetic */ MotionPlan $parent;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13893(MotionController motionController, MotionPlan motionPlan) {
            super(0, Intrinsics.Kotlin.class, "valid", "finishStoppedWriting$valid(Lcom/example/xie/workbench/machine/MotionController;Lcom/example/xie/workbench/machine/MotionPlan;)Z", 0);
            this.this$0 = motionController;
            this.$parent = motionPlan;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean finishStoppedWriting$valid;
            finishStoppedWriting$valid = MotionController.finishStoppedWriting$valid(this.this$0, this.$parent);
            return Boolean.valueOf(finishStoppedWriting$valid);
        }
    }

    static final String invokeSuspend$lambda$2() {
        return "已核对停稳复位锁定并恢复空闲，旧书写任务保持作废";
    }
}
