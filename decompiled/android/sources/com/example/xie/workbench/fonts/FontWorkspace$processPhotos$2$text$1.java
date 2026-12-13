package com.example.xie.workbench.fonts;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FontWorkspace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$processPhotos$2$text$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {210}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class FontWorkspace$processPhotos$2$text$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ List<PhotoSource> $sources;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$processPhotos$2$text$1(FontWorkspace fontWorkspace, List<PhotoSource> list, Continuation<? super FontWorkspace$processPhotos$2$text$1> continuation) {
        super(2, continuation);
        this.this$0 = fontWorkspace;
        this.$sources = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FontWorkspace$processPhotos$2$text$1(this.this$0, this.$sources, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((FontWorkspace$processPhotos$2$text$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    static final Unit invokeSuspend$lambda$0(FontWorkspace fontWorkspace, List list, int i) {
        fontWorkspace.setStatus("正在识别第 " + i + " / " + list.size() + " 张…");
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        Context context = this.this$0.context;
        final List<PhotoSource> list = this.$sources;
        final FontWorkspace fontWorkspace = this.this$0;
        this.label = 1;
        Object objRecognizePhotos = PhotoImagesKt.recognizePhotos(context, list, new Function1() { // from class: com.example.xie.workbench.fonts.FontWorkspace$processPhotos$2$text$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return FontWorkspace$processPhotos$2$text$1.invokeSuspend$lambda$0(fontWorkspace, list, ((Integer) obj2).intValue());
            }
        }, this);
        return objRecognizePhotos == coroutine_suspended ? coroutine_suspended : objRecognizePhotos;
    }
}
