package com.example.xie.workbench;

import androidx.compose.runtime.MutableState;
import com.example.xie.workbench.auth.AuthenticationState;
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
@DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchAppKt$WorkbenchApp$3$1", m455f = "WorkbenchApp.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class WorkbenchAppKt$WorkbenchApp$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $restoredTableSheet;
    final /* synthetic */ MutableState<Boolean> $restoringTable$delegate;
    final /* synthetic */ WorkbenchState $state;
    final /* synthetic */ MutableState<String> $tableImportSession$delegate;
    final /* synthetic */ MutableState<Boolean> $tableImportTrial$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkbenchAppKt$WorkbenchApp$3$1(WorkbenchState workbenchState, String str, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, Continuation<? super WorkbenchAppKt$WorkbenchApp$3$1> continuation) {
        super(2, continuation);
        this.$state = workbenchState;
        this.$restoredTableSheet = str;
        this.$restoringTable$delegate = mutableState;
        this.$tableImportTrial$delegate = mutableState2;
        this.$tableImportSession$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkbenchAppKt$WorkbenchApp$3$1(this.$state, this.$restoredTableSheet, this.$restoringTable$delegate, this.$tableImportTrial$delegate, this.$tableImportSession$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkbenchAppKt$WorkbenchApp$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean WorkbenchApp$lambda$19;
        boolean WorkbenchApp$lambda$14;
        String WorkbenchApp$lambda$10;
        AuthenticationState authentication;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            WorkbenchApp$lambda$19 = WorkbenchAppKt.WorkbenchApp$lambda$19(this.$restoringTable$delegate);
            if (WorkbenchApp$lambda$19 && (!this.$state.getHasLocalStore() || this.$state.getStorageReady())) {
                if (this.$state.getRoute() == Route.LOGIN && this.$restoredTableSheet != null) {
                    WorkbenchState workbenchState = this.$state;
                    WorkbenchApp$lambda$14 = WorkbenchAppKt.WorkbenchApp$lambda$14(this.$tableImportTrial$delegate);
                    workbenchState.restoreTrialMode$app(WorkbenchApp$lambda$14);
                    this.$state.openEditor(CreationMode.TABLE);
                    this.$state.setSheet(this.$restoredTableSheet);
                    WorkbenchApp$lambda$10 = WorkbenchAppKt.WorkbenchApp$lambda$10(this.$tableImportSession$delegate);
                    if (WorkbenchApp$lambda$10 != null && (authentication = this.$state.getAuthentication()) != null) {
                        authentication.restorePdfPickerSession$app(WorkbenchApp$lambda$10);
                    }
                    this.$state.getSessionLog().record("表格导入", "已恢复打开PDF页面");
                }
                WorkbenchAppKt.WorkbenchApp$lambda$20(this.$restoringTable$delegate, false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
