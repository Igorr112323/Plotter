package com.example.xie.wxapi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.example.xie.MainActivity;
import com.tencent.p005mm.opensdk.modelbase.BaseReq;
import com.tencent.p005mm.opensdk.modelbase.BaseResp;
import com.tencent.p005mm.opensdk.openapi.IWXAPI;
import com.tencent.p005mm.opensdk.openapi.IWXAPIEventHandler;
import com.tencent.p005mm.opensdk.openapi.WXAPIFactory;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WXPayEntryActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m443d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0014J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\rH\u0002J\u0012\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\bH\u0014R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m444d2 = {"Lcom/example/xie/wxapi/WXPayEntryActivity;", "Landroid/app/Activity;", "Lcom/tencent/mm/opensdk/openapi/IWXAPIEventHandler;", "<init>", "()V", "api", "Lcom/tencent/mm/opensdk/openapi/IWXAPI;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "handle", "value", "onReq", "request", "Lcom/tencent/mm/opensdk/modelbase/BaseReq;", "onResp", "response", "Lcom/tencent/mm/opensdk/modelbase/BaseResp;", "onDestroy", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class WXPayEntryActivity extends Activity implements IWXAPIEventHandler {
    public static final int $stable = 8;
    private IWXAPI api;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        handle(intent);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        handle(intent);
    }

    private final void handle(Intent value) {
        Object objM8696constructorimpl;
        IWXAPI iwxapi = this.api;
        if (iwxapi != null) {
            iwxapi.detach();
        }
        boolean z = true;
        this.api = WXAPIFactory.createWXAPI(this, null, true);
        try {
            Result.Companion companion = Result.INSTANCE;
            WXPayEntryActivity wXPayEntryActivity = this;
            IWXAPI iwxapi2 = this.api;
            if (iwxapi2 == null || !iwxapi2.handleIntent(value, this)) {
                z = false;
            }
            objM8696constructorimpl = Result.m8696constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8702isFailureimpl(objM8696constructorimpl)) {
            objM8696constructorimpl = false;
        }
        if (((Boolean) objM8696constructorimpl).booleanValue()) {
            return;
        }
        finish();
    }

    @Override // com.tencent.p005mm.opensdk.openapi.IWXAPIEventHandler
    public void onReq(BaseReq request) {
        finish();
    }

    @Override // com.tencent.p005mm.opensdk.openapi.IWXAPIEventHandler
    public void onResp(BaseResp response) {
        if (response != null && response.getType() == 5) {
            startActivity(new Intent(this, (Class<?>) MainActivity.class).addFlags(603979776));
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        IWXAPI iwxapi = this.api;
        if (iwxapi != null) {
            iwxapi.detach();
        }
        super.onDestroy();
    }
}
