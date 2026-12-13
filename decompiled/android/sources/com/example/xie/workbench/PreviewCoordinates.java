package com.example.xie.workbench;

import com.example.xie.workbench.machine.CoordinateConfig;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PreviewCoordinates.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\b\u0081\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J'\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\n¨\u0006 "}, m444d2 = {"Lcom/example/xie/workbench/PreviewCoordinates;", "", "origin", "", "xAxis", "Lcom/example/xie/workbench/PreviewAxis;", "yAxis", "<init>", "(Ljava/lang/String;Lcom/example/xie/workbench/PreviewAxis;Lcom/example/xie/workbench/PreviewAxis;)V", "getOrigin", "()Ljava/lang/String;", "getXAxis", "()Lcom/example/xie/workbench/PreviewAxis;", "getYAxis", "right", "", "getRight", "()Z", "bottom", "getBottom", "description", "getDescription", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class PreviewCoordinates {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String origin;
    private final PreviewAxis xAxis;
    private final PreviewAxis yAxis;

    public static /* synthetic */ PreviewCoordinates copy$default(PreviewCoordinates previewCoordinates, String str, PreviewAxis previewAxis, PreviewAxis previewAxis2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = previewCoordinates.origin;
        }
        if ((i & 2) != 0) {
            previewAxis = previewCoordinates.xAxis;
        }
        if ((i & 4) != 0) {
            previewAxis2 = previewCoordinates.yAxis;
        }
        return previewCoordinates.copy(str, previewAxis, previewAxis2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PreviewAxis getXAxis() {
        return this.xAxis;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PreviewAxis getYAxis() {
        return this.yAxis;
    }

    public final PreviewCoordinates copy(String origin, PreviewAxis xAxis, PreviewAxis yAxis) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(xAxis, "xAxis");
        Intrinsics.checkNotNullParameter(yAxis, "yAxis");
        return new PreviewCoordinates(origin, xAxis, yAxis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreviewCoordinates)) {
            return false;
        }
        PreviewCoordinates previewCoordinates = (PreviewCoordinates) other;
        return Intrinsics.areEqual(this.origin, previewCoordinates.origin) && Intrinsics.areEqual(this.xAxis, previewCoordinates.xAxis) && Intrinsics.areEqual(this.yAxis, previewCoordinates.yAxis);
    }

    public int hashCode() {
        return (((this.origin.hashCode() * 31) + this.xAxis.hashCode()) * 31) + this.yAxis.hashCode();
    }

    public String toString() {
        return "PreviewCoordinates(origin=" + this.origin + ", xAxis=" + this.xAxis + ", yAxis=" + this.yAxis + ")";
    }

    public PreviewCoordinates(String origin, PreviewAxis xAxis, PreviewAxis yAxis) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(xAxis, "xAxis");
        Intrinsics.checkNotNullParameter(yAxis, "yAxis");
        this.origin = origin;
        this.xAxis = xAxis;
        this.yAxis = yAxis;
    }

    public final String getOrigin() {
        return this.origin;
    }

    public final PreviewAxis getXAxis() {
        return this.xAxis;
    }

    public final PreviewAxis getYAxis() {
        return this.yAxis;
    }

    public final boolean getRight() {
        return CollectionsKt.listOf((Object[]) new String[]{"右上", "右下"}).contains(this.origin);
    }

    public final boolean getBottom() {
        return CollectionsKt.listOf((Object[]) new String[]{"左下", "右下"}).contains(this.origin);
    }

    public final String getDescription() {
        return "笔的起点：" + this.origin + "，X正方向：" + this.xAxis.getLabel() + "，Y正方向：" + this.yAxis.getLabel();
    }

    /* JADX INFO: compiled from: PreviewCoordinates.kt */
    @Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u0007¨\u0006\u000b"}, m444d2 = {"Lcom/example/xie/workbench/PreviewCoordinates$Companion;", "", "<init>", "()V", "fromSettings", "Lcom/example/xie/workbench/PreviewCoordinates;", "values", "", "", "toggles", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PreviewCoordinates fromSettings(Map<String, String> values, Map<String, Boolean> toggles) {
            Intrinsics.checkNotNullParameter(values, "values");
            Intrinsics.checkNotNullParameter(toggles, "toggles");
            CoordinateConfig coordinateConfigFrom = CoordinateConfig.INSTANCE.from(values, toggles);
            Pair<Float, Float> pairXDirection = coordinateConfigFrom.xDirection();
            Pair<Float, Float> pairYDirection = coordinateConfigFrom.yDirection();
            return new PreviewCoordinates(coordinateConfigFrom.getOrigin(), new PreviewAxis(pairXDirection.getFirst().floatValue(), pairXDirection.getSecond().floatValue()), new PreviewAxis(pairYDirection.getFirst().floatValue(), pairYDirection.getSecond().floatValue()));
        }
    }
}
