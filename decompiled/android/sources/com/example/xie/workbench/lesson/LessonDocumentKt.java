package com.example.xie.workbench.lesson;

import androidx.core.view.PointerIconCompat;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.PageParameters;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.writing.InkBounds;
import com.example.xie.workbench.writing.NoteFormatting;
import com.example.xie.workbench.writing.NoteTextStyle;
import com.example.xie.workbench.writing.PenPoint;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;
import org.opencv.videoio.Videoio;

/* compiled from: LessonDocument.kt */
@Metadata(m443d1 = {"\u0000`\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0003\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0002\u001a\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002\u001a\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u0007H\u0000\u001a(\u0010\b\u001a\u00020\t*\u00020\u00072\u0006\u0010\n\u001a\u00020\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\tH\u0000\u001a*\u0010\r\u001a\u00020\u000e*\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0001\u001a\u0012\u0010\u0014\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e\u001a\f\u0010\u0016\u001a\u00020\u0017*\u00020\u0018H\u0002\u001a\u001e\u0010\u0019\u001a\u00020\u001a*\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u001a\u001e\u0010\u001d\u001a\u00020\u001a*\u00020\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u001f\u001a\f\u0010 \u001a\u00020\u001a*\u00020\u0018H\u0000\u001a\n\u0010!\u001a\u00020\u001a*\u00020\u0018\u001a\n\u0010\"\u001a\u00020\u001a*\u00020\u0018\u001a\u0012\u0010#\u001a\u00020\u001a*\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0001\u001a\n\u0010$\u001a\u00020\u001c*\u00020\u0018\u001a \u0010%\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010'\u001a\u001a\u0010(\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0001\u001a\u0012\u0010)\u001a\u00020\u001a*\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0001¨\u0006*"}, m444d2 = {"lessonId", "", "distinctCuts", "", "", "tableBounds", "Lcom/example/xie/workbench/writing/InkBounds;", "Lcom/example/xie/workbench/lesson/LessonPage;", "writingOrigin", "Lcom/example/xie/workbench/writing/PenPoint;", "corner", "table", "tableShift", "lessonTarget", "Lcom/example/xie/workbench/EditorDraft;", "book", "Lcom/example/xie/workbench/lesson/LessonDocument;", "index", "", "id", "commitLessonEdit", "previous", "pageEditorMode", "Lcom/example/xie/workbench/CreationMode;", "Lcom/example/xie/workbench/WorkbenchState;", "selectLessonElement", "", "edit", "", "updateLesson", "change", "Lkotlin/Function1;", "clearLessonPreview", "addLessonTextBox", "startLessonCellSelection", "toggleLessonCellSelection", "mergeLessonCellSelection", "merge", "selected", "", "split", "copyLessonElement", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class LessonDocumentKt {
    public static final /* synthetic */ String access$lessonId() {
        return lessonId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String lessonId() {
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        return uuid;
    }

    private static final List<Float> distinctCuts(List<Float> list) {
        List sorted = CollectionsKt.sorted(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = sorted.iterator();
        while (it.hasNext()) {
            float floatValue = ((Number) it.next()).floatValue();
            if (arrayList.isEmpty() || Math.abs(((Number) CollectionsKt.last((List) arrayList)).floatValue() - floatValue) > 1.0E-5f) {
                arrayList.add(Float.valueOf(floatValue));
            }
        }
        return arrayList;
    }

    public static final InkBounds tableBounds(LessonPage lessonPage) {
        Intrinsics.checkNotNullParameter(lessonPage, "<this>");
        List<LessonElement> elements = lessonPage.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            if (((LessonElement) obj).isCell()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return null;
        }
        ArrayList arrayList3 = arrayList2;
        Iterator it = arrayList3.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float x = ((LessonElement) it.next()).getX();
        while (it.hasNext()) {
            x = Math.min(x, ((LessonElement) it.next()).getX());
        }
        Iterator it2 = arrayList3.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        float y = ((LessonElement) it2.next()).getY();
        while (it2.hasNext()) {
            y = Math.min(y, ((LessonElement) it2.next()).getY());
        }
        Iterator it3 = arrayList3.iterator();
        if (!it3.hasNext()) {
            throw new NoSuchElementException();
        }
        LessonElement lessonElement = (LessonElement) it3.next();
        float x2 = lessonElement.getX() + lessonElement.getWidth();
        while (it3.hasNext()) {
            LessonElement lessonElement2 = (LessonElement) it3.next();
            x2 = Math.max(x2, lessonElement2.getX() + lessonElement2.getWidth());
        }
        Iterator it4 = arrayList3.iterator();
        if (!it4.hasNext()) {
            throw new NoSuchElementException();
        }
        LessonElement lessonElement3 = (LessonElement) it4.next();
        float y2 = lessonElement3.getY() + lessonElement3.getHeight();
        while (it4.hasNext()) {
            LessonElement lessonElement4 = (LessonElement) it4.next();
            y2 = Math.max(y2, lessonElement4.getY() + lessonElement4.getHeight());
        }
        return new InkBounds(x, y, x2, y2);
    }

    public static /* synthetic */ PenPoint writingOrigin$default(LessonPage lessonPage, String str, InkBounds inkBounds, PenPoint penPoint, int i, Object obj) {
        if ((i & 4) != 0) {
            penPoint = new PenPoint(0.0f, 0.0f);
        }
        return writingOrigin(lessonPage, str, inkBounds, penPoint);
    }

    public static final PenPoint writingOrigin(LessonPage lessonPage, String corner, InkBounds inkBounds, PenPoint tableShift) {
        float right;
        float bottom;
        Intrinsics.checkNotNullParameter(lessonPage, "<this>");
        Intrinsics.checkNotNullParameter(corner, "corner");
        Intrinsics.checkNotNullParameter(tableShift, "tableShift");
        PenPoint penPoint = null;
        boolean startsWith$default = StringsKt.startsWith$default(corner, "右", false, 2, (Object) null);
        boolean endsWith$default = StringsKt.endsWith$default(corner, "下", false, 2, (Object) null);
        if (inkBounds == null) {
            right = startsWith$default ? lessonPage.getWidth() : 0.0f;
        } else {
            right = (startsWith$default ? inkBounds.getRight() : inkBounds.getLeft()) + tableShift.getX();
        }
        if (inkBounds == null) {
            bottom = endsWith$default ? lessonPage.getHeight() : 0.0f;
        } else {
            bottom = (endsWith$default ? inkBounds.getBottom() : inkBounds.getTop()) + tableShift.getY();
        }
        LessonOriginAdjustment originAdjustment = lessonPage.getOriginAdjustment();
        if (originAdjustment != null) {
            if (!Intrinsics.areEqual(originAdjustment.getCorner(), corner)) {
                originAdjustment = null;
            }
            if (originAdjustment != null) {
                penPoint = originAdjustment.getOffset();
            }
        }
        return new PenPoint(RangesKt.coerceIn(right + (penPoint != null ? penPoint.getX() : 0.0f), 0.0f, lessonPage.getWidth()), RangesKt.coerceIn(bottom + (penPoint != null ? penPoint.getY() : 0.0f), 0.0f, lessonPage.getHeight()));
    }

    public static /* synthetic */ EditorDraft lessonTarget$default(EditorDraft editorDraft, LessonDocument lessonDocument, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            lessonDocument = editorDraft.getLesson();
        }
        if ((i2 & 2) != 0) {
            i = editorDraft.getPage();
        }
        if ((i2 & 4) != 0) {
            str = lessonDocument.getActiveId();
        }
        return lessonTarget(editorDraft, lessonDocument, i, str);
    }

    public static final EditorDraft lessonTarget(EditorDraft editorDraft, LessonDocument book, int i, String str) {
        Object obj;
        EditorDraft copy;
        EditorDraft copy2;
        Intrinsics.checkNotNullParameter(editorDraft, "<this>");
        Intrinsics.checkNotNullParameter(book, "book");
        int coerceIn = RangesKt.coerceIn(i, 0, CollectionsKt.getLastIndex(book.getPages()));
        LessonPage page = book.page(coerceIn);
        Iterator<T> it = page.getElements().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((LessonElement) obj).getId(), str)) {
                break;
            }
        }
        LessonElement lessonElement = (LessonElement) obj;
        if (CollectionsKt.contains(book.getFlowIds(), lessonElement != null ? lessonElement.getId() : null)) {
            Intrinsics.checkNotNull(lessonElement);
            copy = r22.copy((r29 & 1) != 0 ? r22.mode : null, (r29 & 2) != 0 ? r22.text : book.getContent(), (r29 & 4) != 0 ? r22.parameters : null, (r29 & 8) != 0 ? r22.page : 0, (r29 & 16) != 0 ? r22.asset : null, (r29 & 32) != 0 ? r22.fontChoices : null, (r29 & 64) != 0 ? r22.saved : false, (r29 & 128) != 0 ? r22.desktopExtensions : null, (r29 & 256) != 0 ? r22.writingEffects : null, (r29 & 512) != 0 ? r22.baselineOverrides : CollectionsKt.emptyList(), (r29 & 1024) != 0 ? r22.fondant : null, (r29 & 2048) != 0 ? r22.grid : null, (r29 & 4096) != 0 ? r22.note : book.getFormatting(), (r29 & 8192) != 0 ? lessonElement.getDraft().lesson : null);
        } else if (lessonElement == null || (copy = lessonElement.getDraft()) == null) {
            copy = editorDraft.copy((r29 & 1) != 0 ? editorDraft.mode : null, (r29 & 2) != 0 ? editorDraft.text : "", (r29 & 4) != 0 ? editorDraft.parameters : null, (r29 & 8) != 0 ? editorDraft.page : 0, (r29 & 16) != 0 ? editorDraft.asset : null, (r29 & 32) != 0 ? editorDraft.fontChoices : null, (r29 & 64) != 0 ? editorDraft.saved : false, (r29 & 128) != 0 ? editorDraft.desktopExtensions : null, (r29 & 256) != 0 ? editorDraft.writingEffects : null, (r29 & 512) != 0 ? editorDraft.baselineOverrides : CollectionsKt.emptyList(), (r29 & 1024) != 0 ? editorDraft.fondant : null, (r29 & 2048) != 0 ? editorDraft.grid : null, (r29 & 4096) != 0 ? editorDraft.note : new NoteFormatting(null, null, null, 0.0f, 0.0f, 0.0f, null, 127, null), (r29 & 8192) != 0 ? editorDraft.lesson : null);
        }
        EditorDraft editorDraft2 = copy;
        copy2 = editorDraft2.copy((r29 & 1) != 0 ? editorDraft2.mode : editorDraft.getMode(), (r29 & 2) != 0 ? editorDraft2.text : null, (r29 & 4) != 0 ? editorDraft2.parameters : PageParameters.copy$default(editorDraft2.getParameters(), page.getWidth(), page.getHeight(), 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, page.getOutputBorders(), false, false, 0.0f, false, 0, 0, 4161532, null), (r29 & 8) != 0 ? editorDraft2.page : coerceIn, (r29 & 16) != 0 ? editorDraft2.asset : null, (r29 & 32) != 0 ? editorDraft2.fontChoices : null, (r29 & 64) != 0 ? editorDraft2.saved : editorDraft.getSaved(), (r29 & 128) != 0 ? editorDraft2.desktopExtensions : null, (r29 & 256) != 0 ? editorDraft2.writingEffects : editorDraft.getWritingEffects(), (r29 & 512) != 0 ? editorDraft2.baselineOverrides : null, (r29 & 1024) != 0 ? editorDraft2.fondant : null, (r29 & 2048) != 0 ? editorDraft2.grid : null, (r29 & 4096) != 0 ? editorDraft2.note : null, (r29 & 8192) != 0 ? editorDraft2.lesson : LessonDocument.copy$default(book, null, lessonElement != null ? lessonElement.getId() : null, null, null, null, 29, null));
        return copy2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.example.xie.workbench.EditorDraft commitLessonEdit(final com.example.xie.workbench.EditorDraft r18, com.example.xie.workbench.EditorDraft r19) {
        /*
            r0 = r18
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.String r1 = "previous"
            r2 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            com.example.xie.workbench.CreationMode r1 = r0.getMode()
            boolean r1 = r1.isPageEditor()
            if (r1 != 0) goto L19
            return r0
        L19:
            com.example.xie.workbench.lesson.LessonDocument r1 = r0.getLesson()
            com.example.xie.workbench.lesson.LessonDocument r3 = r2.getLesson()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto Lbb
            int r1 = r0.getPage()
            int r3 = r2.getPage()
            if (r1 == r3) goto L33
            goto Lbb
        L33:
            com.example.xie.workbench.PageParameters r1 = r0.getParameters()
            com.example.xie.workbench.lesson.LessonDocument r3 = r0.getLesson()
            int r4 = r0.getPage()
            com.example.xie.workbench.lesson.LessonDocumentKt$$ExternalSyntheticLambda1 r5 = new com.example.xie.workbench.lesson.LessonDocumentKt$$ExternalSyntheticLambda1
            r5.<init>()
            com.example.xie.workbench.lesson.LessonDocument r1 = r3.replacePage(r4, r5)
            int r3 = r0.getPage()
            com.example.xie.workbench.lesson.LessonElement r3 = r1.active(r3)
            if (r3 != 0) goto L70
            java.util.List r4 = r0.getFontChoices()
            java.util.List r2 = r2.getFontChoices()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
            if (r2 != 0) goto L6e
            int r2 = r0.getPage()
            com.example.xie.workbench.lesson.LessonDocumentKt$$ExternalSyntheticLambda2 r4 = new com.example.xie.workbench.lesson.LessonDocumentKt$$ExternalSyntheticLambda2
            r4.<init>()
            com.example.xie.workbench.lesson.LessonDocument r2 = r1.replacePage(r2, r4)
            goto L7d
        L6e:
            r4 = r1
            goto L7e
        L70:
            java.lang.String r2 = r3.getId()
            com.example.xie.workbench.lesson.LessonDocumentKt$$ExternalSyntheticLambda3 r4 = new com.example.xie.workbench.lesson.LessonDocumentKt$$ExternalSyntheticLambda3
            r4.<init>()
            com.example.xie.workbench.lesson.LessonDocument r2 = r1.replaceElement(r2, r4)
        L7d:
            r4 = r2
        L7e:
            java.util.List r1 = r1.getFlowIds()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            if (r3 == 0) goto L8b
            java.lang.String r2 = r3.getId()
            goto L8c
        L8b:
            r2 = 0
        L8c:
            boolean r1 = kotlin.collections.CollectionsKt.contains(r1, r2)
            if (r1 == 0) goto La3
            java.lang.String r8 = r0.getText()
            com.example.xie.workbench.writing.NoteFormatting r9 = r0.getNote()
            r10 = 7
            r11 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            com.example.xie.workbench.lesson.LessonDocument r4 = com.example.xie.workbench.lesson.LessonDocument.copy$default(r4, r5, r6, r7, r8, r9, r10, r11)
        La3:
            r15 = r4
            r16 = 8191(0x1fff, float:1.1478E-41)
            r17 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r1 = r0
            com.example.xie.workbench.EditorDraft r0 = com.example.xie.workbench.EditorDraft.copy$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return r0
        Lbb:
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r18
            com.example.xie.workbench.EditorDraft r0 = lessonTarget$default(r0, r1, r2, r3, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.lesson.LessonDocumentKt.commitLessonEdit(com.example.xie.workbench.EditorDraft, com.example.xie.workbench.EditorDraft):com.example.xie.workbench.EditorDraft");
    }

    static final LessonPage commitLessonEdit$lambda$10(PageParameters pageParameters, LessonPage previousPage) {
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        float width = pageParameters.getWidth() / previousPage.getWidth();
        float height = pageParameters.getHeight() / previousPage.getHeight();
        LessonOriginAdjustment originAdjustment = previousPage.getOriginAdjustment();
        LessonOriginAdjustment copy$default = originAdjustment != null ? LessonOriginAdjustment.copy$default(originAdjustment, null, new PenPoint(originAdjustment.getOffset().getX() * width, originAdjustment.getOffset().getY() * height), 1, null) : null;
        float width2 = pageParameters.getWidth();
        float height2 = pageParameters.getHeight();
        boolean outputBorders = pageParameters.getOutputBorders();
        List<LessonElement> elements = previousPage.getElements();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, 10));
        for (LessonElement lessonElement : elements) {
            arrayList.add(LessonElement.copy$default(lessonElement, null, lessonElement.getX() * width, lessonElement.getY() * height, lessonElement.getWidth() * width, lessonElement.getHeight() * height, 0, 0, 0, 0, 0, 0.0f, false, null, null, null, null, null, 0, 262113, null));
        }
        return LessonPage.copy$default(previousPage, null, null, width2, height2, null, 0.0f, arrayList, outputBorders, copy$default, 0, Videoio.CAP_PROP_XI_KNEEPOINT1, null);
    }

    static final LessonPage commitLessonEdit$lambda$12(EditorDraft editorDraft, LessonPage p) {
        EditorDraft copy;
        Intrinsics.checkNotNullParameter(p, "p");
        List<LessonElement> elements = p.getElements();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, 10));
        for (LessonElement lessonElement : elements) {
            copy = r5.copy((r29 & 1) != 0 ? r5.mode : null, (r29 & 2) != 0 ? r5.text : null, (r29 & 4) != 0 ? r5.parameters : null, (r29 & 8) != 0 ? r5.page : 0, (r29 & 16) != 0 ? r5.asset : null, (r29 & 32) != 0 ? r5.fontChoices : editorDraft.getFontChoices(), (r29 & 64) != 0 ? r5.saved : false, (r29 & 128) != 0 ? r5.desktopExtensions : null, (r29 & 256) != 0 ? r5.writingEffects : null, (r29 & 512) != 0 ? r5.baselineOverrides : null, (r29 & 1024) != 0 ? r5.fondant : null, (r29 & 2048) != 0 ? r5.grid : null, (r29 & 4096) != 0 ? r5.note : null, (r29 & 8192) != 0 ? lessonElement.getDraft().lesson : null);
            arrayList.add(LessonElement.copy$default(lessonElement, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, false, copy, null, null, null, null, 0, 258047, null));
        }
        return LessonPage.copy$default(p, null, null, 0.0f, 0.0f, null, 0.0f, arrayList, false, null, 0, 959, null);
    }

    static final LessonElement commitLessonEdit$lambda$13(LessonDocument lessonDocument, LessonElement lessonElement, EditorDraft editorDraft, LessonElement it) {
        EditorDraft copy;
        Intrinsics.checkNotNullParameter(it, "it");
        CreationMode creationMode = CreationMode.NOTE;
        LessonDocument lessonDocument2 = new LessonDocument(null, null, null, null, null, 31, null);
        copy = editorDraft.copy((r29 & 1) != 0 ? editorDraft.mode : creationMode, (r29 & 2) != 0 ? editorDraft.text : lessonDocument.getFlowIds().contains(lessonElement.getId()) ? it.getDraft().getText() : editorDraft.getText(), (r29 & 4) != 0 ? editorDraft.parameters : null, (r29 & 8) != 0 ? editorDraft.page : 0, (r29 & 16) != 0 ? editorDraft.asset : null, (r29 & 32) != 0 ? editorDraft.fontChoices : null, (r29 & 64) != 0 ? editorDraft.saved : false, (r29 & 128) != 0 ? editorDraft.desktopExtensions : null, (r29 & 256) != 0 ? editorDraft.writingEffects : null, (r29 & 512) != 0 ? editorDraft.baselineOverrides : lessonDocument.getFlowIds().contains(lessonElement.getId()) ? it.getDraft().getBaselineOverrides() : editorDraft.getBaselineOverrides(), (r29 & 1024) != 0 ? editorDraft.fondant : null, (r29 & 2048) != 0 ? editorDraft.grid : null, (r29 & 4096) != 0 ? editorDraft.note : lessonDocument.getFlowIds().contains(lessonElement.getId()) ? it.getDraft().getNote() : editorDraft.getNote(), (r29 & 8192) != 0 ? editorDraft.lesson : lessonDocument2);
        return LessonElement.copy$default(it, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, false, copy, null, null, null, null, 0, 258047, null);
    }

    private static final CreationMode pageEditorMode(WorkbenchState workbenchState) {
        CreationMode currentMode = workbenchState.currentMode();
        if (!currentMode.isPageEditor()) {
            currentMode = null;
        }
        return currentMode == null ? CreationMode.LESSON : currentMode;
    }

    public static /* synthetic */ void selectLessonElement$default(WorkbenchState workbenchState, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        selectLessonElement(workbenchState, str, z);
    }

    public static final void selectLessonElement(WorkbenchState workbenchState, String str, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        LessonCellSelection lessonCellSelection = workbenchState.getLessonCellSelection();
        Object obj = null;
        if (lessonCellSelection != null && lessonCellSelection.getWholeTable()) {
            workbenchState.setLessonCellSelection(null);
        }
        EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), pageEditorMode(workbenchState));
        workbenchState.getDrafts().put(pageEditorMode(workbenchState), lessonTarget$default(editorDraft, null, 0, str, 3, null));
        workbenchState.selectText(pageEditorMode(workbenchState), CollectionsKt.emptyList());
        if (!z || str == null) {
            return;
        }
        Iterator<T> it = editorDraft.getLesson().page(editorDraft.getPage()).getElements().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((LessonElement) next).getId(), str)) {
                obj = next;
                break;
            }
        }
        LessonElement lessonElement = (LessonElement) obj;
        if (lessonElement != null) {
            if (lessonElement.getVector().isEmpty()) {
                str2 = editorDraft.getLesson().getFlowIds().contains(lessonElement.getId()) ? "lessonFlow" : TextBundle.TEXT_ENTRY;
            } else {
                str2 = "lessonElement";
            }
            workbenchState.setSheet(str2);
        }
    }

    public static final void updateLesson(WorkbenchState workbenchState, final Function1<? super LessonDocument, LessonDocument> change) {
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        Intrinsics.checkNotNullParameter(change, "change");
        workbenchState.updateDraft(pageEditorMode(workbenchState), new Function1() { // from class: com.example.xie.workbench.lesson.LessonDocumentKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonDocumentKt.updateLesson$lambda$17(Function1.this, (EditorDraft) obj);
            }
        });
    }

    static final EditorDraft updateLesson$lambda$17(Function1 function1, EditorDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return lessonTarget$default(it, (LessonDocument) function1.invoke(it.getLesson()), 0, null, 6, null);
    }

    public static final void clearLessonPreview(WorkbenchState workbenchState) {
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        CreationMode creationMode = CreationMode.LESSON;
        if (workbenchState.currentMode() == creationMode && workbenchState.getCanEditCoordinates() && ((EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), creationMode)).getLesson().getHasPreviewToClear$app()) {
            workbenchState.setLessonCellSelection(null);
            workbenchState.selectText(creationMode, CollectionsKt.emptyList());
            workbenchState.updateDraft(creationMode, new Function1() { // from class: com.example.xie.workbench.lesson.LessonDocumentKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LessonDocumentKt.clearLessonPreview$lambda$18((EditorDraft) obj);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final EditorDraft clearLessonPreview$lambda$18(EditorDraft current) {
        Intrinsics.checkNotNullParameter(current, "current");
        LessonPage page = current.getLesson().page(current.getPage());
        String str = null;
        String str2 = null;
        String str3 = null;
        float f = 0.0f;
        List list = null;
        boolean z = false;
        LessonOriginAdjustment lessonOriginAdjustment = null;
        int i = 0;
        String str4 = null;
        NoteFormatting noteFormatting = null;
        return lessonTarget$default(current, new LessonDocument(CollectionsKt.listOf(new LessonPage(str, str2, page.getWidth(), page.getHeight(), str3, f, list, z, lessonOriginAdjustment, i, PointerIconCompat.TYPE_COPY, null)), str, 0 == true ? 1 : 0, str4, noteFormatting, 30, null), 0, null, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void addLessonTextBox(WorkbenchState workbenchState) {
        EditorDraft copy;
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        LessonCellSelection lessonCellSelection = workbenchState.getLessonCellSelection();
        if (lessonCellSelection != null && lessonCellSelection.getWholeTable()) {
            workbenchState.setLessonCellSelection(null);
        }
        final EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), pageEditorMode(workbenchState));
        LessonPage page = editorDraft.getLesson().page(editorDraft.getPage());
        float width = page.getWidth() * 0.1f;
        float height = page.getHeight() * 0.1f;
        float width2 = page.getWidth() * 0.8f;
        float min = Math.min(50.0f, page.getHeight() * 0.6f);
        CreationMode creationMode = CreationMode.NOTE;
        List list = null;
        NoteFormatting noteFormatting = new NoteFormatting(list, null, null, 0.0f, 0.0f, 0.0f, null, 127, null);
        List emptyList = CollectionsKt.emptyList();
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        LessonDocument lessonDocument = new LessonDocument(list, objArr, objArr2, null, null, 31, 0 == true ? 1 : 0);
        copy = editorDraft.copy((r29 & 1) != 0 ? editorDraft.mode : creationMode, (r29 & 2) != 0 ? editorDraft.text : "", (r29 & 4) != 0 ? editorDraft.parameters : null, (r29 & 8) != 0 ? editorDraft.page : 0, (r29 & 16) != 0 ? editorDraft.asset : null, (r29 & 32) != 0 ? editorDraft.fontChoices : null, (r29 & 64) != 0 ? editorDraft.saved : false, (r29 & 128) != 0 ? editorDraft.desktopExtensions : null, (r29 & 256) != 0 ? editorDraft.writingEffects : null, (r29 & 512) != 0 ? editorDraft.baselineOverrides : emptyList, (r29 & 1024) != 0 ? editorDraft.fondant : null, (r29 & 2048) != 0 ? editorDraft.grid : null, (r29 & 4096) != 0 ? editorDraft.note : noteFormatting, (r29 & 8192) != 0 ? editorDraft.lesson : lessonDocument);
        String str = null;
        final LessonElement lessonElement = new LessonElement(str, width, height, width2, min, 0, 0, 0, 0, 0, 0.0f, false, copy, null, null, null, null, 0, 258017, null);
        updateLesson(workbenchState, new Function1() { // from class: com.example.xie.workbench.lesson.LessonDocumentKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonDocumentKt.addLessonTextBox$lambda$20(EditorDraft.this, lessonElement, (LessonDocument) obj);
            }
        });
        workbenchState.setSheet(TextBundle.TEXT_ENTRY);
    }

    static final LessonDocument addLessonTextBox$lambda$20(EditorDraft editorDraft, final LessonElement lessonElement, LessonDocument book) {
        Intrinsics.checkNotNullParameter(book, "book");
        return LessonDocument.copy$default(book.replacePage(editorDraft.getPage(), new Function1() { // from class: com.example.xie.workbench.lesson.LessonDocumentKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonDocumentKt.addLessonTextBox$lambda$20$lambda$19(LessonElement.this, (LessonPage) obj);
            }
        }), null, lessonElement.getId(), null, null, null, 29, null);
    }

    static final LessonPage addLessonTextBox$lambda$20$lambda$19(LessonElement lessonElement, LessonPage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return LessonPage.copy$default(it, null, null, 0.0f, 0.0f, null, 0.0f, CollectionsKt.plus((Collection<? extends LessonElement>) it.getElements(), lessonElement), false, null, 0, 959, null);
    }

    public static final void startLessonCellSelection(WorkbenchState workbenchState) {
        String str;
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        CreationMode currentMode = workbenchState.currentMode();
        if (currentMode.isPageEditor()) {
            EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), currentMode);
            LessonPage page = editorDraft.getLesson().page(editorDraft.getPage());
            List<LessonElement> elements = page.getElements();
            int i = 0;
            if (!(elements instanceof Collection) || !elements.isEmpty()) {
                Iterator<T> it = elements.iterator();
                while (it.hasNext()) {
                    if (((LessonElement) it.next()).isCell() && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (i < 2) {
                return;
            }
            String id = page.getId();
            LessonElement active = editorDraft.getLesson().active(editorDraft.getPage());
            if (active != null) {
                if (!active.isCell()) {
                    active = null;
                }
                if (active != null) {
                    str = active.getId();
                    workbenchState.setLessonCellSelection(new LessonCellSelection(currentMode, id, SetsKt.setOfNotNull(str), false, 8, null));
                    workbenchState.selectText(currentMode, CollectionsKt.emptyList());
                    workbenchState.setSheet(null);
                }
            }
            str = null;
            workbenchState.setLessonCellSelection(new LessonCellSelection(currentMode, id, SetsKt.setOfNotNull(str), false, 8, null));
            workbenchState.selectText(currentMode, CollectionsKt.emptyList());
            workbenchState.setSheet(null);
        }
    }

    public static final void toggleLessonCellSelection(WorkbenchState workbenchState, String id) {
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        LessonCellSelection lessonCellSelection = workbenchState.getLessonCellSelection();
        if (lessonCellSelection == null) {
            return;
        }
        EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), lessonCellSelection.getMode());
        if (workbenchState.currentMode() != lessonCellSelection.getMode() || !Intrinsics.areEqual(editorDraft.getLesson().page(editorDraft.getPage()).getId(), lessonCellSelection.getPageId())) {
            workbenchState.setLessonCellSelection(null);
            return;
        }
        List<LessonElement> elements = editorDraft.getLesson().page(editorDraft.getPage()).getElements();
        if ((elements instanceof Collection) && elements.isEmpty()) {
            return;
        }
        for (LessonElement lessonElement : elements) {
            if (Intrinsics.areEqual(lessonElement.getId(), id) && lessonElement.isCell()) {
                workbenchState.setLessonCellSelection(LessonCellSelection.copy$default(lessonCellSelection, null, null, lessonCellSelection.getIds().contains(id) ? SetsKt.minus(lessonCellSelection.getIds(), id) : SetsKt.plus(lessonCellSelection.getIds(), id), false, 11, null));
                return;
            }
        }
    }

    public static final boolean mergeLessonCellSelection(WorkbenchState workbenchState) {
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        final LessonCellSelection lessonCellSelection = workbenchState.getLessonCellSelection();
        if (lessonCellSelection == null || lessonCellSelection.getWholeTable()) {
            return false;
        }
        final EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), lessonCellSelection.getMode());
        if (workbenchState.currentMode() != lessonCellSelection.getMode() || !Intrinsics.areEqual(editorDraft.getLesson().page(editorDraft.getPage()).getId(), lessonCellSelection.getPageId())) {
            workbenchState.setLessonCellSelection(null);
            return false;
        }
        try {
            updateLesson(workbenchState, new Function1() { // from class: com.example.xie.workbench.lesson.LessonDocumentKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LessonDocumentKt.mergeLessonCellSelection$lambda$24(EditorDraft.this, lessonCellSelection, (LessonDocument) obj);
                }
            });
            workbenchState.setLessonCellSelection(null);
            return true;
        } catch (IllegalArgumentException e) {
            workbenchState.setSnackbar(e.getMessage());
            return false;
        }
    }

    static final LessonDocument mergeLessonCellSelection$lambda$24(EditorDraft editorDraft, LessonCellSelection lessonCellSelection, LessonDocument it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return merge(it, editorDraft.getPage(), lessonCellSelection.getIds());
    }

    public static final LessonDocument merge(LessonDocument lessonDocument, int i, final Set<String> selected) {
        EditorDraft copy;
        ArrayList arrayList;
        int i2;
        ArrayList arrayList2;
        Intrinsics.checkNotNullParameter(lessonDocument, "<this>");
        Intrinsics.checkNotNullParameter(selected, "selected");
        List<LessonElement> elements = lessonDocument.page(i).getElements();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : elements) {
            if (selected.contains(((LessonElement) obj).getId())) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = arrayList3;
        if (arrayList4.size() >= 2 && arrayList4.size() == selected.size()) {
            ArrayList arrayList5 = arrayList4;
            if (!(arrayList5 instanceof Collection) || !arrayList5.isEmpty()) {
                Iterator it = arrayList5.iterator();
                while (it.hasNext()) {
                    if (((LessonElement) it.next()).isCell()) {
                    }
                }
            }
            ArrayList<LessonElement> arrayList6 = arrayList4;
            boolean z = arrayList6 instanceof Collection;
            if (!z || !arrayList6.isEmpty()) {
                Iterator it2 = arrayList6.iterator();
                while (it2.hasNext()) {
                    if (lessonDocument.getFlowIds().contains(((LessonElement) it2.next()).getId())) {
                        throw new IllegalArgumentException("请先取消所选格子的续写设置".toString());
                    }
                }
            }
            if (!z || !arrayList6.isEmpty()) {
                Iterator it3 = arrayList6.iterator();
                while (it3.hasNext()) {
                    if (!((LessonElement) it3.next()).getVector().isEmpty()) {
                        throw new IllegalArgumentException("含矢量图的格子不能合并".toString());
                    }
                }
            }
            Iterator it4 = arrayList6.iterator();
            if (!it4.hasNext()) {
                throw new NoSuchElementException();
            }
            float x = ((LessonElement) it4.next()).getX();
            while (it4.hasNext()) {
                x = Math.min(x, ((LessonElement) it4.next()).getX());
            }
            Iterator it5 = arrayList6.iterator();
            if (!it5.hasNext()) {
                throw new NoSuchElementException();
            }
            float y = ((LessonElement) it5.next()).getY();
            while (it5.hasNext()) {
                y = Math.min(y, ((LessonElement) it5.next()).getY());
            }
            Iterator it6 = arrayList6.iterator();
            if (!it6.hasNext()) {
                throw new NoSuchElementException();
            }
            LessonElement lessonElement = (LessonElement) it6.next();
            float x2 = lessonElement.getX() + lessonElement.getWidth();
            while (it6.hasNext()) {
                LessonElement lessonElement2 = (LessonElement) it6.next();
                x2 = Math.max(x2, lessonElement2.getX() + lessonElement2.getWidth());
            }
            Iterator it7 = arrayList6.iterator();
            if (!it7.hasNext()) {
                throw new NoSuchElementException();
            }
            LessonElement lessonElement3 = (LessonElement) it7.next();
            float y2 = lessonElement3.getY() + lessonElement3.getHeight();
            while (it7.hasNext()) {
                LessonElement lessonElement4 = (LessonElement) it7.next();
                y2 = Math.max(y2, lessonElement4.getY() + lessonElement4.getHeight());
            }
            float f = x2 - x;
            float f2 = y2 - y;
            double d = f * f2;
            double d2 = 0.0d;
            for (LessonElement lessonElement5 : arrayList6) {
                d2 += lessonElement5.getWidth() * lessonElement5.getHeight();
                d = d;
            }
            double d3 = d;
            if (Math.abs(d2 - d3) >= Math.max(0.01d, 1.0E-5d * d3)) {
                throw new IllegalArgumentException("请选择完整矩形内的相邻格子".toString());
            }
            ArrayList arrayList7 = new ArrayList();
            for (final LessonElement lessonElement6 : CollectionsKt.sortedWith(arrayList6, new Comparator() { // from class: com.example.xie.workbench.lesson.LessonDocumentKt$merge$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Float.valueOf(((LessonElement) t).getX()), Float.valueOf(((LessonElement) t2).getX()));
                }
            })) {
                CollectionsKt.removeAll((List) arrayList7, new Function1() { // from class: com.example.xie.workbench.lesson.LessonDocumentKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(LessonDocumentKt.merge$lambda$42$lambda$39(LessonElement.this, (LessonElement) obj2));
                    }
                });
                ArrayList<LessonElement> arrayList8 = arrayList7;
                if (!(arrayList8 instanceof Collection) || !arrayList8.isEmpty()) {
                    for (LessonElement lessonElement7 : arrayList8) {
                        if (Math.min(lessonElement7.getY() + lessonElement7.getHeight(), lessonElement6.getY() + lessonElement6.getHeight()) - Math.max(lessonElement7.getY(), lessonElement6.getY()) > 0.001f) {
                            throw new IllegalArgumentException("格子有重叠，请先调整位置".toString());
                        }
                    }
                }
                arrayList7.add(lessonElement6);
            }
            final Comparator comparator = new Comparator() { // from class: com.example.xie.workbench.lesson.LessonDocumentKt$merge$$inlined$compareBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((LessonElement) t).getRow()), Integer.valueOf(((LessonElement) t2).getRow()));
                }
            };
            List sortedWith = CollectionsKt.sortedWith(arrayList6, new Comparator() { // from class: com.example.xie.workbench.lesson.LessonDocumentKt$merge$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int compare = comparator.compare(t, t2);
                    return compare != 0 ? compare : ComparisonsKt.compareValues(Integer.valueOf(((LessonElement) t).getColumn()), Integer.valueOf(((LessonElement) t2).getColumn()));
                }
            });
            LessonElement lessonElement8 = (LessonElement) CollectionsKt.first(sortedWith);
            final Ref.IntRef intRef = new Ref.IntRef();
            final ArrayList arrayList9 = new ArrayList();
            String joinToString$default = CollectionsKt.joinToString$default(sortedWith, "\n", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.lesson.LessonDocumentKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LessonDocumentKt.merge$lambda$46(arrayList9, intRef, (LessonElement) obj2);
                }
            }, 30, null);
            boolean z2 = true;
            String trimEnd = StringsKt.trimEnd(joinToString$default, '\n');
            Iterator it8 = arrayList6.iterator();
            if (!it8.hasNext()) {
                throw new NoSuchElementException();
            }
            LessonElement lessonElement9 = (LessonElement) it8.next();
            int row = lessonElement9.getRow() + lessonElement9.getRowSpan();
            while (it8.hasNext()) {
                LessonElement lessonElement10 = (LessonElement) it8.next();
                int rowSpan = lessonElement10.getRowSpan() + lessonElement10.getRow();
                if (row < rowSpan) {
                    row = rowSpan;
                }
            }
            int row2 = row - lessonElement8.getRow();
            Iterator it9 = arrayList6.iterator();
            if (!it9.hasNext()) {
                throw new NoSuchElementException();
            }
            LessonElement lessonElement11 = (LessonElement) it9.next();
            int column = lessonElement11.getColumn() + lessonElement11.getColumnSpan();
            while (it9.hasNext()) {
                LessonElement lessonElement12 = (LessonElement) it9.next();
                int column2 = lessonElement12.getColumn() + lessonElement12.getColumnSpan();
                if (column < column2) {
                    column = column2;
                }
            }
            int column3 = column - lessonElement8.getColumn();
            EditorDraft draft = lessonElement8.getDraft();
            NoteFormatting note = lessonElement8.getDraft().getNote();
            ArrayList arrayList10 = new ArrayList();
            for (Object obj2 : arrayList9) {
                boolean z3 = z2;
                if (((NoteTextStyle) obj2).getEnd() <= trimEnd.length()) {
                    arrayList10.add(obj2);
                }
                z2 = z3;
            }
            copy = draft.copy((r29 & 1) != 0 ? draft.mode : null, (r29 & 2) != 0 ? draft.text : trimEnd, (r29 & 4) != 0 ? draft.parameters : null, (r29 & 8) != 0 ? draft.page : 0, (r29 & 16) != 0 ? draft.asset : null, (r29 & 32) != 0 ? draft.fontChoices : null, (r29 & 64) != 0 ? draft.saved : false, (r29 & 128) != 0 ? draft.desktopExtensions : null, (r29 & 256) != 0 ? draft.writingEffects : null, (r29 & 512) != 0 ? draft.baselineOverrides : CollectionsKt.emptyList(), (r29 & 1024) != 0 ? draft.fondant : null, (r29 & 2048) != 0 ? draft.grid : null, (r29 & 4096) != 0 ? draft.note : NoteFormatting.copy$default(note, arrayList10, null, null, 0.0f, 0.0f, 0.0f, null, 126, null), (r29 & 8192) != 0 ? draft.lesson : null);
            ArrayList arrayList11 = new ArrayList();
            for (LessonElement lessonElement13 : arrayList6) {
                if (lessonElement13.getColumnCuts().size() == lessonElement13.getColumnSpan() + 1) {
                    arrayList2 = lessonElement13.getColumnCuts();
                    i2 = row2;
                } else {
                    IntRange intRange = new IntRange(0, lessonElement13.getColumnSpan());
                    i2 = row2;
                    ArrayList arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
                    Iterator<Integer> it10 = intRange.iterator();
                    while (it10.hasNext()) {
                        arrayList12.add(Float.valueOf(((IntIterator) it10).nextInt() / lessonElement13.getColumnSpan()));
                    }
                    arrayList2 = arrayList12;
                }
                List<Float> list = arrayList2;
                ArrayList arrayList13 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it11 = list.iterator();
                while (it11.hasNext()) {
                    arrayList13.add(Float.valueOf(((lessonElement13.getX() + (((Number) it11.next()).floatValue() * lessonElement13.getWidth())) - x) / f));
                }
                CollectionsKt.addAll(arrayList11, arrayList13);
                row2 = i2;
            }
            int i3 = row2;
            List<Float> distinctCuts = distinctCuts(arrayList11);
            ArrayList arrayList14 = new ArrayList();
            for (LessonElement lessonElement14 : arrayList6) {
                if (lessonElement14.getRowCuts().size() == lessonElement14.getRowSpan() + 1) {
                    arrayList = lessonElement14.getRowCuts();
                } else {
                    IntRange intRange2 = new IntRange(0, lessonElement14.getRowSpan());
                    ArrayList arrayList15 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange2, 10));
                    Iterator<Integer> it12 = intRange2.iterator();
                    while (it12.hasNext()) {
                        arrayList15.add(Float.valueOf(((IntIterator) it12).nextInt() / lessonElement14.getRowSpan()));
                    }
                    arrayList = arrayList15;
                }
                List<Float> list2 = arrayList;
                ArrayList arrayList16 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it13 = list2.iterator();
                while (it13.hasNext()) {
                    arrayList16.add(Float.valueOf(((lessonElement14.getY() + (((Number) it13.next()).floatValue() * lessonElement14.getHeight())) - y) / f2));
                }
                CollectionsKt.addAll(arrayList14, arrayList16);
            }
            final LessonElement copy$default = LessonElement.copy$default(lessonElement8, null, x, y, f, f2, 0, 0, i3, column3, 0, 0.0f, false, copy, null, distinctCuts, distinctCuts(arrayList14), null, 0, 208481, null);
            LessonDocument replacePage = lessonDocument.replacePage(i, new Function1() { // from class: com.example.xie.workbench.lesson.LessonDocumentKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return LessonDocumentKt.merge$lambda$57(LessonElement.this, selected, (LessonPage) obj3);
                }
            });
            String id = copy$default.getId();
            List<String> flowIds = lessonDocument.getFlowIds();
            ArrayList arrayList17 = new ArrayList();
            for (Object obj3 : flowIds) {
                String str = (String) obj3;
                if (!selected.contains(str) || Intrinsics.areEqual(str, copy$default.getId())) {
                    arrayList17.add(obj3);
                }
            }
            return LessonDocument.copy$default(replacePage, null, id, arrayList17, null, null, 25, null);
        }
        throw new IllegalArgumentException("请选择相邻格子".toString());
    }

    static final boolean merge$lambda$42$lambda$39(LessonElement lessonElement, LessonElement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getX() + it.getWidth() <= lessonElement.getX() + 0.001f;
    }

    static final CharSequence merge$lambda$46(List list, Ref.IntRef intRef, LessonElement node) {
        Intrinsics.checkNotNullParameter(node, "node");
        List<NoteTextStyle> spans = node.getDraft().getNote().getSpans();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(spans, 10));
        for (NoteTextStyle noteTextStyle : spans) {
            arrayList.add(NoteTextStyle.copy$default(noteTextStyle, intRef.element + noteTextStyle.getStart(), intRef.element + noteTextStyle.getEnd(), null, null, null, null, null, null, null, false, null, 2044, null));
        }
        list.addAll(arrayList);
        intRef.element += node.getDraft().getText().length() + 1;
        return node.getDraft().getText();
    }

    static final LessonPage merge$lambda$57(LessonElement lessonElement, Set set, LessonPage p) {
        Intrinsics.checkNotNullParameter(p, "p");
        List<LessonElement> elements = p.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            if (!set.contains(((LessonElement) obj).getId())) {
                arrayList.add(obj);
            }
        }
        return LessonPage.copy$default(p, null, null, 0.0f, 0.0f, null, 0.0f, CollectionsKt.plus((Collection<? extends LessonElement>) arrayList, lessonElement), false, null, 0, 959, null);
    }

    public static final LessonDocument split(LessonDocument lessonDocument, int i, final String id) {
        EditorDraft copy;
        Intrinsics.checkNotNullParameter(lessonDocument, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        for (LessonElement lessonElement : lessonDocument.page(i).getElements()) {
            if (Intrinsics.areEqual(lessonElement.getId(), id)) {
                ArrayList columnCuts = lessonElement.getColumnCuts();
                if (columnCuts.size() != lessonElement.getColumnSpan() + 1) {
                    columnCuts = null;
                }
                int i2 = 0;
                if (columnCuts == null) {
                    IntRange intRange = new IntRange(0, lessonElement.getColumnSpan());
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
                    Iterator<Integer> it = intRange.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Float.valueOf(((IntIterator) it).nextInt() / lessonElement.getColumnSpan()));
                    }
                    columnCuts = arrayList;
                }
                List<Float> rowCuts = lessonElement.getRowCuts();
                ArrayList arrayList2 = rowCuts.size() == lessonElement.getRowSpan() + 1 ? rowCuts : null;
                if (arrayList2 == null) {
                    IntRange intRange2 = new IntRange(0, lessonElement.getRowSpan());
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange2, 10));
                    Iterator<Integer> it2 = intRange2.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(Float.valueOf(((IntIterator) it2).nextInt() / lessonElement.getRowSpan()));
                    }
                    arrayList2 = arrayList3;
                }
                List<Float> list = arrayList2;
                int rowSpan = lessonElement.getRowSpan() * lessonElement.getColumnSpan();
                ArrayList arrayList4 = new ArrayList(rowSpan);
                while (i2 < rowSpan) {
                    int columnSpan = i2 % lessonElement.getColumnSpan();
                    int columnSpan2 = i2 / lessonElement.getColumnSpan();
                    String id2 = i2 == 0 ? lessonElement.getId() : lessonId();
                    float x = lessonElement.getX() + (columnCuts.get(columnSpan).floatValue() * lessonElement.getWidth());
                    float y = lessonElement.getY() + (list.get(columnSpan2).floatValue() * lessonElement.getHeight());
                    float width = lessonElement.getWidth() * (columnCuts.get(columnSpan + 1).floatValue() - columnCuts.get(columnSpan).floatValue());
                    float height = lessonElement.getHeight() * (list.get(columnSpan2 + 1).floatValue() - list.get(columnSpan2).floatValue());
                    List emptyList = CollectionsKt.emptyList();
                    List emptyList2 = CollectionsKt.emptyList();
                    int row = lessonElement.getRow() + (i2 / lessonElement.getColumnSpan());
                    int column = lessonElement.getColumn() + (i2 % lessonElement.getColumnSpan());
                    if (i2 == 0) {
                        copy = lessonElement.getDraft();
                    } else {
                        copy = r21.copy((r29 & 1) != 0 ? r21.mode : null, (r29 & 2) != 0 ? r21.text : "", (r29 & 4) != 0 ? r21.parameters : null, (r29 & 8) != 0 ? r21.page : 0, (r29 & 16) != 0 ? r21.asset : null, (r29 & 32) != 0 ? r21.fontChoices : null, (r29 & 64) != 0 ? r21.saved : false, (r29 & 128) != 0 ? r21.desktopExtensions : null, (r29 & 256) != 0 ? r21.writingEffects : null, (r29 & 512) != 0 ? r21.baselineOverrides : CollectionsKt.emptyList(), (r29 & 1024) != 0 ? r21.fondant : null, (r29 & 2048) != 0 ? r21.grid : null, (r29 & 4096) != 0 ? r21.note : new NoteFormatting(null, null, null, 0.0f, 0.0f, 0.0f, null, 127, null), (r29 & 8192) != 0 ? lessonElement.getDraft().lesson : null);
                    }
                    EditorDraft editorDraft = copy;
                    ArrayList arrayList5 = arrayList4;
                    arrayList5.add(LessonElement.copy$default(lessonElement, id2, x, y, width, height, row, column, 1, 1, 0, 0.0f, false, editorDraft, null, emptyList, emptyList2, null, 0, 208384, null));
                    i2++;
                    arrayList4 = arrayList5;
                    rowSpan = rowSpan;
                    columnCuts = columnCuts;
                }
                final ArrayList arrayList6 = arrayList4;
                return lessonDocument.replacePage(i, new Function1() { // from class: com.example.xie.workbench.lesson.LessonDocumentKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonDocumentKt.split$lambda$66(arrayList6, id, (LessonPage) obj);
                    }
                });
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    static final LessonPage split$lambda$66(List list, String str, LessonPage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<LessonElement> elements = it.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            if (!Intrinsics.areEqual(((LessonElement) obj).getId(), str)) {
                arrayList.add(obj);
            }
        }
        return LessonPage.copy$default(it, null, null, 0.0f, 0.0f, null, 0.0f, CollectionsKt.plus((Collection) arrayList, (Iterable) list), false, null, 0, 959, null);
    }

    public static final void copyLessonElement(final WorkbenchState workbenchState, final String id) {
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        workbenchState.updateDraft(pageEditorMode(workbenchState), new Function1() { // from class: com.example.xie.workbench.lesson.LessonDocumentKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonDocumentKt.copyLessonElement$lambda$68(WorkbenchState.this, id, (EditorDraft) obj);
            }
        });
    }

    static final EditorDraft copyLessonElement$lambda$68(WorkbenchState workbenchState, String str, EditorDraft draft) {
        List<String> flowIds;
        Intrinsics.checkNotNullParameter(draft, "draft");
        LessonElement active = draft.getLesson().active(draft.getPage());
        if (active == null) {
            return draft;
        }
        List mutableList = CollectionsKt.toMutableList((Collection) draft.getLesson().getPages());
        if (draft.getPage() == CollectionsKt.getLastIndex(mutableList)) {
            if (mutableList.size() >= 100) {
                workbenchState.setSnackbar(draft.getMode().getLabel() + "最多100页");
                return draft;
            }
            mutableList.add(new LessonPage(null, draft.getMode().getLabel() + "页", ((LessonPage) CollectionsKt.last(mutableList)).getWidth(), ((LessonPage) CollectionsKt.last(mutableList)).getHeight(), null, 0.0f, null, false, null, 0, PointerIconCompat.TYPE_VERTICAL_TEXT, null));
        }
        LessonElement copy$default = LessonElement.copy$default(active, lessonId(), 0.0f, 0.0f, 0.0f, 0.0f, -1, -1, 0, 0, 0, 0.0f, false, null, null, null, null, null, 0, 262046, null);
        int page = draft.getPage() + 1;
        mutableList.set(page, LessonPage.copy$default((LessonPage) mutableList.get(page), null, null, 0.0f, 0.0f, null, 0.0f, CollectionsKt.plus((Collection<? extends LessonElement>) ((LessonPage) mutableList.get(page)).getElements(), copy$default), false, null, 0, 959, null));
        if (draft.getLesson().getFlowIds().contains(str)) {
            flowIds = CollectionsKt.toMutableList((Collection) draft.getLesson().getFlowIds());
            flowIds.add(flowIds.indexOf(str) + 1, copy$default.getId());
        } else {
            flowIds = draft.getLesson().getFlowIds();
        }
        return lessonTarget$default(draft, LessonDocument.copy$default(draft.getLesson(), mutableList, copy$default.getId(), flowIds, null, null, 24, null), page, null, 4, null);
    }
}
