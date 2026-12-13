package com.example.xie.workbench.storage;

import android.util.AtomicFile;
import com.example.xie.workbench.storage.FileWorkbenchStore;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.ByteStreamsKt;
import kotlin.p010io.CloseableKt;
import kotlin.text.Charsets;
import org.bouncycastle.cms.CMSAttributeTableGenerator;
import org.json.JSONObject;

/* compiled from: FileWorkbenchStore.kt */
@Metadata(m443d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\fH\u0002J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0007H\u0002J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m444d2 = {"Lcom/example/xie/workbench/storage/FileWorkbenchStore;", "Lcom/example/xie/workbench/storage/WorkbenchStore;", "directory", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "primary", "Landroid/util/AtomicFile;", "previous", "writable", "", "lastGood", "", "needsRepair", "load", "Lcom/example/xie/workbench/storage/StoreLoad;", "save", "", "snapshot", "Lcom/example/xie/workbench/storage/WorkbenchSnapshot;", "writeAtomic", "file", "bytes", "readBounded", "unpack", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class FileWorkbenchStore implements WorkbenchStore {
    public static final int MAX_BYTES = 33554432;
    private final File directory;
    private byte[] lastGood;
    private boolean needsRepair;
    private final AtomicFile previous;
    private final AtomicFile primary;
    private boolean writable;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public FileWorkbenchStore(File directory) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        this.directory = directory;
        this.primary = new AtomicFile(new File(directory, "workbench.json"));
        this.previous = new AtomicFile(new File(directory, "workbench.previous.json"));
    }

    @Override // com.example.xie.workbench.storage.WorkbenchStore
    public synchronized StoreLoad load() {
        boolean z;
        this.writable = false;
        this.lastGood = null;
        this.needsRepair = false;
        try {
            try {
                if (!this.primary.getBaseFile().exists() && !new File(this.directory, "workbench.json.bak").exists()) {
                    z = false;
                    boolean z2 = !this.previous.getBaseFile().exists() || new File(this.directory, "workbench.previous.json.bak").exists();
                    if (z && !z2) {
                        this.writable = true;
                        return new StoreLoad(null, null, 2, null);
                    }
                    byte[] readBounded = readBounded(this.primary);
                    WorkbenchSnapshot unpack = unpack(readBounded);
                    this.lastGood = readBounded;
                    this.writable = true;
                    return new StoreLoad(unpack, null, 2, null);
                }
                byte[] readBounded2 = readBounded(this.primary);
                WorkbenchSnapshot unpack2 = unpack(readBounded2);
                this.lastGood = readBounded2;
                this.writable = true;
                return new StoreLoad(unpack2, null, 2, null);
            } catch (Exception e) {
                try {
                    try {
                        byte[] readBounded3 = readBounded(this.previous);
                        WorkbenchSnapshot unpack3 = unpack(readBounded3);
                        this.lastGood = readBounded3;
                        this.writable = true;
                        this.needsRepair = true;
                        return new StoreLoad(unpack3, "本地数据异常，已恢复上一次完整保存；最近一次修改可能需要检查。");
                    } catch (UnsupportedStoreVersion e2) {
                        throw e2;
                    }
                } catch (Exception unused) {
                    throw new IOException("无法读取本地数据，原文件已保留，停止自动覆盖。请先备份并检查存储。", e);
                }
            }
        } catch (UnsupportedStoreVersion e3) {
            throw e3;
        }
        z = true;
        if (this.previous.getBaseFile().exists()) {
        }
        if (z) {
        }
    }

    @Override // com.example.xie.workbench.storage.WorkbenchStore
    public synchronized void save(WorkbenchSnapshot snapshot) {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        if (!this.writable) {
            throw new IllegalStateException("本地数据尚未成功读取，禁止覆盖".toString());
        }
        if (!this.directory.exists() && !this.directory.mkdirs()) {
            throw new IOException("无法创建本地数据目录");
        }
        String encode = WorkbenchJson.INSTANCE.encode(snapshot);
        WorkbenchJson.INSTANCE.decode(encode);
        JSONObject put = new JSONObject().put("payload", encode);
        Companion companion = INSTANCE;
        byte[] bytes = encode.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String jSONObject = put.put("sha256", companion.digest(bytes)).toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
        byte[] bytes2 = jSONObject.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        if (bytes2.length > 33554432) {
            throw new IOException("本地数据超过当前版本容量限制，请先备份数据");
        }
        if (this.needsRepair || (bArr = this.lastGood) == null || !Arrays.equals(bArr, bytes2)) {
            byte[] bArr2 = this.lastGood;
            if (bArr2 != null) {
                writeAtomic(this.previous, bArr2);
            }
            writeAtomic(this.primary, bytes2);
            this.lastGood = bytes2;
            this.needsRepair = false;
        }
    }

    private final void writeAtomic(AtomicFile file, byte[] bytes) {
        FileOutputStream startWrite = file.startWrite();
        try {
            startWrite.write(bytes);
            startWrite.getFD().sync();
            file.finishWrite(startWrite);
            if (!Arrays.equals(readBounded(file), bytes)) {
                throw new IOException("本地文件提交未完成，请重试保存");
            }
        } catch (Exception e) {
            file.failWrite(startWrite);
            throw e;
        }
    }

    private final byte[] readBounded(AtomicFile file) {
        FileInputStream openRead = file.openRead();
        try {
            FileInputStream fileInputStream = openRead;
            if (fileInputStream.getChannel().size() > 33554432) {
                throw new IOException("本地数据文件过大");
            }
            Intrinsics.checkNotNull(fileInputStream);
            byte[] readBytes = ByteStreamsKt.readBytes(fileInputStream);
            CloseableKt.closeFinally(openRead, null);
            return readBytes;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(openRead, th);
                throw th2;
            }
        }
    }

    private final WorkbenchSnapshot unpack(byte[] bytes) {
        JSONObject jSONObject = new JSONObject(new String(bytes, Charsets.UTF_8));
        String string = jSONObject.getString("payload");
        String string2 = jSONObject.getString("sha256");
        Companion companion = INSTANCE;
        Intrinsics.checkNotNull(string);
        byte[] bytes2 = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        if (!Intrinsics.areEqual(string2, companion.digest(bytes2))) {
            throw new IOException("本地数据校验失败");
        }
        return WorkbenchJson.INSTANCE.decode(string);
    }

    /* compiled from: FileWorkbenchStore.kt */
    @Metadata(m443d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m444d2 = {"Lcom/example/xie/workbench/storage/FileWorkbenchStore$Companion;", "", "<init>", "()V", "MAX_BYTES", "", CMSAttributeTableGenerator.DIGEST, "", "bytes", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        static final CharSequence digest$lambda$0(byte b) {
            String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        public final String digest(byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(bytes);
            Intrinsics.checkNotNullExpressionValue(digest, "digest(...)");
            return ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.xie.workbench.storage.FileWorkbenchStore$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FileWorkbenchStore.Companion.digest$lambda$0(((Byte) obj).byteValue());
                }
            }, 30, (Object) null);
        }
    }
}
