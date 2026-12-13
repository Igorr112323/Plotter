package com.example.xie.workbench.writing;

import androidx.exifinterface.media.ExifInterface;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.PDLayoutAttributeObject;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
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

/* JADX INFO: compiled from: FormulaImport.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u00013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000fH\u0002J\u001a\u0010\u0014\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u0011H\u0002J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0016\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0012\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d*\u00020\u001eH\u0002J\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001e*\u00020\u001e2\u0006\u0010 \u001a\u00020\u0005H\u0002J\u0016\u0010!\u001a\u0004\u0018\u00010\u0005*\u00020\u001e2\u0006\u0010 \u001a\u00020\u0005H\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001eH\u0002J\u0010\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020#H\u0002J\u0010\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u0005H\u0002J\u0010\u0010)\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005H\u0002J&\u0010*\u001a\u00020\u00052\f\u0010+\u001a\b\u0012\u0004\u0012\u00020#0\u001d2\u0006\u0010,\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u0005H\u0002J&\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u001e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\f\u00100\u001a\b\u0012\u0004\u0012\u00020201R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u00064"}, m444d2 = {"Lcom/example/xie/workbench/writing/FormulaImport;", "", "<init>", "()V", "upper", "", "upperNormal", "lower", "lowerNormal", "normal", "", OperatorName.CURVE_TO, "clean", TextBundle.TEXT_ENTRY, "atom", "", "match", "", "at", "forward", "radicals", "depth", "fractions", "source", "normalize", "kind", "Lcom/example/xie/workbench/writing/FormulaImportKind;", "physicsLine", "elements", "", "Lorg/w3c/dom/Element;", "child", "name", "value", "run", "Lcom/example/xie/workbench/writing/FormulaImport$Run;", "e", "prose", PDPageLabelRange.STYLE_ROMAN_LOWER, "formula", OperatorName.CLOSE_AND_STROKE, "signature", "rich", "runs", "physics", "fallback", "paragraph", "element", "reviews", "", "Lcom/example/xie/workbench/writing/FormulaReview;", "Run", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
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
        Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) upper, c, 0, false, 6, (Object) null));
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return upperNormal.charAt(numValueOf.intValue());
        }
        Integer numValueOf2 = Integer.valueOf(StringsKt.indexOf$default((CharSequence) lower, c, 0, false, 6, (Object) null));
        Integer num = numValueOf2.intValue() >= 0 ? numValueOf2 : null;
        return num != null ? lowerNormal.charAt(num.intValue()) : c;
    }

    private final boolean atom(char c) {
        return Character.isLetterOrDigit(c) || StringsKt.contains$default((CharSequence) ".,", c, false, 2, (Object) null);
    }

    private final int match(String text, int at, boolean forward) {
        char c = ']';
        char cCharAt = text.charAt(at);
        if (!forward) {
            if (cCharAt != ')') {
                cCharAt = cCharAt != ']' ? '{' : '[';
            } else {
                cCharAt = '(';
            }
        }
        if (cCharAt == '(') {
            c = ')';
        } else if (cCharAt != '[') {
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
            if (text.charAt(first) == (forward ? cCharAt : c)) {
                i++;
            } else {
                if (text.charAt(first) == (forward ? c : cCharAt) && (i = i - 1) == 0) {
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
        int iMax;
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
            String strSubstring = text.substring(i, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String str = strSubstring;
            ArrayList arrayList = new ArrayList(str.length());
            for (int i3 = 0; i3 < str.length(); i3++) {
                arrayList.add(Character.valueOf(normal(str.charAt(i3))));
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
            if (i2 < text.length() && text.charAt(i2) == 8730) {
                int i4 = i2 + 1;
                while (i4 < text.length() && CharsKt.isWhitespace(text.charAt(i4))) {
                    i4++;
                }
                if (i4 < text.length()) {
                    boolean zContains$default = StringsKt.contains$default((CharSequence) "([{", text.charAt(i4), false, 2, (Object) null);
                    if (zContains$default) {
                        iMax = match(text, i4, true);
                    } else {
                        int i5 = i4;
                        while (i5 < text.length() && atom(text.charAt(i5))) {
                            i5++;
                        }
                        iMax = Math.max(i4 + 1, i5) - 1;
                    }
                    if (iMax >= i4) {
                        StringBuilder sbAppend = sb.append("\\sqrt").append(strJoinToString$default.length() != 0 ? "[" + strJoinToString$default + "]" : "").append('{');
                        String strSubstring2 = text.substring(i4 + (zContains$default ? 1 : 0), (!zContains$default ? 1 : 0) + iMax);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        sbAppend.append(radicals(strSubstring2, depth + 1)).append('}');
                        i = iMax + 1;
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
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00be  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00da  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:67:0x0107  */
    /* JADX WARN: Code duplicated, block: B:68:0x010e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [com.example.xie.workbench.writing.FormulaImport] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    private final String fractions(String source) {
        boolean z;
        int iMatch;
        boolean zContains$default;
        int iMatch2;
        int i;
        String strSubstring;
        String strSubstring2;
        char cCharAt;
        int i2;
        boolean z2 = false;
        ?? string = source;
        int i3 = 0;
        while (i3 < 12) {
            CharSequence charSequence = (CharSequence) string;
            int length = charSequence.length();
            ?? r6 = z2;
            while (true) {
                if (r6 >= length) {
                    z = z2;
                    string = string;
                    break;
                }
                if (string.charAt(r6) == '/') {
                    int i4 = r6 - 1;
                    int i5 = r6 + 1;
                    while (i4 >= 0 && CharsKt.isWhitespace(string.charAt(i4))) {
                        i4--;
                    }
                    while (i5 < string.length() && CharsKt.isWhitespace(string.charAt(i5))) {
                        i5++;
                    }
                    if (i4 >= 0 && i5 < string.length() && StringsKt.contains$default(")]}", string.charAt(i4), z2, 2, (Object) null) && (iMatch = match(string, i4, z2)) >= 0) {
                        boolean z3 = string.charAt(i4) == '}' ? true : z2;
                        if (z3) {
                            if (iMatch >= 2 && StringsKt.contains$default("^_", string.charAt(iMatch - 1), z2, 2, (Object) null)) {
                                iMatch -= 2;
                                while (iMatch > 0 && atom(string.charAt(iMatch - 1))) {
                                    iMatch--;
                                }
                                zContains$default = StringsKt.contains$default("([", string.charAt(i5), z2, 2, (Object) null);
                                if (zContains$default) {
                                    if (zContains$default) {
                                        iMatch2 = match(string, i5, true) + 1;
                                    } else {
                                        iMatch2 = i5;
                                    }
                                    if (zContains$default) {
                                        int i6 = iMatch2;
                                        z2 = false;
                                        i = i6;
                                    } else {
                                        cCharAt = string.charAt(iMatch2);
                                        i2 = iMatch2;
                                        z2 = false;
                                        if (StringsKt.contains$default((CharSequence) "+-−", cCharAt, false, 2, (Object) null)) {
                                            i = i2 + 1;
                                        } else {
                                            i = i2;
                                        }
                                        while (i < string.length()) {
                                            i++;
                                        }
                                    }
                                    if (i > i5) {
                                        strSubstring = string.substring(i5 + (zContains$default ? 1 : 0), i - (zContains$default ? 1 : 0));
                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                        if (strSubstring.length() != 0) {
                                            if (z3) {
                                                strSubstring2 = string.substring(iMatch, i4 + 1);
                                            } else {
                                                strSubstring2 = string.substring(iMatch + 1, i4);
                                            }
                                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                            z = true;
                                            string = StringsKt.replaceRange(charSequence, iMatch, i, "\\frac{" + strSubstring2 + "}{" + strSubstring + "}").toString();
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                } else {
                                    if (zContains$default) {
                                        iMatch2 = match(string, i5, true) + 1;
                                    } else {
                                        iMatch2 = i5;
                                    }
                                    if (zContains$default) {
                                        cCharAt = string.charAt(iMatch2);
                                        i2 = iMatch2;
                                        z2 = false;
                                        if (StringsKt.contains$default((CharSequence) "+-−", cCharAt, false, 2, (Object) null)) {
                                            i = i2 + 1;
                                        } else {
                                            i = i2;
                                        }
                                        while (i < string.length()) {
                                            i++;
                                        }
                                    } else {
                                        int i7 = iMatch2;
                                        z2 = false;
                                        i = i7;
                                    }
                                    if (i > i5) {
                                        strSubstring = string.substring(i5 + (zContains$default ? 1 : 0), i - (zContains$default ? 1 : 0));
                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                        if (strSubstring.length() != 0) {
                                            if (z3) {
                                                strSubstring2 = string.substring(iMatch, i4 + 1);
                                            } else {
                                                strSubstring2 = string.substring(iMatch + 1, i4);
                                            }
                                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                            z = true;
                                            string = StringsKt.replaceRange(charSequence, iMatch, i, "\\frac{" + strSubstring2 + "}{" + strSubstring + "}").toString();
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        } else {
                            zContains$default = StringsKt.contains$default("([", string.charAt(i5), z2, 2, (Object) null);
                            if (zContains$default || string.charAt(i4) == ']' || z3) {
                                if (zContains$default) {
                                    iMatch2 = match(string, i5, true) + 1;
                                } else {
                                    iMatch2 = i5;
                                }
                                if (zContains$default) {
                                    cCharAt = string.charAt(iMatch2);
                                    i2 = iMatch2;
                                    z2 = false;
                                    if (StringsKt.contains$default((CharSequence) "+-−", cCharAt, false, 2, (Object) null)) {
                                        i = i2 + 1;
                                    } else {
                                        i = i2;
                                    }
                                    while (i < string.length() && atom(string.charAt(i))) {
                                        i++;
                                    }
                                } else {
                                    int i8 = iMatch2;
                                    z2 = false;
                                    i = i8;
                                }
                                if (i > i5) {
                                    strSubstring = string.substring(i5 + (zContains$default ? 1 : 0), i - (zContains$default ? 1 : 0));
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    if (strSubstring.length() != 0) {
                                        if (z3) {
                                            strSubstring2 = string.substring(iMatch, i4 + 1);
                                        } else {
                                            strSubstring2 = string.substring(iMatch + 1, i4);
                                        }
                                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                        z = true;
                                        string = StringsKt.replaceRange(charSequence, iMatch, i, "\\frac{" + strSubstring2 + "}{" + strSubstring + "}").toString();
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                z2 = false;
                            }
                        }
                    }
                }
                r6++;
            }
            if (!z) {
                break;
            }
            i3++;
            string = string;
        }
        return new Regex("(?<![\\\\\\p{L}\\p{N}_])([+\\-−]?(?:\\d+(?:[.,]\\d+)?|[\\p{L}][\\p{L}\\p{N}]*))\\s*/\\s*([+\\-−]?(?:\\d+(?:[.,]\\d+)?|[\\p{L}][\\p{L}\\p{N}]*))(?![\\p{L}\\p{N}_])").replace(new Regex("\\(([+\\-−]?[\\p{L}\\p{N}.,]+)\\s*/\\s*([+\\-−]?[\\p{L}\\p{N}.,]+)\\)").replace((CharSequence) string, new Function1() { // from class: com.example.xie.workbench.writing.FormulaImport$$ExternalSyntheticLambda4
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

    public final String normalize(String source, FormulaImportKind kind) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(kind, "kind");
        String strReplace$default = StringsKt.replace$default(clean(source), (char) 61623, Typography.bullet, false, 4, (Object) null);
        final Map mapMapOf = MapsKt.mapOf(TuplesKt.m451to("times", "×"), TuplesKt.m451to("div", "÷"), TuplesKt.m451to("pm", "±"), TuplesKt.m451to("le", "≤"), TuplesKt.m451to("ge", "≥"), TuplesKt.m451to("neq", "≠"), TuplesKt.m451to("pi", "π"), TuplesKt.m451to("theta", "θ"), TuplesKt.m451to("Delta", "Δ"), TuplesKt.m451to("int", "∫"), TuplesKt.m451to("sum", "∑"), TuplesKt.m451to("lim", "lim"));
        String strReplace = new Regex("\\\\([A-Za-z]+)").replace(strReplace$default, new Function1() { // from class: com.example.xie.workbench.writing.FormulaImport$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FormulaImport.normalize$lambda$8(mapMapOf, (MatchResult) obj);
            }
        });
        return kind == FormulaImportKind.PHYSICS ? CollectionsKt.joinToString$default(StringsKt.lines(strReplace), "\n", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.writing.FormulaImport$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FormulaImport.normalize$lambda$9((String) obj);
            }
        }, 30, null) : new Regex("([A-Za-z0-9)])([\\^_])([A-Za-z0-9]+)").replace(new Regex("([\\^_])\\(([^()]*)\\)").replace(new Regex("[₀₁₂₃₄₅₆₇₈₉₊₋₌₍₎ₐₑₕᵢⱼₖₗₘₙₒₚᵣₛₜᵤᵥₓ]+").replace(new Regex("[⁰¹²³⁴⁵⁶⁷⁸⁹⁺⁻⁼⁽⁾ᵃᵇⁿⁱˣʸ]+").replace(CollectionsKt.joinToString$default(StringsKt.lines(strReplace), "\n", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.writing.FormulaImport$$ExternalSyntheticLambda11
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
        String strReplace = new Regex("\\blim\\s*\\[([^\\[\\]\\r\\n]+)]").replace(radicals$default(INSTANCE, line, 0, 2, null), new Function1() { // from class: com.example.xie.workbench.writing.FormulaImport$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FormulaImport.normalize$lambda$13$lambda$10((MatchResult) obj);
            }
        });
        String str = strReplace;
        if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "://", false, 2, (Object) null)) {
            for (int i = 0; i < str.length(); i++) {
                if (Character.isLetterOrDigit(str.charAt(i))) {
                    for (int i2 = 0; i2 < str.length(); i2++) {
                        if (StringsKt.contains$default((CharSequence) "/=±∫√×÷<>≥≤", str.charAt(i2), false, 2, (Object) null)) {
                            strReplace = INSTANCE.fractions(strReplace);
                            break;
                        }
                    }
                    break;
                }
            }
        }
        return strReplace;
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

    private final String physicsLine(String source) throws IOException {
        String string = StringsKt.trim((CharSequence) source).toString();
        if (StringsKt.startsWith$default(string, ".", false, 2, (Object) null)) {
            String strDrop = StringsKt.drop(string, 1);
            for (int i = 0; i < strDrop.length(); i++) {
                char cCharAt = strDrop.charAt(i);
                if (13312 <= cCharAt && cCharAt < 40960) {
                    string = "• " + StringsKt.trimStart((CharSequence) StringsKt.drop(string, 1)).toString();
                    break;
                }
            }
        }
        String str = string;
        int iMax = Math.max(StringsKt.lastIndexOf$default((CharSequence) str, (char) 65306, 0, false, 6, (Object) null), StringsKt.lastIndexOf$default((CharSequence) str, ':', 0, false, 6, (Object) null));
        if (iMax >= 0) {
            int i2 = iMax + 1;
            String strTake = StringsKt.take(string, i2);
            String strDrop2 = StringsKt.drop(string, i2);
            StringBuilder sb = new StringBuilder();
            for (int i3 = 0; i3 < strDrop2.length(); i3++) {
                char cCharAt2 = strDrop2.charAt(i3);
                if (!CharsKt.isWhitespace(cCharAt2)) {
                    sb.append(cCharAt2);
                }
            }
            String string2 = sb.toString();
            if (string2.length() >= 6 && string2.length() % 2 == 0 && Intrinsics.areEqual(StringsKt.take(string2, string2.length() / 2), StringsKt.drop(string2, string2.length() / 2))) {
                string2 = StringsKt.take(string2, string2.length() / 2);
            }
            String strSignature = signature(string2);
            String str2 = strTake;
            if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "折射定律", false, 2, (Object) null) && Intrinsics.areEqual(strSignature, "n1sinθ1=n2sinθ2")) {
                string2 = "n_{1}sinθ_{1}=n_{2}sinθ_{2}";
            }
            if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "透镜公式", false, 2, (Object) null) && CollectionsKt.listOf((Object[]) new String[]{"1u+1v=1f", "u1+v1=f1", "1u+1v=1fu1+v1=f1"}).contains(strSignature)) {
                string2 = "\\frac{1}{u}+\\frac{1}{v}=\\frac{1}{f}";
            }
            string = strTake + string2;
        }
        String str3 = string;
        return StringsKt.contains$default((CharSequence) str3, (CharSequence) "正弦交流电有效值", false, 2, (Object) null) ? StringsKt.replace$default(StringsKt.replace$default(str3, "I=I_{m}/2", "I=I_{m}/\\sqrt{2}", false, 4, (Object) null), "U=U_{m}/2", "U=U_{m}/\\sqrt{2}", false, 4, (Object) null) : str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: FormulaImport.kt */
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

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFont() {
            return this.font;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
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
        IntRange intRangeUntil = RangesKt.until(0, element.getChildNodes().getLength());
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            Node nodeItem = element.getChildNodes().item(((IntIterator) it).nextInt());
            Element element2 = nodeItem instanceof Element ? (Element) nodeItem : null;
            if (element2 != null) {
                arrayList.add(element2);
            }
        }
        return arrayList;
    }

    private final Element child(Element element, String str) {
        Object next;
        Iterator<T> it = elements(element).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((Element) next).getLocalName(), str)) {
                return (Element) next;
            }
        }
        next = null;
        return (Element) next;
    }

    private final String value(Element element, String str) {
        String attributeNS;
        Element elementChild = child(element, str);
        if (elementChild == null || (attributeNS = elementChild.getAttributeNS(elementChild.getNamespaceURI(), "val")) == null || StringsKt.isBlank(attributeNS)) {
            return null;
        }
        return attributeNS;
    }

    private final Run run(Element e) throws IOException {
        String attributeNS;
        String strValue;
        Integer intOrNull;
        String strValue2;
        Integer intOrNull2;
        Element elementChild = child(e, "rPr");
        Element elementChild2 = elementChild != null ? child(elementChild, "rFonts") : null;
        int iIntValue = 0;
        int iCompare = 1;
        Iterator it = CollectionsKt.listOf((Object[]) new String[]{"ascii", "hAnsi", "eastAsia"}).iterator();
        do {
            if (!it.hasNext()) {
                attributeNS = null;
                break;
            }
            String str = (String) it.next();
            if (elementChild2 == null || (attributeNS = elementChild2.getAttributeNS(e.getNamespaceURI(), str)) == null || StringsKt.isBlank(attributeNS)) {
                attributeNS = null;
            }
        } while (attributeNS == null);
        if (attributeNS == null) {
            attributeNS = "";
        }
        int iIntValue2 = (elementChild == null || (strValue2 = value(elementChild, "position")) == null || (intOrNull2 = StringsKt.toIntOrNull(strValue2)) == null) ? 0 : intOrNull2.intValue();
        String strValue3 = elementChild != null ? value(elementChild, "vertAlign") : null;
        if (!Intrinsics.areEqual(strValue3, "superscript")) {
            iCompare = Intrinsics.areEqual(strValue3, "subscript") ? -1 : Intrinsics.compare(iIntValue2, 0);
        }
        String strClean = clean(run$content(e));
        if (elementChild != null && (strValue = value(elementChild, "sz")) != null && (intOrNull = StringsKt.toIntOrNull(strValue)) != null) {
            iIntValue = intOrNull.intValue();
        }
        return new Run(strClean, attributeNS, iIntValue, iCompare);
    }

    private static final String run$content(Element element) {
        String localName = element.getLocalName();
        if (localName != null) {
            int iHashCode = localName.hashCode();
            if (iHashCode != 116) {
                if (iHashCode != 3152) {
                    if (iHashCode != 3183) {
                        if (iHashCode != 112148) {
                            if (iHashCode == 114581 && localName.equals("tab")) {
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
        if (!r.getKatex()) {
            if (!StringsKt.contains((CharSequence) r.getFont(), (CharSequence) "Arial", true)) {
                String text = r.getText();
                for (int i = 0; i < text.length(); i++) {
                    char cCharAt = text.charAt(i);
                    if ((13312 > cCharAt || cCharAt >= 40960) && !StringsKt.contains$default((CharSequence) "，。；", cCharAt, false, 2, (Object) null)) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    private final boolean formula(String s) {
        if (s.length() >= 3) {
            String str = s;
            for (int i = 0; i < str.length(); i++) {
                if (Character.isLetter(str.charAt(i))) {
                    for (int i2 = 0; i2 < str.length(); i2++) {
                        if (StringsKt.contains$default((CharSequence) "=±∫√×÷<>≥≤/", str.charAt(i2), false, 2, (Object) null)) {
                            return true;
                        }
                    }
                    break;
                }
            }
        }
        return false;
    }

    private final String signature(String s) {
        String strReplace = new Regex("[\\^_][({]([^(){}]*)[)}]").replace(s, new Function1() { // from class: com.example.xie.workbench.writing.FormulaImport$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FormulaImport.signature$lambda$32((MatchResult) obj);
            }
        });
        ArrayList arrayList = new ArrayList(strReplace.length());
        for (int i = 0; i < strReplace.length(); i++) {
            arrayList.add(Character.valueOf(normal(strReplace.charAt(i))));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            char cCharValue = ((Character) obj).charValue();
            if (!CharsKt.isWhitespace(cCharValue) && cCharValue != 8289) {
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
        Integer numValueOf;
        String text;
        char c;
        int script;
        int i;
        Run run;
        Iterator<T> it = runs.iterator();
        if (it.hasNext()) {
            numValueOf = Integer.valueOf(((Run) it.next()).getSize());
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((Run) it.next()).getSize());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        Integer num = numValueOf;
        int iCoerceAtLeast = num != null ? RangesKt.coerceAtLeast(num.intValue(), 1) : 24;
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (i2 < runs.size()) {
            Run run2 = runs.get(i2);
            boolean z = run2.getSize() > 1 && ((float) run2.getSize()) <= ((float) iCoerceAtLeast) * 0.68f;
            Character chLastOrNull = StringsKt.lastOrNull(sb);
            int i3 = i2 + 1;
            Run run3 = (Run) CollectionsKt.getOrNull(runs, i3);
            if (run3 == null || (text = run3.getText()) == null) {
                text = "";
            }
            if (physics && z && Intrinsics.areEqual(run2.getText(), "21") && StringsKt.contains$default((CharSequence) fallback, (CharSequence) "12", false, 2, (Object) null)) {
                sb.append("\\frac{1}{2}");
            } else {
                if (physics && z && Intrinsics.areEqual(run2.getText(), PDLayoutAttributeObject.GLYPH_ORIENTATION_VERTICAL_ZERO_DEGREES) && chLastOrNull != null && chLastOrNull.charValue() == 'v' && (run = (Run) CollectionsKt.getOrNull(runs, i3)) != null) {
                    c = 'v';
                    if (Intrinsics.areEqual(run.getText(), ExifInterface.GPS_MEASUREMENT_2D) && run.getSize() <= iCoerceAtLeast * 0.68f) {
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
                        String text2 = run2.getText();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= text2.length()) {
                                if ((chLastOrNull == null || !Character.isDigit(chLastOrNull.charValue())) && ((chLastOrNull == null || chLastOrNull.charValue() != 'm' || sb.length() <= 1 || sb.charAt(sb.length() - 2) != '/') && ((!CollectionsKt.contains(CollectionsKt.listOf((Object[]) new Character[]{'t', Character.valueOf(c)}), chLastOrNull) || (text.length() != 0 && !StringsKt.contains$default((CharSequence) "+-=−×/,，。)）", text.charAt(0), false, 2, (Object) null))) && (!CollectionsKt.contains(CollectionsKt.listOf((Object[]) new Character[]{'I', 'U'}), chLastOrNull) || (!StringsKt.startsWith$default(text, "R", false, 2, (Object) null) && !StringsKt.startsWith$default(text, "t", false, 2, (Object) null) && !StringsKt.startsWith$default(text, "/", false, 2, (Object) null)))))) {
                                    script = -1;
                                }
                                sb.append(Run.copy$default(run2, null, null, 0, i, 7, null).rendered());
                            } else if (!StringsKt.contains$default((CharSequence) "′″", text2.charAt(i4), false, 2, (Object) null)) {
                                i4++;
                            }
                        }
                    } else {
                        if (chLastOrNull != null) {
                            char cCharValue = chLastOrNull.charValue();
                            if (Character.isLetterOrDigit(cCharValue) || StringsKt.contains$default((CharSequence) ")]}", cCharValue, false, 2, (Object) null)) {
                                String text3 = run2.getText();
                                int i5 = 0;
                                while (true) {
                                    if (i5 < text3.length()) {
                                        if (Character.isDigit(text3.charAt(i5))) {
                                            i5++;
                                        }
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
        List<Element> listElements = INSTANCE.elements(element);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listElements.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, paragraph$collect((Element) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0289 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x02b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x024d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0255  */
    /* JADX WARN: Code duplicated, block: B:79:0x025c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0266  */
    /* JADX WARN: Code duplicated, block: B:86:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:89:0x02b7 A[EDGE_INSN: B:89:0x02b7->B:90:0x02b8 BREAK  A[LOOP:5: B:78:0x025a->B:88:0x02b4]] */
    /* JADX WARN: Code duplicated, block: B:92:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:93:0x02d3  */
    public final String paragraph(Element element, FormulaImportKind kind, List<FormulaReview> reviews) throws IOException {
        String strRich;
        int length;
        int i;
        String strTake;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(reviews, "reviews");
        List<Run> listParagraph$collect = paragraph$collect(element);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listParagraph$collect) {
            if (((Run) obj).getText().length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        int i3 = 0;
        while (i3 < arrayList2.size()) {
            String text = ((Run) arrayList2.get(i3)).getText();
            int i4 = i3 + 1;
            if (kind == null) {
                sb.append(((Run) arrayList2.get(i3)).rendered());
            } else {
                if (i4 < arrayList2.size() && text.length() == 1 && Character.isLetter(text.charAt(i2)) && ((Run) arrayList2.get(i3)).getSize() == ((Run) arrayList2.get(i4)).getSize() && paragraph$fallback(arrayList2, i4)) {
                    text = text + ((Run) arrayList2.get(i4)).getText();
                    i4 = i3 + 2;
                } else if (!paragraph$fallback(arrayList2, i3)) {
                    if (i4 >= arrayList2.size() || ((Run) arrayList2.get(i3)).getKatex() || !((Run) arrayList2.get(i4)).getKatex() || !Intrinsics.areEqual(signature(text), signature(((Run) arrayList2.get(i4)).getText()))) {
                        sb.append(((Run) arrayList2.get(i3)).rendered());
                    } else {
                        sb.append(((Run) arrayList2.get(i3)).rendered());
                        i3 += 2;
                    }
                }
                i3 = i4;
                while (i3 < arrayList2.size() && i3 - i4 < 64 && !prose((Run) arrayList2.get(i3)) && (i3 <= i4 || !paragraph$fallback(arrayList2, i3))) {
                    i3++;
                }
                List<Run> list = CollectionsKt.toList(arrayList2.subList(i4, i3));
                String strRich2 = rich(list, kind == FormulaImportKind.PHYSICS ? true : i2, text);
                if (kind != FormulaImportKind.PHYSICS) {
                    if (text.length() <= 4096) {
                        strRich = strRich2;
                        break;
                    }
                    length = text.length();
                    i = 3;
                    while (true) {
                        if (i < length) {
                            strRich = strRich2;
                            break;
                        }
                        strTake = StringsKt.take(text, i);
                        if (formula(strTake)) {
                            if (Intrinsics.areEqual(signature(strTake), signature(StringsKt.drop(text, i) + strRich2))) {
                                strRich = rich(CollectionsKt.plus((Collection) CollectionsKt.listOf(new Run(StringsKt.drop(text, i), null, 0, 0, 14, null)), (Iterable) list), kind == FormulaImportKind.PHYSICS, strTake);
                                text = strTake;
                                break;
                            }
                        }
                        i++;
                    }
                    if (Intrinsics.areEqual(signature(text), signature(strRich))) {
                        text = strRich;
                    } else {
                        reviews.add(new FormulaReview(text, normalize(text, kind)));
                    }
                } else {
                    Regex regex = new Regex("1[A-Za-z]\\+1[A-Za-z]=1[A-Za-z]");
                    String str = text;
                    StringBuilder sb2 = new StringBuilder();
                    for (int i5 = i2; i5 < str.length(); i5++) {
                        char cCharAt = str.charAt(i5);
                        if (!CharsKt.isWhitespace(cCharAt)) {
                            sb2.append(cCharAt);
                        }
                    }
                    if (!regex.matches(sb2.toString())) {
                        if (text.length() <= 4096) {
                            strRich = strRich2;
                            break;
                        }
                        length = text.length();
                        i = 3;
                        while (true) {
                            if (i < length) {
                                strRich = strRich2;
                                break;
                            }
                            strTake = StringsKt.take(text, i);
                            if (formula(strTake)) {
                                if (Intrinsics.areEqual(signature(strTake), signature(StringsKt.drop(text, i) + strRich2))) {
                                    strRich = rich(CollectionsKt.plus((Collection) CollectionsKt.listOf(new Run(StringsKt.drop(text, i), null, 0, 0, 14, null)), (Iterable) list), kind == FormulaImportKind.PHYSICS, strTake);
                                    text = strTake;
                                    break;
                                }
                            }
                            i++;
                        }
                        if (Intrinsics.areEqual(signature(text), signature(strRich))) {
                            reviews.add(new FormulaReview(text, normalize(text, kind)));
                        } else {
                            text = strRich;
                        }
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        for (int i6 = i2; i6 < str.length(); i6++) {
                            char cCharAt2 = str.charAt(i6);
                            if (!CharsKt.isWhitespace(cCharAt2)) {
                                sb3.append(cCharAt2);
                            }
                        }
                        String string = sb3.toString();
                        if (StringsKt.equals(signature(CollectionsKt.joinToString$default(list, "", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.writing.FormulaImport$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return FormulaImport.paragraph$lambda$45((FormulaImport.Run) obj2);
                            }
                        }, 30, null)), string.charAt(1) + "1+" + string.charAt(4) + "1=" + string.charAt(7) + "1", true)) {
                            text = "\\frac{1}{" + string.charAt(1) + "}+\\frac{1}{" + string.charAt(4) + "}=\\frac{1}{" + string.charAt(7) + "}";
                        } else {
                            reviews.add(new FormulaReview(text, text));
                        }
                    }
                }
                sb.append(text);
                i2 = 0;
            }
            i3 = i4;
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    private static final boolean paragraph$fallback(List<Run> list, int i) {
        int size;
        Run run = list.get(i);
        if (!run.getKatex() && ((1 > (size = run.getSize()) || size >= 20) && INSTANCE.formula(run.getText()))) {
            int iMin = Math.min(list.size(), i + 6);
            for (int i2 = i + 1; i2 < iMin && !INSTANCE.prose(list.get(i2)); i2++) {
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

    public final String clean(String text) throws IOException {
        Intrinsics.checkNotNullParameter(text, "text");
        String str = text;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!StringsKt.contains$default((CharSequence) "\u200b\u200c\u200d\u2060\ufeff\u2061", cCharAt, false, 2, (Object) null)) {
                sb.append(cCharAt);
            }
        }
        return StringsKt.replace$default(sb.toString(), Typography.nbsp, ' ', false, 4, (Object) null);
    }
}
