package com.example.xie.workbench;

import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.Rect;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoteDemoSpotlight.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010\u0014\u001a\u00020\u0015R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, m444d2 = {"Lcom/example/xie/workbench/NoteDemoFocus;", "", "<init>", "()V", "<set-?>", "Landroidx/compose/ui/geometry/Rect;", "viewport", "getViewport", "()Landroidx/compose/ui/geometry/Rect;", "setViewport", "(Landroidx/compose/ui/geometry/Rect;)V", "viewport$delegate", "Landroidx/compose/runtime/MutableState;", "targets", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "Lcom/example/xie/workbench/NoteDemoFocus$Target;", "getTargets", "()Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "regions", "", "padding", "", "Target", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class NoteDemoFocus {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: viewport$delegate, reason: from kotlin metadata */
    private final MutableState viewport = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Rect.INSTANCE.getZero(), null, 2, null);
    private final SnapshotStateMap<Object, Target> targets = SnapshotStateKt.mutableStateMapOf();

    /* JADX INFO: compiled from: NoteDemoSpotlight.kt */
    @Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m444d2 = {"Lcom/example/xie/workbench/NoteDemoFocus$Target;", "", "id", "", "bounds", "Landroidx/compose/ui/geometry/Rect;", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/geometry/Rect;)V", "getId", "()Ljava/lang/String;", "getBounds", "()Landroidx/compose/ui/geometry/Rect;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Target {
        public static final int $stable = 0;
        private final Rect bounds;
        private final String id;

        public static /* synthetic */ Target copy$default(Target target, String str, Rect rect, int i, Object obj) {
            if ((i & 1) != 0) {
                str = target.id;
            }
            if ((i & 2) != 0) {
                rect = target.bounds;
            }
            return target.copy(str, rect);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Rect getBounds() {
            return this.bounds;
        }

        public final Target copy(String id, Rect bounds) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            return new Target(id, bounds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Target)) {
                return false;
            }
            Target target = (Target) other;
            return Intrinsics.areEqual(this.id, target.id) && Intrinsics.areEqual(this.bounds, target.bounds);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.bounds.hashCode();
        }

        public String toString() {
            return "Target(id=" + this.id + ", bounds=" + this.bounds + ")";
        }

        public Target(String id, Rect bounds) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            this.id = id;
            this.bounds = bounds;
        }

        public final Rect getBounds() {
            return this.bounds;
        }

        public final String getId() {
            return this.id;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Rect getViewport() {
        return (Rect) this.viewport.getValue();
    }

    public final void setViewport(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        this.viewport.setValue(rect);
    }

    public final SnapshotStateMap<Object, Target> getTargets() {
        return this.targets;
    }

    public final List<Rect> regions(float padding) {
        Collection<Target> collectionValues = this.targets.values();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            Rect bounds = ((Target) it.next()).getBounds();
            Rect rectM5158translatek4lQ0M = null;
            if (!bounds.isEmpty()) {
                Rect rectIntersect = bounds.inflate(padding).intersect(getViewport());
                if (rectIntersect.getRight() - rectIntersect.getLeft() > 1.0f && rectIntersect.getBottom() - rectIntersect.getTop() > 1.0f) {
                    rectM5158translatek4lQ0M = rectIntersect.m5158translatek4lQ0M(Offset.m5113constructorimpl(getViewport().m5156getTopLeftF1C5BW0() ^ (-9223372034707292160L)));
                }
            }
            if (rectM5158translatek4lQ0M != null) {
                arrayList.add(rectM5158translatek4lQ0M);
            }
        }
        return arrayList;
    }
}
