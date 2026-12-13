package com.example.xie.workbench.fonts;

import com.example.xie.workbench.fonts.FontWorkspace;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$previewStyle$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {970}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class FontWorkspace$previewStyle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ int $request;
    final /* synthetic */ FontWorkspace.GeneratedStyle $style;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$previewStyle$1(int i, FontWorkspace fontWorkspace, int i2, FontWorkspace.GeneratedStyle generatedStyle, Continuation<? super FontWorkspace$previewStyle$1> continuation) {
        super(2, continuation);
        this.$request = i;
        this.this$0 = fontWorkspace;
        this.$index = i2;
        this.$style = generatedStyle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FontWorkspace$previewStyle$1(this.$request, this.this$0, this.$index, this.$style, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FontWorkspace$previewStyle$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a5, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a0, code lost:
    
        if (r6 == r0) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1d
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            goto L39
        L10:
            r6 = move-exception
            goto La7
        L13:
            r6 = move-exception
            goto L7c
        L15:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1d:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.CoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            com.example.xie.workbench.fonts.FontWorkspace$GeneratedStyle r1 = r5.$style     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            com.example.xie.workbench.fonts.FontWorkspace$previewStyle$1$$ExternalSyntheticLambda0 r4 = new com.example.xie.workbench.fonts.FontWorkspace$previewStyle$1$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            r4.<init>()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            r5.label = r2     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            java.lang.Object r6 = kotlinx.coroutines.InterruptibleKt.runInterruptible(r6, r4, r1)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            if (r6 != r0) goto L39
            return r0
        L39:
            com.example.xie.workbench.writing.GfontData r6 = (com.example.xie.workbench.writing.GfontData) r6     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            int r0 = r5.$request     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            com.example.xie.workbench.fonts.FontWorkspace r1 = r5.this$0     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            int r1 = com.example.xie.workbench.fonts.FontWorkspace.access$getStylePreviewRequest$p(r1)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            if (r0 != r1) goto L6c
            com.example.xie.workbench.fonts.FontWorkspace r0 = r5.this$0     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            java.util.List r0 = r0.getGeneratedStyles()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            int r1 = r5.$index     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            com.example.xie.workbench.fonts.FontWorkspace$GeneratedStyle r0 = (com.example.xie.workbench.fonts.FontWorkspace.GeneratedStyle) r0     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            if (r0 == 0) goto L5a
            java.io.File r0 = r0.getFile()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            goto L5b
        L5a:
            r0 = 0
        L5b:
            com.example.xie.workbench.fonts.FontWorkspace$GeneratedStyle r1 = r5.$style     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            java.io.File r1 = r1.getFile()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            if (r0 == 0) goto L6c
            com.example.xie.workbench.fonts.FontWorkspace r0 = r5.this$0     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            com.example.xie.workbench.fonts.FontWorkspace.access$setStylePreview(r0, r6)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
        L6c:
            int r6 = r5.$request
            com.example.xie.workbench.fonts.FontWorkspace r0 = r5.this$0
            int r0 = com.example.xie.workbench.fonts.FontWorkspace.access$getStylePreviewRequest$p(r0)
            if (r6 != r0) goto La3
        L76:
            com.example.xie.workbench.fonts.FontWorkspace r5 = r5.this$0
            com.example.xie.workbench.fonts.FontWorkspace.access$setStylePreviewLoading(r5, r3)
            goto La3
        L7c:
            boolean r0 = r6 instanceof java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto La6
            int r0 = r5.$request     // Catch: java.lang.Throwable -> L10
            com.example.xie.workbench.fonts.FontWorkspace r1 = r5.this$0     // Catch: java.lang.Throwable -> L10
            int r1 = com.example.xie.workbench.fonts.FontWorkspace.access$getStylePreviewRequest$p(r1)     // Catch: java.lang.Throwable -> L10
            if (r0 != r1) goto L98
            com.example.xie.workbench.fonts.FontWorkspace r0 = r5.this$0     // Catch: java.lang.Throwable -> L10
            java.lang.String r6 = r6.getMessage()     // Catch: java.lang.Throwable -> L10
            if (r6 != 0) goto L95
            java.lang.String r6 = "字体加载失败"
        L95:
            com.example.xie.workbench.fonts.FontWorkspace.access$setStylePreviewError(r0, r6)     // Catch: java.lang.Throwable -> L10
        L98:
            int r6 = r5.$request
            com.example.xie.workbench.fonts.FontWorkspace r0 = r5.this$0
            int r0 = com.example.xie.workbench.fonts.FontWorkspace.access$getStylePreviewRequest$p(r0)
            if (r6 != r0) goto La3
            goto L76
        La3:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        La6:
            throw r6     // Catch: java.lang.Throwable -> L10
        La7:
            int r0 = r5.$request
            com.example.xie.workbench.fonts.FontWorkspace r1 = r5.this$0
            int r1 = com.example.xie.workbench.fonts.FontWorkspace.access$getStylePreviewRequest$p(r1)
            if (r0 != r1) goto Lb6
            com.example.xie.workbench.fonts.FontWorkspace r5 = r5.this$0
            com.example.xie.workbench.fonts.FontWorkspace.access$setStylePreviewLoading(r5, r3)
        Lb6:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace$previewStyle$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
