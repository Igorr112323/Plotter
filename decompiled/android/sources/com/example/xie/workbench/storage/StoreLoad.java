package com.example.xie.workbench.storage;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkbenchSnapshot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m444d2 = {"Lcom/example/xie/workbench/storage/StoreLoad;", "", "snapshot", "Lcom/example/xie/workbench/storage/WorkbenchSnapshot;", "warning", "", "<init>", "(Lcom/example/xie/workbench/storage/WorkbenchSnapshot;Ljava/lang/String;)V", "getSnapshot", "()Lcom/example/xie/workbench/storage/WorkbenchSnapshot;", "getWarning", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class StoreLoad {
    public static final int $stable = 8;
    private final WorkbenchSnapshot snapshot;
    private final String warning;

    public static /* synthetic */ StoreLoad copy$default(StoreLoad storeLoad, WorkbenchSnapshot workbenchSnapshot, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            workbenchSnapshot = storeLoad.snapshot;
        }
        if ((i & 2) != 0) {
            str = storeLoad.warning;
        }
        return storeLoad.copy(workbenchSnapshot, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WorkbenchSnapshot getSnapshot() {
        return this.snapshot;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWarning() {
        return this.warning;
    }

    public final StoreLoad copy(WorkbenchSnapshot snapshot, String warning) {
        return new StoreLoad(snapshot, warning);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreLoad)) {
            return false;
        }
        StoreLoad storeLoad = (StoreLoad) other;
        return Intrinsics.areEqual(this.snapshot, storeLoad.snapshot) && Intrinsics.areEqual(this.warning, storeLoad.warning);
    }

    public int hashCode() {
        WorkbenchSnapshot workbenchSnapshot = this.snapshot;
        int iHashCode = (workbenchSnapshot == null ? 0 : workbenchSnapshot.hashCode()) * 31;
        String str = this.warning;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "StoreLoad(snapshot=" + this.snapshot + ", warning=" + this.warning + ")";
    }

    public StoreLoad(WorkbenchSnapshot workbenchSnapshot, String str) {
        this.snapshot = workbenchSnapshot;
        this.warning = str;
    }

    public /* synthetic */ StoreLoad(WorkbenchSnapshot workbenchSnapshot, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(workbenchSnapshot, (i & 2) != 0 ? null : str);
    }

    public final WorkbenchSnapshot getSnapshot() {
        return this.snapshot;
    }

    public final String getWarning() {
        return this.warning;
    }
}
