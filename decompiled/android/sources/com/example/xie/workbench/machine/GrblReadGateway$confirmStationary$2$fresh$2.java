package com.example.xie.workbench.machine;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: GrblProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway$confirmStationary$2$fresh$2", m455f = "GrblProtocol.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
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

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        String inputBlockReason;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        byte[] bArr = new byte[2048];
        long jNanoTime = System.nanoTime() + 1000000000;
        do {
            JobKt.ensureActive(coroutineScope.getCoroutineContext());
            GrblReadGateway.confirmStationary$lambda$75$current$60(this.$stillCurrent, this.this$0, this.$generation);
            int serial = this.this$0.readSerial(bArr, 50);
            this.this$0.appendBytes(bArr, serial);
            GrblReadGateway.confirmStationary$lambda$75$current$60(this.$stillCurrent, this.this$0, this.$generation);
            while (!this.this$0.lines.isEmpty()) {
                String str = (String) this.this$0.lines.removeFirst();
                if (StringsKt.startsWith(str, "ALARM:", true) || StringsKt.startsWith(str, "error:", true)) {
                    throw new IllegalStateException(("控制器回复：" + str).toString());
                }
                GrblStatus status = this.this$0.parseStatus(str);
                if (status != null && (inputBlockReason = status.getInputBlockReason()) != null) {
                    throw new IOException(inputBlockReason);
                }
            }
            if (serial == 0 && this.this$0.pending.length() == 0) {
                this.this$0.lines.clear();
                return StringsKt.clear(this.this$0.pending);
            }
        } while (System.nanoTime() < jNanoTime);
        throw new IllegalStateException("设备状态持续刷新，暂不能确认停稳，请重新连接".toString());
    }
}
