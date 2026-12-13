package com.example.xie.workbench.lesson;

import androidx.window.reflection.WindowExtensionsConstants;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.PageParameters;
import com.example.xie.workbench.machine.CoordinateConfig;
import com.example.xie.workbench.table.TableRotationKt;
import com.example.xie.workbench.writing.GlyphPlacement;
import com.example.xie.workbench.writing.GridAlignment;
import com.example.xie.workbench.writing.InkBounds;
import com.example.xie.workbench.writing.NoteFormatting;
import com.example.xie.workbench.writing.NotePenColor;
import com.example.xie.workbench.writing.NoteTextStyle;
import com.example.xie.workbench.writing.PathDocument;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.example.xie.workbench.writing.TrialWritePolicy;
import com.example.xie.workbench.writing.WritingEffects;
import com.example.xie.workbench.writing.WritingPage;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LessonLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\tJ\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J$\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\tH\u0002J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\u001b¨\u0006\u001c"}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonLayout;", "", "<init>", "()V", WindowExtensionsConstants.LAYOUT_PACKAGE, "Lcom/example/xie/workbench/writing/PathDocument;", "draft", "Lcom/example/xie/workbench/EditorDraft;", "render", "Lkotlin/Function1;", "localDraft", "element", "Lcom/example/xie/workbench/lesson/LessonElement;", "effects", "Lcom/example/xie/workbench/writing/WritingEffects;", "fitFixedLines", ImagesContract.LOCAL, "slice", "Lcom/example/xie/workbench/writing/NoteFormatting;", "note", "from", "", "to", "borders", "", "Lcom/example/xie/workbench/writing/PenStroke;", "page", "Lcom/example/xie/workbench/lesson/LessonPage;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class LessonLayout {
    public static final int $stable = 0;
    public static final LessonLayout INSTANCE = new LessonLayout();

    private LessonLayout() {
    }

    /* JADX WARN: Code duplicated, block: B:163:0x0665  */
    public final PathDocument layout(EditorDraft draft, Function1<? super EditorDraft, PathDocument> render) {
        ArrayList arrayList;
        char c;
        LinkedHashMap linkedHashMapEmptyMap;
        LessonElement lessonElementCopy$default;
        LessonDocument lessonDocument;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList2;
        int i;
        LinkedHashSet linkedHashSet;
        String message;
        List<WritingPage> listTake;
        ArrayList arrayListEmptyList;
        Object obj;
        int iIntValue;
        Function1<? super EditorDraft, PathDocument> render2 = render;
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(render2, "render");
        LessonDocument lesson = draft.getLesson();
        String content = lesson.getContent();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        String strDrop = content;
        int i2 = 0;
        for (String str : lesson.getFlowIds()) {
            List<LessonPage> pages = lesson.getPages();
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it = pages.iterator();
            while (it.hasNext()) {
                CollectionsKt.addAll(arrayList3, ((LessonPage) it.next()).getElements());
            }
            Iterator it2 = arrayList3.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                Object next = it2.next();
                if (Intrinsics.areEqual(((LessonElement) next).getId(), str)) {
                    obj = next;
                    break;
                }
            }
            LessonElement lessonElement = (LessonElement) obj;
            if (lessonElement != null) {
                LessonLayout lessonLayout = INSTANCE;
                NoteFormatting noteFormattingSlice = lessonLayout.slice(lesson.getFormatting(), i2, strDrop.length() + i2);
                EditorDraft draft2 = lessonElement.getDraft();
                PathDocument pathDocumentInvoke = render2.invoke(lessonLayout.localDraft(LessonElement.copy$default(lessonElement, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, false, draft2.copy((12287 & 1) != 0 ? draft2.mode : null, (12287 & 2) != 0 ? draft2.text : strDrop, (12287 & 4) != 0 ? draft2.parameters : null, (12287 & 8) != 0 ? draft2.page : 0, (12287 & 16) != 0 ? draft2.asset : null, (12287 & 32) != 0 ? draft2.fontChoices : null, (12287 & 64) != 0 ? draft2.saved : false, (12287 & 128) != 0 ? draft2.desktopExtensions : null, (12287 & 256) != 0 ? draft2.writingEffects : null, (12287 & 512) != 0 ? draft2.baselineOverrides : null, (12287 & 1024) != 0 ? draft2.fondant : null, (12287 & 2048) != 0 ? draft2.grid : null, (12287 & 4096) != 0 ? draft2.note : noteFormattingSlice, (12287 & 8192) != 0 ? draft2.lesson : null), null, null, null, null, 0, 258047, null), draft.getWritingEffects()));
                if (pathDocumentInvoke.getPages().size() <= 1) {
                    iIntValue = strDrop.length();
                } else {
                    Integer num = (Integer) CollectionsKt.minOrNull((Iterable) CollectionsKt.flatten(pathDocumentInvoke.getPages().get(1).getSourceLines()));
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        Integer num2 = (Integer) CollectionsKt.firstOrNull((List) pathDocumentInvoke.getPages().get(1).getSourceAnchors());
                        iIntValue = num2 != null ? num2.intValue() : 0;
                    }
                }
                linkedHashMap2.put(str, new Triple(StringsKt.take(strDrop, iIntValue), lessonLayout.slice(noteFormattingSlice, 0, iIntValue), Integer.valueOf(i2)));
                i2 += iIntValue;
                strDrop = StringsKt.drop(strDrop, iIntValue);
            }
        }
        List<LessonPage> pages2 = lesson.getPages();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(pages2, 10));
        Iterator it3 = pages2.iterator();
        int i3 = 0;
        while (true) {
            String str2 = "";
            if (!it3.hasNext()) {
                break;
            }
            Object next2 = it3.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            LessonPage lessonPage = (LessonPage) next2;
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            Iterator it4 = it3;
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            String str3 = strDrop;
            ArrayList arrayList9 = new ArrayList();
            int i5 = 0;
            for (Object obj2 : lessonPage.getElements()) {
                String str4 = str2;
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                LessonElement lessonElement2 = (LessonElement) obj2;
                Triple triple = (Triple) linkedHashMap2.get(lessonElement2.getId());
                if (triple == null) {
                    lessonElementCopy$default = lessonElement2;
                } else {
                    EditorDraft draft3 = lessonElement2.getDraft();
                    lessonElementCopy$default = LessonElement.copy$default(lessonElement2, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, false, draft3.copy((12287 & 1) != 0 ? draft3.mode : null, (12287 & 2) != 0 ? draft3.text : (String) triple.getFirst(), (12287 & 4) != 0 ? draft3.parameters : null, (12287 & 8) != 0 ? draft3.page : 0, (12287 & 16) != 0 ? draft3.asset : null, (12287 & 32) != 0 ? draft3.fontChoices : null, (12287 & 64) != 0 ? draft3.saved : false, (12287 & 128) != 0 ? draft3.desktopExtensions : null, (12287 & 256) != 0 ? draft3.writingEffects : null, (12287 & 512) != 0 ? draft3.baselineOverrides : null, (12287 & 1024) != 0 ? draft3.fondant : null, (12287 & 2048) != 0 ? draft3.grid : null, (12287 & 4096) != 0 ? draft3.note : (NoteFormatting) triple.getSecond(), (12287 & 8192) != 0 ? draft3.lesson : null), null, null, null, null, 0, 258047, null);
                }
                if (lessonElementCopy$default.getVector().isEmpty()) {
                    lessonDocument = lesson;
                    linkedHashMap = linkedHashMap2;
                    arrayList2 = arrayList4;
                    i = i4;
                    LessonElement lessonElement3 = lessonElementCopy$default;
                    if (!StringsKt.isBlank(lessonElement3.getDraft().getText())) {
                        try {
                            LessonLayout lessonLayout2 = INSTANCE;
                            EditorDraft editorDraftLocalDraft = lessonLayout2.localDraft(lessonElement3, draft.getWritingEffects());
                            boolean z = lessonElement3.getLines() > 0;
                            PathDocument pathDocumentFitFixedLines = (z && lessonElement3.getAutoFit() && triple == null) ? lessonLayout2.fitFixedLines(editorDraftLocalDraft, render2) : render2.invoke(editorDraftLocalDraft);
                            linkedHashSet2.add(pathDocumentFitFixedLines.getFontHash());
                            linkedHashSet3.addAll(StringsKt.toList(pathDocumentFitFixedLines.getMissingCharacters()));
                            List<WritingPage> pages3 = pathDocumentFitFixedLines.getPages();
                            ArrayList arrayList10 = new ArrayList();
                            Iterator<T> it5 = pages3.iterator();
                            while (it5.hasNext()) {
                                String validationError = ((WritingPage) it5.next()).getValidationError();
                                if (validationError != null) {
                                    arrayList10.add(validationError);
                                }
                            }
                            Iterator it6 = arrayList10.iterator();
                            while (it6.hasNext()) {
                                arrayList9.add((String) it6.next());
                            }
                            boolean z2 = pathDocumentFitFixedLines.getPages().size() > 1;
                            String str5 = lessonElement3.isCell() ? "格子" : "文字框";
                            if (z2 && z) {
                                arrayList9.add(str5 + i6 + "内容超出固定行数，请调整行数或字号");
                            } else if (z2 && !lessonElement3.getAutoFit()) {
                                arrayList9.add(str5 + i6 + "内容超出，请增大区域、减小字号或设置续写");
                            }
                            float fCoerceAtLeast = RangesKt.coerceAtLeast(TableRotationKt.getContentWidth(lessonElement3) - (lessonElement3.getPadding() * 2.0f), 0.1f);
                            float fCoerceAtLeast2 = RangesKt.coerceAtLeast(TableRotationKt.getContentHeight(lessonElement3) - (2.0f * lessonElement3.getPadding()), 0.1f);
                            float size = pathDocumentFitFixedLines.getPages().size() * pathDocumentFitFixedLines.getPaperHeightMm();
                            float fMin = 1.0f;
                            if (lessonElement3.getAutoFit() && !z) {
                                fMin = Math.min(1.0f, Math.min(fCoerceAtLeast2 / size, fCoerceAtLeast / pathDocumentFitFixedLines.getPaperWidthMm()));
                            }
                            if (z) {
                                try {
                                    listTake = CollectionsKt.take(pathDocumentFitFixedLines.getPages(), 1);
                                } catch (Exception e) {
                                    e = e;
                                    linkedHashSet = linkedHashSet2;
                                    message = e.getMessage();
                                    if (message == null) {
                                        message = "教案排版失败";
                                    }
                                    arrayList9.add(message);
                                    render2 = render;
                                    i5 = i6;
                                    str2 = str4;
                                    linkedHashMap2 = linkedHashMap;
                                    i4 = i;
                                    lesson = lessonDocument;
                                    linkedHashSet2 = linkedHashSet;
                                    arrayList4 = arrayList2;
                                }
                            } else {
                                listTake = pathDocumentFitFixedLines.getPages();
                            }
                            Iterator it7 = listTake.iterator();
                            int i7 = 0;
                            while (it7.hasNext()) {
                                Object next3 = it7.next();
                                int i8 = i7 + 1;
                                if (i7 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                WritingPage writingPage = (WritingPage) next3;
                                int size2 = arrayList5.size();
                                List<PenStroke> strokes = writingPage.getStrokes();
                                float f = fMin;
                                Iterator it8 = it7;
                                PathDocument pathDocument = pathDocumentFitFixedLines;
                                ArrayList arrayList11 = new ArrayList(CollectionsKt.collectionSizeOrDefault(strokes, 10));
                                Iterator it9 = strokes.iterator();
                                while (it9.hasNext()) {
                                    PenStroke penStroke = (PenStroke) it9.next();
                                    Iterator it10 = it9;
                                    linkedHashSet = linkedHashSet2;
                                    try {
                                        ArrayList arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(penStroke.getPoints(), 10));
                                        for (Iterator it11 = r4.iterator(); it11.hasNext(); it11 = it11) {
                                            PenPoint penPoint = (PenPoint) it11.next();
                                            arrayList12.add(TableRotationKt.contentPointOnPage(lessonElement3, new PenPoint(lessonElement3.getPadding() + (penPoint.getX() * f), lessonElement3.getPadding() + ((penPoint.getY() + (i7 * pathDocument.getPaperHeightMm())) * f))));
                                        }
                                        arrayList11.add(PenStroke.copy$default(penStroke, arrayList12, null, null, 0, 14, null));
                                        it9 = it10;
                                        linkedHashSet2 = linkedHashSet;
                                    } catch (Exception e2) {
                                        e = e2;
                                        message = e.getMessage();
                                        if (message == null) {
                                            message = "教案排版失败";
                                        }
                                        arrayList9.add(message);
                                        render2 = render;
                                        i5 = i6;
                                        str2 = str4;
                                        linkedHashMap2 = linkedHashMap;
                                        i4 = i;
                                        lesson = lessonDocument;
                                        linkedHashSet2 = linkedHashSet;
                                        arrayList4 = arrayList2;
                                    }
                                }
                                LinkedHashSet linkedHashSet4 = linkedHashSet2;
                                arrayList5.addAll(arrayList11);
                                boolean zAreEqual = Intrinsics.areEqual(lessonElement2.getId(), lessonDocument.getActiveId());
                                List<GlyphPlacement> glyphs = writingPage.getGlyphs();
                                ArrayList arrayList13 = new ArrayList(CollectionsKt.collectionSizeOrDefault(glyphs, 10));
                                for (GlyphPlacement glyphPlacement : glyphs) {
                                    arrayList13.add(GlyphPlacement.copy$default(glyphPlacement, null, null, 0, 0, size2 + glyphPlacement.getFirstStroke(), 0, (!zAreEqual || glyphPlacement.getSourceOffset() < 0) ? -1 : glyphPlacement.getSourceOffset() + (triple != null ? ((Number) triple.getThird()).intValue() : 0), null, null, null, 943, null));
                                }
                                arrayList6.addAll(arrayList13);
                                arrayList7.addAll(writingPage.getLines());
                                List<List<Integer>> sourceLines = writingPage.getSourceLines();
                                ArrayList arrayList14 = new ArrayList(CollectionsKt.collectionSizeOrDefault(sourceLines, 10));
                                Iterator<T> it12 = sourceLines.iterator();
                                while (it12.hasNext()) {
                                    List list = (List) it12.next();
                                    if (zAreEqual) {
                                        List list2 = list;
                                        ArrayList arrayList15 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                                        Iterator it13 = list2.iterator();
                                        while (it13.hasNext()) {
                                            arrayList15.add(Integer.valueOf(((Number) it13.next()).intValue() + (triple != null ? ((Number) triple.getThird()).intValue() : 0)));
                                        }
                                        arrayListEmptyList = arrayList15;
                                    } else {
                                        arrayListEmptyList = CollectionsKt.emptyList();
                                    }
                                    arrayList14.add(arrayListEmptyList);
                                    zAreEqual = zAreEqual;
                                }
                                arrayList8.addAll(arrayList14);
                                i7 = i8;
                                fMin = f;
                                it7 = it8;
                                pathDocumentFitFixedLines = pathDocument;
                                linkedHashSet2 = linkedHashSet4;
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                    }
                } else {
                    List<PenStroke> vector = lessonElementCopy$default.getVector();
                    linkedHashMap = linkedHashMap2;
                    lessonDocument = lesson;
                    i = i4;
                    ArrayList arrayList16 = new ArrayList(CollectionsKt.collectionSizeOrDefault(vector, 10));
                    Iterator it14 = vector.iterator();
                    while (it14.hasNext()) {
                        PenStroke penStroke2 = (PenStroke) it14.next();
                        NotePenColor color = lessonElementCopy$default.getDraft().getNote().m327at(0).getColor();
                        if (color == null) {
                            color = penStroke2.getColor();
                        }
                        NotePenColor notePenColor = color;
                        Iterator it15 = it14;
                        ArrayList arrayList17 = arrayList4;
                        ArrayList arrayList18 = new ArrayList(CollectionsKt.collectionSizeOrDefault(penStroke2.getPoints(), 10));
                        for (Iterator it16 = r3.iterator(); it16.hasNext(); it16 = it16) {
                            PenPoint penPoint2 = (PenPoint) it16.next();
                            arrayList18.add(TableRotationKt.contentPointOnPage(lessonElementCopy$default, new PenPoint(penPoint2.getX() * TableRotationKt.getContentWidth(lessonElementCopy$default), penPoint2.getY() * TableRotationKt.getContentHeight(lessonElementCopy$default))));
                        }
                        arrayList16.add(PenStroke.copy$default(penStroke2, arrayList18, notePenColor, null, 0, 12, null));
                        it14 = it15;
                        arrayList4 = arrayList17;
                    }
                    arrayList2 = arrayList4;
                    arrayList5.addAll(arrayList16);
                }
                linkedHashSet = linkedHashSet2;
                render2 = render;
                i5 = i6;
                str2 = str4;
                linkedHashMap2 = linkedHashMap;
                i4 = i;
                lesson = lessonDocument;
                linkedHashSet2 = linkedHashSet;
                arrayList4 = arrayList2;
            }
            LessonDocument lessonDocument2 = lesson;
            LinkedHashMap linkedHashMap3 = linkedHashMap2;
            LinkedHashSet linkedHashSet5 = linkedHashSet2;
            ArrayList arrayList19 = arrayList4;
            String str6 = str2;
            int i9 = i4;
            List<PenStroke> listBorders = lessonPage.getOutputBorders() ? INSTANCE.borders(lessonPage) : CollectionsKt.emptyList();
            arrayList5.addAll(listBorders);
            if (i3 == CollectionsKt.getLastIndex(lessonDocument2.getPages()) && str3.length() > 0) {
                arrayList9.add("连续正文还有 " + str3.length() + " 字未排入，请添加续写区域");
            }
            ArrayList arrayList20 = arrayList5;
            if (!(arrayList20 instanceof Collection) || !arrayList20.isEmpty()) {
                Iterator it17 = arrayList20.iterator();
                while (it17.hasNext()) {
                    List<PenPoint> points = ((PenStroke) it17.next()).getPoints();
                    if (!(points instanceof Collection) || !points.isEmpty()) {
                        for (PenPoint penPoint3 : points) {
                            if (penPoint3.getX() < -0.01f || penPoint3.getY() < -0.01f || penPoint3.getX() > lessonPage.getWidth() + 0.01f || penPoint3.getY() > lessonPage.getHeight() + 0.01f) {
                                arrayList9.add("内容超出纸张，请调整区域或字号");
                                break;
                            }
                        }
                    }
                }
            }
            if (draft.getMode().isPageEditor()) {
                InkBounds inkBoundsTableBounds = LessonDocumentKt.tableBounds(lessonPage);
                List<String> origins = CoordinateConfig.INSTANCE.getOrigins();
                c = '\n';
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(origins, 10)), 16));
                for (Object obj3 : origins) {
                    linkedHashMap4.put(obj3, LessonDocumentKt.writingOrigin$default(lessonPage, (String) obj3, inkBoundsTableBounds, null, 4, null));
                    arrayList5 = arrayList5;
                }
                arrayList = arrayList5;
                linkedHashMapEmptyMap = linkedHashMap4;
            } else {
                arrayList = arrayList5;
                c = '\n';
                linkedHashMapEmptyMap = MapsKt.emptyMap();
            }
            Map map = linkedHashMapEmptyMap;
            String strJoinToString$default = CollectionsKt.joinToString$default(linkedHashSet3, str6, null, null, 0, null, null, 62, null);
            List listDistinct = CollectionsKt.distinct(arrayList9);
            if (listDistinct.isEmpty()) {
                listDistinct = null;
            }
            arrayList19.add(new WritingPage(arrayList7, arrayList, arrayList6, strJoinToString$default, listDistinct != null ? CollectionsKt.joinToString$default(listDistinct, "；", null, null, 0, null, null, 62, null) : null, arrayList8, null, listBorders.size(), map, 64, null));
            it3 = it4;
            strDrop = str3;
            linkedHashMap2 = linkedHashMap3;
            i3 = i9;
            lesson = lessonDocument2;
            linkedHashSet2 = linkedHashSet5;
            arrayList4 = arrayList19;
            render2 = render;
        }
        LessonDocument lessonDocument3 = lesson;
        LinkedHashSet linkedHashSet6 = linkedHashSet2;
        ArrayList arrayList21 = arrayList4;
        LessonPage lessonPagePage = lessonDocument3.page(draft.getPage());
        ArrayList arrayList22 = new ArrayList();
        Iterator it18 = arrayList21.iterator();
        while (it18.hasNext()) {
            String missingCharacters = ((WritingPage) it18.next()).getMissingCharacters();
            if (missingCharacters != null) {
                arrayList22.add(missingCharacters);
            }
        }
        return new PathDocument(arrayList21, CollectionsKt.joinToString$default(StringsKt.toSet(CollectionsKt.joinToString$default(arrayList22, "", null, null, 0, null, null, 62, null)), "", null, null, 0, null, null, 62, null), CollectionsKt.joinToString$default(linkedHashSet6, ";", null, null, 0, null, null, 62, null), draft.getWritingEffects().getSeed(), null, lessonPagePage.getWidth(), lessonPagePage.getHeight(), 0.0f, 0.0f, TrialWritePolicy.INSTANCE.sourceHash(lessonDocument3.getContent() + CollectionsKt.joinToString$default(lessonDocument3.getPages(), null, null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.lesson.LessonLayout$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj4) {
                return LessonLayout.layout$lambda$20((LessonPage) obj4);
            }
        }, 31, null)), null, 1424, null);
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
        float fCoerceAtLeast = RangesKt.coerceAtLeast(TableRotationKt.getContentWidth(element) - (element.getPadding() * 2.0f), 0.1f);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(TableRotationKt.getContentHeight(element) - (element.getPadding() * 2.0f), 0.1f);
        PageParameters parameters = element.getDraft().getParameters();
        float fCoerceAtLeast3 = RangesKt.coerceAtLeast(parameters.getRowSpacing() + 5.0f, 0.1f);
        boolean z = element.getLines() > 0;
        int lines = z ? element.getLines() : RangesKt.coerceAtLeast((int) Math.floor(fCoerceAtLeast2 / fCoerceAtLeast3), 1);
        if (z) {
            fCoerceAtLeast3 = fCoerceAtLeast2 / lines;
        }
        float fMin = Math.min(fCoerceAtLeast3, 5.0f);
        float fCoerceIn = z ? RangesKt.coerceIn(fCoerceAtLeast3 - parameters.getRowSpacing(), 0.1f * fMin, fMin) : 5.0f;
        EditorDraft draft = element.getDraft();
        CreationMode creationMode = CreationMode.NOTE;
        LessonDocument lessonDocument = new LessonDocument(null, null, null, null, null, 31, null);
        NoteFormatting note = element.getDraft().getNote();
        int iCoerceIn = RangesKt.coerceIn(lines, 1, 100);
        ArrayList arrayList = new ArrayList(iCoerceIn);
        for (int i = 0; i < iCoerceIn; i++) {
            GridAlignment alignment = (GridAlignment) CollectionsKt.getOrNull(element.getDraft().getNote().getAlignments(), i);
            if (alignment == null) {
                alignment = element.getAlignment();
            }
            arrayList.add(alignment);
        }
        return draft.copy((12287 & 1) != 0 ? draft.mode : creationMode, (12287 & 2) != 0 ? draft.text : null, (12287 & 4) != 0 ? draft.parameters : PageParameters.copy$default(parameters, fCoerceAtLeast, lines * fCoerceAtLeast3, RangesKt.coerceIn(lines, 1, 100), 0, RangesKt.coerceIn(MathKt.roundToInt((parameters.getFontScale() * fCoerceIn) / fCoerceAtLeast3), 10, 500), 0.0f, 0.0f, 0.0f, 0.0f, "横向", null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 3501288, null), (12287 & 8) != 0 ? draft.page : 0, (12287 & 16) != 0 ? draft.asset : null, (12287 & 32) != 0 ? draft.fontChoices : null, (12287 & 64) != 0 ? draft.saved : false, (12287 & 128) != 0 ? draft.desktopExtensions : null, (12287 & 256) != 0 ? draft.writingEffects : effects, (12287 & 512) != 0 ? draft.baselineOverrides : null, (12287 & 1024) != 0 ? draft.fondant : null, (12287 & 2048) != 0 ? draft.grid : null, (12287 & 4096) != 0 ? draft.note : NoteFormatting.copy$default(note, null, arrayList, null, 0.0f, 0.0f, 0.0f, null, 125, null), (12287 & 8192) != 0 ? draft.lesson : lessonDocument);
    }

    private final PathDocument fitFixedLines(EditorDraft local, Function1<? super EditorDraft, PathDocument> render) {
        local = local;
        PathDocument pathDocumentInvoke = render.invoke(local);
        boolean z = true;
        if (pathDocumentInvoke.getPages().size() <= 1) {
            return pathDocumentInvoke;
        }
        int i = 10;
        PathDocument pathDocument = pathDocumentInvoke;
        int fontScale = local.getParameters().getFontScale() - 1;
        int i2 = 10;
        while (i2 <= fontScale) {
            int i3 = (i2 + fontScale) / 2;
            float fontScale2 = i3 / local.getParameters().getFontScale();
            NoteFormatting note = local.getNote();
            List<NoteTextStyle> spans = local.getNote().getSpans();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(spans, i));
            for (NoteTextStyle noteTextStyle : spans) {
                Integer size = noteTextStyle.getSize();
                arrayList.add(NoteTextStyle.copy$default(noteTextStyle, 0, 0, null, size != null ? Integer.valueOf(RangesKt.coerceAtLeast(MathKt.roundToInt(size.intValue() * fontScale2), i)) : null, null, null, null, null, null, false, null, 2039, null));
            }
            NoteFormatting noteFormattingCopy$default = NoteFormatting.copy$default(note, arrayList, null, null, 0.0f, 0.0f, 0.0f, null, 126, null);
            int i4 = fontScale;
            int i5 = i2;
            int i6 = i;
            PathDocument pathDocumentInvoke2 = render.invoke(local.copy((12287 & 1) != 0 ? local.mode : null, (12287 & 2) != 0 ? local.text : null, (12287 & 4) != 0 ? local.parameters : PageParameters.copy$default(local.getParameters(), 0.0f, 0.0f, 0, 0, i3, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4194287, null), (12287 & 8) != 0 ? local.page : 0, (12287 & 16) != 0 ? local.asset : null, (12287 & 32) != 0 ? local.fontChoices : null, (12287 & 64) != 0 ? local.saved : false, (12287 & 128) != 0 ? local.desktopExtensions : null, (12287 & 256) != 0 ? local.writingEffects : null, (12287 & 512) != 0 ? local.baselineOverrides : null, (12287 & 1024) != 0 ? local.fondant : null, (12287 & 2048) != 0 ? local.grid : null, (12287 & 4096) != 0 ? local.note : noteFormattingCopy$default, (12287 & 8192) != 0 ? local.lesson : null));
            z = true;
            if (pathDocumentInvoke2.getPages().size() <= 1) {
                List<WritingPage> pages = pathDocumentInvoke2.getPages();
                if (!(pages instanceof Collection) || !pages.isEmpty()) {
                    Iterator<T> it = pages.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((WritingPage) it.next()).getValidationError() != null) {
                                fontScale = i3 - 1;
                                i2 = i5;
                            }
                        }
                    }
                }
                i2 = i3 + 1;
                pathDocument = pathDocumentInvoke2;
                fontScale = i4;
            } else {
                fontScale = i3 - 1;
                i2 = i5;
            }
            i = i6;
        }
        return pathDocument;
    }

    private final NoteFormatting slice(NoteFormatting note, int from, int to) {
        List<NoteTextStyle> spans = note.getSpans();
        ArrayList arrayList = new ArrayList();
        for (NoteTextStyle noteTextStyle : spans) {
            int iMax = Math.max(noteTextStyle.getStart(), from);
            int iMin = Math.min(noteTextStyle.getEnd(), to);
            NoteTextStyle noteTextStyleCopy$default = iMin > iMax ? NoteTextStyle.copy$default(noteTextStyle, iMax - from, iMin - from, null, null, null, null, null, null, null, false, null, 2044, null) : null;
            if (noteTextStyleCopy$default != null) {
                arrayList.add(noteTextStyleCopy$default);
            }
        }
        return NoteFormatting.copy$default(note, arrayList, CollectionsKt.emptyList(), null, 0.0f, 0.0f, 0.0f, null, 124, null);
    }

    /* JADX INFO: compiled from: LessonLayout.kt */
    @Metadata(m443d1 = {"\u0000%\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J6\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, m444d2 = {"com/example/xie/workbench/lesson/LessonLayout$borders$Edge", "", "horizontal", "", "position", "", "start", "end", "<init>", "(ZFFF)V", "getHorizontal", "()Z", "getPosition", "()F", "getStart", "getEnd", "component1", "component2", "component3", "component4", "copy", "(ZFFF)Lcom/example/xie/workbench/lesson/LessonLayout$borders$Edge;", "equals", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Edge {
        private final float end;
        private final boolean horizontal;
        private final float position;
        private final float start;

        public static /* synthetic */ Edge copy$default(Edge edge, boolean z, float f, float f2, float f3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = edge.horizontal;
            }
            if ((i & 2) != 0) {
                f = edge.position;
            }
            if ((i & 4) != 0) {
                f2 = edge.start;
            }
            if ((i & 8) != 0) {
                f3 = edge.end;
            }
            return edge.copy(z, f, f2, f3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getHorizontal() {
            return this.horizontal;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getPosition() {
            return this.position;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final float getEnd() {
            return this.end;
        }

        public final Edge copy(boolean horizontal, float position, float start, float end) {
            return new Edge(horizontal, position, start, end);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Edge)) {
                return false;
            }
            Edge edge = (Edge) other;
            return this.horizontal == edge.horizontal && Float.compare(this.position, edge.position) == 0 && Float.compare(this.start, edge.start) == 0 && Float.compare(this.end, edge.end) == 0;
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.horizontal) * 31) + Float.hashCode(this.position)) * 31) + Float.hashCode(this.start)) * 31) + Float.hashCode(this.end);
        }

        public String toString() {
            return "Edge(horizontal=" + this.horizontal + ", position=" + this.position + ", start=" + this.start + ", end=" + this.end + ")";
        }

        public Edge(boolean z, float f, float f2, float f3) {
            this.horizontal = z;
            this.position = f;
            this.start = f2;
            this.end = f3;
        }

        public final float getEnd() {
            return this.end;
        }

        public final boolean getHorizontal() {
            return this.horizontal;
        }

        public final float getPosition() {
            return this.position;
        }

        public final float getStart() {
            return this.start;
        }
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
            CollectionsKt.addAll(arrayList2, CollectionsKt.listOf((Object[]) new Edge[]{new Edge(true, lessonElement.getY(), lessonElement.getX(), lessonElement.getX() + lessonElement.getWidth()), new Edge(true, lessonElement.getY() + lessonElement.getHeight(), lessonElement.getX(), lessonElement.getX() + lessonElement.getWidth()), new Edge(false, lessonElement.getX(), lessonElement.getY(), lessonElement.getY() + lessonElement.getHeight()), new Edge(false, lessonElement.getX() + lessonElement.getWidth(), lessonElement.getY(), lessonElement.getY() + lessonElement.getHeight())}));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList2) {
            Edge edge = (Edge) obj2;
            Pair pairM451to = TuplesKt.m451to(Boolean.valueOf(edge.getHorizontal()), Integer.valueOf(MathKt.roundToInt(edge.getPosition() * 10000.0f)));
            Object obj3 = linkedHashMap.get(pairM451to);
            if (obj3 == null) {
                obj3 = (List) new ArrayList();
                linkedHashMap.put(pairM451to, obj3);
            }
            ((List) obj3).add(obj2);
        }
        Collection<List> collectionValues = linkedHashMap.values();
        ArrayList arrayList3 = new ArrayList();
        for (List list : collectionValues) {
            ArrayList arrayList4 = new ArrayList();
            for (Edge edge2 : CollectionsKt.sortedWith(list, new Comparator() { // from class: com.example.xie.workbench.lesson.LessonLayout$borders$lambda$32$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Float.valueOf(((LessonLayout.Edge) t).getStart()), Float.valueOf(((LessonLayout.Edge) t2).getStart()));
                }
            })) {
                Edge edge3 = (Edge) CollectionsKt.lastOrNull((List) arrayList4);
                if (edge3 == null || edge2.getStart() > edge3.getEnd() + 1.0E-4f) {
                    arrayList4.add(edge2);
                } else {
                    arrayList4.set(CollectionsKt.getLastIndex(arrayList4), Edge.copy$default(edge3, false, 0.0f, 0.0f, Math.max(edge3.getEnd(), edge2.getEnd()), 7, null));
                }
            }
            ArrayList<Edge> arrayList5 = arrayList4;
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
            for (Edge edge4 : arrayList5) {
                arrayList6.add(new PenStroke(edge4.getHorizontal() ? CollectionsKt.listOf((Object[]) new PenPoint[]{new PenPoint(edge4.getStart(), edge4.getPosition()), new PenPoint(edge4.getEnd(), edge4.getPosition())}) : CollectionsKt.listOf((Object[]) new PenPoint[]{new PenPoint(edge4.getPosition(), edge4.getStart()), new PenPoint(edge4.getPosition(), edge4.getEnd())}), null, null, 0, 14, null));
            }
            CollectionsKt.addAll(arrayList3, arrayList6);
        }
        return arrayList3;
    }
}
