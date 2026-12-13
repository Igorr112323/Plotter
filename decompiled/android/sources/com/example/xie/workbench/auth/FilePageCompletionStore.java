package com.example.xie.workbench.auth;

import android.util.AtomicFile;
import androidx.autofill.HintConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: PageCompletionStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\u0016\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0016J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m444d2 = {"Lcom/example/xie/workbench/auth/FilePageCompletionStore;", "Lcom/example/xie/workbench/auth/PageCompletionStore;", "directory", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "file", "Landroid/util/AtomicFile;", "list", "", "Lcom/example/xie/workbench/auth/PageCompletion;", "save", "", "items", "add", "value", "remove", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class FilePageCompletionStore implements PageCompletionStore {
    public static final int $stable = 8;
    private final AtomicFile file;

    public FilePageCompletionStore(File directory) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        this.file = new AtomicFile(new File(directory, "page-completions-v2.json"));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00db  */
    /* JADX WARN: Code duplicated, block: B:25:0x00fb  */
    @Override // com.example.xie.workbench.auth.PageCompletionStore
    public synchronized List<PageCompletion> list() {
        String str;
        if (!this.file.getBaseFile().exists()) {
            return CollectionsKt.emptyList();
        }
        if (this.file.getBaseFile().length() > 1048576) {
            throw new IllegalArgumentException("待同步书写结果过多，请联网后重试".toString());
        }
        byte[] fully = this.file.readFully();
        Intrinsics.checkNotNullExpressionValue(fully, "readFully(...)");
        JSONArray jSONArray = new JSONArray(new String(fully, Charsets.UTF_8));
        IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            JSONObject jSONObject = jSONArray.getJSONObject(((IntIterator) it).nextInt());
            String string = jSONObject.getString("server");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = jSONObject.getString("pin");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = jSONObject.getString(HintConstants.AUTOFILL_HINT_USERNAME);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = jSONObject.getString("device");
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            String string5 = jSONObject.getString("jobId");
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            String string6 = jSONObject.getString("programSha256");
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            String string7 = jSONObject.getString("outcome");
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            int i = jSONObject.getInt("acknowledged");
            String strOptString = jSONObject.optString("taskDeviceRecordId");
            if (jSONObject.isNull("taskDeviceRecordId")) {
                strOptString = null;
            } else {
                Intrinsics.checkNotNull(strOptString);
                if (StringsKt.isBlank(strOptString)) {
                    strOptString = null;
                }
            }
            String strOptString2 = jSONObject.optString("taskReportToken");
            if (jSONObject.isNull("taskReportToken")) {
                str = null;
            } else {
                Intrinsics.checkNotNull(strOptString2);
                if (StringsKt.isBlank(strOptString2)) {
                    str = null;
                } else {
                    str = strOptString2;
                }
            }
            arrayList.add(new PageCompletion(string, string2, string3, string4, string5, string6, string7, i, strOptString, str));
        }
        return arrayList;
    }

    private final void save(List<PageCompletion> items) throws Exception {
        List<PageCompletion> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PageCompletion) it.next()).json());
        }
        String string = new JSONArray((Collection) arrayList).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        if (bytes.length > 1048576) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        File parentFile = this.file.getBaseFile().getParentFile();
        Intrinsics.checkNotNull(parentFile);
        parentFile.mkdirs();
        FileOutputStream fileOutputStreamStartWrite = this.file.startWrite();
        try {
            fileOutputStreamStartWrite.write(bytes);
            fileOutputStreamStartWrite.getFD().sync();
            this.file.finishWrite(fileOutputStreamStartWrite);
        } catch (Exception e) {
            this.file.failWrite(fileOutputStreamStartWrite);
            throw e;
        }
    }

    @Override // com.example.xie.workbench.auth.PageCompletionStore
    public synchronized void add(PageCompletion value) {
        Intrinsics.checkNotNullParameter(value, "value");
        save(CollectionsKt.distinct(CollectionsKt.plus((Collection<? extends PageCompletion>) list(), value)));
    }

    @Override // com.example.xie.workbench.auth.PageCompletionStore
    public synchronized void remove(PageCompletion value) {
        Intrinsics.checkNotNullParameter(value, "value");
        save(CollectionsKt.minus(list(), value));
    }
}
