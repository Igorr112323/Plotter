package com.example.xie.workbench.auth;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.math.BigDecimal;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: MembershipClient.kt */
@Metadata(m443d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 )2\u00020\u0001:\u0001)B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\bH\u0002J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\u0006\u0010\u001a\u001a\u00020\u0017J\u0018\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\bH\u0002J\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u0005J6\u0010!\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\bJ\u000e\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000e¨\u0006*"}, m444d2 = {"Lcom/example/xie/workbench/auth/MembershipClient;", "", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/example/xie/workbench/auth/AuthorizationTransport;", "token", "", "serverUrl", "svip", "", "valid", "Lkotlin/Function0;", "<init>", "(Lcom/example/xie/workbench/auth/AuthorizationTransport;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "getSvip", "()Z", "renewal", "getRenewal", NotificationCompat.CATEGORY_CALL, "Lorg/json/JSONObject;", "path", "body", "authenticated", "offers", "Lcom/example/xie/workbench/auth/MemberOffers;", HintConstants.AUTOFILL_HINT_PHONE, "email", "presentation", "parseOffers", PDPageLabelRange.STYLE_ROMAN_LOWER, "quote", "accountUrl", "page", "registration", "create", "Lcom/example/xie/workbench/auth/MemberOrder;", "planCode", "provider", "refresh", NotificationCompat.CATEGORY_STATUS, "Lcom/example/xie/workbench/auth/MemberPaymentStatus;", "order", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class MembershipClient {
    public static final String COMPANY = "金华市临丰智能设备有限公司";
    public static final String VERSION = "2026-11-13-promotion";
    private final String serverUrl;
    private final boolean svip;
    private final String token;
    private final AuthorizationTransport transport;
    private final Function0<Boolean> valid;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<String> CODES = CollectionsKt.listOf((Object[]) new String[]{"CONTINUOUS_MONTHLY", "CONTINUOUS_QUARTERLY", "CONTINUOUS_YEARLY"});
    private static final List<String> SVIP_CODES = CollectionsKt.listOf((Object[]) new String[]{"SVIP_MONTHLY", "SVIP_QUARTERLY", "SVIP_YEARLY"});
    private static final List<Integer> DAYS = CollectionsKt.listOf((Object[]) new Integer[]{30, 90, 365});

    public MembershipClient(AuthorizationTransport transport, String str, String str2, boolean z, Function0<Boolean> valid) {
        Intrinsics.checkNotNullParameter(transport, "transport");
        Intrinsics.checkNotNullParameter(valid, "valid");
        this.transport = transport;
        this.token = str;
        this.serverUrl = str2;
        this.svip = z;
        this.valid = valid;
    }

    public /* synthetic */ MembershipClient(AuthorizationTransport authorizationTransport, String str, String str2, boolean z, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(authorizationTransport, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? false : z, function0);
    }

    public final boolean getSvip() {
        return this.svip;
    }

    public final boolean getRenewal() {
        return this.token != null;
    }

    static /* synthetic */ JSONObject call$default(MembershipClient membershipClient, String str, JSONObject jSONObject, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        if ((i & 4) != 0) {
            z = membershipClient.getRenewal();
        }
        return membershipClient.call(str, jSONObject, z);
    }

    private final JSONObject call(String path, JSONObject body, boolean authenticated) {
        if (!this.valid.invoke().booleanValue()) {
            throw new IllegalStateException("登录状态已变更，请重新打开会员中心".toString());
        }
        JSONObject call = this.transport.call(path, body, authenticated ? this.token : null);
        if (this.valid.invoke().booleanValue()) {
            return call;
        }
        throw new IllegalStateException("登录状态已变更，请重新打开会员中心".toString());
    }

    public final MemberOffers offers(String phone, String email) {
        MembershipClient membershipClient;
        JSONObject call;
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(email, "email");
        if (!getRenewal() && (!new Regex("\\+?[0-9]{7,20}").matches(phone) || email.length() > 254 || !new Regex("[^\\s@]+@[^\\s@]+\\.[^\\s@]+").matches(email))) {
            throw new IllegalArgumentException("请填写有效的购买手机号和邮箱".toString());
        }
        if (getRenewal()) {
            membershipClient = this;
            call = call$default(membershipClient, this.svip ? "api/membership/offers?svip=true" : "api/membership/offers", null, false, 6, null);
        } else {
            membershipClient = this;
            call = membershipClient.call("api/vip-purchases/offers", new JSONObject().put(HintConstants.AUTOFILL_HINT_PHONE_NUMBER, phone).put(HintConstants.AUTOFILL_HINT_EMAIL_ADDRESS, email), false);
        }
        return membershipClient.parseOffers(call, true);
    }

    public final MemberOffers presentation() {
        return parseOffers(call$default(this, "api/web-account/options", null, false, 2, null), false);
    }

    private final MemberOffers parseOffers(JSONObject r, boolean quote) {
        List<MemberPlan> list;
        List<MemberPlan> parseOffers$plans;
        String string = r.getString("agreementVersion");
        if (!Intrinsics.areEqual(string, VERSION) || ((quote && !Intrinsics.areEqual(r.optString("pricingPolicy"), "SinglePurchasePromotion")) || !Intrinsics.areEqual(r.getString("companyName"), COMPANY) || r.getBoolean("autoRenewAvailable"))) {
            throw new IllegalArgumentException("购买规则已更新，请更新应用".toString());
        }
        String optString = r.optString("membershipAgreement");
        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        String optString2 = r.optString("paymentAgreement");
        Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
        MemberTerms memberTerms = new MemberTerms(string, optString, optString2);
        List<String> listOf = CollectionsKt.listOf((Object[]) new String[]{memberTerms.getMembership(), memberTerms.getPayment()});
        if (!(listOf instanceof Collection) || !listOf.isEmpty()) {
            for (String str : listOf) {
                if (StringsKt.isBlank(str) || str.length() > 100000) {
                    throw new IllegalArgumentException("服务器协议内容无效，请稍后重试".toString());
                }
            }
        }
        String optString3 = r.optString("pricingRevision");
        if (optString3.length() > 40) {
            throw new IllegalArgumentException("服务器会员报价无效".toString());
        }
        List<String> list2 = (this.svip && quote) ? SVIP_CODES : CODES;
        JSONArray jSONArray = r.getJSONArray("plans");
        Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
        List<MemberPlan> parseOffers$plans2 = parseOffers$plans(list2, jSONArray, quote);
        boolean optBoolean = r.optBoolean("isFirstPurchase");
        Intrinsics.checkNotNull(optString3);
        MembershipCheckoutContent parse = MembershipCheckoutContent.INSTANCE.parse(r.optJSONObject("checkoutContent"));
        if (this.svip && quote) {
            parseOffers$plans = CollectionsKt.emptyList();
        } else {
            JSONArray optJSONArray = r.optJSONArray("automaticRenewalPlans");
            if (optJSONArray == null || (parseOffers$plans = parseOffers$plans(list2, optJSONArray, quote)) == null) {
                list = parseOffers$plans2;
                return new MemberOffers(optBoolean, parseOffers$plans2, memberTerms, optString3, parse, list);
            }
        }
        list = parseOffers$plans;
        return new MemberOffers(optBoolean, parseOffers$plans2, memberTerms, optString3, parse, list);
    }

    private static final List<MemberPlan> parseOffers$plans(final List<String> list, JSONArray jSONArray, boolean z) {
        IntRange until = RangesKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
        Iterator<Integer> it = until.iterator();
        while (it.hasNext()) {
            JSONObject jSONObject = jSONArray.getJSONObject(((IntIterator) it).nextInt());
            if (z && new BigDecimal(jSONObject.get("autoRenewalPrice").toString()).compareTo(new BigDecimal(jSONObject.get("renewalPrice").toString())) != 0) {
                throw new IllegalArgumentException("服务器会员报价无效".toString());
            }
            String string = jSONObject.getString("code");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = jSONObject.getString("name");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            BigDecimal stripTrailingZeros = new BigDecimal(jSONObject.get(z ? "amount" : "introductoryPrice").toString()).stripTrailingZeros();
            Intrinsics.checkNotNullExpressionValue(stripTrailingZeros, "stripTrailingZeros(...)");
            BigDecimal stripTrailingZeros2 = new BigDecimal(jSONObject.get("renewalPrice").toString()).stripTrailingZeros();
            Intrinsics.checkNotNullExpressionValue(stripTrailingZeros2, "stripTrailingZeros(...)");
            int i = jSONObject.getInt("entitlementDays");
            String optString = jSONObject.optString("description");
            Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
            BigDecimal stripTrailingZeros3 = new BigDecimal(jSONObject.get("introductoryPrice").toString()).stripTrailingZeros();
            Intrinsics.checkNotNullExpressionValue(stripTrailingZeros3, "stripTrailingZeros(...)");
            arrayList.add(new MemberPlan(string, string2, stripTrailingZeros, stripTrailingZeros2, i, optString, stripTrailingZeros3));
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.size() == 3) {
            ArrayList<MemberPlan> arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((MemberPlan) it2.next()).getCode());
            }
            if (Intrinsics.areEqual(CollectionsKt.toSet(arrayList4), CollectionsKt.toSet(list))) {
                if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                    for (MemberPlan memberPlan : arrayList3) {
                        if (memberPlan.getDays() == DAYS.get(list.indexOf(memberPlan.getCode())).intValue() && memberPlan.getAmount().signum() > 0 && memberPlan.getAmount().scale() <= 2 && memberPlan.getRegular().signum() > 0 && memberPlan.getRegular().scale() <= 2 && memberPlan.getAmount().compareTo(memberPlan.getIntroductory()) == 0 && memberPlan.getIntroductory().signum() > 0 && memberPlan.getIntroductory().compareTo(memberPlan.getRegular()) <= 0 && memberPlan.getIntroductory().scale() <= 2 && memberPlan.getRegular().compareTo(new BigDecimal("99999.99")) <= 0) {
                        }
                    }
                }
                return CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.example.xie.workbench.auth.MembershipClient$parseOffers$plans$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Integer.valueOf(list.indexOf(((MemberPlan) t).getCode())), Integer.valueOf(list.indexOf(((MemberPlan) t2).getCode())));
                    }
                });
            }
        }
        throw new IllegalArgumentException("服务器会员报价无效".toString());
    }

    public static /* synthetic */ String accountUrl$default(MembershipClient membershipClient, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return membershipClient.accountUrl(str, str2);
    }

    public final String accountUrl(String page, String registration) {
        URI resolve;
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(registration, "registration");
        if (!CollectionsKt.listOf((Object[]) new String[]{"Register", "RecoverVipCode"}).contains(page)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        String str = this.serverUrl;
        if (str == null) {
            return null;
        }
        URI uri = new URI(str);
        if (StringsKt.isBlank(registration)) {
            String path = uri.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            resolve = uri.resolve(StringsKt.trimEnd(path, '/') + "/" + page);
        } else {
            resolve = uri.resolve(registration);
        }
        if (Intrinsics.areEqual(resolve.getScheme(), "https") && Intrinsics.areEqual(resolve.getHost(), uri.getHost()) && resolve.getPort() == uri.getPort() && resolve.getUserInfo() == null && resolve.getFragment() == null) {
            String path2 = resolve.getPath();
            String path3 = uri.getPath();
            Intrinsics.checkNotNullExpressionValue(path3, "getPath(...)");
            if (Intrinsics.areEqual(path2, StringsKt.trimEnd(path3, '/') + "/" + page)) {
                return resolve.toASCIIString();
            }
        }
        throw new IllegalArgumentException("账号页面地址无效，请联系管理员".toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0187, code lost:
    
        if (r3.length() == 0) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.example.xie.workbench.auth.MemberOrder create(com.example.xie.workbench.auth.MemberOffers r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.MembershipClient.create(com.example.xie.workbench.auth.MemberOffers, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):com.example.xie.workbench.auth.MemberOrder");
    }

    public final MemberPaymentStatus status(MemberOrder order) {
        Intrinsics.checkNotNullParameter(order, "order");
        if (!new Regex("[A-Za-z0-9]{1,32}").matches(order.getId())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        JSONObject call$default = getRenewal() ? call$default(this, "api/membership/orders/" + order.getId(), null, false, 6, null) : call("api/vip-purchases/orders/" + order.getId() + "/status", new JSONObject().put("accessToken", order.getPurchaseToken()), false);
        boolean z = call$default.getBoolean("paid");
        List listOf = CollectionsKt.listOf((Object[]) new String[]{"FAILED", "CLOSED", "CANCELLED", "EXPIRED", "REFUNDED"});
        String optString = call$default.optString(NotificationCompat.CATEGORY_STATUS);
        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        String upperCase = optString.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        boolean contains = listOf.contains(upperCase);
        String optString2 = call$default.optString("message");
        Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
        String take = StringsKt.take(optString2, 500);
        String optString3 = z ? call$default.optString("vipRegistrationCode") : "";
        Intrinsics.checkNotNull(optString3);
        String optString4 = z ? call$default.optString("registrationUrl") : "";
        Intrinsics.checkNotNull(optString4);
        return new MemberPaymentStatus(z, contains, take, optString3, optString4);
    }

    /* compiled from: MembershipClient.kt */
    @Metadata(m443d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005J\u0016\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u0016\u0010\u0015\u001a\n \u0016*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n¨\u0006\u0019"}, m444d2 = {"Lcom/example/xie/workbench/auth/MembershipClient$Companion;", "", "<init>", "()V", "VERSION", "", "COMPANY", "CODES", "", "getCODES", "()Ljava/util/List;", "SVIP_CODES", "getSVIP_CODES", "DAYS", "", "getDAYS", "isAlipayCashier", "", "value", "allowedQr", "provider", "yuan", "kotlin.jvm.PlatformType", "amount", "Ljava/math/BigDecimal;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getCODES() {
            return MembershipClient.CODES;
        }

        public final List<String> getSVIP_CODES() {
            return MembershipClient.SVIP_CODES;
        }

        public final List<Integer> getDAYS() {
            return MembershipClient.DAYS;
        }

        public final boolean isAlipayCashier(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return allowedQr(value, "Alipay") && Intrinsics.areEqual(new URI(value).getHost(), "openapi.alipay.com");
        }

        public final boolean allowedQr(String value, String provider) {
            Object m8696constructorimpl;
            int length;
            boolean z;
            List split$default;
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(provider, "provider");
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                length = value.length();
                z = true;
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            if (1 > length || length >= 4097) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            URI uri = new URI(value);
            if (uri.getUserInfo() != null || uri.getFragment() != null) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (Intrinsics.areEqual(provider, "WeChat")) {
                if (Intrinsics.areEqual(uri.getScheme(), "weixin") && Intrinsics.areEqual(uri.getHost(), "wxpay") && uri.getPort() == -1) {
                }
                z = false;
            } else {
                if (Intrinsics.areEqual(provider, "Alipay") && Intrinsics.areEqual(uri.getScheme(), "https") && (uri.getPort() == -1 || uri.getPort() == 443)) {
                    String host = uri.getHost();
                    if (!Intrinsics.areEqual(host, "qr.alipay.com")) {
                        if (Intrinsics.areEqual(host, "openapi.alipay.com") && Intrinsics.areEqual(uri.getRawPath(), "/gateway.do")) {
                            String rawQuery = uri.getRawQuery();
                            ArrayList arrayList = null;
                            if (rawQuery != null && (split$default = StringsKt.split$default((CharSequence) rawQuery, new char[]{Typography.amp}, false, 0, 6, (Object) null)) != null) {
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj : split$default) {
                                    if (StringsKt.startsWith$default((String) obj, "method=", false, 2, (Object) null)) {
                                        arrayList2.add(obj);
                                    }
                                }
                                arrayList = arrayList2;
                            }
                            if (Intrinsics.areEqual(arrayList, CollectionsKt.listOf("method=alipay.trade.page.pay"))) {
                            }
                        }
                    }
                }
                z = false;
            }
            m8696constructorimpl = Result.m8696constructorimpl(Boolean.valueOf(z));
            if (Result.m8702isFailureimpl(m8696constructorimpl)) {
                m8696constructorimpl = false;
            }
            return ((Boolean) m8696constructorimpl).booleanValue();
        }

        public final String yuan(BigDecimal amount) {
            Intrinsics.checkNotNullParameter(amount, "amount");
            return amount.stripTrailingZeros().toPlainString();
        }
    }
}
