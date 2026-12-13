package com.example.xie.workbench.writing;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: GridDigitRun.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JN\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u000f"}, m444d2 = {"Lcom/example/xie/workbench/writing/GridDigitRun;", "", "<init>", "()V", "fit", "", "Lcom/example/xie/workbench/writing/PenStroke;", "glyphs", "left", "", "top", "width", "height", "trailingPunctuation", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class GridDigitRun {
    public static final int $stable = 0;
    public static final GridDigitRun INSTANCE = new GridDigitRun();

    private GridDigitRun() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<List<PenStroke>> fit(List<? extends List<PenStroke>> glyphs, float left, float top, float width, float height, boolean trailingPunctuation) {
        Intrinsics.checkNotNullParameter(glyphs, "glyphs");
        List<? extends List<PenStroke>> list = glyphs;
        InkBounds inkBoundsBounds = GlyphGeometryKt.bounds(CollectionsKt.flatten(list));
        if (inkBoundsBounds == null) {
            return glyphs;
        }
        float f = (trailingPunctuation ? 0.43f : 0.9f) * width;
        float fMax = Math.max(0.001f, inkBoundsBounds.getRight() - inkBoundsBounds.getLeft());
        final float fMin = Math.min(1.0f, Math.min(f / fMax, (0.9f * height) / Math.max(0.001f, inkBoundsBounds.getBottom() - inkBoundsBounds.getTop())));
        final float left2 = (trailingPunctuation ? (left + (width * 0.04f)) + ((f - (fMax * fMin)) * 0.5f) : left + ((width - (fMax * fMin)) * 0.5f)) - (inkBoundsBounds.getLeft() * fMin);
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = ((0.5f * height) + top) * (1.0f - fMin);
        float top2 = (inkBoundsBounds.getTop() * fMin) + floatRef.element;
        float bottom = (inkBoundsBounds.getBottom() * fMin) + floatRef.element;
        float f2 = (0.05f * height) + top;
        float f3 = top2 < f2 ? f2 - top2 : 0.0f;
        float f4 = bottom + f3;
        float f5 = top + (height * 0.95f);
        if (f4 > f5) {
            f3 += f5 - f4;
        }
        floatRef.element += f3;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(GlyphGeometryKt.transform((List) it.next(), new Function1() { // from class: com.example.xie.workbench.writing.GridDigitRun$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GridDigitRun.fit$lambda$1$lambda$0(fMin, left2, floatRef, (PenPoint) obj);
                }
            }));
        }
        return arrayList;
    }

    static final PenPoint fit$lambda$1$lambda$0(float f, float f2, Ref.FloatRef floatRef, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint((it.getX() * f) + f2, (it.getY() * f) + floatRef.element);
    }
}
