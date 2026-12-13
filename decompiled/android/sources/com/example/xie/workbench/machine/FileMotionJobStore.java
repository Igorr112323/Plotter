package com.example.xie.workbench.machine;

import android.util.AtomicFile;
import com.example.xie.workbench.LoginSecretCipher;
import com.example.xie.workbench.SessionLog;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.MessageBundle;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: MotionJobStore.kt */
@Metadata(m443d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0001-B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0018\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0012\u0010 \u001a\u0004\u0018\u00010\u00192\u0006\u0010!\u001a\u00020\rH\u0016J\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0019H\u0016J(\u0010#\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\rH\u0016J \u0010(\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010%\u001a\u00020&2\u0006\u0010)\u001a\u00020\rH\u0016J\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, m444d2 = {"Lcom/example/xie/workbench/machine/FileMotionJobStore;", "Lcom/example/xie/workbench/machine/MotionJobStore;", "directory", "Ljava/io/File;", "cipher", "Lcom/example/xie/workbench/LoginSecretCipher;", "<init>", "(Ljava/io/File;Lcom/example/xie/workbench/LoginSecretCipher;)V", "verifiedProgram", "Lcom/example/xie/workbench/machine/FileMotionJobStore$VerifiedProgram;", "file", "Landroid/util/AtomicFile;", "id", "", "suffix", "write", "", "json", "Lorg/json/JSONObject;", "read", "prepare", "plan", "Lcom/example/xie/workbench/machine/MotionPlan;", "verify", "recoveryRecord", "Lcom/example/xie/workbench/machine/InterruptedPageRecord;", "page", "Lcom/example/xie/workbench/machine/PendingPage;", "takeoverRecord", "readRecovery", "alreadyEnded", "", "pendingRecovery", "connection", "finishRecovery", "record", "phase", "acknowledged", "", "note", "recordDiagnostic", "detail", "history", "", "Lcom/example/xie/workbench/machine/MotionRecord;", "VerifiedProgram", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class FileMotionJobStore implements MotionJobStore {
    public static final int $stable = 8;
    private final LoginSecretCipher cipher;
    private final File directory;
    private VerifiedProgram verifiedProgram;

    /* compiled from: MotionJobStore.kt */
    @Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m444d2 = {"Lcom/example/xie/workbench/machine/FileMotionJobStore$VerifiedProgram;", "", "plan", "Lcom/example/xie/workbench/machine/MotionPlan;", "encoded", "", "json", "", "<init>", "(Lcom/example/xie/workbench/machine/MotionPlan;[BLjava/lang/String;)V", "getPlan", "()Lcom/example/xie/workbench/machine/MotionPlan;", "getEncoded", "()[B", "getJson", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class VerifiedProgram {
        private final byte[] encoded;
        private final String json;
        private final MotionPlan plan;

        public static /* synthetic */ VerifiedProgram copy$default(VerifiedProgram verifiedProgram, MotionPlan motionPlan, byte[] bArr, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                motionPlan = verifiedProgram.plan;
            }
            if ((i & 2) != 0) {
                bArr = verifiedProgram.encoded;
            }
            if ((i & 4) != 0) {
                str = verifiedProgram.json;
            }
            return verifiedProgram.copy(motionPlan, bArr, str);
        }

        /* renamed from: component1, reason: from getter */
        public final MotionPlan getPlan() {
            return this.plan;
        }

        /* renamed from: component2, reason: from getter */
        public final byte[] getEncoded() {
            return this.encoded;
        }

        /* renamed from: component3, reason: from getter */
        public final String getJson() {
            return this.json;
        }

        public final VerifiedProgram copy(MotionPlan plan, byte[] encoded, String json) {
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(encoded, "encoded");
            Intrinsics.checkNotNullParameter(json, "json");
            return new VerifiedProgram(plan, encoded, json);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VerifiedProgram)) {
                return false;
            }
            VerifiedProgram verifiedProgram = (VerifiedProgram) other;
            return Intrinsics.areEqual(this.plan, verifiedProgram.plan) && Intrinsics.areEqual(this.encoded, verifiedProgram.encoded) && Intrinsics.areEqual(this.json, verifiedProgram.json);
        }

        public int hashCode() {
            return (((this.plan.hashCode() * 31) + Arrays.hashCode(this.encoded)) * 31) + this.json.hashCode();
        }

        public String toString() {
            return "VerifiedProgram(plan=" + this.plan + ", encoded=" + Arrays.toString(this.encoded) + ", json=" + this.json + ")";
        }

        public VerifiedProgram(MotionPlan plan, byte[] encoded, String json) {
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(encoded, "encoded");
            Intrinsics.checkNotNullParameter(json, "json");
            this.plan = plan;
            this.encoded = encoded;
            this.json = json;
        }

        public final byte[] getEncoded() {
            return this.encoded;
        }

        public final String getJson() {
            return this.json;
        }

        public final MotionPlan getPlan() {
            return this.plan;
        }
    }

    public FileMotionJobStore(File directory, LoginSecretCipher cipher) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.directory = directory;
        this.cipher = cipher;
    }

    private final AtomicFile file(String id, String suffix) {
        if (new Regex("[a-f0-9]{32}").matches(id)) {
            return new AtomicFile(new File(this.directory, id + "." + suffix));
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private final void write(AtomicFile file, JSONObject json) {
        if (!this.directory.exists() && !this.directory.mkdirs()) {
            throw new IllegalStateException("无法建立真实任务目录".toString());
        }
        String jSONObject = json.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
        byte[] bytes = jSONObject.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        if (bytes.length > 4194304) {
            throw new IllegalArgumentException("真实任务文件过大".toString());
        }
        try {
            byte[] bytes2 = this.cipher.encrypt(bytes).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
            FileOutputStream startWrite = file.startWrite();
            try {
                startWrite.write(bytes2);
                startWrite.getFD().sync();
                file.finishWrite(startWrite);
                if (Arrays.equals(file.readFully(), bytes2)) {
                } else {
                    throw new IllegalStateException("任务文件提交未完成".toString());
                }
            } catch (Exception e) {
                file.failWrite(startWrite);
                throw e;
            }
        } catch (Throwable th) {
            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
            throw th;
        }
    }

    private final JSONObject read(AtomicFile file) {
        if (file.getBaseFile().length() > 8388608) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        LoginSecretCipher loginSecretCipher = this.cipher;
        byte[] readFully = file.readFully();
        Intrinsics.checkNotNullExpressionValue(readFully, "readFully(...)");
        byte[] decrypt = loginSecretCipher.decrypt(new String(readFully, Charsets.UTF_8));
        try {
            return new JSONObject(new String(decrypt, Charsets.UTF_8));
        } finally {
            ArraysKt.fill$default(decrypt, (byte) 0, 0, 0, 6, (Object) null);
        }
    }

    @Override // com.example.xie.workbench.machine.MotionJobStore
    public synchronized void prepare(MotionPlan plan) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        AtomicFile file = file(plan.getId(), "program");
        if (file.getBaseFile().exists()) {
            throw new IllegalStateException("任务编号已存在，不能覆盖".toString());
        }
        JSONObject json = plan.json();
        Intrinsics.checkNotNullExpressionValue(json, "json(...)");
        write(file, json);
        verify(plan);
        record(plan, "PREPARED", 0, "完整程序已落盘，尚未申请许可/发送");
    }

    @Override // com.example.xie.workbench.machine.MotionJobStore
    public synchronized void verify(MotionPlan plan) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        AtomicFile file = file(plan.getId(), "program");
        if (file.getBaseFile().length() > 8388608) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        byte[] readFully = file.readFully();
        String jSONObject = plan.json().toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
        VerifiedProgram verifiedProgram = this.verifiedProgram;
        if (verifiedProgram != null && verifiedProgram.getPlan() == plan && Intrinsics.areEqual(verifiedProgram.getJson(), jSONObject) && Arrays.equals(verifiedProgram.getEncoded(), readFully)) {
            return;
        }
        LoginSecretCipher loginSecretCipher = this.cipher;
        Intrinsics.checkNotNull(readFully);
        byte[] decrypt = loginSecretCipher.decrypt(new String(readFully, Charsets.UTF_8));
        try {
            JSONObject jSONObject2 = new JSONObject(new String(decrypt, Charsets.UTF_8));
            ArraysKt.fill$default(decrypt, (byte) 0, 0, 0, 6, (Object) null);
            JSONArray jSONArray = jSONObject2.getJSONArray("lines");
            IntRange until = RangesKt.until(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
            Iterator<Integer> it = until.iterator();
            while (it.hasNext()) {
                arrayList.add(jSONArray.getString(((IntIterator) it).nextInt()));
            }
            ArrayList arrayList2 = arrayList;
            if (!Intrinsics.areEqual(jSONObject2.toString(), jSONObject) || !Intrinsics.areEqual(arrayList2, plan.getLines()) || !Intrinsics.areEqual(WritePermitVerifier.INSTANCE.programHash(arrayList2), plan.getHash())) {
                throw new IllegalStateException("任务文件与待授权内容不符，停止输出".toString());
            }
            this.verifiedProgram = new VerifiedProgram(plan, readFully, jSONObject);
        } catch (Throwable th) {
            ArraysKt.fill$default(decrypt, (byte) 0, 0, 0, 6, (Object) null);
            throw th;
        }
    }

    @Override // com.example.xie.workbench.machine.MotionJobStore
    public synchronized InterruptedPageRecord recoveryRecord(PendingPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return readRecovery(page, false);
    }

    @Override // com.example.xie.workbench.machine.MotionJobStore
    public synchronized InterruptedPageRecord takeoverRecord(PendingPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return readRecovery(page, true);
    }

    private final InterruptedPageRecord readRecovery(PendingPage page, boolean alreadyEnded) {
        try {
            JSONObject read = read(file(page.getJobId(), "program"));
            JSONObject read2 = read(file(page.getJobId(), "state"));
            JSONArray jSONArray = read.getJSONArray("lines");
            IntRange until = RangesKt.until(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
            Iterator<Integer> it = until.iterator();
            while (it.hasNext()) {
                arrayList.add(jSONArray.getString(((IntIterator) it).nextInt()));
            }
            ArrayList arrayList2 = arrayList;
            if (read.getInt("version") != 1 || !Intrinsics.areEqual(read.getString("id"), page.getJobId()) || !Intrinsics.areEqual(read2.getString("id"), page.getJobId())) {
                throw new IllegalStateException("Check failed.");
            }
            if (!StringsKt.equals(read.getString("programSha256"), page.getHash(), true) || !StringsKt.equals(WritePermitVerifier.INSTANCE.programHash(arrayList2), page.getHash(), true)) {
                throw new IllegalStateException("Check failed.");
            }
            if (arrayList2.size() == page.getTotal() && read2.getInt("total") == page.getTotal()) {
                int total = page.getTotal();
                int i = read2.getInt("ack");
                if (i >= 0 && i <= total) {
                    if (!alreadyEnded && (SetsKt.setOf((Object[]) new String[]{"COMPLETED", "DENIED"}).contains(read2.getString("phase")) || read2.optBoolean("recovered"))) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (!read.getBoolean("isTrialWrite") && read.isNull("recoveryFor")) {
                        String string = read.getString("pathHash");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        if (!StringsKt.isBlank(string)) {
                            if (!SetsKt.setOf((Object[]) new String[]{"MobileNOTE", "MobileGRID", "MobileFONDANT"}).contains(read.getString("source"))) {
                                throw new IllegalStateException("Check failed.");
                            }
                            String string2 = read.getString("connection");
                            Intrinsics.checkNotNull(string2);
                            if (!StringsKt.isBlank(string2)) {
                                String string3 = read.getString(MessageBundle.TITLE_ENTRY);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                return new InterruptedPageRecord(page, string3, string2, read2.getInt("ack"));
                            }
                            throw new IllegalStateException("Check failed.");
                        }
                    }
                    throw new IllegalStateException("Check failed.");
                }
            }
            throw new IllegalStateException("Check failed.");
        } catch (Exception e) {
            throw new IllegalStateException("本机原任务记录缺失或不匹配，未结束旧任务；请在原手机核对，勿卸载或清除数据", e);
        }
    }

    @Override // com.example.xie.workbench.machine.MotionJobStore
    public synchronized InterruptedPageRecord pendingRecovery(String connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        List<MotionRecord> history = history();
        ArrayList<MotionRecord> arrayList = new ArrayList();
        for (Object obj : history) {
            if (Intrinsics.areEqual(((MotionRecord) obj).getPhase(), "INTERRUPTED")) {
                arrayList.add(obj);
            }
        }
        for (MotionRecord motionRecord : arrayList) {
            if (!read(file(motionRecord.getId(), "state")).optBoolean("recovered")) {
                JSONObject read = read(file(motionRecord.getId(), "program"));
                if (!read.optBoolean("isTrialWrite") && read.isNull("recoveryFor") && SetsKt.setOf((Object[]) new String[]{"MobileNOTE", "MobileGRID", "MobileFONDANT"}).contains(read.optString("source"))) {
                    String id = motionRecord.getId();
                    String string = read.getString("programSha256");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    InterruptedPageRecord recoveryRecord = recoveryRecord(new PendingPage(id, string, motionRecord.getTotal(), false, false, false, 56, null));
                    if (recoveryRecord.matchesConnection(connection)) {
                        return recoveryRecord;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.example.xie.workbench.machine.MotionJobStore
    public synchronized void finishRecovery(InterruptedPageRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        if (!Intrinsics.areEqual(recoveryRecord(record.getPage()), record)) {
            throw new IllegalStateException("旧任务状态已改变，请重新核对".toString());
        }
        AtomicFile file = file(record.getPage().getJobId(), "state");
        JSONObject put = read(file).put("phase", "INTERRUPTED").put("recovered", true).put("note", "异常任务已自动结束，下次书写时同步结束记录，不再续写").put("time", System.currentTimeMillis());
        Intrinsics.checkNotNullExpressionValue(put, "put(...)");
        write(file, put);
    }

    @Override // com.example.xie.workbench.machine.MotionJobStore
    public synchronized void record(MotionPlan plan, String phase, int acknowledged, String note) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(note, "note");
        if (acknowledged < 0 || acknowledged > plan.getLines().size()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        AtomicFile file = file(plan.getId(), "state");
        JSONObject put = new JSONObject().put("id", plan.getId()).put(MessageBundle.TITLE_ENTRY, plan.getTitle()).put("phase", phase).put("ack", acknowledged).put("total", plan.getLines().size()).put("note", note).put("time", System.currentTimeMillis());
        Intrinsics.checkNotNullExpressionValue(put, "put(...)");
        write(file, put);
    }

    @Override // com.example.xie.workbench.machine.MotionJobStore
    public synchronized void recordDiagnostic(MotionPlan plan, int acknowledged, String detail) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(detail, "detail");
        if (acknowledged < 0 || acknowledged > plan.getLines().size()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        AtomicFile file = file(plan.getId(), "diagnostic");
        JSONObject put = new JSONObject().put("id", plan.getId()).put("ack", acknowledged).put("version", MotionController.DIAGNOSTIC_VERSION).put("time", System.currentTimeMillis()).put("detail", StringsKt.takeLast(SessionLog.INSTANCE.redact$app(detail), 65536));
        Intrinsics.checkNotNullExpressionValue(put, "put(...)");
        write(file, put);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0139 A[Catch: all -> 0x013f, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0017, B:10:0x0028, B:12:0x002b, B:15:0x002e, B:17:0x003f, B:19:0x0049, B:20:0x005c, B:22:0x0062, B:31:0x010a, B:35:0x012c, B:36:0x0111, B:42:0x0100, B:44:0x0133, B:46:0x0139, B:24:0x0069, B:27:0x00b5, B:29:0x00dd, B:30:0x00e7), top: B:3:0x0003, inners: #0 }] */
    @Override // com.example.xie.workbench.machine.MotionJobStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.util.List<com.example.xie.workbench.machine.MotionRecord> history() {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.FileMotionJobStore.history():java.util.List");
    }
}
