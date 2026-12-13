package com.example.xie.workbench.auth;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: MembershipState.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.auth.MembershipState", m455f = "MembershipState.kt", m456i = {0}, m457l = {243}, m458m = "finishPayment", m459n = {NotificationCompat.CATEGORY_STATUS}, m460s = {"L$0"})
/* loaded from: classes2.dex */
final class MembershipState$finishPayment$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MembershipState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MembershipState$finishPayment$1(MembershipState membershipState, Continuation<? super MembershipState$finishPayment$1> continuation) {
        super(continuation);
        this.this$0 = membershipState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object finishPayment;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        finishPayment = this.this$0.finishPayment(null, this);
        return finishPayment;
    }
}
