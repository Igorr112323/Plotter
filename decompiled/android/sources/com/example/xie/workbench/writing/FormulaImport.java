package com.example.xie.workbench.writing;

import androidx.exifinterface.media.ExifInterface;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.PDLayoutAttributeObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.bouncycastle.i18n.TextBundle;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

/* compiled from: FormulaImport.kt */
@Metadata(m443d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u00013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000fH\u0002J\u001a\u0010\u0014\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u0011H\u0002J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0016\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0012\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d*\u00020\u001eH\u0002J\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001e*\u00020\u001e2\u0006\u0010 \u001a\u00020\u0005H\u0002J\u0016\u0010!\u001a\u0004\u0018\u00010\u0005*\u00020\u001e2\u0006\u0010 \u001a\u00020\u0005H\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001eH\u0002J\u0010\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020#H\u0002J\u0010\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u0005H\u0002J\u0010\u0010)\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005H\u0002J&\u0010*\u001a\u00020\u00052\f\u0010+\u001a\b\u0012\u0004\u0012\u00020#0\u001d2\u0006\u0010,\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u0005H\u0002J&\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u001e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\f\u00100\u001a\b\u0012\u0004\u0012\u00020201R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u00064"}, m444d2 = {"Lcom/example/xie/workbench/writing/FormulaImport;", "", "<init>", "()V", "upper", "", "upperNormal", "lower", "lowerNormal", "normal", "", OperatorName.CURVE_TO, "clean", TextBundle.TEXT_ENTRY, "atom", "", "match", "", "at", "forward", "radicals", "depth", "fractions", "source", "normalize", "kind", "Lcom/example/xie/workbench/writing/FormulaImportKind;", "physicsLine", "elements", "", "Lorg/w3c/dom/Element;", "child", "name", "value", "run", "Lcom/example/xie/workbench/writing/FormulaImport$Run;", "e", "prose", PDPageLabelRange.STYLE_ROMAN_LOWER, "formula", OperatorName.CLOSE_AND_STROKE, "signature", "rich", "runs", "physics", "fallback", "paragraph", "element", "reviews", "", "Lcom/example/xie/workbench/writing/FormulaReview;", "Run", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class FormulaImport {
    public static final int $stable = 0;
    public static final FormulaImport INSTANCE = new FormulaImport();
    private static final String lower = "₀₁₂₃₄₅₆₇₈₉₊₋₌₍₎ₐₑₕᵢⱼₖₗₘₙₒₚᵣₛₜᵤᵥₓ";
    private static final String lowerNormal = "0123456789+-=()aehijklmnoprstuvx";
    private static final String upper = "⁰¹²³⁴⁵⁶⁷⁸⁹⁺⁻⁼⁽⁾ᵃᵇⁿⁱˣʸ";
    private static final String upperNormal = "0123456789+-=()abnixy";

    private FormulaImport() {
    }

    private final char normal(char c) {
        Integer valueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) upper, c, 0, false, 6, (Object) null));
        if (valueOf.intValue() < 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            return upperNormal.charAt(valueOf.intValue());
        }
        Integer valueOf2 = Integer.valueOf(StringsKt.indexOf$default((CharSequence) lower, c, 0, false, 6, (Object) null));
        Integer num = valueOf2.intValue() >= 0 ? valueOf2 : null;
        return num != null ? lowerNormal.charAt(num.intValue()) : c;
    }

    private final boolean atom(char c) {
        return Character.isLetterOrDigit(c) || StringsKt.contains$default((CharSequence) ".,", c, false, 2, (Object) null);
    }

    private final int match(String text, int at, boolean forward) {
        char c = ']';
        char charAt = text.charAt(at);
        if (!forward) {
            charAt = charAt != ')' ? charAt != ']' ? '{' : '[' : '(';
        }
        if (charAt == '(') {
            c = ')';
        } else if (charAt != '[') {
            c = '}';
        }
        int i = 0;
        IntRange intRange = forward ? new IntRange(at, StringsKt.getLastIndex(text)) : RangesKt.downTo(at, 0);
        int first = intRange.getFirst();
        int last = intRange.getLast();
        int step = intRange.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return -1;
        }
        while (true) {
            if (text.charAt(first) == (forward ? charAt : c)) {
                i++;
            } else {
                if (text.charAt(first) == (forward ? c : charAt) && i - 1 == 0) {
                    return first;
                }
            }
            if (first == last) {
                return -1;
            }
            first += step;
        }
    }

    static /* synthetic */ String radicals$default(FormulaImport formulaImport, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return formulaImport.radicals(str, i);
    }

    private final String radicals(String text, int depth) {
        int max;
        if (depth >= 40) {
            throw new IllegalArgumentException("公式嵌套过深".toString());
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < text.length()) {
            int i2 = i;
            while (i2 < text.length() && StringsKt.contains$default((CharSequence) upper, text.charAt(i2), false, 2, (Object) null)) {
                i2++;
            }
            String substring = text.substring(i, i2);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            String str = substring;
            ArrayList arrayList = new ArrayList(str.length());
            for (int i3 = 0; i3 < str.length(); i3++) {
                arrayList.add(Character.valueOf(normal(str.charAt(i3))));
            }
            String joinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
            if (i2 < text.length() && text.charAt(i2) == 8730) {
                int i4 = i2 + 1;
                while (i4 < text.length() && CharsKt.isWhitespace(text.charAt(i4))) {
                    i4++;
                }
                if (i4 < text.length()) {
                    boolean contains$default = StringsKt.contains$default((CharSequence) "([{", text.charAt(i4), false, 2, (Object) null);
                    if (contains$default) {
                        max = match(text, i4, true);
                    } else {
                        int i5 = i4;
                        while (i5 < text.length() && atom(text.charAt(i5))) {
                            i5++;
                        }
                        max = Math.max(i4 + 1, i5) - 1;
                    }
                    if (max >= i4) {
                        StringBuilder append = sb.append("\\sqrt").append(joinToString$default.length() != 0 ? "[" + joinToString$default + "]" : "").append('{');
                        String substring2 = text.substring(i4 + (contains$default ? 1 : 0), (!contains$default ? 1 : 0) + max);
                        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                        append.append(radicals(substring2, depth + 1)).append('}');
                        i = max + 1;
                    }
                }
            }
            sb.append((CharSequence) text, i, i2);
            if (i2 < text.length()) {
                i = i2 + 1;
                sb.append(text.charAt(i2));
            } else {
                i = i2;
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    private final String fractions(String source) {
        boolean z;
        int match;
        int i;
        boolean z2 = false;
        String str = source;
        for (int i2 = 0; i2 < 12; i2++) {
            String str2 = str;
            int length = str2.length();
            int i3 = z2;
            while (true) {
                if (i3 >= length) {
                    z = z2;
                    break;
                }
                if (str.charAt(i3) == '/') {
                    int i4 = i3 - 1;
                    int i5 = i3 + 1;
                    while (i4 >= 0 && CharsKt.isWhitespace(str.charAt(i4))) {
                        i4--;
                    }
                    while (i5 < str.length() && CharsKt.isWhitespace(str.charAt(i5))) {
                        i5++;
                    }
                    if (i4 >= 0 && i5 < str.length() && StringsKt.contains$default(")]}", str.charAt(i4), z2, 2, (Object) null) && (match = match(str, i4, z2)) >= 0) {
                        boolean z3 = str.charAt(i4) == '}' ? true : z2;
                        if (z3) {
                            if (match >= 2 && StringsKt.contains$default("^_", str.charAt(match - 1), z2, 2, (Object) null)) {
                                match -= 2;
                                while (match > 0 && atom(str.charAt(match - 1))) {
                                    match--;
                                }
                            }
                        }
                        boolean contains$default = StringsKt.contains$default("([", str.charAt(i5), z2, 2, (Object) null);
                        if (contains$default || str.charAt(i4) == ']' || z3) {
                            int match2 = contains$default ? match(str, i5, true) + 1 : i5;
                            if (contains$default) {
                                int i6 = match2;
                                z2 = false;
                                i = i6;
                            } else {
                                char charAt = str.charAt(match2);
                                int i7 = match2;
                                z2 = false;
                                i = StringsKt.contains$default((CharSequence) "+-−", charAt, false, 2, (Object) null) ? i7 + 1 : i7;
                                while (i < str.length() && atom(str.charAt(i))) {
                                    i++;
                                }
                            }
                            if (i > i5) {
                                String substring = str.substring(i5 + (contains$default ? 1 : 0), i - (contains$default ? 1 : 0));
                                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                                if (substring.length() != 0) {
                                    String substring2 = z3 ? str.substring(match, i4 + 1) : str.substring(match + 1, i4);
                                    Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                                    str = StringsKt.replaceRange((CharSequence) str2, match, i, (CharSequence) ("\\frac{" + substring2 + "}{" + substring + "}")).toString();
                                    z = true;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            z2 = false;
                        }
                    }
                }
                i3++;
            }
            if (!z) {
                break;
            }
        }
        return new Regex("(?<![\\\\\\p{L}\\p{N}_])([+\\-−]?(?:\\d+(?:[.,]\\d+)?|[\\p{L}][\\p{L}\\p{N}]*))\\s*/\\s*([+\\-−]?(?:\\d+(?:[.,]\\d+)?|[\\p{L}][\\p{L}\\p{N}]*))(?![\\p{L}\\p{N}_])").replace(new Regex("\\(([+\\-−]?[\\p{L}\\p{N}.,]+)\\s*/\\s*([+\\-−]?[\\p{L}\\p{N}.,]+)\\)").replace(str, new Function1() { // from class: com.example.xie.workbench.writing.FormulaImport$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FormulaImport.fractions$lambda$6((MatchResult) obj);
            }
        }), new Function1() { // from class: com.example.xie.workbench.writing.FormulaImport$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FormulaImport.fractions$lambda$7((MatchResult) obj);
            }
        });
    }

    static final CharSequence fractions$lambda$6(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "\\frac{" + ((Object) it.getGroupValues().get(1)) + "}{" + ((Object) it.getGroupValues().get(2)) + "}";
    }

    static final CharSequence fractions$lambda$7(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "\\frac{" + ((Object) it.getGroupValues().get(1)) + "}{" + ((Object) it.getGroupValues().get(2)) + "}";
    }

    public final String normalize(String source, FormulaImportKind kind) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(kind, "kind");
        String replace$default = StringsKt.replace$default(clean(source), (char) 61623, Typography.bullet, false, 4, (Object) null);
        final Map mapOf = MapsKt.mapOf(TuplesKt.m451to("times", "×"), TuplesKt.m451to("div", "÷"), TuplesKt.m451to("pm", "±"), TuplesKt.m451to("le", "≤"), TuplesKt.m451to("ge", "≥"), TuplesKt.m451to("neq", "≠"), TuplesKt.m451to("pi", "π"), TuplesKt.m451to("theta", "θ"), TuplesKt.m451to("Delta", "Δ"), TuplesKt.m451to("int", "∫"), TuplesKt.m451to("sum", "∑"), TuplesKt.m451to("lim", "lim"));
        String replace = new Regex("\\\\([A-Za-z]+)").replace(replace$default, new Function1() { // from class: com.example.xie.workbench.writing.FormulaImport$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FormulaImport.normalize$lambda$8(mapOf, (MatchResult) obj);
            }
        });
        return kind == FormulaImportKind.PHYSICS ? CollectionsKt.joinToString$default(StringsKt.lines(replace), "\n", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.writing.FormulaImport$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FormulaImport.normalize$lambda$9((String) obj);
            }
        }, 30, null) : new Regex("([A-Za-z0-9)])([\\^_])([A-Za-z0-9]+)").replace(new Regex("([\\^_])\\(([^()]*)\\)").replace(new Regex("[₀₁₂₃₄₅₆₇₈₉₊₋₌₍₎ₐₑₕᵢⱼₖₗₘₙₒₚᵣₛₜᵤᵥₓ]+").replace(new Regex("[⁰¹²³⁴⁵⁶⁷⁸⁹⁺⁻⁼⁽⁾ᵃᵇⁿⁱˣʸ]+").replace(CollectionsKt.joinToString$default(StringsKt.lines(replace), "\n", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.writing.FormulaImport$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FormulaImport.normalize$lambda$13((String) obj);
            }
        }, 30, null), new Function1() { // from class: com.example.xie.workbench.writing.FormulaImport$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FormulaImport.normalize$lambda$15((MatchResult) obj);
            }
        }), new Function1() { // from class: com.example.xie.workbench.writing.FormulaImport$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FormulaImport.normalize$lambda$17((MatchResult) obj);
            }
        }), new Function1() { // from class: com.example.xie.workbench.writing.FormulaImport$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FormulaImport.normalize$lambda$18((MatchResult) obj);
            }
        }), new Function1() { // from class: com.example.xie.workbench.writing.FormulaImport$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FormulaImport.normalize$lambda$19((MatchResult) obj);
            }
        });
    }

    static final CharSequence normalize$lambda$8(Map map, MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = (String) map.get(it.getGroupValues().get(1));
        return str != null ? str : it.getValue();
    }

    static final CharSequence normalize$lambda$9(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.physicsLine(it);
    }

    static final CharSequence normalize$lambda$13(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        String replace = new Regex("\\blim\\s*\\[([^\\[\\]\\r\\n]+)]").replace(radicals$default(INSTANCE, line, 0, 2, null), new Function1() { // from class: com.example.xie.workbench.writing.FormulaImport$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FormulaImport.normalize$lambda$13$lambda$10((MatchResult) obj);
            }
        });
        String str = replace;
        if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "://", false, 2, (Object) null)) {
            int i = 0;
            while (true) {
                if (i >= str.length()) {
                    break;
                }
                if (Character.isLetterOrDigit(str.charAt(i))) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= str.length()) {
                            break;
                        }
                        if (StringsKt.contains$default((CharSequence) "/=±∫√×÷<>≥≤", str.charAt(i2), false, 2, (Object) null)) {
                            replace = INSTANCE.fractions(replace);
                            break;
                        }
                        i2++;
                    }
                } else {
                    i++;
                }
            }
        }
        return replace;
    }

    static final CharSequence normalize$lambda$13$lambda$10(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "lim_{" + StringsKt.trim((CharSequence) it.getGroupValues().get(1)).toString() + "}";
    }

    static final CharSequence normalize$lambda$15(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String value = it.getValue();
        FormulaImport formulaImport = INSTANCE;
        ArrayList arrayList = new ArrayList(value.length());
        for (int i = 0; i < value.length(); i++) {
            arrayList.add(Character.valueOf(formulaImport.normal(value.charAt(i))));
        }
        return "^{" + CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null) + "}";
    }

    static final CharSequence normalize$lambda$17(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String value = it.getValue();
        FormulaImport formulaImport = INSTANCE;
        ArrayList arrayList = new ArrayList(value.length());
        for (int i = 0; i < value.length(); i++) {
            arrayList.add(Character.valueOf(formulaImport.normal(value.charAt(i))));
        }
        return "_{" + CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null) + "}";
    }

    static final CharSequence normalize$lambda$18(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((Object) it.getGroupValues().get(1)) + "{" + ((Object) it.getGroupValues().get(2)) + "}";
    }

    static final CharSequence normalize$lambda$19(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((Object) it.getGroupValues().get(1)) + ((Object) it.getGroupValues().get(2)) + "{" + ((Object) it.getGroupValues().get(3)) + "}";
    }

    private final String physicsLine(String source) {
        String obj = StringsKt.trim((CharSequence) source).toString();
        if (StringsKt.startsWith$default(obj, ".", false, 2, (Object) null)) {
            String drop = StringsKt.drop(obj, 1);
            int i = 0;
            while (true) {
                if (i >= drop.length()) {
                    break;
                }
                char charAt = drop.charAt(i);
                if (13312 <= charAt && charAt < 40960) {
                    obj = "• " + StringsKt.trimStart((CharSequence) StringsKt.drop(obj, 1)).toString();
                    break;
                }
                i++;
            }
        }
        String str = obj;
        int max = Math.max(StringsKt.lastIndexOf$default((CharSequence) str, (char) 65306, 0, false, 6, (Object) null), StringsKt.lastIndexOf$default((CharSequence) str, ':', 0, false, 6, (Object) null));
        if (max >= 0) {
            int i2 = max + 1;
            String take = StringsKt.take(obj, i2);
            String drop2 = StringsKt.drop(obj, i2);
            StringBuilder sb = new StringBuilder();
            for (int i3 = 0; i3 < drop2.length(); i3++) {
                char charAt2 = drop2.charAt(i3);
                if (!CharsKt.isWhitespace(charAt2)) {
                    sb.append(charAt2);
                }
            }
            String sb2 = sb.toString();
            if (sb2.length() >= 6 && sb2.length() % 2 == 0 && Intrinsics.areEqual(StringsKt.take(sb2, sb2.length() / 2), StringsKt.drop(sb2, sb2.length() / 2))) {
                sb2 = StringsKt.take(sb2, sb2.length() / 2);
            }
            String signature = signature(sb2);
            String str2 = take;
            if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "折射定律", false, 2, (Object) null) && Intrinsics.areEqual(signature, "n1sinθ1=n2sinθ2")) {
                sb2 = "n_{1}sinθ_{1}=n_{2}sinθ_{2}";
            }
            if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "透镜公式", false, 2, (Object) null) && CollectionsKt.listOf((Object[]) new String[]{"1u+1v=1f", "u1+v1=f1", "1u+1v=1fu1+v1=f1"}).contains(signature)) {
                sb2 = "\\frac{1}{u}+\\frac{1}{v}=\\frac{1}{f}";
            }
            obj = take + sb2;
        }
        String str3 = obj;
        return StringsKt.contains$default((CharSequence) str3, (CharSequence) "正弦交流电有效值", false, 2, (Object) null) ? StringsKt.replace$default(StringsKt.replace$default(str3, "I=I_{m}/2", "I=I_{m}/\\sqrt{2}", false, 4, (Object) null), "U=U_{m}/2", "U=U_{m}/\\sqrt{2}", false, 4, (Object) null) : str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FormulaImport.kt */
    @Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0014\u001a\u00020\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, m444d2 = {"Lcom/example/xie/workbench/writing/FormulaImport$Run;", "", TextBundle.TEXT_ENTRY, "", "font", "size", "", "script", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "getText", "()Ljava/lang/String;", "getFont", "getSize", "()I", "getScript", "katex", "", "getKatex", "()Z", "rendered", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    static final /* data */ class Run {
        private final String font;
        private final int script;
        private final int size;
        private final String text;

        public static /* synthetic */ Run copy$default(Run run, String str, String str2, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = run.text;
            }
            if ((i3 & 2) != 0) {
                str2 = run.font;
            }
            if ((i3 & 4) != 0) {
                i = run.size;
            }
            if ((i3 & 8) != 0) {
                i2 = run.script;
            }
            return run.copy(str, str2, i, i2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: component2, reason: from getter */
        public final String getFont() {
            return this.font;
        }

        /* renamed from: component3, reason: from getter */
        public final int getSize() {
            return this.size;
        }

        /* renamed from: component4, reason: from getter */
        public final int getScript() {
            return this.script;
        }

        public final Run copy(String text, String font, int size, int script) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(font, "font");
            return new Run(text, font, size, script);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Run)) {
                return false;
            }
            Run run = (Run) other;
            return Intrinsics.areEqual(this.text, run.text) && Intrinsics.areEqual(this.font, run.font) && this.size == run.size && this.script == run.script;
        }

        public int hashCode() {
            return (((((this.text.hashCode() * 31) + this.font.hashCode()) * 31) + Integer.hashCode(this.size)) * 31) + Integer.hashCode(this.script);
        }

        public String toString() {
            return "Run(text=" + this.text + ", font=" + this.font + ", size=" + this.size + ", script=" + this.script + ")";
        }

        public Run(String text, String font, int i, int i2) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(font, "font");
            this.text = text;
            this.font = font;
            this.size = i;
            this.script = i2;
        }

        public /* synthetic */ Run(String str, String str2, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
        }

        public final String getFont() {
            return this.font;
        }

        public final int getScript() {
            return this.script;
        }

        public final int getSize() {
            return this.size;
        }

        public final String getText() {
            return this.text;
        }

        public final boolean getKatex() {
            return StringsKt.contains((CharSequence) this.font, (CharSequence) "KaTeX", true) || StringsKt.contains((CharSequence) this.font, (CharSequence) "MathJax", true);
        }

        public final String rendered() {
            int i = this.script;
            if (i == 0) {
                return this.text;
            }
            return (i > 0 ? "^" : "_") + "{" + this.text + "}";
        }
    }

    private final List<Element> elements(Element element) {
        IntRange until = RangesKt.until(0, element.getChildNodes().getLength());
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = until.iterator();
        while (it.hasNext()) {
            Node item = element.getChildNodes().item(((IntIterator) it).nextInt());
            Element element2 = item instanceof Element ? (Element) item : null;
            if (element2 != null) {
                arrayList.add(element2);
            }
        }
        return arrayList;
    }

    private final Element child(Element element, String str) {
        Object obj;
        Iterator<T> it = elements(element).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((Element) obj).getLocalName(), str)) {
                break;
            }
        }
        return (Element) obj;
    }

    private final String value(Element element, String str) {
        String attributeNS;
        Element child = child(element, str);
        if (child == null || (attributeNS = child.getAttributeNS(child.getNamespaceURI(), "val")) == null || StringsKt.isBlank(attributeNS)) {
            return null;
        }
        return attributeNS;
    }

    private final Run run(Element e) {
        String str;
        String value;
        Integer intOrNull;
        String value2;
        Integer intOrNull2;
        Element child = child(e, "rPr");
        Element child2 = child != null ? child(child, "rFonts") : null;
        int i = 0;
        Iterator it = CollectionsKt.listOf((Object[]) new String[]{"ascii", "hAnsi", "eastAsia"}).iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            String str2 = (String) it.next();
            if (child2 == null || (str = child2.getAttributeNS(e.getNamespaceURI(), str2)) == null || StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                break;
            }
        }
        if (str == null) {
            str = "";
        }
        int intValue = (child == null || (value2 = value(child, "position")) == null || (intOrNull2 = StringsKt.toIntOrNull(value2)) == null) ? 0 : intOrNull2.intValue();
        String value3 = child != null ? value(child, "vertAlign") : null;
        int compare = Intrinsics.areEqual(value3, "superscript") ? 1 : Intrinsics.areEqual(value3, "subscript") ? -1 : Intrinsics.compare(intValue, 0);
        String clean = clean(run$content(e));
        if (child != null && (value = value(child, "sz")) != null && (intOrNull = StringsKt.toIntOrNull(value)) != null) {
            i = intOrNull.intValue();
        }
        return new Run(clean, str, i, compare);
    }

    private static final String run$content(Element element) {
        String localName = element.getLocalName();
        if (localName != null) {
            int hashCode = localName.hashCode();
            if (hashCode != 116) {
                if (hashCode != 3152) {
                    if (hashCode != 3183) {
                        if (hashCode != 112148) {
                            if (hashCode == 114581 && localName.equals("tab")) {
                                return "\t";
                            }
                        } else if (localName.equals("rPr")) {
                            return "";
                        }
                    } else if (localName.equals("cr")) {
                        return "\n";
                    }
                } else if (localName.equals("br")) {
                    return "\n";
                }
            } else if (localName.equals("t")) {
                String textContent = element.getTextContent();
                Intrinsics.checkNotNullExpressionValue(textContent, "getTextContent(...)");
                return textContent;
            }
        }
        return CollectionsKt.joinToString$default(INSTANCE.elements(element), "", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.writing.FormulaImport$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FormulaImport.run$content$lambda$28((Element) obj);
            }
        }, 30, null);
    }

    static final CharSequence run$content$lambda$28(Element it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return run$content(it);
    }

    private final boolean prose(Run r) {
        int i;
        if (!r.getKatex()) {
            if (!StringsKt.contains((CharSequence) r.getFont(), (CharSequence) "Arial", true)) {
                String text = r.getText();
                for (0; i < text.length(); i + 1) {
                    char charAt = text.charAt(i);
                    i = ((13312 > charAt || charAt >= 40960) && !StringsKt.contains$default((CharSequence) "，。；", charAt, false, 2, (Object) null)) ? i + 1 : 0;
                }
            }
            return true;
        }
        return false;
    }

    private final boolean formula(String s) {
        if (s.length() >= 3) {
            String str = s;
            int i = 0;
            while (true) {
                if (i >= str.length()) {
                    break;
                }
                if (Character.isLetter(str.charAt(i))) {
                    for (int i2 = 0; i2 < str.length(); i2++) {
                        if (StringsKt.contains$default((CharSequence) "=±∫√×÷<>≥≤/", str.charAt(i2), false, 2, (Object) null)) {
                            return true;
                        }
                    }
                } else {
                    i++;
                }
            }
        }
        return false;
    }

    private final String signature(String s) {
        String replace = new Regex("[\\^_][({]([^(){}]*)[)}]").replace(s, new Function1() { // from class: com.example.xie.workbench.writing.FormulaImport$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FormulaImport.signature$lambda$32((MatchResult) obj);
            }
        });
        ArrayList arrayList = new ArrayList(replace.length());
        for (int i = 0; i < replace.length(); i++) {
            arrayList.add(Character.valueOf(normal(replace.charAt(i))));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            char charValue = ((Character) obj).charValue();
            if (!CharsKt.isWhitespace(charValue) && charValue != 8289) {
                arrayList2.add(obj);
            }
        }
        return StringsKt.replace$default(StringsKt.replace$default(CollectionsKt.joinToString$default(arrayList2, "", null, null, 0, null, null, 62, null), (char) 8722, '-', false, 4, (Object) null), Typography.ndash, '-', false, 4, (Object) null);
    }

    static final CharSequence signature$lambda$32(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupValues().get(1);
    }

    private final String rich(List<Run> runs, boolean physics, String fallback) {
        Integer valueOf;
        String str;
        char c;
        int script;
        int i;
        Run run;
        Iterator<T> it = runs.iterator();
        if (it.hasNext()) {
            valueOf = Integer.valueOf(((Run) it.next()).getSize());
            while (it.hasNext()) {
                Integer valueOf2 = Integer.valueOf(((Run) it.next()).getSize());
                if (valueOf.compareTo(valueOf2) < 0) {
                    valueOf = valueOf2;
                }
            }
        } else {
            valueOf = null;
        }
        Integer num = valueOf;
        int coerceAtLeast = num != null ? RangesKt.coerceAtLeast(num.intValue(), 1) : 24;
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (i2 < runs.size()) {
            Run run2 = runs.get(i2);
            boolean z = run2.getSize() > 1 && ((float) run2.getSize()) <= ((float) coerceAtLeast) * 0.68f;
            Character lastOrNull = StringsKt.lastOrNull(sb);
            int i3 = i2 + 1;
            Run run3 = (Run) CollectionsKt.getOrNull(runs, i3);
            if (run3 == null || (str = run3.getText()) == null) {
                str = "";
            }
            if (physics && z && Intrinsics.areEqual(run2.getText(), "21") && StringsKt.contains$default((CharSequence) fallback, (CharSequence) "12", false, 2, (Object) null)) {
                sb.append("\\frac{1}{2}");
            } else {
                if (physics && z && Intrinsics.areEqual(run2.getText(), PDLayoutAttributeObject.GLYPH_ORIENTATION_VERTICAL_ZERO_DEGREES) && lastOrNull != null && lastOrNull.charValue() == 'v' && (run = (Run) CollectionsKt.getOrNull(runs, i3)) != null) {
                    c = 'v';
                    if (Intrinsics.areEqual(run.getText(), ExifInterface.GPS_MEASUREMENT_2D) && run.getSize() <= coerceAtLeast * 0.68f) {
                        sb.append("_{0}^{2}");
                        Integer.valueOf(i2);
                        i2 = i3;
                    }
                } else {
                    c = 'v';
                }
                if (!z || run2.getScript() != 0) {
                    script = run2.getScript();
                } else {
                    if (physics) {
                        String text = run2.getText();
                        int i4 = 0;
                        while (true) {
                            if (i4 < text.length()) {
                                if (StringsKt.contains$default((CharSequence) "′″", text.charAt(i4), false, 2, (Object) null)) {
                                    break;
                                }
                                i4++;
                            } else if ((lastOrNull == null || !Character.isDigit(lastOrNull.charValue())) && ((lastOrNull == null || lastOrNull.charValue() != 'm' || sb.length() <= 1 || sb.charAt(sb.length() - 2) != '/') && ((!CollectionsKt.contains(CollectionsKt.listOf((Object[]) new Character[]{'t', Character.valueOf(c)}), lastOrNull) || (str.length() != 0 && !StringsKt.contains$default((CharSequence) "+-=−×/,，。)）", str.charAt(0), false, 2, (Object) null))) && (!CollectionsKt.contains(CollectionsKt.listOf((Object[]) new Character[]{'I', 'U'}), lastOrNull) || (!StringsKt.startsWith$default(str, "R", false, 2, (Object) null) && !StringsKt.startsWith$default(str, "t", false, 2, (Object) null) && !StringsKt.startsWith$default(str, "/", false, 2, (Object) null)))))) {
                                script = -1;
                            }
                        }
                    } else {
                        if (lastOrNull != null) {
                            char charValue = lastOrNull.charValue();
                            if (Character.isLetterOrDigit(charValue) || StringsKt.contains$default((CharSequence) ")]}", charValue, false, 2, (Object) null)) {
                                String text2 = run2.getText();
                                for (int i5 = 0; i5 < text2.length(); i5++) {
                                    if (Character.isDigit(text2.charAt(i5))) {
                                    }
                                }
                            }
                        }
                        i = 0;
                        sb.append(Run.copy$default(run2, null, null, 0, i, 7, null).rendered());
                    }
                    i = 1;
                    sb.append(Run.copy$default(run2, null, null, 0, i, 7, null).rendered());
                }
                i = script;
                sb.append(Run.copy$default(run2, null, null, 0, i, 7, null).rendered());
            }
            i2++;
        }
        return sb.toString();
    }

    private static final List<Run> paragraph$collect(Element element) {
        if (Intrinsics.areEqual(element.getLocalName(), PDPageLabelRange.STYLE_ROMAN_LOWER)) {
            return CollectionsKt.listOf(INSTANCE.run(element));
        }
        List<Element> elements = INSTANCE.elements(element);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, paragraph$collect((Element) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String paragraph(org.w3c.dom.Element r22, com.example.xie.workbench.writing.FormulaImportKind r23, java.util.List<com.example.xie.workbench.writing.FormulaReview> r24) {
        /*
            Method dump skipped, instructions count: 741
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.FormulaImport.paragraph(org.w3c.dom.Element, com.example.xie.workbench.writing.FormulaImportKind, java.util.List):java.lang.String");
    }

    private static final boolean paragraph$fallback(List<Run> list, int i) {
        int size;
        Run run = list.get(i);
        if (!run.getKatex() && ((1 > (size = run.getSize()) || size >= 20) && INSTANCE.formula(run.getText()))) {
            int min = Math.min(list.size(), i + 6);
            for (int i2 = i + 1; i2 < min && !INSTANCE.prose(list.get(i2)); i2++) {
                if (list.get(i2).getKatex()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    static final CharSequence paragraph$lambda$45(Run it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    public final String clean(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String str = text;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (!StringsKt.contains$default((CharSequence) "\u200b\u200c\u200d\u2060\ufeff\u2061", charAt, false, 2, (Object) null)) {
                sb.append(charAt);
            }
        }
        return StringsKt.replace$default(sb.toString(), Typography.nbsp, ' ', false, 4, (Object) null);
    }
}
