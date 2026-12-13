package com.example.xie.workbench;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PreviewViewport.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComposableSingletons$PreviewViewportKt {
    public static final ComposableSingletons$PreviewViewportKt INSTANCE = new ComposableSingletons$PreviewViewportKt();
    private static Function3<BoxScope, Composer, Integer, Unit> lambda$1935904682 = ComposableLambdaKt.composableLambdaInstance(1935904682, false, new Function3() { // from class: com.example.xie.workbench.ComposableSingletons$PreviewViewportKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$PreviewViewportKt.lambda_1935904682$lambda$0((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    public final Function3<BoxScope, Composer, Integer, Unit> getLambda$1935904682$app() {
        return lambda$1935904682;
    }

    static final Unit lambda_1935904682$lambda$0(BoxScope boxScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(boxScope, "<this>");
        ComposerKt.sourceInformation(composer, "C:PreviewViewport.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1935904682, i, -1, "com.example.xie.workbench.ComposableSingletons$PreviewViewportKt.lambda$1935904682.<anonymous> (PreviewViewport.kt:86)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
