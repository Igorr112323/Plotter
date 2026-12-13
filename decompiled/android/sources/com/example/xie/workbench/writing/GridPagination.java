package com.example.xie.workbench.writing;

import com.example.xie.workbench.PageParameters;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: GridPagination.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0007H\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u000bJ\u001a\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00182\u0006\u0010\u0011\u001a\u00020\u0012J\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001cJH\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001e2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020\u001c2\b\b\u0002\u0010%\u001a\u00020&J\"\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u001e2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006)"}, m444d2 = {"Lcom/example/xie/workbench/writing/GridPagination;", "", "<init>", "()V", "noEnd", "", "digit", "", OperatorName.CURVE_TO, "", "tokenLength", "", TextBundle.TEXT_ENTRY, "index", "enabled", "cellWidth", "", "p", "Lcom/example/xie/workbench/PageParameters;", "cellHeight", "maximumSpacing", "size", "count", "geometryErrors", "", "formulaSource", "Lcom/example/xie/workbench/writing/NoteFormula$Source;", "mode", "Lcom/example/xie/workbench/writing/NoteFormulaMode;", "pages", "", "Lcom/example/xie/workbench/writing/GridCell;", "e", "Lcom/example/xie/workbench/writing/WritingEffects;", "formatting", "Lcom/example/xie/workbench/writing/GridFormatting;", "formulaMode", "rowFormatting", "Lcom/example/xie/workbench/writing/NoteFormatting;", "lines", "cells", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class GridPagination {
    public static final int $stable = 0;
    public static final GridPagination INSTANCE = new GridPagination();
    private static final String noEnd = "《〈【〔（(［[｛{“‘";

    /* JADX INFO: compiled from: GridPagination.kt */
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
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        if (Math.abs(p.getWidth()) > Float.MAX_VALUE || p.getColumns() < 1 || p.getWidth() + 1.0E-4f < p.getColumns() * 0.1f) {
            mapCreateMapBuilder.put("width", "页面过小，请增大宽度或减少列数");
        } else if (Math.abs(p.getColumnSpacing()) > Float.MAX_VALUE || p.getColumnSpacing() < 0.0f || p.getColumnSpacing() > INSTANCE.maximumSpacing(p.getWidth(), p.getColumns()) + 1.0E-4f) {
            mapCreateMapBuilder.put("columnSpacing", "列间距过大，请减小间距");
        }
        if (Math.abs(p.getHeight()) > Float.MAX_VALUE || p.getRows() < 1 || p.getHeight() + 1.0E-4f < p.getRows() * 0.1f) {
            mapCreateMapBuilder.put("height", "页面过小，请增大高度或减少行数");
        } else if (Math.abs(p.getRowSpacing()) > Float.MAX_VALUE || p.getRowSpacing() < 0.0f || p.getRowSpacing() > INSTANCE.maximumSpacing(p.getHeight(), p.getRows()) + 1.0E-4f) {
            mapCreateMapBuilder.put("rowSpacing", "行间距过大，请减小间距");
        }
        return MapsKt.build(mapCreateMapBuilder);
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

    public static /* synthetic */ List pages$default(GridPagination gridPagination, String str, PageParameters pageParameters, WritingEffects writingEffects, GridFormatting gridFormatting, NoteFormulaMode noteFormulaMode, NoteFormatting noteFormatting, int i, Object obj) {
        NoteFormatting noteFormatting2;
        GridFormatting gridFormatting2 = (i & 8) != 0 ? new GridFormatting(null, null, null, 7, null) : gridFormatting;
        NoteFormulaMode noteFormulaMode2 = (i & 16) != 0 ? NoteFormulaMode.Plain : noteFormulaMode;
        if ((i & 32) != 0) {
            noteFormatting2 = new NoteFormatting(null, null, null, 0.0f, 0.0f, 0.0f, null, 127, null);
        } else {
            noteFormatting2 = noteFormatting;
        }
        return gridPagination.pages(str, pageParameters, writingEffects, gridFormatting2, noteFormulaMode2, noteFormatting2);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0526  */
    /* JADX WARN: Code duplicated, block: B:147:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:151:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:155:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:164:0x0608  */
    /* JADX WARN: Code duplicated, block: B:165:0x060c  */
    /* JADX WARN: Code duplicated, block: B:167:0x0624  */
    /* JADX WARN: Code duplicated, block: B:174:0x063b  */
    /* JADX WARN: Code duplicated, block: B:178:0x0652 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x0659  */
    /* JADX WARN: Code duplicated, block: B:184:0x0680 A[LOOP:10: B:182:0x067a->B:184:0x0680, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:187:0x069e  */
    /* JADX WARN: Code duplicated, block: B:188:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:191:0x06ab A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:193:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:196:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:197:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:200:0x0709  */
    /* JADX WARN: Code duplicated, block: B:202:0x0711  */
    /* JADX WARN: Code duplicated, block: B:245:0x0833 A[LOOP:15: B:243:0x082d->B:245:0x0833, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:248:0x0887  */
    /* JADX WARN: Code duplicated, block: B:253:0x08ab  */
    /* JADX WARN: Code duplicated, block: B:262:0x08d8  */
    /* JADX WARN: Code duplicated, block: B:265:0x08e3 A[LOOP:16: B:263:0x08dd->B:265:0x08e3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:268:0x08f5  */
    /* JADX WARN: Code duplicated, block: B:270:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:271:0x0900  */
    /* JADX WARN: Code duplicated, block: B:273:0x0908 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:274:0x090a  */
    /* JADX WARN: Code duplicated, block: B:275:0x090f  */
    /* JADX WARN: Code duplicated, block: B:278:0x091c  */
    /* JADX WARN: Code duplicated, block: B:280:0x0923  */
    /* JADX WARN: Code duplicated, block: B:283:0x0931  */
    /* JADX WARN: Code duplicated, block: B:285:0x0946  */
    /* JADX WARN: Code duplicated, block: B:287:0x0962  */
    /* JADX WARN: Code duplicated, block: B:292:0x09a3  */
    /* JADX WARN: Code duplicated, block: B:298:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:300:0x09cd  */
    /* JADX WARN: Code duplicated, block: B:303:0x09db  */
    /* JADX WARN: Code duplicated, block: B:304:0x09f5  */
    /* JADX WARN: Code duplicated, block: B:308:0x0a08 A[LOOP:19: B:306:0x0a02->B:308:0x0a08, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:312:0x0a28 A[LOOP:20: B:310:0x0a22->B:312:0x0a28, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:315:0x0a3f  */
    /* JADX WARN: Code duplicated, block: B:317:0x0a4e  */
    /* JADX WARN: Code duplicated, block: B:319:0x0a51  */
    /* JADX WARN: Code duplicated, block: B:320:0x0a53  */
    /* JADX WARN: Code duplicated, block: B:324:0x0a62 A[LOOP:21: B:322:0x0a5c->B:324:0x0a62, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v51 */
    /* JADX WARN: Type inference failed for: r11v52 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r8v7, types: [com.example.xie.workbench.writing.GridCell[], java.lang.Object[]] */
    public final List<List<GridCell>> pages(String text, PageParameters p, WritingEffects e, GridFormatting formatting, NoteFormulaMode formulaMode, NoteFormatting rowFormatting) {
        String str;
        NoteTextStyle noteTextStyleM327at;
        GridAlignment defaultAlignment;
        Iterator it;
        int i;
        Iterator it2;
        List<GridCell> list;
        Iterator it3;
        int iCoerceIn;
        Iterator it4;
        int columnSpan;
        int iMin;
        int column;
        int iCoerceAtLeast;
        int i2;
        int columnSpan2;
        int i3;
        ArrayList arrayList;
        int i4;
        int i5;
        Iterator it5;
        int i6;
        int i7;
        int iFloor;
        int columnSpan3;
        Iterator it6;
        int columnSpan4;
        int i8;
        int i9;
        Integer indent;
        int iIntValue;
        Ref.FloatRef floatRef;
        char c;
        Ref.IntRef intRef;
        ArrayList arrayList2;
        String str2;
        Ref.IntRef intRef2;
        int i10;
        boolean z;
        Ref.IntRef intRef3;
        Ref.FloatRef floatRef2;
        int i11;
        Ref.FloatRef floatRef3;
        int i12;
        char c2;
        boolean z2;
        char c3;
        char c4;
        boolean z3;
        int iMax;
        char c5;
        Ref.IntRef intRef4;
        int i13;
        List list2;
        Ref.IntRef intRef5;
        ArrayList arrayList3;
        Iterator it7;
        int i14;
        int i15;
        Ref.ObjectRef objectRef;
        char c6;
        int i16;
        ?? r11;
        int i17;
        GridCell gridCell;
        List list3;
        Ref.FloatRef floatRef4;
        int i18;
        Ref.FloatRef floatRef5;
        int i19;
        int iElement;
        List listEmptyList;
        String str3;
        ArrayList arrayListListOf;
        PageParameters p2 = p;
        NoteFormulaMode formulaMode2 = formulaMode;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(p2, "p");
        WritingEffects e2 = e;
        Intrinsics.checkNotNullParameter(e2, "e");
        GridFormatting formatting2 = formatting;
        Intrinsics.checkNotNullParameter(formatting2, "formatting");
        Intrinsics.checkNotNullParameter(formulaMode2, "formulaMode");
        Intrinsics.checkNotNullParameter(rowFormatting, "rowFormatting");
        Map<String, String> mapGeometryErrors = geometryErrors(p2);
        if (!mapGeometryErrors.isEmpty()) {
            throw new IllegalArgumentException(CollectionsKt.joinToString$default(mapGeometryErrors.values(), "；", null, null, 0, null, null, 62, null).toString());
        }
        ArrayList arrayList4 = new ArrayList();
        Ref.IntRef intRef6 = new Ref.IntRef();
        Ref.IntRef intRef7 = new Ref.IntRef();
        Ref.IntRef intRef8 = new Ref.IntRef();
        Ref.IntRef intRef9 = new Ref.IntRef();
        intRef9.element = p2.getColumns();
        Ref.IntRef intRef10 = new Ref.IntRef();
        Ref.FloatRef floatRef6 = new Ref.FloatRef();
        Ref.FloatRef floatRef7 = new Ref.FloatRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        ArrayList arrayList5 = arrayList4;
        Iterator it8 = Regex.findAll$default(new Regex("\\r\\n|\\r|\\n"), text, 0, 2, null).iterator();
        int last = 0;
        while (true) {
            str = "substring(...)";
            if (!it8.hasNext()) {
                break;
            }
            MatchResult matchResult = (MatchResult) it8.next();
            String strSubstring = text.substring(last, matchResult.getRange().getFirst());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            listCreateListBuilder.add(TuplesKt.m451to(strSubstring, Integer.valueOf(last)));
            last = matchResult.getRange().getLast() + 1;
        }
        int i20 = 1;
        String strSubstring2 = text.substring(last);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        listCreateListBuilder.add(TuplesKt.m451to(strSubstring2, Integer.valueOf(last)));
        int i21 = 0;
        for (Object obj : CollectionsKt.build(listCreateListBuilder)) {
            int i22 = i21 + 1;
            if (i21 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            String str4 = (String) pair.component1();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            if (i21 > 0 && intRef8.element != 0) {
                pages$advanceRow(intRef8, intRef7, p2, intRef6);
            }
            String str5 = str4;
            ArrayList arrayList6 = new ArrayList();
            int i23 = 0;
            int i24 = 0;
            while (i23 < str5.length()) {
                char cCharAt = str5.charAt(i23);
                int i25 = i24 + 1;
                if (cCharAt == '\t') {
                    ArrayList arrayList7 = new ArrayList(4);
                    str3 = str5;
                    int i26 = 0;
                    for (int i27 = 4; i26 < i27; i27 = 4) {
                        arrayList7.add(TuplesKt.m451to(' ', Integer.valueOf(iIntValue2 + i24)));
                        i26++;
                    }
                    arrayListListOf = arrayList7;
                } else {
                    str3 = str5;
                    arrayListListOf = !Character.isISOControl(cCharAt) ? CollectionsKt.listOf(TuplesKt.m451to(Character.valueOf(cCharAt), Integer.valueOf(iIntValue2 + i24))) : CollectionsKt.emptyList();
                }
                CollectionsKt.addAll(arrayList6, arrayListListOf);
                i23++;
                i24 = i25;
                str5 = str3;
            }
            ArrayList arrayList8 = arrayList6;
            if (p2.getIndent() > 0) {
                ArrayList arrayList9 = new ArrayList();
                int i28 = 0;
                for (Object obj2 : arrayList8) {
                    if (i28 == 0) {
                        if (!CharsKt.isWhitespace(((Character) ((Pair) obj2).getFirst()).charValue())) {
                            arrayList9.add(obj2);
                            i28 = i20;
                        }
                    } else {
                        arrayList9.add(obj2);
                    }
                }
                ArrayList arrayList10 = arrayList9;
                if (!arrayList10.isEmpty()) {
                    ListIterator listIterator = arrayList10.listIterator(arrayList10.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            if (!CharsKt.isWhitespace(((Character) ((Pair) listIterator.previous()).getFirst()).charValue())) {
                                listEmptyList = CollectionsKt.take(arrayList10, listIterator.nextIndex() + 1);
                                break;
                            }
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                            break;
                        }
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
                arrayList8 = listEmptyList;
            }
            List list4 = arrayList8;
            String strJoinToString$default = CollectionsKt.joinToString$default(list4, "", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.writing.GridPagination$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return GridPagination.pages$lambda$12$lambda$8((Pair) obj3);
                }
            }, 30, null);
            NoteFormula.Source sourceFormulaSource = INSTANCE.formulaSource(str4, formulaMode2);
            if (sourceFormulaSource != null) {
                p = p2;
                WritingEffects writingEffects = e2;
                Ref.IntRef intRef11 = intRef6;
                Ref.FloatRef floatRef8 = floatRef6;
                int i29 = i20;
                pages$rowLayout(p, floatRef8, writingEffects, intRef11, intRef7, floatRef7, intRef9, intRef8, formatting2, strJoinToString$default, 0, true);
                String text2 = sourceFormulaSource.getText();
                List<Integer> offsets = sourceFormulaSource.getOffsets();
                ArrayList arrayList11 = new ArrayList(CollectionsKt.collectionSizeOrDefault(offsets, 10));
                Iterator it9 = offsets.iterator();
                while (it9.hasNext()) {
                    arrayList11.add(Integer.valueOf(iIntValue2 + ((Number) it9.next()).intValue()));
                }
                floatRef6 = floatRef8;
                intRef6 = intRef11;
                Ref.IntRef intRef12 = intRef7;
                floatRef = floatRef7;
                c = 0;
                ArrayList arrayList12 = arrayList5;
                pages$add$default(arrayList12, intRef6, objectRef2, intRef12, intRef8, intRef10, floatRef6, floatRef, text2, 0, arrayList11, Math.max(i29, intRef9.element - intRef8.element), true, 0, sourceFormulaSource.getError(), 8704, null);
                intRef = intRef12;
                intRef10.element += strJoinToString$default.length() - sourceFormulaSource.getText().length();
                pages$advanceRow(intRef8, intRef, p, intRef6);
                objectRef2.element = null;
                arrayList2 = arrayList12;
            } else {
                p = p2;
                floatRef = floatRef7;
                Ref.IntRef intRef13 = intRef6;
                Ref.ObjectRef objectRef3 = objectRef2;
                Ref.IntRef intRef14 = intRef10;
                c = 0;
                intRef = intRef7;
                ArrayList arrayList13 = arrayList5;
                if (strJoinToString$default.length() == 0) {
                    while (arrayList13.size() <= intRef13.element) {
                        arrayList13.add(new ArrayList());
                    }
                    pages$advanceRow(intRef8, intRef, p, intRef13);
                    objectRef3.element = null;
                    intRef6 = intRef13;
                    arrayList2 = arrayList13;
                    intRef10 = intRef14;
                    objectRef2 = objectRef3;
                } else {
                    int i30 = 0;
                    int i31 = 0;
                    ?? r16 = i20;
                    while (i30 < strJoinToString$default.length()) {
                        char cCharAt2 = strJoinToString$default.charAt(i30);
                        if (GridBreakRules.INSTANCE.zeroWidth(cCharAt2) && objectRef3.element != null) {
                            Object obj3 = objectRef3.element;
                            Intrinsics.checkNotNull(obj3);
                            GridCell gridCell2 = (GridCell) obj3;
                            gridCell2.setText(gridCell2.getText() + cCharAt2);
                            Object obj4 = objectRef3.element;
                            Intrinsics.checkNotNull(obj4);
                            GridCell gridCell3 = (GridCell) obj4;
                            gridCell3.setSourceIndices(CollectionsKt.plus((Collection<? extends Object>) gridCell3.getSourceIndices(), ((Pair) list4.get(i30)).getSecond()));
                            Object obj5 = objectRef3.element;
                            Intrinsics.checkNotNull(obj5);
                            int iIntValue3 = ((Number) ((Pair) list4.get(i30)).getSecond()).intValue() + 1;
                            Object obj6 = objectRef3.element;
                            Intrinsics.checkNotNull(obj6);
                            ((GridCell) obj5).setSourceLength(iIntValue3 - ((GridCell) obj6).getSourceIndex());
                            Object obj7 = objectRef3.element;
                            Intrinsics.checkNotNull(obj7);
                            Object obj8 = objectRef3.element;
                            Intrinsics.checkNotNull(obj8);
                            ((GridCell) obj7).setCharacterRunLength(((GridCell) obj8).getText().length());
                            intRef14.element++;
                            i30++;
                        } else if (intRef8.element != 0 || !GridBreakRules.INSTANCE.closing(strJoinToString$default, i30) || objectRef3.element == null) {
                            Ref.IntRef intRef15 = intRef13;
                            ArrayList arrayList14 = arrayList13;
                            if (intRef8.element == 0) {
                                p = p;
                                intRef2 = intRef;
                                i10 = i30;
                                z = r16 == true ? 1 : 0;
                                intRef3 = intRef15;
                                floatRef2 = floatRef;
                                i11 = 0;
                                floatRef3 = floatRef6;
                                pages$rowLayout(p, floatRef3, e, intRef3, intRef2, floatRef2, intRef9, intRef8, formatting, strJoinToString$default, i10, z);
                            } else {
                                p = p;
                                intRef2 = intRef;
                                i10 = i30;
                                z = r16 == true ? 1 : 0;
                                intRef3 = intRef15;
                                floatRef2 = floatRef;
                                i11 = 0;
                                floatRef3 = floatRef6;
                            }
                            int i32 = i31;
                            if (i10 >= i32) {
                                int iUnit = GridBreakRules.INSTANCE.unit(strJoinToString$default, i10) + i10;
                                int i33 = i10;
                                boolean z4 = z;
                                int i34 = i11;
                                while (i33 < iUnit) {
                                    if (GridBreakRules.INSTANCE.zeroWidth(strJoinToString$default.charAt(i33))) {
                                        i33++;
                                    } else {
                                        int i35 = i33 + 1;
                                        if (i35 < iUnit) {
                                            floatRef4 = floatRef3;
                                            i18 = iUnit;
                                            floatRef5 = floatRef2;
                                            i19 = i10;
                                            if (StringsKt.contains$default((CharSequence) "—…", strJoinToString$default.charAt(i33), false, 2, (Object) null) && strJoinToString$default.charAt(i35) == strJoinToString$default.charAt(i33)) {
                                                i34 += 2;
                                                i33 += 2;
                                            }
                                            floatRef3 = floatRef4;
                                            iUnit = i18;
                                            floatRef2 = floatRef5;
                                            i10 = i19;
                                        } else {
                                            floatRef4 = floatRef3;
                                            i18 = iUnit;
                                            floatRef5 = floatRef2;
                                            i19 = i10;
                                        }
                                        if (i34 == 0 || !GridBreakRules.INSTANCE.closing(strJoinToString$default, i33)) {
                                            i34++;
                                        }
                                        if (p.getKeepDigitRunsInOneCell()) {
                                            GridPagination gridPagination = INSTANCE;
                                            if (gridPagination.digit(strJoinToString$default.charAt(i33))) {
                                                iElement = gridPagination.tokenLength(strJoinToString$default, i33, true);
                                            } else {
                                                iElement = GridBreakRules.INSTANCE.element(strJoinToString$default, i33);
                                            }
                                        } else {
                                            iElement = GridBreakRules.INSTANCE.element(strJoinToString$default, i33);
                                        }
                                        i33 += iElement;
                                        floatRef3 = floatRef4;
                                        iUnit = i18;
                                        floatRef2 = floatRef5;
                                        i10 = i19;
                                    }
                                }
                                Ref.FloatRef floatRef9 = floatRef3;
                                int i36 = iUnit;
                                Ref.FloatRef floatRef10 = floatRef2;
                                int i37 = i10;
                                if (i34 <= intRef9.element - intRef8.element || (gridCell = (GridCell) objectRef3.element) == null || gridCell.getRow() != intRef2.element || (list3 = (List) CollectionsKt.getOrNull(arrayList14, intRef3.element)) == null || !CollectionsKt.contains(list3, objectRef3.element)) {
                                    floatRef3 = floatRef9;
                                    floatRef2 = floatRef10;
                                    i10 = i37;
                                    z = z4 ? 1 : 0;
                                } else {
                                    pages$advanceRow(intRef8, intRef2, p, intRef3);
                                    floatRef3 = floatRef9;
                                    floatRef2 = floatRef10;
                                    i10 = i37;
                                    pages$rowLayout(p, floatRef3, e, intRef3, intRef2, floatRef2, intRef9, intRef8, formatting, strJoinToString$default, i10, false);
                                    z = false;
                                }
                                if (i34 > intRef9.element - intRef8.element) {
                                    i12 = i36 - i10;
                                    i31 = i36;
                                } else {
                                    i31 = i36;
                                }
                                if (i12 == 0 || (i17 = i10 + 1) >= strJoinToString$default.length()) {
                                    c2 = cCharAt2;
                                } else {
                                    c2 = cCharAt2;
                                    if (strJoinToString$default.charAt(i17) == c2) {
                                        floatRef3 = floatRef3;
                                        z2 = z;
                                        c3 = 0;
                                        c4 = StringsKt.contains$default((CharSequence) "—…", c2, false, 2, (Object) null) ? (char) 1 : c3;
                                    }
                                    if ((c4 != 0 || intRef9.element <= 1 || intRef9.element - intRef8.element >= 2) && !(GridBreakRules.INSTANCE.opening(strJoinToString$default, i10) && intRef9.element > 1 && intRef8.element == intRef9.element - 1)) {
                                        floatRef6 = floatRef3;
                                        z3 = z2;
                                    } else {
                                        pages$advanceRow(intRef8, intRef2, p, intRef3);
                                        z3 = false;
                                        floatRef6 = floatRef3;
                                        pages$rowLayout(p, floatRef6, e, intRef3, intRef2, floatRef2, intRef9, intRef8, formatting, strJoinToString$default, i10, false);
                                    }
                                    if (i12 > 0) {
                                        iMax = i12;
                                    } else {
                                        iMax = Math.max(GridBreakRules.INSTANCE.element(strJoinToString$default, i10), INSTANCE.tokenLength(strJoinToString$default, i10, p.getKeepDigitRunsInOneCell()));
                                    }
                                    if (i12 != 0 && p.getKeepDigitRunsInOneCell()) {
                                        GridPagination gridPagination2 = INSTANCE;
                                        if (gridPagination2.digit(c2)) {
                                            if (gridPagination2.tokenLength(strJoinToString$default, i10, true) == iMax) {
                                                c5 = 1;
                                            }
                                        }
                                    }
                                    int i38 = i10 + iMax;
                                    char c7 = c5;
                                    String strSubstring3 = strJoinToString$default.substring(i10, i38);
                                    intRef4 = intRef3;
                                    String str6 = str;
                                    Intrinsics.checkNotNullExpressionValue(strSubstring3, str6);
                                    if (iMax > 1 || c7 == 0) {
                                        i13 = c3;
                                    } else {
                                        i13 = iMax;
                                    }
                                    List listSubList = list4.subList(i10, i38);
                                    list2 = list4;
                                    intRef5 = intRef2;
                                    arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSubList, 10));
                                    it7 = listSubList.iterator();
                                    while (it7.hasNext()) {
                                        arrayList3.add(Integer.valueOf(((Number) ((Pair) it7.next()).getSecond()).intValue()));
                                    }
                                    ArrayList arrayList15 = arrayList3;
                                    if (i12 > 0) {
                                        i14 = intRef9.element - intRef8.element;
                                    } else {
                                        i14 = 1;
                                    }
                                    if (iMax > 1 || c7 != 0) {
                                        i15 = c3;
                                    } else {
                                        i15 = iMax;
                                    }
                                    objectRef = objectRef3;
                                    c6 = c3;
                                    pages$add$default(arrayList14, intRef4, objectRef, intRef5, intRef8, intRef14, floatRef6, floatRef2, strSubstring3, i13, arrayList15, i14, false, i15, null, 20480, null);
                                    i16 = (iMax - 1) + i10;
                                    if (c4 != 0) {
                                        i16++;
                                        floatRef = floatRef2;
                                        pages$add$default(arrayList14, intRef4, objectRef, intRef5, intRef8, intRef14, floatRef6, floatRef, String.valueOf(c2), 0, CollectionsKt.listOf(((Pair) list2.get(i16)).getSecond()), 0, false, 0, null, 31232, null);
                                    } else {
                                        floatRef = floatRef2;
                                    }
                                    intRef = intRef5;
                                    r11 = z3;
                                    if (intRef8.element >= intRef9.element) {
                                        r11 = z3;
                                        if (i16 + 1 < strJoinToString$default.length()) {
                                            pages$advanceRow(intRef8, intRef, p, intRef4);
                                            r11 = c6;
                                        }
                                    }
                                    list4 = list2;
                                    c = c6;
                                    arrayList13 = arrayList14;
                                    intRef13 = intRef4;
                                    objectRef3 = objectRef;
                                    intRef14 = intRef14;
                                    str = str6;
                                    r16 = r11;
                                    i30 = i16 + 1;
                                }
                                z2 = z;
                                c3 = 0;
                                if (c4 != 0) {
                                    floatRef6 = floatRef3;
                                    z3 = z2;
                                } else {
                                    floatRef6 = floatRef3;
                                    z3 = z2;
                                }
                                if (i12 > 0) {
                                    iMax = i12;
                                } else {
                                    iMax = Math.max(GridBreakRules.INSTANCE.element(strJoinToString$default, i10), INSTANCE.tokenLength(strJoinToString$default, i10, p.getKeepDigitRunsInOneCell()));
                                }
                                c5 = i12 != 0 ? c3 : c3;
                                int i39 = i10 + iMax;
                                char c8 = c5;
                                String strSubstring4 = strJoinToString$default.substring(i10, i39);
                                intRef4 = intRef3;
                                String str7 = str;
                                Intrinsics.checkNotNullExpressionValue(strSubstring4, str7);
                                if (iMax > 1) {
                                    i13 = c3;
                                } else {
                                    i13 = c3;
                                }
                                List listSubList2 = list4.subList(i10, i39);
                                list2 = list4;
                                intRef5 = intRef2;
                                arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSubList2, 10));
                                it7 = listSubList2.iterator();
                                while (it7.hasNext()) {
                                    arrayList3.add(Integer.valueOf(((Number) ((Pair) it7.next()).getSecond()).intValue()));
                                }
                                ArrayList arrayList16 = arrayList3;
                                if (i12 > 0) {
                                    i14 = intRef9.element - intRef8.element;
                                } else {
                                    i14 = 1;
                                }
                                if (iMax > 1) {
                                    i15 = c3;
                                } else {
                                    i15 = c3;
                                }
                                objectRef = objectRef3;
                                c6 = c3;
                                pages$add$default(arrayList14, intRef4, objectRef, intRef5, intRef8, intRef14, floatRef6, floatRef2, strSubstring4, i13, arrayList16, i14, false, i15, null, 20480, null);
                                i16 = (iMax - 1) + i10;
                                if (c4 != 0) {
                                    i16++;
                                    floatRef = floatRef2;
                                    pages$add$default(arrayList14, intRef4, objectRef, intRef5, intRef8, intRef14, floatRef6, floatRef, String.valueOf(c2), 0, CollectionsKt.listOf(((Pair) list2.get(i16)).getSecond()), 0, false, 0, null, 31232, null);
                                } else {
                                    floatRef = floatRef2;
                                }
                                intRef = intRef5;
                                r11 = z3;
                                if (intRef8.element >= intRef9.element) {
                                    r11 = z3;
                                    if (i16 + 1 < strJoinToString$default.length()) {
                                        pages$advanceRow(intRef8, intRef, p, intRef4);
                                        r11 = c6;
                                    }
                                }
                                list4 = list2;
                                c = c6;
                                arrayList13 = arrayList14;
                                intRef13 = intRef4;
                                objectRef3 = objectRef;
                                intRef14 = intRef14;
                                str = str7;
                                r16 = r11;
                                i30 = i16 + 1;
                            } else {
                                i31 = i32;
                            }
                            i12 = 0;
                            if (i12 == 0) {
                                c2 = cCharAt2;
                                z2 = z;
                                c3 = 0;
                            } else {
                                c2 = cCharAt2;
                                z2 = z;
                                c3 = 0;
                            }
                            if (c4 != 0) {
                                floatRef6 = floatRef3;
                                z3 = z2;
                            } else {
                                floatRef6 = floatRef3;
                                z3 = z2;
                            }
                            if (i12 > 0) {
                                iMax = i12;
                            } else {
                                iMax = Math.max(GridBreakRules.INSTANCE.element(strJoinToString$default, i10), INSTANCE.tokenLength(strJoinToString$default, i10, p.getKeepDigitRunsInOneCell()));
                            }
                            if (i12 != 0) {
                            }
                            int i310 = i10 + iMax;
                            char c9 = c5;
                            String strSubstring5 = strJoinToString$default.substring(i10, i310);
                            intRef4 = intRef3;
                            String str8 = str;
                            Intrinsics.checkNotNullExpressionValue(strSubstring5, str8);
                            if (iMax > 1) {
                                i13 = c3;
                            } else {
                                i13 = c3;
                            }
                            List listSubList3 = list4.subList(i10, i310);
                            list2 = list4;
                            intRef5 = intRef2;
                            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSubList3, 10));
                            it7 = listSubList3.iterator();
                            while (it7.hasNext()) {
                                arrayList3.add(Integer.valueOf(((Number) ((Pair) it7.next()).getSecond()).intValue()));
                            }
                            ArrayList arrayList17 = arrayList3;
                            if (i12 > 0) {
                                i14 = intRef9.element - intRef8.element;
                            } else {
                                i14 = 1;
                            }
                            if (iMax > 1) {
                                i15 = c3;
                            } else {
                                i15 = c3;
                            }
                            objectRef = objectRef3;
                            c6 = c3;
                            pages$add$default(arrayList14, intRef4, objectRef, intRef5, intRef8, intRef14, floatRef6, floatRef2, strSubstring5, i13, arrayList17, i14, false, i15, null, 20480, null);
                            i16 = (iMax - 1) + i10;
                            if (c4 != 0) {
                                i16++;
                                floatRef = floatRef2;
                                pages$add$default(arrayList14, intRef4, objectRef, intRef5, intRef8, intRef14, floatRef6, floatRef, String.valueOf(c2), 0, CollectionsKt.listOf(((Pair) list2.get(i16)).getSecond()), 0, false, 0, null, 31232, null);
                            } else {
                                floatRef = floatRef2;
                            }
                            intRef = intRef5;
                            r11 = z3;
                            if (intRef8.element >= intRef9.element) {
                                r11 = z3;
                                if (i16 + 1 < strJoinToString$default.length()) {
                                    pages$advanceRow(intRef8, intRef, p, intRef4);
                                    r11 = c6;
                                }
                            }
                            list4 = list2;
                            c = c6;
                            arrayList13 = arrayList14;
                            intRef13 = intRef4;
                            objectRef3 = objectRef;
                            intRef14 = intRef14;
                            str = str8;
                            r16 = r11;
                            i30 = i16 + 1;
                        } else {
                            int iElement2 = GridBreakRules.INSTANCE.element(strJoinToString$default, i30);
                            Object obj9 = objectRef3.element;
                            Intrinsics.checkNotNull(obj9);
                            GridCell gridCell4 = (GridCell) obj9;
                            String text3 = gridCell4.getText();
                            int i40 = i30 + iElement2;
                            String strSubstring6 = strJoinToString$default.substring(i30, i40);
                            Intrinsics.checkNotNullExpressionValue(strSubstring6, str);
                            Ref.IntRef intRef16 = intRef13;
                            gridCell4.setText(text3 + strSubstring6);
                            Object obj10 = objectRef3.element;
                            Intrinsics.checkNotNull(obj10);
                            GridCell gridCell5 = (GridCell) obj10;
                            List<Integer> sourceIndices = gridCell5.getSourceIndices();
                            List listSubList4 = list4.subList(i30, i40);
                            ArrayList arrayList18 = arrayList13;
                            ArrayList arrayList19 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSubList4, 10));
                            Iterator it10 = listSubList4.iterator();
                            while (it10.hasNext()) {
                                arrayList19.add(Integer.valueOf(((Number) ((Pair) it10.next()).getSecond()).intValue()));
                            }
                            gridCell5.setSourceIndices(CollectionsKt.plus((Collection) sourceIndices, (Iterable) arrayList19));
                            Object obj11 = objectRef3.element;
                            Intrinsics.checkNotNull(obj11);
                            int iIntValue4 = ((Number) ((Pair) list4.get(i40 - 1)).getSecond()).intValue() + 1;
                            Object obj12 = objectRef3.element;
                            Intrinsics.checkNotNull(obj12);
                            ((GridCell) obj11).setSourceLength(iIntValue4 - ((GridCell) obj12).getSourceIndex());
                            intRef14.element += iElement2;
                            i30 = i40;
                            intRef13 = intRef16;
                            arrayList13 = arrayList18;
                        }
                        c = 0;
                    }
                    intRef6 = intRef13;
                    arrayList2 = arrayList13;
                    intRef10 = intRef14;
                    objectRef2 = objectRef3;
                    str2 = str;
                    if (intRef8.element != 0) {
                        pages$advanceRow(intRef8, intRef, p, intRef6);
                    }
                }
                e2 = e;
                formatting2 = formatting;
                formulaMode2 = formulaMode;
                p2 = p;
                intRef7 = intRef;
                arrayList5 = arrayList2;
                floatRef7 = floatRef;
                i21 = i22;
                str = str2;
                i20 = 1;
            }
            str2 = str;
            e2 = e;
            formatting2 = formatting;
            formulaMode2 = formulaMode;
            p2 = p;
            intRef7 = intRef;
            arrayList5 = arrayList2;
            floatRef7 = floatRef;
            i21 = i22;
            str = str2;
            i20 = 1;
        }
        ArrayList arrayList20 = arrayList5;
        PageParameters pageParameters = p2;
        Iterator it11 = arrayList20.iterator();
        int i41 = 0;
        while (it11.hasNext()) {
            Object next = it11.next();
            int i42 = i41 + 1;
            if (i41 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj13 : (List) next) {
                Integer numValueOf = Integer.valueOf(((GridCell) obj13).getRow());
                Object obj14 = linkedHashMap.get(numValueOf);
                if (obj14 == null) {
                    obj14 = (List) new ArrayList();
                    linkedHashMap.put(numValueOf, obj14);
                }
                ((List) obj14).add(obj13);
            }
            Iterator it12 = linkedHashMap.entrySet().iterator();
            while (it12.hasNext()) {
                Map.Entry entry = (Map.Entry) it12.next();
                int iIntValue5 = ((Number) entry.getKey()).intValue();
                List list5 = (List) entry.getValue();
                GridCell gridCell6 = (GridCell) CollectionsKt.first(list5);
                Integer num = (Integer) CollectionsKt.minOrNull((Iterable) gridCell6.getSourceIndices());
                if (num == null || (noteTextStyleM327at = rowFormatting.m327at(num.intValue())) == null || !noteTextStyleM327at.getLineLayout()) {
                    noteTextStyleM327at = null;
                }
                GridAlignment gridAlignment = (GridAlignment) CollectionsKt.getOrNull(formatting.getAlignments(), (pageParameters.getRows() * i41) + iIntValue5);
                if (noteTextStyleM327at == null || (defaultAlignment = noteTextStyleM327at.getAlignment()) == null) {
                    if (gridAlignment == null) {
                        defaultAlignment = formatting.getDefaultAlignment();
                        if (defaultAlignment == null) {
                            it = it11;
                            i = i42;
                            it2 = it12;
                        }
                    } else {
                        defaultAlignment = gridAlignment;
                    }
                    list = list5;
                    it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((GridCell) it3.next()).setAlignment(defaultAlignment);
                    }
                    i = i42;
                    iCoerceIn = RangesKt.coerceIn((int) Math.floor(((((pageParameters.getWidth() - gridCell6.getStart()) - gridCell6.getEnd()) + pageParameters.getColumnSpacing()) + 1.0E-4f) / (INSTANCE.cellWidth(pageParameters) + pageParameters.getColumnSpacing())), 1, pageParameters.getColumns());
                    if (((GridCell) CollectionsKt.last(list5)).getText().length() == 1) {
                        it = it11;
                        if (StringsKt.contains$default((CharSequence) noEnd, ((GridCell) CollectionsKt.last(list5)).getText().charAt(0), false, 2, (Object) null) && iCoerceIn > 1) {
                            iCoerceIn--;
                        }
                    } else {
                        it = it11;
                    }
                    if (noteTextStyleM327at == null && gridCell6.getFormula()) {
                        Integer indent2 = noteTextStyleM327at.getIndent();
                        gridCell6.setColumn(RangesKt.coerceAtMost(indent2 != null ? indent2.intValue() : 0, iCoerceIn - 1));
                        gridCell6.setColumnSpan(iCoerceIn - gridCell6.getColumn());
                        it2 = it12;
                    } else {
                        it4 = list.iterator();
                        columnSpan = 0;
                        while (it4.hasNext()) {
                            columnSpan += ((GridCell) it4.next()).getColumnSpan();
                        }
                        iMin = Math.min(iCoerceIn, columnSpan);
                        if (noteTextStyleM327at != null) {
                            indent = noteTextStyleM327at.getIndent();
                            if (indent != null) {
                                iIntValue = indent.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            column = RangesKt.coerceAtMost(iIntValue, iCoerceIn - iMin);
                        } else if (gridAlignment == null) {
                            column = gridCell6.getColumn();
                        } else {
                            column = 0;
                        }
                        iCoerceAtLeast = RangesKt.coerceAtLeast((iCoerceIn - column) - iMin, 0);
                        if (defaultAlignment == GridAlignment.Justify) {
                            i3 = 1;
                            if (list5.size() > 1) {
                                arrayList = new ArrayList();
                                i4 = 0;
                                while (i4 < list5.size()) {
                                    ?? r8 = new GridCell[i3];
                                    r8[0] = list5.get(i4);
                                    List listMutableListOf = CollectionsKt.mutableListOf(r8);
                                    i8 = i4 + 1;
                                    if (i8 < list5.size()) {
                                        i9 = column;
                                        if (!StringsKt.contains$default((CharSequence) "—…", ((GridCell) list5.get(i4)).getText().charAt(0), false, 2, (Object) null) && ((GridCell) list5.get(i8)).getText().charAt(0) == ((GridCell) list5.get(i4)).getText().charAt(0)) {
                                            if (((GridCell) list5.get(i8)).getSequence() == ((GridCell) list5.get(i4)).getSequence() + 1) {
                                                listMutableListOf.add(list5.get(i8));
                                                i4 = i8;
                                            }
                                        }
                                        arrayList.add(listMutableListOf);
                                        i4++;
                                        column = i9;
                                        i3 = 1;
                                    } else {
                                        i9 = column;
                                    }
                                    arrayList.add(listMutableListOf);
                                    i4++;
                                    column = i9;
                                    i3 = 1;
                                }
                                i5 = column;
                                i6 = 0;
                                i7 = 0;
                                for (it5 = arrayList.iterator(); it5.hasNext(); it5 = it5) {
                                    Object next2 = it5.next();
                                    int i43 = i6 + 1;
                                    if (i6 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    List list6 = (List) next2;
                                    int i44 = i5 + i7;
                                    if (arrayList.size() > 1) {
                                        iFloor = (int) Math.floor(((((double) i6) * ((double) iCoerceAtLeast)) / ((double) (arrayList.size() - 1))) + 0.5d);
                                    } else {
                                        iFloor = 0;
                                    }
                                    columnSpan3 = i44 + iFloor;
                                    List<GridCell> list7 = list6;
                                    for (GridCell gridCell7 : list7) {
                                        gridCell7.setColumn(Math.min(iCoerceIn - 1, columnSpan3));
                                        columnSpan3 += gridCell7.getColumnSpan();
                                    }
                                    it6 = list7.iterator();
                                    columnSpan4 = 0;
                                    while (it6.hasNext()) {
                                        columnSpan4 += ((GridCell) it6.next()).getColumnSpan();
                                    }
                                    i7 += columnSpan4;
                                    it12 = it12;
                                    i6 = i43;
                                }
                                it2 = it12;
                            } else {
                                int i45 = column;
                                it2 = it12;
                                i2 = WhenMappings.$EnumSwitchMapping$0[defaultAlignment.ordinal()];
                                if (i2 != 1) {
                                    iCoerceAtLeast /= 2;
                                } else if (i2 != 2) {
                                    iCoerceAtLeast = 0;
                                }
                                columnSpan2 = i45 + iCoerceAtLeast;
                                for (GridCell gridCell8 : list) {
                                    gridCell8.setColumn(Math.min(iCoerceIn - 1, columnSpan2));
                                    columnSpan2 += gridCell8.getColumnSpan();
                                }
                            }
                        } else {
                            int i46 = column;
                            it2 = it12;
                            i2 = WhenMappings.$EnumSwitchMapping$0[defaultAlignment.ordinal()];
                            if (i2 != 1) {
                                iCoerceAtLeast /= 2;
                            } else if (i2 != 2) {
                                iCoerceAtLeast = 0;
                            }
                            columnSpan2 = i46 + iCoerceAtLeast;
                            while (r0.hasNext()) {
                                gridCell8.setColumn(Math.min(iCoerceIn - 1, columnSpan2));
                                columnSpan2 += gridCell8.getColumnSpan();
                            }
                        }
                    }
                } else {
                    list = list5;
                    it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((GridCell) it3.next()).setAlignment(defaultAlignment);
                    }
                    i = i42;
                    iCoerceIn = RangesKt.coerceIn((int) Math.floor(((((pageParameters.getWidth() - gridCell6.getStart()) - gridCell6.getEnd()) + pageParameters.getColumnSpacing()) + 1.0E-4f) / (INSTANCE.cellWidth(pageParameters) + pageParameters.getColumnSpacing())), 1, pageParameters.getColumns());
                    if (((GridCell) CollectionsKt.last(list5)).getText().length() == 1) {
                        it = it11;
                        if (StringsKt.contains$default((CharSequence) noEnd, ((GridCell) CollectionsKt.last(list5)).getText().charAt(0), false, 2, (Object) null)) {
                            iCoerceIn--;
                        }
                    } else {
                        it = it11;
                    }
                    if (noteTextStyleM327at == null) {
                        it4 = list.iterator();
                        columnSpan = 0;
                        while (it4.hasNext()) {
                            columnSpan += ((GridCell) it4.next()).getColumnSpan();
                        }
                        iMin = Math.min(iCoerceIn, columnSpan);
                        if (noteTextStyleM327at != null) {
                            indent = noteTextStyleM327at.getIndent();
                            if (indent != null) {
                                iIntValue = indent.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            column = RangesKt.coerceAtMost(iIntValue, iCoerceIn - iMin);
                        } else if (gridAlignment == null) {
                            column = gridCell6.getColumn();
                        } else {
                            column = 0;
                        }
                        iCoerceAtLeast = RangesKt.coerceAtLeast((iCoerceIn - column) - iMin, 0);
                        if (defaultAlignment == GridAlignment.Justify) {
                            i3 = 1;
                            if (list5.size() > 1) {
                                arrayList = new ArrayList();
                                i4 = 0;
                                while (i4 < list5.size()) {
                                    ?? r9 = new GridCell[i3];
                                    r9[0] = list5.get(i4);
                                    List listMutableListOf2 = CollectionsKt.mutableListOf(r9);
                                    i8 = i4 + 1;
                                    if (i8 < list5.size()) {
                                        i9 = column;
                                        if (!StringsKt.contains$default((CharSequence) "—…", ((GridCell) list5.get(i4)).getText().charAt(0), false, 2, (Object) null)) {
                                        }
                                        arrayList.add(listMutableListOf2);
                                        i4++;
                                        column = i9;
                                        i3 = 1;
                                    } else {
                                        i9 = column;
                                    }
                                    arrayList.add(listMutableListOf2);
                                    i4++;
                                    column = i9;
                                    i3 = 1;
                                }
                                i5 = column;
                                i6 = 0;
                                i7 = 0;
                                while (it5.hasNext()) {
                                    Object next3 = it5.next();
                                    int i47 = i6 + 1;
                                    if (i6 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    List list8 = (List) next3;
                                    int i48 = i5 + i7;
                                    if (arrayList.size() > 1) {
                                        iFloor = (int) Math.floor(((((double) i6) * ((double) iCoerceAtLeast)) / ((double) (arrayList.size() - 1))) + 0.5d);
                                    } else {
                                        iFloor = 0;
                                    }
                                    columnSpan3 = i48 + iFloor;
                                    List<GridCell> list9 = list8;
                                    while (r1.hasNext()) {
                                        gridCell7.setColumn(Math.min(iCoerceIn - 1, columnSpan3));
                                        columnSpan3 += gridCell7.getColumnSpan();
                                    }
                                    it6 = list9.iterator();
                                    columnSpan4 = 0;
                                    while (it6.hasNext()) {
                                        columnSpan4 += ((GridCell) it6.next()).getColumnSpan();
                                    }
                                    i7 += columnSpan4;
                                    it12 = it12;
                                    i6 = i47;
                                }
                                it2 = it12;
                            } else {
                                int i49 = column;
                                it2 = it12;
                                i2 = WhenMappings.$EnumSwitchMapping$0[defaultAlignment.ordinal()];
                                if (i2 != 1) {
                                    iCoerceAtLeast /= 2;
                                } else if (i2 != 2) {
                                    iCoerceAtLeast = 0;
                                }
                                columnSpan2 = i49 + iCoerceAtLeast;
                                while (r0.hasNext()) {
                                    gridCell8.setColumn(Math.min(iCoerceIn - 1, columnSpan2));
                                    columnSpan2 += gridCell8.getColumnSpan();
                                }
                            }
                        } else {
                            int i410 = column;
                            it2 = it12;
                            i2 = WhenMappings.$EnumSwitchMapping$0[defaultAlignment.ordinal()];
                            if (i2 != 1) {
                                iCoerceAtLeast /= 2;
                            } else if (i2 != 2) {
                                iCoerceAtLeast = 0;
                            }
                            columnSpan2 = i410 + iCoerceAtLeast;
                            while (r0.hasNext()) {
                                gridCell8.setColumn(Math.min(iCoerceIn - 1, columnSpan2));
                                columnSpan2 += gridCell8.getColumnSpan();
                            }
                        }
                    } else {
                        it4 = list.iterator();
                        columnSpan = 0;
                        while (it4.hasNext()) {
                            columnSpan += ((GridCell) it4.next()).getColumnSpan();
                        }
                        iMin = Math.min(iCoerceIn, columnSpan);
                        if (noteTextStyleM327at != null) {
                            indent = noteTextStyleM327at.getIndent();
                            if (indent != null) {
                                iIntValue = indent.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            column = RangesKt.coerceAtMost(iIntValue, iCoerceIn - iMin);
                        } else if (gridAlignment == null) {
                            column = gridCell6.getColumn();
                        } else {
                            column = 0;
                        }
                        iCoerceAtLeast = RangesKt.coerceAtLeast((iCoerceIn - column) - iMin, 0);
                        if (defaultAlignment == GridAlignment.Justify) {
                            i3 = 1;
                            if (list5.size() > 1) {
                                arrayList = new ArrayList();
                                i4 = 0;
                                while (i4 < list5.size()) {
                                    ?? r10 = new GridCell[i3];
                                    r10[0] = list5.get(i4);
                                    List listMutableListOf3 = CollectionsKt.mutableListOf(r10);
                                    i8 = i4 + 1;
                                    if (i8 < list5.size()) {
                                        i9 = column;
                                        if (!StringsKt.contains$default((CharSequence) "—…", ((GridCell) list5.get(i4)).getText().charAt(0), false, 2, (Object) null)) {
                                        }
                                        arrayList.add(listMutableListOf3);
                                        i4++;
                                        column = i9;
                                        i3 = 1;
                                    } else {
                                        i9 = column;
                                    }
                                    arrayList.add(listMutableListOf3);
                                    i4++;
                                    column = i9;
                                    i3 = 1;
                                }
                                i5 = column;
                                i6 = 0;
                                i7 = 0;
                                while (it5.hasNext()) {
                                    Object next4 = it5.next();
                                    int i411 = i6 + 1;
                                    if (i6 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    List list10 = (List) next4;
                                    int i412 = i5 + i7;
                                    if (arrayList.size() > 1) {
                                        iFloor = (int) Math.floor(((((double) i6) * ((double) iCoerceAtLeast)) / ((double) (arrayList.size() - 1))) + 0.5d);
                                    } else {
                                        iFloor = 0;
                                    }
                                    columnSpan3 = i412 + iFloor;
                                    List<GridCell> list11 = list10;
                                    while (r1.hasNext()) {
                                        gridCell7.setColumn(Math.min(iCoerceIn - 1, columnSpan3));
                                        columnSpan3 += gridCell7.getColumnSpan();
                                    }
                                    it6 = list11.iterator();
                                    columnSpan4 = 0;
                                    while (it6.hasNext()) {
                                        columnSpan4 += ((GridCell) it6.next()).getColumnSpan();
                                    }
                                    i7 += columnSpan4;
                                    it12 = it12;
                                    i6 = i411;
                                }
                                it2 = it12;
                            } else {
                                int i413 = column;
                                it2 = it12;
                                i2 = WhenMappings.$EnumSwitchMapping$0[defaultAlignment.ordinal()];
                                if (i2 != 1) {
                                    iCoerceAtLeast /= 2;
                                } else if (i2 != 2) {
                                    iCoerceAtLeast = 0;
                                }
                                columnSpan2 = i413 + iCoerceAtLeast;
                                while (r0.hasNext()) {
                                    gridCell8.setColumn(Math.min(iCoerceIn - 1, columnSpan2));
                                    columnSpan2 += gridCell8.getColumnSpan();
                                }
                            }
                        } else {
                            int i414 = column;
                            it2 = it12;
                            i2 = WhenMappings.$EnumSwitchMapping$0[defaultAlignment.ordinal()];
                            if (i2 != 1) {
                                iCoerceAtLeast /= 2;
                            } else if (i2 != 2) {
                                iCoerceAtLeast = 0;
                            }
                            columnSpan2 = i414 + iCoerceAtLeast;
                            while (r0.hasNext()) {
                                gridCell8.setColumn(Math.min(iCoerceIn - 1, columnSpan2));
                                columnSpan2 += gridCell8.getColumnSpan();
                            }
                        }
                    }
                }
                pageParameters = p;
                it11 = it;
                it12 = it2;
                i42 = i;
            }
            i41 = i42;
            pageParameters = p;
        }
        ArrayList arrayList21 = arrayList20;
        boolean zIsEmpty = arrayList21.isEmpty();
        List listListOf = arrayList21;
        if (zIsEmpty) {
            listListOf = CollectionsKt.listOf(new ArrayList());
        }
        List list12 = listListOf;
        ArrayList arrayList22 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list12, 10));
        Iterator it13 = list12.iterator();
        while (it13.hasNext()) {
            arrayList22.add(CollectionsKt.toList((List) it13.next()));
        }
        return arrayList22;
    }

    private static final void pages$advanceRow(Ref.IntRef intRef, Ref.IntRef intRef2, PageParameters pageParameters, Ref.IntRef intRef3) {
        intRef.element = 0;
        intRef2.element++;
        if (intRef2.element >= pageParameters.getRows()) {
            intRef2.element = 0;
            intRef3.element++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0102  */
    private static final void pages$rowLayout(PageParameters pageParameters, Ref.FloatRef floatRef, WritingEffects writingEffects, Ref.IntRef intRef, Ref.IntRef intRef2, Ref.FloatRef floatRef2, Ref.IntRef intRef3, Ref.IntRef intRef4, GridFormatting gridFormatting, String str, int i, boolean z) {
        int i2;
        float width = pageParameters.getWidth();
        GridPagination gridPagination = INSTANCE;
        float fMax = Math.max(0.0f, width - gridPagination.cellWidth(pageParameters));
        int iMax = 0;
        floatRef.element = Math.min(WritingEffects.lineSpacing$default(writingEffects, (intRef.element * pageParameters.getRows()) + intRef2.element, false, 2, null), fMax);
        floatRef2.element = Math.min(writingEffects.lineSpacing((intRef.element * pageParameters.getRows()) + intRef2.element, true), Math.max(0.0f, fMax - floatRef.element));
        float fMax2 = Math.max(0.0f, pageParameters.getColumnSpacing());
        intRef3.element = RangesKt.coerceIn((int) Math.floor(((((pageParameters.getWidth() - floatRef.element) - floatRef2.element) + fMax2) + 1.0E-4f) / Math.max(0.1f, gridPagination.cellWidth(pageParameters) + fMax2)), 1, pageParameters.getColumns());
        int iCoerceIn = RangesKt.coerceIn(pageParameters.getIndent(), 0, intRef3.element - 1);
        if (gridFormatting.getDefaultAlignment() == null && intRef2.element <= 0 && !Intrinsics.areEqual(pageParameters.getFirstLine(), "首行左对齐")) {
            int i3 = i;
            int i4 = 0;
            while (i3 < str.length() && i4 < intRef3.element) {
                i3 += INSTANCE.tokenLength(str, i3, pageParameters.getKeepDigitRunsInOneCell());
                i4++;
            }
            String firstLine = pageParameters.getFirstLine();
            int iHashCode = firstLine.hashCode();
            if (iHashCode != -1282815884) {
                if (iHashCode != 1205606014) {
                    if (iHashCode == 1205899720 && firstLine.equals("首行缩进")) {
                        iMax = iCoerceIn;
                    }
                } else if (firstLine.equals("首行居中")) {
                    i2 = (intRef3.element - i4) / 2;
                    iMax = Math.max(0, i2);
                }
            } else if (firstLine.equals("首行右对齐")) {
                i2 = intRef3.element - i4;
                iMax = Math.max(0, i2);
            }
        } else if (z) {
            iMax = iCoerceIn;
        }
        intRef4.element = iMax;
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
        float fMax = Math.max(0.0f, floatRef.element);
        float fMax2 = Math.max(0.0f, floatRef2.element);
        Integer num = (Integer) CollectionsKt.firstOrNull((List) list2);
        objectRef.element = new GridCell(i4, i5, str, i6, fMax, fMax2, i, num != null ? num.intValue() : -1, list2.isEmpty() ? str.length() : (((Number) CollectionsKt.last((List) list2)).intValue() - ((Number) CollectionsKt.first((List) list2)).intValue()) + 1, i2, z, null, list2, i3, str2, 2048, null);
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
                int iCompare = comparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Integer.valueOf(((GridCell) t).getColumn()), Integer.valueOf(((GridCell) t2).getColumn()));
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
            String string = ((StringBuilder) it.next()).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            arrayList4.add(StringsKt.trimEnd((CharSequence) string).toString());
        }
        return arrayList4;
    }
}
