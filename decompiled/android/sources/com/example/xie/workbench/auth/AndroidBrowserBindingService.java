package com.example.xie.workbench.auth;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import com.example.xie.C1129R;
import com.example.xie.workbench.localization.UiRuntime;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AndroidBrowserBindingService.kt */
@Metadata(m443d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\"\u0010\f\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m444d2 = {"Lcom/example/xie/workbench/auth/AndroidBrowserBindingService;", "Landroid/app/Service;", "<init>", "()V", "main", "Landroid/os/Handler;", "host", "Lcom/example/xie/workbench/auth/AndroidBrowserIdentityHost;", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "", "flags", "startId", "onTimeout", "", "onDestroy", "closeHost", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class AndroidBrowserBindingService extends Service {
    private static final String CHANNEL = "web-device-binding";
    public static final String EXTRA_BINDING_CODE = "webBindingCode";
    private static final int NOTIFICATION_ID = 17843;
    private AndroidBrowserIdentityHost host;
    private final Handler main = new Handler(Looper.getMainLooper());
    public static final int $stable = 8;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, final int startId) {
        String stringExtra = intent != null ? intent.getStringExtra(EXTRA_BINDING_CODE) : null;
        if (stringExtra == null || !AndroidBrowserIdentityHost.INSTANCE.getBindingCodePattern$app().matches(stringExtra)) {
            stopSelf();
            return 2;
        }
        String text = UiRuntime.INSTANCE.text("网页版设备验证");
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel(CHANNEL, text, 2));
        Notification build = new Notification.Builder(this, CHANNEL).setSmallIcon(C1129R.drawable.lucide_pen_line).setContentTitle(text).setContentText(UiRuntime.INSTANCE.text("返回浏览器完成登录。")).setOngoing(true).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(NOTIFICATION_ID, build, 2048);
        } else {
            startForeground(NOTIFICATION_ID, build);
        }
        closeHost();
        try {
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            final AndroidBrowserIdentityHost androidBrowserIdentityHost = new AndroidBrowserIdentityHost(stringExtra, new PhoneDeviceIdentity(applicationContext), 0, null, 12, null);
            this.host = androidBrowserIdentityHost;
            this.main.postDelayed(new Runnable() { // from class: com.example.xie.workbench.auth.AndroidBrowserBindingService$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AndroidBrowserBindingService.this.stopSelf(startId);
                }
            }, 120000L);
            ThreadsKt.thread$default(false, false, null, "web-binding", 0, new Function0() { // from class: com.example.xie.workbench.auth.AndroidBrowserBindingService$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AndroidBrowserBindingService.onStartCommand$lambda$2(AndroidBrowserIdentityHost.this, this, startId);
                }
            }, 23, null);
            return 2;
        } catch (IOException unused) {
            stopSelf();
            return 2;
        }
    }

    static final Unit onStartCommand$lambda$2(final AndroidBrowserIdentityHost androidBrowserIdentityHost, final AndroidBrowserBindingService androidBrowserBindingService, final int i) {
        try {
            androidBrowserIdentityHost.serve();
            androidBrowserBindingService.main.post(new Runnable() { // from class: com.example.xie.workbench.auth.AndroidBrowserBindingService$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    AndroidBrowserBindingService.onStartCommand$lambda$2$lambda$1(AndroidBrowserBindingService.this, androidBrowserIdentityHost, i);
                }
            });
            return Unit.INSTANCE;
        } catch (Throwable th) {
            androidBrowserBindingService.main.post(new Runnable() { // from class: com.example.xie.workbench.auth.AndroidBrowserBindingService$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    AndroidBrowserBindingService.onStartCommand$lambda$2$lambda$1(AndroidBrowserBindingService.this, androidBrowserIdentityHost, i);
                }
            });
            throw th;
        }
    }

    static final void onStartCommand$lambda$2$lambda$1(AndroidBrowserBindingService androidBrowserBindingService, AndroidBrowserIdentityHost androidBrowserIdentityHost, int i) {
        if (androidBrowserBindingService.host == androidBrowserIdentityHost) {
            androidBrowserBindingService.stopSelf(i);
        }
    }

    @Override // android.app.Service
    public void onTimeout(int startId) {
        stopSelf(startId);
    }

    @Override // android.app.Service
    public void onDestroy() {
        closeHost();
        super.onDestroy();
    }

    private final void closeHost() {
        this.main.removeCallbacksAndMessages(null);
        AndroidBrowserIdentityHost androidBrowserIdentityHost = this.host;
        this.host = null;
        if (androidBrowserIdentityHost != null) {
            androidBrowserIdentityHost.close();
        }
    }
}
