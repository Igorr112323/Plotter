package com.example.xie.workbench.machine;

import androidx.core.view.PointerIconCompat;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.opencv.imgcodecs.Imgcodecs;

/* compiled from: MotionController.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, m457l = {PointerIconCompat.TYPE_NO_DROP, Imgcodecs.IMWRITE_GIF_TRANSPARENCY, Imgcodecs.IMWRITE_GIF_COLORTABLE, 1043, 1045, 1048, 1051}, m458m = "finishStoppedWriting", m459n = {PDPageLabelRange.STYLE_ROMAN_LOWER, "parent", "prepared", "timed", "frame", PDPageLabelRange.STYLE_ROMAN_LOWER, "parent", "prepared", "timed", "frame", PDPageLabelRange.STYLE_ROMAN_LOWER, "parent", "prepared", "timed", "frame", PDPageLabelRange.STYLE_ROMAN_LOWER, "parent", "prepared", "timed", "frame", "current", "recovery", PDPageLabelRange.STYLE_ROMAN_LOWER, "parent", "prepared", "timed", "frame", "current", "recovery", "authorization", PDPageLabelRange.STYLE_ROMAN_LOWER, "parent", "prepared", "timed", "frame", "current", "recovery", "authorization", "verified", "checked", PDPageLabelRange.STYLE_ROMAN_LOWER, "parent", "prepared", "timed", "frame", "current", "recovery", "authorization", "verified", "checked"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9"})
/* loaded from: classes2.dex */
final class MotionController$finishStoppedWriting$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$finishStoppedWriting$1(MotionController motionController, Continuation<? super MotionController$finishStoppedWriting$1> continuation) {
        super(continuation);
        this.this$0 = motionController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object finishStoppedWriting;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        finishStoppedWriting = this.this$0.finishStoppedWriting(null, null, null, null, this);
        return finishStoppedWriting;
    }
}
