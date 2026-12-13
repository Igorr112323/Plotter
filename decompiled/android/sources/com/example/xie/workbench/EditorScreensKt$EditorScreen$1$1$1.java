package com.example.xie.workbench;

import androidx.compose.foundation.relocation.BringIntoViewRequester;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: compiled from: EditorScreens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.EditorScreensKt$EditorScreen$1$1$1", m455f = "EditorScreens.kt", m456i = {}, m457l = {Imgproc.COLOR_YUV2RGBA_NV12}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class EditorScreensKt$EditorScreen$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $compact;
    final /* synthetic */ BringIntoViewRequester $previewRequester;
    final /* synthetic */ WorkbenchState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EditorScreensKt$EditorScreen$1$1$1(WorkbenchState workbenchState, boolean z, BringIntoViewRequester bringIntoViewRequester, Continuation<? super EditorScreensKt$EditorScreen$1$1$1> continuation) {
        super(2, continuation);
        this.$state = workbenchState;
        this.$compact = z;
        this.$previewRequester = bringIntoViewRequester;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditorScreensKt$EditorScreen$1$1$1(this.$state, this.$compact, this.$previewRequester, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EditorScreensKt$EditorScreen$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$state.getGridPreviewRequested$app()) {
                if (this.$compact) {
                    this.label = 1;
                    if (BringIntoViewRequester.bringIntoView$default(this.$previewRequester, null, this, 1, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$state.clearGridPreviewRequest$app();
        return Unit.INSTANCE;
    }
}
