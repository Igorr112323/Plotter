package com.example.xie.workbench.machine;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: MotionController.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 4}, m457l = {1057, 1058, 1059, 1068, 1071}, m458m = "executeStopReturn", m459n = {PDPageLabelRange.STYLE_ROMAN_LOWER, "recovery", "valid", PDPageLabelRange.STYLE_ROMAN_LOWER, "recovery", "valid", OperatorName.SET_FLATNESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "recovery", "valid", PDPageLabelRange.STYLE_ROMAN_LOWER, "recovery", "valid", PDPageLabelRange.STYLE_ROMAN_LOWER, "recovery", "valid", "e"}, m460s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes2.dex */
final class MotionController$executeStopReturn$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$executeStopReturn$1(MotionController motionController, Continuation<? super MotionController$executeStopReturn$1> continuation) {
        super(continuation);
        this.this$0 = motionController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object executeStopReturn;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        executeStopReturn = this.this$0.executeStopReturn(null, null, null, this);
        return executeStopReturn;
    }
}
