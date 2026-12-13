package com.example.xie.workbench.auth;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONObject;

/* compiled from: MembershipCheckoutContent.kt */
@Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0081\b\u0018\u0000 %2\u00020\u0001:\u0001%BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0012\u001a\u00020\u0003J\u0016\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0007J\u001e\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007J \u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u0015\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003JI\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006&"}, m444d2 = {"Lcom/example/xie/workbench/auth/MembershipCheckoutContent;", "", "automaticRenewalFirst", "", "strikeThroughOriginalPrice", "singlePurchase", "", "", "automaticRenewal", "<init>", "(ZZLjava/util/Map;Ljava/util/Map;)V", "getAutomaticRenewalFirst", "()Z", "getStrikeThroughOriginalPrice", "getSinglePurchase", "()Ljava/util/Map;", "getAutomaticRenewal", "page", "automatic", TextBundle.TEXT_ENTRY, "key", "planText", "plan", "Lcom/example/xie/workbench/auth/MemberPlan;", "suffix", "render", "template", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class MembershipCheckoutContent {
    private final Map<String, String> automaticRenewal;
    private final boolean automaticRenewalFirst;
    private final Map<String, String> singlePurchase;
    private final boolean strikeThroughOriginalPrice;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public MembershipCheckoutContent() {
        this(false, false, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MembershipCheckoutContent copy$default(MembershipCheckoutContent membershipCheckoutContent, boolean z, boolean z2, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = membershipCheckoutContent.automaticRenewalFirst;
        }
        if ((i & 2) != 0) {
            z2 = membershipCheckoutContent.strikeThroughOriginalPrice;
        }
        if ((i & 4) != 0) {
            map = membershipCheckoutContent.singlePurchase;
        }
        if ((i & 8) != 0) {
            map2 = membershipCheckoutContent.automaticRenewal;
        }
        return membershipCheckoutContent.copy(z, z2, map, map2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getAutomaticRenewalFirst() {
        return this.automaticRenewalFirst;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getStrikeThroughOriginalPrice() {
        return this.strikeThroughOriginalPrice;
    }

    public final Map<String, String> component3() {
        return this.singlePurchase;
    }

    public final Map<String, String> component4() {
        return this.automaticRenewal;
    }

    public final MembershipCheckoutContent copy(boolean automaticRenewalFirst, boolean strikeThroughOriginalPrice, Map<String, String> singlePurchase, Map<String, String> automaticRenewal) {
        Intrinsics.checkNotNullParameter(singlePurchase, "singlePurchase");
        Intrinsics.checkNotNullParameter(automaticRenewal, "automaticRenewal");
        return new MembershipCheckoutContent(automaticRenewalFirst, strikeThroughOriginalPrice, singlePurchase, automaticRenewal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MembershipCheckoutContent)) {
            return false;
        }
        MembershipCheckoutContent membershipCheckoutContent = (MembershipCheckoutContent) other;
        return this.automaticRenewalFirst == membershipCheckoutContent.automaticRenewalFirst && this.strikeThroughOriginalPrice == membershipCheckoutContent.strikeThroughOriginalPrice && Intrinsics.areEqual(this.singlePurchase, membershipCheckoutContent.singlePurchase) && Intrinsics.areEqual(this.automaticRenewal, membershipCheckoutContent.automaticRenewal);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.automaticRenewalFirst) * 31) + Boolean.hashCode(this.strikeThroughOriginalPrice)) * 31) + this.singlePurchase.hashCode()) * 31) + this.automaticRenewal.hashCode();
    }

    public String toString() {
        return "MembershipCheckoutContent(automaticRenewalFirst=" + this.automaticRenewalFirst + ", strikeThroughOriginalPrice=" + this.strikeThroughOriginalPrice + ", singlePurchase=" + this.singlePurchase + ", automaticRenewal=" + this.automaticRenewal + ")";
    }

    public MembershipCheckoutContent(boolean z, boolean z2, Map<String, String> singlePurchase, Map<String, String> automaticRenewal) {
        Intrinsics.checkNotNullParameter(singlePurchase, "singlePurchase");
        Intrinsics.checkNotNullParameter(automaticRenewal, "automaticRenewal");
        this.automaticRenewalFirst = z;
        this.strikeThroughOriginalPrice = z2;
        this.singlePurchase = singlePurchase;
        this.automaticRenewal = automaticRenewal;
    }

    public final boolean getAutomaticRenewalFirst() {
        return this.automaticRenewalFirst;
    }

    public final boolean getStrikeThroughOriginalPrice() {
        return this.strikeThroughOriginalPrice;
    }

    public /* synthetic */ MembershipCheckoutContent(boolean z, boolean z2, Map map, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? INSTANCE.defaults(false) : map, (i & 8) != 0 ? INSTANCE.defaults(true) : map2);
    }

    public final Map<String, String> getSinglePurchase() {
        return this.singlePurchase;
    }

    public final Map<String, String> getAutomaticRenewal() {
        return this.automaticRenewal;
    }

    public final Map<String, String> page(boolean automatic) {
        return automatic ? this.automaticRenewal : this.singlePurchase;
    }

    public final String text(boolean automatic, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = page(automatic).get(key);
        return str == null ? "" : str;
    }

    public final String planText(boolean automatic, MemberPlan plan, String suffix) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return text(automatic, INSTANCE.prefix(plan.getCode()) + suffix);
    }

    public final String render(boolean automatic, String template, MemberPlan plan) {
        BigDecimal regular;
        BigDecimal regular2;
        BigDecimal amount;
        Intrinsics.checkNotNullParameter(template, "template");
        String yuan = (plan == null || (amount = plan.getAmount()) == null) ? null : MembershipClient.INSTANCE.yuan(amount);
        String replace$default = StringsKt.replace$default(template, "{优惠价}", yuan == null ? "" : yuan, false, 4, (Object) null);
        String yuan2 = (plan == null || (regular2 = plan.getRegular()) == null) ? null : MembershipClient.INSTANCE.yuan(regular2);
        String replace$default2 = StringsKt.replace$default(replace$default, "{原价}", yuan2 == null ? "" : yuan2, false, 4, (Object) null);
        String yuan3 = (plan == null || (regular = plan.getRegular()) == null) ? null : MembershipClient.INSTANCE.yuan(regular);
        String replace$default3 = StringsKt.replace$default(replace$default2, "{续费价}", yuan3 == null ? "" : yuan3, false, 4, (Object) null);
        String num = plan != null ? Integer.valueOf(plan.getDays()).toString() : null;
        String replace$default4 = StringsKt.replace$default(replace$default3, "{天数}", num == null ? "" : num, false, 4, (Object) null);
        String period = plan != null ? INSTANCE.period(plan.getCode()) : null;
        String replace$default5 = StringsKt.replace$default(replace$default4, "{周期}", period == null ? "" : period, false, 4, (Object) null);
        String planText = plan != null ? planText(automatic, plan, "Name") : null;
        return StringsKt.replace$default(replace$default5, "{套餐}", planText == null ? "" : planText, false, 4, (Object) null);
    }

    /* compiled from: MembershipCheckoutContent.kt */
    @Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¨\u0006\u0010"}, m444d2 = {"Lcom/example/xie/workbench/auth/MembershipCheckoutContent$Companion;", "", "<init>", "()V", "prefix", "", "code", "period", "defaults", "", "automatic", "", "parse", "Lcom/example/xie/workbench/auth/MembershipCheckoutContent;", "json", "Lorg/json/JSONObject;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String prefix(String code) {
            switch (code.hashCode()) {
                case -2100207752:
                    if (code.equals("SVIP_MONTHLY")) {
                        return "Monthly";
                    }
                    return "Yearly";
                case -1584056343:
                    if (code.equals("CONTINUOUS_QUARTERLY")) {
                        return "Quarterly";
                    }
                    return "Yearly";
                case 568021476:
                    if (code.equals("SVIP_QUARTERLY")) {
                        return "Quarterly";
                    }
                    return "Yearly";
                case 1365705405:
                    if (code.equals("CONTINUOUS_MONTHLY")) {
                        return "Monthly";
                    }
                    return "Yearly";
                default:
                    return "Yearly";
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String period(String code) {
            switch (code.hashCode()) {
                case -2100207752:
                    if (code.equals("SVIP_MONTHLY")) {
                        return "月";
                    }
                    return "年";
                case -1584056343:
                    if (code.equals("CONTINUOUS_QUARTERLY")) {
                        return "季";
                    }
                    return "年";
                case 568021476:
                    if (code.equals("SVIP_QUARTERLY")) {
                        return "季";
                    }
                    return "年";
                case 1365705405:
                    if (code.equals("CONTINUOUS_MONTHLY")) {
                        return "月";
                    }
                    return "年";
                default:
                    return "年";
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, String> defaults(boolean automatic) {
            StringBuilder sb;
            StringBuilder append;
            Pair[] pairArr = new Pair[36];
            pairArr[0] = TuplesKt.m451to("Tab", automatic ? "自动续费" : "单次购买");
            pairArr[1] = TuplesKt.m451to("PurchaseTitle", "开通金干书写会员");
            pairArr[2] = TuplesKt.m451to("RenewalTitle", "会员续费");
            pairArr[3] = TuplesKt.m451to("PlanTitle", "选择会员方案");
            pairArr[4] = TuplesKt.m451to("PaymentTitle", automatic ? "首期支付" : "本次支付");
            pairArr[5] = TuplesKt.m451to("GuestHint", "无需登录即可购买；付款结果页可查看一次性VIP注册码，请妥善保管。");
            pairArr[6] = TuplesKt.m451to("RenewalHint", "支付成功后增加会员时长，无需重新注册。");
            pairArr[7] = TuplesKt.m451to("PhoneLabel", "手机号");
            pairArr[8] = TuplesKt.m451to("EmailLabel", "接收邮箱");
            pairArr[9] = TuplesKt.m451to("AccountLabel", "续费账号");
            pairArr[10] = TuplesKt.m451to("PriceFormat", "¥{优惠价}");
            pairArr[11] = TuplesKt.m451to("Summary", "支付成功后增加{天数}天");
            pairArr[12] = TuplesKt.m451to("Alipay", "支付宝");
            pairArr[13] = TuplesKt.m451to("WeChat", "微信支付");
            pairArr[14] = TuplesKt.m451to("AlipayHint", "支付宝 · 扫码支付本次订单");
            pairArr[15] = TuplesKt.m451to("WeChatHint", "微信支付 · 扫码支付本次订单");
            pairArr[16] = TuplesKt.m451to("PayButton", automatic ? "同意并开通" : "同意并支付");
            pairArr[17] = TuplesKt.m451to("RefreshButton", "刷新付款码");
            pairArr[18] = TuplesKt.m451to("RefreshHint", "请点击刷新");
            pairArr[19] = TuplesKt.m451to("Creating", "正在创建订单…");
            pairArr[20] = TuplesKt.m451to("Placeholder", "点击支付按钮\n生成付款码");
            pairArr[21] = TuplesKt.m451to("Unavailable", "自动续费申请中\n可选择单次购买");
            pairArr[22] = TuplesKt.m451to("UnavailableButton", "自动续费暂未开放");
            pairArr[23] = TuplesKt.m451to("Ready", "请核对价格后同意协议并付款。");
            pairArr[24] = TuplesKt.m451to("Loading", "正在加载会员价格…");
            pairArr[25] = TuplesKt.m451to("ExpiryHint", "订单有效至 {时间}");
            pairArr[26] = TuplesKt.m451to("PaidHint", "支付成功，会员时长已增加。");
            pairArr[27] = TuplesKt.m451to("RegisterLink", "打开注册页面");
            pairArr[28] = TuplesKt.m451to("RecoverLink", "找回VIP注册码");
            pairArr[29] = TuplesKt.m451to("MembershipLink", "《会员协议》");
            pairArr[30] = TuplesKt.m451to("PaymentLink", automatic ? "《自动续费说明》" : "《付款说明》");
            pairArr[31] = TuplesKt.m451to("AgreementClose", "关闭");
            pairArr[32] = TuplesKt.m451to("HelpTitle", automatic ? "自动续费服务声明" : "会员购买说明");
            pairArr[33] = TuplesKt.m451to("HelpText", automatic ? "自动续费申请中，当前不发起签约或扣款。" : "1.本次为单次购买，不开通自动续费。\n2.付款成功后增加所选会员时长。\n3.到期需手动续费，续费价格以届时页面为准。");
            String str = "";
            pairArr[34] = TuplesKt.m451to("MembershipAgreement", automatic ? "金干书写会员服务协议（自动续费申请方案）\n当前尚未开通，不发起签约或扣款。" : "");
            if (automatic) {
                str = "自动续费申请方案\n当前尚未开通，不发起签约或扣款。";
            }
            pairArr[35] = TuplesKt.m451to("PaymentAgreement", str);
            LinkedHashMap linkedMapOf = MapsKt.linkedMapOf(pairArr);
            for (String str2 : MembershipClient.INSTANCE.getCODES()) {
                String prefix = MembershipCheckoutContent.INSTANCE.prefix(str2);
                String period = MembershipCheckoutContent.INSTANCE.period(str2);
                String str3 = prefix + "Name";
                if (automatic) {
                    sb = new StringBuilder("连续包");
                    append = sb.append(period);
                } else {
                    sb = new StringBuilder();
                    append = sb.append(period).append("卡");
                }
                linkedMapOf.put(str3, append.toString());
                linkedMapOf.put(prefix + "Detail", automatic ? "到期续费每" + period + "{原价}元" : "有效期{天数}天");
                linkedMapOf.put(prefix + "Disclosure", automatic ? "首充特惠{优惠价}元，到期续费每" + period + "{原价}元，可随时取消自动续费。" : "{套餐}优惠价{优惠价}元，开通{天数}天，到期手动续费。");
            }
            return linkedMapOf;
        }

        private static final Map<String, String> parse$page(JSONObject jSONObject, String str, boolean z) {
            JSONObject optJSONObject;
            Map<String, String> mutableMap = MapsKt.toMutableMap(MembershipCheckoutContent.INSTANCE.defaults(z));
            if (jSONObject != null && (optJSONObject = jSONObject.optJSONObject(str)) != null) {
                for (String str2 : CollectionsKt.toList(mutableMap.keySet())) {
                    if (optJSONObject.has(str2) && !optJSONObject.isNull(str2)) {
                        String string = optJSONObject.getString(str2);
                        if (string.length() > 20000) {
                            throw new IllegalArgumentException("服务器会员展示文字过长".toString());
                        }
                        Intrinsics.checkNotNull(string);
                        mutableMap.put(str2, string);
                    }
                }
            }
            if (!StringsKt.contains$default((CharSequence) MapsKt.getValue(mutableMap, "PriceFormat"), (CharSequence) "{优惠价}", false, 2, (Object) null)) {
                throw new IllegalArgumentException("服务器会员金额格式无效".toString());
            }
            List listOf = CollectionsKt.listOf((Object[]) new String[]{"Tab", "PurchaseTitle", "RenewalTitle", "PayButton", "UnavailableButton", "MonthlyName", "QuarterlyName", "YearlyName"});
            if ((listOf instanceof Collection) && listOf.isEmpty()) {
                return mutableMap;
            }
            Iterator it = listOf.iterator();
            while (it.hasNext()) {
                if (StringsKt.isBlank((CharSequence) MapsKt.getValue(mutableMap, (String) it.next()))) {
                    throw new IllegalArgumentException("服务器会员展示文字无效".toString());
                }
            }
            return mutableMap;
        }

        public final MembershipCheckoutContent parse(JSONObject json) {
            return new MembershipCheckoutContent(json != null && json.optBoolean("automaticRenewalFirst"), !((json == null || json.optBoolean("strikeThroughOriginalPrice", true)) ? false : true), parse$page(json, "singlePurchase", false), parse$page(json, "automaticRenewal", true));
        }
    }
}
