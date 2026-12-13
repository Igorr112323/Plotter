package com.example.xie.workbench.writing;

import com.example.xie.workbench.PageParameters;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoteFormatting.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0005J%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, m444d2 = {"Lcom/example/xie/workbench/writing/NotePages;", "", "<init>", "()V", "alternating", "", "p", "Lcom/example/xie/workbench/PageParameters;", "pageRows", "", "page", "count", "right", "totalRows", "width", "", "side", "borders", "", "Lcom/example/xie/workbench/writing/PenStroke;", "(Lcom/example/xie/workbench/PageParameters;Ljava/lang/Integer;)Ljava/util/List;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class NotePages {
    public static final int $stable = 0;
    public static final NotePages INSTANCE = new NotePages();

    private NotePages() {
    }

    public final boolean alternating(PageParameters p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return p.getMixedPageRows() && !p.getDoublePage();
    }

    public final int pageRows(PageParameters p, int page) {
        Intrinsics.checkNotNullParameter(p, "p");
        if (alternating(p)) {
            return Math.min(p.getRows(), page % 2 == 0 ? p.getLeftPageRows() : p.getRightPageRows());
        }
        return totalRows(p);
    }

    public static /* synthetic */ int count$default(NotePages notePages, PageParameters pageParameters, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return notePages.count(pageParameters, z);
    }

    public final int count(PageParameters p, boolean right) {
        Intrinsics.checkNotNullParameter(p, "p");
        if (p.getDoublePage() && p.getMixedPageRows()) {
            return Math.min(p.getRows(), right ? p.getRightPageRows() : p.getLeftPageRows());
        }
        return p.getRows();
    }

    public final int totalRows(PageParameters p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return count$default(this, p, false, 2, null) + (p.getDoublePage() ? count(p, true) : 0);
    }

    public final float width(PageParameters p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return p.getDoublePage() ? (p.getWidth() * 2.0f) + p.getPageGap() : p.getWidth();
    }

    public final PageParameters side(PageParameters p, boolean right) {
        Intrinsics.checkNotNullParameter(p, "p");
        int iCount = count(p, right);
        return PageParameters.copy$default(p, 0.0f, Intrinsics.areEqual(p.getDirection(), "横向") ? (p.getHeight() * iCount) / p.getRows() : p.getHeight(), iCount, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4063225, null);
    }

    public static /* synthetic */ List borders$default(NotePages notePages, PageParameters pageParameters, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return notePages.borders(pageParameters, num);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    public final List<PenStroke> borders(PageParameters p, Integer page) {
        boolean z;
        int iCount;
        Intrinsics.checkNotNullParameter(p, "p");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        int i = p.getDoublePage() ? 2 : 1;
        int i2 = 0;
        while (i2 < i) {
            if (page != null) {
                NotePages notePages = INSTANCE;
                if (notePages.alternating(p)) {
                    iCount = notePages.pageRows(p, page.intValue());
                } else {
                    NotePages notePages2 = INSTANCE;
                    if (i2 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    iCount = notePages2.count(p, z);
                }
            } else {
                NotePages notePages3 = INSTANCE;
                if (i2 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                iCount = notePages3.count(p, z);
            }
            int i3 = iCount;
            float width = i2 == 1 ? p.getWidth() + p.getPageGap() : 0.0f;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (Intrinsics.areEqual(p.getDirection(), "横向")) {
                borders$lambda$3$lambda$2$line(linkedHashSet, listCreateListBuilder, width, 0.0f, 0.0f, p.getWidth(), 0.0f);
                borders$lambda$3$lambda$2$line(linkedHashSet, listCreateListBuilder, width, p.getWidth(), p.getHeight(), 0.0f, p.getHeight());
                int i4 = 0;
                while (i4 < i3) {
                    int i5 = i4 + 1;
                    float height = (i5 * p.getHeight()) / p.getRows();
                    borders$lambda$3$lambda$2$line(linkedHashSet, listCreateListBuilder, width, 0.0f, height, p.getWidth(), height);
                    float fDoubleLine = NotePagination.INSTANCE.doubleLine(p);
                    if (fDoubleLine > 0.0f) {
                        float f = height - fDoubleLine;
                        borders$lambda$3$lambda$2$line(linkedHashSet, listCreateListBuilder, width, 0.0f, f, p.getWidth(), f);
                    }
                    i4 = i5;
                }
            } else {
                borders$lambda$3$lambda$2$line(linkedHashSet, listCreateListBuilder, width, 0.0f, 0.0f, 0.0f, p.getHeight());
                borders$lambda$3$lambda$2$line(linkedHashSet, listCreateListBuilder, width, p.getWidth(), 0.0f, p.getWidth(), p.getHeight());
                int i6 = 0;
                while (i6 < i3) {
                    int i7 = i6 + 1;
                    float width2 = (i7 * p.getWidth()) / i3;
                    borders$lambda$3$lambda$2$line(linkedHashSet, listCreateListBuilder, width, width2, 0.0f, width2, p.getHeight());
                    i6 = i7;
                }
            }
            i2++;
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    private static final void borders$lambda$3$lambda$2$line(Set<String> set, List<PenStroke> list, float f, float f2, float f3, float f4, float f5) {
        if (set.add(CollectionsKt.joinToString$default(CollectionsKt.sorted(CollectionsKt.listOf((Object[]) new String[]{((float) Math.rint(f2 * 1000.0f)) + "," + ((float) Math.rint(f3 * 1000.0f)), ((float) Math.rint(f4 * 1000.0f)) + "," + ((float) Math.rint(1000.0f * f5))})), "/", null, null, 0, null, null, 62, null))) {
            list.add(new PenStroke(CollectionsKt.listOf((Object[]) new PenPoint[]{new PenPoint(f2 + f, f3), new PenPoint(f4 + f, f5)}), null, null, 0, 14, null));
        }
    }
}
