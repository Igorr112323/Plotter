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

/* compiled from: NoteFormatting.kt */
@Metadata(m443d1 = {"\u00000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a&\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0000\u001a\u001c\u0010\f\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u0006\u001a\u00020\u0007¨\u0006\u000f"}, m444d2 = {"hasValues", "", "Lcom/example/xie/workbench/writing/NoteTextStyle;", "applyTextLayout", "", "Lcom/example/xie/workbench/WorkbenchState;", "mode", "Lcom/example/xie/workbench/CreationMode;", "alignment", "Lcom/example/xie/workbench/writing/GridAlignment;", "indent", "", "applyNoteColor", "color", "Lcom/example/xie/workbench/writing/NotePenColor;", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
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
        List<IntRange> textSelection = workbenchState.textSelection(mode);
        final LessonElement active = mode.isPageEditor() ? editorDraft.getLesson().active(editorDraft.getPage()) : null;
        if (active != null && active.getVector().isEmpty() && textSelection.isEmpty() && !editorDraft.getLesson().getFlowIds().contains(active.getId())) {
            LessonDocumentKt.updateLesson(workbenchState, new Function1() { // from class: com.example.xie.workbench.writing.NoteFormattingKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NoteFormattingKt.applyTextLayout$lambda$1(LessonElement.this, alignment, i, (LessonDocument) obj);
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
                while (true) {
                    if (it.hasNext()) {
                        if (StringsKt.getOrNull(editorDraft.getText(), ((Number) it.next()).intValue()) != null && (!CharsKt.isWhitespace(r13.charValue()))) {
                            if (!textSelection.isEmpty()) {
                                if (!z || !list.isEmpty()) {
                                    Iterator it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        int intValue = ((Number) it2.next()).intValue();
                                        List<IntRange> list2 = textSelection;
                                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                            for (IntRange intRange : list2) {
                                                int first = intRange.getFirst();
                                                if (intValue > intRange.getLast() || first > intValue) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            arrayList.add(obj);
                            break;
                        }
                    }
                }
            }
        }
        ArrayList arrayList2 = arrayList;
        if (textSelection.isEmpty() && !mode.isPageEditor()) {
            arrayList2 = CollectionsKt.take(arrayList2, 1);
        }
        Iterable<List> iterable = arrayList2;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (List list3 : iterable) {
            arrayList3.add(new IntRange(((Number) CollectionsKt.minOrThrow((Iterable<Double>) list3)).intValue(), ((Number) CollectionsKt.maxOrThrow((Iterable<Double>) list3)).intValue()));
        }
        final ArrayList arrayList4 = arrayList3;
        if (arrayList4.isEmpty()) {
            return;
        }
        final NoteTextStyle noteTextStyle = new NoteTextStyle(0, 0, null, null, null, null, null, alignment, 0, true, null, 1148, null);
        workbenchState.updateDraft(mode, new Function1() { // from class: com.example.xie.workbench.writing.NoteFormattingKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return NoteFormattingKt.applyTextLayout$lambda$9(arrayList4, noteTextStyle, i, (EditorDraft) obj2);
            }
        });
    }

    static final LessonDocument applyTextLayout$lambda$1(LessonElement lessonElement, final GridAlignment gridAlignment, final int i, LessonDocument book) {
        Intrinsics.checkNotNullParameter(book, "book");
        return book.replaceElement(lessonElement.getId(), new Function1() { // from class: com.example.xie.workbench.writing.NoteFormattingKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NoteFormattingKt.applyTextLayout$lambda$1$lambda$0(GridAlignment.this, i, (LessonElement) obj);
            }
        });
    }

    static final LessonElement applyTextLayout$lambda$1$lambda$0(GridAlignment gridAlignment, int i, LessonElement target) {
        EditorDraft copy;
        Intrinsics.checkNotNullParameter(target, "target");
        NoteTextStyle noteTextStyle = new NoteTextStyle(0, 0, null, null, null, null, null, gridAlignment, Integer.valueOf(i), true, null, 1148, null);
        NoteFormatting copy$default = NoteFormatting.copy$default(target.getDraft().getNote().clearFields(noteTextStyle), null, CollectionsKt.emptyList(), null, 0.0f, 0.0f, 0.0f, null, 125, null);
        if (target.getDraft().getText().length() != 0) {
            copy$default = copy$default.apply(CollectionsKt.listOf(StringsKt.getIndices(target.getDraft().getText())), noteTextStyle);
        }
        copy = r2.copy((r29 & 1) != 0 ? r2.mode : null, (r29 & 2) != 0 ? r2.text : null, (r29 & 4) != 0 ? r2.parameters : PageParameters.copy$default(target.getDraft().getParameters(), 0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, i, 0, false, false, false, i > 0, false, 0.0f, false, 0, 0, 4126719, null), (r29 & 8) != 0 ? r2.page : 0, (r29 & 16) != 0 ? r2.asset : null, (r29 & 32) != 0 ? r2.fontChoices : null, (r29 & 64) != 0 ? r2.saved : false, (r29 & 128) != 0 ? r2.desktopExtensions : null, (r29 & 256) != 0 ? r2.writingEffects : null, (r29 & 512) != 0 ? r2.baselineOverrides : null, (r29 & 1024) != 0 ? r2.fondant : null, (r29 & 2048) != 0 ? r2.grid : null, (r29 & 4096) != 0 ? r2.note : copy$default, (r29 & 8192) != 0 ? target.getDraft().lesson : null);
        return LessonElement.copy$default(target, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, false, copy, null, null, null, gridAlignment, 0, 192511, null);
    }

    static final EditorDraft applyTextLayout$lambda$9(List list, NoteTextStyle noteTextStyle, int i, EditorDraft it) {
        EditorDraft copy;
        Intrinsics.checkNotNullParameter(it, "it");
        NoteFormatting apply = it.getNote().apply(list, noteTextStyle);
        if (i != 0) {
            List<IntRange> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (IntRange intRange : list2) {
                arrayList.add(new IntRange(intRange.getFirst(), intRange.getFirst()));
            }
            apply = apply.apply(arrayList, NoteTextStyle.copy$default(noteTextStyle, 0, 0, null, null, null, null, null, null, Integer.valueOf(i), false, null, 1791, null));
        }
        copy = it.copy((r29 & 1) != 0 ? it.mode : null, (r29 & 2) != 0 ? it.text : null, (r29 & 4) != 0 ? it.parameters : null, (r29 & 8) != 0 ? it.page : 0, (r29 & 16) != 0 ? it.asset : null, (r29 & 32) != 0 ? it.fontChoices : null, (r29 & 64) != 0 ? it.saved : false, (r29 & 128) != 0 ? it.desktopExtensions : null, (r29 & 256) != 0 ? it.writingEffects : null, (r29 & 512) != 0 ? it.baselineOverrides : null, (r29 & 1024) != 0 ? it.fondant : null, (r29 & 2048) != 0 ? it.grid : null, (r29 & 4096) != 0 ? it.note : apply, (r29 & 8192) != 0 ? it.lesson : null);
        return copy;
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
        List<IntRange> textSelection = workbenchState.textSelection(mode);
        if (textSelection.isEmpty()) {
            textSelection = CollectionsKt.listOf(StringsKt.getIndices(editorDraft.getText()));
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : textSelection) {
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
        EditorDraft copy;
        Intrinsics.checkNotNullParameter(it, "it");
        copy = it.copy((r29 & 1) != 0 ? it.mode : null, (r29 & 2) != 0 ? it.text : null, (r29 & 4) != 0 ? it.parameters : null, (r29 & 8) != 0 ? it.page : 0, (r29 & 16) != 0 ? it.asset : null, (r29 & 32) != 0 ? it.fontChoices : null, (r29 & 64) != 0 ? it.saved : false, (r29 & 128) != 0 ? it.desktopExtensions : null, (r29 & 256) != 0 ? it.writingEffects : null, (r29 & 512) != 0 ? it.baselineOverrides : null, (r29 & 1024) != 0 ? it.fondant : null, (r29 & 2048) != 0 ? it.grid : null, (r29 & 4096) != 0 ? it.note : it.getNote().apply(list, new NoteTextStyle(0, 0, null, null, null, null, notePenColor, null, null, false, null, 1980, null)), (r29 & 8192) != 0 ? it.lesson : null);
        return copy;
    }
}
