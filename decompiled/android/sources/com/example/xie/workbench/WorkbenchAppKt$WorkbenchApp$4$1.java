package com.example.xie.workbench;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WorkbenchApp.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchAppKt$WorkbenchApp$4$1", m455f = "WorkbenchApp.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class WorkbenchAppKt$WorkbenchApp$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $importRestored$delegate;
    final /* synthetic */ String $importSheet;
    final /* synthetic */ WorkbenchState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkbenchAppKt$WorkbenchApp$4$1(String str, WorkbenchState workbenchState, MutableState<Boolean> mutableState, Continuation<? super WorkbenchAppKt$WorkbenchApp$4$1> continuation) {
        super(2, continuation);
        this.$importSheet = str;
        this.$state = workbenchState;
        this.$importRestored$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkbenchAppKt$WorkbenchApp$4$1(this.$importSheet, this.$state, this.$importRestored$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkbenchAppKt$WorkbenchApp$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean WorkbenchApp$lambda$32;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$importSheet != null) {
            WorkbenchApp$lambda$32 = WorkbenchAppKt.WorkbenchApp$lambda$32(this.$importRestored$delegate);
            if (!WorkbenchApp$lambda$32 && (!this.$state.getHasLocalStore() || this.$state.getStorageReady())) {
                this.$state.openEditor(CreationMode.LESSON);
                this.$state.setSheet(this.$importSheet);
                WorkbenchAppKt.WorkbenchApp$lambda$33(this.$importRestored$delegate, true);
            }
        }
        return Unit.INSTANCE;
    }
}
