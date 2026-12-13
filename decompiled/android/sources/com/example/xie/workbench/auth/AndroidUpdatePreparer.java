package com.example.xie.workbench.auth;

import androidx.core.app.NotificationCompat;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AndroidUpdateInstaller.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00126\u0010\u0007\u001a2\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0004\u0012\u00020\f0\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00142\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\u0007\u001a2\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0004\u0012\u00020\f0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m444d2 = {"Lcom/example/xie/workbench/auth/AndroidUpdatePreparer;", "", "base", "Ljava/io/File;", "directory", "packageName", "", "download", "Lkotlin/Function5;", "", "Lkotlin/Function1;", "", "", "verify", "<init>", "(Ljava/io/File;Ljava/io/File;Ljava/lang/String;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function1;)V", "prepare", "release", "Lcom/example/xie/workbench/auth/AppUpdate;", "check", "Lkotlin/Function0;", NotificationCompat.CATEGORY_PROGRESS, "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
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
                    return Unit.INSTANCE;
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

    /* JADX WARN: Code duplicated, block: B:100:0x0230 A[Catch: all -> 0x02c9, TryCatch #3 {all -> 0x02c9, blocks: (B:106:0x0258, B:108:0x0267, B:110:0x0277, B:112:0x0285, B:115:0x028c, B:116:0x0295, B:117:0x0296, B:121:0x02af, B:122:0x02bb, B:123:0x02bc, B:124:0x02c8, B:97:0x021f, B:99:0x0223, B:102:0x023b, B:100:0x0230), top: B:140:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0267 A[Catch: all -> 0x02c9, TryCatch #3 {all -> 0x02c9, blocks: (B:106:0x0258, B:108:0x0267, B:110:0x0277, B:112:0x0285, B:115:0x028c, B:116:0x0295, B:117:0x0296, B:121:0x02af, B:122:0x02bb, B:123:0x02bc, B:124:0x02c8, B:97:0x021f, B:99:0x0223, B:102:0x023b, B:100:0x0230), top: B:140:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0223 A[Catch: all -> 0x02c9, TryCatch #3 {all -> 0x02c9, blocks: (B:106:0x0258, B:108:0x0267, B:110:0x0277, B:112:0x0285, B:115:0x028c, B:116:0x0295, B:117:0x0296, B:121:0x02af, B:122:0x02bb, B:123:0x02bc, B:124:0x02c8, B:97:0x021f, B:99:0x0223, B:102:0x023b, B:100:0x0230), top: B:140:0x021f }] */
    public final File prepare(AppUpdate release, Function0<Unit> check, final Function1<? super String, Unit> progress) throws Exception {
        boolean z;
        boolean z2;
        File file;
        File file2;
        File file3;
        Object obj;
        boolean z3;
        File[] fileArr;
        Function0<Unit> check2 = check;
        Intrinsics.checkNotNullParameter(release, "release");
        Intrinsics.checkNotNullParameter(check2, "check");
        Intrinsics.checkNotNullParameter(progress, "progress");
        if (new Regex("[a-fA-F0-9]{64}").matches(release.getSha256())) {
            long bytes = release.getBytes();
            if (1 <= bytes && bytes < 536870913) {
                this.directory.mkdirs();
                check2.invoke();
                File file4 = this.directory;
                String upperCase = release.getSha256().toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                File file5 = new File(file4, upperCase + ".apk");
                File[] fileArrListFiles = this.directory.listFiles();
                String str = "update.part";
                if (fileArrListFiles != null) {
                    ArrayList arrayList = new ArrayList();
                    int length = fileArrListFiles.length;
                    int i = 0;
                    while (i < length) {
                        File file6 = fileArrListFiles[i];
                        if (Intrinsics.areEqual(file6, file5)) {
                            fileArr = fileArrListFiles;
                        } else {
                            Regex regex = new Regex("[A-F0-9]{64}\\.apk");
                            String name = file6.getName();
                            fileArr = fileArrListFiles;
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            if (regex.matches(name) || SetsKt.setOf((Object[]) new String[]{"update.part", "update.jgpatch", "target.part"}).contains(file6.getName())) {
                                arrayList.add(file6);
                            }
                        }
                        i++;
                        fileArrListFiles = fileArr;
                    }
                    z = true;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((File) it.next()).delete();
                    }
                } else {
                    z = true;
                }
                if (file5.isFile() && file5.length() == release.getBytes()) {
                    z2 = z;
                    if (StringsKt.equals(AndroidDelta.INSTANCE.hash(file5, check2), release.getSha256(), z2)) {
                        try {
                            this.verify.invoke(file5);
                            return file5;
                        } catch (Exception e) {
                            file5.delete();
                            throw e;
                        }
                    }
                } else {
                    z2 = z;
                }
                if (file5.exists() && !file5.delete()) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                long usableSpace = this.directory.getUsableSpace();
                long bytes2 = release.getBytes();
                DeltaUpdate delta = release.getDelta();
                if (usableSpace <= bytes2 + (delta != null ? delta.getBytes() : 0L) + 16777216) {
                    throw new IllegalArgumentException("存储空间不足，请清理后重试".toString());
                }
                File file7 = new File(this.directory, "update.jgpatch");
                File file8 = new File(this.directory, "target.part");
                try {
                    DeltaUpdate delta2 = release.getDelta();
                    try {
                        if (delta2 != null && this.base.isFile() && delta2.getBaselines().contains(AndroidDelta.INSTANCE.hash(this.base, check2))) {
                            try {
                                file = file7;
                                try {
                                    try {
                                        this.download.invoke(delta2.getDownloadUrl(), file, Long.valueOf(delta2.getBytes()), delta2.getSha256(), new Function1() { // from class: com.example.xie.workbench.auth.AndroidUpdatePreparer$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj2) {
                                                return AndroidUpdatePreparer.prepare$lambda$5(progress, ((Integer) obj2).intValue());
                                            }
                                        });
                                        file3 = file5;
                                        try {
                                            boolean z4 = z2;
                                            try {
                                                file2 = file8;
                                                try {
                                                    try {
                                                        file3 = file3;
                                                        str = "update.part";
                                                        obj = "Failed requirement.";
                                                        z3 = z4;
                                                        try {
                                                            AndroidDelta.INSTANCE.restore(file, this.base, file2, release.getSha256(), release.getBytes(), this.packageName, release.getVersion(), check2, new Function1() { // from class: com.example.xie.workbench.auth.AndroidUpdatePreparer$$ExternalSyntheticLambda1
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj2) {
                                                                    return AndroidUpdatePreparer.prepare$lambda$6(progress, ((Integer) obj2).intValue());
                                                                }
                                                            });
                                                            file = file;
                                                            check2 = check2;
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                            file = file;
                                                            check2 = check2;
                                                            try {
                                                                if (e instanceof CancellationException) {
                                                                    throw e;
                                                                }
                                                                check2.invoke();
                                                                file2.delete();
                                                                progress.invoke("更新包不适用，正在下载完整包…");
                                                                file8 = file2;
                                                                this.download.invoke(release.getDownloadUrl(), file8, Long.valueOf(release.getBytes()), release.getSha256(), new Function1() { // from class: com.example.xie.workbench.auth.AndroidUpdatePreparer$$ExternalSyntheticLambda2
                                                                    @Override // kotlin.jvm.functions.Function1
                                                                    public final Object invoke(Object obj2) {
                                                                        return AndroidUpdatePreparer.prepare$lambda$7(progress, ((Integer) obj2).intValue());
                                                                    }
                                                                });
                                                                file2 = file8;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                file.delete();
                                                                file2.delete();
                                                                new File(this.directory, str).delete();
                                                                throw th;
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            file = file;
                                                            file.delete();
                                                            file2.delete();
                                                            new File(this.directory, str).delete();
                                                            throw th;
                                                        }
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        str = "update.part";
                                                        obj = "Failed requirement.";
                                                        z3 = z4;
                                                        if (e instanceof CancellationException) {
                                                            throw e;
                                                        }
                                                        check2.invoke();
                                                        file2.delete();
                                                        progress.invoke("更新包不适用，正在下载完整包…");
                                                        file8 = file2;
                                                        this.download.invoke(release.getDownloadUrl(), file8, Long.valueOf(release.getBytes()), release.getSha256(), new Function1() { // from class: com.example.xie.workbench.auth.AndroidUpdatePreparer$$ExternalSyntheticLambda2
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj2) {
                                                                return AndroidUpdatePreparer.prepare$lambda$7(progress, ((Integer) obj2).intValue());
                                                            }
                                                        });
                                                        file2 = file8;
                                                        check2.invoke();
                                                        if (file2.length() == release.getBytes()) {
                                                        }
                                                        throw new IllegalArgumentException("更新文件校验失败，请重试".toString());
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        str = "update.part";
                                                    }
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    str = "update.part";
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    str = "update.part";
                                                }
                                            } catch (Exception e5) {
                                                e = e5;
                                                str = "update.part";
                                                file2 = file8;
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            file3 = file3;
                                            file2 = file8;
                                            check2 = check2;
                                            obj = "Failed requirement.";
                                            z3 = z2;
                                            if (e instanceof CancellationException) {
                                                throw e;
                                            }
                                            check2.invoke();
                                            file2.delete();
                                            progress.invoke("更新包不适用，正在下载完整包…");
                                            file8 = file2;
                                            this.download.invoke(release.getDownloadUrl(), file8, Long.valueOf(release.getBytes()), release.getSha256(), new Function1() { // from class: com.example.xie.workbench.auth.AndroidUpdatePreparer$$ExternalSyntheticLambda2
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj2) {
                                                    return AndroidUpdatePreparer.prepare$lambda$7(progress, ((Integer) obj2).intValue());
                                                }
                                            });
                                            file2 = file8;
                                            check2.invoke();
                                            if (file2.length() == release.getBytes()) {
                                            }
                                            throw new IllegalArgumentException("更新文件校验失败，请重试".toString());
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        file3 = file5;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    str = "update.part";
                                    file2 = file8;
                                    file.delete();
                                    file2.delete();
                                    new File(this.directory, str).delete();
                                    throw th;
                                }
                            } catch (Exception e8) {
                                e = e8;
                                file3 = file5;
                                file = file7;
                            }
                            check2.invoke();
                            if (file2.length() == release.getBytes() || !StringsKt.equals(AndroidDelta.INSTANCE.hash(file2, check2), release.getSha256(), z3)) {
                                throw new IllegalArgumentException("更新文件校验失败，请重试".toString());
                            }
                            this.verify.invoke(file2);
                            check2.invoke();
                            if (file3.exists() && !file3.delete()) {
                                throw new IllegalArgumentException(obj.toString());
                            }
                            File file9 = file3;
                            if (!file2.renameTo(file9)) {
                                throw new IllegalArgumentException("无法保存更新文件，请检查存储空间".toString());
                            }
                            file.delete();
                            file2.delete();
                            new File(this.directory, str).delete();
                            return file9;
                        }
                        file3 = file5;
                        str = "update.part";
                        file = file7;
                        file2 = file8;
                        check2 = check2;
                        obj = "Failed requirement.";
                        z3 = z2;
                        this.download.invoke(release.getDownloadUrl(), file8, Long.valueOf(release.getBytes()), release.getSha256(), new Function1() { // from class: com.example.xie.workbench.auth.AndroidUpdatePreparer$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return AndroidUpdatePreparer.prepare$lambda$7(progress, ((Integer) obj2).intValue());
                            }
                        });
                        file2 = file8;
                        check2.invoke();
                        if (file2.length() == release.getBytes()) {
                        }
                        throw new IllegalArgumentException("更新文件校验失败，请重试".toString());
                    } catch (Throwable th6) {
                        th = th6;
                        file2 = file8;
                        file.delete();
                        file2.delete();
                        new File(this.directory, str).delete();
                        throw th;
                    }
                    file8 = file2;
                } catch (Throwable th7) {
                    th = th7;
                    str = "update.part";
                    file = file7;
                }
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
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
