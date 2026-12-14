package com.example.xie.workbench.auth;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: AndroidUpdateInstaller.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m444d2 = {"Lcom/example/xie/workbench/auth/AndroidUpdateInstaller;", "", "<init>", "()V", "preparing", "Lkotlinx/coroutines/sync/Mutex;", "getPreparing", "()Lkotlinx/coroutines/sync/Mutex;", "verify", "", "context", "Landroid/content/Context;", "file", "Ljava/io/File;", "version", "", "install", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class AndroidUpdateInstaller {
    public static final AndroidUpdateInstaller INSTANCE = new AndroidUpdateInstaller();
    private static final Mutex preparing = MutexKt.Mutex$default(false, 1, null);
    public static final int $stable = 8;

    private AndroidUpdateInstaller() {
    }

    public final Mutex getPreparing() {
        return preparing;
    }

    public final void verify(Context context, File file, String version) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(version, "version");
        PackageManager packageManager = context.getPackageManager();
        PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 134217728);
        PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(file.getPath(), 134217728);
        if (packageArchiveInfo == null) {
            throw new IllegalStateException("安装包无效，请重试".toString());
        }
        if (!Intrinsics.areEqual(packageArchiveInfo.packageName, context.getPackageName()) || packageArchiveInfo.getLongVersionCode() <= packageInfo.getLongVersionCode() || !Intrinsics.areEqual(packageArchiveInfo.versionName, version)) {
            throw new IllegalArgumentException("安装包版本不匹配".toString());
        }
        Intrinsics.checkNotNull(packageInfo);
        if (verify$certificates(packageInfo).isEmpty() || !Intrinsics.areEqual(verify$certificates(packageInfo), verify$certificates(packageArchiveInfo))) {
            throw new IllegalArgumentException("安装包签名不匹配".toString());
        }
    }

    private static final Set<String> verify$certificates(PackageInfo packageInfo) {
        SigningInfo signingInfo = packageInfo.signingInfo;
        if (signingInfo == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
        Intrinsics.checkNotNullExpressionValue(apkContentsSigners, "getApkContentsSigners(...)");
        Signature[] signatureArr = apkContentsSigners;
        ArrayList arrayList = new ArrayList(signatureArr.length);
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toCharsString());
        }
        return CollectionsKt.toSet(arrayList);
    }

    public final void install(Context context, File file) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
        if (!context.getPackageManager().canRequestPackageInstalls()) {
            context.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context.getPackageName())));
            throw new IllegalStateException("请允许安装应用，返回后再次点击立即升级".toString());
        }
        context.startActivity(new Intent("android.intent.action.VIEW").setDataAndType(FileProvider.getUriForFile(context, context.getPackageName() + ".updates", file), "application/vnd.android.package-archive").addFlags(1));
    }
}
