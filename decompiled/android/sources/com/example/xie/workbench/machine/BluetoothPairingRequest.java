package com.example.xie.workbench.machine;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: BluetoothPairingRequest.kt */
@Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, m444d2 = {"Lcom/example/xie/workbench/machine/BluetoothPairingRequest;", "", "<init>", "()V", "await", "", "context", "Landroid/content/Context;", "radio", "Landroid/bluetooth/BluetoothAdapter;", "device", "Landroid/bluetooth/BluetoothDevice;", "timeoutMs", "", "(Landroid/content/Context;Landroid/bluetooth/BluetoothAdapter;Landroid/bluetooth/BluetoothDevice;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class BluetoothPairingRequest {
    public static final int $stable = 0;
    public static final BluetoothPairingRequest INSTANCE = new BluetoothPairingRequest();

    private BluetoothPairingRequest() {
    }

    public static /* synthetic */ Object await$default(BluetoothPairingRequest bluetoothPairingRequest, Context context, BluetoothAdapter bluetoothAdapter, BluetoothDevice bluetoothDevice, long j, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            j = 90000;
        }
        return bluetoothPairingRequest.await(context, bluetoothAdapter, bluetoothDevice, j, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object await(android.content.Context r5, android.bluetooth.BluetoothAdapter r6, android.bluetooth.BluetoothDevice r7, long r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r4 = this;
            boolean r0 = r10 instanceof com.example.xie.workbench.machine.BluetoothPairingRequest$await$1
            if (r0 == 0) goto L14
            r0 = r10
            com.example.xie.workbench.machine.BluetoothPairingRequest$await$1 r0 = (com.example.xie.workbench.machine.BluetoothPairingRequest$await$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r4 = r0.label
            int r4 = r4 - r2
            r0.label = r4
            goto L19
        L14:
            com.example.xie.workbench.machine.BluetoothPairingRequest$await$1 r0 = new com.example.xie.workbench.machine.BluetoothPairingRequest$await$1
            r0.<init>(r4, r10)
        L19:
            java.lang.Object r4 = r0.result
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L44
            if (r1 != r2) goto L3c
            long r5 = r0.J$0
            java.lang.Object r5 = r0.L$3
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Object r5 = r0.L$2
            android.bluetooth.BluetoothDevice r5 = (android.bluetooth.BluetoothDevice) r5
            java.lang.Object r5 = r0.L$1
            android.bluetooth.BluetoothAdapter r5 = (android.bluetooth.BluetoothAdapter) r5
            java.lang.Object r5 = r0.L$0
            android.content.Context r5 = (android.content.Context) r5
            kotlin.ResultKt.throwOnFailure(r4)
            goto L81
        L3c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L44:
            kotlin.ResultKt.throwOnFailure(r4)
            int r4 = r7.getBondState()
            r1 = 12
            if (r4 != r1) goto L52
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L52:
            android.content.Context r4 = r5.getApplicationContext()
            com.example.xie.workbench.machine.BluetoothPairingRequest$await$paired$1 r1 = new com.example.xie.workbench.machine.BluetoothPairingRequest$await$paired$1
            r3 = 0
            r1.<init>(r4, r7, r6, r3)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$2 = r5
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r0.L$3 = r4
            r0.J$0 = r8
            r0.label = r2
            java.lang.Object r4 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r8, r1, r0)
            if (r4 != r10) goto L81
            return r10
        L81:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            if (r4 == 0) goto L8a
            boolean r4 = r4.booleanValue()
            goto L8b
        L8a:
            r4 = 0
        L8b:
            if (r4 == 0) goto L90
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L90:
            java.io.IOException r4 = new java.io.IOException
            java.lang.String r5 = "蓝牙配对超时，请点击连接重试"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.BluetoothPairingRequest.await(android.content.Context, android.bluetooth.BluetoothAdapter, android.bluetooth.BluetoothDevice, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
