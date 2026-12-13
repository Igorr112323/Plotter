package com.example.xie.workbench.machine;

import androidx.compose.animation.core.AnimationKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: GrblProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway$sendNext$2$1", m455f = "GrblProtocol.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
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

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        long j;
        boolean z;
        boolean zIsBlank;
        boolean z2;
        long jNanoTime;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            this.this$0.clearMotionBoundary();
            Object obj2 = this.this$0.writeLock;
            GrblReadGateway grblReadGateway = this.this$0;
            int i = this.$index;
            synchronized (obj2) {
                grblReadGateway.checkAuthority();
                MotionPlan motionPlan = grblReadGateway.plan;
                Intrinsics.checkNotNull(motionPlan);
                if (grblReadGateway.getPaused() || grblReadGateway.holdRequested) {
                    throw new IllegalStateException("PAUSED".toString());
                }
                if (i != grblReadGateway.nextLine || i < 0 || i >= motionPlan.getLines().size()) {
                    throw new IllegalStateException("发送序号不一致，不能跳行或重复发送".toString());
                }
                String str = motionPlan.getLines().get(i);
                byte[] bArrCheckedMotionBytes = grblReadGateway.checkedMotionBytes(str);
                Long l = (Long) grblReadGateway.diagnosticSession.invoke();
                if (l != null) {
                    long jLongValue = l.longValue();
                    synchronized (grblReadGateway.diagnosticLock) {
                        Long l2 = (Long) grblReadGateway.diagnosticSession.invoke();
                        if (l2 != null && l2.longValue() == jLongValue) {
                            Long l3 = grblReadGateway.traceSession;
                            if (l3 != null && l3.longValue() == jLongValue) {
                                j = AnimationKt.MillisToNanos;
                            } else {
                                j = AnimationKt.MillisToNanos;
                                grblReadGateway.traceSession = Boxing.boxLong(jLongValue);
                                grblReadGateway.recentCommunication.clear();
                                grblReadGateway.lastMotionSent = "未发送";
                                grblReadGateway.tracedStatus = null;
                            }
                            if (grblReadGateway.recentCommunication.size() == 64) {
                                grblReadGateway.recentCommunication.removeFirst();
                            }
                            ArrayDeque arrayDeque = grblReadGateway.recentCommunication;
                            long jNanoTime2 = System.nanoTime() / j;
                            grblReadGateway.lastMotionSent = "第" + (i + 1) + "/" + motionPlan.getLines().size() + "行 " + str;
                            arrayDeque.addLast(jNanoTime2 + "ms " + ((Object) ("发送 " + grblReadGateway.lastMotionSent)));
                            Unit unit = Unit.INSTANCE;
                            z = true;
                        } else {
                            z = true;
                            j = AnimationKt.MillisToNanos;
                        }
                    }
                } else {
                    j = AnimationKt.MillisToNanos;
                    z = true;
                }
                try {
                    grblReadGateway.pageStarted = z;
                    grblReadGateway.writeMotionBytes(bArrCheckedMotionBytes);
                    zIsBlank = StringsKt.isBlank(motionPlan.getPathHash());
                } catch (Exception e) {
                    grblReadGateway.stopped = true;
                    throw e;
                }
            }
            long jNanoTime3 = System.nanoTime() + (this.$timeoutMs * j);
            Object obj3 = this.this$0.writeLock;
            GrblReadGateway grblReadGateway2 = this.this$0;
            synchronized (obj3) {
                MotionPlan motionPlan2 = grblReadGateway2.plan;
                Intrinsics.checkNotNull(motionPlan2);
                z2 = motionPlan2.isLocalControl() && grblReadGateway2.permit == null;
            }
            if (zIsBlank) {
                jNanoTime = (z2 ? 100000000L : 0L) + System.nanoTime();
            } else {
                jNanoTime = this.this$0.nextWritingStatus;
            }
            byte[] bArr = new byte[2048];
            long j2 = this.this$0.realtimeStatusVersion;
            boolean z3 = false;
            long jNanoTime4 = 0;
            boolean z4 = false;
            while (System.nanoTime() < jNanoTime3) {
                try {
                    JobKt.ensureActive(coroutineScope.getCoroutineContext());
                    Object obj4 = this.this$0.writeLock;
                    GrblReadGateway grblReadGateway3 = this.this$0;
                    synchronized (obj4) {
                        grblReadGateway3.checkAuthority();
                        Unit unit2 = Unit.INSTANCE;
                    }
                    if (this.this$0.queuedPause && jNanoTime4 == 0) {
                        jNanoTime4 = 120000000000L + System.nanoTime();
                        jNanoTime3 = Math.max(jNanoTime3, jNanoTime4);
                    }
                    if (this.this$0.getPaused()) {
                        jNanoTime3 = System.nanoTime() + (this.$timeoutMs * j);
                    }
                    while (!this.this$0.lines.isEmpty()) {
                        String str2 = (String) this.this$0.lines.removeFirst();
                        if (Intrinsics.areEqual(str2, "ok")) {
                            if (z3) {
                                throw new IOException("指令边界出现多余应答，停止发送");
                            }
                            Object obj5 = this.this$0.writeLock;
                            GrblReadGateway grblReadGateway4 = this.this$0;
                            int i2 = this.$index;
                            synchronized (obj5) {
                                grblReadGateway4.checkAuthority();
                                grblReadGateway4.nextLine++;
                                grblReadGateway4.lastMotionAck = i2;
                                Unit unit3 = Unit.INSTANCE;
                            }
                            if (!z4) {
                                return Unit.INSTANCE;
                            }
                            z3 = true;
                        } else {
                            if (StringsKt.startsWith(str2, "error:", true) || StringsKt.startsWith(str2, "ALARM:", true) || StringsKt.startsWith(str2, "Grbl", true)) {
                                throw new IOException("控制器中断任务：" + str2);
                            }
                            if (this.this$0.acceptStatus(str2)) {
                                if (this.this$0.matchesRequestedRealtimeState(str2)) {
                                    j2 = this.this$0.realtimeStatusVersion;
                                }
                                z4 = false;
                            }
                            if (z3 && !z4) {
                                return Unit.INSTANCE;
                            }
                        }
                    }
                    if (!z4 && j2 != this.this$0.realtimeStatusVersion) {
                        jNanoTime = 0;
                    }
                    if (z3 || z4 || System.nanoTime() < jNanoTime) {
                        zIsBlank = zIsBlank;
                        coroutineScope = coroutineScope;
                    } else {
                        long j3 = this.this$0.realtimeStatusVersion;
                        Object obj6 = this.this$0.writeLock;
                        GrblReadGateway grblReadGateway5 = this.this$0;
                        synchronized (obj6) {
                            if (grblReadGateway5.stopped) {
                                zIsBlank = zIsBlank;
                                coroutineScope = coroutineScope;
                            } else {
                                Long l4 = (Long) grblReadGateway5.diagnosticSession.invoke();
                                if (l4 != null) {
                                    long jLongValue2 = l4.longValue();
                                    synchronized (grblReadGateway5.diagnosticLock) {
                                        Long l5 = (Long) grblReadGateway5.diagnosticSession.invoke();
                                        if (l5 != null && l5.longValue() == jLongValue2) {
                                            Long l6 = grblReadGateway5.traceSession;
                                            if (l6 == null || l6.longValue() != jLongValue2) {
                                                grblReadGateway5.traceSession = Boxing.boxLong(jLongValue2);
                                                grblReadGateway5.recentCommunication.clear();
                                                grblReadGateway5.lastMotionSent = "未发送";
                                                grblReadGateway5.tracedStatus = null;
                                            }
                                            if (grblReadGateway5.recentCommunication.size() == 64) {
                                                grblReadGateway5.recentCommunication.removeFirst();
                                            }
                                            grblReadGateway5.recentCommunication.addLast((System.nanoTime() / j) + "ms " + ((Object) "查询 STATUS（发送中）"));
                                            Unit unit4 = Unit.INSTANCE;
                                        }
                                    }
                                }
                                grblReadGateway5.writeSerial(GrblReadGateway.Query.STATUS.bytes(), 1000);
                                z4 = true;
                            }
                            Unit unit5 = Unit.INSTANCE;
                        }
                        long jNanoTime5 = System.nanoTime() + 500000000;
                        if (!zIsBlank) {
                            this.this$0.nextWritingStatus = jNanoTime5;
                        }
                        j2 = j3;
                        jNanoTime = jNanoTime5;
                    }
                    int serial = this.this$0.readSerial(bArr, 100);
                    for (int i3 = 0; i3 < serial; i3++) {
                        char c = (char) (bArr[i3] & UByte.MAX_VALUE);
                        if (c == '\n') {
                            this.this$0.enqueuePending();
                        } else if (c != '\r') {
                            this.this$0.pending.append(c);
                        }
                        if (this.this$0.pending.length() > 4096 || this.this$0.lines.size() > 128) {
                            throw new IOException("控制器回复异常");
                        }
                    }
                    zIsBlank = zIsBlank;
                    coroutineScope = coroutineScope;
                } catch (Exception e2) {
                    Object obj7 = this.this$0.writeLock;
                    GrblReadGateway grblReadGateway6 = this.this$0;
                    synchronized (obj7) {
                        grblReadGateway6.stopped = true;
                        Unit unit6 = Unit.INSTANCE;
                        throw e2;
                    }
                }
            }
            throw new IOException(z3 ? "指令已确认，但等待对应状态回复超时；不能自动重发运动" : "等待指令确认超时；不能自动重发未确认的运动");
        } catch (Exception e3) {
            Object obj8 = this.this$0.writeLock;
            GrblReadGateway grblReadGateway7 = this.this$0;
            synchronized (obj8) {
                grblReadGateway7.stopped = true;
                Unit unit7 = Unit.INSTANCE;
                throw e3;
            }
        }
    }
}
