package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: WorkbenchApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
final /* synthetic */ class WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$11$1 extends FunctionReferenceImpl implements Function0<Unit> {
    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$11$1(Object obj) {
        super(0, obj, WorkbenchState.class, "back", "back()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((WorkbenchState) this.receiver).back();
    }
}
