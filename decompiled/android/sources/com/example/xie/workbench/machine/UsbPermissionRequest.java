package com.example.xie.workbench.machine;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import java.util.UUID;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: UsbPermissionRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0086@¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, m444d2 = {"Lcom/example/xie/workbench/machine/UsbPermissionRequest;", "", "<init>", "()V", "await", "", "context", "Landroid/content/Context;", "requestCode", "", "authorizedAndAttached", "Lkotlin/Function0;", "request", "Lkotlin/Function1;", "Landroid/app/PendingIntent;", "", "(Landroid/content/Context;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class UsbPermissionRequest {
    public static final int $stable = 0;
    public static final UsbPermissionRequest INSTANCE = new UsbPermissionRequest();

    private UsbPermissionRequest() {
    }

    public final Object await(Context context, int i, Function0<Boolean> function0, Function1<? super PendingIntent, Unit> function1, Continuation<? super Boolean> continuation) {
        Context applicationContext = context.getApplicationContext();
        return TimeoutKt.withTimeout(30000L, new C21842(applicationContext, i, applicationContext.getPackageName() + ".USB_PERMISSION." + UUID.randomUUID(), function1, function0, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.UsbPermissionRequest$await$2 */
    /* JADX INFO: compiled from: UsbPermissionRequest.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.UsbPermissionRequest$await$2", m455f = "UsbPermissionRequest.kt", m456i = {0, 0}, m457l = {58}, m458m = "invokeSuspend", m459n = {"$this$withTimeout", "$i$f$suspendCancellableCoroutine"}, m460s = {"L$0", "I$1"})
    static final class C21842 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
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
        C21842(Context context, int i, String str, Function1<? super PendingIntent, Unit> function1, Function0<Boolean> function0, Continuation<? super C21842> continuation) {
            super(2, continuation);
            this.$app = context;
            this.$requestCode = i;
            this.$action = str;
            this.$request = function1;
            this.$authorizedAndAttached = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C21842 c21842 = new C21842(this.$app, this.$requestCode, this.$action, this.$request, this.$authorizedAndAttached, continuation);
            c21842.L$0 = obj;
            return c21842;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C21842) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3, types: [T, com.example.xie.workbench.machine.UsbPermissionRequest$await$2$1$1] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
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
            Context context = this.$app;
            int i2 = this.$requestCode;
            final String str = this.$action;
            Function1<PendingIntent, Unit> function1 = this.$request;
            final CoroutineScope coroutineScope2 = coroutineScope;
            final Function0<Boolean> function0 = this.$authorizedAndAttached;
            this.L$0 = coroutineScope2;
            this.L$1 = context;
            this.L$2 = str;
            this.L$3 = function1;
            this.L$4 = function0;
            this.I$0 = i2;
            this.I$1 = 0;
            this.label = 1;
            C21842 c21842 = this;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(c21842), 1);
            cancellableContinuationImpl.initCancellability();
            final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
            final Context context2 = context;
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final PendingIntent broadcast = PendingIntent.getBroadcast(context2, i2, new Intent(str).setPackage(context2.getPackageName()), 201326592);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new BroadcastReceiver() { // from class: com.example.xie.workbench.machine.UsbPermissionRequest$await$2$1$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context3, Intent intent) {
                    Object objM8696constructorimpl;
                    Intrinsics.checkNotNullParameter(context3, "context");
                    Intrinsics.checkNotNullParameter(intent, "intent");
                    if (Intrinsics.areEqual(intent.getAction(), str)) {
                        Function0<Boolean> function2 = function0;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM8696constructorimpl = Result.m8696constructorimpl(function2.invoke());
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m8702isFailureimpl(objM8696constructorimpl)) {
                            objM8696constructorimpl = false;
                        }
                        boolean zBooleanValue = ((Boolean) objM8696constructorimpl).booleanValue();
                        UsbPermissionRequest.C21842.invokeSuspend$lambda$1$cleanup(atomicBoolean, coroutineScope2, broadcast, context2, objectRef);
                        if (cancellableContinuationImpl2.isActive()) {
                            CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl2;
                            Result.Companion companion3 = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m8696constructorimpl(Boolean.valueOf(zBooleanValue)));
                        }
                    }
                }
            };
            try {
                IntentFilter intentFilter = new IntentFilter(str);
                BroadcastReceiver broadcastReceiver = null;
                if (Build.VERSION.SDK_INT >= 33) {
                    if (objectRef.element == 0) {
                        Intrinsics.throwUninitializedPropertyAccessException("receiver");
                    } else {
                        broadcastReceiver = (BroadcastReceiver) objectRef.element;
                    }
                    context2.registerReceiver(broadcastReceiver, intentFilter, 4);
                } else {
                    if (objectRef.element == 0) {
                        Intrinsics.throwUninitializedPropertyAccessException("receiver");
                    } else {
                        broadcastReceiver = (BroadcastReceiver) objectRef.element;
                    }
                    context2.registerReceiver(broadcastReceiver, intentFilter);
                }
                atomicBoolean.set(true);
                try {
                    Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: com.example.xie.workbench.machine.UsbPermissionRequest$await$2$1$2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            invoke2(th);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Throwable th) {
                            UsbPermissionRequest.C21842.invokeSuspend$lambda$1$cleanup(atomicBoolean, coroutineScope2, broadcast, context2, objectRef);
                        }
                    };
                    context2 = context2;
                    objectRef = objectRef;
                    atomicBoolean = atomicBoolean;
                    coroutineScope2 = coroutineScope2;
                    cancellableContinuationImpl2.invokeOnCancellation(function2);
                    if (cancellableContinuationImpl2.isActive()) {
                        Intrinsics.checkNotNull(broadcast);
                        function1.invoke(broadcast);
                    }
                } catch (Exception e) {
                    e = e;
                    context2 = context2;
                    objectRef = objectRef;
                    atomicBoolean = atomicBoolean;
                    coroutineScope2 = coroutineScope2;
                    invokeSuspend$lambda$1$cleanup(atomicBoolean, coroutineScope2, broadcast, context2, objectRef);
                    if (cancellableContinuationImpl2.isActive()) {
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuationImpl2.resumeWith(Result.m8696constructorimpl(ResultKt.createFailure(e)));
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(c21842);
            }
            return result == coroutine_suspended ? coroutine_suspended : result;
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
}
