package com.example.xie.workbench.writing;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;

/* compiled from: NoteFormula.kt */
@Metadata(m443d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JL\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000fJ\u0016\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\u0015"}, m444d2 = {"Lcom/example/xie/workbench/writing/NoteFormula;", "", "<init>", "()V", "wrap", "", "Lcom/example/xie/workbench/writing/NoteLine;", TextBundle.TEXT_ENTRY, "", "sources", "", "mode", "Lcom/example/xie/workbench/writing/NoteFormulaMode;", "absolute", "fits", "Lkotlin/Function2;", "", "isFormula", "source", "Lcom/example/xie/workbench/writing/NoteFormula$Source;", "Source", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class NoteFormula {
    public static final int $stable = 0;
    public static final NoteFormula INSTANCE = new NoteFormula();

    /* compiled from: NoteFormula.kt */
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

    /* compiled from: NoteFormula.kt */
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

        /* renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final List<Integer> component2() {
            return this.offsets;
        }

        /* renamed from: component3, reason: from getter */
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
            int hashCode = ((this.text.hashCode() * 31) + this.offsets.hashCode()) * 31;
            String str = this.error;
            return hashCode + (str == null ? 0 : str.hashCode());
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

    /* JADX WARN: Removed duplicated region for block: B:109:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0206  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.example.xie.workbench.writing.NoteLine> wrap(java.lang.String r23, java.util.List<java.lang.Integer> r24, com.example.xie.workbench.writing.NoteFormulaMode r25, int r26, kotlin.jvm.functions.Function2<? super com.example.xie.workbench.writing.NoteLine, ? super java.lang.Integer, java.lang.Boolean> r27) {
        /*
            Method dump skipped, instructions count: 870
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.NoteFormula.wrap(java.lang.String, java.util.List, com.example.xie.workbench.writing.NoteFormulaMode, int, kotlin.jvm.functions.Function2):java.util.List");
    }

    private static final NoteLine wrap$row(Source source, List<Integer> list, int i, int i2, boolean z) {
        String substring = source.getText().substring(i, i2);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return new NoteLine(substring, z, list.subList(i, i2), ((i < 0 || i >= list.size()) ? 0 : list.get(i)).intValue(), true, source.getError(), false, 64, null);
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

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        if (r1 == null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0022, code lost:
    
        if (r0 == null) goto L10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.example.xie.workbench.writing.NoteFormula.Source source(java.lang.String r8, com.example.xie.workbench.writing.NoteFormulaMode r9) {
        /*
            r7 = this;
            java.lang.String r7 = "text"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r7)
            java.lang.String r7 = "mode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r7)
            com.example.xie.workbench.writing.NoteFormulaMode r7 = com.example.xie.workbench.writing.NoteFormulaMode.Chemistry
            if (r9 != r7) goto L16
            com.example.xie.workbench.writing.NoteChemistry r7 = com.example.xie.workbench.writing.NoteChemistry.INSTANCE
            com.example.xie.workbench.writing.NoteChemistry$Result r7 = r7.normalize(r8)
            goto L17
        L16:
            r7 = 0
        L17:
            kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
            r9.<init>()
            if (r7 == 0) goto L24
            java.lang.String r0 = r7.getText()
            if (r0 != 0) goto L25
        L24:
            r0 = r8
        L25:
            r9.element = r0
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            if (r7 == 0) goto L34
            java.util.List r1 = r7.getOffsets()
            if (r1 != 0) goto L40
        L34:
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            kotlin.ranges.IntRange r8 = kotlin.text.StringsKt.getIndices(r8)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.List r1 = kotlin.collections.CollectionsKt.toList(r8)
        L40:
            r0.element = r1
            if (r7 == 0) goto L66
            kotlin.text.Regex r8 = new kotlin.text.Regex
            java.lang.String r1 = "催化剂|点燃|加热|通电|高温|高压|光照"
            r8.<init>(r1)
            com.example.xie.workbench.writing.NoteFormula$$ExternalSyntheticLambda0 r1 = new com.example.xie.workbench.writing.NoteFormula$$ExternalSyntheticLambda0
            r1.<init>()
            source$replace(r9, r0, r8, r1)
            com.example.xie.workbench.writing.NoteFormula$Source r8 = new com.example.xie.workbench.writing.NoteFormula$Source
            T r9 = r9.element
            java.lang.String r9 = (java.lang.String) r9
            T r0 = r0.element
            java.util.List r0 = (java.util.List) r0
            java.lang.String r7 = r7.getError()
            r8.<init>(r9, r0, r7)
            return r8
        L66:
            kotlin.text.Regex r7 = new kotlin.text.Regex
            java.lang.String r8 = "([A-Za-z0-9)])([\\^_])([A-Za-z0-9]+)"
            r7.<init>(r8)
            com.example.xie.workbench.writing.NoteFormula$$ExternalSyntheticLambda1 r8 = new com.example.xie.workbench.writing.NoteFormula$$ExternalSyntheticLambda1
            r8.<init>()
            source$replace(r9, r0, r7, r8)
            kotlin.text.Regex r7 = new kotlin.text.Regex
            java.lang.String r8 = "√\\(([^()]*)\\)"
            r7.<init>(r8)
            com.example.xie.workbench.writing.NoteFormula$$ExternalSyntheticLambda2 r8 = new com.example.xie.workbench.writing.NoteFormula$$ExternalSyntheticLambda2
            r8.<init>()
            source$replace(r9, r0, r7, r8)
            kotlin.text.Regex r7 = new kotlin.text.Regex
            java.lang.String r8 = "√([A-Za-z0-9]+)"
            r7.<init>(r8)
            com.example.xie.workbench.writing.NoteFormula$$ExternalSyntheticLambda3 r8 = new com.example.xie.workbench.writing.NoteFormula$$ExternalSyntheticLambda3
            r8.<init>()
            source$replace(r9, r0, r7, r8)
            kotlin.text.Regex r7 = new kotlin.text.Regex
            java.lang.String r8 = "(?<![\\\\\\p{L}\\p{N}_])([A-Za-z0-9]+)/([A-Za-z0-9]+)(?![\\p{L}\\p{N}_])"
            r7.<init>(r8)
            com.example.xie.workbench.writing.NoteFormula$$ExternalSyntheticLambda4 r8 = new com.example.xie.workbench.writing.NoteFormula$$ExternalSyntheticLambda4
            r8.<init>()
            source$replace(r9, r0, r7, r8)
            com.example.xie.workbench.writing.NoteFormula$Source r1 = new com.example.xie.workbench.writing.NoteFormula$Source
            T r7 = r9.element
            r2 = r7
            java.lang.String r2 = (java.lang.String) r2
            T r7 = r0.element
            r3 = r7
            java.util.List r3 = (java.util.List) r3
            r5 = 4
            r6 = 0
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.NoteFormula.source(java.lang.String, com.example.xie.workbench.writing.NoteFormulaMode):com.example.xie.workbench.writing.NoteFormula$Source");
    }

    /* JADX WARN: Type inference failed for: r3v15, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v8, types: [T, java.lang.String] */
    private static final void source$replace(Ref.ObjectRef<String> objectRef, Ref.ObjectRef<List<Integer>> objectRef2, Regex regex, Function1<? super MatchResult, String> function1) {
        for (MatchResult matchResult : CollectionsKt.asReversed(SequencesKt.toList(Regex.findAll$default(regex, objectRef.element, 0, 2, null)))) {
            String invoke = function1.invoke(matchResult);
            int first = matchResult.getRange().getFirst();
            int last = matchResult.getRange().getLast() + 1;
            List<Integer> subList = objectRef2.element.subList(first, last);
            ArrayList arrayList = new ArrayList();
            String str = invoke;
            int i = 0;
            for (int i2 = 0; i2 < str.length(); i2++) {
                int indexOf$default = StringsKt.indexOf$default((CharSequence) matchResult.getValue(), str.charAt(i2), i, false, 4, (Object) null);
                if (indexOf$default >= 0) {
                    arrayList.add(subList.get(indexOf$default));
                    i = indexOf$default + 1;
                } else {
                    int min = Math.min(i, CollectionsKt.getLastIndex(subList));
                    arrayList.add((min < 0 || min >= subList.size()) ? Integer.valueOf(((Number) CollectionsKt.first((List) subList)).intValue()) : subList.get(min));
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
