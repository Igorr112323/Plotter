package com.example.xie.workbench.writing;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: NoteFormula.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JL\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000fJ\u0016\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\u0015"}, m444d2 = {"Lcom/example/xie/workbench/writing/NoteFormula;", "", "<init>", "()V", "wrap", "", "Lcom/example/xie/workbench/writing/NoteLine;", TextBundle.TEXT_ENTRY, "", "sources", "", "mode", "Lcom/example/xie/workbench/writing/NoteFormulaMode;", "absolute", "fits", "Lkotlin/Function2;", "", "isFormula", "source", "Lcom/example/xie/workbench/writing/NoteFormula$Source;", "Source", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class NoteFormula {
    public static final int $stable = 0;
    public static final NoteFormula INSTANCE = new NoteFormula();

    /* JADX INFO: compiled from: NoteFormula.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NoteFormulaMode.values().length];
            try {
                iArr[NoteFormulaMode.Plain.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NoteFormulaMode.Chemistry.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: NoteFormula.kt */
    @Metadata(m443d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/writing/NoteFormula$Source;", "", TextBundle.TEXT_ENTRY, "", "offsets", "", "", "error", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getOffsets", "()Ljava/util/List;", "getError", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Source {
        public static final int $stable = 8;
        private final String error;
        private final List<Integer> offsets;
        private final String text;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Source copy$default(Source source, String str, List list, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = source.text;
            }
            if ((i & 2) != 0) {
                list = source.offsets;
            }
            if ((i & 4) != 0) {
                str2 = source.error;
            }
            return source.copy(str, list, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final List<Integer> component2() {
            return this.offsets;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final Source copy(String text, List<Integer> offsets, String error) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(offsets, "offsets");
            return new Source(text, offsets, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Source)) {
                return false;
            }
            Source source = (Source) other;
            return Intrinsics.areEqual(this.text, source.text) && Intrinsics.areEqual(this.offsets, source.offsets) && Intrinsics.areEqual(this.error, source.error);
        }

        public int hashCode() {
            int iHashCode = ((this.text.hashCode() * 31) + this.offsets.hashCode()) * 31;
            String str = this.error;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Source(text=" + this.text + ", offsets=" + this.offsets + ", error=" + this.error + ")";
        }

        public Source(String text, List<Integer> offsets, String str) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(offsets, "offsets");
            this.text = text;
            this.offsets = offsets;
            this.error = str;
        }

        public /* synthetic */ Source(String str, List list, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, list, (i & 4) != 0 ? null : str2);
        }

        public final String getError() {
            return this.error;
        }

        public final List<Integer> getOffsets() {
            return this.offsets;
        }

        public final String getText() {
            return this.text;
        }
    }

    private NoteFormula() {
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0231  */
    /* JADX WARN: Code duplicated, block: B:102:0x0237 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x026a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0282  */
    /* JADX WARN: Code duplicated, block: B:163:0x0288 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0143  */
    /* JADX WARN: Code duplicated, block: B:68:0x018f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0192  */
    /* JADX WARN: Code duplicated, block: B:71:0x0196  */
    /* JADX WARN: Code duplicated, block: B:72:0x0199  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ed A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:95:0x0206  */
    /* JADX WARN: Code duplicated, block: B:97:0x021d  */
    public final List<NoteLine> wrap(String text, List<Integer> sources, NoteFormulaMode mode, int absolute, Function2<? super NoteLine, ? super Integer, Boolean> fits) {
        boolean z;
        Object objM8696constructorimpl;
        Object objM8696constructorimpl2;
        boolean z2;
        int i;
        boolean z3;
        NoteLine noteLine;
        int i2;
        int i3;
        Character orNull;
        boolean z4;
        String str;
        boolean zContains$default;
        boolean z5;
        char c;
        int i4;
        char c2;
        Integer numValueOf;
        NoteFormulaMode mode2 = mode;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(mode2, "mode");
        Intrinsics.checkNotNullParameter(fits, "fits");
        Source source = source(text, mode2);
        List<Integer> offsets = source.getOffsets();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(offsets, 10));
        Iterator<T> it = offsets.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue < 0 || iIntValue >= sources.size()) {
                Integer num = (Integer) CollectionsKt.lastOrNull((List) sources);
                numValueOf = Integer.valueOf(num != null ? num.intValue() : 0);
            } else {
                numValueOf = sources.get(iIntValue);
            }
            arrayList.add(Integer.valueOf(numValueOf.intValue()));
        }
        ArrayList arrayList2 = arrayList;
        NoteLine noteLineWrap$row = wrap$row(source, arrayList2, 0, source.getText().length(), true);
        try {
            Result.Companion companion = Result.INSTANCE;
            NoteFormula noteFormula = this;
            objM8696constructorimpl = Result.m8696constructorimpl(Boolean.valueOf(fits.invoke(noteLineWrap$row, Integer.valueOf(absolute)).booleanValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8699exceptionOrNullimpl(objM8696constructorimpl) != null) {
            return CollectionsKt.listOf(noteLineWrap$row);
        }
        if (((Boolean) objM8696constructorimpl).booleanValue()) {
            return CollectionsKt.listOf(noteLineWrap$row);
        }
        List listMutableListOf = CollectionsKt.mutableListOf(0);
        ArrayList arrayList3 = new ArrayList();
        String text2 = source.getText();
        int i5 = 0;
        boolean z6 = false;
        int i6 = 0;
        while (i5 < text2.length()) {
            char cCharAt = text2.charAt(i5);
            int i7 = i6 + 1;
            if (cCharAt == '\\') {
                z6 = true;
            }
            if (StringsKt.contains$default("([{", cCharAt, z, 2, (Object) null)) {
                if (cCharAt != '(') {
                    c2 = cCharAt != '[' ? '}' : ']';
                } else {
                    c2 = ')';
                }
                arrayList3.add(Character.valueOf(c2));
            } else {
                if (StringsKt.contains$default(")]}", cCharAt, z, 2, (Object) null)) {
                    Character ch = (Character) CollectionsKt.lastOrNull((List) arrayList3);
                    if (ch == null || ch.charValue() != cCharAt) {
                        return CollectionsKt.listOf(noteLineWrap$row);
                    }
                    arrayList3.remove(CollectionsKt.getLastIndex(arrayList3));
                    z2 = z;
                }
                if (arrayList3.isEmpty()) {
                    i2 = i6 - 1;
                    while (i2 >= 0 && CharsKt.isWhitespace(source.getText().charAt(i2))) {
                        i2--;
                    }
                    i3 = i7;
                    while (i3 < source.getText().length() && CharsKt.isWhitespace(source.getText().charAt(i3))) {
                        i3++;
                    }
                    orNull = StringsKt.getOrNull(source.getText(), i2);
                    Character orNull2 = StringsKt.getOrNull(source.getText(), i3);
                    if (mode2 == NoteFormulaMode.Chemistry) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        str = "+=→⇌";
                    } else {
                        str = "=<>≤≥≠≈+−-±∓";
                    }
                    z3 = z2;
                    zContains$default = StringsKt.contains$default((CharSequence) str, cCharAt, false, 2, (Object) null);
                    if (orNull != null) {
                        noteLine = noteLineWrap$row;
                        if (StringsKt.contains$default((CharSequence) "=<>≤≥≠≈+−-±∓*/", orNull.charValue(), false, 2, (Object) null) && (!StringsKt.contains$default((CharSequence) "+-−", cCharAt, false, 2, (Object) null) || !StringsKt.contains$default((CharSequence) "eE", orNull.charValue(), false, 2, (Object) null) || i6 < 2 || !Character.isDigit(source.getText().charAt(i6 - 2)))) {
                            z5 = false;
                        }
                        if (zContains$default && !z5 && orNull2 != null && i6 > ((Number) CollectionsKt.last(listMutableListOf)).intValue()) {
                            listMutableListOf.add(Integer.valueOf(i6));
                        }
                        if (z4) {
                            i4 = 2;
                            c = cCharAt;
                            i = i7;
                            if (StringsKt.startsWith$default(source.getText(), "\\reaction", i6, false, 4, (Object) null) && i6 > ((Number) CollectionsKt.last(listMutableListOf)).intValue()) {
                                listMutableListOf.add(Integer.valueOf(i6));
                            }
                        } else {
                            i = i7;
                            c = cCharAt;
                            i4 = 2;
                        }
                        if (!z4 && !z3 && 13312 <= c && c < 40960 && i < source.getText().length() && !StringsKt.contains$default((CharSequence) "，。；：？！、", source.getText().charAt(i), false, i4, (Object) null)) {
                            listMutableListOf.add(Integer.valueOf(i));
                        }
                        if (!z4 && StringsKt.contains$default((CharSequence) "∫∑∏", c, false, i4, (Object) null) && arrayList3.isEmpty()) {
                            return CollectionsKt.listOf(noteLine);
                        }
                    } else {
                        noteLine = noteLineWrap$row;
                    }
                    z5 = true;
                    if (zContains$default) {
                        listMutableListOf.add(Integer.valueOf(i6));
                    }
                    if (z4) {
                        i4 = 2;
                        c = cCharAt;
                        i = i7;
                        if (StringsKt.startsWith$default(source.getText(), "\\reaction", i6, false, 4, (Object) null)) {
                            listMutableListOf.add(Integer.valueOf(i6));
                        }
                    } else {
                        i = i7;
                        c = cCharAt;
                        i4 = 2;
                    }
                    if (!z4) {
                        listMutableListOf.add(Integer.valueOf(i));
                    }
                    if (!z4) {
                        continue;
                    }
                } else {
                    i = i7;
                    z3 = z2;
                    noteLine = noteLineWrap$row;
                }
                i5++;
                mode2 = mode;
                i6 = i;
                z6 = z3;
                noteLineWrap$row = noteLine;
                z = false;
            }
            z2 = z6;
            if (arrayList3.isEmpty()) {
                i2 = i6 - 1;
                while (i2 >= 0) {
                    i2--;
                }
                i3 = i7;
                while (i3 < source.getText().length()) {
                    i3++;
                }
                orNull = StringsKt.getOrNull(source.getText(), i2);
                Character orNull3 = StringsKt.getOrNull(source.getText(), i3);
                if (mode2 == NoteFormulaMode.Chemistry) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    str = "+=→⇌";
                } else {
                    str = "=<>≤≥≠≈+−-±∓";
                }
                z3 = z2;
                zContains$default = StringsKt.contains$default((CharSequence) str, cCharAt, false, 2, (Object) null);
                if (orNull != null) {
                    noteLine = noteLineWrap$row;
                    if (StringsKt.contains$default((CharSequence) "=<>≤≥≠≈+−-±∓*/", orNull.charValue(), false, 2, (Object) null)) {
                    }
                    if (zContains$default) {
                        listMutableListOf.add(Integer.valueOf(i6));
                    }
                    if (z4) {
                        i4 = 2;
                        c = cCharAt;
                        i = i7;
                        if (StringsKt.startsWith$default(source.getText(), "\\reaction", i6, false, 4, (Object) null)) {
                            listMutableListOf.add(Integer.valueOf(i6));
                        }
                    } else {
                        i = i7;
                        c = cCharAt;
                        i4 = 2;
                    }
                    if (!z4) {
                        listMutableListOf.add(Integer.valueOf(i));
                    }
                    if (!z4) {
                        continue;
                    }
                } else {
                    noteLine = noteLineWrap$row;
                }
                z5 = true;
                if (zContains$default) {
                    listMutableListOf.add(Integer.valueOf(i6));
                }
                if (z4) {
                    i4 = 2;
                    c = cCharAt;
                    i = i7;
                    if (StringsKt.startsWith$default(source.getText(), "\\reaction", i6, false, 4, (Object) null)) {
                        listMutableListOf.add(Integer.valueOf(i6));
                    }
                } else {
                    i = i7;
                    c = cCharAt;
                    i4 = 2;
                }
                if (!z4) {
                    listMutableListOf.add(Integer.valueOf(i));
                }
                if (!z4) {
                    continue;
                }
            } else {
                i = i7;
                z3 = z2;
                noteLine = noteLineWrap$row;
            }
            i5++;
            mode2 = mode;
            i6 = i;
            z6 = z3;
            noteLineWrap$row = noteLine;
            z = false;
        }
        NoteLine noteLine2 = noteLineWrap$row;
        if (!arrayList3.isEmpty()) {
            return CollectionsKt.listOf(noteLine2);
        }
        listMutableListOf.add(Integer.valueOf(source.getText().length()));
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = CollectionsKt.drop(CollectionsKt.sorted(CollectionsKt.distinct(listMutableListOf)), 1).iterator();
        int i8 = 0;
        int i9 = 0;
        while (it2.hasNext()) {
            int iIntValue2 = ((Number) it2.next()).intValue();
            NoteLine noteLineWrap$row2 = wrap$row(source, arrayList2, i9, iIntValue2, arrayList4.isEmpty());
            if (i8 > i9) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    NoteFormula noteFormula2 = this;
                    objM8696constructorimpl2 = Result.m8696constructorimpl(Boolean.valueOf(fits.invoke(noteLineWrap$row2, Integer.valueOf(absolute + arrayList4.size())).booleanValue()));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM8696constructorimpl2 = Result.m8696constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m8702isFailureimpl(objM8696constructorimpl2)) {
                    objM8696constructorimpl2 = false;
                }
                if (!((Boolean) objM8696constructorimpl2).booleanValue()) {
                    arrayList4.add(wrap$row(source, arrayList2, i9, i8, arrayList4.isEmpty()));
                    i9 = i8;
                }
            }
            i8 = iIntValue2;
        }
        if (i8 > i9) {
            arrayList4.add(wrap$row(source, arrayList2, i9, i8, arrayList4.isEmpty()));
        }
        ArrayList arrayListListOf = arrayList4;
        if (arrayListListOf.isEmpty()) {
            arrayListListOf = CollectionsKt.listOf(noteLine2);
        }
        return arrayListListOf;
    }

    private static final NoteLine wrap$row(Source source, List<Integer> list, int i, int i2, boolean z) {
        String strSubstring = source.getText().substring(i, i2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return new NoteLine(strSubstring, z, list.subList(i, i2), ((i < 0 || i >= list.size()) ? 0 : list.get(i)).intValue(), true, source.getError(), false, 64, null);
    }

    public final boolean isFormula(String text, NoteFormulaMode mode) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 1) {
            return false;
        }
        if (i == 2) {
            return NoteChemistry.INSTANCE.normalize(text).getFound();
        }
        if (!GridFormula.INSTANCE.contains(text)) {
            String str = text;
            for (int i2 = 0; i2 < str.length(); i2++) {
                if (!StringsKt.contains$default((CharSequence) "=√∫∑⁰¹²³⁴⁵⁶⁷⁸⁹₀₁₂₃₄₅₆₇₈₉", str.charAt(i2), false, 2, (Object) null)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Source source(String text, NoteFormulaMode mode) {
        T t;
        T list;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(mode, "mode");
        NoteChemistry.Result resultNormalize = mode == NoteFormulaMode.Chemistry ? NoteChemistry.INSTANCE.normalize(text) : null;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (resultNormalize != null) {
            String text2 = resultNormalize.getText();
            t = text2;
            if (text2 == null) {
                t = text;
            }
        } else {
            t = text;
        }
        objectRef.element = t;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (resultNormalize != null) {
            List<Integer> offsets = resultNormalize.getOffsets();
            list = offsets;
            if (offsets == null) {
                list = CollectionsKt.toList(StringsKt.getIndices(text));
            }
        } else {
            list = CollectionsKt.toList(StringsKt.getIndices(text));
        }
        objectRef2.element = list;
        if (resultNormalize != null) {
            source$replace(objectRef, objectRef2, new Regex("催化剂|点燃|加热|通电|高温|高压|光照"), new Function1() { // from class: com.example.xie.workbench.writing.NoteFormula$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NoteFormula.source$lambda$12((MatchResult) obj);
                }
            });
            return new Source((String) objectRef.element, (List) objectRef2.element, resultNormalize.getError());
        }
        source$replace(objectRef, objectRef2, new Regex("([A-Za-z0-9)])([\\^_])([A-Za-z0-9]+)"), new Function1() { // from class: com.example.xie.workbench.writing.NoteFormula$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NoteFormula.source$lambda$13((MatchResult) obj);
            }
        });
        source$replace(objectRef, objectRef2, new Regex("√\\(([^()]*)\\)"), new Function1() { // from class: com.example.xie.workbench.writing.NoteFormula$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NoteFormula.source$lambda$14((MatchResult) obj);
            }
        });
        source$replace(objectRef, objectRef2, new Regex("√([A-Za-z0-9]+)"), new Function1() { // from class: com.example.xie.workbench.writing.NoteFormula$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NoteFormula.source$lambda$15((MatchResult) obj);
            }
        });
        source$replace(objectRef, objectRef2, new Regex("(?<![\\\\\\p{L}\\p{N}_])([A-Za-z0-9]+)/([A-Za-z0-9]+)(?![\\p{L}\\p{N}_])"), new Function1() { // from class: com.example.xie.workbench.writing.NoteFormula$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NoteFormula.source$lambda$16((MatchResult) obj);
            }
        });
        return new Source((String) objectRef.element, (List) objectRef2.element, null, 4, null);
    }

    /* JADX WARN: Type inference failed for: r3v15, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v8, types: [T, java.lang.String] */
    private static final void source$replace(Ref.ObjectRef<String> objectRef, Ref.ObjectRef<List<Integer>> objectRef2, Regex regex, Function1<? super MatchResult, String> function1) {
        for (MatchResult matchResult : CollectionsKt.asReversed(SequencesKt.toList(Regex.findAll$default(regex, objectRef.element, 0, 2, null)))) {
            String strInvoke = function1.invoke(matchResult);
            int first = matchResult.getRange().getFirst();
            int last = matchResult.getRange().getLast() + 1;
            List<Integer> listSubList = objectRef2.element.subList(first, last);
            ArrayList arrayList = new ArrayList();
            String str = strInvoke;
            int i = 0;
            for (int i2 = 0; i2 < str.length(); i2++) {
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) matchResult.getValue(), str.charAt(i2), i, false, 4, (Object) null);
                if (iIndexOf$default >= 0) {
                    arrayList.add(listSubList.get(iIndexOf$default));
                    i = iIndexOf$default + 1;
                } else {
                    int iMin = Math.min(i, CollectionsKt.getLastIndex(listSubList));
                    arrayList.add((iMin < 0 || iMin >= listSubList.size()) ? Integer.valueOf(((Number) CollectionsKt.first((List) listSubList)).intValue()) : listSubList.get(iMin));
                }
            }
            objectRef.element = StringsKt.replaceRange((CharSequence) objectRef.element, first, last, (CharSequence) str).toString();
            objectRef2.element = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.take(objectRef2.element, first), (Iterable) arrayList), (Iterable) CollectionsKt.drop(objectRef2.element, last));
        }
    }

    static final String source$lambda$12(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "\\reaction{" + it.getValue() + "}";
    }

    static final String source$lambda$13(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((Object) it.getGroupValues().get(1)) + ((Object) it.getGroupValues().get(2)) + "{" + ((Object) it.getGroupValues().get(3)) + "}";
    }

    static final String source$lambda$14(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "\\sqrt{" + ((Object) it.getGroupValues().get(1)) + "}";
    }

    static final String source$lambda$15(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "\\sqrt{" + ((Object) it.getGroupValues().get(1)) + "}";
    }

    static final String source$lambda$16(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "\\frac{" + ((Object) it.getGroupValues().get(1)) + "}{" + ((Object) it.getGroupValues().get(2)) + "}";
    }
}
