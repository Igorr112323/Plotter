package com.example.xie.workbench.machine;

import androidx.core.app.NotificationCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GrblProtocol.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway$stopAfterHold$2", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 0, 0}, m457l = {1324}, m458m = "invokeSuspend", m459n = {"$this$withContext", "confirmedPause", "stopConfirmed", "boundaryStop", "active", "generation"}, m460s = {"L$0", "L$1", "L$2", "Z$0", "Z$1", "J$0"})
/* loaded from: classes2.dex */
final class GrblReadGateway$stopAfterHold$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ long $timeoutMs;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    boolean Z$1;
    int label;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$stopAfterHold$2(GrblReadGateway grblReadGateway, long j, Continuation<? super GrblReadGateway$stopAfterHold$2> continuation) {
        super(2, continuation);
        this.this$0 = grblReadGateway;
        this.$timeoutMs = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GrblReadGateway$stopAfterHold$2 grblReadGateway$stopAfterHold$2 = new GrblReadGateway$stopAfterHold$2(this.this$0, this.$timeoutMs, continuation);
        grblReadGateway$stopAfterHold$2.L$0 = obj;
        return grblReadGateway$stopAfterHold$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((GrblReadGateway$stopAfterHold$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x0055, code lost:
    
        r14 = r13.plan;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x015e, code lost:
    
        if (r18.longValue() != r13) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x025b, code lost:
    
        if (r0.longValue() != r3) goto L133;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0085 A[Catch: all -> 0x0379, TryCatch #6 {, blocks: (B:108:0x0045, B:110:0x004f, B:112:0x0055, B:114:0x005b, B:116:0x0061, B:118:0x0067, B:122:0x0071, B:125:0x0079, B:127:0x007f, B:129:0x0085, B:131:0x008b, B:133:0x0091, B:135:0x009e, B:137:0x00aa, B:139:0x00bb, B:141:0x00c1, B:144:0x00cc, B:148:0x00d7, B:150:0x00e9, B:151:0x00ef), top: B:107:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x00e9 A[Catch: all -> 0x0379, TryCatch #6 {, blocks: (B:108:0x0045, B:110:0x004f, B:112:0x0055, B:114:0x005b, B:116:0x0061, B:118:0x0067, B:122:0x0071, B:125:0x0079, B:127:0x007f, B:129:0x0085, B:131:0x008b, B:133:0x0091, B:135:0x009e, B:137:0x00aa, B:139:0x00bb, B:141:0x00c1, B:144:0x00cc, B:148:0x00d7, B:150:0x00e9, B:151:0x00ef), top: B:107:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x01f3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x033e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 892
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway$stopAfterHold$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: GrblProtocol.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway$stopAfterHold$2$4", m455f = "GrblProtocol.kt", m456i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2}, m457l = {1328, 1335, 1344}, m458m = "invokeSuspend", m459n = {"previous", "stationary", "previous", NotificationCompat.CATEGORY_STATUS, "stationary", "previous", NotificationCompat.CATEGORY_STATUS, "position", "stationary", "accepted", "settled"}, m460s = {"L$0", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0", "Z$0", "I$1"})
    /* renamed from: com.example.xie.workbench.machine.GrblReadGateway$stopAfterHold$2$4 */
    static final class C13654 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $boundaryStop;
        final /* synthetic */ List<Double> $confirmedPause;
        final /* synthetic */ long $generation;
        final /* synthetic */ long $timeoutMs;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        final /* synthetic */ GrblReadGateway this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13654(List<Double> list, GrblReadGateway grblReadGateway, long j, long j2, boolean z, Continuation<? super C13654> continuation) {
            super(2, continuation);
            this.$confirmedPause = list;
            this.this$0 = grblReadGateway;
            this.$timeoutMs = j;
            this.$generation = j2;
            this.$boundaryStop = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13654(this.$confirmedPause, this.this$0, this.$timeoutMs, this.$generation, this.$boundaryStop, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13654) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:86:0x021e, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(100, r18) == r1) goto L110;
         */
        /* JADX WARN: Code restructure failed: missing block: B:87:0x0051, code lost:
        
            r2 = r8;
            r8 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x006e, code lost:
        
            if (r9 == r1) goto L110;
         */
        /* JADX WARN: Removed duplicated region for block: B:74:0x01db  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x01e0  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x01ff  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x01dd  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instructions count: 591
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway$stopAfterHold$2.C13654.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
