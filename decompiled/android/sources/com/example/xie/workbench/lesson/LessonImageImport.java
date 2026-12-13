package com.example.xie.workbench.lesson;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.net.Uri;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.lesson.LessonTableDetector;
import com.google.zxing.pdf417.PDF417Common;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.JobKt;
import org.opencv.videoio.Videoio;

/* compiled from: LessonImageImport.kt */
@Metadata(m443d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JN\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0080@¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0019J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0018H\u0002Jh\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\"0!H\u0086@¢\u0006\u0002\u0010#¨\u0006$"}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonImageImport;", "", "<init>", "()V", "readCamera", "", "Lcom/example/xie/workbench/lesson/LessonPage;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "width", "", "height", "rotate", "", "corners", "", "recognize", "", "readCamera$app", "(Landroid/content/Context;Landroid/net/Uri;FFI[FZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cameraPage", "scan", "Landroid/graphics/Bitmap;", "cameraPage$app", "encode", "", "image", "read", "first", "last", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function1;", "", "(Landroid/content/Context;Landroid/net/Uri;FFIZIILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class LessonImageImport {
    public static final int $stable = 0;
    public static final LessonImageImport INSTANCE = new LessonImageImport();

    private LessonImageImport() {
    }

    public final Object readCamera$app(Context context, Uri uri, float f, float f2, int i, float[] fArr, boolean z, Continuation<? super List<LessonPage>> continuation) {
        Bitmap decode = LessonPaperScan.INSTANCE.decode(context, uri, Videoio.CAP_OBSENSOR, i);
        try {
            Bitmap render = LessonPaperScan.INSTANCE.render(decode, fArr);
            try {
                JobKt.ensureActive(continuation.get$context());
                return CollectionsKt.listOf(cameraPage$app(render, f, f2, z));
            } finally {
                render.recycle();
            }
        } finally {
            decode.recycle();
        }
    }

    public final LessonPage cameraPage$app(Bitmap scan, float width, float height, boolean recognize) {
        LessonTableDetector.Result result;
        ArrayList emptyList;
        Intrinsics.checkNotNullParameter(scan, "scan");
        if (recognize) {
            result = LessonTableDetector.INSTANCE.detect(scan, width, height);
        } else {
            try {
                result = LessonTableDetector.INSTANCE.detect(scan, width, height);
            } catch (RuntimeException unused) {
                result = null;
            }
        }
        if (result != null) {
            try {
                List<PointF> sourceCorners = result.getSourceCorners();
                if (sourceCorners != null) {
                    Iterator<T> it = sourceCorners.iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    float f = ((PointF) it.next()).x;
                    while (it.hasNext()) {
                        f = Math.min(f, ((PointF) it.next()).x);
                    }
                    float coerceAtLeast = RangesKt.coerceAtLeast(f, 0.0f);
                    Iterator<T> it2 = sourceCorners.iterator();
                    if (!it2.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    float f2 = ((PointF) it2.next()).y;
                    while (it2.hasNext()) {
                        f2 = Math.min(f2, ((PointF) it2.next()).y);
                    }
                    float coerceAtLeast2 = RangesKt.coerceAtLeast(f2, 0.0f);
                    Iterator<T> it3 = sourceCorners.iterator();
                    if (!it3.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    float f3 = ((PointF) it3.next()).x;
                    while (it3.hasNext()) {
                        f3 = Math.max(f3, ((PointF) it3.next()).x);
                    }
                    float coerceAtMost = RangesKt.coerceAtMost(f3, scan.getWidth());
                    Iterator<T> it4 = sourceCorners.iterator();
                    if (!it4.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    float f4 = ((PointF) it4.next()).y;
                    while (it4.hasNext()) {
                        f4 = Math.max(f4, ((PointF) it4.next()).y);
                    }
                    float f5 = width / (coerceAtMost - coerceAtLeast);
                    float coerceAtMost2 = height / (RangesKt.coerceAtMost(f4, scan.getHeight()) - coerceAtLeast2);
                    float width2 = scan.getWidth() * f5;
                    float height2 = scan.getHeight() * coerceAtMost2;
                    if (!recognize && (width2 > 1000.0f || height2 > 1000.0f)) {
                        LessonPage cameraPage$backgroundOnly = cameraPage$backgroundOnly(width, height, scan);
                        result.close();
                        return cameraPage$backgroundOnly;
                    }
                    if (width2 > 1000.0f || height2 > 1000.0f) {
                        throw new IllegalArgumentException("扫描整页超过1000毫米，请核对格子尺寸".toString());
                    }
                    float f6 = coerceAtLeast * f5;
                    float f7 = coerceAtLeast2 * coerceAtMost2;
                    if (recognize) {
                        List<LessonElement> elements = result.getElements();
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, 10));
                        for (LessonElement lessonElement : elements) {
                            arrayList.add(LessonElement.copy$default(lessonElement, null, lessonElement.getX() + f6, lessonElement.getY() + f7, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, false, null, null, null, null, null, 0, 262137, null));
                        }
                        emptyList = arrayList;
                    } else {
                        emptyList = CollectionsKt.emptyList();
                    }
                    LessonPage lessonPage = new LessonPage(null, "第 1 页", width2, height2, encode(scan), 0.0f, emptyList, false, null, 0, PDF417Common.NUMBER_OF_CODEWORDS, null);
                    result.close();
                    return lessonPage;
                }
            } finally {
                if (result != null) {
                    result.close();
                }
            }
        }
        return cameraPage$backgroundOnly(width, height, scan);
    }

    private static final LessonPage cameraPage$backgroundOnly(float f, float f2, Bitmap bitmap) {
        return new LessonPage(null, "第 1 页", f, f2, INSTANCE.encode(bitmap), 0.0f, null, false, null, 0, 993, null);
    }

    private final String encode(Bitmap image) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (!image.compress(Bitmap.CompressFormat.JPEG, 90, byteArrayOutputStream)) {
            throw new IllegalStateException("无法保存背景图片，请重试".toString());
        }
        String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        Intrinsics.checkNotNullExpressionValue(encodeToString, "encodeToString(...)");
        return encodeToString;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0129, code lost:
    
        r5 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x012c, code lost:
    
        kotlin.p010io.CloseableKt.closeFinally(r8, null);
        r6 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0131, code lost:
    
        kotlin.p010io.CloseableKt.closeFinally(r4, null);
        r9 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0140, code lost:
    
        if (com.example.xie.workbench.PdfHeaderKt.hasPdfHeader(r2) == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0142, code lost:
    
        r4 = new android.graphics.pdf.PdfRenderer(android.os.ParcelFileDescriptor.open(r2, 268435456));
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x014f, code lost:
    
        r5 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0153, code lost:
    
        if (r29 < 1) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0155, code lost:
    
        if (r29 > r30) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x015b, code lost:
    
        if (r30 > r5.getPageCount()) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0161, code lost:
    
        if ((r30 - r29) >= 50) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0163, code lost:
    
        r16 = r23;
        r17 = r24;
        r7 = r29;
        r8 = r30;
        r10 = r2;
        r14 = r4;
        r1 = r5;
        r13 = r29 - 1;
        r15 = r9;
        r0 = r12;
        r11 = 0;
        r12 = null;
        r2 = r25;
        r4 = r26;
        r5 = r27;
        r6 = r28;
        r9 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x02c5, code lost:
    
        throw new java.lang.IllegalArgumentException(("PDF页码无效，每次最多50页，共" + r5.getPageCount() + "页").toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02c6, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02c7, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02ce, code lost:
    
        r10 = android.graphics.ImageDecoder.decodeBitmap(android.graphics.ImageDecoder.createSource(r2), new com.example.xie.workbench.lesson.LessonImageImport$$ExternalSyntheticLambda0());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, "decodeBitmap(...)");
        r12.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r23);
        r12.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r24);
        r12.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r31);
        r12.L$3 = r2;
        r12.L$4 = r9;
        r12.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10);
        r12.F$0 = r25;
        r12.F$1 = r26;
        r12.I$0 = r27;
        r12.Z$0 = r28;
        r12.I$1 = r29;
        r12.I$2 = r30;
        r12.label = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x031f, code lost:
    
        if (read$append(r31, r27, r28, r25, r26, r9, r10, 0, r12) != r3) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0322, code lost:
    
        r1 = r2;
        r0 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x024e -> B:27:0x025a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object read(android.content.Context r23, android.net.Uri r24, float r25, float r26, int r27, boolean r28, int r29, int r30, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r31, kotlin.coroutines.Continuation<? super java.util.List<com.example.xie.workbench.lesson.LessonPage>> r32) {
        /*
            Method dump skipped, instructions count: 845
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.lesson.LessonImageImport.read(android.content.Context, android.net.Uri, float, float, int, boolean, int, int, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final void read$lambda$16(ImageDecoder decoder, ImageDecoder.ImageInfo info, ImageDecoder.Source source) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(source, "<unused var>");
        decoder.setAllocator(1);
        float min = Math.min(1.0f, 1800.0f / Math.max(info.getSize().getWidth(), info.getSize().getHeight()));
        decoder.setTargetSize(RangesKt.coerceAtLeast(MathKt.roundToInt(info.getSize().getWidth() * min), 1), RangesKt.coerceAtLeast(MathKt.roundToInt(info.getSize().getHeight() * min), 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Finally extract failed */
    public static final Object read$append(Function1<? super String, Unit> function1, int i, boolean z, float f, float f2, List<LessonPage> list, Bitmap bitmap, int i2, Continuation<? super Unit> continuation) {
        Bitmap bitmap2;
        Bitmap bitmap3;
        float f3;
        float f4;
        LessonTableDetector.Result detect;
        Bitmap bitmap4;
        JobKt.ensureActive(continuation.get$context());
        int i3 = i2 + 1;
        function1.invoke("导入第 " + i3 + " 页…");
        if (i % 360 == 0) {
            bitmap2 = bitmap;
            bitmap3 = bitmap2;
        } else {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            Unit unit = Unit.INSTANCE;
            bitmap2 = bitmap;
            Bitmap createBitmap = Bitmap.createBitmap(bitmap2, 0, 0, width, height, matrix, true);
            Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
            bitmap3 = createBitmap;
        }
        if (z) {
            try {
                f3 = f;
                f4 = f2;
                detect = LessonTableDetector.INSTANCE.detect(bitmap3, f3, f4);
            } catch (Throwable th) {
                if (bitmap3 != bitmap2) {
                    bitmap3.recycle();
                }
                bitmap2.recycle();
                throw th;
            }
        } else {
            f3 = f;
            f4 = f2;
            detect = null;
        }
        try {
            JobKt.ensureActive(continuation.get$context());
            if (detect == null || (bitmap4 = detect.getBackground()) == null) {
                bitmap4 = bitmap3;
            }
            String str = "第 " + i3 + " 页";
            String encode = INSTANCE.encode(bitmap4);
            List<LessonElement> elements = detect != null ? detect.getElements() : null;
            if (elements == null) {
                elements = CollectionsKt.emptyList();
            }
            list.add(new LessonPage(null, str, f3, f4, encode, 0.0f, elements, false, null, 0, PDF417Common.NUMBER_OF_CODEWORDS, null));
            long j = 0;
            while (list.iterator().hasNext()) {
                j += ((LessonPage) r0.next()).getBackground().length();
            }
            if (j > 20971520) {
                throw new IllegalArgumentException("背景图片过大，请减少页数".toString());
            }
            if (bitmap3 != bitmap2) {
                bitmap3.recycle();
            }
            bitmap2.recycle();
            return Unit.INSTANCE;
        } finally {
            if (detect != null) {
                detect.close();
            }
        }
    }
}
