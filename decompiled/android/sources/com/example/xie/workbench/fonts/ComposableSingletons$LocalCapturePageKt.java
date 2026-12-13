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

/* JADX INFO: compiled from: LocalCapturePage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComposableSingletons$LocalCapturePageKt {
    public static final ComposableSingletons$LocalCapturePageKt INSTANCE = new ComposableSingletons$LocalCapturePageKt();

    /* JADX INFO: renamed from: lambda$-2085381748, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f2105lambda$2085381748 = ComposableLambdaKt.composableLambdaInstance(-2085381748, false, new Function3() { // from class: com.example.xie.workbench.fonts.ComposableSingletons$LocalCapturePageKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$LocalCapturePageKt.lambda__2085381748$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-175564043, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f2104lambda$175564043 = ComposableLambdaKt.composableLambdaInstance(-175564043, false, new Function3() { // from class: com.example.xie.workbench.fonts.ComposableSingletons$LocalCapturePageKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$LocalCapturePageKt.lambda__175564043$lambda$1((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-175564043$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8656getLambda$175564043$app() {
        return f2104lambda$175564043;
    }

    /* JADX INFO: renamed from: getLambda$-2085381748$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8657getLambda$2085381748$app() {
        return f2105lambda$2085381748;
    }

    static final Unit lambda__2085381748$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C51@2867L10:LocalCapturePage.kt#z4vgs6");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2085381748, i, -1, "com.example.xie.workbench.fonts.ComposableSingletons$LocalCapturePageKt.lambda$-2085381748.<anonymous> (LocalCapturePage.kt:51)");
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

    static final Unit lambda__175564043$lambda$1(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C52@2982L10:LocalCapturePage.kt#z4vgs6");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-175564043, i, -1, "com.example.xie.workbench.fonts.ComposableSingletons$LocalCapturePageKt.lambda$-175564043.<anonymous> (LocalCapturePage.kt:52)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("关闭", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
