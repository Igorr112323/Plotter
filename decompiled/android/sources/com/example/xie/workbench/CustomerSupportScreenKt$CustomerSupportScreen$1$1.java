package com.example.xie.workbench;

import android.content.Context;
import com.example.xie.workbench.auth.ServerProfile;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CustomerSupportScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.CustomerSupportScreenKt$CustomerSupportScreen$1$1", m455f = "CustomerSupportScreen.kt", m456i = {0, 1, 2}, m457l = {36, 37, 37}, m458m = "invokeSuspend", m459n = {"sync", "sync", "sync"}, m460s = {"L$0", "L$0", "L$0"})
final class CustomerSupportScreenKt$CustomerSupportScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CustomerSupportChat $chat;
    final /* synthetic */ Context $context;
    final /* synthetic */ ServerProfile $profile;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CustomerSupportScreenKt$CustomerSupportScreen$1$1(ServerProfile serverProfile, Context context, CustomerSupportChat customerSupportChat, Continuation<? super CustomerSupportScreenKt$CustomerSupportScreen$1$1> continuation) {
        super(2, continuation);
        this.$profile = serverProfile;
        this.$context = context;
        this.$chat = customerSupportChat;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CustomerSupportScreenKt$CustomerSupportScreen$1$1(this.$profile, this.$context, this.$chat, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CustomerSupportScreenKt$CustomerSupportScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0058 A[PHI: r1
      0x0058: PHI (r1v2 com.example.xie.workbench.CustomerSupportSync) = 
      (r1v1 com.example.xie.workbench.CustomerSupportSync)
      (r1v3 com.example.xie.workbench.CustomerSupportSync)
      (r1v5 com.example.xie.workbench.CustomerSupportSync)
     binds: [B:17:0x0057, B:22:0x0074, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0066 A[PHI: r1
      0x0066: PHI (r1v3 com.example.xie.workbench.CustomerSupportSync) = (r1v2 com.example.xie.workbench.CustomerSupportSync), (r1v7 com.example.xie.workbench.CustomerSupportSync) binds: [B:19:0x0063, B:10:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0074 -> B:18:0x0058). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2a
            if (r1 == r4) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            goto L22
        L12:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1a:
            java.lang.Object r1 = r12.L$0
            com.example.xie.workbench.CustomerSupportSync r1 = (com.example.xie.workbench.CustomerSupportSync) r1
            kotlin.ResultKt.throwOnFailure(r13)
            goto L66
        L22:
            java.lang.Object r1 = r12.L$0
            com.example.xie.workbench.CustomerSupportSync r1 = (com.example.xie.workbench.CustomerSupportSync) r1
            kotlin.ResultKt.throwOnFailure(r13)
            goto L58
        L2a:
            kotlin.ResultKt.throwOnFailure(r13)
            com.example.xie.workbench.auth.ServerProfile r13 = r12.$profile
            if (r13 == 0) goto L77
            com.example.xie.workbench.CustomerSupportSync r5 = new com.example.xie.workbench.CustomerSupportSync
            android.content.Context r13 = r12.$context
            android.content.Context r6 = r13.getApplicationContext()
            java.lang.String r13 = "getApplicationContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r13)
            com.example.xie.workbench.auth.ServerProfile r7 = r12.$profile
            com.example.xie.workbench.CustomerSupportChat r8 = r12.$chat
            r10 = 8
            r11 = 0
            r9 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r13 = r12
            kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
            r12.L$0 = r5
            r12.label = r4
            java.lang.Object r13 = r5.loadCache(r13)
            if (r13 != r0) goto L57
            goto L76
        L57:
            r1 = r5
        L58:
            r13 = r12
            kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
            r12.L$0 = r1
            r12.label = r3
            java.lang.Object r13 = r1.refresh(r13)
            if (r13 != r0) goto L66
            goto L76
        L66:
            r13 = r12
            kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
            r12.L$0 = r1
            r12.label = r2
            r4 = 300000(0x493e0, double:1.482197E-318)
            java.lang.Object r13 = kotlinx.coroutines.DelayKt.delay(r4, r13)
            if (r13 != r0) goto L58
        L76:
            return r0
        L77:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.CustomerSupportScreenKt$CustomerSupportScreen$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
