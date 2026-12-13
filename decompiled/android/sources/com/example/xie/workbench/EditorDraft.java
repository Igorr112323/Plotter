package com.example.xie.workbench;

import androidx.core.view.PointerIconCompat;
import com.example.xie.workbench.fondant.FondantWorkspace;
import com.example.xie.workbench.lesson.LessonDocument;
import com.example.xie.workbench.lesson.LessonPage;
import com.example.xie.workbench.writing.BaselineOverride;
import com.example.xie.workbench.writing.GridFormatting;
import com.example.xie.workbench.writing.NoteFormatting;
import com.example.xie.workbench.writing.WritingEffects;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: WorkbenchState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b4\b\u0087\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\f\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0005HÆ\u0003J\t\u0010@\u001a\u00020\u0007HÆ\u0003J\t\u0010A\u001a\u00020\tHÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\t\u0010D\u001a\u00020\u000fHÆ\u0003J\u0015\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0011HÆ\u0003J\t\u0010F\u001a\u00020\u0013HÆ\u0003J\u000f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00150\fHÆ\u0003J\t\u0010H\u001a\u00020\u0017HÆ\u0003J\t\u0010I\u001a\u00020\u0019HÆ\u0003J\t\u0010J\u001a\u00020\u001bHÆ\u0003J\t\u0010K\u001a\u00020\u001dHÆ\u0003J\u00ad\u0001\u0010L\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\f2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001dHÆ\u0001J\u0013\u0010M\u001a\u00020\u000f2\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010O\u001a\u00020\tHÖ\u0001J\t\u0010P\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010#R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\f¢\u0006\b\n\u0000\u001a\u0004\b1\u0010*R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u001d\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\f8F¢\u0006\u0006\u001a\u0004\b;\u0010*R\u0011\u0010<\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b=\u0010#¨\u0006Q"}, m444d2 = {"Lcom/example/xie/workbench/EditorDraft;", "", "mode", "Lcom/example/xie/workbench/CreationMode;", TextBundle.TEXT_ENTRY, "", "parameters", "Lcom/example/xie/workbench/PageParameters;", "page", "", "asset", "fontChoices", "", "Lcom/example/xie/workbench/FontChoice;", "saved", "", "desktopExtensions", "", "writingEffects", "Lcom/example/xie/workbench/writing/WritingEffects;", "baselineOverrides", "Lcom/example/xie/workbench/writing/BaselineOverride;", "fondant", "Lcom/example/xie/workbench/fondant/FondantWorkspace;", "grid", "Lcom/example/xie/workbench/writing/GridFormatting;", "note", "Lcom/example/xie/workbench/writing/NoteFormatting;", "lesson", "Lcom/example/xie/workbench/lesson/LessonDocument;", "<init>", "(Lcom/example/xie/workbench/CreationMode;Ljava/lang/String;Lcom/example/xie/workbench/PageParameters;ILjava/lang/String;Ljava/util/List;ZLjava/util/Map;Lcom/example/xie/workbench/writing/WritingEffects;Ljava/util/List;Lcom/example/xie/workbench/fondant/FondantWorkspace;Lcom/example/xie/workbench/writing/GridFormatting;Lcom/example/xie/workbench/writing/NoteFormatting;Lcom/example/xie/workbench/lesson/LessonDocument;)V", "getMode", "()Lcom/example/xie/workbench/CreationMode;", "getText", "()Ljava/lang/String;", "getParameters", "()Lcom/example/xie/workbench/PageParameters;", "getPage", "()I", "getAsset", "getFontChoices", "()Ljava/util/List;", "getSaved", "()Z", "getDesktopExtensions", "()Ljava/util/Map;", "getWritingEffects", "()Lcom/example/xie/workbench/writing/WritingEffects;", "getBaselineOverrides", "getFondant", "()Lcom/example/xie/workbench/fondant/FondantWorkspace;", "getGrid", "()Lcom/example/xie/workbench/writing/GridFormatting;", "getNote", "()Lcom/example/xie/workbench/writing/NoteFormatting;", "getLesson", "()Lcom/example/xie/workbench/lesson/LessonDocument;", "pages", "getPages", "font", "getFont", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class EditorDraft {
    public static final int $stable = 8;
    private final String asset;
    private final List<BaselineOverride> baselineOverrides;
    private final Map<String, String> desktopExtensions;
    private final FondantWorkspace fondant;
    private final List<FontChoice> fontChoices;
    private final GridFormatting grid;
    private final LessonDocument lesson;
    private final CreationMode mode;
    private final NoteFormatting note;
    private final int page;
    private final PageParameters parameters;
    private final boolean saved;
    private final String text;
    private final WritingEffects writingEffects;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CreationMode getMode() {
        return this.mode;
    }

    public final List<BaselineOverride> component10() {
        return this.baselineOverrides;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final FondantWorkspace getFondant() {
        return this.fondant;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final GridFormatting getGrid() {
        return this.grid;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final NoteFormatting getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final LessonDocument getLesson() {
        return this.lesson;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PageParameters getParameters() {
        return this.parameters;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPage() {
        return this.page;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAsset() {
        return this.asset;
    }

    public final List<FontChoice> component6() {
        return this.fontChoices;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getSaved() {
        return this.saved;
    }

    public final Map<String, String> component8() {
        return this.desktopExtensions;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final WritingEffects getWritingEffects() {
        return this.writingEffects;
    }

    public final EditorDraft copy(CreationMode mode, String text, PageParameters parameters, int page, String asset, List<FontChoice> fontChoices, boolean saved, Map<String, String> desktopExtensions, WritingEffects writingEffects, List<BaselineOverride> baselineOverrides, FondantWorkspace fondant, GridFormatting grid, NoteFormatting note, LessonDocument lesson) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(fontChoices, "fontChoices");
        Intrinsics.checkNotNullParameter(desktopExtensions, "desktopExtensions");
        Intrinsics.checkNotNullParameter(writingEffects, "writingEffects");
        Intrinsics.checkNotNullParameter(baselineOverrides, "baselineOverrides");
        Intrinsics.checkNotNullParameter(fondant, "fondant");
        Intrinsics.checkNotNullParameter(grid, "grid");
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(lesson, "lesson");
        return new EditorDraft(mode, text, parameters, page, asset, fontChoices, saved, desktopExtensions, writingEffects, baselineOverrides, fondant, grid, note, lesson);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditorDraft)) {
            return false;
        }
        EditorDraft editorDraft = (EditorDraft) other;
        return this.mode == editorDraft.mode && Intrinsics.areEqual(this.text, editorDraft.text) && Intrinsics.areEqual(this.parameters, editorDraft.parameters) && this.page == editorDraft.page && Intrinsics.areEqual(this.asset, editorDraft.asset) && Intrinsics.areEqual(this.fontChoices, editorDraft.fontChoices) && this.saved == editorDraft.saved && Intrinsics.areEqual(this.desktopExtensions, editorDraft.desktopExtensions) && Intrinsics.areEqual(this.writingEffects, editorDraft.writingEffects) && Intrinsics.areEqual(this.baselineOverrides, editorDraft.baselineOverrides) && Intrinsics.areEqual(this.fondant, editorDraft.fondant) && Intrinsics.areEqual(this.grid, editorDraft.grid) && Intrinsics.areEqual(this.note, editorDraft.note) && Intrinsics.areEqual(this.lesson, editorDraft.lesson);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.mode.hashCode() * 31) + this.text.hashCode()) * 31) + this.parameters.hashCode()) * 31) + Integer.hashCode(this.page)) * 31) + this.asset.hashCode()) * 31) + this.fontChoices.hashCode()) * 31) + Boolean.hashCode(this.saved)) * 31) + this.desktopExtensions.hashCode()) * 31) + this.writingEffects.hashCode()) * 31) + this.baselineOverrides.hashCode()) * 31) + this.fondant.hashCode()) * 31) + this.grid.hashCode()) * 31) + this.note.hashCode()) * 31) + this.lesson.hashCode();
    }

    public String toString() {
        return "EditorDraft(mode=" + this.mode + ", text=" + this.text + ", parameters=" + this.parameters + ", page=" + this.page + ", asset=" + this.asset + ", fontChoices=" + this.fontChoices + ", saved=" + this.saved + ", desktopExtensions=" + this.desktopExtensions + ", writingEffects=" + this.writingEffects + ", baselineOverrides=" + this.baselineOverrides + ", fondant=" + this.fondant + ", grid=" + this.grid + ", note=" + this.note + ", lesson=" + this.lesson + ")";
    }

    public EditorDraft(CreationMode mode, String text, PageParameters parameters, int i, String asset, List<FontChoice> fontChoices, boolean z, Map<String, String> desktopExtensions, WritingEffects writingEffects, List<BaselineOverride> baselineOverrides, FondantWorkspace fondant, GridFormatting grid, NoteFormatting note, LessonDocument lesson) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(fontChoices, "fontChoices");
        Intrinsics.checkNotNullParameter(desktopExtensions, "desktopExtensions");
        Intrinsics.checkNotNullParameter(writingEffects, "writingEffects");
        Intrinsics.checkNotNullParameter(baselineOverrides, "baselineOverrides");
        Intrinsics.checkNotNullParameter(fondant, "fondant");
        Intrinsics.checkNotNullParameter(grid, "grid");
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(lesson, "lesson");
        this.mode = mode;
        this.text = text;
        this.parameters = parameters;
        this.page = i;
        this.asset = asset;
        this.fontChoices = fontChoices;
        this.saved = z;
        this.desktopExtensions = desktopExtensions;
        this.writingEffects = writingEffects;
        this.baselineOverrides = baselineOverrides;
        this.fondant = fondant;
        this.grid = grid;
        this.note = note;
        this.lesson = lesson;
    }

    public final CreationMode getMode() {
        return this.mode;
    }

    public final String getText() {
        return this.text;
    }

    public final PageParameters getParameters() {
        return this.parameters;
    }

    public final int getPage() {
        return this.page;
    }

    public /* synthetic */ EditorDraft(CreationMode creationMode, String str, PageParameters pageParameters, int i, String str2, List list, boolean z, Map map, WritingEffects writingEffects, List list2, FondantWorkspace fondantWorkspace, GridFormatting gridFormatting, NoteFormatting noteFormatting, LessonDocument lessonDocument, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        CreationMode creationMode2;
        LessonDocument lessonDocument2;
        LessonDocument lessonDocument3;
        int i3 = (i2 & 8) != 0 ? 0 : i;
        String str3 = (i2 & 16) != 0 ? "文字轮廓" : str2;
        List listListOf = (i2 & 32) != 0 ? CollectionsKt.listOf(new FontChoice("blood8-2（blood8）", 0, 0, 6, null)) : list;
        boolean z2 = (i2 & 64) != 0 ? false : z;
        Map mapEmptyMap = (i2 & 128) != 0 ? MapsKt.emptyMap() : map;
        WritingEffects writingEffects2 = (i2 & 256) != 0 ? new WritingEffects(0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -1, 31, null) : writingEffects;
        List listEmptyList = (i2 & 512) != 0 ? CollectionsKt.emptyList() : list2;
        FondantWorkspace fondantWorkspace2 = (i2 & 1024) != 0 ? new FondantWorkspace(null, null, false, 0, 0, false, null, null, 0.0f, 0.0f, false, null, 0, 0, 0.0f, 0.0f, 0.0f, false, false, null, null, 0.0f, 0.0f, false, 0.0f, 33554431, null) : fondantWorkspace;
        GridFormatting gridFormatting2 = (i2 & 2048) != 0 ? new GridFormatting(null, null, null, 7, null) : gridFormatting;
        NoteFormatting noteFormatting2 = (i2 & 4096) != 0 ? new NoteFormatting(null, null, null, 0.0f, 0.0f, 0.0f, null, 127, null) : noteFormatting;
        if ((i2 & 8192) != 0) {
            creationMode2 = creationMode;
            if (creationMode2 == CreationMode.TABLE) {
                DefaultConstructorMarker defaultConstructorMarker2 = null;
                lessonDocument3 = new LessonDocument(CollectionsKt.listOf(new LessonPage("initial", "表格页", 0.0f, 0.0f, null, 0.0f, null, false, null, 0, PointerIconCompat.TYPE_GRAB, defaultConstructorMarker2)), null, null, null, null, 30, defaultConstructorMarker2);
            } else {
                lessonDocument3 = new LessonDocument(null, null, null, null, null, 31, null);
            }
            lessonDocument2 = lessonDocument3;
        } else {
            creationMode2 = creationMode;
            lessonDocument2 = lessonDocument;
        }
        this(creationMode2, str, pageParameters, i3, str3, listListOf, z2, mapEmptyMap, writingEffects2, listEmptyList, fondantWorkspace2, gridFormatting2, noteFormatting2, lessonDocument2);
    }

    public final String getAsset() {
        return this.asset;
    }

    public final List<FontChoice> getFontChoices() {
        return this.fontChoices;
    }

    public final boolean getSaved() {
        return this.saved;
    }

    public final Map<String, String> getDesktopExtensions() {
        return this.desktopExtensions;
    }

    public final WritingEffects getWritingEffects() {
        return this.writingEffects;
    }

    public final List<BaselineOverride> getBaselineOverrides() {
        return this.baselineOverrides;
    }

    public final FondantWorkspace getFondant() {
        return this.fondant;
    }

    public final GridFormatting getGrid() {
        return this.grid;
    }

    public final NoteFormatting getNote() {
        return this.note;
    }

    public final LessonDocument getLesson() {
        return this.lesson;
    }

    public final List<List<String>> getPages() {
        return PreviewPagination.INSTANCE.pages(this);
    }

    static final CharSequence _get_font_$lambda$0(FontChoice it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    public final String getFont() {
        return CollectionsKt.joinToString$default(this.fontChoices, "、", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.EditorDraft$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EditorDraft._get_font_$lambda$0((FontChoice) obj);
            }
        }, 30, null);
    }
}
