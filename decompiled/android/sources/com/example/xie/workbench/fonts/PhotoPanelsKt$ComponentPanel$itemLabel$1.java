package com.example.xie.workbench.fonts;

import com.example.xie.workbench.localization.UiCatalog;
import com.example.xie.workbench.localization.UiLanguage;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoPanels.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
final /* synthetic */ class PhotoPanelsKt$ComponentPanel$itemLabel$1 extends FunctionReferenceImpl implements Function1<String, String> {
    final /* synthetic */ UiCatalog $catalog;
    final /* synthetic */ UiLanguage $language;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PhotoPanelsKt$ComponentPanel$itemLabel$1(UiCatalog uiCatalog, UiLanguage uiLanguage) {
        super(1, Intrinsics.Kotlin.class, "tr", "ComponentPanel$tr(Lcom/example/xie/workbench/localization/UiCatalog;Lcom/example/xie/workbench/localization/UiLanguage;Ljava/lang/String;)Ljava/lang/String;", 0);
        this.$catalog = uiCatalog;
        this.$language = uiLanguage;
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String p0) {
        String ComponentPanel$tr;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ComponentPanel$tr = PhotoPanelsKt.ComponentPanel$tr(this.$catalog, this.$language, p0);
        return ComponentPanel$tr;
    }
}
