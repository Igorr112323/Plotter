package com.example.xie.workbench.machine;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: MotionController.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, m457l = {712, 715}, m458m = "readCurrentFrame", m459n = {PDPageLabelRange.STYLE_ROMAN_LOWER, "controllerGeneration", "it", "$i$a$-repeat-MotionController$readCurrentFrame$2", PDPageLabelRange.STYLE_ROMAN_LOWER, OperatorName.CLOSE_AND_STROKE, "controllerGeneration", "it", "$i$a$-repeat-MotionController$readCurrentFrame$2"}, m460s = {"L$0", "J$0", "I$2", "I$3", "L$0", "L$1", "J$0", "I$2", "I$3"})
/* loaded from: classes2.dex */
final class MotionController$readCurrentFrame$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$readCurrentFrame$1(MotionController motionController, Continuation<? super MotionController$readCurrentFrame$1> continuation) {
        super(continuation);
        this.this$0 = motionController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object readCurrentFrame;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        readCurrentFrame = this.this$0.readCurrentFrame(null, 0L, this);
        return readCurrentFrame;
    }
}
