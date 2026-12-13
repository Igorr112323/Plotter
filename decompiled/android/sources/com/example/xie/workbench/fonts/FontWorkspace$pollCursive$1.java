package com.example.xie.workbench.fonts;

import com.example.xie.workbench.auth.FontCloudClient;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$pollCursive$1", m455f = "FontWorkspace.kt", m456i = {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, m457l = {707, 713, 714, 716}, m458m = "invokeSuspend", m459n = {"$this$launch", "received", "$this$launch", "received", "result", "phrases", "samples", "sample", "completed", OperatorName.SET_FLATNESS, "$i$a$-repeat-FontWorkspace$pollCursive$1$3", "$this$launch", "received", "result", "phrases", "samples", "completed", "$this$launch", "received", "result", "phrases", "samples", "completed"}, m460s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$7", "I$0", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"})
/* loaded from: classes2.dex */
final class FontWorkspace$pollCursive$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FontCloudClient $api;
    final /* synthetic */ String $id;
    final /* synthetic */ String $name;

    /* renamed from: $p */
    final /* synthetic */ GlyphProject f276$p;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$pollCursive$1(FontWorkspace fontWorkspace, String str, GlyphProject glyphProject, FontCloudClient fontCloudClient, String str2, Continuation<? super FontWorkspace$pollCursive$1> continuation) {
        super(2, continuation);
        this.this$0 = fontWorkspace;
        this.$id = str;
        this.f276$p = glyphProject;
        this.$api = fontCloudClient;
        this.$name = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FontWorkspace$pollCursive$1 fontWorkspace$pollCursive$1 = new FontWorkspace$pollCursive$1(this.this$0, this.$id, this.f276$p, this.$api, this.$name, continuation);
        fontWorkspace$pollCursive$1.L$0 = obj;
        return fontWorkspace$pollCursive$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FontWorkspace$pollCursive$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01db, code lost:
    
        r18 = r6;
        r6 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01ed, code lost:
    
        if (kotlin.text.StringsKt.equals(r7.optString(androidx.core.app.NotificationCompat.CATEGORY_STATUS), "Completed", r9) == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01f3, code lost:
    
        if (r5.element != 8) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01f5, code lost:
    
        r17.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2);
        r17.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5);
        r17.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7);
        r17.L$3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r18);
        r17.L$4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r15);
        r17.L$5 = null;
        r17.L$6 = null;
        r17.L$7 = null;
        r17.I$0 = r12;
        r17.label = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0238, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.example.xie.workbench.fonts.FontWorkspace$pollCursive$1.C13224(r17.$api, r17.$id, null), r17) != r3) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x024f, code lost:
    
        r11 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x025b, code lost:
    
        if (kotlin.text.StringsKt.equals(r7.optString(androidx.core.app.NotificationCompat.CATEGORY_STATUS), com.tom_roush.pdfbox.pdmodel.interactive.annotation.PDAnnotationRubberStamp.NAME_EXPIRED, true) != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x025d, code lost:
    
        r17.this$0.setStatus("已收到 " + r5.element + " / 8 句");
        r17.L$0 = r2;
        r17.L$1 = r5;
        r17.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7);
        r17.L$3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r18);
        r17.L$4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r15);
        r7 = null;
        r17.L$5 = null;
        r17.L$6 = null;
        r17.L$7 = null;
        r17.I$0 = r12;
        r17.label = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x02a9, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(1800, r17) != r3) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x02ac, code lost:
    
        r4 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x02be, code lost:
    
        throw new java.lang.IllegalStateException("连笔采集已过期，已保存样本保留".toString());
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x009f A[Catch: Exception -> 0x02d8, TryCatch #0 {Exception -> 0x02d8, blocks: (B:9:0x002e, B:12:0x0099, B:14:0x009f, B:16:0x00ad, B:21:0x00d5, B:23:0x00ef, B:24:0x010a, B:26:0x0110, B:28:0x011f, B:30:0x012d, B:34:0x0139, B:36:0x0141, B:37:0x0146, B:40:0x0159, B:42:0x0172, B:45:0x01b3, B:49:0x01ce, B:50:0x01da, B:52:0x01db, B:54:0x01ef, B:56:0x01f5, B:59:0x023b, B:60:0x024f, B:62:0x025d, B:65:0x02b2, B:66:0x02be, B:67:0x02bf, B:68:0x02ca, B:69:0x02cb, B:70:0x02d7, B:76:0x0051, B:78:0x0078, B:82:0x008b, B:85:0x0094), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ef A[Catch: Exception -> 0x02d8, TryCatch #0 {Exception -> 0x02d8, blocks: (B:9:0x002e, B:12:0x0099, B:14:0x009f, B:16:0x00ad, B:21:0x00d5, B:23:0x00ef, B:24:0x010a, B:26:0x0110, B:28:0x011f, B:30:0x012d, B:34:0x0139, B:36:0x0141, B:37:0x0146, B:40:0x0159, B:42:0x0172, B:45:0x01b3, B:49:0x01ce, B:50:0x01da, B:52:0x01db, B:54:0x01ef, B:56:0x01f5, B:59:0x023b, B:60:0x024f, B:62:0x025d, B:65:0x02b2, B:66:0x02be, B:67:0x02bf, B:68:0x02ca, B:69:0x02cb, B:70:0x02d7, B:76:0x0051, B:78:0x0078, B:82:0x008b, B:85:0x0094), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0159 A[Catch: Exception -> 0x02d8, TryCatch #0 {Exception -> 0x02d8, blocks: (B:9:0x002e, B:12:0x0099, B:14:0x009f, B:16:0x00ad, B:21:0x00d5, B:23:0x00ef, B:24:0x010a, B:26:0x0110, B:28:0x011f, B:30:0x012d, B:34:0x0139, B:36:0x0141, B:37:0x0146, B:40:0x0159, B:42:0x0172, B:45:0x01b3, B:49:0x01ce, B:50:0x01da, B:52:0x01db, B:54:0x01ef, B:56:0x01f5, B:59:0x023b, B:60:0x024f, B:62:0x025d, B:65:0x02b2, B:66:0x02be, B:67:0x02bf, B:68:0x02ca, B:69:0x02cb, B:70:0x02d7, B:76:0x0051, B:78:0x0078, B:82:0x008b, B:85:0x0094), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01db A[EDGE_INSN: B:51:0x01db->B:52:0x01db BREAK  A[LOOP:1: B:39:0x0157->B:45:0x01b3], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x02ac -> B:11:0x02ad). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 751
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace$pollCursive$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$pollCursive$1$4", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.fonts.FontWorkspace$pollCursive$1$4 */
    static final class C13224 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FontCloudClient $api;
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13224(FontCloudClient fontCloudClient, String str, Continuation<? super C13224> continuation) {
            super(2, continuation);
            this.$api = fontCloudClient;
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13224(this.$api, this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13224) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$api.finishCursive(this.$id, true);
            return Unit.INSTANCE;
        }
    }
}
