package com.example.xie.workbench.fonts;

import android.util.AtomicFile;
import com.example.xie.workbench.BundledFontCatalog;
import com.example.xie.workbench.FontManager;
import com.example.xie.workbench.writing.PenStroke;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.p010io.FilesKt;
import kotlin.p010io.TextStreamsKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FontProjects.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m444d2 = {"Lcom/example/xie/workbench/fonts/FontProjectStore;", "", "directory", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "atomic", "Landroid/util/AtomicFile;", "load", "Lcom/example/xie/workbench/fonts/FontProjectStore$Saved;", "save", "", "saved", "Saved", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class FontProjectStore {
    public static final int $stable = 8;
    private final AtomicFile atomic;
    private final File directory;

    public FontProjectStore(File directory) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        this.directory = directory;
        this.atomic = new AtomicFile(new File(directory, "projects.json"));
    }

    /* JADX INFO: compiled from: FontProjects.kt */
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

        /* JADX INFO: renamed from: component2, reason: from getter */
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

    /* JADX WARN: Code duplicated, block: B:37:0x015d  */
    /* JADX WARN: Code duplicated, block: B:74:0x032b  */
    public final Saved load() throws JSONException, IOException {
        Object objM8696constructorimpl;
        Map<Character, List<PenStroke>> mapEmptyMap;
        JSONArray jSONArray;
        JSONObject jSONObject;
        Iterator<Integer> it;
        String str;
        AiInputSamples aiInputSamples;
        boolean z;
        String str2 = "keys(...)";
        if (!this.atomic.getBaseFile().exists()) {
            if (!new File(this.atomic.getBaseFile().getPath() + ".bak").exists()) {
                return new Saved(CollectionsKt.listOf(new GlyphProject("formula-default", "我的字形 1", true, null, null, null, null, null, null, null, null, null, null, null, null, false, 65528, null)), "formula-default");
            }
        }
        FileInputStream fileInputStreamOpenRead = this.atomic.openRead();
        Intrinsics.checkNotNullExpressionValue(fileInputStreamOpenRead, "openRead(...)");
        Reader inputStreamReader = new InputStreamReader(fileInputStreamOpenRead, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            String str3 = null;
            CloseableKt.closeFinally(bufferedReader, null);
            if (text.length() > 33554432) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            JSONObject jSONObject2 = new JSONObject(text);
            JSONArray jSONArray2 = jSONObject2.getJSONArray("projects");
            try {
                Result.Companion companion = Result.INSTANCE;
                FontProjectStore fontProjectStore = this;
                Iterator<String> itKeys = new JSONObject(FilesKt.readText$default(new File(this.directory, "components.json"), null, 1, null)).keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                objM8696constructorimpl = Result.m8696constructorimpl(SequencesKt.toSet(SequencesKt.asSequence(itKeys)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            Set setEmptySet = SetsKt.emptySet();
            if (Result.m8702isFailureimpl(objM8696constructorimpl)) {
                objM8696constructorimpl = setEmptySet;
            }
            Set set = (Set) objM8696constructorimpl;
            boolean z2 = false;
            IntRange intRangeUntil = RangesKt.until(0, jSONArray2.length());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it2 = intRangeUntil.iterator();
            while (it2.hasNext()) {
                JSONObject jSONObject3 = jSONArray2.getJSONObject(((IntIterator) it2).nextInt());
                JSONObject jSONObject4 = jSONObject3.getJSONObject("glyphs");
                JSONObject jSONObject5 = jSONObject3.getJSONObject("roots");
                Map<Character, List<PenStroke>> mapDecodeMap = GlyphJson.INSTANCE.decodeMap(jSONObject4);
                String strOptString = jSONObject3.optString("libraryName");
                Intrinsics.checkNotNull(strOptString);
                if (StringsKt.isBlank(strOptString)) {
                    strOptString = str3;
                }
                if (!jSONObject3.optBoolean("fontBacked") || strOptString == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    FontManager fontManager = FontManager.INSTANCE;
                    Intrinsics.checkNotNull(strOptString);
                    if (fontManager.entry(strOptString) != null) {
                        mapEmptyMap = FontManager.INSTANCE.recordedGlyphs(strOptString);
                    } else {
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                }
                JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("aiInputs");
                if (jSONObjectOptJSONObject == null) {
                    Map mapPlus = MapsKt.plus(mapEmptyMap, mapDecodeMap);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : mapPlus.entrySet()) {
                        char cCharValue = ((Character) entry.getKey()).charValue();
                        JSONArray jSONArray3 = jSONArray2;
                        String strOptString2 = jSONObject3.optString("generated");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        Iterator<Integer> it3 = it2;
                        JSONObject jSONObject6 = jSONObject2;
                        String str4 = strOptString;
                        if (!StringsKt.contains$default((CharSequence) strOptString2, cCharValue, false, 2, (Object) null)) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                        z2 = false;
                        strOptString = str4;
                        jSONObject2 = jSONObject6;
                        jSONArray2 = jSONArray3;
                        it2 = it3;
                    }
                    jSONArray = jSONArray2;
                    jSONObject = jSONObject2;
                    it = it2;
                    str = strOptString;
                    aiInputSamples = new AiInputSamples(null, null, null, linkedHashMap, 7, null);
                } else {
                    jSONArray = jSONArray2;
                    jSONObject = jSONObject2;
                    it = it2;
                    str = strOptString;
                    Map<Character, List<PenStroke>> mapDecodeMap2 = GlyphJson.INSTANCE.decodeMap(jSONObjectOptJSONObject.optJSONObject("scan"));
                    Map<Character, List<PenStroke>> mapDecodeMap3 = GlyphJson.INSTANCE.decodeMap(jSONObjectOptJSONObject.optJSONObject("template"));
                    String strOptString3 = jSONObjectOptJSONObject.optString("templateReview");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    aiInputSamples = new AiInputSamples(mapDecodeMap2, mapDecodeMap3, StringsKt.toSet(strOptString3), GlyphJson.INSTANCE.decodeMap(jSONObjectOptJSONObject.optJSONObject("legacy")));
                }
                String string = jSONObject3.getString("id");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = jSONObject3.getString("name");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                boolean z3 = jSONObject3.getBoolean("formula");
                String strOptString4 = jSONObject3.optString("author");
                Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                String strOptString5 = jSONObject3.optString("entryType", "中文6900字库");
                Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                BundledFontCatalog bundledFontCatalog = BundledFontCatalog.INSTANCE;
                String strOptString6 = jSONObject3.optString("formulaFont");
                Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                String strMigrateName = bundledFontCatalog.migrateName(strOptString6);
                Map mapPlus2 = MapsKt.plus(mapEmptyMap, mapDecodeMap);
                Iterator<String> itKeys2 = jSONObject5.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, str2);
                Sequence<String> sequenceAsSequence = SequencesKt.asSequence(itKeys2);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (String str5 : sequenceAsSequence) {
                    String str6 = str2;
                    Pair pairM451to = TuplesKt.m451to(str5, jSONObject5.getString(str5));
                    linkedHashMap2.put(pairM451to.getFirst(), pairM451to.getSecond());
                    str2 = str6;
                }
                String str7 = str2;
                String strOptString7 = jSONObject3.optString("generated");
                Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                Set<Character> set2 = StringsKt.toSet(strOptString7);
                Map<Character, List<PenStroke>> mapDecodeMap4 = GlyphJson.INSTANCE.decodeMap(jSONObject3.optJSONObject("matchingOnly"));
                Set<Character> setKeySet = str != null ? mapDecodeMap.keySet() : SetsKt.emptySet();
                String strOptString8 = jSONObject3.optString("downloadPassword");
                Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                String strOptString9 = jSONObject3.optString("photoReview");
                Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
                Set<Character> set3 = StringsKt.toSet(strOptString9);
                if (jSONObject3.getBoolean("formula")) {
                    z = false;
                } else {
                    if (aiInputSamples.getScan().isEmpty() && aiInputSamples.getTemplate().isEmpty()) {
                        String strOptString10 = jSONObject3.optString("generated");
                        Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
                        if (strOptString10.length() <= 0) {
                            JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("matchingOnly");
                            if ((jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.length() : 0) <= 0 && !set.contains(jSONObject3.getString("id"))) {
                                z = false;
                            }
                        }
                    }
                    z = true;
                }
                arrayList.add(new GlyphProject(string, string2, z3, strOptString4, strOptString5, str, strMigrateName, mapPlus2, linkedHashMap2, set2, mapDecodeMap4, setKeySet, strOptString8, set3, aiInputSamples, jSONObject3.optBoolean("ai", z)));
                jSONObject2 = jSONObject;
                jSONArray2 = jSONArray;
                it2 = it;
                str2 = str7;
                str3 = null;
                z2 = false;
            }
            JSONObject jSONObject7 = jSONObject2;
            ArrayList arrayList2 = arrayList;
            ArrayList<GlyphProject> arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((GlyphProject) it4.next()).getId());
            }
            if (CollectionsKt.distinct(arrayList4).size() != arrayList2.size()) {
                throw new IllegalArgumentException("字体方案记录损坏".toString());
            }
            String string3 = jSONObject7.getString("activeFormula");
            Intrinsics.checkNotNull(string3);
            if (string3.length() == 0) {
                if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                    Iterator it5 = arrayList3.iterator();
                    while (it5.hasNext()) {
                        if (((GlyphProject) it5.next()).getFormula()) {
                            throw new IllegalArgumentException("字体方案记录损坏".toString());
                        }
                    }
                }
                return new Saved(arrayList2, string3);
            }
            if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                for (GlyphProject glyphProject : arrayList3) {
                    if (Intrinsics.areEqual(glyphProject.getId(), string3) && glyphProject.getFormula()) {
                        return new Saved(arrayList2, string3);
                    }
                }
            }
            throw new IllegalArgumentException("字体方案记录损坏".toString());
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(bufferedReader, th2);
                throw th3;
            }
        }
    }

    public final void save(Saved saved) {
        Intrinsics.checkNotNullParameter(saved, "saved");
        JSONObject jSONObjectPut = new JSONObject().put("activeFormula", saved.getActiveFormula());
        JSONArray jSONArray = new JSONArray();
        for (GlyphProject glyphProject : saved.getProjects()) {
            JSONObject jSONObjectPut2 = new JSONObject().put("id", glyphProject.getId()).put("name", glyphProject.getName()).put("formula", glyphProject.getFormula()).put("author", glyphProject.getAuthor()).put("entryType", glyphProject.getEntryType());
            String libraryName = glyphProject.getLibraryName();
            if (libraryName == null) {
                libraryName = "";
            }
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("libraryName", libraryName).put("formulaFont", glyphProject.getFormulaFont()).put("ai", glyphProject.getAi()).put("downloadPassword", glyphProject.getDownloadPassword()).put("photoReview", CollectionsKt.joinToString$default(glyphProject.getPhotoReview(), "", null, null, 0, null, null, 62, null)).put("aiInputs", new JSONObject().put("scan", GlyphJson.INSTANCE.encodeMap(glyphProject.getAiInputs().getScan())).put("template", GlyphJson.INSTANCE.encodeMap(glyphProject.getAiInputs().getTemplate())).put("templateReview", CollectionsKt.joinToString$default(glyphProject.getAiInputs().getTemplateReview(), "", null, null, 0, null, null, 62, null)).put("legacy", GlyphJson.INSTANCE.encodeMap(glyphProject.getAiInputs().getLegacy()))).put("fontBacked", (glyphProject.getLibraryName() == null || glyphProject.getFormula()) ? false : true);
            JSONObject jSONObject = new JSONObject();
            Map<Character, List<PenStroke>> glyphs = glyphProject.getGlyphs();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Character, List<PenStroke>> entry : glyphs.entrySet()) {
                char cCharValue = entry.getKey().charValue();
                if (glyphProject.getLibraryName() == null || glyphProject.getFormula() || glyphProject.getUnsavedGlyphs().contains(Character.valueOf(cCharValue))) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                jSONObject.put(String.valueOf(((Character) entry2.getKey()).charValue()), GlyphJson.INSTANCE.encode((List) entry2.getValue()));
            }
            Unit unit = Unit.INSTANCE;
            jSONArray.put(jSONObjectPut3.put("glyphs", jSONObject).put("roots", new JSONObject(glyphProject.getRoots())).put("generated", CollectionsKt.joinToString$default(glyphProject.getGenerated(), "", null, null, 0, null, null, 62, null)).put("matchingOnly", GlyphJson.INSTANCE.encodeMap(glyphProject.getMatchingOnly())));
        }
        Unit unit2 = Unit.INSTANCE;
        JSONObject jSONObjectPut4 = jSONObjectPut.put("projects", jSONArray);
        File parentFile = this.atomic.getBaseFile().getParentFile();
        Intrinsics.checkNotNull(parentFile);
        parentFile.mkdirs();
        FileOutputStream fileOutputStreamStartWrite = this.atomic.startWrite();
        try {
            String string = jSONObjectPut4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            fileOutputStreamStartWrite.write(bytes);
            this.atomic.finishWrite(fileOutputStreamStartWrite);
        } catch (Exception e) {
            this.atomic.failWrite(fileOutputStreamStartWrite);
            throw e;
        }
    }
}
