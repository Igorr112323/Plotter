package com.example.xie.workbench.machine;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: compiled from: BluetoothPairingRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.BluetoothPairingRequest$await$paired$1", m455f = "BluetoothPairingRequest.kt", m456i = {0, 0}, m457l = {Imgproc.COLOR_YUV2BGR}, m458m = "invokeSuspend", m459n = {"$this$withTimeoutOrNull", "$i$f$suspendCancellableCoroutine"}, m460s = {"L$0", "I$0"})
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

    /* JADX WARN: Code duplicated, block: B:44:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:59:0x011c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0121 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x0122 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.example.xie.workbench.machine.BluetoothPairingRequest$await$paired$1$1$1] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [kotlinx.coroutines.CancellableContinuation] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [kotlinx.coroutines.CancellableContinuation] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? r2;
        Object result;
        Exception exc;
        ?? r3;
        final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        final Context context = this.$app;
        final BluetoothDevice bluetoothDevice = this.$device;
        final BluetoothAdapter bluetoothAdapter = this.$radio;
        this.L$0 = coroutineScope;
        this.L$1 = context;
        this.L$2 = bluetoothDevice;
        this.L$3 = bluetoothAdapter;
        this.I$0 = 0;
        this.label = 1;
        BluetoothPairingRequest$await$paired$1 bluetoothPairingRequest$await$paired$1 = this;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(bluetoothPairingRequest$await$paired$1), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r1 = new BroadcastReceiver() { // from class: com.example.xie.workbench.machine.BluetoothPairingRequest$await$paired$1$1$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (atomicBoolean.get()) {
                    return;
                }
                try {
                    String action = intent.getAction();
                    if (action != null) {
                        int iHashCode = action.hashCode();
                        if (iHashCode == -1530327060) {
                            if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED") && !bluetoothAdapter.isEnabled()) {
                                BluetoothPairingRequest$await$paired$1.invokeSuspend$lambda$2$finish(atomicBoolean, cancellableContinuationImpl2, atomicBoolean2, coroutineScope, context, objectRef, new IOException("蓝牙已关闭，请打开后重试"));
                                return;
                            }
                            return;
                        }
                        if (iHashCode == 2116862345 && action.equals("android.bluetooth.device.action.BOND_STATE_CHANGED")) {
                            BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                            if (Intrinsics.areEqual(bluetoothDevice2 != null ? bluetoothDevice2.getAddress() : null, bluetoothDevice.getAddress())) {
                                int bondState = bluetoothDevice.getBondState();
                                if (bondState == 10) {
                                    BluetoothPairingRequest$await$paired$1.invokeSuspend$lambda$2$finish(atomicBoolean, cancellableContinuationImpl2, atomicBoolean2, coroutineScope, context, objectRef, new IOException("蓝牙配对未完成，请点击连接重试"));
                                } else {
                                    if (bondState != 12) {
                                        return;
                                    }
                                    BluetoothPairingRequest$await$paired$1.invokeSuspend$lambda$2$finish$default(atomicBoolean, cancellableContinuationImpl2, atomicBoolean2, coroutineScope, context, objectRef, null, 64, null);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    BluetoothPairingRequest$await$paired$1.invokeSuspend$lambda$2$finish(atomicBoolean, cancellableContinuationImpl2, atomicBoolean2, coroutineScope, context, objectRef, e);
                }
            }
        };
        final AtomicBoolean atomicBoolean3 = atomicBoolean;
        objectRef.element = r1;
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            BroadcastReceiver broadcastReceiver = null;
            try {
                if (Build.VERSION.SDK_INT >= 33) {
                    if (objectRef.element == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("receiver");
                    } else {
                        broadcastReceiver = (BroadcastReceiver) objectRef.element;
                    }
                    context.registerReceiver(broadcastReceiver, intentFilter, 2);
                } else {
                    if (objectRef.element == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("receiver");
                    } else {
                        broadcastReceiver = (BroadcastReceiver) objectRef.element;
                    }
                    context.registerReceiver(broadcastReceiver, intentFilter);
                }
                atomicBoolean2.set(true);
                try {
                    Function1<Throwable, Unit> function1 = new Function1<Throwable, Unit>() { // from class: com.example.xie.workbench.machine.BluetoothPairingRequest$await$paired$1$1$2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            invoke2(th);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Throwable th) {
                            if (atomicBoolean3.compareAndSet(false, true)) {
                                BluetoothPairingRequest$await$paired$1.invokeSuspend$lambda$2$cleanup(atomicBoolean2, coroutineScope, context, objectRef);
                            }
                        }
                    };
                    atomicBoolean3 = atomicBoolean3;
                    cancellableContinuationImpl2.invokeOnCancellation(function1);
                    if (cancellableContinuationImpl2.isActive()) {
                        int bondState = bluetoothDevice.getBondState();
                        ?? r4 = 11;
                        try {
                            if (bondState == 11) {
                                r4 = cancellableContinuationImpl2;
                            } else if (bondState == 12) {
                                CancellableContinuationImpl cancellableContinuationImpl3 = cancellableContinuationImpl2;
                                invokeSuspend$lambda$2$finish$default(atomicBoolean3, cancellableContinuationImpl3, atomicBoolean2, coroutineScope, context, objectRef, null, 64, null);
                                r4 = cancellableContinuationImpl3;
                            } else if (bluetoothDevice.createBond()) {
                                r4 = cancellableContinuationImpl2;
                            } else {
                                CancellableContinuationImpl cancellableContinuationImpl4 = cancellableContinuationImpl2;
                                invokeSuspend$lambda$2$finish(atomicBoolean3, cancellableContinuationImpl4, atomicBoolean2, coroutineScope, context, objectRef, new IOException("无法开始蓝牙配对，请点击连接重试"));
                                r4 = cancellableContinuationImpl4;
                            }
                            if (!atomicBoolean3.get() && bluetoothDevice.getBondState() == 12) {
                                invokeSuspend$lambda$2$finish$default(atomicBoolean3, r4, atomicBoolean2, coroutineScope, context, objectRef, null, 64, null);
                            }
                        } catch (Exception e) {
                            e = e;
                            r2 = r4;
                            exc = e;
                            r3 = r2;
                            invokeSuspend$lambda$2$finish(atomicBoolean3, r3, atomicBoolean2, coroutineScope, context, objectRef, exc);
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    atomicBoolean3 = atomicBoolean3;
                    r2 = cancellableContinuationImpl2;
                    exc = e;
                    r3 = r2;
                    invokeSuspend$lambda$2$finish(atomicBoolean3, r3, atomicBoolean2, coroutineScope, context, objectRef, exc);
                    result = cancellableContinuationImpl.getResult();
                    if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(bluetoothPairingRequest$await$paired$1);
                    }
                    if (result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return result;
                }
            } catch (Exception e3) {
                exc = e3;
                r3 = cancellableContinuationImpl2;
                invokeSuspend$lambda$2$finish(atomicBoolean3, r3, atomicBoolean2, coroutineScope, context, objectRef, exc);
            }
        } catch (Exception e4) {
            e = e4;
        }
        result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(bluetoothPairingRequest$await$paired$1);
        }
        if (result == coroutine_suspended) {
            return coroutine_suspended;
        }
        return result;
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
