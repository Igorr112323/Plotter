package com.example.xie.workbench.machine;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: GrblProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway$sendBuffered$2$1", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, m457l = {927, 943}, m458m = "invokeSuspend", m459n = {"$this$withContext", "inFlight", "peakBytes", "peakLines", "buffer", "active", "dispatched", "usedBytes", "statusSince", "nextStatus", "observedRealtimeStatus", "ackDeadline", "pauseDrainDeadline", "end", "generation", "finalDispatchAt", "$this$withContext", "inFlight", "peakBytes", "peakLines", "buffer", "active", "dispatched", NotificationCompat.CATEGORY_STATUS, "frame", "usedBytes", "statusSince", "nextStatus", "observedRealtimeStatus", "ackDeadline", "pauseDrainDeadline", "end", "generation", "finalDispatchAt"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "J$0", "J$1", "J$2", "J$3", "J$4", "I$1", "J$5", "J$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "J$0", "J$1", "J$2", "J$3", "J$4", "I$1", "J$5", "J$6"})
final class GrblReadGateway$sendBuffered$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Integer $endExclusive;
    final /* synthetic */ Function1<Integer, Unit> $onAcknowledged;
    final /* synthetic */ boolean $stopRecovery;
    final /* synthetic */ Function2<MotionPlan, Continuation<? super GrblReadGateway.QueuedStopReturn>, Object> $stopReturn;
    final /* synthetic */ long $timeoutMs;
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    long J$2;
    long J$3;
    long J$4;
    long J$5;
    long J$6;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    GrblReadGateway$sendBuffered$2$1(GrblReadGateway grblReadGateway, long j, Integer num, Function1<? super Integer, Unit> function1, Function2<? super MotionPlan, ? super Continuation<? super GrblReadGateway.QueuedStopReturn>, ? extends Object> function2, boolean z, Continuation<? super GrblReadGateway$sendBuffered$2$1> continuation) {
        super(2, continuation);
        this.this$0 = grblReadGateway;
        this.$timeoutMs = j;
        this.$endExclusive = num;
        this.$onAcknowledged = function1;
        this.$stopReturn = function2;
        this.$stopRecovery = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GrblReadGateway$sendBuffered$2$1 grblReadGateway$sendBuffered$2$1 = new GrblReadGateway$sendBuffered$2$1(this.this$0, this.$timeoutMs, this.$endExclusive, this.$onAcknowledged, this.$stopReturn, this.$stopRecovery, continuation);
        grblReadGateway$sendBuffered$2$1.L$0 = obj;
        return grblReadGateway$sendBuffered$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((GrblReadGateway$sendBuffered$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m443d1 = {"\u0000!\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\"\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m444d2 = {"com/example/xie/workbench/machine/GrblReadGateway$sendBuffered$2$1$PendingLine", "", "index", "", "size", "<init>", "(II)V", "getIndex", "()I", "getSize", "component1", "component2", "copy", "(II)Lcom/example/xie/workbench/machine/GrblReadGateway$sendBuffered$2$1$PendingLine;", "equals", "", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class PendingLine {
        private final int index;
        private final int size;

        public static /* synthetic */ PendingLine copy$default(PendingLine pendingLine, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = pendingLine.index;
            }
            if ((i3 & 2) != 0) {
                i2 = pendingLine.size;
            }
            return pendingLine.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSize() {
            return this.size;
        }

        public final PendingLine copy(int index, int size) {
            return new PendingLine(index, size);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingLine)) {
                return false;
            }
            PendingLine pendingLine = (PendingLine) other;
            return this.index == pendingLine.index && this.size == pendingLine.size;
        }

        public int hashCode() {
            return (Integer.hashCode(this.index) * 31) + Integer.hashCode(this.size);
        }

        public String toString() {
            return "PendingLine(index=" + this.index + ", size=" + this.size + ")";
        }

        public PendingLine(int i, int i2) {
            this.index = i;
            this.size = i2;
        }

        public final int getIndex() {
            return this.index;
        }

        public final int getSize() {
            return this.size;
        }
    }

    /* JADX WARN: Code duplicated, block: B:192:0x0564 A[Catch: Exception -> 0x0b4c, TryCatch #4 {Exception -> 0x0b4c, blocks: (B:7:0x005d, B:210:0x0657, B:211:0x065f, B:219:0x0687, B:220:0x0688, B:221:0x069c, B:223:0x06a2, B:224:0x06b8, B:225:0x06c5, B:227:0x06cb, B:238:0x070e, B:240:0x0715, B:244:0x071f, B:246:0x0732, B:247:0x073a, B:254:0x0750, B:266:0x07db, B:269:0x07de, B:270:0x07df, B:271:0x07e0, B:273:0x07e5, B:277:0x07f5, B:278:0x07fc, B:280:0x0809, B:285:0x0819, B:287:0x0821, B:288:0x0827, B:293:0x0835, B:294:0x083d, B:297:0x0842, B:304:0x085c, B:306:0x0860, B:308:0x0880, B:310:0x0885, B:311:0x088d, B:350:0x09b6, B:352:0x09b9, B:354:0x09bf, B:355:0x09c9, B:357:0x09eb, B:358:0x09ef, B:368:0x0a32, B:370:0x0a3a, B:371:0x0a48, B:401:0x0aef, B:402:0x0af0, B:407:0x0b03, B:87:0x02ac, B:88:0x02bf, B:90:0x02c5, B:92:0x02d6, B:95:0x02e8, B:97:0x02fc, B:99:0x0304, B:100:0x0311, B:104:0x0335, B:105:0x0336, B:110:0x035f, B:111:0x0360, B:112:0x0361, B:113:0x0369, B:114:0x036a, B:116:0x0374, B:118:0x037c, B:120:0x0384, B:122:0x038c, B:124:0x0394, B:128:0x03a5, B:131:0x03b3, B:132:0x03bb, B:133:0x03bc, B:134:0x03d5, B:135:0x03d6, B:139:0x03e2, B:141:0x03e8, B:143:0x03f0, B:147:0x0459, B:149:0x0461, B:151:0x0468, B:153:0x04a7, B:155:0x04b5, B:159:0x04c2, B:161:0x04ca, B:163:0x04d8, B:165:0x04e0, B:167:0x04e8, B:169:0x04f2, B:171:0x04fe, B:173:0x050c, B:175:0x0512, B:180:0x051e, B:184:0x0536, B:186:0x0550, B:195:0x058e, B:197:0x05a4, B:206:0x05e2, B:200:0x05ae, B:201:0x05b2, B:203:0x05b8, B:189:0x055a, B:190:0x055e, B:192:0x0564, B:409:0x0b25, B:410:0x0b26, B:404:0x0aff, B:405:0x0b00, B:361:0x0a15, B:362:0x0a16, B:363:0x0a17, B:364:0x0a23, B:300:0x084f, B:301:0x0857, B:233:0x06f2, B:234:0x06f3, B:12:0x00af, B:15:0x00fe, B:16:0x010d, B:36:0x0183, B:37:0x0184, B:39:0x0188, B:41:0x0195, B:43:0x019d, B:45:0x01a7, B:47:0x01b1, B:49:0x01bb, B:51:0x01c4, B:52:0x01c8, B:54:0x01ce, B:56:0x01da, B:58:0x01fd, B:59:0x0205, B:66:0x021b, B:80:0x028d, B:83:0x0290, B:84:0x0291, B:411:0x0b27, B:412:0x0b33, B:40:0x018d, B:418:0x0b4a, B:419:0x0b4b, B:212:0x0660, B:214:0x0669, B:216:0x0671, B:218:0x0677, B:230:0x06e9, B:231:0x06f0, B:89:0x02c0, B:312:0x088e, B:314:0x0897, B:317:0x089f, B:319:0x08ab, B:320:0x08b3, B:327:0x08c9, B:341:0x098e, B:347:0x099f, B:344:0x0991, B:345:0x0992, B:321:0x08b4, B:324:0x08c1, B:329:0x08cc, B:335:0x08de, B:337:0x08f9, B:339:0x0907, B:340:0x090e, B:332:0x08d5, B:17:0x010e, B:19:0x0117, B:21:0x012a, B:26:0x013e, B:30:0x0159, B:33:0x016f, B:34:0x017b, B:35:0x017c, B:413:0x0b34, B:414:0x0b40, B:415:0x0b41, B:416:0x0b48, B:248:0x073b, B:251:0x0748, B:256:0x0753, B:261:0x0762, B:262:0x077a, B:264:0x0786, B:265:0x078d, B:259:0x075a, B:101:0x0312, B:103:0x0323, B:107:0x0356, B:108:0x035d, B:372:0x0a49, B:374:0x0a58, B:375:0x0a60, B:382:0x0a76, B:395:0x0add, B:398:0x0ae0, B:399:0x0ae1, B:400:0x0ae2, B:60:0x0206, B:63:0x0213, B:68:0x021e, B:74:0x0230, B:76:0x024b, B:78:0x0259, B:79:0x0260, B:71:0x0227), top: B:438:0x000e, inners: #1, #2, #3, #5, #6, #8, #9, #10 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x058d A[LOOP:5: B:190:0x055e->B:194:0x058d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:475:0x06f4 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v17 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v9 */
    /* JADX WARN: Type inference failed for: r2v100 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Type inference failed for: r2v99 */
    /* JADX WARN: Type inference failed for: r50v11 */
    /* JADX WARN: Type inference failed for: r50v12 */
    /* JADX WARN: Type inference failed for: r50v13 */
    /* JADX WARN: Type inference failed for: r50v14 */
    /* JADX WARN: Type inference failed for: r50v17 */
    /* JADX WARN: Type inference failed for: r50v18 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:209:0x0648 -> B:210:0x0657). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r50) {
        /*
            Method dump skipped, instruction units count: 2913
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway$sendBuffered$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
