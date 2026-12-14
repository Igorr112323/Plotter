package com.example.xie.workbench.writing;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: GlyphGeometry.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000\u001a,\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0000\u001a,\u0010\n\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m444d2 = {"bounds", "Lcom/example/xie/workbench/writing/InkBounds;", "", "Lcom/example/xie/workbench/writing/PenStroke;", "transform", "action", "Lkotlin/Function1;", "Lcom/example/xie/workbench/writing/PenPoint;", "PAPER_EDGE_CORRECTION_MM", "", "fitNearPaperEdges", "Lcom/example/xie/workbench/writing/WritingPage;", "left", "top", "right", "bottom", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class GlyphGeometryKt {
    private static final float PAPER_EDGE_CORRECTION_MM = 0.05f;

    public static final InkBounds bounds(List<PenStroke> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((PenStroke) it.next()).getPoints());
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return null;
        }
        ArrayList arrayList3 = arrayList2;
        Iterator it2 = arrayList3.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        float x = ((PenPoint) it2.next()).getX();
        while (it2.hasNext()) {
            x = Math.min(x, ((PenPoint) it2.next()).getX());
        }
        Iterator it3 = arrayList3.iterator();
        if (!it3.hasNext()) {
            throw new NoSuchElementException();
        }
        float y = ((PenPoint) it3.next()).getY();
        while (it3.hasNext()) {
            y = Math.min(y, ((PenPoint) it3.next()).getY());
        }
        Iterator it4 = arrayList3.iterator();
        if (!it4.hasNext()) {
            throw new NoSuchElementException();
        }
        float x2 = ((PenPoint) it4.next()).getX();
        while (it4.hasNext()) {
            x2 = Math.max(x2, ((PenPoint) it4.next()).getX());
        }
        Iterator it5 = arrayList3.iterator();
        if (!it5.hasNext()) {
            throw new NoSuchElementException();
        }
        float y2 = ((PenPoint) it5.next()).getY();
        while (it5.hasNext()) {
            y2 = Math.max(y2, ((PenPoint) it5.next()).getY());
        }
        return new InkBounds(x, y, x2, y2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List<PenStroke> transform(List<PenStroke> list, Function1<? super PenPoint, PenPoint> action) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        List<PenStroke> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (PenStroke penStroke : list2) {
            List<PenPoint> points = penStroke.getPoints();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(points, 10));
            Iterator<T> it = points.iterator();
            while (it.hasNext()) {
                arrayList2.add(action.invoke(it.next()));
            }
            arrayList.add(PenStroke.copy$default(penStroke, arrayList2, null, null, 0, 14, null));
        }
        return arrayList;
    }

    private static final float fitNearPaperEdges$shift(float f, float f2, float f3, float f4) {
        float f5;
        if (f >= f3) {
            if (f2 > f4) {
                f5 = f4 - f2;
            }
            return 0.0f;
        }
        f5 = f3 - f;
        Float fValueOf = Float.valueOf(f5);
        float fFloatValue = fValueOf.floatValue();
        if (Math.abs(fFloatValue) > PAPER_EDGE_CORRECTION_MM || f + fFloatValue < f3 || f2 + fFloatValue > f4) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            return fValueOf.floatValue();
        }
        return 0.0f;
    }

    public static final WritingPage fitNearPaperEdges(WritingPage writingPage, float f, float f2, float f3, float f4) {
        WritingPage writingPageCopy$default;
        WritingPage writingPage2 = writingPage;
        Intrinsics.checkNotNullParameter(writingPage2, "<this>");
        if (f < f3 && f2 < f4) {
            List mutableList = null;
            int i = 0;
            for (Object obj : writingPage2.getStrokes()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PenStroke penStroke = (PenStroke) obj;
                List<PenPoint> points = penStroke.getPoints();
                if (!(points instanceof Collection) || !points.isEmpty()) {
                    for (PenPoint penPoint : points) {
                        if (penPoint.getX() < f || penPoint.getX() > f3 || penPoint.getY() < f2 || penPoint.getY() > f4) {
                            Iterator<T> it = points.iterator();
                            if (!it.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            float x = ((PenPoint) it.next()).getX();
                            while (it.hasNext()) {
                                x = Math.min(x, ((PenPoint) it.next()).getX());
                            }
                            Iterator<T> it2 = points.iterator();
                            if (!it2.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            float x2 = ((PenPoint) it2.next()).getX();
                            while (it2.hasNext()) {
                                x2 = Math.max(x2, ((PenPoint) it2.next()).getX());
                            }
                            float fFitNearPaperEdges$shift = fitNearPaperEdges$shift(x, x2, f, f3);
                            Iterator<T> it3 = points.iterator();
                            if (!it3.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            float y = ((PenPoint) it3.next()).getY();
                            while (it3.hasNext()) {
                                y = Math.min(y, ((PenPoint) it3.next()).getY());
                            }
                            Iterator<T> it4 = points.iterator();
                            if (!it4.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            float y2 = ((PenPoint) it4.next()).getY();
                            while (it4.hasNext()) {
                                y2 = Math.max(y2, ((PenPoint) it4.next()).getY());
                            }
                            float fFitNearPaperEdges$shift2 = fitNearPaperEdges$shift(y, y2, f2, f4);
                            if (fFitNearPaperEdges$shift != 0.0f || fFitNearPaperEdges$shift2 != 0.0f) {
                                if (mutableList == null) {
                                    mutableList = CollectionsKt.toMutableList((Collection) writingPage2.getStrokes());
                                }
                                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(points, 10));
                                for (PenPoint penPoint2 : points) {
                                    arrayList.add(new PenPoint(penPoint2.getX() + fFitNearPaperEdges$shift, penPoint2.getY() + fFitNearPaperEdges$shift2));
                                }
                                mutableList.set(i, PenStroke.copy$default(penStroke, arrayList, null, null, 0, 14, null));
                                break;
                            }
                            break;
                        }
                    }
                }
                writingPage2 = writingPage;
                i = i2;
            }
            if (mutableList != null && (writingPageCopy$default = WritingPage.copy$default(writingPage, null, mutableList, null, null, null, null, null, 0, null, Videoio.CAP_PROP_XI_DEBOUNCE_T1, null)) != null) {
                return writingPageCopy$default;
            }
        }
        return writingPage;
    }
}
