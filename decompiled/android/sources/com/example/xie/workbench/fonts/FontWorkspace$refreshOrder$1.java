package com.example.xie.workbench.fonts;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$refreshOrder$1", m455f = "FontWorkspace.kt", m456i = {0, 1, 1, 1}, m457l = {842, 846}, m458m = "invokeSuspend", m459n = {"api", "api", "result", "paid"}, m460s = {"L$0", "L$0", "L$1", "I$0"})
/* loaded from: classes2.dex */
final class FontWorkspace$refreshOrder$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ JSONObject $order;
    final /* synthetic */ int $revision;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$refreshOrder$1(FontWorkspace fontWorkspace, int i, JSONObject jSONObject, Continuation<? super FontWorkspace$refreshOrder$1> continuation) {
        super(1, continuation);
        this.this$0 = fontWorkspace;
        this.$revision = i;
        this.$order = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new FontWorkspace$refreshOrder$1(this.this$0, this.$revision, this.$order, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((FontWorkspace$refreshOrder$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a4, code lost:
    
        if (r9 == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a6, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
    
        if (r9 == r0) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2c
            if (r1 == r4) goto L24
            if (r1 != r3) goto L1c
            java.lang.Object r0 = r8.L$1
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            java.lang.Object r0 = r8.L$0
            com.example.xie.workbench.auth.FontCloudClient r0 = (com.example.xie.workbench.auth.FontCloudClient) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto La7
        L1c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L24:
            java.lang.Object r1 = r8.L$0
            com.example.xie.workbench.auth.FontCloudClient r1 = (com.example.xie.workbench.auth.FontCloudClient) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L59
        L2c:
            kotlin.ResultKt.throwOnFailure(r9)
            com.example.xie.workbench.fonts.FontWorkspace r9 = r8.this$0
            kotlin.jvm.functions.Function0 r9 = com.example.xie.workbench.fonts.FontWorkspace.access$getCloud$p(r9)
            java.lang.Object r9 = r9.invoke()
            r1 = r9
            com.example.xie.workbench.auth.FontCloudClient r1 = (com.example.xie.workbench.auth.FontCloudClient) r1
            kotlinx.coroutines.CoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9
            com.example.xie.workbench.fonts.FontWorkspace$refreshOrder$1$result$1 r5 = new com.example.xie.workbench.fonts.FontWorkspace$refreshOrder$1$result$1
            org.json.JSONObject r6 = r8.$order
            r5.<init>(r1, r6, r2)
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = r8
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r8.L$0 = r1
            r8.label = r4
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r5, r6)
            if (r9 != r0) goto L59
            goto La6
        L59:
            org.json.JSONObject r9 = (org.json.JSONObject) r9
            int r5 = r8.$revision
            com.example.xie.workbench.fonts.FontWorkspace r6 = r8.this$0
            int r6 = com.example.xie.workbench.fonts.FontWorkspace.access$getFontPurchaseRevision$p(r6)
            if (r5 == r6) goto L68
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L68:
            java.lang.String r5 = "paid"
            boolean r6 = r9.optBoolean(r5)
            java.lang.String r7 = "status"
            if (r6 != 0) goto L7e
            java.lang.String r6 = r9.optString(r7)
            boolean r5 = kotlin.text.StringsKt.equals(r6, r5, r4)
            if (r5 == 0) goto L7d
            goto L7e
        L7d:
            r4 = 0
        L7e:
            if (r4 == 0) goto Lc6
            kotlinx.coroutines.CoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            com.example.xie.workbench.fonts.FontWorkspace$refreshOrder$1$entitlement$1 r6 = new com.example.xie.workbench.fonts.FontWorkspace$refreshOrder$1$entitlement$1
            r6.<init>(r1, r2)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r2 = r8
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r8.L$0 = r1
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$1 = r9
            r8.I$0 = r4
            r8.label = r3
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r2)
            if (r9 != r0) goto La7
        La6:
            return r0
        La7:
            org.json.JSONObject r9 = (org.json.JSONObject) r9
            com.example.xie.workbench.fonts.FontWorkspace r0 = r8.this$0
            com.example.xie.workbench.fonts.FontWorkspace.access$updateEntitlement(r0, r9)
            int r9 = r8.$revision
            com.example.xie.workbench.fonts.FontWorkspace r0 = r8.this$0
            int r0 = com.example.xie.workbench.fonts.FontWorkspace.access$getFontPurchaseRevision$p(r0)
            if (r9 != r0) goto Le5
            com.example.xie.workbench.fonts.FontWorkspace r9 = r8.this$0
            r9.closeFontPurchase()
            com.example.xie.workbench.fonts.FontWorkspace r8 = r8.this$0
            java.lang.String r9 = "支付成功，额度已更新"
            com.example.xie.workbench.fonts.FontWorkspace.access$setStatus(r8, r9)
            goto Le5
        Lc6:
            com.example.xie.workbench.fonts.FontWorkspace r8 = r8.this$0
            java.lang.String r0 = r9.optString(r7)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "订单状态："
            r1.<init>(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "message"
            java.lang.String r9 = r9.optString(r1, r0)
            com.example.xie.workbench.fonts.FontWorkspace.access$setStatus(r8, r9)
        Le5:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace$refreshOrder$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
