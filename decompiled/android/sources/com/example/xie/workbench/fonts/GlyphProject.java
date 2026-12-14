package com.example.xie.workbench.fonts;

import com.example.xie.workbench.writing.PenStroke;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FontProjects.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bç\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0012\u0012\u001a\b\u0002\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0012\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0006HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u001b\u00108\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\fHÆ\u0003J\u0015\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\r0\u0012HÆ\u0003J\u001b\u0010;\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\fHÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\r0\u0012HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\r0\u0012HÆ\u0003J\t\u0010?\u001a\u00020\u0018HÆ\u0003J\t\u0010@\u001a\u00020\u0006HÆ\u0003Jí\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u00122\u001a\b\u0002\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00032\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0006HÆ\u0001J\u0013\u0010B\u001a\u00020\u00062\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020EHÖ\u0001J\t\u0010F\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR#\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0012¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R#\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u0012¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0012¢\u0006\b\n\u0000\u001a\u0004\b-\u0010)R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0019\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b0\u0010 ¨\u0006G"}, m444d2 = {"Lcom/example/xie/workbench/fonts/GlyphProject;", "", "id", "", "name", "formula", "", "author", "entryType", "libraryName", "formulaFont", "glyphs", "", "", "", "Lcom/example/xie/workbench/writing/PenStroke;", "roots", "generated", "", "matchingOnly", "unsavedGlyphs", "downloadPassword", "photoReview", "aiInputs", "Lcom/example/xie/workbench/fonts/AiInputSamples;", "ai", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Set;Ljava/util/Map;Ljava/util/Set;Ljava/lang/String;Ljava/util/Set;Lcom/example/xie/workbench/fonts/AiInputSamples;Z)V", "getId", "()Ljava/lang/String;", "getName", "getFormula", "()Z", "getAuthor", "getEntryType", "getLibraryName", "getFormulaFont", "getGlyphs", "()Ljava/util/Map;", "getRoots", "getGenerated", "()Ljava/util/Set;", "getMatchingOnly", "getUnsavedGlyphs", "getDownloadPassword", "getPhotoReview", "getAiInputs", "()Lcom/example/xie/workbench/fonts/AiInputSamples;", "getAi", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class GlyphProject {
    public static final int $stable = 8;
    private final boolean ai;
    private final AiInputSamples aiInputs;
    private final String author;
    private final String downloadPassword;
    private final String entryType;
    private final boolean formula;
    private final String formulaFont;
    private final Set<Character> generated;
    private final Map<Character, List<PenStroke>> glyphs;
    private final String id;
    private final String libraryName;
    private final Map<Character, List<PenStroke>> matchingOnly;
    private final String name;
    private final Set<Character> photoReview;
    private final Map<String, String> roots;
    private final Set<Character> unsavedGlyphs;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GlyphProject copy$default(GlyphProject glyphProject, String str, String str2, boolean z, String str3, String str4, String str5, String str6, Map map, Map map2, Set set, Map map3, Set set2, String str7, Set set3, AiInputSamples aiInputSamples, boolean z2, int i, Object obj) {
        String str8 = (i & 1) != 0 ? glyphProject.id : str;
        return glyphProject.copy(str8, (i & 2) != 0 ? glyphProject.name : str2, (i & 4) != 0 ? glyphProject.formula : z, (i & 8) != 0 ? glyphProject.author : str3, (i & 16) != 0 ? glyphProject.entryType : str4, (i & 32) != 0 ? glyphProject.libraryName : str5, (i & 64) != 0 ? glyphProject.formulaFont : str6, (i & 128) != 0 ? glyphProject.glyphs : map, (i & 256) != 0 ? glyphProject.roots : map2, (i & 512) != 0 ? glyphProject.generated : set, (i & 1024) != 0 ? glyphProject.matchingOnly : map3, (i & 2048) != 0 ? glyphProject.unsavedGlyphs : set2, (i & 4096) != 0 ? glyphProject.downloadPassword : str7, (i & 8192) != 0 ? glyphProject.photoReview : set3, (i & 16384) != 0 ? glyphProject.aiInputs : aiInputSamples, (i & 32768) != 0 ? glyphProject.ai : z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final Set<Character> component10() {
        return this.generated;
    }

    public final Map<Character, List<PenStroke>> component11() {
        return this.matchingOnly;
    }

    public final Set<Character> component12() {
        return this.unsavedGlyphs;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getDownloadPassword() {
        return this.downloadPassword;
    }

    public final Set<Character> component14() {
        return this.photoReview;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final AiInputSamples getAiInputs() {
        return this.aiInputs;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getAi() {
        return this.ai;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getFormula() {
        return this.formula;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEntryType() {
        return this.entryType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLibraryName() {
        return this.libraryName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFormulaFont() {
        return this.formulaFont;
    }

    public final Map<Character, List<PenStroke>> component8() {
        return this.glyphs;
    }

    public final Map<String, String> component9() {
        return this.roots;
    }

    public final GlyphProject copy(String id, String name, boolean formula, String author, String entryType, String libraryName, String formulaFont, Map<Character, ? extends List<PenStroke>> glyphs, Map<String, String> roots, Set<Character> generated, Map<Character, ? extends List<PenStroke>> matchingOnly, Set<Character> unsavedGlyphs, String downloadPassword, Set<Character> photoReview, AiInputSamples aiInputs, boolean ai) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(formulaFont, "formulaFont");
        Intrinsics.checkNotNullParameter(glyphs, "glyphs");
        Intrinsics.checkNotNullParameter(roots, "roots");
        Intrinsics.checkNotNullParameter(generated, "generated");
        Intrinsics.checkNotNullParameter(matchingOnly, "matchingOnly");
        Intrinsics.checkNotNullParameter(unsavedGlyphs, "unsavedGlyphs");
        Intrinsics.checkNotNullParameter(downloadPassword, "downloadPassword");
        Intrinsics.checkNotNullParameter(photoReview, "photoReview");
        Intrinsics.checkNotNullParameter(aiInputs, "aiInputs");
        return new GlyphProject(id, name, formula, author, entryType, libraryName, formulaFont, glyphs, roots, generated, matchingOnly, unsavedGlyphs, downloadPassword, photoReview, aiInputs, ai);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlyphProject)) {
            return false;
        }
        GlyphProject glyphProject = (GlyphProject) other;
        return Intrinsics.areEqual(this.id, glyphProject.id) && Intrinsics.areEqual(this.name, glyphProject.name) && this.formula == glyphProject.formula && Intrinsics.areEqual(this.author, glyphProject.author) && Intrinsics.areEqual(this.entryType, glyphProject.entryType) && Intrinsics.areEqual(this.libraryName, glyphProject.libraryName) && Intrinsics.areEqual(this.formulaFont, glyphProject.formulaFont) && Intrinsics.areEqual(this.glyphs, glyphProject.glyphs) && Intrinsics.areEqual(this.roots, glyphProject.roots) && Intrinsics.areEqual(this.generated, glyphProject.generated) && Intrinsics.areEqual(this.matchingOnly, glyphProject.matchingOnly) && Intrinsics.areEqual(this.unsavedGlyphs, glyphProject.unsavedGlyphs) && Intrinsics.areEqual(this.downloadPassword, glyphProject.downloadPassword) && Intrinsics.areEqual(this.photoReview, glyphProject.photoReview) && Intrinsics.areEqual(this.aiInputs, glyphProject.aiInputs) && this.ai == glyphProject.ai;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.formula)) * 31) + this.author.hashCode()) * 31) + this.entryType.hashCode()) * 31;
        String str = this.libraryName;
        return ((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.formulaFont.hashCode()) * 31) + this.glyphs.hashCode()) * 31) + this.roots.hashCode()) * 31) + this.generated.hashCode()) * 31) + this.matchingOnly.hashCode()) * 31) + this.unsavedGlyphs.hashCode()) * 31) + this.downloadPassword.hashCode()) * 31) + this.photoReview.hashCode()) * 31) + this.aiInputs.hashCode()) * 31) + Boolean.hashCode(this.ai);
    }

    public String toString() {
        return "GlyphProject(id=" + this.id + ", name=" + this.name + ", formula=" + this.formula + ", author=" + this.author + ", entryType=" + this.entryType + ", libraryName=" + this.libraryName + ", formulaFont=" + this.formulaFont + ", glyphs=" + this.glyphs + ", roots=" + this.roots + ", generated=" + this.generated + ", matchingOnly=" + this.matchingOnly + ", unsavedGlyphs=" + this.unsavedGlyphs + ", downloadPassword=" + this.downloadPassword + ", photoReview=" + this.photoReview + ", aiInputs=" + this.aiInputs + ", ai=" + this.ai + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GlyphProject(String id, String name, boolean z, String author, String entryType, String str, String formulaFont, Map<Character, ? extends List<PenStroke>> glyphs, Map<String, String> roots, Set<Character> generated, Map<Character, ? extends List<PenStroke>> matchingOnly, Set<Character> unsavedGlyphs, String downloadPassword, Set<Character> photoReview, AiInputSamples aiInputs, boolean z2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(formulaFont, "formulaFont");
        Intrinsics.checkNotNullParameter(glyphs, "glyphs");
        Intrinsics.checkNotNullParameter(roots, "roots");
        Intrinsics.checkNotNullParameter(generated, "generated");
        Intrinsics.checkNotNullParameter(matchingOnly, "matchingOnly");
        Intrinsics.checkNotNullParameter(unsavedGlyphs, "unsavedGlyphs");
        Intrinsics.checkNotNullParameter(downloadPassword, "downloadPassword");
        Intrinsics.checkNotNullParameter(photoReview, "photoReview");
        Intrinsics.checkNotNullParameter(aiInputs, "aiInputs");
        this.id = id;
        this.name = name;
        this.formula = z;
        this.author = author;
        this.entryType = entryType;
        this.libraryName = str;
        this.formulaFont = formulaFont;
        this.glyphs = glyphs;
        this.roots = roots;
        this.generated = generated;
        this.matchingOnly = matchingOnly;
        this.unsavedGlyphs = unsavedGlyphs;
        this.downloadPassword = downloadPassword;
        this.photoReview = photoReview;
        this.aiInputs = aiInputs;
        this.ai = z2;
    }

    public /* synthetic */ GlyphProject(String str, String str2, boolean z, String str3, String str4, String str5, String str6, Map map, Map map2, Set set, Map map3, Set set2, String str7, Set set3, AiInputSamples aiInputSamples, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "中文6900字库" : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? "" : str6, (i & 128) != 0 ? MapsKt.emptyMap() : map, (i & 256) != 0 ? MapsKt.emptyMap() : map2, (i & 512) != 0 ? SetsKt.emptySet() : set, (i & 1024) != 0 ? MapsKt.emptyMap() : map3, (i & 2048) != 0 ? SetsKt.emptySet() : set2, (i & 4096) != 0 ? "" : str7, (i & 8192) != 0 ? SetsKt.emptySet() : set3, (i & 16384) != 0 ? new AiInputSamples(null, null, null, null, 15, null) : aiInputSamples, (i & 32768) != 0 ? false : z2);
    }

    public final String getAuthor() {
        return this.author;
    }

    public final String getEntryType() {
        return this.entryType;
    }

    public final boolean getFormula() {
        return this.formula;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getFormulaFont() {
        return this.formulaFont;
    }

    public final Set<Character> getGenerated() {
        return this.generated;
    }

    public final Map<Character, List<PenStroke>> getGlyphs() {
        return this.glyphs;
    }

    public final String getLibraryName() {
        return this.libraryName;
    }

    public final Map<String, String> getRoots() {
        return this.roots;
    }

    public final String getDownloadPassword() {
        return this.downloadPassword;
    }

    public final Map<Character, List<PenStroke>> getMatchingOnly() {
        return this.matchingOnly;
    }

    public final Set<Character> getPhotoReview() {
        return this.photoReview;
    }

    public final Set<Character> getUnsavedGlyphs() {
        return this.unsavedGlyphs;
    }

    public final boolean getAi() {
        return this.ai;
    }

    public final AiInputSamples getAiInputs() {
        return this.aiInputs;
    }
}
