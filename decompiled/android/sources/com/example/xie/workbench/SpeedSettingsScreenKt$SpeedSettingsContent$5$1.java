package com.example.xie.workbench;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SpeedSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
final class SpeedSettingsScreenKt$SpeedSettingsContent$5$1 implements PointerInputEventHandler {
    final /* synthetic */ MutableState<Boolean> $boardVisible$delegate;

    SpeedSettingsScreenKt$SpeedSettingsContent$5$1(MutableState<Boolean> mutableState) {
        this.$boardVisible$delegate = mutableState;
    }

    static final Unit invoke$lambda$0(MutableState mutableState, Offset offset) {
        SpeedSettingsScreenKt.SpeedSettingsContent$lambda$2(mutableState, true);
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final MutableState<Boolean> mutableState = this.$boardVisible$delegate;
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, new Function1() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$SpeedSettingsContent$5$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SpeedSettingsScreenKt$SpeedSettingsContent$5$1.invoke$lambda$0(mutableState, (Offset) obj);
            }
        }, null, null, null, continuation, 14, null);
        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }
}
