package com.example.xie.workbench.fondant;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FondantPreview.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fondant.FondantSelection", m455f = "FondantPreview.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, m457l = {175}, m458m = "connected", m459n = {"strokes", "hits", "bounds", "selected", "pending", "source", "target", "index", "candidate"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"})
/* loaded from: classes2.dex */
final class FondantSelection$connected$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FondantSelection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FondantSelection$connected$1(FondantSelection fondantSelection, Continuation<? super FondantSelection$connected$1> continuation) {
        super(continuation);
        this.this$0 = fondantSelection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.connected(null, null, this);
    }
}
