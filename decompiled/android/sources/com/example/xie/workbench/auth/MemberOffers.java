package com.example.xie.workbench.auth;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MembershipClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003JQ\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\"\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013¨\u0006'"}, m444d2 = {"Lcom/example/xie/workbench/auth/MemberOffers;", "", "first", "", "plans", "", "Lcom/example/xie/workbench/auth/MemberPlan;", "terms", "Lcom/example/xie/workbench/auth/MemberTerms;", "pricingRevision", "", "checkout", "Lcom/example/xie/workbench/auth/MembershipCheckoutContent;", "automaticPlans", "<init>", "(ZLjava/util/List;Lcom/example/xie/workbench/auth/MemberTerms;Ljava/lang/String;Lcom/example/xie/workbench/auth/MembershipCheckoutContent;Ljava/util/List;)V", "getFirst", "()Z", "getPlans", "()Ljava/util/List;", "getTerms", "()Lcom/example/xie/workbench/auth/MemberTerms;", "getPricingRevision", "()Ljava/lang/String;", "getCheckout", "()Lcom/example/xie/workbench/auth/MembershipCheckoutContent;", "getAutomaticPlans", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class MemberOffers {
    public static final int $stable = 8;
    private final List<MemberPlan> automaticPlans;
    private final MembershipCheckoutContent checkout;
    private final boolean first;
    private final List<MemberPlan> plans;
    private final String pricingRevision;
    private final MemberTerms terms;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MemberOffers copy$default(MemberOffers memberOffers, boolean z, List list, MemberTerms memberTerms, String str, MembershipCheckoutContent membershipCheckoutContent, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = memberOffers.first;
        }
        if ((i & 2) != 0) {
            list = memberOffers.plans;
        }
        if ((i & 4) != 0) {
            memberTerms = memberOffers.terms;
        }
        if ((i & 8) != 0) {
            str = memberOffers.pricingRevision;
        }
        if ((i & 16) != 0) {
            membershipCheckoutContent = memberOffers.checkout;
        }
        if ((i & 32) != 0) {
            list2 = memberOffers.automaticPlans;
        }
        MembershipCheckoutContent membershipCheckoutContent2 = membershipCheckoutContent;
        List list3 = list2;
        return memberOffers.copy(z, list, memberTerms, str, membershipCheckoutContent2, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getFirst() {
        return this.first;
    }

    public final List<MemberPlan> component2() {
        return this.plans;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MemberTerms getTerms() {
        return this.terms;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPricingRevision() {
        return this.pricingRevision;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MembershipCheckoutContent getCheckout() {
        return this.checkout;
    }

    public final List<MemberPlan> component6() {
        return this.automaticPlans;
    }

    public final MemberOffers copy(boolean first, List<MemberPlan> plans, MemberTerms terms, String pricingRevision, MembershipCheckoutContent checkout, List<MemberPlan> automaticPlans) {
        Intrinsics.checkNotNullParameter(plans, "plans");
        Intrinsics.checkNotNullParameter(terms, "terms");
        Intrinsics.checkNotNullParameter(pricingRevision, "pricingRevision");
        Intrinsics.checkNotNullParameter(checkout, "checkout");
        Intrinsics.checkNotNullParameter(automaticPlans, "automaticPlans");
        return new MemberOffers(first, plans, terms, pricingRevision, checkout, automaticPlans);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemberOffers)) {
            return false;
        }
        MemberOffers memberOffers = (MemberOffers) other;
        return this.first == memberOffers.first && Intrinsics.areEqual(this.plans, memberOffers.plans) && Intrinsics.areEqual(this.terms, memberOffers.terms) && Intrinsics.areEqual(this.pricingRevision, memberOffers.pricingRevision) && Intrinsics.areEqual(this.checkout, memberOffers.checkout) && Intrinsics.areEqual(this.automaticPlans, memberOffers.automaticPlans);
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.first) * 31) + this.plans.hashCode()) * 31) + this.terms.hashCode()) * 31) + this.pricingRevision.hashCode()) * 31) + this.checkout.hashCode()) * 31) + this.automaticPlans.hashCode();
    }

    public String toString() {
        return "MemberOffers(first=" + this.first + ", plans=" + this.plans + ", terms=" + this.terms + ", pricingRevision=" + this.pricingRevision + ", checkout=" + this.checkout + ", automaticPlans=" + this.automaticPlans + ")";
    }

    public MemberOffers(boolean z, List<MemberPlan> plans, MemberTerms terms, String pricingRevision, MembershipCheckoutContent checkout, List<MemberPlan> automaticPlans) {
        Intrinsics.checkNotNullParameter(plans, "plans");
        Intrinsics.checkNotNullParameter(terms, "terms");
        Intrinsics.checkNotNullParameter(pricingRevision, "pricingRevision");
        Intrinsics.checkNotNullParameter(checkout, "checkout");
        Intrinsics.checkNotNullParameter(automaticPlans, "automaticPlans");
        this.first = z;
        this.plans = plans;
        this.terms = terms;
        this.pricingRevision = pricingRevision;
        this.checkout = checkout;
        this.automaticPlans = automaticPlans;
    }

    public final boolean getFirst() {
        return this.first;
    }

    public final List<MemberPlan> getPlans() {
        return this.plans;
    }

    public final String getPricingRevision() {
        return this.pricingRevision;
    }

    public final MemberTerms getTerms() {
        return this.terms;
    }

    public /* synthetic */ MemberOffers(boolean z, List list, MemberTerms memberTerms, String str, MembershipCheckoutContent membershipCheckoutContent, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, list, memberTerms, str, (i & 16) != 0 ? new MembershipCheckoutContent(false, false, null, null, 15, null) : membershipCheckoutContent, (i & 32) != 0 ? list : list2);
    }

    public final List<MemberPlan> getAutomaticPlans() {
        return this.automaticPlans;
    }

    public final MembershipCheckoutContent getCheckout() {
        return this.checkout;
    }
}
