package com.example.xie.workbench.machine;

import java.io.Closeable;
import kotlin.Metadata;

/* JADX INFO: compiled from: GrblProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\nÀ\u0006\u0003"}, m444d2 = {"Lcom/example/xie/workbench/machine/SerialBytes;", "Ljava/io/Closeable;", "write", "", "bytes", "", "timeoutMs", "", "read", "buffer", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public interface SerialBytes extends Closeable {
    int read(byte[] buffer, int timeoutMs);

    void write(byte[] bytes, int timeoutMs);
}
