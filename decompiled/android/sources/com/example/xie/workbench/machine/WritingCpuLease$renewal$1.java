package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WritingCpuLease.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.WritingCpuLease$renewal$1", m455f = "WritingCpuLease.kt", m456i = {0}, m457l = {19}, m458m = "invokeSuspend", m459n = {"$this$launch"}, m460s = {"L$0"})
final class WritingCpuLease$renewal$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Exception, Unit> $onFailure;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ WritingCpuLease this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    WritingCpuLease$renewal$1(WritingCpuLease writingCpuLease, Function1<? super Exception, Unit> function1, Continuation<? super WritingCpuLease$renewal$1> continuation) {
        super(2, continuation);
        this.this$0 = writingCpuLease;
        this.$onFailure = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WritingCpuLease$renewal$1 writingCpuLease$renewal$1 = new WritingCpuLease$renewal$1(this.this$0, this.$onFailure, continuation);
        writingCpuLease$renewal$1.L$0 = obj;
        return writingCpuLease$renewal$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WritingCpuLease$renewal$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0026 A[Catch: Exception -> 0x0013, TryCatch #0 {Exception -> 0x0013, blocks: (B:5:0x000f, B:17:0x0037, B:20:0x004b, B:22:0x0055, B:23:0x005f, B:12:0x0020, B:14:0x0026), top: B:34:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004b A[Catch: Exception -> 0x0013, TRY_ENTER, TryCatch #0 {Exception -> 0x0013, blocks: (B:5:0x000f, B:17:0x0037, B:20:0x004b, B:22:0x0055, B:23:0x005f, B:12:0x0020, B:14:0x0026), top: B:34:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0055 A[Catch: Exception -> 0x0013, TryCatch #0 {Exception -> 0x0013, blocks: (B:5:0x000f, B:17:0x0037, B:20:0x004b, B:22:0x0055, B:23:0x005f, B:12:0x0020, B:14:0x0026), top: B:34:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:23:0x005f A[Catch: Exception -> 0x0013, TRY_LEAVE, TryCatch #0 {Exception -> 0x0013, blocks: (B:5:0x000f, B:17:0x0037, B:20:0x004b, B:22:0x0055, B:23:0x005f, B:12:0x0020, B:14:0x0026), top: B:34:0x000f }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0034 -> B:17:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r6.label
            r3 = 1
            if (r2 == 0) goto L1d
            if (r2 != r3) goto L15
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L13
            goto L37
        L13:
            r7 = move-exception
            goto L6a
        L15:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1d:
            kotlin.ResultKt.throwOnFailure(r7)
        L20:
            boolean r7 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)     // Catch: java.lang.Exception -> L13
            if (r7 == 0) goto L88
            r7 = r6
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7     // Catch: java.lang.Exception -> L13
            r6.L$0 = r0     // Catch: java.lang.Exception -> L13
            r6.label = r3     // Catch: java.lang.Exception -> L13
            r4 = 300000(0x493e0, double:1.482197E-318)
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r7)     // Catch: java.lang.Exception -> L13
            if (r7 != r1) goto L37
            return r1
        L37:
            com.example.xie.workbench.machine.WritingCpuLease r7 = r6.this$0     // Catch: java.lang.Exception -> L13
            kotlin.jvm.functions.Function0 r7 = com.example.xie.workbench.machine.WritingCpuLease.access$getCurrent$p(r7)     // Catch: java.lang.Exception -> L13
            java.lang.Object r7 = r7.invoke()     // Catch: java.lang.Exception -> L13
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Exception -> L13
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Exception -> L13
            com.example.xie.workbench.machine.WritingCpuLease r2 = r6.this$0
            if (r7 != 0) goto L5f
            android.os.PowerManager$WakeLock r7 = com.example.xie.workbench.machine.WritingCpuLease.access$getLock$p(r2)     // Catch: java.lang.Exception -> L13
            boolean r7 = r7.isHeld()     // Catch: java.lang.Exception -> L13
            if (r7 == 0) goto L88
            com.example.xie.workbench.machine.WritingCpuLease r7 = r6.this$0     // Catch: java.lang.Exception -> L13
            android.os.PowerManager$WakeLock r7 = com.example.xie.workbench.machine.WritingCpuLease.access$getLock$p(r7)     // Catch: java.lang.Exception -> L13
            r7.release()     // Catch: java.lang.Exception -> L13
            goto L88
        L5f:
            android.os.PowerManager$WakeLock r7 = com.example.xie.workbench.machine.WritingCpuLease.access$getLock$p(r2)     // Catch: java.lang.Exception -> L13
            r4 = 600000(0x927c0, double:2.964394E-318)
            r7.acquire(r4)     // Catch: java.lang.Exception -> L13
            goto L20
        L6a:
            boolean r0 = r7 instanceof java.util.concurrent.CancellationException
            if (r0 != 0) goto L8b
            com.example.xie.workbench.machine.WritingCpuLease r0 = r6.this$0
            android.os.PowerManager$WakeLock r0 = com.example.xie.workbench.machine.WritingCpuLease.access$getLock$p(r0)
            boolean r0 = r0.isHeld()
            if (r0 == 0) goto L83
            com.example.xie.workbench.machine.WritingCpuLease r0 = r6.this$0
            android.os.PowerManager$WakeLock r0 = com.example.xie.workbench.machine.WritingCpuLease.access$getLock$p(r0)
            r0.release()
        L83:
            kotlin.jvm.functions.Function1<java.lang.Exception, kotlin.Unit> r6 = r6.$onFailure
            r6.invoke(r7)
        L88:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L8b:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.WritingCpuLease$renewal$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
