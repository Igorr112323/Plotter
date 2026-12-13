package com.example.xie.workbench.lesson;

import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.WorkbenchState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LessonPreview.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.lesson.LessonPreviewKt$LessonPreviewOverlay$2$1", m455f = "LessonPreview.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class LessonPreviewKt$LessonPreviewOverlay$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<LessonElement> $cells;
    final /* synthetic */ EditorDraft $draft;
    final /* synthetic */ LessonPage $page;
    final /* synthetic */ WorkbenchState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LessonPreviewKt$LessonPreviewOverlay$2$1(WorkbenchState workbenchState, EditorDraft editorDraft, LessonPage lessonPage, List<LessonElement> list, Continuation<? super LessonPreviewKt$LessonPreviewOverlay$2$1> continuation) {
        super(2, continuation);
        this.$state = workbenchState;
        this.$draft = editorDraft;
        this.$page = lessonPage;
        this.$cells = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LessonPreviewKt$LessonPreviewOverlay$2$1(this.$state, this.$draft, this.$page, this.$cells, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LessonPreviewKt$LessonPreviewOverlay$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LessonCellSelection lessonCellSelection = this.$state.getLessonCellSelection();
        if (lessonCellSelection != null) {
            LessonCellSelection lessonCellSelectionCopy$default = null;
            LessonCellSelection lessonCellSelection2 = (lessonCellSelection.getMode() == this.$draft.getMode() && Intrinsics.areEqual(lessonCellSelection.getPageId(), this.$page.getId())) ? lessonCellSelection : null;
            if (lessonCellSelection2 != null) {
                List<LessonElement> list = this.$cells;
                WorkbenchState workbenchState = this.$state;
                Set<String> ids = lessonCellSelection2.getIds();
                List<LessonElement> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((LessonElement) it.next()).getId());
                }
                Set setIntersect = CollectionsKt.intersect(ids, CollectionsKt.toSet(arrayList));
                boolean z = lessonCellSelection2.getWholeTable() && Intrinsics.areEqual(workbenchState.getSheet(), "fontSelection");
                if ((workbenchState.getSheet() == null || z) && (!lessonCellSelection2.getWholeTable() || !setIntersect.isEmpty())) {
                    lessonCellSelectionCopy$default = LessonCellSelection.copy$default(lessonCellSelection2, null, null, setIntersect, false, 11, null);
                }
                workbenchState.setLessonCellSelection(lessonCellSelectionCopy$default);
            }
        }
        return Unit.INSTANCE;
    }
}
