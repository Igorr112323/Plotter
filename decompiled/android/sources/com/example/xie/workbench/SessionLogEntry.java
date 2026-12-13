package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionLog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0005J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, m444d2 = {"Lcom/example/xie/workbench/SessionLogEntry;", "", "number", "", "time", "", "category", "detail", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNumber", "()I", "getTime", "()Ljava/lang/String;", "getCategory", "getDetail", "line", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class SessionLogEntry {
    public static final int $stable = 0;
    private final String category;
    private final String detail;
    private final int number;
    private final String time;

    public static /* synthetic */ SessionLogEntry copy$default(SessionLogEntry sessionLogEntry, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sessionLogEntry.number;
        }
        if ((i2 & 2) != 0) {
            str = sessionLogEntry.time;
        }
        if ((i2 & 4) != 0) {
            str2 = sessionLogEntry.category;
        }
        if ((i2 & 8) != 0) {
            str3 = sessionLogEntry.detail;
        }
        return sessionLogEntry.copy(i, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getNumber() {
        return this.number;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    public final SessionLogEntry copy(int number, String time, String category, String detail) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(detail, "detail");
        return new SessionLogEntry(number, time, category, detail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionLogEntry)) {
            return false;
        }
        SessionLogEntry sessionLogEntry = (SessionLogEntry) other;
        return this.number == sessionLogEntry.number && Intrinsics.areEqual(this.time, sessionLogEntry.time) && Intrinsics.areEqual(this.category, sessionLogEntry.category) && Intrinsics.areEqual(this.detail, sessionLogEntry.detail);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.number) * 31) + this.time.hashCode()) * 31) + this.category.hashCode()) * 31) + this.detail.hashCode();
    }

    public String toString() {
        return "SessionLogEntry(number=" + this.number + ", time=" + this.time + ", category=" + this.category + ", detail=" + this.detail + ")";
    }

    public SessionLogEntry(int i, String time, String category, String detail) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.number = i;
        this.time = time;
        this.category = category;
        this.detail = detail;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final int getNumber() {
        return this.number;
    }

    public final String getTime() {
        return this.time;
    }

    public final String line() {
        return this.time + " [" + this.category + "] " + this.detail;
    }
}
