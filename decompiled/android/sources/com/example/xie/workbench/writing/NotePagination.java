package com.example.xie.workbench.writing;

import com.example.xie.workbench.PageParameters;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: NotePagination.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\tH\u0002J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0013J\u000e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0018\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\tH\u0002J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u001e2\u0006\u0010\u001f\u001a\u00020\u00132\b\b\u0002\u0010 \u001a\u00020\u0015J?\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010&J\u0094\u0001\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u001e0\u001e2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$2$\u0010)\u001a \u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050*2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020.2.\b\u0002\u0010/\u001a(\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001e\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u001e\u0018\u000100R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000¨\u00061"}, m444d2 = {"Lcom/example/xie/workbench/writing/NotePagination;", "", "<init>", "()V", "size", "", "p", "Lcom/example/xie/workbench/PageParameters;", "percent", "", "doubleLine", "indentSize", "characters", "indent", "lineIndent", "style", "Lcom/example/xie/workbench/writing/NoteTextStyle;", "(Lcom/example/xie/workbench/PageParameters;Lcom/example/xie/workbench/writing/NoteTextStyle;)Ljava/lang/Float;", "prohibited", "", "substantive", "", OperatorName.CLOSE_AND_STROKE, "invisible", OperatorName.CURVE_TO, "", "latin", "unit", "start", "wrapEnds", "", TextBundle.TEXT_ENTRY, "splitWords", "row", "first", "e", "Lcom/example/xie/workbench/writing/WritingEffects;", "absolute", "(Lcom/example/xie/workbench/PageParameters;IZLcom/example/xie/workbench/writing/WritingEffects;ILjava/lang/Float;)F", "pages", "Lcom/example/xie/workbench/writing/NoteLine;", "estimate", "Lkotlin/Function4;", "formulaMode", "Lcom/example/xie/workbench/writing/NoteFormulaMode;", "note", "Lcom/example/xie/workbench/writing/NoteFormatting;", "wrapFormula", "Lkotlin/Function3;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class NotePagination {
    public static final int $stable = 0;
    public static final NotePagination INSTANCE = new NotePagination();
    private static final String prohibited = "，。、；：？！,.；：？！;:!?％%‰°℃…—～~》〉】〕）)］]｝}〗〙〛”’」』»›";

    private final boolean latin(char c) {
        if ('A' <= c && c < '[') {
            return true;
        }
        if ('a' <= c && c < '{') {
            return true;
        }
        if ('0' > c || c >= ':') {
            return 192 <= c && c < 592;
        }
        return true;
    }

    private NotePagination() {
    }

    public static /* synthetic */ float size$default(NotePagination notePagination, PageParameters pageParameters, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = pageParameters.getFontScale();
        }
        return notePagination.size(pageParameters, i);
    }

    public final float size(PageParameters p, int percent) {
        Intrinsics.checkNotNullParameter(p, "p");
        boolean zAreEqual = Intrinsics.areEqual(p.getDirection(), "横向");
        float height = (zAreEqual ? p.getHeight() : p.getWidth()) / p.getRows();
        float fDoubleLine = zAreEqual ? doubleLine(p) : 0.0f;
        if (fDoubleLine > 0.0f) {
            height = Math.max(0.1f, height - fDoubleLine);
        }
        return height * (RangesKt.coerceIn(percent, 10, 500) / 100.0f);
    }

    public final float doubleLine(PageParameters p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return Math.min((float) (Math.floor((((double) RangesKt.coerceIn(p.getDoubleLine(), 0.0f, 50.0f)) * 10.0d) + 0.5d) / 10.0d), p.getHeight() / p.getRows());
    }

    private final float indentSize(PageParameters p, int characters) {
        return Math.max(0.5f, (size$default(this, p, 0, 2, null) + p.getLetterSpacing()) - 1.0f) * characters;
    }

    public final float indent(PageParameters p) {
        Intrinsics.checkNotNullParameter(p, "p");
        if (p.getParagraphIndentEnabled()) {
            return indentSize(p, p.getIndent());
        }
        return 0.0f;
    }

    public final Float lineIndent(PageParameters p, NoteTextStyle style) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(style, "style");
        Integer indent = style.getIndent();
        if (indent != null) {
            indent.intValue();
            if (!style.getLineLayout()) {
                indent = null;
            }
            if (indent != null) {
                return Float.valueOf(INSTANCE.indentSize(p, indent.intValue()));
            }
        }
        return null;
    }

    public final boolean substantive(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String str = s;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Character.isLetterOrDigit(cCharAt) || CollectionsKt.listOf((Object[]) new Integer[]{10, 25, 26, 27, 28}).contains(Integer.valueOf(Character.getType(cCharAt)))) {
                return true;
            }
        }
        return false;
    }

    public final boolean invisible(char c) {
        return StringsKt.contains$default((CharSequence) "\u00ad͏\u061cᅟᅠ឴឵\u180e\u200b\u200c\u200d\u200e\u200f\u202a\u202b\u202c\u202d\u202e\u2060\u2061\u2062\u2063\u2064\u206a\u206b\u206c\u206d\u206e\u206f\ufeff￼ﾠ", c, false, 2, (Object) null) || CollectionsKt.listOf((Object[]) new Integer[]{16, 15}).contains(Integer.valueOf(Character.getType(c)));
    }

    private final int unit(String s, int start) {
        int i;
        int i2 = start + 1;
        while (latin(s.charAt(start)) && i2 < s.length()) {
            if (latin(s.charAt(i2))) {
                i2++;
            } else {
                if (!StringsKt.contains$default((CharSequence) "'’-‐‑_", s.charAt(i2), false, 2, (Object) null) || (i = i2 + 1) >= s.length() || !latin(s.charAt(i2 - 1)) || !latin(s.charAt(i))) {
                    break;
                }
                i2 = i;
            }
        }
        while (i2 < s.length() && StringsKt.contains$default((CharSequence) prohibited, s.charAt(i2), false, 2, (Object) null)) {
            i2++;
        }
        return i2 - start;
    }

    public static /* synthetic */ List wrapEnds$default(NotePagination notePagination, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return notePagination.wrapEnds(str, z);
    }

    public final List<Integer> wrapEnds(String text, boolean splitWords) {
        Intrinsics.checkNotNullParameter(text, "text");
        ArrayList arrayList = new ArrayList();
        int iUnit = 0;
        while (iUnit < text.length()) {
            iUnit += splitWords ? 1 : unit(text, iUnit);
            while (iUnit < text.length() && StringsKt.contains$default((CharSequence) prohibited, text.charAt(iUnit), false, 2, (Object) null)) {
                iUnit++;
            }
            arrayList.add(Integer.valueOf(iUnit));
        }
        return arrayList;
    }

    public static /* synthetic */ float start$default(NotePagination notePagination, PageParameters pageParameters, int i, boolean z, WritingEffects writingEffects, int i2, Float f, int i3, Object obj) {
        if ((i3 & 32) != 0) {
            f = null;
        }
        return notePagination.start(pageParameters, i, z, writingEffects, i2, f);
    }

    public final float start(PageParameters p, int row, boolean first, WritingEffects e, int absolute, Float lineIndent) {
        float fIndent;
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(e, "e");
        if (lineIndent != null) {
            fIndent = lineIndent.floatValue();
        } else {
            fIndent = (first || (row == 0 && Intrinsics.areEqual(p.getFirstLine(), "首行缩进"))) ? indent(p) : 0.0f;
        }
        return fIndent + Math.min(WritingEffects.lineSpacing$default(e, absolute, false, 2, null), Math.max(0.0f, (Math.max(1.0f, p.getWidth()) - fIndent) - 0.2f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List pages$default(NotePagination notePagination, String str, PageParameters pageParameters, WritingEffects writingEffects, Function4 function4, NoteFormulaMode noteFormulaMode, NoteFormatting noteFormatting, Function3 function3, int i, Object obj) {
        NoteFormatting noteFormatting2;
        NoteFormulaMode noteFormulaMode2 = (i & 16) != 0 ? NoteFormulaMode.Plain : noteFormulaMode;
        if ((i & 32) != 0) {
            noteFormatting2 = new NoteFormatting(null, null, null, 0.0f, 0.0f, 0.0f, null, 127, null);
        } else {
            noteFormatting2 = noteFormatting;
        }
        return notePagination.pages(str, pageParameters, writingEffects, function4, noteFormulaMode2, noteFormatting2, (i & 64) != 0 ? null : function3);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x050e A[LOOP:5: B:108:0x0508->B:110:0x050e, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v7, types: [T, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v6, types: [T, java.util.List] */
    public final List<List<NoteLine>> pages(String text, PageParameters p, WritingEffects e, Function4<? super Character, ? super Integer, ? super Integer, ? super Integer, Float> estimate, NoteFormulaMode formulaMode, NoteFormatting note, Function3<? super String, ? super List<Integer>, ? super Integer, ? extends List<NoteLine>> wrapFormula) throws IOException {
        int i;
        ArrayList arrayList;
        NotePagination notePagination;
        List<NoteLine> listPlus;
        int i2;
        ArrayList arrayList2;
        List list;
        float fMax;
        Ref.FloatRef floatRef;
        Ref.BooleanRef booleanRef;
        int i3;
        int i4;
        Ref.ObjectRef objectRef;
        String str;
        ArrayList arrayList3;
        Iterator<Integer> it;
        boolean z;
        List<NoteLine> listListOf;
        String text2 = text;
        PageParameters p2 = p;
        NoteFormulaMode formulaMode2 = formulaMode;
        NoteFormatting note2 = note;
        Intrinsics.checkNotNullParameter(text2, "text");
        Intrinsics.checkNotNullParameter(p2, "p");
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(estimate, "estimate");
        Intrinsics.checkNotNullParameter(formulaMode2, "formulaMode");
        Intrinsics.checkNotNullParameter(note2, "note");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        String str2 = text2;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 10;
            if (i5 >= str2.length()) {
                break;
            }
            char cCharAt = str2.charAt(i5);
            int i7 = i6 + 1;
            if (cCharAt == '\r') {
                listCreateListBuilder.add(TuplesKt.m451to('\n', Integer.valueOf(i6)));
            } else if ((cCharAt != '\n' || i6 <= 0 || text2.charAt(i6 - 1) != '\r') && (StringsKt.contains$default((CharSequence) "\t\n\u200c", cCharAt, false, 2, (Object) null) || !INSTANCE.invisible(cCharAt))) {
                listCreateListBuilder.add(TuplesKt.m451to(Character.valueOf(cCharAt), Integer.valueOf(i6)));
            }
            i5++;
            i6 = i7;
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        String strJoinToString$default = CollectionsKt.joinToString$default(listBuild, "", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.writing.NotePagination$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotePagination.pages$lambda$5((Pair) obj);
            }
        }, 30, null);
        int i8 = NotePages.INSTANCE.totalRows(p2);
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        ArrayList arrayList4 = new ArrayList();
        List listSplit$default = StringsKt.split$default((CharSequence) strJoinToString$default, new char[]{'\n'}, false, 0, 6, (Object) null);
        boolean zAreEqual = Intrinsics.areEqual(p2.getDirection(), "横向");
        boolean z2 = !zAreEqual;
        boolean z3 = true;
        int i9 = 0;
        int i10 = 0;
        for (Object obj : listSplit$default) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str3 = (String) obj;
            int length = i9 + str3.length() + 1;
            Pair pair = (Pair) CollectionsKt.getOrNull(listBuild, i9);
            NoteTextStyle noteTextStyleM327at = note2.m327at(pair != null ? ((Number) pair.getSecond()).intValue() : text2.length());
            objectRef2.element = !Boolean.valueOf(noteTextStyleM327at.getLineLayout()).booleanValue() ? noteTextStyleM327at.getIndent() : 0;
            String str4 = str3;
            StringBuilder sb = new StringBuilder();
            int length2 = str4.length();
            boolean z4 = z2;
            int i12 = 0;
            while (i12 < length2) {
                int i13 = length2;
                char cCharAt2 = str4.charAt(i12);
                int i14 = i12;
                String str5 = str4;
                if (StringsKt.contains$default((CharSequence) "\t\u200c", cCharAt2, false, 2, (Object) null) || !INSTANCE.invisible(cCharAt2)) {
                    sb.append(cCharAt2);
                }
                i12 = i14 + 1;
                str4 = str5;
                length2 = i13;
            }
            boolean z5 = false;
            String string = sb.toString();
            if (zAreEqual && NoteFormula.INSTANCE.isFormula(string, formulaMode2)) {
                IntRange intRangeUntil = RangesKt.until(i9, string.length() + i9);
                i2 = 10;
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                Iterator<Integer> it2 = intRangeUntil.iterator();
                while (it2.hasNext()) {
                    arrayList5.add(Integer.valueOf(((Number) ((Pair) listBuild.get(((IntIterator) it2).nextInt())).getSecond()).intValue()));
                }
                ArrayList arrayList6 = arrayList5;
                if (wrapFormula == 0 || (listListOf = wrapFormula.invoke(string, arrayList6, Integer.valueOf(arrayList4.size()))) == null) {
                    Integer num = (Integer) CollectionsKt.firstOrNull((List) arrayList6);
                    listListOf = CollectionsKt.listOf(new NoteLine(string, true, arrayList6, num != null ? num.intValue() : text.length(), false, null, false, 112, null));
                }
                arrayList4.addAll(listListOf);
            } else {
                i2 = 10;
                if (!INSTANCE.substantive(string)) {
                    if (!arrayList4.isEmpty() && i10 < CollectionsKt.getLastIndex(listSplit$default)) {
                        Pair pair2 = (Pair) CollectionsKt.getOrNull(listBuild, i9);
                        arrayList4.add(new NoteLine("", false, null, pair2 != null ? ((Number) pair2.getSecond()).intValue() : text.length(), false, null, false, 116, null));
                    }
                } else {
                    Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                    objectRef3.element = new StringBuilder();
                    Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    booleanRef2.element = z3;
                    Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                    objectRef4.element = new ArrayList();
                    int i15 = i9;
                    arrayList2 = arrayList4;
                    Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
                    Ref.FloatRef floatRef2 = new Ref.FloatRef();
                    List list2 = listBuild;
                    int i16 = i15;
                    z2 = z4;
                    Ref.ObjectRef objectRef6 = objectRef2;
                    int i17 = i8;
                    Ref.ObjectRef objectRef7 = objectRef5;
                    Ref.BooleanRef booleanRef3 = booleanRef2;
                    int i18 = i17;
                    Ref.ObjectRef objectRef8 = objectRef3;
                    Ref.ObjectRef objectRef9 = objectRef6;
                    floatRef2.element = pages$lambda$13$rowStart(arrayList2, z2, objectRef5, booleanRef2, e, p, i17, objectRef6);
                    int i19 = 0;
                    while (i19 < string.length()) {
                        NotePagination notePagination2 = INSTANCE;
                        int iUnit = notePagination2.unit(string, i19);
                        int i20 = i19 + iUnit;
                        String strSubstring = string.substring(i19, i20);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        String strReplace$default = StringsKt.replace$default(strSubstring, '\t', ' ', false, 4, (Object) null);
                        ArrayList arrayList7 = arrayList2;
                        Ref.ObjectRef objectRef10 = objectRef4;
                        int i21 = i18;
                        int i22 = i16;
                        List list3 = list2;
                        Ref.FloatRef floatRef3 = floatRef2;
                        float fPages$lambda$13$measure = pages$lambda$13$measure(strReplace$default, z2, estimate, objectRef8, list3, i22, i19, arrayList7, i21, p);
                        boolean z6 = z2;
                        Ref.ObjectRef objectRef11 = objectRef8;
                        List list4 = list3;
                        int i23 = i22;
                        String str6 = strReplace$default;
                        int iIntValue = ((Number) ((Pair) list4.get(i23 + i19 + StringsKt.getLastIndex(str6))).getSecond()).intValue();
                        if (CharsKt.isWhitespace(StringsKt.last(str6))) {
                            fMax = 0.0f;
                        } else {
                            Float spacing = note2.m327at(iIntValue).getSpacing();
                            fMax = Math.max(0.0f, 1.0f - (spacing != null ? spacing.floatValue() : p.getLetterSpacing()));
                        }
                        if (!zAreEqual && fMax > 0.0f) {
                            fMax = Math.max(fMax, size$default(notePagination2, p, 0, 2, null) - estimate.invoke(Character.valueOf(StringsKt.last(str6)), Integer.valueOf(DesktopFontMixer.INSTANCE.positionIndex(pages$lambda$13$rowOnSide(arrayList7, i21, p), ((StringBuilder) objectRef11.element).length() + StringsKt.getLastIndex(str6))), Integer.valueOf(iIntValue), Integer.valueOf(arrayList7.size() % i21)).floatValue());
                        }
                        char cCharAt3 = strReplace$default.charAt(0);
                        if (((CharSequence) objectRef11.element).length() == 0) {
                            Ref.BooleanRef booleanRef4 = booleanRef3;
                            int i24 = i19;
                            Ref.ObjectRef objectRef12 = objectRef7;
                            pages$lambda$13$setLineIndent(objectRef12, arrayList7, note, list4, i23, floatRef3, z6, booleanRef4, e, p, i21, objectRef9, i24);
                            objectRef = objectRef12;
                            arrayList2 = arrayList7;
                            i23 = i23;
                            floatRef = floatRef3;
                            z2 = z6;
                            i3 = i24;
                            booleanRef = booleanRef4;
                            i4 = i21;
                        } else {
                            arrayList2 = arrayList7;
                            z2 = z6;
                            floatRef = floatRef3;
                            booleanRef = booleanRef3;
                            i3 = i19;
                            i4 = i21;
                            objectRef = objectRef7;
                        }
                        float fPages$lambda$13$rowStart = pages$lambda$13$rowStart(arrayList2, z2, objectRef, booleanRef, e, p, i4, objectRef9);
                        objectRef7 = objectRef;
                        Ref.BooleanRef booleanRef5 = booleanRef;
                        int i25 = i4;
                        Ref.ObjectRef objectRef13 = objectRef9;
                        float fMax2 = !zAreEqual ? Math.max(0.2f, p.getHeight()) : Math.max(1.0f, p.getWidth()) - Math.min(e.lineSpacing(arrayList2.size(), true), Math.max(0.0f, (Math.max(1.0f, p.getWidth()) - fPages$lambda$13$rowStart) - 0.2f));
                        if (((CharSequence) objectRef11.element).length() > 0 && floatRef.element + fPages$lambda$13$measure + fMax > fMax2) {
                            if (r13.length() != 1) {
                                z = false;
                            } else if (!StringsKt.contains$default((CharSequence) prohibited, cCharAt3, false, 2, (Object) null)) {
                                z = false;
                            }
                            boolean z7 = z2;
                            Ref.FloatRef floatRef4 = floatRef;
                            ArrayList arrayList8 = arrayList2;
                            pages$lambda$13$appendLine(objectRef11, arrayList8, booleanRef5, objectRef10, text, objectRef7, floatRef4, z7, e, p, i25, objectRef13);
                            int i26 = i3;
                            int i27 = i23;
                            objectRef10 = objectRef10;
                            pages$lambda$13$setLineIndent(objectRef7, arrayList8, note, list4, i27, floatRef4, z7, booleanRef5, e, p, i25, objectRef13, i26);
                            booleanRef5 = booleanRef5;
                            objectRef7 = objectRef7;
                            i25 = i25;
                            floatRef = floatRef4;
                            objectRef11 = objectRef11;
                            fPages$lambda$13$measure = pages$lambda$13$measure(strReplace$default, z7, estimate, objectRef11, list4, i27, i26, arrayList8, i25, p);
                            z2 = z7;
                            i23 = i27;
                            arrayList2 = arrayList8;
                            str = strReplace$default;
                            list4 = list4;
                            ((StringBuilder) objectRef11.element).append(str);
                            List list5 = (List) objectRef10.element;
                            IntRange intRangeUntil2 = RangesKt.until(i20 - iUnit, i20);
                            String str7 = string;
                            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil2, 10));
                            it = intRangeUntil2.iterator();
                            while (it.hasNext()) {
                                arrayList3.add(Integer.valueOf(((Number) ((Pair) list4.get(((IntIterator) it).nextInt() + i23)).getSecond()).intValue()));
                            }
                            list5.addAll(arrayList3);
                            floatRef.element += fPages$lambda$13$measure;
                            note2 = note;
                            list2 = list4;
                            floatRef2 = floatRef;
                            objectRef9 = objectRef13;
                            booleanRef3 = booleanRef5;
                            string = str7;
                            i19 = i20;
                            i18 = i25;
                            i16 = i23;
                            objectRef8 = objectRef11;
                            objectRef4 = objectRef10;
                            z5 = false;
                        }
                        str = r13;
                        ((StringBuilder) objectRef11.element).append(str);
                        List list6 = (List) objectRef10.element;
                        IntRange intRangeUntil3 = RangesKt.until(i20 - iUnit, i20);
                        String str8 = string;
                        arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil3, 10));
                        it = intRangeUntil3.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(Integer.valueOf(((Number) ((Pair) list4.get(((IntIterator) it).nextInt() + i23)).getSecond()).intValue()));
                        }
                        list6.addAll(arrayList3);
                        floatRef.element += fPages$lambda$13$measure;
                        note2 = note;
                        list2 = list4;
                        floatRef2 = floatRef;
                        objectRef9 = objectRef13;
                        booleanRef3 = booleanRef5;
                        string = str8;
                        i19 = i20;
                        i18 = i25;
                        i16 = i23;
                        objectRef8 = objectRef11;
                        objectRef4 = objectRef10;
                        z5 = false;
                    }
                    Ref.ObjectRef objectRef14 = objectRef4;
                    Ref.ObjectRef objectRef15 = objectRef8;
                    int i28 = i18;
                    objectRef2 = objectRef9;
                    Ref.BooleanRef booleanRef6 = booleanRef3;
                    i2 = 10;
                    Ref.FloatRef floatRef5 = floatRef2;
                    List list7 = list2;
                    text2 = text;
                    p2 = p;
                    if (((CharSequence) objectRef15.element).length() > 0) {
                        list = list7;
                        ArrayList arrayList9 = arrayList2;
                        boolean z8 = z2;
                        i8 = i28;
                        pages$lambda$13$appendLine(objectRef15, arrayList9, booleanRef6, objectRef14, text2, objectRef7, floatRef5, z8, e, p2, i8, objectRef2);
                        arrayList2 = arrayList9;
                        z2 = z8;
                    } else {
                        list = list7;
                        i8 = i28;
                    }
                }
                formulaMode2 = formulaMode;
                note2 = note;
                listBuild = list;
                arrayList4 = arrayList2;
                i = i2;
                i10 = i11;
                i9 = length;
                z3 = true;
            }
            text2 = text;
            p2 = p;
            list = listBuild;
            arrayList2 = arrayList4;
            z2 = z4;
            formulaMode2 = formulaMode;
            note2 = note;
            listBuild = list;
            arrayList4 = arrayList2;
            i = i2;
            i10 = i11;
            i9 = length;
            z3 = true;
        }
        ArrayList arrayList10 = arrayList4;
        int i29 = i;
        while (true) {
            arrayList = arrayList10;
            if (arrayList.isEmpty()) {
                notePagination = this;
                break;
            }
            notePagination = this;
            if (notePagination.substantive(((NoteLine) CollectionsKt.first((List) arrayList10)).getText())) {
                break;
            }
            arrayList10.remove(0);
        }
        while (!arrayList.isEmpty() && !notePagination.substantive(((NoteLine) CollectionsKt.last((List) arrayList10)).getText())) {
            arrayList10.remove(CollectionsKt.getLastIndex(arrayList10));
        }
        List listChunked = CollectionsKt.chunked(arrayList10, i8);
        if (listChunked.isEmpty()) {
            listChunked = CollectionsKt.listOf(CollectionsKt.emptyList());
        }
        List<List> list8 = listChunked;
        ArrayList arrayList11 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list8, i29));
        for (List list9 : list8) {
            if (p2.getDoublePage()) {
                List list10 = list9;
                listPlus = CollectionsKt.plus((Collection) pages$lambda$17$compact(z2, text2, CollectionsKt.take(list10, NotePages.count$default(NotePages.INSTANCE, p2, false, 2, null)), NotePages.count$default(NotePages.INSTANCE, p2, false, 2, null)), (Iterable) pages$lambda$17$compact(z2, text2, CollectionsKt.drop(list10, NotePages.count$default(NotePages.INSTANCE, p2, false, 2, null)), NotePages.INSTANCE.count(p2, true)));
            } else {
                listPlus = pages$lambda$17$compact(z2, text2, list9, i8);
            }
            arrayList11.add(listPlus);
        }
        return arrayList11;
    }

    static final CharSequence pages$lambda$5(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(((Character) it.getFirst()).charValue());
    }

    private static final PageParameters pages$rowSettings(PageParameters pageParameters, int i, Ref.ObjectRef<Integer> objectRef, int i2) {
        PageParameters pageParametersCopy$default;
        PageParameters pageParametersSide = pageParameters;
        if (pageParametersSide.getDoublePage()) {
            pageParametersSide = NotePages.INSTANCE.side(pageParametersSide, i2 % i >= NotePages.count$default(NotePages.INSTANCE, pageParametersSide, false, 2, null));
        }
        PageParameters pageParameters2 = pageParametersSide;
        Integer num = objectRef.element;
        return (num == null || (pageParametersCopy$default = PageParameters.copy$default(pageParameters2, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, num.intValue(), 0, false, false, false, true, false, 0.0f, false, 0, 0, 4126719, null)) == null) ? pageParameters2 : pageParametersCopy$default;
    }

    private static final int pages$lambda$13$rowOnSide(List<NoteLine> list, int i, PageParameters pageParameters) {
        int size = list.size() % i;
        return (!pageParameters.getDoublePage() || size < NotePages.count$default(NotePages.INSTANCE, pageParameters, false, 2, null)) ? size : size - NotePages.count$default(NotePages.INSTANCE, pageParameters, false, 2, null);
    }

    private static final int pages$lambda$13$buildRowOnSide(List<NoteLine> list, int i, PageParameters pageParameters) {
        int iPages$lambda$13$rowOnSide = pages$lambda$13$rowOnSide(list, i, pageParameters);
        List listDrop = CollectionsKt.drop(list, list.size() - iPages$lambda$13$rowOnSide);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listDrop) {
            if (INSTANCE.substantive(((NoteLine) obj).getText())) {
                break;
            }
            arrayList.add(obj);
        }
        return iPages$lambda$13$rowOnSide - arrayList.size();
    }

    private static final float pages$lambda$13$rowStart(List<NoteLine> list, boolean z, Ref.ObjectRef<Float> objectRef, Ref.BooleanRef booleanRef, WritingEffects writingEffects, PageParameters pageParameters, int i, Ref.ObjectRef<Integer> objectRef2) {
        PageParameters pageParametersPages$rowSettings = pages$rowSettings(pageParameters, i, objectRef2, list.size());
        if (z) {
            Float f = objectRef.element;
            if (f != null) {
                return f.floatValue();
            }
            if (booleanRef.element) {
                return INSTANCE.indent(pageParametersPages$rowSettings);
            }
            return 0.0f;
        }
        return INSTANCE.start(pageParametersPages$rowSettings, pages$lambda$13$rowOnSide(list, i, pageParameters), booleanRef.element, writingEffects, list.size(), objectRef.element);
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [T, java.lang.Float] */
    private static final void pages$lambda$13$setLineIndent(Ref.ObjectRef<Float> objectRef, List<NoteLine> list, NoteFormatting noteFormatting, List<Pair<Character, Integer>> list2, int i, Ref.FloatRef floatRef, boolean z, Ref.BooleanRef booleanRef, WritingEffects writingEffects, PageParameters pageParameters, int i2, Ref.ObjectRef<Integer> objectRef2, int i3) {
        float fPages$lambda$13$rowStart = pages$lambda$13$rowStart(list, z, objectRef, booleanRef, writingEffects, pageParameters, i2, objectRef2);
        objectRef.element = INSTANCE.lineIndent(pages$rowSettings(pageParameters, i2, objectRef2, list.size()), noteFormatting.m327at(list2.get(i + i3).getSecond().intValue()));
        floatRef.element += pages$lambda$13$rowStart(list, z, objectRef, booleanRef, writingEffects, pageParameters, i2, objectRef2) - fPages$lambda$13$rowStart;
    }

    /* JADX WARN: Type inference failed for: r14v2, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, java.lang.StringBuilder] */
    private static final void pages$lambda$13$appendLine(Ref.ObjectRef<StringBuilder> objectRef, List<NoteLine> list, Ref.BooleanRef booleanRef, Ref.ObjectRef<List<Integer>> objectRef2, String str, Ref.ObjectRef<Float> objectRef3, Ref.FloatRef floatRef, boolean z, WritingEffects writingEffects, PageParameters pageParameters, int i, Ref.ObjectRef<Integer> objectRef4) {
        String string = objectRef.element.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (INSTANCE.substantive(string)) {
            boolean z2 = booleanRef.element;
            List list2 = CollectionsKt.toList(objectRef2.element);
            Integer num = (Integer) CollectionsKt.firstOrNull((List) objectRef2.element);
            list.add(new NoteLine(string, z2, list2, num != null ? num.intValue() : str.length(), false, null, false, 112, null));
            booleanRef.element = false;
        } else if (!list.isEmpty()) {
            list.add(new NoteLine("", false, null, 0, false, null, false, 124, null));
        }
        objectRef.element = new StringBuilder();
        objectRef2.element = new ArrayList();
        objectRef3.element = null;
        floatRef.element = pages$lambda$13$rowStart(list, z, objectRef3, booleanRef, writingEffects, pageParameters, i, objectRef4);
    }

    private static final float pages$lambda$13$measure(String str, boolean z, Function4<? super Character, ? super Integer, ? super Integer, ? super Integer, Float> function4, Ref.ObjectRef<StringBuilder> objectRef, List<Pair<Character, Integer>> list, int i, int i2, List<NoteLine> list2, int i3, PageParameters pageParameters) {
        String str2 = str;
        ArrayList arrayList = new ArrayList(str2.length());
        int i4 = 0;
        int i5 = 0;
        while (i4 < str2.length()) {
            int i6 = i5 + 1;
            arrayList.add(Float.valueOf(Math.max(z ? 0.2f : 0.01f, function4.invoke(Character.valueOf(str2.charAt(i4)), Integer.valueOf(DesktopFontMixer.INSTANCE.positionIndex(z ? pages$lambda$13$rowOnSide(list2, i3, pageParameters) : pages$lambda$13$buildRowOnSide(list2, i3, pageParameters), objectRef.element.length() + i5)), list.get(i + i2 + i5).getSecond(), Integer.valueOf(list2.size() % i3)).floatValue())));
            i4++;
            i5 = i6;
        }
        return CollectionsKt.sumOfFloat(arrayList);
    }

    private static final List<NoteLine> pages$lambda$17$compact(boolean z, String str, List<NoteLine> list, int i) {
        int length;
        if (!z) {
            ArrayList arrayList = new ArrayList();
            boolean z2 = false;
            for (Object obj : list) {
                if (z2) {
                    arrayList.add(obj);
                } else if (INSTANCE.substantive(((NoteLine) obj).getText())) {
                    arrayList.add(obj);
                    z2 = true;
                }
            }
            list = arrayList;
        }
        List<NoteLine> mutableList = CollectionsKt.toMutableList((Collection) list);
        NoteLine noteLine = (NoteLine) CollectionsKt.lastOrNull((List) mutableList);
        if (noteLine != null) {
            Integer num = (Integer) CollectionsKt.lastOrNull((List) noteLine.getSourceIndices());
            length = num != null ? num.intValue() + 1 : noteLine.getAnchor();
        } else {
            length = str.length();
        }
        int i2 = length;
        while (mutableList.size() < i) {
            mutableList.add(new NoteLine("", false, null, i2, false, null, true, 52, null));
        }
        return mutableList;
    }
}
