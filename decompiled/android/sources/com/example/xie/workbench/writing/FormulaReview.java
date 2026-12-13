package com.example.xie.workbench.writing;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FormulaImport.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m444d2 = {"Lcom/example/xie/workbench/writing/FormulaReview;", "", "original", "", "recognized", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOriginal", "()Ljava/lang/String;", "getRecognized", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class FormulaReview {
    public static final int $stable = 0;
    private final String original;
    private final String recognized;

    public static /* synthetic */ FormulaReview copy$default(FormulaReview formulaReview, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = formulaReview.original;
        }
        if ((i & 2) != 0) {
            str2 = formulaReview.recognized;
        }
        return formulaReview.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOriginal() {
        return this.original;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRecognized() {
        return this.recognized;
    }

    public final FormulaReview copy(String original, String recognized) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(recognized, "recognized");
        return new FormulaReview(original, recognized);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormulaReview)) {
            return false;
        }
        FormulaReview formulaReview = (FormulaReview) other;
        return Intrinsics.areEqual(this.original, formulaReview.original) && Intrinsics.areEqual(this.recognized, formulaReview.recognized);
    }

    public int hashCode() {
        return (this.original.hashCode() * 31) + this.recognized.hashCode();
    }

    public String toString() {
        return "FormulaReview(original=" + this.original + ", recognized=" + this.recognized + ")";
    }

    public FormulaReview(String original, String recognized) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(recognized, "recognized");
        this.original = original;
        this.recognized = recognized;
    }

    public final String getOriginal() {
        return this.original;
    }

    public final String getRecognized() {
        return this.recognized;
    }
}
