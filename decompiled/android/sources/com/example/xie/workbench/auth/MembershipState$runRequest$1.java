package com.example.xie.workbench.auth;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MembershipState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.auth.MembershipState$runRequest$1", m455f = "MembershipState.kt", m456i = {0}, m457l = {200}, m458m = "invokeSuspend", m459n = {"$this$launch"}, m460s = {"L$0"})
/* loaded from: classes2.dex */
final class MembershipState$runRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $fallback;
    final /* synthetic */ Function1<Continuation<? super Unit>, Object> $request;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MembershipState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MembershipState$runRequest$1(Function1<? super Continuation<? super Unit>, ? extends Object> function1, MembershipState membershipState, String str, Continuation<? super MembershipState$runRequest$1> continuation) {
        super(2, continuation);
        this.$request = function1;
        this.this$0 = membershipState;
        this.$fallback = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MembershipState$runRequest$1 membershipState$runRequest$1 = new MembershipState$runRequest$1(this.$request, this.this$0, this.$fallback, continuation);
        membershipState$runRequest$1.L$0 = obj;
        return membershipState$runRequest$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MembershipState$runRequest$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0063, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005e, code lost:
    
        if (kotlinx.coroutines.CoroutineScopeKt.isActive(r0) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0036, code lost:
    
        if (kotlinx.coroutines.CoroutineScopeKt.isActive(r0) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0038, code lost:
    
        r5.this$0.setBusy(false);
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r5.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L22
            if (r2 != r4) goto L1a
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L14 java.lang.Exception -> L16 java.util.concurrent.CancellationException -> L18
            goto L32
        L14:
            r6 = move-exception
            goto L65
        L16:
            r6 = move-exception
            goto L3e
        L18:
            r6 = move-exception
            goto L64
        L1a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L22:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r6 = r5.$request     // Catch: java.lang.Throwable -> L14 java.lang.Exception -> L16 java.util.concurrent.CancellationException -> L18
            r5.L$0 = r0     // Catch: java.lang.Throwable -> L14 java.lang.Exception -> L16 java.util.concurrent.CancellationException -> L18
            r5.label = r4     // Catch: java.lang.Throwable -> L14 java.lang.Exception -> L16 java.util.concurrent.CancellationException -> L18
            java.lang.Object r6 = r6.invoke(r5)     // Catch: java.lang.Throwable -> L14 java.lang.Exception -> L16 java.util.concurrent.CancellationException -> L18
            if (r6 != r1) goto L32
            return r1
        L32:
            boolean r6 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
            if (r6 == 0) goto L61
        L38:
            com.example.xie.workbench.auth.MembershipState r5 = r5.this$0
            com.example.xie.workbench.auth.MembershipState.access$setBusy(r5, r3)
            goto L61
        L3e:
            com.example.xie.workbench.auth.MembershipState r1 = r5.this$0     // Catch: java.lang.Throwable -> L14
            com.example.xie.workbench.auth.MemberPaymentStatus r1 = r1.getResult()     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L4d
            boolean r1 = r1.getPaid()     // Catch: java.lang.Throwable -> L14
            if (r1 != r4) goto L4d
            goto L5a
        L4d:
            com.example.xie.workbench.auth.MembershipState r1 = r5.this$0     // Catch: java.lang.Throwable -> L14
            java.lang.String r6 = r6.getMessage()     // Catch: java.lang.Throwable -> L14
            if (r6 != 0) goto L57
            java.lang.String r6 = r5.$fallback     // Catch: java.lang.Throwable -> L14
        L57:
            com.example.xie.workbench.auth.MembershipState.access$setMessage(r1, r6)     // Catch: java.lang.Throwable -> L14
        L5a:
            boolean r6 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
            if (r6 == 0) goto L61
            goto L38
        L61:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L64:
            throw r6     // Catch: java.lang.Throwable -> L14
        L65:
            boolean r0 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
            if (r0 == 0) goto L70
            com.example.xie.workbench.auth.MembershipState r5 = r5.this$0
            com.example.xie.workbench.auth.MembershipState.access$setBusy(r5, r3)
        L70:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.MembershipState$runRequest$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
