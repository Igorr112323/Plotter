package com.example.xie.workbench.machine;

import androidx.compose.material3.ProgressIndicatorKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: MotionController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 1, 1}, m457l = {ProgressIndicatorKt.FirstLineTailDelay, 251}, m458m = "captureWritingAreaPoint$app", m459n = {"connection", "connection", "gateway"}, m460s = {"L$0", "L$0", "L$1"})
final class MotionController$captureWritingAreaPoint$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$captureWritingAreaPoint$1(MotionController motionController, Continuation<? super MotionController$captureWritingAreaPoint$1> continuation) {
        super(continuation);
        this.this$0 = motionController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.captureWritingAreaPoint$app(this);
    }
}
