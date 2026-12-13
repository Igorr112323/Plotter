package com.example.xie.workbench.auth;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AccountStatus.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u001b\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\u0018J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J?\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\"\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0019\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0015¨\u0006&"}, m444d2 = {"Lcom/example/xie/workbench/auth/AccountStatus;", "", "remainingDays", "", "expiresAt", "Ljava/time/Instant;", "svipExpiresAt", "hasSvip", "", "authorizationCode", "", "<init>", "(ILjava/time/Instant;Ljava/time/Instant;ZLjava/lang/String;)V", "getRemainingDays", "()I", "getExpiresAt", "()Ljava/time/Instant;", "getSvipExpiresAt", "getHasSvip", "()Z", "getAuthorizationCode", "()Ljava/lang/String;", "svipExpiryText", "zone", "Ljava/time/ZoneId;", "remainingDaysText", "getRemainingDaysText", "expiryText", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class AccountStatus {
    public static final int $stable = 8;
    private final String authorizationCode;
    private final Instant expiresAt;
    private final boolean hasSvip;
    private final int remainingDays;
    private final Instant svipExpiresAt;

    public static /* synthetic */ AccountStatus copy$default(AccountStatus accountStatus, int i, Instant instant, Instant instant2, boolean z, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = accountStatus.remainingDays;
        }
        if ((i2 & 2) != 0) {
            instant = accountStatus.expiresAt;
        }
        if ((i2 & 4) != 0) {
            instant2 = accountStatus.svipExpiresAt;
        }
        if ((i2 & 8) != 0) {
            z = accountStatus.hasSvip;
        }
        if ((i2 & 16) != 0) {
            str = accountStatus.authorizationCode;
        }
        String str2 = str;
        Instant instant3 = instant2;
        return accountStatus.copy(i, instant, instant3, z, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRemainingDays() {
        return this.remainingDays;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Instant getExpiresAt() {
        return this.expiresAt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Instant getSvipExpiresAt() {
        return this.svipExpiresAt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getHasSvip() {
        return this.hasSvip;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAuthorizationCode() {
        return this.authorizationCode;
    }

    public final AccountStatus copy(int remainingDays, Instant expiresAt, Instant svipExpiresAt, boolean hasSvip, String authorizationCode) {
        Intrinsics.checkNotNullParameter(authorizationCode, "authorizationCode");
        return new AccountStatus(remainingDays, expiresAt, svipExpiresAt, hasSvip, authorizationCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountStatus)) {
            return false;
        }
        AccountStatus accountStatus = (AccountStatus) other;
        return this.remainingDays == accountStatus.remainingDays && Intrinsics.areEqual(this.expiresAt, accountStatus.expiresAt) && Intrinsics.areEqual(this.svipExpiresAt, accountStatus.svipExpiresAt) && this.hasSvip == accountStatus.hasSvip && Intrinsics.areEqual(this.authorizationCode, accountStatus.authorizationCode);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.remainingDays) * 31;
        Instant instant = this.expiresAt;
        int iHashCode2 = (iHashCode + (instant == null ? 0 : instant.hashCode())) * 31;
        Instant instant2 = this.svipExpiresAt;
        return ((((iHashCode2 + (instant2 != null ? instant2.hashCode() : 0)) * 31) + Boolean.hashCode(this.hasSvip)) * 31) + this.authorizationCode.hashCode();
    }

    public String toString() {
        return "AccountStatus(remainingDays=" + this.remainingDays + ", expiresAt=" + this.expiresAt + ", svipExpiresAt=" + this.svipExpiresAt + ", hasSvip=" + this.hasSvip + ", authorizationCode=" + this.authorizationCode + ")";
    }

    public AccountStatus(int i, Instant instant, Instant instant2, boolean z, String authorizationCode) {
        Intrinsics.checkNotNullParameter(authorizationCode, "authorizationCode");
        this.remainingDays = i;
        this.expiresAt = instant;
        this.svipExpiresAt = instant2;
        this.hasSvip = z;
        this.authorizationCode = authorizationCode;
    }

    public /* synthetic */ AccountStatus(int i, Instant instant, Instant instant2, boolean z, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, instant, (i2 & 4) != 0 ? null : instant2, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? "" : str);
    }

    public final String getAuthorizationCode() {
        return this.authorizationCode;
    }

    public final Instant getExpiresAt() {
        return this.expiresAt;
    }

    public final boolean getHasSvip() {
        return this.hasSvip;
    }

    public final int getRemainingDays() {
        return this.remainingDays;
    }

    public final Instant getSvipExpiresAt() {
        return this.svipExpiresAt;
    }

    public static /* synthetic */ String svipExpiryText$default(AccountStatus accountStatus, ZoneId zoneId, int i, Object obj) {
        if ((i & 1) != 0) {
            zoneId = ZoneId.systemDefault();
            Intrinsics.checkNotNullExpressionValue(zoneId, "systemDefault(...)");
        }
        return accountStatus.svipExpiryText(zoneId);
    }

    public final String svipExpiryText(ZoneId zone) {
        ZonedDateTime zonedDateTimeAtZone;
        String str;
        Intrinsics.checkNotNullParameter(zone, "zone");
        Instant instant = this.svipExpiresAt;
        if (instant == null || (zonedDateTimeAtZone = instant.atZone(zone)) == null || (str = zonedDateTimeAtZone.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))) == null) {
            return this.hasSvip ? "长期" : "未开通";
        }
        return str;
    }

    public final String getRemainingDaysText() {
        if (this.expiresAt == null) {
            return "长期";
        }
        return RangesKt.coerceAtLeast(this.remainingDays, 0) + " 天";
    }

    public static /* synthetic */ String expiryText$default(AccountStatus accountStatus, ZoneId zoneId, int i, Object obj) {
        if ((i & 1) != 0) {
            zoneId = ZoneId.systemDefault();
            Intrinsics.checkNotNullExpressionValue(zoneId, "systemDefault(...)");
        }
        return accountStatus.expiryText(zoneId);
    }

    public final String expiryText(ZoneId zone) {
        ZonedDateTime zonedDateTimeAtZone;
        String str;
        Intrinsics.checkNotNullParameter(zone, "zone");
        Instant instant = this.expiresAt;
        return (instant == null || (zonedDateTimeAtZone = instant.atZone(zone)) == null || (str = zonedDateTimeAtZone.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))) == null) ? "长期" : str;
    }
}
