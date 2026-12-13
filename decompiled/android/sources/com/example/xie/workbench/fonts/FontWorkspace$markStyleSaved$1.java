package com.example.xie.workbench.fonts;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.opencv.imgcodecs.Imgcodecs;

/* compiled from: FontWorkspace.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace", m455f = "FontWorkspace.kt", m456i = {0, 0, 0}, m457l = {Imgcodecs.IMWRITE_GIF_COLORTABLE}, m458m = "markStyleSaved", m459n = {"id", "fontId", "next"}, m460s = {"L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
final class FontWorkspace$markStyleSaved$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$markStyleSaved$1(FontWorkspace fontWorkspace, Continuation<? super FontWorkspace$markStyleSaved$1> continuation) {
        super(continuation);
        this.this$0 = fontWorkspace;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object markStyleSaved;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        markStyleSaved = this.this$0.markStyleSaved(null, null, this);
        return markStyleSaved;
    }
}
