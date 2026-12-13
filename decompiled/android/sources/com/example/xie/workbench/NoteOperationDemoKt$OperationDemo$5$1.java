package com.example.xie.workbench;

import androidx.compose.runtime.MutableIntState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: NoteOperationDemo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.NoteOperationDemoKt$OperationDemo$5$1", m455f = "NoteOperationDemo.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class NoteOperationDemoKt$OperationDemo$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WorkbenchState $example;
    final /* synthetic */ int $index;
    final /* synthetic */ Function2<WorkbenchState, NoteDemoStep, Unit> $prepare;
    final /* synthetic */ MutableIntState $preparedIndex$delegate;
    final /* synthetic */ NoteDemoStep $step;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    NoteOperationDemoKt$OperationDemo$5$1(Function2<? super WorkbenchState, ? super NoteDemoStep, Unit> function2, WorkbenchState workbenchState, NoteDemoStep noteDemoStep, int i, MutableIntState mutableIntState, Continuation<? super NoteOperationDemoKt$OperationDemo$5$1> continuation) {
        super(2, continuation);
        this.$prepare = function2;
        this.$example = workbenchState;
        this.$step = noteDemoStep;
        this.$index = i;
        this.$preparedIndex$delegate = mutableIntState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoteOperationDemoKt$OperationDemo$5$1(this.$prepare, this.$example, this.$step, this.$index, this.$preparedIndex$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NoteOperationDemoKt$OperationDemo$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$prepare.invoke(this.$example, this.$step);
        this.$preparedIndex$delegate.setIntValue(this.$index);
        return Unit.INSTANCE;
    }
}
