package com.example.xie.workbench.auth;

import androidx.core.app.NotificationCompat;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AndroidUpdateInstaller.kt */
@Metadata(m443d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00126\u0010\u0007\u001a2\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0004\u0012\u00020\f0\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00142\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\u0007\u001a2\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0004\u0012\u00020\f0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m444d2 = {"Lcom/example/xie/workbench/auth/AndroidUpdatePreparer;", "", "base", "Ljava/io/File;", "directory", "packageName", "", "download", "Lkotlin/Function5;", "", "Lkotlin/Function1;", "", "", "verify", "<init>", "(Ljava/io/File;Ljava/io/File;Ljava/lang/String;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function1;)V", "prepare", "release", "Lcom/example/xie/workbench/auth/AppUpdate;", "check", "Lkotlin/Function0;", NotificationCompat.CATEGORY_PROGRESS, "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class AndroidUpdatePreparer {
    public static final int $stable = 8;
    private final File base;
    private final File directory;
    private final Function5<String, File, Long, String, Function1<? super Integer, Unit>, Unit> download;
    private final String packageName;
    private final Function1<File, Unit> verify;

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidUpdatePreparer(File base, File directory, String packageName, Function5<? super String, ? super File, ? super Long, ? super String, ? super Function1<? super Integer, Unit>, Unit> download, Function1<? super File, Unit> verify) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(download, "download");
        Intrinsics.checkNotNullParameter(verify, "verify");
        this.base = base;
        this.directory = directory;
        this.packageName = packageName;
        this.download = download;
        this.verify = verify;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ File prepare$default(AndroidUpdatePreparer androidUpdatePreparer, AppUpdate appUpdate, Function0 function0, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = new Function0() { // from class: com.example.xie.workbench.auth.AndroidUpdatePreparer$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            };
        }
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.example.xie.workbench.auth.AndroidUpdatePreparer$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AndroidUpdatePreparer.prepare$lambda$1((String) obj2);
                }
            };
        }
        return androidUpdatePreparer.prepare(appUpdate, function0, function1);
    }

    static final Unit prepare$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0223 A[Catch: all -> 0x02c9, TryCatch #3 {all -> 0x02c9, blocks: (B:76:0x0258, B:78:0x0267, B:80:0x0277, B:82:0x0285, B:85:0x028c, B:86:0x0295, B:87:0x0296, B:91:0x02af, B:92:0x02bb, B:93:0x02bc, B:94:0x02c8, B:99:0x021f, B:101:0x0223, B:102:0x023b, B:112:0x0230), top: B:98:0x021f }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0230 A[Catch: all -> 0x02c9, TryCatch #3 {all -> 0x02c9, blocks: (B:76:0x0258, B:78:0x0267, B:80:0x0277, B:82:0x0285, B:85:0x028c, B:86:0x0295, B:87:0x0296, B:91:0x02af, B:92:0x02bb, B:93:0x02bc, B:94:0x02c8, B:99:0x021f, B:101:0x0223, B:102:0x023b, B:112:0x0230), top: B:98:0x021f }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0267 A[Catch: all -> 0x02c9, TryCatch #3 {all -> 0x02c9, blocks: (B:76:0x0258, B:78:0x0267, B:80:0x0277, B:82:0x0285, B:85:0x028c, B:86:0x0295, B:87:0x0296, B:91:0x02af, B:92:0x02bb, B:93:0x02bc, B:94:0x02c8, B:99:0x021f, B:101:0x0223, B:102:0x023b, B:112:0x0230), top: B:98:0x021f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.File prepare(com.example.xie.workbench.auth.AppUpdate r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r25) {
        /*
            Method dump skipped, instructions count: 764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.AndroidUpdatePreparer.prepare(com.example.xie.workbench.auth.AppUpdate, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1):java.io.File");
    }

    static final Unit prepare$lambda$5(Function1 function1, int i) {
        function1.invoke("下载更新包 " + i + "%");
        return Unit.INSTANCE;
    }

    static final Unit prepare$lambda$6(Function1 function1, int i) {
        function1.invoke("正在准备安装 " + i + "%");
        return Unit.INSTANCE;
    }

    static final Unit prepare$lambda$7(Function1 function1, int i) {
        function1.invoke("下载完整包 " + i + "%");
        return Unit.INSTANCE;
    }
}
