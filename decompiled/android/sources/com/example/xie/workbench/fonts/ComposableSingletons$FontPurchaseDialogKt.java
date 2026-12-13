package com.example.xie.workbench.fonts;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.workbench.localization.LocalizedUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FontPurchaseDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComposableSingletons$FontPurchaseDialogKt {
    public static final ComposableSingletons$FontPurchaseDialogKt INSTANCE = new ComposableSingletons$FontPurchaseDialogKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1833611289 = ComposableLambdaKt.composableLambdaInstance(1833611289, false, new Function3() { // from class: com.example.xie.workbench.fonts.ComposableSingletons$FontPurchaseDialogKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$FontPurchaseDialogKt.lambda_1833611289$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1833611289$app() {
        return lambda$1833611289;
    }

    static final Unit lambda_1833611289$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C53@3868L12:FontPurchaseDialog.kt#z4vgs6");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1833611289, i, -1, "com.example.xie.workbench.fonts.ComposableSingletons$FontPurchaseDialogKt.lambda$1833611289.<anonymous> (FontPurchaseDialog.kt:53)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("重新选择", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
