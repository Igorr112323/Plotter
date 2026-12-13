package com.example.xie.workbench.auth;

import com.example.xie.workbench.machine.MotionAuthority;
import com.example.xie.workbench.machine.MotionPlan;
import com.example.xie.workbench.machine.PendingPage;
import com.example.xie.workbench.machine.WritePermitVerifier;
import com.example.xie.workbench.machine.WriteTaskProof;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.NonCancellable;

/* JADX INFO: compiled from: AuthenticationState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000I\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0096@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rJ&\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u0015J0\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096@¢\u0006\u0002\u0010\u001aJ&\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u001eJ0\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0002\u0010\u001fJ0\u0010 \u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010\"H\u0082@¢\u0006\u0002\u0010#R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006$"}, m444d2 = {"com/example/xie/workbench/auth/AuthenticationState$motionAuthority$1$lease$2", "Lcom/example/xie/workbench/machine/MotionAuthority$Lease;", "valid", "", "getValid", "()Z", "pendingPage", "Lcom/example/xie/workbench/machine/PendingPage;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "issue", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "plan", "Lcom/example/xie/workbench/machine/MotionPlan;", "(Lcom/example/xie/workbench/machine/MotionPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "replacePage", "page", "confirmedIdle", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/PendingPage;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startPage", "", "permit", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportProgress", "acknowledged", "", "remainingSeconds", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;ILjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finished", "outcome", "", "(Lcom/example/xie/workbench/machine/MotionPlan;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lcom/example/xie/workbench/machine/MotionPlan;Ljava/lang/String;ILcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveResult", "proof", "Lcom/example/xie/workbench/machine/WriteTaskProof;", "(Lcom/example/xie/workbench/machine/MotionPlan;Ljava/lang/String;ILcom/example/xie/workbench/machine/WriteTaskProof;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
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
        if (this.$epoch != this.this$0.generation || !this.this$0.getCanWrite()) {
            return false;
        }
        AuthSession session = this.this$0.getSession();
        return Intrinsics.areEqual(session != null ? session.getToken() : null, this.$original.getToken()) && this.$original.getExpires().compareTo(Instant.now()) > 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.example.xie.workbench.machine.MotionAuthority.Lease
    public Object pendingPage(Continuation<? super PendingPage> continuation) {
        AuthenticationState$motionAuthority$1$lease$2$pendingPage$1 authenticationState$motionAuthority$1$lease$2$pendingPage$1;
        if (continuation instanceof AuthenticationState$motionAuthority$1$lease$2$pendingPage$1) {
            authenticationState$motionAuthority$1$lease$2$pendingPage$1 = (AuthenticationState$motionAuthority$1$lease$2$pendingPage$1) continuation;
            if ((authenticationState$motionAuthority$1$lease$2$pendingPage$1.label & Integer.MIN_VALUE) != 0) {
                authenticationState$motionAuthority$1$lease$2$pendingPage$1.label -= Integer.MIN_VALUE;
            } else {
                authenticationState$motionAuthority$1$lease$2$pendingPage$1 = new AuthenticationState$motionAuthority$1$lease$2$pendingPage$1(this, continuation);
            }
        } else {
            authenticationState$motionAuthority$1$lease$2$pendingPage$1 = new AuthenticationState$motionAuthority$1$lease$2$pendingPage$1(this, continuation);
        }
        Object objWithContext = authenticationState$motionAuthority$1$lease$2$pendingPage$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = authenticationState$motionAuthority$1$lease$2$pendingPage$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (!getValid()) {
                throw new IllegalStateException("登录状态已改变，请重新登录".toString());
            }
            CoroutineDispatcher io = Dispatchers.getIO();
            AuthenticationState$motionAuthority$1$lease$2$pendingPage$page$1 authenticationState$motionAuthority$1$lease$2$pendingPage$page$1 = new AuthenticationState$motionAuthority$1$lease$2$pendingPage$page$1(this.$api, this.$original, null);
            authenticationState$motionAuthority$1$lease$2$pendingPage$1.label = 1;
            objWithContext = BuildersKt.withContext(io, authenticationState$motionAuthority$1$lease$2$pendingPage$page$1, authenticationState$motionAuthority$1$lease$2$pendingPage$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        PendingPage pendingPage = (PendingPage) objWithContext;
        if (getValid()) {
            return pendingPage;
        }
        throw new IllegalStateException("登录状态已改变，请重新登录".toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.example.xie.workbench.machine.MotionAuthority.Lease
    public Object issue(MotionPlan motionPlan, Continuation<? super WritePermitVerifier.VerifiedPlan> continuation) {
        AuthenticationState$motionAuthority$1$lease$2$issue$1 authenticationState$motionAuthority$1$lease$2$issue$1;
        if (continuation instanceof AuthenticationState$motionAuthority$1$lease$2$issue$1) {
            authenticationState$motionAuthority$1$lease$2$issue$1 = (AuthenticationState$motionAuthority$1$lease$2$issue$1) continuation;
            if ((authenticationState$motionAuthority$1$lease$2$issue$1.label & Integer.MIN_VALUE) != 0) {
                authenticationState$motionAuthority$1$lease$2$issue$1.label -= Integer.MIN_VALUE;
            } else {
                authenticationState$motionAuthority$1$lease$2$issue$1 = new AuthenticationState$motionAuthority$1$lease$2$issue$1(this, continuation);
            }
        } else {
            authenticationState$motionAuthority$1$lease$2$issue$1 = new AuthenticationState$motionAuthority$1$lease$2$issue$1(this, continuation);
        }
        Object objWithContext = authenticationState$motionAuthority$1$lease$2$issue$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = authenticationState$motionAuthority$1$lease$2$issue$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (!getValid()) {
                throw new IllegalStateException("Check failed.");
            }
            CoroutineDispatcher io = Dispatchers.getIO();
            AuthenticationState$motionAuthority$1$lease$2$issue$2 authenticationState$motionAuthority$1$lease$2$issue$2 = new AuthenticationState$motionAuthority$1$lease$2$issue$2(this.$api, this.$original, motionPlan, null);
            authenticationState$motionAuthority$1$lease$2$issue$1.L$0 = motionPlan;
            authenticationState$motionAuthority$1$lease$2$issue$1.label = 1;
            objWithContext = BuildersKt.withContext(io, authenticationState$motionAuthority$1$lease$2$issue$2, authenticationState$motionAuthority$1$lease$2$issue$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            motionPlan = (MotionPlan) authenticationState$motionAuthority$1$lease$2$issue$1.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        if (motionPlan.isPageWrite() || getValid()) {
            return objWithContext;
        }
        throw new IllegalStateException("申请期间会话已失效".toString());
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
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AuthenticationState$motionAuthority$1$lease$2$startPage$3(this.$api, this.$original, verifiedPlan, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.example.xie.workbench.machine.MotionAuthority.Lease
    public Object reportProgress(MotionPlan motionPlan, WritePermitVerifier.VerifiedPlan verifiedPlan, int i, Integer num, Continuation<? super Unit> continuation) {
        if (!Intrinsics.areEqual(motionPlan.getId(), verifiedPlan.getBinding().getJobId())) {
            throw new IllegalStateException("Check failed.");
        }
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AuthenticationState$motionAuthority$1$lease$2$reportProgress$2(this.$api, verifiedPlan, i, num, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.example.xie.workbench.machine.MotionAuthority.Lease
    public Object finished(MotionPlan motionPlan, String str, int i, Continuation<? super Unit> continuation) {
        Object objSaveResult = saveResult(motionPlan, str, i, null, continuation);
        return objSaveResult == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSaveResult : Unit.INSTANCE;
    }

    @Override // com.example.xie.workbench.machine.MotionAuthority.Lease
    public Object finished(MotionPlan motionPlan, String str, int i, WritePermitVerifier.VerifiedPlan verifiedPlan, Continuation<? super Unit> continuation) {
        Object objSaveResult;
        WritePermitVerifier.Binding binding;
        return (Intrinsics.areEqual((verifiedPlan == null || (binding = verifiedPlan.getBinding()) == null) ? null : binding.getJobId(), motionPlan.getId()) && (objSaveResult = saveResult(motionPlan, str, i, verifiedPlan.getTaskProof(), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objSaveResult : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object saveResult(MotionPlan motionPlan, String str, int i, WriteTaskProof writeTaskProof, Continuation<? super Unit> continuation) {
        AuthenticationState$motionAuthority$1$lease$2$saveResult$1 authenticationState$motionAuthority$1$lease$2$saveResult$1;
        WriteTaskProof writeTaskProof2;
        if (continuation instanceof AuthenticationState$motionAuthority$1$lease$2$saveResult$1) {
            authenticationState$motionAuthority$1$lease$2$saveResult$1 = (AuthenticationState$motionAuthority$1$lease$2$saveResult$1) continuation;
            if ((authenticationState$motionAuthority$1$lease$2$saveResult$1.label & Integer.MIN_VALUE) != 0) {
                authenticationState$motionAuthority$1$lease$2$saveResult$1.label -= Integer.MIN_VALUE;
            } else {
                authenticationState$motionAuthority$1$lease$2$saveResult$1 = new AuthenticationState$motionAuthority$1$lease$2$saveResult$1(this, continuation);
            }
        } else {
            authenticationState$motionAuthority$1$lease$2$saveResult$1 = new AuthenticationState$motionAuthority$1$lease$2$saveResult$1(this, continuation);
        }
        Object obj = authenticationState$motionAuthority$1$lease$2$saveResult$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = authenticationState$motionAuthority$1$lease$2$saveResult$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!motionPlan.isPageWrite()) {
                return Unit.INSTANCE;
            }
            CoroutineContext coroutineContextPlus = NonCancellable.INSTANCE.plus(Dispatchers.getIO());
            AuthenticationState$motionAuthority$1$lease$2$saveResult$2 authenticationState$motionAuthority$1$lease$2$saveResult$2 = new AuthenticationState$motionAuthority$1$lease$2$saveResult$2(this.$api, this.$original, motionPlan, str, i, writeTaskProof, null);
            authenticationState$motionAuthority$1$lease$2$saveResult$1.L$0 = SpillingKt.nullOutSpilledVariable(motionPlan);
            authenticationState$motionAuthority$1$lease$2$saveResult$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            authenticationState$motionAuthority$1$lease$2$saveResult$1.L$2 = writeTaskProof;
            authenticationState$motionAuthority$1$lease$2$saveResult$1.I$0 = i;
            authenticationState$motionAuthority$1$lease$2$saveResult$1.label = 1;
            if (BuildersKt.withContext(coroutineContextPlus, authenticationState$motionAuthority$1$lease$2$saveResult$2, authenticationState$motionAuthority$1$lease$2$saveResult$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            writeTaskProof2 = writeTaskProof;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = authenticationState$motionAuthority$1$lease$2$saveResult$1.I$0;
            writeTaskProof2 = (WriteTaskProof) authenticationState$motionAuthority$1$lease$2$saveResult$1.L$2;
            ResultKt.throwOnFailure(obj);
        }
        BuildersKt__Builders_commonKt.launch$default(this.this$0.scope, Dispatchers.getIO(), null, new AuthenticationState$motionAuthority$1$lease$2$saveResult$3(writeTaskProof2, this.$api, this.$original, null), 2, null);
        return Unit.INSTANCE;
    }
}
