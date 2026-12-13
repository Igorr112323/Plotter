package com.example.xie.workbench.fondant;

import android.graphics.Bitmap;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.PageParameters;
import com.example.xie.workbench.writing.GlyphGeometryKt;
import com.example.xie.workbench.writing.InkBounds;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.JobKt;
import org.opencv.android.OpenCVLoader;
import org.opencv.android.Utils;
import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.MatOfPoint;
import org.opencv.core.MatOfPoint2f;
import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.core.Size;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: compiled from: FondantEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J,\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\fH\u0002J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0017H\u0002J\u0018\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u0011H\u0002J*\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u00102\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010\"J\"\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\u00102\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010H\u0082@¢\u0006\u0002\u0010$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, m444d2 = {"Lcom/example/xie/workbench/fondant/FondantEngine;", "", "files", "Lcom/example/xie/workbench/fondant/FondantFiles;", "<init>", "(Lcom/example/xie/workbench/fondant/FondantFiles;)V", "recognize", "Lcom/example/xie/workbench/fondant/FondantRecognition;", "draft", "Lcom/example/xie/workbench/EditorDraft;", "(Lcom/example/xie/workbench/EditorDraft;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "score", "", "mask", "Lorg/opencv/core/Mat;", "cornerCurve", "", "Lcom/example/xie/workbench/writing/PenPoint;", "points", "Lorg/opencv/core/Point;", "scale", "ppm", "simplify", "Lcom/example/xie/workbench/writing/PenStroke;", "stroke", "tolerance", "", "length", OperatorName.CLOSE_AND_STROKE, "distance", PDPageLabelRange.STYLE_LETTERS_LOWER, OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "merge", "strokes", "(Ljava/util/List;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "optimize", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class FondantEngine {
    public static final int $stable = 8;
    private final FondantFiles files;

    /* JADX INFO: renamed from: com.example.xie.workbench.fondant.FondantEngine$recognize$1 */
    /* JADX INFO: compiled from: FondantEngine.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fondant.FondantEngine", m455f = "FondantEngine.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, m457l = {113, 113}, m458m = "recognize", m459n = {"draft", "p", OperatorName.FILL_NON_ZERO, "bitmap", "owned", "rgba", "gray", "quick", "shortest", "scale", "enlarged", "blur", "prepared", "global", "mask", "contours", "hierarchy", "paths", "bounds", "mapped", "otsu", "effective", "ppm", "minimum", "epsilon", "draft", "p", OperatorName.FILL_NON_ZERO, "bitmap", "owned", "rgba", "gray", "quick", "shortest", "scale", "enlarged", "blur", "prepared", "global", "mask", "contours", "hierarchy", "paths", "bounds", "mapped", "otsu", "effective", "ppm", "minimum", "epsilon"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "I$0", "I$1", "D$0", "D$1", "D$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "I$0", "I$1", "D$0", "D$1", "D$2"})
    static final class C19551 extends ContinuationImpl {
        double D$0;
        double D$1;
        double D$2;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$17;
        Object L$18;
        Object L$19;
        Object L$2;
        Object L$20;
        Object L$21;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C19551(Continuation<? super C19551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FondantEngine.this.recognize(null, this);
        }
    }

    public FondantEngine(FondantFiles files) {
        Intrinsics.checkNotNullParameter(files, "files");
        this.files = files;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0549 A[Catch: all -> 0x0610, TryCatch #0 {all -> 0x0610, blocks: (B:119:0x0541, B:121:0x0549, B:124:0x0582, B:129:0x059a), top: B:284:0x0541 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0573  */
    /* JADX WARN: Code duplicated, block: B:124:0x0582 A[Catch: all -> 0x0610, TRY_LEAVE, TryCatch #0 {all -> 0x0610, blocks: (B:119:0x0541, B:121:0x0549, B:124:0x0582, B:129:0x059a), top: B:284:0x0541 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x058e A[Catch: all -> 0x0ad3, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0ad3, blocks: (B:43:0x01e5, B:45:0x0202, B:46:0x0205, B:48:0x0230, B:49:0x023e, B:59:0x025d, B:60:0x025f, B:62:0x0263, B:64:0x026e, B:66:0x0277, B:70:0x0293, B:72:0x02a2, B:74:0x0341, B:77:0x034a, B:79:0x0350, B:81:0x0356, B:84:0x0360, B:86:0x0368, B:95:0x0418, B:98:0x0442, B:99:0x04b4, B:102:0x04c7, B:104:0x04de, B:106:0x04ec, B:108:0x04f0, B:110:0x04ff, B:112:0x050c, B:117:0x052b, B:138:0x05f6, B:139:0x05fd, B:127:0x058e, B:134:0x05dd, B:143:0x0614, B:144:0x061a, B:146:0x062d, B:148:0x0645, B:150:0x0660, B:151:0x06b4, B:153:0x06ba, B:155:0x06d1, B:157:0x06e1, B:159:0x06e5, B:161:0x06f4, B:163:0x0701, B:169:0x0724, B:202:0x080a, B:203:0x0815, B:207:0x0829, B:208:0x082f, B:191:0x07d1, B:198:0x0802, B:209:0x0830, B:210:0x0839, B:211:0x083a, B:213:0x0846, B:239:0x08df, B:240:0x08f5, B:242:0x08fb, B:243:0x090d, B:214:0x084d, B:220:0x0861, B:223:0x0876, B:225:0x0889, B:227:0x0899, B:229:0x089f, B:231:0x08a5, B:232:0x08a9, B:233:0x08bf, B:235:0x08c5, B:237:0x08d8, B:238:0x08dc, B:224:0x087c, B:221:0x0867, B:270:0x0ac9, B:271:0x0ad2, B:87:0x0375, B:90:0x03dc, B:94:0x03f7, B:52:0x024b, B:55:0x0253), top: B:288:0x01e5 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x059a A[Catch: all -> 0x0610, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0610, blocks: (B:119:0x0541, B:121:0x0549, B:124:0x0582, B:129:0x059a), top: B:284:0x0541 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x05c9 A[Catch: all -> 0x05e1, TRY_LEAVE, TryCatch #1 {all -> 0x05e1, blocks: (B:131:0x05bf, B:133:0x05c9), top: B:286:0x05bf }] */
    /* JADX WARN: Code duplicated, block: B:137:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:252:0x0a58  */
    /* JADX WARN: Code duplicated, block: B:256:0x0a73 A[Catch: all -> 0x0093, LOOP:0: B:254:0x0a6d->B:256:0x0a73, LOOP_END, TryCatch #3 {all -> 0x0093, blocks: (B:13:0x008c, B:253:0x0a5e, B:254:0x0a6d, B:256:0x0a73, B:259:0x0a8b, B:266:0x0ab8, B:267:0x0ac4), top: B:289:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:259:0x0a8b A[Catch: all -> 0x0093, TRY_LEAVE, TryCatch #3 {all -> 0x0093, blocks: (B:13:0x008c, B:253:0x0a5e, B:254:0x0a6d, B:256:0x0a73, B:259:0x0a8b, B:266:0x0ab8, B:267:0x0ac4), top: B:289:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:263:0x0aaa A[LOOP:1: B:261:0x0aa4->B:263:0x0aaa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:266:0x0ab8 A[Catch: all -> 0x0093, TRY_ENTER, TryCatch #3 {all -> 0x0093, blocks: (B:13:0x008c, B:253:0x0a5e, B:254:0x0a6d, B:256:0x0a73, B:259:0x0a8b, B:266:0x0ab8, B:267:0x0ac4), top: B:289:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object recognize(EditorDraft editorDraft, Continuation<? super FondantRecognition> continuation) throws Exception {
        C19551 c19551;
        Bitmap bitmap;
        Bitmap bitmap2;
        List list;
        Mat mat;
        int i;
        int i2;
        FondantWorkspace fondantWorkspace;
        Ref.IntRef intRef;
        Mat mat2;
        Mat mat3;
        int i3;
        Mat mat4;
        Mat mat5;
        FondantWorkspace fondantWorkspace2;
        Mat mat6;
        Mat mat7;
        Mat mat8;
        List list2;
        Mat mat9;
        String str;
        FondantEngine fondantEngine;
        List listEmptyList;
        C19551 c19552;
        int i4;
        double d;
        Object obj;
        EditorDraft editorDraft2;
        Object obj2;
        int i5;
        List list3;
        List list4;
        List list5;
        InkBounds inkBounds;
        FondantGeometry fondantGeometry;
        Mat mat10;
        Mat mat11;
        Mat mat12;
        FondantWorkspace fondantWorkspace3;
        double d2;
        PageParameters pageParameters;
        Ref.IntRef intRef2;
        double d3;
        double d4;
        MatOfPoint2f matOfPoint2f;
        MatOfPoint2f matOfPoint2f2;
        MatOfPoint2f matOfPoint2f3;
        MatOfPoint2f matOfPoint2f4;
        int i6;
        MatOfPoint2f matOfPoint2f5;
        double d5;
        String str2;
        int i7;
        MatOfPoint2f matOfPoint2f6;
        MatOfPoint2f matOfPoint2f7;
        MatOfPoint2f matOfPoint2f8;
        MatOfPoint2f matOfPoint2f9;
        Object obj3;
        PageParameters pageParameters2;
        double d6;
        double d7;
        List<PenPoint> listCornerCurve;
        PageParameters pageParameters3;
        int i8;
        FondantGeometry fondantGeometry2;
        List<PenStroke> listMoveToOrigin;
        Iterator<T> it;
        long size;
        Iterator it2;
        if (continuation instanceof C19551) {
            c19551 = (C19551) continuation;
            if ((c19551.label & Integer.MIN_VALUE) != 0) {
                c19551.label -= Integer.MIN_VALUE;
            } else {
                c19551 = new C19551(continuation);
            }
        } else {
            c19551 = new C19551(continuation);
        }
        C19551 c19553 = c19551;
        Object objOptimize = c19553.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i9 = c19553.label;
        int i10 = 1;
        if (i9 == 0) {
            ResultKt.throwOnFailure(objOptimize);
            PageParameters parameters = editorDraft.getParameters();
            FondantWorkspace fondantWorkspaceValidate = editorDraft.getFondant().validate();
            if (Math.abs(parameters.getWidth()) <= Float.MAX_VALUE && Math.abs(parameters.getHeight()) <= Float.MAX_VALUE) {
                float width = parameters.getWidth();
                if (1.0f <= width && width <= 1000.0f) {
                    float height = parameters.getHeight();
                    if (1.0f <= height && height <= 1000.0f) {
                        if (fondantWorkspaceValidate.getEmpty()) {
                            return new FondantRecognition(CollectionsKt.emptyList(), parameters.getWidth(), parameters.getHeight(), fondantWorkspaceValidate.getThreshold(), FondantGeometry.INSTANCE.hash(CollectionsKt.emptyList()));
                        }
                        if (!OpenCVLoader.initLocal()) {
                            throw new IllegalStateException("识别引擎无法加载，请重新安装 Debug 版".toString());
                        }
                        bitmap = this.files.bitmap(editorDraft);
                        ArrayList arrayList = new ArrayList();
                        try {
                            JobKt.ensureActive(c19553.getContext());
                            Mat matRecognize$mat = recognize$mat(arrayList);
                            Utils.bitmapToMat(bitmap, matRecognize$mat);
                            Mat matRecognize$mat2 = recognize$mat(arrayList);
                            Imgproc.cvtColor(matRecognize$mat, matRecognize$mat2, 11);
                            if (fondantWorkspaceValidate.getInvert()) {
                                Core.bitwise_not(matRecognize$mat2, matRecognize$mat2);
                            }
                            Mat matRecognize$mat3 = recognize$mat(arrayList);
                            Imgproc.threshold(matRecognize$mat2, matRecognize$mat3, 0.0d, 255.0d, 9);
                            mat = matRecognize$mat3;
                            Ref.IntRef intRef3 = new Ref.IntRef();
                            intRef3.element = Math.min(matRecognize$mat2.cols(), matRecognize$mat2.rows());
                            if (Core.countNonZero(mat) > 0) {
                                Rect rectBoundingRect = Imgproc.boundingRect(mat);
                                intRef3.element = Math.min(rectBoundingRect.width, rectBoundingRect.height);
                            }
                            Ref.IntRef intRef4 = new Ref.IntRef();
                            if (intRef3.element < 64) {
                                i = 4;
                            } else if (intRef3.element < 120) {
                                i = 3;
                            } else {
                                i = intRef3.element < 220 ? 2 : 1;
                            }
                            intRef4.element = i;
                            while (true) {
                                if (intRef4.element <= i10) {
                                    i2 = i10;
                                    fondantWorkspace = fondantWorkspaceValidate;
                                    break;
                                }
                                if (matRecognize$mat2.cols() * intRef4.element <= 4096 && matRecognize$mat2.rows() * intRef4.element <= 4096) {
                                    i2 = i10;
                                    fondantWorkspace = fondantWorkspaceValidate;
                                    if (matRecognize$mat2.total() * ((long) intRef4.element) * ((long) intRef4.element) <= 16000000) {
                                        break;
                                    }
                                } else {
                                    i2 = i10;
                                    fondantWorkspace = fondantWorkspaceValidate;
                                }
                                intRef4.element--;
                                i10 = i2;
                                fondantWorkspaceValidate = fondantWorkspace;
                            }
                            Mat matRecognize$mat4 = recognize$mat(arrayList);
                            Imgproc.resize(matRecognize$mat2, matRecognize$mat4, new Size(matRecognize$mat2.cols() * intRef4.element, matRecognize$mat2.rows() * intRef4.element), 0.0d, 0.0d, 2);
                            Mat matRecognize$mat5 = recognize$mat(arrayList);
                            intRef = intRef3;
                            mat2 = matRecognize$mat;
                            mat3 = matRecognize$mat2;
                            Imgproc.GaussianBlur(matRecognize$mat4, matRecognize$mat5, new Size(0.0d, 0.0d), Math.max(0.8d, ((((double) fondantWorkspace.getSmoothing()) * 0.1d) + 0.75d) * ((double) intRef4.element)));
                            Mat matRecognize$mat6 = recognize$mat(arrayList);
                            Core.addWeighted(matRecognize$mat4, 1.22d, matRecognize$mat5, -0.22d, 0.0d, matRecognize$mat6);
                            Mat matRecognize$mat7 = recognize$mat(arrayList);
                            int iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(Imgproc.threshold(matRecognize$mat6, matRecognize$mat7, 0.0d, 255.0d, 9)), 0, 255);
                            int threshold = (fondantWorkspace.getEstimate() || fondantWorkspace.getMethod() != ThresholdMethod.MANUAL) ? iCoerceIn : fondantWorkspace.getThreshold();
                            if (fondantWorkspace.getEstimate() || fondantWorkspace.getMethod() == ThresholdMethod.MANUAL) {
                                i3 = iCoerceIn;
                                mat4 = matRecognize$mat4;
                                mat5 = matRecognize$mat5;
                                fondantWorkspace2 = fondantWorkspace;
                                Mat matRecognize$mat8 = recognize$mat(arrayList);
                                mat6 = matRecognize$mat6;
                                Imgproc.threshold(mat6, matRecognize$mat8, threshold, 255.0d, 1);
                                recognize$clean(fondantWorkspace2, arrayList, matRecognize$mat8);
                                mat7 = matRecognize$mat8;
                            } else {
                                if (fondantWorkspace.getMethod() == ThresholdMethod.OTSU) {
                                    fondantWorkspace2 = fondantWorkspace;
                                    recognize$clean(fondantWorkspace2, arrayList, matRecognize$mat7);
                                    i3 = iCoerceIn;
                                    mat4 = matRecognize$mat4;
                                    mat5 = matRecognize$mat5;
                                } else {
                                    fondantWorkspace2 = fondantWorkspace;
                                    i3 = iCoerceIn;
                                    mat4 = matRecognize$mat4;
                                    mat5 = matRecognize$mat5;
                                    double dMax = Math.max(31, Math.min(301, ((Math.min(matRecognize$mat6.cols(), matRecognize$mat6.rows()) / 2) * 2) + 1));
                                    Mat structuringElement = Imgproc.getStructuringElement(2, new Size(dMax, dMax));
                                    Intrinsics.checkNotNull(structuringElement);
                                    arrayList.add(structuringElement);
                                    Mat matRecognize$mat9 = recognize$mat(arrayList);
                                    Imgproc.morphologyEx(matRecognize$mat6, matRecognize$mat9, 3, structuringElement);
                                    Mat matRecognize$mat10 = recognize$mat(arrayList);
                                    Core.subtract(matRecognize$mat9, matRecognize$mat6, matRecognize$mat10);
                                    Mat matRecognize$mat11 = recognize$mat(arrayList);
                                    Imgproc.threshold(matRecognize$mat10, matRecognize$mat11, 0.0d, 255.0d, 8);
                                    recognize$clean(fondantWorkspace2, arrayList, matRecognize$mat11);
                                    if (fondantWorkspace2.getMethod() != ThresholdMethod.ADAPTIVE) {
                                        recognize$clean(fondantWorkspace2, arrayList, matRecognize$mat7);
                                        if (score(matRecognize$mat11) > score(matRecognize$mat7) + 8.0d) {
                                        }
                                    }
                                    mat6 = matRecognize$mat6;
                                    mat7 = matRecognize$mat11;
                                }
                                mat6 = matRecognize$mat6;
                                mat7 = matRecognize$mat7;
                            }
                            JobKt.ensureActive(c19553.getContext());
                            ArrayList arrayList2 = new ArrayList();
                            Mat matRecognize$mat12 = recognize$mat(arrayList);
                            Imgproc.findContours(mat7, arrayList2, matRecognize$mat12, 2, i2);
                            arrayList.addAll(arrayList2);
                            if (arrayList2.size() > 20000) {
                                throw new IllegalArgumentException("轮廓过多，请调整阈值或框选更简单的素材".toString());
                            }
                            mat8 = matRecognize$mat12;
                            double dMax2 = Math.max(0.01d, Math.min(((double) bitmap.getWidth()) / ((double) parameters.getWidth()), ((double) bitmap.getHeight()) / ((double) parameters.getHeight())));
                            list2 = arrayList2;
                            double dMax3 = ((double) intRef4.element) * Math.max(2.0d, ((double) fondantWorkspace2.getMinimum()) * dMax2);
                            double d8 = dMax2;
                            mat9 = matRecognize$mat7;
                            FondantWorkspace fondantWorkspace4 = fondantWorkspace2;
                            double dMax4 = Math.max(((double) intRef4.element) * 0.65d, Math.max(0.03d, fondantWorkspace2.getTolerance()) * d8 * ((double) intRef4.element));
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it3 = list2.iterator();
                            while (true) {
                                str = "toArray(...)";
                                if (!it3.hasNext()) {
                                    break;
                                }
                                MatOfPoint matOfPoint = (MatOfPoint) it3.next();
                                JobKt.ensureActive(c19553.getContext());
                                if (matOfPoint.total() >= 3) {
                                    Rect rectBoundingRect2 = Imgproc.boundingRect(matOfPoint);
                                    if (rectBoundingRect2.f1914x > 1 || rectBoundingRect2.f1915y > 1 || rectBoundingRect2.f1914x + rectBoundingRect2.width < mat7.cols() - 1 || rectBoundingRect2.f1915y + rectBoundingRect2.height < mat7.rows() - 1) {
                                        i7 = threshold;
                                        Point[] array = matOfPoint.toArray();
                                        matOfPoint2f6 = new MatOfPoint2f((Point[]) Arrays.copyOf(array, array.length));
                                        matOfPoint2f7 = new MatOfPoint2f();
                                        try {
                                            if (Imgproc.arcLength(matOfPoint2f6, true) >= dMax3) {
                                                d6 = dMax3;
                                                obj3 = coroutine_suspended;
                                                pageParameters2 = parameters;
                                                if (Math.abs(Imgproc.contourArea(matOfPoint)) < Math.max(((double) intRef4.element) * ((double) intRef4.element) * 2.0d, d6 * d6 * 0.08d)) {
                                                    Imgproc.approxPolyDP(matOfPoint2f6, matOfPoint2f7, dMax4, true);
                                                    if (matOfPoint2f7.total() < 3) {
                                                        Point[] array2 = matOfPoint2f7.toArray();
                                                        Intrinsics.checkNotNullExpressionValue(array2, "toArray(...)");
                                                        matOfPoint2f8 = matOfPoint2f6;
                                                        dMax4 = dMax4;
                                                        i7 = i7;
                                                        intRef4 = intRef4;
                                                        i3 = i3;
                                                        matOfPoint2f9 = matOfPoint2f7;
                                                        d7 = d8;
                                                        try {
                                                            listCornerCurve = cornerCurve(ArraysKt.toList(array2), intRef4.element, d7);
                                                            if (listCornerCurve.size() >= 4) {
                                                                arrayList3.add(new PenStroke(listCornerCurve, null, null, 0, 14, null));
                                                            }
                                                            matOfPoint2f8.release();
                                                            matOfPoint2f9.release();
                                                            d8 = d7;
                                                            intRef4 = intRef4;
                                                            i3 = i3;
                                                            threshold = i7;
                                                            dMax4 = dMax4;
                                                            coroutine_suspended = obj3;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            matOfPoint2f8.release();
                                                            matOfPoint2f9.release();
                                                            throw th;
                                                        }
                                                    } else {
                                                        matOfPoint2f6.release();
                                                        matOfPoint2f7.release();
                                                        coroutine_suspended = obj3;
                                                        threshold = i7;
                                                    }
                                                }
                                                dMax3 = d6;
                                                parameters = pageParameters2;
                                            } else {
                                                obj3 = coroutine_suspended;
                                                pageParameters2 = parameters;
                                                d6 = dMax3;
                                            }
                                            matOfPoint2f9 = matOfPoint2f7;
                                            d7 = d8;
                                            matOfPoint2f6.release();
                                            matOfPoint2f9.release();
                                            d8 = d7;
                                            intRef4 = intRef4;
                                            i3 = i3;
                                            threshold = i7;
                                            dMax4 = dMax4;
                                            coroutine_suspended = obj3;
                                            dMax3 = d6;
                                            parameters = pageParameters2;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            matOfPoint2f8 = matOfPoint2f6;
                                            matOfPoint2f9 = matOfPoint2f7;
                                        }
                                    } else {
                                        i7 = threshold;
                                        if (((double) rectBoundingRect2.width) * ((double) rectBoundingRect2.height) < mat7.total() * 0.95d) {
                                            Point[] array3 = matOfPoint.toArray();
                                            matOfPoint2f6 = new MatOfPoint2f((Point[]) Arrays.copyOf(array3, array3.length));
                                            matOfPoint2f7 = new MatOfPoint2f();
                                            if (Imgproc.arcLength(matOfPoint2f6, true) >= dMax3) {
                                                d6 = dMax3;
                                                obj3 = coroutine_suspended;
                                                pageParameters2 = parameters;
                                                if (Math.abs(Imgproc.contourArea(matOfPoint)) < Math.max(((double) intRef4.element) * ((double) intRef4.element) * 2.0d, d6 * d6 * 0.08d)) {
                                                    Imgproc.approxPolyDP(matOfPoint2f6, matOfPoint2f7, dMax4, true);
                                                    if (matOfPoint2f7.total() < 3) {
                                                        Point[] array4 = matOfPoint2f7.toArray();
                                                        Intrinsics.checkNotNullExpressionValue(array4, "toArray(...)");
                                                        matOfPoint2f8 = matOfPoint2f6;
                                                        dMax4 = dMax4;
                                                        i7 = i7;
                                                        intRef4 = intRef4;
                                                        i3 = i3;
                                                        matOfPoint2f9 = matOfPoint2f7;
                                                        d7 = d8;
                                                        listCornerCurve = cornerCurve(ArraysKt.toList(array4), intRef4.element, d7);
                                                        if (listCornerCurve.size() >= 4) {
                                                            arrayList3.add(new PenStroke(listCornerCurve, null, null, 0, 14, null));
                                                        }
                                                        matOfPoint2f8.release();
                                                        matOfPoint2f9.release();
                                                        d8 = d7;
                                                        intRef4 = intRef4;
                                                        i3 = i3;
                                                        threshold = i7;
                                                        dMax4 = dMax4;
                                                        coroutine_suspended = obj3;
                                                    } else {
                                                        matOfPoint2f6.release();
                                                        matOfPoint2f7.release();
                                                        coroutine_suspended = obj3;
                                                        threshold = i7;
                                                    }
                                                }
                                                dMax3 = d6;
                                                parameters = pageParameters2;
                                            } else {
                                                obj3 = coroutine_suspended;
                                                pageParameters2 = parameters;
                                                d6 = dMax3;
                                            }
                                            matOfPoint2f9 = matOfPoint2f7;
                                            d7 = d8;
                                            matOfPoint2f6.release();
                                            matOfPoint2f9.release();
                                            d8 = d7;
                                            intRef4 = intRef4;
                                            i3 = i3;
                                            threshold = i7;
                                            dMax4 = dMax4;
                                            coroutine_suspended = obj3;
                                            dMax3 = d6;
                                            parameters = pageParameters2;
                                        } else {
                                            threshold = i7;
                                        }
                                    }
                                } else {
                                    threshold = threshold;
                                    dMax3 = dMax3;
                                }
                            }
                            fondantEngine = this;
                            Object obj4 = coroutine_suspended;
                            PageParameters pageParameters4 = parameters;
                            double d9 = dMax3;
                            double d10 = dMax4;
                            int i11 = i3;
                            Ref.IntRef intRef5 = intRef4;
                            int i12 = threshold;
                            double d11 = d8;
                            if (arrayList3.isEmpty()) {
                                ArrayList arrayList4 = new ArrayList();
                                Imgproc.findContours(mat7, arrayList4, recognize$mat(arrayList), 2, 2);
                                arrayList.addAll(arrayList4);
                                if (arrayList4.size() > 20000) {
                                    throw new IllegalArgumentException("轮廓过多，请调整阈值或框选更简单的素材".toString());
                                }
                                double dMax5 = Math.max(0.01d, Math.min(((double) mat7.cols()) / ((double) pageParameters4.getWidth()), ((double) mat7.rows()) / ((double) pageParameters4.getHeight())));
                                double dMax6 = Math.max(2.0d, ((double) fondantWorkspace4.getMinimum()) * dMax5);
                                double dMax7 = Math.max(0.35d, Math.max(0.03d, fondantWorkspace4.getTolerance()) * dMax5);
                                Iterator it4 = arrayList4.iterator();
                                while (it4.hasNext()) {
                                    MatOfPoint matOfPoint2 = (MatOfPoint) it4.next();
                                    JobKt.ensureActive(c19553.getContext());
                                    if (matOfPoint2.total() >= 2) {
                                        Rect rectBoundingRect3 = Imgproc.boundingRect(matOfPoint2);
                                        mat7 = mat7;
                                        it4 = it4;
                                        try {
                                            if (rectBoundingRect3.f1914x > 1 || rectBoundingRect3.f1915y > 1 || rectBoundingRect3.f1914x + rectBoundingRect3.width < mat7.cols() - 1 || rectBoundingRect3.f1915y + rectBoundingRect3.height < mat7.rows() - 1) {
                                                d4 = d11;
                                            } else {
                                                d4 = d11;
                                                if (((double) rectBoundingRect3.height) * ((double) rectBoundingRect3.width) < mat7.total() * 0.95d) {
                                                }
                                                d11 = d4;
                                            }
                                            boolean z = matOfPoint2.total() > 2;
                                            if (Imgproc.arcLength(matOfPoint2f, z) >= dMax6) {
                                                i6 = i12;
                                                if (Math.abs(Imgproc.contourArea(matOfPoint2)) >= Math.max(2.0d, dMax6 * dMax6 * 0.08d)) {
                                                    Imgproc.approxPolyDP(matOfPoint2f, matOfPoint2f2, dMax7, z);
                                                    Point[] array5 = matOfPoint2f2.toArray();
                                                    Intrinsics.checkNotNullExpressionValue(array5, str);
                                                    Point[] pointArr = array5;
                                                    ArrayList arrayList5 = new ArrayList(pointArr.length);
                                                    int length = pointArr.length;
                                                    int i13 = 0;
                                                    while (i13 < length) {
                                                        String str3 = str;
                                                        Point point = pointArr[i13];
                                                        double d12 = dMax7;
                                                        matOfPoint2f3 = matOfPoint2f;
                                                        try {
                                                            matOfPoint2f4 = matOfPoint2f2;
                                                            try {
                                                                arrayList5.add(new PenPoint((float) (point.f1909x / ((double) intRef5.element)), (float) (point.f1910y / ((double) intRef5.element))));
                                                                i13++;
                                                                matOfPoint2f = matOfPoint2f3;
                                                                str = str3;
                                                                dMax7 = d12;
                                                                matOfPoint2f2 = matOfPoint2f4;
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                matOfPoint2f3.release();
                                                                matOfPoint2f4.release();
                                                                throw th;
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            matOfPoint2f4 = matOfPoint2f2;
                                                            matOfPoint2f3.release();
                                                            matOfPoint2f4.release();
                                                            throw th;
                                                        }
                                                    }
                                                    str2 = str;
                                                    d5 = dMax7;
                                                    MatOfPoint2f matOfPoint2f10 = matOfPoint2f;
                                                    matOfPoint2f5 = matOfPoint2f2;
                                                    List mutableList = CollectionsKt.toMutableList((Collection) arrayList5);
                                                    if (mutableList.size() >= 2) {
                                                        if (z && !Intrinsics.areEqual(CollectionsKt.first(mutableList), CollectionsKt.last(mutableList))) {
                                                            mutableList.add(CollectionsKt.first(mutableList));
                                                        }
                                                        arrayList3.add(new PenStroke(mutableList, null, null, 0, 14, null));
                                                        matOfPoint2f10.release();
                                                    } else {
                                                        matOfPoint2f10.release();
                                                    }
                                                }
                                                matOfPoint2f5.release();
                                                i12 = i6;
                                                str = str2;
                                                dMax7 = d5;
                                                d11 = d4;
                                            } else {
                                                i6 = i12;
                                            }
                                            str2 = str;
                                            d5 = dMax7;
                                            matOfPoint2f5 = matOfPoint2f2;
                                            matOfPoint2f.release();
                                            matOfPoint2f5.release();
                                            i12 = i6;
                                            str = str2;
                                            dMax7 = d5;
                                            d11 = d4;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            matOfPoint2f3 = matOfPoint2f;
                                        }
                                        Point[] array6 = matOfPoint2.toArray();
                                        matOfPoint2f = new MatOfPoint2f((Point[]) Arrays.copyOf(array6, array6.length));
                                        matOfPoint2f2 = new MatOfPoint2f();
                                    }
                                }
                            }
                            double d13 = d11;
                            Mat mat13 = mat7;
                            int i14 = i12;
                            final InkBounds inkBoundsBounds = GlyphGeometryKt.bounds(arrayList3);
                            if (inkBoundsBounds == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                final boolean z2 = fondantWorkspace4.getSource().length() == 0;
                                float width2 = z2 ? bitmap.getWidth() : Math.max(0.001f, inkBoundsBounds.getRight() - inkBoundsBounds.getLeft());
                                float height2 = z2 ? bitmap.getHeight() : Math.max(0.001f, inkBoundsBounds.getBottom() - inkBoundsBounds.getTop());
                                float width3 = pageParameters4.getWidth() / width2;
                                final float height3 = pageParameters4.getHeight() / height2;
                                final float fMin = pageParameters4.getLockRatio() ? Math.min(width3, height3) : width3;
                                if (pageParameters4.getLockRatio()) {
                                    height3 = Math.min(width3, height3);
                                }
                                List<PenStroke> listTransform = GlyphGeometryKt.transform(arrayList3, new Function1() { // from class: com.example.xie.workbench.fondant.FondantEngine$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj5) {
                                        return FondantEngine.recognize$lambda$10(z2, inkBoundsBounds, fMin, height3, (PenPoint) obj5);
                                    }
                                });
                                ArrayList arrayList6 = new ArrayList();
                                for (Object obj5 : listTransform) {
                                    if (fondantEngine.length((PenStroke) obj5) >= fondantWorkspace4.getMinimum()) {
                                        arrayList6.add(obj5);
                                    }
                                }
                                listEmptyList = arrayList6;
                            }
                            FondantGeometry fondantGeometry3 = FondantGeometry.INSTANCE;
                            List list6 = listEmptyList;
                            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                            Iterator it5 = list6.iterator();
                            while (it5.hasNext()) {
                                arrayList7.add(fondantEngine.simplify((PenStroke) it5.next(), fondantWorkspace4.getTolerance()));
                            }
                            float join = fondantWorkspace4.getJoin();
                            c19552 = c19553;
                            c19552.L$0 = SpillingKt.nullOutSpilledVariable(editorDraft);
                            c19552.L$1 = pageParameters4;
                            c19552.L$2 = SpillingKt.nullOutSpilledVariable(fondantWorkspace4);
                            c19552.L$3 = bitmap;
                            c19552.L$4 = arrayList;
                            c19552.L$5 = SpillingKt.nullOutSpilledVariable(mat2);
                            c19552.L$6 = SpillingKt.nullOutSpilledVariable(mat3);
                            c19552.L$7 = SpillingKt.nullOutSpilledVariable(mat);
                            c19552.L$8 = SpillingKt.nullOutSpilledVariable(intRef);
                            c19552.L$9 = SpillingKt.nullOutSpilledVariable(intRef5);
                            c19552.L$10 = SpillingKt.nullOutSpilledVariable(mat4);
                            c19552.L$11 = SpillingKt.nullOutSpilledVariable(mat5);
                            c19552.L$12 = SpillingKt.nullOutSpilledVariable(mat6);
                            c19552.L$13 = SpillingKt.nullOutSpilledVariable(mat9);
                            c19552.L$14 = SpillingKt.nullOutSpilledVariable(mat13);
                            c19552.L$15 = SpillingKt.nullOutSpilledVariable(list2);
                            c19552.L$16 = SpillingKt.nullOutSpilledVariable(mat8);
                            c19552.L$17 = SpillingKt.nullOutSpilledVariable(arrayList3);
                            c19552.L$18 = SpillingKt.nullOutSpilledVariable(inkBoundsBounds);
                            c19552.L$19 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                            c19552.L$20 = fondantGeometry3;
                            c19552.L$21 = fondantEngine;
                            c19552.I$0 = i11;
                            i4 = i14;
                            c19552.I$1 = i4;
                            c19552.D$0 = d13;
                            c19552.D$1 = d9;
                            d = d10;
                            c19552.D$2 = d;
                            c19552.label = 1;
                            Object objMerge = fondantEngine.merge(arrayList7, join, c19552);
                            obj = obj4;
                            if (objMerge != obj) {
                                editorDraft2 = editorDraft;
                                obj2 = objMerge;
                                i5 = i11;
                                list3 = arrayList3;
                                list4 = arrayList;
                                list5 = listEmptyList;
                                inkBounds = inkBoundsBounds;
                                fondantGeometry = fondantGeometry3;
                                mat10 = mat13;
                                mat11 = mat5;
                                mat12 = mat6;
                                fondantWorkspace3 = fondantWorkspace4;
                                d2 = d9;
                                pageParameters = pageParameters4;
                                intRef2 = intRef5;
                                d3 = d13;
                                Object obj6 = obj;
                                c19552.L$0 = SpillingKt.nullOutSpilledVariable(editorDraft2);
                                c19552.L$1 = pageParameters;
                                c19552.L$2 = SpillingKt.nullOutSpilledVariable(fondantWorkspace3);
                                c19552.L$3 = bitmap;
                                c19552.L$4 = list4;
                                c19552.L$5 = SpillingKt.nullOutSpilledVariable(mat2);
                                c19552.L$6 = SpillingKt.nullOutSpilledVariable(mat3);
                                c19552.L$7 = SpillingKt.nullOutSpilledVariable(mat);
                                c19552.L$8 = SpillingKt.nullOutSpilledVariable(intRef);
                                c19552.L$9 = SpillingKt.nullOutSpilledVariable(intRef2);
                                c19552.L$10 = SpillingKt.nullOutSpilledVariable(mat4);
                                c19552.L$11 = SpillingKt.nullOutSpilledVariable(mat11);
                                c19552.L$12 = SpillingKt.nullOutSpilledVariable(mat12);
                                c19552.L$13 = SpillingKt.nullOutSpilledVariable(mat9);
                                c19552.L$14 = SpillingKt.nullOutSpilledVariable(mat10);
                                c19552.L$15 = SpillingKt.nullOutSpilledVariable(list2);
                                c19552.L$16 = SpillingKt.nullOutSpilledVariable(mat8);
                                c19552.L$17 = SpillingKt.nullOutSpilledVariable(list3);
                                c19552.L$18 = SpillingKt.nullOutSpilledVariable(inkBounds);
                                c19552.L$19 = SpillingKt.nullOutSpilledVariable(list5);
                                c19552.L$20 = fondantGeometry;
                                c19552.L$21 = null;
                                c19552.I$0 = i5;
                                c19552.I$1 = i4;
                                c19552.D$0 = d3;
                                c19552.D$1 = d2;
                                c19552.D$2 = d;
                                c19552.label = 2;
                                objOptimize = fondantEngine.optimize((List) obj2, c19552);
                                obj = obj6;
                                if (objOptimize != obj) {
                                    list = list4;
                                    pageParameters3 = pageParameters;
                                    i8 = i4;
                                    bitmap2 = bitmap;
                                    fondantGeometry2 = fondantGeometry;
                                    listMoveToOrigin = fondantGeometry2.moveToOrigin((List) objOptimize);
                                    it = listMoveToOrigin.iterator();
                                    size = 0;
                                    while (it.hasNext()) {
                                        size += (long) ((PenStroke) it.next()).getPoints().size();
                                    }
                                    if (size > 100000) {
                                        throw new IllegalArgumentException("路径过多，请选择“平滑去噪”模式".toString());
                                    }
                                    FondantRecognition fondantRecognition = new FondantRecognition(listMoveToOrigin, pageParameters3.getWidth(), pageParameters3.getHeight(), i8, FondantGeometry.INSTANCE.hash(listMoveToOrigin));
                                    it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        ((Mat) it2.next()).release();
                                    }
                                    bitmap2.recycle();
                                    return fondantRecognition;
                                }
                            }
                            return obj;
                        } catch (Throwable th6) {
                            th = th6;
                            bitmap2 = bitmap;
                            list = arrayList;
                        }
                    }
                }
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i9 == 1) {
            double d14 = c19553.D$2;
            double d15 = c19553.D$1;
            double d16 = c19553.D$0;
            int i15 = c19553.I$1;
            int i16 = c19553.I$0;
            FondantEngine fondantEngine2 = (FondantEngine) c19553.L$21;
            fondantGeometry = (FondantGeometry) c19553.L$20;
            List list7 = (List) c19553.L$19;
            InkBounds inkBounds2 = (InkBounds) c19553.L$18;
            List list8 = (List) c19553.L$17;
            Mat mat14 = (Mat) c19553.L$16;
            List list9 = (List) c19553.L$15;
            Mat mat15 = (Mat) c19553.L$14;
            Mat mat16 = (Mat) c19553.L$13;
            mat12 = (Mat) c19553.L$12;
            mat11 = (Mat) c19553.L$11;
            mat4 = (Mat) c19553.L$10;
            intRef2 = (Ref.IntRef) c19553.L$9;
            Ref.IntRef intRef6 = (Ref.IntRef) c19553.L$8;
            Mat mat17 = (Mat) c19553.L$7;
            Mat mat18 = (Mat) c19553.L$6;
            Mat mat19 = (Mat) c19553.L$5;
            List list10 = (List) c19553.L$4;
            Bitmap bitmap3 = (Bitmap) c19553.L$3;
            fondantWorkspace3 = (FondantWorkspace) c19553.L$2;
            PageParameters pageParameters5 = (PageParameters) c19553.L$1;
            EditorDraft editorDraft3 = (EditorDraft) c19553.L$0;
            try {
                ResultKt.throwOnFailure(objOptimize);
                list3 = list8;
                list4 = list10;
                list2 = list9;
                mat9 = mat16;
                intRef = intRef6;
                mat = mat17;
                mat3 = mat18;
                editorDraft2 = editorDraft3;
                fondantEngine = fondantEngine2;
                list5 = list7;
                bitmap = bitmap3;
                i4 = i15;
                mat10 = mat15;
                mat2 = mat19;
                pageParameters = pageParameters5;
                mat8 = mat14;
                obj2 = objOptimize;
                i5 = i16;
                inkBounds = inkBounds2;
                d2 = d15;
                c19552 = c19553;
                obj = coroutine_suspended;
                d = d14;
                d3 = d16;
                try {
                    Object obj7 = obj;
                    c19552.L$0 = SpillingKt.nullOutSpilledVariable(editorDraft2);
                    c19552.L$1 = pageParameters;
                    c19552.L$2 = SpillingKt.nullOutSpilledVariable(fondantWorkspace3);
                    c19552.L$3 = bitmap;
                    c19552.L$4 = list4;
                    c19552.L$5 = SpillingKt.nullOutSpilledVariable(mat2);
                    c19552.L$6 = SpillingKt.nullOutSpilledVariable(mat3);
                    c19552.L$7 = SpillingKt.nullOutSpilledVariable(mat);
                    c19552.L$8 = SpillingKt.nullOutSpilledVariable(intRef);
                    c19552.L$9 = SpillingKt.nullOutSpilledVariable(intRef2);
                    c19552.L$10 = SpillingKt.nullOutSpilledVariable(mat4);
                    c19552.L$11 = SpillingKt.nullOutSpilledVariable(mat11);
                    c19552.L$12 = SpillingKt.nullOutSpilledVariable(mat12);
                    c19552.L$13 = SpillingKt.nullOutSpilledVariable(mat9);
                    c19552.L$14 = SpillingKt.nullOutSpilledVariable(mat10);
                    c19552.L$15 = SpillingKt.nullOutSpilledVariable(list2);
                    c19552.L$16 = SpillingKt.nullOutSpilledVariable(mat8);
                    c19552.L$17 = SpillingKt.nullOutSpilledVariable(list3);
                    c19552.L$18 = SpillingKt.nullOutSpilledVariable(inkBounds);
                    c19552.L$19 = SpillingKt.nullOutSpilledVariable(list5);
                    c19552.L$20 = fondantGeometry;
                    c19552.L$21 = null;
                    c19552.I$0 = i5;
                    c19552.I$1 = i4;
                    c19552.D$0 = d3;
                    c19552.D$1 = d2;
                    c19552.D$2 = d;
                    c19552.label = 2;
                    objOptimize = fondantEngine.optimize((List) obj2, c19552);
                    obj = obj7;
                    if (objOptimize != obj) {
                        list = list4;
                        pageParameters3 = pageParameters;
                        i8 = i4;
                        bitmap2 = bitmap;
                        fondantGeometry2 = fondantGeometry;
                        listMoveToOrigin = fondantGeometry2.moveToOrigin((List) objOptimize);
                        it = listMoveToOrigin.iterator();
                        size = 0;
                        while (it.hasNext()) {
                            size += (long) ((PenStroke) it.next()).getPoints().size();
                        }
                        if (size > 100000) {
                            throw new IllegalArgumentException("路径过多，请选择“平滑去噪”模式".toString());
                        }
                        FondantRecognition fondantRecognition2 = new FondantRecognition(listMoveToOrigin, pageParameters3.getWidth(), pageParameters3.getHeight(), i8, FondantGeometry.INSTANCE.hash(listMoveToOrigin));
                        it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((Mat) it2.next()).release();
                        }
                        bitmap2.recycle();
                        return fondantRecognition2;
                    }
                    return obj;
                } catch (Throwable th7) {
                    th = th7;
                    list = list4;
                    bitmap2 = bitmap;
                }
            } catch (Throwable th8) {
                th = th8;
                list = list10;
                bitmap2 = bitmap3;
            }
        } else {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            double d17 = c19553.D$2;
            double d18 = c19553.D$1;
            double d19 = c19553.D$0;
            int i17 = c19553.I$1;
            int i18 = c19553.I$0;
            fondantGeometry2 = (FondantGeometry) c19553.L$20;
            list = (List) c19553.L$4;
            bitmap2 = (Bitmap) c19553.L$3;
            pageParameters3 = (PageParameters) c19553.L$1;
            try {
                ResultKt.throwOnFailure(objOptimize);
                i8 = i17;
                listMoveToOrigin = fondantGeometry2.moveToOrigin((List) objOptimize);
                it = listMoveToOrigin.iterator();
                size = 0;
                while (it.hasNext()) {
                    size += (long) ((PenStroke) it.next()).getPoints().size();
                }
                if (size > 100000) {
                    throw new IllegalArgumentException("路径过多，请选择“平滑去噪”模式".toString());
                }
                FondantRecognition fondantRecognition3 = new FondantRecognition(listMoveToOrigin, pageParameters3.getWidth(), pageParameters3.getHeight(), i8, FondantGeometry.INSTANCE.hash(listMoveToOrigin));
                it2 = list.iterator();
                while (it2.hasNext()) {
                    ((Mat) it2.next()).release();
                }
                bitmap2.recycle();
                return fondantRecognition3;
            } catch (Throwable th9) {
                th = th9;
            }
        }
        Iterator it6 = list.iterator();
        while (it6.hasNext()) {
            ((Mat) it6.next()).release();
        }
        bitmap2.recycle();
        throw th;
    }

    private static final Mat recognize$mat(List<Mat> list) {
        Mat mat = new Mat();
        list.add(mat);
        return mat;
    }

    private static final void recognize$clean(FondantWorkspace fondantWorkspace, List<Mat> list, Mat mat) {
        Mat structuringElement = Imgproc.getStructuringElement(2, new Size(fondantWorkspace.getSmoothing() >= 2 ? 5.0d : 3.0d, fondantWorkspace.getSmoothing() < 2 ? 3.0d : 5.0d));
        Intrinsics.checkNotNull(structuringElement);
        list.add(structuringElement);
        Imgproc.morphologyEx(mat, mat, 3, structuringElement);
        if (fondantWorkspace.getSmoothing() >= 2) {
            Mat structuringElement2 = Imgproc.getStructuringElement(2, new Size(3.0d, 3.0d));
            Intrinsics.checkNotNull(structuringElement2);
            list.add(structuringElement2);
            Imgproc.morphologyEx(mat, mat, 2, structuringElement2);
        }
    }

    static final PenPoint recognize$lambda$10(boolean z, InkBounds inkBounds, float f, float f2, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint((it.getX() - (z ? 0.0f : inkBounds.getLeft())) * f, (it.getY() - (z ? 0.0f : inkBounds.getTop())) * f2);
    }

    private final double score(Mat mask) {
        double d;
        Iterator it;
        double d2 = mask.total();
        double dCountNonZero = ((double) Core.countNonZero(mask)) / d2;
        if (dCountNonZero < 5.0E-4d || dCountNonZero > 0.92d) {
            d = 0.0d;
        } else {
            d = dCountNonZero < 0.002d ? 100.0d - ((0.002d - dCountNonZero) * 10000.0d) : 100.0d;
            if (dCountNonZero > 0.72d) {
                d -= (dCountNonZero - 0.72d) * 180.0d;
            }
        }
        byte[] bArr = new byte[(int) d2];
        mask.get(0, 0, bArr);
        int iCols = mask.cols();
        int iRows = mask.rows();
        int iMax = Math.max(1, iCols / 50);
        long j = 0;
        long j2 = 0;
        int iMax2 = Math.max(1, iRows / 50);
        for (int i = 0; i < iRows; i++) {
            int i2 = 0;
            while (i2 < iCols) {
                int i3 = iMax2;
                double d3 = d2;
                if (i < i3 || i >= iRows - i3 || i2 < iMax || i2 >= iCols - iMax) {
                    j++;
                    if (bArr[(i * iCols) + i2] != 0) {
                        j2++;
                    }
                }
                i2++;
                iMax2 = i3;
                d2 = d3;
            }
        }
        double d4 = d2;
        double dMax = d - (Math.max(0.0d, (j2 / Math.max(1L, j)) - 0.08d) * 65.0d);
        Mat matClone = mask.clone();
        Mat mat = new Mat();
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        try {
            Imgproc.findContours(matClone, arrayList, mat, 0, 2);
            if (arrayList.isEmpty()) {
                return dMax - 100.0d;
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(Double.valueOf(Math.abs(Imgproc.contourArea((MatOfPoint) it2.next()))));
            }
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = arrayList4;
            if (!(arrayList5 instanceof Collection) || !arrayList5.isEmpty()) {
                Iterator it3 = arrayList5.iterator();
                while (it3.hasNext()) {
                    if (((Number) it3.next()).doubleValue() < 9.0d && (i4 = i4 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            double size = dMax - ((((double) i4) / ((double) arrayList4.size())) * 28.0d);
            ArrayList arrayList6 = new ArrayList();
            for (Object obj : arrayList4) {
                if (((Number) obj).doubleValue() >= 9.0d) {
                    arrayList6.add(obj);
                }
            }
            if (CollectionsKt.sumOfDouble(arrayList6) / d4 < 5.0E-4d) {
                size -= 30.0d;
            }
            double dMax2 = Math.max(30.0d, d4 / 1800.0d);
            if (arrayList4.size() > dMax2) {
                size -= Math.min(30.0d, ((((double) arrayList4.size()) - dMax2) / dMax2) * 15.0d);
            }
            return size;
        } finally {
            matClone.release();
            mat.release();
            it = arrayList.iterator();
            while (it.hasNext()) {
                ((MatOfPoint) it.next()).release();
            }
        }
    }

    private final List<PenPoint> cornerCurve(List<? extends Point> points, double scale, double ppm) {
        List<? extends Point> list = points;
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int size2 = list.size();
        int i = 0;
        while (i < size2) {
            Point point = list.get(((i + size) - 1) % size);
            Point point2 = list.get(i);
            int i2 = i + 1;
            Point point3 = list.get(i2 % size);
            double dHypot = Math.hypot(point2.f1909x - point.f1909x, point2.f1910y - point.f1910y);
            int i3 = size;
            double dHypot2 = Math.hypot(point3.f1909x - point2.f1909x, point3.f1910y - point2.f1910y);
            if (dHypot < 1.0E-4d || dHypot2 < 1.0E-4d || (Math.acos(RangesKt.coerceIn((((point2.f1909x - point.f1909x) * (point3.f1909x - point2.f1909x)) + ((point2.f1910y - point.f1910y) * (point3.f1910y - point2.f1910y))) / (dHypot * dHypot2), -1.0d, 1.0d)) * 180.0d) / 3.141592653589793d >= 68.0d) {
                cornerCurve$add(scale, arrayList, point2.f1909x, point2.f1910y);
            } else {
                double d = (point.f1909x + point2.f1909x) * 0.5d;
                double d2 = (point.f1910y + point2.f1910y) * 0.5d;
                double d3 = (point2.f1909x + point3.f1909x) * 0.5d;
                double d4 = 0.5d * (point2.f1910y + point3.f1910y);
                cornerCurve$add(scale, arrayList, d, d2);
                Point point4 = point2;
                int iCoerceIn = RangesKt.coerceIn((int) Math.ceil((Math.hypot(point2.f1909x - d, point2.f1910y - d2) + Math.hypot(d3 - point2.f1909x, d4 - point2.f1910y)) / Math.max(0.1d, Math.max(0.25d * scale, (ppm * scale) * 0.1d))), 2, 48);
                if (1 <= iCoerceIn) {
                    int i4 = 1;
                    while (true) {
                        double d5 = ((double) i4) / ((double) iCoerceIn);
                        double d6 = 1.0d - d5;
                        double d7 = d6 * d6;
                        double d8 = 2.0d * d6 * d5;
                        Point point5 = point4;
                        double d9 = d;
                        double d10 = d5 * d5;
                        cornerCurve$add(scale, arrayList, (d7 * d) + (point5.f1909x * d8) + (d10 * d3), (d7 * d2) + (d8 * point5.f1910y) + (d10 * d4));
                        if (i4 != iCoerceIn) {
                            i4++;
                            point4 = point5;
                            d = d9;
                        }
                    }
                }
            }
            size = i3;
            list = points;
            i = i2;
        }
        if (arrayList.size() >= 3 && !Intrinsics.areEqual(CollectionsKt.first((List) arrayList), CollectionsKt.last((List) arrayList))) {
            arrayList.add(CollectionsKt.first((List) arrayList));
        }
        return arrayList;
    }

    private static final void cornerCurve$add(double d, List<PenPoint> list, double d2, double d3) {
        PenPoint penPoint = new PenPoint((float) (d2 / d), (float) (d3 / d));
        if (Intrinsics.areEqual(CollectionsKt.lastOrNull((List) list), penPoint)) {
            return;
        }
        list.add(penPoint);
    }

    private final PenStroke simplify(PenStroke stroke, float tolerance) {
        double d;
        double dCoerceIn;
        if (stroke.getPoints().size() > 2) {
            boolean z = true;
            boolean z2 = distance((PenPoint) CollectionsKt.first((List) stroke.getPoints()), (PenPoint) CollectionsKt.last((List) stroke.getPoints())) < 0.001f;
            List<PenPoint> points = stroke.getPoints();
            if (z2) {
                points = CollectionsKt.dropLast(points, 1);
            }
            if (points.size() >= 2) {
                boolean[] zArr = new boolean[points.size()];
                zArr[0] = true;
                zArr[CollectionsKt.getLastIndex(points)] = true;
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.add(TuplesKt.m451to(0, Integer.valueOf(CollectionsKt.getLastIndex(points))));
                double dPow = Math.pow(Math.max(0.001d, tolerance), 2.0d);
                while (!arrayDeque.isEmpty()) {
                    Pair pair = (Pair) arrayDeque.removeLast();
                    int iIntValue = ((Number) pair.component1()).intValue();
                    int iIntValue2 = ((Number) pair.component2()).intValue();
                    int i = iIntValue + 1;
                    if (iIntValue2 > i) {
                        PenPoint penPoint = points.get(iIntValue);
                        PenPoint penPoint2 = points.get(iIntValue2);
                        double x = ((double) penPoint2.getX()) - ((double) penPoint.getX());
                        boolean z3 = z;
                        List<PenPoint> list = points;
                        double y = ((double) penPoint2.getY()) - ((double) penPoint.getY());
                        double d2 = (x * x) + (y * y);
                        int i2 = -1;
                        double d3 = -1.0d;
                        while (i < iIntValue2) {
                            boolean z4 = z2;
                            List<PenPoint> list2 = list;
                            PenPoint penPoint3 = list2.get(i);
                            if (Math.abs(x) >= 1.0E-7d || Math.abs(y) >= 1.0E-7d) {
                                d = y;
                                dCoerceIn = RangesKt.coerceIn(((((double) (penPoint3.getX() - penPoint.getX())) * x) + (((double) (penPoint3.getY() - penPoint.getY())) * d)) / d2, 0.0d, 1.0d);
                            } else {
                                dCoerceIn = 0.0d;
                                d = y;
                            }
                            double x2 = ((double) (penPoint3.getX() - penPoint.getX())) - (dCoerceIn * x);
                            double y2 = ((double) (penPoint3.getY() - penPoint.getY())) - (dCoerceIn * d);
                            double d4 = (x2 * x2) + (y2 * y2);
                            if (d4 > d3) {
                                i2 = i;
                                d3 = d4;
                            }
                            i++;
                            y = d;
                            z2 = z4;
                            list = list2;
                        }
                        boolean z5 = z2;
                        List<PenPoint> list3 = list;
                        if (i2 >= 0 && d3 > dPow) {
                            zArr[i2] = z3;
                            arrayDeque.add(TuplesKt.m451to(Integer.valueOf(iIntValue), Integer.valueOf(i2)));
                            arrayDeque.add(TuplesKt.m451to(Integer.valueOf(i2), Integer.valueOf(iIntValue2)));
                        }
                        z = z3;
                        z2 = z5;
                        points = list3;
                    }
                }
                boolean z6 = z2;
                ArrayList arrayList = new ArrayList();
                int i3 = 0;
                for (Object obj : points) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    if (zArr[i3]) {
                        arrayList.add(obj);
                    }
                    i3 = i4;
                }
                List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
                if (z6 && mutableList.size() >= 2) {
                    mutableList.add(CollectionsKt.first(mutableList));
                }
                return new PenStroke(mutableList, null, null, 0, 14, null);
            }
        }
        return stroke;
    }

    private final float length(PenStroke s) {
        List listEmptyList;
        Iterator<T> it = s.getPoints().iterator();
        if (it.hasNext()) {
            ArrayList arrayList = new ArrayList();
            Object next = it.next();
            while (it.hasNext()) {
                Object next2 = it.next();
                arrayList.add(Float.valueOf(distance((PenPoint) next, (PenPoint) next2)));
                next = next2;
            }
            listEmptyList = arrayList;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        return CollectionsKt.sumOfFloat(listEmptyList);
    }

    private final float distance(PenPoint a, PenPoint b) {
        return (float) Math.hypot(a.getX() - b.getX(), a.getY() - b.getY());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object merge(List<PenStroke> list, float f, Continuation<? super List<PenStroke>> continuation) {
        if (f <= 0.0f) {
            return list;
        }
        List<PenStroke> list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            PenStroke penStroke = (PenStroke) obj;
            if (!Intrinsics.areEqual(CollectionsKt.first((List) penStroke.getPoints()), CollectionsKt.last((List) penStroke.getPoints()))) {
                arrayList.add(obj);
            }
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            PenStroke penStroke2 = (PenStroke) obj2;
            if (Intrinsics.areEqual(CollectionsKt.first((List) penStroke2.getPoints()), CollectionsKt.last((List) penStroke2.getPoints()))) {
                arrayList2.add(obj2);
            }
        }
        List mutableList2 = CollectionsKt.toMutableList((Collection) arrayList2);
        while (!mutableList.isEmpty()) {
            JobKt.ensureActive(continuation.getContext());
            List<PenPoint> points = ((PenStroke) mutableList.remove(0)).getPoints();
            while (true) {
                Iterator it = mutableList.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    PenStroke penStroke3 = (PenStroke) it.next();
                    if (distance((PenPoint) CollectionsKt.last((List) points), (PenPoint) CollectionsKt.first((List) penStroke3.getPoints())) <= f || distance((PenPoint) CollectionsKt.last((List) points), (PenPoint) CollectionsKt.last((List) penStroke3.getPoints())) <= f) {
                        break;
                    }
                    i++;
                }
                if (i >= 0) {
                    List<PenPoint> points2 = ((PenStroke) mutableList.remove(i)).getPoints();
                    List<PenPoint> list3 = points;
                    if (distance((PenPoint) CollectionsKt.last((List) points), (PenPoint) CollectionsKt.first((List) points2)) > f) {
                        points2 = CollectionsKt.reversed(points2);
                    }
                    points = CollectionsKt.plus((Collection) list3, (Iterable) points2);
                }
            }
            mutableList2.add(new PenStroke(points, null, null, 0, 14, null));
        }
        return mutableList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object optimize(List<PenStroke> list, Continuation<? super List<PenStroke>> continuation) {
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        ArrayList arrayList = new ArrayList();
        Object penPoint = new PenPoint(0.0f, 0.0f);
        while (!mutableList.isEmpty()) {
            JobKt.ensureActive(continuation.getContext());
            float fMin = Float.MAX_VALUE;
            int i = 0;
            boolean z = false;
            int i2 = 0;
            for (Object obj : mutableList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PenStroke penStroke = (PenStroke) obj;
                PenPoint penPoint2 = (PenPoint) penPoint;
                float fDistance = distance(penPoint2, (PenPoint) CollectionsKt.first((List) penStroke.getPoints()));
                float fDistance2 = distance(penPoint2, (PenPoint) CollectionsKt.last((List) penStroke.getPoints()));
                if (Math.min(fDistance, fDistance2) < fMin) {
                    fMin = Math.min(fDistance, fDistance2);
                    z = fDistance2 < fDistance;
                    i = i2;
                }
                i2 = i3;
            }
            PenStroke penStroke2 = (PenStroke) mutableList.remove(i);
            if (z) {
                penStroke2 = new PenStroke(CollectionsKt.reversed(penStroke2.getPoints()), null, null, 0, 14, null);
            }
            arrayList.add(penStroke2);
            penPoint = CollectionsKt.last((List<? extends Object>) penStroke2.getPoints());
        }
        return arrayList;
    }
}
