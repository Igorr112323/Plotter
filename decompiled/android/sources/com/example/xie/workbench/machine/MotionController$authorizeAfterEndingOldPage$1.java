package com.example.xie.workbench.machine;

import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.opencv.videoio.Videoio;

/* compiled from: MotionController.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7}, m457l = {Videoio.CAP_PROP_XI_DEVICE_SN, Videoio.CAP_PROP_XI_COUNTER_SELECTOR, Videoio.CAP_PROP_XI_AVAILABLE_BANDWIDTH, Videoio.CAP_PROP_XI_AVAILABLE_BANDWIDTH, Videoio.CAP_PROP_XI_TRG_DELAY, Videoio.CAP_PROP_XI_TS_RST_SOURCE, Videoio.CAP_PROP_XI_ACQ_BUFFER_SIZE_UNIT, Videoio.CAP_PROP_XI_BUFFERS_QUEUE_SIZE}, m458m = "authorizeAfterEndingOldPage", m459n = {"plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "generation", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "e", "generation", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "e", "generation", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "e", "page", "generation", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "e", "page", "record", "generation", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "e", "page", "generation", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "e", "page", "generation"}, m460s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0"})
/* loaded from: classes2.dex */
final class MotionController$authorizeAfterEndingOldPage$1 extends ContinuationImpl {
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
    MotionController$authorizeAfterEndingOldPage$1(MotionController motionController, Continuation<? super MotionController$authorizeAfterEndingOldPage$1> continuation) {
        super(continuation);
        this.this$0 = motionController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object authorizeAfterEndingOldPage;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        authorizeAfterEndingOldPage = this.this$0.authorizeAfterEndingOldPage(null, null, null, this);
        return authorizeAfterEndingOldPage;
    }
}
