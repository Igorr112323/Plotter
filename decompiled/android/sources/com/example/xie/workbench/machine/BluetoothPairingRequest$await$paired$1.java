package com.example.xie.workbench.machine;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import org.opencv.imgproc.Imgproc;

/* compiled from: BluetoothPairingRequest.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.BluetoothPairingRequest$await$paired$1", m455f = "BluetoothPairingRequest.kt", m456i = {0, 0}, m457l = {Imgproc.COLOR_YUV2BGR}, m458m = "invokeSuspend", m459n = {"$this$withTimeoutOrNull", "$i$f$suspendCancellableCoroutine"}, m460s = {"L$0", "I$0"})
/* loaded from: classes2.dex */
final class BluetoothPairingRequest$await$paired$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Context $app;
    final /* synthetic */ BluetoothDevice $device;
    final /* synthetic */ BluetoothAdapter $radio;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BluetoothPairingRequest$await$paired$1(Context context, BluetoothDevice bluetoothDevice, BluetoothAdapter bluetoothAdapter, Continuation<? super BluetoothPairingRequest$await$paired$1> continuation) {
        super(2, continuation);
        this.$app = context;
        this.$device = bluetoothDevice;
        this.$radio = bluetoothAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BluetoothPairingRequest$await$paired$1 bluetoothPairingRequest$await$paired$1 = new BluetoothPairingRequest$await$paired$1(this.$app, this.$device, this.$radio, continuation);
        bluetoothPairingRequest$await$paired$1.L$0 = obj;
        return bluetoothPairingRequest$await$paired$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BluetoothPairingRequest$await$paired$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0121 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0122 A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.example.xie.workbench.machine.BluetoothPairingRequest$await$paired$1$1$1] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [kotlinx.coroutines.CancellableContinuation] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.BluetoothPairingRequest$await$paired$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$2$cleanup(AtomicBoolean atomicBoolean, CoroutineScope coroutineScope, Context context, Ref.ObjectRef<BroadcastReceiver> objectRef) {
        BroadcastReceiver broadcastReceiver;
        if (atomicBoolean.compareAndSet(true, false)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                if (objectRef.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("receiver");
                    broadcastReceiver = null;
                } else {
                    broadcastReceiver = objectRef.element;
                }
                context.unregisterReceiver(broadcastReceiver);
                Result.m8696constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    static /* synthetic */ void invokeSuspend$lambda$2$finish$default(AtomicBoolean atomicBoolean, CancellableContinuation cancellableContinuation, AtomicBoolean atomicBoolean2, CoroutineScope coroutineScope, Context context, Ref.ObjectRef objectRef, Exception exc, int i, Object obj) {
        if ((i & 64) != 0) {
            exc = null;
        }
        invokeSuspend$lambda$2$finish(atomicBoolean, cancellableContinuation, atomicBoolean2, coroutineScope, context, objectRef, exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$2$finish(AtomicBoolean atomicBoolean, CancellableContinuation<? super Boolean> cancellableContinuation, AtomicBoolean atomicBoolean2, CoroutineScope coroutineScope, Context context, Ref.ObjectRef<BroadcastReceiver> objectRef, Exception exc) {
        if (atomicBoolean.compareAndSet(false, true)) {
            invokeSuspend$lambda$2$cleanup(atomicBoolean2, coroutineScope, context, objectRef);
            if (cancellableContinuation.isActive()) {
                if (exc == null) {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m8696constructorimpl(true));
                } else {
                    Result.Companion companion2 = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m8696constructorimpl(ResultKt.createFailure(exc)));
                }
            }
        }
    }
}
