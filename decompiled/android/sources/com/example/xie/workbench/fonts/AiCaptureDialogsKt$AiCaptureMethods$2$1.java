package com.example.xie.workbench.fonts;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AiCaptureDialogs.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
final /* synthetic */ class AiCaptureDialogsKt$AiCaptureMethods$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ AiCaptureMethod $method;
    final /* synthetic */ MutableState<String> $opened$delegate;

    /* JADX INFO: renamed from: $w */
    final /* synthetic */ FontWorkspace f247$w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AiCaptureDialogsKt$AiCaptureMethods$2$1(FontWorkspace fontWorkspace, AiCaptureMethod aiCaptureMethod, MutableState<String> mutableState) {
        super(0, Intrinsics.Kotlin.class, "close", "AiCaptureMethods$close(Lcom/example/xie/workbench/fonts/FontWorkspace;Lcom/example/xie/workbench/fonts/AiCaptureMethod;Landroidx/compose/runtime/MutableState;)V", 0);
        this.f247$w = fontWorkspace;
        this.$method = aiCaptureMethod;
        this.$opened$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AiCaptureDialogsKt.AiCaptureMethods$close(this.f247$w, this.$method, this.$opened$delegate);
    }
}
