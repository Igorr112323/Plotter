package com.example.xie.workbench.machine;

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

/* JADX INFO: compiled from: MotionUi.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComposableSingletons$MotionUiKt {
    public static final ComposableSingletons$MotionUiKt INSTANCE = new ComposableSingletons$MotionUiKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$195853562 = ComposableLambdaKt.composableLambdaInstance(195853562, false, new Function3() { // from class: com.example.xie.workbench.machine.ComposableSingletons$MotionUiKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MotionUiKt.lambda_195853562$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$285913852 = ComposableLambdaKt.composableLambdaInstance(285913852, false, new Function3() { // from class: com.example.xie.workbench.machine.ComposableSingletons$MotionUiKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MotionUiKt.lambda_285913852$lambda$1((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1346427263, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f2116lambda$1346427263 = ComposableLambdaKt.composableLambdaInstance(-1346427263, false, new Function2() { // from class: com.example.xie.workbench.machine.ComposableSingletons$MotionUiKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MotionUiKt.lambda__1346427263$lambda$2((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1346427263$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8674getLambda$1346427263$app() {
        return f2116lambda$1346427263;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$195853562$app() {
        return lambda$195853562;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$285913852$app() {
        return lambda$285913852;
    }

    static final Unit lambda__1346427263$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C19@754L13:MotionUi.kt#ip8mr");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1346427263, i, -1, "com.example.xie.workbench.machine.ComposableSingletons$MotionUiKt.lambda$-1346427263.<anonymous> (MotionUi.kt:19)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("更换书写笔", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_195853562$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C20@900L10:MotionUi.kt#ip8mr");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(195853562, i, -1, "com.example.xie.workbench.machine.ComposableSingletons$MotionUiKt.lambda$195853562.<anonymous> (MotionUi.kt:20)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("继续", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_285913852$lambda$1(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C21@1008L10:MotionUi.kt#ip8mr");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(285913852, i, -1, "com.example.xie.workbench.machine.ComposableSingletons$MotionUiKt.lambda$285913852.<anonymous> (MotionUi.kt:21)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("停止", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
