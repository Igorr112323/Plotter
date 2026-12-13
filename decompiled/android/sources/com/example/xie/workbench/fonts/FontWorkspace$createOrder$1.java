package com.example.xie.workbench.fonts;

import com.example.xie.workbench.auth.MembershipClient;
import com.tencent.p005mm.opensdk.constants.ConstantsAPI;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$createOrder$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {828}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class FontWorkspace$createOrder$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ String $provider;
    final /* synthetic */ int $quantity;
    final /* synthetic */ int $revision;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$createOrder$1(int i, FontWorkspace fontWorkspace, String str, int i2, Continuation<? super FontWorkspace$createOrder$1> continuation) {
        super(1, continuation);
        this.$revision = i;
        this.this$0 = fontWorkspace;
        this.$provider = str;
        this.$quantity = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new FontWorkspace$createOrder$1(this.$revision, this.this$0, this.$provider, this.$quantity, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((FontWorkspace$createOrder$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        int i2;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new FontWorkspace$createOrder$1$order$1(this.this$0, this.$provider, this.$quantity, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            JSONObject jSONObject = (JSONObject) obj;
            int i4 = this.$revision;
            i2 = this.this$0.fontPurchaseRevision;
            if (i4 != i2) {
                return Unit.INSTANCE;
            }
            this.this$0.setPaymentOrder(jSONObject);
            FontWorkspace fontWorkspace = this.this$0;
            MembershipClient.Companion companion = MembershipClient.INSTANCE;
            String string = jSONObject.getString("paymentQrContent");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (companion.isAlipayCashier(string)) {
                str = "付款后请返回此页查询结果";
            } else {
                str = "请使用" + (Intrinsics.areEqual(this.$provider, ConstantsAPI.Token.WX_TOKEN_PLATFORMID_VALUE) ? "微信" : "支付宝") + "扫码支付";
            }
            fontWorkspace.setStatus(str);
            return Unit.INSTANCE;
        } catch (Exception e) {
            if (!(e instanceof CancellationException)) {
                int i5 = this.$revision;
                i = this.this$0.fontPurchaseRevision;
                if (i5 != i) {
                    return Unit.INSTANCE;
                }
            }
            throw e;
        }
    }
}
