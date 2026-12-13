package com.example.xie.workbench.fondant;

import com.example.xie.workbench.writing.PenStroke;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FondantWorkspace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\tHÖ\u0001J\t\u0010!\u001a\u00020\u000bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, m444d2 = {"Lcom/example/xie/workbench/fondant/FondantRecognition;", "", "strokes", "", "Lcom/example/xie/workbench/writing/PenStroke;", "width", "", "height", "effectiveThreshold", "", "geometryHash", "", "<init>", "(Ljava/util/List;FFILjava/lang/String;)V", "getStrokes", "()Ljava/util/List;", "getWidth", "()F", "getHeight", "getEffectiveThreshold", "()I", "getGeometryHash", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class FondantRecognition {
    public static final int $stable = 8;
    private final int effectiveThreshold;
    private final String geometryHash;
    private final float height;
    private final List<PenStroke> strokes;
    private final float width;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FondantRecognition copy$default(FondantRecognition fondantRecognition, List list, float f, float f2, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = fondantRecognition.strokes;
        }
        if ((i2 & 2) != 0) {
            f = fondantRecognition.width;
        }
        if ((i2 & 4) != 0) {
            f2 = fondantRecognition.height;
        }
        if ((i2 & 8) != 0) {
            i = fondantRecognition.effectiveThreshold;
        }
        if ((i2 & 16) != 0) {
            str = fondantRecognition.geometryHash;
        }
        String str2 = str;
        float f3 = f2;
        return fondantRecognition.copy(list, f, f3, i, str2);
    }

    public final List<PenStroke> component1() {
        return this.strokes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getEffectiveThreshold() {
        return this.effectiveThreshold;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGeometryHash() {
        return this.geometryHash;
    }

    public final FondantRecognition copy(List<PenStroke> strokes, float width, float height, int effectiveThreshold, String geometryHash) {
        Intrinsics.checkNotNullParameter(strokes, "strokes");
        Intrinsics.checkNotNullParameter(geometryHash, "geometryHash");
        return new FondantRecognition(strokes, width, height, effectiveThreshold, geometryHash);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FondantRecognition)) {
            return false;
        }
        FondantRecognition fondantRecognition = (FondantRecognition) other;
        return Intrinsics.areEqual(this.strokes, fondantRecognition.strokes) && Float.compare(this.width, fondantRecognition.width) == 0 && Float.compare(this.height, fondantRecognition.height) == 0 && this.effectiveThreshold == fondantRecognition.effectiveThreshold && Intrinsics.areEqual(this.geometryHash, fondantRecognition.geometryHash);
    }

    public int hashCode() {
        return (((((((this.strokes.hashCode() * 31) + Float.hashCode(this.width)) * 31) + Float.hashCode(this.height)) * 31) + Integer.hashCode(this.effectiveThreshold)) * 31) + this.geometryHash.hashCode();
    }

    public String toString() {
        return "FondantRecognition(strokes=" + this.strokes + ", width=" + this.width + ", height=" + this.height + ", effectiveThreshold=" + this.effectiveThreshold + ", geometryHash=" + this.geometryHash + ")";
    }

    public FondantRecognition(List<PenStroke> strokes, float f, float f2, int i, String geometryHash) {
        Intrinsics.checkNotNullParameter(strokes, "strokes");
        Intrinsics.checkNotNullParameter(geometryHash, "geometryHash");
        this.strokes = strokes;
        this.width = f;
        this.height = f2;
        this.effectiveThreshold = i;
        this.geometryHash = geometryHash;
    }

    public final int getEffectiveThreshold() {
        return this.effectiveThreshold;
    }

    public final String getGeometryHash() {
        return this.geometryHash;
    }

    public final float getHeight() {
        return this.height;
    }

    public final List<PenStroke> getStrokes() {
        return this.strokes;
    }

    public final float getWidth() {
        return this.width;
    }
}
