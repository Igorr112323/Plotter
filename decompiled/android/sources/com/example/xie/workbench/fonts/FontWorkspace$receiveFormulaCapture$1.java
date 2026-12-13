package com.example.xie.workbench.fonts;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FontWorkspace.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace", m455f = "FontWorkspace.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, m457l = {667, 675}, m458m = "receiveFormulaCapture", m459n = {"p", "result", "api", "id", "roots", "samples", "additions", "current", "extra", "next", "updated", "active", "revision", "p", "result", "api", "id", "roots", "samples", "additions", "current", "extra", "next", "revision"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0"})
/* loaded from: classes2.dex */
final class FontWorkspace$receiveFormulaCapture$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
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
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$receiveFormulaCapture$1(FontWorkspace fontWorkspace, Continuation<? super FontWorkspace$receiveFormulaCapture$1> continuation) {
        super(continuation);
        this.this$0 = fontWorkspace;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object receiveFormulaCapture;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        receiveFormulaCapture = this.this$0.receiveFormulaCapture(null, null, null, null, this);
        return receiveFormulaCapture;
    }
}
