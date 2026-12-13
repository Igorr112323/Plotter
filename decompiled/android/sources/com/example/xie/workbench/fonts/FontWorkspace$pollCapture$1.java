package com.example.xie.workbench.fonts;

import com.example.xie.workbench.FontManager;
import com.example.xie.workbench.auth.FontCloudClient;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.videoio.Videoio;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$pollCapture$1", m455f = "FontWorkspace.kt", m456i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7}, m457l = {567, 577, Videoio.CAP_PROP_XI_TEST_PATTERN_GENERATOR_SELECTOR, Videoio.CAP_PROP_XI_ROW_FPN_CORRECTION, 617, 624, 627, Imgcodecs.IMWRITE_JPEGXL_QUALITY}, m458m = "invokeSuspend", m459n = {"$this$launch", "cursor", "retryDelay", "stage", "finished", "$this$launch", "cursor", "retryDelay", "stage", "e", "finished", "$this$launch", "cursor", "retryDelay", "stage", "result", "resultStatus", "finished", "$this$launch", "cursor", "retryDelay", "stage", "result", "resultStatus", "finished", "$this$launch", "cursor", "retryDelay", "stage", "result", "resultStatus", "additions", "next", "finished", "completed", "$this$launch", "cursor", "retryDelay", "stage", "result", "resultStatus", "additions", "next", "font", "finished", "completed", "$this$launch", "cursor", "retryDelay", "stage", "result", "resultStatus", "additions", "next", "font", "finished", "completed", "$this$launch", "cursor", "retryDelay", "stage", "result", "resultStatus", "additions", "finished", "completed"}, m460s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1"})
/* loaded from: classes2.dex */
final class FontWorkspace$pollCapture$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $ai;
    final /* synthetic */ FontCloudClient $api;
    final /* synthetic */ char $char;
    final /* synthetic */ String $id;

    /* renamed from: $p */
    final /* synthetic */ GlyphProject f273$p;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    boolean Z$0;
    boolean Z$1;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$pollCapture$1(FontWorkspace fontWorkspace, String str, boolean z, GlyphProject glyphProject, FontCloudClient fontCloudClient, char c, Continuation<? super FontWorkspace$pollCapture$1> continuation) {
        super(2, continuation);
        this.this$0 = fontWorkspace;
        this.$id = str;
        this.$ai = z;
        this.f273$p = glyphProject;
        this.$api = fontCloudClient;
        this.$char = c;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FontWorkspace$pollCapture$1 fontWorkspace$pollCapture$1 = new FontWorkspace$pollCapture$1(this.this$0, this.$id, this.$ai, this.f273$p, this.$api, this.$char, continuation);
        fontWorkspace$pollCapture$1.L$0 = obj;
        return fontWorkspace$pollCapture$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FontWorkspace$pollCapture$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:(1:21)|22|23|24|25|26|27|28|29|30|31|(23:33|34|35|36|37|38|39|40|41|(3:343|344|(15:346|347|348|44|45|46|47|48|49|50|51|(1:299)(2:53|(4:55|56|57|(2:84|(12:129|130|(1:132)|133|134|(3:136|(1:274)(2:138|(1:140)(2:272|273))|141)(6:275|(1:277)|278|(3:281|(2:287|288)(1:285)|279)|290|291)|142|(5:144|(2:147|145)|148|149|(1:151))|152|(2:154|(2:167|168)(2:158|(2:165|166)))|250|(2:252|(1:254)(2:255|256))(9:257|(1:259)(1:271)|260|261|262|263|264|265|(6:267|11|12|13|14|(0))))(5:89|90|91|92|(5:94|95|96|97|(4:105|106|(1:108)|110)(3:99|100|(6:102|103|104|13|14|(0))))))(3:61|62|63))(2:294|295))|(1:112)|81|82))|43|44|45|46|47|48|49|50|51|(0)(0)|(0)|81|82)|373) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:33|(8:34|35|36|37|38|39|40|41)|(3:343|344|(15:346|347|348|44|45|46|47|48|49|50|51|(1:299)(2:53|(4:55|56|57|(2:84|(12:129|130|(1:132)|133|134|(3:136|(1:274)(2:138|(1:140)(2:272|273))|141)(6:275|(1:277)|278|(3:281|(2:287|288)(1:285)|279)|290|291)|142|(5:144|(2:147|145)|148|149|(1:151))|152|(2:154|(2:167|168)(2:158|(2:165|166)))|250|(2:252|(1:254)(2:255|256))(9:257|(1:259)(1:271)|260|261|262|263|264|265|(6:267|11|12|13|14|(0))))(5:89|90|91|92|(5:94|95|96|97|(4:105|106|(1:108)|110)(3:99|100|(6:102|103|104|13|14|(0))))))(3:61|62|63))(2:294|295))|(1:112)|81|82))|43|44|45|46|47|48|49|50|51|(0)(0)|(0)|81|82) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:(1:34)|35|36|37|38|40|41) */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0c41, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0, r54.$id) != false) goto L367;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x06ed, code lost:
    
        r6 = r54.this$0.captureFormula;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x06f3, code lost:
    
        if (r6 != false) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x06fd, code lost:
    
        if (r3.element < r54.this$0.getCaptureCount()) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x06ff, code lost:
    
        r5 = r54.this$0.captureFormula;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0705, code lost:
    
        if (r5 != false) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0707, code lost:
    
        r5 = r54.this$0.getProjects();
        r6 = r54.f273$p;
        r5 = r5.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0719, code lost:
    
        if (r5.hasNext() == false) goto L457;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x071b, code lost:
    
        r8 = r5.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x072e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.example.xie.workbench.fonts.GlyphProject) r8).getId(), r6.getId()) == false) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0937, code lost:
    
        r16 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0730, code lost:
    
        r8 = (com.example.xie.workbench.fonts.GlyphProject) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0735, code lost:
    
        r54.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r29);
        r54.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3);
        r54.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r24);
        r54.L$3 = "保存到本机";
        r54.L$4 = r0;
        r54.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r27);
        r54.L$6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0);
        r54.L$7 = r8;
        r54.Z$0 = r14;
        r54.Z$1 = r4;
        r54.label = 5;
        r6 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.example.xie.workbench.fonts.FontWorkspace$pollCapture$1$font$1(r8, null), r54);
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0775, code lost:
    
        if (r6 != r7) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0779, code lost:
    
        r14 = r3;
        r3 = r14 == true ? 1 : 0;
        r9 = r0;
        r2 = "保存到本机";
        r13 = r24;
        r5 = r0;
        r0 = r4;
        r4 = r8;
        r8 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0916, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.example.xie.workbench.fonts.FontWorkspace$pollCapture$1.C13217(r54.$api, r36, r37, r54.f273$p, r54.$id, null), r54) == r7) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0932, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0933, code lost:
    
        r4 = r0;
        r3 = "保存到本机";
        r14 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0942, code lost:
    
        throw new java.util.NoSuchElementException("Collection contains no element matching the predicate.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0943, code lost:
    
        r2 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0a99, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0a9a, code lost:
    
        r36 = r2;
        r10 = r6;
        r6 = r22;
        r12 = r28;
        r11 = r29;
        r28 = r4;
        r22 = r5;
        r5 = r24;
        r53 = r23;
        r23 = r3;
        r8 = r13;
        r13 = r53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0af0, code lost:
    
        r14 = r55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0b30, code lost:
    
        r2 = r23;
        r30 = r26;
        r23 = r13;
        r13 = r8;
        r14 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0b7e, code lost:
    
        r8 = r54.this$0.getCaptureId();
        r14 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x0b8a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r8, r54.$id) != false) goto L335;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x0b90, code lost:
    
        if (kotlinx.coroutines.CoroutineScopeKt.isActive(r10) == false) goto L337;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x0b92, code lost:
    
        r14 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x0b94, code lost:
    
        r9 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x0ba0, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r54.this$0.getError(), r9) == false) goto L340;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0ba2, code lost:
    
        com.example.xie.workbench.fonts.FontWorkspace.captureProblem$default(r54.this$0, r30, r0, null, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x0bb3, code lost:
    
        r8 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x0bb8, code lost:
    
        r54.this$0.setError(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x0bbf, code lost:
    
        if (r54.$ai != false) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x0bc1, code lost:
    
        r3 = r54.this$0;
        r3.setStatus(r3.getAiCaptureStatus());
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x0bca, code lost:
    
        r24 = r5;
        r54.L$0 = r10;
        r54.L$1 = r2;
        r54.L$2 = r13;
        r54.L$3 = r8;
        r54.L$4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0);
        r17 = r2;
        r54.L$5 = null;
        r54.L$6 = null;
        r54.I$0 = r14 == true ? 1 : 0;
        r2 = 2;
        r54.label = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0bef, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(r13.element, r54) != r7) goto L349;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x0bf2, code lost:
    
        r27 = r14 == true ? 1 : 0;
        r14 = r8;
        r8 = r27;
        r27 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0bb6, code lost:
    
        r8 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0c25, code lost:
    
        r8 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x0c27, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x0ab4, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x0ab5, code lost:
    
        r36 = r2;
        r10 = r6;
        r8 = r13;
        r6 = r22;
        r13 = r23;
        r12 = r28;
        r11 = r29;
        r23 = r3;
        r28 = r4;
        r22 = r5;
        r5 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x0ad7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x0ad8, code lost:
    
        r36 = r2;
        r28 = r4;
        r26 = r8;
        r12 = r11;
        r8 = r13;
        r17 = r14;
        r13 = r23;
        r23 = r3;
        r11 = r10;
        r10 = r6;
        r6 = r22;
        r22 = r5;
        r5 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x0af3, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0af4, code lost:
    
        r36 = r2;
        r28 = r4;
        r26 = r8;
        r12 = r11;
        r8 = r13;
        r14 = r14 == true ? 1 : 0;
        r13 = r23;
        r23 = r3;
        r11 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x0b29, code lost:
    
        r10 = r6;
        r6 = r22;
        r22 = r5;
        r5 = r24;
        r14 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x0b38, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x0b39, code lost:
    
        r36 = r2;
        r28 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x0b4b, code lost:
    
        r25 = r12;
        r12 = r11;
        r11 = r10;
        r10 = r6;
        r6 = r22;
        r22 = r5;
        r5 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x0b75, code lost:
    
        r14 = r8;
        r30 = r25;
        r2 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x0b3e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x0b3f, code lost:
    
        r36 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x0b47, code lost:
    
        r28 = r4;
        r27 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0b42, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0b43, code lost:
    
        r36 = r2;
        r23 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0ca7, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0, r54.$id) != false) goto L367;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0c43, code lost:
    
        r54.this$0.setCaptureId(null);
        r54.this$0.setCaptureUrl(null);
        r54.this$0.captureClient = null;
        r54.this$0.setCapturePaused(false);
        r54.this$0.captureJob = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x01ba: MOVE (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r22 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:441:0x01ba */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x01c1: MOVE (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r22 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:443:0x01bf */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0c35  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0cb0  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x022f A[Catch: all -> 0x0c5f, Exception -> 0x0c62, TRY_LEAVE, TryCatch #27 {Exception -> 0x0c62, blocks: (B:14:0x0229, B:16:0x022f), top: B:13:0x0229 }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x08b6 A[Catch: Exception -> 0x091a, all -> 0x0925, TRY_LEAVE, TryCatch #6 {all -> 0x0925, blocks: (B:189:0x0785, B:192:0x0791, B:193:0x07a8, B:195:0x07ae, B:197:0x07c6, B:199:0x07f3, B:202:0x07fb, B:204:0x080b, B:205:0x083f, B:209:0x0852, B:214:0x08b2, B:216:0x08b6), top: B:188:0x0785 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x094d A[Catch: all -> 0x09a9, Exception -> 0x09ad, TryCatch #3 {Exception -> 0x09ad, blocks: (B:220:0x0945, B:222:0x094d, B:223:0x097d, B:225:0x0983, B:226:0x09a3, B:228:0x0988), top: B:219:0x0945 }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0983 A[Catch: all -> 0x09a9, Exception -> 0x09ad, TryCatch #3 {Exception -> 0x09ad, blocks: (B:220:0x0945, B:222:0x094d, B:223:0x097d, B:225:0x0983, B:226:0x09a3, B:228:0x0988), top: B:219:0x0945 }] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0988 A[Catch: all -> 0x09a9, Exception -> 0x09ad, TryCatch #3 {Exception -> 0x09ad, blocks: (B:220:0x0945, B:222:0x094d, B:223:0x097d, B:225:0x0983, B:226:0x09a3, B:228:0x0988), top: B:219:0x0945 }] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0a95  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0b7e A[Catch: all -> 0x006d, Exception -> 0x0c2a, TryCatch #7 {Exception -> 0x0c2a, blocks: (B:306:0x0b7a, B:308:0x0b7e, B:310:0x0b8c, B:313:0x0b94, B:315:0x0ba2), top: B:305:0x0b7a }] */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0c25  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x029d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x030f A[Catch: Exception -> 0x0ab2, all -> 0x0acc, TryCatch #16 {Exception -> 0x0ab2, blocks: (B:348:0x02ae, B:46:0x02f8, B:49:0x02fd, B:50:0x02ff, B:51:0x0301, B:53:0x030f, B:55:0x0321, B:294:0x0a88, B:295:0x0a94), top: B:347:0x02ae }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0c6d A[Catch: all -> 0x006d, TryCatch #14 {all -> 0x006d, blocks: (B:9:0x0053, B:57:0x034d, B:59:0x0353, B:68:0x0c69, B:70:0x0c6d, B:73:0x0c80, B:76:0x0c93, B:83:0x0cad, B:84:0x037b, B:86:0x0383, B:91:0x0390, B:130:0x04ba, B:132:0x04c2, B:133:0x04c8, B:136:0x04dd, B:138:0x04ea, B:140:0x04fa, B:142:0x05d6, B:144:0x05dc, B:145:0x05fb, B:147:0x0601, B:149:0x0655, B:151:0x065d, B:152:0x0663, B:154:0x0674, B:158:0x06b8, B:160:0x06c6, B:162:0x06ca, B:165:0x06d1, B:166:0x06dd, B:167:0x06de, B:168:0x06ea, B:170:0x06ed, B:172:0x06f5, B:174:0x06ff, B:176:0x0707, B:177:0x0715, B:179:0x071b, B:183:0x0730, B:185:0x0735, B:247:0x093b, B:248:0x0942, B:252:0x09bd, B:255:0x09cf, B:256:0x09e6, B:257:0x09e7, B:259:0x09ef, B:260:0x0a28, B:263:0x0a3c, B:265:0x0a40, B:271:0x09fd, B:272:0x0518, B:273:0x0521, B:274:0x0522, B:275:0x052e, B:277:0x0538, B:278:0x053d, B:279:0x0568, B:281:0x056e, B:283:0x058d, B:285:0x0598, B:287:0x05c7, B:288:0x05d0, B:306:0x0b7a, B:308:0x0b7e, B:310:0x0b8c, B:313:0x0b94, B:315:0x0ba2, B:318:0x0bb8, B:320:0x0bc1, B:321:0x0bca, B:335:0x0c27), top: B:8:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0cad A[Catch: all -> 0x006d, TRY_ENTER, TRY_LEAVE, TryCatch #14 {all -> 0x006d, blocks: (B:9:0x0053, B:57:0x034d, B:59:0x0353, B:68:0x0c69, B:70:0x0c6d, B:73:0x0c80, B:76:0x0c93, B:83:0x0cad, B:84:0x037b, B:86:0x0383, B:91:0x0390, B:130:0x04ba, B:132:0x04c2, B:133:0x04c8, B:136:0x04dd, B:138:0x04ea, B:140:0x04fa, B:142:0x05d6, B:144:0x05dc, B:145:0x05fb, B:147:0x0601, B:149:0x0655, B:151:0x065d, B:152:0x0663, B:154:0x0674, B:158:0x06b8, B:160:0x06c6, B:162:0x06ca, B:165:0x06d1, B:166:0x06dd, B:167:0x06de, B:168:0x06ea, B:170:0x06ed, B:172:0x06f5, B:174:0x06ff, B:176:0x0707, B:177:0x0715, B:179:0x071b, B:183:0x0730, B:185:0x0735, B:247:0x093b, B:248:0x0942, B:252:0x09bd, B:255:0x09cf, B:256:0x09e6, B:257:0x09e7, B:259:0x09ef, B:260:0x0a28, B:263:0x0a3c, B:265:0x0a40, B:271:0x09fd, B:272:0x0518, B:273:0x0521, B:274:0x0522, B:275:0x052e, B:277:0x0538, B:278:0x053d, B:279:0x0568, B:281:0x056e, B:283:0x058d, B:285:0x0598, B:287:0x05c7, B:288:0x05d0, B:306:0x0b7a, B:308:0x0b7e, B:310:0x0b8c, B:313:0x0b94, B:315:0x0ba2, B:318:0x0bb8, B:320:0x0bc1, B:321:0x0bca, B:335:0x0c27), top: B:8:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x042c  */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v41 */
    /* JADX WARN: Type inference failed for: r14v42 */
    /* JADX WARN: Type inference failed for: r14v43 */
    /* JADX WARN: Type inference failed for: r14v44 */
    /* JADX WARN: Type inference failed for: r14v46 */
    /* JADX WARN: Type inference failed for: r14v48 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v50 */
    /* JADX WARN: Type inference failed for: r14v55, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v59 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v61 */
    /* JADX WARN: Type inference failed for: r14v65 */
    /* JADX WARN: Type inference failed for: r14v68, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v80 */
    /* JADX WARN: Type inference failed for: r14v81 */
    /* JADX WARN: Type inference failed for: r14v82 */
    /* JADX WARN: Type inference failed for: r14v83 */
    /* JADX WARN: Type inference failed for: r14v84 */
    /* JADX WARN: Type inference failed for: r14v85 */
    /* JADX WARN: Type inference failed for: r9v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v80 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x048d -> B:13:0x0229). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:261:0x0a64 -> B:11:0x006a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:317:0x0c09 -> B:13:0x0229). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r55) {
        /*
            Method dump skipped, instructions count: 3312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace$pollCapture$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$pollCapture$1$6", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.fonts.FontWorkspace$pollCapture$1$6 */
    static final class C13206 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FontCloudClient $api;
        final /* synthetic */ String $id;
        int label;
        final /* synthetic */ FontWorkspace this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13206(FontCloudClient fontCloudClient, String str, FontWorkspace fontWorkspace, Continuation<? super C13206> continuation) {
            super(2, continuation);
            this.$api = fontCloudClient;
            this.$id = str;
            this.this$0 = fontWorkspace;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13206(this.$api, this.$id, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13206) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$api.batchSynced(this.$id, this.this$0.getCaptureCount());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$pollCapture$1$7", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.fonts.FontWorkspace$pollCapture$1$7 */
    static final class C13217 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
        final /* synthetic */ FontCloudClient $api;
        final /* synthetic */ FontManager.ImportedFont $font;
        final /* synthetic */ String $id;
        final /* synthetic */ GlyphProject $next;

        /* renamed from: $p */
        final /* synthetic */ GlyphProject f274$p;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13217(FontCloudClient fontCloudClient, GlyphProject glyphProject, FontManager.ImportedFont importedFont, GlyphProject glyphProject2, String str, Continuation<? super C13217> continuation) {
            super(2, continuation);
            this.$api = fontCloudClient;
            this.$next = glyphProject;
            this.$font = importedFont;
            this.f274$p = glyphProject2;
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13217(this.$api, this.$next, this.$font, this.f274$p, this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
            return ((C13217) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$api.publish(this.$next.getName(), this.$next.getAuthor(), FontManager.INSTANCE.file(this.$font), this.f274$p.getDownloadPassword(), this.$id);
        }
    }
}
