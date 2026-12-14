package com.example.xie.workbench.writing;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.pdf.PdfRenderer;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.p010io.CloseableKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: NoteBackground.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m444d2 = {"Lcom/example/xie/workbench/writing/NoteBackgroundLoader;", "", "<init>", "()V", "load", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class NoteBackgroundLoader {
    public static final int $stable = 0;
    public static final NoteBackgroundLoader INSTANCE = new NoteBackgroundLoader();

    private NoteBackgroundLoader() {
    }

    public final Bitmap load(Context context, Uri uri) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        File fileCreateTempFile = File.createTempFile("note-background-", ".tmp", context.getCacheDir());
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException("无法读取背景，请重新选择".toString());
            }
            InputStream inputStream = inputStreamOpenInputStream;
            try {
                InputStream inputStream2 = inputStream;
                Intrinsics.checkNotNull(fileCreateTempFile);
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    FileOutputStream fileOutputStream2 = fileOutputStream;
                    byte[] bArr = new byte[65536];
                    long j = 0;
                    while (true) {
                        int i = inputStream2.read(bArr);
                        if (i < 0) {
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(fileOutputStream, null);
                            Unit unit2 = Unit.INSTANCE;
                            CloseableKt.closeFinally(inputStream, null);
                            byte[] bArr2 = new byte[4];
                            FileInputStream fileInputStream = new FileInputStream(fileCreateTempFile);
                            try {
                                fileInputStream.read(bArr2);
                                CloseableKt.closeFinally(fileInputStream, null);
                                byte[] bytes = "%PDF".getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                if (!Arrays.equals(bArr2, bytes)) {
                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                    options.inJustDecodeBounds = true;
                                    BitmapFactory.decodeFile(fileCreateTempFile.getPath(), options);
                                    if (options.outWidth <= 0 || options.outHeight <= 0) {
                                        throw new IllegalArgumentException("请选择图片或 PDF".toString());
                                    }
                                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                                    options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                    while (Math.max(options.outWidth, options.outHeight) / RangesKt.coerceAtLeast(options2.inSampleSize, 1) > 2048) {
                                        options2.inSampleSize = RangesKt.coerceAtLeast(options2.inSampleSize, 1) * 2;
                                    }
                                    Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(fileCreateTempFile.getPath(), options2);
                                    if (bitmapDecodeFile == null) {
                                        throw new IllegalStateException("背景图片解码失败".toString());
                                    }
                                    fileCreateTempFile.delete();
                                    return bitmapDecodeFile;
                                }
                                PdfRenderer pdfRenderer = new PdfRenderer(ParcelFileDescriptor.open(fileCreateTempFile, 268435456));
                                try {
                                    PdfRenderer pdfRenderer2 = pdfRenderer;
                                    if (pdfRenderer2.getPageCount() <= 0) {
                                        throw new IllegalArgumentException("PDF 没有页面".toString());
                                    }
                                    PdfRenderer.Page pageOpenPage = pdfRenderer2.openPage(0);
                                    try {
                                        PdfRenderer.Page page = pageOpenPage;
                                        float fMax = 2048.0f / Math.max(page.getWidth(), page.getHeight());
                                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(1, MathKt.roundToInt(page.getWidth() * fMax)), Math.max(1, MathKt.roundToInt(page.getHeight() * fMax)), Bitmap.Config.ARGB_8888);
                                        bitmapCreateBitmap.eraseColor(-1);
                                        page.render(bitmapCreateBitmap, null, null, 1);
                                        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "apply(...)");
                                        AutoCloseableKt.closeFinally(pageOpenPage, null);
                                        AutoCloseableKt.closeFinally(pdfRenderer, null);
                                        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "use(...)");
                                        fileCreateTempFile.delete();
                                        return bitmapCreateBitmap;
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            AutoCloseableKt.closeFinally(pageOpenPage, th);
                                            throw th2;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        AutoCloseableKt.closeFinally(pdfRenderer, th3);
                                        throw th4;
                                    }
                                }
                                fileCreateTempFile.delete();
                                throw th;
                            } catch (Throwable th5) {
                                try {
                                    throw th5;
                                } catch (Throwable th6) {
                                    CloseableKt.closeFinally(fileInputStream, th5);
                                    throw th6;
                                }
                            }
                        }
                        j += (long) i;
                        if (j > 67108864) {
                            throw new IllegalArgumentException("背景不能超过64 MB".toString());
                        }
                        fileOutputStream2.write(bArr, 0, i);
                    }
                } catch (Throwable th7) {
                    try {
                        throw th7;
                    } catch (Throwable th8) {
                        CloseableKt.closeFinally(fileOutputStream, th7);
                        throw th8;
                    }
                }
            } catch (Throwable th9) {
                try {
                    throw th9;
                } catch (Throwable th10) {
                    CloseableKt.closeFinally(inputStream, th9);
                    throw th10;
                }
            }
        } catch (Throwable th11) {
            fileCreateTempFile.delete();
            throw th11;
        }
    }
}
