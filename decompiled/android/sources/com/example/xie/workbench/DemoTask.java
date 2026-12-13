package com.example.xie.workbench;

import androidx.core.app.NotificationCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.MessageBundle;

/* compiled from: WorkbenchState.kt */
@Metadata(m443d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\rHÆ\u0003J\t\u0010)\u001a\u00020\u000fHÆ\u0003J\t\u0010*\u001a\u00020\u000fHÆ\u0003Ji\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0003HÖ\u0001J\t\u00100\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 ¨\u00061"}, m444d2 = {"Lcom/example/xie/workbench/DemoTask;", "", "id", "", MessageBundle.TITLE_ENTRY, "", "draft", "Lcom/example/xie/workbench/EditorDraft;", NotificationCompat.CATEGORY_STATUS, "Lcom/example/xie/workbench/TaskStatus;", NotificationCompat.CATEGORY_PROGRESS, "time", "logs", "", "createdAtEpochMs", "", "updatedAtEpochMs", "<init>", "(ILjava/lang/String;Lcom/example/xie/workbench/EditorDraft;Lcom/example/xie/workbench/TaskStatus;ILjava/lang/String;Ljava/util/List;JJ)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getDraft", "()Lcom/example/xie/workbench/EditorDraft;", "getStatus", "()Lcom/example/xie/workbench/TaskStatus;", "getProgress", "getTime", "getLogs", "()Ljava/util/List;", "getCreatedAtEpochMs", "()J", "getUpdatedAtEpochMs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class DemoTask {
    public static final int $stable = 8;
    private final long createdAtEpochMs;
    private final EditorDraft draft;
    private final int id;
    private final List<String> logs;
    private final int progress;
    private final TaskStatus status;
    private final String time;
    private final String title;
    private final long updatedAtEpochMs;

    public static /* synthetic */ DemoTask copy$default(DemoTask demoTask, int i, String str, EditorDraft editorDraft, TaskStatus taskStatus, int i2, String str2, List list, long j, long j2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = demoTask.id;
        }
        if ((i3 & 2) != 0) {
            str = demoTask.title;
        }
        if ((i3 & 4) != 0) {
            editorDraft = demoTask.draft;
        }
        if ((i3 & 8) != 0) {
            taskStatus = demoTask.status;
        }
        if ((i3 & 16) != 0) {
            i2 = demoTask.progress;
        }
        if ((i3 & 32) != 0) {
            str2 = demoTask.time;
        }
        if ((i3 & 64) != 0) {
            list = demoTask.logs;
        }
        if ((i3 & 128) != 0) {
            j = demoTask.createdAtEpochMs;
        }
        if ((i3 & 256) != 0) {
            j2 = demoTask.updatedAtEpochMs;
        }
        long j3 = j2;
        long j4 = j;
        String str3 = str2;
        List list2 = list;
        int i4 = i2;
        EditorDraft editorDraft2 = editorDraft;
        return demoTask.copy(i, str, editorDraft2, taskStatus, i4, str3, list2, j4, j3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final EditorDraft getDraft() {
        return this.draft;
    }

    /* renamed from: component4, reason: from getter */
    public final TaskStatus getStatus() {
        return this.status;
    }

    /* renamed from: component5, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    public final List<String> component7() {
        return this.logs;
    }

    /* renamed from: component8, reason: from getter */
    public final long getCreatedAtEpochMs() {
        return this.createdAtEpochMs;
    }

    /* renamed from: component9, reason: from getter */
    public final long getUpdatedAtEpochMs() {
        return this.updatedAtEpochMs;
    }

    public final DemoTask copy(int id, String title, EditorDraft draft, TaskStatus status, int progress, String time, List<String> logs, long createdAtEpochMs, long updatedAtEpochMs) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(logs, "logs");
        return new DemoTask(id, title, draft, status, progress, time, logs, createdAtEpochMs, updatedAtEpochMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DemoTask)) {
            return false;
        }
        DemoTask demoTask = (DemoTask) other;
        return this.id == demoTask.id && Intrinsics.areEqual(this.title, demoTask.title) && Intrinsics.areEqual(this.draft, demoTask.draft) && this.status == demoTask.status && this.progress == demoTask.progress && Intrinsics.areEqual(this.time, demoTask.time) && Intrinsics.areEqual(this.logs, demoTask.logs) && this.createdAtEpochMs == demoTask.createdAtEpochMs && this.updatedAtEpochMs == demoTask.updatedAtEpochMs;
    }

    public int hashCode() {
        return (((((((((((((((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + this.draft.hashCode()) * 31) + this.status.hashCode()) * 31) + Integer.hashCode(this.progress)) * 31) + this.time.hashCode()) * 31) + this.logs.hashCode()) * 31) + Long.hashCode(this.createdAtEpochMs)) * 31) + Long.hashCode(this.updatedAtEpochMs);
    }

    public String toString() {
        return "DemoTask(id=" + this.id + ", title=" + this.title + ", draft=" + this.draft + ", status=" + this.status + ", progress=" + this.progress + ", time=" + this.time + ", logs=" + this.logs + ", createdAtEpochMs=" + this.createdAtEpochMs + ", updatedAtEpochMs=" + this.updatedAtEpochMs + ")";
    }

    public DemoTask(int i, String title, EditorDraft draft, TaskStatus status, int i2, String time, List<String> logs, long j, long j2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(logs, "logs");
        this.id = i;
        this.title = title;
        this.draft = draft;
        this.status = status;
        this.progress = i2;
        this.time = time;
        this.logs = logs;
        this.createdAtEpochMs = j;
        this.updatedAtEpochMs = j2;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final EditorDraft getDraft() {
        return this.draft;
    }

    public final TaskStatus getStatus() {
        return this.status;
    }

    public final int getProgress() {
        return this.progress;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ DemoTask(int r15, java.lang.String r16, com.example.xie.workbench.EditorDraft r17, com.example.xie.workbench.TaskStatus r18, int r19, java.lang.String r20, java.util.List r21, long r22, long r24, int r26, kotlin.jvm.internal.DefaultConstructorMarker r27) {
        /*
            r14 = this;
            r0 = r26
            r1 = r0 & 16
            if (r1 == 0) goto L9
            r1 = 0
            r7 = r1
            goto Lb
        L9:
            r7 = r19
        Lb:
            r1 = r0 & 32
            if (r1 == 0) goto L14
            java.lang.String r1 = "本次演示"
            r8 = r1
            goto L16
        L14:
            r8 = r20
        L16:
            r1 = r0 & 64
            if (r1 == 0) goto L23
            java.lang.String r1 = "创建演示任务；未发送任何设备指令"
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
            r9 = r1
            goto L25
        L23:
            r9 = r21
        L25:
            r1 = r0 & 128(0x80, float:1.8E-43)
            r2 = 0
            if (r1 == 0) goto L2d
            r10 = r2
            goto L2f
        L2d:
            r10 = r22
        L2f:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L3d
            r12 = r2
            r4 = r16
            r5 = r17
            r6 = r18
            r2 = r14
            r3 = r15
            goto L47
        L3d:
            r12 = r24
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
        L47:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.DemoTask.<init>(int, java.lang.String, com.example.xie.workbench.EditorDraft, com.example.xie.workbench.TaskStatus, int, java.lang.String, java.util.List, long, long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final String getTime() {
        return this.time;
    }

    public final List<String> getLogs() {
        return this.logs;
    }

    public final long getCreatedAtEpochMs() {
        return this.createdAtEpochMs;
    }

    public final long getUpdatedAtEpochMs() {
        return this.updatedAtEpochMs;
    }
}
