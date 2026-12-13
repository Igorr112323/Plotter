package com.example.xie.workbench;

import androidx.compose.foundation.relocation.BringIntoViewRequester;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: NoteDemoControls.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.NoteDemoControlsKt$noteDemoTarget$2$1", m455f = "NoteDemoControls.kt", m456i = {}, m457l = {41, 42, 43}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class NoteDemoControlsKt$noteDemoTarget$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $id;
    final /* synthetic */ BringIntoViewRequester $requester;
    final /* synthetic */ NoteDemoStep $step;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NoteDemoControlsKt$noteDemoTarget$2$1(String str, NoteDemoStep noteDemoStep, BringIntoViewRequester bringIntoViewRequester, Continuation<? super NoteDemoControlsKt$noteDemoTarget$2$1> continuation) {
        super(2, continuation);
        this.$id = str;
        this.$step = noteDemoStep;
        this.$requester = bringIntoViewRequester;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoteDemoControlsKt$noteDemoTarget$2$1(this.$id, this.$step, this.$requester, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NoteDemoControlsKt$noteDemoTarget$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0065, code lost:
    
        if (androidx.compose.foundation.relocation.BringIntoViewRequester.bringIntoView$default(r7.$requester, null, r7, 1, null) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0067, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(100, r7) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (androidx.compose.runtime.MonotonicFrameClockKt.withFrameNanos(new com.example.xie.workbench.NoteDemoControlsKt$noteDemoTarget$2$1$$ExternalSyntheticLambda0(), r7) == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r8)
            goto L68
        L15:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1d:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L59
        L21:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4b
        L25:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.String r8 = r7.$id
            com.example.xie.workbench.NoteDemoStep r1 = r7.$step
            java.util.List r1 = r1.getTargets()
            java.lang.Object r1 = kotlin.collections.CollectionsKt.first(r1)
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r1)
            if (r8 == 0) goto L68
            com.example.xie.workbench.NoteDemoControlsKt$noteDemoTarget$2$1$$ExternalSyntheticLambda0 r8 = new com.example.xie.workbench.NoteDemoControlsKt$noteDemoTarget$2$1$$ExternalSyntheticLambda0
            r8.<init>()
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r7.label = r4
            java.lang.Object r8 = androidx.compose.runtime.MonotonicFrameClockKt.withFrameNanos(r8, r1)
            if (r8 != r0) goto L4b
            goto L67
        L4b:
            r8 = r7
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r7.label = r3
            r5 = 100
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r8)
            if (r8 != r0) goto L59
            goto L67
        L59:
            androidx.compose.foundation.relocation.BringIntoViewRequester r8 = r7.$requester
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r7.label = r2
            r7 = 0
            java.lang.Object r7 = androidx.compose.foundation.relocation.BringIntoViewRequester.bringIntoView$default(r8, r7, r1, r4, r7)
            if (r7 != r0) goto L68
        L67:
            return r0
        L68:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.NoteDemoControlsKt$noteDemoTarget$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
