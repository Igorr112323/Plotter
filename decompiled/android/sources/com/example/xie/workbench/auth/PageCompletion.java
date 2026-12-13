package com.example.xie.workbench.auth;

import androidx.autofill.HintConstants;
import com.example.xie.workbench.machine.WriteTaskProof;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: PageCompletionStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0081\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u001b\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001cJ\u000e\u0010\"\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001cJ\b\u0010#\u001a\u00020\u0003H\u0016J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÂ\u0003Jq\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u00063"}, m444d2 = {"Lcom/example/xie/workbench/auth/PageCompletion;", "", "server", "", "pin", HintConstants.AUTOFILL_HINT_USERNAME, "device", "jobId", "hash", "outcome", "acknowledged", "", "taskDeviceRecordId", "taskReportToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getServer", "()Ljava/lang/String;", "getPin", "getUsername", "getDevice", "getJobId", "getHash", "getOutcome", "getAcknowledged", "()I", "getTaskDeviceRecordId", "body", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "taskProof", "Lcom/example/xie/workbench/machine/WriteTaskProof;", "getTaskProof", "()Lcom/example/xie/workbench/machine/WriteTaskProof;", "json", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class PageCompletion {
    public static final int $stable = 0;
    private final int acknowledged;
    private final String device;
    private final String hash;
    private final String jobId;
    private final String outcome;
    private final String pin;
    private final String server;
    private final String taskDeviceRecordId;
    private final String taskReportToken;
    private final String username;

    /* JADX INFO: renamed from: component10, reason: from getter */
    private final String getTaskReportToken() {
        return this.taskReportToken;
    }

    public static /* synthetic */ PageCompletion copy$default(PageCompletion pageCompletion, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, String str9, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pageCompletion.server;
        }
        if ((i2 & 2) != 0) {
            str2 = pageCompletion.pin;
        }
        if ((i2 & 4) != 0) {
            str3 = pageCompletion.username;
        }
        if ((i2 & 8) != 0) {
            str4 = pageCompletion.device;
        }
        if ((i2 & 16) != 0) {
            str5 = pageCompletion.jobId;
        }
        if ((i2 & 32) != 0) {
            str6 = pageCompletion.hash;
        }
        if ((i2 & 64) != 0) {
            str7 = pageCompletion.outcome;
        }
        if ((i2 & 128) != 0) {
            i = pageCompletion.acknowledged;
        }
        if ((i2 & 256) != 0) {
            str8 = pageCompletion.taskDeviceRecordId;
        }
        if ((i2 & 512) != 0) {
            str9 = pageCompletion.taskReportToken;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str7;
        int i3 = i;
        String str13 = str5;
        String str14 = str6;
        return pageCompletion.copy(str, str2, str3, str4, str13, str14, str12, i3, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getServer() {
        return this.server;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPin() {
        return this.pin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDevice() {
        return this.device;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getJobId() {
        return this.jobId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHash() {
        return this.hash;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOutcome() {
        return this.outcome;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getAcknowledged() {
        return this.acknowledged;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTaskDeviceRecordId() {
        return this.taskDeviceRecordId;
    }

    public final PageCompletion copy(String server, String pin, String username, String device, String jobId, String hash, String outcome, int acknowledged, String taskDeviceRecordId, String taskReportToken) {
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(hash, "hash");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        return new PageCompletion(server, pin, username, device, jobId, hash, outcome, acknowledged, taskDeviceRecordId, taskReportToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageCompletion)) {
            return false;
        }
        PageCompletion pageCompletion = (PageCompletion) other;
        return Intrinsics.areEqual(this.server, pageCompletion.server) && Intrinsics.areEqual(this.pin, pageCompletion.pin) && Intrinsics.areEqual(this.username, pageCompletion.username) && Intrinsics.areEqual(this.device, pageCompletion.device) && Intrinsics.areEqual(this.jobId, pageCompletion.jobId) && Intrinsics.areEqual(this.hash, pageCompletion.hash) && Intrinsics.areEqual(this.outcome, pageCompletion.outcome) && this.acknowledged == pageCompletion.acknowledged && Intrinsics.areEqual(this.taskDeviceRecordId, pageCompletion.taskDeviceRecordId) && Intrinsics.areEqual(this.taskReportToken, pageCompletion.taskReportToken);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.server.hashCode() * 31) + this.pin.hashCode()) * 31) + this.username.hashCode()) * 31) + this.device.hashCode()) * 31) + this.jobId.hashCode()) * 31) + this.hash.hashCode()) * 31) + this.outcome.hashCode()) * 31) + Integer.hashCode(this.acknowledged)) * 31;
        String str = this.taskDeviceRecordId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.taskReportToken;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public PageCompletion(String server, String pin, String username, String device, String jobId, String hash, String outcome, int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(hash, "hash");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        this.server = server;
        this.pin = pin;
        this.username = username;
        this.device = device;
        this.jobId = jobId;
        this.hash = hash;
        this.outcome = outcome;
        this.acknowledged = i;
        this.taskDeviceRecordId = str;
        this.taskReportToken = str2;
    }

    public /* synthetic */ PageCompletion(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, String str9, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, i, (i2 & 256) != 0 ? null : str8, (i2 & 512) != 0 ? null : str9);
    }

    public final String getDevice() {
        return this.device;
    }

    public final String getPin() {
        return this.pin;
    }

    public final String getServer() {
        return this.server;
    }

    public final String getUsername() {
        return this.username;
    }

    public final int getAcknowledged() {
        return this.acknowledged;
    }

    public final String getHash() {
        return this.hash;
    }

    public final String getJobId() {
        return this.jobId;
    }

    public final String getOutcome() {
        return this.outcome;
    }

    public final String getTaskDeviceRecordId() {
        return this.taskDeviceRecordId;
    }

    public final JSONObject body() {
        return new JSONObject().put("jobId", this.jobId).put("programSha256", this.hash).put("outcome", this.outcome).put("acknowledged", this.acknowledged);
    }

    public final WriteTaskProof getTaskProof() {
        String str = this.taskReportToken;
        if (str == null) {
            return null;
        }
        String str2 = this.taskDeviceRecordId;
        if (str2 != null) {
            return new WriteTaskProof(str2, str);
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final JSONObject json() {
        return body().put("server", this.server).put("pin", this.pin).put(HintConstants.AUTOFILL_HINT_USERNAME, this.username).put("device", this.device).put("taskDeviceRecordId", this.taskDeviceRecordId).put("taskReportToken", this.taskReportToken);
    }

    public String toString() {
        return "PageCompletion(jobId=" + this.jobId + ", outcome=" + this.outcome + ", acknowledged=" + this.acknowledged + ")";
    }
}
