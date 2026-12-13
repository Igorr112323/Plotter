package com.example.xie.workbench.table;

import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.lesson.LessonDocument;
import com.example.xie.workbench.lesson.LessonDocumentKt;
import com.example.xie.workbench.lesson.LessonElement;
import com.example.xie.workbench.lesson.LessonPage;
import com.example.xie.workbench.writing.BaselineOverride;
import com.example.xie.workbench.writing.GridFormatting;
import com.example.xie.workbench.writing.NoteFormatting;
import com.example.xie.workbench.writing.NoteTextStyle;
import com.example.xie.workbench.writing.TextSizeOverride;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TablePdfImport.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0014\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001aF\u0010\u0006\u001a\u00020\u0007*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0000\u001a\"\u0010\u0012\u001a\u00020\u0003*\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u0014\u001a\u00020\u0011H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m444d2 = {"MM", "", "withTableContent", "Lcom/example/xie/workbench/EditorDraft;", "value", "", "withPdfContent", "Lcom/example/xie/workbench/lesson/LessonPage;", "letters", "", "Lcom/example/xie/workbench/table/PdfCharacter;", "sourceWidth", "sourceHeight", "redOnly", "", "originalLines", "sourcePage", "", "importTablePages", "pages", "action", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class TablePdfImportKt {

    /* JADX INFO: renamed from: MM */
    private static final float f356MM = 0.35277778f;

    /* JADX INFO: Access modifiers changed from: private */
    public static final EditorDraft withTableContent(EditorDraft editorDraft, String str) {
        if (Intrinsics.areEqual(str, editorDraft.getText())) {
            return editorDraft;
        }
        NoteFormatting note = editorDraft.getNote();
        List<NoteTextStyle> spans = editorDraft.getNote().getSpans();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = spans.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            NoteTextStyle noteTextStyle = (NoteTextStyle) it.next();
            Pair<Integer, Integer> pairWithTableContent$range = withTableContent$range(editorDraft, str, noteTextStyle.getStart(), noteTextStyle.getEnd());
            NoteTextStyle noteTextStyleCopy$default = pairWithTableContent$range != null ? NoteTextStyle.copy$default(noteTextStyle, pairWithTableContent$range.getFirst().intValue(), pairWithTableContent$range.getSecond().intValue(), null, null, null, null, null, null, null, false, null, 2044, null) : null;
            if (noteTextStyleCopy$default != null) {
                arrayList.add(noteTextStyleCopy$default);
            }
        }
        NoteFormatting noteFormattingCopy$default = NoteFormatting.copy$default(note, arrayList, null, null, 0.0f, 0.0f, 0.0f, null, 126, null);
        List<BaselineOverride> baselineOverrides = editorDraft.getBaselineOverrides();
        ArrayList arrayList2 = new ArrayList();
        for (BaselineOverride baselineOverride : baselineOverrides) {
            Pair<Integer, Integer> pairWithTableContent$range2 = withTableContent$range(editorDraft, str, baselineOverride.getStart(), baselineOverride.getEnd());
            BaselineOverride baselineOverrideCopy$default = pairWithTableContent$range2 != null ? BaselineOverride.copy$default(baselineOverride, pairWithTableContent$range2.getFirst().intValue(), pairWithTableContent$range2.getSecond().intValue(), 0, 4, null) : null;
            if (baselineOverrideCopy$default != null) {
                arrayList2.add(baselineOverrideCopy$default);
            }
        }
        ArrayList arrayList3 = arrayList2;
        GridFormatting grid = editorDraft.getGrid();
        List<TextSizeOverride> textSizes = editorDraft.getGrid().getTextSizes();
        ArrayList arrayList4 = new ArrayList();
        for (TextSizeOverride textSizeOverride : textSizes) {
            Pair<Integer, Integer> pairWithTableContent$range3 = withTableContent$range(editorDraft, str, textSizeOverride.getStart(), textSizeOverride.getEnd());
            TextSizeOverride textSizeOverrideCopy$default = pairWithTableContent$range3 != null ? TextSizeOverride.copy$default(textSizeOverride, pairWithTableContent$range3.getFirst().intValue(), pairWithTableContent$range3.getSecond().intValue(), 0, 4, null) : null;
            if (textSizeOverrideCopy$default != null) {
                arrayList4.add(textSizeOverrideCopy$default);
            }
        }
        return editorDraft.copy((12287 & 1) != 0 ? editorDraft.mode : null, (12287 & 2) != 0 ? editorDraft.text : str, (12287 & 4) != 0 ? editorDraft.parameters : null, (12287 & 8) != 0 ? editorDraft.page : 0, (12287 & 16) != 0 ? editorDraft.asset : null, (12287 & 32) != 0 ? editorDraft.fontChoices : null, (12287 & 64) != 0 ? editorDraft.saved : false, (12287 & 128) != 0 ? editorDraft.desktopExtensions : null, (12287 & 256) != 0 ? editorDraft.writingEffects : null, (12287 & 512) != 0 ? editorDraft.baselineOverrides : arrayList3, (12287 & 1024) != 0 ? editorDraft.fondant : null, (12287 & 2048) != 0 ? editorDraft.grid : GridFormatting.copy$default(grid, arrayList4, null, null, 6, null), (12287 & 4096) != 0 ? editorDraft.note : noteFormattingCopy$default, (12287 & 8192) != 0 ? editorDraft.lesson : null);
    }

    private static final Pair<Integer, Integer> withTableContent$range(EditorDraft editorDraft, String str, int i, int i2) {
        Pair<Integer, Integer> pairM451to = TuplesKt.m451to(Integer.valueOf(i), Integer.valueOf(i2 >= editorDraft.getText().length() ? str.length() : Math.min(i2, str.length())));
        if (pairM451to.getFirst().intValue() < pairM451to.getSecond().intValue()) {
            return pairM451to;
        }
        return null;
    }

    public static /* synthetic */ LessonPage withPdfContent$default(LessonPage lessonPage, List list, float f, float f2, boolean z, boolean z2, int i, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        boolean z3 = z2;
        if ((i2 & 32) != 0) {
            i = 1;
        }
        return withPdfContent(lessonPage, list, f, f2, z, z3, i);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0105  */
    /* JADX WARN: Code duplicated, block: B:44:0x010b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0113  */
    /* JADX WARN: Code duplicated, block: B:49:0x0125  */
    /* JADX WARN: Code duplicated, block: B:70:0x019a  */
    public static final LessonPage withPdfContent(LessonPage lessonPage, List<PdfCharacter> letters, float f, float f2, boolean z, boolean z2, int i) {
        float f3;
        float width;
        int rotation;
        float height;
        Iterator it;
        Object next;
        LessonElement lessonElement;
        String id;
        Object obj;
        LessonElement lessonElement2;
        Intrinsics.checkNotNullParameter(lessonPage, "<this>");
        Intrinsics.checkNotNullParameter(letters, "letters");
        if (Math.abs(f) > Float.MAX_VALUE || Math.abs(f2) > Float.MAX_VALUE || f <= 0.0f || f2 <= 0.0f) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        List listAsReversed = CollectionsKt.asReversed(lessonPage.getElements());
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listAsReversed) {
            if (((LessonElement) obj2).getVector().isEmpty()) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            throw new IllegalArgumentException("请先建立目标格子或文字框".toString());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList<PdfCharacter> arrayList3 = new ArrayList();
        for (Object obj3 : letters) {
            PdfCharacter pdfCharacter = (PdfCharacter) obj3;
            if (!z || pdfCharacter.getRed()) {
                if (!StringsKt.isBlank(pdfCharacter.getText()) || StringsKt.contains$default((CharSequence) pdfCharacter.getText(), ' ', false, 2, (Object) null)) {
                    arrayList3.add(obj3);
                }
            }
        }
        for (PdfCharacter pdfCharacter2 : arrayList3) {
            float x = (pdfCharacter2.getX() + (pdfCharacter2.getWidth() / 2.0f)) / f;
            float y = (pdfCharacter2.getY() - (pdfCharacter2.getHeight() / 2.0f)) / f2;
            int rotation2 = lessonPage.getRotation();
            if (rotation2 != 90) {
                if (rotation2 != 180) {
                    width = lessonPage.getWidth() * x;
                } else {
                    f3 = 1.0f - x;
                }
                rotation = lessonPage.getRotation();
                if (rotation != 90) {
                    height = lessonPage.getHeight() * x;
                } else if (rotation != 180) {
                    height = y * lessonPage.getHeight();
                } else {
                    height = (1.0f - y) * lessonPage.getHeight();
                }
                it = arrayList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    lessonElement2 = (LessonElement) next;
                    if (width < lessonElement2.getX() && width <= lessonElement2.getX() + lessonElement2.getWidth() && height >= lessonElement2.getY() && height <= lessonElement2.getY() + lessonElement2.getHeight()) {
                        break;
                    }
                }
                lessonElement = (LessonElement) next;
                if (lessonElement != null && !StringsKt.isBlank(pdfCharacter2.getText())) {
                    throw new IllegalArgumentException(("第" + i + "页有文字不在现有区域内，请调整文字框或新建模版").toString());
                }
                if (lessonElement == null) {
                    id = lessonElement.getId();
                    obj = linkedHashMap.get(id);
                    if (obj == null) {
                        obj = (List) new ArrayList();
                        linkedHashMap.put(id, obj);
                    }
                    ((List) obj).add(pdfCharacter2);
                }
            } else {
                f3 = 1.0f - y;
            }
            width = f3 * lessonPage.getWidth();
            rotation = lessonPage.getRotation();
            if (rotation != 90) {
                height = lessonPage.getHeight() * x;
            } else if (rotation != 180) {
                height = y * lessonPage.getHeight();
            } else {
                height = (1.0f - y) * lessonPage.getHeight();
            }
            it = arrayList2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                lessonElement2 = (LessonElement) next;
                if (width < lessonElement2.getX()) {
                }
            }
            lessonElement = (LessonElement) next;
            if (lessonElement != null) {
            }
            if (lessonElement == null) {
                id = lessonElement.getId();
                obj = linkedHashMap.get(id);
                if (obj == null) {
                    obj = (List) new ArrayList();
                    linkedHashMap.put(id, obj);
                }
                ((List) obj).add(pdfCharacter2);
            }
        }
        List<LessonElement> elements = lessonPage.getElements();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, 10));
        for (LessonElement lessonElementCopy$default : elements) {
            if (lessonElementCopy$default.getVector().isEmpty()) {
                List<PdfCharacter> listEmptyList = (List) linkedHashMap.get(lessonElementCopy$default.getId());
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                if (z) {
                    List<PdfCharacter> list = listEmptyList;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (!StringsKt.isBlank(((PdfCharacter) it2.next()).getText())) {
                                lessonElementCopy$default = LessonElement.copy$default(lessonElementCopy$default, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, false, PdfGrid.INSTANCE.populate(lessonElementCopy$default.getDraft(), listEmptyList, z2, z), null, null, null, null, 0, 258047, null);
                                break;
                            }
                        }
                    }
                } else {
                    lessonElementCopy$default = LessonElement.copy$default(lessonElementCopy$default, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, false, PdfGrid.INSTANCE.populate(lessonElementCopy$default.getDraft(), listEmptyList, z2, z), null, null, null, null, 0, 258047, null);
                    break;
                    break;
                }
            }
            arrayList4.add(lessonElementCopy$default);
        }
        return LessonPage.copy$default(lessonPage, null, null, 0.0f, 0.0f, null, 0.0f, arrayList4, false, null, 0, 959, null);
    }

    public static final EditorDraft importTablePages(EditorDraft editorDraft, List<LessonPage> pages, int i) {
        LessonDocument lessonDocumentCopy$default;
        Intrinsics.checkNotNullParameter(editorDraft, "<this>");
        Intrinsics.checkNotNullParameter(pages, "pages");
        if (editorDraft.getMode() != CreationMode.TABLE || pages.isEmpty()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int page = 0;
        if (i == 1) {
            if (editorDraft.getLesson().getPages().size() + pages.size() > 100) {
                throw new IllegalArgumentException("表格最多100页".toString());
            }
            lessonDocumentCopy$default = LessonDocument.copy$default(editorDraft.getLesson(), CollectionsKt.plus((Collection) editorDraft.getLesson().getPages(), (Iterable) pages), null, null, null, null, 28, null);
        } else if (i == 2 || i == 3) {
            if (pages.size() > editorDraft.getLesson().getPages().size() - editorDraft.getPage()) {
                throw new IllegalArgumentException("当前表格剩余页数不足".toString());
            }
            List mutableList = CollectionsKt.toMutableList((Collection) editorDraft.getLesson().getPages());
            int i2 = 0;
            for (Object obj : pages) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                LessonPage lessonPage = (LessonPage) obj;
                LessonPage lessonPage2 = (LessonPage) mutableList.get(editorDraft.getPage() + i2);
                List<LessonElement> elements = lessonPage2.getElements();
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(elements, 10)), 16));
                for (Object obj2 : elements) {
                    linkedHashMap.put(((LessonElement) obj2).getId(), obj2);
                }
                if (Intrinsics.areEqual(LessonPage.copy$default(lessonPage, null, null, 0.0f, 0.0f, null, 0.0f, lessonPage2.getElements(), false, null, 0, 959, null), lessonPage2) && lessonPage.getElements().size() == linkedHashMap.size()) {
                    List<LessonElement> elements2 = lessonPage.getElements();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements2, 10));
                    Iterator<T> it = elements2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((LessonElement) it.next()).getId());
                    }
                    if (CollectionsKt.toSet(arrayList).size() == linkedHashMap.size()) {
                        List<LessonElement> elements3 = lessonPage.getElements();
                        if (!(elements3 instanceof Collection) || !elements3.isEmpty()) {
                            for (LessonElement lessonElement : elements3) {
                                LessonElement lessonElement2 = (LessonElement) linkedHashMap.get(lessonElement.getId());
                                if (lessonElement2 == null || !Intrinsics.areEqual(LessonElement.copy$default(lessonElement, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, false, lessonElement2.getDraft(), null, null, null, null, 0, 258047, null), lessonElement2)) {
                                }
                            }
                        }
                        List<LessonElement> elements4 = lessonPage.getElements();
                        if (!(elements4 instanceof Collection) || !elements4.isEmpty()) {
                            for (LessonElement lessonElement3 : elements4) {
                                if (editorDraft.getLesson().getFlowIds().contains(lessonElement3.getId()) && !Intrinsics.areEqual(lessonElement3.getDraft(), ((LessonElement) MapsKt.getValue(linkedHashMap, lessonElement3.getId())).getDraft())) {
                                    throw new IllegalArgumentException("请先取消目标区域的续写设置".toString());
                                }
                            }
                        }
                        mutableList.set(editorDraft.getPage() + i2, lessonPage);
                        i2 = i3;
                    }
                }
                throw new IllegalArgumentException("目标表格已变化，请重新导入".toString());
            }
            lessonDocumentCopy$default = LessonDocument.copy$default(editorDraft.getLesson(), mutableList, null, null, null, null, 28, null);
        } else {
            lessonDocumentCopy$default = new LessonDocument(pages, null, null, null, null, 30, null);
        }
        if (i == 1) {
            page = editorDraft.getLesson().getPages().size();
        } else if (2 <= i && i < 4) {
            page = editorDraft.getPage();
        }
        return LessonDocumentKt.lessonTarget(editorDraft, lessonDocumentCopy$default, page, null);
    }
}
