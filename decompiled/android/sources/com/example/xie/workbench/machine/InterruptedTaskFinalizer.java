package com.example.xie.workbench.machine;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.example.xie.workbench.SessionLog;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: InterruptedTaskFinalizer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0001/BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\u001f\u001a\u00020 J$\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0082@¢\u0006\u0002\u0010%J4\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001a2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086@¢\u0006\u0002\u0010,J4\u0010-\u001a\u00020#2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001a2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086@¢\u0006\u0002\u0010,J\u0006\u0010.\u001a\u00020 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, m444d2 = {"Lcom/example/xie/workbench/machine/InterruptedTaskFinalizer;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "store", "Lcom/example/xie/workbench/machine/MotionJobStore;", "authority", "Lcom/example/xie/workbench/machine/MotionAuthority;", "endpoint", "Lcom/example/xie/workbench/machine/MotionController$Endpoint;", "canFinish", "Lkotlin/Function0;", "", "log", "Lcom/example/xie/workbench/SessionLog;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/example/xie/workbench/machine/MotionJobStore;Lcom/example/xie/workbench/machine/MotionAuthority;Lcom/example/xie/workbench/machine/MotionController$Endpoint;Lkotlin/jvm/functions/Function0;Lcom/example/xie/workbench/SessionLog;)V", "<set-?>", "busy", "getBusy", "()Z", "setBusy", "(Z)V", "busy$delegate", "Landroidx/compose/runtime/MutableState;", "checkedConnection", "", "operation", "Lkotlinx/coroutines/Job;", "generation", "", "finishPending", "", "finishRecord", "record", "Lcom/example/xie/workbench/machine/InterruptedPageRecord;", "stillCurrent", "(Lcom/example/xie/workbench/machine/InterruptedPageRecord;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finishPage", "reader", "Lcom/example/xie/workbench/machine/GrblReadGateway;", "page", "Lcom/example/xie/workbench/machine/PendingPage;", "key", "(Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/machine/PendingPage;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmPage", "disconnected", "StatusReadFailure", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class InterruptedTaskFinalizer {
    public static final int $stable = 8;
    private final MotionAuthority authority;

    /* JADX INFO: renamed from: busy$delegate, reason: from kotlin metadata */
    private final MutableState busy;
    private final Function0<Boolean> canFinish;
    private String checkedConnection;
    private final MotionController.Endpoint endpoint;
    private int generation;
    private final SessionLog log;
    private Job operation;
    private final CoroutineScope scope;
    private final MotionJobStore store;

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.InterruptedTaskFinalizer$confirmPage$1 */
    /* JADX INFO: compiled from: InterruptedTaskFinalizer.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.InterruptedTaskFinalizer", m455f = "InterruptedTaskFinalizer.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, m457l = {73, 75}, m458m = "confirmPage", m459n = {"reader", "page", "key", "stillCurrent", "reader", "page", "key", "stillCurrent", "record"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C21211 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C21211(Continuation<? super C21211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InterruptedTaskFinalizer.this.confirmPage(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishPage$1 */
    /* JADX INFO: compiled from: InterruptedTaskFinalizer.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.InterruptedTaskFinalizer", m455f = "InterruptedTaskFinalizer.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, m457l = {64, 65}, m458m = "finishPage", m459n = {"reader", "page", "key", "stillCurrent", "reader", "page", "key", "stillCurrent", "record"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C21221 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C21221(Continuation<? super C21221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InterruptedTaskFinalizer.this.finishPage(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$1 */
    /* JADX INFO: compiled from: InterruptedTaskFinalizer.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.InterruptedTaskFinalizer", m455f = "InterruptedTaskFinalizer.kt", m456i = {0, 0, 1, 1}, m457l = {55, 56}, m458m = "finishRecord", m459n = {"record", "stillCurrent", "record", "stillCurrent"}, m460s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C21251 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C21251(Continuation<? super C21251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InterruptedTaskFinalizer.this.finishRecord(null, null, this);
        }
    }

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

    /* JADX INFO: compiled from: InterruptedTaskFinalizer.kt */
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
        String connectionKey = this.endpoint.getConnectionKey();
        if (connectionKey == null || getBusy() || !this.canFinish.invoke().booleanValue() || Intrinsics.areEqual(this.checkedConnection, connectionKey)) {
            return;
        }
        this.checkedConnection = connectionKey;
        int i = this.generation + 1;
        this.generation = i;
        setBusy(true);
        this.operation = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C21231(connectionKey, i, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishPending$1 */
    /* JADX INFO: compiled from: InterruptedTaskFinalizer.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishPending$1", m455f = "InterruptedTaskFinalizer.kt", m456i = {0, 1, 1, 2, 2, 2, 3, 3, 3}, m457l = {29, 32, 34, 35}, m458m = "invokeSuspend", m459n = {"acquired", "record", "acquired", "record", "reader", "acquired", "record", "reader", "acquired"}, m460s = {"I$0", "L$0", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
    static final class C21231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $epoch;
        final /* synthetic */ String $key;
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21231(String str, int i, Continuation<? super C21231> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$epoch = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InterruptedTaskFinalizer.this.new C21231(this.$key, this.$epoch, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21231) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:50:0x00f0 A[Catch: all -> 0x005e, Exception -> 0x0167, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x0167, blocks: (B:58:0x0149, B:50:0x00f0, B:61:0x015d, B:62:0x0166), top: B:114:0x0149 }] */
        /* JADX WARN: Code duplicated, block: B:53:0x011d  */
        /* JADX WARN: Code duplicated, block: B:57:0x0147  */
        /* JADX WARN: Code duplicated, block: B:60:0x0158  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0147 -> B:114:0x0149). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 578
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.InterruptedTaskFinalizer.C21231.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$current(int i, InterruptedTaskFinalizer interruptedTaskFinalizer, String str) {
            return i == interruptedTaskFinalizer.generation && Intrinsics.areEqual(interruptedTaskFinalizer.endpoint.getConnectionKey(), str);
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishPending$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: InterruptedTaskFinalizer.kt */
        @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Boolean> {
            final /* synthetic */ int $epoch;
            final /* synthetic */ String $key;
            final /* synthetic */ InterruptedTaskFinalizer this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(int i, InterruptedTaskFinalizer interruptedTaskFinalizer, String str) {
                super(0, Intrinsics.Kotlin.class, "current", "invokeSuspend$current(ILcom/example/xie/workbench/machine/InterruptedTaskFinalizer;Ljava/lang/String;)Z", 0);
                this.$epoch = i;
                this.this$0 = interruptedTaskFinalizer;
                this.$key = str;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(C21231.invokeSuspend$current(this.$epoch, this.this$0, this.$key));
            }
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishPending$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: InterruptedTaskFinalizer.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/machine/InterruptedPageRecord;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishPending$1$3", m455f = "InterruptedTaskFinalizer.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InterruptedPageRecord>, Object> {
            final /* synthetic */ String $key;
            int label;
            final /* synthetic */ InterruptedTaskFinalizer this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(InterruptedTaskFinalizer interruptedTaskFinalizer, String str, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = interruptedTaskFinalizer;
                this.$key = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, this.$key, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InterruptedPageRecord> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.this$0.store.pendingRecovery(this.$key);
            }
        }

        static final String invokeSuspend$lambda$2() {
            return "旧任务暂未结束";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0097, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r9, r2, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object finishRecord(com.example.xie.workbench.machine.InterruptedPageRecord r7, kotlin.jvm.functions.Function0<java.lang.Boolean> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.example.xie.workbench.machine.InterruptedTaskFinalizer.C21251
            if (r0 == 0) goto L14
            r0 = r9
            com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$1 r0 = (com.example.xie.workbench.machine.InterruptedTaskFinalizer.C21251) r0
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
            r0.<init>(r9)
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
            r2.<init>(r7, r3)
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

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$3 */
    /* JADX INFO: compiled from: InterruptedTaskFinalizer.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/machine/InterruptedPageRecord;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$3", m455f = "InterruptedTaskFinalizer.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C21263 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InterruptedPageRecord>, Object> {
        final /* synthetic */ InterruptedPageRecord $record;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21263(InterruptedPageRecord interruptedPageRecord, Continuation<? super C21263> continuation) {
            super(2, continuation);
            this.$record = interruptedPageRecord;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InterruptedTaskFinalizer.this.new C21263(this.$record, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InterruptedPageRecord> continuation) {
            return ((C21263) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return InterruptedTaskFinalizer.this.store.recoveryRecord(this.$record.getPage());
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$5 */
    /* JADX INFO: compiled from: InterruptedTaskFinalizer.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$5", m455f = "InterruptedTaskFinalizer.kt", m456i = {}, m457l = {58, 59}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C21275 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterruptedPageRecord $record;
        final /* synthetic */ Function0<Boolean> $stillCurrent;
        int label;
        final /* synthetic */ InterruptedTaskFinalizer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21275(Function0<Boolean> function0, InterruptedTaskFinalizer interruptedTaskFinalizer, InterruptedPageRecord interruptedPageRecord, Continuation<? super C21275> continuation) {
            super(2, continuation);
            this.$stillCurrent = function0;
            this.this$0 = interruptedTaskFinalizer;
            this.$record = interruptedPageRecord;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C21275(this.$stillCurrent, this.this$0, this.$record, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21275) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0068, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.example.xie.workbench.machine.InterruptedTaskFinalizer.C21275.AnonymousClass2(r6.this$0, r6.$record, null), r6) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L6b
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L4d
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlin.jvm.functions.Function0<java.lang.Boolean> r7 = r6.$stillCurrent
                java.lang.Object r7 = r7.invoke()
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L6e
                com.example.xie.workbench.machine.InterruptedTaskFinalizer r7 = r6.this$0
                com.example.xie.workbench.machine.MotionAuthority r7 = com.example.xie.workbench.machine.InterruptedTaskFinalizer.access$getAuthority$p(r7)
                com.example.xie.workbench.machine.InterruptedPageRecord r1 = r6.$record
                com.example.xie.workbench.machine.PendingPage r1 = r1.getPage()
                com.example.xie.workbench.machine.InterruptedPageRecord r4 = r6.$record
                int r4 = r4.getAcknowledged()
                r5 = r6
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r6.label = r3
                java.lang.Object r7 = r7.deferStoppedPage(r1, r4, r5)
                if (r7 != r0) goto L4d
                goto L6a
            L4d:
                kotlinx.coroutines.CoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getIO()
                kotlin.coroutines.CoroutineContext r7 = (kotlin.coroutines.CoroutineContext) r7
                com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$5$2 r1 = new com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$5$2
                com.example.xie.workbench.machine.InterruptedTaskFinalizer r3 = r6.this$0
                com.example.xie.workbench.machine.InterruptedPageRecord r4 = r6.$record
                r5 = 0
                r1.<init>(r3, r4, r5)
                kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
                r3 = r6
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r6.label = r2
                java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r7, r1, r3)
                if (r6 != r0) goto L6b
            L6a:
                return r0
            L6b:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L6e:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "连接或登录状态已改变，未结束旧任务"
                java.lang.String r7 = r7.toString()
                r6.<init>(r7)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.InterruptedTaskFinalizer.C21275.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$5$2, reason: invalid class name */
        /* JADX INFO: compiled from: InterruptedTaskFinalizer.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$5$2", m455f = "InterruptedTaskFinalizer.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ InterruptedPageRecord $record;
            int label;
            final /* synthetic */ InterruptedTaskFinalizer this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(InterruptedTaskFinalizer interruptedTaskFinalizer, InterruptedPageRecord interruptedPageRecord, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = interruptedTaskFinalizer;
                this.$record = interruptedPageRecord;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, this.$record, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.store.finishRecovery(this.$record);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:27:0x00be  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object finishPage(GrblReadGateway grblReadGateway, PendingPage pendingPage, String str, Function0<Boolean> function0, Continuation<? super Unit> continuation) {
        C21221 c21221;
        Function0<Boolean> function1;
        SessionLog sessionLog;
        if (continuation instanceof C21221) {
            c21221 = (C21221) continuation;
            if ((c21221.label & Integer.MIN_VALUE) != 0) {
                c21221.label -= Integer.MIN_VALUE;
            } else {
                c21221 = new C21221(continuation);
            }
        } else {
            c21221 = new C21221(continuation);
        }
        C21221 c21222 = c21221;
        Object objConfirmPage = c21222.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c21222.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objConfirmPage);
            c21222.L$0 = SpillingKt.nullOutSpilledVariable(grblReadGateway);
            c21222.L$1 = SpillingKt.nullOutSpilledVariable(pendingPage);
            c21222.L$2 = SpillingKt.nullOutSpilledVariable(str);
            c21222.L$3 = function0;
            c21222.label = 1;
            objConfirmPage = confirmPage(grblReadGateway, pendingPage, str, function0, c21222);
            if (objConfirmPage != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            function0 = (Function0) c21222.L$3;
            str = (String) c21222.L$2;
            pendingPage = (PendingPage) c21222.L$1;
            grblReadGateway = (GrblReadGateway) c21222.L$0;
            ResultKt.throwOnFailure(objConfirmPage);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = (Function0) c21222.L$3;
            ResultKt.throwOnFailure(objConfirmPage);
        }
        JobKt.ensureActive(c21222.getContext());
        if (function1.invoke().booleanValue()) {
            throw new IllegalStateException("连接或登录状态已改变，请重新书写".toString());
        }
        sessionLog = this.log;
        if (sessionLog != null) {
            sessionLog.recordDiagnostic$app("自动结束异常任务", new Function0() { // from class: com.example.xie.workbench.machine.InterruptedTaskFinalizer$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InterruptedTaskFinalizer.finishPage$lambda$3();
                }
            });
        }
        return Unit.INSTANCE;
        InterruptedPageRecord interruptedPageRecord = (InterruptedPageRecord) objConfirmPage;
        c21222.L$0 = SpillingKt.nullOutSpilledVariable(grblReadGateway);
        c21222.L$1 = SpillingKt.nullOutSpilledVariable(pendingPage);
        c21222.L$2 = SpillingKt.nullOutSpilledVariable(str);
        c21222.L$3 = function0;
        c21222.L$4 = SpillingKt.nullOutSpilledVariable(interruptedPageRecord);
        c21222.label = 2;
        if (finishRecord(interruptedPageRecord, function0, c21222) != coroutine_suspended) {
            function1 = function0;
            JobKt.ensureActive(c21222.getContext());
            if (function1.invoke().booleanValue()) {
                throw new IllegalStateException("连接或登录状态已改变，请重新书写".toString());
            }
            sessionLog = this.log;
            if (sessionLog != null) {
                sessionLog.recordDiagnostic$app("自动结束异常任务", new Function0() { // from class: com.example.xie.workbench.machine.InterruptedTaskFinalizer$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InterruptedTaskFinalizer.finishPage$lambda$3();
                    }
                });
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    static final String finishPage$lambda$3() {
        return "已确认原机器停稳并保存结束记录";
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object confirmPage(GrblReadGateway grblReadGateway, PendingPage pendingPage, String str, Function0<Boolean> function0, Continuation<? super InterruptedPageRecord> continuation) {
        C21211 c21211;
        InterruptedPageRecord interruptedPageRecord;
        Function0<Boolean> function1;
        GrblStatus grblStatus;
        if (continuation instanceof C21211) {
            c21211 = (C21211) continuation;
            if ((c21211.label & Integer.MIN_VALUE) != 0) {
                c21211.label -= Integer.MIN_VALUE;
            } else {
                c21211 = new C21211(continuation);
            }
        } else {
            c21211 = new C21211(continuation);
        }
        Object objWithContext = c21211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c21211.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithContext);
                if (!function0.invoke().booleanValue()) {
                    throw new IllegalStateException("连接或登录状态已改变，未结束旧任务".toString());
                }
                CoroutineDispatcher io = Dispatchers.getIO();
                InterruptedTaskFinalizer$confirmPage$record$1 interruptedTaskFinalizer$confirmPage$record$1 = new InterruptedTaskFinalizer$confirmPage$record$1(pendingPage, this, null);
                c21211.L$0 = grblReadGateway;
                c21211.L$1 = SpillingKt.nullOutSpilledVariable(pendingPage);
                c21211.L$2 = str;
                c21211.L$3 = function0;
                c21211.label = 1;
                objWithContext = BuildersKt.withContext(io, interruptedTaskFinalizer$confirmPage$record$1, c21211);
                if (objWithContext != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                function0 = (Function0) c21211.L$3;
                str = (String) c21211.L$2;
                pendingPage = (PendingPage) c21211.L$1;
                grblReadGateway = (GrblReadGateway) c21211.L$0;
                ResultKt.throwOnFailure(objWithContext);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interruptedPageRecord = (InterruptedPageRecord) c21211.L$4;
                function1 = (Function0) c21211.L$3;
                ResultKt.throwOnFailure(objWithContext);
            }
            grblStatus = (GrblStatus) objWithContext;
            JobKt.ensureActive(c21211.getContext());
            if (function1.invoke().booleanValue()) {
                throw new IllegalStateException("连接或登录状态已改变，未结束旧任务".toString());
            }
            this.endpoint.updateStatus(grblStatus);
            return interruptedPageRecord;
            InterruptedPageRecord interruptedPageRecord2 = (InterruptedPageRecord) objWithContext;
            if (!interruptedPageRecord2.matchesConnection(str)) {
                throw new IllegalStateException("旧任务属于其他写字机，请连接原机器".toString());
            }
            c21211.L$0 = SpillingKt.nullOutSpilledVariable(grblReadGateway);
            c21211.L$1 = SpillingKt.nullOutSpilledVariable(pendingPage);
            c21211.L$2 = SpillingKt.nullOutSpilledVariable(str);
            c21211.L$3 = function0;
            c21211.L$4 = interruptedPageRecord2;
            c21211.label = 2;
            Object objConfirmStationary = grblReadGateway.confirmStationary(function0, c21211);
            if (objConfirmStationary != coroutine_suspended) {
                objWithContext = objConfirmStationary;
                interruptedPageRecord = interruptedPageRecord2;
                function1 = function0;
                grblStatus = (GrblStatus) objWithContext;
                JobKt.ensureActive(c21211.getContext());
                if (function1.invoke().booleanValue()) {
                    throw new IllegalStateException("连接或登录状态已改变，未结束旧任务".toString());
                }
                this.endpoint.updateStatus(grblStatus);
                return interruptedPageRecord;
            }
            return coroutine_suspended;
        } catch (Exception e) {
            if (e instanceof CancellationException) {
                throw e;
            }
            throw new StatusReadFailure(e);
        }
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
