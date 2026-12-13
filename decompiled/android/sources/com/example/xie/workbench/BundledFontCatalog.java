package com.example.xie.workbench;

import com.example.xie.workbench.DefaultFontPack;
import com.example.xie.workbench.FontManager;
import com.example.xie.workbench.OpenFonts;
import com.example.xie.workbench.fondant.FondantWorkspaceKt;
import com.example.xie.workbench.lesson.LessonDocument;
import com.example.xie.workbench.lesson.LessonElement;
import com.example.xie.workbench.lesson.LessonPage;
import com.example.xie.workbench.writing.NoteFormatting;
import com.example.xie.workbench.writing.NoteTextStyle;
import com.example.xie.workbench.writing.RealFontNames;
import com.example.xie.workbench.writing.TextGlyphPathMode;
import com.example.xie.workbench.writing.WritingEffects;
import com.google.android.gms.actions.SearchIntents;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: FontSelection.kt */
@Metadata(m443d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0014\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fJ\u000e\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\fJ\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0005J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\t¨\u0006\u001f"}, m444d2 = {"Lcom/example/xie/workbench/BundledFontCatalog;", "", "<init>", "()V", "builtin", "", "Lcom/example/xie/workbench/BundledFont;", "bundledFonts", "getBundledFonts$app", "()Ljava/util/List;", "compatibleNames", "", "", "getCompatibleNames", "()Ljava/util/Set;", "builtinNames", "getBuiltinNames", "fonts", "getFonts", "search", SearchIntents.EXTRA_QUERY, "contains", "", "name", "migrateName", "migrateChoices", "Lcom/example/xie/workbench/FontChoice;", "choices", "migrateDraft", "Lcom/example/xie/workbench/EditorDraft;", "draft", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class BundledFontCatalog {
    public static final int $stable;
    public static final BundledFontCatalog INSTANCE = new BundledFontCatalog();
    private static final List<BundledFont> builtin;

    private BundledFontCatalog() {
    }

    static {
        List<DefaultFontPack.Entry> entries = DefaultFontPack.INSTANCE.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (DefaultFontPack.Entry entry : entries) {
            arrayList.add(new BundledFont(entry.getName(), entry.getId(), entry.getCategory(), entry.getSample(), false, "gfont", entry.getGlyphCount(), 16, null));
        }
        builtin = arrayList;
        $stable = 8;
    }

    public final List<BundledFont> getBundledFonts$app() {
        return builtin;
    }

    public final Set<String> getCompatibleNames() {
        List<OpenFonts.Face> faces = OpenFonts.INSTANCE.getFaces();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(faces, 10));
        Iterator<T> it = faces.iterator();
        while (it.hasNext()) {
            arrayList.add(((OpenFonts.Face) it.next()).getName());
        }
        return CollectionsKt.toSet(arrayList);
    }

    public final Set<String> getBuiltinNames() {
        List<BundledFont> list = builtin;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((BundledFont) it.next()).getName());
        }
        return CollectionsKt.toSet(arrayList);
    }

    public final List<BundledFont> getFonts() {
        List<BundledFont> list = builtin;
        List<FontManager.ImportedFont> entries = FontManager.INSTANCE.entries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (FontManager.ImportedFont importedFont : entries) {
            arrayList.add(new BundledFont(importedFont.getName(), importedFont.getId(), "个人", "永", true, importedFont.getFormat(), importedFont.getGlyphCount()));
        }
        return CollectionsKt.plus((Collection) list, (Iterable) arrayList);
    }

    public final List<BundledFont> search(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        List<BundledFont> fonts = getFonts();
        ArrayList arrayList = new ArrayList();
        for (Object obj : fonts) {
            if (StringsKt.contains((CharSequence) ((BundledFont) obj).getName(), (CharSequence) StringsKt.trim((CharSequence) query).toString(), true)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean contains(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (getCompatibleNames().contains(name)) {
            return true;
        }
        List<BundledFont> fonts = getFonts();
        if ((fonts instanceof Collection) && fonts.isEmpty()) {
            return false;
        }
        Iterator<T> it = fonts.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((BundledFont) it.next()).getName(), name)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final String migrateName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (FontManager.INSTANCE.entry(name) == null && !getBuiltinNames().contains(name) && !getCompatibleNames().contains(name)) {
            switch (name.hashCode()) {
                case -1618017818:
                    if (name.equals("blood8-2（blood8）")) {
                        return OpenFonts.WRITING_NAME;
                    }
                    break;
                case -744906467:
                    if (name.equals(RealFontNames.SANS)) {
                        return OpenFonts.SANS_NAME;
                    }
                    break;
                case -513758630:
                    if (name.equals("是谁的字阿")) {
                        return OpenFonts.WRITING_NAME;
                    }
                    break;
                case 650348:
                    if (name.equals("仿宋")) {
                        return OpenFonts.SANS_NAME;
                    }
                    break;
                case 746792:
                    if (name.equals("宋体")) {
                        return OpenFonts.SANS_NAME;
                    }
                    break;
                case 857276:
                    if (name.equals("楷体")) {
                        return OpenFonts.WRITING_NAME;
                    }
                    break;
                case 25763544:
                    if (name.equals("新宋体")) {
                        return OpenFonts.SANS_NAME;
                    }
                    break;
                case 239480594:
                    if (name.equals("我的字体 01")) {
                        return OpenFonts.WRITING_NAME;
                    }
                    break;
                case 334082446:
                    if (name.equals(RealFontNames.SERIF)) {
                        return OpenFonts.SANS_NAME;
                    }
                    break;
                case 461959455:
                    if (name.equals("我的字体 1（123）")) {
                        return OpenFonts.WRITING_NAME;
                    }
                    break;
                case 619398175:
                    if (name.equals("于亚的字")) {
                        return OpenFonts.WRITING_NAME;
                    }
                    break;
                case 625445759:
                    if (name.equals("亚服一二")) {
                        return OpenFonts.WRITING_NAME;
                    }
                    break;
                case 660950565:
                    if (name.equals("华文仿宋")) {
                        return OpenFonts.SANS_NAME;
                    }
                    break;
                case 661047009:
                    if (name.equals("华文宋体")) {
                        return OpenFonts.SANS_NAME;
                    }
                    break;
                case 734584509:
                    if (name.equals("岳涛专用")) {
                        return OpenFonts.WRITING_NAME;
                    }
                    break;
                case 761162171:
                    if (name.equals("思源疾书")) {
                        return OpenFonts.WRITING_NAME;
                    }
                    break;
                case 770562538:
                    if (name.equals("手写楷体")) {
                        return OpenFonts.WRITING_NAME;
                    }
                    break;
                case 777827622:
                    if (name.equals("我的常事")) {
                        return OpenFonts.WRITING_NAME;
                    }
                    break;
                case 802856630:
                    if (name.equals("方正仿宋")) {
                        return OpenFonts.SANS_NAME;
                    }
                    break;
                case 1209786505:
                    if (name.equals("宋体单线（测试）")) {
                        return OpenFonts.WRITING_NAME;
                    }
                    break;
                case 1703264935:
                    if (name.equals("英文连笔体")) {
                        return OpenFonts.WRITING_NAME;
                    }
                    break;
                case 1938346721:
                    if (name.equals("小小江666（小小江666）")) {
                        return OpenFonts.WRITING_NAME;
                    }
                    break;
            }
        }
        return name;
    }

    public final List<FontChoice> migrateChoices(List<FontChoice> choices) {
        Intrinsics.checkNotNullParameter(choices, "choices");
        List<FontChoice> list = choices;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (FontChoice fontChoice : list) {
            arrayList.add(FontChoice.copy$default(fontChoice, INSTANCE.migrateName(fontChoice.getName()), 0, 0, 6, null));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (hashSet.add(((FontChoice) obj).getName())) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (arrayList3.isEmpty()) {
            arrayList3 = CollectionsKt.listOf(new FontChoice("blood8-2（blood8）", 0, 0, 6, null));
        }
        return arrayList3;
    }

    public final EditorDraft migrateDraft(EditorDraft draft) {
        WritingEffects writingEffects;
        LessonDocument lesson;
        EditorDraft copy;
        List list;
        Intrinsics.checkNotNullParameter(draft, "draft");
        List<FontChoice> migrateChoices = migrateChoices(draft.getFontChoices());
        if (draft.getWritingEffects().getPathMode() == TextGlyphPathMode.NativeSingleLine) {
            List<FontChoice> list2 = migrateChoices;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (INSTANCE.getCompatibleNames().contains(((FontChoice) it.next()).getName())) {
                        writingEffects = WritingEffects.copy$default(draft.getWritingEffects(), 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, TextGlyphPathMode.Auto, null, -1, 23, null);
                        break;
                    }
                }
            }
        }
        writingEffects = draft.getWritingEffects();
        WritingEffects writingEffects2 = writingEffects;
        if (draft.getMode().isPageEditor()) {
            LessonDocument lesson2 = draft.getLesson();
            List<LessonPage> pages = draft.getLesson().getPages();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(pages, 10));
            for (LessonPage lessonPage : pages) {
                List<LessonElement> elements = lessonPage.getElements();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, 10));
                for (LessonElement lessonElement : elements) {
                    arrayList2.add(LessonElement.copy$default(lessonElement, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, false, INSTANCE.migrateDraft(lessonElement.getDraft()), null, null, null, null, 0, 258047, null));
                }
                arrayList.add(LessonPage.copy$default(lessonPage, null, null, 0.0f, 0.0f, null, 0.0f, arrayList2, false, null, 0, 959, null));
            }
            lesson = LessonDocument.copy$default(lesson2, arrayList, null, null, null, null, 30, null);
        } else {
            lesson = draft.getLesson();
        }
        LessonDocument lessonDocument = lesson;
        NoteFormatting note = draft.getNote();
        List<NoteTextStyle> spans = draft.getNote().getSpans();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(spans, 10));
        for (NoteTextStyle noteTextStyle : spans) {
            List<String> fonts = noteTextStyle.getFonts();
            if (fonts != null) {
                List<String> list3 = fonts;
                BundledFontCatalog bundledFontCatalog = INSTANCE;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                Iterator<T> it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(bundledFontCatalog.migrateName((String) it2.next()));
                }
                list = CollectionsKt.distinct(arrayList4);
            } else {
                list = null;
            }
            arrayList3.add(NoteTextStyle.copy$default(noteTextStyle, 0, 0, list, null, null, null, null, null, null, false, null, 2043, null));
        }
        copy = draft.copy((r29 & 1) != 0 ? draft.mode : null, (r29 & 2) != 0 ? draft.text : null, (r29 & 4) != 0 ? draft.parameters : null, (r29 & 8) != 0 ? draft.page : 0, (r29 & 16) != 0 ? draft.asset : null, (r29 & 32) != 0 ? draft.fontChoices : migrateChoices, (r29 & 64) != 0 ? draft.saved : false, (r29 & 128) != 0 ? draft.desktopExtensions : null, (r29 & 256) != 0 ? draft.writingEffects : writingEffects2, (r29 & 512) != 0 ? draft.baselineOverrides : null, (r29 & 1024) != 0 ? draft.fondant : FondantWorkspaceKt.migrateOpenFont(draft.getFondant()), (r29 & 2048) != 0 ? draft.grid : null, (r29 & 4096) != 0 ? draft.note : NoteFormatting.copy$default(note, arrayList3, null, null, 0.0f, 0.0f, 0.0f, null, 126, null), (r29 & 8192) != 0 ? draft.lesson : lessonDocument);
        return copy;
    }
}
