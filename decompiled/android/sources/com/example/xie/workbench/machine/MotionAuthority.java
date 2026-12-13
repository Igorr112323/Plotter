package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: compiled from: MotionAuthority.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001:\u0001\u000fJ\b\u0010\u0006\u001a\u00020\u0007H&J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0010À\u0006\u0003"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionAuthority;", "", "available", "", "getAvailable", "()Z", "lease", "Lcom/example/xie/workbench/machine/MotionAuthority$Lease;", "deferStoppedPage", "", "page", "Lcom/example/xie/workbench/machine/PendingPage;", "acknowledged", "", "(Lcom/example/xie/workbench/machine/PendingPage;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lease", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public interface MotionAuthority {
    default Object deferStoppedPage(PendingPage pendingPage, int i, Continuation<? super Unit> continuation) {
        return deferStoppedPage$suspendImpl(this, pendingPage, i, continuation);
    }

    boolean getAvailable();

    Lease lease();

    /* JADX INFO: compiled from: MotionAuthority.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Object deferStoppedPage(MotionAuthority motionAuthority, PendingPage pendingPage, int i, Continuation<? super Unit> continuation) {
            return MotionAuthority.super.deferStoppedPage(pendingPage, i, continuation);
        }
    }

    /* JADX INFO: compiled from: MotionAuthority.kt */
    @Metadata(m443d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0096@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ&\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u0015J0\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096@¢\u0006\u0002\u0010\u001aJ&\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u001eJ0\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0002\u0010\u001fR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006 À\u0006\u0003"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionAuthority$Lease;", "", "valid", "", "getValid", "()Z", "pendingPage", "Lcom/example/xie/workbench/machine/PendingPage;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "issue", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "plan", "Lcom/example/xie/workbench/machine/MotionPlan;", "(Lcom/example/xie/workbench/machine/MotionPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "replacePage", "page", "confirmedIdle", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/PendingPage;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startPage", "", "permit", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportProgress", "acknowledged", "", "remainingSeconds", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;ILjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finished", "outcome", "", "(Lcom/example/xie/workbench/machine/MotionPlan;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lcom/example/xie/workbench/machine/MotionPlan;Ljava/lang/String;ILcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public interface Lease {
        static /* synthetic */ Object pendingPage$suspendImpl(Lease lease, Continuation<? super PendingPage> continuation) {
            return null;
        }

        default Object finished(MotionPlan motionPlan, String str, int i, WritePermitVerifier.VerifiedPlan verifiedPlan, Continuation<? super Unit> continuation) {
            return finished$suspendImpl(this, motionPlan, str, i, verifiedPlan, continuation);
        }

        default Object finished(MotionPlan motionPlan, String str, int i, Continuation<? super Unit> continuation) {
            return finished$suspendImpl(this, motionPlan, str, i, continuation);
        }

        boolean getValid();

        Object issue(MotionPlan motionPlan, Continuation<? super WritePermitVerifier.VerifiedPlan> continuation);

        default Object pendingPage(Continuation<? super PendingPage> continuation) {
            return pendingPage$suspendImpl(this, continuation);
        }

        default Object replacePage(MotionPlan motionPlan, PendingPage pendingPage, boolean z, Continuation<? super WritePermitVerifier.VerifiedPlan> continuation) {
            return replacePage$suspendImpl(this, motionPlan, pendingPage, z, continuation);
        }

        default Object reportProgress(MotionPlan motionPlan, WritePermitVerifier.VerifiedPlan verifiedPlan, int i, Integer num, Continuation<? super Unit> continuation) {
            return reportProgress$suspendImpl(this, motionPlan, verifiedPlan, i, num, continuation);
        }

        default Object startPage(MotionPlan motionPlan, WritePermitVerifier.VerifiedPlan verifiedPlan, Continuation<? super Unit> continuation) {
            return startPage$suspendImpl(this, motionPlan, verifiedPlan, continuation);
        }

        /* JADX INFO: compiled from: MotionAuthority.kt */
        @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static Object pendingPage(Lease lease, Continuation<? super PendingPage> continuation) {
                return Lease.super.pendingPage(continuation);
            }

            @Deprecated
            public static Object replacePage(Lease lease, MotionPlan motionPlan, PendingPage pendingPage, boolean z, Continuation<? super WritePermitVerifier.VerifiedPlan> continuation) {
                return Lease.super.replacePage(motionPlan, pendingPage, z, continuation);
            }

            @Deprecated
            public static Object startPage(Lease lease, MotionPlan motionPlan, WritePermitVerifier.VerifiedPlan verifiedPlan, Continuation<? super Unit> continuation) {
                return Lease.super.startPage(motionPlan, verifiedPlan, continuation);
            }

            @Deprecated
            public static Object reportProgress(Lease lease, MotionPlan motionPlan, WritePermitVerifier.VerifiedPlan verifiedPlan, int i, Integer num, Continuation<? super Unit> continuation) {
                return Lease.super.reportProgress(motionPlan, verifiedPlan, i, num, continuation);
            }

            @Deprecated
            public static Object finished(Lease lease, MotionPlan motionPlan, String str, int i, Continuation<? super Unit> continuation) {
                return Lease.super.finished(motionPlan, str, i, continuation);
            }

            @Deprecated
            public static Object finished(Lease lease, MotionPlan motionPlan, String str, int i, WritePermitVerifier.VerifiedPlan verifiedPlan, Continuation<? super Unit> continuation) {
                return Lease.super.finished(motionPlan, str, i, verifiedPlan, continuation);
            }
        }

        static /* synthetic */ Object replacePage$suspendImpl(Lease lease, MotionPlan motionPlan, PendingPage pendingPage, boolean z, Continuation<? super WritePermitVerifier.VerifiedPlan> continuation) {
            throw new IllegalStateException("后台不支持同次结束旧任务并开始新任务".toString());
        }

        static /* synthetic */ Object startPage$suspendImpl(Lease lease, MotionPlan motionPlan, WritePermitVerifier.VerifiedPlan verifiedPlan, Continuation<? super Unit> continuation) {
            if (verifiedPlan.getTaskProof() != null) {
                throw new IllegalStateException("本页未确认启动".toString());
            }
            return Unit.INSTANCE;
        }

        static /* synthetic */ Object reportProgress$suspendImpl(Lease lease, MotionPlan motionPlan, WritePermitVerifier.VerifiedPlan verifiedPlan, int i, Integer num, Continuation<? super Unit> continuation) {
            return Unit.INSTANCE;
        }

        static /* synthetic */ Object finished$suspendImpl(Lease lease, MotionPlan motionPlan, String str, int i, Continuation<? super Unit> continuation) {
            return Unit.INSTANCE;
        }

        static /* synthetic */ Object finished$suspendImpl(Lease lease, MotionPlan motionPlan, String str, int i, WritePermitVerifier.VerifiedPlan verifiedPlan, Continuation<? super Unit> continuation) {
            Object objFinished = lease.finished(motionPlan, str, i, continuation);
            return objFinished == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFinished : Unit.INSTANCE;
        }
    }

    static /* synthetic */ Object deferStoppedPage$suspendImpl(MotionAuthority motionAuthority, PendingPage pendingPage, int i, Continuation<? super Unit> continuation) {
        throw new IllegalStateException("无法保存旧任务结束记录".toString());
    }
}
