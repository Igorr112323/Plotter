package com.example.xie.workbench;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.p003ui.theme.CloudColors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MembershipContent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComposableSingletons$MembershipContentKt {
    public static final ComposableSingletons$MembershipContentKt INSTANCE = new ComposableSingletons$MembershipContentKt();

    /* JADX INFO: renamed from: lambda$-2056516242, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f2062lambda$2056516242 = ComposableLambdaKt.composableLambdaInstance(-2056516242, false, new Function2() { // from class: com.example.xie.workbench.ComposableSingletons$MembershipContentKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MembershipContentKt.lambda__2056516242$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-2056516242$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8597getLambda$2056516242$app() {
        return f2062lambda$2056516242;
    }

    static final Unit lambda__2056516242$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C109@7439L36:MembershipContent.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2056516242, i, -1, "com.example.xie.workbench.ComposableSingletons$MembershipContentKt.lambda$-2056516242.<anonymous> (MembershipContent.kt:109)");
            }
            ComponentsKt.m8572Symbolcf5BqRc(Glyph.INFO, null, CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), null, composer, 390, 10);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
