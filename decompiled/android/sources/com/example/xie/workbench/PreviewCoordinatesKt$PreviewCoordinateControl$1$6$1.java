package com.example.xie.workbench;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: PreviewCoordinates.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
final class PreviewCoordinatesKt$PreviewCoordinateControl$1$6$1 implements PointerInputEventHandler {
    public static final PreviewCoordinatesKt$PreviewCoordinateControl$1$6$1 INSTANCE = new PreviewCoordinatesKt$PreviewCoordinateControl$1$6$1();

    PreviewCoordinatesKt$PreviewCoordinateControl$1$6$1() {
    }

    @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        Object detectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, new Function1() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$PreviewCoordinateControl$1$6$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, continuation, 7, null);
        return detectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? detectTapGestures$default : Unit.INSTANCE;
    }
}
