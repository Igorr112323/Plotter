package com.example.xie.workbench.writing;

import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.lesson.LessonDocument;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.bouncycastle.i18n.TextBundle;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: compiled from: TrialWritePolicy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m444d2 = {"Lcom/example/xie/workbench/writing/TrialWritePolicy;", "", "<init>", "()V", "TEXT", "", "textSha256", "getTextSha256", "()Ljava/lang/String;", "draft", "Lcom/example/xie/workbench/EditorDraft;", "current", "validate", "", "document", "Lcom/example/xie/workbench/writing/PathDocument;", "sourceHash", TextBundle.TEXT_ENTRY, "Prepared", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class TrialWritePolicy {
    public static final int $stable = 0;
    public static final TrialWritePolicy INSTANCE;
    public static final String TEXT = "未登录，仅支持试写此内容。";
    private static final String textSha256;

    private TrialWritePolicy() {
    }

    static {
        TrialWritePolicy trialWritePolicy = new TrialWritePolicy();
        INSTANCE = trialWritePolicy;
        textSha256 = trialWritePolicy.sourceHash(TEXT);
    }

    public final String getTextSha256() {
        return textSha256;
    }

    public final EditorDraft draft(EditorDraft current) {
        Intrinsics.checkNotNullParameter(current, "current");
        if (current.getMode().isPageEditor()) {
            return draft(current.copy((12287 & 1) != 0 ? current.mode : CreationMode.NOTE, (12287 & 2) != 0 ? current.text : null, (12287 & 4) != 0 ? current.parameters : null, (12287 & 8) != 0 ? current.page : 0, (12287 & 16) != 0 ? current.asset : null, (12287 & 32) != 0 ? current.fontChoices : null, (12287 & 64) != 0 ? current.saved : false, (12287 & 128) != 0 ? current.desktopExtensions : null, (12287 & 256) != 0 ? current.writingEffects : null, (12287 & 512) != 0 ? current.baselineOverrides : null, (12287 & 1024) != 0 ? current.fondant : null, (12287 & 2048) != 0 ? current.grid : null, (12287 & 4096) != 0 ? current.note : null, (12287 & 8192) != 0 ? current.lesson : new LessonDocument(null, null, null, null, null, 31, null)));
        }
        if (CollectionsKt.listOf((Object[]) new CreationMode[]{CreationMode.NOTE, CreationMode.GRID}).contains(current.getMode())) {
            return current.copy((12287 & 1) != 0 ? current.mode : null, (12287 & 2) != 0 ? current.text : TEXT, (12287 & 4) != 0 ? current.parameters : null, (12287 & 8) != 0 ? current.page : 0, (12287 & 16) != 0 ? current.asset : null, (12287 & 32) != 0 ? current.fontChoices : null, (12287 & 64) != 0 ? current.saved : false, (12287 & 128) != 0 ? current.desktopExtensions : null, (12287 & 256) != 0 ? current.writingEffects : null, (12287 & 512) != 0 ? current.baselineOverrides : CollectionsKt.emptyList(), (12287 & 1024) != 0 ? current.fondant : null, (12287 & 2048) != 0 ? current.grid : new GridFormatting(null, null, null, 7, null), (12287 & 4096) != 0 ? current.note : NoteFormatting.copy$default(current.getNote(), CollectionsKt.emptyList(), null, NoteFormulaMode.Plain, 0.0f, 0.0f, 0.0f, null, Imgproc.COLOR_YUV2BGRA_YVYU, null), (12287 & 8192) != 0 ? current.lesson : null);
        }
        throw new IllegalArgumentException("当前页面不支持试写".toString());
    }

    /* JADX INFO: compiled from: TrialWritePolicy.kt */
    @Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m444d2 = {"Lcom/example/xie/workbench/writing/TrialWritePolicy$Prepared;", "", "draft", "Lcom/example/xie/workbench/EditorDraft;", "document", "Lcom/example/xie/workbench/writing/PathDocument;", "<init>", "(Lcom/example/xie/workbench/EditorDraft;Lcom/example/xie/workbench/writing/PathDocument;)V", "getDraft", "()Lcom/example/xie/workbench/EditorDraft;", "getDocument", "()Lcom/example/xie/workbench/writing/PathDocument;", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Prepared {
        private final PathDocument document;
        private final EditorDraft draft;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public /* synthetic */ Prepared(EditorDraft editorDraft, PathDocument pathDocument, DefaultConstructorMarker defaultConstructorMarker) {
            this(editorDraft, pathDocument);
        }

        /* JADX INFO: compiled from: TrialWritePolicy.kt */
        @Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\"\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\u0004\b\u0000\u0010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\u000bH\u0002¨\u0006\u000e"}, m444d2 = {"Lcom/example/xie/workbench/writing/TrialWritePolicy$Prepared$Companion;", "", "<init>", "()V", "generate", "Lcom/example/xie/workbench/writing/TrialWritePolicy$Prepared;", "engine", "Lcom/example/xie/workbench/writing/WritingEngine;", "current", "Lcom/example/xie/workbench/EditorDraft;", "frozen", "", "T", "values", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Prepared generate(WritingEngine engine, EditorDraft current) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(current, "current");
                EditorDraft editorDraftDraft = TrialWritePolicy.INSTANCE.draft(current);
                List listFrozen = Prepared.INSTANCE.frozen(editorDraftDraft.getFontChoices());
                Map mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(editorDraftDraft.getDesktopExtensions()));
                Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "unmodifiableMap(...)");
                EditorDraft editorDraftCopy = editorDraftDraft.copy((12287 & 1) != 0 ? editorDraftDraft.mode : null, (12287 & 2) != 0 ? editorDraftDraft.text : null, (12287 & 4) != 0 ? editorDraftDraft.parameters : null, (12287 & 8) != 0 ? editorDraftDraft.page : 0, (12287 & 16) != 0 ? editorDraftDraft.asset : null, (12287 & 32) != 0 ? editorDraftDraft.fontChoices : listFrozen, (12287 & 64) != 0 ? editorDraftDraft.saved : false, (12287 & 128) != 0 ? editorDraftDraft.desktopExtensions : mapUnmodifiableMap, (12287 & 256) != 0 ? editorDraftDraft.writingEffects : null, (12287 & 512) != 0 ? editorDraftDraft.baselineOverrides : null, (12287 & 1024) != 0 ? editorDraftDraft.fondant : null, (12287 & 2048) != 0 ? editorDraftDraft.grid : null, (12287 & 4096) != 0 ? editorDraftDraft.note : null, (12287 & 8192) != 0 ? editorDraftDraft.lesson : null);
                DefaultConstructorMarker defaultConstructorMarker = null;
                PathDocument pathDocumentLayout$default = WritingEngine.layout$default(engine, editorDraftCopy, null, 2, null);
                TrialWritePolicy.INSTANCE.validate(pathDocumentLayout$default);
                List<WritingPage> pages = pathDocumentLayout$default.getPages();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(pages, 10));
                for (WritingPage writingPage : pages) {
                    List listFrozen2 = Prepared.INSTANCE.frozen(writingPage.getLines());
                    Companion companion = Prepared.INSTANCE;
                    List<PenStroke> strokes = writingPage.getStrokes();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(strokes, 10));
                    for (PenStroke penStroke : strokes) {
                        arrayList2.add(PenStroke.copy$default(penStroke, Prepared.INSTANCE.frozen(penStroke.getPoints()), null, null, 0, 14, null));
                    }
                    arrayList.add(WritingPage.copy$default(writingPage, listFrozen2, companion.frozen(arrayList2), Prepared.INSTANCE.frozen(writingPage.getGlyphs()), null, null, null, null, 0, null, 504, null));
                }
                return new Prepared(editorDraftCopy, PathDocument.copy$default(pathDocumentLayout$default, frozen(arrayList), null, null, 0, frozen(pathDocumentLayout$default.getWarnings()), 0.0f, 0.0f, 0.0f, 0.0f, null, null, 2030, null), defaultConstructorMarker);
            }

            private final <T> List<T> frozen(List<? extends T> values) {
                List<T> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(values));
                Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(...)");
                return listUnmodifiableList;
            }
        }

        private Prepared(EditorDraft editorDraft, PathDocument pathDocument) {
            this.draft = editorDraft;
            this.document = pathDocument;
        }

        public final PathDocument getDocument() {
            return this.document;
        }

        public final EditorDraft getDraft() {
            return this.draft;
        }
    }

    public final void validate(PathDocument document) {
        Intrinsics.checkNotNullParameter(document, "document");
        if (!Intrinsics.areEqual(document.getSourceTextSha256(), textSha256)) {
            throw new IllegalArgumentException("试写轨迹不是固定试写内容".toString());
        }
        if (document.getPages().size() != 1) {
            throw new IllegalArgumentException("当前排版无法在一页内完整试写固定内容，请调整页面参数".toString());
        }
        if (document.getMissingCharacters().length() != 0) {
            throw new IllegalArgumentException("固定试写内容存在缺字，不能输出".toString());
        }
        if (!document.getWarnings().isEmpty()) {
            throw new IllegalArgumentException("试写预览存在未处理警告".toString());
        }
        if (((WritingPage) CollectionsKt.single((List) document.getPages())).getStrokes().isEmpty()) {
            throw new IllegalArgumentException("当前字体或排版无法生成试写轨迹".toString());
        }
        if (Intrinsics.areEqual(CollectionsKt.joinToString$default(((WritingPage) CollectionsKt.single((List) document.getPages())).getGlyphs(), "", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.writing.TrialWritePolicy$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TrialWritePolicy.validate$lambda$6((GlyphPlacement) obj);
            }
        }, 30, null), TEXT)) {
            List<GlyphPlacement> glyphs = ((WritingPage) CollectionsKt.single((List) document.getPages())).getGlyphs();
            if ((glyphs instanceof Collection) && glyphs.isEmpty()) {
                return;
            }
            Iterator<T> it = glyphs.iterator();
            while (it.hasNext()) {
                if (((GlyphPlacement) it.next()).getStrokeCount() > 0) {
                }
            }
            return;
        }
        throw new IllegalArgumentException("当前字体或排版未生成完整试写内容".toString());
    }

    static final CharSequence validate$lambda$6(GlyphPlacement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    public final String sourceHash(String text) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(text, "text");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.xie.workbench.writing.TrialWritePolicy$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TrialWritePolicy.sourceHash$lambda$9(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    static final CharSequence sourceHash$lambda$9(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
