package com.example.xie.workbench.machine;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.workbench.localization.LocalizedUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsbMachineScreens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComposableSingletons$UsbMachineScreensKt {
    public static final ComposableSingletons$UsbMachineScreensKt INSTANCE = new ComposableSingletons$UsbMachineScreensKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1463841032 = ComposableLambdaKt.composableLambdaInstance(1463841032, false, new Function3() { // from class: com.example.xie.workbench.machine.ComposableSingletons$UsbMachineScreensKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$UsbMachineScreensKt.lambda_1463841032$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1463841032$app() {
        return lambda$1463841032;
    }

    static final Unit lambda_1463841032$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C81@4436L12:UsbMachineScreens.kt#ip8mr");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1463841032, i, -1, "com.example.xie.workbench.machine.ComposableSingletons$UsbMachineScreensKt.lambda$1463841032.<anonymous> (UsbMachineScreens.kt:81)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("取消搜索", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
