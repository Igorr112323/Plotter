package com.example.xie.workbench.writing;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PathDocument.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00032\u0006\u0010'\u001a\u00020\tJ\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010-\u001a\u00020\fHÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003J\t\u00100\u001a\u00020\fHÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0085\u0001\u00103\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\tHÖ\u0001J\t\u00108\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00069"}, m444d2 = {"Lcom/example/xie/workbench/writing/PathDocument;", "", "pages", "", "Lcom/example/xie/workbench/writing/WritingPage;", "missingCharacters", "", "fontHash", "seed", "", "warnings", "paperWidthMm", "", "paperHeightMm", "viewportLeftMm", "viewportTopMm", "sourceTextSha256", "normalizedOutputOffset", "Lcom/example/xie/workbench/writing/PenPoint;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;FFFFLjava/lang/String;Lcom/example/xie/workbench/writing/PenPoint;)V", "getPages", "()Ljava/util/List;", "getMissingCharacters", "()Ljava/lang/String;", "getFontHash", "getSeed", "()I", "getWarnings", "getPaperWidthMm", "()F", "getPaperHeightMm", "getViewportLeftMm", "getViewportTopMm", "getSourceTextSha256", "getNormalizedOutputOffset", "()Lcom/example/xie/workbench/writing/PenPoint;", "outputPage", "Lcom/example/xie/workbench/writing/PenStroke;", "index", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class PathDocument {
    public static final int $stable = 8;
    private final String fontHash;
    private final String missingCharacters;
    private final PenPoint normalizedOutputOffset;
    private final List<WritingPage> pages;
    private final float paperHeightMm;
    private final float paperWidthMm;
    private final int seed;
    private final String sourceTextSha256;
    private final float viewportLeftMm;
    private final float viewportTopMm;
    private final List<String> warnings;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PathDocument copy$default(PathDocument pathDocument, List list, String str, String str2, int i, List list2, float f, float f2, float f3, float f4, String str3, PenPoint penPoint, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = pathDocument.pages;
        }
        if ((i2 & 2) != 0) {
            str = pathDocument.missingCharacters;
        }
        if ((i2 & 4) != 0) {
            str2 = pathDocument.fontHash;
        }
        if ((i2 & 8) != 0) {
            i = pathDocument.seed;
        }
        if ((i2 & 16) != 0) {
            list2 = pathDocument.warnings;
        }
        if ((i2 & 32) != 0) {
            f = pathDocument.paperWidthMm;
        }
        if ((i2 & 64) != 0) {
            f2 = pathDocument.paperHeightMm;
        }
        if ((i2 & 128) != 0) {
            f3 = pathDocument.viewportLeftMm;
        }
        if ((i2 & 256) != 0) {
            f4 = pathDocument.viewportTopMm;
        }
        if ((i2 & 512) != 0) {
            str3 = pathDocument.sourceTextSha256;
        }
        if ((i2 & 1024) != 0) {
            penPoint = pathDocument.normalizedOutputOffset;
        }
        String str4 = str3;
        PenPoint penPoint2 = penPoint;
        float f5 = f3;
        float f6 = f4;
        float f7 = f;
        float f8 = f2;
        List list3 = list2;
        String str5 = str2;
        return pathDocument.copy(list, str, str5, i, list3, f7, f8, f5, f6, str4, penPoint2);
    }

    public final List<WritingPage> component1() {
        return this.pages;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSourceTextSha256() {
        return this.sourceTextSha256;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final PenPoint getNormalizedOutputOffset() {
        return this.normalizedOutputOffset;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMissingCharacters() {
        return this.missingCharacters;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFontHash() {
        return this.fontHash;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSeed() {
        return this.seed;
    }

    public final List<String> component5() {
        return this.warnings;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getPaperWidthMm() {
        return this.paperWidthMm;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getPaperHeightMm() {
        return this.paperHeightMm;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getViewportLeftMm() {
        return this.viewportLeftMm;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final float getViewportTopMm() {
        return this.viewportTopMm;
    }

    public final PathDocument copy(List<WritingPage> pages, String missingCharacters, String fontHash, int seed, List<String> warnings, float paperWidthMm, float paperHeightMm, float viewportLeftMm, float viewportTopMm, String sourceTextSha256, PenPoint normalizedOutputOffset) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(missingCharacters, "missingCharacters");
        Intrinsics.checkNotNullParameter(fontHash, "fontHash");
        Intrinsics.checkNotNullParameter(warnings, "warnings");
        Intrinsics.checkNotNullParameter(sourceTextSha256, "sourceTextSha256");
        return new PathDocument(pages, missingCharacters, fontHash, seed, warnings, paperWidthMm, paperHeightMm, viewportLeftMm, viewportTopMm, sourceTextSha256, normalizedOutputOffset);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PathDocument)) {
            return false;
        }
        PathDocument pathDocument = (PathDocument) other;
        return Intrinsics.areEqual(this.pages, pathDocument.pages) && Intrinsics.areEqual(this.missingCharacters, pathDocument.missingCharacters) && Intrinsics.areEqual(this.fontHash, pathDocument.fontHash) && this.seed == pathDocument.seed && Intrinsics.areEqual(this.warnings, pathDocument.warnings) && Float.compare(this.paperWidthMm, pathDocument.paperWidthMm) == 0 && Float.compare(this.paperHeightMm, pathDocument.paperHeightMm) == 0 && Float.compare(this.viewportLeftMm, pathDocument.viewportLeftMm) == 0 && Float.compare(this.viewportTopMm, pathDocument.viewportTopMm) == 0 && Intrinsics.areEqual(this.sourceTextSha256, pathDocument.sourceTextSha256) && Intrinsics.areEqual(this.normalizedOutputOffset, pathDocument.normalizedOutputOffset);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.pages.hashCode() * 31) + this.missingCharacters.hashCode()) * 31) + this.fontHash.hashCode()) * 31) + Integer.hashCode(this.seed)) * 31) + this.warnings.hashCode()) * 31) + Float.hashCode(this.paperWidthMm)) * 31) + Float.hashCode(this.paperHeightMm)) * 31) + Float.hashCode(this.viewportLeftMm)) * 31) + Float.hashCode(this.viewportTopMm)) * 31) + this.sourceTextSha256.hashCode()) * 31;
        PenPoint penPoint = this.normalizedOutputOffset;
        return iHashCode + (penPoint == null ? 0 : penPoint.hashCode());
    }

    public String toString() {
        return "PathDocument(pages=" + this.pages + ", missingCharacters=" + this.missingCharacters + ", fontHash=" + this.fontHash + ", seed=" + this.seed + ", warnings=" + this.warnings + ", paperWidthMm=" + this.paperWidthMm + ", paperHeightMm=" + this.paperHeightMm + ", viewportLeftMm=" + this.viewportLeftMm + ", viewportTopMm=" + this.viewportTopMm + ", sourceTextSha256=" + this.sourceTextSha256 + ", normalizedOutputOffset=" + this.normalizedOutputOffset + ")";
    }

    public PathDocument(List<WritingPage> pages, String missingCharacters, String fontHash, int i, List<String> warnings, float f, float f2, float f3, float f4, String sourceTextSha256, PenPoint penPoint) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(missingCharacters, "missingCharacters");
        Intrinsics.checkNotNullParameter(fontHash, "fontHash");
        Intrinsics.checkNotNullParameter(warnings, "warnings");
        Intrinsics.checkNotNullParameter(sourceTextSha256, "sourceTextSha256");
        this.pages = pages;
        this.missingCharacters = missingCharacters;
        this.fontHash = fontHash;
        this.seed = i;
        this.warnings = warnings;
        this.paperWidthMm = f;
        this.paperHeightMm = f2;
        this.viewportLeftMm = f3;
        this.viewportTopMm = f4;
        this.sourceTextSha256 = sourceTextSha256;
        this.normalizedOutputOffset = penPoint;
    }

    public final String getMissingCharacters() {
        return this.missingCharacters;
    }

    public final List<WritingPage> getPages() {
        return this.pages;
    }

    public /* synthetic */ PathDocument(List list, String str, String str2, int i, List list2, float f, float f2, float f3, float f4, String str3, PenPoint penPoint, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, str2, i, (i2 & 16) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 32) != 0 ? 0.0f : f, (i2 & 64) != 0 ? 0.0f : f2, (i2 & 128) != 0 ? 0.0f : f3, (i2 & 256) != 0 ? 0.0f : f4, (i2 & 512) != 0 ? "" : str3, (i2 & 1024) != 0 ? null : penPoint);
    }

    public final String getFontHash() {
        return this.fontHash;
    }

    public final int getSeed() {
        return this.seed;
    }

    public final List<String> getWarnings() {
        return this.warnings;
    }

    public final float getPaperHeightMm() {
        return this.paperHeightMm;
    }

    public final float getPaperWidthMm() {
        return this.paperWidthMm;
    }

    public final float getViewportLeftMm() {
        return this.viewportLeftMm;
    }

    public final float getViewportTopMm() {
        return this.viewportTopMm;
    }

    public final String getSourceTextSha256() {
        return this.sourceTextSha256;
    }

    public final PenPoint getNormalizedOutputOffset() {
        return this.normalizedOutputOffset;
    }

    public final List<PenStroke> outputPage(int index) {
        String validationError = this.pages.get(index).getValidationError();
        List<WritingPage> list = this.pages;
        if (validationError != null) {
            String validationError2 = list.get(index).getValidationError();
            if (validationError2 == null) {
                validationError2 = "";
            }
            throw new IllegalStateException(validationError2.toString());
        }
        return list.get(index).getStrokes();
    }
}
