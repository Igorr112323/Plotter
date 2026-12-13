package com.example.xie.workbench;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: PreviewViewport.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
final class PreviewViewportKt$previewGestures$1 implements PointerInputEventHandler {
    final /* synthetic */ boolean $selectionMode;
    final /* synthetic */ PreviewViewportState $viewport;

    PreviewViewportKt$previewGestures$1(boolean z, PreviewViewportState previewViewportState) {
        this.$selectionMode = z;
        this.$viewport = previewViewportState;
    }

    static final Unit invoke$lambda$0(PreviewViewportState previewViewportState, Offset offset) {
        previewViewportState.reset();
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        if (this.$selectionMode) {
            return Unit.INSTANCE;
        }
        final PreviewViewportState previewViewportState = this.$viewport;
        Object detectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, new Function1() { // from class: com.example.xie.workbench.PreviewViewportKt$previewGestures$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PreviewViewportKt$previewGestures$1.invoke$lambda$0(PreviewViewportState.this, (Offset) obj);
            }
        }, null, null, null, continuation, 14, null);
        return detectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? detectTapGestures$default : Unit.INSTANCE;
    }
}
