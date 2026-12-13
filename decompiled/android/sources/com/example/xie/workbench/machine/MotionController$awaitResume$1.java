package com.example.xie.workbench.machine;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: MotionController.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 1, 2, 2, 3, 3, 3}, m457l = {734, 734, 737, 739}, m458m = "awaitResume", m459n = {PDPageLabelRange.STYLE_ROMAN_LOWER, PDPageLabelRange.STYLE_ROMAN_LOWER, PDPageLabelRange.STYLE_ROMAN_LOWER, "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "plan", OperatorName.CLOSE_AND_STROKE}, m460s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
final class MotionController$awaitResume$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$awaitResume$1(MotionController motionController, Continuation<? super MotionController$awaitResume$1> continuation) {
        super(continuation);
        this.this$0 = motionController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object awaitResume;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        awaitResume = this.this$0.awaitResume(null, this);
        return awaitResume;
    }
}
