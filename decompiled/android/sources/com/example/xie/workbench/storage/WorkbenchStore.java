package com.example.xie.workbench.storage;

import kotlin.Metadata;

/* JADX INFO: compiled from: WorkbenchSnapshot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, m444d2 = {"Lcom/example/xie/workbench/storage/WorkbenchStore;", "", "load", "Lcom/example/xie/workbench/storage/StoreLoad;", "save", "", "snapshot", "Lcom/example/xie/workbench/storage/WorkbenchSnapshot;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public interface WorkbenchStore {
    StoreLoad load();

    void save(WorkbenchSnapshot snapshot);
}
