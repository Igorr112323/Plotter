package com.example.xie.workbench.machine;

import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.machine.GrblReadGateway;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GrblProtocol.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway$sendBuffered$2$1", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, m457l = {927, 943}, m458m = "invokeSuspend", m459n = {"$this$withContext", "inFlight", "peakBytes", "peakLines", "buffer", "active", "dispatched", "usedBytes", "statusSince", "nextStatus", "observedRealtimeStatus", "ackDeadline", "pauseDrainDeadline", "end", "generation", "finalDispatchAt", "$this$withContext", "inFlight", "peakBytes", "peakLines", "buffer", "active", "dispatched", NotificationCompat.CATEGORY_STATUS, "frame", "usedBytes", "statusSince", "nextStatus", "observedRealtimeStatus", "ackDeadline", "pauseDrainDeadline", "end", "generation", "finalDispatchAt"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "J$0", "J$1", "J$2", "J$3", "J$4", "I$1", "J$5", "J$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "J$0", "J$1", "J$2", "J$3", "J$4", "I$1", "J$5", "J$6"})
/* loaded from: classes2.dex */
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

    /* compiled from: GrblProtocol.kt */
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

        /* renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* renamed from: component2, reason: from getter */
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

    /* JADX WARN: Code restructure failed: missing block: B:146:0x0a30, code lost:
    
        if (r38 != 0) goto L406;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0a38, code lost:
    
        if (java.lang.System.nanoTime() < r41) goto L406;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0a3a, code lost:
    
        r5 = r49.this$0.realtimeStatusVersion;
        r2 = r49.this$0.writeLock;
        r9 = r49.this$0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0a48, code lost:
    
        monitor-enter(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0a49, code lost:
    
        r9.checkAuthority();
        r10 = (java.lang.Long) r9.diagnosticSession.invoke();
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0a56, code lost:
    
        if (r10 == null) goto L400;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0a58, code lost:
    
        r10 = r10.longValue();
        r12 = r9.diagnosticLock;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0a60, code lost:
    
        monitor-enter(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0a61, code lost:
    
        r13 = (java.lang.Long) r9.diagnosticSession.invoke();
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0a6b, code lost:
    
        if (r13 != null) goto L379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0a76, code lost:
    
        monitor-exit(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0a74, code lost:
    
        if (r13.longValue() == r10) goto L384;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0a78, code lost:
    
        r13 = r9.traceSession;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0a7c, code lost:
    
        if (r13 != null) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0a87, code lost:
    
        r9.traceSession = kotlin.coroutines.jvm.internal.Boxing.boxLong(r10);
        r9.recentCommunication.clear();
        r9.lastMotionSent = "未发送";
        r9.tracedStatus = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0aab, code lost:
    
        if (r9.recentCommunication.size() != 64) goto L394;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0aad, code lost:
    
        r9.recentCommunication.removeFirst();
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0ab4, code lost:
    
        r9.recentCommunication.addLast((java.lang.System.nanoTime() / r22) + "ms " + ((java.lang.Object) "查询 STATUS（连续发送）"));
        r10 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0add, code lost:
    
        monitor-exit(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0a85, code lost:
    
        if (r13.longValue() == r10) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0ae2, code lost:
    
        r9.writeSerial(com.example.xie.workbench.machine.GrblReadGateway.Query.STATUS.bytes(), 1000);
        r9 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0aef, code lost:
    
        monitor-exit(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0af0, code lost:
    
        r9 = java.lang.System.nanoTime();
        r20 = r5;
        r31 = r9;
        r5 = 500000000 + r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0b03, code lost:
    
        r2 = r49.this$0;
        r10 = r36;
        r9 = r2.readSerial(r10, 100);
        r2.appendBytes(r10, r9);
        r14 = r27;
        r2 = r30;
        r28 = r31;
        r31 = r33;
        r11 = r35;
        r9 = r37;
        r12 = r43;
        r19 = true;
        r27 = r50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x035d, code lost:
    
        throw new java.lang.IllegalStateException("Check failed.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x03d6, code lost:
    
        r35 = r11;
        r11 = r15.queuedPause;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x03dc, code lost:
    
        if (r11 == false) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x03e0, code lost:
    
        if (r13 != r17) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x03e6, code lost:
    
        if (r3.isEmpty() != false) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x03ee, code lost:
    
        if (r49.this$0.getRequiresCommandBoundaryStop() == false) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x03f0, code lost:
    
        r49.L$0 = r0;
        r49.L$1 = r3;
        r49.L$2 = r4;
        r49.L$3 = r7;
        r49.L$4 = r10;
        r49.L$5 = r9;
        r49.L$6 = r8;
        r50 = r3;
        r49.L$7 = null;
        r49.L$8 = null;
        r49.I$0 = r2 ? 1 : 0;
        r49.J$0 = r13;
        r49.J$1 = r5;
        r49.J$2 = r35;
        r49.J$3 = r27;
        r49.J$4 = r25;
        r35 = r35;
        r49.I$1 = r20;
        r49.J$5 = r33;
        r2 = r31;
        r49.J$6 = r2;
        r49.label = 1;
        r2 = r49.this$0.serveQueuedPause(r8.element, r49.$onAcknowledged, r49.$stopReturn, r49);
        r3 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x0447, code lost:
    
        if (r2 != r3) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0647, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x044c, code lost:
    
        r11 = r25;
        r15 = r9;
        r5 = r33;
        r9 = r8;
        r8 = r20;
        r20 = r2;
        r26 = r4;
        r4 = r50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x048f, code lost:
    
        r50 = r3;
        r3 = r30;
        r37 = r25;
        r39 = r27;
        r27 = r33;
        r11 = r5;
        r5 = r20;
        r33 = r31;
        r6 = r4;
        r20 = r35;
        r4 = r50;
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x0b01, code lost:
    
        r5 = r41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x0a26, code lost:
    
        r37 = r9;
        r36 = r10;
        r35 = r11;
        r43 = r12;
        r38 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0760, code lost:
    
        if (r6.longValue() != r2) goto L261;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0660 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0907 A[Catch: all -> 0x0990, TryCatch #0 {, blocks: (B:114:0x08b4, B:118:0x08c1, B:121:0x08cc, B:124:0x08de, B:125:0x08f9, B:127:0x0907, B:128:0x090e, B:341:0x08d5), top: B:113:0x08b4, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0536 A[Catch: Exception -> 0x0b4c, TryCatch #4 {Exception -> 0x0b4c, blocks: (B:7:0x005d, B:9:0x0657, B:10:0x065f, B:19:0x0687, B:20:0x0688, B:21:0x069c, B:23:0x06a2, B:25:0x06b8, B:26:0x06c5, B:28:0x06cb, B:31:0x070e, B:33:0x0715, B:37:0x071f, B:39:0x0732, B:40:0x073a, B:45:0x0750, B:57:0x07db, B:63:0x07de, B:64:0x07df, B:66:0x07e0, B:68:0x07e5, B:72:0x07f5, B:73:0x07fc, B:74:0x0809, B:79:0x0819, B:81:0x0821, B:82:0x0827, B:87:0x0835, B:88:0x083d, B:91:0x0842, B:95:0x085c, B:97:0x0860, B:99:0x0880, B:101:0x0885, B:102:0x088d, B:133:0x09b6, B:135:0x09b9, B:137:0x09bf, B:138:0x09c9, B:140:0x09eb, B:142:0x09ef, B:147:0x0a32, B:149:0x0a3a, B:150:0x0a48, B:183:0x0aef, B:184:0x0af0, B:185:0x0b03, B:186:0x02ac, B:187:0x02bf, B:190:0x02c5, B:192:0x02d6, B:195:0x02e8, B:226:0x02fc, B:228:0x0304, B:229:0x0311, B:234:0x0335, B:235:0x0336, B:243:0x035f, B:244:0x0360, B:246:0x0361, B:247:0x0369, B:198:0x036a, B:200:0x0374, B:202:0x037c, B:204:0x0384, B:206:0x038c, B:208:0x0394, B:214:0x03a5, B:218:0x03b3, B:219:0x03bb, B:221:0x03bc, B:222:0x03d5, B:249:0x03d6, B:253:0x03e2, B:255:0x03e8, B:257:0x03f0, B:262:0x0459, B:264:0x0461, B:266:0x0468, B:267:0x04a7, B:269:0x04b5, B:273:0x04c2, B:275:0x04ca, B:277:0x04d8, B:279:0x04e0, B:281:0x04e8, B:283:0x04f2, B:285:0x04fe, B:287:0x050c, B:289:0x0512, B:293:0x051e, B:295:0x0536, B:297:0x0550, B:300:0x058e, B:302:0x05a4, B:305:0x05e2, B:309:0x05ae, B:310:0x05b2, B:312:0x05b8, B:317:0x055a, B:318:0x055e, B:320:0x0564, B:335:0x0b25, B:336:0x0b26, B:338:0x0aff, B:339:0x0b00, B:353:0x0a15, B:354:0x0a16, B:358:0x0a17, B:359:0x0a23, B:362:0x084f, B:363:0x0857, B:370:0x06f2, B:371:0x06f3, B:375:0x00af, B:378:0x00fe, B:379:0x010d, B:399:0x0183, B:400:0x0184, B:402:0x0188, B:403:0x0195, B:405:0x019d, B:407:0x01a7, B:409:0x01b1, B:411:0x01bb, B:413:0x01c4, B:414:0x01c8, B:416:0x01ce, B:421:0x01da, B:423:0x01fd, B:424:0x0205, B:429:0x021b, B:441:0x028d, B:450:0x0290, B:451:0x0291, B:453:0x0b27, B:454:0x0b33, B:455:0x018d, B:462:0x0b4a, B:463:0x0b4b, B:12:0x0660, B:14:0x0669, B:16:0x0671, B:18:0x0677, B:366:0x06e9, B:367:0x06f0, B:189:0x02c0, B:104:0x088e, B:106:0x0897, B:109:0x089f, B:111:0x08ab, B:112:0x08b3, B:117:0x08c9, B:129:0x098e, B:131:0x099f, B:347:0x0991, B:348:0x0992, B:114:0x08b4, B:118:0x08c1, B:121:0x08cc, B:124:0x08de, B:125:0x08f9, B:127:0x0907, B:128:0x090e, B:341:0x08d5, B:381:0x010e, B:383:0x0117, B:385:0x012a, B:389:0x013e, B:393:0x0159, B:396:0x016f, B:397:0x017b, B:398:0x017c, B:457:0x0b34, B:458:0x0b40, B:459:0x0b41, B:460:0x0b48, B:42:0x073b, B:46:0x0748, B:49:0x0753, B:52:0x0762, B:53:0x077a, B:55:0x0786, B:56:0x078d, B:60:0x075a, B:231:0x0312, B:233:0x0323, B:239:0x0356, B:240:0x035d, B:152:0x0a49, B:154:0x0a58, B:155:0x0a60, B:160:0x0a76, B:172:0x0add, B:179:0x0ae0, B:180:0x0ae1, B:182:0x0ae2, B:426:0x0206, B:430:0x0213, B:433:0x021e, B:436:0x0230, B:437:0x024b, B:439:0x0259, B:440:0x0260, B:445:0x0227), top: B:2:0x000e, inners: #1, #2, #3, #5, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0715 A[Catch: Exception -> 0x0b4c, TryCatch #4 {Exception -> 0x0b4c, blocks: (B:7:0x005d, B:9:0x0657, B:10:0x065f, B:19:0x0687, B:20:0x0688, B:21:0x069c, B:23:0x06a2, B:25:0x06b8, B:26:0x06c5, B:28:0x06cb, B:31:0x070e, B:33:0x0715, B:37:0x071f, B:39:0x0732, B:40:0x073a, B:45:0x0750, B:57:0x07db, B:63:0x07de, B:64:0x07df, B:66:0x07e0, B:68:0x07e5, B:72:0x07f5, B:73:0x07fc, B:74:0x0809, B:79:0x0819, B:81:0x0821, B:82:0x0827, B:87:0x0835, B:88:0x083d, B:91:0x0842, B:95:0x085c, B:97:0x0860, B:99:0x0880, B:101:0x0885, B:102:0x088d, B:133:0x09b6, B:135:0x09b9, B:137:0x09bf, B:138:0x09c9, B:140:0x09eb, B:142:0x09ef, B:147:0x0a32, B:149:0x0a3a, B:150:0x0a48, B:183:0x0aef, B:184:0x0af0, B:185:0x0b03, B:186:0x02ac, B:187:0x02bf, B:190:0x02c5, B:192:0x02d6, B:195:0x02e8, B:226:0x02fc, B:228:0x0304, B:229:0x0311, B:234:0x0335, B:235:0x0336, B:243:0x035f, B:244:0x0360, B:246:0x0361, B:247:0x0369, B:198:0x036a, B:200:0x0374, B:202:0x037c, B:204:0x0384, B:206:0x038c, B:208:0x0394, B:214:0x03a5, B:218:0x03b3, B:219:0x03bb, B:221:0x03bc, B:222:0x03d5, B:249:0x03d6, B:253:0x03e2, B:255:0x03e8, B:257:0x03f0, B:262:0x0459, B:264:0x0461, B:266:0x0468, B:267:0x04a7, B:269:0x04b5, B:273:0x04c2, B:275:0x04ca, B:277:0x04d8, B:279:0x04e0, B:281:0x04e8, B:283:0x04f2, B:285:0x04fe, B:287:0x050c, B:289:0x0512, B:293:0x051e, B:295:0x0536, B:297:0x0550, B:300:0x058e, B:302:0x05a4, B:305:0x05e2, B:309:0x05ae, B:310:0x05b2, B:312:0x05b8, B:317:0x055a, B:318:0x055e, B:320:0x0564, B:335:0x0b25, B:336:0x0b26, B:338:0x0aff, B:339:0x0b00, B:353:0x0a15, B:354:0x0a16, B:358:0x0a17, B:359:0x0a23, B:362:0x084f, B:363:0x0857, B:370:0x06f2, B:371:0x06f3, B:375:0x00af, B:378:0x00fe, B:379:0x010d, B:399:0x0183, B:400:0x0184, B:402:0x0188, B:403:0x0195, B:405:0x019d, B:407:0x01a7, B:409:0x01b1, B:411:0x01bb, B:413:0x01c4, B:414:0x01c8, B:416:0x01ce, B:421:0x01da, B:423:0x01fd, B:424:0x0205, B:429:0x021b, B:441:0x028d, B:450:0x0290, B:451:0x0291, B:453:0x0b27, B:454:0x0b33, B:455:0x018d, B:462:0x0b4a, B:463:0x0b4b, B:12:0x0660, B:14:0x0669, B:16:0x0671, B:18:0x0677, B:366:0x06e9, B:367:0x06f0, B:189:0x02c0, B:104:0x088e, B:106:0x0897, B:109:0x089f, B:111:0x08ab, B:112:0x08b3, B:117:0x08c9, B:129:0x098e, B:131:0x099f, B:347:0x0991, B:348:0x0992, B:114:0x08b4, B:118:0x08c1, B:121:0x08cc, B:124:0x08de, B:125:0x08f9, B:127:0x0907, B:128:0x090e, B:341:0x08d5, B:381:0x010e, B:383:0x0117, B:385:0x012a, B:389:0x013e, B:393:0x0159, B:396:0x016f, B:397:0x017b, B:398:0x017c, B:457:0x0b34, B:458:0x0b40, B:459:0x0b41, B:460:0x0b48, B:42:0x073b, B:46:0x0748, B:49:0x0753, B:52:0x0762, B:53:0x077a, B:55:0x0786, B:56:0x078d, B:60:0x075a, B:231:0x0312, B:233:0x0323, B:239:0x0356, B:240:0x035d, B:152:0x0a49, B:154:0x0a58, B:155:0x0a60, B:160:0x0a76, B:172:0x0add, B:179:0x0ae0, B:180:0x0ae1, B:182:0x0ae2, B:426:0x0206, B:430:0x0213, B:433:0x021e, B:436:0x0230, B:437:0x024b, B:439:0x0259, B:440:0x0260, B:445:0x0227), top: B:2:0x000e, inners: #1, #2, #3, #5, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0a24 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0858  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0805  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0259 A[Catch: all -> 0x028f, TryCatch #10 {, blocks: (B:426:0x0206, B:430:0x0213, B:433:0x021e, B:436:0x0230, B:437:0x024b, B:439:0x0259, B:440:0x0260, B:445:0x0227), top: B:425:0x0206, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0b56  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x07f1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0813  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0821 A[Catch: Exception -> 0x0b4c, TryCatch #4 {Exception -> 0x0b4c, blocks: (B:7:0x005d, B:9:0x0657, B:10:0x065f, B:19:0x0687, B:20:0x0688, B:21:0x069c, B:23:0x06a2, B:25:0x06b8, B:26:0x06c5, B:28:0x06cb, B:31:0x070e, B:33:0x0715, B:37:0x071f, B:39:0x0732, B:40:0x073a, B:45:0x0750, B:57:0x07db, B:63:0x07de, B:64:0x07df, B:66:0x07e0, B:68:0x07e5, B:72:0x07f5, B:73:0x07fc, B:74:0x0809, B:79:0x0819, B:81:0x0821, B:82:0x0827, B:87:0x0835, B:88:0x083d, B:91:0x0842, B:95:0x085c, B:97:0x0860, B:99:0x0880, B:101:0x0885, B:102:0x088d, B:133:0x09b6, B:135:0x09b9, B:137:0x09bf, B:138:0x09c9, B:140:0x09eb, B:142:0x09ef, B:147:0x0a32, B:149:0x0a3a, B:150:0x0a48, B:183:0x0aef, B:184:0x0af0, B:185:0x0b03, B:186:0x02ac, B:187:0x02bf, B:190:0x02c5, B:192:0x02d6, B:195:0x02e8, B:226:0x02fc, B:228:0x0304, B:229:0x0311, B:234:0x0335, B:235:0x0336, B:243:0x035f, B:244:0x0360, B:246:0x0361, B:247:0x0369, B:198:0x036a, B:200:0x0374, B:202:0x037c, B:204:0x0384, B:206:0x038c, B:208:0x0394, B:214:0x03a5, B:218:0x03b3, B:219:0x03bb, B:221:0x03bc, B:222:0x03d5, B:249:0x03d6, B:253:0x03e2, B:255:0x03e8, B:257:0x03f0, B:262:0x0459, B:264:0x0461, B:266:0x0468, B:267:0x04a7, B:269:0x04b5, B:273:0x04c2, B:275:0x04ca, B:277:0x04d8, B:279:0x04e0, B:281:0x04e8, B:283:0x04f2, B:285:0x04fe, B:287:0x050c, B:289:0x0512, B:293:0x051e, B:295:0x0536, B:297:0x0550, B:300:0x058e, B:302:0x05a4, B:305:0x05e2, B:309:0x05ae, B:310:0x05b2, B:312:0x05b8, B:317:0x055a, B:318:0x055e, B:320:0x0564, B:335:0x0b25, B:336:0x0b26, B:338:0x0aff, B:339:0x0b00, B:353:0x0a15, B:354:0x0a16, B:358:0x0a17, B:359:0x0a23, B:362:0x084f, B:363:0x0857, B:370:0x06f2, B:371:0x06f3, B:375:0x00af, B:378:0x00fe, B:379:0x010d, B:399:0x0183, B:400:0x0184, B:402:0x0188, B:403:0x0195, B:405:0x019d, B:407:0x01a7, B:409:0x01b1, B:411:0x01bb, B:413:0x01c4, B:414:0x01c8, B:416:0x01ce, B:421:0x01da, B:423:0x01fd, B:424:0x0205, B:429:0x021b, B:441:0x028d, B:450:0x0290, B:451:0x0291, B:453:0x0b27, B:454:0x0b33, B:455:0x018d, B:462:0x0b4a, B:463:0x0b4b, B:12:0x0660, B:14:0x0669, B:16:0x0671, B:18:0x0677, B:366:0x06e9, B:367:0x06f0, B:189:0x02c0, B:104:0x088e, B:106:0x0897, B:109:0x089f, B:111:0x08ab, B:112:0x08b3, B:117:0x08c9, B:129:0x098e, B:131:0x099f, B:347:0x0991, B:348:0x0992, B:114:0x08b4, B:118:0x08c1, B:121:0x08cc, B:124:0x08de, B:125:0x08f9, B:127:0x0907, B:128:0x090e, B:341:0x08d5, B:381:0x010e, B:383:0x0117, B:385:0x012a, B:389:0x013e, B:393:0x0159, B:396:0x016f, B:397:0x017b, B:398:0x017c, B:457:0x0b34, B:458:0x0b40, B:459:0x0b41, B:460:0x0b48, B:42:0x073b, B:46:0x0748, B:49:0x0753, B:52:0x0762, B:53:0x077a, B:55:0x0786, B:56:0x078d, B:60:0x075a, B:231:0x0312, B:233:0x0323, B:239:0x0356, B:240:0x035d, B:152:0x0a49, B:154:0x0a58, B:155:0x0a60, B:160:0x0a76, B:172:0x0add, B:179:0x0ae0, B:180:0x0ae1, B:182:0x0ae2, B:426:0x0206, B:430:0x0213, B:433:0x021e, B:436:0x0230, B:437:0x024b, B:439:0x0259, B:440:0x0260, B:445:0x0227), top: B:2:0x000e, inners: #1, #2, #3, #5, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0830  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0842 A[Catch: Exception -> 0x0b4c, TryCatch #4 {Exception -> 0x0b4c, blocks: (B:7:0x005d, B:9:0x0657, B:10:0x065f, B:19:0x0687, B:20:0x0688, B:21:0x069c, B:23:0x06a2, B:25:0x06b8, B:26:0x06c5, B:28:0x06cb, B:31:0x070e, B:33:0x0715, B:37:0x071f, B:39:0x0732, B:40:0x073a, B:45:0x0750, B:57:0x07db, B:63:0x07de, B:64:0x07df, B:66:0x07e0, B:68:0x07e5, B:72:0x07f5, B:73:0x07fc, B:74:0x0809, B:79:0x0819, B:81:0x0821, B:82:0x0827, B:87:0x0835, B:88:0x083d, B:91:0x0842, B:95:0x085c, B:97:0x0860, B:99:0x0880, B:101:0x0885, B:102:0x088d, B:133:0x09b6, B:135:0x09b9, B:137:0x09bf, B:138:0x09c9, B:140:0x09eb, B:142:0x09ef, B:147:0x0a32, B:149:0x0a3a, B:150:0x0a48, B:183:0x0aef, B:184:0x0af0, B:185:0x0b03, B:186:0x02ac, B:187:0x02bf, B:190:0x02c5, B:192:0x02d6, B:195:0x02e8, B:226:0x02fc, B:228:0x0304, B:229:0x0311, B:234:0x0335, B:235:0x0336, B:243:0x035f, B:244:0x0360, B:246:0x0361, B:247:0x0369, B:198:0x036a, B:200:0x0374, B:202:0x037c, B:204:0x0384, B:206:0x038c, B:208:0x0394, B:214:0x03a5, B:218:0x03b3, B:219:0x03bb, B:221:0x03bc, B:222:0x03d5, B:249:0x03d6, B:253:0x03e2, B:255:0x03e8, B:257:0x03f0, B:262:0x0459, B:264:0x0461, B:266:0x0468, B:267:0x04a7, B:269:0x04b5, B:273:0x04c2, B:275:0x04ca, B:277:0x04d8, B:279:0x04e0, B:281:0x04e8, B:283:0x04f2, B:285:0x04fe, B:287:0x050c, B:289:0x0512, B:293:0x051e, B:295:0x0536, B:297:0x0550, B:300:0x058e, B:302:0x05a4, B:305:0x05e2, B:309:0x05ae, B:310:0x05b2, B:312:0x05b8, B:317:0x055a, B:318:0x055e, B:320:0x0564, B:335:0x0b25, B:336:0x0b26, B:338:0x0aff, B:339:0x0b00, B:353:0x0a15, B:354:0x0a16, B:358:0x0a17, B:359:0x0a23, B:362:0x084f, B:363:0x0857, B:370:0x06f2, B:371:0x06f3, B:375:0x00af, B:378:0x00fe, B:379:0x010d, B:399:0x0183, B:400:0x0184, B:402:0x0188, B:403:0x0195, B:405:0x019d, B:407:0x01a7, B:409:0x01b1, B:411:0x01bb, B:413:0x01c4, B:414:0x01c8, B:416:0x01ce, B:421:0x01da, B:423:0x01fd, B:424:0x0205, B:429:0x021b, B:441:0x028d, B:450:0x0290, B:451:0x0291, B:453:0x0b27, B:454:0x0b33, B:455:0x018d, B:462:0x0b4a, B:463:0x0b4b, B:12:0x0660, B:14:0x0669, B:16:0x0671, B:18:0x0677, B:366:0x06e9, B:367:0x06f0, B:189:0x02c0, B:104:0x088e, B:106:0x0897, B:109:0x089f, B:111:0x08ab, B:112:0x08b3, B:117:0x08c9, B:129:0x098e, B:131:0x099f, B:347:0x0991, B:348:0x0992, B:114:0x08b4, B:118:0x08c1, B:121:0x08cc, B:124:0x08de, B:125:0x08f9, B:127:0x0907, B:128:0x090e, B:341:0x08d5, B:381:0x010e, B:383:0x0117, B:385:0x012a, B:389:0x013e, B:393:0x0159, B:396:0x016f, B:397:0x017b, B:398:0x017c, B:457:0x0b34, B:458:0x0b40, B:459:0x0b41, B:460:0x0b48, B:42:0x073b, B:46:0x0748, B:49:0x0753, B:52:0x0762, B:53:0x077a, B:55:0x0786, B:56:0x078d, B:60:0x075a, B:231:0x0312, B:233:0x0323, B:239:0x0356, B:240:0x035d, B:152:0x0a49, B:154:0x0a58, B:155:0x0a60, B:160:0x0a76, B:172:0x0add, B:179:0x0ae0, B:180:0x0ae1, B:182:0x0ae2, B:426:0x0206, B:430:0x0213, B:433:0x021e, B:436:0x0230, B:437:0x024b, B:439:0x0259, B:440:0x0260, B:445:0x0227), top: B:2:0x000e, inners: #1, #2, #3, #5, #6, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0860 A[Catch: Exception -> 0x0b4c, TryCatch #4 {Exception -> 0x0b4c, blocks: (B:7:0x005d, B:9:0x0657, B:10:0x065f, B:19:0x0687, B:20:0x0688, B:21:0x069c, B:23:0x06a2, B:25:0x06b8, B:26:0x06c5, B:28:0x06cb, B:31:0x070e, B:33:0x0715, B:37:0x071f, B:39:0x0732, B:40:0x073a, B:45:0x0750, B:57:0x07db, B:63:0x07de, B:64:0x07df, B:66:0x07e0, B:68:0x07e5, B:72:0x07f5, B:73:0x07fc, B:74:0x0809, B:79:0x0819, B:81:0x0821, B:82:0x0827, B:87:0x0835, B:88:0x083d, B:91:0x0842, B:95:0x085c, B:97:0x0860, B:99:0x0880, B:101:0x0885, B:102:0x088d, B:133:0x09b6, B:135:0x09b9, B:137:0x09bf, B:138:0x09c9, B:140:0x09eb, B:142:0x09ef, B:147:0x0a32, B:149:0x0a3a, B:150:0x0a48, B:183:0x0aef, B:184:0x0af0, B:185:0x0b03, B:186:0x02ac, B:187:0x02bf, B:190:0x02c5, B:192:0x02d6, B:195:0x02e8, B:226:0x02fc, B:228:0x0304, B:229:0x0311, B:234:0x0335, B:235:0x0336, B:243:0x035f, B:244:0x0360, B:246:0x0361, B:247:0x0369, B:198:0x036a, B:200:0x0374, B:202:0x037c, B:204:0x0384, B:206:0x038c, B:208:0x0394, B:214:0x03a5, B:218:0x03b3, B:219:0x03bb, B:221:0x03bc, B:222:0x03d5, B:249:0x03d6, B:253:0x03e2, B:255:0x03e8, B:257:0x03f0, B:262:0x0459, B:264:0x0461, B:266:0x0468, B:267:0x04a7, B:269:0x04b5, B:273:0x04c2, B:275:0x04ca, B:277:0x04d8, B:279:0x04e0, B:281:0x04e8, B:283:0x04f2, B:285:0x04fe, B:287:0x050c, B:289:0x0512, B:293:0x051e, B:295:0x0536, B:297:0x0550, B:300:0x058e, B:302:0x05a4, B:305:0x05e2, B:309:0x05ae, B:310:0x05b2, B:312:0x05b8, B:317:0x055a, B:318:0x055e, B:320:0x0564, B:335:0x0b25, B:336:0x0b26, B:338:0x0aff, B:339:0x0b00, B:353:0x0a15, B:354:0x0a16, B:358:0x0a17, B:359:0x0a23, B:362:0x084f, B:363:0x0857, B:370:0x06f2, B:371:0x06f3, B:375:0x00af, B:378:0x00fe, B:379:0x010d, B:399:0x0183, B:400:0x0184, B:402:0x0188, B:403:0x0195, B:405:0x019d, B:407:0x01a7, B:409:0x01b1, B:411:0x01bb, B:413:0x01c4, B:414:0x01c8, B:416:0x01ce, B:421:0x01da, B:423:0x01fd, B:424:0x0205, B:429:0x021b, B:441:0x028d, B:450:0x0290, B:451:0x0291, B:453:0x0b27, B:454:0x0b33, B:455:0x018d, B:462:0x0b4a, B:463:0x0b4b, B:12:0x0660, B:14:0x0669, B:16:0x0671, B:18:0x0677, B:366:0x06e9, B:367:0x06f0, B:189:0x02c0, B:104:0x088e, B:106:0x0897, B:109:0x089f, B:111:0x08ab, B:112:0x08b3, B:117:0x08c9, B:129:0x098e, B:131:0x099f, B:347:0x0991, B:348:0x0992, B:114:0x08b4, B:118:0x08c1, B:121:0x08cc, B:124:0x08de, B:125:0x08f9, B:127:0x0907, B:128:0x090e, B:341:0x08d5, B:381:0x010e, B:383:0x0117, B:385:0x012a, B:389:0x013e, B:393:0x0159, B:396:0x016f, B:397:0x017b, B:398:0x017c, B:457:0x0b34, B:458:0x0b40, B:459:0x0b41, B:460:0x0b48, B:42:0x073b, B:46:0x0748, B:49:0x0753, B:52:0x0762, B:53:0x077a, B:55:0x0786, B:56:0x078d, B:60:0x075a, B:231:0x0312, B:233:0x0323, B:239:0x0356, B:240:0x035d, B:152:0x0a49, B:154:0x0a58, B:155:0x0a60, B:160:0x0a76, B:172:0x0add, B:179:0x0ae0, B:180:0x0ae1, B:182:0x0ae2, B:426:0x0206, B:430:0x0213, B:433:0x021e, B:436:0x0230, B:437:0x024b, B:439:0x0259, B:440:0x0260, B:445:0x0227), top: B:2:0x000e, inners: #1, #2, #3, #5, #6, #8, #9, #10 }] */
    /* JADX WARN: Type inference failed for: r27v17 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v9 */
    /* JADX WARN: Type inference failed for: r2v32, types: [int] */
    /* JADX WARN: Type inference failed for: r2v62, types: [int] */
    /* JADX WARN: Type inference failed for: r50v11 */
    /* JADX WARN: Type inference failed for: r50v12 */
    /* JADX WARN: Type inference failed for: r50v13 */
    /* JADX WARN: Type inference failed for: r50v14, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:290:0x0648 -> B:9:0x0657). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r50) {
        /*
            Method dump skipped, instructions count: 2913
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway$sendBuffered$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
