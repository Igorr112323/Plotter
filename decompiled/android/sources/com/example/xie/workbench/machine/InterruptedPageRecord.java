package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.MessageBundle;

/* JADX INFO: compiled from: MotionJobStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\bHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, m444d2 = {"Lcom/example/xie/workbench/machine/InterruptedPageRecord;", "", "page", "Lcom/example/xie/workbench/machine/PendingPage;", MessageBundle.TITLE_ENTRY, "", "connectionKey", "acknowledged", "", "<init>", "(Lcom/example/xie/workbench/machine/PendingPage;Ljava/lang/String;Ljava/lang/String;I)V", "getPage", "()Lcom/example/xie/workbench/machine/PendingPage;", "getTitle", "()Ljava/lang/String;", "getConnectionKey", "getAcknowledged", "()I", "matchesConnection", "", "current", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class InterruptedPageRecord {
    public static final int $stable = 0;
    private final int acknowledged;
    private final String connectionKey;
    private final PendingPage page;
    private final String title;

    public static /* synthetic */ InterruptedPageRecord copy$default(InterruptedPageRecord interruptedPageRecord, PendingPage pendingPage, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            pendingPage = interruptedPageRecord.page;
        }
        if ((i2 & 2) != 0) {
            str = interruptedPageRecord.title;
        }
        if ((i2 & 4) != 0) {
            str2 = interruptedPageRecord.connectionKey;
        }
        if ((i2 & 8) != 0) {
            i = interruptedPageRecord.acknowledged;
        }
        return interruptedPageRecord.copy(pendingPage, str, str2, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PendingPage getPage() {
        return this.page;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConnectionKey() {
        return this.connectionKey;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getAcknowledged() {
        return this.acknowledged;
    }

    public final InterruptedPageRecord copy(PendingPage page, String title, String connectionKey, int acknowledged) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(connectionKey, "connectionKey");
        return new InterruptedPageRecord(page, title, connectionKey, acknowledged);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InterruptedPageRecord)) {
            return false;
        }
        InterruptedPageRecord interruptedPageRecord = (InterruptedPageRecord) other;
        return Intrinsics.areEqual(this.page, interruptedPageRecord.page) && Intrinsics.areEqual(this.title, interruptedPageRecord.title) && Intrinsics.areEqual(this.connectionKey, interruptedPageRecord.connectionKey) && this.acknowledged == interruptedPageRecord.acknowledged;
    }

    public int hashCode() {
        return (((((this.page.hashCode() * 31) + this.title.hashCode()) * 31) + this.connectionKey.hashCode()) * 31) + Integer.hashCode(this.acknowledged);
    }

    public String toString() {
        return "InterruptedPageRecord(page=" + this.page + ", title=" + this.title + ", connectionKey=" + this.connectionKey + ", acknowledged=" + this.acknowledged + ")";
    }

    public InterruptedPageRecord(PendingPage page, String title, String connectionKey, int i) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(connectionKey, "connectionKey");
        this.page = page;
        this.title = title;
        this.connectionKey = connectionKey;
        this.acknowledged = i;
    }

    public final int getAcknowledged() {
        return this.acknowledged;
    }

    public final String getConnectionKey() {
        return this.connectionKey;
    }

    public final PendingPage getPage() {
        return this.page;
    }

    public final String getTitle() {
        return this.title;
    }

    private static final String matchesConnection$device(String str) {
        return new Regex("^\\d+:").replaceFirst(str, "");
    }

    public final boolean matchesConnection(String current) {
        Intrinsics.checkNotNullParameter(current, "current");
        return !StringsKt.isBlank(this.connectionKey) && Intrinsics.areEqual(matchesConnection$device(this.connectionKey), matchesConnection$device(current));
    }
}
