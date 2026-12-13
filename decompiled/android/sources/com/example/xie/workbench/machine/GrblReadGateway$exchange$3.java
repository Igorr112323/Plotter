package com.example.xie.workbench.machine;

import com.example.xie.workbench.machine.GrblReadGateway;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GrblProtocol.kt */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway$exchange$3", m455f = "GrblProtocol.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class GrblReadGateway$exchange$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
    final /* synthetic */ boolean $allowUnsupportedScale;
    final /* synthetic */ MotionPlan $completionInputBoundary;
    final /* synthetic */ String $maintenanceCommand;
    final /* synthetic */ MotionPlan $pausedInputBoundary;
    final /* synthetic */ GrblReadGateway.Query $query;
    final /* synthetic */ String $requiredReplyPrefix;
    final /* synthetic */ Function0<Boolean> $stillCurrent;
    final /* synthetic */ MotionPlan $stoppedParent;
    final /* synthetic */ long $timeoutMs;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$exchange$3(MotionPlan motionPlan, GrblReadGateway grblReadGateway, GrblReadGateway.Query query, String str, MotionPlan motionPlan2, long j, Function0<Boolean> function0, boolean z, String str2, MotionPlan motionPlan3, Continuation<? super GrblReadGateway$exchange$3> continuation) {
        super(2, continuation);
        this.$pausedInputBoundary = motionPlan;
        this.this$0 = grblReadGateway;
        this.$query = query;
        this.$requiredReplyPrefix = str;
        this.$completionInputBoundary = motionPlan2;
        this.$timeoutMs = j;
        this.$stillCurrent = function0;
        this.$allowUnsupportedScale = z;
        this.$maintenanceCommand = str2;
        this.$stoppedParent = motionPlan3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GrblReadGateway$exchange$3 grblReadGateway$exchange$3 = new GrblReadGateway$exchange$3(this.$pausedInputBoundary, this.this$0, this.$query, this.$requiredReplyPrefix, this.$completionInputBoundary, this.$timeoutMs, this.$stillCurrent, this.$allowUnsupportedScale, this.$maintenanceCommand, this.$stoppedParent, continuation);
        grblReadGateway$exchange$3.L$0 = obj;
        return grblReadGateway$exchange$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
        return ((GrblReadGateway$exchange$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x017f, code lost:
    
        if (r20.longValue() != r18) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x037f, code lost:
    
        r2 = r22.$maintenanceCommand;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0383, code lost:
    
        if (r2 != null) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0385, code lost:
    
        r3 = r22.$query;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r3);
        r2 = new java.lang.String(r3.bytes(), kotlin.text.Charsets.US_ASCII);
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0395, code lost:
    
        r0 = r22.this$0;
        r3 = r0.latestRawStatus;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x03a2, code lost:
    
        throw new com.example.xie.workbench.machine.ControllerReplyException(r5, r2, r0.parseStatus(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x03a3, code lost:
    
        r5 = r6.readSerial(r2, org.opencv.imgproc.Imgproc.COLOR_BGR2YUV_YVYU);
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x03ac, code lost:
    
        if (r5 < 0) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x03ae, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x03af, code lost:
    
        if (r6 >= r5) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x03b1, code lost:
    
        r11 = (char) (r2[r6] & kotlin.UByte.MAX_VALUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x03b8, code lost:
    
        if (r11 != '\n') goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x03ba, code lost:
    
        r22.this$0.enqueuePending();
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x03ce, code lost:
    
        r11 = r22.this$0.pending;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x03da, code lost:
    
        if (r11.length() > 4096) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x03dc, code lost:
    
        r11 = r22.this$0.lines;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x03e6, code lost:
    
        if (r11.size() > 128) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03e8, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x03f3, code lost:
    
        throw new java.io.IOException("串口数据不是有效的受限GRBL回复");
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x03c2, code lost:
    
        if (r11 == '\r') goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x03c4, code lost:
    
        r15 = r22.this$0.pending;
        r15.append(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x03fc, code lost:
    
        throw new java.io.IOException("设备读取已中断");
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 1092
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway$exchange$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
