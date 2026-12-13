package com.example.xie.workbench.auth;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MembershipState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.auth.MembershipState$watchOrder$1", m455f = "MembershipState.kt", m456i = {0, 1, 2, 2}, m457l = {215, 217, 225}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", "$this$launch", NotificationCompat.CATEGORY_STATUS}, m460s = {"L$0", "L$0", "L$0", "L$1"})
/* loaded from: classes2.dex */
final class MembershipState$watchOrder$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MembershipClient $api;
    final /* synthetic */ MemberOrder $checkout;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MembershipState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MembershipState$watchOrder$1(MembershipState membershipState, MemberOrder memberOrder, MembershipClient membershipClient, Continuation<? super MembershipState$watchOrder$1> continuation) {
        super(2, continuation);
        this.this$0 = membershipState;
        this.$checkout = memberOrder;
        this.$api = membershipClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MembershipState$watchOrder$1 membershipState$watchOrder$1 = new MembershipState$watchOrder$1(this.this$0, this.$checkout, this.$api, continuation);
        membershipState$watchOrder$1.L$0 = obj;
        return membershipState$watchOrder$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MembershipState$watchOrder$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b8, code lost:
    
        if (r9 == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0045, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(2500, r9) == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ff  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0065 -> B:14:0x0068). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.MembershipState$watchOrder$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
