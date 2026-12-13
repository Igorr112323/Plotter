package com.example.xie.workbench;

import com.example.xie.workbench.lesson.LessonElement;
import com.example.xie.workbench.lesson.LessonPage;
import com.example.xie.workbench.writing.GridCell;
import com.example.xie.workbench.writing.GridPagination;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: WorkbenchState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u0006J\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, m444d2 = {"Lcom/example/xie/workbench/PreviewPagination;", "", "<init>", "()V", "characters", "", "", TextBundle.TEXT_ENTRY, "pages", "draft", "Lcom/example/xie/workbench/EditorDraft;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class PreviewPagination {
    public static final int $stable = 0;
    public static final PreviewPagination INSTANCE = new PreviewPagination();

    private PreviewPagination() {
    }

    public final List<String> characters(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int[] array = text.codePoints().toArray();
        Intrinsics.checkNotNullExpressionValue(array, "toArray(...)");
        ArrayList arrayList = new ArrayList(array.length);
        for (int i : array) {
            char[] chars = Character.toChars(i);
            Intrinsics.checkNotNullExpressionValue(chars, "toChars(...)");
            arrayList.add(new String(chars));
        }
        return arrayList;
    }

    public final List<List<String>> pages(EditorDraft draft) {
        Object obj;
        Intrinsics.checkNotNullParameter(draft, "draft");
        if (draft.getMode().isPageEditor()) {
            List<LessonPage> pages = draft.getLesson().getPages();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(pages, 10));
            Iterator<T> it = pages.iterator();
            while (it.hasNext()) {
                List<LessonElement> elements = ((LessonPage) it.next()).getElements();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, 10));
                Iterator<T> it2 = elements.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((LessonElement) it2.next()).getDraft().getText());
                }
                arrayList.add(arrayList2);
            }
            return arrayList;
        }
        if (draft.getMode() == CreationMode.FONDANT) {
            return CollectionsKt.listOf(CollectionsKt.listOf(draft.getText()));
        }
        PageParameters parameters = draft.getParameters();
        int iCoerceIn = RangesKt.coerceIn(parameters.getRows(), 1, 100);
        if (draft.getMode() != CreationMode.GRID) {
            int iCoerceIn2 = RangesKt.coerceIn((int) Math.floor((parameters.getWidth() / 10.0f) / (parameters.getFontScale() / 100.0f)), 4, 60);
            List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.replace$default(draft.getText(), "\r\n", "\n", false, 4, (Object) null), new char[]{'\n'}, false, 0, 6, (Object) null);
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = listSplit$default.iterator();
            while (it3.hasNext()) {
                List listChunked = CollectionsKt.chunked(INSTANCE.characters((String) it3.next()), iCoerceIn2);
                List arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listChunked, 10));
                Iterator it4 = listChunked.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(CollectionsKt.joinToString$default((List) it4.next(), "", null, null, 0, null, null, 62, null));
                }
                List listListOf = arrayList4;
                if (listListOf.isEmpty()) {
                    listListOf = CollectionsKt.listOf("");
                }
                CollectionsKt.addAll(arrayList3, listListOf);
            }
            List<List<String>> listChunked2 = CollectionsKt.chunked(arrayList3, iCoerceIn);
            if (listChunked2.isEmpty()) {
                listChunked2 = CollectionsKt.listOf(CollectionsKt.emptyList());
            }
            return listChunked2;
        }
        int iCoerceIn3 = RangesKt.coerceIn(parameters.getColumns(), 1, 100);
        Object obj2 = "";
        List<List<GridCell>> listPages = GridPagination.INSTANCE.pages(draft.getText(), PageParameters.copy$default(parameters, 0.0f, 0.0f, iCoerceIn, iCoerceIn3, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4194291, null), draft.getWritingEffects(), draft.getGrid(), draft.getNote().getFormulaMode(), draft.getNote());
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPages, 10));
        Iterator<T> it5 = listPages.iterator();
        while (it5.hasNext()) {
            List<GridCell> list = (List) it5.next();
            int i = iCoerceIn * iCoerceIn3;
            ArrayList arrayList6 = new ArrayList(i);
            int i2 = 0;
            while (true) {
                obj = obj2;
                if (i2 >= i) {
                    break;
                }
                arrayList6.add(obj);
                i2++;
            }
            ArrayList arrayList7 = arrayList6;
            for (GridCell gridCell : list) {
                arrayList7.set((gridCell.getRow() * iCoerceIn3) + gridCell.getColumn(), gridCell.getText());
            }
            arrayList5.add(arrayList7);
            obj2 = obj;
        }
        return arrayList5;
    }
}
