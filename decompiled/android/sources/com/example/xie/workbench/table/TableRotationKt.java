package com.example.xie.workbench.table;

import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.lesson.LessonDocumentKt;
import com.example.xie.workbench.lesson.LessonElement;
import com.example.xie.workbench.lesson.LessonPage;
import com.example.xie.workbench.writing.PenPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TableRotation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00004\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0000\u001a\f\u0010\b\u001a\u00020\u0006*\u00020\u0006H\u0002\u001a\u0014\u0010\t\u001a\u00020\n*\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0000\u001a\u0014\u0010\u0013\u001a\u00020\u0014*\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0000\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\f\u001a\u00020\r*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0018\u0010\u0011\u001a\u00020\r*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0016"}, m444d2 = {"TableRotationAngles", "", "", "getTableRotationAngles", "()Ljava/util/List;", "rotatedTableTo", "Lcom/example/xie/workbench/lesson/LessonPage;", "angle", "clockwiseQuarterTurn", "rotateCurrentTable", "", "Lcom/example/xie/workbench/WorkbenchState;", "contentWidth", "", "Lcom/example/xie/workbench/lesson/LessonElement;", "getContentWidth", "(Lcom/example/xie/workbench/lesson/LessonElement;)F", "contentHeight", "getContentHeight", "contentPointOnPage", "Lcom/example/xie/workbench/writing/PenPoint;", "point", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class TableRotationKt {
    private static final List<Integer> TableRotationAngles = CollectionsKt.listOf((Object[]) new Integer[]{0, 90, 180});

    public static final List<Integer> getTableRotationAngles() {
        return TableRotationAngles;
    }

    public static final LessonPage rotatedTableTo(LessonPage lessonPage, int i) {
        Intrinsics.checkNotNullParameter(lessonPage, "<this>");
        if (!TableRotationAngles.contains(Integer.valueOf(i))) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i == lessonPage.getRotation()) {
            return lessonPage;
        }
        int rotation = (((i - lessonPage.getRotation()) + 360) % 360) / 90;
        LessonPage lessonPageClockwiseQuarterTurn = lessonPage;
        for (int i2 = 0; i2 < rotation; i2++) {
            lessonPageClockwiseQuarterTurn = clockwiseQuarterTurn(lessonPageClockwiseQuarterTurn);
        }
        return LessonPage.copy$default(lessonPageClockwiseQuarterTurn, null, null, 0.0f, 0.0f, null, 0.0f, null, false, null, i, 255, null);
    }

    private static final LessonPage clockwiseQuarterTurn(LessonPage lessonPage) {
        Integer num;
        List<LessonElement> elements = lessonPage.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            if (((LessonElement) obj).isCell()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            LessonElement lessonElement = (LessonElement) it.next();
            Integer numValueOf = Integer.valueOf(lessonElement.getRow() + lessonElement.getRowSpan());
            while (it.hasNext()) {
                LessonElement lessonElement2 = (LessonElement) it.next();
                Integer numValueOf2 = Integer.valueOf(lessonElement2.getRow() + lessonElement2.getRowSpan());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        Integer num2 = num;
        int iIntValue = num2 != null ? num2.intValue() : 0;
        float height = lessonPage.getHeight();
        float width = lessonPage.getWidth();
        List<LessonElement> elements2 = lessonPage.getElements();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements2, 10));
        for (LessonElement lessonElement3 : elements2) {
            float height2 = lessonPage.getHeight() - (lessonElement3.getY() + lessonElement3.getHeight());
            arrayList2.add(LessonElement.copy$default(lessonElement3, null, (-0.01f > height2 || height2 > 0.0f) ? height2 : 0.0f, lessonElement3.getX(), lessonElement3.getHeight(), lessonElement3.getWidth(), lessonElement3.isCell() ? lessonElement3.getColumn() : lessonElement3.getRow(), lessonElement3.isCell() ? (iIntValue - lessonElement3.getRow()) - lessonElement3.getRowSpan() : lessonElement3.getColumn(), lessonElement3.getColumnSpan(), lessonElement3.getRowSpan(), 0, 0.0f, false, null, null, clockwiseQuarterTurn$reversed(lessonElement3.getRowCuts()), lessonElement3.getColumnCuts(), null, (lessonElement3.getRotation() + 90) % 360, 81409, null));
        }
        return LessonPage.copy$default(lessonPage, null, null, height, width, null, 0.0f, arrayList2, false, null, 0, 947, null);
    }

    private static final List<Float> clockwiseQuarterTurn$reversed(List<Float> list) {
        List listAsReversed = CollectionsKt.asReversed(list);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAsReversed, 10));
        Iterator it = listAsReversed.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(1.0f - ((Number) it.next()).floatValue()));
        }
        return arrayList;
    }

    public static final void rotateCurrentTable(WorkbenchState workbenchState, final int i) {
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        CreationMode creationModeCurrentMode = workbenchState.currentMode();
        if (creationModeCurrentMode.isPageEditor() && workbenchState.getCanEditCoordinates() && TableRotationAngles.contains(Integer.valueOf(i))) {
            EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), creationModeCurrentMode);
            if (editorDraft.getLesson().page(editorDraft.getPage()).getRotation() == i) {
                return;
            }
            workbenchState.setLessonCellSelection(null);
            workbenchState.selectText(creationModeCurrentMode, CollectionsKt.emptyList());
            workbenchState.updateDraft(creationModeCurrentMode, new Function1() { // from class: com.example.xie.workbench.table.TableRotationKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TableRotationKt.rotateCurrentTable$lambda$6(i, (EditorDraft) obj);
                }
            });
        }
    }

    static final EditorDraft rotateCurrentTable$lambda$6(final int i, EditorDraft current) {
        Intrinsics.checkNotNullParameter(current, "current");
        return LessonDocumentKt.lessonTarget$default(current, current.getLesson().replacePage(current.getPage(), new Function1() { // from class: com.example.xie.workbench.table.TableRotationKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TableRotationKt.rotateCurrentTable$lambda$6$lambda$5(i, (LessonPage) obj);
            }
        }), 0, null, 2, null);
    }

    static final LessonPage rotateCurrentTable$lambda$6$lambda$5(int i, LessonPage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return rotatedTableTo(it, i);
    }

    public static final float getContentWidth(LessonElement lessonElement) {
        Intrinsics.checkNotNullParameter(lessonElement, "<this>");
        return lessonElement.getRotation() % 180 == 0 ? lessonElement.getWidth() : lessonElement.getHeight();
    }

    public static final float getContentHeight(LessonElement lessonElement) {
        Intrinsics.checkNotNullParameter(lessonElement, "<this>");
        return lessonElement.getRotation() % 180 == 0 ? lessonElement.getHeight() : lessonElement.getWidth();
    }

    public static final PenPoint contentPointOnPage(LessonElement lessonElement, PenPoint point) {
        PenPoint penPoint;
        Intrinsics.checkNotNullParameter(lessonElement, "<this>");
        Intrinsics.checkNotNullParameter(point, "point");
        int rotation = lessonElement.getRotation();
        if (rotation == 90) {
            penPoint = new PenPoint(getContentHeight(lessonElement) - point.getY(), point.getX());
        } else if (rotation == 180) {
            penPoint = new PenPoint(getContentWidth(lessonElement) - point.getX(), getContentHeight(lessonElement) - point.getY());
        } else {
            if (rotation == 270) {
                penPoint = new PenPoint(point.getY(), getContentWidth(lessonElement) - point.getX());
            }
            return new PenPoint(lessonElement.getX() + point.getX(), lessonElement.getY() + point.getY());
        }
        point = penPoint;
        return new PenPoint(lessonElement.getX() + point.getX(), lessonElement.getY() + point.getY());
    }
}
