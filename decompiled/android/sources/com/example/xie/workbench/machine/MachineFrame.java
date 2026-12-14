package com.example.xie.workbench.machine;

import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MotionPlan.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB;\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u0004J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003JC\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, m444d2 = {"Lcom/example/xie/workbench/machine/MachineFrame;", "", "machine", "", "", "work", "offset", "coordinateReportInches", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V", "getMachine", "()Ljava/util/List;", "getWork", "getOffset", "getCoordinateReportInches", "()Z", "unchanged", "other", "tolerance", "component1", "component2", "component3", "component4", "copy", "equals", "hashCode", "", "toString", "", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class MachineFrame {
    private final boolean coordinateReportInches;
    private final List<Double> machine;
    private final List<Double> offset;
    private final List<Double> work;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MachineFrame copy$default(MachineFrame machineFrame, List list, List list2, List list3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = machineFrame.machine;
        }
        if ((i & 2) != 0) {
            list2 = machineFrame.work;
        }
        if ((i & 4) != 0) {
            list3 = machineFrame.offset;
        }
        if ((i & 8) != 0) {
            z = machineFrame.coordinateReportInches;
        }
        return machineFrame.copy(list, list2, list3, z);
    }

    public final List<Double> component1() {
        return this.machine;
    }

    public final List<Double> component2() {
        return this.work;
    }

    public final List<Double> component3() {
        return this.offset;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getCoordinateReportInches() {
        return this.coordinateReportInches;
    }

    public final MachineFrame copy(List<Double> machine, List<Double> work, List<Double> offset, boolean coordinateReportInches) {
        Intrinsics.checkNotNullParameter(machine, "machine");
        Intrinsics.checkNotNullParameter(work, "work");
        Intrinsics.checkNotNullParameter(offset, "offset");
        return new MachineFrame(machine, work, offset, coordinateReportInches);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MachineFrame)) {
            return false;
        }
        MachineFrame machineFrame = (MachineFrame) other;
        return Intrinsics.areEqual(this.machine, machineFrame.machine) && Intrinsics.areEqual(this.work, machineFrame.work) && Intrinsics.areEqual(this.offset, machineFrame.offset) && this.coordinateReportInches == machineFrame.coordinateReportInches;
    }

    public int hashCode() {
        return (((((this.machine.hashCode() * 31) + this.work.hashCode()) * 31) + this.offset.hashCode()) * 31) + Boolean.hashCode(this.coordinateReportInches);
    }

    public String toString() {
        return "MachineFrame(machine=" + this.machine + ", work=" + this.work + ", offset=" + this.offset + ", coordinateReportInches=" + this.coordinateReportInches + ")";
    }

    public MachineFrame(List<Double> machine, List<Double> work, List<Double> offset, boolean z) {
        Intrinsics.checkNotNullParameter(machine, "machine");
        Intrinsics.checkNotNullParameter(work, "work");
        Intrinsics.checkNotNullParameter(offset, "offset");
        this.machine = machine;
        this.work = work;
        this.offset = offset;
        this.coordinateReportInches = z;
    }

    public /* synthetic */ MachineFrame(List list, List list2, List list3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, (i & 8) != 0 ? false : z);
    }

    public final List<Double> getMachine() {
        return this.machine;
    }

    public final List<Double> getWork() {
        return this.work;
    }

    public final List<Double> getOffset() {
        return this.offset;
    }

    public final boolean getCoordinateReportInches() {
        return this.coordinateReportInches;
    }

    /* JADX INFO: compiled from: MotionPlan.kt */
    @Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u001f\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\r"}, m444d2 = {"Lcom/example/xie/workbench/machine/MachineFrame$Companion;", "", "<init>", "()V", "fromCompleteOrNull", "Lcom/example/xie/workbench/machine/MachineFrame;", NotificationCompat.CATEGORY_STATUS, "Lcom/example/xie/workbench/machine/GrblStatus;", "coordinateReportInches", "", "fromReportedPosition", "fromReportedPosition$app", "from", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ MachineFrame fromCompleteOrNull$default(Companion companion, GrblStatus grblStatus, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.fromCompleteOrNull(grblStatus, z);
        }

        public final MachineFrame fromCompleteOrNull(GrblStatus status, boolean coordinateReportInches) {
            Intrinsics.checkNotNullParameter(status, "status");
            if (status.getIdleBlockReason() != null) {
                String idleBlockReason = status.getIdleBlockReason();
                Intrinsics.checkNotNull(idleBlockReason);
                throw new IllegalArgumentException(idleBlockReason.toString());
            }
            return fromReportedPosition$app(status, coordinateReportInches);
        }

        public final MachineFrame fromReportedPosition$app(GrblStatus status, boolean coordinateReportInches) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(status, "status");
            List<Double> machinePosition = status.getMachinePosition();
            ArrayList workPosition = status.getWorkPosition();
            List<Double> workOffset = status.getWorkOffset();
            if (machinePosition != null && machinePosition.size() != 3) {
                throw new IllegalArgumentException("只支持三轴机器坐标状态".toString());
            }
            if (workPosition != null && workPosition.size() != 3) {
                throw new IllegalArgumentException("只支持三轴工作坐标状态".toString());
            }
            if (workOffset != null && workOffset.size() != 3) {
                throw new IllegalArgumentException("只支持三轴工作偏移状态".toString());
            }
            if (machinePosition != null) {
                arrayList = machinePosition;
            } else if (workPosition == null || workOffset == null || workPosition.size() != workOffset.size()) {
                arrayList = null;
            } else {
                List<Double> list = workPosition;
                List<Double> list2 = workOffset;
                Iterator<T> it = list.iterator();
                Iterator<T> it2 = list2.iterator();
                ArrayList arrayList2 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(list, 10), CollectionsKt.collectionSizeOrDefault(list2, 10)));
                while (it.hasNext() && it2.hasNext()) {
                    arrayList2.add(Double.valueOf(((Number) it.next()).doubleValue() + ((Number) it2.next()).doubleValue()));
                }
                arrayList = arrayList2;
            }
            if (workPosition == null) {
                if (machinePosition == null || workOffset == null || machinePosition.size() != workOffset.size()) {
                    workPosition = null;
                } else {
                    List<Double> list3 = machinePosition;
                    List<Double> list4 = workOffset;
                    Iterator<T> it3 = list3.iterator();
                    Iterator<T> it4 = list4.iterator();
                    ArrayList arrayList3 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(list3, 10), CollectionsKt.collectionSizeOrDefault(list4, 10)));
                    while (it3.hasNext() && it4.hasNext()) {
                        arrayList3.add(Double.valueOf(((Number) it3.next()).doubleValue() - ((Number) it4.next()).doubleValue()));
                    }
                    workPosition = arrayList3;
                }
            }
            if (arrayList == null || workPosition == null) {
                return null;
            }
            List<Double> list5 = arrayList;
            List<Double> list6 = workPosition;
            Iterator<T> it5 = list5.iterator();
            Iterator<T> it6 = list6.iterator();
            ArrayList arrayList4 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(list5, 10), CollectionsKt.collectionSizeOrDefault(list6, 10)));
            while (it5.hasNext() && it6.hasNext()) {
                arrayList4.add(Double.valueOf(((Number) it5.next()).doubleValue() - ((Number) it6.next()).doubleValue()));
            }
            ArrayList arrayList5 = arrayList4;
            ArrayList arrayList6 = arrayList5;
            List listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) arrayList, (Iterable) list6), (Iterable) arrayList6);
            if (!(listPlus instanceof Collection) || !listPlus.isEmpty()) {
                Iterator it7 = listPlus.iterator();
                while (it7.hasNext()) {
                    if (Math.abs(((Number) it7.next()).doubleValue()) > Double.MAX_VALUE) {
                        throw new IllegalArgumentException("控制器坐标不是有限数字".toString());
                    }
                }
            }
            if (workOffset != null) {
                if (workOffset.size() == 3) {
                    List<Pair> listZip = CollectionsKt.zip(arrayList6, workOffset);
                    if (!(listZip instanceof Collection) || !listZip.isEmpty()) {
                        for (Pair pair : listZip) {
                            if (Math.abs(((Number) pair.getFirst()).doubleValue() - ((Number) pair.getSecond()).doubleValue()) <= 0.01d) {
                            }
                        }
                    }
                }
                throw new IllegalArgumentException("控制器MPos/WPos/WCO互相矛盾".toString());
            }
            return new MachineFrame(CollectionsKt.toList(list5), CollectionsKt.toList(list6), arrayList5, coordinateReportInches);
        }

        public final MachineFrame from(GrblStatus status) {
            Intrinsics.checkNotNullParameter(status, "status");
            MachineFrame machineFrameFromCompleteOrNull$default = fromCompleteOrNull$default(this, status, false, 2, null);
            if (machineFrameFromCompleteOrNull$default != null) {
                return machineFrameFromCompleteOrNull$default;
            }
            throw new IllegalArgumentException("需控制器提供三轴MPos/WPos或WCO，不能用猜测坐标发送");
        }
    }

    public static /* synthetic */ boolean unchanged$default(MachineFrame machineFrame, MachineFrame machineFrame2, double d, int i, Object obj) {
        if ((i & 2) != 0) {
            d = 0.03d;
        }
        return machineFrame.unchanged(machineFrame2, d);
    }

    public final boolean unchanged(MachineFrame other, double tolerance) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (this.coordinateReportInches != other.coordinateReportInches || other.machine.size() != 3 || other.offset.size() != 3) {
            return false;
        }
        List<Pair> listZip = CollectionsKt.zip(this.machine, other.machine);
        if (!(listZip instanceof Collection) || !listZip.isEmpty()) {
            for (Pair pair : listZip) {
                if (Math.abs(((Number) pair.getFirst()).doubleValue() - ((Number) pair.getSecond()).doubleValue()) > tolerance) {
                    return false;
                }
            }
        }
        List<Pair> listZip2 = CollectionsKt.zip(this.offset, other.offset);
        if ((listZip2 instanceof Collection) && listZip2.isEmpty()) {
            return true;
        }
        for (Pair pair2 : listZip2) {
            if (Math.abs(((Number) pair2.getFirst()).doubleValue() - ((Number) pair2.getSecond()).doubleValue()) > 0.005d) {
                return false;
            }
        }
        return true;
    }
}
