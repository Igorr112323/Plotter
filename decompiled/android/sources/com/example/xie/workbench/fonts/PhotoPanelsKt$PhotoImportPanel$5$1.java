package com.example.xie.workbench.fonts;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoPanels.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
final /* synthetic */ class PhotoPanelsKt$PhotoImportPanel$5$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    PhotoPanelsKt$PhotoImportPanel$5$1(Object obj) {
        super(1, obj, FontWorkspace.class, "updateArticleTranscript", "updateArticleTranscript(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((FontWorkspace) this.receiver).updateArticleTranscript(p0);
    }
}
