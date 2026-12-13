package com.example.xie.workbench;

import com.example.xie.workbench.writing.PathDocument;
import com.example.xie.workbench.writing.WritingEngine;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkbenchState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/example/xie/workbench/writing/PathDocument;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchState$initializeWritingEngine$1$2$result$1", m455f = "WorkbenchState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class WorkbenchState$initializeWritingEngine$1$2$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends PathDocument>>, Object> {
    final /* synthetic */ EditorDraft $draft;
    final /* synthetic */ WritingEngine $engine;
    final /* synthetic */ Object $loaded;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkbenchState$initializeWritingEngine$1$2$result$1(WritingEngine writingEngine, Object obj, EditorDraft editorDraft, Continuation<? super WorkbenchState$initializeWritingEngine$1$2$result$1> continuation) {
        super(2, continuation);
        this.$engine = writingEngine;
        this.$loaded = obj;
        this.$draft = editorDraft;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WorkbenchState$initializeWritingEngine$1$2$result$1 workbenchState$initializeWritingEngine$1$2$result$1 = new WorkbenchState$initializeWritingEngine$1$2$result$1(this.$engine, this.$loaded, this.$draft, continuation);
        workbenchState$initializeWritingEngine$1$2$result$1.L$0 = obj;
        return workbenchState$initializeWritingEngine$1$2$result$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends PathDocument>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<PathDocument>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<PathDocument>> continuation) {
        return ((WorkbenchState$initializeWritingEngine$1$2$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM8696constructorimpl;
        String message;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        WritingEngine writingEngine = this.$engine;
        Object obj2 = this.$loaded;
        EditorDraft editorDraft = this.$draft;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (writingEngine != null) {
                objM8696constructorimpl = Result.m8696constructorimpl(writingEngine.layout(editorDraft, editorDraft.getWritingEffects()));
                return Result.m8695boximpl(objM8696constructorimpl);
            }
            Throwable thM8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(obj2);
            if (thM8699exceptionOrNullimpl == null || (message = thM8699exceptionOrNullimpl.getMessage()) == null) {
                message = "真实字体读取失败";
            }
            throw new IllegalStateException(message.toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
    }
}
