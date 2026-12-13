package com.example.xie.workbench.fondant;

import com.example.xie.workbench.writing.InkBounds;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.JobKt;
import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.MatOfPoint;
import org.opencv.core.Point;
import org.opencv.core.Size;
import org.opencv.imgproc.Imgproc;

/* compiled from: FondantEngine.kt */
@Metadata(m443d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J,\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\fH\u0002J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0017H\u0002J\u0018\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u0011H\u0002J*\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u00102\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010\"J\"\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\u00102\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010H\u0082@¢\u0006\u0002\u0010$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, m444d2 = {"Lcom/example/xie/workbench/fondant/FondantEngine;", "", "files", "Lcom/example/xie/workbench/fondant/FondantFiles;", "<init>", "(Lcom/example/xie/workbench/fondant/FondantFiles;)V", "recognize", "Lcom/example/xie/workbench/fondant/FondantRecognition;", "draft", "Lcom/example/xie/workbench/EditorDraft;", "(Lcom/example/xie/workbench/EditorDraft;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "score", "", "mask", "Lorg/opencv/core/Mat;", "cornerCurve", "", "Lcom/example/xie/workbench/writing/PenPoint;", "points", "Lorg/opencv/core/Point;", "scale", "ppm", "simplify", "Lcom/example/xie/workbench/writing/PenStroke;", "stroke", "tolerance", "", "length", OperatorName.CLOSE_AND_STROKE, "distance", PDPageLabelRange.STYLE_LETTERS_LOWER, OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "merge", "strokes", "(Ljava/util/List;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "optimize", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class FondantEngine {
    public static final int $stable = 8;
    private final FondantFiles files;

    public FondantEngine(FondantFiles files) {
        Intrinsics.checkNotNullParameter(files, "files");
        this.files = files;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(8:5|6|(6:(1:(9:10|11|12|13|14|(2:17|15)|18|19|(6:21|22|(2:25|23)|26|27|28)(2:30|31))(2:40|41))(4:42|43|44|45)|33|(2:36|34)|37|38|39)(4:58|(2:62|(2:66|(2:70|(2:72|73)(2:74|(19:76|77|78|(1:80)|81|(1:83)|84|(1:86)(2:316|(1:318)(2:319|(1:321)(1:322)))|87|(2:88|(3:90|(2:312|313)(2:94|(2:96|97)(1:99))|98)(2:314|315))|100|(7:105|106|(6:111|(1:113)(6:304|(1:306)(1:308)|307|115|116|(13:118|(3:119|120|(3:122|(12:128|129|(1:178)(2:137|(2:142|143)(3:139|140|141))|144|145|146|147|(2:149|(1:151)(3:156|157|(4:159|160|154|155)(9:161|162|163|164|(1:166)|167|153|154|155)))(1:173)|152|153|154|155)(3:124|125|126)|127)(1:182))|183|(2:185|(3:187|(4:190|(13:192|193|(1:255)(2:201|(1:203)(3:254|216|217))|204|205|206|(1:208)(1:250)|209|(2:211|(1:213)(9:219|(8:221|222|223|224|225|226|227|229)|238|239|240|(1:242)(3:(1:246)|247|248)|215|216|217))(1:249)|214|215|216|217)(1:256)|218|188)|257)(2:258|259))|260|(1:262)(13:272|(1:274)(1:301)|275|(1:277)(1:300)|(1:279)(1:299)|280|(1:282)(1:298)|283|(1:285)|286|(4:289|(3:291|292|293)(1:295)|294|287)|296|297)|263|(2:266|264)|267|268|269|(1:271)|50)(2:302|303))|114|115|116|(0)(0))|310|115|116|(0)(0))|311|106|(7:108|111|(0)(0)|114|115|116|(0)(0))|310|115|116|(0)(0))(2:325|326)))))|327|328)|46|47|48|(6:51|14|(1:15)|18|19|(0)(0))|50))|329|6|(0)(0)|46|47|48|(0)|50|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x03ed, code lost:
    
        if (score(r28) > (score(r29) + 8.0d)) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0ac5, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0ac6, code lost:
    
        r3 = r8;
        r4 = r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0368 A[Catch: all -> 0x0ad3, TryCatch #2 {all -> 0x0ad3, blocks: (B:78:0x01e5, B:80:0x0202, B:81:0x0205, B:83:0x0230, B:84:0x023e, B:87:0x025d, B:88:0x025f, B:90:0x0263, B:92:0x026e, B:94:0x0277, B:98:0x0293, B:100:0x02a2, B:102:0x0341, B:105:0x034a, B:106:0x0350, B:108:0x0356, B:111:0x0360, B:113:0x0368, B:115:0x0418, B:118:0x0442, B:119:0x04b4, B:122:0x04c7, B:129:0x04de, B:131:0x04ec, B:133:0x04f0, B:135:0x04ff, B:137:0x050c, B:144:0x052b, B:152:0x05f6, B:153:0x05fd, B:159:0x058e, B:167:0x05dd, B:171:0x0614, B:172:0x061a, B:183:0x062d, B:185:0x0645, B:187:0x0660, B:188:0x06b4, B:190:0x06ba, B:193:0x06d1, B:195:0x06e1, B:197:0x06e5, B:199:0x06f4, B:201:0x0701, B:204:0x0724, B:214:0x080a, B:215:0x0815, B:232:0x0829, B:233:0x082f, B:242:0x07d1, B:248:0x0802, B:258:0x0830, B:259:0x0839, B:260:0x083a, B:262:0x0846, B:263:0x08df, B:264:0x08f5, B:266:0x08fb, B:268:0x090d, B:272:0x084d, B:277:0x0861, B:279:0x0876, B:280:0x0889, B:282:0x0899, B:283:0x089f, B:285:0x08a5, B:286:0x08a9, B:287:0x08bf, B:289:0x08c5, B:292:0x08d8, B:297:0x08dc, B:299:0x087c, B:300:0x0867, B:302:0x0ac9, B:303:0x0ad2, B:304:0x0375, B:308:0x03dc, B:310:0x03f7, B:316:0x024b, B:319:0x0253), top: B:77:0x01e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0442 A[Catch: all -> 0x0ad3, TRY_ENTER, TryCatch #2 {all -> 0x0ad3, blocks: (B:78:0x01e5, B:80:0x0202, B:81:0x0205, B:83:0x0230, B:84:0x023e, B:87:0x025d, B:88:0x025f, B:90:0x0263, B:92:0x026e, B:94:0x0277, B:98:0x0293, B:100:0x02a2, B:102:0x0341, B:105:0x034a, B:106:0x0350, B:108:0x0356, B:111:0x0360, B:113:0x0368, B:115:0x0418, B:118:0x0442, B:119:0x04b4, B:122:0x04c7, B:129:0x04de, B:131:0x04ec, B:133:0x04f0, B:135:0x04ff, B:137:0x050c, B:144:0x052b, B:152:0x05f6, B:153:0x05fd, B:159:0x058e, B:167:0x05dd, B:171:0x0614, B:172:0x061a, B:183:0x062d, B:185:0x0645, B:187:0x0660, B:188:0x06b4, B:190:0x06ba, B:193:0x06d1, B:195:0x06e1, B:197:0x06e5, B:199:0x06f4, B:201:0x0701, B:204:0x0724, B:214:0x080a, B:215:0x0815, B:232:0x0829, B:233:0x082f, B:242:0x07d1, B:248:0x0802, B:258:0x0830, B:259:0x0839, B:260:0x083a, B:262:0x0846, B:263:0x08df, B:264:0x08f5, B:266:0x08fb, B:268:0x090d, B:272:0x084d, B:277:0x0861, B:279:0x0876, B:280:0x0889, B:282:0x0899, B:283:0x089f, B:285:0x08a5, B:286:0x08a9, B:287:0x08bf, B:289:0x08c5, B:292:0x08d8, B:297:0x08dc, B:299:0x087c, B:300:0x0867, B:302:0x0ac9, B:303:0x0ad2, B:304:0x0375, B:308:0x03dc, B:310:0x03f7, B:316:0x024b, B:319:0x0253), top: B:77:0x01e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0a73 A[Catch: all -> 0x0093, LOOP:0: B:15:0x0a6d->B:17:0x0a73, LOOP_END, TryCatch #3 {all -> 0x0093, blocks: (B:12:0x008c, B:14:0x0a5e, B:15:0x0a6d, B:17:0x0a73, B:21:0x0a8b, B:30:0x0ab8, B:31:0x0ac4), top: B:11:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0a8b A[Catch: all -> 0x0093, TRY_LEAVE, TryCatch #3 {all -> 0x0093, blocks: (B:12:0x008c, B:14:0x0a5e, B:15:0x0a6d, B:17:0x0a73, B:21:0x0a8b, B:30:0x0ab8, B:31:0x0ac4), top: B:11:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0ac9 A[Catch: all -> 0x0ad3, TRY_ENTER, TryCatch #2 {all -> 0x0ad3, blocks: (B:78:0x01e5, B:80:0x0202, B:81:0x0205, B:83:0x0230, B:84:0x023e, B:87:0x025d, B:88:0x025f, B:90:0x0263, B:92:0x026e, B:94:0x0277, B:98:0x0293, B:100:0x02a2, B:102:0x0341, B:105:0x034a, B:106:0x0350, B:108:0x0356, B:111:0x0360, B:113:0x0368, B:115:0x0418, B:118:0x0442, B:119:0x04b4, B:122:0x04c7, B:129:0x04de, B:131:0x04ec, B:133:0x04f0, B:135:0x04ff, B:137:0x050c, B:144:0x052b, B:152:0x05f6, B:153:0x05fd, B:159:0x058e, B:167:0x05dd, B:171:0x0614, B:172:0x061a, B:183:0x062d, B:185:0x0645, B:187:0x0660, B:188:0x06b4, B:190:0x06ba, B:193:0x06d1, B:195:0x06e1, B:197:0x06e5, B:199:0x06f4, B:201:0x0701, B:204:0x0724, B:214:0x080a, B:215:0x0815, B:232:0x0829, B:233:0x082f, B:242:0x07d1, B:248:0x0802, B:258:0x0830, B:259:0x0839, B:260:0x083a, B:262:0x0846, B:263:0x08df, B:264:0x08f5, B:266:0x08fb, B:268:0x090d, B:272:0x084d, B:277:0x0861, B:279:0x0876, B:280:0x0889, B:282:0x0899, B:283:0x089f, B:285:0x08a5, B:286:0x08a9, B:287:0x08bf, B:289:0x08c5, B:292:0x08d8, B:297:0x08dc, B:299:0x087c, B:300:0x0867, B:302:0x0ac9, B:303:0x0ad2, B:304:0x0375, B:308:0x03dc, B:310:0x03f7, B:316:0x024b, B:319:0x0253), top: B:77:0x01e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0375 A[Catch: all -> 0x0ad3, TryCatch #2 {all -> 0x0ad3, blocks: (B:78:0x01e5, B:80:0x0202, B:81:0x0205, B:83:0x0230, B:84:0x023e, B:87:0x025d, B:88:0x025f, B:90:0x0263, B:92:0x026e, B:94:0x0277, B:98:0x0293, B:100:0x02a2, B:102:0x0341, B:105:0x034a, B:106:0x0350, B:108:0x0356, B:111:0x0360, B:113:0x0368, B:115:0x0418, B:118:0x0442, B:119:0x04b4, B:122:0x04c7, B:129:0x04de, B:131:0x04ec, B:133:0x04f0, B:135:0x04ff, B:137:0x050c, B:144:0x052b, B:152:0x05f6, B:153:0x05fd, B:159:0x058e, B:167:0x05dd, B:171:0x0614, B:172:0x061a, B:183:0x062d, B:185:0x0645, B:187:0x0660, B:188:0x06b4, B:190:0x06ba, B:193:0x06d1, B:195:0x06e1, B:197:0x06e5, B:199:0x06f4, B:201:0x0701, B:204:0x0724, B:214:0x080a, B:215:0x0815, B:232:0x0829, B:233:0x082f, B:242:0x07d1, B:248:0x0802, B:258:0x0830, B:259:0x0839, B:260:0x083a, B:262:0x0846, B:263:0x08df, B:264:0x08f5, B:266:0x08fb, B:268:0x090d, B:272:0x084d, B:277:0x0861, B:279:0x0876, B:280:0x0889, B:282:0x0899, B:283:0x089f, B:285:0x08a5, B:286:0x08a9, B:287:0x08bf, B:289:0x08c5, B:292:0x08d8, B:297:0x08dc, B:299:0x087c, B:300:0x0867, B:302:0x0ac9, B:303:0x0ad2, B:304:0x0375, B:308:0x03dc, B:310:0x03f7, B:316:0x024b, B:319:0x0253), top: B:77:0x01e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0ab8 A[Catch: all -> 0x0093, TRY_ENTER, TryCatch #3 {all -> 0x0093, blocks: (B:12:0x008c, B:14:0x0a5e, B:15:0x0a6d, B:17:0x0a73, B:21:0x0a8b, B:30:0x0ab8, B:31:0x0ac4), top: B:11:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0a58  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Type inference failed for: r0v74, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object recognize(com.example.xie.workbench.EditorDraft r68, kotlin.coroutines.Continuation<? super com.example.xie.workbench.fondant.FondantRecognition> r69) {
        /*
            Method dump skipped, instructions count: 2825
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fondant.FondantEngine.recognize(com.example.xie.workbench.EditorDraft, kotlin.coroutines.Continuation):java.lang.Object");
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
        double countNonZero = Core.countNonZero(mask) / d2;
        if (countNonZero < 5.0E-4d || countNonZero > 0.92d) {
            d = 0.0d;
        } else {
            d = countNonZero < 0.002d ? 100.0d - ((0.002d - countNonZero) * 10000.0d) : 100.0d;
            if (countNonZero > 0.72d) {
                d -= (countNonZero - 0.72d) * 180.0d;
            }
        }
        byte[] bArr = new byte[(int) d2];
        mask.get(0, 0, bArr);
        int cols = mask.cols();
        int rows = mask.rows();
        int max = Math.max(1, cols / 50);
        long j = 0;
        long j2 = 0;
        int max2 = Math.max(1, rows / 50);
        for (int i = 0; i < rows; i++) {
            int i2 = 0;
            while (i2 < cols) {
                int i3 = max2;
                double d3 = d2;
                if (i < i3 || i >= rows - i3 || i2 < max || i2 >= cols - max) {
                    j++;
                    if (bArr[(i * cols) + i2] != 0) {
                        j2++;
                    }
                }
                i2++;
                max2 = i3;
                d2 = d3;
            }
        }
        double d4 = d2;
        double max3 = d - (Math.max(0.0d, (j2 / Math.max(1L, j)) - 0.08d) * 65.0d);
        Mat clone = mask.clone();
        Mat mat = new Mat();
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        try {
            Imgproc.findContours(clone, arrayList, mat, 0, 2);
            if (arrayList.isEmpty()) {
                return max3 - 100.0d;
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
            double size = max3 - ((i4 / arrayList4.size()) * 28.0d);
            ArrayList arrayList6 = new ArrayList();
            for (Object obj : arrayList4) {
                if (((Number) obj).doubleValue() >= 9.0d) {
                    arrayList6.add(obj);
                }
            }
            if (CollectionsKt.sumOfDouble(arrayList6) / d4 < 5.0E-4d) {
                size -= 30.0d;
            }
            double max4 = Math.max(30.0d, d4 / 1800.0d);
            if (arrayList4.size() > max4) {
                size -= Math.min(30.0d, ((arrayList4.size() - max4) / max4) * 15.0d);
            }
            clone.release();
            mat.release();
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                ((MatOfPoint) it4.next()).release();
            }
            return size;
        } finally {
            clone.release();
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
            double hypot = Math.hypot(point2.f1907x - point.f1907x, point2.f1908y - point.f1908y);
            int i3 = size;
            double hypot2 = Math.hypot(point3.f1907x - point2.f1907x, point3.f1908y - point2.f1908y);
            if (hypot < 1.0E-4d || hypot2 < 1.0E-4d || (Math.acos(RangesKt.coerceIn((((point2.f1907x - point.f1907x) * (point3.f1907x - point2.f1907x)) + ((point2.f1908y - point.f1908y) * (point3.f1908y - point2.f1908y))) / (hypot * hypot2), -1.0d, 1.0d)) * 180.0d) / 3.141592653589793d >= 68.0d) {
                cornerCurve$add(scale, arrayList, point2.f1907x, point2.f1908y);
            } else {
                double d = (point.f1907x + point2.f1907x) * 0.5d;
                double d2 = (point.f1908y + point2.f1908y) * 0.5d;
                double d3 = (point2.f1907x + point3.f1907x) * 0.5d;
                double d4 = 0.5d * (point2.f1908y + point3.f1908y);
                cornerCurve$add(scale, arrayList, d, d2);
                Point point4 = point2;
                int coerceIn = RangesKt.coerceIn((int) Math.ceil((Math.hypot(point2.f1907x - d, point2.f1908y - d2) + Math.hypot(d3 - point2.f1907x, d4 - point2.f1908y)) / Math.max(0.1d, Math.max(0.25d * scale, (ppm * scale) * 0.1d))), 2, 48);
                if (1 <= coerceIn) {
                    int i4 = 1;
                    while (true) {
                        double d5 = i4 / coerceIn;
                        double d6 = 1.0d - d5;
                        double d7 = d6 * d6;
                        double d8 = 2.0d * d6 * d5;
                        Point point5 = point4;
                        double d9 = d;
                        double d10 = d5 * d5;
                        cornerCurve$add(scale, arrayList, (d7 * d) + (point5.f1907x * d8) + (d10 * d3), (d7 * d2) + (d8 * point5.f1908y) + (d10 * d4));
                        if (i4 != coerceIn) {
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
        List<PenPoint> list;
        double d;
        double coerceIn;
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
                double pow = Math.pow(Math.max(0.001d, tolerance), 2.0d);
                while (!arrayDeque.isEmpty()) {
                    Pair pair = (Pair) arrayDeque.removeLast();
                    int intValue = ((Number) pair.component1()).intValue();
                    int intValue2 = ((Number) pair.component2()).intValue();
                    int i = intValue + 1;
                    if (intValue2 > i) {
                        PenPoint penPoint = points.get(intValue);
                        PenPoint penPoint2 = points.get(intValue2);
                        double x = penPoint2.getX() - penPoint.getX();
                        boolean z3 = z;
                        List<PenPoint> list2 = points;
                        double y = penPoint2.getY() - penPoint.getY();
                        double d2 = (x * x) + (y * y);
                        int i2 = -1;
                        double d3 = -1.0d;
                        while (i < intValue2) {
                            boolean z4 = z2;
                            List<PenPoint> list3 = list2;
                            PenPoint penPoint3 = list3.get(i);
                            if (Math.abs(x) >= 1.0E-7d || Math.abs(y) >= 1.0E-7d) {
                                list = list3;
                                d = y;
                                coerceIn = RangesKt.coerceIn((((penPoint3.getX() - penPoint.getX()) * x) + ((penPoint3.getY() - penPoint.getY()) * d)) / d2, 0.0d, 1.0d);
                            } else {
                                coerceIn = 0.0d;
                                list = list3;
                                d = y;
                            }
                            double x2 = (penPoint3.getX() - penPoint.getX()) - (coerceIn * x);
                            double y2 = (penPoint3.getY() - penPoint.getY()) - (coerceIn * d);
                            double d4 = (x2 * x2) + (y2 * y2);
                            if (d4 > d3) {
                                i2 = i;
                                d3 = d4;
                            }
                            i++;
                            y = d;
                            z2 = z4;
                            list2 = list;
                        }
                        boolean z5 = z2;
                        List<PenPoint> list4 = list2;
                        if (i2 >= 0 && d3 > pow) {
                            zArr[i2] = z3;
                            arrayDeque.add(TuplesKt.m451to(Integer.valueOf(intValue), Integer.valueOf(i2)));
                            arrayDeque.add(TuplesKt.m451to(Integer.valueOf(i2), Integer.valueOf(intValue2)));
                        }
                        z = z3;
                        z2 = z5;
                        points = list4;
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
        List list;
        Iterator<T> it = s.getPoints().iterator();
        if (it.hasNext()) {
            ArrayList arrayList = new ArrayList();
            Object next = it.next();
            while (it.hasNext()) {
                Object next2 = it.next();
                arrayList.add(Float.valueOf(distance((PenPoint) next, (PenPoint) next2)));
                next = next2;
            }
            list = arrayList;
        } else {
            list = CollectionsKt.emptyList();
        }
        return CollectionsKt.sumOfFloat(list);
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
            float f = Float.MAX_VALUE;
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
                float distance = distance(penPoint2, (PenPoint) CollectionsKt.first((List) penStroke.getPoints()));
                float distance2 = distance(penPoint2, (PenPoint) CollectionsKt.last((List) penStroke.getPoints()));
                if (Math.min(distance, distance2) < f) {
                    f = Math.min(distance, distance2);
                    z = distance2 < distance;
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
