package com.example.xie.workbench;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.MaterialTheme;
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

/* JADX INFO: compiled from: TemplateManagerDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComposableSingletons$TemplateManagerDialogKt {
    public static final ComposableSingletons$TemplateManagerDialogKt INSTANCE = new ComposableSingletons$TemplateManagerDialogKt();
    private static Function2<Composer, Integer, Unit> lambda$1152188799 = ComposableLambdaKt.composableLambdaInstance(1152188799, false, new Function2() { // from class: com.example.xie.workbench.ComposableSingletons$TemplateManagerDialogKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TemplateManagerDialogKt.lambda_1152188799$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1472333501, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f2067lambda$1472333501 = ComposableLambdaKt.composableLambdaInstance(-1472333501, false, new Function3() { // from class: com.example.xie.workbench.ComposableSingletons$TemplateManagerDialogKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$TemplateManagerDialogKt.lambda__1472333501$lambda$1((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-248160956, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f2068lambda$248160956 = ComposableLambdaKt.composableLambdaInstance(-248160956, false, new Function2() { // from class: com.example.xie.workbench.ComposableSingletons$TemplateManagerDialogKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TemplateManagerDialogKt.lambda__248160956$lambda$2((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1288452795, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f2066lambda$1288452795 = ComposableLambdaKt.composableLambdaInstance(-1288452795, false, new Function2() { // from class: com.example.xie.workbench.ComposableSingletons$TemplateManagerDialogKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TemplateManagerDialogKt.lambda__1288452795$lambda$3((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1288452795$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8601getLambda$1288452795$app() {
        return f2066lambda$1288452795;
    }

    /* JADX INFO: renamed from: getLambda$-1472333501$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8602getLambda$1472333501$app() {
        return f2067lambda$1472333501;
    }

    /* JADX INFO: renamed from: getLambda$-248160956$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8603getLambda$248160956$app() {
        return f2068lambda$248160956;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1152188799$app() {
        return lambda$1152188799;
    }

    static final Unit lambda_1152188799$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C68@3370L57:TemplateManagerDialog.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1152188799, i, -1, "com.example.xie.workbench.ComposableSingletons$TemplateManagerDialogKt.lambda$1152188799.<anonymous> (TemplateManagerDialog.kt:68)");
            }
            ComponentsKt.m8572Symbolcf5BqRc(Glyph.CLOSE, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), "关闭模版", composer, 3462, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1472333501$lambda$1(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C128@6606L10,128@6573L69:TemplateManagerDialog.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1472333501, i, -1, "com.example.xie.workbench.ComposableSingletons$TemplateManagerDialogKt.lambda$-1472333501.<anonymous> (TemplateManagerDialog.kt:128)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("确认", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelLarge(), false, composer, 6, 3072, 188414);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__248160956$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C166@8253L12:TemplateManagerDialog.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-248160956, i, -1, "com.example.xie.workbench.ComposableSingletons$TemplateManagerDialogKt.lambda$-248160956.<anonymous> (TemplateManagerDialog.kt:166)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("模版名称", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1288452795$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C167@8297L15:TemplateManagerDialog.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1288452795, i, -1, "com.example.xie.workbench.ComposableSingletons$TemplateManagerDialogKt.lambda$-1288452795.<anonymous> (TemplateManagerDialog.kt:167)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("请输入模版名称", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
