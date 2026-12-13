package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.opencv.imgcodecs.Imgcodecs;

/* compiled from: MotionController.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1}, m457l = {Imgcodecs.IMWRITE_JPEGXL_QUALITY, Imgcodecs.IMWRITE_JPEGXL_EFFORT}, m458m = "publishPageResult", m459n = {"plan", "outcome", "authorization", "count", "plan", "outcome", "authorization", "count"}, m460s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes2.dex */
final class MotionController$publishPageResult$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$publishPageResult$1(MotionController motionController, Continuation<? super MotionController$publishPageResult$1> continuation) {
        super(continuation);
        this.this$0 = motionController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object publishPageResult;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        publishPageResult = this.this$0.publishPageResult(null, null, 0, this);
        return publishPageResult;
    }
}
