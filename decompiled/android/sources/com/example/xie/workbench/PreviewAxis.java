package com.example.xie.workbench;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import kotlin.Metadata;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: compiled from: PreviewCoordinates.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, m444d2 = {"Lcom/example/xie/workbench/PreviewAxis;", "", "x", "", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "<init>", "(FF)V", "getX", "()F", "getY", AnnotatedPrivateKey.LABEL, "", "getLabel", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class PreviewAxis {
    public static final int $stable = 0;
    private final float x;
    private final float y;

    public static /* synthetic */ PreviewAxis copy$default(PreviewAxis previewAxis, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = previewAxis.x;
        }
        if ((i & 2) != 0) {
            f2 = previewAxis.y;
        }
        return previewAxis.copy(f, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getY() {
        return this.y;
    }

    public final PreviewAxis copy(float x, float y) {
        return new PreviewAxis(x, y);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreviewAxis)) {
            return false;
        }
        PreviewAxis previewAxis = (PreviewAxis) other;
        return Float.compare(this.x, previewAxis.x) == 0 && Float.compare(this.y, previewAxis.y) == 0;
    }

    public int hashCode() {
        return (Float.hashCode(this.x) * 31) + Float.hashCode(this.y);
    }

    public String toString() {
        return "PreviewAxis(x=" + this.x + ", y=" + this.y + ")";
    }

    public PreviewAxis(float f, float f2) {
        this.x = f;
        this.y = f2;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final String getLabel() {
        float f = this.x;
        if (f > 0.0f) {
            return "向右";
        }
        if (f < 0.0f) {
            return "向左";
        }
        return this.y > 0.0f ? "向下" : "向上";
    }
}
