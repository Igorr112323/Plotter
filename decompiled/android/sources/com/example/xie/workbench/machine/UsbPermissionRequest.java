package com.example.xie.workbench.machine;

import android.app.PendingIntent;
import android.content.Context;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.TimeoutKt;

/* compiled from: UsbPermissionRequest.kt */
@Metadata(m443d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0086@¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, m444d2 = {"Lcom/example/xie/workbench/machine/UsbPermissionRequest;", "", "<init>", "()V", "await", "", "context", "Landroid/content/Context;", "requestCode", "", "authorizedAndAttached", "Lkotlin/Function0;", "request", "Lkotlin/Function1;", "Landroid/app/PendingIntent;", "", "(Landroid/content/Context;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class UsbPermissionRequest {
    public static final int $stable = 0;
    public static final UsbPermissionRequest INSTANCE = new UsbPermissionRequest();

    private UsbPermissionRequest() {
    }

    public final Object await(Context context, int i, Function0<Boolean> function0, Function1<? super PendingIntent, Unit> function1, Continuation<? super Boolean> continuation) {
        Context applicationContext = context.getApplicationContext();
        return TimeoutKt.withTimeout(30000L, new UsbPermissionRequest$await$2(applicationContext, i, applicationContext.getPackageName() + ".USB_PERMISSION." + UUID.randomUUID(), function1, function0, null), continuation);
    }
}
