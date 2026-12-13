package com.example.xie.workbench.writing;

import com.example.xie.workbench.PageParameters;
import com.example.xie.workbench.writing.NoteFormula;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;

/* compiled from: GridPagination.kt */
@Metadata(m443d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0007H\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u000bJ\u001a\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00182\u0006\u0010\u0011\u001a\u00020\u0012J\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001cJH\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001e2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020\u001c2\b\b\u0002\u0010%\u001a\u00020&J\"\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u001e2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006)"}, m444d2 = {"Lcom/example/xie/workbench/writing/GridPagination;", "", "<init>", "()V", "noEnd", "", "digit", "", OperatorName.CURVE_TO, "", "tokenLength", "", TextBundle.TEXT_ENTRY, "index", "enabled", "cellWidth", "", "p", "Lcom/example/xie/workbench/PageParameters;", "cellHeight", "maximumSpacing", "size", "count", "geometryErrors", "", "formulaSource", "Lcom/example/xie/workbench/writing/NoteFormula$Source;", "mode", "Lcom/example/xie/workbench/writing/NoteFormulaMode;", "pages", "", "Lcom/example/xie/workbench/writing/GridCell;", "e", "Lcom/example/xie/workbench/writing/WritingEffects;", "formatting", "Lcom/example/xie/workbench/writing/GridFormatting;", "formulaMode", "rowFormatting", "Lcom/example/xie/workbench/writing/NoteFormatting;", "lines", "cells", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class GridPagination {
    public static final int $stable = 0;
    public static final GridPagination INSTANCE = new GridPagination();
    private static final String noEnd = "《〈【〔（(［[｛{“‘";

    /* compiled from: GridPagination.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GridAlignment.values().length];
            try {
                iArr[GridAlignment.Center.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GridAlignment.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final boolean digit(char c) {
        if ('0' > c || c >= ':') {
            return 65296 <= c && c < 65306;
        }
        return true;
    }

    private GridPagination() {
    }

    private final int tokenLength(String text, int index, boolean enabled) {
        if (!enabled || !digit(text.charAt(index))) {
            return 1;
        }
        int i = index + 1;
        while (i < text.length() && digit(text.charAt(i))) {
            i++;
        }
        return i - index;
    }

    public final float cellWidth(PageParameters p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return Math.max(0.1f, (Math.max(0.1f, p.getWidth()) - ((p.getColumns() - 1) * Math.max(0.0f, p.getColumnSpacing()))) / p.getColumns());
    }

    public final float cellHeight(PageParameters p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return Math.max(0.1f, (Math.max(0.1f, p.getHeight()) - ((p.getRows() - 1) * Math.max(0.0f, p.getRowSpacing()))) / p.getRows());
    }

    public final float maximumSpacing(float size, int count) {
        if (count > 1) {
            return RangesKt.coerceIn((size - (count * 0.1f)) / (count - 1), 0.0f, 50.0f);
        }
        return 50.0f;
    }

    public final Map<String, String> geometryErrors(PageParameters p) {
        Intrinsics.checkNotNullParameter(p, "p");
        Map createMapBuilder = MapsKt.createMapBuilder();
        if (Math.abs(p.getWidth()) > Float.MAX_VALUE || p.getColumns() < 1 || p.getWidth() + 1.0E-4f < p.getColumns() * 0.1f) {
            createMapBuilder.put("width", "页面过小，请增大宽度或减少列数");
        } else if (Math.abs(p.getColumnSpacing()) > Float.MAX_VALUE || p.getColumnSpacing() < 0.0f || p.getColumnSpacing() > INSTANCE.maximumSpacing(p.getWidth(), p.getColumns()) + 1.0E-4f) {
            createMapBuilder.put("columnSpacing", "列间距过大，请减小间距");
        }
        if (Math.abs(p.getHeight()) > Float.MAX_VALUE || p.getRows() < 1 || p.getHeight() + 1.0E-4f < p.getRows() * 0.1f) {
            createMapBuilder.put("height", "页面过小，请增大高度或减少行数");
        } else if (Math.abs(p.getRowSpacing()) > Float.MAX_VALUE || p.getRowSpacing() < 0.0f || p.getRowSpacing() > INSTANCE.maximumSpacing(p.getHeight(), p.getRows()) + 1.0E-4f) {
            createMapBuilder.put("rowSpacing", "行间距过大，请减小间距");
        }
        return MapsKt.build(createMapBuilder);
    }

    public final NoteFormula.Source formulaSource(String text, NoteFormulaMode mode) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode != NoteFormulaMode.Plain && NoteFormula.INSTANCE.isFormula(text, mode)) {
            return NoteFormula.INSTANCE.source(text, mode);
        }
        if (!GridFormula.INSTANCE.contains(text)) {
            return null;
        }
        return new NoteFormula.Source(text, CollectionsKt.toList(StringsKt.getIndices(text)), null, 4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:268:0x07f5, code lost:
    
        if (r9.getLineLayout() != false) goto L233;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0652 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0680 A[LOOP:10: B:184:0x067a->B:186:0x0680, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x06ab A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x060c  */
    /* JADX WARN: Type inference failed for: r0v86, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v89, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v36, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v7, types: [com.example.xie.workbench.writing.GridCell[], java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.util.List<com.example.xie.workbench.writing.GridCell>> pages(java.lang.String r46, com.example.xie.workbench.PageParameters r47, com.example.xie.workbench.writing.WritingEffects r48, com.example.xie.workbench.writing.GridFormatting r49, com.example.xie.workbench.writing.NoteFormulaMode r50, com.example.xie.workbench.writing.NoteFormatting r51) {
        /*
            Method dump skipped, instructions count: 2800
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.GridPagination.pages(java.lang.String, com.example.xie.workbench.PageParameters, com.example.xie.workbench.writing.WritingEffects, com.example.xie.workbench.writing.GridFormatting, com.example.xie.workbench.writing.NoteFormulaMode, com.example.xie.workbench.writing.NoteFormatting):java.util.List");
    }

    private static final void pages$advanceRow(Ref.IntRef intRef, Ref.IntRef intRef2, PageParameters pageParameters, Ref.IntRef intRef3) {
        intRef.element = 0;
        intRef2.element++;
        if (intRef2.element >= pageParameters.getRows()) {
            intRef2.element = 0;
            intRef3.element++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00dd, code lost:
    
        if (r12.equals("首行缩进") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0102, code lost:
    
        r10 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0100, code lost:
    
        if (r23 != false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void pages$rowLayout(com.example.xie.workbench.PageParameters r12, kotlin.jvm.internal.Ref.FloatRef r13, com.example.xie.workbench.writing.WritingEffects r14, kotlin.jvm.internal.Ref.IntRef r15, kotlin.jvm.internal.Ref.IntRef r16, kotlin.jvm.internal.Ref.FloatRef r17, kotlin.jvm.internal.Ref.IntRef r18, kotlin.jvm.internal.Ref.IntRef r19, com.example.xie.workbench.writing.GridFormatting r20, java.lang.String r21, int r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.GridPagination.pages$rowLayout(com.example.xie.workbench.PageParameters, kotlin.jvm.internal.Ref$FloatRef, com.example.xie.workbench.writing.WritingEffects, kotlin.jvm.internal.Ref$IntRef, kotlin.jvm.internal.Ref$IntRef, kotlin.jvm.internal.Ref$FloatRef, kotlin.jvm.internal.Ref$IntRef, kotlin.jvm.internal.Ref$IntRef, com.example.xie.workbench.writing.GridFormatting, java.lang.String, int, boolean):void");
    }

    static /* synthetic */ void pages$add$default(List list, Ref.IntRef intRef, Ref.ObjectRef objectRef, Ref.IntRef intRef2, Ref.IntRef intRef3, Ref.IntRef intRef4, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, String str, int i, List list2, int i2, boolean z, int i3, String str2, int i4, Object obj) {
        pages$add(list, intRef, objectRef, intRef2, intRef3, intRef4, floatRef, floatRef2, str, (i4 & 512) != 0 ? 0 : i, (i4 & 1024) != 0 ? CollectionsKt.emptyList() : list2, (i4 & 2048) != 0 ? 1 : i2, (i4 & 4096) != 0 ? false : z, (i4 & 8192) != 0 ? 0 : i3, (i4 & 16384) != 0 ? null : str2);
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.example.xie.workbench.writing.GridCell] */
    private static final void pages$add(List<List<GridCell>> list, Ref.IntRef intRef, Ref.ObjectRef<GridCell> objectRef, Ref.IntRef intRef2, Ref.IntRef intRef3, Ref.IntRef intRef4, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, String str, int i, List<Integer> list2, int i2, boolean z, int i3, String str2) {
        while (list.size() <= intRef.element) {
            list.add(new ArrayList());
        }
        int i4 = intRef2.element;
        int i5 = intRef3.element;
        int i6 = intRef4.element;
        float max = Math.max(0.0f, floatRef.element);
        float max2 = Math.max(0.0f, floatRef2.element);
        Integer num = (Integer) CollectionsKt.firstOrNull((List) list2);
        objectRef.element = new GridCell(i4, i5, str, i6, max, max2, i, num != null ? num.intValue() : -1, list2.isEmpty() ? str.length() : (((Number) CollectionsKt.last((List) list2)).intValue() - ((Number) CollectionsKt.first((List) list2)).intValue()) + 1, i2, z, null, list2, i3, str2, 2048, null);
        intRef4.element += str.length();
        List<GridCell> list3 = list.get(intRef.element);
        GridCell gridCell = objectRef.element;
        Intrinsics.checkNotNull(gridCell);
        list3.add(gridCell);
        intRef3.element += i2;
    }

    static final CharSequence pages$lambda$12$lambda$8(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(((Character) it.getFirst()).charValue());
    }

    public final List<String> lines(List<GridCell> cells, PageParameters p) {
        Intrinsics.checkNotNullParameter(cells, "cells");
        Intrinsics.checkNotNullParameter(p, "p");
        int rows = p.getRows();
        ArrayList arrayList = new ArrayList(rows);
        for (int i = 0; i < rows; i++) {
            arrayList.add(new StringBuilder());
        }
        ArrayList arrayList2 = arrayList;
        int[] iArr = new int[p.getRows()];
        final Comparator comparator = new Comparator() { // from class: com.example.xie.workbench.writing.GridPagination$lines$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((GridCell) t).getRow()), Integer.valueOf(((GridCell) t2).getRow()));
            }
        };
        for (GridCell gridCell : CollectionsKt.sortedWith(cells, new Comparator() { // from class: com.example.xie.workbench.writing.GridPagination$lines$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int compare = comparator.compare(t, t2);
                return compare != 0 ? compare : ComparisonsKt.compareValues(Integer.valueOf(((GridCell) t).getColumn()), Integer.valueOf(((GridCell) t2).getColumn()));
            }
        })) {
            int size = arrayList2.size();
            int row = gridCell.getRow();
            if (row >= 0 && row < size) {
                int columns = p.getColumns();
                int column = gridCell.getColumn();
                if (column >= 0 && column < columns) {
                    StringBuilder sb = (StringBuilder) arrayList2.get(gridCell.getRow());
                    int column2 = gridCell.getColumn() + iArr[gridCell.getRow()];
                    while (sb.length() < column2) {
                        sb.append(' ');
                    }
                    String text = (gridCell.getRunLength() > 1 || gridCell.getFormula()) ? gridCell.getText() : StringsKt.take(gridCell.getText(), 1);
                    sb.append(text);
                    int row2 = gridCell.getRow();
                    iArr[row2] = iArr[row2] + (text.length() - gridCell.getColumnSpan());
                }
            }
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            String sb2 = ((StringBuilder) it.next()).toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
            arrayList4.add(StringsKt.trimEnd((CharSequence) sb2).toString());
        }
        return arrayList4;
    }
}
