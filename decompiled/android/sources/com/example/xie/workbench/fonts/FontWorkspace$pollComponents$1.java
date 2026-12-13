package com.example.xie.workbench.fonts;

import com.example.xie.workbench.auth.FontCloudClient;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$pollComponents$1", m455f = "FontWorkspace.kt", m456i = {0, 0, 1}, m457l = {763, 765}, m458m = "invokeSuspend", m459n = {"$this$launch", "retrying", "$this$launch"}, m460s = {"L$0", "Z$0", "L$0"})
/* loaded from: classes2.dex */
final class FontWorkspace$pollComponents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FontCloudClient $api;
    final /* synthetic */ String $id;

    /* renamed from: $p */
    final /* synthetic */ GlyphProject f275$p;
    private /* synthetic */ Object L$0;
    boolean Z$0;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$pollComponents$1(FontWorkspace fontWorkspace, String str, GlyphProject glyphProject, FontCloudClient fontCloudClient, Continuation<? super FontWorkspace$pollComponents$1> continuation) {
        super(2, continuation);
        this.this$0 = fontWorkspace;
        this.$id = str;
        this.f275$p = glyphProject;
        this.$api = fontCloudClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FontWorkspace$pollComponents$1 fontWorkspace$pollComponents$1 = new FontWorkspace$pollComponents$1(this.this$0, this.$id, this.f275$p, this.$api, continuation);
        fontWorkspace$pollComponents$1.L$0 = obj;
        return fontWorkspace$pollComponents$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FontWorkspace$pollComponents$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0085, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(1800, r9) != r1) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0060 A[Catch: Exception -> 0x0021, TRY_LEAVE, TryCatch #0 {Exception -> 0x0021, blocks: (B:10:0x001d, B:11:0x0058, B:13:0x0060, B:20:0x003a), top: B:9:0x001d }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0085 -> B:16:0x0026). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r9.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L23
            if (r2 == r4) goto L1b
            if (r2 != r3) goto L13
            goto L23
        L13:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L1b:
            boolean r2 = r9.Z$0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L21
            goto L58
        L21:
            r10 = move-exception
            goto L67
        L23:
            kotlin.ResultKt.throwOnFailure(r10)
        L26:
            boolean r10 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
            if (r10 == 0) goto L89
            com.example.xie.workbench.fonts.FontWorkspace r10 = r9.this$0
            java.lang.String r10 = com.example.xie.workbench.fonts.FontWorkspace.access$getCaptureId(r10)
            java.lang.String r2 = r9.$id
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r2)
            if (r10 == 0) goto L89
            com.example.xie.workbench.fonts.FontWorkspace r10 = r9.this$0     // Catch: java.lang.Exception -> L21
            boolean r2 = r10.getCapturePaused()     // Catch: java.lang.Exception -> L21
            com.example.xie.workbench.fonts.FontWorkspace r10 = r9.this$0     // Catch: java.lang.Exception -> L21
            com.example.xie.workbench.fonts.GlyphProject r5 = r9.f275$p     // Catch: java.lang.Exception -> L21
            java.lang.String r6 = r9.$id     // Catch: java.lang.Exception -> L21
            com.example.xie.workbench.auth.FontCloudClient r7 = r9.$api     // Catch: java.lang.Exception -> L21
            r8 = r9
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8     // Catch: java.lang.Exception -> L21
            r9.L$0 = r0     // Catch: java.lang.Exception -> L21
            r9.Z$0 = r2     // Catch: java.lang.Exception -> L21
            r9.label = r4     // Catch: java.lang.Exception -> L21
            java.lang.Object r10 = com.example.xie.workbench.fonts.FontWorkspace.access$syncComponents(r10, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L21
            if (r10 != r1) goto L58
            goto L87
        L58:
            com.example.xie.workbench.fonts.FontWorkspace r10 = r9.this$0     // Catch: java.lang.Exception -> L21
            r5 = 0
            com.example.xie.workbench.fonts.FontWorkspace.access$setCapturePaused(r10, r5)     // Catch: java.lang.Exception -> L21
            if (r2 == 0) goto L78
            com.example.xie.workbench.fonts.FontWorkspace r10 = r9.this$0     // Catch: java.lang.Exception -> L21
            r2 = 0
            com.example.xie.workbench.fonts.FontWorkspace.access$setError(r10, r2)     // Catch: java.lang.Exception -> L21
            goto L78
        L67:
            boolean r2 = r10 instanceof java.util.concurrent.CancellationException
            if (r2 != 0) goto L88
            com.example.xie.workbench.fonts.FontWorkspace r10 = r9.this$0
            com.example.xie.workbench.fonts.FontWorkspace.access$setCapturePaused(r10, r4)
            com.example.xie.workbench.fonts.FontWorkspace r10 = r9.this$0
            java.lang.String r2 = "同步暂停，将自动重试；已有样本保留"
            com.example.xie.workbench.fonts.FontWorkspace.access$setError(r10, r2)
        L78:
            r10 = r9
            kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
            r9.L$0 = r0
            r9.label = r3
            r5 = 1800(0x708, double:8.893E-321)
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r5, r10)
            if (r10 != r1) goto L26
        L87:
            return r1
        L88:
            throw r10
        L89:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace$pollComponents$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
