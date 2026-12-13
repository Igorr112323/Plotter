package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.MessageBundle;

/* JADX INFO: compiled from: MotionJobStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0007HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionRecord;", "", "id", "", MessageBundle.TITLE_ENTRY, "phase", "acknowledged", "", "total", "note", "time", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getTitle", "getPhase", "getAcknowledged", "()I", "getTotal", "getNote", "getTime", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class MotionRecord {
    public static final int $stable = 0;
    private final int acknowledged;
    private final String id;
    private final String note;
    private final String phase;
    private final long time;
    private final String title;
    private final int total;

    public static /* synthetic */ MotionRecord copy$default(MotionRecord motionRecord, String str, String str2, String str3, int i, int i2, String str4, long j, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = motionRecord.id;
        }
        if ((i3 & 2) != 0) {
            str2 = motionRecord.title;
        }
        if ((i3 & 4) != 0) {
            str3 = motionRecord.phase;
        }
        if ((i3 & 8) != 0) {
            i = motionRecord.acknowledged;
        }
        if ((i3 & 16) != 0) {
            i2 = motionRecord.total;
        }
        if ((i3 & 32) != 0) {
            str4 = motionRecord.note;
        }
        if ((i3 & 64) != 0) {
            j = motionRecord.time;
        }
        long j2 = j;
        int i4 = i2;
        String str5 = str4;
        return motionRecord.copy(str, str2, str3, i, i4, str5, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPhase() {
        return this.phase;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getAcknowledged() {
        return this.acknowledged;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    public final MotionRecord copy(String id, String title, String phase, int acknowledged, int total, String note, long time) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(note, "note");
        return new MotionRecord(id, title, phase, acknowledged, total, note, time);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MotionRecord)) {
            return false;
        }
        MotionRecord motionRecord = (MotionRecord) other;
        return Intrinsics.areEqual(this.id, motionRecord.id) && Intrinsics.areEqual(this.title, motionRecord.title) && Intrinsics.areEqual(this.phase, motionRecord.phase) && this.acknowledged == motionRecord.acknowledged && this.total == motionRecord.total && Intrinsics.areEqual(this.note, motionRecord.note) && this.time == motionRecord.time;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.phase.hashCode()) * 31) + Integer.hashCode(this.acknowledged)) * 31) + Integer.hashCode(this.total)) * 31) + this.note.hashCode()) * 31) + Long.hashCode(this.time);
    }

    public String toString() {
        return "MotionRecord(id=" + this.id + ", title=" + this.title + ", phase=" + this.phase + ", acknowledged=" + this.acknowledged + ", total=" + this.total + ", note=" + this.note + ", time=" + this.time + ")";
    }

    public MotionRecord(String id, String title, String phase, int i, int i2, String note, long j) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(note, "note");
        this.id = id;
        this.title = title;
        this.phase = phase;
        this.acknowledged = i;
        this.total = i2;
        this.note = note;
        this.time = j;
    }

    public final int getAcknowledged() {
        return this.acknowledged;
    }

    public final String getId() {
        return this.id;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getPhase() {
        return this.phase;
    }

    public final long getTime() {
        return this.time;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTotal() {
        return this.total;
    }
}
