package com.example.xie.workbench.localization;

import android.content.Context;
import android.util.AtomicFile;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.p010io.TextStreamsKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: UiLanguage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m444d2 = {"Lcom/example/xie/workbench/localization/DeviceLanguageStore;", "Lcom/example/xie/workbench/localization/LanguageStore;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "file", "Landroid/util/AtomicFile;", "load", "Lcom/example/xie/workbench/localization/UiLanguage;", "save", "", "language", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class DeviceLanguageStore implements LanguageStore {
    public static final int $stable = 8;
    private final AtomicFile file;

    public DeviceLanguageStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.file = new AtomicFile(new File(context.getFilesDir(), "preferences/ui-language"));
    }

    @Override // com.example.xie.workbench.localization.LanguageStore
    public UiLanguage load() throws IOException {
        if (!this.file.getBaseFile().exists()) {
            if (!new File(this.file.getBaseFile().getPath() + ".bak").exists()) {
                return UiLanguage.SimplifiedChinese;
            }
        }
        FileInputStream fileInputStreamOpenRead = this.file.openRead();
        Intrinsics.checkNotNullExpressionValue(fileInputStreamOpenRead, "openRead(...)");
        Reader inputStreamReader = new InputStreamReader(fileInputStreamOpenRead, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            UiLanguage uiLanguage = UiLanguage.INSTANCE.parse(TextStreamsKt.readText(bufferedReader));
            CloseableKt.closeFinally(bufferedReader, null);
            return uiLanguage;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    @Override // com.example.xie.workbench.localization.LanguageStore
    public void save(UiLanguage language) throws Exception {
        Intrinsics.checkNotNullParameter(language, "language");
        File parentFile = this.file.getBaseFile().getParentFile();
        Intrinsics.checkNotNull(parentFile);
        parentFile.mkdirs();
        FileOutputStream fileOutputStreamStartWrite = this.file.startWrite();
        try {
            byte[] bytes = language.getCode().getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            fileOutputStreamStartWrite.write(bytes);
            this.file.finishWrite(fileOutputStreamStartWrite);
        } catch (Exception e) {
            this.file.failWrite(fileOutputStreamStartWrite);
            throw e;
        }
    }
}
