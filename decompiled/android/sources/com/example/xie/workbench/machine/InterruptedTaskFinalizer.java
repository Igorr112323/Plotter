package com.example.xie.workbench.machine;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.example.xie.workbench.SessionLog;
import com.example.xie.workbench.machine.MotionController;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: InterruptedTaskFinalizer.kt */
@Metadata(m443d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0001/BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\u001f\u001a\u00020 J$\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0082@¢\u0006\u0002\u0010%J4\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001a2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086@¢\u0006\u0002\u0010,J4\u0010-\u001a\u00020#2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001a2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086@¢\u0006\u0002\u0010,J\u0006\u0010.\u001a\u00020 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, m444d2 = {"Lcom/example/xie/workbench/machine/InterruptedTaskFinalizer;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "store", "Lcom/example/xie/workbench/machine/MotionJobStore;", "authority", "Lcom/example/xie/workbench/machine/MotionAuthority;", "endpoint", "Lcom/example/xie/workbench/machine/MotionController$Endpoint;", "canFinish", "Lkotlin/Function0;", "", "log", "Lcom/example/xie/workbench/SessionLog;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/example/xie/workbench/machine/MotionJobStore;Lcom/example/xie/workbench/machine/MotionAuthority;Lcom/example/xie/workbench/machine/MotionController$Endpoint;Lkotlin/jvm/functions/Function0;Lcom/example/xie/workbench/SessionLog;)V", "<set-?>", "busy", "getBusy", "()Z", "setBusy", "(Z)V", "busy$delegate", "Landroidx/compose/runtime/MutableState;", "checkedConnection", "", "operation", "Lkotlinx/coroutines/Job;", "generation", "", "finishPending", "", "finishRecord", "record", "Lcom/example/xie/workbench/machine/InterruptedPageRecord;", "stillCurrent", "(Lcom/example/xie/workbench/machine/InterruptedPageRecord;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finishPage", "reader", "Lcom/example/xie/workbench/machine/GrblReadGateway;", "page", "Lcom/example/xie/workbench/machine/PendingPage;", "key", "(Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/machine/PendingPage;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmPage", "disconnected", "StatusReadFailure", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class InterruptedTaskFinalizer {
    public static final int $stable = 8;
    private final MotionAuthority authority;

    /* renamed from: busy$delegate, reason: from kotlin metadata */
    private final MutableState busy;
    private final Function0<Boolean> canFinish;
    private String checkedConnection;
    private final MotionController.Endpoint endpoint;
    private int generation;
    private final SessionLog log;
    private Job operation;
    private final CoroutineScope scope;
    private final MotionJobStore store;

    public InterruptedTaskFinalizer(CoroutineScope scope, MotionJobStore store, MotionAuthority authority, MotionController.Endpoint endpoint, Function0<Boolean> canFinish, SessionLog sessionLog) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(authority, "authority");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(canFinish, "canFinish");
        this.scope = scope;
        this.store = store;
        this.authority = authority;
        this.endpoint = endpoint;
        this.canFinish = canFinish;
        this.log = sessionLog;
        this.busy = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    public /* synthetic */ InterruptedTaskFinalizer(CoroutineScope coroutineScope, MotionJobStore motionJobStore, MotionAuthority motionAuthority, MotionController.Endpoint endpoint, Function0 function0, SessionLog sessionLog, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, motionJobStore, motionAuthority, endpoint, function0, (i & 32) != 0 ? null : sessionLog);
    }

    /* compiled from: InterruptedTaskFinalizer.kt */
    @Metadata(m443d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m444d2 = {"Lcom/example/xie/workbench/machine/InterruptedTaskFinalizer$StatusReadFailure;", "Ljava/io/IOException;", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class StatusReadFailure extends IOException {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StatusReadFailure(Exception cause) {
            super(cause.getMessage(), cause);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBusy(boolean z) {
        this.busy.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getBusy() {
        return ((Boolean) this.busy.getValue()).booleanValue();
    }

    public final void finishPending() {
        Job launch$default;
        String connectionKey = this.endpoint.getConnectionKey();
        if (connectionKey == null || getBusy() || !this.canFinish.invoke().booleanValue() || Intrinsics.areEqual(this.checkedConnection, connectionKey)) {
            return;
        }
        this.checkedConnection = connectionKey;
        int i = this.generation + 1;
        this.generation = i;
        setBusy(true);
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new InterruptedTaskFinalizer$finishPending$1(this, connectionKey, i, null), 3, null);
        this.operation = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0097, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r9, r2, r0) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0099, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0071, code lost:
    
        if (r9 == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object finishRecord(com.example.xie.workbench.machine.InterruptedPageRecord r7, kotlin.jvm.functions.Function0<java.lang.Boolean> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$1
            if (r0 == 0) goto L14
            r0 = r9
            com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$1 r0 = (com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$1 r0 = new com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$1
            r0.<init>(r6, r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L3e
            if (r2 != r4) goto L36
            java.lang.Object r6 = r0.L$1
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            java.lang.Object r6 = r0.L$0
            com.example.xie.workbench.machine.InterruptedPageRecord r6 = (com.example.xie.workbench.machine.InterruptedPageRecord) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L9a
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3e:
            java.lang.Object r7 = r0.L$1
            r8 = r7
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            java.lang.Object r7 = r0.L$0
            com.example.xie.workbench.machine.InterruptedPageRecord r7 = (com.example.xie.workbench.machine.InterruptedPageRecord) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L74
        L4b:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.invoke()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto Laa
            kotlinx.coroutines.CoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9
            com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$3 r2 = new com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$3
            r2.<init>(r6, r7, r3)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r5
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r2, r0)
            if (r9 != r1) goto L74
            goto L99
        L74:
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r7)
            if (r9 == 0) goto L9d
            kotlinx.coroutines.NonCancellable r9 = kotlinx.coroutines.NonCancellable.INSTANCE
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9
            com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$5 r2 = new com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$5
            r2.<init>(r8, r6, r7, r3)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r9, r2, r0)
            if (r6 != r1) goto L9a
        L99:
            return r1
        L9a:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L9d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "旧任务状态已改变，请重新核对"
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        Laa:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "连接或登录状态已改变，未结束旧任务"
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.InterruptedTaskFinalizer.finishRecord(com.example.xie.workbench.machine.InterruptedPageRecord, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x007e, code lost:
    
        if (r0 == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object finishPage(com.example.xie.workbench.machine.GrblReadGateway r6, com.example.xie.workbench.machine.PendingPage r7, java.lang.String r8, kotlin.jvm.functions.Function0<java.lang.Boolean> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishPage$1
            if (r0 == 0) goto L14
            r0 = r10
            com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishPage$1 r0 = (com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishPage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 - r2
            r0.label = r10
            goto L19
        L14:
            com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishPage$1 r0 = new com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishPage$1
            r0.<init>(r5, r10)
        L19:
            r10 = r0
            java.lang.Object r0 = r10.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r10.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L61
            if (r2 == r4) goto L4a
            if (r2 != r3) goto L42
            java.lang.Object r6 = r10.L$4
            com.example.xie.workbench.machine.InterruptedPageRecord r6 = (com.example.xie.workbench.machine.InterruptedPageRecord) r6
            java.lang.Object r6 = r10.L$3
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            java.lang.Object r7 = r10.L$2
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r7 = r10.L$1
            com.example.xie.workbench.machine.PendingPage r7 = (com.example.xie.workbench.machine.PendingPage) r7
            java.lang.Object r7 = r10.L$0
            com.example.xie.workbench.machine.GrblReadGateway r7 = (com.example.xie.workbench.machine.GrblReadGateway) r7
            kotlin.ResultKt.throwOnFailure(r0)
            goto La7
        L42:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L4a:
            java.lang.Object r6 = r10.L$3
            r9 = r6
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            java.lang.Object r6 = r10.L$2
            r8 = r6
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r6 = r10.L$1
            r7 = r6
            com.example.xie.workbench.machine.PendingPage r7 = (com.example.xie.workbench.machine.PendingPage) r7
            java.lang.Object r6 = r10.L$0
            com.example.xie.workbench.machine.GrblReadGateway r6 = (com.example.xie.workbench.machine.GrblReadGateway) r6
            kotlin.ResultKt.throwOnFailure(r0)
            goto L81
        L61:
            kotlin.ResultKt.throwOnFailure(r0)
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r10.L$0 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r10.L$1 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r10.L$2 = r0
            r10.L$3 = r9
            r10.label = r4
            java.lang.Object r0 = r5.confirmPage(r6, r7, r8, r9, r10)
            if (r0 != r1) goto L81
            goto La5
        L81:
            com.example.xie.workbench.machine.InterruptedPageRecord r0 = (com.example.xie.workbench.machine.InterruptedPageRecord) r0
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r10.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r10.L$1 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r10.L$2 = r6
            r10.L$3 = r9
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r10.L$4 = r6
            r10.label = r3
            java.lang.Object r6 = r5.finishRecord(r0, r9, r10)
            if (r6 != r1) goto La6
        La5:
            return r1
        La6:
            r6 = r9
        La7:
            kotlin.coroutines.CoroutineContext r7 = r10.get$context()
            kotlinx.coroutines.JobKt.ensureActive(r7)
            java.lang.Object r6 = r6.invoke()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto Lcc
            com.example.xie.workbench.SessionLog r5 = r5.log
            if (r5 == 0) goto Lc9
            com.example.xie.workbench.machine.InterruptedTaskFinalizer$$ExternalSyntheticLambda0 r6 = new com.example.xie.workbench.machine.InterruptedTaskFinalizer$$ExternalSyntheticLambda0
            r6.<init>()
            java.lang.String r7 = "自动结束异常任务"
            r5.recordDiagnostic$app(r7, r6)
        Lc9:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        Lcc:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "连接或登录状态已改变，请重新书写"
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.InterruptedTaskFinalizer.finishPage(com.example.xie.workbench.machine.GrblReadGateway, com.example.xie.workbench.machine.PendingPage, java.lang.String, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final String finishPage$lambda$3() {
        return "已确认原机器停稳并保存结束记录";
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0093, code lost:
    
        if (r12 == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009e A[Catch: Exception -> 0x00e6, TRY_ENTER, TryCatch #0 {Exception -> 0x00e6, blocks: (B:12:0x0040, B:13:0x00c1, B:27:0x009e), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object confirmPage(com.example.xie.workbench.machine.GrblReadGateway r8, com.example.xie.workbench.machine.PendingPage r9, java.lang.String r10, kotlin.jvm.functions.Function0<java.lang.Boolean> r11, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.InterruptedPageRecord> r12) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.InterruptedTaskFinalizer.confirmPage(com.example.xie.workbench.machine.GrblReadGateway, com.example.xie.workbench.machine.PendingPage, java.lang.String, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void disconnected() {
        this.generation++;
        Job job = this.operation;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.operation = null;
        this.checkedConnection = null;
        setBusy(false);
    }
}
