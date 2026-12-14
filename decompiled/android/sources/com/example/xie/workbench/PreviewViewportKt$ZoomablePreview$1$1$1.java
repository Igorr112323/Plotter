package com.example.xie.workbench;

import androidx.compose.p000ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: PreviewViewport.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
final /* synthetic */ class PreviewViewportKt$ZoomablePreview$1$1$1 extends FunctionReferenceImpl implements Function1<IntSize, Unit> {
    PreviewViewportKt$ZoomablePreview$1$1$1(Object obj) {
        super(1, obj, PreviewViewportState.class, "resize", "resize-ozmzZPI(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(IntSize intSize) {
        m8618invokeozmzZPI(intSize.m8324unboximpl());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
    public final void m8618invokeozmzZPI(long j) {
        ((PreviewViewportState) this.receiver).m8622resizeozmzZPI(j);
    }
}
