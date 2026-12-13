package com.example.xie.workbench.machine;

import androidx.compose.animation.core.AnimationKt;
import com.example.xie.workbench.machine.GrblReadGateway;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import org.opencv.videoio.Videoio;

/* compiled from: GrblProtocol.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/machine/GrblStatus;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway$freshStopStatus$2$1", m455f = "GrblProtocol.kt", m456i = {0, 0, 0}, m457l = {1274}, m458m = "invokeSuspend", m459n = {"$this$withContext", "buffer", "deadline"}, m460s = {"L$0", "L$1", "J$0"})
/* loaded from: classes2.dex */
final class GrblReadGateway$freshStopStatus$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GrblStatus>, Object> {
    final /* synthetic */ long $timeoutMs;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$freshStopStatus$2$1(long j, GrblReadGateway grblReadGateway, Continuation<? super GrblReadGateway$freshStopStatus$2$1> continuation) {
        super(2, continuation);
        this.$timeoutMs = j;
        this.this$0 = grblReadGateway;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GrblReadGateway$freshStopStatus$2$1 grblReadGateway$freshStopStatus$2$1 = new GrblReadGateway$freshStopStatus$2$1(this.$timeoutMs, this.this$0, continuation);
        grblReadGateway$freshStopStatus$2$1.L$0 = obj;
        return grblReadGateway$freshStopStatus$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GrblStatus> continuation) {
        return ((GrblReadGateway$freshStopStatus$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int readSerial;
        String str;
        String str2;
        ArrayDeque arrayDeque;
        StringBuilder sb;
        GrblReadGateway grblReadGateway;
        Object exchange$default;
        String str3;
        String str4;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            byte[] bArr = new byte[2048];
            long nanoTime = System.nanoTime() + (this.$timeoutMs * AnimationKt.MillisToNanos);
            do {
                JobKt.ensureActive(coroutineScope.getCoroutineContext());
                readSerial = this.this$0.readSerial(bArr, 50);
                this.this$0.appendBytes(bArr, readSerial);
                str = this.this$0.stopRecoveryFault;
                boolean z = str == null;
                GrblReadGateway grblReadGateway2 = this.this$0;
                if (z) {
                    arrayDeque = grblReadGateway2.lines;
                    arrayDeque.clear();
                    if (readSerial == 0) {
                        sb = this.this$0.pending;
                        if (sb.length() == 0) {
                            grblReadGateway = this.this$0;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(bArr);
                            this.L$2 = grblReadGateway;
                            this.J$0 = nanoTime;
                            this.label = 1;
                            exchange$default = GrblReadGateway.exchange$default(grblReadGateway, GrblReadGateway.Query.STATUS, this.$timeoutMs, null, null, false, null, null, null, null, this, Videoio.CAP_PROP_XI_DEBOUNCE_T0, null);
                            if (exchange$default == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                } else {
                    str2 = grblReadGateway2.stopRecoveryFault;
                    Intrinsics.checkNotNull(str2);
                    throw new IllegalStateException(str2.toString());
                }
            } while (System.nanoTime() < nanoTime);
            throw new IllegalStateException("停止前的设备回复尚未收齐，请检查连接".toString());
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        GrblReadGateway grblReadGateway3 = (GrblReadGateway) this.L$2;
        ResultKt.throwOnFailure(obj);
        grblReadGateway = grblReadGateway3;
        exchange$default = obj;
        GrblStatus parseStatus = grblReadGateway.parseStatus((String) CollectionsKt.single((List) exchange$default));
        if (parseStatus != null) {
            str3 = this.this$0.stopRecoveryFault;
            boolean z2 = str3 == null;
            GrblReadGateway grblReadGateway4 = this.this$0;
            if (z2) {
                return parseStatus;
            }
            str4 = grblReadGateway4.stopRecoveryFault;
            Intrinsics.checkNotNull(str4);
            throw new IllegalStateException(str4.toString());
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }
}
