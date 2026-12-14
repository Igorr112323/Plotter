package com.example.xie.workbench.lesson;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.Matrix;
import android.net.Uri;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import org.opencv.android.OpenCVLoader;
import org.opencv.android.Utils;
import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.MatOfPoint;
import org.opencv.core.MatOfPoint2f;
import org.opencv.core.Point;
import org.opencv.core.Scalar;
import org.opencv.core.Size;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: compiled from: LessonPaperScan.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J&\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u0007J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0016\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0005J&\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001e*\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\u00162\b\b\u0002\u0010 \u001a\u00020\u0016H\u0002J.\u0010!\u001a\u0002H\"\"\u0004\b\u0000\u0010\"2\u0018\u0010#\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180%\u0012\u0004\u0012\u0002H\"0$H\u0082\b¢\u0006\u0002\u0010&¨\u0006'"}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonPaperScan;", "", "<init>", "()V", "fullPhoto", "", "decode", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "longEdge", "", "rotation", "valid", "", "corners", "rotateCorners", "findPaper", "photo", "edgeContrast", "", "gray", "Lorg/opencv/core/Mat;", PDPageLabelRange.STYLE_LETTERS_LOWER, "Lorg/opencv/core/Point;", OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "render", "points", "", "width", "height", "withMats", "T", "block", "Lkotlin/Function1;", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class LessonPaperScan {
    public static final int $stable = 0;
    public static final LessonPaperScan INSTANCE = new LessonPaperScan();

    private LessonPaperScan() {
    }

    public final float[] fullPhoto() {
        return new float[]{0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f};
    }

    public final Bitmap decode(Context context, Uri uri, final int longEdge, int rotation) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(context.getContentResolver(), uri), new ImageDecoder.OnHeaderDecodedListener() { // from class: com.example.xie.workbench.lesson.LessonPaperScan$$ExternalSyntheticLambda2
            @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
            public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                LessonPaperScan.decode$lambda$0(longEdge, imageDecoder, imageInfo, source);
            }
        });
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeBitmap, "decodeBitmap(...)");
        if (rotation == 0) {
            return bitmapDecodeBitmap;
        }
        try {
            int width = bitmapDecodeBitmap.getWidth();
            int height = bitmapDecodeBitmap.getHeight();
            Matrix matrix = new Matrix();
            matrix.postRotate(rotation);
            Unit unit = Unit.INSTANCE;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeBitmap, 0, 0, width, height, matrix, true);
            Intrinsics.checkNotNull(bitmapCreateBitmap);
            return bitmapCreateBitmap;
        } finally {
            bitmapDecodeBitmap.recycle();
        }
    }

    static final void decode$lambda$0(int i, ImageDecoder decoder, ImageDecoder.ImageInfo info, ImageDecoder.Source source) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(source, "<unused var>");
        decoder.setAllocator(1);
        float fMin = Math.min(1.0f, i / Math.max(info.getSize().getWidth(), info.getSize().getHeight()));
        decoder.setTargetSize(RangesKt.coerceAtLeast(MathKt.roundToInt(info.getSize().getWidth() * fMin), 1), RangesKt.coerceAtLeast(MathKt.roundToInt(info.getSize().getHeight() * fMin), 1));
    }

    public final boolean valid(float[] corners) {
        Intrinsics.checkNotNullParameter(corners, "corners");
        if (corners.length == 8) {
            int length = corners.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    List listPoints$default = points$default(this, corners, 0.0d, 0.0d, 3, null);
                    Iterable indices = CollectionsKt.getIndices(listPoints$default);
                    if ((indices instanceof Collection) && ((Collection) indices).isEmpty()) {
                        return true;
                    }
                    Iterator it = indices.iterator();
                    while (it.hasNext()) {
                        int iNextInt = ((IntIterator) it).nextInt();
                        Point point = (Point) listPoints$default.get(iNextInt);
                        Point point2 = (Point) listPoints$default.get((iNextInt + 1) % 4);
                        Point point3 = (Point) listPoints$default.get((iNextInt + 2) % 4);
                        if (((point2.f1909x - point.f1909x) * (point3.f1910y - point2.f1910y)) - ((point2.f1910y - point.f1910y) * (point3.f1909x - point2.f1909x)) <= 0.008d) {
                            return false;
                        }
                    }
                    return true;
                }
                float f = corners[i];
                if (0.0f <= f && f <= 1.0f) {
                    i++;
                }
            }
        }
        return false;
    }

    public final float[] rotateCorners(float[] corners) {
        Intrinsics.checkNotNullParameter(corners, "corners");
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            int i2 = (((i / 2) + 3) % 4) * 2;
            fArr[i] = i % 2 == 0 ? 1.0f - corners[i2 + 1] : corners[i2];
        }
        return fArr;
    }

    static final boolean findPaper$lambda$17$lambda$4(double d, MatOfPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Imgproc.contourArea(it) >= d * 0.28d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final Pair findPaper$lambda$17$lambda$11(MatOfPoint2f matOfPoint2f, MatOfPoint2f matOfPoint2f2, Mat mat, double d, Mat mat2, MatOfPoint contour) {
        char c;
        Pair pair;
        double d2;
        int iRows;
        Intrinsics.checkNotNullParameter(contour, "contour");
        Point[] array = contour.toArray();
        matOfPoint2f.fromArray((Point[]) Arrays.copyOf(array, array.length));
        char c2 = 1;
        Imgproc.approxPolyDP(matOfPoint2f, matOfPoint2f2, Imgproc.arcLength(matOfPoint2f, true) * 0.018d, true);
        Pair pair2 = null;
        if (matOfPoint2f2.total() != 4) {
            return null;
        }
        List<Point> list = matOfPoint2f2.toList();
        Point[] pointArr = new Point[4];
        Intrinsics.checkNotNull(list);
        List<Point> list2 = list;
        Iterator<T> it = list2.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            Point point = (Point) next;
            double d3 = point.f1909x + point.f1910y;
            do {
                Object next2 = it.next();
                Point point2 = (Point) next2;
                double d4 = point2.f1909x + point2.f1910y;
                if (Double.compare(d3, d4) > 0) {
                    next = next2;
                    d3 = d4;
                }
            } while (it.hasNext());
        }
        pointArr[0] = next;
        Iterator<T> it2 = list2.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next3 = it2.next();
        if (it2.hasNext()) {
            Point point3 = (Point) next3;
            double d5 = point3.f1909x - point3.f1910y;
            while (true) {
                Object next4 = it2.next();
                Point point4 = (Point) next4;
                c = c2;
                pair = pair2;
                double d6 = point4.f1909x - point4.f1910y;
                if (Double.compare(d5, d6) < 0) {
                    next3 = next4;
                    d5 = d6;
                }
                if (!it2.hasNext()) {
                    break;
                }
                pair2 = pair;
                c2 = c;
            }
        } else {
            c = 1;
            pair = null;
        }
        pointArr[c] = next3;
        Iterator<T> it3 = list2.iterator();
        if (!it3.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next5 = it3.next();
        if (it3.hasNext()) {
            Point point5 = (Point) next5;
            double d7 = point5.f1909x + point5.f1910y;
            do {
                Object next6 = it3.next();
                Point point6 = (Point) next6;
                double d8 = point6.f1909x + point6.f1910y;
                if (Double.compare(d7, d8) < 0) {
                    next5 = next6;
                    d7 = d8;
                }
            } while (it3.hasNext());
        }
        pointArr[2] = next5;
        Iterator<T> it4 = list2.iterator();
        if (!it4.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next7 = it4.next();
        if (it4.hasNext()) {
            Point point7 = (Point) next7;
            double d9 = point7.f1909x - point7.f1910y;
            do {
                Object next8 = it4.next();
                Point point8 = (Point) next8;
                double d10 = point8.f1909x - point8.f1910y;
                if (Double.compare(d9, d10) > 0) {
                    next7 = next8;
                    d9 = d10;
                }
            } while (it4.hasNext());
        }
        pointArr[3] = next7;
        List listListOf = CollectionsKt.listOf((Object[]) pointArr);
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            Point point9 = (Point) listListOf.get(i / 2);
            if (i % 2 == 0) {
                d2 = point9.f1909x;
                iRows = mat.cols();
            } else {
                d2 = point9.f1910y;
                iRows = mat.rows();
            }
            fArr[i] = (float) (d2 / ((double) (iRows - 1)));
        }
        if (!INSTANCE.valid(fArr)) {
            return pair;
        }
        IntRange indices = CollectionsKt.getIndices(listListOf);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
        Iterator<Integer> it5 = indices.iterator();
        while (it5.hasNext()) {
            int iNextInt = ((IntIterator) it5).nextInt();
            LessonPaperScan lessonPaperScan = INSTANCE;
            Object obj = listListOf.get(iNextInt);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            Object obj2 = listListOf.get((iNextInt + 1) % 4);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            arrayList.add(Double.valueOf(lessonPaperScan.edgeContrast(mat2, (Point) obj, (Point) obj2)));
        }
        ArrayList arrayList2 = arrayList;
        if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                if (((Number) it6.next()).doubleValue() < 9.0d) {
                    return pair;
                }
            }
        }
        return TuplesKt.m451to(fArr, Double.valueOf((Imgproc.contourArea(matOfPoint2f2) / d) * (20.0d + RangesKt.coerceAtMost(CollectionsKt.averageOfDouble(arrayList2), 65.0d))));
    }

    private final double edgeContrast(Mat gray, Point a, Point b) {
        Point point = b;
        double dHypot = Math.hypot(point.f1909x - a.f1909x, point.f1910y - a.f1910y);
        double dMin = ((double) Math.min(gray.cols(), gray.rows())) * 0.013d;
        double d = ((-(point.f1910y - a.f1910y)) / dHypot) * dMin;
        double d2 = ((point.f1909x - a.f1909x) / dHypot) * dMin;
        IntRange intRange = new IntRange(1, 7);
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            double d3 = d;
            double dNextInt = ((IntIterator) it).nextInt();
            double d4 = a.f1909x + (((point.f1909x - a.f1909x) * dNextInt) / 8.0d);
            Iterator<Integer> it2 = it;
            double d5 = a.f1910y + (((point.f1910y - a.f1910y) * dNextInt) / 8.0d);
            Double dEdgeContrast$tone = edgeContrast$tone(gray, d4 + d3, d5 + d2);
            Double dValueOf = null;
            if (dEdgeContrast$tone != null) {
                double dDoubleValue = dEdgeContrast$tone.doubleValue();
                Double dEdgeContrast$tone2 = edgeContrast$tone(gray, d4 - d3, d5 - d2);
                if (dEdgeContrast$tone2 != null) {
                    dValueOf = Double.valueOf(dDoubleValue >= 105.0d ? Math.abs(dDoubleValue - dEdgeContrast$tone2.doubleValue()) : 0.0d);
                }
            }
            if (dValueOf != null) {
                arrayList.add(dValueOf);
            }
            it = it2;
            point = b;
            d = d3;
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.size() >= 4) {
            return ((Number) CollectionsKt.sorted(arrayList2).get(arrayList2.size() / 2)).doubleValue();
        }
        return 0.0d;
    }

    private static final Double edgeContrast$tone(Mat mat, double d, double d2) {
        int iRoundToInt = MathKt.roundToInt(d);
        int iRoundToInt2 = MathKt.roundToInt(d2);
        if (iRoundToInt2 < 0 || iRoundToInt2 >= mat.rows() || iRoundToInt < 0 || iRoundToInt >= mat.cols()) {
            return null;
        }
        return Double.valueOf(mat.get(iRoundToInt2, iRoundToInt)[0]);
    }

    public final Bitmap render(Bitmap photo, float[] corners) throws Throwable {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(corners, "corners");
        if (!valid(corners)) {
            throw new IllegalArgumentException("请重新调整纸张四角".toString());
        }
        if (!OpenCVLoader.initLocal()) {
            throw new IllegalStateException("无法启动扫描，请重试".toString());
        }
        ArrayList arrayList2 = new ArrayList();
        try {
            C20782 c20782 = new C20782(arrayList2);
            List<Point> listPoints = INSTANCE.points(corners, ((double) photo.getWidth()) - 1.0d, ((double) photo.getHeight()) - 1.0d);
            int iCoerceAtLeast = RangesKt.coerceAtLeast(MathKt.roundToInt((render$lambda$21$side(listPoints, 0, 1) + render$lambda$21$side(listPoints, 3, 2)) / 2.0d), 32);
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(MathKt.roundToInt((render$lambda$21$side(listPoints, 0, 3) + render$lambda$21$side(listPoints, 1, 2)) / 2.0d), 32);
            Point[] pointArr = (Point[]) listPoints.toArray(new Point[0]);
            MatOfPoint2f matOfPoint2f = new MatOfPoint2f((Point[]) Arrays.copyOf(pointArr, pointArr.length));
            Point[] pointArr2 = new Point[4];
            pointArr2[0] = new Point(0.0d, 0.0d);
            double d = iCoerceAtLeast;
            arrayList = arrayList2;
            double d2 = d - 1.0d;
            try {
                pointArr2[1] = new Point(d2, 0.0d);
                double d3 = iCoerceAtLeast2;
                double d4 = d3 - 1.0d;
                pointArr2[2] = new Point(d2, d4);
                pointArr2[3] = new Point(0.0d, d4);
                MatOfPoint2f matOfPoint2f2 = new MatOfPoint2f(pointArr2);
                Mat matInvoke = c20782.invoke();
                Utils.bitmapToMat(photo, matInvoke);
                Mat matInvoke2 = c20782.invoke();
                Imgproc.cvtColor(matInvoke, matInvoke2, 11);
                Mat matInvoke3 = c20782.invoke();
                try {
                    Mat perspectiveTransform = Imgproc.getPerspectiveTransform(matOfPoint2f, matOfPoint2f2);
                    try {
                        Imgproc.warpPerspective(matInvoke2, matInvoke3, perspectiveTransform, new Size(d, d3), 1, 1);
                        perspectiveTransform.release();
                        matOfPoint2f2.release();
                        matOfPoint2f.release();
                        Mat matInvoke4 = c20782.invoke();
                        double dMin = Math.min(1.0d, 440.0d / ((double) Math.max(iCoerceAtLeast, iCoerceAtLeast2)));
                        Imgproc.resize(matInvoke3, matInvoke4, new Size(MathKt.roundToInt(d * dMin), MathKt.roundToInt(d3 * dMin)), 0.0d, 0.0d, 3);
                        double dCoerceAtLeast = RangesKt.coerceAtLeast(MathKt.roundToInt(((double) Math.min(matInvoke4.cols(), matInvoke4.rows())) * 0.075d), 5) | 1;
                        Mat structuringElement = Imgproc.getStructuringElement(2, new Size(dCoerceAtLeast, dCoerceAtLeast));
                        try {
                            Imgproc.morphologyEx(matInvoke4, matInvoke4, 3, structuringElement);
                            structuringElement.release();
                            Imgproc.GaussianBlur(matInvoke4, matInvoke4, new Size(7.0d, 7.0d), 0.0d);
                            Imgproc.resize(matInvoke4, matInvoke4, matInvoke3.size(), 0.0d, 0.0d, 1);
                            Core.add(matInvoke4, new Scalar(1.0d), matInvoke4);
                            Core.divide(matInvoke3, matInvoke4, matInvoke3, 255.0d);
                            matInvoke3.convertTo(matInvoke3, -1, 1.16d, -35.0d);
                            Imgproc.cvtColor(matInvoke3, matInvoke, 9);
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCoerceAtLeast, iCoerceAtLeast2, Bitmap.Config.ARGB_8888);
                            try {
                                Utils.matToBitmap(matInvoke, bitmapCreateBitmap);
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    ((Mat) it.next()).release();
                                }
                                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "withMats(...)");
                                return bitmapCreateBitmap;
                            } catch (Exception e) {
                                bitmapCreateBitmap.recycle();
                                throw e;
                            }
                        } catch (Throwable th) {
                            structuringElement.release();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        perspectiveTransform.release();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    matOfPoint2f2.release();
                    matOfPoint2f.release();
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((Mat) it2.next()).release();
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            arrayList = arrayList2;
        }
    }

    private static final double render$lambda$21$side(List<? extends Point> list, int i, int i2) {
        return Math.hypot(list.get(i).f1909x - list.get(i2).f1909x, list.get(i).f1910y - list.get(i2).f1910y);
    }

    private final List<Point> points(float[] fArr, double d, double d2) {
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            int i2 = i * 2;
            arrayList.add(new Point(((double) fArr[i2]) * d, ((double) fArr[i2 + 1]) * d2));
        }
        return arrayList;
    }

    static /* synthetic */ List points$default(LessonPaperScan lessonPaperScan, float[] fArr, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = 1.0d;
        }
        if ((i & 2) != 0) {
            d2 = 1.0d;
        }
        return lessonPaperScan.points(fArr, d, d2);
    }

    private final <T> T withMats(Function1<? super Function0<? extends Mat>, ? extends T> block) {
        if (!OpenCVLoader.initLocal()) {
            throw new IllegalStateException("无法启动扫描，请重试".toString());
        }
        ArrayList arrayList = new ArrayList();
        try {
            return block.invoke(new C20782(arrayList));
        } finally {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                ((Mat) it.next()).release();
            }
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.lesson.LessonPaperScan$withMats$2 */
    /* JADX INFO: compiled from: LessonPaperScan.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class C20782 implements Function0<Mat> {
        final /* synthetic */ List<Mat> $mats;

        public C20782(List<Mat> list) {
            this.$mats = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Mat invoke() {
            Mat mat = new Mat();
            this.$mats.add(mat);
            return mat;
        }
    }

    public final float[] findPaper(Bitmap photo) {
        Object next;
        float[] fArr;
        Intrinsics.checkNotNullParameter(photo, "photo");
        if (!OpenCVLoader.initLocal()) {
            throw new IllegalStateException("无法启动扫描，请重试".toString());
        }
        ArrayList arrayList = new ArrayList();
        try {
            C20782 c20782 = new C20782(arrayList);
            Mat matInvoke = c20782.invoke();
            Utils.bitmapToMat(photo, matInvoke);
            double dMin = Math.min(1.0d, 720.0d / ((double) Math.max(matInvoke.cols(), matInvoke.rows())));
            final Mat matInvoke2 = c20782.invoke();
            Imgproc.cvtColor(matInvoke, matInvoke2, 11);
            if (dMin < 1.0d) {
                Imgproc.resize(matInvoke2, matInvoke2, new Size(), dMin, dMin, 3);
            }
            final Mat matInvoke3 = c20782.invoke();
            Imgproc.GaussianBlur(matInvoke2, matInvoke3, new Size(5.0d, 5.0d), 0.0d);
            Mat matInvoke4 = c20782.invoke();
            Imgproc.Canny(matInvoke3, matInvoke4, 28.0d, 85.0d);
            Mat structuringElement = Imgproc.getStructuringElement(0, new Size(5.0d, 5.0d));
            ArrayList arrayList2 = new ArrayList();
            final MatOfPoint2f matOfPoint2f = new MatOfPoint2f();
            final MatOfPoint2f matOfPoint2f2 = new MatOfPoint2f();
            try {
                Imgproc.morphologyEx(matInvoke4, matInvoke4, 3, structuringElement);
                Imgproc.findContours(matInvoke4, arrayList2, c20782.invoke(), 1, 2);
                final double dCols = ((double) matInvoke2.cols()) * ((double) matInvoke2.rows());
                Iterator it = SequencesKt.mapNotNull(SequencesKt.filter(CollectionsKt.asSequence(arrayList2), new Function1() { // from class: com.example.xie.workbench.lesson.LessonPaperScan$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(LessonPaperScan.findPaper$lambda$17$lambda$4(dCols, (MatOfPoint) obj));
                    }
                }), new Function1() { // from class: com.example.xie.workbench.lesson.LessonPaperScan$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonPaperScan.findPaper$lambda$17$lambda$11(matOfPoint2f, matOfPoint2f2, matInvoke2, dCols, matInvoke3, (MatOfPoint) obj);
                    }
                }).iterator();
                float[] fArr2 = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        double dDoubleValue = ((Number) ((Pair) next).getSecond()).doubleValue();
                        do {
                            Object next2 = it.next();
                            double dDoubleValue2 = ((Number) ((Pair) next2).getSecond()).doubleValue();
                            if (Double.compare(dDoubleValue, dDoubleValue2) < 0) {
                                next = next2;
                                dDoubleValue = dDoubleValue2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                Pair pair = (Pair) next;
                if (pair != null && (fArr = (float[]) pair.getFirst()) != null) {
                    List listPoints$default = points$default(INSTANCE, fArr, 0.0d, 0.0d, 3, null);
                    List list = listPoints$default;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(Double.valueOf(((Point) it2.next()).f1909x));
                    }
                    double dAverageOfDouble = CollectionsKt.averageOfDouble(arrayList3);
                    List list2 = listPoints$default;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        arrayList4.add(Double.valueOf(((Point) it3.next()).f1910y));
                    }
                    Point point = new Point(dAverageOfDouble, CollectionsKt.averageOfDouble(arrayList4));
                    fArr2 = new float[8];
                    for (int i = 0; i < 8; i++) {
                        double d = i % 2 == 0 ? point.f1909x : point.f1910y;
                        float f = fArr[i];
                        fArr2[i] = (float) (((double) f) + ((d - ((double) f)) * 0.006d));
                    }
                }
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    ((Mat) it4.next()).release();
                }
                matOfPoint2f2.release();
                matOfPoint2f.release();
                structuringElement.release();
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    ((Mat) it5.next()).release();
                }
                return fArr2;
            } catch (Throwable th) {
                Iterator it6 = arrayList2.iterator();
                while (it6.hasNext()) {
                    ((Mat) it6.next()).release();
                }
                matOfPoint2f2.release();
                matOfPoint2f.release();
                structuringElement.release();
                throw th;
            }
        } catch (Throwable th2) {
            Iterator it7 = arrayList.iterator();
            while (it7.hasNext()) {
                ((Mat) it7.next()).release();
            }
            throw th2;
        }
    }
}
