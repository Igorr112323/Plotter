package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.opencv.videoio.Videoio;

/* compiled from: MotionController.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3}, m457l = {527, Videoio.CAP_PROP_XI_IMAGE_PAYLOAD_SIZE, Videoio.CAP_PROP_XI_IMAGE_PAYLOAD_SIZE, Videoio.CAP_PROP_XI_SENSOR_OUTPUT_CHANNEL_COUNT}, m458m = "authorizeAfterEndingOldPage$request", m459n = {"this$0", "$r", "$plan", "$authorization", "page", "record", "generation", "this$0", "$r", "$plan", "$authorization", "page", "record", "frame", "generation", "this$0", "$r", "$plan", "$authorization", "page", "record", "frame", "generation", "this$0", "$r", "$plan", "$authorization", "page", "record", "frame", "grant", "generation"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0"})
/* loaded from: classes2.dex */
final class MotionController$authorizeAfterEndingOldPage$request$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    /* synthetic */ Object result;

    MotionController$authorizeAfterEndingOldPage$request$1(Continuation<? super MotionController$authorizeAfterEndingOldPage$request$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object authorizeAfterEndingOldPage$request;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        authorizeAfterEndingOldPage$request = MotionController.authorizeAfterEndingOldPage$request(null, null, null, null, 0L, null, null, this);
        return authorizeAfterEndingOldPage$request;
    }
}
