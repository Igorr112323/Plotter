package com.example.xie.workbench.lesson;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.runtime.State;
import com.example.xie.workbench.PreviewPaperLayout;
import com.example.xie.workbench.PreviewRulersKt;
import com.example.xie.workbench.WorkbenchState;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* JADX INFO: compiled from: LessonPreview.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
final class LessonPreviewKt$LessonPreviewOverlay$4$2$1 implements PointerInputEventHandler {
    final /* synthetic */ Density $density;
    final /* synthetic */ LessonPage $page;
    final /* synthetic */ State<Boolean> $selectingNow$delegate;
    final /* synthetic */ WorkbenchState $state;

    LessonPreviewKt$LessonPreviewOverlay$4$2$1(LessonPage lessonPage, Density density, State<Boolean> state, WorkbenchState workbenchState) {
        this.$page = lessonPage;
        this.$density = density;
        this.$selectingNow$delegate = state;
        this.$state = workbenchState;
    }

    private static final LessonElement invoke$hit(PointerInputScope pointerInputScope, LessonPage lessonPage, Density density, State<Boolean> state, long j) {
        Object next;
        PreviewPaperLayout previewPaperLayout = PreviewRulersKt.previewPaperLayout((int) (pointerInputScope.getBoundsSize() >> 32), (int) (pointerInputScope.getBoundsSize() & BodyPartID.bodyIdMax), lessonPage.getWidth(), lessonPage.getHeight(), density.getDensity(), density.getFontScale(), true, true);
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (j >> 32)) - previewPaperLayout.getLeft()) / previewPaperLayout.getScale();
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (j & BodyPartID.bodyIdMax)) - previewPaperLayout.getTop()) / previewPaperLayout.getScale();
        Iterator it = CollectionsKt.asReversed(lessonPage.getElements()).iterator();
        while (it.hasNext()) {
            next = it.next();
            LessonElement lessonElement = (LessonElement) next;
            if (!LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$8(state) || lessonElement.isCell()) {
                if (fIntBitsToFloat >= lessonElement.getX() && fIntBitsToFloat <= lessonElement.getX() + lessonElement.getWidth() && fIntBitsToFloat2 >= lessonElement.getY() && fIntBitsToFloat2 <= lessonElement.getY() + lessonElement.getHeight()) {
                    return (LessonElement) next;
                }
            }
        }
        next = null;
        return (LessonElement) next;
    }

    @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
    public final Object invoke(final PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final LessonPage lessonPage = this.$page;
        final Density density = this.$density;
        final State<Boolean> state = this.$selectingNow$delegate;
        final WorkbenchState workbenchState = this.$state;
        Function1 function1 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$LessonPreviewOverlay$4$2$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonPreviewKt$LessonPreviewOverlay$4$2$1.invoke$lambda$2(pointerInputScope, lessonPage, density, state, workbenchState, (Offset) obj);
            }
        };
        final LessonPage lessonPage2 = this.$page;
        final Density density2 = this.$density;
        final State<Boolean> state2 = this.$selectingNow$delegate;
        final WorkbenchState workbenchState2 = this.$state;
        Function1 function2 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$LessonPreviewOverlay$4$2$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonPreviewKt$LessonPreviewOverlay$4$2$1.invoke$lambda$4(pointerInputScope, lessonPage2, density2, state2, workbenchState2, (Offset) obj);
            }
        };
        final WorkbenchState workbenchState3 = this.$state;
        final State<Boolean> state3 = this.$selectingNow$delegate;
        final LessonPage lessonPage3 = this.$page;
        final Density density3 = this.$density;
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, function1, function2, null, new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$LessonPreviewOverlay$4$2$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonPreviewKt$LessonPreviewOverlay$4$2$1.invoke$lambda$6(workbenchState3, state3, pointerInputScope, lessonPage3, density3, (Offset) obj);
            }
        }, continuation, 4, null);
        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$6(WorkbenchState workbenchState, State state, PointerInputScope pointerInputScope, LessonPage lessonPage, Density density, Offset offset) {
        if (LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$8(state)) {
            LessonElement lessonElementInvoke$hit = invoke$hit(pointerInputScope, lessonPage, density, state, offset.m5131unboximpl());
            if (lessonElementInvoke$hit != null) {
                LessonDocumentKt.toggleLessonCellSelection(workbenchState, lessonElementInvoke$hit.getId());
            }
        } else {
            LessonElement lessonElementInvoke$hit2 = invoke$hit(pointerInputScope, lessonPage, density, state, offset.m5131unboximpl());
            LessonDocumentKt.selectLessonElement$default(workbenchState, lessonElementInvoke$hit2 != null ? lessonElementInvoke$hit2.getId() : null, false, 2, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$4(PointerInputScope pointerInputScope, LessonPage lessonPage, Density density, State state, WorkbenchState workbenchState, Offset offset) {
        LessonElement lessonElementInvoke$hit = invoke$hit(pointerInputScope, lessonPage, density, state, offset.m5131unboximpl());
        if (lessonElementInvoke$hit != null) {
            boolean zLessonPreviewOverlay_M8183LM$lambda$8 = LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$8(state);
            String id = lessonElementInvoke$hit.getId();
            if (zLessonPreviewOverlay_M8183LM$lambda$8) {
                LessonDocumentKt.toggleLessonCellSelection(workbenchState, id);
            } else {
                LessonDocumentKt.selectLessonElement$default(workbenchState, id, false, 2, null);
                workbenchState.setSheet("lessonElement");
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$2(PointerInputScope pointerInputScope, LessonPage lessonPage, Density density, State state, WorkbenchState workbenchState, Offset offset) {
        LessonElement lessonElementInvoke$hit = invoke$hit(pointerInputScope, lessonPage, density, state, offset.m5131unboximpl());
        if (lessonElementInvoke$hit != null) {
            boolean zLessonPreviewOverlay_M8183LM$lambda$8 = LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$8(state);
            String id = lessonElementInvoke$hit.getId();
            if (zLessonPreviewOverlay_M8183LM$lambda$8) {
                LessonDocumentKt.toggleLessonCellSelection(workbenchState, id);
            } else {
                LessonDocumentKt.selectLessonElement(workbenchState, id, true);
            }
        }
        return Unit.INSTANCE;
    }
}
