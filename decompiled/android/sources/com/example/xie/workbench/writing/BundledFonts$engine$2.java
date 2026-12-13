package com.example.xie.workbench.writing;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BundledFonts.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
final /* synthetic */ class BundledFonts$engine$2 extends FunctionReferenceImpl implements Function1<String, GfontData> {
    BundledFonts$engine$2(Object obj) {
        super(1, obj, BundledFonts.class, "font", "font(Ljava/lang/String;)Lcom/example/xie/workbench/writing/GfontData;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final GfontData invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((BundledFonts) this.receiver).font(p0);
    }
}
