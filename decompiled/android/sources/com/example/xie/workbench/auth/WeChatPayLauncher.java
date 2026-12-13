package com.example.xie.workbench.auth;

import android.content.Context;
import com.tencent.p005mm.opensdk.modelpay.PayReq;
import com.tencent.p005mm.opensdk.openapi.IWXAPI;
import com.tencent.p005mm.opensdk.openapi.WXAPIFactory;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WeChatPayLauncher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m443d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m444d2 = {"Lcom/example/xie/workbench/auth/WeChatPayLauncher;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "order", "Lcom/example/xie/workbench/auth/MemberOrder;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class WeChatPayLauncher {
    public static final int $stable = 0;
    public static final WeChatPayLauncher INSTANCE = new WeChatPayLauncher();

    private WeChatPayLauncher() {
    }

    public final void launch(Context context, MemberOrder order) {
        Object objM8696constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(order, "order");
        if (order.getExpires().compareTo(Instant.now()) <= 0) {
            throw new IllegalStateException("订单已过期，请刷新".toString());
        }
        WeChatAppPayment weChatApp = order.getWeChatApp();
        if (weChatApp == null) {
            throw new IllegalStateException("服务器尚未启用微信一键支付，请联系管理员更新".toString());
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            WeChatPayLauncher weChatPayLauncher = this;
            objM8696constructorimpl = Result.m8696constructorimpl(context.getPackageManager().getPackageInfo("com.tencent.mm", 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m8703isSuccessimpl(objM8696constructorimpl)) {
            throw new IllegalStateException("请先安装微信".toString());
        }
        IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(context.getApplicationContext(), weChatApp.getAppId(), true);
        try {
            if (!iwxapiCreateWXAPI.isWXAppInstalled()) {
                throw new IllegalStateException("请先安装微信".toString());
            }
            if (iwxapiCreateWXAPI.getWXAppSupportAPI() < 570425345) {
                throw new IllegalStateException("请更新微信后重试".toString());
            }
            if (!iwxapiCreateWXAPI.registerApp(weChatApp.getAppId())) {
                throw new IllegalStateException("微信支付初始化失败，请重试".toString());
            }
            PayReq payReq = new PayReq();
            payReq.appId = weChatApp.getAppId();
            payReq.partnerId = weChatApp.getPartnerId();
            payReq.prepayId = weChatApp.getPrepayId();
            payReq.packageValue = weChatApp.getPackageValue();
            payReq.nonceStr = weChatApp.getNonceStr();
            payReq.timeStamp = weChatApp.getTimeStamp();
            payReq.sign = weChatApp.getSign();
            if (!iwxapiCreateWXAPI.sendReq(payReq)) {
                throw new IllegalStateException("无法打开微信支付，请重试".toString());
            }
            iwxapiCreateWXAPI.detach();
        } catch (Throwable th2) {
            iwxapiCreateWXAPI.detach();
            throw th2;
        }
    }
}
