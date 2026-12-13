package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: WorkbenchState.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
final /* synthetic */ class WorkbenchState$initializeFonts$1$4 extends FunctionReferenceImpl implements Function0<Unit> {
    WorkbenchState$initializeFonts$1$4(Object obj) {
        super(0, obj, WorkbenchState.class, "refreshInstalledFonts", "refreshInstalledFonts()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((WorkbenchState) this.receiver).refreshInstalledFonts();
    }
}
