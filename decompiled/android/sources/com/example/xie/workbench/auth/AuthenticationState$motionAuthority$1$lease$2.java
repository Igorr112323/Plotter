package com.example.xie.workbench.auth;

import com.example.xie.workbench.machine.MotionAuthority;
import com.example.xie.workbench.machine.MotionPlan;
import com.example.xie.workbench.machine.PendingPage;
import com.example.xie.workbench.machine.WritePermitVerifier;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: AuthenticationState.kt */
@Metadata(m443d1 = {"\u0000I\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0096@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rJ&\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u0015J0\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096@¢\u0006\u0002\u0010\u001aJ&\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u001eJ0\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0002\u0010\u001fJ0\u0010 \u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010\"H\u0082@¢\u0006\u0002\u0010#R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006$"}, m444d2 = {"com/example/xie/workbench/auth/AuthenticationState$motionAuthority$1$lease$2", "Lcom/example/xie/workbench/machine/MotionAuthority$Lease;", "valid", "", "getValid", "()Z", "pendingPage", "Lcom/example/xie/workbench/machine/PendingPage;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "issue", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "plan", "Lcom/example/xie/workbench/machine/MotionPlan;", "(Lcom/example/xie/workbench/machine/MotionPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "replacePage", "page", "confirmedIdle", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/PendingPage;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startPage", "", "permit", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportProgress", "acknowledged", "", "remainingSeconds", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;ILjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finished", "outcome", "", "(Lcom/example/xie/workbench/machine/MotionPlan;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lcom/example/xie/workbench/machine/MotionPlan;Ljava/lang/String;ILcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveResult", "proof", "Lcom/example/xie/workbench/machine/WriteTaskProof;", "(Lcom/example/xie/workbench/machine/MotionPlan;Ljava/lang/String;ILcom/example/xie/workbench/machine/WriteTaskProof;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class AuthenticationState$motionAuthority$1$lease$2 implements MotionAuthority.Lease {
    final /* synthetic */ AuthorizationClient $api;
    final /* synthetic */ int $epoch;
    final /* synthetic */ AuthSession $original;
    final /* synthetic */ AuthenticationState this$0;

    AuthenticationState$motionAuthority$1$lease$2(int i, AuthenticationState authenticationState, AuthSession authSession, AuthorizationClient authorizationClient) {
        this.$epoch = i;
        this.this$0 = authenticationState;
        this.$original = authSession;
        this.$api = authorizationClient;
    }

    @Override // com.example.xie.workbench.machine.MotionAuthority.Lease
    public boolean getValid() {
        int i;
        AuthSession session;
        int i2 = this.$epoch;
        i = this.this$0.generation;
        if (i2 != i || !this.this$0.getCanWrite()) {
            return false;
        }
        session = this.this$0.getSession();
        return Intrinsics.areEqual(session != null ? session.getToken() : null, this.$original.getToken()) && this.$original.getExpires().compareTo(Instant.now()) > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // com.example.xie.workbench.machine.MotionAuthority.Lease
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object pendingPage(kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.PendingPage> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$pendingPage$1
            if (r0 == 0) goto L14
            r0 = r9
            com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$pendingPage$1 r0 = (com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$pendingPage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$pendingPage$1 r0 = new com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$pendingPage$1
            r0.<init>(r8, r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            java.lang.String r3 = "登录状态已改变，请重新登录"
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r9)
            goto L59
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            kotlin.ResultKt.throwOnFailure(r9)
            boolean r9 = r8.getValid()
            if (r9 == 0) goto L6c
            kotlinx.coroutines.CoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9
            com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$pendingPage$page$1 r2 = new com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$pendingPage$page$1
            com.example.xie.workbench.auth.AuthorizationClient r5 = r8.$api
            com.example.xie.workbench.auth.AuthSession r6 = r8.$original
            r7 = 0
            r2.<init>(r5, r6, r7)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.label = r4
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r2, r0)
            if (r9 != r1) goto L59
            return r1
        L59:
            com.example.xie.workbench.machine.PendingPage r9 = (com.example.xie.workbench.machine.PendingPage) r9
            boolean r8 = r8.getValid()
            if (r8 == 0) goto L62
            return r9
        L62:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = r3.toString()
            r8.<init>(r9)
            throw r8
        L6c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = r3.toString()
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2.pendingPage(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.example.xie.workbench.machine.MotionAuthority.Lease
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object issue(com.example.xie.workbench.machine.MotionPlan r8, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.WritePermitVerifier.VerifiedPlan> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$issue$1
            if (r0 == 0) goto L14
            r0 = r9
            com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$issue$1 r0 = (com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$issue$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$issue$1 r0 = new com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$issue$1
            r0.<init>(r7, r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r8 = r0.L$0
            com.example.xie.workbench.machine.MotionPlan r8 = (com.example.xie.workbench.machine.MotionPlan) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5c
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            kotlin.ResultKt.throwOnFailure(r9)
            boolean r9 = r7.getValid()
            if (r9 == 0) goto L7a
            kotlinx.coroutines.CoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9
            com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$issue$2 r2 = new com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$issue$2
            com.example.xie.workbench.auth.AuthorizationClient r4 = r7.$api
            com.example.xie.workbench.auth.AuthSession r5 = r7.$original
            r6 = 0
            r2.<init>(r4, r5, r8, r6)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r2, r0)
            if (r9 != r1) goto L5c
            return r1
        L5c:
            r0 = r9
            com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan r0 = (com.example.xie.workbench.machine.WritePermitVerifier.VerifiedPlan) r0
            boolean r8 = r8.isPageWrite()
            if (r8 != 0) goto L79
            boolean r7 = r7.getValid()
            if (r7 == 0) goto L6c
            goto L79
        L6c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "申请期间会话已失效"
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L79:
            return r9
        L7a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Check failed."
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2.issue(com.example.xie.workbench.machine.MotionPlan, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.example.xie.workbench.machine.MotionAuthority.Lease
    public Object replacePage(MotionPlan motionPlan, PendingPage pendingPage, boolean z, Continuation<? super WritePermitVerifier.VerifiedPlan> continuation) {
        if (!getValid()) {
            throw new IllegalStateException("登录状态已改变，请重新登录".toString());
        }
        return BuildersKt.withContext(Dispatchers.getIO(), new AuthenticationState$motionAuthority$1$lease$2$replacePage$3(this.$api, this.$original, motionPlan, pendingPage, z, null), continuation);
    }

    @Override // com.example.xie.workbench.machine.MotionAuthority.Lease
    public Object startPage(MotionPlan motionPlan, WritePermitVerifier.VerifiedPlan verifiedPlan, Continuation<? super Unit> continuation) {
        if (!getValid() || !Intrinsics.areEqual(motionPlan.getId(), verifiedPlan.getBinding().getJobId())) {
            throw new IllegalStateException("开始前书写任务或登录会话已失效".toString());
        }
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new AuthenticationState$motionAuthority$1$lease$2$startPage$3(this.$api, this.$original, verifiedPlan, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    @Override // com.example.xie.workbench.machine.MotionAuthority.Lease
    public Object reportProgress(MotionPlan motionPlan, WritePermitVerifier.VerifiedPlan verifiedPlan, int i, Integer num, Continuation<? super Unit> continuation) {
        if (!Intrinsics.areEqual(motionPlan.getId(), verifiedPlan.getBinding().getJobId())) {
            throw new IllegalStateException("Check failed.");
        }
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new AuthenticationState$motionAuthority$1$lease$2$reportProgress$2(this.$api, verifiedPlan, i, num, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    @Override // com.example.xie.workbench.machine.MotionAuthority.Lease
    public Object finished(MotionPlan motionPlan, String str, int i, Continuation<? super Unit> continuation) {
        Object saveResult = saveResult(motionPlan, str, i, null, continuation);
        return saveResult == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? saveResult : Unit.INSTANCE;
    }

    @Override // com.example.xie.workbench.machine.MotionAuthority.Lease
    public Object finished(MotionPlan motionPlan, String str, int i, WritePermitVerifier.VerifiedPlan verifiedPlan, Continuation<? super Unit> continuation) {
        Object saveResult;
        WritePermitVerifier.Binding binding;
        return (Intrinsics.areEqual((verifiedPlan == null || (binding = verifiedPlan.getBinding()) == null) ? null : binding.getJobId(), motionPlan.getId()) && (saveResult = saveResult(motionPlan, str, i, verifiedPlan.getTaskProof(), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? saveResult : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object saveResult(com.example.xie.workbench.machine.MotionPlan r14, java.lang.String r15, int r16, com.example.xie.workbench.machine.WriteTaskProof r17, kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            r13 = this;
            r0 = r18
            boolean r1 = r0 instanceof com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$saveResult$1
            if (r1 == 0) goto L16
            r1 = r0
            com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$saveResult$1 r1 = (com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$saveResult$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L16
            int r0 = r1.label
            int r0 = r0 - r3
            r1.label = r0
            goto L1b
        L16:
            com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$saveResult$1 r1 = new com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$saveResult$1
            r1.<init>(r13, r0)
        L1b:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L42
            if (r3 != r4) goto L3a
            int r14 = r1.I$0
            java.lang.Object r14 = r1.L$2
            com.example.xie.workbench.machine.WriteTaskProof r14 = (com.example.xie.workbench.machine.WriteTaskProof) r14
            java.lang.Object r2 = r1.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.L$0
            com.example.xie.workbench.machine.MotionPlan r1 = (com.example.xie.workbench.machine.MotionPlan) r1
            kotlin.ResultKt.throwOnFailure(r0)
            goto L86
        L3a:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L42:
            kotlin.ResultKt.throwOnFailure(r0)
            boolean r0 = r14.isPageWrite()
            if (r0 != 0) goto L4e
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        L4e:
            kotlinx.coroutines.NonCancellable r0 = kotlinx.coroutines.NonCancellable.INSTANCE
            kotlinx.coroutines.CoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r3 = (kotlin.coroutines.CoroutineContext) r3
            kotlin.coroutines.CoroutineContext r0 = r0.plus(r3)
            com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$saveResult$2 r5 = new com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$saveResult$2
            com.example.xie.workbench.auth.AuthorizationClient r6 = r13.$api
            com.example.xie.workbench.auth.AuthSession r7 = r13.$original
            r12 = 0
            r8 = r14
            r9 = r15
            r10 = r16
            r11 = r17
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
            r1.L$0 = r14
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r15)
            r1.L$1 = r14
            r1.L$2 = r11
            r1.I$0 = r10
            r1.label = r4
            java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r0, r5, r1)
            if (r14 != r2) goto L85
            return r2
        L85:
            r14 = r11
        L86:
            com.example.xie.workbench.auth.AuthenticationState r0 = r13.this$0
            kotlinx.coroutines.CoroutineScope r1 = com.example.xie.workbench.auth.AuthenticationState.access$getScope$p(r0)
            kotlinx.coroutines.CoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getIO()
            r2 = r0
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$saveResult$3 r0 = new com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2$saveResult$3
            com.example.xie.workbench.auth.AuthorizationClient r3 = r13.$api
            com.example.xie.workbench.auth.AuthSession r13 = r13.$original
            r4 = 0
            r0.<init>(r14, r3, r13, r4)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 2
            r6 = 0
            r3 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.AuthenticationState$motionAuthority$1$lease$2.saveResult(com.example.xie.workbench.machine.MotionPlan, java.lang.String, int, com.example.xie.workbench.machine.WriteTaskProof, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
