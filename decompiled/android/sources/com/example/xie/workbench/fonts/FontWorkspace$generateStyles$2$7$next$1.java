package com.example.xie.workbench.fonts;

import com.example.xie.workbench.fonts.FontWorkspace;
import java.util.List;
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
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "", "Lcom/example/xie/workbench/fonts/FontWorkspace$GeneratedStyle;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$generateStyles$2$7$next$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class FontWorkspace$generateStyles$2$7$next$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends FontWorkspace.GeneratedStyle>>, Object> {
    final /* synthetic */ List<FontWorkspace.GeneratedStyle> $records;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$generateStyles$2$7$next$1(FontWorkspace fontWorkspace, List<FontWorkspace.GeneratedStyle> list, Continuation<? super FontWorkspace$generateStyles$2$7$next$1> continuation) {
        super(2, continuation);
        this.this$0 = fontWorkspace;
        this.$records = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FontWorkspace$generateStyles$2$7$next$1(this.this$0, this.$records, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends FontWorkspace.GeneratedStyle>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<FontWorkspace.GeneratedStyle>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<FontWorkspace.GeneratedStyle>> continuation) {
        return ((FontWorkspace$generateStyles$2$7$next$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AiGenerationHistory aiGenerationHistory;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        aiGenerationHistory = this.this$0.resultStore;
        return aiGenerationHistory.append(this.$records, this.this$0.getGeneratedStyles());
    }
}
