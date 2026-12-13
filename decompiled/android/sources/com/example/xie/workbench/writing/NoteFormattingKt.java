package com.example.xie.workbench.writing;

import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.PageParameters;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.lesson.LessonDocument;
import com.example.xie.workbench.lesson.LessonDocumentKt;
import com.example.xie.workbench.lesson.LessonElement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NoteFormatting.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a&\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0000\u001a\u001c\u0010\f\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u0006\u001a\u00020\u0007¨\u0006\u000f"}, m444d2 = {"hasValues", "", "Lcom/example/xie/workbench/writing/NoteTextStyle;", "applyTextLayout", "", "Lcom/example/xie/workbench/WorkbenchState;", "mode", "Lcom/example/xie/workbench/CreationMode;", "alignment", "Lcom/example/xie/workbench/writing/GridAlignment;", "indent", "", "applyNoteColor", "color", "Lcom/example/xie/workbench/writing/NotePenColor;", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class NoteFormattingKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean hasValues(NoteTextStyle noteTextStyle) {
        return (noteTextStyle.getFonts() == null && noteTextStyle.getSize() == null && noteTextStyle.getSpacing() == null && noteTextStyle.getBaseline() == null && noteTextStyle.getColor() == null && noteTextStyle.getAlignment() == null && noteTextStyle.getIndent() == null) ? false : true;
    }

    public static /* synthetic */ void applyTextLayout$default(WorkbenchState workbenchState, CreationMode creationMode, GridAlignment gridAlignment, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        applyTextLayout(workbenchState, creationMode, gridAlignment, i);
    }

    public static final void applyTextLayout(WorkbenchState workbenchState, CreationMode mode, final GridAlignment alignment, final int i) {
        PathDocument document;
        List<WritingPage> pages;
        WritingPage writingPage;
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        if (i < 0 || i >= 6) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), mode);
        List<IntRange> listTextSelection = workbenchState.textSelection(mode);
        final LessonElement lessonElementActive = mode.isPageEditor() ? editorDraft.getLesson().active(editorDraft.getPage()) : null;
        if (lessonElementActive != null && lessonElementActive.getVector().isEmpty() && listTextSelection.isEmpty() && !editorDraft.getLesson().getFlowIds().contains(lessonElementActive.getId())) {
            LessonDocumentKt.updateLesson(workbenchState, new Function1() { // from class: com.example.xie.workbench.writing.NoteFormattingKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NoteFormattingKt.applyTextLayout$lambda$1(lessonElementActive, alignment, i, (LessonDocument) obj);
                }
            });
            return;
        }
        WorkbenchState.WritingResult writingResult = workbenchState.writingResult(editorDraft);
        if (writingResult == null || (document = writingResult.getDocument()) == null || (pages = document.getPages()) == null || (writingPage = (WritingPage) CollectionsKt.getOrNull(pages, editorDraft.getPage())) == null || writingPage.getValidationError() != null) {
            return;
        }
        List<List<Integer>> sourceLines = writingPage.getSourceLines();
        ArrayList arrayList = new ArrayList();
        for (Object obj : sourceLines) {
            List list = (List) obj;
            boolean z = list instanceof Collection;
            if (!z || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Character orNull = StringsKt.getOrNull(editorDraft.getText(), ((Number) it.next()).intValue());
                    if (orNull != null && (!CharsKt.isWhitespace(orNull.charValue()))) {
                        if (!listTextSelection.isEmpty()) {
                            if (!z || !list.isEmpty()) {
                                Iterator it2 = list.iterator();
                                while (it2.hasNext()) {
                                    int iIntValue = ((Number) it2.next()).intValue();
                                    List<IntRange> list2 = listTextSelection;
                                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                        Iterator<T> it3 = list2.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                IntRange intRange = (IntRange) it3.next();
                                                int first = intRange.getFirst();
                                                if (iIntValue > intRange.getLast() || first > iIntValue) {
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                    }
                                }
                                break;
                            }
                            break;
                        }
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        ArrayList arrayListTake = arrayList;
        if (listTextSelection.isEmpty() && !mode.isPageEditor()) {
            arrayListTake = CollectionsKt.take(arrayListTake, 1);
        }
        Iterable<List> iterable = arrayListTake;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (List list3 : iterable) {
            arrayList2.add(new IntRange(((Number) CollectionsKt.minOrThrow((Iterable<Double>) list3)).intValue(), ((Number) CollectionsKt.maxOrThrow((Iterable<Double>) list3)).intValue()));
        }
        final ArrayList arrayList3 = arrayList2;
        if (arrayList3.isEmpty()) {
            return;
        }
        final NoteTextStyle noteTextStyle = new NoteTextStyle(0, 0, null, null, null, null, null, alignment, 0, true, null, 1148, null);
        workbenchState.updateDraft(mode, new Function1() { // from class: com.example.xie.workbench.writing.NoteFormattingKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return NoteFormattingKt.applyTextLayout$lambda$9(arrayList3, noteTextStyle, i, (EditorDraft) obj2);
            }
        });
    }

    static final LessonDocument applyTextLayout$lambda$1(LessonElement lessonElement, final GridAlignment gridAlignment, final int i, LessonDocument book) {
        Intrinsics.checkNotNullParameter(book, "book");
        return book.replaceElement(lessonElement.getId(), new Function1() { // from class: com.example.xie.workbench.writing.NoteFormattingKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NoteFormattingKt.applyTextLayout$lambda$1$lambda$0(gridAlignment, i, (LessonElement) obj);
            }
        });
    }

    static final LessonElement applyTextLayout$lambda$1$lambda$0(GridAlignment gridAlignment, int i, LessonElement target) {
        Intrinsics.checkNotNullParameter(target, "target");
        NoteTextStyle noteTextStyle = new NoteTextStyle(0, 0, null, null, null, null, null, gridAlignment, Integer.valueOf(i), true, null, 1148, null);
        NoteFormatting noteFormattingCopy$default = NoteFormatting.copy$default(target.getDraft().getNote().clearFields(noteTextStyle), null, CollectionsKt.emptyList(), null, 0.0f, 0.0f, 0.0f, null, 125, null);
        if (target.getDraft().getText().length() != 0) {
            noteFormattingCopy$default = noteFormattingCopy$default.apply(CollectionsKt.listOf(StringsKt.getIndices(target.getDraft().getText())), noteTextStyle);
        }
        NoteFormatting noteFormatting = noteFormattingCopy$default;
        EditorDraft draft = target.getDraft();
        return LessonElement.copy$default(target, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, false, draft.copy((12287 & 1) != 0 ? draft.mode : null, (12287 & 2) != 0 ? draft.text : null, (12287 & 4) != 0 ? draft.parameters : PageParameters.copy$default(target.getDraft().getParameters(), 0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, i, 0, false, false, false, i > 0, false, 0.0f, false, 0, 0, 4126719, null), (12287 & 8) != 0 ? draft.page : 0, (12287 & 16) != 0 ? draft.asset : null, (12287 & 32) != 0 ? draft.fontChoices : null, (12287 & 64) != 0 ? draft.saved : false, (12287 & 128) != 0 ? draft.desktopExtensions : null, (12287 & 256) != 0 ? draft.writingEffects : null, (12287 & 512) != 0 ? draft.baselineOverrides : null, (12287 & 1024) != 0 ? draft.fondant : null, (12287 & 2048) != 0 ? draft.grid : null, (12287 & 4096) != 0 ? draft.note : noteFormatting, (12287 & 8192) != 0 ? draft.lesson : null), null, null, null, gridAlignment, 0, 192511, null);
    }

    static final EditorDraft applyTextLayout$lambda$9(List list, NoteTextStyle noteTextStyle, int i, EditorDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        NoteFormatting noteFormattingApply = it.getNote().apply(list, noteTextStyle);
        if (i != 0) {
            List<IntRange> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (IntRange intRange : list2) {
                arrayList.add(new IntRange(intRange.getFirst(), intRange.getFirst()));
            }
            noteFormattingApply = noteFormattingApply.apply(arrayList, NoteTextStyle.copy$default(noteTextStyle, 0, 0, null, null, null, null, null, null, Integer.valueOf(i), false, null, 1791, null));
        }
        return it.copy((12287 & 1) != 0 ? it.mode : null, (12287 & 2) != 0 ? it.text : null, (12287 & 4) != 0 ? it.parameters : null, (12287 & 8) != 0 ? it.page : 0, (12287 & 16) != 0 ? it.asset : null, (12287 & 32) != 0 ? it.fontChoices : null, (12287 & 64) != 0 ? it.saved : false, (12287 & 128) != 0 ? it.desktopExtensions : null, (12287 & 256) != 0 ? it.writingEffects : null, (12287 & 512) != 0 ? it.baselineOverrides : null, (12287 & 1024) != 0 ? it.fondant : null, (12287 & 2048) != 0 ? it.grid : null, (12287 & 4096) != 0 ? it.note : noteFormattingApply, (12287 & 8192) != 0 ? it.lesson : null);
    }

    public static /* synthetic */ void applyNoteColor$default(WorkbenchState workbenchState, NotePenColor notePenColor, CreationMode creationMode, int i, Object obj) {
        if ((i & 2) != 0) {
            creationMode = CreationMode.NOTE;
        }
        applyNoteColor(workbenchState, notePenColor, creationMode);
    }

    public static final void applyNoteColor(WorkbenchState workbenchState, final NotePenColor color, CreationMode mode) {
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(mode, "mode");
        EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), mode);
        List<IntRange> listTextSelection = workbenchState.textSelection(mode);
        if (listTextSelection.isEmpty()) {
            listTextSelection = CollectionsKt.listOf(StringsKt.getIndices(editorDraft.getText()));
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listTextSelection) {
            if (!((IntRange) obj).isEmpty()) {
                arrayList.add(obj);
            }
        }
        final ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return;
        }
        workbenchState.updateDraft(mode, new Function1() { // from class: com.example.xie.workbench.writing.NoteFormattingKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return NoteFormattingKt.applyNoteColor$lambda$12(arrayList2, color, (EditorDraft) obj2);
            }
        });
    }

    static final EditorDraft applyNoteColor$lambda$12(List list, NotePenColor notePenColor, EditorDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((12287 & 1) != 0 ? it.mode : null, (12287 & 2) != 0 ? it.text : null, (12287 & 4) != 0 ? it.parameters : null, (12287 & 8) != 0 ? it.page : 0, (12287 & 16) != 0 ? it.asset : null, (12287 & 32) != 0 ? it.fontChoices : null, (12287 & 64) != 0 ? it.saved : false, (12287 & 128) != 0 ? it.desktopExtensions : null, (12287 & 256) != 0 ? it.writingEffects : null, (12287 & 512) != 0 ? it.baselineOverrides : null, (12287 & 1024) != 0 ? it.fondant : null, (12287 & 2048) != 0 ? it.grid : null, (12287 & 4096) != 0 ? it.note : it.getNote().apply(list, new NoteTextStyle(0, 0, null, null, null, null, notePenColor, null, null, false, null, 1980, null)), (12287 & 8192) != 0 ? it.lesson : null);
    }
}
