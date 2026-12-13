package com.example.xie.workbench.auth;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: MembershipState.kt */
@Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.auth.MembershipState$pay$1", m455f = "MembershipState.kt", m456i = {1, 1, 2, 2, 2, 3, 3, 4, 4, 4}, m457l = {145, 158, FeedbackClient.MAX_CONTACT, 166, 172}, m458m = "invokeSuspend", m459n = {"latest", "previous", "latest", "previous", NotificationCompat.CATEGORY_STATUS, "latest", "previous", "latest", "previous", "error"}, m460s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
final class MembershipState$pay$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ MembershipClient $api;
    final /* synthetic */ MemberOffers $confirmed;
    final /* synthetic */ boolean $refresh;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ MembershipState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MembershipState$pay$1(MembershipState membershipState, MembershipClient membershipClient, MemberOffers memberOffers, boolean z, Continuation<? super MembershipState$pay$1> continuation) {
        super(1, continuation);
        this.this$0 = membershipState;
        this.$api = membershipClient;
        this.$confirmed = memberOffers;
        this.$refresh = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MembershipState$pay$1(this.this$0, this.$api, this.$confirmed, this.$refresh, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((MembershipState$pay$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x008a, code lost:
    
        if (r0 == r2) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x01d7, code lost:
    
        if (r4.equals("PAYMENT_REFRESH_REQUIRED") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x025a, code lost:
    
        r22.this$0.setRefreshRequired(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x01e1, code lost:
    
        if (r4.equals("PAYMENT_SWITCH_WAIT") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x01eb, code lost:
    
        if (r4.equals("PAYMENT_ORDER_PREPARING") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x020a, code lost:
    
        if (r4.equals("PRICE_CONFIRMATION_REQUIRED") != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0215, code lost:
    
        r22.this$0.setRefreshRequired(false);
        r22.this$0.setOffers(null);
        r3 = r22.this$0;
        r22.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8);
        r22.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7);
        r22.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0);
        r22.L$3 = r3;
        r22.label = 5;
        r0 = r3.loadOffers(r22.$api, r22);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0241, code lost:
    
        if (r0 != r2) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0213, code lost:
    
        if (r4.equals("MEMBERSHIP_PRICE_CHANGED") != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0257, code lost:
    
        if (r4.equals("ACTIVE_SUBSCRIPTION_EXISTS") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x012c, code lost:
    
        if (r0 == r2) goto L106;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x025f A[IGNORE_THROW_SPLIT] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.MembershipState$pay$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
