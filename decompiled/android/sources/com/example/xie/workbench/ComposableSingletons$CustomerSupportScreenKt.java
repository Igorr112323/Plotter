package com.example.xie.workbench;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.workbench.localization.LocalizedUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomerSupportScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComposableSingletons$CustomerSupportScreenKt {
    public static final ComposableSingletons$CustomerSupportScreenKt INSTANCE = new ComposableSingletons$CustomerSupportScreenKt();

    /* JADX INFO: renamed from: lambda$-2006236610, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f2039lambda$2006236610 = ComposableLambdaKt.composableLambdaInstance(-2006236610, false, new Function2() { // from class: com.example.xie.workbench.ComposableSingletons$CustomerSupportScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CustomerSupportScreenKt.lambda__2006236610$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$110042947 = ComposableLambdaKt.composableLambdaInstance(110042947, false, new Function3() { // from class: com.example.xie.workbench.ComposableSingletons$CustomerSupportScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$CustomerSupportScreenKt.lambda_110042947$lambda$1((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-2006236610$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8574getLambda$2006236610$app() {
        return f2039lambda$2006236610;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$110042947$app() {
        return lambda$110042947;
    }

    static final Unit lambda__2006236610$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C89@5639L16:CustomerSupportScreen.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2006236610, i, -1, "com.example.xie.workbench.ComposableSingletons$CustomerSupportScreenKt.lambda$-2006236610.<anonymous> (CustomerSupportScreen.kt:89)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("请告诉我你的问题", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_110042947$lambda$1(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C93@6227L10:CustomerSupportScreen.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(110042947, i, -1, "com.example.xie.workbench.ComposableSingletons$CustomerSupportScreenKt.lambda$110042947.<anonymous> (CustomerSupportScreen.kt:93)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("发送", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
