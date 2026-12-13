package com.example.xie.workbench.writing;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GridFormatting.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J7\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m444d2 = {"Lcom/example/xie/workbench/writing/GridFormatting;", "", "textSizes", "", "Lcom/example/xie/workbench/writing/TextSizeOverride;", "alignments", "Lcom/example/xie/workbench/writing/GridAlignment;", "defaultAlignment", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/example/xie/workbench/writing/GridAlignment;)V", "getTextSizes", "()Ljava/util/List;", "getAlignments", "getDefaultAlignment", "()Lcom/example/xie/workbench/writing/GridAlignment;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class GridFormatting {
    public static final int $stable = 8;
    private final List<GridAlignment> alignments;
    private final GridAlignment defaultAlignment;
    private final List<TextSizeOverride> textSizes;

    public GridFormatting() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GridFormatting copy$default(GridFormatting gridFormatting, List list, List list2, GridAlignment gridAlignment, int i, Object obj) {
        if ((i & 1) != 0) {
            list = gridFormatting.textSizes;
        }
        if ((i & 2) != 0) {
            list2 = gridFormatting.alignments;
        }
        if ((i & 4) != 0) {
            gridAlignment = gridFormatting.defaultAlignment;
        }
        return gridFormatting.copy(list, list2, gridAlignment);
    }

    public final List<TextSizeOverride> component1() {
        return this.textSizes;
    }

    public final List<GridAlignment> component2() {
        return this.alignments;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GridAlignment getDefaultAlignment() {
        return this.defaultAlignment;
    }

    public final GridFormatting copy(List<TextSizeOverride> textSizes, List<? extends GridAlignment> alignments, GridAlignment defaultAlignment) {
        Intrinsics.checkNotNullParameter(textSizes, "textSizes");
        Intrinsics.checkNotNullParameter(alignments, "alignments");
        return new GridFormatting(textSizes, alignments, defaultAlignment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridFormatting)) {
            return false;
        }
        GridFormatting gridFormatting = (GridFormatting) other;
        return Intrinsics.areEqual(this.textSizes, gridFormatting.textSizes) && Intrinsics.areEqual(this.alignments, gridFormatting.alignments) && this.defaultAlignment == gridFormatting.defaultAlignment;
    }

    public int hashCode() {
        int iHashCode = ((this.textSizes.hashCode() * 31) + this.alignments.hashCode()) * 31;
        GridAlignment gridAlignment = this.defaultAlignment;
        return iHashCode + (gridAlignment == null ? 0 : gridAlignment.hashCode());
    }

    public String toString() {
        return "GridFormatting(textSizes=" + this.textSizes + ", alignments=" + this.alignments + ", defaultAlignment=" + this.defaultAlignment + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GridFormatting(List<TextSizeOverride> textSizes, List<? extends GridAlignment> alignments, GridAlignment gridAlignment) {
        Intrinsics.checkNotNullParameter(textSizes, "textSizes");
        Intrinsics.checkNotNullParameter(alignments, "alignments");
        this.textSizes = textSizes;
        this.alignments = alignments;
        this.defaultAlignment = gridAlignment;
    }

    public /* synthetic */ GridFormatting(List list, List list2, GridAlignment gridAlignment, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? null : gridAlignment);
    }

    public final List<TextSizeOverride> getTextSizes() {
        return this.textSizes;
    }

    public final List<GridAlignment> getAlignments() {
        return this.alignments;
    }

    public final GridAlignment getDefaultAlignment() {
        return this.defaultAlignment;
    }
}
