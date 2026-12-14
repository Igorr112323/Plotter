package com.example.xie.workbench.fonts;

import com.example.xie.workbench.auth.FontCloudClient;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FontWorkspace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$finishComponents$1", m455f = "FontWorkspace.kt", m456i = {0, 1}, m457l = {800, 800}, m458m = "invokeSuspend", m459n = {"success", "success"}, m460s = {"I$0", "I$0"})
final class FontWorkspace$finishComponents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FontCloudClient $api;
    final /* synthetic */ boolean $closeMode;
    final /* synthetic */ String $id;
    final /* synthetic */ Function0<Unit> $onFinished;

    /* JADX INFO: renamed from: $p */
    final /* synthetic */ GlyphProject f269$p;
    final /* synthetic */ Integer $styleCount;
    int I$0;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$finishComponents$1(FontWorkspace fontWorkspace, GlyphProject glyphProject, String str, FontCloudClient fontCloudClient, Integer num, boolean z, Function0<Unit> function0, Continuation<? super FontWorkspace$finishComponents$1> continuation) {
        super(2, continuation);
        this.this$0 = fontWorkspace;
        this.f269$p = glyphProject;
        this.$id = str;
        this.$api = fontCloudClient;
        this.$styleCount = num;
        this.$closeMode = z;
        this.$onFinished = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FontWorkspace$finishComponents$1(this.this$0, this.f269$p, this.$id, this.$api, this.$styleCount, this.$closeMode, this.$onFinished, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FontWorkspace$finishComponents$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x006e A[Catch: all -> 0x0065, TRY_LEAVE, TryCatch #0 {all -> 0x0065, blocks: (B:7:0x0011, B:33:0x006a, B:35:0x006e, B:57:0x0104, B:14:0x0022, B:25:0x0043, B:19:0x002c, B:21:0x0034), top: B:60:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0104 A[Catch: all -> 0x0065, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0065, blocks: (B:7:0x0011, B:33:0x006a, B:35:0x006e, B:57:0x0104, B:14:0x0022, B:25:0x0043, B:19:0x002c, B:21:0x0034), top: B:60:0x0009 }] */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
    
        if (kotlinx.coroutines.JobKt.cancelAndJoin(r10, r9) == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        if (r9.this$0.syncComponents(r9.f269$p, r9.$id, r9.$api, r9) == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005e, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace$finishComponents$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
