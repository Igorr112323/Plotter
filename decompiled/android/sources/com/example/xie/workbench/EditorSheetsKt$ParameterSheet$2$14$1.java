package com.example.xie.workbench;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EditorSheets.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
final /* synthetic */ class EditorSheetsKt$ParameterSheet$2$14$1 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    final /* synthetic */ MutableState<Map<String, String>> $entries$delegate;
    final /* synthetic */ CreationMode $mode;
    final /* synthetic */ MutableFloatState $ratio$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EditorSheetsKt$ParameterSheet$2$14$1(CreationMode creationMode, MutableState<Map<String, String>> mutableState, MutableFloatState mutableFloatState) {
        super(2, Intrinsics.Kotlin.class, "change", "ParameterSheet$change(Lcom/example/xie/workbench/CreationMode;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableFloatState;Ljava/lang/String;Ljava/lang/String;)V", 0);
        this.$mode = creationMode;
        this.$entries$delegate = mutableState;
        this.$ratio$delegate = mutableFloatState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
        invoke2(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        EditorSheetsKt.ParameterSheet$change(this.$mode, this.$entries$delegate, this.$ratio$delegate, p0, p1);
    }
}
