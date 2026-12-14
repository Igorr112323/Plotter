package com.example.xie.workbench;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: PreviewCoordinates.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
final class PreviewCoordinatesKt$PreviewCoordinateControl$1$6$1 implements PointerInputEventHandler {
    public static final PreviewCoordinatesKt$PreviewCoordinateControl$1$6$1 INSTANCE = new PreviewCoordinatesKt$PreviewCoordinateControl$1$6$1();

    PreviewCoordinatesKt$PreviewCoordinateControl$1$6$1() {
    }

    @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, new Function1() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$PreviewCoordinateControl$1$6$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Unit.INSTANCE;
            }
        }, continuation, 7, null);
        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }
}
