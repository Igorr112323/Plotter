package com.example.xie.workbench.storage;

import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkbenchSnapshot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m444d2 = {"Lcom/example/xie/workbench/storage/UnsupportedStoreVersion;", "Ljava/io/IOException;", "version", "", "<init>", "(I)V", "getVersion", "()I", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class UnsupportedStoreVersion extends IOException {
    public static final int $stable = 8;
    private final int version;

    public UnsupportedStoreVersion(int i) {
        super("数据版本 " + i + " 高于当前应用支持的版本，请更新应用；原文件未改动");
        this.version = i;
    }

    public final int getVersion() {
        return this.version;
    }
}
