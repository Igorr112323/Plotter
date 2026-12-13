package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: BluetoothPairingRequest.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.BluetoothPairingRequest", m455f = "BluetoothPairingRequest.kt", m456i = {0, 0, 0, 0, 0}, m457l = {24}, m458m = "await", m459n = {"context", "radio", "device", "app", "timeoutMs"}, m460s = {"L$0", "L$1", "L$2", "L$3", "J$0"})
/* loaded from: classes2.dex */
final class BluetoothPairingRequest$await$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BluetoothPairingRequest this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BluetoothPairingRequest$await$1(BluetoothPairingRequest bluetoothPairingRequest, Continuation<? super BluetoothPairingRequest$await$1> continuation) {
        super(continuation);
        this.this$0 = bluetoothPairingRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.await(null, null, null, 0L, this);
    }
}
