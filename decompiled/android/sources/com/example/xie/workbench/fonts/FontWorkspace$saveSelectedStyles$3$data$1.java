package com.example.xie.workbench.fonts;

import com.example.xie.workbench.fonts.FontWorkspace;
import com.example.xie.workbench.writing.GfontData;
import com.example.xie.workbench.writing.GfontReader;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.p010io.FilesKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/writing/GfontData;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$saveSelectedStyles$3$data$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class FontWorkspace$saveSelectedStyles$3$data$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GfontData>, Object> {
    final /* synthetic */ FontWorkspace.GeneratedStyle $style;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$saveSelectedStyles$3$data$1(FontWorkspace.GeneratedStyle generatedStyle, Continuation<? super FontWorkspace$saveSelectedStyles$3$data$1> continuation) {
        super(2, continuation);
        this.$style = generatedStyle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FontWorkspace$saveSelectedStyles$3$data$1(this.$style, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GfontData> continuation) {
        return ((FontWorkspace$saveSelectedStyles$3$data$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return GfontReader.read$default(GfontReader.INSTANCE, FilesKt.readBytes(this.$style.getFile()), null, null, 6, null);
    }
}
