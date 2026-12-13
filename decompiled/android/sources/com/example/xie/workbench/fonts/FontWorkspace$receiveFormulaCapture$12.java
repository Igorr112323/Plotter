package com.example.xie.workbench.fonts;

import com.example.xie.workbench.auth.FontCloudClient;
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
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$receiveFormulaCapture$12", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class FontWorkspace$receiveFormulaCapture$12 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FontCloudClient $api;
    final /* synthetic */ String $id;
    final /* synthetic */ int $revision;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$receiveFormulaCapture$12(FontCloudClient fontCloudClient, String str, int i, Continuation<? super FontWorkspace$receiveFormulaCapture$12> continuation) {
        super(2, continuation);
        this.$api = fontCloudClient;
        this.$id = str;
        this.$revision = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FontWorkspace$receiveFormulaCapture$12(this.$api, this.$id, this.$revision, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FontWorkspace$receiveFormulaCapture$12) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$api.acknowledgeGlyph(this.$id, this.$revision);
        return Unit.INSTANCE;
    }
}
