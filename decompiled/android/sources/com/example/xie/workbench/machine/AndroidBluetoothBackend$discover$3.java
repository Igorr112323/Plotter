package com.example.xie.workbench.machine;

import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AndroidBluetoothBackend.kt */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "", "Lcom/example/xie/workbench/machine/UsbPortInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.AndroidBluetoothBackend$discover$3", m455f = "AndroidBluetoothBackend.kt", m456i = {0, 0}, m457l = {247}, m458m = "invokeSuspend", m459n = {"$this$withTimeoutOrNull", "$i$f$suspendCancellableCoroutine"}, m460s = {"L$0", "I$0"})
/* loaded from: classes2.dex */
final class AndroidBluetoothBackend$discover$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends UsbPortInfo>>, Object> {
    final /* synthetic */ LinkedHashMap<String, UsbPortInfo> $found;
    final /* synthetic */ Function1<List<UsbPortInfo>, Unit> $onFound;
    final /* synthetic */ BluetoothAdapter $radio;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ AndroidBluetoothBackend this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AndroidBluetoothBackend$discover$3(AndroidBluetoothBackend androidBluetoothBackend, BluetoothAdapter bluetoothAdapter, Function1<? super List<UsbPortInfo>, Unit> function1, LinkedHashMap<String, UsbPortInfo> linkedHashMap, Continuation<? super AndroidBluetoothBackend$discover$3> continuation) {
        super(2, continuation);
        this.this$0 = androidBluetoothBackend;
        this.$radio = bluetoothAdapter;
        this.$onFound = function1;
        this.$found = linkedHashMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AndroidBluetoothBackend$discover$3 androidBluetoothBackend$discover$3 = new AndroidBluetoothBackend$discover$3(this.this$0, this.$radio, this.$onFound, this.$found, continuation);
        androidBluetoothBackend$discover$3.L$0 = obj;
        return androidBluetoothBackend$discover$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends UsbPortInfo>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<UsbPortInfo>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<UsbPortInfo>> continuation) {
        return ((AndroidBluetoothBackend$discover$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013c A[RETURN] */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, com.example.xie.workbench.machine.AndroidBluetoothBackend$discover$3$1$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.AndroidBluetoothBackend$discover$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$3$cleanup(Ref.BooleanRef booleanRef, CoroutineScope coroutineScope, Ref.BooleanRef booleanRef2, AndroidBluetoothBackend androidBluetoothBackend, Ref.ObjectRef<BroadcastReceiver> objectRef, BluetoothAdapter bluetoothAdapter) {
        Context context;
        BroadcastReceiver broadcastReceiver;
        if (booleanRef.element) {
            booleanRef.element = false;
            try {
                Result.Companion companion = Result.INSTANCE;
                context = androidBluetoothBackend.app;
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
        if (booleanRef2.element) {
            booleanRef2.element = false;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Result.m8696constructorimpl(Boolean.valueOf(bluetoothAdapter.cancelDiscovery()));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m8696constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$3$finish(AtomicBoolean atomicBoolean, CancellableContinuation<? super List<UsbPortInfo>> cancellableContinuation, LinkedHashMap<String, UsbPortInfo> linkedHashMap, Ref.BooleanRef booleanRef, CoroutineScope coroutineScope, Ref.BooleanRef booleanRef2, AndroidBluetoothBackend androidBluetoothBackend, Ref.ObjectRef<BroadcastReceiver> objectRef, BluetoothAdapter bluetoothAdapter, Exception exc) {
        if (atomicBoolean.compareAndSet(false, true)) {
            invokeSuspend$lambda$3$cleanup(booleanRef, coroutineScope, booleanRef2, androidBluetoothBackend, objectRef, bluetoothAdapter);
            if (cancellableContinuation.isActive()) {
                if (exc == null) {
                    Collection<UsbPortInfo> values = linkedHashMap.values();
                    Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
                    List list = CollectionsKt.toList(values);
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m8696constructorimpl(list));
                    return;
                }
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m8696constructorimpl(ResultKt.createFailure(exc)));
            }
        }
    }
}
