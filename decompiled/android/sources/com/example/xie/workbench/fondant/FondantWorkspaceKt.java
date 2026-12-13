package com.example.xie.workbench.fondant;

import com.example.xie.workbench.OpenFonts;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FondantWorkspace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0002"}, m444d2 = {"migrateOpenFont", "Lcom/example/xie/workbench/fondant/FondantWorkspace;", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class FondantWorkspaceKt {
    public static final FondantWorkspace migrateOpenFont(FondantWorkspace fondantWorkspace) {
        String str;
        Intrinsics.checkNotNullParameter(fondantWorkspace, "<this>");
        if (Intrinsics.areEqual(fondantWorkspace.getFont(), "serif")) {
            str = "lxgw_wenkai";
        } else {
            if (!Intrinsics.areEqual(fondantWorkspace.getFont(), "sans-serif") && !StringsKt.startsWith$default(fondantWorkspace.getFont(), "system:", false, 2, (Object) null)) {
                return fondantWorkspace;
            }
            str = "noto_sans_sc";
        }
        return FondantWorkspace.copy$default(fondantWorkspace, null, null, false, 0, 0, false, "open:".concat(str), OpenFonts.INSTANCE.face(str).getName(), 0.0f, 0.0f, false, null, 0, 0, 0.0f, 0.0f, 0.0f, false, false, null, null, 0.0f, 0.0f, false, 0.0f, 33554239, null);
    }
}
