package com.example.xie.workbench.fonts;

import android.util.AtomicFile;
import com.example.xie.workbench.writing.PenStroke;
import java.io.File;
import java.io.FileOutputStream;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: FontProjects.kt */
@Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m444d2 = {"Lcom/example/xie/workbench/fonts/FontProjectStore;", "", "directory", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "atomic", "Landroid/util/AtomicFile;", "load", "Lcom/example/xie/workbench/fonts/FontProjectStore$Saved;", "save", "", "saved", "Saved", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class FontProjectStore {
    public static final int $stable = 8;
    private final AtomicFile atomic;
    private final File directory;

    public FontProjectStore(File directory) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        this.directory = directory;
        this.atomic = new AtomicFile(new File(directory, "projects.json"));
    }

    /* compiled from: FontProjects.kt */
    @Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m444d2 = {"Lcom/example/xie/workbench/fonts/FontProjectStore$Saved;", "", "projects", "", "Lcom/example/xie/workbench/fonts/GlyphProject;", "activeFormula", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getProjects", "()Ljava/util/List;", "getActiveFormula", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Saved {
        public static final int $stable = 8;
        private final String activeFormula;
        private final List<GlyphProject> projects;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Saved copy$default(Saved saved, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = saved.projects;
            }
            if ((i & 2) != 0) {
                str = saved.activeFormula;
            }
            return saved.copy(list, str);
        }

        public final List<GlyphProject> component1() {
            return this.projects;
        }

        /* renamed from: component2, reason: from getter */
        public final String getActiveFormula() {
            return this.activeFormula;
        }

        public final Saved copy(List<GlyphProject> projects, String activeFormula) {
            Intrinsics.checkNotNullParameter(projects, "projects");
            Intrinsics.checkNotNullParameter(activeFormula, "activeFormula");
            return new Saved(projects, activeFormula);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Saved)) {
                return false;
            }
            Saved saved = (Saved) other;
            return Intrinsics.areEqual(this.projects, saved.projects) && Intrinsics.areEqual(this.activeFormula, saved.activeFormula);
        }

        public int hashCode() {
            return (this.projects.hashCode() * 31) + this.activeFormula.hashCode();
        }

        public String toString() {
            return "Saved(projects=" + this.projects + ", activeFormula=" + this.activeFormula + ")";
        }

        public Saved(List<GlyphProject> projects, String activeFormula) {
            Intrinsics.checkNotNullParameter(projects, "projects");
            Intrinsics.checkNotNullParameter(activeFormula, "activeFormula");
            this.projects = projects;
            this.activeFormula = activeFormula;
        }

        public final String getActiveFormula() {
            return this.activeFormula;
        }

        public final List<GlyphProject> getProjects() {
            return this.projects;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0327, code lost:
    
        if (r0.contains(r10.getString("id")) == false) goto L74;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0289 A[LOOP:2: B:48:0x0283->B:50:0x0289, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.example.xie.workbench.fonts.FontProjectStore.Saved load() {
        /*
            Method dump skipped, instructions count: 1064
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontProjectStore.load():com.example.xie.workbench.fonts.FontProjectStore$Saved");
    }

    public final void save(Saved saved) {
        Intrinsics.checkNotNullParameter(saved, "saved");
        JSONObject put = new JSONObject().put("activeFormula", saved.getActiveFormula());
        JSONArray jSONArray = new JSONArray();
        for (GlyphProject glyphProject : saved.getProjects()) {
            JSONObject put2 = new JSONObject().put("id", glyphProject.getId()).put("name", glyphProject.getName()).put("formula", glyphProject.getFormula()).put("author", glyphProject.getAuthor()).put("entryType", glyphProject.getEntryType());
            String libraryName = glyphProject.getLibraryName();
            if (libraryName == null) {
                libraryName = "";
            }
            JSONObject put3 = put2.put("libraryName", libraryName).put("formulaFont", glyphProject.getFormulaFont()).put("ai", glyphProject.getAi()).put("downloadPassword", glyphProject.getDownloadPassword()).put("photoReview", CollectionsKt.joinToString$default(glyphProject.getPhotoReview(), "", null, null, 0, null, null, 62, null)).put("aiInputs", new JSONObject().put("scan", GlyphJson.INSTANCE.encodeMap(glyphProject.getAiInputs().getScan())).put("template", GlyphJson.INSTANCE.encodeMap(glyphProject.getAiInputs().getTemplate())).put("templateReview", CollectionsKt.joinToString$default(glyphProject.getAiInputs().getTemplateReview(), "", null, null, 0, null, null, 62, null)).put("legacy", GlyphJson.INSTANCE.encodeMap(glyphProject.getAiInputs().getLegacy()))).put("fontBacked", (glyphProject.getLibraryName() == null || glyphProject.getFormula()) ? false : true);
            JSONObject jSONObject = new JSONObject();
            Map<Character, List<PenStroke>> glyphs = glyphProject.getGlyphs();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Character, List<PenStroke>> entry : glyphs.entrySet()) {
                char charValue = entry.getKey().charValue();
                if (glyphProject.getLibraryName() == null || glyphProject.getFormula() || glyphProject.getUnsavedGlyphs().contains(Character.valueOf(charValue))) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                jSONObject.put(String.valueOf(((Character) entry2.getKey()).charValue()), GlyphJson.INSTANCE.encode((List) entry2.getValue()));
            }
            Unit unit = Unit.INSTANCE;
            jSONArray.put(put3.put("glyphs", jSONObject).put("roots", new JSONObject(glyphProject.getRoots())).put("generated", CollectionsKt.joinToString$default(glyphProject.getGenerated(), "", null, null, 0, null, null, 62, null)).put("matchingOnly", GlyphJson.INSTANCE.encodeMap(glyphProject.getMatchingOnly())));
        }
        Unit unit2 = Unit.INSTANCE;
        JSONObject put4 = put.put("projects", jSONArray);
        File parentFile = this.atomic.getBaseFile().getParentFile();
        Intrinsics.checkNotNull(parentFile);
        parentFile.mkdirs();
        FileOutputStream startWrite = this.atomic.startWrite();
        try {
            String jSONObject2 = put4.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
            byte[] bytes = jSONObject2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            startWrite.write(bytes);
            this.atomic.finishWrite(startWrite);
        } catch (Exception e) {
            this.atomic.failWrite(startWrite);
            throw e;
        }
    }
}
