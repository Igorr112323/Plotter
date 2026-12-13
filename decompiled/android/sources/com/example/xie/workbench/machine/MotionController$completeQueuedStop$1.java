package com.example.xie.workbench.machine;

import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: MotionController.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, m457l = {891, 896}, m458m = "completeQueuedStop", m459n = {PDPageLabelRange.STYLE_ROMAN_LOWER, "parent", "recovery", "error", "capture", "snapshot", "elapsed", PDPageLabelRange.STYLE_ROMAN_LOWER, "parent", "recovery", "error", "capture", "elapsed"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0"})
/* loaded from: classes2.dex */
final class MotionController$completeQueuedStop$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$completeQueuedStop$1(MotionController motionController, Continuation<? super MotionController$completeQueuedStop$1> continuation) {
        super(continuation);
        this.this$0 = motionController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object completeQueuedStop;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        completeQueuedStop = this.this$0.completeQueuedStop(null, null, null, null, this);
        return completeQueuedStop;
    }
}
