package com.example.xie.workbench.fonts;

import com.example.xie.workbench.writing.BundledFonts;
import com.example.xie.workbench.writing.GfontData;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FontWorkspace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
final /* synthetic */ class FontWorkspace$generateStyles$2$matches$1$1 extends FunctionReferenceImpl implements Function1<String, GfontData> {
    FontWorkspace$generateStyles$2$matches$1$1(Object obj) {
        super(1, obj, BundledFonts.class, "font", "font(Ljava/lang/String;)Lcom/example/xie/workbench/writing/GfontData;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final GfontData invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((BundledFonts) this.receiver).font(p0);
    }
}
