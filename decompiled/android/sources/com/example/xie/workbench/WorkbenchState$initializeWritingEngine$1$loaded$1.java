package com.example.xie.workbench;

import com.example.xie.workbench.writing.WritingEngine;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkbenchState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/example/xie/workbench/writing/WritingEngine;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchState$initializeWritingEngine$1$loaded$1", m455f = "WorkbenchState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class WorkbenchState$initializeWritingEngine$1$loaded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends WritingEngine>>, Object> {
    final /* synthetic */ Function0<WritingEngine> $loadEngine;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkbenchState$initializeWritingEngine$1$loaded$1(Function0<WritingEngine> function0, Continuation<? super WorkbenchState$initializeWritingEngine$1$loaded$1> continuation) {
        super(2, continuation);
        this.$loadEngine = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WorkbenchState$initializeWritingEngine$1$loaded$1 workbenchState$initializeWritingEngine$1$loaded$1 = new WorkbenchState$initializeWritingEngine$1$loaded$1(this.$loadEngine, continuation);
        workbenchState$initializeWritingEngine$1$loaded$1.L$0 = obj;
        return workbenchState$initializeWritingEngine$1$loaded$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends WritingEngine>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<WritingEngine>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<WritingEngine>> continuation) {
        return ((WorkbenchState$initializeWritingEngine$1$loaded$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM8696constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Function0<WritingEngine> function0 = this.$loadEngine;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(function0.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m8695boximpl(objM8696constructorimpl);
    }
}
