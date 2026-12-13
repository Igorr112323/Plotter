package com.example.xie.workbench.fondant;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FondantEngine.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fondant.FondantEngine", m455f = "FondantEngine.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, m457l = {113, 113}, m458m = "recognize", m459n = {"draft", "p", OperatorName.FILL_NON_ZERO, "bitmap", "owned", "rgba", "gray", "quick", "shortest", "scale", "enlarged", "blur", "prepared", "global", "mask", "contours", "hierarchy", "paths", "bounds", "mapped", "otsu", "effective", "ppm", "minimum", "epsilon", "draft", "p", OperatorName.FILL_NON_ZERO, "bitmap", "owned", "rgba", "gray", "quick", "shortest", "scale", "enlarged", "blur", "prepared", "global", "mask", "contours", "hierarchy", "paths", "bounds", "mapped", "otsu", "effective", "ppm", "minimum", "epsilon"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "I$0", "I$1", "D$0", "D$1", "D$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "I$0", "I$1", "D$0", "D$1", "D$2"})
/* loaded from: classes2.dex */
final class FondantEngine$recognize$1 extends ContinuationImpl {
    double D$0;
    double D$1;
    double D$2;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$16;
    Object L$17;
    Object L$18;
    Object L$19;
    Object L$2;
    Object L$20;
    Object L$21;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FondantEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FondantEngine$recognize$1(FondantEngine fondantEngine, Continuation<? super FondantEngine$recognize$1> continuation) {
        super(continuation);
        this.this$0 = fondantEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.recognize(null, this);
    }
}
