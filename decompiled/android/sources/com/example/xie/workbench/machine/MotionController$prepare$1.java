package com.example.xie.workbench.machine;

import com.example.xie.workbench.ModePreferences;
import com.example.xie.workbench.writing.NotePenColor;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.bouncycastle.pqc.crypto.crystals.dilithium.DilithiumEngine;

/* JADX INFO: compiled from: MotionController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$prepare$1", m455f = "MotionController.kt", m456i = {0, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3}, m457l = {296, 298, 311, DilithiumEngine.DilithiumPolyT1PackedBytes}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", PDPageLabelRange.STYLE_ROMAN_LOWER, "$this$launch", PDPageLabelRange.STYLE_ROMAN_LOWER, "frame", "previousOrigin", "origin", "controllerGeneration", "writing", "$this$launch", PDPageLabelRange.STYLE_ROMAN_LOWER, "frame", "previousOrigin", "origin", "plan", "controllerGeneration", "writing"}, m460s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "Z$0"})
final class MotionController$prepare$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MachineSafety $configured;
    final /* synthetic */ String $connection;
    final /* synthetic */ boolean $coordinateMotion;
    final /* synthetic */ boolean $localControl;
    final /* synthetic */ ManualMotionSession $manual;
    final /* synthetic */ WritingProfile $profile;
    final /* synthetic */ MotionRequest $request;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$prepare$1(MotionController motionController, String str, WritingProfile writingProfile, MachineSafety machineSafety, boolean z, MotionRequest motionRequest, ManualMotionSession manualMotionSession, boolean z2, Continuation<? super MotionController$prepare$1> continuation) {
        super(2, continuation);
        this.this$0 = motionController;
        this.$connection = str;
        this.$profile = writingProfile;
        this.$configured = machineSafety;
        this.$localControl = z;
        this.$request = motionRequest;
        this.$manual = manualMotionSession;
        this.$coordinateMotion = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MotionController$prepare$1 motionController$prepare$1 = new MotionController$prepare$1(this.this$0, this.$connection, this.$profile, this.$configured, this.$localControl, this.$request, this.$manual, this.$coordinateMotion, continuation);
        motionController$prepare$1.L$0 = obj;
        return motionController$prepare$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MotionController$prepare$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x032f A[Catch: Exception -> 0x0073, TryCatch #0 {Exception -> 0x0073, blocks: (B:9:0x0038, B:105:0x036e, B:107:0x0383, B:109:0x038b, B:111:0x0393, B:113:0x03c7, B:115:0x03cb, B:117:0x03cf, B:119:0x03d3, B:121:0x03dd, B:130:0x0400, B:134:0x0415, B:124:0x03e7, B:125:0x03eb, B:127:0x03f1, B:135:0x041e, B:139:0x0433, B:140:0x0437, B:141:0x0443, B:142:0x0444, B:143:0x0449, B:14:0x0059, B:98:0x02d1, B:100:0x032f, B:17:0x0065, B:54:0x011e, B:56:0x017b, B:58:0x0187, B:60:0x019d, B:71:0x01dd, B:72:0x01e9, B:75:0x020a, B:77:0x0210, B:79:0x0218, B:84:0x024b, B:86:0x024f, B:87:0x025f, B:89:0x0263, B:94:0x0271, B:92:0x026a, B:93:0x0270, B:81:0x0232, B:63:0x01a7, B:64:0x01ab, B:66:0x01b1, B:18:0x006d, B:26:0x008e, B:28:0x00a8, B:30:0x00ae, B:38:0x00cf, B:40:0x00d3, B:44:0x00dc, B:46:0x00e0, B:50:0x00ff, B:34:0x00b7, B:36:0x00bb, B:37:0x00c0, B:144:0x044a, B:145:0x044f, B:23:0x0079), top: B:155:0x0018, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x036c  */
    /* JADX WARN: Code duplicated, block: B:105:0x036e A[Catch: Exception -> 0x0073, PHI: r0 r8
      0x036e: PHI (r0v24 com.example.xie.workbench.machine.MotionPlan) = (r0v23 com.example.xie.workbench.machine.MotionPlan), (r0v32 com.example.xie.workbench.machine.MotionPlan) binds: [B:99:0x032d, B:104:0x036d] A[DONT_GENERATE, DONT_INLINE]
      0x036e: PHI (r8v43 long) = (r8v42 long), (r8v45 long) binds: [B:99:0x032d, B:104:0x036d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0073, blocks: (B:9:0x0038, B:105:0x036e, B:107:0x0383, B:109:0x038b, B:111:0x0393, B:113:0x03c7, B:115:0x03cb, B:117:0x03cf, B:119:0x03d3, B:121:0x03dd, B:130:0x0400, B:134:0x0415, B:124:0x03e7, B:125:0x03eb, B:127:0x03f1, B:135:0x041e, B:139:0x0433, B:140:0x0437, B:141:0x0443, B:142:0x0444, B:143:0x0449, B:14:0x0059, B:98:0x02d1, B:100:0x032f, B:17:0x0065, B:54:0x011e, B:56:0x017b, B:58:0x0187, B:60:0x019d, B:71:0x01dd, B:72:0x01e9, B:75:0x020a, B:77:0x0210, B:79:0x0218, B:84:0x024b, B:86:0x024f, B:87:0x025f, B:89:0x0263, B:94:0x0271, B:92:0x026a, B:93:0x0270, B:81:0x0232, B:63:0x01a7, B:64:0x01ab, B:66:0x01b1, B:18:0x006d, B:26:0x008e, B:28:0x00a8, B:30:0x00ae, B:38:0x00cf, B:40:0x00d3, B:44:0x00dc, B:46:0x00e0, B:50:0x00ff, B:34:0x00b7, B:36:0x00bb, B:37:0x00c0, B:144:0x044a, B:145:0x044f, B:23:0x0079), top: B:155:0x0018, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0383 A[Catch: Exception -> 0x0073, TryCatch #0 {Exception -> 0x0073, blocks: (B:9:0x0038, B:105:0x036e, B:107:0x0383, B:109:0x038b, B:111:0x0393, B:113:0x03c7, B:115:0x03cb, B:117:0x03cf, B:119:0x03d3, B:121:0x03dd, B:130:0x0400, B:134:0x0415, B:124:0x03e7, B:125:0x03eb, B:127:0x03f1, B:135:0x041e, B:139:0x0433, B:140:0x0437, B:141:0x0443, B:142:0x0444, B:143:0x0449, B:14:0x0059, B:98:0x02d1, B:100:0x032f, B:17:0x0065, B:54:0x011e, B:56:0x017b, B:58:0x0187, B:60:0x019d, B:71:0x01dd, B:72:0x01e9, B:75:0x020a, B:77:0x0210, B:79:0x0218, B:84:0x024b, B:86:0x024f, B:87:0x025f, B:89:0x0263, B:94:0x0271, B:92:0x026a, B:93:0x0270, B:81:0x0232, B:63:0x01a7, B:64:0x01ab, B:66:0x01b1, B:18:0x006d, B:26:0x008e, B:28:0x00a8, B:30:0x00ae, B:38:0x00cf, B:40:0x00d3, B:44:0x00dc, B:46:0x00e0, B:50:0x00ff, B:34:0x00b7, B:36:0x00bb, B:37:0x00c0, B:144:0x044a, B:145:0x044f, B:23:0x0079), top: B:155:0x0018, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x042c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0430  */
    /* JADX WARN: Code duplicated, block: B:156:0x0263 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x01da A[EDGE_INSN: B:69:0x01da->B:70:0x01db BREAK  A[LOOP:1: B:64:0x01ab->B:68:0x01d9]] */
    /* JADX WARN: Code duplicated, block: B:71:0x01dd A[Catch: Exception -> 0x0073, TryCatch #0 {Exception -> 0x0073, blocks: (B:9:0x0038, B:105:0x036e, B:107:0x0383, B:109:0x038b, B:111:0x0393, B:113:0x03c7, B:115:0x03cb, B:117:0x03cf, B:119:0x03d3, B:121:0x03dd, B:130:0x0400, B:134:0x0415, B:124:0x03e7, B:125:0x03eb, B:127:0x03f1, B:135:0x041e, B:139:0x0433, B:140:0x0437, B:141:0x0443, B:142:0x0444, B:143:0x0449, B:14:0x0059, B:98:0x02d1, B:100:0x032f, B:17:0x0065, B:54:0x011e, B:56:0x017b, B:58:0x0187, B:60:0x019d, B:71:0x01dd, B:72:0x01e9, B:75:0x020a, B:77:0x0210, B:79:0x0218, B:84:0x024b, B:86:0x024f, B:87:0x025f, B:89:0x0263, B:94:0x0271, B:92:0x026a, B:93:0x0270, B:81:0x0232, B:63:0x01a7, B:64:0x01ab, B:66:0x01b1, B:18:0x006d, B:26:0x008e, B:28:0x00a8, B:30:0x00ae, B:38:0x00cf, B:40:0x00d3, B:44:0x00dc, B:46:0x00e0, B:50:0x00ff, B:34:0x00b7, B:36:0x00bb, B:37:0x00c0, B:144:0x044a, B:145:0x044f, B:23:0x0079), top: B:155:0x0018, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0230 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0232 A[Catch: Exception -> 0x0073, TryCatch #0 {Exception -> 0x0073, blocks: (B:9:0x0038, B:105:0x036e, B:107:0x0383, B:109:0x038b, B:111:0x0393, B:113:0x03c7, B:115:0x03cb, B:117:0x03cf, B:119:0x03d3, B:121:0x03dd, B:130:0x0400, B:134:0x0415, B:124:0x03e7, B:125:0x03eb, B:127:0x03f1, B:135:0x041e, B:139:0x0433, B:140:0x0437, B:141:0x0443, B:142:0x0444, B:143:0x0449, B:14:0x0059, B:98:0x02d1, B:100:0x032f, B:17:0x0065, B:54:0x011e, B:56:0x017b, B:58:0x0187, B:60:0x019d, B:71:0x01dd, B:72:0x01e9, B:75:0x020a, B:77:0x0210, B:79:0x0218, B:84:0x024b, B:86:0x024f, B:87:0x025f, B:89:0x0263, B:94:0x0271, B:92:0x026a, B:93:0x0270, B:81:0x0232, B:63:0x01a7, B:64:0x01ab, B:66:0x01b1, B:18:0x006d, B:26:0x008e, B:28:0x00a8, B:30:0x00ae, B:38:0x00cf, B:40:0x00d3, B:44:0x00dc, B:46:0x00e0, B:50:0x00ff, B:34:0x00b7, B:36:0x00bb, B:37:0x00c0, B:144:0x044a, B:145:0x044f, B:23:0x0079), top: B:155:0x0018, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0249  */
    /* JADX WARN: Code duplicated, block: B:86:0x024f A[Catch: Exception -> 0x0073, TryCatch #0 {Exception -> 0x0073, blocks: (B:9:0x0038, B:105:0x036e, B:107:0x0383, B:109:0x038b, B:111:0x0393, B:113:0x03c7, B:115:0x03cb, B:117:0x03cf, B:119:0x03d3, B:121:0x03dd, B:130:0x0400, B:134:0x0415, B:124:0x03e7, B:125:0x03eb, B:127:0x03f1, B:135:0x041e, B:139:0x0433, B:140:0x0437, B:141:0x0443, B:142:0x0444, B:143:0x0449, B:14:0x0059, B:98:0x02d1, B:100:0x032f, B:17:0x0065, B:54:0x011e, B:56:0x017b, B:58:0x0187, B:60:0x019d, B:71:0x01dd, B:72:0x01e9, B:75:0x020a, B:77:0x0210, B:79:0x0218, B:84:0x024b, B:86:0x024f, B:87:0x025f, B:89:0x0263, B:94:0x0271, B:92:0x026a, B:93:0x0270, B:81:0x0232, B:63:0x01a7, B:64:0x01ab, B:66:0x01b1, B:18:0x006d, B:26:0x008e, B:28:0x00a8, B:30:0x00ae, B:38:0x00cf, B:40:0x00d3, B:44:0x00dc, B:46:0x00e0, B:50:0x00ff, B:34:0x00b7, B:36:0x00bb, B:37:0x00c0, B:144:0x044a, B:145:0x044f, B:23:0x0079), top: B:155:0x0018, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:97:0x02ca  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objAcquire;
        ModePreferences modePreferences;
        Object objPreflight$default;
        GrblReadGateway grblReadGateway;
        MachineFrame machineFrame;
        long controllerGeneration;
        MotionController.WritingOrigin writingOrigin;
        boolean zContains;
        WritingProfile writingProfile;
        Pair pair;
        Pair pairM451to;
        ManualMotionSession manualMotionSession;
        MotionController.WritingOrigin writingOrigin2;
        Object objWithContext;
        long j;
        MachineFrame machineFrame2;
        Pair pair2;
        MotionController.WritingOrigin writingOrigin3;
        MotionPlan motionPlan;
        Pair pair3;
        MotionController.WritingOrigin writingOrigin4;
        MachineFrame machineFrame3;
        long j2;
        String str;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = coroutineScope;
                this.label = 1;
                objAcquire = this.this$0.endpoint.acquire(this);
                if (objAcquire == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objAcquire = obj;
            } else {
                if (i == 2) {
                    GrblReadGateway grblReadGateway2 = (GrblReadGateway) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    grblReadGateway = grblReadGateway2;
                    objPreflight$default = obj;
                    machineFrame = (MachineFrame) objPreflight$default;
                    this.this$0.recordWritingTiming("读取初始状态完成");
                    controllerGeneration = grblReadGateway.getControllerGeneration();
                    Map map = this.this$0.diagnosticContext;
                    Intrinsics.checkNotNullExpressionValue(map, "access$getDiagnosticContext$p(...)");
                    map.put("机器坐标", "机器=" + machineFrame.getMachine() + "，工作=" + machineFrame.getWork() + "，偏移=" + machineFrame.getOffset() + "，单位mm");
                    writingOrigin = this.this$0.writingOrigin;
                    if (writingOrigin == null || !Intrinsics.areEqual(writingOrigin.getConnection(), this.$connection)) {
                        writingOrigin = null;
                        break;
                    }
                    List<Pair> listZip = CollectionsKt.zip(writingOrigin.getOffset(), machineFrame.getOffset());
                    if (!(listZip instanceof Collection) || !listZip.isEmpty()) {
                        for (Pair pair4 : listZip) {
                            if (Math.abs(((Number) pair4.component1()).doubleValue() - ((Number) pair4.component2()).doubleValue()) > 0.005d) {
                                writingOrigin = null;
                                break;
                            }
                        }
                    }
                    if (writingOrigin == null) {
                        this.this$0.writingOrigin = null;
                        this.this$0.startNextAtCurrentPosition = false;
                    }
                    zContains = CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.WRITING, MotionRequest.Kind.TRIAL_WRITING}).contains(this.$request.getKind());
                    writingProfile = this.$profile;
                    if (writingProfile != null || !zContains || (writingProfile.getReturnHome() && !this.this$0.startNextAtCurrentPosition)) {
                        if (writingOrigin != null) {
                            pairM451to = TuplesKt.m451to(Boxing.boxDouble(writingOrigin.getX()), Boxing.boxDouble(writingOrigin.getY()));
                        } else {
                            pair = null;
                        }
                        if (this.$profile != null) {
                            this.this$0.setManualSession(null);
                            this.this$0.setConfiguredSafety(null);
                            this.this$0.resetStages();
                        }
                        manualMotionSession = this.$manual;
                        if (manualMotionSession != null) {
                            try {
                                manualMotionSession.checkFrame(machineFrame, this.$connection);
                            } catch (IllegalArgumentException e) {
                                this.this$0.setManualSession(null);
                                throw e;
                            }
                        }
                        writingOrigin2 = writingOrigin;
                        this.L$0 = coroutineScope;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(machineFrame);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(writingOrigin2);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                        this.J$0 = controllerGeneration;
                        this.Z$0 = zContains;
                        this.label = 3;
                        objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new MotionController$prepare$1$plan$1(this.$manual, this.$request, machineFrame, this.$connection, this.$profile, pair, this.$configured, this.this$0, null), this);
                        if (objWithContext != coroutine_suspended) {
                            j = controllerGeneration;
                            machineFrame2 = machineFrame;
                            pair2 = pair;
                            writingOrigin3 = writingOrigin2;
                            motionPlan = (MotionPlan) objWithContext;
                            Map map2 = this.this$0.diagnosticContext;
                            Intrinsics.checkNotNullExpressionValue(map2, "access$getDiagnosticContext$p(...)");
                            pair3 = pair2;
                            writingOrigin4 = writingOrigin3;
                            machineFrame3 = machineFrame2;
                            map2.put("任务", "id=" + motionPlan.getId() + "，" + motionPlan.getLines().size() + "条指令，预期结束XYZ=" + motionPlan.getFinalWork());
                            this.this$0.recordWritingTiming("生成书写指令完成");
                            if (motionPlan.isDirectControl()) {
                                CoroutineScopeKt.ensureActive(coroutineScope);
                                if (!Intrinsics.areEqual(this.this$0.endpoint.getConnectionKey(), this.$connection)) {
                                }
                                throw new IllegalStateException("Check failed.");
                            }
                            this.L$0 = coroutineScope;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(machineFrame3);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(writingOrigin4);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(pair3);
                            this.L$5 = motionPlan;
                            this.J$0 = j;
                            this.Z$0 = zContains;
                            this.label = 4;
                            if (BuildersKt.withContext(Dispatchers.getIO(), new C21681(this.this$0, motionPlan, null), this) != coroutine_suspended) {
                                j2 = j;
                            }
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    }
                    pairM451to = TuplesKt.m451to(machineFrame.getWork().get(0), machineFrame.getWork().get(1));
                    pair = pairM451to;
                    if (this.$profile != null) {
                        this.this$0.setManualSession(null);
                        this.this$0.setConfiguredSafety(null);
                        this.this$0.resetStages();
                    }
                    manualMotionSession = this.$manual;
                    if (manualMotionSession != null) {
                        manualMotionSession.checkFrame(machineFrame, this.$connection);
                    }
                    writingOrigin2 = writingOrigin;
                    this.L$0 = coroutineScope;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(machineFrame);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(writingOrigin2);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                    this.J$0 = controllerGeneration;
                    this.Z$0 = zContains;
                    this.label = 3;
                    objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new MotionController$prepare$1$plan$1(this.$manual, this.$request, machineFrame, this.$connection, this.$profile, pair, this.$configured, this.this$0, null), this);
                    if (objWithContext != coroutine_suspended) {
                        j = controllerGeneration;
                        machineFrame2 = machineFrame;
                        pair2 = pair;
                        writingOrigin3 = writingOrigin2;
                        motionPlan = (MotionPlan) objWithContext;
                        Map map3 = this.this$0.diagnosticContext;
                        Intrinsics.checkNotNullExpressionValue(map3, "access$getDiagnosticContext$p(...)");
                        pair3 = pair2;
                        writingOrigin4 = writingOrigin3;
                        machineFrame3 = machineFrame2;
                        map3.put("任务", "id=" + motionPlan.getId() + "，" + motionPlan.getLines().size() + "条指令，预期结束XYZ=" + motionPlan.getFinalWork());
                        this.this$0.recordWritingTiming("生成书写指令完成");
                        if (motionPlan.isDirectControl()) {
                            CoroutineScopeKt.ensureActive(coroutineScope);
                            if (!Intrinsics.areEqual(this.this$0.endpoint.getConnectionKey(), this.$connection)) {
                            }
                            throw new IllegalStateException("Check failed.");
                        }
                        this.L$0 = coroutineScope;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(machineFrame3);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(writingOrigin4);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(pair3);
                        this.L$5 = motionPlan;
                        this.J$0 = j;
                        this.Z$0 = zContains;
                        this.label = 4;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new C21681(this.this$0, motionPlan, null), this) != coroutine_suspended) {
                            j2 = j;
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    boolean z = this.Z$0;
                    j = this.J$0;
                    pair2 = (Pair) this.L$4;
                    writingOrigin3 = (MotionController.WritingOrigin) this.L$3;
                    machineFrame2 = (MachineFrame) this.L$2;
                    grblReadGateway = (GrblReadGateway) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    zContains = z;
                    objWithContext = obj;
                    motionPlan = (MotionPlan) objWithContext;
                    Map map4 = this.this$0.diagnosticContext;
                    Intrinsics.checkNotNullExpressionValue(map4, "access$getDiagnosticContext$p(...)");
                    pair3 = pair2;
                    writingOrigin4 = writingOrigin3;
                    machineFrame3 = machineFrame2;
                    map4.put("任务", "id=" + motionPlan.getId() + "，" + motionPlan.getLines().size() + "条指令，预期结束XYZ=" + motionPlan.getFinalWork());
                    this.this$0.recordWritingTiming("生成书写指令完成");
                    if (motionPlan.isDirectControl()) {
                        this.L$0 = coroutineScope;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(machineFrame3);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(writingOrigin4);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(pair3);
                        this.L$5 = motionPlan;
                        this.J$0 = j;
                        this.Z$0 = zContains;
                        this.label = 4;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new C21681(this.this$0, motionPlan, null), this) != coroutine_suspended) {
                            j2 = j;
                        }
                        return coroutine_suspended;
                    }
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    if (!Intrinsics.areEqual(this.this$0.endpoint.getConnectionKey(), this.$connection) && !this.this$0.invalidated) {
                        if (this.this$0.coordinatesUnchanged(motionPlan)) {
                            this.this$0.candidate = motionPlan;
                            this.this$0.preparedControllerGeneration = j;
                            this.this$0.setTotal(motionPlan.getLines().size());
                            this.this$0.setPhase(MotionController.Phase.READY);
                            this.this$0.recordWritingTiming("完整任务保存完成");
                            if (motionPlan.getSafety().getMode().getLaser() || this.$coordinateMotion || (this.$manual == null && this.$profile == null)) {
                                this.this$0.setConfirmation(true);
                                MotionController motionController = this.this$0;
                                if (motionPlan.getIsTrialWrite()) {
                                    str = "固定内容试写任务已保存，请现场确认笔位、纸张和安全范围";
                                } else {
                                    str = "任务已保存，请现场确认笔位、纸张和安全范围；确认后申请许可并开始真实运动";
                                }
                                motionController.setMessage(str);
                            } else {
                                List<PenColorStop> colorStops = motionPlan.getColorStops();
                                if (!(colorStops instanceof Collection) || !colorStops.isEmpty()) {
                                    Iterator<T> it = colorStops.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (((PenColorStop) it.next()).getColor() != NotePenColor.Black) {
                                                this.this$0.setConfirmation(true);
                                                MotionController motionController2 = this.this$0;
                                                if (motionPlan.getIsTrialWrite()) {
                                                    str = "固定内容试写任务已保存，请现场确认笔位、纸张和安全范围";
                                                } else {
                                                    str = "任务已保存，请现场确认笔位、纸张和安全范围；确认后申请许可并开始真实运动";
                                                }
                                                motionController2.setMessage(str);
                                            }
                                        }
                                    }
                                }
                                this.this$0.setConfirmation(false);
                                this.this$0.setMessage(motionPlan.isLocalControl() ? "动作已保存，正在本机校验…" : "动作已保存，正在申请本次授权…");
                                this.this$0.startPrepared(motionPlan);
                            }
                        } else {
                            throw new IllegalStateException("坐标设置已改变，请重新准备任务".toString());
                        }
                    } else {
                        throw new IllegalStateException("Check failed.");
                    }
                    return Unit.INSTANCE;
                }
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j2 = this.J$0;
                motionPlan = (MotionPlan) this.L$5;
                ResultKt.throwOnFailure(obj);
            }
            j = j2;
            CoroutineScopeKt.ensureActive(coroutineScope);
            if (!Intrinsics.areEqual(this.this$0.endpoint.getConnectionKey(), this.$connection)) {
            }
            throw new IllegalStateException("Check failed.");
            GrblReadGateway grblReadGateway3 = (GrblReadGateway) objAcquire;
            this.this$0.reader = grblReadGateway3;
            if (!Intrinsics.areEqual(this.this$0.endpoint.getConnectionKey(), this.$connection)) {
                throw new IllegalStateException("Check failed.");
            }
            MotionController motionController3 = this.this$0;
            WritingProfile writingProfile2 = this.$profile;
            if (writingProfile2 == null || (mode = writingProfile2.getMode()) == null) {
                MachineSafety machineSafety = this.$configured;
                if (machineSafety != null) {
                    ModePreferences mode = machineSafety.getMode();
                    modePreferences = mode;
                } else {
                    modePreferences = new ModePreferences(false, 0, 0, 7, null);
                }
            } else {
                modePreferences = mode;
            }
            boolean z2 = this.$localControl && this.$profile != null;
            boolean z3 = this.$profile != null && CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.WRITING, MotionRequest.Kind.TRIAL_WRITING}).contains(this.$request.getKind());
            this.L$0 = coroutineScope;
            this.L$1 = grblReadGateway3;
            this.label = 2;
            objPreflight$default = MotionController.preflight$default(motionController3, grblReadGateway3, modePreferences, true, false, null, z2, z3, null, this, 152, null);
            if (objPreflight$default != coroutine_suspended) {
                grblReadGateway = grblReadGateway3;
                machineFrame = (MachineFrame) objPreflight$default;
                this.this$0.recordWritingTiming("读取初始状态完成");
                controllerGeneration = grblReadGateway.getControllerGeneration();
                Map map5 = this.this$0.diagnosticContext;
                Intrinsics.checkNotNullExpressionValue(map5, "access$getDiagnosticContext$p(...)");
                map5.put("机器坐标", "机器=" + machineFrame.getMachine() + "，工作=" + machineFrame.getWork() + "，偏移=" + machineFrame.getOffset() + "，单位mm");
                writingOrigin = this.this$0.writingOrigin;
                if (writingOrigin == null) {
                    writingOrigin = null;
                    break;
                }
                writingOrigin = null;
                break;
                if (writingOrigin == null) {
                    this.this$0.writingOrigin = null;
                    this.this$0.startNextAtCurrentPosition = false;
                }
                zContains = CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.WRITING, MotionRequest.Kind.TRIAL_WRITING}).contains(this.$request.getKind());
                writingProfile = this.$profile;
                if (writingProfile != null) {
                    if (writingOrigin != null) {
                        pairM451to = TuplesKt.m451to(Boxing.boxDouble(writingOrigin.getX()), Boxing.boxDouble(writingOrigin.getY()));
                        pair = pairM451to;
                    } else {
                        pair = null;
                    }
                } else if (writingOrigin != null) {
                    pairM451to = TuplesKt.m451to(Boxing.boxDouble(writingOrigin.getX()), Boxing.boxDouble(writingOrigin.getY()));
                    pair = pairM451to;
                } else {
                    pair = null;
                }
                if (this.$profile != null) {
                    this.this$0.setManualSession(null);
                    this.this$0.setConfiguredSafety(null);
                    this.this$0.resetStages();
                }
                manualMotionSession = this.$manual;
                if (manualMotionSession != null) {
                    manualMotionSession.checkFrame(machineFrame, this.$connection);
                }
                writingOrigin2 = writingOrigin;
                this.L$0 = coroutineScope;
                this.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway);
                this.L$2 = SpillingKt.nullOutSpilledVariable(machineFrame);
                this.L$3 = SpillingKt.nullOutSpilledVariable(writingOrigin2);
                this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                this.J$0 = controllerGeneration;
                this.Z$0 = zContains;
                this.label = 3;
                objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new MotionController$prepare$1$plan$1(this.$manual, this.$request, machineFrame, this.$connection, this.$profile, pair, this.$configured, this.this$0, null), this);
                if (objWithContext != coroutine_suspended) {
                    j = controllerGeneration;
                    machineFrame2 = machineFrame;
                    pair2 = pair;
                    writingOrigin3 = writingOrigin2;
                    motionPlan = (MotionPlan) objWithContext;
                    Map map6 = this.this$0.diagnosticContext;
                    Intrinsics.checkNotNullExpressionValue(map6, "access$getDiagnosticContext$p(...)");
                    pair3 = pair2;
                    writingOrigin4 = writingOrigin3;
                    machineFrame3 = machineFrame2;
                    map6.put("任务", "id=" + motionPlan.getId() + "，" + motionPlan.getLines().size() + "条指令，预期结束XYZ=" + motionPlan.getFinalWork());
                    this.this$0.recordWritingTiming("生成书写指令完成");
                    if (motionPlan.isDirectControl()) {
                        CoroutineScopeKt.ensureActive(coroutineScope);
                        if (!Intrinsics.areEqual(this.this$0.endpoint.getConnectionKey(), this.$connection)) {
                        }
                        throw new IllegalStateException("Check failed.");
                    }
                    this.L$0 = coroutineScope;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(machineFrame3);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(writingOrigin4);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(pair3);
                    this.L$5 = motionPlan;
                    this.J$0 = j;
                    this.Z$0 = zContains;
                    this.label = 4;
                    if (BuildersKt.withContext(Dispatchers.getIO(), new C21681(this.this$0, motionPlan, null), this) != coroutine_suspended) {
                        j2 = j;
                        j = j2;
                        CoroutineScopeKt.ensureActive(coroutineScope);
                        if (!Intrinsics.areEqual(this.this$0.endpoint.getConnectionKey(), this.$connection)) {
                        }
                        throw new IllegalStateException("Check failed.");
                    }
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        } catch (Exception e2) {
            if (!(e2 instanceof CancellationException)) {
                MotionController motionController4 = this.this$0;
                String message = e2.getMessage();
                if (message == null) {
                    message = "任务准备失败";
                }
                motionController4.failBeforeSend(message, e2 instanceof IOException);
            } else {
                throw e2;
            }
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$prepare$1$1 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$prepare$1$1", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C21681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionPlan $plan;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21681(MotionController motionController, MotionPlan motionPlan, Continuation<? super C21681> continuation) {
            super(2, continuation);
            this.this$0 = motionController;
            this.$plan = motionPlan;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C21681(this.this$0, this.$plan, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21681) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.store.prepare(this.$plan);
            return Unit.INSTANCE;
        }
    }
}
