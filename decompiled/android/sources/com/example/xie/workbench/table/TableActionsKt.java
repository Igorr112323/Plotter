package com.example.xie.workbench.table;

import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.lesson.LessonDocument;
import com.example.xie.workbench.lesson.LessonDocumentKt;
import com.example.xie.workbench.lesson.LessonElement;
import com.example.xie.workbench.lesson.LessonPage;
import com.example.xie.workbench.writing.NoteFormatting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TableActions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m444d2 = {"clearCurrentTablePage", "", "Lcom/example/xie/workbench/WorkbenchState;", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class TableActionsKt {
    public static final void clearCurrentTablePage(WorkbenchState workbenchState) {
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        if (workbenchState.currentMode() == CreationMode.TABLE && workbenchState.getCanEditCoordinates()) {
            EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), CreationMode.TABLE);
            LessonPage lessonPagePage = editorDraft.getLesson().page(editorDraft.getPage());
            if (lessonPagePage.getElements().isEmpty() && lessonPagePage.getBackground().length() == 0) {
                return;
            }
            workbenchState.setLessonCellSelection(null);
            workbenchState.selectText(CreationMode.TABLE, CollectionsKt.emptyList());
            workbenchState.updateDraft(CreationMode.TABLE, new Function1() { // from class: com.example.xie.workbench.table.TableActionsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TableActionsKt.clearCurrentTablePage$lambda$3((EditorDraft) obj);
                }
            });
        }
    }

    static final EditorDraft clearCurrentTablePage$lambda$3(EditorDraft current) {
        Intrinsics.checkNotNullParameter(current, "current");
        List<LessonElement> elements = current.getLesson().page(current.getPage()).getElements();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, 10));
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            arrayList.add(((LessonElement) it.next()).getId());
        }
        Set set = CollectionsKt.toSet(arrayList);
        List<String> flowIds = current.getLesson().getFlowIds();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : flowIds) {
            if (!set.contains((String) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        return LessonDocumentKt.lessonTarget$default(current, LessonDocument.copy$default(current.getLesson().replacePage(current.getPage(), new Function1() { // from class: com.example.xie.workbench.table.TableActionsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TableActionsKt.clearCurrentTablePage$lambda$3$lambda$2((LessonPage) obj2);
            }
        }), null, null, arrayList3, arrayList3.isEmpty() ? "" : current.getLesson().getContent(), arrayList3.isEmpty() ? new NoteFormatting(null, null, null, 0.0f, 0.0f, 0.0f, null, 127, null) : current.getLesson().getFormatting(), 1, null), 0, null, 6, null);
    }

    static final LessonPage clearCurrentTablePage$lambda$3$lambda$2(LessonPage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return LessonPage.copy$default(it, null, null, 0.0f, 0.0f, "", 0.0f, CollectionsKt.emptyList(), false, null, 0, 687, null);
    }
}
