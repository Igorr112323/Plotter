package com.example.xie.workbench.machine;

import android.app.PendingIntent;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: UsbPermissionRequest.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.UsbPermissionRequest$await$2", m455f = "UsbPermissionRequest.kt", m456i = {0, 0}, m457l = {58}, m458m = "invokeSuspend", m459n = {"$this$withTimeout", "$i$f$suspendCancellableCoroutine"}, m460s = {"L$0", "I$1"})
/* loaded from: classes2.dex */
final class UsbPermissionRequest$await$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $action;
    final /* synthetic */ Context $app;
    final /* synthetic */ Function0<Boolean> $authorizedAndAttached;
    final /* synthetic */ Function1<PendingIntent, Unit> $request;
    final /* synthetic */ int $requestCode;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    UsbPermissionRequest$await$2(Context context, int i, String str, Function1<? super PendingIntent, Unit> function1, Function0<Boolean> function0, Continuation<? super UsbPermissionRequest$await$2> continuation) {
        super(2, continuation);
        this.$app = context;
        this.$requestCode = i;
        this.$action = str;
        this.$request = function1;
        this.$authorizedAndAttached = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UsbPermissionRequest$await$2 usbPermissionRequest$await$2 = new UsbPermissionRequest$await$2(this.$app, this.$requestCode, this.$action, this.$request, this.$authorizedAndAttached, continuation);
        usbPermissionRequest$await$2.L$0 = obj;
        return usbPermissionRequest$await$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((UsbPermissionRequest$await$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0106 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0107 A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, com.example.xie.workbench.machine.UsbPermissionRequest$await$2$1$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.UsbPermissionRequest$await$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1$cleanup(AtomicBoolean atomicBoolean, CoroutineScope coroutineScope, PendingIntent pendingIntent, Context context, Ref.ObjectRef<BroadcastReceiver> objectRef) {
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
        pendingIntent.cancel();
    }
}
