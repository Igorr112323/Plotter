package com.example.xie.workbench.table;

import android.graphics.Bitmap;
import android.graphics.Color;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.lesson.LessonElement;
import com.example.xie.workbench.lesson.LessonTableDetector;
import com.example.xie.workbench.writing.NoteFormatting;
import com.example.xie.workbench.writing.NotePenColor;
import com.example.xie.workbench.writing.NoteTextStyle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TablePdfImport.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ \u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00050\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005J,\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002¨\u0006\u001c"}, m444d2 = {"Lcom/example/xie/workbench/table/PdfGrid;", "", "<init>", "()V", "cells", "", "Lcom/example/xie/workbench/lesson/LessonElement;", "rules", "Lcom/example/xie/workbench/table/PdfRule;", "width", "", "height", "rasterRules", "bitmap", "Landroid/graphics/Bitmap;", "lines", "Lcom/example/xie/workbench/table/PdfCharacter;", "chars", "populate", "Lcom/example/xie/workbench/EditorDraft;", "base", "original", "", "redOnly", "pdfPenColor", "Lcom/example/xie/workbench/writing/NotePenColor;", "argb", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class PdfGrid {
    public static final int $stable = 0;
    public static final PdfGrid INSTANCE = new PdfGrid();

    private PdfGrid() {
    }

    private static final List<Float> cells$cuts(List<PdfRule> list, boolean z, float f) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            PdfRule pdfRule = (PdfRule) obj;
            if (pdfRule.getHorizontal() == z) {
                float position = pdfRule.getPosition();
                if (0.0f <= position && position <= f) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Float.valueOf(((PdfRule) it.next()).getPosition()));
        }
        List listSorted = CollectionsKt.sorted(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = listSorted.iterator();
        while (it2.hasNext()) {
            float fFloatValue = ((Number) it2.next()).floatValue();
            if (arrayList4.isEmpty() || fFloatValue - ((Number) CollectionsKt.last((List) arrayList4)).floatValue() > 0.5f) {
                arrayList4.add(Float.valueOf(fFloatValue));
            }
        }
        return arrayList4;
    }

    public final List<LessonElement> cells(List<PdfRule> rules, float width, float height) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        List<Float> listCells$cuts = cells$cuts(rules, false, width);
        List<Float> listCells$cuts2 = cells$cuts(rules, true, height);
        int i = 2;
        if (listCells$cuts.size() < 2 || listCells$cuts2.size() < 2) {
            return CollectionsKt.emptyList();
        }
        if (listCells$cuts.size() > 101 || listCells$cuts2.size() > 301 || (listCells$cuts.size() - 1) * (listCells$cuts2.size() - 1) > 3000) {
            throw new IllegalArgumentException("PDF格子过多，请减少导入区域".toString());
        }
        int size = listCells$cuts2.size() - 2;
        boolean[][] zArr = new boolean[size][];
        for (int i2 = 0; i2 < size; i2++) {
            int size2 = listCells$cuts.size() - 1;
            boolean[] zArr2 = new boolean[size2];
            int i3 = 0;
            while (i3 < size2) {
                int i4 = i3 + 1;
                zArr2[i3] = cells$edge(rules, true, listCells$cuts2.get(i2 + 1).floatValue(), listCells$cuts.get(i3).floatValue(), listCells$cuts.get(i4).floatValue());
                i3 = i4;
            }
            zArr[i2] = zArr2;
        }
        int size3 = listCells$cuts2.size() - 1;
        boolean[][] zArr3 = new boolean[size3][];
        int i5 = 0;
        while (i5 < size3) {
            int size4 = listCells$cuts.size() - i;
            boolean[] zArr4 = new boolean[size4];
            int i6 = 0;
            while (i6 < size4) {
                int i7 = i6 + 1;
                zArr4[i6] = cells$edge(rules, false, listCells$cuts.get(i7).floatValue(), listCells$cuts2.get(i5).floatValue(), listCells$cuts2.get(i5 + 1).floatValue());
                i6 = i7;
            }
            zArr3[i5] = zArr4;
            i5++;
            i = 2;
        }
        LessonTableDetector lessonTableDetector = LessonTableDetector.INSTANCE;
        List<Float> list = listCells$cuts;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(MathKt.roundToInt(((Number) it.next()).floatValue() * 100.0f)));
        }
        ArrayList arrayList2 = arrayList;
        List<Float> list2 = listCells$cuts2;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Integer.valueOf(MathKt.roundToInt(((Number) it2.next()).floatValue() * 100.0f)));
        }
        List<LessonElement> listCells$app = lessonTableDetector.cells$app(arrayList2, arrayList3, zArr, zArr3, ((Number) CollectionsKt.last((List) listCells$cuts)).floatValue() - ((Number) CollectionsKt.first((List) listCells$cuts)).floatValue(), ((Number) CollectionsKt.last((List) listCells$cuts2)).floatValue() - ((Number) CollectionsKt.first((List) listCells$cuts2)).floatValue());
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listCells$app, 10));
        for (LessonElement lessonElement : listCells$app) {
            arrayList4.add(LessonElement.copy$default(lessonElement, null, lessonElement.getX() + ((Number) CollectionsKt.first((List) listCells$cuts)).floatValue(), lessonElement.getY() + ((Number) CollectionsKt.first((List) listCells$cuts2)).floatValue(), 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, false, null, null, null, null, null, 0, 262137, null));
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : arrayList4) {
            LessonElement lessonElement2 = (LessonElement) obj;
            if (cells$edge(rules, true, lessonElement2.getY(), lessonElement2.getX(), lessonElement2.getX() + lessonElement2.getWidth()) && cells$edge(rules, true, lessonElement2.getY() + lessonElement2.getHeight(), lessonElement2.getX(), lessonElement2.getX() + lessonElement2.getWidth()) && cells$edge(rules, false, lessonElement2.getX(), lessonElement2.getY(), lessonElement2.getY() + lessonElement2.getHeight()) && cells$edge(rules, false, lessonElement2.getX() + lessonElement2.getWidth(), lessonElement2.getY(), lessonElement2.getY() + lessonElement2.getHeight())) {
                arrayList5.add(obj);
            }
        }
        return arrayList5;
    }

    private static final boolean cells$edge(List<PdfRule> list, boolean z, float f, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            PdfRule pdfRule = (PdfRule) obj;
            if (pdfRule.getHorizontal() == z && Math.abs(pdfRule.getPosition() - f) < 0.6f && pdfRule.getEnd() > f2 && pdfRule.getStart() < f3) {
                arrayList.add(obj);
            }
        }
        float f4 = 0.0f;
        float f5 = f2;
        for (PdfRule pdfRule2 : CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.example.xie.workbench.table.PdfGrid$cells$edge$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Float.valueOf(((PdfRule) t).getStart()), Float.valueOf(((PdfRule) t2).getStart()));
            }
        })) {
            float fMax = Math.max(pdfRule2.getStart(), f5);
            float fMin = Math.min(pdfRule2.getEnd(), f3);
            if (fMin > fMax) {
                f4 += fMin - fMax;
                f5 = fMin;
            }
        }
        return f4 >= (f3 - f2) * 0.75f;
    }

    public final List<PdfRule> rasterRules(Bitmap bitmap, float width, float height) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width2 = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        int[] iArr = new int[width2 * height2];
        bitmap.getPixels(iArr, 0, width2, 0, 0, width2, height2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < height2; i++) {
            int i2 = 0;
            while (i2 < width2) {
                if (rasterRules$dark(iArr, width2, i2, i)) {
                    int i3 = i2;
                    while (i3 < width2 && rasterRules$dark(iArr, width2, i3, i)) {
                        i3++;
                    }
                    if (i3 - i2 >= Math.max(20, width2 / 30)) {
                        float f = width2;
                        arrayList.add(new PdfRule(true, (i / height2) * height, (i2 / f) * width, (i3 / f) * width));
                    }
                    i2 = i3;
                } else {
                    i2++;
                }
            }
        }
        for (int i4 = 0; i4 < width2; i4++) {
            int i5 = 0;
            while (i5 < height2) {
                if (rasterRules$dark(iArr, width2, i4, i5)) {
                    int i6 = i5;
                    while (i6 < height2 && rasterRules$dark(iArr, width2, i4, i6)) {
                        i6++;
                    }
                    if (i6 - i5 >= Math.max(20, height2 / 50)) {
                        float f2 = height2;
                        arrayList.add(new PdfRule(false, (i4 / width2) * width, (i5 / f2) * height, (i6 / f2) * height));
                    }
                    i5 = i6;
                } else {
                    i5++;
                }
            }
        }
        return arrayList;
    }

    private static final boolean rasterRules$dark(int[] iArr, int i, int i2, int i3) {
        int i4 = iArr[(i3 * i) + i2];
        return (Color.red(i4) + Color.green(i4)) + Color.blue(i4) < 420;
    }

    public final List<List<PdfCharacter>> lines(List<PdfCharacter> chars) {
        Intrinsics.checkNotNullParameter(chars, "chars");
        ArrayList arrayList = new ArrayList();
        final Comparator comparator = new Comparator() { // from class: com.example.xie.workbench.table.PdfGrid$lines$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Float.valueOf(((PdfCharacter) t).getReadingY()), Float.valueOf(((PdfCharacter) t2).getReadingY()));
            }
        };
        for (PdfCharacter pdfCharacter : CollectionsKt.sortedWith(chars, new Comparator() { // from class: com.example.xie.workbench.table.PdfGrid$lines$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Float.valueOf(((PdfCharacter) t).getReadingX()), Float.valueOf(((PdfCharacter) t2).getReadingX()));
            }
        })) {
            List list = (List) CollectionsKt.lastOrNull((List) arrayList);
            if (list == null || Math.abs(((PdfCharacter) CollectionsKt.first(list)).getReadingY() - pdfCharacter.getReadingY()) > Math.max(0.7f, pdfCharacter.getHeight() * 0.4f)) {
                arrayList.add(CollectionsKt.mutableListOf(pdfCharacter));
            } else {
                list.add(pdfCharacter);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(CollectionsKt.sortedWith((List) it.next(), new Comparator() { // from class: com.example.xie.workbench.table.PdfGrid$lines$lambda$15$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Float.valueOf(((PdfCharacter) t).getReadingX()), Float.valueOf(((PdfCharacter) t2).getReadingX()));
                }
            }));
        }
        return arrayList3;
    }

    public final EditorDraft populate(EditorDraft base, List<PdfCharacter> chars, boolean original, boolean redOnly) {
        Character chFirstOrNull;
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(chars, "chars");
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : INSTANCE.lines(chars)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List list = (List) obj;
            if (i > 0) {
                if (original) {
                    sb.append('\n');
                } else {
                    Character chLastOrNull = StringsKt.lastOrNull(sb);
                    if (chLastOrNull != null) {
                        char cCharValue = chLastOrNull.charValue();
                        if (Character.isLetterOrDigit(cCharValue) && cCharValue < 128 && (chFirstOrNull = StringsKt.firstOrNull(((PdfCharacter) CollectionsKt.first(list)).getText())) != null) {
                            char cCharValue2 = chFirstOrNull.charValue();
                            if (Character.isLetterOrDigit(cCharValue2) && cCharValue2 < 128) {
                                sb.append(' ');
                            }
                        }
                    }
                }
            }
            int i3 = 0;
            for (Object obj2 : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PdfCharacter pdfCharacter = (PdfCharacter) obj2;
                if (i3 > 0) {
                    int i5 = i3 - 1;
                    if ((pdfCharacter.getReadingX() - ((PdfCharacter) list.get(i5)).getReadingX()) - ((PdfCharacter) list.get(i5)).getAdvance() > Math.max(0.8f, pdfCharacter.getHeight() * 0.3f)) {
                        sb.append(' ');
                    }
                }
                int length = sb.length();
                sb.append(pdfCharacter.getText());
                if (!redOnly) {
                    int rgb = pdfCharacter.getRgb() | (-16777216);
                    Integer numValueOf = Integer.valueOf(rgb);
                    Object objPdfPenColor = linkedHashMap.get(numValueOf);
                    if (objPdfPenColor == null) {
                        objPdfPenColor = INSTANCE.pdfPenColor(rgb);
                        linkedHashMap.put(numValueOf, objPdfPenColor);
                    }
                    NotePenColor notePenColor = (NotePenColor) objPdfPenColor;
                    Integer numValueOf2 = Integer.valueOf(rgb);
                    if (numValueOf2.intValue() == notePenColor.getArgb()) {
                        numValueOf2 = null;
                    }
                    NoteTextStyle noteTextStyle = (NoteTextStyle) CollectionsKt.lastOrNull((List) arrayList);
                    if (noteTextStyle != null && noteTextStyle.getEnd() == length && noteTextStyle.getColor() == notePenColor && Intrinsics.areEqual(noteTextStyle.getInkArgb(), numValueOf2)) {
                        arrayList.set(CollectionsKt.getLastIndex(arrayList), NoteTextStyle.copy$default(noteTextStyle, 0, sb.length(), null, null, null, null, null, null, null, false, null, 2045, null));
                    } else {
                        arrayList.add(new NoteTextStyle(length, sb.length(), null, null, null, null, notePenColor, null, null, false, numValueOf2, 956, null));
                    }
                }
                i3 = i4;
            }
            i = i2;
        }
        String string = sb.toString();
        if (string.length() <= 20000) {
            EditorDraft editorDraftWithTableContent = TablePdfImportKt.withTableContent(base, string);
            NoteFormatting noteFormattingClearFields = editorDraftWithTableContent.getNote().clearFields(new NoteTextStyle(0, 0, null, null, null, null, NotePenColor.Black, null, null, false, null, 1980, null));
            return editorDraftWithTableContent.copy((12287 & 1) != 0 ? editorDraftWithTableContent.mode : null, (12287 & 2) != 0 ? editorDraftWithTableContent.text : null, (12287 & 4) != 0 ? editorDraftWithTableContent.parameters : null, (12287 & 8) != 0 ? editorDraftWithTableContent.page : 0, (12287 & 16) != 0 ? editorDraftWithTableContent.asset : null, (12287 & 32) != 0 ? editorDraftWithTableContent.fontChoices : null, (12287 & 64) != 0 ? editorDraftWithTableContent.saved : false, (12287 & 128) != 0 ? editorDraftWithTableContent.desktopExtensions : null, (12287 & 256) != 0 ? editorDraftWithTableContent.writingEffects : null, (12287 & 512) != 0 ? editorDraftWithTableContent.baselineOverrides : null, (12287 & 1024) != 0 ? editorDraftWithTableContent.fondant : null, (12287 & 2048) != 0 ? editorDraftWithTableContent.grid : null, (12287 & 4096) != 0 ? editorDraftWithTableContent.note : NoteFormatting.copy$default(noteFormattingClearFields, CollectionsKt.plus((Collection) noteFormattingClearFields.getSpans(), (Iterable) arrayList), null, null, 0.0f, 0.0f, 0.0f, null, 126, null), (12287 & 8192) != 0 ? editorDraftWithTableContent.lesson : null);
        }
        throw new IllegalArgumentException("单个区域文字不能超过20000字，请减少导入范围".toString());
    }

    private final NotePenColor pdfPenColor(int argb) {
        float[] fArr = new float[3];
        Color.colorToHSV(argb, fArr);
        float f = fArr[0];
        if (fArr[2] < 0.12f || fArr[1] < 0.18f) {
            return NotePenColor.Black;
        }
        if (f < 30.0f || f >= 330.0f) {
            return NotePenColor.Red;
        }
        if (f < 90.0f) {
            return NotePenColor.Yellow;
        }
        if (f < 150.0f) {
            return NotePenColor.Green;
        }
        if (f < 210.0f) {
            return NotePenColor.Cyan;
        }
        if (f < 270.0f) {
            return NotePenColor.Blue;
        }
        return NotePenColor.Purple;
    }
}
