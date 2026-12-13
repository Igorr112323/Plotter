package com.example.xie.workbench.writing;

import com.example.xie.workbench.PageParameters;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;

/* compiled from: NotePagination.kt */
@Metadata(m443d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\tH\u0002J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0013J\u000e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0018\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\tH\u0002J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u001e2\u0006\u0010\u001f\u001a\u00020\u00132\b\b\u0002\u0010 \u001a\u00020\u0015J?\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010&J\u0094\u0001\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u001e0\u001e2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$2$\u0010)\u001a \u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050*2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020.2.\b\u0002\u0010/\u001a(\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001e\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u001e\u0018\u000100R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000¨\u00061"}, m444d2 = {"Lcom/example/xie/workbench/writing/NotePagination;", "", "<init>", "()V", "size", "", "p", "Lcom/example/xie/workbench/PageParameters;", "percent", "", "doubleLine", "indentSize", "characters", "indent", "lineIndent", "style", "Lcom/example/xie/workbench/writing/NoteTextStyle;", "(Lcom/example/xie/workbench/PageParameters;Lcom/example/xie/workbench/writing/NoteTextStyle;)Ljava/lang/Float;", "prohibited", "", "substantive", "", OperatorName.CLOSE_AND_STROKE, "invisible", OperatorName.CURVE_TO, "", "latin", "unit", "start", "wrapEnds", "", TextBundle.TEXT_ENTRY, "splitWords", "row", "first", "e", "Lcom/example/xie/workbench/writing/WritingEffects;", "absolute", "(Lcom/example/xie/workbench/PageParameters;IZLcom/example/xie/workbench/writing/WritingEffects;ILjava/lang/Float;)F", "pages", "Lcom/example/xie/workbench/writing/NoteLine;", "estimate", "Lkotlin/Function4;", "formulaMode", "Lcom/example/xie/workbench/writing/NoteFormulaMode;", "note", "Lcom/example/xie/workbench/writing/NoteFormatting;", "wrapFormula", "Lkotlin/Function3;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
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
        boolean areEqual = Intrinsics.areEqual(p.getDirection(), "横向");
        float height = (areEqual ? p.getHeight() : p.getWidth()) / p.getRows();
        float doubleLine = areEqual ? doubleLine(p) : 0.0f;
        if (doubleLine > 0.0f) {
            height = Math.max(0.1f, height - doubleLine);
        }
        return height * (RangesKt.coerceIn(percent, 10, 500) / 100.0f);
    }

    public final float doubleLine(PageParameters p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return Math.min((float) (Math.floor((RangesKt.coerceIn(p.getDoubleLine(), 0.0f, 50.0f) * 10.0d) + 0.5d) / 10.0d), p.getHeight() / p.getRows());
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
            char charAt = str.charAt(i);
            if (Character.isLetterOrDigit(charAt) || CollectionsKt.listOf((Object[]) new Integer[]{10, 25, 26, 27, 28}).contains(Integer.valueOf(Character.getType(charAt)))) {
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
            if (!latin(s.charAt(i2))) {
                if (!StringsKt.contains$default((CharSequence) "'’-‐‑_", s.charAt(i2), false, 2, (Object) null) || (i = i2 + 1) >= s.length() || !latin(s.charAt(i2 - 1)) || !latin(s.charAt(i))) {
                    break;
                }
                i2 = i;
            } else {
                i2++;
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
        int i = 0;
        while (i < text.length()) {
            i += splitWords ? 1 : unit(text, i);
            while (i < text.length() && StringsKt.contains$default((CharSequence) prohibited, text.charAt(i), false, 2, (Object) null)) {
                i++;
            }
            arrayList.add(Integer.valueOf(i));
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
        float indent;
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(e, "e");
        if (lineIndent != null) {
            indent = lineIndent.floatValue();
        } else {
            indent = (first || (row == 0 && Intrinsics.areEqual(p.getFirstLine(), "首行缩进"))) ? indent(p) : 0.0f;
        }
        return indent + Math.min(WritingEffects.lineSpacing$default(e, absolute, false, 2, null), Math.max(0.0f, (Math.max(1.0f, p.getWidth()) - indent) - 0.2f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x050e A[LOOP:5: B:105:0x0508->B:107:0x050e, LOOP_END] */
    /* JADX WARN: Type inference failed for: r13v7, types: [T, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v6, types: [T, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.util.List<com.example.xie.workbench.writing.NoteLine>> pages(java.lang.String r40, com.example.xie.workbench.PageParameters r41, com.example.xie.workbench.writing.WritingEffects r42, kotlin.jvm.functions.Function4<? super java.lang.Character, ? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, java.lang.Float> r43, com.example.xie.workbench.writing.NoteFormulaMode r44, com.example.xie.workbench.writing.NoteFormatting r45, kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.util.List<java.lang.Integer>, ? super java.lang.Integer, ? extends java.util.List<com.example.xie.workbench.writing.NoteLine>> r46) {
        /*
            Method dump skipped, instructions count: 1621
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.NotePagination.pages(java.lang.String, com.example.xie.workbench.PageParameters, com.example.xie.workbench.writing.WritingEffects, kotlin.jvm.functions.Function4, com.example.xie.workbench.writing.NoteFormulaMode, com.example.xie.workbench.writing.NoteFormatting, kotlin.jvm.functions.Function3):java.util.List");
    }

    static final CharSequence pages$lambda$5(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(((Character) it.getFirst()).charValue());
    }

    private static final PageParameters pages$rowSettings(PageParameters pageParameters, int i, Ref.ObjectRef<Integer> objectRef, int i2) {
        PageParameters copy$default;
        PageParameters pageParameters2 = pageParameters;
        if (pageParameters2.getDoublePage()) {
            pageParameters2 = NotePages.INSTANCE.side(pageParameters2, i2 % i >= NotePages.count$default(NotePages.INSTANCE, pageParameters2, false, 2, null));
        }
        PageParameters pageParameters3 = pageParameters2;
        Integer num = objectRef.element;
        return (num == null || (copy$default = PageParameters.copy$default(pageParameters3, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, num.intValue(), 0, false, false, false, true, false, 0.0f, false, 0, 0, 4126719, null)) == null) ? pageParameters3 : copy$default;
    }

    private static final int pages$lambda$13$rowOnSide(List<NoteLine> list, int i, PageParameters pageParameters) {
        int size = list.size() % i;
        return (!pageParameters.getDoublePage() || size < NotePages.count$default(NotePages.INSTANCE, pageParameters, false, 2, null)) ? size : size - NotePages.count$default(NotePages.INSTANCE, pageParameters, false, 2, null);
    }

    private static final int pages$lambda$13$buildRowOnSide(List<NoteLine> list, int i, PageParameters pageParameters) {
        int pages$lambda$13$rowOnSide = pages$lambda$13$rowOnSide(list, i, pageParameters);
        List drop = CollectionsKt.drop(list, list.size() - pages$lambda$13$rowOnSide);
        ArrayList arrayList = new ArrayList();
        for (Object obj : drop) {
            if (INSTANCE.substantive(((NoteLine) obj).getText())) {
                break;
            }
            arrayList.add(obj);
        }
        return pages$lambda$13$rowOnSide - arrayList.size();
    }

    private static final float pages$lambda$13$rowStart(List<NoteLine> list, boolean z, Ref.ObjectRef<Float> objectRef, Ref.BooleanRef booleanRef, WritingEffects writingEffects, PageParameters pageParameters, int i, Ref.ObjectRef<Integer> objectRef2) {
        PageParameters pages$rowSettings = pages$rowSettings(pageParameters, i, objectRef2, list.size());
        if (z) {
            Float f = objectRef.element;
            if (f != null) {
                return f.floatValue();
            }
            if (booleanRef.element) {
                return INSTANCE.indent(pages$rowSettings);
            }
            return 0.0f;
        }
        return INSTANCE.start(pages$rowSettings, pages$lambda$13$rowOnSide(list, i, pageParameters), booleanRef.element, writingEffects, list.size(), objectRef.element);
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [T, java.lang.Float] */
    private static final void pages$lambda$13$setLineIndent(Ref.ObjectRef<Float> objectRef, List<NoteLine> list, NoteFormatting noteFormatting, List<Pair<Character, Integer>> list2, int i, Ref.FloatRef floatRef, boolean z, Ref.BooleanRef booleanRef, WritingEffects writingEffects, PageParameters pageParameters, int i2, Ref.ObjectRef<Integer> objectRef2, int i3) {
        float pages$lambda$13$rowStart = pages$lambda$13$rowStart(list, z, objectRef, booleanRef, writingEffects, pageParameters, i2, objectRef2);
        objectRef.element = INSTANCE.lineIndent(pages$rowSettings(pageParameters, i2, objectRef2, list.size()), noteFormatting.m327at(list2.get(i + i3).getSecond().intValue()));
        floatRef.element += pages$lambda$13$rowStart(list, z, objectRef, booleanRef, writingEffects, pageParameters, i2, objectRef2) - pages$lambda$13$rowStart;
    }

    /* JADX WARN: Type inference failed for: r14v2, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, java.lang.StringBuilder] */
    private static final void pages$lambda$13$appendLine(Ref.ObjectRef<StringBuilder> objectRef, List<NoteLine> list, Ref.BooleanRef booleanRef, Ref.ObjectRef<List<Integer>> objectRef2, String str, Ref.ObjectRef<Float> objectRef3, Ref.FloatRef floatRef, boolean z, WritingEffects writingEffects, PageParameters pageParameters, int i, Ref.ObjectRef<Integer> objectRef4) {
        String sb = objectRef.element.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        if (INSTANCE.substantive(sb)) {
            boolean z2 = booleanRef.element;
            List list2 = CollectionsKt.toList(objectRef2.element);
            Integer num = (Integer) CollectionsKt.firstOrNull((List) objectRef2.element);
            list.add(new NoteLine(sb, z2, list2, num != null ? num.intValue() : str.length(), false, null, false, 112, null));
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
