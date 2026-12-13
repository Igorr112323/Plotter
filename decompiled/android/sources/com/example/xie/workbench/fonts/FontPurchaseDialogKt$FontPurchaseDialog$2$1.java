package com.example.xie.workbench.fonts;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: FontPurchaseDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
final /* synthetic */ class FontPurchaseDialogKt$FontPurchaseDialog$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    FontPurchaseDialogKt$FontPurchaseDialog$2$1(Object obj) {
        super(0, obj, FontWorkspace.class, "closeFontPurchase", "closeFontPurchase()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((FontWorkspace) this.receiver).closeFontPurchase();
    }
}
