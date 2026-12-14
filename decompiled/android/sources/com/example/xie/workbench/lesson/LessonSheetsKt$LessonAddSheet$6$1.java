package com.example.xie.workbench.lesson;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.example.xie.workbench.WorkbenchState;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: LessonSheets.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
final /* synthetic */ class LessonSheetsKt$LessonAddSheet$6$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ MutableState<String> $captureName$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $editingScan$delegate;
    final /* synthetic */ MutableState<Job> $job$delegate;
    final /* synthetic */ MutableState<String> $pendingCaptureName$delegate;
    final /* synthetic */ Function1<Boolean, Unit> $rememberImportSheet;
    final /* synthetic */ MutableState<float[]> $scanCorners$delegate;
    final /* synthetic */ WorkbenchState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    LessonSheetsKt$LessonAddSheet$6$1(Context context, Function1<? super Boolean, Unit> function1, WorkbenchState workbenchState, MutableState<Job> mutableState, MutableState<String> mutableState2, MutableState<float[]> mutableState3, MutableState<Boolean> mutableState4, MutableState<String> mutableState5) {
        super(0, Intrinsics.Kotlin.class, "dismiss", "LessonAddSheet$dismiss(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$context = context;
        this.$rememberImportSheet = function1;
        this.$state = workbenchState;
        this.$job$delegate = mutableState;
        this.$captureName$delegate = mutableState2;
        this.$scanCorners$delegate = mutableState3;
        this.$editingScan$delegate = mutableState4;
        this.$pendingCaptureName$delegate = mutableState5;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() throws IOException {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() throws IOException {
        LessonSheetsKt.LessonAddSheet$dismiss(this.$context, this.$rememberImportSheet, this.$state, this.$job$delegate, this.$captureName$delegate, this.$scanCorners$delegate, this.$editingScan$delegate, this.$pendingCaptureName$delegate);
    }
}
