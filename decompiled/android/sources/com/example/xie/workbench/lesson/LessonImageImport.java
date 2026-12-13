package com.example.xie.workbench.lesson;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.net.Uri;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.google.zxing.pdf417.PDF417Common;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.JobKt;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: LessonImageImport.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JN\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0080@¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0019J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0018H\u0002Jh\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\"0!H\u0086@¢\u0006\u0002\u0010#¨\u0006$"}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonImageImport;", "", "<init>", "()V", "readCamera", "", "Lcom/example/xie/workbench/lesson/LessonPage;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "width", "", "height", "rotate", "", "corners", "", "recognize", "", "readCamera$app", "(Landroid/content/Context;Landroid/net/Uri;FFI[FZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cameraPage", "scan", "Landroid/graphics/Bitmap;", "cameraPage$app", "encode", "", "image", "read", "first", "last", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function1;", "", "(Landroid/content/Context;Landroid/net/Uri;FFIZIILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class LessonImageImport {
    public static final int $stable = 0;
    public static final LessonImageImport INSTANCE = new LessonImageImport();

    /* JADX INFO: renamed from: com.example.xie.workbench.lesson.LessonImageImport$read$1 */
    /* JADX INFO: compiled from: LessonImageImport.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.lesson.LessonImageImport", m455f = "LessonImageImport.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, m457l = {87, 96}, m458m = "read", m459n = {"context", "uri", NotificationCompat.CATEGORY_PROGRESS, "temporary", "result", "pdf", "p", "bitmap", "width", "height", "rotate", "recognize", "first", "last", "$i$a$-use-LessonImageImport$read$3", "index", "$i$a$-use-LessonImageImport$read$3$2", "scale", "context", "uri", NotificationCompat.CATEGORY_PROGRESS, "temporary", "result", "bitmap", "width", "height", "rotate", "recognize", "first", "last"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$8", "L$9", "F$0", "F$1", "I$0", "Z$0", "I$1", "I$2", "I$3", "I$4", "I$5", "F$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "F$0", "F$1", "I$0", "Z$0", "I$1", "I$2"})
    static final class C20741 extends ContinuationImpl {
        float F$0;
        float F$1;
        float F$2;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C20741(Continuation<? super C20741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LessonImageImport.this.read(null, null, 0.0f, 0.0f, 0, false, 0, 0, null, this);
        }
    }

    private LessonImageImport() {
    }

    public final Object readCamera$app(Context context, Uri uri, float f, float f2, int i, float[] fArr, boolean z, Continuation<? super List<LessonPage>> continuation) throws IOException {
        Bitmap bitmapDecode = LessonPaperScan.INSTANCE.decode(context, uri, Videoio.CAP_OBSENSOR, i);
        try {
            Bitmap bitmapRender = LessonPaperScan.INSTANCE.render(bitmapDecode, fArr);
            bitmapDecode.recycle();
            try {
                JobKt.ensureActive(continuation.get$context());
                return CollectionsKt.listOf(cameraPage$app(bitmapRender, f, f2, z));
            } finally {
                bitmapRender.recycle();
            }
        } catch (Throwable th) {
            bitmapDecode.recycle();
            throw th;
        }
    }

    public final LessonPage cameraPage$app(Bitmap scan, float width, float height, boolean recognize) throws Throwable {
        LessonTableDetector.Result resultDetect;
        ArrayList arrayListEmptyList;
        Intrinsics.checkNotNullParameter(scan, "scan");
        if (recognize) {
            resultDetect = LessonTableDetector.INSTANCE.detect(scan, width, height);
        } else {
            try {
                resultDetect = LessonTableDetector.INSTANCE.detect(scan, width, height);
            } catch (RuntimeException unused) {
                resultDetect = null;
            }
        }
        if (resultDetect != null) {
            try {
                List<PointF> sourceCorners = resultDetect.getSourceCorners();
                if (sourceCorners != null) {
                    Iterator<T> it = sourceCorners.iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    float fMin = ((PointF) it.next()).x;
                    while (it.hasNext()) {
                        fMin = Math.min(fMin, ((PointF) it.next()).x);
                    }
                    float fCoerceAtLeast = RangesKt.coerceAtLeast(fMin, 0.0f);
                    Iterator<T> it2 = sourceCorners.iterator();
                    if (!it2.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    float fMin2 = ((PointF) it2.next()).y;
                    while (it2.hasNext()) {
                        fMin2 = Math.min(fMin2, ((PointF) it2.next()).y);
                    }
                    float fCoerceAtLeast2 = RangesKt.coerceAtLeast(fMin2, 0.0f);
                    Iterator<T> it3 = sourceCorners.iterator();
                    if (!it3.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    float fMax = ((PointF) it3.next()).x;
                    while (it3.hasNext()) {
                        fMax = Math.max(fMax, ((PointF) it3.next()).x);
                    }
                    float fCoerceAtMost = RangesKt.coerceAtMost(fMax, scan.getWidth());
                    Iterator<T> it4 = sourceCorners.iterator();
                    if (!it4.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    float fMax2 = ((PointF) it4.next()).y;
                    while (it4.hasNext()) {
                        fMax2 = Math.max(fMax2, ((PointF) it4.next()).y);
                    }
                    float f = width / (fCoerceAtMost - fCoerceAtLeast);
                    float fCoerceAtMost2 = height / (RangesKt.coerceAtMost(fMax2, scan.getHeight()) - fCoerceAtLeast2);
                    float width2 = scan.getWidth() * f;
                    float height2 = scan.getHeight() * fCoerceAtMost2;
                    if (!recognize && (width2 > 1000.0f || height2 > 1000.0f)) {
                        LessonPage lessonPageCameraPage$backgroundOnly = cameraPage$backgroundOnly(width, height, scan);
                        resultDetect.close();
                        return lessonPageCameraPage$backgroundOnly;
                    }
                    if (width2 > 1000.0f || height2 > 1000.0f) {
                        throw new IllegalArgumentException("扫描整页超过1000毫米，请核对格子尺寸".toString());
                    }
                    float f2 = fCoerceAtLeast * f;
                    float f3 = fCoerceAtLeast2 * fCoerceAtMost2;
                    if (recognize) {
                        List<LessonElement> elements = resultDetect.getElements();
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, 10));
                        for (LessonElement lessonElement : elements) {
                            arrayList.add(LessonElement.copy$default(lessonElement, null, lessonElement.getX() + f2, lessonElement.getY() + f3, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, false, null, null, null, null, null, 0, 262137, null));
                        }
                        arrayListEmptyList = arrayList;
                    } else {
                        arrayListEmptyList = CollectionsKt.emptyList();
                    }
                    LessonPage lessonPage = new LessonPage(null, "第 1 页", width2, height2, encode(scan), 0.0f, arrayListEmptyList, false, null, 0, PDF417Common.NUMBER_OF_CODEWORDS, null);
                    resultDetect.close();
                    return lessonPage;
                }
            } catch (Throwable th) {
                if (resultDetect != null) {
                    resultDetect.close();
                }
                throw th;
            }
        }
        LessonPage lessonPageCameraPage$backgroundOnly2 = cameraPage$backgroundOnly(width, height, scan);
        if (resultDetect != null) {
            resultDetect.close();
        }
        return lessonPageCameraPage$backgroundOnly2;
    }

    private static final LessonPage cameraPage$backgroundOnly(float f, float f2, Bitmap bitmap) {
        return new LessonPage(null, "第 1 页", f, f2, INSTANCE.encode(bitmap), 0.0f, null, false, null, 0, 993, null);
    }

    private final String encode(Bitmap image) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (!image.compress(Bitmap.CompressFormat.JPEG, 90, byteArrayOutputStream)) {
            throw new IllegalStateException("无法保存背景图片，请重试".toString());
        }
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    /* JADX WARN: Code duplicated, block: B:140:0x017f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x024b  */
    /* JADX WARN: Code duplicated, block: B:58:0x024e  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x024e -> B:132:0x025a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object read(android.content.Context r23, android.net.Uri r24, float r25, float r26, int r27, boolean r28, int r29, int r30, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r31, kotlin.coroutines.Continuation<? super java.util.List<com.example.xie.workbench.lesson.LessonPage>> r32) {
        /*
            Method dump skipped, instruction units count: 845
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.lesson.LessonImageImport.read(android.content.Context, android.net.Uri, float, float, int, boolean, int, int, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final void read$lambda$16(ImageDecoder decoder, ImageDecoder.ImageInfo info, ImageDecoder.Source source) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(source, "<unused var>");
        decoder.setAllocator(1);
        float fMin = Math.min(1.0f, 1800.0f / Math.max(info.getSize().getWidth(), info.getSize().getHeight()));
        decoder.setTargetSize(RangesKt.coerceAtLeast(MathKt.roundToInt(info.getSize().getWidth() * fMin), 1), RangesKt.coerceAtLeast(MathKt.roundToInt(info.getSize().getHeight() * fMin), 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object read$append(Function1<? super String, Unit> function1, int i, boolean z, float f, float f2, List<LessonPage> list, Bitmap bitmap, int i2, Continuation<? super Unit> continuation) {
        Bitmap bitmap2;
        Bitmap bitmap3;
        float f3;
        float f4;
        LessonTableDetector.Result resultDetect;
        Bitmap background;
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
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, 0, 0, width, height, matrix, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            bitmap3 = bitmapCreateBitmap;
        }
        if (z) {
            try {
                f3 = f;
                f4 = f2;
                resultDetect = LessonTableDetector.INSTANCE.detect(bitmap3, f3, f4);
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
            resultDetect = null;
        }
        try {
            JobKt.ensureActive(continuation.get$context());
            if (resultDetect == null || (background = resultDetect.getBackground()) == null) {
                background = bitmap3;
            }
            String str = "第 " + i3 + " 页";
            String strEncode = INSTANCE.encode(background);
            List<LessonElement> elements = resultDetect != null ? resultDetect.getElements() : null;
            if (elements == null) {
                elements = CollectionsKt.emptyList();
            }
            list.add(new LessonPage(null, str, f3, f4, strEncode, 0.0f, elements, false, null, 0, PDF417Common.NUMBER_OF_CODEWORDS, null));
            Iterator<T> it = list.iterator();
            long length = 0;
            while (it.hasNext()) {
                length += (long) ((LessonPage) it.next()).getBackground().length();
            }
            if (length > 20971520) {
                throw new IllegalArgumentException("背景图片过大，请减少页数".toString());
            }
            if (resultDetect != null) {
                resultDetect.close();
            }
            if (bitmap3 != bitmap2) {
                bitmap3.recycle();
            }
            bitmap2.recycle();
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            if (resultDetect != null) {
                resultDetect.close();
            }
            throw th2;
        }
    }
}
