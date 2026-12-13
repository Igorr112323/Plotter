package com.example.xie.workbench.machine;

import androidx.core.app.NotificationCompat;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: MotionController.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4}, m457l = {746, 748, 753, 759, 762}, m458m = "awaitPenChange", m459n = {"plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "stop", "deadline", "stable", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "stop", "deadline", "stable", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "stop", NotificationCompat.CATEGORY_STATUS, "frame", "deadline", "stable", "matches", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "stop", "deadline", "stable", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "stop", NotificationCompat.CATEGORY_STATUS, "frame", "deadline", "stable"}, m460s = {"L$0", "L$1", "L$2", "J$0", "I$0", "L$0", "L$1", "L$2", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "I$0"})
/* loaded from: classes2.dex */
final class MotionController$awaitPenChange$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$awaitPenChange$1(MotionController motionController, Continuation<? super MotionController$awaitPenChange$1> continuation) {
        super(continuation);
        this.this$0 = motionController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object awaitPenChange;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        awaitPenChange = this.this$0.awaitPenChange(null, null, null, this);
        return awaitPenChange;
    }
}
