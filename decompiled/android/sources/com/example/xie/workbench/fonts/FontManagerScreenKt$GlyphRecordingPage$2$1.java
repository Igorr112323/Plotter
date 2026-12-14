package com.example.xie.workbench.fonts;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FontManagerScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphRecordingPage$2$1", m455f = "FontManagerScreen.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class FontManagerScreenKt$GlyphRecordingPage$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $captureDialog$delegate;

    /* JADX INFO: renamed from: $w */
    final /* synthetic */ FontWorkspace f260$w;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontManagerScreenKt$GlyphRecordingPage$2$1(FontWorkspace fontWorkspace, MutableState<Boolean> mutableState, Continuation<? super FontManagerScreenKt$GlyphRecordingPage$2$1> continuation) {
        super(2, continuation);
        this.f260$w = fontWorkspace;
        this.$captureDialog$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FontManagerScreenKt$GlyphRecordingPage$2$1(this.f260$w, this.$captureDialog$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FontManagerScreenKt$GlyphRecordingPage$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (FontManagerScreenKt.GlyphRecordingPage$lambda$60(this.$captureDialog$delegate) && !this.f260$w.getBusy() && !this.f260$w.getCapturing()) {
            FontManagerScreenKt.GlyphRecordingPage$lambda$61(this.$captureDialog$delegate, false);
        }
        return Unit.INSTANCE;
    }
}
