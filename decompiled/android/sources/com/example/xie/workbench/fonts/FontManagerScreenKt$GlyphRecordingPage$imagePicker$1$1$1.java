package com.example.xie.workbench.fonts;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: FontManagerScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1", m455f = "FontManagerScreen.kt", m456i = {0, 0, 0}, m457l = {128}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-FontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1$1"}, m460s = {"L$0", "L$1", "I$0"})
final class FontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Bitmap> $background$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ Uri $uri;

    /* JADX INFO: renamed from: $w */
    final /* synthetic */ FontWorkspace f264$w;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1(Context context, Uri uri, MutableState<Bitmap> mutableState, FontWorkspace fontWorkspace, Continuation<? super FontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$background$delegate = mutableState;
        this.f264$w = fontWorkspace;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1 fontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1 = new FontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1(this.$context, this.$uri, this.$background$delegate, this.f264$w, continuation);
        fontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1.L$0 = obj;
        return fontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM8696constructorimpl;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = this.$context;
                Uri uri = this.$uri;
                Result.Companion companion = Result.INSTANCE;
                CoroutineDispatcher io = Dispatchers.getIO();
                FontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1$1$1 fontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1$1$1 = new FontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1$1$1(context, uri, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.I$0 = 0;
                this.label = 1;
                obj = BuildersKt.withContext(io, fontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1$1$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM8696constructorimpl = Result.m8696constructorimpl((Bitmap) obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        MutableState<Bitmap> mutableState = this.$background$delegate;
        if (Result.m8703isSuccessimpl(objM8696constructorimpl)) {
            mutableState.setValue((Bitmap) objM8696constructorimpl);
        }
        FontWorkspace fontWorkspace = this.f264$w;
        Throwable thM8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(objM8696constructorimpl);
        if (thM8699exceptionOrNullimpl != null) {
            String message = thM8699exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "背景图片打开失败";
            }
            fontWorkspace.fail(message);
        }
        return Unit.INSTANCE;
    }
}
