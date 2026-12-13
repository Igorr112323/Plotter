package com.example.xie.workbench.machine;

import android.content.Context;
import android.os.Build;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidBluetoothBackend.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, m444d2 = {"Lcom/example/xie/workbench/machine/BluetoothAccess;", "", "<init>", "()V", "permissions", "", "", "getPermissions", "()[Ljava/lang/String;", "granted", "", "context", "Landroid/content/Context;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class BluetoothAccess {
    public static final int $stable = 0;
    public static final BluetoothAccess INSTANCE = new BluetoothAccess();

    private BluetoothAccess() {
    }

    public final String[] getPermissions() {
        if (Build.VERSION.SDK_INT >= 31) {
            return new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"};
        }
        return new String[]{"android.permission.ACCESS_FINE_LOCATION"};
    }

    public final boolean granted(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        for (String str : getPermissions()) {
            if (context.checkSelfPermission(str) != 0) {
                return false;
            }
        }
        return true;
    }
}
