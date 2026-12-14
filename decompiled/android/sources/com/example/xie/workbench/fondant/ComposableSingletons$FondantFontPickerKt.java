package com.example.xie.workbench.fondant;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.workbench.localization.LocalizedUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: FondantFontPicker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComposableSingletons$FondantFontPickerKt {
    public static final ComposableSingletons$FondantFontPickerKt INSTANCE = new ComposableSingletons$FondantFontPickerKt();
    private static Function2<Composer, Integer, Unit> lambda$1113683468 = ComposableLambdaKt.composableLambdaInstance(1113683468, false, new Function2() { // from class: com.example.xie.workbench.fondant.ComposableSingletons$FondantFontPickerKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$FondantFontPickerKt.lambda_1113683468$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1113683468$app() {
        return lambda$1113683468;
    }

    static final Unit lambda_1113683468$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C42@2333L12:FondantFontPicker.kt#pfrg1e");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1113683468, i, -1, "com.example.xie.workbench.fondant.ComposableSingletons$FondantFontPickerKt.lambda$1113683468.<anonymous> (FondantFontPicker.kt:42)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("搜索字体", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
