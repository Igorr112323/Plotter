package com.example.xie.workbench;

import com.example.xie.workbench.fondant.FondantEngine;
import com.example.xie.workbench.fondant.FondantRecognition;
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
import kotlinx.coroutines.CoroutineScope;
import org.opencv.imgcodecs.Imgcodecs;

/* JADX INFO: compiled from: WorkbenchState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/example/xie/workbench/fondant/FondantRecognition;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchState$initializeFondant$1$2$outcome$1", m455f = "WorkbenchState.kt", m456i = {0, 0, 0}, m457l = {Imgcodecs.IMWRITE_TIFF_ROWSPERSTRIP}, m458m = "invokeSuspend", m459n = {"$this$withContext", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-WorkbenchState$initializeFondant$1$2$outcome$1$1"}, m460s = {"L$0", "L$1", "I$0"})
final class WorkbenchState$initializeFondant$1$2$outcome$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends FondantRecognition>>, Object> {
    final /* synthetic */ FondantEngine $engine;
    final /* synthetic */ EditorDraft $input;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkbenchState$initializeFondant$1$2$outcome$1(FondantEngine fondantEngine, EditorDraft editorDraft, Continuation<? super WorkbenchState$initializeFondant$1$2$outcome$1> continuation) {
        super(2, continuation);
        this.$engine = fondantEngine;
        this.$input = editorDraft;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WorkbenchState$initializeFondant$1$2$outcome$1 workbenchState$initializeFondant$1$2$outcome$1 = new WorkbenchState$initializeFondant$1$2$outcome$1(this.$engine, this.$input, continuation);
        workbenchState$initializeFondant$1$2$outcome$1.L$0 = obj;
        return workbenchState$initializeFondant$1$2$outcome$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends FondantRecognition>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<FondantRecognition>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<FondantRecognition>> continuation) {
        return ((WorkbenchState$initializeFondant$1$2$outcome$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                FondantEngine fondantEngine = this.$engine;
                EditorDraft editorDraft = this.$input;
                Result.Companion companion = Result.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.I$0 = 0;
                this.label = 1;
                obj = fondantEngine.recognize(editorDraft, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM8696constructorimpl = Result.m8696constructorimpl((FondantRecognition) obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m8695boximpl(objM8696constructorimpl);
    }
}
