package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: MachineScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
final /* synthetic */ class MachineScreenKt$WritingAreaMeasurementSheet$3$2$1$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    MachineScreenKt$WritingAreaMeasurementSheet$3$2$1$1(Object obj) {
        super(0, obj, WorkbenchState.class, "requireSvip", "requireSvip$app()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(((WorkbenchState) this.receiver).requireSvip$app());
    }
}
