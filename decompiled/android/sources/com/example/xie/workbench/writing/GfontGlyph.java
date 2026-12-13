package com.example.xie.workbench.writing;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GfontReader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003JA\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, m444d2 = {"Lcom/example/xie/workbench/writing/GfontGlyph;", "", "points", "", "Lcom/example/xie/workbench/writing/PenPoint;", "types", "", "entryTangent", "exitTangent", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/example/xie/workbench/writing/PenPoint;Lcom/example/xie/workbench/writing/PenPoint;)V", "getPoints", "()Ljava/util/List;", "getTypes", "getEntryTangent", "()Lcom/example/xie/workbench/writing/PenPoint;", "getExitTangent", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class GfontGlyph {
    public static final int $stable = 8;
    private final PenPoint entryTangent;
    private final PenPoint exitTangent;
    private final List<PenPoint> points;
    private final List<Integer> types;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GfontGlyph copy$default(GfontGlyph gfontGlyph, List list, List list2, PenPoint penPoint, PenPoint penPoint2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = gfontGlyph.points;
        }
        if ((i & 2) != 0) {
            list2 = gfontGlyph.types;
        }
        if ((i & 4) != 0) {
            penPoint = gfontGlyph.entryTangent;
        }
        if ((i & 8) != 0) {
            penPoint2 = gfontGlyph.exitTangent;
        }
        return gfontGlyph.copy(list, list2, penPoint, penPoint2);
    }

    public final List<PenPoint> component1() {
        return this.points;
    }

    public final List<Integer> component2() {
        return this.types;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PenPoint getEntryTangent() {
        return this.entryTangent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PenPoint getExitTangent() {
        return this.exitTangent;
    }

    public final GfontGlyph copy(List<PenPoint> points, List<Integer> types, PenPoint entryTangent, PenPoint exitTangent) {
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(types, "types");
        return new GfontGlyph(points, types, entryTangent, exitTangent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GfontGlyph)) {
            return false;
        }
        GfontGlyph gfontGlyph = (GfontGlyph) other;
        return Intrinsics.areEqual(this.points, gfontGlyph.points) && Intrinsics.areEqual(this.types, gfontGlyph.types) && Intrinsics.areEqual(this.entryTangent, gfontGlyph.entryTangent) && Intrinsics.areEqual(this.exitTangent, gfontGlyph.exitTangent);
    }

    public int hashCode() {
        int iHashCode = ((this.points.hashCode() * 31) + this.types.hashCode()) * 31;
        PenPoint penPoint = this.entryTangent;
        int iHashCode2 = (iHashCode + (penPoint == null ? 0 : penPoint.hashCode())) * 31;
        PenPoint penPoint2 = this.exitTangent;
        return iHashCode2 + (penPoint2 != null ? penPoint2.hashCode() : 0);
    }

    public String toString() {
        return "GfontGlyph(points=" + this.points + ", types=" + this.types + ", entryTangent=" + this.entryTangent + ", exitTangent=" + this.exitTangent + ")";
    }

    public GfontGlyph(List<PenPoint> points, List<Integer> types, PenPoint penPoint, PenPoint penPoint2) {
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(types, "types");
        this.points = points;
        this.types = types;
        this.entryTangent = penPoint;
        this.exitTangent = penPoint2;
    }

    public /* synthetic */ GfontGlyph(List list, List list2, PenPoint penPoint, PenPoint penPoint2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, (i & 4) != 0 ? null : penPoint, (i & 8) != 0 ? null : penPoint2);
    }

    public final PenPoint getEntryTangent() {
        return this.entryTangent;
    }

    public final PenPoint getExitTangent() {
        return this.exitTangent;
    }

    public final List<PenPoint> getPoints() {
        return this.points;
    }

    public final List<Integer> getTypes() {
        return this.types;
    }
}
