package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GrblProtocol.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway$sendNext$2$1", m455f = "GrblProtocol.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class GrblReadGateway$sendNext$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ long $timeoutMs;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$sendNext$2$1(GrblReadGateway grblReadGateway, long j, int i, Continuation<? super GrblReadGateway$sendNext$2$1> continuation) {
        super(2, continuation);
        this.this$0 = grblReadGateway;
        this.$timeoutMs = j;
        this.$index = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GrblReadGateway$sendNext$2$1 grblReadGateway$sendNext$2$1 = new GrblReadGateway$sendNext$2$1(this.this$0, this.$timeoutMs, this.$index, continuation);
        grblReadGateway$sendNext$2$1.L$0 = obj;
        return grblReadGateway$sendNext$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GrblReadGateway$sendNext$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Incorrect condition in loop: B:62:0x01f7 */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0325 A[Catch: all -> 0x035f, TryCatch #11 {, blocks: (B:132:0x02d8, B:136:0x02e5, B:139:0x02f0, B:142:0x02ff, B:143:0x0319, B:145:0x0325, B:146:0x032c, B:175:0x02f7), top: B:131:0x02d8, outer: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x00cb A[Catch: all -> 0x013a, TryCatch #6 {, blocks: (B:23:0x0077, B:224:0x0084, B:227:0x0093, B:230:0x00a6, B:231:0x00c1, B:233:0x00cb, B:234:0x00d2, B:238:0x009d), top: B:22:0x0077, outer: #1 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 1107
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway$sendNext$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
