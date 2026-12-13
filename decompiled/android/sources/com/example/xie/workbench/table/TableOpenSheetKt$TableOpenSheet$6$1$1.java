package com.example.xie.workbench.table;

import android.net.Uri;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.example.xie.workbench.NoteDemoStep;
import com.example.xie.workbench.WorkbenchState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: TableOpenSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
final /* synthetic */ class TableOpenSheetKt$TableOpenSheet$6$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<String> $checkpoint$delegate;
    final /* synthetic */ NoteDemoStep $demo;
    final /* synthetic */ MutableState<Job> $job$delegate;
    final /* synthetic */ MutableState<String> $pendingUri$delegate;
    final /* synthetic */ ManagedActivityResultLauncher<String[], Uri> $picker;
    final /* synthetic */ MutableState<Boolean> $picking$delegate;
    final /* synthetic */ State<Function2<String, String, Unit>> $rememberRecovery$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<String> $selectedUri$delegate;
    final /* synthetic */ String $sheet;
    final /* synthetic */ WorkbenchState $state;
    final /* synthetic */ MutableState<String> $status$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TableOpenSheetKt$TableOpenSheet$6$1$1(NoteDemoStep noteDemoStep, CoroutineScope coroutineScope, MutableState<Boolean> mutableState, WorkbenchState workbenchState, ManagedActivityResultLauncher<String[], Uri> managedActivityResultLauncher, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, String str, MutableState<String> mutableState4, MutableState<String> mutableState5, State<? extends Function2<? super String, ? super String, Unit>> state, MutableState<String> mutableState6, MutableState<Job> mutableState7) {
        super(0, Intrinsics.Kotlin.class, "choosePdf", "TableOpenSheet$choosePdf(Lcom/example/xie/workbench/NoteDemoStep;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Lcom/example/xie/workbench/WorkbenchState;Landroidx/activity/compose/ManagedActivityResultLauncher;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Ljava/lang/String;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$demo = noteDemoStep;
        this.$scope = coroutineScope;
        this.$busy$delegate = mutableState;
        this.$state = workbenchState;
        this.$picker = managedActivityResultLauncher;
        this.$checkpoint$delegate = mutableState2;
        this.$picking$delegate = mutableState3;
        this.$sheet = str;
        this.$selectedUri$delegate = mutableState4;
        this.$pendingUri$delegate = mutableState5;
        this.$rememberRecovery$delegate = state;
        this.$status$delegate = mutableState6;
        this.$job$delegate = mutableState7;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        TableOpenSheetKt.TableOpenSheet$choosePdf(this.$demo, this.$scope, this.$busy$delegate, this.$state, this.$picker, this.$checkpoint$delegate, this.$picking$delegate, this.$sheet, this.$selectedUri$delegate, this.$pendingUri$delegate, this.$rememberRecovery$delegate, this.$status$delegate, this.$job$delegate);
    }
}
