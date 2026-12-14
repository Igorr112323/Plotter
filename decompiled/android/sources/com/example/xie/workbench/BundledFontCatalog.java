package com.example.xie.workbench;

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

/* JADX INFO: compiled from: FontSelection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0014\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fJ\u000e\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\fJ\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0005J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\t¨\u0006\u001f"}, m444d2 = {"Lcom/example/xie/workbench/BundledFontCatalog;", "", "<init>", "()V", "builtin", "", "Lcom/example/xie/workbench/BundledFont;", "bundledFonts", "getBundledFonts$app", "()Ljava/util/List;", "compatibleNames", "", "", "getCompatibleNames", "()Ljava/util/Set;", "builtinNames", "getBuiltinNames", "fonts", "getFonts", "search", SearchIntents.EXTRA_QUERY, "contains", "", "name", "migrateName", "migrateChoices", "Lcom/example/xie/workbench/FontChoice;", "choices", "migrateDraft", "Lcom/example/xie/workbench/EditorDraft;", "draft", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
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
        List<FontManager.ImportedFont> listEntries = FontManager.INSTANCE.entries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listEntries, 10));
        for (FontManager.ImportedFont importedFont : listEntries) {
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
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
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
        ArrayList arrayListListOf = arrayList2;
        if (arrayListListOf.isEmpty()) {
            arrayListListOf = CollectionsKt.listOf(new FontChoice("blood8-2（blood8）", 0, 0, 6, null));
        }
        return arrayListListOf;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00a0 A[EDGE_INSN: B:15:0x00a0->B:16:0x00a4 BREAK  A[LOOP:0: B:10:0x0032->B:44:?]] */
    public final EditorDraft migrateDraft(EditorDraft draft) {
        WritingEffects writingEffects;
        LessonDocument lesson;
        List listDistinct;
        Intrinsics.checkNotNullParameter(draft, "draft");
        List<FontChoice> listMigrateChoices = migrateChoices(draft.getFontChoices());
        if (draft.getWritingEffects().getPathMode() != TextGlyphPathMode.NativeSingleLine) {
            writingEffects = draft.getWritingEffects();
            break;
        }
        List<FontChoice> list = listMigrateChoices;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    writingEffects = draft.getWritingEffects();
                    break;
                }
                if (INSTANCE.getCompatibleNames().contains(((FontChoice) it.next()).getName())) {
                    writingEffects = WritingEffects.copy$default(draft.getWritingEffects(), 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, TextGlyphPathMode.Auto, null, -1, 23, null);
                    break;
                }
            }
        } else {
            writingEffects = draft.getWritingEffects();
            break;
        }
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
                List<String> list2 = fonts;
                BundledFontCatalog bundledFontCatalog = INSTANCE;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(bundledFontCatalog.migrateName((String) it2.next()));
                }
                listDistinct = CollectionsKt.distinct(arrayList4);
            } else {
                listDistinct = null;
            }
            arrayList3.add(NoteTextStyle.copy$default(noteTextStyle, 0, 0, listDistinct, null, null, null, null, null, null, false, null, 2043, null));
        }
        return draft.copy((12287 & 1) != 0 ? draft.mode : null, (12287 & 2) != 0 ? draft.text : null, (12287 & 4) != 0 ? draft.parameters : null, (12287 & 8) != 0 ? draft.page : 0, (12287 & 16) != 0 ? draft.asset : null, (12287 & 32) != 0 ? draft.fontChoices : listMigrateChoices, (12287 & 64) != 0 ? draft.saved : false, (12287 & 128) != 0 ? draft.desktopExtensions : null, (12287 & 256) != 0 ? draft.writingEffects : writingEffects2, (12287 & 512) != 0 ? draft.baselineOverrides : null, (12287 & 1024) != 0 ? draft.fondant : FondantWorkspaceKt.migrateOpenFont(draft.getFondant()), (12287 & 2048) != 0 ? draft.grid : null, (12287 & 4096) != 0 ? draft.note : NoteFormatting.copy$default(note, arrayList3, null, null, 0.0f, 0.0f, 0.0f, null, 126, null), (12287 & 8192) != 0 ? draft.lesson : lessonDocument);
    }
}
