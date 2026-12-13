package com.example.xie.workbench.machine;

import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.pqc.crypto.crystals.dilithium.DilithiumEngine;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$prepare$1", m455f = "MotionController.kt", m456i = {0, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3}, m457l = {296, 298, 311, DilithiumEngine.DilithiumPolyT1PackedBytes}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", PDPageLabelRange.STYLE_ROMAN_LOWER, "$this$launch", PDPageLabelRange.STYLE_ROMAN_LOWER, "frame", "previousOrigin", "origin", "controllerGeneration", "writing", "$this$launch", PDPageLabelRange.STYLE_ROMAN_LOWER, "frame", "previousOrigin", "origin", "plan", "controllerGeneration", "writing"}, m460s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "Z$0"})
/* loaded from: classes2.dex */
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

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0216, code lost:
    
        if (r8 != false) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0232 A[Catch: Exception -> 0x0073, TryCatch #0 {Exception -> 0x0073, blocks: (B:9:0x0038, B:11:0x036e, B:13:0x0383, B:15:0x038b, B:17:0x0393, B:19:0x03c7, B:21:0x03cb, B:23:0x03cf, B:25:0x03d3, B:27:0x03dd, B:30:0x0400, B:33:0x0415, B:38:0x03e7, B:39:0x03eb, B:41:0x03f1, B:46:0x041e, B:49:0x0433, B:51:0x0437, B:52:0x0443, B:53:0x0444, B:54:0x0449, B:58:0x0059, B:60:0x02d1, B:62:0x032f, B:67:0x0065, B:68:0x011e, B:70:0x017b, B:72:0x0187, B:74:0x019d, B:78:0x01dd, B:79:0x01e9, B:82:0x020a, B:84:0x0210, B:86:0x0218, B:88:0x024b, B:90:0x024f, B:91:0x025f, B:98:0x0263, B:93:0x0271, B:101:0x026a, B:102:0x0270, B:104:0x0232, B:106:0x01a7, B:107:0x01ab, B:109:0x01b1, B:115:0x006d, B:117:0x008e, B:119:0x00a8, B:121:0x00ae, B:125:0x00cf, B:127:0x00d3, B:130:0x00dc, B:132:0x00e0, B:135:0x00ff, B:141:0x00b7, B:143:0x00bb, B:144:0x00c0, B:145:0x044a, B:146:0x044f, B:148:0x0079), top: B:2:0x0018, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b1 A[Catch: Exception -> 0x0073, TryCatch #0 {Exception -> 0x0073, blocks: (B:9:0x0038, B:11:0x036e, B:13:0x0383, B:15:0x038b, B:17:0x0393, B:19:0x03c7, B:21:0x03cb, B:23:0x03cf, B:25:0x03d3, B:27:0x03dd, B:30:0x0400, B:33:0x0415, B:38:0x03e7, B:39:0x03eb, B:41:0x03f1, B:46:0x041e, B:49:0x0433, B:51:0x0437, B:52:0x0443, B:53:0x0444, B:54:0x0449, B:58:0x0059, B:60:0x02d1, B:62:0x032f, B:67:0x0065, B:68:0x011e, B:70:0x017b, B:72:0x0187, B:74:0x019d, B:78:0x01dd, B:79:0x01e9, B:82:0x020a, B:84:0x0210, B:86:0x0218, B:88:0x024b, B:90:0x024f, B:91:0x025f, B:98:0x0263, B:93:0x0271, B:101:0x026a, B:102:0x0270, B:104:0x0232, B:106:0x01a7, B:107:0x01ab, B:109:0x01b1, B:115:0x006d, B:117:0x008e, B:119:0x00a8, B:121:0x00ae, B:125:0x00cf, B:127:0x00d3, B:130:0x00dc, B:132:0x00e0, B:135:0x00ff, B:141:0x00b7, B:143:0x00bb, B:144:0x00c0, B:145:0x044a, B:146:0x044f, B:148:0x0079), top: B:2:0x0018, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00d3 A[Catch: Exception -> 0x0073, TryCatch #0 {Exception -> 0x0073, blocks: (B:9:0x0038, B:11:0x036e, B:13:0x0383, B:15:0x038b, B:17:0x0393, B:19:0x03c7, B:21:0x03cb, B:23:0x03cf, B:25:0x03d3, B:27:0x03dd, B:30:0x0400, B:33:0x0415, B:38:0x03e7, B:39:0x03eb, B:41:0x03f1, B:46:0x041e, B:49:0x0433, B:51:0x0437, B:52:0x0443, B:53:0x0444, B:54:0x0449, B:58:0x0059, B:60:0x02d1, B:62:0x032f, B:67:0x0065, B:68:0x011e, B:70:0x017b, B:72:0x0187, B:74:0x019d, B:78:0x01dd, B:79:0x01e9, B:82:0x020a, B:84:0x0210, B:86:0x0218, B:88:0x024b, B:90:0x024f, B:91:0x025f, B:98:0x0263, B:93:0x0271, B:101:0x026a, B:102:0x0270, B:104:0x0232, B:106:0x01a7, B:107:0x01ab, B:109:0x01b1, B:115:0x006d, B:117:0x008e, B:119:0x00a8, B:121:0x00ae, B:125:0x00cf, B:127:0x00d3, B:130:0x00dc, B:132:0x00e0, B:135:0x00ff, B:141:0x00b7, B:143:0x00bb, B:144:0x00c0, B:145:0x044a, B:146:0x044f, B:148:0x0079), top: B:2:0x0018, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00e0 A[Catch: Exception -> 0x0073, TryCatch #0 {Exception -> 0x0073, blocks: (B:9:0x0038, B:11:0x036e, B:13:0x0383, B:15:0x038b, B:17:0x0393, B:19:0x03c7, B:21:0x03cb, B:23:0x03cf, B:25:0x03d3, B:27:0x03dd, B:30:0x0400, B:33:0x0415, B:38:0x03e7, B:39:0x03eb, B:41:0x03f1, B:46:0x041e, B:49:0x0433, B:51:0x0437, B:52:0x0443, B:53:0x0444, B:54:0x0449, B:58:0x0059, B:60:0x02d1, B:62:0x032f, B:67:0x0065, B:68:0x011e, B:70:0x017b, B:72:0x0187, B:74:0x019d, B:78:0x01dd, B:79:0x01e9, B:82:0x020a, B:84:0x0210, B:86:0x0218, B:88:0x024b, B:90:0x024f, B:91:0x025f, B:98:0x0263, B:93:0x0271, B:101:0x026a, B:102:0x0270, B:104:0x0232, B:106:0x01a7, B:107:0x01ab, B:109:0x01b1, B:115:0x006d, B:117:0x008e, B:119:0x00a8, B:121:0x00ae, B:125:0x00cf, B:127:0x00d3, B:130:0x00dc, B:132:0x00e0, B:135:0x00ff, B:141:0x00b7, B:143:0x00bb, B:144:0x00c0, B:145:0x044a, B:146:0x044f, B:148:0x0079), top: B:2:0x0018, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0383 A[Catch: Exception -> 0x0073, TryCatch #0 {Exception -> 0x0073, blocks: (B:9:0x0038, B:11:0x036e, B:13:0x0383, B:15:0x038b, B:17:0x0393, B:19:0x03c7, B:21:0x03cb, B:23:0x03cf, B:25:0x03d3, B:27:0x03dd, B:30:0x0400, B:33:0x0415, B:38:0x03e7, B:39:0x03eb, B:41:0x03f1, B:46:0x041e, B:49:0x0433, B:51:0x0437, B:52:0x0443, B:53:0x0444, B:54:0x0449, B:58:0x0059, B:60:0x02d1, B:62:0x032f, B:67:0x0065, B:68:0x011e, B:70:0x017b, B:72:0x0187, B:74:0x019d, B:78:0x01dd, B:79:0x01e9, B:82:0x020a, B:84:0x0210, B:86:0x0218, B:88:0x024b, B:90:0x024f, B:91:0x025f, B:98:0x0263, B:93:0x0271, B:101:0x026a, B:102:0x0270, B:104:0x0232, B:106:0x01a7, B:107:0x01ab, B:109:0x01b1, B:115:0x006d, B:117:0x008e, B:119:0x00a8, B:121:0x00ae, B:125:0x00cf, B:127:0x00d3, B:130:0x00dc, B:132:0x00e0, B:135:0x00ff, B:141:0x00b7, B:143:0x00bb, B:144:0x00c0, B:145:0x044a, B:146:0x044f, B:148:0x0079), top: B:2:0x0018, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x032f A[Catch: Exception -> 0x0073, TryCatch #0 {Exception -> 0x0073, blocks: (B:9:0x0038, B:11:0x036e, B:13:0x0383, B:15:0x038b, B:17:0x0393, B:19:0x03c7, B:21:0x03cb, B:23:0x03cf, B:25:0x03d3, B:27:0x03dd, B:30:0x0400, B:33:0x0415, B:38:0x03e7, B:39:0x03eb, B:41:0x03f1, B:46:0x041e, B:49:0x0433, B:51:0x0437, B:52:0x0443, B:53:0x0444, B:54:0x0449, B:58:0x0059, B:60:0x02d1, B:62:0x032f, B:67:0x0065, B:68:0x011e, B:70:0x017b, B:72:0x0187, B:74:0x019d, B:78:0x01dd, B:79:0x01e9, B:82:0x020a, B:84:0x0210, B:86:0x0218, B:88:0x024b, B:90:0x024f, B:91:0x025f, B:98:0x0263, B:93:0x0271, B:101:0x026a, B:102:0x0270, B:104:0x0232, B:106:0x01a7, B:107:0x01ab, B:109:0x01b1, B:115:0x006d, B:117:0x008e, B:119:0x00a8, B:121:0x00ae, B:125:0x00cf, B:127:0x00d3, B:130:0x00dc, B:132:0x00e0, B:135:0x00ff, B:141:0x00b7, B:143:0x00bb, B:144:0x00c0, B:145:0x044a, B:146:0x044f, B:148:0x0079), top: B:2:0x0018, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01dd A[Catch: Exception -> 0x0073, TryCatch #0 {Exception -> 0x0073, blocks: (B:9:0x0038, B:11:0x036e, B:13:0x0383, B:15:0x038b, B:17:0x0393, B:19:0x03c7, B:21:0x03cb, B:23:0x03cf, B:25:0x03d3, B:27:0x03dd, B:30:0x0400, B:33:0x0415, B:38:0x03e7, B:39:0x03eb, B:41:0x03f1, B:46:0x041e, B:49:0x0433, B:51:0x0437, B:52:0x0443, B:53:0x0444, B:54:0x0449, B:58:0x0059, B:60:0x02d1, B:62:0x032f, B:67:0x0065, B:68:0x011e, B:70:0x017b, B:72:0x0187, B:74:0x019d, B:78:0x01dd, B:79:0x01e9, B:82:0x020a, B:84:0x0210, B:86:0x0218, B:88:0x024b, B:90:0x024f, B:91:0x025f, B:98:0x0263, B:93:0x0271, B:101:0x026a, B:102:0x0270, B:104:0x0232, B:106:0x01a7, B:107:0x01ab, B:109:0x01b1, B:115:0x006d, B:117:0x008e, B:119:0x00a8, B:121:0x00ae, B:125:0x00cf, B:127:0x00d3, B:130:0x00dc, B:132:0x00e0, B:135:0x00ff, B:141:0x00b7, B:143:0x00bb, B:144:0x00c0, B:145:0x044a, B:146:0x044f, B:148:0x0079), top: B:2:0x0018, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0208 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0210 A[Catch: Exception -> 0x0073, TryCatch #0 {Exception -> 0x0073, blocks: (B:9:0x0038, B:11:0x036e, B:13:0x0383, B:15:0x038b, B:17:0x0393, B:19:0x03c7, B:21:0x03cb, B:23:0x03cf, B:25:0x03d3, B:27:0x03dd, B:30:0x0400, B:33:0x0415, B:38:0x03e7, B:39:0x03eb, B:41:0x03f1, B:46:0x041e, B:49:0x0433, B:51:0x0437, B:52:0x0443, B:53:0x0444, B:54:0x0449, B:58:0x0059, B:60:0x02d1, B:62:0x032f, B:67:0x0065, B:68:0x011e, B:70:0x017b, B:72:0x0187, B:74:0x019d, B:78:0x01dd, B:79:0x01e9, B:82:0x020a, B:84:0x0210, B:86:0x0218, B:88:0x024b, B:90:0x024f, B:91:0x025f, B:98:0x0263, B:93:0x0271, B:101:0x026a, B:102:0x0270, B:104:0x0232, B:106:0x01a7, B:107:0x01ab, B:109:0x01b1, B:115:0x006d, B:117:0x008e, B:119:0x00a8, B:121:0x00ae, B:125:0x00cf, B:127:0x00d3, B:130:0x00dc, B:132:0x00e0, B:135:0x00ff, B:141:0x00b7, B:143:0x00bb, B:144:0x00c0, B:145:0x044a, B:146:0x044f, B:148:0x0079), top: B:2:0x0018, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x024f A[Catch: Exception -> 0x0073, TryCatch #0 {Exception -> 0x0073, blocks: (B:9:0x0038, B:11:0x036e, B:13:0x0383, B:15:0x038b, B:17:0x0393, B:19:0x03c7, B:21:0x03cb, B:23:0x03cf, B:25:0x03d3, B:27:0x03dd, B:30:0x0400, B:33:0x0415, B:38:0x03e7, B:39:0x03eb, B:41:0x03f1, B:46:0x041e, B:49:0x0433, B:51:0x0437, B:52:0x0443, B:53:0x0444, B:54:0x0449, B:58:0x0059, B:60:0x02d1, B:62:0x032f, B:67:0x0065, B:68:0x011e, B:70:0x017b, B:72:0x0187, B:74:0x019d, B:78:0x01dd, B:79:0x01e9, B:82:0x020a, B:84:0x0210, B:86:0x0218, B:88:0x024b, B:90:0x024f, B:91:0x025f, B:98:0x0263, B:93:0x0271, B:101:0x026a, B:102:0x0270, B:104:0x0232, B:106:0x01a7, B:107:0x01ab, B:109:0x01b1, B:115:0x006d, B:117:0x008e, B:119:0x00a8, B:121:0x00ae, B:125:0x00cf, B:127:0x00d3, B:130:0x00dc, B:132:0x00e0, B:135:0x00ff, B:141:0x00b7, B:143:0x00bb, B:144:0x00c0, B:145:0x044a, B:146:0x044f, B:148:0x0079), top: B:2:0x0018, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0263 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r36) {
        /*
            Method dump skipped, instructions count: 1128
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController$prepare$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$prepare$1$1", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.machine.MotionController$prepare$1$1 */
    static final class C13911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionPlan $plan;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13911(MotionController motionController, MotionPlan motionPlan, Continuation<? super C13911> continuation) {
            super(2, continuation);
            this.this$0 = motionController;
            this.$plan = motionPlan;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13911(this.this$0, this.$plan, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13911) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MotionJobStore motionJobStore;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            motionJobStore = this.this$0.store;
            motionJobStore.prepare(this.$plan);
            return Unit.INSTANCE;
        }
    }
}
