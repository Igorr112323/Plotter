package com.example.xie.workbench.fonts;

import android.util.AtomicFile;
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
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.p010io.FilesKt;
import kotlin.p010io.TextStreamsKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AiGenerationHistory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0014\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\tJ(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0014\u0010\u0010\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m444d2 = {"Lcom/example/xie/workbench/fonts/AiGenerationHistory;", "", "directory", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "index", "Landroid/util/AtomicFile;", "load", "", "Lcom/example/xie/workbench/fonts/FontWorkspace$GeneratedStyle;", "save", "", "styles", "append", "previous", "removeFiles", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class AiGenerationHistory {
    public static final int $stable = 8;
    private final File directory;
    private final AtomicFile index;

    public AiGenerationHistory(File directory) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        this.directory = directory;
        this.index = new AtomicFile(new File(directory, "history.json"));
    }

    public final List<FontWorkspace.GeneratedStyle> load() throws JSONException, IOException {
        AiGenerationHistory aiGenerationHistory = this;
        if (!aiGenerationHistory.index.getBaseFile().exists()) {
            if (!new File(aiGenerationHistory.index.getBaseFile().getPath() + ".bak").exists()) {
                return CollectionsKt.emptyList();
            }
        }
        FileInputStream fileInputStreamOpenRead = aiGenerationHistory.index.openRead();
        Intrinsics.checkNotNullExpressionValue(fileInputStreamOpenRead, "openRead(...)");
        Reader inputStreamReader = new InputStreamReader(fileInputStreamOpenRead, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            JSONArray jSONArray = new JSONArray(text);
            IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject = jSONArray.getJSONObject(((IntIterator) it).nextInt());
                String string = jSONObject.getString("id");
                if (!Intrinsics.areEqual(UUID.fromString(string).toString(), string)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                String string2 = jSONObject.getString("name");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                File file = new File(aiGenerationHistory.directory, string + ".gfont");
                String string3 = jSONObject.getString("source");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                int i = jSONObject.getInt("count");
                String string4 = jSONObject.getString("missing");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String strOptString = jSONObject.optString("review");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                boolean z = jSONObject.getBoolean("saved");
                String string5 = jSONObject.getString("projectId");
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                String string6 = jSONObject.getString("projectName");
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                String string7 = jSONObject.getString("author");
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                String string8 = jSONObject.getString("entryType");
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                String string9 = jSONObject.getString("method");
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                AiCaptureMethod aiCaptureMethodValueOf = AiCaptureMethod.valueOf(string9);
                long j = jSONObject.getLong("createdAt");
                int i2 = jSONObject.getInt("batchSize");
                String string10 = jSONObject.getString("originals");
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                String strOptString2 = jSONObject.optString("savedFontId");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                arrayList.add(new FontWorkspace.GeneratedStyle(string2, file, string3, i, string4, strOptString, z, string, string5, string6, string7, string8, aiCaptureMethodValueOf, j, i2, string10, strOptString2));
                aiGenerationHistory = this;
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((FontWorkspace.GeneratedStyle) it2.next()).getId());
            }
            if (CollectionsKt.distinct(arrayList4).size() == arrayList2.size()) {
                return arrayList2;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    public final void save(List<FontWorkspace.GeneratedStyle> styles) {
        Intrinsics.checkNotNullParameter(styles, "styles");
        JSONArray jSONArray = new JSONArray();
        for (FontWorkspace.GeneratedStyle generatedStyle : styles) {
            jSONArray.put(new JSONObject().put("id", generatedStyle.getId()).put("name", generatedStyle.getName()).put("source", generatedStyle.getSource()).put("count", generatedStyle.getCount()).put("missing", generatedStyle.getMissing()).put("review", generatedStyle.getReview()).put("saved", generatedStyle.getSaved()).put("projectId", generatedStyle.getProjectId()).put("projectName", generatedStyle.getProjectName()).put("author", generatedStyle.getAuthor()).put("entryType", generatedStyle.getEntryType()).put("method", generatedStyle.getMethod().name()).put("createdAt", generatedStyle.getCreatedAt()).put("batchSize", generatedStyle.getBatchSize()).put("originals", generatedStyle.getOriginals()).put("savedFontId", generatedStyle.getSavedFontId()));
        }
        this.directory.mkdirs();
        FileOutputStream fileOutputStreamStartWrite = this.index.startWrite();
        try {
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            fileOutputStreamStartWrite.write(bytes);
            this.index.finishWrite(fileOutputStreamStartWrite);
        } catch (Exception e) {
            this.index.failWrite(fileOutputStreamStartWrite);
            throw e;
        }
    }

    public final List<FontWorkspace.GeneratedStyle> append(List<FontWorkspace.GeneratedStyle> styles, List<FontWorkspace.GeneratedStyle> previous) throws Exception {
        Intrinsics.checkNotNullParameter(styles, "styles");
        Intrinsics.checkNotNullParameter(previous, "previous");
        this.directory.mkdirs();
        List<FontWorkspace.GeneratedStyle> list = styles;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (FontWorkspace.GeneratedStyle generatedStyle : list) {
            arrayList.add(FontWorkspace.GeneratedStyle.copy$default(generatedStyle, null, new File(this.directory, generatedStyle.getId() + ".gfont"), null, 0, null, null, false, null, null, null, null, null, null, 0L, 0, null, null, 131069, null));
        }
        ArrayList arrayList2 = arrayList;
        try {
            for (Pair pair : CollectionsKt.zip(styles, arrayList2)) {
                FilesKt.copyTo$default(((FontWorkspace.GeneratedStyle) pair.component1()).getFile(), ((FontWorkspace.GeneratedStyle) pair.component2()).getFile(), false, 0, 6, null);
            }
            save(CollectionsKt.plus((Collection) arrayList2, (Iterable) previous));
            return CollectionsKt.plus((Collection) arrayList2, (Iterable) previous);
        } catch (Exception e) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((FontWorkspace.GeneratedStyle) it.next()).getFile().delete();
            }
            throw e;
        }
    }

    public final void removeFiles(List<FontWorkspace.GeneratedStyle> styles) {
        Intrinsics.checkNotNullParameter(styles, "styles");
        for (FontWorkspace.GeneratedStyle generatedStyle : styles) {
            if (!Intrinsics.areEqual(generatedStyle.getFile().getParentFile(), this.directory)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            generatedStyle.getFile().delete();
        }
    }
}
