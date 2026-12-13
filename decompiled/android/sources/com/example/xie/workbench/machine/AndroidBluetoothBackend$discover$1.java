package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.opencv.imgproc.Imgproc;

/* compiled from: AndroidBluetoothBackend.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.AndroidBluetoothBackend", m455f = "AndroidBluetoothBackend.kt", m456i = {0, 0, 0}, m457l = {Imgproc.COLOR_RGB2YUV}, m458m = "discover", m459n = {"onFound", "radio", "found"}, m460s = {"L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
final class AndroidBluetoothBackend$discover$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AndroidBluetoothBackend this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidBluetoothBackend$discover$1(AndroidBluetoothBackend androidBluetoothBackend, Continuation<? super AndroidBluetoothBackend$discover$1> continuation) {
        super(continuation);
        this.this$0 = androidBluetoothBackend;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.discover(null, this);
    }
}
