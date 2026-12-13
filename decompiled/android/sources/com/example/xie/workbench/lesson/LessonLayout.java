package com.example.xie.workbench.lesson;

import androidx.window.reflection.WindowExtensionsConstants;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.PageParameters;
import com.example.xie.workbench.table.TableRotationKt;
import com.example.xie.workbench.writing.GridAlignment;
import com.example.xie.workbench.writing.NoteFormatting;
import com.example.xie.workbench.writing.NoteTextStyle;
import com.example.xie.workbench.writing.PathDocument;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.example.xie.workbench.writing.WritingEffects;
import com.example.xie.workbench.writing.WritingPage;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: LessonLayout.kt */
@Metadata(m443d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\tJ\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J$\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\tH\u0002J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\u001b¨\u0006\u001c"}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonLayout;", "", "<init>", "()V", WindowExtensionsConstants.LAYOUT_PACKAGE, "Lcom/example/xie/workbench/writing/PathDocument;", "draft", "Lcom/example/xie/workbench/EditorDraft;", "render", "Lkotlin/Function1;", "localDraft", "element", "Lcom/example/xie/workbench/lesson/LessonElement;", "effects", "Lcom/example/xie/workbench/writing/WritingEffects;", "fitFixedLines", ImagesContract.LOCAL, "slice", "Lcom/example/xie/workbench/writing/NoteFormatting;", "note", "from", "", "to", "borders", "", "Lcom/example/xie/workbench/writing/PenStroke;", "page", "Lcom/example/xie/workbench/lesson/LessonPage;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class LessonLayout {
    public static final int $stable = 0;
    public static final LessonLayout INSTANCE = new LessonLayout();

    private LessonLayout() {
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0665  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.example.xie.workbench.writing.PathDocument layout(com.example.xie.workbench.EditorDraft r56, kotlin.jvm.functions.Function1<? super com.example.xie.workbench.EditorDraft, com.example.xie.workbench.writing.PathDocument> r57) {
        /*
            Method dump skipped, instructions count: 2293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.lesson.LessonLayout.layout(com.example.xie.workbench.EditorDraft, kotlin.jvm.functions.Function1):com.example.xie.workbench.writing.PathDocument");
    }

    static final CharSequence layout$lambda$20(LessonPage p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return CollectionsKt.joinToString$default(p.getElements(), null, null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.lesson.LessonLayout$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonLayout.layout$lambda$20$lambda$19((LessonElement) obj);
            }
        }, 31, null);
    }

    static final CharSequence layout$lambda$20$lambda$19(LessonElement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDraft().getText();
    }

    private final EditorDraft localDraft(LessonElement element, WritingEffects effects) {
        EditorDraft copy;
        float coerceAtLeast = RangesKt.coerceAtLeast(TableRotationKt.getContentWidth(element) - (element.getPadding() * 2.0f), 0.1f);
        float coerceAtLeast2 = RangesKt.coerceAtLeast(TableRotationKt.getContentHeight(element) - (element.getPadding() * 2.0f), 0.1f);
        PageParameters parameters = element.getDraft().getParameters();
        float coerceAtLeast3 = RangesKt.coerceAtLeast(parameters.getRowSpacing() + 5.0f, 0.1f);
        boolean z = element.getLines() > 0;
        int lines = z ? element.getLines() : RangesKt.coerceAtLeast((int) Math.floor(coerceAtLeast2 / coerceAtLeast3), 1);
        if (z) {
            coerceAtLeast3 = coerceAtLeast2 / lines;
        }
        float min = Math.min(coerceAtLeast3, 5.0f);
        float coerceIn = z ? RangesKt.coerceIn(coerceAtLeast3 - parameters.getRowSpacing(), 0.1f * min, min) : 5.0f;
        EditorDraft draft = element.getDraft();
        CreationMode creationMode = CreationMode.NOTE;
        LessonDocument lessonDocument = new LessonDocument(null, null, null, null, null, 31, null);
        NoteFormatting note = element.getDraft().getNote();
        int coerceIn2 = RangesKt.coerceIn(lines, 1, 100);
        ArrayList arrayList = new ArrayList(coerceIn2);
        for (int i = 0; i < coerceIn2; i++) {
            GridAlignment gridAlignment = (GridAlignment) CollectionsKt.getOrNull(element.getDraft().getNote().getAlignments(), i);
            if (gridAlignment == null) {
                gridAlignment = element.getAlignment();
            }
            arrayList.add(gridAlignment);
        }
        copy = draft.copy((r29 & 1) != 0 ? draft.mode : creationMode, (r29 & 2) != 0 ? draft.text : null, (r29 & 4) != 0 ? draft.parameters : PageParameters.copy$default(parameters, coerceAtLeast, lines * coerceAtLeast3, RangesKt.coerceIn(lines, 1, 100), 0, RangesKt.coerceIn(MathKt.roundToInt((parameters.getFontScale() * coerceIn) / coerceAtLeast3), 10, 500), 0.0f, 0.0f, 0.0f, 0.0f, "横向", null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 3501288, null), (r29 & 8) != 0 ? draft.page : 0, (r29 & 16) != 0 ? draft.asset : null, (r29 & 32) != 0 ? draft.fontChoices : null, (r29 & 64) != 0 ? draft.saved : false, (r29 & 128) != 0 ? draft.desktopExtensions : null, (r29 & 256) != 0 ? draft.writingEffects : effects, (r29 & 512) != 0 ? draft.baselineOverrides : null, (r29 & 1024) != 0 ? draft.fondant : null, (r29 & 2048) != 0 ? draft.grid : null, (r29 & 4096) != 0 ? draft.note : NoteFormatting.copy$default(note, null, arrayList, null, 0.0f, 0.0f, 0.0f, null, 125, null), (r29 & 8192) != 0 ? draft.lesson : lessonDocument);
        return copy;
    }

    private final PathDocument fitFixedLines(EditorDraft local, Function1<? super EditorDraft, PathDocument> render) {
        EditorDraft copy;
        EditorDraft editorDraft = local;
        PathDocument invoke = render.invoke(editorDraft);
        boolean z = true;
        if (invoke.getPages().size() <= 1) {
            return invoke;
        }
        int i = 10;
        PathDocument pathDocument = invoke;
        int fontScale = editorDraft.getParameters().getFontScale() - 1;
        int i2 = 10;
        while (i2 <= fontScale) {
            int i3 = (i2 + fontScale) / 2;
            float fontScale2 = i3 / editorDraft.getParameters().getFontScale();
            NoteFormatting note = editorDraft.getNote();
            List<NoteTextStyle> spans = editorDraft.getNote().getSpans();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(spans, i));
            for (NoteTextStyle noteTextStyle : spans) {
                arrayList.add(NoteTextStyle.copy$default(noteTextStyle, 0, 0, null, noteTextStyle.getSize() != null ? Integer.valueOf(RangesKt.coerceAtLeast(MathKt.roundToInt(r11.intValue() * fontScale2), i)) : null, null, null, null, null, null, false, null, 2039, null));
            }
            NoteFormatting copy$default = NoteFormatting.copy$default(note, arrayList, null, null, 0.0f, 0.0f, 0.0f, null, 126, null);
            int i4 = fontScale;
            int i5 = i2;
            int i6 = i;
            copy = editorDraft.copy((r29 & 1) != 0 ? editorDraft.mode : null, (r29 & 2) != 0 ? editorDraft.text : null, (r29 & 4) != 0 ? editorDraft.parameters : PageParameters.copy$default(editorDraft.getParameters(), 0.0f, 0.0f, 0, 0, i3, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4194287, null), (r29 & 8) != 0 ? editorDraft.page : 0, (r29 & 16) != 0 ? editorDraft.asset : null, (r29 & 32) != 0 ? editorDraft.fontChoices : null, (r29 & 64) != 0 ? editorDraft.saved : false, (r29 & 128) != 0 ? editorDraft.desktopExtensions : null, (r29 & 256) != 0 ? editorDraft.writingEffects : null, (r29 & 512) != 0 ? editorDraft.baselineOverrides : null, (r29 & 1024) != 0 ? editorDraft.fondant : null, (r29 & 2048) != 0 ? editorDraft.grid : null, (r29 & 4096) != 0 ? editorDraft.note : copy$default, (r29 & 8192) != 0 ? editorDraft.lesson : null);
            PathDocument invoke2 = render.invoke(copy);
            if (invoke2.getPages().size() <= 1) {
                List<WritingPage> pages = invoke2.getPages();
                if (!(pages instanceof Collection) || !pages.isEmpty()) {
                    Iterator<T> it = pages.iterator();
                    while (it.hasNext()) {
                        if (((WritingPage) it.next()).getValidationError() != null) {
                        }
                    }
                }
                i2 = i3 + 1;
                editorDraft = local;
                pathDocument = invoke2;
                z = true;
                fontScale = i4;
                i = i6;
            }
            fontScale = i3 - 1;
            editorDraft = local;
            z = true;
            i2 = i5;
            i = i6;
        }
        return pathDocument;
    }

    private final NoteFormatting slice(NoteFormatting note, int from, int to) {
        List<NoteTextStyle> spans = note.getSpans();
        ArrayList arrayList = new ArrayList();
        for (NoteTextStyle noteTextStyle : spans) {
            int max = Math.max(noteTextStyle.getStart(), from);
            int min = Math.min(noteTextStyle.getEnd(), to);
            NoteTextStyle copy$default = min > max ? NoteTextStyle.copy$default(noteTextStyle, max - from, min - from, null, null, null, null, null, null, null, false, null, 2044, null) : null;
            if (copy$default != null) {
                arrayList.add(copy$default);
            }
        }
        return NoteFormatting.copy$default(note, arrayList, CollectionsKt.emptyList(), null, 0.0f, 0.0f, 0.0f, null, 124, null);
    }

    public final List<PenStroke> borders(LessonPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        List<LessonElement> elements = page.getElements();
        ArrayList<LessonElement> arrayList = new ArrayList();
        for (Object obj : elements) {
            if (((LessonElement) obj).isCell()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (LessonElement lessonElement : arrayList) {
            CollectionsKt.addAll(arrayList2, CollectionsKt.listOf((Object[]) new LessonLayout$borders$Edge[]{new LessonLayout$borders$Edge(true, lessonElement.getY(), lessonElement.getX(), lessonElement.getX() + lessonElement.getWidth()), new LessonLayout$borders$Edge(true, lessonElement.getY() + lessonElement.getHeight(), lessonElement.getX(), lessonElement.getX() + lessonElement.getWidth()), new LessonLayout$borders$Edge(false, lessonElement.getX(), lessonElement.getY(), lessonElement.getY() + lessonElement.getHeight()), new LessonLayout$borders$Edge(false, lessonElement.getX() + lessonElement.getWidth(), lessonElement.getY(), lessonElement.getY() + lessonElement.getHeight())}));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList2) {
            LessonLayout$borders$Edge lessonLayout$borders$Edge = (LessonLayout$borders$Edge) obj2;
            Pair m451to = TuplesKt.m451to(Boolean.valueOf(lessonLayout$borders$Edge.getHorizontal()), Integer.valueOf(MathKt.roundToInt(lessonLayout$borders$Edge.getPosition() * 10000.0f)));
            Object obj3 = linkedHashMap.get(m451to);
            if (obj3 == null) {
                obj3 = (List) new ArrayList();
                linkedHashMap.put(m451to, obj3);
            }
            ((List) obj3).add(obj2);
        }
        Collection<List> values = linkedHashMap.values();
        ArrayList arrayList3 = new ArrayList();
        for (List list : values) {
            ArrayList arrayList4 = new ArrayList();
            for (LessonLayout$borders$Edge lessonLayout$borders$Edge2 : CollectionsKt.sortedWith(list, new Comparator() { // from class: com.example.xie.workbench.lesson.LessonLayout$borders$lambda$32$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Float.valueOf(((LessonLayout$borders$Edge) t).getStart()), Float.valueOf(((LessonLayout$borders$Edge) t2).getStart()));
                }
            })) {
                LessonLayout$borders$Edge lessonLayout$borders$Edge3 = (LessonLayout$borders$Edge) CollectionsKt.lastOrNull((List) arrayList4);
                if (lessonLayout$borders$Edge3 == null || lessonLayout$borders$Edge2.getStart() > lessonLayout$borders$Edge3.getEnd() + 1.0E-4f) {
                    arrayList4.add(lessonLayout$borders$Edge2);
                } else {
                    arrayList4.set(CollectionsKt.getLastIndex(arrayList4), LessonLayout$borders$Edge.copy$default(lessonLayout$borders$Edge3, false, 0.0f, 0.0f, Math.max(lessonLayout$borders$Edge3.getEnd(), lessonLayout$borders$Edge2.getEnd()), 7, null));
                }
            }
            ArrayList<LessonLayout$borders$Edge> arrayList5 = arrayList4;
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
            for (LessonLayout$borders$Edge lessonLayout$borders$Edge4 : arrayList5) {
                arrayList6.add(new PenStroke(lessonLayout$borders$Edge4.getHorizontal() ? CollectionsKt.listOf((Object[]) new PenPoint[]{new PenPoint(lessonLayout$borders$Edge4.getStart(), lessonLayout$borders$Edge4.getPosition()), new PenPoint(lessonLayout$borders$Edge4.getEnd(), lessonLayout$borders$Edge4.getPosition())}) : CollectionsKt.listOf((Object[]) new PenPoint[]{new PenPoint(lessonLayout$borders$Edge4.getPosition(), lessonLayout$borders$Edge4.getStart()), new PenPoint(lessonLayout$borders$Edge4.getPosition(), lessonLayout$borders$Edge4.getEnd())}), null, null, 0, 14, null));
            }
            CollectionsKt.addAll(arrayList3, arrayList6);
        }
        return arrayList3;
    }
}
