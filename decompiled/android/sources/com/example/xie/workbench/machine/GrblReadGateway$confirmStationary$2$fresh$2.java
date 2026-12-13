package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GrblProtocol.kt */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway$confirmStationary$2$fresh$2", m455f = "GrblProtocol.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class GrblReadGateway$confirmStationary$2$fresh$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super StringBuilder>, Object> {
    final /* synthetic */ long $generation;
    final /* synthetic */ Function0<Boolean> $stillCurrent;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$confirmStationary$2$fresh$2(GrblReadGateway grblReadGateway, Function0<Boolean> function0, long j, Continuation<? super GrblReadGateway$confirmStationary$2$fresh$2> continuation) {
        super(2, continuation);
        this.this$0 = grblReadGateway;
        this.$stillCurrent = function0;
        this.$generation = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GrblReadGateway$confirmStationary$2$fresh$2 grblReadGateway$confirmStationary$2$fresh$2 = new GrblReadGateway$confirmStationary$2$fresh$2(this.this$0, this.$stillCurrent, this.$generation, continuation);
        grblReadGateway$confirmStationary$2$fresh$2.L$0 = obj;
        return grblReadGateway$confirmStationary$2$fresh$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super StringBuilder> continuation) {
        return ((GrblReadGateway$confirmStationary$2$fresh$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Incorrect condition in loop: B:6:0x004c */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            if (r1 != 0) goto Ld5
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = 2048(0x800, float:2.87E-42)
            byte[] r9 = new byte[r9]
            long r1 = java.lang.System.nanoTime()
            r3 = 1000000000(0x3b9aca00, double:4.94065646E-315)
            long r1 = r1 + r3
        L1a:
            kotlin.coroutines.CoroutineContext r3 = r0.getCoroutineContext()
            kotlinx.coroutines.JobKt.ensureActive(r3)
            kotlin.jvm.functions.Function0<java.lang.Boolean> r3 = r8.$stillCurrent
            com.example.xie.workbench.machine.GrblReadGateway r4 = r8.this$0
            long r5 = r8.$generation
            com.example.xie.workbench.machine.GrblReadGateway.access$confirmStationary$lambda$75$current$60(r3, r4, r5)
            com.example.xie.workbench.machine.GrblReadGateway r3 = r8.this$0
            r4 = 50
            int r3 = com.example.xie.workbench.machine.GrblReadGateway.access$readSerial(r3, r9, r4)
            com.example.xie.workbench.machine.GrblReadGateway r4 = r8.this$0
            com.example.xie.workbench.machine.GrblReadGateway.access$appendBytes(r4, r9, r3)
            kotlin.jvm.functions.Function0<java.lang.Boolean> r4 = r8.$stillCurrent
            com.example.xie.workbench.machine.GrblReadGateway r5 = r8.this$0
            long r6 = r8.$generation
            com.example.xie.workbench.machine.GrblReadGateway.access$confirmStationary$lambda$75$current$60(r4, r5, r6)
        L40:
            com.example.xie.workbench.machine.GrblReadGateway r4 = r8.this$0
            kotlin.collections.ArrayDeque r4 = com.example.xie.workbench.machine.GrblReadGateway.access$getLines$p(r4)
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L9a
            com.example.xie.workbench.machine.GrblReadGateway r4 = r8.this$0
            kotlin.collections.ArrayDeque r4 = com.example.xie.workbench.machine.GrblReadGateway.access$getLines$p(r4)
            java.lang.Object r4 = r4.removeFirst()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = "ALARM:"
            r6 = 1
            boolean r5 = kotlin.text.StringsKt.startsWith(r4, r5, r6)
            if (r5 != 0) goto L80
            java.lang.String r5 = "error:"
            boolean r5 = kotlin.text.StringsKt.startsWith(r4, r5, r6)
            if (r5 != 0) goto L80
            com.example.xie.workbench.machine.GrblReadGateway r5 = r8.this$0
            com.example.xie.workbench.machine.GrblStatus r4 = r5.parseStatus(r4)
            if (r4 == 0) goto L40
            java.lang.String r4 = r4.getInputBlockReason()
            if (r4 != 0) goto L7a
            goto L40
        L7a:
            java.io.IOException r8 = new java.io.IOException
            r8.<init>(r4)
            throw r8
        L80:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "控制器回复："
            r8.<init>(r9)
            java.lang.StringBuilder r8 = r8.append(r4)
            java.lang.String r8 = r8.toString()
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        L9a:
            if (r3 != 0) goto Lbe
            com.example.xie.workbench.machine.GrblReadGateway r3 = r8.this$0
            java.lang.StringBuilder r3 = com.example.xie.workbench.machine.GrblReadGateway.access$getPending$p(r3)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            int r3 = r3.length()
            if (r3 != 0) goto Lbe
            com.example.xie.workbench.machine.GrblReadGateway r9 = r8.this$0
            kotlin.collections.ArrayDeque r9 = com.example.xie.workbench.machine.GrblReadGateway.access$getLines$p(r9)
            r9.clear()
            com.example.xie.workbench.machine.GrblReadGateway r8 = r8.this$0
            java.lang.StringBuilder r8 = com.example.xie.workbench.machine.GrblReadGateway.access$getPending$p(r8)
            java.lang.StringBuilder r8 = kotlin.text.StringsKt.clear(r8)
            return r8
        Lbe:
            long r3 = java.lang.System.nanoTime()
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 >= 0) goto Lc8
            goto L1a
        Lc8:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "设备状态持续刷新，暂不能确认停稳，请重新连接"
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        Ld5:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway$confirmStationary$2$fresh$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
