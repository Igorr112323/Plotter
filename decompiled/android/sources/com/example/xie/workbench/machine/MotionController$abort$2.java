package com.example.xie.workbench.machine;

import androidx.compose.animation.core.AnimationKt;
import com.example.xie.workbench.SessionLog;
import com.example.xie.workbench.machine.MotionController;
import com.google.zxing.pdf417.PDF417Common;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$abort$2", m455f = "MotionController.kt", m456i = {0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7}, m457l = {PDF417Common.NUMBER_OF_CODEWORDS, 935, 947, 956, 962, 968, 975, 979}, m458m = "invokeSuspend", m459n = {"timing", "timing", "stopResult", "stopFailure", "stopped", "timing", "stopResult", "stopFailure", "detail", "storageOk", "diagnosticSaved", "stopped", "realtime", "timing", "stopResult", "stopFailure", "detail", "storageOk", "diagnosticSaved", "stopped", "realtime", "recovered", "timing", "stopResult", "stopFailure", "detail", "storageOk", "diagnosticSaved", "e", "cause", "stopped", "realtime", "recovered", "timing", "stopResult", "stopFailure", "detail", "storageOk", "diagnosticSaved", "stopped", "realtime", "recovered", "timing", "stopResult", "stopFailure", "detail", "storageOk", "diagnosticSaved", "stopped", "realtime", "recovered", "timing", "stopResult", "stopFailure", "detail", "storageOk", "diagnosticSaved", "stopped", "realtime", "recovered"}, m460s = {"L$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "Z$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "I$0"})
/* loaded from: classes2.dex */
final class MotionController$abort$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Long $capture;
    final /* synthetic */ String $communication;
    final /* synthetic */ String $diagnostic;
    final /* synthetic */ MotionController.PreparedStopReturn $earlyReturn;
    final /* synthetic */ String $failurePhase;
    final /* synthetic */ MotionPlan $plan;

    /* renamed from: $r */
    final /* synthetic */ GrblReadGateway f319$r;
    final /* synthetic */ String $reason;
    final /* synthetic */ boolean $recoverWriting;
    final /* synthetic */ Job $sendingOperation;
    final /* synthetic */ long $stopStarted;
    final /* synthetic */ boolean $stoppedByUser;
    final /* synthetic */ boolean $wasSending;
    final /* synthetic */ String $writingTiming;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    boolean Z$0;
    boolean Z$1;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$abort$2(boolean z, MotionController motionController, String str, String str2, GrblReadGateway grblReadGateway, Job job, String str3, boolean z2, MotionPlan motionPlan, MotionController.PreparedStopReturn preparedStopReturn, String str4, boolean z3, long j, Long l, String str5, Continuation<? super MotionController$abort$2> continuation) {
        super(2, continuation);
        this.$stoppedByUser = z;
        this.this$0 = motionController;
        this.$failurePhase = str;
        this.$communication = str2;
        this.f319$r = grblReadGateway;
        this.$sendingOperation = job;
        this.$reason = str3;
        this.$wasSending = z2;
        this.$plan = motionPlan;
        this.$earlyReturn = preparedStopReturn;
        this.$diagnostic = str4;
        this.$recoverWriting = z3;
        this.$stopStarted = j;
        this.$capture = l;
        this.$writingTiming = str5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MotionController$abort$2(this.$stoppedByUser, this.this$0, this.$failurePhase, this.$communication, this.f319$r, this.$sendingOperation, this.$reason, this.$wasSending, this.$plan, this.$earlyReturn, this.$diagnostic, this.$recoverWriting, this.$stopStarted, this.$capture, this.$writingTiming, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MotionController$abort$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x04cd, code lost:
    
        if (r5 == r2) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0507, code lost:
    
        r2 = r3;
        r3 = r10;
        r10 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0504, code lost:
    
        if (r5 == r2) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x018b, code lost:
    
        if (r11.join(r34) == r2) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x012c, code lost:
    
        if (r3 == r2) goto L159;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0682  */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r35) {
        /*
            Method dump skipped, instructions count: 1736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController$abort$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$timed(List<String> list, long j, String str) {
        list.add(str + "=" + ((System.nanoTime() - j) / AnimationKt.MillisToNanos) + "ms");
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$abort$2$1", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.machine.MotionController$abort$2$1 */
    static final class C13831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<String> $detail;
        final /* synthetic */ MotionPlan $plan;
        final /* synthetic */ Ref.BooleanRef $storageOk;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13831(MotionPlan motionPlan, Ref.BooleanRef booleanRef, MotionController motionController, Ref.ObjectRef<String> objectRef, Continuation<? super C13831> continuation) {
            super(2, continuation);
            this.$plan = motionPlan;
            this.$storageOk = booleanRef;
            this.this$0 = motionController;
            this.$detail = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13831 c13831 = new C13831(this.$plan, this.$storageOk, this.this$0, this.$detail, continuation);
            c13831.L$0 = obj;
            return c13831;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object m8696constructorimpl;
            MotionJobStore motionJobStore;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MotionPlan motionPlan = this.$plan;
            if (motionPlan != null && !motionPlan.isDirectControl()) {
                Ref.BooleanRef booleanRef = this.$storageOk;
                MotionController motionController = this.this$0;
                MotionPlan motionPlan2 = this.$plan;
                Ref.ObjectRef<String> objectRef = this.$detail;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    motionJobStore = motionController.store;
                    motionJobStore.record(motionPlan2, "INTERRUPTED", motionController.getAcknowledged(), objectRef.element);
                    m8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                }
                booleanRef.element = Result.m8703isSuccessimpl(m8696constructorimpl);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MotionController.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    /* renamed from: com.example.xie.workbench.machine.MotionController$abort$2$2 */
    static final /* synthetic */ class C13842 extends FunctionReferenceImpl implements Function1<String, Unit> {
        final /* synthetic */ long $stopStarted;
        final /* synthetic */ List<String> $timing;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13842(List<String> list, long j) {
            super(1, Intrinsics.Kotlin.class, "timed", "invokeSuspend$timed(Ljava/util/List;JLjava/lang/String;)V", 0);
            this.$timing = list;
            this.$stopStarted = j;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            MotionController$abort$2.invokeSuspend$timed(this.$timing, this.$stopStarted, p0);
        }
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$abort$2$3", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.machine.MotionController$abort$2$3 */
    static final class C13853 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Boolean>>, Object> {

        /* renamed from: $r */
        final /* synthetic */ GrblReadGateway f320$r;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13853(GrblReadGateway grblReadGateway, Continuation<? super C13853> continuation) {
            super(2, continuation);
            this.f320$r = grblReadGateway;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13853 c13853 = new C13853(this.f320$r, continuation);
            c13853.L$0 = obj;
            return c13853;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Boolean>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Boolean>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Boolean>> continuation) {
            return ((C13853) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object m8696constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GrblReadGateway grblReadGateway = this.f320$r;
            try {
                Result.Companion companion = Result.INSTANCE;
                m8696constructorimpl = Result.m8696constructorimpl(Boxing.boxBoolean(grblReadGateway.abort()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m8695boximpl(m8696constructorimpl);
        }
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$abort$2$4", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.machine.MotionController$abort$2$4 */
    static final class C13864 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Long $capture;
        final /* synthetic */ String $diagnostic;
        final /* synthetic */ Ref.BooleanRef $diagnosticSaved;
        final /* synthetic */ MotionPlan $plan;

        /* renamed from: $r */
        final /* synthetic */ GrblReadGateway f321$r;
        final /* synthetic */ List<String> $timing;
        final /* synthetic */ String $writingTiming;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13864(MotionController motionController, Long l, Ref.BooleanRef booleanRef, MotionPlan motionPlan, String str, String str2, List<String> list, GrblReadGateway grblReadGateway, Continuation<? super C13864> continuation) {
            super(2, continuation);
            this.this$0 = motionController;
            this.$capture = l;
            this.$diagnosticSaved = booleanRef;
            this.$plan = motionPlan;
            this.$writingTiming = str;
            this.$diagnostic = str2;
            this.$timing = list;
            this.f321$r = grblReadGateway;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13864 c13864 = new C13864(this.this$0, this.$capture, this.$diagnosticSaved, this.$plan, this.$writingTiming, this.$diagnostic, this.$timing, this.f321$r, continuation);
            c13864.L$0 = obj;
            return c13864;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13864) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SessionLog sessionLog;
            Object m8696constructorimpl;
            MotionJobStore motionJobStore;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            sessionLog = this.this$0.sessionLog;
            if (Intrinsics.areEqual(sessionLog != null ? sessionLog.activeDiagnosticSession$app() : null, this.$capture)) {
                Ref.BooleanRef booleanRef = this.$diagnosticSaved;
                MotionController motionController = this.this$0;
                MotionPlan motionPlan = this.$plan;
                String str = this.$writingTiming;
                String str2 = this.$diagnostic;
                List<String> list = this.$timing;
                GrblReadGateway grblReadGateway = this.f321$r;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    motionJobStore = motionController.store;
                    int acknowledged = motionController.getAcknowledged();
                    String joinToString$default = CollectionsKt.joinToString$default(list, "；", null, null, 0, null, null, 62, null);
                    String diagnosticSnapshot$default = grblReadGateway != null ? GrblReadGateway.diagnosticSnapshot$default(grblReadGateway, 0, 1, null) : null;
                    if (diagnosticSnapshot$default == null) {
                        diagnosticSnapshot$default = "";
                    }
                    motionJobStore.recordDiagnostic(motionPlan, acknowledged, "书写分段耗时：" + str + "\n" + str2 + "\n停止分段耗时：" + joinToString$default + "\n停止后通信：" + diagnosticSnapshot$default);
                    m8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                }
                booleanRef.element = Result.m8703isSuccessimpl(m8696constructorimpl);
            }
            return Unit.INSTANCE;
        }
    }

    static final String invokeSuspend$lambda$0() {
        return "通信明细保存失败";
    }
}
