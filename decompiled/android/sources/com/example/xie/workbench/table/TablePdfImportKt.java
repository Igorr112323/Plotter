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

/* compiled from: TablePdfImport.kt */
@Metadata(m443d1 = {"\u00006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0014\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001aF\u0010\u0006\u001a\u00020\u0007*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0000\u001a\"\u0010\u0012\u001a\u00020\u0003*\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u0014\u001a\u00020\u0011H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m444d2 = {"MM", "", "withTableContent", "Lcom/example/xie/workbench/EditorDraft;", "value", "", "withPdfContent", "Lcom/example/xie/workbench/lesson/LessonPage;", "letters", "", "Lcom/example/xie/workbench/table/PdfCharacter;", "sourceWidth", "sourceHeight", "redOnly", "", "originalLines", "sourcePage", "", "importTablePages", "pages", "action", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class TablePdfImportKt {

    /* renamed from: MM */
    private static final float f354MM = 0.35277778f;

    /* JADX INFO: Access modifiers changed from: private */
    public static final EditorDraft withTableContent(EditorDraft editorDraft, String str) {
        EditorDraft copy;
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
            Pair<Integer, Integer> withTableContent$range = withTableContent$range(editorDraft, str, noteTextStyle.getStart(), noteTextStyle.getEnd());
            NoteTextStyle copy$default = withTableContent$range != null ? NoteTextStyle.copy$default(noteTextStyle, withTableContent$range.getFirst().intValue(), withTableContent$range.getSecond().intValue(), null, null, null, null, null, null, null, false, null, 2044, null) : null;
            if (copy$default != null) {
                arrayList.add(copy$default);
            }
        }
        NoteFormatting copy$default2 = NoteFormatting.copy$default(note, arrayList, null, null, 0.0f, 0.0f, 0.0f, null, 126, null);
        List<BaselineOverride> baselineOverrides = editorDraft.getBaselineOverrides();
        ArrayList arrayList2 = new ArrayList();
        for (BaselineOverride baselineOverride : baselineOverrides) {
            Pair<Integer, Integer> withTableContent$range2 = withTableContent$range(editorDraft, str, baselineOverride.getStart(), baselineOverride.getEnd());
            BaselineOverride copy$default3 = withTableContent$range2 != null ? BaselineOverride.copy$default(baselineOverride, withTableContent$range2.getFirst().intValue(), withTableContent$range2.getSecond().intValue(), 0, 4, null) : null;
            if (copy$default3 != null) {
                arrayList2.add(copy$default3);
            }
        }
        ArrayList arrayList3 = arrayList2;
        GridFormatting grid = editorDraft.getGrid();
        List<TextSizeOverride> textSizes = editorDraft.getGrid().getTextSizes();
        ArrayList arrayList4 = new ArrayList();
        for (TextSizeOverride textSizeOverride : textSizes) {
            Pair<Integer, Integer> withTableContent$range3 = withTableContent$range(editorDraft, str, textSizeOverride.getStart(), textSizeOverride.getEnd());
            TextSizeOverride copy$default4 = withTableContent$range3 != null ? TextSizeOverride.copy$default(textSizeOverride, withTableContent$range3.getFirst().intValue(), withTableContent$range3.getSecond().intValue(), 0, 4, null) : null;
            if (copy$default4 != null) {
                arrayList4.add(copy$default4);
            }
        }
        copy = editorDraft.copy((r29 & 1) != 0 ? editorDraft.mode : null, (r29 & 2) != 0 ? editorDraft.text : str, (r29 & 4) != 0 ? editorDraft.parameters : null, (r29 & 8) != 0 ? editorDraft.page : 0, (r29 & 16) != 0 ? editorDraft.asset : null, (r29 & 32) != 0 ? editorDraft.fontChoices : null, (r29 & 64) != 0 ? editorDraft.saved : false, (r29 & 128) != 0 ? editorDraft.desktopExtensions : null, (r29 & 256) != 0 ? editorDraft.writingEffects : null, (r29 & 512) != 0 ? editorDraft.baselineOverrides : arrayList3, (r29 & 1024) != 0 ? editorDraft.fondant : null, (r29 & 2048) != 0 ? editorDraft.grid : GridFormatting.copy$default(grid, arrayList4, null, null, 6, null), (r29 & 4096) != 0 ? editorDraft.note : copy$default2, (r29 & 8192) != 0 ? editorDraft.lesson : null);
        return copy;
    }

    private static final Pair<Integer, Integer> withTableContent$range(EditorDraft editorDraft, String str, int i, int i2) {
        Pair<Integer, Integer> m451to = TuplesKt.m451to(Integer.valueOf(i), Integer.valueOf(i2 >= editorDraft.getText().length() ? str.length() : Math.min(i2, str.length())));
        if (m451to.getFirst().intValue() < m451to.getSecond().intValue()) {
            return m451to;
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

    /* JADX WARN: Removed duplicated region for block: B:52:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.example.xie.workbench.lesson.LessonPage withPdfContent(com.example.xie.workbench.lesson.LessonPage r27, java.util.List<com.example.xie.workbench.table.PdfCharacter> r28, float r29, float r30, boolean r31, boolean r32, int r33) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.table.TablePdfImportKt.withPdfContent(com.example.xie.workbench.lesson.LessonPage, java.util.List, float, float, boolean, boolean, int):com.example.xie.workbench.lesson.LessonPage");
    }

    public static final EditorDraft importTablePages(EditorDraft editorDraft, List<LessonPage> pages, int i) {
        LessonDocument copy$default;
        Intrinsics.checkNotNullParameter(editorDraft, "<this>");
        Intrinsics.checkNotNullParameter(pages, "pages");
        if (editorDraft.getMode() != CreationMode.TABLE || pages.isEmpty()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i2 = 0;
        if (i == 1) {
            if (editorDraft.getLesson().getPages().size() + pages.size() > 100) {
                throw new IllegalArgumentException("表格最多100页".toString());
            }
            copy$default = LessonDocument.copy$default(editorDraft.getLesson(), CollectionsKt.plus((Collection) editorDraft.getLesson().getPages(), (Iterable) pages), null, null, null, null, 28, null);
        } else if (i == 2 || i == 3) {
            if (pages.size() > editorDraft.getLesson().getPages().size() - editorDraft.getPage()) {
                throw new IllegalArgumentException("当前表格剩余页数不足".toString());
            }
            List mutableList = CollectionsKt.toMutableList((Collection) editorDraft.getLesson().getPages());
            int i3 = 0;
            for (Object obj : pages) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                LessonPage lessonPage = (LessonPage) obj;
                LessonPage lessonPage2 = (LessonPage) mutableList.get(editorDraft.getPage() + i3);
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
                                if (lessonElement2 != null && Intrinsics.areEqual(LessonElement.copy$default(lessonElement, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, false, lessonElement2.getDraft(), null, null, null, null, 0, 258047, null), lessonElement2)) {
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
                        mutableList.set(editorDraft.getPage() + i3, lessonPage);
                        i3 = i4;
                    }
                }
                throw new IllegalArgumentException("目标表格已变化，请重新导入".toString());
            }
            copy$default = LessonDocument.copy$default(editorDraft.getLesson(), mutableList, null, null, null, null, 28, null);
        } else {
            copy$default = new LessonDocument(pages, null, null, null, null, 30, null);
        }
        if (i == 1) {
            i2 = editorDraft.getLesson().getPages().size();
        } else if (2 <= i && i < 4) {
            i2 = editorDraft.getPage();
        }
        return LessonDocumentKt.lessonTarget(editorDraft, copy$default, i2, null);
    }
}
