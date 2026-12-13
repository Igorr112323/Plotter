package com.example.xie.workbench.table;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.example.xie.workbench.WorkbenchState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: TableOpenSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
final /* synthetic */ class TableOpenSheetKt$TableOpenSheet$4$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ MutableState<Job> $job$delegate;
    final /* synthetic */ State<Function2<String, String, Unit>> $rememberRecovery$delegate;
    final /* synthetic */ WorkbenchState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TableOpenSheetKt$TableOpenSheet$4$1(WorkbenchState workbenchState, MutableState<Job> mutableState, State<? extends Function2<? super String, ? super String, Unit>> state) {
        super(0, Intrinsics.Kotlin.class, "dismiss", "TableOpenSheet$dismiss(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;)V", 0);
        this.$state = workbenchState;
        this.$job$delegate = mutableState;
        this.$rememberRecovery$delegate = state;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        TableOpenSheetKt.TableOpenSheet$dismiss(this.$state, this.$job$delegate, this.$rememberRecovery$delegate);
    }
}
