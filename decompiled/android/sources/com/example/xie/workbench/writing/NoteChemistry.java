package com.example.xie.workbench.writing;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: NoteChemistry.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0006J\u0016\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\bH\u0002J\u0018\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0012H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m444d2 = {"Lcom/example/xie/workbench/writing/NoteChemistry;", "", "<init>", "()V", "elements", "", "", "conditions", "", "lower", "upper", "digit", "", OperatorName.CURVE_TO, "lex", "Lcom/example/xie/workbench/writing/NoteChemistry$Token;", "line", "start", "", "normalize", "Lcom/example/xie/workbench/writing/NoteChemistry$Result;", "balance", "", "tokens", "max", PDPageLabelRange.STYLE_LETTERS_LOWER, OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "Token", "Result", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class NoteChemistry {
    private static final String lower = "₀₁₂₃₄₅₆₇₈₉";
    private static final String upper = "⁰¹²³⁴⁵⁶⁷⁸⁹⁺⁻⁼⁽⁾";
    public static final NoteChemistry INSTANCE = new NoteChemistry();
    private static final Set<String> elements = CollectionsKt.toSet(StringsKt.split$default((CharSequence) "H He Li Be B C N O F Ne Na Mg Al Si P S Cl Ar K Ca Sc Ti V Cr Mn Fe Co Ni Cu Zn Ga Ge As Se Br Kr Rb Sr Y Zr Nb Mo Tc Ru Rh Pd Ag Cd In Sn Sb Te I Xe Cs Ba La Ce Pr Nd Pm Sm Eu Gd Tb Dy Ho Er Tm Yb Lu Hf Ta W Re Os Ir Pt Au Hg Tl Pb Bi Po At Rn Fr Ra Ac Th Pa U Np Pu Am Cm Bk Cf Es Fm Md No Lr Rf Db Sg Bh Hs Mt Ds Rg Cn Nh Fl Mc Lv Ts Og", new char[]{' '}, false, 0, 6, (Object) null));
    private static final List<String> conditions = CollectionsKt.listOf((Object[]) new String[]{"催化剂", "点燃", "加热", "通电", "高温", "高压", "光照"});
    public static final int $stable = 8;

    private NoteChemistry() {
    }

    /* JADX INFO: compiled from: NoteChemistry.kt */
    @Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, m444d2 = {"Lcom/example/xie/workbench/writing/NoteChemistry$Token;", "", "kind", "", TextBundle.TEXT_ENTRY, "", "start", "end", "<init>", "(ILjava/lang/String;II)V", "getKind", "()I", "getText", "()Ljava/lang/String;", "getStart", "getEnd", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Token {
        public static final int $stable = 0;
        private final int end;
        private final int kind;
        private final int start;
        private final String text;

        public static /* synthetic */ Token copy$default(Token token, int i, String str, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = token.kind;
            }
            if ((i4 & 2) != 0) {
                str = token.text;
            }
            if ((i4 & 4) != 0) {
                i2 = token.start;
            }
            if ((i4 & 8) != 0) {
                i3 = token.end;
            }
            return token.copy(i, str, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        public final Token copy(int kind, String text, int start, int end) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Token(kind, text, start, end);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Token)) {
                return false;
            }
            Token token = (Token) other;
            return this.kind == token.kind && Intrinsics.areEqual(this.text, token.text) && this.start == token.start && this.end == token.end;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.kind) * 31) + this.text.hashCode()) * 31) + Integer.hashCode(this.start)) * 31) + Integer.hashCode(this.end);
        }

        public String toString() {
            return "Token(kind=" + this.kind + ", text=" + this.text + ", start=" + this.start + ", end=" + this.end + ")";
        }

        public Token(int i, String text, int i2, int i3) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.kind = i;
            this.text = text;
            this.start = i2;
            this.end = i3;
        }

        public final int getEnd() {
            return this.end;
        }

        public final int getKind() {
            return this.kind;
        }

        public final int getStart() {
            return this.start;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: NoteChemistry.kt */
    @Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u001f"}, m444d2 = {"Lcom/example/xie/workbench/writing/NoteChemistry$Result;", "", TextBundle.TEXT_ENTRY, "", "offsets", "", "", "found", "", "balanced", "error", "<init>", "(Ljava/lang/String;Ljava/util/List;ZZLjava/lang/String;)V", "getText", "()Ljava/lang/String;", "getOffsets", "()Ljava/util/List;", "getFound", "()Z", "getBalanced", "getError", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 8;
        private final boolean balanced;
        private final String error;
        private final boolean found;
        private final List<Integer> offsets;
        private final String text;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Result copy$default(Result result, String str, List list, boolean z, boolean z2, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = result.text;
            }
            if ((i & 2) != 0) {
                list = result.offsets;
            }
            if ((i & 4) != 0) {
                z = result.found;
            }
            if ((i & 8) != 0) {
                z2 = result.balanced;
            }
            if ((i & 16) != 0) {
                str2 = result.error;
            }
            String str3 = str2;
            boolean z3 = z;
            return result.copy(str, list, z3, z2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final List<Integer> component2() {
            return this.offsets;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getFound() {
            return this.found;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getBalanced() {
            return this.balanced;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final Result copy(String text, List<Integer> offsets, boolean found, boolean balanced, String error) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(offsets, "offsets");
            return new Result(text, offsets, found, balanced, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.text, result.text) && Intrinsics.areEqual(this.offsets, result.offsets) && this.found == result.found && this.balanced == result.balanced && Intrinsics.areEqual(this.error, result.error);
        }

        public int hashCode() {
            int iHashCode = ((((((this.text.hashCode() * 31) + this.offsets.hashCode()) * 31) + Boolean.hashCode(this.found)) * 31) + Boolean.hashCode(this.balanced)) * 31;
            String str = this.error;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Result(text=" + this.text + ", offsets=" + this.offsets + ", found=" + this.found + ", balanced=" + this.balanced + ", error=" + this.error + ")";
        }

        public Result(String text, List<Integer> offsets, boolean z, boolean z2, String str) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(offsets, "offsets");
            this.text = text;
            this.offsets = offsets;
            this.found = z;
            this.balanced = z2;
            this.error = str;
        }

        public /* synthetic */ Result(String str, List list, boolean z, boolean z2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, list, z, z2, (i & 16) != 0 ? null : str2);
        }

        public final boolean getBalanced() {
            return this.balanced;
        }

        public final String getError() {
            return this.error;
        }

        public final boolean getFound() {
            return this.found;
        }

        public final List<Integer> getOffsets() {
            return this.offsets;
        }

        public final String getText() {
            return this.text;
        }
    }

    private final char digit(char c) {
        Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) lower, c, 0, false, 6, (Object) null));
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        return numValueOf != null ? (char) (numValueOf.intValue() + 48) : c;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x0237  */
    private final List<Token> lex(String line, int start) {
        Object next;
        int i;
        String strValueOf;
        char cCharAt;
        String str = line;
        ArrayList arrayList = new ArrayList();
        int length = start;
        loop0: while (true) {
            boolean z = true;
            while (length < str.length()) {
                char cCharAt2 = str.charAt(length);
                if (CharsKt.isWhitespace(cCharAt2)) {
                    length++;
                } else {
                    Iterator<T> it = conditions.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (StringsKt.startsWith$default(str, (String) next, length, false, 4, (Object) null)) {
                            break;
                        }
                        str = line;
                    }
                    String str2 = (String) next;
                    if (str2 != null) {
                        arrayList.add(new Token(7, str2, length, str2.length() + length));
                        length += str2.length();
                        str = line;
                    } else {
                        str = line;
                        if (StringsKt.startsWith$default(str, "->", length, false, 4, (Object) null)) {
                            int i2 = length + 2;
                            arrayList.add(new Token(6, "→", length, i2));
                            length = i2;
                        } else if (StringsKt.contains$default((CharSequence) "=→⇌", cCharAt2, false, 2, (Object) null)) {
                            int i3 = length + 1;
                            arrayList.add(new Token(6, String.valueOf(cCharAt2), length, i3));
                            length = i3;
                        } else if (cCharAt2 == '+') {
                            int i4 = length + 1;
                            arrayList.add(new Token(5, "+", length, i4));
                            length = i4;
                        } else if (StringsKt.contains$default((CharSequence) "↑↓", cCharAt2, false, 2, (Object) null)) {
                            int i5 = length + 1;
                            arrayList.add(new Token(8, String.valueOf(cCharAt2), length, i5));
                            length = i5;
                        } else {
                            if (cCharAt2 == '(') {
                                Regex regex = new Regex("^\\((?:aq|s|l|g)\\)");
                                String strSubstring = str.substring(length);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                if (Regex.find$default(regex, strSubstring, 0, 2, null) != null) {
                                    Regex regex2 = new Regex("^\\((?:aq|s|l|g)\\)");
                                    String strSubstring2 = str.substring(length);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                    MatchResult matchResultFind$default = Regex.find$default(regex2, strSubstring2, 0, 2, null);
                                    Intrinsics.checkNotNull(matchResultFind$default);
                                    String value = matchResultFind$default.getValue();
                                    arrayList.add(new Token(8, value, length, value.length() + length));
                                    length += value.length();
                                }
                            }
                            if (StringsKt.contains$default((CharSequence) "()[]", cCharAt2, false, 2, (Object) null)) {
                                i = length + 1;
                                arrayList.add(new Token(4, String.valueOf(cCharAt2), length, i));
                            } else {
                                if (StringsKt.contains$default((CharSequence) lower, cCharAt2, false, 2, (Object) null)) {
                                    int i6 = length;
                                    while (i6 < str.length() && StringsKt.contains$default((CharSequence) lower, str.charAt(i6), false, 2, (Object) null)) {
                                        i6++;
                                    }
                                    String strSubstring3 = str.substring(length, i6);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                                    arrayList.add(new Token(2, strSubstring3, length, i6));
                                    length = i6;
                                } else if (StringsKt.contains$default((CharSequence) upper, cCharAt2, false, 2, (Object) null)) {
                                    int i7 = length;
                                    while (i7 < str.length() && StringsKt.contains$default((CharSequence) upper, str.charAt(i7), false, 2, (Object) null)) {
                                        i7++;
                                    }
                                    String strSubstring4 = str.substring(length, i7);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                                    arrayList.add(new Token(3, strSubstring4, length, i7));
                                    length = i7;
                                } else if ('0' <= cCharAt2 && cCharAt2 < ':') {
                                    int i8 = length;
                                    while (i8 < str.length() && '0' <= (cCharAt = str.charAt(i8)) && cCharAt < ':') {
                                        i8++;
                                    }
                                    String strSubstring5 = str.substring(length, i8);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                                    int i9 = z ? 1 : 2;
                                    if (!z) {
                                        String str3 = strSubstring5;
                                        ArrayList arrayList2 = new ArrayList(str3.length());
                                        for (int i10 = 0; i10 < str3.length(); i10++) {
                                            arrayList2.add(Character.valueOf(lower.charAt(str3.charAt(i10) - '0')));
                                        }
                                        strSubstring5 = CollectionsKt.joinToString$default(arrayList2, "", null, null, 0, null, null, 62, null);
                                    }
                                    arrayList.add(new Token(i9, strSubstring5, length, i8));
                                    z = false;
                                    length = i8;
                                } else if ('A' <= cCharAt2 && cCharAt2 < '[') {
                                    if (length + 1 < str.length()) {
                                        Set<String> set = elements;
                                        int i11 = length + 2;
                                        String strSubstring6 = str.substring(length, i11);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring6, "substring(...)");
                                        if (set.contains(strSubstring6)) {
                                            strValueOf = str.substring(length, i11);
                                            Intrinsics.checkNotNullExpressionValue(strValueOf, "substring(...)");
                                        } else {
                                            strValueOf = String.valueOf(cCharAt2);
                                        }
                                    } else {
                                        strValueOf = String.valueOf(cCharAt2);
                                    }
                                    if (!elements.contains(strValueOf)) {
                                        break loop0;
                                    }
                                    arrayList.add(new Token(0, strValueOf, length, strValueOf.length() + length));
                                    length += strValueOf.length();
                                } else {
                                    if (!CollectionsKt.listOf((Object[]) new Integer[]{25, 28, 27}).contains(Integer.valueOf(Character.getType(cCharAt2)))) {
                                        break loop0;
                                    }
                                    i = length + 1;
                                    arrayList.add(new Token(9, String.valueOf(cCharAt2), length, i));
                                }
                                z = false;
                            }
                            length = i;
                        }
                    }
                }
            }
            break loop0;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:116:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:121:0x031b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0323  */
    /* JADX WARN: Code duplicated, block: B:131:0x034a  */
    /* JADX WARN: Code duplicated, block: B:133:0x0373  */
    /* JADX WARN: Code duplicated, block: B:135:0x037c  */
    /* JADX WARN: Code duplicated, block: B:137:0x0386  */
    /* JADX WARN: Code duplicated, block: B:138:0x039a  */
    /* JADX WARN: Code duplicated, block: B:142:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:147:0x0426  */
    /* JADX WARN: Code duplicated, block: B:153:0x0448  */
    /* JADX WARN: Code duplicated, block: B:157:0x0470  */
    /* JADX WARN: Code duplicated, block: B:158:0x0473  */
    /* JADX WARN: Code duplicated, block: B:168:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:170:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:178:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:182:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:184:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:186:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:190:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:193:0x0500  */
    /* JADX WARN: Code duplicated, block: B:197:0x0514  */
    /* JADX WARN: Code duplicated, block: B:198:0x0518  */
    /* JADX WARN: Code duplicated, block: B:209:0x04ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x02fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x0278 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:? A[LOOP:9: B:114:0x02eb->B:246:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x03cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x0434 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x0420 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x047d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x0490 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x0466 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x048b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x0512 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x050e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:? A[LOOP:13: B:191:0x04fa->B:267:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final Result normalize(String line) {
        StringBuilder sb;
        List mutableList;
        int i;
        boolean z;
        ArrayList arrayList;
        ArrayList<Token> arrayList2;
        int i2;
        int i3;
        boolean z2;
        Iterator<T> it;
        String str;
        String str2;
        Object objM8696constructorimpl;
        Boolean boolValueOf;
        String[] strArr;
        String str3;
        Token token;
        boolean zContains;
        int i4;
        StringBuilder sb2;
        List list;
        StringBuilder sb3;
        Iterator<T> it2;
        String line2 = line;
        Intrinsics.checkNotNullParameter(line2, "line");
        String str4 = line2;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i6 >= str4.length()) {
                List<String> list2 = conditions;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it3 = list2.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (StringsKt.contains$default((CharSequence) str4, (CharSequence) it3.next(), false, 2, (Object) null)) {
                                break;
                            }
                            line2 = line;
                        }
                    }
                }
                return new Result(line, CollectionsKt.toList(StringsKt.getIndices(str4)), false, true, null, 16, null);
            }
            char cCharAt = str4.charAt(i6);
            if (Character.isDigit(cCharAt) || StringsKt.contains$default((CharSequence) lower, cCharAt, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) upper, cCharAt, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) "+=→⇌↑↓", cCharAt, false, 2, (Object) null)) {
                break;
            }
            i6++;
        }
        int i7 = 1;
        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(max(StringsKt.lastIndexOf$default((CharSequence) str4, (char) 65306, 0, false, 6, (Object) null), StringsKt.lastIndexOf$default((CharSequence) str4, ':', 0, false, 6, (Object) null)) + 1), 0});
        IntRange indices = StringsKt.getIndices(str4);
        ArrayList arrayList3 = new ArrayList();
        for (Integer num : indices) {
            int iIntValue = num.intValue();
            char cCharAt2 = line2.charAt(iIntValue);
            if (('A' <= cCharAt2 && cCharAt2 < '[') || Character.isDigit(line2.charAt(iIntValue))) {
                arrayList3.add(num);
            }
        }
        Iterator it4 = CollectionsKt.distinct(CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList3)).iterator();
        while (it4.hasNext()) {
            int iIntValue2 = ((Number) it4.next()).intValue();
            while (iIntValue2 < line2.length() && CharsKt.isWhitespace(line2.charAt(iIntValue2))) {
                iIntValue2++;
            }
            List<Token> listLex = lex(line2, iIntValue2);
            List<Token> list3 = listLex;
            boolean z3 = list3 instanceof Collection;
            if (z3 && list3.isEmpty()) {
                i7 = i7;
                i5 = i5;
            } else {
                Iterator<T> it5 = list3.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        if (((Token) it5.next()).getKind() == 0) {
                            if (!z3 || !list3.isEmpty()) {
                                Iterator<T> it6 = list3.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        Token token2 = (Token) it6.next();
                                        Integer[] numArr = new Integer[8];
                                        numArr[i5] = Integer.valueOf(i7);
                                        numArr[i7] = 2;
                                        int i8 = i7;
                                        numArr[2] = 3;
                                        numArr[3] = 5;
                                        int i9 = 6;
                                        numArr[4] = 6;
                                        int i10 = 7;
                                        numArr[5] = 7;
                                        numArr[6] = 8;
                                        numArr[7] = 9;
                                        if (CollectionsKt.listOf((Object[]) numArr).contains(Integer.valueOf(token2.getKind()))) {
                                            IntRange indices2 = CollectionsKt.getIndices(listLex);
                                            ArrayList arrayList4 = new ArrayList();
                                            for (Integer num2 : indices2) {
                                                int iIntValue3 = num2.intValue();
                                                int i11 = i9;
                                                Integer[] numArr2 = new Integer[2];
                                                numArr2[i5] = Integer.valueOf(i11);
                                                numArr2[i8] = 7;
                                                if (CollectionsKt.listOf((Object[]) numArr2).contains(Integer.valueOf(listLex.get(iIntValue3).getKind()))) {
                                                    arrayList4.add(num2);
                                                }
                                                i9 = i11;
                                            }
                                            int i12 = i9;
                                            ArrayList arrayList5 = arrayList4;
                                            ArrayList arrayList6 = arrayList5;
                                            if (arrayList6.isEmpty()) {
                                                if (arrayList6.isEmpty()) {
                                                }
                                                sb = new StringBuilder(StringsKt.take(line2, iIntValue2));
                                                mutableList = CollectionsKt.toMutableList(RangesKt.until(i5, iIntValue2));
                                                i = i5;
                                                for (Object obj : list3) {
                                                    int i13 = i + 1;
                                                    if (i < 0) {
                                                        CollectionsKt.throwIndexOverflow();
                                                    }
                                                    token = (Token) obj;
                                                    if (token.getKind() == i12) {
                                                        Integer[] numArr3 = new Integer[3];
                                                        numArr3[i5] = 5;
                                                        i12 = 6;
                                                        numArr3[i8] = 6;
                                                        numArr3[2] = Integer.valueOf(i10);
                                                        zContains = CollectionsKt.listOf((Object[]) numArr3).contains(Integer.valueOf(token.getKind()));
                                                        if (zContains) {
                                                            sb3 = sb;
                                                            if (sb3.length() > 0) {
                                                                i4 = i5;
                                                                if (StringsKt.last(sb3) != ' ') {
                                                                    StringBuilder sb4 = sb;
                                                                    normalize$append$default(sb4, mutableList, " ", token.getStart(), 0, 16, null);
                                                                    sb2 = sb4;
                                                                }
                                                            } else {
                                                                i4 = i5;
                                                            }
                                                            sb2 = sb;
                                                        } else {
                                                            i4 = i5;
                                                            sb2 = sb;
                                                        }
                                                        list = mutableList;
                                                        normalize$append(sb2, list, token.getText(), token.getStart(), token.getEnd() - token.getStart());
                                                        if (zContains) {
                                                            normalize$append$default(sb2, list, " ", token.getEnd() - 1, 0, 16, null);
                                                        }
                                                    } else {
                                                        Integer[] numArr4 = new Integer[3];
                                                        numArr4[i5] = 5;
                                                        i12 = 6;
                                                        numArr4[i8] = 6;
                                                        numArr4[2] = Integer.valueOf(i10);
                                                        zContains = CollectionsKt.listOf((Object[]) numArr4).contains(Integer.valueOf(token.getKind()));
                                                        if (zContains) {
                                                            sb3 = sb;
                                                            if (sb3.length() > 0) {
                                                                i4 = i5;
                                                                if (StringsKt.last(sb3) != ' ') {
                                                                    StringBuilder sb5 = sb;
                                                                    normalize$append$default(sb5, mutableList, " ", token.getStart(), 0, 16, null);
                                                                    sb2 = sb5;
                                                                }
                                                            } else {
                                                                i4 = i5;
                                                            }
                                                            sb2 = sb;
                                                        } else {
                                                            i4 = i5;
                                                            sb2 = sb;
                                                        }
                                                        list = mutableList;
                                                        normalize$append(sb2, list, token.getText(), token.getStart(), token.getEnd() - token.getStart());
                                                        if (zContains) {
                                                            normalize$append$default(sb2, list, " ", token.getEnd() - 1, 0, 16, null);
                                                        }
                                                    }
                                                    mutableList = list;
                                                    i = i13;
                                                    i10 = 7;
                                                    sb = sb2;
                                                    i5 = i4;
                                                }
                                                z = i5;
                                                StringBuilder sb6 = sb;
                                                List list4 = mutableList;
                                                int end = ((Token) CollectionsKt.last((List) listLex)).getEnd();
                                                normalize$append(sb6, list4, StringsKt.drop(line2, end), end, line2.length() - end);
                                                String string = sb6.toString();
                                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                                String string2 = StringsKt.trimEnd((CharSequence) string).toString();
                                                List listTake = CollectionsKt.take(list4, string2.length());
                                                arrayList = new ArrayList();
                                                arrayList2 = new ArrayList();
                                                for (Object obj2 : list3) {
                                                    if (((Token) obj2).getKind() == 4) {
                                                        arrayList2.add(obj2);
                                                    }
                                                }
                                                i2 = i8;
                                                for (Token token3 : arrayList2) {
                                                    strArr = new String[2];
                                                    strArr[z ? 1 : 0] = "(";
                                                    strArr[i8] = "[";
                                                    if (CollectionsKt.listOf((Object[]) strArr).contains(token3.getText())) {
                                                        if (Intrinsics.areEqual(token3.getText(), "(")) {
                                                            str3 = ")";
                                                        } else {
                                                            str3 = "]";
                                                        }
                                                        Boolean.valueOf(arrayList.add(str3));
                                                    } else if (Intrinsics.areEqual(CollectionsKt.lastOrNull((List) arrayList), token3.getText())) {
                                                        arrayList.remove(CollectionsKt.getLastIndex(arrayList));
                                                    } else {
                                                        Unit unit = Unit.INSTANCE;
                                                        i2 = z ? 1 : 0;
                                                    }
                                                }
                                                if (i2 == 0) {
                                                    i3 = z ? 1 : 0;
                                                } else {
                                                    i3 = z ? 1 : 0;
                                                }
                                                if (i3 == 0) {
                                                    z2 = z ? 1 : 0;
                                                } else {
                                                    if (!arrayList5.isEmpty()) {
                                                        kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                                                        NoteChemistry noteChemistry = this;
                                                        objM8696constructorimpl = kotlin.Result.m8696constructorimpl(Boolean.valueOf(balance(listLex)));
                                                        boolValueOf = Boolean.valueOf(z);
                                                        if (kotlin.Result.m8702isFailureimpl(objM8696constructorimpl)) {
                                                            objM8696constructorimpl = boolValueOf;
                                                        }
                                                        if (((Boolean) objM8696constructorimpl).booleanValue()) {
                                                            z2 = z ? 1 : 0;
                                                        }
                                                    }
                                                    z2 = i8;
                                                }
                                                if (i3 != 0) {
                                                    str = "化学公式括号不匹配，请校对";
                                                } else if (z3) {
                                                    it = list3.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            if (z2 == 0) {
                                                                str = "化学反应式未配平，请校对";
                                                            } else {
                                                                str2 = null;
                                                            }
                                                            return new Result(string2, listTake, true, z2, str2);
                                                        }
                                                        if (((Token) it.next()).getKind() == 9) {
                                                            str = "化学公式含不支持符号，请校对";
                                                        }
                                                    }
                                                } else {
                                                    it = list3.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            if (z2 == 0) {
                                                                str = "化学反应式未配平，请校对";
                                                            } else {
                                                                str2 = null;
                                                            }
                                                            return new Result(string2, listTake, true, z2, str2);
                                                        }
                                                        if (((Token) it.next()).getKind() == 9) {
                                                            str = "化学公式含不支持符号，请校对";
                                                        }
                                                    }
                                                }
                                                str2 = str;
                                                return new Result(string2, listTake, true, z2, str2);
                                            }
                                            List listTake2 = CollectionsKt.take(list3, ((Number) CollectionsKt.first((List) arrayList5)).intValue());
                                            if (!(listTake2 instanceof Collection) || !listTake2.isEmpty()) {
                                                Iterator it7 = listTake2.iterator();
                                                while (true) {
                                                    if (it7.hasNext()) {
                                                        if (((Token) it7.next()).getKind() == 0) {
                                                            List listDrop = CollectionsKt.drop(list3, ((Number) CollectionsKt.last((List) arrayList5)).intValue() + 1);
                                                            if (!(listDrop instanceof Collection) || !listDrop.isEmpty()) {
                                                                Iterator it8 = listDrop.iterator();
                                                                while (true) {
                                                                    if (it8.hasNext()) {
                                                                        if (((Token) it8.next()).getKind() == 0) {
                                                                            if (arrayList6.isEmpty() && Intrinsics.areEqual(listLex.get(((Number) CollectionsKt.first((List) arrayList5)).intValue()).getText(), "=")) {
                                                                                if (!z3 || !list3.isEmpty()) {
                                                                                    Iterator<T> it9 = list3.iterator();
                                                                                    while (true) {
                                                                                        if (it9.hasNext()) {
                                                                                            Token token4 = (Token) it9.next();
                                                                                            Integer[] numArr5 = new Integer[2];
                                                                                            numArr5[i5] = 5;
                                                                                            numArr5[i8] = 8;
                                                                                            if (CollectionsKt.listOf((Object[]) numArr5).contains(Integer.valueOf(token4.getKind()))) {
                                                                                            }
                                                                                        } else if (z3 || !list3.isEmpty()) {
                                                                                            it2 = list3.iterator();
                                                                                            while (true) {
                                                                                                if (it2.hasNext()) {
                                                                                                    if (((Token) it2.next()).getKind() == 7) {
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else if (z3) {
                                                                                    it2 = list3.iterator();
                                                                                    while (true) {
                                                                                        if (it2.hasNext()) {
                                                                                            if (((Token) it2.next()).getKind() == 7) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    it2 = list3.iterator();
                                                                                    while (true) {
                                                                                        if (it2.hasNext()) {
                                                                                            if (((Token) it2.next()).getKind() == 7) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            sb = new StringBuilder(StringsKt.take(line2, iIntValue2));
                                                                            mutableList = CollectionsKt.toMutableList(RangesKt.until(i5, iIntValue2));
                                                                            i = i5;
                                                                            while (r4.hasNext()) {
                                                                                int i14 = i + 1;
                                                                                if (i < 0) {
                                                                                    CollectionsKt.throwIndexOverflow();
                                                                                }
                                                                                token = (Token) obj;
                                                                                if (token.getKind() == i12 || i <= 0 || listLex.get(i - 1).getKind() != i10) {
                                                                                    Integer[] numArr6 = new Integer[3];
                                                                                    numArr6[i5] = 5;
                                                                                    i12 = 6;
                                                                                    numArr6[i8] = 6;
                                                                                    numArr6[2] = Integer.valueOf(i10);
                                                                                    zContains = CollectionsKt.listOf((Object[]) numArr6).contains(Integer.valueOf(token.getKind()));
                                                                                    if (zContains) {
                                                                                        sb3 = sb;
                                                                                        if (sb3.length() > 0) {
                                                                                            i4 = i5;
                                                                                            if (StringsKt.last(sb3) != ' ') {
                                                                                                StringBuilder sb7 = sb;
                                                                                                normalize$append$default(sb7, mutableList, " ", token.getStart(), 0, 16, null);
                                                                                                sb2 = sb7;
                                                                                            }
                                                                                        } else {
                                                                                            i4 = i5;
                                                                                        }
                                                                                        sb2 = sb;
                                                                                    } else {
                                                                                        i4 = i5;
                                                                                        sb2 = sb;
                                                                                    }
                                                                                    list = mutableList;
                                                                                    normalize$append(sb2, list, token.getText(), token.getStart(), token.getEnd() - token.getStart());
                                                                                    if (zContains) {
                                                                                        normalize$append$default(sb2, list, " ", token.getEnd() - 1, 0, 16, null);
                                                                                    }
                                                                                } else {
                                                                                    i4 = i5;
                                                                                    sb2 = sb;
                                                                                    list = mutableList;
                                                                                    i12 = 6;
                                                                                }
                                                                                mutableList = list;
                                                                                i = i14;
                                                                                i10 = 7;
                                                                                sb = sb2;
                                                                                i5 = i4;
                                                                            }
                                                                            z = i5;
                                                                            StringBuilder sb8 = sb;
                                                                            List list5 = mutableList;
                                                                            int end2 = ((Token) CollectionsKt.last((List) listLex)).getEnd();
                                                                            normalize$append(sb8, list5, StringsKt.drop(line2, end2), end2, line2.length() - end2);
                                                                            String string3 = sb8.toString();
                                                                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                                                                            String string4 = StringsKt.trimEnd((CharSequence) string3).toString();
                                                                            List listTake3 = CollectionsKt.take(list5, string4.length());
                                                                            arrayList = new ArrayList();
                                                                            arrayList2 = new ArrayList();
                                                                            while (r3.hasNext()) {
                                                                                if (((Token) obj2).getKind() == 4) {
                                                                                    arrayList2.add(obj2);
                                                                                }
                                                                            }
                                                                            i2 = i8;
                                                                            while (r2.hasNext()) {
                                                                                strArr = new String[2];
                                                                                strArr[z ? 1 : 0] = "(";
                                                                                strArr[i8] = "[";
                                                                                if (CollectionsKt.listOf((Object[]) strArr).contains(token3.getText())) {
                                                                                    if (Intrinsics.areEqual(token3.getText(), "(")) {
                                                                                        str3 = ")";
                                                                                    } else {
                                                                                        str3 = "]";
                                                                                    }
                                                                                    Boolean.valueOf(arrayList.add(str3));
                                                                                } else if (Intrinsics.areEqual(CollectionsKt.lastOrNull((List) arrayList), token3.getText())) {
                                                                                    Unit unit2 = Unit.INSTANCE;
                                                                                    i2 = z ? 1 : 0;
                                                                                } else {
                                                                                    arrayList.remove(CollectionsKt.getLastIndex(arrayList));
                                                                                }
                                                                            }
                                                                            if (i2 == 0 && arrayList.isEmpty()) {
                                                                                i3 = i8;
                                                                            } else {
                                                                                i3 = z ? 1 : 0;
                                                                            }
                                                                            if (i3 == 0) {
                                                                                z2 = z ? 1 : 0;
                                                                            } else {
                                                                                if (!arrayList5.isEmpty()) {
                                                                                    try {
                                                                                        kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
                                                                                        NoteChemistry noteChemistry2 = this;
                                                                                        objM8696constructorimpl = kotlin.Result.m8696constructorimpl(Boolean.valueOf(balance(listLex)));
                                                                                    } catch (Throwable th) {
                                                                                        kotlin.Result.Companion companion3 = kotlin.Result.INSTANCE;
                                                                                        objM8696constructorimpl = kotlin.Result.m8696constructorimpl(ResultKt.createFailure(th));
                                                                                    }
                                                                                    boolValueOf = Boolean.valueOf(z);
                                                                                    if (kotlin.Result.m8702isFailureimpl(objM8696constructorimpl)) {
                                                                                        objM8696constructorimpl = boolValueOf;
                                                                                    }
                                                                                    if (((Boolean) objM8696constructorimpl).booleanValue()) {
                                                                                        z2 = z ? 1 : 0;
                                                                                    }
                                                                                }
                                                                                z2 = i8;
                                                                            }
                                                                            if (i3 != 0) {
                                                                                if (z3 || !list3.isEmpty()) {
                                                                                    it = list3.iterator();
                                                                                    while (true) {
                                                                                        if (it.hasNext()) {
                                                                                            if (((Token) it.next()).getKind() == 9) {
                                                                                                str = "化学公式含不支持符号，请校对";
                                                                                            }
                                                                                        } else if (z2 == 0) {
                                                                                            str = "化学反应式未配平，请校对";
                                                                                        } else {
                                                                                            str2 = null;
                                                                                        }
                                                                                    }
                                                                                } else if (z2 == 0) {
                                                                                    str = "化学反应式未配平，请校对";
                                                                                } else {
                                                                                    str2 = null;
                                                                                }
                                                                                return new Result(string4, listTake3, true, z2, str2);
                                                                            }
                                                                            str = "化学公式括号不匹配，请校对";
                                                                            str2 = str;
                                                                            return new Result(string4, listTake3, true, z2, str2);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            i7 = i8;
                                        } else {
                                            i7 = i8;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i7 = i7;
                    i5 = i5;
                }
            }
        }
        return new Result(line2, CollectionsKt.toList(StringsKt.getIndices(str4)), false, true, null, 16, null);
    }

    private static final void normalize$append(StringBuilder sb, List<Integer> list, String str, int i, int i2) {
        String str2 = str;
        int i3 = 0;
        int i4 = 0;
        while (i3 < str2.length()) {
            sb.append(str2.charAt(i3));
            list.add(Integer.valueOf(Math.min(i4, Math.max(0, i2 - 1)) + i));
            i3++;
            i4++;
        }
    }

    static /* synthetic */ void normalize$append$default(StringBuilder sb, List list, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            i2 = 1;
        }
        normalize$append(sb, list, str, i, i2);
    }

    private static final Map<String, Long> balance$side(List<Token> list) {
        long j;
        long j2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = 0;
        while (size < list.size()) {
            while (size < list.size() && CollectionsKt.listOf((Object[]) new Integer[]{5, 6, 7}).contains(Integer.valueOf(list.get(size).getKind()))) {
                size++;
            }
            List listDrop = CollectionsKt.drop(list, size);
            ArrayList arrayList = new ArrayList();
            Iterator it = listDrop.iterator();
            while (true) {
                if (!it.hasNext()) {
                    j = 0;
                    break;
                }
                Object next = it.next();
                j = 0;
                if (CollectionsKt.listOf((Object[]) new Integer[]{5, 6, 7}).contains(Integer.valueOf(((Token) next).getKind()))) {
                    break;
                }
                arrayList.add(next);
            }
            ArrayList arrayList2 = arrayList;
            size += arrayList2.size();
            if (!arrayList2.isEmpty()) {
                Ref.IntRef intRef = new Ref.IntRef();
                if (((Token) arrayList2.get(0)).getKind() == 1) {
                    intRef.element++;
                    j2 = Long.parseLong(((Token) arrayList2.get(0)).getText());
                } else {
                    j2 = 1;
                }
                for (Map.Entry<String, Long> entry : balance$side$group(intRef, arrayList2, 0).entrySet()) {
                    String key = entry.getKey();
                    long jLongValue = entry.getValue().longValue();
                    Long l = (Long) linkedHashMap.get(key);
                    linkedHashMap.put(key, Long.valueOf((l != null ? l.longValue() : j) + (jLongValue * j2)));
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            if (((Number) entry2.getValue()).longValue() != 0) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        return linkedHashMap2;
    }

    private static final long balance$side$number(Ref.IntRef intRef, List<Token> list) {
        if (intRef.element >= list.size() || list.get(intRef.element).getKind() != 2) {
            return 1L;
        }
        int i = intRef.element;
        intRef.element = i + 1;
        String text = list.get(i).getText();
        NoteChemistry noteChemistry = INSTANCE;
        ArrayList arrayList = new ArrayList(text.length());
        for (int i2 = 0; i2 < text.length(); i2++) {
            arrayList.add(Character.valueOf(noteChemistry.digit(text.charAt(i2))));
        }
        return Long.parseLong(CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null));
    }

    private static final Map<String, Long> balance$side$group(Ref.IntRef intRef, List<Token> list, int i) throws IOException {
        if (i >= 30) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (intRef.element < list.size()) {
            int i2 = intRef.element;
            intRef.element = i2 + 1;
            Token token = list.get(i2);
            int i3 = 0;
            if (CollectionsKt.listOf((Object[]) new String[]{")", "]"}).contains(token.getText())) {
                break;
            }
            if (CollectionsKt.listOf((Object[]) new String[]{"(", "["}).contains(token.getText())) {
                Map<String, Long> mapBalance$side$group = balance$side$group(intRef, list, i + 1);
                long jBalance$side$number = balance$side$number(intRef, list);
                for (Map.Entry<String, Long> entry : mapBalance$side$group.entrySet()) {
                    String key = entry.getKey();
                    long jLongValue = entry.getValue().longValue();
                    Long l = (Long) linkedHashMap.get(key);
                    linkedHashMap.put(key, Long.valueOf((l != null ? l.longValue() : 0L) + (jLongValue * jBalance$side$number)));
                }
            } else if (token.getKind() == 0) {
                long jBalance$side$number2 = balance$side$number(intRef, list);
                String text = token.getText();
                Long l2 = (Long) linkedHashMap.get(token.getText());
                linkedHashMap.put(text, Long.valueOf((l2 != null ? l2.longValue() : 0L) + jBalance$side$number2));
            } else if (token.getKind() == 3) {
                String text2 = token.getText();
                StringBuilder sb = new StringBuilder();
                int length = text2.length();
                for (int i4 = 0; i4 < length; i4++) {
                    char cCharAt = text2.charAt(i4);
                    if (StringsKt.contains$default((CharSequence) StringsKt.take(upper, 10), cCharAt, false, 2, (Object) null)) {
                        sb.append(cCharAt);
                    }
                }
                String string = sb.toString();
                ArrayList arrayList = new ArrayList(string.length());
                for (int i5 = 0; i5 < string.length(); i5++) {
                    arrayList.add(Character.valueOf((char) (StringsKt.indexOf$default((CharSequence) upper, string.charAt(i5), 0, false, 6, (Object) null) + 48)));
                }
                Long longOrNull = StringsKt.toLongOrNull(CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null));
                long jLongValue2 = longOrNull != null ? longOrNull.longValue() : 1L;
                Long l3 = (Long) linkedHashMap.get("charge");
                long jLongValue3 = l3 != null ? l3.longValue() : 0L;
                if (StringsKt.contains$default((CharSequence) text2, (char) 8315, false, 2, (Object) null)) {
                    i3 = -1;
                } else if (StringsKt.contains$default((CharSequence) text2, (char) 8314, false, 2, (Object) null)) {
                    i3 = 1;
                }
                linkedHashMap.put("charge", Long.valueOf(jLongValue3 + (jLongValue2 * ((long) i3))));
            }
        }
        return linkedHashMap;
    }

    private final int max(int a, int b) {
        return Math.max(a, b);
    }

    private final boolean balance(List<Token> tokens) {
        Iterator<Token> it = tokens.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (CollectionsKt.listOf((Object[]) new Integer[]{6, 7}).contains(Integer.valueOf(it.next().getKind()))) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return true;
        }
        List<Token> list = tokens;
        return Intrinsics.areEqual(balance$side(CollectionsKt.take(list, i)), balance$side(CollectionsKt.drop(list, i + 1)));
    }
}
