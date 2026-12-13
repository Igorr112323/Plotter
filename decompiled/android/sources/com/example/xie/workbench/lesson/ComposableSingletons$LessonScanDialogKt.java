package com.example.xie.workbench.lesson;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.Glyph;
import com.example.xie.workbench.localization.LocalizedUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LessonScanDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComposableSingletons$LessonScanDialogKt {
    public static final ComposableSingletons$LessonScanDialogKt INSTANCE = new ComposableSingletons$LessonScanDialogKt();
    private static Function2<Composer, Integer, Unit> lambda$2051810075 = ComposableLambdaKt.composableLambdaInstance(2051810075, false, new Function2() { // from class: com.example.xie.workbench.lesson.ComposableSingletons$LessonScanDialogKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$LessonScanDialogKt.lambda_2051810075$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1085882972 = ComposableLambdaKt.composableLambdaInstance(1085882972, false, new Function3() { // from class: com.example.xie.workbench.lesson.ComposableSingletons$LessonScanDialogKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$LessonScanDialogKt.lambda_1085882972$lambda$1((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1094146038, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f2111lambda$1094146038 = ComposableLambdaKt.composableLambdaInstance(-1094146038, false, new Function3() { // from class: com.example.xie.workbench.lesson.ComposableSingletons$LessonScanDialogKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$LessonScanDialogKt.lambda__1094146038$lambda$2((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-236640671, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f2112lambda$236640671 = ComposableLambdaKt.composableLambdaInstance(-236640671, false, new Function3() { // from class: com.example.xie.workbench.lesson.ComposableSingletons$LessonScanDialogKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$LessonScanDialogKt.lambda__236640671$lambda$3((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1094146038$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8664getLambda$1094146038$app() {
        return f2111lambda$1094146038;
    }

    /* JADX INFO: renamed from: getLambda$-236640671$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8665getLambda$236640671$app() {
        return f2112lambda$236640671;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1085882972$app() {
        return lambda$1085882972;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2051810075$app() {
        return lambda$2051810075;
    }

    static final Unit lambda_2051810075$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C90@4153L55:LessonScanDialog.kt#l1jo0e");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2051810075, i, -1, "com.example.xie.workbench.lesson.ComposableSingletons$LessonScanDialogKt.lambda$2051810075.<anonymous> (LessonScanDialog.kt:90)");
            }
            ComponentsKt.m8572Symbolcf5BqRc(Glyph.CLOSE, null, CloudColors.INSTANCE.m8557getInk0d7_KjU(), "关闭扫描", composer, 3462, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1085882972$lambda$1(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C96@4613L10:LessonScanDialog.kt#l1jo0e");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1085882972, i, -1, "com.example.xie.workbench.lesson.ComposableSingletons$LessonScanDialogKt.lambda$1085882972.<anonymous> (LessonScanDialog.kt:96)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("旋转", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1094146038$lambda$2(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C118@6045L12:LessonScanDialog.kt#l1jo0e");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1094146038, i, -1, "com.example.xie.workbench.lesson.ComposableSingletons$LessonScanDialogKt.lambda$-1094146038.<anonymous> (LessonScanDialog.kt:118)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("整张照片", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__236640671$lambda$3(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C120@6183L12:LessonScanDialog.kt#l1jo0e");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-236640671, i, -1, "com.example.xie.workbench.lesson.ComposableSingletons$LessonScanDialogKt.lambda$-236640671.<anonymous> (LessonScanDialog.kt:120)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("调整四角", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
