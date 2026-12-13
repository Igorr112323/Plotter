package com.example.xie.workbench.auth;

import android.util.AtomicFile;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;

/* compiled from: PageCompletionStore.kt */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\u0016\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0016J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m444d2 = {"Lcom/example/xie/workbench/auth/FilePageCompletionStore;", "Lcom/example/xie/workbench/auth/PageCompletionStore;", "directory", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "file", "Landroid/util/AtomicFile;", "list", "", "Lcom/example/xie/workbench/auth/PageCompletion;", "save", "", "items", "add", "value", "remove", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class FilePageCompletionStore implements PageCompletionStore {
    public static final int $stable = 8;
    private final AtomicFile file;

    public FilePageCompletionStore(File directory) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        this.file = new AtomicFile(new File(directory, "page-completions-v2.json"));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ec A[Catch: all -> 0x0119, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000f, B:10:0x0015, B:12:0x0026, B:13:0x0059, B:15:0x005f, B:17:0x00ce, B:20:0x00dc, B:22:0x00ec, B:26:0x00fd, B:31:0x0108, B:34:0x010c, B:35:0x0118), top: B:3:0x0003 }] */
    @Override // com.example.xie.workbench.auth.PageCompletionStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.util.List<com.example.xie.workbench.auth.PageCompletion> list() {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.FilePageCompletionStore.list():java.util.List");
    }

    private final void save(List<PageCompletion> items) {
        List<PageCompletion> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PageCompletion) it.next()).json());
        }
        String jSONArray = new JSONArray((Collection) arrayList).toString();
        Intrinsics.checkNotNullExpressionValue(jSONArray, "toString(...)");
        byte[] bytes = jSONArray.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        if (bytes.length > 1048576) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        File parentFile = this.file.getBaseFile().getParentFile();
        Intrinsics.checkNotNull(parentFile);
        parentFile.mkdirs();
        FileOutputStream startWrite = this.file.startWrite();
        try {
            startWrite.write(bytes);
            startWrite.getFD().sync();
            this.file.finishWrite(startWrite);
        } catch (Exception e) {
            this.file.failWrite(startWrite);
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
