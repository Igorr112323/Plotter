package com.example.xie.workbench.auth;

import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MembershipClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\tHÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012¨\u0006%"}, m444d2 = {"Lcom/example/xie/workbench/auth/MemberPlan;", "", "code", "", "name", "amount", "Ljava/math/BigDecimal;", "regular", "days", "", "description", "introductory", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;ILjava/lang/String;Ljava/math/BigDecimal;)V", "getCode", "()Ljava/lang/String;", "getName", "getAmount", "()Ljava/math/BigDecimal;", "getRegular", "getDays", "()I", "getDescription", "getIntroductory", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class MemberPlan {
    public static final int $stable = 8;
    private final BigDecimal amount;
    private final String code;
    private final int days;
    private final String description;
    private final BigDecimal introductory;
    private final String name;
    private final BigDecimal regular;

    public static /* synthetic */ MemberPlan copy$default(MemberPlan memberPlan, String str, String str2, BigDecimal bigDecimal, BigDecimal bigDecimal2, int i, String str3, BigDecimal bigDecimal3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = memberPlan.code;
        }
        if ((i2 & 2) != 0) {
            str2 = memberPlan.name;
        }
        if ((i2 & 4) != 0) {
            bigDecimal = memberPlan.amount;
        }
        if ((i2 & 8) != 0) {
            bigDecimal2 = memberPlan.regular;
        }
        if ((i2 & 16) != 0) {
            i = memberPlan.days;
        }
        if ((i2 & 32) != 0) {
            str3 = memberPlan.description;
        }
        if ((i2 & 64) != 0) {
            bigDecimal3 = memberPlan.introductory;
        }
        String str4 = str3;
        BigDecimal bigDecimal4 = bigDecimal3;
        int i3 = i;
        BigDecimal bigDecimal5 = bigDecimal;
        return memberPlan.copy(str, str2, bigDecimal5, bigDecimal2, i3, str4, bigDecimal4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BigDecimal getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BigDecimal getRegular() {
        return this.regular;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDays() {
        return this.days;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final BigDecimal getIntroductory() {
        return this.introductory;
    }

    public final MemberPlan copy(String code, String name, BigDecimal amount, BigDecimal regular, int days, String description, BigDecimal introductory) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(regular, "regular");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(introductory, "introductory");
        return new MemberPlan(code, name, amount, regular, days, description, introductory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemberPlan)) {
            return false;
        }
        MemberPlan memberPlan = (MemberPlan) other;
        return Intrinsics.areEqual(this.code, memberPlan.code) && Intrinsics.areEqual(this.name, memberPlan.name) && Intrinsics.areEqual(this.amount, memberPlan.amount) && Intrinsics.areEqual(this.regular, memberPlan.regular) && this.days == memberPlan.days && Intrinsics.areEqual(this.description, memberPlan.description) && Intrinsics.areEqual(this.introductory, memberPlan.introductory);
    }

    public int hashCode() {
        return (((((((((((this.code.hashCode() * 31) + this.name.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.regular.hashCode()) * 31) + Integer.hashCode(this.days)) * 31) + this.description.hashCode()) * 31) + this.introductory.hashCode();
    }

    public String toString() {
        return "MemberPlan(code=" + this.code + ", name=" + this.name + ", amount=" + this.amount + ", regular=" + this.regular + ", days=" + this.days + ", description=" + this.description + ", introductory=" + this.introductory + ")";
    }

    public MemberPlan(String code, String name, BigDecimal amount, BigDecimal regular, int i, String description, BigDecimal introductory) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(regular, "regular");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(introductory, "introductory");
        this.code = code;
        this.name = name;
        this.amount = amount;
        this.regular = regular;
        this.days = i;
        this.description = description;
        this.introductory = introductory;
    }

    public /* synthetic */ MemberPlan(String str, String str2, BigDecimal bigDecimal, BigDecimal bigDecimal2, int i, String str3, BigDecimal bigDecimal3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, bigDecimal, bigDecimal2, i, str3, (i2 & 64) != 0 ? bigDecimal2 : bigDecimal3);
    }

    public final BigDecimal getAmount() {
        return this.amount;
    }

    public final String getCode() {
        return this.code;
    }

    public final int getDays() {
        return this.days;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getName() {
        return this.name;
    }

    public final BigDecimal getRegular() {
        return this.regular;
    }

    public final BigDecimal getIntroductory() {
        return this.introductory;
    }
}
