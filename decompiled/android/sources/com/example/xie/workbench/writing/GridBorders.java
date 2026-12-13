package com.example.xie.workbench.writing;

import com.example.xie.workbench.PageParameters;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GridFormatting.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m444d2 = {"Lcom/example/xie/workbench/writing/GridBorders;", "", "<init>", "()V", "build", "", "Lcom/example/xie/workbench/writing/PenStroke;", "p", "Lcom/example/xie/workbench/PageParameters;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class GridBorders {
    public static final int $stable = 0;
    public static final GridBorders INSTANCE = new GridBorders();

    private GridBorders() {
    }

    public final List<PenStroke> build(PageParameters p) {
        Intrinsics.checkNotNullParameter(p, "p");
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        float fCellWidth = GridPagination.INSTANCE.cellWidth(p);
        float fCellHeight = GridPagination.INSTANCE.cellHeight(p);
        int rows = p.getRows();
        for (int i = 0; i < rows; i++) {
            int columns = p.getColumns();
            for (int i2 = 0; i2 < columns; i2++) {
                float columnSpacing = i2 * (p.getColumnSpacing() + fCellWidth);
                float rowSpacing = i * (p.getRowSpacing() + fCellHeight);
                PenPoint penPoint = new PenPoint(columnSpacing, rowSpacing);
                float f = columnSpacing + fCellWidth;
                PenPoint penPoint2 = new PenPoint(f, rowSpacing);
                float f2 = rowSpacing + fCellHeight;
                PenPoint penPoint3 = new PenPoint(columnSpacing, f2);
                PenPoint penPoint4 = new PenPoint(f, f2);
                build$line(linkedHashSet, arrayList, penPoint, penPoint2);
                build$line(linkedHashSet, arrayList, penPoint2, penPoint4);
                build$line(linkedHashSet, arrayList, penPoint4, penPoint3);
                build$line(linkedHashSet, arrayList, penPoint3, penPoint);
            }
        }
        return arrayList;
    }

    private static final String build$line$key(PenPoint penPoint) {
        return ((float) Math.rint(penPoint.getX() * 1000.0f)) + ":" + ((float) Math.rint(penPoint.getY() * 1000.0f));
    }

    private static final void build$line(Set<String> set, List<PenStroke> list, PenPoint penPoint, PenPoint penPoint2) {
        String strBuild$line$key = build$line$key(penPoint);
        String strBuild$line$key2 = build$line$key(penPoint2);
        if (set.add((strBuild$line$key.compareTo(strBuild$line$key2) < 0 ? new StringBuilder().append(strBuild$line$key).append("/").append(strBuild$line$key2) : new StringBuilder().append(strBuild$line$key2).append("/").append(strBuild$line$key)).toString())) {
            list.add(new PenStroke(CollectionsKt.listOf((Object[]) new PenPoint[]{penPoint, penPoint2}), null, null, 0, 14, null));
        }
    }
}
