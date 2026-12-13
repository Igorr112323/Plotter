package com.example.xie.workbench.machine;

import androidx.compose.animation.core.AnimationKt;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidBluetoothBackend.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m444d2 = {"Lcom/example/xie/workbench/machine/BluetoothSerialBytes;", "Lcom/example/xie/workbench/machine/SerialBytes;", "input", "Ljava/io/InputStream;", "output", "Ljava/io/OutputStream;", "closeConnection", "Lkotlin/Function0;", "", "timer", "Ljava/util/concurrent/ScheduledExecutorService;", "<init>", "(Ljava/io/InputStream;Ljava/io/OutputStream;Lkotlin/jvm/functions/Function0;Ljava/util/concurrent/ScheduledExecutorService;)V", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "read", "", "buffer", "", "timeoutMs", "write", "bytes", "close", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class BluetoothSerialBytes implements SerialBytes {
    public static final int $stable = 8;
    private final Function0<Unit> closeConnection;
    private final AtomicBoolean closed;
    private final InputStream input;
    private final OutputStream output;
    private final ScheduledExecutorService timer;

    public BluetoothSerialBytes(InputStream input, OutputStream output, Function0<Unit> closeConnection, ScheduledExecutorService timer) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(closeConnection, "closeConnection");
        Intrinsics.checkNotNullParameter(timer, "timer");
        this.input = input;
        this.output = output;
        this.closeConnection = closeConnection;
        this.timer = timer;
        this.closed = new AtomicBoolean(false);
    }

    @Override // com.example.xie.workbench.machine.SerialBytes
    public int read(byte[] buffer, int timeoutMs) throws InterruptedException, IOException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        long jNanoTime = System.nanoTime() + (((long) timeoutMs) * AnimationKt.MillisToNanos);
        while (!this.closed.get()) {
            int iAvailable = this.input.available();
            if (iAvailable > 0) {
                return this.input.read(buffer, 0, Math.min(buffer.length, iAvailable));
            }
            if (System.nanoTime() >= jNanoTime) {
                return 0;
            }
            Thread.sleep(5L);
        }
        throw new IOException("蓝牙已断开");
    }

    @Override // com.example.xie.workbench.machine.SerialBytes
    public void write(byte[] bytes, int timeoutMs) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (this.closed.get()) {
            throw new IOException("蓝牙已断开");
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ScheduledFuture<?> scheduledFutureSchedule = this.timer.schedule(new Runnable() { // from class: com.example.xie.workbench.machine.BluetoothSerialBytes$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                BluetoothSerialBytes.write$lambda$0(atomicBoolean, this);
            }
        }, timeoutMs, TimeUnit.MILLISECONDS);
        try {
            this.output.write(bytes);
            if (atomicBoolean.get() || this.closed.get()) {
                throw new IOException("蓝牙发送中断");
            }
            scheduledFutureSchedule.cancel(false);
        } catch (Throwable th) {
            scheduledFutureSchedule.cancel(false);
            throw th;
        }
    }

    static final void write$lambda$0(AtomicBoolean atomicBoolean, BluetoothSerialBytes bluetoothSerialBytes) {
        atomicBoolean.set(true);
        bluetoothSerialBytes.close();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            Function0<Unit> function0 = this.closeConnection;
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m8696constructorimpl(function0.invoke());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
