package com.example.xie.workbench.machine;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: BluetoothPairingRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, m444d2 = {"Lcom/example/xie/workbench/machine/BluetoothPairingRequest;", "", "<init>", "()V", "await", "", "context", "Landroid/content/Context;", "radio", "Landroid/bluetooth/BluetoothAdapter;", "device", "Landroid/bluetooth/BluetoothDevice;", "timeoutMs", "", "(Landroid/content/Context;Landroid/bluetooth/BluetoothAdapter;Landroid/bluetooth/BluetoothDevice;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class BluetoothPairingRequest {
    public static final int $stable = 0;
    public static final BluetoothPairingRequest INSTANCE = new BluetoothPairingRequest();

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.BluetoothPairingRequest$await$1 */
    /* JADX INFO: compiled from: BluetoothPairingRequest.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.BluetoothPairingRequest", m455f = "BluetoothPairingRequest.kt", m456i = {0, 0, 0, 0, 0}, m457l = {24}, m458m = "await", m459n = {"context", "radio", "device", "app", "timeoutMs"}, m460s = {"L$0", "L$1", "L$2", "L$3", "J$0"})
    static final class C21011 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C21011(Continuation<? super C21011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BluetoothPairingRequest.this.await(null, null, null, 0L, this);
        }
    }

    private BluetoothPairingRequest() {
    }

    public static /* synthetic */ Object await$default(BluetoothPairingRequest bluetoothPairingRequest, Context context, BluetoothAdapter bluetoothAdapter, BluetoothDevice bluetoothDevice, long j, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            j = 90000;
        }
        return bluetoothPairingRequest.await(context, bluetoothAdapter, bluetoothDevice, j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object await(Context context, BluetoothAdapter bluetoothAdapter, BluetoothDevice bluetoothDevice, long j, Continuation<? super Unit> continuation) throws IOException {
        C21011 c21011;
        if (continuation instanceof C21011) {
            c21011 = (C21011) continuation;
            if ((c21011.label & Integer.MIN_VALUE) != 0) {
                c21011.label -= Integer.MIN_VALUE;
            } else {
                c21011 = new C21011(continuation);
            }
        } else {
            c21011 = new C21011(continuation);
        }
        Object objWithTimeoutOrNull = c21011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c21011.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            if (bluetoothDevice.getBondState() == 12) {
                return Unit.INSTANCE;
            }
            Context applicationContext = context.getApplicationContext();
            BluetoothPairingRequest$await$paired$1 bluetoothPairingRequest$await$paired$1 = new BluetoothPairingRequest$await$paired$1(applicationContext, bluetoothDevice, bluetoothAdapter, null);
            c21011.L$0 = SpillingKt.nullOutSpilledVariable(context);
            c21011.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothAdapter);
            c21011.L$2 = SpillingKt.nullOutSpilledVariable(bluetoothDevice);
            c21011.L$3 = SpillingKt.nullOutSpilledVariable(applicationContext);
            c21011.J$0 = j;
            c21011.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, bluetoothPairingRequest$await$paired$1, c21011);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = c21011.J$0;
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        Boolean bool = (Boolean) objWithTimeoutOrNull;
        if (!(bool != null ? bool.booleanValue() : false)) {
            throw new IOException("蓝牙配对超时，请点击连接重试");
        }
        return Unit.INSTANCE;
    }
}
