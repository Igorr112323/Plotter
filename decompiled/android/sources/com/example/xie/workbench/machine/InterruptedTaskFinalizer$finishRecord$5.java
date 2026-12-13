package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InterruptedTaskFinalizer.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$5", m455f = "InterruptedTaskFinalizer.kt", m456i = {}, m457l = {58, 59}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class InterruptedTaskFinalizer$finishRecord$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterruptedPageRecord $record;
    final /* synthetic */ Function0<Boolean> $stillCurrent;
    int label;
    final /* synthetic */ InterruptedTaskFinalizer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InterruptedTaskFinalizer$finishRecord$5(Function0<Boolean> function0, InterruptedTaskFinalizer interruptedTaskFinalizer, InterruptedPageRecord interruptedPageRecord, Continuation<? super InterruptedTaskFinalizer$finishRecord$5> continuation) {
        super(2, continuation);
        this.$stillCurrent = function0;
        this.this$0 = interruptedTaskFinalizer;
        this.$record = interruptedPageRecord;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InterruptedTaskFinalizer$finishRecord$5(this.$stillCurrent, this.this$0, this.$record, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InterruptedTaskFinalizer$finishRecord$5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0068, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$5.C13692(r6.this$0, r6.$record, null), r6) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x006a, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
    
        if (r7.deferStoppedPage(r6.$record.getPage(), r6.$record.getAcknowledged(), r6) == r0) goto L17;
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
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: InterruptedTaskFinalizer.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$5$2", m455f = "InterruptedTaskFinalizer.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.machine.InterruptedTaskFinalizer$finishRecord$5$2 */
    static final class C13692 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterruptedPageRecord $record;
        int label;
        final /* synthetic */ InterruptedTaskFinalizer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13692(InterruptedTaskFinalizer interruptedTaskFinalizer, InterruptedPageRecord interruptedPageRecord, Continuation<? super C13692> continuation) {
            super(2, continuation);
            this.this$0 = interruptedTaskFinalizer;
            this.$record = interruptedPageRecord;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13692(this.this$0, this.$record, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13692) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            motionJobStore.finishRecovery(this.$record);
            return Unit.INSTANCE;
        }
    }
}
