package com.example.xie.workbench;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: AndroidTypefaceFont.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, m444d2 = {"Lcom/example/xie/workbench/SkeletonPaths;", "", "<init>", "()V", "trace", "", "Lcom/example/xie/workbench/writing/PenStroke;", "mask", "", OperatorName.SET_LINE_WIDTH, "", OperatorName.CLOSE_PATH, "cursive", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class SkeletonPaths {
    public static final int $stable = 0;
    public static final SkeletonPaths INSTANCE = new SkeletonPaths();

    private SkeletonPaths() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00bb, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r32v13 */
    /* JADX WARN: Type inference failed for: r32v14 */
    /* JADX WARN: Type inference failed for: r32v15 */
    /* JADX WARN: Type inference failed for: r32v3 */
    /* JADX WARN: Type inference failed for: r32v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r32v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r32v6 */
    /* JADX WARN: Type inference failed for: r32v7 */
    /* JADX WARN: Type inference failed for: r32v8 */
    /* JADX WARN: Type inference failed for: r32v9 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.example.xie.workbench.writing.PenStroke> trace(boolean[] r33, int r34, int r35, boolean r36) {
        /*
            Method dump skipped, instruction units count: 1095
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.SkeletonPaths.trace(boolean[], int, int, boolean):java.util.List");
    }

    private static final List<Integer> trace$neighbours(int i, int i2, boolean[] zArr, int i3) {
        int i4;
        int i5;
        int i6 = i3 % i;
        int i7 = i3 / i;
        IntRange intRange = new IntRange(-1, 1);
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            IntRange intRange2 = new IntRange(-1, 1);
            ArrayList arrayList2 = new ArrayList();
            Iterator<Integer> it2 = intRange2.iterator();
            while (it2.hasNext()) {
                int iNextInt2 = ((IntIterator) it2).nextInt();
                Integer num = null;
                if ((iNextInt2 != 0 || iNextInt != 0) && (i4 = i6 + iNextInt2) >= 0 && i4 < i && (i5 = i7 + iNextInt) >= 0) {
                    if (i5 < i2) {
                        int i8 = i3 + (iNextInt * i);
                        Integer numValueOf = Integer.valueOf(i8 + iNextInt2);
                        if (zArr[numValueOf.intValue()] && (iNextInt2 == 0 || iNextInt == 0 || (!zArr[i3 + iNextInt2] && !zArr[i8]))) {
                            num = numValueOf;
                        }
                    }
                }
                if (num != null) {
                    arrayList2.add(num);
                }
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        return arrayList;
    }

    private static final long trace$edge(int i, int i2) {
        return (((long) Math.min(i, i2)) << 32) + ((long) Math.max(i, i2));
    }
}
