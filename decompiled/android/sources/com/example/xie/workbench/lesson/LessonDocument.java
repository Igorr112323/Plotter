package com.example.xie.workbench.lesson;

import androidx.core.view.PointerIconCompat;
import com.example.xie.workbench.writing.NoteFormatting;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LessonDocument.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0016\u001a\u00020\u0017J\"\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040 J\"\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u00062\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190 J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0017J\u0018\u0010$\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010%\u001a\u00020\u0006J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003JI\u0010+\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010,\u001a\u00020\u001b2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0017HÖ\u0001J\t\u0010/\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u001a\u001a\u00020\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u00060"}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonDocument;", "", "pages", "", "Lcom/example/xie/workbench/lesson/LessonPage;", "activeId", "", "flowIds", "content", "formatting", "Lcom/example/xie/workbench/writing/NoteFormatting;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/example/xie/workbench/writing/NoteFormatting;)V", "getPages", "()Ljava/util/List;", "getActiveId", "()Ljava/lang/String;", "getFlowIds", "getContent", "getFormatting", "()Lcom/example/xie/workbench/writing/NoteFormatting;", "page", "index", "", "active", "Lcom/example/xie/workbench/lesson/LessonElement;", "hasPreviewToClear", "", "getHasPreviewToClear$app", "()Z", "replacePage", "change", "Lkotlin/Function1;", "replaceElement", "id", "duplicate", "delete", "emptyPageName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class LessonDocument {
    public static final int $stable = 8;
    private final String activeId;
    private final String content;
    private final List<String> flowIds;
    private final NoteFormatting formatting;
    private final List<LessonPage> pages;

    public LessonDocument() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LessonDocument copy$default(LessonDocument lessonDocument, List list, String str, List list2, String str2, NoteFormatting noteFormatting, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lessonDocument.pages;
        }
        if ((i & 2) != 0) {
            str = lessonDocument.activeId;
        }
        if ((i & 4) != 0) {
            list2 = lessonDocument.flowIds;
        }
        if ((i & 8) != 0) {
            str2 = lessonDocument.content;
        }
        if ((i & 16) != 0) {
            noteFormatting = lessonDocument.formatting;
        }
        NoteFormatting noteFormatting2 = noteFormatting;
        List list3 = list2;
        return lessonDocument.copy(list, str, list3, str2, noteFormatting2);
    }

    public final List<LessonPage> component1() {
        return this.pages;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActiveId() {
        return this.activeId;
    }

    public final List<String> component3() {
        return this.flowIds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final NoteFormatting getFormatting() {
        return this.formatting;
    }

    public final LessonDocument copy(List<LessonPage> pages, String activeId, List<String> flowIds, String content, NoteFormatting formatting) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(flowIds, "flowIds");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(formatting, "formatting");
        return new LessonDocument(pages, activeId, flowIds, content, formatting);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LessonDocument)) {
            return false;
        }
        LessonDocument lessonDocument = (LessonDocument) other;
        return Intrinsics.areEqual(this.pages, lessonDocument.pages) && Intrinsics.areEqual(this.activeId, lessonDocument.activeId) && Intrinsics.areEqual(this.flowIds, lessonDocument.flowIds) && Intrinsics.areEqual(this.content, lessonDocument.content) && Intrinsics.areEqual(this.formatting, lessonDocument.formatting);
    }

    public int hashCode() {
        int iHashCode = this.pages.hashCode() * 31;
        String str = this.activeId;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.flowIds.hashCode()) * 31) + this.content.hashCode()) * 31) + this.formatting.hashCode();
    }

    public String toString() {
        return "LessonDocument(pages=" + this.pages + ", activeId=" + this.activeId + ", flowIds=" + this.flowIds + ", content=" + this.content + ", formatting=" + this.formatting + ")";
    }

    public LessonDocument(List<LessonPage> pages, String str, List<String> flowIds, String content, NoteFormatting formatting) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(flowIds, "flowIds");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(formatting, "formatting");
        this.pages = pages;
        this.activeId = str;
        this.flowIds = flowIds;
        this.content = content;
        this.formatting = formatting;
    }

    public /* synthetic */ LessonDocument(List list, String str, List list2, String str2, NoteFormatting noteFormatting, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.listOf(new LessonPage("initial", null, 0.0f, 0.0f, null, 0.0f, null, false, null, 0, 1022, null)) : list, (i & 2) != 0 ? null : str, (i & 4) != 0 ? CollectionsKt.emptyList() : list2, (i & 8) != 0 ? "" : str2, (i & 16) != 0 ? new NoteFormatting(null, null, null, 0.0f, 0.0f, 0.0f, null, 127, null) : noteFormatting);
    }

    public final String getActiveId() {
        return this.activeId;
    }

    public final List<LessonPage> getPages() {
        return this.pages;
    }

    public final String getContent() {
        return this.content;
    }

    public final List<String> getFlowIds() {
        return this.flowIds;
    }

    public final NoteFormatting getFormatting() {
        return this.formatting;
    }

    public final LessonPage page(int index) {
        List<LessonPage> list = this.pages;
        return list.get(RangesKt.coerceIn(index, 0, CollectionsKt.getLastIndex(list)));
    }

    public final LessonElement active(int index) {
        Object next;
        Iterator<T> it = page(index).getElements().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((LessonElement) next).getId(), this.activeId)) {
                return (LessonElement) next;
            }
        }
        next = null;
        return (LessonElement) next;
    }

    public final boolean getHasPreviewToClear$app() {
        if (this.pages.size() <= 1 && this.content.length() <= 0) {
            List<LessonPage> list = this.pages;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            for (LessonPage lessonPage : list) {
                if (!lessonPage.getElements().isEmpty() || lessonPage.getBackground().length() > 0) {
                }
            }
            return false;
        }
        return true;
    }

    public final LessonDocument replacePage(int index, Function1<? super LessonPage, LessonPage> change) {
        Intrinsics.checkNotNullParameter(change, "change");
        List<LessonPage> list = this.pages;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            LessonPage lessonPageInvoke = (LessonPage) obj;
            if (i == index) {
                lessonPageInvoke = change.invoke(lessonPageInvoke);
            }
            arrayList.add(lessonPageInvoke);
            i = i2;
        }
        return copy$default(this, arrayList, null, null, null, null, 30, null);
    }

    public final LessonDocument replaceElement(String id, Function1<? super LessonElement, LessonElement> change) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(change, "change");
        List<LessonPage> list = this.pages;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (LessonPage lessonPage : list) {
            List<LessonElement> elements = lessonPage.getElements();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, 10));
            for (LessonElement lessonElementInvoke : elements) {
                if (Intrinsics.areEqual(lessonElementInvoke.getId(), id)) {
                    lessonElementInvoke = change.invoke(lessonElementInvoke);
                }
                arrayList2.add(lessonElementInvoke);
            }
            arrayList.add(LessonPage.copy$default(lessonPage, null, null, 0.0f, 0.0f, null, 0.0f, arrayList2, false, null, 0, 959, null));
        }
        return copy$default(this, arrayList, null, null, null, null, 30, null);
    }

    public final LessonDocument duplicate(int index) {
        LessonPage lessonPagePage = page(index);
        String strLessonId = LessonDocumentKt.lessonId();
        String str = lessonPagePage.getName() + " 副本";
        List<LessonElement> elements = lessonPagePage.getElements();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, 10));
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            arrayList.add(LessonElement.copy$default((LessonElement) it.next(), LessonDocumentKt.lessonId(), 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, false, null, null, null, null, null, 0, 262142, null));
        }
        LessonPage lessonPageCopy$default = LessonPage.copy$default(lessonPagePage, strLessonId, str, 0.0f, 0.0f, null, 0.0f, arrayList, false, null, 0, 956, null);
        List mutableList = CollectionsKt.toMutableList((Collection) this.pages);
        mutableList.add(index + 1, lessonPageCopy$default);
        return copy$default(this, mutableList, null, null, null, null, 28, null);
    }

    public static /* synthetic */ LessonDocument delete$default(LessonDocument lessonDocument, int i, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "教案页";
        }
        return lessonDocument.delete(i, str);
    }

    public final LessonDocument delete(int index, String emptyPageName) {
        Intrinsics.checkNotNullParameter(emptyPageName, "emptyPageName");
        List<LessonElement> elements = page(index).getElements();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, 10));
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            arrayList.add(((LessonElement) it.next()).getId());
        }
        Set set = CollectionsKt.toSet(arrayList);
        List<LessonPage> list = this.pages;
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (i != index) {
                arrayList2.add(obj);
            }
            i = i2;
        }
        ArrayList arrayListListOf = arrayList2;
        if (arrayListListOf.isEmpty()) {
            arrayListListOf = CollectionsKt.listOf(new LessonPage(null, emptyPageName, 0.0f, 0.0f, null, 0.0f, null, false, null, 0, PointerIconCompat.TYPE_GRABBING, null));
        }
        List list2 = arrayListListOf;
        List<String> list3 = this.flowIds;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list3) {
            if (!set.contains((String) obj2)) {
                arrayList3.add(obj2);
            }
        }
        return copy$default(this, list2, null, arrayList3, null, null, 24, null);
    }
}
