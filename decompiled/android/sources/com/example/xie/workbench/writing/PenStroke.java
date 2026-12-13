package com.example.xie.workbench.writing;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PathDocument.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J>\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, m444d2 = {"Lcom/example/xie/workbench/writing/PenStroke;", "", "points", "", "Lcom/example/xie/workbench/writing/PenPoint;", "color", "Lcom/example/xie/workbench/writing/NotePenColor;", "inkArgb", "", "svipFeatures", "<init>", "(Ljava/util/List;Lcom/example/xie/workbench/writing/NotePenColor;Ljava/lang/Integer;I)V", "getPoints", "()Ljava/util/List;", "getColor", "()Lcom/example/xie/workbench/writing/NotePenColor;", "getInkArgb", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSvipFeatures", "()I", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/List;Lcom/example/xie/workbench/writing/NotePenColor;Ljava/lang/Integer;I)Lcom/example/xie/workbench/writing/PenStroke;", "equals", "", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class PenStroke {
    public static final int $stable = 8;
    private final NotePenColor color;
    private final Integer inkArgb;
    private final List<PenPoint> points;
    private final int svipFeatures;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PenStroke copy$default(PenStroke penStroke, List list, NotePenColor notePenColor, Integer num, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = penStroke.points;
        }
        if ((i2 & 2) != 0) {
            notePenColor = penStroke.color;
        }
        if ((i2 & 4) != 0) {
            num = penStroke.inkArgb;
        }
        if ((i2 & 8) != 0) {
            i = penStroke.svipFeatures;
        }
        return penStroke.copy(list, notePenColor, num, i);
    }

    public final List<PenPoint> component1() {
        return this.points;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NotePenColor getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getInkArgb() {
        return this.inkArgb;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSvipFeatures() {
        return this.svipFeatures;
    }

    public final PenStroke copy(List<PenPoint> points, NotePenColor color, Integer inkArgb, int svipFeatures) {
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(color, "color");
        return new PenStroke(points, color, inkArgb, svipFeatures);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PenStroke)) {
            return false;
        }
        PenStroke penStroke = (PenStroke) other;
        return Intrinsics.areEqual(this.points, penStroke.points) && this.color == penStroke.color && Intrinsics.areEqual(this.inkArgb, penStroke.inkArgb) && this.svipFeatures == penStroke.svipFeatures;
    }

    public int hashCode() {
        int iHashCode = ((this.points.hashCode() * 31) + this.color.hashCode()) * 31;
        Integer num = this.inkArgb;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.svipFeatures);
    }

    public String toString() {
        return "PenStroke(points=" + this.points + ", color=" + this.color + ", inkArgb=" + this.inkArgb + ", svipFeatures=" + this.svipFeatures + ")";
    }

    public PenStroke(List<PenPoint> points, NotePenColor color, Integer num, int i) {
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(color, "color");
        this.points = points;
        this.color = color;
        this.inkArgb = num;
        this.svipFeatures = i;
    }

    public /* synthetic */ PenStroke(List list, NotePenColor notePenColor, Integer num, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? NotePenColor.Black : notePenColor, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? 0 : i);
    }

    public final NotePenColor getColor() {
        return this.color;
    }

    public final Integer getInkArgb() {
        return this.inkArgb;
    }

    public final List<PenPoint> getPoints() {
        return this.points;
    }

    public final int getSvipFeatures() {
        return this.svipFeatures;
    }
}
