package com.example.xie.workbench.fonts;

import android.content.Context;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: PhotoPanels.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.PhotoPanelsKt$PaperTemplatePanel$download$1$1$1", m455f = "PhotoPanels.kt", m456i = {0, 0, 0}, m457l = {173}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-PhotoPanelsKt$PaperTemplatePanel$download$1$1$1$1"}, m460s = {"L$0", "L$1", "I$0"})
final class PhotoPanelsKt$PaperTemplatePanel$download$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Uri $uri;

    /* JADX INFO: renamed from: $w */
    final /* synthetic */ FontWorkspace f304$w;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PhotoPanelsKt$PaperTemplatePanel$download$1$1$1(Context context, Uri uri, FontWorkspace fontWorkspace, Continuation<? super PhotoPanelsKt$PaperTemplatePanel$download$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.f304$w = fontWorkspace;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PhotoPanelsKt$PaperTemplatePanel$download$1$1$1 photoPanelsKt$PaperTemplatePanel$download$1$1$1 = new PhotoPanelsKt$PaperTemplatePanel$download$1$1$1(this.$context, this.$uri, this.f304$w, continuation);
        photoPanelsKt$PaperTemplatePanel$download$1$1$1.L$0 = obj;
        return photoPanelsKt$PaperTemplatePanel$download$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PhotoPanelsKt$PaperTemplatePanel$download$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                PhotoPanelsKt$PaperTemplatePanel$download$1$1$1$1$1 photoPanelsKt$PaperTemplatePanel$download$1$1$1$1$1 = new PhotoPanelsKt$PaperTemplatePanel$download$1$1$1$1$1(context, uri, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.I$0 = 0;
                this.label = 1;
                obj = BuildersKt.withContext(io, photoPanelsKt$PaperTemplatePanel$download$1$1$1$1$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM8696constructorimpl = Result.m8696constructorimpl(Boxing.boxLong(((Number) obj).longValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        FontWorkspace fontWorkspace = this.f304$w;
        Throwable thM8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(objM8696constructorimpl);
        if (thM8699exceptionOrNullimpl != null) {
            fontWorkspace.fail("模板保存失败：" + thM8699exceptionOrNullimpl.getMessage());
        }
        return Unit.INSTANCE;
    }
}
