package com.example.xie.workbench;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;

/* JADX INFO: compiled from: PdfHeader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m444d2 = {"hasPdfHeader", "", "Ljava/io/File;", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class PdfHeaderKt {
    public static final boolean hasPdfHeader(File file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "<this>");
        InputStream fileInputStream = new FileInputStream(file);
        BufferedInputStream bufferedInputStream = fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192);
        try {
            BufferedInputStream bufferedInputStream2 = bufferedInputStream;
            boolean z = false;
            for (int i = 0; i < str.length(); i++) {
                if (bufferedInputStream2.read() != str.charAt(i)) {
                    CloseableKt.closeFinally(bufferedInputStream, null);
                    return z;
                }
            }
            z = true;
            CloseableKt.closeFinally(bufferedInputStream, null);
            return z;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedInputStream, th);
                throw th2;
            }
        }
    }
}
