package com.example.xie.workbench.writing;

import com.example.xie.workbench.PageParameters;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NoteFormatting.kt */
@Metadata(m443d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0005J%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, m444d2 = {"Lcom/example/xie/workbench/writing/NotePages;", "", "<init>", "()V", "alternating", "", "p", "Lcom/example/xie/workbench/PageParameters;", "pageRows", "", "page", "count", "right", "totalRows", "width", "", "side", "borders", "", "Lcom/example/xie/workbench/writing/PenStroke;", "(Lcom/example/xie/workbench/PageParameters;Ljava/lang/Integer;)Ljava/util/List;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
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
        int count = count(p, right);
        return PageParameters.copy$default(p, 0.0f, Intrinsics.areEqual(p.getDirection(), "横向") ? (p.getHeight() * count) / p.getRows() : p.getHeight(), count, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4063225, null);
    }

    public static /* synthetic */ List borders$default(NotePages notePages, PageParameters pageParameters, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return notePages.borders(pageParameters, num);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.example.xie.workbench.writing.PenStroke> borders(com.example.xie.workbench.PageParameters r14, java.lang.Integer r15) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.NotePages.borders(com.example.xie.workbench.PageParameters, java.lang.Integer):java.util.List");
    }

    private static final void borders$lambda$3$lambda$2$line(Set<String> set, List<PenStroke> list, float f, float f2, float f3, float f4, float f5) {
        if (set.add(CollectionsKt.joinToString$default(CollectionsKt.sorted(CollectionsKt.listOf((Object[]) new String[]{((float) Math.rint(f2 * 1000.0f)) + "," + ((float) Math.rint(f3 * 1000.0f)), ((float) Math.rint(f4 * 1000.0f)) + "," + ((float) Math.rint(1000.0f * f5))})), "/", null, null, 0, null, null, 62, null))) {
            list.add(new PenStroke(CollectionsKt.listOf((Object[]) new PenPoint[]{new PenPoint(f2 + f, f3), new PenPoint(f4 + f, f5)}), null, null, 0, 14, null));
        }
    }
}
