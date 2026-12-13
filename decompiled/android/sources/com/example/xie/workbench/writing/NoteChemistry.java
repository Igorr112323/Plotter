package com.example.xie.workbench.writing;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;

/* compiled from: NoteChemistry.kt */
@Metadata(m443d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0006J\u0016\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\bH\u0002J\u0018\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0012H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m444d2 = {"Lcom/example/xie/workbench/writing/NoteChemistry;", "", "<init>", "()V", "elements", "", "", "conditions", "", "lower", "upper", "digit", "", OperatorName.CURVE_TO, "lex", "Lcom/example/xie/workbench/writing/NoteChemistry$Token;", "line", "start", "", "normalize", "Lcom/example/xie/workbench/writing/NoteChemistry$Result;", "balance", "", "tokens", "max", PDPageLabelRange.STYLE_LETTERS_LOWER, OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "Token", "Result", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class NoteChemistry {
    private static final String lower = "₀₁₂₃₄₅₆₇₈₉";
    private static final String upper = "⁰¹²³⁴⁵⁶⁷⁸⁹⁺⁻⁼⁽⁾";
    public static final NoteChemistry INSTANCE = new NoteChemistry();
    private static final Set<String> elements = CollectionsKt.toSet(StringsKt.split$default((CharSequence) "H He Li Be B C N O F Ne Na Mg Al Si P S Cl Ar K Ca Sc Ti V Cr Mn Fe Co Ni Cu Zn Ga Ge As Se Br Kr Rb Sr Y Zr Nb Mo Tc Ru Rh Pd Ag Cd In Sn Sb Te I Xe Cs Ba La Ce Pr Nd Pm Sm Eu Gd Tb Dy Ho Er Tm Yb Lu Hf Ta W Re Os Ir Pt Au Hg Tl Pb Bi Po At Rn Fr Ra Ac Th Pa U Np Pu Am Cm Bk Cf Es Fm Md No Lr Rf Db Sg Bh Hs Mt Ds Rg Cn Nh Fl Mc Lv Ts Og", new char[]{' '}, false, 0, 6, (Object) null));
    private static final List<String> conditions = CollectionsKt.listOf((Object[]) new String[]{"催化剂", "点燃", "加热", "通电", "高温", "高压", "光照"});
    public static final int $stable = 8;

    private NoteChemistry() {
    }

    /* compiled from: NoteChemistry.kt */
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

        /* renamed from: component1, reason: from getter */
        public final int getKind() {
            return this.kind;
        }

        /* renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: component3, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* renamed from: component4, reason: from getter */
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

    /* compiled from: NoteChemistry.kt */
    @Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u001f"}, m444d2 = {"Lcom/example/xie/workbench/writing/NoteChemistry$Result;", "", TextBundle.TEXT_ENTRY, "", "offsets", "", "", "found", "", "balanced", "error", "<init>", "(Ljava/lang/String;Ljava/util/List;ZZLjava/lang/String;)V", "getText", "()Ljava/lang/String;", "getOffsets", "()Ljava/util/List;", "getFound", "()Z", "getBalanced", "getError", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 8;
        private final boolean balanced;
        private final String error;
        private final boolean found;
        private final List<Integer> offsets;
        private final String text;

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

        /* renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final List<Integer> component2() {
            return this.offsets;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getFound() {
            return this.found;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getBalanced() {
            return this.balanced;
        }

        /* renamed from: component5, reason: from getter */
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
            int hashCode = ((((((this.text.hashCode() * 31) + this.offsets.hashCode()) * 31) + Boolean.hashCode(this.found)) * 31) + Boolean.hashCode(this.balanced)) * 31;
            String str = this.error;
            return hashCode + (str == null ? 0 : str.hashCode());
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
        Integer valueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) lower, c, 0, false, 6, (Object) null));
        if (valueOf.intValue() < 0) {
            valueOf = null;
        }
        return valueOf != null ? (char) (valueOf.intValue() + 48) : c;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0295 A[EDGE_INSN: B:81:0x0295->B:82:0x0295 BREAK  A[LOOP:0: B:2:0x000d->B:126:0x000d, LOOP_LABEL: LOOP:0: B:2:0x000d->B:126:0x000d], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<com.example.xie.workbench.writing.NoteChemistry.Token> lex(java.lang.String r20, int r21) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.NoteChemistry.lex(java.lang.String, int):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:216:0x04db, code lost:
    
        if (((java.lang.Boolean) r0).booleanValue() != false) goto L181;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03cb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.example.xie.workbench.writing.NoteChemistry.Result normalize(java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 1376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.NoteChemistry.normalize(java.lang.String):com.example.xie.workbench.writing.NoteChemistry$Result");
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
        int i = 0;
        while (i < list.size()) {
            while (i < list.size() && CollectionsKt.listOf((Object[]) new Integer[]{5, 6, 7}).contains(Integer.valueOf(list.get(i).getKind()))) {
                i++;
            }
            List drop = CollectionsKt.drop(list, i);
            ArrayList arrayList = new ArrayList();
            Iterator it = drop.iterator();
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
            i += arrayList2.size();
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
                    long longValue = entry.getValue().longValue();
                    Long l = (Long) linkedHashMap.get(key);
                    linkedHashMap.put(key, Long.valueOf((l != null ? l.longValue() : j) + (longValue * j2)));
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

    private static final Map<String, Long> balance$side$group(Ref.IntRef intRef, List<Token> list, int i) {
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
                Map<String, Long> balance$side$group = balance$side$group(intRef, list, i + 1);
                long balance$side$number = balance$side$number(intRef, list);
                for (Map.Entry<String, Long> entry : balance$side$group.entrySet()) {
                    String key = entry.getKey();
                    long longValue = entry.getValue().longValue();
                    Long l = (Long) linkedHashMap.get(key);
                    linkedHashMap.put(key, Long.valueOf((l != null ? l.longValue() : 0L) + (longValue * balance$side$number)));
                }
            } else if (token.getKind() == 0) {
                long balance$side$number2 = balance$side$number(intRef, list);
                String text = token.getText();
                Long l2 = (Long) linkedHashMap.get(token.getText());
                linkedHashMap.put(text, Long.valueOf((l2 != null ? l2.longValue() : 0L) + balance$side$number2));
            } else if (token.getKind() == 3) {
                String text2 = token.getText();
                StringBuilder sb = new StringBuilder();
                int length = text2.length();
                for (int i4 = 0; i4 < length; i4++) {
                    char charAt = text2.charAt(i4);
                    if (StringsKt.contains$default((CharSequence) StringsKt.take(upper, 10), charAt, false, 2, (Object) null)) {
                        sb.append(charAt);
                    }
                }
                String sb2 = sb.toString();
                ArrayList arrayList = new ArrayList(sb2.length());
                for (int i5 = 0; i5 < sb2.length(); i5++) {
                    arrayList.add(Character.valueOf((char) (StringsKt.indexOf$default((CharSequence) upper, sb2.charAt(i5), 0, false, 6, (Object) null) + 48)));
                }
                Long longOrNull = StringsKt.toLongOrNull(CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null));
                long longValue2 = longOrNull != null ? longOrNull.longValue() : 1L;
                Long l3 = (Long) linkedHashMap.get("charge");
                long longValue3 = l3 != null ? l3.longValue() : 0L;
                if (StringsKt.contains$default((CharSequence) text2, (char) 8315, false, 2, (Object) null)) {
                    i3 = -1;
                } else if (StringsKt.contains$default((CharSequence) text2, (char) 8314, false, 2, (Object) null)) {
                    i3 = 1;
                }
                linkedHashMap.put("charge", Long.valueOf(longValue3 + (longValue2 * i3)));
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
