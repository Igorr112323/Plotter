package com.example.xie.workbench.writing;

import kotlin.Metadata;

/* compiled from: NoteBackground.kt */
@Metadata(m443d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m444d2 = {"Lcom/example/xie/workbench/writing/NoteBackgroundLoader;", "", "<init>", "()V", "load", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class NoteBackgroundLoader {
    public static final int $stable = 0;
    public static final NoteBackgroundLoader INSTANCE = new NoteBackgroundLoader();

    private NoteBackgroundLoader() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        r11 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        kotlin.p010io.CloseableKt.closeFinally(r0, null);
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        kotlin.p010io.CloseableKt.closeFinally(r10, null);
        r10 = new byte[4];
        r0 = new java.io.FileInputStream(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006f, code lost:
    
        r0.read(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
    
        kotlin.p010io.CloseableKt.closeFinally(r0, null);
        r0 = "%PDF".getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "getBytes(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
    
        if (java.util.Arrays.equals(r10, r0) == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008c, code lost:
    
        r10 = new android.graphics.pdf.PdfRenderer(android.os.ParcelFileDescriptor.open(r9, 268435456));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0099, code lost:
    
        r1 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a0, code lost:
    
        if (r1.getPageCount() <= 0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a2, code lost:
    
        r1 = r1.openPage(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
    
        r4 = 2048.0f / java.lang.Math.max(r2.getWidth(), r2.getHeight());
        r3 = android.graphics.Bitmap.createBitmap(java.lang.Math.max(1, kotlin.math.MathKt.roundToInt(r2.getWidth() * r4)), java.lang.Math.max(1, kotlin.math.MathKt.roundToInt(r2.getHeight() * r4)), android.graphics.Bitmap.Config.ARGB_8888);
        r3.eraseColor(-1);
        r1.render(r3, null, null, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "apply(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e9, code lost:
    
        kotlin.jdk7.AutoCloseableKt.closeFinally(r1, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ec, code lost:
    
        kotlin.jdk7.AutoCloseableKt.closeFinally(r10, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "use(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f8, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f9, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x010b, code lost:
    
        throw new java.lang.IllegalArgumentException("PDF 没有页面".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x010c, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0113, code lost:
    
        r10 = new android.graphics.BitmapFactory.Options();
        r10.inJustDecodeBounds = true;
        android.graphics.BitmapFactory.decodeFile(r9.getPath(), r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0123, code lost:
    
        if (r10.outWidth <= 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0127, code lost:
    
        if (r10.outHeight <= 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0129, code lost:
    
        r11 = new android.graphics.BitmapFactory.Options();
        r11.inPreferredConfig = android.graphics.Bitmap.Config.ARGB_8888;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0143, code lost:
    
        if ((java.lang.Math.max(r10.outWidth, r10.outHeight) / kotlin.ranges.RangesKt.coerceAtLeast(r11.inSampleSize, 1)) <= 2048) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0145, code lost:
    
        r11.inSampleSize = kotlin.ranges.RangesKt.coerceAtLeast(r11.inSampleSize, 1) * 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0150, code lost:
    
        r10 = android.graphics.BitmapFactory.decodeFile(r9.getPath(), r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0158, code lost:
    
        if (r10 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x015d, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x016a, code lost:
    
        throw new java.lang.IllegalStateException("背景图片解码失败".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0177, code lost:
    
        throw new java.lang.IllegalArgumentException("请选择图片或 PDF".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0178, code lost:
    
        r10 = move-exception;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap load(android.content.Context r10, android.net.Uri r11) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.NoteBackgroundLoader.load(android.content.Context, android.net.Uri):android.graphics.Bitmap");
    }
}
