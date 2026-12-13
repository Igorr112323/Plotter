package com.example.xie.workbench;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.workbench.localization.LocalizedUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccountScreens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComposableSingletons$AccountScreensKt {
    public static final ComposableSingletons$AccountScreensKt INSTANCE = new ComposableSingletons$AccountScreensKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$483782005 = ComposableLambdaKt.composableLambdaInstance(483782005, false, new Function3() { // from class: com.example.xie.workbench.ComposableSingletons$AccountScreensKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$AccountScreensKt.lambda_483782005$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$483782005$app() {
        return lambda$483782005;
    }

    static final Unit lambda_483782005$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C55@3216L10:AccountScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(483782005, i, -1, "com.example.xie.workbench.ComposableSingletons$AccountScreensKt.lambda$483782005.<anonymous> (AccountScreens.kt:55)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("重试", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
