package com.example.xie.workbench.fonts;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.example.xie.workbench.SkeletonPaths;
import com.example.xie.workbench.fonts.PhotoSampler;
import com.example.xie.workbench.writing.GlyphGeometryKt;
import com.example.xie.workbench.writing.InkBounds;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.p010io.CloseableKt;
import kotlin.p010io.TextStreamsKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;
import org.opencv.android.OpenCVLoader;
import org.opencv.android.Utils;
import org.opencv.core.Core;
import org.opencv.core.CvType;
import org.opencv.core.Mat;
import org.opencv.core.MatOfPoint;
import org.opencv.core.MatOfPoint2f;
import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.core.Scalar;
import org.opencv.core.Size;
import org.opencv.imgproc.Imgproc;

/* compiled from: PhotoSampler.kt */
@Metadata(m443d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u000289B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\u0006\u001a\u0002H\u0007\"\u0004\b\u0000\u0010\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H\u00070\tH\u0082\b¢\u0006\u0002\u0010\u000bJ\"\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\nH\u0002J \u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u001b\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u001aJ\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00182\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0012J2\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00182\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00182\u0006\u0010 \u001a\u00020!2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u0018J\u001b\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00182\u0006\u0010%\u001a\u00020\rH\u0000¢\u0006\u0002\b&J&\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r0(2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\nH\u0002J%\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u00122\u0006\u0010-\u001a\u00020!H\u0000¢\u0006\u0002\b.J0\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u00122\u0006\u00106\u001a\u000207H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, m444d2 = {"Lcom/example/xie/workbench/fonts/PhotoSampler;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mats", "T", "block", "Lkotlin/Function1;", "Lcom/example/xie/workbench/fonts/PhotoSampler$Mats;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "gray", "Lorg/opencv/core/Mat;", "uri", "Landroid/net/Uri;", PDPageLabelRange.STYLE_LETTERS_LOWER, "rotation", "", "lighting", "threshold", "ceiling", "", "templateCells", "", "Lcom/example/xie/workbench/fonts/PhotoSampler$Cell;", "templateCells$app", "template", "Lcom/example/xie/workbench/fonts/PhotoSample;", "page", "article", "uris", "transcript", "", "rotations", "articleLines", "Lorg/opencv/core/Rect;", "mask", "articleLines$app", "deskew", "Lkotlin/Pair;", "boundaries", "", "projection", "height", TextBundle.TEXT_ENTRY, "boundaries$app", "candidate", OperatorName.CURVE_TO, "", "bytes", "", OperatorName.SET_LINE_WIDTH, OperatorName.CLOSE_PATH, "matching", "", "Mats", "Cell", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class PhotoSampler {
    public static final int $stable = 8;
    private final Context context;

    public PhotoSampler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* compiled from: PhotoSampler.kt */
    @Metadata(m443d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u0002H\n\"\b\b\u0000\u0010\n*\u00020\u00062\u0006\u0010\u000b\u001a\u0002H\n¢\u0006\u0002\u0010\fJ\u0006\u0010\r\u001a\u00020\u0006J\u0006\u0010\u000e\u001a\u00020\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0010"}, m444d2 = {"Lcom/example/xie/workbench/fonts/PhotoSampler$Mats;", "", "<init>", "()V", "all", "", "Lorg/opencv/core/Mat;", "getAll", "()Ljava/util/List;", "keep", "T", OperatorName.MOVE_TO, "(Lorg/opencv/core/Mat;)Lorg/opencv/core/Mat;", "mat", "close", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final class Mats {
        private final List<Mat> all = new ArrayList();

        public final List<Mat> getAll() {
            return this.all;
        }

        public final <T extends Mat> T keep(T m) {
            Intrinsics.checkNotNullParameter(m, "m");
            this.all.add(m);
            return m;
        }

        public final Mat mat() {
            return keep(new Mat());
        }

        public final void close() {
            Iterator it = CollectionsKt.asReversedMutable(this.all).iterator();
            while (it.hasNext()) {
                ((Mat) it.next()).release();
            }
        }
    }

    private final <T> T mats(Function1<? super Mats, ? extends T> block) {
        Mats mats = new Mats();
        try {
            return block.invoke(mats);
        } finally {
            mats.close();
        }
    }

    private final Mat gray(Uri uri, Mats a, int rotation) {
        Bitmap loadPhoto$default = PhotoImagesKt.loadPhoto$default(this.context, new PhotoSource(uri, rotation), 0, 4, null);
        try {
            Mat mat = a.mat();
            Utils.bitmapToMat(loadPhoto$default, mat);
            Mat mat2 = a.mat();
            Imgproc.cvtColor(mat, mat2, 11);
            return mat2;
        } finally {
            loadPhoto$default.recycle();
        }
    }

    static /* synthetic */ Mat gray$default(PhotoSampler photoSampler, Uri uri, Mats mats, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return photoSampler.gray(uri, mats, i);
    }

    private final Mat lighting(Mat gray, Mats a) {
        Mat mat = a.mat();
        Mat structuringElement = Imgproc.getStructuringElement(2, new Size(65.0d, 65.0d));
        Intrinsics.checkNotNullExpressionValue(structuringElement, "getStructuringElement(...)");
        Imgproc.morphologyEx(gray, mat, 3, a.keep(structuringElement));
        Mat mat2 = a.mat();
        Core.divide(gray, mat, mat2, 255.0d, CvType.CV_8UC1);
        return mat2;
    }

    private final Mat threshold(Mat gray, Mats a, double ceiling) {
        Mat mat = a.mat();
        Imgproc.threshold(gray, mat, Math.min(ceiling, Imgproc.threshold(gray, mat, 0.0d, 255.0d, 9)), 255.0d, 1);
        return mat;
    }

    /* compiled from: PhotoSampler.kt */
    @Metadata(m443d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003JA\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0012\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0015¨\u0006%"}, m444d2 = {"Lcom/example/xie/workbench/fonts/PhotoSampler$Cell;", "", "corners", "", "Lorg/opencv/core/Point;", "bounds", "Lorg/opencv/core/Rect;", "area", "", "x", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "<init>", "(Ljava/util/List;Lorg/opencv/core/Rect;DDD)V", "getCorners", "()Ljava/util/List;", "getBounds", "()Lorg/opencv/core/Rect;", "getArea", "()D", "getX", "setX", "(D)V", "getY", "setY", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Cell {
        public static final int $stable = 8;
        private final double area;
        private final Rect bounds;
        private final List<Point> corners;
        private double x;
        private double y;

        public static /* synthetic */ Cell copy$default(Cell cell, List list, Rect rect, double d, double d2, double d3, int i, Object obj) {
            if ((i & 1) != 0) {
                list = cell.corners;
            }
            if ((i & 2) != 0) {
                rect = cell.bounds;
            }
            if ((i & 4) != 0) {
                d = cell.area;
            }
            if ((i & 8) != 0) {
                d2 = cell.x;
            }
            if ((i & 16) != 0) {
                d3 = cell.y;
            }
            double d4 = d3;
            double d5 = d2;
            return cell.copy(list, rect, d, d5, d4);
        }

        public final List<Point> component1() {
            return this.corners;
        }

        /* renamed from: component2, reason: from getter */
        public final Rect getBounds() {
            return this.bounds;
        }

        /* renamed from: component3, reason: from getter */
        public final double getArea() {
            return this.area;
        }

        /* renamed from: component4, reason: from getter */
        public final double getX() {
            return this.x;
        }

        /* renamed from: component5, reason: from getter */
        public final double getY() {
            return this.y;
        }

        public final Cell copy(List<? extends Point> corners, Rect bounds, double area, double x, double y) {
            Intrinsics.checkNotNullParameter(corners, "corners");
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            return new Cell(corners, bounds, area, x, y);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cell)) {
                return false;
            }
            Cell cell = (Cell) other;
            return Intrinsics.areEqual(this.corners, cell.corners) && Intrinsics.areEqual(this.bounds, cell.bounds) && Double.compare(this.area, cell.area) == 0 && Double.compare(this.x, cell.x) == 0 && Double.compare(this.y, cell.y) == 0;
        }

        public int hashCode() {
            return (((((((this.corners.hashCode() * 31) + this.bounds.hashCode()) * 31) + Double.hashCode(this.area)) * 31) + Double.hashCode(this.x)) * 31) + Double.hashCode(this.y);
        }

        public String toString() {
            return "Cell(corners=" + this.corners + ", bounds=" + this.bounds + ", area=" + this.area + ", x=" + this.x + ", y=" + this.y + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Cell(List<? extends Point> corners, Rect bounds, double d, double d2, double d3) {
            Intrinsics.checkNotNullParameter(corners, "corners");
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            this.corners = corners;
            this.bounds = bounds;
            this.area = d;
            this.x = d2;
            this.y = d3;
        }

        public /* synthetic */ Cell(List list, Rect rect, double d, double d2, double d3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, rect, d, (i & 8) != 0 ? 0.0d : d2, (i & 16) != 0 ? 0.0d : d3);
        }

        public final double getArea() {
            return this.area;
        }

        public final Rect getBounds() {
            return this.bounds;
        }

        public final List<Point> getCorners() {
            return this.corners;
        }

        public final double getX() {
            return this.x;
        }

        public final double getY() {
            return this.y;
        }

        public final void setX(double d) {
            this.x = d;
        }

        public final void setY(double d) {
            this.y = d;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<PhotoSample> template(Uri uri, int page) {
        Mats mats;
        Mats mats2;
        int i;
        Mats mats3;
        int i2;
        PhotoSampler photoSampler = this;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!OpenCVLoader.initLocal()) {
            throw new IllegalStateException("照片识别引擎无法加载".toString());
        }
        if (page < 0 || page >= 5) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        boolean z = true;
        InputStream open = photoSampler.context.getAssets().open("fonts/paper-page-" + (page + 1) + ".txt");
        Intrinsics.checkNotNullExpressionValue(open, "open(...)");
        InputStreamReader inputStreamReader = new InputStreamReader(open, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String readText = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            String str = readText;
            StringBuilder sb = new StringBuilder();
            int i3 = 0;
            for (int i4 = 0; i4 < str.length(); i4++) {
                char charAt = str.charAt(i4);
                if (!CharsKt.isWhitespace(charAt)) {
                    sb.append(charAt);
                }
            }
            String sb2 = sb.toString();
            if (sb2.length() != 40) {
                throw new IllegalArgumentException("模板字序不完整".toString());
            }
            ArrayList arrayList = new ArrayList();
            try {
                Mats mats4 = new Mats();
                try {
                    mats = mats4;
                } catch (Throwable th) {
                    th = th;
                    mats = mats4;
                }
                try {
                    Mat lighting = photoSampler.lighting(gray$default(photoSampler, uri, mats4, 0, 4, null), mats);
                    int i5 = 0;
                    for (Cell cell : photoSampler.templateCells$app(lighting)) {
                        int i6 = i5 + 1;
                        Mats mats5 = new Mats();
                        try {
                            Point[] pointArr = (Point[]) cell.getCorners().toArray(new Point[i3]);
                            MatOfPoint2f matOfPoint2f = (MatOfPoint2f) mats5.keep(new MatOfPoint2f((Point[]) Arrays.copyOf(pointArr, pointArr.length)));
                            Point[] pointArr2 = new Point[4];
                            pointArr2[i3] = new Point(0.0d, 0.0d);
                            boolean z2 = z;
                            pointArr2[z2 ? 1 : 0] = new Point(255.0d, 0.0d);
                            pointArr2[2] = new Point(255.0d, 255.0d);
                            pointArr2[3] = new Point(0.0d, 255.0d);
                            Mat perspectiveTransform = Imgproc.getPerspectiveTransform(matOfPoint2f, (MatOfPoint2f) mats5.keep(new MatOfPoint2f(pointArr2)));
                            Intrinsics.checkNotNullExpressionValue(perspectiveTransform, "getPerspectiveTransform(...)");
                            Mat keep = mats5.keep(perspectiveTransform);
                            Mat mat = mats5.mat();
                            Imgproc.warpPerspective(lighting, mat, keep, new Size(256.0d, 256.0d), 2, 0, new Scalar(255.0d));
                            Mat submat = mat.submat(new Rect(12, 12, 232, 232));
                            Intrinsics.checkNotNullExpressionValue(submat, "submat(...)");
                            Mat keep2 = mats5.keep(submat);
                            Intrinsics.checkNotNull(keep2);
                            Mat threshold = photoSampler.threshold(keep2, mats5, 190.0d);
                            byte[] bArr = new byte[threshold.rows() * threshold.cols()];
                            threshold.get(0, 0, bArr);
                            Mats mats6 = mats5;
                            try {
                                int cols = threshold.cols();
                                int rows = threshold.rows();
                                IntRange until = RangesKt.until(0, cols);
                                ArrayList arrayList2 = new ArrayList();
                                Iterator<Integer> it = until.iterator();
                                while (it.hasNext()) {
                                    try {
                                        Integer next = it.next();
                                        int intValue = next.intValue();
                                        mats3 = mats6;
                                        Iterator<Integer> it2 = it;
                                        double d = intValue;
                                        double d2 = cols;
                                        if (d < 0.07d * d2 || d >= d2 * 0.93d) {
                                            try {
                                                IntRange until2 = RangesKt.until(0, rows);
                                                if ((until2 instanceof Collection) && ((Collection) until2).isEmpty()) {
                                                    i2 = 0;
                                                } else {
                                                    Iterator it3 = until2.iterator();
                                                    i2 = 0;
                                                    while (it3.hasNext()) {
                                                        if (bArr[(((IntIterator) it3).nextInt() * cols) + intValue] != 0 && (i2 = i2 + 1) < 0) {
                                                            CollectionsKt.throwCountOverflow();
                                                        }
                                                    }
                                                }
                                                if (i2 > rows * 0.78d) {
                                                    arrayList2.add(next);
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                mats2 = mats3;
                                                mats2.close();
                                                throw th;
                                            }
                                        }
                                        mats6 = mats3;
                                        it = it2;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        mats3 = mats6;
                                    }
                                }
                                Mats mats7 = mats6;
                                ArrayList arrayList3 = arrayList2;
                                IntRange until3 = RangesKt.until(0, rows);
                                ArrayList arrayList4 = new ArrayList();
                                for (Integer num : until3) {
                                    int intValue2 = num.intValue();
                                    byte[] bArr2 = bArr;
                                    ArrayList arrayList5 = arrayList3;
                                    double d3 = intValue2;
                                    double d4 = rows;
                                    if (d3 < d4 * 0.07d || d3 >= d4 * 0.93d) {
                                        IntRange until4 = RangesKt.until(0, cols);
                                        if ((until4 instanceof Collection) && ((Collection) until4).isEmpty()) {
                                            i = 0;
                                        } else {
                                            Iterator it4 = until4.iterator();
                                            i = 0;
                                            while (it4.hasNext()) {
                                                if (bArr2[(intValue2 * cols) + ((IntIterator) it4).nextInt()] != 0 && (i = i + 1) < 0) {
                                                    CollectionsKt.throwCountOverflow();
                                                }
                                            }
                                        }
                                        if (i > cols * 0.78d) {
                                            arrayList4.add(num);
                                        }
                                    }
                                    bArr = bArr2;
                                    arrayList3 = arrayList5;
                                }
                                byte[] bArr3 = bArr;
                                ArrayList arrayList6 = arrayList4;
                                Iterator it5 = arrayList3.iterator();
                                while (it5.hasNext()) {
                                    int intValue3 = ((Number) it5.next()).intValue();
                                    int max = Math.max(0, intValue3 - 2);
                                    int min = Math.min(cols - 1, intValue3 + 2);
                                    if (max <= min) {
                                        while (true) {
                                            for (int i7 = 0; i7 < rows; i7++) {
                                                bArr3[(i7 * cols) + max] = 0;
                                            }
                                            if (max != min) {
                                                max++;
                                            }
                                        }
                                    }
                                }
                                Iterator it6 = arrayList6.iterator();
                                while (it6.hasNext()) {
                                    int intValue4 = ((Number) it6.next()).intValue();
                                    int max2 = Math.max(0, intValue4 - 2);
                                    int min2 = Math.min(rows - 1, intValue4 + 2);
                                    if (max2 <= min2) {
                                        while (true) {
                                            for (int i8 = 0; i8 < cols; i8++) {
                                                bArr3[(max2 * cols) + i8] = 0;
                                            }
                                            if (max2 != min2) {
                                                max2++;
                                            }
                                        }
                                    }
                                }
                                mats2 = mats7;
                                try {
                                    arrayList.add(photoSampler.candidate(sb2.charAt(i5), bArr3, cols, rows, false));
                                    Unit unit = Unit.INSTANCE;
                                    mats2.close();
                                    photoSampler = this;
                                    i3 = 0;
                                    i5 = i6;
                                    z = z2 ? 1 : 0;
                                } catch (Throwable th4) {
                                    th = th4;
                                    mats2.close();
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                mats2 = mats6;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            mats2 = mats5;
                        }
                    }
                    List<PhotoSample> list = CollectionsKt.toList(arrayList);
                    mats.close();
                    return list;
                } catch (Throwable th7) {
                    th = th7;
                    mats.close();
                    throw th;
                }
            } catch (Exception e) {
                Iterator it7 = arrayList.iterator();
                while (it7.hasNext()) {
                    ((PhotoSample) it7.next()).getImage().recycle();
                }
                throw e;
            }
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List article$default(PhotoSampler photoSampler, List list, String str, List list2, int i, Object obj) {
        if ((i & 4) != 0) {
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(0);
            }
            list2 = arrayList;
        }
        return photoSampler.article(list, str, list2);
    }

    public final List<PhotoSample> article(List<? extends Uri> uris, String transcript, List<Integer> rotations) {
        ArrayList arrayList;
        Mat mat;
        ArrayList arrayList2;
        Iterator it;
        char c;
        List<Rect> articleLines$app;
        String str;
        PhotoSampler photoSampler = this;
        List<Integer> rotations2 = rotations;
        String str2 = "getStructuringElement(...)";
        Intrinsics.checkNotNullParameter(uris, "uris");
        Intrinsics.checkNotNullParameter(transcript, "transcript");
        Intrinsics.checkNotNullParameter(rotations2, "rotations");
        if (!OpenCVLoader.initLocal()) {
            throw new IllegalStateException("照片识别引擎无法加载".toString());
        }
        int size = uris.size();
        if (1 > size || size >= 11) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (rotations2.size() != uris.size()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        List<String> lines = StringsKt.lines(StringsKt.replace$default(StringsKt.replace$default(transcript, "\r\n", "\n", false, 4, (Object) null), '\r', '\n', false, 4, (Object) null));
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(lines, 10));
        for (String str3 : lines) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str3.length(); i++) {
                char charAt = str3.charAt(i);
                if (!CharsKt.isWhitespace(charAt) && !Character.isISOControl(charAt) && !CharsKt.isSurrogate(charAt)) {
                    sb.append(charAt);
                }
            }
            arrayList3.add(sb.toString());
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList3) {
            if (((String) obj).length() > 0) {
                arrayList4.add(obj);
            }
        }
        ArrayList arrayList5 = arrayList4;
        if (!arrayList5.isEmpty()) {
            Iterator it2 = arrayList5.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                i2 += ((String) it2.next()).length();
            }
            if (i2 <= 3000) {
                ArrayList arrayList6 = new ArrayList();
                try {
                    Iterator it3 = uris.iterator();
                    int i3 = 0;
                    int i4 = 0;
                    while (it3.hasNext()) {
                        int i5 = i4 + 1;
                        Uri uri = (Uri) it3.next();
                        Mats mats = new Mats();
                        try {
                            Pair<Mat, Mat> deskew = photoSampler.deskew(photoSampler.gray(uri, mats, rotations2.get(i4).intValue()), mats);
                            Mat component1 = deskew.component1();
                            Mat component2 = deskew.component2();
                            Mat lighting = photoSampler.lighting(component1, mats);
                            Mat mat2 = mats.mat();
                            Imgproc.adaptiveThreshold(lighting, mat2, 255.0d, 1, 1, 35, 15.0d);
                            mat = mat2;
                            Mat mat3 = mats.mat();
                            Imgproc.threshold(lighting, mat3, Math.min(245.0d, Math.max(225.0d, Imgproc.threshold(lighting, mat3, 0.0d, 255.0d, 9) + 15.0d)), 255.0d, 1);
                            Core.bitwise_and(mat, mat3, mat);
                            if (component2 != null) {
                                Core.bitwise_and(mat, component2, mat);
                            }
                            Mat mat4 = mats.mat();
                            Mat mat5 = mats.mat();
                            arrayList2 = arrayList5;
                            Mat structuringElement = Imgproc.getStructuringElement(0, new Size(Math.max(40, mat.cols() / 6), 1.0d));
                            Intrinsics.checkNotNullExpressionValue(structuringElement, str2);
                            Mat keep = mats.keep(structuringElement);
                            arrayList = arrayList6;
                            it = it3;
                            try {
                                Mat structuringElement2 = Imgproc.getStructuringElement(0, new Size(1.0d, 5.0d));
                                Intrinsics.checkNotNullExpressionValue(structuringElement2, str2);
                                Mat keep2 = mats.keep(structuringElement2);
                                c = 2;
                                Imgproc.morphologyEx(mat, mat4, 2, keep);
                                Imgproc.morphologyEx(mat, mat5, 2, keep2);
                                Core.subtract(mat4, mat5, mat4);
                                mat.setTo(new Scalar(0.0d), mat4);
                                articleLines$app = photoSampler.articleLines$app(mat);
                            } catch (Throwable th) {
                                th = th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        if (articleLines$app.isEmpty()) {
                            throw new IllegalArgumentException("未检测到文章行，请重拍".toString());
                        }
                        Iterator<Rect> it4 = articleLines$app.iterator();
                        while (it4.hasNext()) {
                            Rect next = it4.next();
                            if (i3 >= arrayList2.size()) {
                                throw new IllegalArgumentException("照片行数多于原文，请核对换行或裁掉多余内容".toString());
                            }
                            int i6 = i3 + 1;
                            ArrayList arrayList7 = arrayList2;
                            String str4 = (String) arrayList7.get(i3);
                            int i7 = next.width;
                            int[] iArr = new int[i7];
                            int i8 = 0;
                            while (true) {
                                str = "submat(...)";
                                if (i8 >= i7) {
                                    break;
                                }
                                char c2 = c;
                                mats = new Mats();
                                int i9 = i7;
                                try {
                                    int i10 = i8;
                                    String str5 = str2;
                                    Iterator<Rect> it5 = it4;
                                    Mat submat = mat.submat(new Rect(next.f1912x + i10, next.f1913y, 1, next.height));
                                    Intrinsics.checkNotNullExpressionValue(submat, "submat(...)");
                                    int countNonZero = Core.countNonZero(mats.keep(submat));
                                    mats.close();
                                    iArr[i10] = countNonZero;
                                    i8 = i10 + 1;
                                    c = c2;
                                    i7 = i9;
                                    str2 = str5;
                                    it4 = it5;
                                } finally {
                                }
                                th = th;
                                throw th;
                            }
                            String str6 = str2;
                            Iterator<Rect> it6 = it4;
                            char c3 = c;
                            int[] boundaries$app = photoSampler.boundaries$app(iArr, next.height, str4);
                            int length = str4.length();
                            int i11 = 0;
                            while (i11 < length) {
                                mats = new Mats();
                                try {
                                    int i12 = i11 + 1;
                                    int[] iArr2 = boundaries$app;
                                    Mat submat2 = mat.submat(new Rect(next.f1912x + boundaries$app[i11], next.f1913y, boundaries$app[i12] - boundaries$app[i11], next.height));
                                    Intrinsics.checkNotNullExpressionValue(submat2, str);
                                    Mat keep3 = mats.keep(submat2);
                                    int max = Math.max(next.height, keep3.cols());
                                    byte[] bArr = new byte[max * max];
                                    byte[] bArr2 = new byte[keep3.rows() * keep3.cols()];
                                    keep3.get(0, 0, bArr2);
                                    int cols = (max - keep3.cols()) / 2;
                                    int rows = (max - keep3.rows()) / 2;
                                    int rows2 = keep3.rows();
                                    int i13 = 0;
                                    while (i13 < rows2) {
                                        int i14 = i13;
                                        int i15 = i14 + 1;
                                        ArraysKt.copyInto(bArr2, bArr, ((rows + i13) * max) + cols, i14 * keep3.cols(), i15 * keep3.cols());
                                        i13 = i15;
                                        max = max;
                                        mat = mat;
                                    }
                                    int i16 = max;
                                    Mat mat6 = mat;
                                    String str7 = str;
                                    arrayList.add(candidate(str4.charAt(i11), bArr, i16, i16, true));
                                    Unit unit = Unit.INSTANCE;
                                    mats.close();
                                    str = str7;
                                    i11 = i12;
                                    boundaries$app = iArr2;
                                    mat = mat6;
                                } finally {
                                }
                            }
                            photoSampler = this;
                            i3 = i6;
                            c = c3;
                            str2 = str6;
                            it4 = it6;
                            arrayList2 = arrayList7;
                        }
                        String str8 = str2;
                        ArrayList arrayList8 = arrayList2;
                        Unit unit2 = Unit.INSTANCE;
                        try {
                            photoSampler = this;
                            it3 = it;
                            rotations2 = rotations;
                            i4 = i5;
                            arrayList5 = arrayList8;
                            arrayList6 = arrayList;
                            str2 = str8;
                        } catch (Exception e) {
                            e = e;
                            Iterator it7 = arrayList.iterator();
                            while (it7.hasNext()) {
                                ((PhotoSample) it7.next()).getImage().recycle();
                            }
                            throw e;
                        }
                    }
                    ArrayList arrayList9 = arrayList5;
                    ArrayList arrayList10 = arrayList6;
                    if (i3 == arrayList9.size()) {
                        return arrayList10;
                    }
                    throw new IllegalArgumentException(("照片识别 " + i3 + " 行，原文 " + arrayList9.size() + " 行，请核对换行").toString());
                } catch (Exception e2) {
                    e = e2;
                    arrayList = arrayList6;
                }
            }
        }
        throw new IllegalArgumentException("请输入原文，每行对应照片中的一行，最多3000字".toString());
    }

    private static final void articleLines$lambda$65$addLine(Ref.IntRef intRef, Ref.IntRef intRef2, int i, Mat mat, PhotoSampler photoSampler, List<Rect> list) {
        int i2;
        int i3;
        if (intRef.element < 0 || (intRef2.element - intRef.element) + 1 < i) {
            return;
        }
        int cols = mat.cols();
        int[] iArr = new int[cols];
        int i4 = 0;
        for (int i5 = 0; i5 < cols; i5++) {
            Mats mats = new Mats();
            try {
                Mat submat = mat.submat(new Rect(i5, intRef.element, 1, (intRef2.element - intRef.element) + 1));
                Intrinsics.checkNotNullExpressionValue(submat, "submat(...)");
                int countNonZero = Core.countNonZero(mats.keep(submat));
                mats.close();
                iArr[i5] = countNonZero;
            } catch (Throwable th) {
                mats.close();
                throw th;
            }
        }
        while (true) {
            i2 = -1;
            if (i4 >= cols) {
                i4 = -1;
                break;
            } else if (iArr[i4] > 0) {
                break;
            } else {
                i4++;
            }
        }
        int i6 = cols - 1;
        if (i6 >= 0) {
            while (true) {
                int i7 = i6 - 1;
                if (iArr[i6] > 0) {
                    i2 = i6;
                    break;
                } else if (i7 < 0) {
                    break;
                } else {
                    i6 = i7;
                }
            }
        }
        if (i4 < 0 || (i3 = i2 - i4) < 2) {
            return;
        }
        list.add(new Rect(i4, intRef.element, i3 + 1, (intRef2.element - intRef.element) + 1));
    }

    private final Pair<Mat, Mat> deskew(Mat gray, Mats a) {
        Mat mat = a.mat();
        Imgproc.Canny(gray, mat, 40.0d, 120.0d);
        Mat mat2 = a.mat();
        Imgproc.HoughLinesP(mat, mat2, 1.0d, 0.0017453292519943296d, Math.max(30, gray.cols() / 8), gray.cols() * 0.35d, Math.max(5.0d, gray.cols() * 0.025d));
        IntRange until = RangesKt.until(0, mat2.rows());
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = until.iterator();
        while (true) {
            Double d = null;
            if (!it.hasNext()) {
                break;
            }
            double[] dArr = mat2.get(((IntIterator) it).nextInt(), 0);
            double d2 = dArr[2] - dArr[0];
            if (Math.abs(d2) >= gray.cols() * 0.35d) {
                Double valueOf = Double.valueOf((Math.atan((dArr[3] - dArr[1]) / d2) * 180.0d) / 3.141592653589793d);
                if (Math.abs(valueOf.doubleValue()) <= 12.0d) {
                    d = valueOf;
                }
            }
            if (d != null) {
                arrayList.add(d);
            }
        }
        List sorted = CollectionsKt.sorted(arrayList);
        double doubleValue = sorted.size() < 2 ? 0.0d : ((Number) sorted.get(sorted.size() / 2)).doubleValue();
        if (Math.abs(doubleValue) < 0.15d) {
            return TuplesKt.m451to(gray, null);
        }
        Mat mat3 = a.mat();
        Mat rotationMatrix2D = Imgproc.getRotationMatrix2D(new Point(gray.cols() / 2.0d, gray.rows() / 2.0d), doubleValue, 1.0d);
        Intrinsics.checkNotNullExpressionValue(rotationMatrix2D, "getRotationMatrix2D(...)");
        Mat keep = a.keep(rotationMatrix2D);
        double abs = (Math.abs(doubleValue) * 3.141592653589793d) / 180.0d;
        int ceil = (int) Math.ceil((gray.cols() * Math.cos(abs)) + (gray.rows() * Math.sin(abs)));
        int ceil2 = (int) Math.ceil((gray.rows() * Math.cos(abs)) + (gray.cols() * Math.sin(abs)));
        keep.put(0, 2, keep.get(0, 2)[0] + ((ceil - gray.cols()) / 2.0d));
        keep.put(1, 2, keep.get(1, 2)[0] + ((ceil2 - gray.rows()) / 2.0d));
        Size size = new Size(ceil, ceil2);
        Imgproc.warpAffine(gray, mat3, keep, size, 1, 1);
        Mat keep2 = a.keep(new Mat(gray.size(), CvType.CV_8UC1, new Scalar(255.0d)));
        Mat mat4 = a.mat();
        Imgproc.warpAffine(keep2, mat4, keep, size, 0, 0, new Scalar(0.0d));
        return TuplesKt.m451to(mat3, mat4);
    }

    public final int[] boundaries$app(int[] projection, int height, String text) {
        int i;
        double d;
        double[] dArr;
        ArrayList arrayList;
        double d2;
        int i2;
        double d3;
        double max;
        Intrinsics.checkNotNullParameter(projection, "projection");
        Intrinsics.checkNotNullParameter(text, "text");
        int length = projection.length;
        int length2 = text.length();
        if (length2 <= 0 || length < length2 * 2) {
            throw new IllegalArgumentException("原文字数过多或照片太小".toString());
        }
        String str = text;
        ArrayList arrayList2 = new ArrayList(str.length());
        int i3 = 0;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char charAt = str.charAt(i4);
            arrayList2.add(Double.valueOf(CollectionsKt.listOf((Object[]) new Integer[]{20, 21, 22, 23, 24, 29, 30}).contains(Integer.valueOf(Character.getType(charAt))) ? 0.5d : charAt < 128 ? 0.65d : 1.0d));
        }
        ArrayList arrayList3 = arrayList2;
        double sumOfDouble = length / CollectionsKt.sumOfDouble(arrayList3);
        int i5 = length + 1;
        double[] dArr2 = new double[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            dArr2[i6] = Double.POSITIVE_INFINITY;
        }
        dArr2[0] = 0.0d;
        int i7 = length2 + 1;
        int[][] iArr = new int[i7][];
        for (int i8 = 0; i8 < i7; i8++) {
            iArr[i8] = new int[i5];
        }
        if (1 <= length2) {
            int i9 = 1;
            double d4 = 0.0d;
            d = Double.MAX_VALUE;
            while (true) {
                int i10 = i9 - 1;
                d4 += ((Number) arrayList3.get(i10)).doubleValue();
                int roundToInt = MathKt.roundToInt(sumOfDouble * d4);
                int ceil = (int) Math.ceil(1.4d * sumOfDouble);
                int max2 = i9 == length2 ? length : Math.max(i9 * 2, roundToInt - ceil);
                int min = i9 == length2 ? length : Math.min(length - ((length2 - i9) * 2), roundToInt + ceil);
                dArr = new double[i5];
                while (i3 < i5) {
                    dArr[i3] = Double.POSITIVE_INFINITY;
                    i3++;
                }
                if (max2 <= min) {
                    while (true) {
                        int i11 = i5;
                        int max3 = Math.max(0, max2 - ((int) Math.ceil(1.9d * sumOfDouble)));
                        int i12 = max2 - 2;
                        if (max3 <= i12) {
                            while (true) {
                                if (Math.abs(dArr2[max3]) <= Double.MAX_VALUE) {
                                    i = length;
                                    d2 = sumOfDouble;
                                    i2 = i11;
                                    double doubleValue = ((max2 - max3) - (((Number) arrayList3.get(i10)).doubleValue() * d2)) / d2;
                                    if (i9 == length2) {
                                        arrayList = arrayList3;
                                        d3 = doubleValue;
                                        max = 0.0d;
                                    } else {
                                        arrayList = arrayList3;
                                        d3 = doubleValue;
                                        max = (projection[max2 - 1] + projection[max2]) / Math.max(1, height);
                                    }
                                    double d5 = max;
                                    double d6 = (max2 - roundToInt) / d2;
                                    double d7 = dArr2[max3] + (d3 * d3 * 2.0d) + (12.0d * d5) + (d6 * d6 * 0.06d);
                                    if (d7 < dArr[max2]) {
                                        dArr[max2] = d7;
                                        iArr[i9][max2] = max3;
                                    }
                                } else {
                                    i = length;
                                    arrayList = arrayList3;
                                    d2 = sumOfDouble;
                                    i2 = i11;
                                }
                                if (max3 == i12) {
                                    break;
                                }
                                max3++;
                                i11 = i2;
                                length = i;
                                sumOfDouble = d2;
                                arrayList3 = arrayList;
                            }
                        } else {
                            i = length;
                            arrayList = arrayList3;
                            d2 = sumOfDouble;
                            i2 = i11;
                        }
                        if (max2 == min) {
                            break;
                        }
                        max2++;
                        i5 = i2;
                        length = i;
                        sumOfDouble = d2;
                        arrayList3 = arrayList;
                    }
                } else {
                    i = length;
                    arrayList = arrayList3;
                    d2 = sumOfDouble;
                    i2 = i5;
                }
                if (i9 == length2) {
                    break;
                }
                i9++;
                i5 = i2;
                dArr2 = dArr;
                length = i;
                sumOfDouble = d2;
                arrayList3 = arrayList;
                i3 = 0;
            }
            dArr2 = dArr;
        } else {
            i = length;
            d = Double.MAX_VALUE;
        }
        if (Math.abs(dArr2[i]) > d) {
            throw new IllegalArgumentException("原文与照片无法对齐，请核对每行文字及标点".toString());
        }
        int[] iArr2 = new int[i7];
        iArr2[length2] = i;
        while (length2 > 0) {
            iArr2[length2 - 1] = iArr[length2][iArr2[length2]];
            length2--;
        }
        return iArr2;
    }

    public final List<Cell> templateCells$app(Mat gray) {
        double d;
        Cell cell;
        Object obj;
        Intrinsics.checkNotNullParameter(gray, "gray");
        Mats mats = new Mats();
        try {
            Mat threshold = threshold(gray, mats, 195.0d);
            Mat mat = mats.mat();
            int i = 0;
            Mat structuringElement = Imgproc.getStructuringElement(0, new Size(3.0d, 3.0d));
            Intrinsics.checkNotNullExpressionValue(structuringElement, "getStructuringElement(...)");
            Imgproc.morphologyEx(threshold, mat, 3, mats.keep(structuringElement));
            ArrayList arrayList = new ArrayList();
            int i2 = 2;
            boolean z = true;
            Imgproc.findContours(mat, arrayList, mats.mat(), 1, 2);
            ArrayList<Cell> arrayList2 = new ArrayList();
            try {
                Iterator it = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    MatOfPoint matOfPoint = (MatOfPoint) it.next();
                    mats = new Mats();
                    try {
                        Point[] array = matOfPoint.toArray();
                        MatOfPoint2f matOfPoint2f = (MatOfPoint2f) mats.keep(new MatOfPoint2f((Point[]) Arrays.copyOf(array, array.length)));
                        MatOfPoint2f matOfPoint2f2 = (MatOfPoint2f) mats.keep(new MatOfPoint2f());
                        Imgproc.approxPolyDP(matOfPoint2f, matOfPoint2f2, Imgproc.arcLength(matOfPoint2f, z) * 0.025d, z);
                        Point[] array2 = matOfPoint2f2.toArray();
                        if (array2.length == 4) {
                            MatOfPoint matOfPoint2 = (MatOfPoint) mats.keep(new MatOfPoint((Point[]) Arrays.copyOf(array2, array2.length)));
                            if (Imgproc.isContourConvex(matOfPoint2)) {
                                Rect boundingRect = Imgproc.boundingRect(matOfPoint2);
                                double abs = Math.abs(Imgproc.contourArea(matOfPoint2));
                                double min = Math.min(gray.cols(), gray.rows()) * 0.055d;
                                if (boundingRect.width >= min && boundingRect.height >= min && boundingRect.width <= gray.cols() * 0.19d && boundingRect.height <= gray.rows() * 0.29d) {
                                    double d2 = boundingRect.width / boundingRect.height;
                                    if (0.6d <= d2 && d2 <= 1.6d && abs >= boundingRect.width * boundingRect.height * 0.72d) {
                                        Intrinsics.checkNotNull(array2);
                                        List plus = CollectionsKt.plus((Collection) CollectionsKt.sortedWith(CollectionsKt.take(ArraysKt.sortedWith(array2, new Comparator() { // from class: com.example.xie.workbench.fonts.PhotoSampler$templateCells$lambda$32$lambda$9$$inlined$sortedBy$1
                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // java.util.Comparator
                                            public final int compare(T t, T t2) {
                                                return ComparisonsKt.compareValues(Double.valueOf(((Point) t).f1908y), Double.valueOf(((Point) t2).f1908y));
                                            }
                                        }), i2), new Comparator() { // from class: com.example.xie.workbench.fonts.PhotoSampler$templateCells$lambda$32$lambda$9$$inlined$sortedBy$2
                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // java.util.Comparator
                                            public final int compare(T t, T t2) {
                                                return ComparisonsKt.compareValues(Double.valueOf(((Point) t).f1907x), Double.valueOf(((Point) t2).f1907x));
                                            }
                                        }), (Iterable) CollectionsKt.sortedWith(CollectionsKt.drop(ArraysKt.sortedWith(array2, new Comparator() { // from class: com.example.xie.workbench.fonts.PhotoSampler$templateCells$lambda$32$lambda$9$$inlined$sortedBy$3
                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // java.util.Comparator
                                            public final int compare(T t, T t2) {
                                                return ComparisonsKt.compareValues(Double.valueOf(((Point) t).f1908y), Double.valueOf(((Point) t2).f1908y));
                                            }
                                        }), i2), new Comparator() { // from class: com.example.xie.workbench.fonts.PhotoSampler$templateCells$lambda$32$lambda$9$$inlined$sortedByDescending$1
                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // java.util.Comparator
                                            public final int compare(T t, T t2) {
                                                return ComparisonsKt.compareValues(Double.valueOf(((Point) t2).f1907x), Double.valueOf(((Point) t).f1907x));
                                            }
                                        }));
                                        Intrinsics.checkNotNull(boundingRect);
                                        Cell cell2 = new Cell(plus, boundingRect, abs, 0.0d, 0.0d, 24, null);
                                        ArrayList arrayList3 = new ArrayList(array2.length);
                                        int length = array2.length;
                                        for (int i3 = i; i3 < length; i3++) {
                                            arrayList3.add(Double.valueOf(array2[i3].f1907x));
                                        }
                                        cell2.setX(CollectionsKt.averageOfDouble(arrayList3));
                                        ArrayList arrayList4 = new ArrayList(array2.length);
                                        int length2 = array2.length;
                                        int i4 = i;
                                        while (i4 < length2) {
                                            arrayList4.add(Double.valueOf(array2[i4].f1908y));
                                            i4++;
                                            array2 = array2;
                                        }
                                        cell2.setY(CollectionsKt.averageOfDouble(arrayList4));
                                        Iterator it2 = arrayList2.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                cell = cell2;
                                                obj = null;
                                                break;
                                            }
                                            obj = it2.next();
                                            Cell cell3 = (Cell) obj;
                                            cell = cell2;
                                            if (Math.abs(cell3.getX() - cell2.getX()) < boundingRect.width * 0.25d && Math.abs(cell3.getY() - cell.getY()) < boundingRect.height * 0.25d) {
                                                break;
                                            }
                                            cell2 = cell;
                                        }
                                        Cell cell4 = (Cell) obj;
                                        if (cell4 != null) {
                                            if (cell4.getArea() < abs) {
                                                arrayList2.remove(cell4);
                                            }
                                        }
                                        arrayList2.add(cell);
                                    }
                                }
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                        mats.close();
                        i = 0;
                        i2 = 2;
                        z = true;
                    } finally {
                    }
                }
                if (arrayList2.size() != 40) {
                    throw new IllegalArgumentException("未可靠识别完整8列5行书写框，请重拍并保留全部边框".toString());
                }
                ArrayList<Cell> arrayList5 = arrayList2;
                int i5 = 10;
                ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
                for (Cell cell5 : arrayList5) {
                    arrayList6.add(Double.valueOf(Math.atan2(cell5.getCorners().get(1).f1908y - cell5.getCorners().get(0).f1908y, cell5.getCorners().get(1).f1907x - cell5.getCorners().get(0).f1907x)));
                }
                double doubleValue = ((Number) CollectionsKt.sorted(arrayList6).get(20)).doubleValue();
                if (Math.abs(doubleValue) > 0.2617993877991494d) {
                    throw new IllegalArgumentException("模板倾斜过大，请正向拍摄".toString());
                }
                for (Cell cell6 : arrayList2) {
                    double x = cell6.getX();
                    double y = cell6.getY();
                    cell6.setX((Math.cos(doubleValue) * x) + (Math.sin(doubleValue) * y));
                    cell6.setY(((-x) * Math.sin(doubleValue)) + (y * Math.cos(doubleValue)));
                }
                ArrayList arrayList7 = arrayList2;
                ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
                Iterator it3 = arrayList7.iterator();
                while (it3.hasNext()) {
                    arrayList8.add(Integer.valueOf(((Cell) it3.next()).getBounds().width));
                }
                int intValue = ((Number) CollectionsKt.sorted(arrayList8).get(20)).intValue();
                ArrayList arrayList9 = arrayList2;
                ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList9, 10));
                Iterator it4 = arrayList9.iterator();
                while (it4.hasNext()) {
                    arrayList10.add(Integer.valueOf(((Cell) it4.next()).getBounds().height));
                }
                int intValue2 = ((Number) CollectionsKt.sorted(arrayList10).get(20)).intValue();
                ArrayList<Cell> arrayList11 = arrayList2;
                if (!(arrayList11 instanceof Collection) || !arrayList11.isEmpty()) {
                    for (Cell cell7 : arrayList11) {
                        double d3 = intValue;
                        double d4 = d3 * 0.72d;
                        double d5 = d3 * 1.28d;
                        double d6 = cell7.getBounds().width;
                        if (d4 <= d6 && d6 <= d5) {
                            double d7 = intValue2;
                            double d8 = d7 * 0.72d;
                            double d9 = d7 * 1.28d;
                            double d10 = cell7.getBounds().height;
                            if (d8 <= d10 && d10 <= d9) {
                            }
                        }
                        throw new IllegalArgumentException("书写框变形过大，请正向重拍".toString());
                    }
                }
                char c = '\b';
                List chunked = CollectionsKt.chunked(CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.example.xie.workbench.fonts.PhotoSampler$templateCells$lambda$32$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Double.valueOf(((PhotoSampler.Cell) t).getY()), Double.valueOf(((PhotoSampler.Cell) t2).getY()));
                    }
                }), 8);
                ArrayList arrayList12 = new ArrayList();
                Iterator it5 = chunked.iterator();
                while (it5.hasNext()) {
                    CollectionsKt.addAll(arrayList12, CollectionsKt.sortedWith((List) it5.next(), new Comparator() { // from class: com.example.xie.workbench.fonts.PhotoSampler$templateCells$lambda$32$lambda$21$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Double.valueOf(((PhotoSampler.Cell) t).getX()), Double.valueOf(((PhotoSampler.Cell) t2).getX()));
                        }
                    }));
                }
                ArrayList arrayList13 = arrayList12;
                Iterator it6 = CollectionsKt.chunked(arrayList13, 8).iterator();
                double d11 = 0.0d;
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next = it6.next();
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    List list = (List) next;
                    List list2 = list;
                    char c2 = c;
                    ArrayList arrayList14 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, i5));
                    Iterator it7 = list2.iterator();
                    while (it7.hasNext()) {
                        arrayList14.add(Double.valueOf(((Cell) it7.next()).getY()));
                    }
                    double averageOfDouble = CollectionsKt.averageOfDouble(arrayList14);
                    Iterator it8 = list.iterator();
                    if (!it8.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    double y2 = ((Cell) it8.next()).getY();
                    while (it8.hasNext()) {
                        y2 = Math.max(y2, ((Cell) it8.next()).getY());
                        list = list;
                    }
                    List list3 = list;
                    Iterator it9 = list3.iterator();
                    if (!it9.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    double d12 = y2;
                    Iterator it10 = it6;
                    double y3 = ((Cell) it9.next()).getY();
                    while (it9.hasNext()) {
                        y3 = Math.min(y3, ((Cell) it9.next()).getY());
                        d11 = d11;
                    }
                    double d13 = d11;
                    double d14 = intValue2;
                    if (d12 - y3 <= d14 * 0.8d) {
                        if (i6 != 0) {
                            double d15 = d14 * 0.85d;
                            double d16 = d14 * 1.9d;
                            double d17 = averageOfDouble - d13;
                            if (d15 <= d17) {
                                if (d17 > d16) {
                                }
                            }
                        }
                        List<Pair> zipWithNext = CollectionsKt.zipWithNext(list3);
                        if (!(zipWithNext instanceof Collection) || !zipWithNext.isEmpty()) {
                            for (Pair pair : zipWithNext) {
                                double d18 = d;
                                double d19 = intValue;
                                double d20 = d19 * d18;
                                double d21 = d19 * 1.95d;
                                double x2 = ((Cell) pair.component2()).getX() - ((Cell) pair.component1()).getX();
                                d = (d20 <= x2 && x2 <= d21) ? d18 : 0.85d;
                            }
                        }
                        it6 = it10;
                        d11 = averageOfDouble;
                        i6 = i7;
                        i5 = 10;
                        c = c2;
                    }
                    throw new IllegalArgumentException("书写框排列不完整，请重拍".toString());
                }
                Iterable intRange = new IntRange(0, 7);
                if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
                    Iterator it11 = intRange.iterator();
                    while (it11.hasNext()) {
                        int nextInt = ((IntIterator) it11).nextInt();
                        IntRange intRange2 = new IntRange(0, 4);
                        ArrayList arrayList15 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange2, 10));
                        Iterator<Integer> it12 = intRange2.iterator();
                        while (it12.hasNext()) {
                            arrayList15.add(Double.valueOf(((Cell) arrayList13.get((((IntIterator) it12).nextInt() * 8) + nextInt)).getX()));
                        }
                        ArrayList arrayList16 = arrayList15;
                        if (CollectionsKt.maxOrThrow((Iterable<Double>) arrayList16) - CollectionsKt.minOrThrow((Iterable<Double>) arrayList16) > intValue * 0.8d) {
                            throw new IllegalArgumentException("书写框列对齐失败，请重拍".toString());
                        }
                    }
                }
                return arrayList13;
            } finally {
                Iterator it13 = arrayList.iterator();
                while (it13.hasNext()) {
                    ((MatOfPoint) it13.next()).release();
                }
            }
        } finally {
        }
    }

    public final List<Rect> articleLines$app(Mat mask) {
        Object obj;
        Mat mask2 = mask;
        Intrinsics.checkNotNullParameter(mask2, "mask");
        Mats mats = new Mats();
        try {
            int rows = mask2.rows();
            int[] iArr = new int[rows];
            char c = 0;
            for (int i = 0; i < rows; i++) {
                Mat row = mask2.row(i);
                Intrinsics.checkNotNullExpressionValue(row, "row(...)");
                iArr[i] = Core.countNonZero(mats.keep(row));
            }
            int max = Math.max(3, MathKt.roundToInt(ArraysKt.maxOrThrow(iArr) * 0.1d));
            int i2 = 2;
            int max2 = Math.max(2, mask2.rows() / 350);
            int max3 = Math.max(5, mask2.rows() / 220);
            ArrayList arrayList = new ArrayList();
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = -1;
            Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = -1;
            int i3 = 0;
            while (i3 < rows) {
                if (iArr[i3] >= max) {
                    if (intRef.element < 0) {
                        intRef.element = i3;
                    }
                    intRef2.element = i3;
                } else if (intRef.element >= 0 && i3 - intRef2.element > max2) {
                    articleLines$lambda$65$addLine(intRef, intRef2, max3, mask2, this, arrayList);
                    intRef.element = -1;
                }
                i3++;
                mask2 = mask;
            }
            articleLines$lambda$65$addLine(intRef, intRef2, max3, mask2, this, arrayList);
            if (arrayList.size() >= 2) {
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(Integer.valueOf(((Rect) it.next()).height));
                }
                double intValue = ((Number) CollectionsKt.sorted(arrayList3).get((arrayList.size() * 2) / 3)).intValue();
                int max4 = Math.max(max2 * 2, MathKt.roundToInt(0.16d * intValue));
                int i4 = 0;
                while (i4 < arrayList.size()) {
                    Rect rect = (Rect) arrayList.get(i4);
                    if (rect.height > 0.3d * intValue) {
                        i4++;
                    } else {
                        Integer[] numArr = new Integer[i2];
                        numArr[c] = Integer.valueOf(i4 - 1);
                        int i5 = i4 + 1;
                        numArr[1] = Integer.valueOf(i5);
                        List listOf = CollectionsKt.listOf((Object[]) numArr);
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj2 : listOf) {
                            int intValue2 = ((Number) obj2).intValue();
                            if (intValue2 >= 0 && intValue2 < arrayList.size()) {
                                arrayList4.add(obj2);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj3 : arrayList4) {
                            Rect rect2 = (Rect) arrayList.get(((Number) obj3).intValue());
                            int max5 = Math.max((rect2.f1913y - rect.f1913y) - rect.height, (rect.f1913y - rect2.f1913y) - rect2.height);
                            int min = Math.min(rect2.f1912x + rect2.width, rect.f1912x + rect.width) - Math.max(rect2.f1912x, rect.f1912x);
                            if (rect2.height >= 0.45d * intValue && max5 <= max4 && min >= Math.min(rect2.width, rect.width) * 0.5d) {
                                arrayList5.add(obj3);
                            }
                        }
                        Iterator it2 = arrayList5.iterator();
                        if (it2.hasNext()) {
                            Object next = it2.next();
                            if (it2.hasNext()) {
                                Rect rect3 = (Rect) arrayList.get(((Number) next).intValue());
                                int max6 = Math.max((rect3.f1913y - rect.f1913y) - rect.height, (rect.f1913y - rect3.f1913y) - rect3.height);
                                do {
                                    Object next2 = it2.next();
                                    Rect rect4 = (Rect) arrayList.get(((Number) next2).intValue());
                                    int max7 = Math.max((rect4.f1913y - rect.f1913y) - rect.height, (rect.f1913y - rect4.f1913y) - rect4.height);
                                    if (max6 > max7) {
                                        next = next2;
                                        max6 = max7;
                                    }
                                } while (it2.hasNext());
                            }
                            obj = next;
                        } else {
                            obj = null;
                        }
                        Integer num = (Integer) obj;
                        if (num == null) {
                            i4 = i5;
                        } else {
                            Rect rect5 = (Rect) arrayList.get(num.intValue());
                            int min2 = Math.min(rect5.f1912x, rect.f1912x);
                            int min3 = Math.min(rect5.f1913y, rect.f1913y);
                            arrayList.set(num.intValue(), new Rect(min2, min3, Math.max(rect5.f1912x + rect5.width, rect.f1912x + rect.width) - min2, Math.max(rect5.f1913y + rect5.height, rect.f1913y + rect.height) - min3));
                            arrayList.remove(i4);
                        }
                        c = 0;
                        i2 = 2;
                    }
                }
            }
            return arrayList;
        } finally {
            mats.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final PhotoSample candidate(char c, byte[] bytes, int w, int h, boolean matching) {
        boolean z;
        Iterator it;
        float f;
        float y;
        float x;
        int i = 0;
        int i2 = 0;
        for (byte b : bytes) {
            if (b != 0) {
                i2++;
            }
        }
        float length = i2 / bytes.length;
        Bitmap createBitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        int length2 = bytes.length;
        int[] iArr = new int[length2];
        for (int i3 = 0; i3 < length2; i3++) {
            iArr[i3] = bytes[i3] != 0 ? -16777216 : -1;
        }
        createBitmap.setPixels(iArr, 0, w, 0, 0, w, h);
        int length3 = bytes.length;
        boolean[] zArr = new boolean[length3];
        int i4 = 0;
        while (true) {
            z = true;
            boolean z2 = true;
            if (i4 >= length3) {
                break;
            }
            if (bytes[i4] == 0) {
                z2 = false;
            }
            zArr[i4] = z2;
            i4++;
        }
        List<PenStroke> trace = SkeletonPaths.INSTANCE.trace(zArr, w, h, false);
        ArrayList arrayList = new ArrayList();
        for (Object obj : trace) {
            double d = 0.0d;
            for (Pair pair : CollectionsKt.zipWithNext(((PenStroke) obj).getPoints())) {
                PenPoint penPoint = (PenPoint) pair.component1();
                PenPoint penPoint2 = (PenPoint) pair.component2();
                d += Math.hypot(penPoint.getX() - penPoint2.getX(), penPoint.getY() - penPoint2.getY());
            }
            if (d >= Math.min(w, h) * 0.018d) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            List<PenPoint> points = ((PenStroke) it2.next()).getPoints();
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(points, 10));
            for (PenPoint penPoint3 : points) {
                arrayList4.add(new PenPoint(penPoint3.getX() / Math.max(1, w - 1), penPoint3.getY() / Math.max(1, h - 1)));
            }
            arrayList3.add(arrayList4);
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList3);
        ArrayList arrayList5 = new ArrayList();
        Object obj2 = null;
        while (!mutableList.isEmpty()) {
            float f2 = Float.MAX_VALUE;
            int i5 = i;
            int i6 = i5;
            int i7 = i6;
            boolean z3 = i;
            for (Object obj3 : mutableList) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List list = (List) obj3;
                Boolean[] boolArr = new Boolean[2];
                boolArr[z3 ? 1 : 0] = Boolean.valueOf(z3);
                boolArr[z ? 1 : 0] = Boolean.valueOf(z);
                Iterator it3 = CollectionsKt.listOf((Object[]) boolArr).iterator();
                boolean z4 = z3;
                while (it3.hasNext()) {
                    boolean booleanValue = ((Boolean) it3.next()).booleanValue();
                    PenPoint penPoint4 = (PenPoint) (booleanValue ? CollectionsKt.last(list) : CollectionsKt.first(list));
                    PenPoint penPoint5 = (PenPoint) obj2;
                    if (penPoint5 != null) {
                        f = length;
                        it = it3;
                        y = (float) Math.hypot(penPoint4.getX() - penPoint5.getX(), penPoint4.getY() - penPoint5.getY());
                        x = penPoint4.getY() + 0.12f < penPoint5.getY() ? 0.08f : 0.0f;
                    } else {
                        it = it3;
                        f = length;
                        y = penPoint4.getY() * 0.62f;
                        x = penPoint4.getX() * 0.38f;
                    }
                    float f3 = y + x;
                    if (f3 < f2) {
                        it3 = it;
                        f2 = f3;
                        i5 = i7;
                        i6 = booleanValue ? 1 : 0;
                    } else {
                        it3 = it;
                    }
                    length = f;
                    z = true;
                    z4 = false;
                }
                i7 = i8;
                z3 = z4;
            }
            float f4 = length;
            List list2 = (List) mutableList.remove(i5);
            if (i6 != 0) {
                list2 = CollectionsKt.reversed(list2);
            }
            List list3 = list2;
            arrayList5.add(new PenStroke(list3, null, null, 0, 14, null));
            obj2 = CollectionsKt.last((List<? extends Object>) list3);
            length = f4;
            z = true;
            i = 0;
        }
        float f5 = length;
        float f6 = matching ? 0.69f : 0.76f;
        if (f5 < 0.006f || f5 > 0.43f) {
            f6 -= 0.28f;
        } else if (f5 < 0.012f || f5 > 0.32f) {
            f6 -= 0.12f;
        }
        if (arrayList5.size() > 80) {
            f6 -= 0.26f;
        } else if (arrayList5.size() > 48) {
            f6 -= 0.12f;
        }
        InkBounds bounds = GlyphGeometryKt.bounds(arrayList5);
        if (bounds == null || bounds.getRight() - bounds.getLeft() < 0.16f || bounds.getBottom() - bounds.getTop() < 0.16f) {
            f6 -= 0.22f;
        }
        return new PhotoSample(c, arrayList5, RangesKt.coerceIn(f6, 0.0f, 0.82f), createBitmap, matching, false, (char) 0, 96, null);
    }
}
