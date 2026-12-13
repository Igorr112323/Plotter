package com.example.xie.workbench;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.localization.LocalizedUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComposableSingletons$FeedbackDialogKt {
    public static final ComposableSingletons$FeedbackDialogKt INSTANCE = new ComposableSingletons$FeedbackDialogKt();

    /* JADX INFO: renamed from: lambda$-1345398459, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f2054lambda$1345398459 = ComposableLambdaKt.composableLambdaInstance(-1345398459, false, new Function2() { // from class: com.example.xie.workbench.ComposableSingletons$FeedbackDialogKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$FeedbackDialogKt.lambda__1345398459$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-277719981, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f2055lambda$277719981 = ComposableLambdaKt.composableLambdaInstance(-277719981, false, new Function3() { // from class: com.example.xie.workbench.ComposableSingletons$FeedbackDialogKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$FeedbackDialogKt.lambda__277719981$lambda$1((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1345398459$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8589getLambda$1345398459$app() {
        return f2054lambda$1345398459;
    }

    /* JADX INFO: renamed from: getLambda$-277719981$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8590getLambda$277719981$app() {
        return f2055lambda$277719981;
    }

    static final Unit lambda__1345398459$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C74@3919L47:FeedbackDialog.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1345398459, i, -1, "com.example.xie.workbench.ComposableSingletons$FeedbackDialogKt.lambda$-1345398459.<anonymous> (FeedbackDialog.kt:74)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("请详细描述你遇到的问题，或者向我们提供意见和建议。", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__277719981$lambda$1(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C87@5277L10:FeedbackDialog.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-277719981, i, -1, "com.example.xie.workbench.ComposableSingletons$FeedbackDialogKt.lambda$-277719981.<anonymous> (FeedbackDialog.kt:87)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("取消", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
