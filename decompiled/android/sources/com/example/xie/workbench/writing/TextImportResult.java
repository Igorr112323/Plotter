package com.example.xie.workbench.writing;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: FormulaImport.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\r\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/writing/TextImportResult;", "", TextBundle.TEXT_ENTRY, "", "reviews", "", "Lcom/example/xie/workbench/writing/FormulaReview;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getText", "()Ljava/lang/String;", "getReviews", "()Ljava/util/List;", "corrected", "values", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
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

    /* JADX INFO: renamed from: component1, reason: from getter */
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

    /* JADX WARN: Code duplicated, block: B:19:0x0057  */
    public final String corrected(List<String> values) {
        String recognized;
        Intrinsics.checkNotNullParameter(values, "values");
        String str = this.text;
        int i = 0;
        int i2 = 0;
        for (Object obj : this.reviews) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            FormulaReview formulaReview = (FormulaReview) obj;
            String str2 = str;
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, formulaReview.getRecognized(), i2, false, 4, (Object) null);
            if (iIndexOf$default >= 0) {
                String str3 = (String) CollectionsKt.getOrNull(values, i);
                if (str3 == null || (recognized = StringsKt.trim((CharSequence) str3).toString()) == null) {
                    recognized = formulaReview.getRecognized();
                } else {
                    if (recognized.length() <= 0) {
                        recognized = null;
                    }
                    if (recognized == null) {
                        recognized = formulaReview.getRecognized();
                    }
                }
                String string = StringsKt.replaceRange((CharSequence) str2, iIndexOf$default, formulaReview.getRecognized().length() + iIndexOf$default, (CharSequence) recognized).toString();
                int length = iIndexOf$default + recognized.length();
                str = string;
                i2 = length;
            }
            i = i3;
        }
        if (str.length() <= 20000) {
            return str;
        }
        throw new IllegalArgumentException("内容超过20000字，请拆分导入".toString());
    }
}
