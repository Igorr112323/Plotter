package com.example.xie.workbench.fonts;

import com.example.xie.workbench.auth.FeedbackClient;
import com.example.xie.workbench.writing.PenPoint;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PenCurve.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\t"}, m444d2 = {"Lcom/example/xie/workbench/fonts/PenCurve;", "", "<init>", "()V", "flatten", "", "Lcom/example/xie/workbench/writing/PenPoint;", "nodes", "handles", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class PenCurve {
    public static final int $stable = 0;
    public static final PenCurve INSTANCE = new PenCurve();

    private PenCurve() {
    }

    public final List<PenPoint> flatten(List<PenPoint> nodes, List<PenPoint> handles) {
        int i;
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        Intrinsics.checkNotNullParameter(handles, "handles");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (!nodes.isEmpty()) {
            listCreateListBuilder.add(CollectionsKt.first((List) nodes));
            int i2 = 0;
            for (Object obj : CollectionsKt.zipWithNext(nodes)) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair = (Pair) obj;
                PenPoint penPoint = (PenPoint) pair.component1();
                PenPoint penPoint2 = (PenPoint) pair.component2();
                PenPoint penPoint3 = (i2 < 0 || i2 >= handles.size()) ? new PenPoint(0.0f, 0.0f) : handles.get(i2);
                PenPoint penPoint4 = (i3 < 0 || i3 >= handles.size()) ? new PenPoint(0.0f, 0.0f) : handles.get(i3);
                if (Math.abs(penPoint3.getX()) + Math.abs(penPoint3.getY()) + Math.abs(penPoint4.getX()) + Math.abs(penPoint4.getY()) < 1.0E-4f) {
                    listCreateListBuilder.add(penPoint2);
                } else {
                    int iCoerceIn = RangesKt.coerceIn((int) Math.ceil((((float) Math.hypot(penPoint.getX() - penPoint2.getX(), penPoint.getY() - penPoint2.getY())) + ((float) Math.hypot(penPoint3.getX(), penPoint3.getY())) + ((float) Math.hypot(penPoint4.getX(), penPoint4.getY()))) * 100.0f), 12, FeedbackClient.MAX_CONTACT);
                    if (1 <= iCoerceIn) {
                        while (true) {
                            float f = i / iCoerceIn;
                            float f2 = 1.0f - f;
                            float f3 = f2 * f2 * f2;
                            float f4 = 3.0f * f2;
                            float f5 = f2 * f4 * f;
                            float f6 = f4 * f * f;
                            float f7 = f * f * f;
                            listCreateListBuilder.add(new PenPoint(RangesKt.coerceIn((penPoint.getX() * f3) + ((penPoint.getX() + penPoint3.getX()) * f5) + ((penPoint2.getX() - penPoint4.getX()) * f6) + (penPoint2.getX() * f7), 0.0f, 1.0f), RangesKt.coerceIn((f3 * penPoint.getY()) + (f5 * (penPoint.getY() + penPoint3.getY())) + (f6 * (penPoint2.getY() - penPoint4.getY())) + (f7 * penPoint2.getY()), 0.0f, 1.0f)));
                            i = i != iCoerceIn ? i + 1 : 1;
                        }
                    }
                }
                i2 = i3;
            }
        }
        return CollectionsKt.build(listCreateListBuilder);
    }
}
