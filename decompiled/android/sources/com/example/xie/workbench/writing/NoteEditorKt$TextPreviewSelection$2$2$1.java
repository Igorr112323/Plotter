package com.example.xie.workbench.writing;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.PreviewViewportState;
import com.example.xie.workbench.WorkbenchState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: NoteEditor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
final class NoteEditorKt$TextPreviewSelection$2$2$1 implements PointerInputEventHandler {
    final /* synthetic */ CreationMode $mode;
    final /* synthetic */ WorkbenchState $state;

    NoteEditorKt$TextPreviewSelection$2$2$1(WorkbenchState workbenchState, CreationMode creationMode) {
        this.$state = workbenchState;
        this.$mode = creationMode;
    }

    @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final WorkbenchState workbenchState = this.$state;
        final CreationMode creationMode = this.$mode;
        Function1 function1 = new Function1() { // from class: com.example.xie.workbench.writing.NoteEditorKt$TextPreviewSelection$2$2$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NoteEditorKt$TextPreviewSelection$2$2$1.invoke$lambda$0(workbenchState, creationMode, (Offset) obj);
            }
        };
        final WorkbenchState workbenchState2 = this.$state;
        final CreationMode creationMode2 = this.$mode;
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, function1, null, null, new Function1() { // from class: com.example.xie.workbench.writing.NoteEditorKt$TextPreviewSelection$2$2$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NoteEditorKt$TextPreviewSelection$2$2$1.invoke$lambda$1(workbenchState2, creationMode2, (Offset) obj);
            }
        }, continuation, 6, null);
        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$1(WorkbenchState workbenchState, CreationMode creationMode, Offset offset) {
        workbenchState.selectText(creationMode, CollectionsKt.emptyList());
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$0(WorkbenchState workbenchState, CreationMode creationMode, Offset offset) {
        ((PreviewViewportState) MapsKt.getValue(workbenchState.getPreviewViewports$app(), creationMode)).reset();
        return Unit.INSTANCE;
    }
}
