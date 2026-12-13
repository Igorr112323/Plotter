package com.example.xie.workbench.fonts;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.example.xie.workbench.SkeletonPaths;
import com.example.xie.workbench.writing.GlyphGeometryKt;
import com.example.xie.workbench.writing.InkBounds;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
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

/* JADX INFO: compiled from: PhotoSampler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u000289B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\u0006\u001a\u0002H\u0007\"\u0004\b\u0000\u0010\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H\u00070\tH\u0082\b¢\u0006\u0002\u0010\u000bJ\"\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\nH\u0002J \u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u001b\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u001aJ\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00182\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0012J2\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00182\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00182\u0006\u0010 \u001a\u00020!2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u0018J\u001b\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00182\u0006\u0010%\u001a\u00020\rH\u0000¢\u0006\u0002\b&J&\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r0(2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\nH\u0002J%\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u00122\u0006\u0010-\u001a\u00020!H\u0000¢\u0006\u0002\b.J0\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u00122\u0006\u00106\u001a\u000207H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, m444d2 = {"Lcom/example/xie/workbench/fonts/PhotoSampler;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mats", "T", "block", "Lkotlin/Function1;", "Lcom/example/xie/workbench/fonts/PhotoSampler$Mats;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "gray", "Lorg/opencv/core/Mat;", "uri", "Landroid/net/Uri;", PDPageLabelRange.STYLE_LETTERS_LOWER, "rotation", "", "lighting", "threshold", "ceiling", "", "templateCells", "", "Lcom/example/xie/workbench/fonts/PhotoSampler$Cell;", "templateCells$app", "template", "Lcom/example/xie/workbench/fonts/PhotoSample;", "page", "article", "uris", "transcript", "", "rotations", "articleLines", "Lorg/opencv/core/Rect;", "mask", "articleLines$app", "deskew", "Lkotlin/Pair;", "boundaries", "", "projection", "height", TextBundle.TEXT_ENTRY, "boundaries$app", "candidate", OperatorName.CURVE_TO, "", "bytes", "", OperatorName.SET_LINE_WIDTH, OperatorName.CLOSE_PATH, "matching", "", "Mats", "Cell", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class PhotoSampler {
    public static final int $stable = 8;
    private final Context context;

    public PhotoSampler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: compiled from: PhotoSampler.kt */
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
        Bitmap bitmapLoadPhoto$default = PhotoImagesKt.loadPhoto$default(this.context, new PhotoSource(uri, rotation), 0, 4, null);
        try {
            Mat mat = a.mat();
            Utils.bitmapToMat(bitmapLoadPhoto$default, mat);
            Mat mat2 = a.mat();
            Imgproc.cvtColor(mat, mat2, 11);
            return mat2;
        } finally {
            bitmapLoadPhoto$default.recycle();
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

    /* JADX INFO: compiled from: PhotoSampler.kt */
    @Metadata(m443d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003JA\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0012\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0015¨\u0006%"}, m444d2 = {"Lcom/example/xie/workbench/fonts/PhotoSampler$Cell;", "", "corners", "", "Lorg/opencv/core/Point;", "bounds", "Lorg/opencv/core/Rect;", "area", "", "x", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "<init>", "(Ljava/util/List;Lorg/opencv/core/Rect;DDD)V", "getCorners", "()Ljava/util/List;", "getBounds", "()Lorg/opencv/core/Rect;", "getArea", "()D", "getX", "setX", "(D)V", "getY", "setY", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Cell {
        public static final int $stable = 8;
        private final double area;
        private final Rect bounds;
        private final List<Point> corners;
        private double x;
        private double y;

        /* JADX WARN: Multi-variable type inference failed */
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

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Rect getBounds() {
            return this.bounds;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getArea() {
            return this.area;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final double getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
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

    public final List<PhotoSample> template(Uri uri, int page) throws Exception {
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
        char c = 1;
        InputStream inputStreamOpen = photoSampler.context.getAssets().open("fonts/paper-page-" + (page + 1) + ".txt");
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            String str = text;
            StringBuilder sb = new StringBuilder();
            int i3 = 0;
            for (int i4 = 0; i4 < str.length(); i4++) {
                char cCharAt = str.charAt(i4);
                if (!CharsKt.isWhitespace(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            if (string.length() != 40) {
                throw new IllegalArgumentException("模板字序不完整".toString());
            }
            ArrayList arrayList = new ArrayList();
            try {
                Mats mats4 = new Mats();
                try {
                    mats = mats4;
                    try {
                        Mat matLighting = photoSampler.lighting(gray$default(photoSampler, uri, mats4, 0, 4, null), mats);
                        int i5 = 0;
                        for (Cell cell : photoSampler.templateCells$app(matLighting)) {
                            int i6 = i5 + 1;
                            Mats mats5 = new Mats();
                            try {
                                Point[] pointArr = (Point[]) cell.getCorners().toArray(new Point[i3]);
                                MatOfPoint2f matOfPoint2f = (MatOfPoint2f) mats5.keep(new MatOfPoint2f((Point[]) Arrays.copyOf(pointArr, pointArr.length)));
                                Point[] pointArr2 = new Point[4];
                                pointArr2[i3] = new Point(0.0d, 0.0d);
                                char c2 = c;
                                pointArr2[c2] = new Point(255.0d, 0.0d);
                                pointArr2[2] = new Point(255.0d, 255.0d);
                                pointArr2[3] = new Point(0.0d, 255.0d);
                                Mat perspectiveTransform = Imgproc.getPerspectiveTransform(matOfPoint2f, (MatOfPoint2f) mats5.keep(new MatOfPoint2f(pointArr2)));
                                Intrinsics.checkNotNullExpressionValue(perspectiveTransform, "getPerspectiveTransform(...)");
                                Mat matKeep = mats5.keep(perspectiveTransform);
                                Mat mat = mats5.mat();
                                Imgproc.warpPerspective(matLighting, mat, matKeep, new Size(256.0d, 256.0d), 2, 0, new Scalar(255.0d));
                                Mat matSubmat = mat.submat(new Rect(12, 12, 232, 232));
                                Intrinsics.checkNotNullExpressionValue(matSubmat, "submat(...)");
                                Mat matKeep2 = mats5.keep(matSubmat);
                                Intrinsics.checkNotNull(matKeep2);
                                Mat matThreshold = photoSampler.threshold(matKeep2, mats5, 190.0d);
                                byte[] bArr = new byte[matThreshold.rows() * matThreshold.cols()];
                                matThreshold.get(0, 0, bArr);
                                Mats mats6 = mats5;
                                try {
                                    int iCols = matThreshold.cols();
                                    int iRows = matThreshold.rows();
                                    IntRange intRangeUntil = RangesKt.until(0, iCols);
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator<Integer> it = intRangeUntil.iterator();
                                    while (it.hasNext()) {
                                        try {
                                            Integer next = it.next();
                                            int iIntValue = next.intValue();
                                            mats3 = mats6;
                                            Iterator<Integer> it2 = it;
                                            double d = iIntValue;
                                            double d2 = iCols;
                                            if (d < 0.07d * d2 || d >= d2 * 0.93d) {
                                                try {
                                                    Iterable iterableUntil = RangesKt.until(0, iRows);
                                                    if ((iterableUntil instanceof Collection) && ((Collection) iterableUntil).isEmpty()) {
                                                        i2 = 0;
                                                    } else {
                                                        Iterator it3 = iterableUntil.iterator();
                                                        i2 = 0;
                                                        while (it3.hasNext()) {
                                                            if (bArr[(((IntIterator) it3).nextInt() * iCols) + iIntValue] != 0 && (i2 = i2 + 1) < 0) {
                                                                CollectionsKt.throwCountOverflow();
                                                            }
                                                        }
                                                    }
                                                    if (i2 > ((double) iRows) * 0.78d) {
                                                        arrayList2.add(next);
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    mats2 = mats3;
                                                    mats2.close();
                                                    throw th;
                                                }
                                            }
                                            mats6 = mats3;
                                            it = it2;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            mats3 = mats6;
                                        }
                                    }
                                    Mats mats7 = mats6;
                                    ArrayList arrayList3 = arrayList2;
                                    IntRange intRangeUntil2 = RangesKt.until(0, iRows);
                                    ArrayList arrayList4 = new ArrayList();
                                    for (Integer num : intRangeUntil2) {
                                        int iIntValue2 = num.intValue();
                                        byte[] bArr2 = bArr;
                                        ArrayList arrayList5 = arrayList3;
                                        double d3 = iIntValue2;
                                        double d4 = iRows;
                                        if (d3 < d4 * 0.07d || d3 >= d4 * 0.93d) {
                                            Iterable iterableUntil2 = RangesKt.until(0, iCols);
                                            if ((iterableUntil2 instanceof Collection) && ((Collection) iterableUntil2).isEmpty()) {
                                                i = 0;
                                            } else {
                                                Iterator it4 = iterableUntil2.iterator();
                                                i = 0;
                                                while (it4.hasNext()) {
                                                    if (bArr2[(iIntValue2 * iCols) + ((IntIterator) it4).nextInt()] != 0 && (i = i + 1) < 0) {
                                                        CollectionsKt.throwCountOverflow();
                                                    }
                                                }
                                            }
                                            if (i > ((double) iCols) * 0.78d) {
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
                                        int iIntValue3 = ((Number) it5.next()).intValue();
                                        int iMax = Math.max(0, iIntValue3 - 2);
                                        int iMin = Math.min(iCols - 1, iIntValue3 + 2);
                                        if (iMax <= iMin) {
                                            while (true) {
                                                for (int i7 = 0; i7 < iRows; i7++) {
                                                    bArr3[(i7 * iCols) + iMax] = 0;
                                                }
                                                if (iMax != iMin) {
                                                    iMax++;
                                                }
                                            }
                                        }
                                    }
                                    Iterator it6 = arrayList6.iterator();
                                    while (it6.hasNext()) {
                                        int iIntValue4 = ((Number) it6.next()).intValue();
                                        int iMax2 = Math.max(0, iIntValue4 - 2);
                                        int iMin2 = Math.min(iRows - 1, iIntValue4 + 2);
                                        if (iMax2 <= iMin2) {
                                            while (true) {
                                                for (int i8 = 0; i8 < iCols; i8++) {
                                                    bArr3[(iMax2 * iCols) + i8] = 0;
                                                }
                                                if (iMax2 != iMin2) {
                                                    iMax2++;
                                                }
                                            }
                                        }
                                    }
                                    mats2 = mats7;
                                    try {
                                        arrayList.add(photoSampler.candidate(string.charAt(i5), bArr3, iCols, iRows, false));
                                        Unit unit = Unit.INSTANCE;
                                        mats2.close();
                                        photoSampler = this;
                                        i3 = 0;
                                        i5 = i6;
                                        c = c2;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        mats2.close();
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    mats2 = mats6;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                mats2 = mats5;
                            }
                        }
                        List<PhotoSample> list = CollectionsKt.toList(arrayList);
                        mats.close();
                        return list;
                    } catch (Throwable th6) {
                        th = th6;
                        mats.close();
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    mats = mats4;
                }
            } catch (Exception e) {
                Iterator it7 = arrayList.iterator();
                while (it7.hasNext()) {
                    ((PhotoSample) it7.next()).getImage().recycle();
                }
                throw e;
            }
        } catch (Throwable th8) {
            try {
                throw th8;
            } catch (Throwable th9) {
                CloseableKt.closeFinally(bufferedReader, th8);
                throw th9;
            }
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

    public final List<PhotoSample> article(List<? extends Uri> uris, String transcript, List<Integer> rotations) throws Exception {
        ArrayList arrayList;
        String str;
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
        List<String> listLines = StringsKt.lines(StringsKt.replace$default(StringsKt.replace$default(transcript, "\r\n", "\n", false, 4, (Object) null), '\r', '\n', false, 4, (Object) null));
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLines, 10));
        for (String str3 : listLines) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str3.length(); i++) {
                char cCharAt = str3.charAt(i);
                if (!CharsKt.isWhitespace(cCharAt) && !Character.isISOControl(cCharAt) && !CharsKt.isSurrogate(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            arrayList2.add(sb.toString());
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (((String) obj).length() > 0) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = arrayList3;
        if (!arrayList4.isEmpty()) {
            Iterator it = arrayList4.iterator();
            int length = 0;
            while (it.hasNext()) {
                length += ((String) it.next()).length();
            }
            if (length <= 3000) {
                ArrayList arrayList5 = new ArrayList();
                try {
                    Iterator it2 = uris.iterator();
                    int i2 = 0;
                    int i3 = 0;
                    while (it2.hasNext()) {
                        int i4 = i3 + 1;
                        Uri uri = (Uri) it2.next();
                        Mats mats = new Mats();
                        try {
                            Pair<Mat, Mat> pairDeskew = deskew(gray(uri, mats, rotations2.get(i3).intValue()), mats);
                            Mat matComponent1 = pairDeskew.component1();
                            Mat matComponent2 = pairDeskew.component2();
                            Mat matLighting = lighting(matComponent1, mats);
                            Mat mat = mats.mat();
                            Imgproc.adaptiveThreshold(matLighting, mat, 255.0d, 1, 1, 35, 15.0d);
                            Mat mat2 = mat;
                            Mat mat3 = mats.mat();
                            Imgproc.threshold(matLighting, mat3, Math.min(245.0d, Math.max(225.0d, Imgproc.threshold(matLighting, mat3, 0.0d, 255.0d, 9) + 15.0d)), 255.0d, 1);
                            Core.bitwise_and(mat2, mat3, mat2);
                            if (matComponent2 != null) {
                                Core.bitwise_and(mat2, matComponent2, mat2);
                            }
                            Mat mat4 = mats.mat();
                            Mat mat5 = mats.mat();
                            ArrayList arrayList6 = arrayList4;
                            Mat structuringElement = Imgproc.getStructuringElement(0, new Size(Math.max(40, mat2.cols() / 6), 1.0d));
                            Intrinsics.checkNotNullExpressionValue(structuringElement, str2);
                            Mat matKeep = mats.keep(structuringElement);
                            arrayList = arrayList5;
                            Iterator it3 = it2;
                            try {
                                Mat structuringElement2 = Imgproc.getStructuringElement(0, new Size(1.0d, 5.0d));
                                Intrinsics.checkNotNullExpressionValue(structuringElement2, str2);
                                Mat matKeep2 = mats.keep(structuringElement2);
                                char c = 2;
                                Imgproc.morphologyEx(mat2, mat4, 2, matKeep);
                                Imgproc.morphologyEx(mat2, mat5, 2, matKeep2);
                                Core.subtract(mat4, mat5, mat4);
                                mat2.setTo(new Scalar(0.0d), mat4);
                                List<Rect> listArticleLines$app = articleLines$app(mat2);
                                if (listArticleLines$app.isEmpty()) {
                                    throw new IllegalArgumentException("未检测到文章行，请重拍".toString());
                                }
                                Iterator<Rect> it4 = listArticleLines$app.iterator();
                                while (it4.hasNext()) {
                                    Rect next = it4.next();
                                    if (i2 >= arrayList6.size()) {
                                        throw new IllegalArgumentException("照片行数多于原文，请核对换行或裁掉多余内容".toString());
                                    }
                                    int i5 = i2 + 1;
                                    ArrayList arrayList7 = arrayList6;
                                    String str4 = (String) arrayList7.get(i2);
                                    int i6 = next.width;
                                    int[] iArr = new int[i6];
                                    int i7 = 0;
                                    while (true) {
                                        str = "submat(...)";
                                        if (i7 >= i6) {
                                            break;
                                        }
                                        char c2 = c;
                                        Mats mats2 = new Mats();
                                        int i8 = i6;
                                        try {
                                            int i9 = i7;
                                            String str5 = str2;
                                            Iterator<Rect> it5 = it4;
                                            Mat matSubmat = mat2.submat(new Rect(next.f1914x + i9, next.f1915y, 1, next.height));
                                            Intrinsics.checkNotNullExpressionValue(matSubmat, "submat(...)");
                                            int iCountNonZero = Core.countNonZero(mats2.keep(matSubmat));
                                            mats2.close();
                                            iArr[i9] = iCountNonZero;
                                            i7 = i9 + 1;
                                            c = c2;
                                            i6 = i8;
                                            str2 = str5;
                                            it4 = it5;
                                        } catch (Throwable th) {
                                            mats2.close();
                                            throw th;
                                        }
                                        th = th;
                                        mats.close();
                                        throw th;
                                    }
                                    String str6 = str2;
                                    Iterator<Rect> it6 = it4;
                                    char c3 = c;
                                    int[] iArrBoundaries$app = this.boundaries$app(iArr, next.height, str4);
                                    int length2 = str4.length();
                                    int i10 = 0;
                                    while (i10 < length2) {
                                        Mats mats3 = new Mats();
                                        try {
                                            int i11 = i10 + 1;
                                            int[] iArr2 = iArrBoundaries$app;
                                            Mat matSubmat2 = mat2.submat(new Rect(next.f1914x + iArrBoundaries$app[i10], next.f1915y, iArrBoundaries$app[i11] - iArrBoundaries$app[i10], next.height));
                                            Intrinsics.checkNotNullExpressionValue(matSubmat2, str);
                                            Mat matKeep3 = mats3.keep(matSubmat2);
                                            int iMax = Math.max(next.height, matKeep3.cols());
                                            byte[] bArr = new byte[iMax * iMax];
                                            byte[] bArr2 = new byte[matKeep3.rows() * matKeep3.cols()];
                                            matKeep3.get(0, 0, bArr2);
                                            int iCols = (iMax - matKeep3.cols()) / 2;
                                            int iRows = (iMax - matKeep3.rows()) / 2;
                                            int iRows2 = matKeep3.rows();
                                            int i12 = 0;
                                            while (i12 < iRows2) {
                                                int i13 = i12;
                                                int i14 = i13 + 1;
                                                ArraysKt.copyInto(bArr2, bArr, ((iRows + i12) * iMax) + iCols, i13 * matKeep3.cols(), i14 * matKeep3.cols());
                                                i12 = i14;
                                                iMax = iMax;
                                                mat2 = mat2;
                                            }
                                            int i15 = iMax;
                                            Mat mat6 = mat2;
                                            String str7 = str;
                                            arrayList.add(candidate(str4.charAt(i10), bArr, i15, i15, true));
                                            Unit unit = Unit.INSTANCE;
                                            mats3.close();
                                            str = str7;
                                            i10 = i11;
                                            iArrBoundaries$app = iArr2;
                                            mat2 = mat6;
                                        } catch (Throwable th2) {
                                            mats3.close();
                                            throw th2;
                                        }
                                    }
                                    this = this;
                                    i2 = i5;
                                    c = c3;
                                    str2 = str6;
                                    it4 = it6;
                                    arrayList6 = arrayList7;
                                }
                                String str8 = str2;
                                ArrayList arrayList8 = arrayList6;
                                Unit unit2 = Unit.INSTANCE;
                                try {
                                    mats.close();
                                    it2 = it3;
                                    rotations2 = rotations;
                                    i3 = i4;
                                    arrayList4 = arrayList8;
                                    arrayList5 = arrayList;
                                    str2 = str8;
                                } catch (Exception e) {
                                    e = e;
                                    Iterator it7 = arrayList.iterator();
                                    while (it7.hasNext()) {
                                        ((PhotoSample) it7.next()).getImage().recycle();
                                    }
                                    throw e;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    }
                    ArrayList arrayList9 = arrayList4;
                    ArrayList arrayList10 = arrayList5;
                    if (i2 == arrayList9.size()) {
                        return arrayList10;
                    }
                    throw new IllegalArgumentException(("照片识别 " + i2 + " 行，原文 " + arrayList9.size() + " 行，请核对换行").toString());
                } catch (Exception e2) {
                    e = e2;
                    arrayList = arrayList5;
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
        int iCols = mat.cols();
        int[] iArr = new int[iCols];
        int i4 = 0;
        for (int i5 = 0; i5 < iCols; i5++) {
            Mats mats = new Mats();
            try {
                Mat matSubmat = mat.submat(new Rect(i5, intRef.element, 1, (intRef2.element - intRef.element) + 1));
                Intrinsics.checkNotNullExpressionValue(matSubmat, "submat(...)");
                int iCountNonZero = Core.countNonZero(mats.keep(matSubmat));
                mats.close();
                iArr[i5] = iCountNonZero;
            } catch (Throwable th) {
                mats.close();
                throw th;
            }
        }
        while (true) {
            i2 = -1;
            if (i4 >= iCols) {
                i4 = -1;
                break;
            } else if (iArr[i4] > 0) {
                break;
            } else {
                i4++;
            }
        }
        int i6 = iCols - 1;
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
        Imgproc.HoughLinesP(mat, mat2, 1.0d, 0.0017453292519943296d, Math.max(30, gray.cols() / 8), ((double) gray.cols()) * 0.35d, Math.max(5.0d, ((double) gray.cols()) * 0.025d));
        IntRange intRangeUntil = RangesKt.until(0, mat2.rows());
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = intRangeUntil.iterator();
        while (true) {
            Double d = null;
            if (!it.hasNext()) {
                break;
            }
            double[] dArr = mat2.get(((IntIterator) it).nextInt(), 0);
            double d2 = dArr[2] - dArr[0];
            if (Math.abs(d2) >= ((double) gray.cols()) * 0.35d) {
                Double dValueOf = Double.valueOf((Math.atan((dArr[3] - dArr[1]) / d2) * 180.0d) / 3.141592653589793d);
                if (Math.abs(dValueOf.doubleValue()) <= 12.0d) {
                    d = dValueOf;
                }
            }
            if (d != null) {
                arrayList.add(d);
            }
        }
        List listSorted = CollectionsKt.sorted(arrayList);
        double dDoubleValue = listSorted.size() < 2 ? 0.0d : ((Number) listSorted.get(listSorted.size() / 2)).doubleValue();
        if (Math.abs(dDoubleValue) < 0.15d) {
            return TuplesKt.m451to(gray, null);
        }
        Mat mat3 = a.mat();
        Mat rotationMatrix2D = Imgproc.getRotationMatrix2D(new Point(((double) gray.cols()) / 2.0d, ((double) gray.rows()) / 2.0d), dDoubleValue, 1.0d);
        Intrinsics.checkNotNullExpressionValue(rotationMatrix2D, "getRotationMatrix2D(...)");
        Mat matKeep = a.keep(rotationMatrix2D);
        double dAbs = (Math.abs(dDoubleValue) * 3.141592653589793d) / 180.0d;
        int iCeil = (int) Math.ceil((((double) gray.cols()) * Math.cos(dAbs)) + (((double) gray.rows()) * Math.sin(dAbs)));
        int iCeil2 = (int) Math.ceil((((double) gray.rows()) * Math.cos(dAbs)) + (((double) gray.cols()) * Math.sin(dAbs)));
        matKeep.put(0, 2, matKeep.get(0, 2)[0] + (((double) (iCeil - gray.cols())) / 2.0d));
        matKeep.put(1, 2, matKeep.get(1, 2)[0] + (((double) (iCeil2 - gray.rows())) / 2.0d));
        Size size = new Size(iCeil, iCeil2);
        Imgproc.warpAffine(gray, mat3, matKeep, size, 1, 1);
        Mat matKeep2 = a.keep(new Mat(gray.size(), CvType.CV_8UC1, new Scalar(255.0d)));
        Mat mat4 = a.mat();
        Imgproc.warpAffine(matKeep2, mat4, matKeep, size, 0, 0, new Scalar(0.0d));
        return TuplesKt.m451to(mat3, mat4);
    }

    public final int[] boundaries$app(int[] projection, int height, String text) {
        int i;
        double d;
        double[] dArr;
        double d2;
        int i2;
        Intrinsics.checkNotNullParameter(projection, "projection");
        Intrinsics.checkNotNullParameter(text, "text");
        int length = projection.length;
        int length2 = text.length();
        if (length2 <= 0 || length < length2 * 2) {
            throw new IllegalArgumentException("原文字数过多或照片太小".toString());
        }
        String str = text;
        ArrayList arrayList = new ArrayList(str.length());
        int i3 = 0;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            arrayList.add(Double.valueOf(CollectionsKt.listOf((Object[]) new Integer[]{20, 21, 22, 23, 24, 29, 30}).contains(Integer.valueOf(Character.getType(cCharAt))) ? 0.5d : cCharAt < 128 ? 0.65d : 1.0d));
        }
        ArrayList arrayList2 = arrayList;
        double dSumOfDouble = ((double) length) / CollectionsKt.sumOfDouble(arrayList2);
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
            double dDoubleValue = 0.0d;
            d = Double.MAX_VALUE;
            while (true) {
                int i10 = i9 - 1;
                dDoubleValue += ((Number) arrayList2.get(i10)).doubleValue();
                int iRoundToInt = MathKt.roundToInt(dSumOfDouble * dDoubleValue);
                int iCeil = (int) Math.ceil(1.4d * dSumOfDouble);
                int iMax = i9 == length2 ? length : Math.max(i9 * 2, iRoundToInt - iCeil);
                int iMin = i9 == length2 ? length : Math.min(length - ((length2 - i9) * 2), iRoundToInt + iCeil);
                dArr = new double[i5];
                while (i3 < i5) {
                    dArr[i3] = Double.POSITIVE_INFINITY;
                    i3++;
                }
                if (iMax <= iMin) {
                    while (true) {
                        int i11 = i5;
                        int iMax2 = Math.max(0, iMax - ((int) Math.ceil(1.9d * dSumOfDouble)));
                        int i12 = iMax - 2;
                        if (iMax2 <= i12) {
                            while (true) {
                                if (Math.abs(dArr2[iMax2]) <= Double.MAX_VALUE) {
                                    i = length;
                                    d2 = dSumOfDouble;
                                    i2 = i11;
                                    double dDoubleValue2 = (((double) (iMax - iMax2)) - (((Number) arrayList2.get(i10)).doubleValue() * d2)) / d2;
                                    double d3 = ((double) (iMax - iRoundToInt)) / d2;
                                    double dMax = dArr2[iMax2] + (dDoubleValue2 * dDoubleValue2 * 2.0d) + (12.0d * (i9 == length2 ? 0.0d : ((double) (projection[iMax - 1] + projection[iMax])) / ((double) Math.max(1, height)))) + (d3 * d3 * 0.06d);
                                    if (dMax < dArr[iMax]) {
                                        dArr[iMax] = dMax;
                                        iArr[i9][iMax] = iMax2;
                                    }
                                } else {
                                    i = length;
                                    arrayList2 = arrayList2;
                                    d2 = dSumOfDouble;
                                    i2 = i11;
                                }
                                if (iMax2 == i12) {
                                    break;
                                }
                                iMax2++;
                                i11 = i2;
                                length = i;
                                dSumOfDouble = d2;
                                arrayList2 = arrayList2;
                            }
                        } else {
                            i = length;
                            arrayList2 = arrayList2;
                            d2 = dSumOfDouble;
                            i2 = i11;
                        }
                        if (iMax == iMin) {
                            break;
                        }
                        iMax++;
                        i5 = i2;
                        length = i;
                        dSumOfDouble = d2;
                        arrayList2 = arrayList2;
                    }
                } else {
                    i = length;
                    arrayList2 = arrayList2;
                    d2 = dSumOfDouble;
                    i2 = i5;
                }
                if (i9 == length2) {
                    break;
                }
                i9++;
                i5 = i2;
                dArr2 = dArr;
                length = i;
                dSumOfDouble = d2;
                arrayList2 = arrayList2;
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

    /* JADX WARN: Code duplicated, block: B:132:0x0545 A[Catch: all -> 0x0683, TryCatch #0 {all -> 0x0683, blocks: (B:3:0x0013, B:55:0x025e, B:56:0x0264, B:58:0x026a, B:59:0x0274, B:61:0x027c, B:62:0x0290, B:64:0x0296, B:65:0x02de, B:67:0x02ff, B:68:0x0306, B:70:0x030c, B:71:0x033e, B:72:0x0350, B:74:0x0356, B:75:0x036a, B:76:0x038e, B:78:0x0394, B:79:0x03a8, B:81:0x03c1, B:98:0x0414, B:99:0x0436, B:101:0x043c, B:102:0x0455, B:103:0x0467, B:105:0x046d, B:107:0x0475, B:108:0x0478, B:109:0x0493, B:111:0x0499, B:112:0x04ab, B:114:0x04c0, B:115:0x04ce, B:117:0x04d4, B:118:0x04e8, B:120:0x04f8, B:121:0x0507, B:123:0x050d, B:124:0x0520, B:128:0x0532, B:132:0x0545, B:134:0x0553, B:137:0x055d, B:138:0x0561, B:140:0x0567, B:146:0x05a4, B:147:0x05b0, B:148:0x05b1, B:149:0x05b6, B:150:0x05b7, B:151:0x05bc, B:152:0x05bd, B:154:0x05d1, B:157:0x05db, B:158:0x05df, B:160:0x05e5, B:161:0x0606, B:163:0x060c, B:164:0x0628, B:167:0x0640, B:168:0x064c, B:84:0x03cb, B:85:0x03cf, B:87:0x03d5, B:91:0x03f3, B:96:0x0407, B:97:0x0413, B:171:0x0651, B:172:0x065d, B:173:0x065e, B:174:0x066a, B:176:0x066c, B:177:0x0672, B:179:0x0678, B:180:0x0682, B:4:0x004c, B:5:0x0055, B:7:0x005c, B:50:0x024c, B:52:0x0255, B:53:0x0258), top: B:184:0x0013, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0567 A[Catch: all -> 0x0683, TryCatch #0 {all -> 0x0683, blocks: (B:3:0x0013, B:55:0x025e, B:56:0x0264, B:58:0x026a, B:59:0x0274, B:61:0x027c, B:62:0x0290, B:64:0x0296, B:65:0x02de, B:67:0x02ff, B:68:0x0306, B:70:0x030c, B:71:0x033e, B:72:0x0350, B:74:0x0356, B:75:0x036a, B:76:0x038e, B:78:0x0394, B:79:0x03a8, B:81:0x03c1, B:98:0x0414, B:99:0x0436, B:101:0x043c, B:102:0x0455, B:103:0x0467, B:105:0x046d, B:107:0x0475, B:108:0x0478, B:109:0x0493, B:111:0x0499, B:112:0x04ab, B:114:0x04c0, B:115:0x04ce, B:117:0x04d4, B:118:0x04e8, B:120:0x04f8, B:121:0x0507, B:123:0x050d, B:124:0x0520, B:128:0x0532, B:132:0x0545, B:134:0x0553, B:137:0x055d, B:138:0x0561, B:140:0x0567, B:146:0x05a4, B:147:0x05b0, B:148:0x05b1, B:149:0x05b6, B:150:0x05b7, B:151:0x05bc, B:152:0x05bd, B:154:0x05d1, B:157:0x05db, B:158:0x05df, B:160:0x05e5, B:161:0x0606, B:163:0x060c, B:164:0x0628, B:167:0x0640, B:168:0x064c, B:84:0x03cb, B:85:0x03cf, B:87:0x03d5, B:91:0x03f3, B:96:0x0407, B:97:0x0413, B:171:0x0651, B:172:0x065d, B:173:0x065e, B:174:0x066a, B:176:0x066c, B:177:0x0672, B:179:0x0678, B:180:0x0682, B:4:0x004c, B:5:0x0055, B:7:0x005c, B:50:0x024c, B:52:0x0255, B:53:0x0258), top: B:184:0x0013, inners: #2 }] */
    public final List<Cell> templateCells$app(Mat gray) {
        List<Pair> listZipWithNext;
        double d;
        double x;
        Cell cell;
        Object next;
        Intrinsics.checkNotNullParameter(gray, "gray");
        Mats mats = new Mats();
        try {
            Mat matThreshold = threshold(gray, mats, 195.0d);
            Mat mat = mats.mat();
            int i = 0;
            Mat structuringElement = Imgproc.getStructuringElement(0, new Size(3.0d, 3.0d));
            Intrinsics.checkNotNullExpressionValue(structuringElement, "getStructuringElement(...)");
            Imgproc.morphologyEx(matThreshold, mat, 3, mats.keep(structuringElement));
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
                    Mats mats2 = new Mats();
                    try {
                        Point[] array = matOfPoint.toArray();
                        MatOfPoint2f matOfPoint2f = (MatOfPoint2f) mats2.keep(new MatOfPoint2f((Point[]) Arrays.copyOf(array, array.length)));
                        MatOfPoint2f matOfPoint2f2 = (MatOfPoint2f) mats2.keep(new MatOfPoint2f());
                        Imgproc.approxPolyDP(matOfPoint2f, matOfPoint2f2, Imgproc.arcLength(matOfPoint2f, z) * 0.025d, z);
                        Point[] array2 = matOfPoint2f2.toArray();
                        if (array2.length == 4) {
                            MatOfPoint matOfPoint2 = (MatOfPoint) mats2.keep(new MatOfPoint((Point[]) Arrays.copyOf(array2, array2.length)));
                            if (Imgproc.isContourConvex(matOfPoint2)) {
                                Rect rectBoundingRect = Imgproc.boundingRect(matOfPoint2);
                                double dAbs = Math.abs(Imgproc.contourArea(matOfPoint2));
                                double dMin = ((double) Math.min(gray.cols(), gray.rows())) * 0.055d;
                                if (rectBoundingRect.width >= dMin && rectBoundingRect.height >= dMin && rectBoundingRect.width <= ((double) gray.cols()) * 0.19d && rectBoundingRect.height <= ((double) gray.rows()) * 0.29d) {
                                    double d2 = ((double) rectBoundingRect.width) / ((double) rectBoundingRect.height);
                                    if (0.6d <= d2 && d2 <= 1.6d && dAbs >= ((double) rectBoundingRect.width) * ((double) rectBoundingRect.height) * 0.72d) {
                                        Intrinsics.checkNotNull(array2);
                                        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.sortedWith(CollectionsKt.take(ArraysKt.sortedWith(array2, new Comparator() { // from class: com.example.xie.workbench.fonts.PhotoSampler$templateCells$lambda$32$lambda$9$$inlined$sortedBy$1
                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // java.util.Comparator
                                            public final int compare(T t, T t2) {
                                                return ComparisonsKt.compareValues(Double.valueOf(((Point) t).f1910y), Double.valueOf(((Point) t2).f1910y));
                                            }
                                        }), i2), new Comparator() { // from class: com.example.xie.workbench.fonts.PhotoSampler$templateCells$lambda$32$lambda$9$$inlined$sortedBy$2
                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // java.util.Comparator
                                            public final int compare(T t, T t2) {
                                                return ComparisonsKt.compareValues(Double.valueOf(((Point) t).f1909x), Double.valueOf(((Point) t2).f1909x));
                                            }
                                        }), (Iterable) CollectionsKt.sortedWith(CollectionsKt.drop(ArraysKt.sortedWith(array2, new Comparator() { // from class: com.example.xie.workbench.fonts.PhotoSampler$templateCells$lambda$32$lambda$9$$inlined$sortedBy$3
                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // java.util.Comparator
                                            public final int compare(T t, T t2) {
                                                return ComparisonsKt.compareValues(Double.valueOf(((Point) t).f1910y), Double.valueOf(((Point) t2).f1910y));
                                            }
                                        }), i2), new Comparator() { // from class: com.example.xie.workbench.fonts.PhotoSampler$templateCells$lambda$32$lambda$9$$inlined$sortedByDescending$1
                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // java.util.Comparator
                                            public final int compare(T t, T t2) {
                                                return ComparisonsKt.compareValues(Double.valueOf(((Point) t2).f1909x), Double.valueOf(((Point) t).f1909x));
                                            }
                                        }));
                                        Intrinsics.checkNotNull(rectBoundingRect);
                                        Cell cell2 = new Cell(listPlus, rectBoundingRect, dAbs, 0.0d, 0.0d, 24, null);
                                        ArrayList arrayList3 = new ArrayList(array2.length);
                                        int length = array2.length;
                                        for (int i3 = i; i3 < length; i3++) {
                                            arrayList3.add(Double.valueOf(array2[i3].f1909x));
                                        }
                                        cell2.setX(CollectionsKt.averageOfDouble(arrayList3));
                                        ArrayList arrayList4 = new ArrayList(array2.length);
                                        int length2 = array2.length;
                                        int i4 = i;
                                        while (i4 < length2) {
                                            arrayList4.add(Double.valueOf(array2[i4].f1910y));
                                            i4++;
                                            array2 = array2;
                                        }
                                        cell2.setY(CollectionsKt.averageOfDouble(arrayList4));
                                        Iterator it2 = arrayList2.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                cell = cell2;
                                                next = null;
                                                break;
                                            }
                                            next = it2.next();
                                            Cell cell3 = (Cell) next;
                                            cell = cell2;
                                            if (Math.abs(cell3.getX() - cell2.getX()) < ((double) rectBoundingRect.width) * 0.25d && Math.abs(cell3.getY() - cell.getY()) < ((double) rectBoundingRect.height) * 0.25d) {
                                                break;
                                            }
                                            cell2 = cell;
                                        }
                                        Cell cell4 = (Cell) next;
                                        if (cell4 == null) {
                                            arrayList2.add(cell);
                                        } else if (cell4.getArea() < dAbs) {
                                            arrayList2.remove(cell4);
                                            arrayList2.add(cell);
                                        }
                                    }
                                }
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                        mats2.close();
                        i = 0;
                        i2 = 2;
                        z = true;
                    } catch (Throwable th) {
                        mats2.close();
                        throw th;
                    }
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    ((MatOfPoint) it3.next()).release();
                }
                if (arrayList2.size() != 40) {
                    throw new IllegalArgumentException("未可靠识别完整8列5行书写框，请重拍并保留全部边框".toString());
                }
                ArrayList<Cell> arrayList5 = arrayList2;
                int i5 = 10;
                ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
                for (Cell cell5 : arrayList5) {
                    arrayList6.add(Double.valueOf(Math.atan2(cell5.getCorners().get(1).f1910y - cell5.getCorners().get(0).f1910y, cell5.getCorners().get(1).f1909x - cell5.getCorners().get(0).f1909x)));
                }
                double dDoubleValue = ((Number) CollectionsKt.sorted(arrayList6).get(20)).doubleValue();
                if (Math.abs(dDoubleValue) > 0.2617993877991494d) {
                    throw new IllegalArgumentException("模板倾斜过大，请正向拍摄".toString());
                }
                for (Cell cell6 : arrayList2) {
                    double x2 = cell6.getX();
                    double y = cell6.getY();
                    cell6.setX((Math.cos(dDoubleValue) * x2) + (Math.sin(dDoubleValue) * y));
                    cell6.setY(((-x2) * Math.sin(dDoubleValue)) + (y * Math.cos(dDoubleValue)));
                }
                ArrayList arrayList7 = arrayList2;
                ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
                Iterator it4 = arrayList7.iterator();
                while (it4.hasNext()) {
                    arrayList8.add(Integer.valueOf(((Cell) it4.next()).getBounds().width));
                }
                int iIntValue = ((Number) CollectionsKt.sorted(arrayList8).get(20)).intValue();
                ArrayList arrayList9 = arrayList2;
                ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList9, 10));
                Iterator it5 = arrayList9.iterator();
                while (it5.hasNext()) {
                    arrayList10.add(Integer.valueOf(((Cell) it5.next()).getBounds().height));
                }
                int iIntValue2 = ((Number) CollectionsKt.sorted(arrayList10).get(20)).intValue();
                ArrayList<Cell> arrayList11 = arrayList2;
                if (!(arrayList11 instanceof Collection) || !arrayList11.isEmpty()) {
                    for (Cell cell7 : arrayList11) {
                        double d3 = iIntValue;
                        double d4 = d3 * 0.72d;
                        double d5 = d3 * 1.28d;
                        double d6 = cell7.getBounds().width;
                        if (d4 <= d6 && d6 <= d5) {
                            double d7 = iIntValue2;
                            double d8 = d7 * 0.72d;
                            double d9 = d7 * 1.28d;
                            double d10 = cell7.getBounds().height;
                            if (d8 > d10 || d10 > d9) {
                            }
                        }
                        throw new IllegalArgumentException("书写框变形过大，请正向重拍".toString());
                    }
                }
                char c = '\b';
                List listChunked = CollectionsKt.chunked(CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.example.xie.workbench.fonts.PhotoSampler$templateCells$lambda$32$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Double.valueOf(((PhotoSampler.Cell) t).getY()), Double.valueOf(((PhotoSampler.Cell) t2).getY()));
                    }
                }), 8);
                ArrayList arrayList12 = new ArrayList();
                Iterator it6 = listChunked.iterator();
                while (it6.hasNext()) {
                    CollectionsKt.addAll(arrayList12, CollectionsKt.sortedWith((List) it6.next(), new Comparator() { // from class: com.example.xie.workbench.fonts.PhotoSampler$templateCells$lambda$32$lambda$21$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Double.valueOf(((PhotoSampler.Cell) t).getX()), Double.valueOf(((PhotoSampler.Cell) t2).getX()));
                        }
                    }));
                }
                ArrayList arrayList13 = arrayList12;
                Iterator it7 = CollectionsKt.chunked(arrayList13, 8).iterator();
                double d11 = 0.0d;
                int i6 = 0;
                while (it7.hasNext()) {
                    Object next2 = it7.next();
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    List list = (List) next2;
                    List list2 = list;
                    char c2 = c;
                    ArrayList arrayList14 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, i5));
                    Iterator it8 = list2.iterator();
                    while (it8.hasNext()) {
                        arrayList14.add(Double.valueOf(((Cell) it8.next()).getY()));
                    }
                    double dAverageOfDouble = CollectionsKt.averageOfDouble(arrayList14);
                    Iterator it9 = list.iterator();
                    if (!it9.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    double y2 = ((Cell) it9.next()).getY();
                    while (it9.hasNext()) {
                        y2 = Math.max(y2, ((Cell) it9.next()).getY());
                        list = list;
                    }
                    List list3 = list;
                    Iterator it10 = list3.iterator();
                    if (!it10.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    double d12 = y2;
                    Iterator it11 = it7;
                    double y3 = ((Cell) it10.next()).getY();
                    while (it10.hasNext()) {
                        y3 = Math.min(y3, ((Cell) it10.next()).getY());
                        d11 = d11;
                    }
                    double d13 = d11;
                    double d14 = iIntValue2;
                    if (d12 - y3 <= d14 * 0.8d) {
                        double d15 = 0.85d;
                        if (i6 != 0) {
                            double d16 = d14 * 0.85d;
                            double d17 = d14 * 1.9d;
                            double d18 = dAverageOfDouble - d13;
                            if (d16 <= d18 && d18 <= d17) {
                                listZipWithNext = CollectionsKt.zipWithNext(list3);
                                if ((listZipWithNext instanceof Collection) || !listZipWithNext.isEmpty()) {
                                    for (Pair pair : listZipWithNext) {
                                        double d19 = d15;
                                        double d20 = iIntValue;
                                        d = d20 * d19;
                                        double d21 = d20 * 1.95d;
                                        x = ((Cell) pair.component2()).getX() - ((Cell) pair.component1()).getX();
                                        if (d > x && x <= d21) {
                                            d15 = d19;
                                        }
                                    }
                                }
                                it7 = it11;
                                d11 = dAverageOfDouble;
                                i6 = i7;
                                i5 = 10;
                                c = c2;
                            }
                        } else {
                            listZipWithNext = CollectionsKt.zipWithNext(list3);
                            if (listZipWithNext instanceof Collection) {
                            }
                            while (r7.hasNext()) {
                                double d110 = d15;
                                double d22 = iIntValue;
                                d = d22 * d110;
                                double d23 = d22 * 1.95d;
                                x = ((Cell) pair.component2()).getX() - ((Cell) pair.component1()).getX();
                                if (d > x) {
                                }
                            }
                            it7 = it11;
                            d11 = dAverageOfDouble;
                            i6 = i7;
                            i5 = 10;
                            c = c2;
                        }
                    }
                    throw new IllegalArgumentException("书写框排列不完整，请重拍".toString());
                }
                Iterable intRange = new IntRange(0, 7);
                if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
                    Iterator it12 = intRange.iterator();
                    while (it12.hasNext()) {
                        int iNextInt = ((IntIterator) it12).nextInt();
                        IntRange intRange2 = new IntRange(0, 4);
                        ArrayList arrayList15 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange2, 10));
                        Iterator<Integer> it13 = intRange2.iterator();
                        while (it13.hasNext()) {
                            arrayList15.add(Double.valueOf(((Cell) arrayList13.get((((IntIterator) it13).nextInt() * 8) + iNextInt)).getX()));
                        }
                        ArrayList arrayList16 = arrayList15;
                        if (CollectionsKt.maxOrThrow((Iterable<Double>) arrayList16) - CollectionsKt.minOrThrow((Iterable<Double>) arrayList16) > ((double) iIntValue) * 0.8d) {
                            throw new IllegalArgumentException("书写框列对齐失败，请重拍".toString());
                        }
                    }
                }
                mats.close();
                return arrayList13;
            } catch (Throwable th2) {
                Iterator it14 = arrayList.iterator();
                while (it14.hasNext()) {
                    ((MatOfPoint) it14.next()).release();
                }
                throw th2;
            }
        } catch (Throwable th3) {
            mats.close();
            throw th3;
        }
    }

    public final List<Rect> articleLines$app(Mat mask) {
        Object obj;
        Mat mask2 = mask;
        Intrinsics.checkNotNullParameter(mask2, "mask");
        Mats mats = new Mats();
        try {
            int iRows = mask2.rows();
            int[] iArr = new int[iRows];
            char c = 0;
            for (int i = 0; i < iRows; i++) {
                Mat matRow = mask2.row(i);
                Intrinsics.checkNotNullExpressionValue(matRow, "row(...)");
                iArr[i] = Core.countNonZero(mats.keep(matRow));
            }
            int iMax = Math.max(3, MathKt.roundToInt(((double) ArraysKt.maxOrThrow(iArr)) * 0.1d));
            int i2 = 2;
            int iMax2 = Math.max(2, mask2.rows() / 350);
            int iMax3 = Math.max(5, mask2.rows() / 220);
            ArrayList arrayList = new ArrayList();
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = -1;
            Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = -1;
            int i3 = 0;
            while (i3 < iRows) {
                if (iArr[i3] >= iMax) {
                    if (intRef.element < 0) {
                        intRef.element = i3;
                    }
                    intRef2.element = i3;
                } else if (intRef.element >= 0 && i3 - intRef2.element > iMax2) {
                    articleLines$lambda$65$addLine(intRef, intRef2, iMax3, mask2, this, arrayList);
                    intRef.element = -1;
                }
                i3++;
                mask2 = mask;
            }
            articleLines$lambda$65$addLine(intRef, intRef2, iMax3, mask2, this, arrayList);
            if (arrayList.size() >= 2) {
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(Integer.valueOf(((Rect) it.next()).height));
                }
                double dIntValue = ((Number) CollectionsKt.sorted(arrayList3).get((arrayList.size() * 2) / 3)).intValue();
                int iMax4 = Math.max(iMax2 * 2, MathKt.roundToInt(0.16d * dIntValue));
                int i4 = 0;
                while (i4 < arrayList.size()) {
                    Rect rect = (Rect) arrayList.get(i4);
                    if (rect.height > 0.3d * dIntValue) {
                        i4++;
                    } else {
                        Integer[] numArr = new Integer[i2];
                        numArr[c] = Integer.valueOf(i4 - 1);
                        int i5 = i4 + 1;
                        numArr[1] = Integer.valueOf(i5);
                        List listListOf = CollectionsKt.listOf((Object[]) numArr);
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj2 : listListOf) {
                            int iIntValue = ((Number) obj2).intValue();
                            if (iIntValue >= 0 && iIntValue < arrayList.size()) {
                                arrayList4.add(obj2);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj3 : arrayList4) {
                            Rect rect2 = (Rect) arrayList.get(((Number) obj3).intValue());
                            int iMax5 = Math.max((rect2.f1915y - rect.f1915y) - rect.height, (rect.f1915y - rect2.f1915y) - rect2.height);
                            int iMin = Math.min(rect2.f1914x + rect2.width, rect.f1914x + rect.width) - Math.max(rect2.f1914x, rect.f1914x);
                            if (rect2.height >= 0.45d * dIntValue && iMax5 <= iMax4 && iMin >= ((double) Math.min(rect2.width, rect.width)) * 0.5d) {
                                arrayList5.add(obj3);
                            }
                        }
                        Iterator it2 = arrayList5.iterator();
                        if (it2.hasNext()) {
                            Object next = it2.next();
                            if (it2.hasNext()) {
                                Rect rect3 = (Rect) arrayList.get(((Number) next).intValue());
                                int iMax6 = Math.max((rect3.f1915y - rect.f1915y) - rect.height, (rect.f1915y - rect3.f1915y) - rect3.height);
                                do {
                                    Object next2 = it2.next();
                                    Rect rect4 = (Rect) arrayList.get(((Number) next2).intValue());
                                    int iMax7 = Math.max((rect4.f1915y - rect.f1915y) - rect.height, (rect.f1915y - rect4.f1915y) - rect4.height);
                                    if (iMax6 > iMax7) {
                                        next = next2;
                                        iMax6 = iMax7;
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
                            int iMin2 = Math.min(rect5.f1914x, rect.f1914x);
                            int iMin3 = Math.min(rect5.f1915y, rect.f1915y);
                            arrayList.set(num.intValue(), new Rect(iMin2, iMin3, Math.max(rect5.f1914x + rect5.width, rect.f1914x + rect.width) - iMin2, Math.max(rect5.f1915y + rect5.height, rect.f1915y + rect.height) - iMin3));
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
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    private final PhotoSample candidate(char c, byte[] bytes, int w, int h, boolean matching) {
        boolean z;
        float f;
        float y;
        float x;
        boolean z2 = false;
        int i = 0;
        for (byte b : bytes) {
            if (b != 0) {
                i++;
            }
        }
        float length = i / bytes.length;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        int length2 = bytes.length;
        int[] iArr = new int[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            iArr[i2] = bytes[i2] != 0 ? -16777216 : -1;
        }
        bitmapCreateBitmap.setPixels(iArr, 0, w, 0, 0, w, h);
        int length3 = bytes.length;
        boolean[] zArr = new boolean[length3];
        int i3 = 0;
        while (true) {
            z = true;
            boolean z3 = true;
            if (i3 >= length3) {
                break;
            }
            if (bytes[i3] == 0) {
                z3 = false;
            }
            zArr[i3] = z3;
            i3++;
        }
        List<PenStroke> listTrace = SkeletonPaths.INSTANCE.trace(zArr, w, h, false);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listTrace) {
            double dHypot = 0.0d;
            for (Pair pair : CollectionsKt.zipWithNext(((PenStroke) obj).getPoints())) {
                PenPoint penPoint = (PenPoint) pair.component1();
                PenPoint penPoint2 = (PenPoint) pair.component2();
                dHypot += Math.hypot(penPoint.getX() - penPoint2.getX(), penPoint.getY() - penPoint2.getY());
            }
            if (dHypot >= ((double) Math.min(w, h)) * 0.018d) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            List<PenPoint> points = ((PenStroke) it.next()).getPoints();
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(points, 10));
            for (PenPoint penPoint3 : points) {
                arrayList4.add(new PenPoint(penPoint3.getX() / Math.max(1, w - 1), penPoint3.getY() / Math.max(1, h - 1)));
            }
            arrayList3.add(arrayList4);
        }
        ?? mutableList = CollectionsKt.toMutableList((Collection) arrayList3);
        ArrayList arrayList5 = new ArrayList();
        Object objLast = null;
        while (!((Collection) mutableList).isEmpty()) {
            float f2 = Float.MAX_VALUE;
            boolean z4 = z2;
            boolean z5 = z4 ? 1 : 0;
            int i4 = z5 ? 1 : 0;
            ?? r7 = z4;
            for (Object obj2 : (Iterable) mutableList) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List list = (List) obj2;
                Boolean[] boolArr = new Boolean[2];
                boolArr[z2 ? 1 : 0] = Boolean.valueOf(z2);
                boolArr[z ? 1 : 0] = Boolean.valueOf(z);
                Iterator it2 = CollectionsKt.listOf((Object[]) boolArr).iterator();
                ?? r8 = r7;
                while (it2.hasNext()) {
                    boolean zBooleanValue = ((Boolean) it2.next()).booleanValue();
                    PenPoint penPoint4 = (PenPoint) (zBooleanValue ? CollectionsKt.last(list) : CollectionsKt.first(list));
                    PenPoint penPoint5 = (PenPoint) objLast;
                    if (penPoint5 != null) {
                        f = length;
                        it2 = it2;
                        y = (float) Math.hypot(penPoint4.getX() - penPoint5.getX(), penPoint4.getY() - penPoint5.getY());
                        x = penPoint4.getY() + 0.12f < penPoint5.getY() ? 0.08f : 0.0f;
                    } else {
                        it2 = it2;
                        f = length;
                        y = penPoint4.getY() * 0.62f;
                        x = penPoint4.getX() * 0.38f;
                    }
                    float f3 = y + x;
                    if (f3 < f2) {
                        f2 = f3;
                        r8 = i4;
                        z5 = zBooleanValue;
                    }
                    length = f;
                    z = true;
                    z2 = false;
                    r8 = r8;
                }
                i4 = i5;
                r7 = r8;
            }
            float f4 = length;
            List listReversed = (List) mutableList.remove(r7);
            if (z5) {
                listReversed = CollectionsKt.reversed(listReversed);
            }
            List list2 = listReversed;
            arrayList5.add(new PenStroke(list2, null, null, 0, 14, null));
            objLast = CollectionsKt.last((List<? extends Object>) list2);
            length = f4;
            z = true;
            z2 = false;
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
        InkBounds inkBoundsBounds = GlyphGeometryKt.bounds(arrayList5);
        if (inkBoundsBounds == null || inkBoundsBounds.getRight() - inkBoundsBounds.getLeft() < 0.16f || inkBoundsBounds.getBottom() - inkBoundsBounds.getTop() < 0.16f) {
            f6 -= 0.22f;
        }
        return new PhotoSample(c, arrayList5, RangesKt.coerceIn(f6, 0.0f, 0.82f), bitmapCreateBitmap, matching, false, (char) 0, 96, null);
    }
}
