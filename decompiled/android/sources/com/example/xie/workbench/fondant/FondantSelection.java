package com.example.xie.workbench.fondant;

import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: FondantPreview.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nJ0\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086@¢\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010\u0015J \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002J\u0018\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\bH\u0002J8\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\nH\u0002¨\u0006$"}, m444d2 = {"Lcom/example/xie/workbench/fondant/FondantSelection;", "", "<init>", "()V", "inBox", "", "", "strokes", "Lcom/example/xie/workbench/writing/PenStroke;", "left", "", "top", "right", "bottom", "connected", "hits", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "touching", "", "first", "second", "(Lcom/example/xie/workbench/writing/PenStroke;Lcom/example/xie/workbench/writing/PenStroke;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cross", "", PDPageLabelRange.STYLE_LETTERS_LOWER, "Lcom/example/xie/workbench/writing/PenPoint;", OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "p", "encloses", "outline", "inner", "intersects", OperatorName.LINE_TO, "t", PDPageLabelRange.STYLE_ROMAN_LOWER, "bot", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class FondantSelection {
    public static final int $stable = 0;
    public static final FondantSelection INSTANCE = new FondantSelection();

    /* JADX INFO: renamed from: com.example.xie.workbench.fondant.FondantSelection$connected$1 */
    /* JADX INFO: compiled from: FondantPreview.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fondant.FondantSelection", m455f = "FondantPreview.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, m457l = {175}, m458m = "connected", m459n = {"strokes", "hits", "bounds", "selected", "pending", "source", "target", "index", "candidate"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"})
    static final class C19631 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C19631(Continuation<? super C19631> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FondantSelection.this.connected(null, null, this);
        }
    }

    private FondantSelection() {
    }

    public final List<Integer> inBox(List<PenStroke> strokes, float left, float top, float right, float bottom) {
        Intrinsics.checkNotNullParameter(strokes, "strokes");
        IntRange indices = CollectionsKt.getIndices(strokes);
        ArrayList arrayList = new ArrayList();
        for (Integer num : indices) {
            List<Pair> listZipWithNext = CollectionsKt.zipWithNext(strokes.get(num.intValue()).getPoints());
            if (!(listZipWithNext instanceof Collection) || !listZipWithNext.isEmpty()) {
                for (Pair pair : listZipWithNext) {
                    if (INSTANCE.intersects((PenPoint) pair.component1(), (PenPoint) pair.component2(), left, top, right, bottom)) {
                        arrayList.add(num);
                        break;
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00db  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0202 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ed A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00f5 -> B:34:0x0105). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0109 -> B:63:0x01d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0111 -> B:63:0x01d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x011f -> B:63:0x01d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x012b -> B:63:0x01d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0137 -> B:63:0x01d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0143 -> B:63:0x01d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0157 -> B:60:0x01ba). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0169 -> B:60:0x01ba). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x019d -> B:57:0x01a8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object connected(java.util.List<com.example.xie.workbench.writing.PenStroke> r18, java.util.List<java.lang.Integer> r19, kotlin.coroutines.Continuation<? super java.util.List<java.lang.Integer>> r20) {
        /*
            Method dump skipped, instruction units count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fondant.FondantSelection.connected(java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object touching(PenStroke penStroke, PenStroke penStroke2, Continuation<? super Boolean> continuation) {
        int size = penStroke.getPoints().size();
        for (int i = 1; i < size; i++) {
            JobKt.ensureActive(continuation.getContext());
            PenPoint penPoint = penStroke.getPoints().get(i - 1);
            PenPoint penPoint2 = penStroke.getPoints().get(i);
            int size2 = penStroke2.getPoints().size();
            for (int i2 = 1; i2 < size2; i2++) {
                PenPoint penPoint3 = penStroke2.getPoints().get(i2 - 1);
                PenPoint penPoint4 = penStroke2.getPoints().get(i2);
                if (Math.max(penPoint.getX(), penPoint2.getX()) >= Math.min(penPoint3.getX(), penPoint4.getX()) && Math.max(penPoint3.getX(), penPoint4.getX()) >= Math.min(penPoint.getX(), penPoint2.getX()) && Math.max(penPoint.getY(), penPoint2.getY()) >= Math.min(penPoint3.getY(), penPoint4.getY()) && Math.max(penPoint3.getY(), penPoint4.getY()) >= Math.min(penPoint.getY(), penPoint2.getY()) && cross(penPoint, penPoint2, penPoint3) * cross(penPoint, penPoint2, penPoint4) <= 0.0d && cross(penPoint3, penPoint4, penPoint) * cross(penPoint3, penPoint4, penPoint2) <= 0.0d) {
                    return Boxing.boxBoolean(true);
                }
            }
        }
        return Boxing.boxBoolean(false);
    }

    private final double cross(PenPoint a, PenPoint b, PenPoint p) {
        return ((((double) b.getX()) - ((double) a.getX())) * (((double) p.getY()) - ((double) a.getY()))) - ((((double) b.getY()) - ((double) a.getY())) * (((double) p.getX()) - ((double) a.getX())));
    }

    private final boolean encloses(PenStroke outline, PenStroke inner) {
        PenPoint penPoint;
        if (outline.getPoints().size() < 4 || !Intrinsics.areEqual(CollectionsKt.first((List) outline.getPoints()), CollectionsKt.last((List) outline.getPoints())) || (penPoint = (PenPoint) CollectionsKt.firstOrNull((List) inner.getPoints())) == null) {
            return false;
        }
        int size = outline.getPoints().size();
        boolean z = false;
        for (int i = 1; i < size; i++) {
            PenPoint penPoint2 = outline.getPoints().get(i - 1);
            PenPoint penPoint3 = outline.getPoints().get(i);
            if ((penPoint2.getY() > penPoint.getY()) != (penPoint3.getY() > penPoint.getY()) && penPoint.getX() < (((penPoint3.getX() - penPoint2.getX()) * (penPoint.getY() - penPoint2.getY())) / (penPoint3.getY() - penPoint2.getY())) + penPoint2.getX()) {
                z = !z;
            }
        }
        return z;
    }

    private final boolean intersects(PenPoint a, PenPoint b, float l, float t, float r, float bot) {
        float x = b.getX() - a.getX();
        float y = b.getY() - a.getY();
        float fMin = 1.0f;
        float fMax = 0.0f;
        for (Pair pair : CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m451to(Float.valueOf(-x), Float.valueOf(a.getX() - l)), TuplesKt.m451to(Float.valueOf(x), Float.valueOf(r - a.getX())), TuplesKt.m451to(Float.valueOf(-y), Float.valueOf(a.getY() - t)), TuplesKt.m451to(Float.valueOf(y), Float.valueOf(bot - a.getY()))})) {
            float fFloatValue = ((Number) pair.component1()).floatValue();
            float fFloatValue2 = ((Number) pair.component2()).floatValue();
            if (Math.abs(fFloatValue) >= 1.0E-6f) {
                float f = fFloatValue2 / fFloatValue;
                if (fFloatValue < 0.0f) {
                    fMax = Math.max(fMax, f);
                } else {
                    fMin = Math.min(fMin, f);
                }
                if (fMax > fMin) {
                    return false;
                }
            } else if (fFloatValue2 < 0.0f) {
                return false;
            }
        }
        return true;
    }
}
