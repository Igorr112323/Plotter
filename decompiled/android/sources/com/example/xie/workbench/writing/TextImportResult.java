package com.example.xie.workbench.writing;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.TextBundle;

/* compiled from: FormulaImport.kt */
@Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\r\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/writing/TextImportResult;", "", TextBundle.TEXT_ENTRY, "", "reviews", "", "Lcom/example/xie/workbench/writing/FormulaReview;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getText", "()Ljava/lang/String;", "getReviews", "()Ljava/util/List;", "corrected", "values", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TextImportResult {
    public static final int $stable = 8;
    private final List<FormulaReview> reviews;
    private final String text;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TextImportResult copy$default(TextImportResult textImportResult, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = textImportResult.text;
        }
        if ((i & 2) != 0) {
            list = textImportResult.reviews;
        }
        return textImportResult.copy(str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final List<FormulaReview> component2() {
        return this.reviews;
    }

    public final TextImportResult copy(String text, List<FormulaReview> reviews) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(reviews, "reviews");
        return new TextImportResult(text, reviews);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextImportResult)) {
            return false;
        }
        TextImportResult textImportResult = (TextImportResult) other;
        return Intrinsics.areEqual(this.text, textImportResult.text) && Intrinsics.areEqual(this.reviews, textImportResult.reviews);
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + this.reviews.hashCode();
    }

    public String toString() {
        return "TextImportResult(text=" + this.text + ", reviews=" + this.reviews + ")";
    }

    public TextImportResult(String text, List<FormulaReview> reviews) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(reviews, "reviews");
        this.text = text;
        this.reviews = reviews;
    }

    public /* synthetic */ TextImportResult(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<FormulaReview> getReviews() {
        return this.reviews;
    }

    public final String getText() {
        return this.text;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        if (r0 == null) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String corrected(java.util.List<java.lang.String> r11) {
        /*
            r10 = this;
            java.lang.String r0 = "values"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = r10.text
            java.util.List<com.example.xie.workbench.writing.FormulaReview> r10 = r10.reviews
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
            r1 = 0
            r4 = r1
        L12:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L78
            java.lang.Object r2 = r10.next()
            int r8 = r1 + 1
            if (r1 >= 0) goto L23
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L23:
            r9 = r2
            com.example.xie.workbench.writing.FormulaReview r9 = (com.example.xie.workbench.writing.FormulaReview) r9
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            java.lang.String r3 = r9.getRecognized()
            r6 = 4
            r7 = 0
            r5 = 0
            int r3 = kotlin.text.StringsKt.indexOf$default(r2, r3, r4, r5, r6, r7)
            if (r3 < 0) goto L76
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r11, r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L57
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L57
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L54
            goto L55
        L54:
            r0 = 0
        L55:
            if (r0 != 0) goto L5b
        L57:
            java.lang.String r0 = r9.getRecognized()
        L5b:
            java.lang.String r1 = r9.getRecognized()
            int r1 = r1.length()
            int r1 = r1 + r3
            r4 = r0
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.CharSequence r1 = kotlin.text.StringsKt.replaceRange(r2, r3, r1, r4)
            java.lang.String r1 = r1.toString()
            int r0 = r0.length()
            int r3 = r3 + r0
            r0 = r1
            r4 = r3
        L76:
            r1 = r8
            goto L12
        L78:
            int r10 = r0.length()
            r11 = 20000(0x4e20, float:2.8026E-41)
            if (r10 > r11) goto L81
            return r0
        L81:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "内容超过20000字，请拆分导入"
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.TextImportResult.corrected(java.util.List):java.lang.String");
    }
}
