package com.example.xie.workbench.lesson;

import android.content.Context;
import android.net.Uri;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.runtime.MutableState;
import com.example.xie.workbench.NoteDemoStep;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LessonSheets.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
final /* synthetic */ class LessonSheetsKt$LessonAddSheet$8$3$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ ManagedActivityResultLauncher<Uri, Boolean> $camera;
    final /* synthetic */ Context $context;
    final /* synthetic */ NoteDemoStep $demo;
    final /* synthetic */ boolean $idle;
    final /* synthetic */ MutableState<String> $pendingCaptureName$delegate;
    final /* synthetic */ MutableState<Boolean> $pickingFile$delegate;
    final /* synthetic */ Function1<Boolean, Unit> $rememberImportSheet;
    final /* synthetic */ MutableState<String> $status$delegate;
    final /* synthetic */ MutableState<String> $uri$delegate;
    final /* synthetic */ boolean $validSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    LessonSheetsKt$LessonAddSheet$8$3$2$1(NoteDemoStep noteDemoStep, boolean z, boolean z2, Context context, ManagedActivityResultLauncher<Uri, Boolean> managedActivityResultLauncher, MutableState<String> mutableState, MutableState<String> mutableState2, Function1<? super Boolean, Unit> function1, MutableState<Boolean> mutableState3, MutableState<String> mutableState4) {
        super(0, Intrinsics.Kotlin.class, "takePhoto", "LessonAddSheet$takePhoto(Lcom/example/xie/workbench/NoteDemoStep;ZZLandroid/content/Context;Landroidx/activity/compose/ManagedActivityResultLauncher;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$demo = noteDemoStep;
        this.$idle = z;
        this.$validSize = z2;
        this.$context = context;
        this.$camera = managedActivityResultLauncher;
        this.$pendingCaptureName$delegate = mutableState;
        this.$status$delegate = mutableState2;
        this.$rememberImportSheet = function1;
        this.$pickingFile$delegate = mutableState3;
        this.$uri$delegate = mutableState4;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() throws IOException {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() throws IOException {
        LessonSheetsKt.LessonAddSheet$takePhoto(this.$demo, this.$idle, this.$validSize, this.$context, this.$camera, this.$pendingCaptureName$delegate, this.$status$delegate, this.$rememberImportSheet, this.$pickingFile$delegate, this.$uri$delegate);
    }
}
