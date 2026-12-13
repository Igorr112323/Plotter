package com.example.xie.workbench;

import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.writing.WritingEngine;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WorkbenchState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/WorkbenchState$WritingResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchState$editPreviewResult$2", m455f = "WorkbenchState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class WorkbenchState$editPreviewResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WorkbenchState.WritingResult>, Object> {
    final /* synthetic */ EditorDraft $draft;
    int label;
    final /* synthetic */ WorkbenchState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkbenchState$editPreviewResult$2(EditorDraft editorDraft, WorkbenchState workbenchState, Continuation<? super WorkbenchState$editPreviewResult$2> continuation) {
        super(2, continuation);
        this.$draft = editorDraft;
        this.this$0 = workbenchState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkbenchState$editPreviewResult$2(this.$draft, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WorkbenchState.WritingResult> continuation) {
        return ((WorkbenchState$editPreviewResult$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WritingEngine writingEngine;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                EditorDraft editorDraft = this.$draft;
                writingEngine = this.this$0.editorEngine;
                if (writingEngine != null) {
                    return new WorkbenchState.WritingResult(editorDraft, WritingEngine.layout$default(writingEngine, this.$draft, null, 2, null), null, null, 12, null);
                }
                throw new IllegalStateException("字体尚未准备好".toString());
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                EditorDraft editorDraft2 = this.$draft;
                String message = e2.getMessage();
                if (message == null) {
                    message = "预览生成失败";
                }
                return new WorkbenchState.WritingResult(editorDraft2, null, message, null, 10, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
