package com.example.xie.workbench.machine;

import com.example.xie.workbench.machine.MotionController;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InterruptedTaskFinalizer.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishPending$1", m455f = "InterruptedTaskFinalizer.kt", m456i = {0, 1, 1, 2, 2, 2, 3, 3, 3}, m457l = {29, 32, 34, 35}, m458m = "invokeSuspend", m459n = {"acquired", "record", "acquired", "record", "reader", "acquired", "record", "reader", "acquired"}, m460s = {"I$0", "L$0", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
/* loaded from: classes2.dex */
final class InterruptedTaskFinalizer$finishPending$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $epoch;
    final /* synthetic */ String $key;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ InterruptedTaskFinalizer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InterruptedTaskFinalizer$finishPending$1(InterruptedTaskFinalizer interruptedTaskFinalizer, String str, int i, Continuation<? super InterruptedTaskFinalizer$finishPending$1> continuation) {
        super(2, continuation);
        this.this$0 = interruptedTaskFinalizer;
        this.$key = str;
        this.$epoch = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InterruptedTaskFinalizer$finishPending$1(this.this$0, this.$key, this.$epoch, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InterruptedTaskFinalizer$finishPending$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|2|(1:(1:(1:(1:(6:8|9|10|11|12|(2:14|(3:16|(4:18|19|20|(4:22|11|12|(2:54|55)(0)))|47)(4:48|(2:50|(1:52))|43|44))(0))(2:58|59))(7:60|61|62|19|20|(0)|47))(6:63|64|65|66|67|(0)(0)))(3:68|69|70))(5:101|102|103|(1:105)|47)|71|72|(1:(4:75|76|(2:78|(2:80|(1:82)))|83)(3:84|(4:86|66|67|(0)(0))|47))(2:87|88)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0208, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0.getConnectionKey(), r18.$key) != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0195, code lost:
    
        r0 = r18.this$0.endpoint;
        r0.release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0193, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0.getConnectionKey(), r18.$key) != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ad, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01ae, code lost:
    
        r6 = null;
        r2 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01aa, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01ab, code lost:
    
        r2 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00f0 A[Catch: all -> 0x005e, Exception -> 0x0167, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x0167, blocks: (B:12:0x0149, B:16:0x00f0, B:54:0x015d, B:55:0x0166), top: B:11:0x0149 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01bb A[Catch: all -> 0x005e, TryCatch #6 {all -> 0x005e, blocks: (B:9:0x0025, B:12:0x0149, B:16:0x00f0, B:20:0x011f, B:26:0x01b7, B:28:0x01bb, B:30:0x01c3, B:31:0x01ce, B:46:0x020e, B:54:0x015d, B:55:0x0166, B:61:0x0041, B:64:0x004d, B:66:0x00e8, B:69:0x0057), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x020e A[Catch: all -> 0x005e, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x005e, blocks: (B:9:0x0025, B:12:0x0149, B:16:0x00f0, B:20:0x011f, B:26:0x01b7, B:28:0x01bb, B:30:0x01c3, B:31:0x01ce, B:46:0x020e, B:54:0x015d, B:55:0x0166, B:61:0x0041, B:64:0x004d, B:66:0x00e8, B:69:0x0057), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x015d A[Catch: all -> 0x005e, Exception -> 0x0167, TryCatch #3 {Exception -> 0x0167, blocks: (B:12:0x0149, B:16:0x00f0, B:54:0x015d, B:55:0x0166), top: B:11:0x0149 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0219  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0147 -> B:11:0x0149). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishPending$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$current(int i, InterruptedTaskFinalizer interruptedTaskFinalizer, String str) {
        int i2;
        MotionController.Endpoint endpoint;
        i2 = interruptedTaskFinalizer.generation;
        if (i != i2) {
            return false;
        }
        endpoint = interruptedTaskFinalizer.endpoint;
        return Intrinsics.areEqual(endpoint.getConnectionKey(), str);
    }

    /* compiled from: InterruptedTaskFinalizer.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    /* renamed from: com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishPending$1$2 */
    static final /* synthetic */ class C13672 extends FunctionReferenceImpl implements Function0<Boolean> {
        final /* synthetic */ int $epoch;
        final /* synthetic */ String $key;
        final /* synthetic */ InterruptedTaskFinalizer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13672(int i, InterruptedTaskFinalizer interruptedTaskFinalizer, String str) {
            super(0, Intrinsics.Kotlin.class, "current", "invokeSuspend$current(ILcom/example/xie/workbench/machine/InterruptedTaskFinalizer;Ljava/lang/String;)Z", 0);
            this.$epoch = i;
            this.this$0 = interruptedTaskFinalizer;
            this.$key = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(InterruptedTaskFinalizer$finishPending$1.invokeSuspend$current(this.$epoch, this.this$0, this.$key));
        }
    }

    /* compiled from: InterruptedTaskFinalizer.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/machine/InterruptedPageRecord;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishPending$1$3", m455f = "InterruptedTaskFinalizer.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishPending$1$3 */
    static final class C13683 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InterruptedPageRecord>, Object> {
        final /* synthetic */ String $key;
        int label;
        final /* synthetic */ InterruptedTaskFinalizer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13683(InterruptedTaskFinalizer interruptedTaskFinalizer, String str, Continuation<? super C13683> continuation) {
            super(2, continuation);
            this.this$0 = interruptedTaskFinalizer;
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13683(this.this$0, this.$key, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InterruptedPageRecord> continuation) {
            return ((C13683) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MotionJobStore motionJobStore;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            motionJobStore = this.this$0.store;
            return motionJobStore.pendingRecovery(this.$key);
        }
    }

    static final String invokeSuspend$lambda$2() {
        return "旧任务暂未结束";
    }
}
