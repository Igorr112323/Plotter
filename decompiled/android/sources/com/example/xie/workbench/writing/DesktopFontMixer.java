package com.example.xie.workbench.writing;

import com.example.xie.workbench.FontChoice;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: DesktopRandom.kt */
@Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\f\u001a\u00020\u0005J\u0016\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005¨\u0006\u0010"}, m444d2 = {"Lcom/example/xie/workbench/writing/DesktopFontMixer;", "", "<init>", "()V", "positionIndex", "", "row", "column", "sequence", "", "Lcom/example/xie/workbench/FontChoice;", "choices", "seed", "combinedSize", "base", "font", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class DesktopFontMixer {
    public static final int $stable = 0;
    public static final DesktopFontMixer INSTANCE = new DesktopFontMixer();

    private DesktopFontMixer() {
    }

    public final int positionIndex(int row, int column) {
        return (RangesKt.coerceAtLeast(row, 0) * 397) + RangesKt.coerceAtLeast(column, 0);
    }

    public final List<FontChoice> sequence(List<FontChoice> choices, int seed) {
        Intrinsics.checkNotNullParameter(choices, "choices");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : choices) {
            String name = ((FontChoice) obj).getName();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = name.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (hashSet.add(lowerCase)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.size() < 2) {
            return arrayList2;
        }
        ArrayList<FontChoice> arrayList3 = arrayList2;
        boolean z = true;
        if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
            Iterator it = arrayList3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((FontChoice) it.next()).getPriority() > 0) {
                    z = false;
                    break;
                }
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (FontChoice fontChoice : arrayList3) {
            int coerceIn = z ? 100 : RangesKt.coerceIn(fontChoice.getPriority(), 0, 100);
            ArrayList arrayList5 = new ArrayList(coerceIn);
            for (int i = 0; i < coerceIn; i++) {
                arrayList5.add(fontChoice);
            }
            CollectionsKt.addAll(arrayList4, arrayList5);
        }
        List<FontChoice> mutableList = CollectionsKt.toMutableList((Collection) arrayList4);
        DesktopRandom desktopRandom = new DesktopRandom(seed);
        for (int lastIndex = CollectionsKt.getLastIndex(mutableList); lastIndex > 0; lastIndex--) {
            int next = desktopRandom.next(lastIndex + 1);
            FontChoice fontChoice2 = mutableList.get(lastIndex);
            mutableList.set(lastIndex, mutableList.get(next));
            mutableList.set(next, fontChoice2);
        }
        return mutableList;
    }

    public final int combinedSize(int base, int font) {
        return RangesKt.coerceIn((int) Math.floor((RangesKt.coerceIn(base, 10, 500) * (RangesKt.coerceIn(font, 10, 500) / 100.0d)) + 0.5d), 10, 500);
    }
}
