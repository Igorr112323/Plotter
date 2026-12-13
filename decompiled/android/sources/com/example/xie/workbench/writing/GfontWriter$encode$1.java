package com.example.xie.workbench.writing;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GfontWriter.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class GfontWriter$encode$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public static final GfontWriter$encode$1 INSTANCE = new GfontWriter$encode$1();

    GfontWriter$encode$1() {
        super(0, FontWorkCancellationKt.class, "checkFontWorkCancellation", "checkFontWorkCancellation()V", 1);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        FontWorkCancellationKt.checkFontWorkCancellation();
    }
}
