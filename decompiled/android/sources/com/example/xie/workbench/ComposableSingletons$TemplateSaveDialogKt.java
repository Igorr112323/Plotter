package com.example.xie.workbench;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.workbench.localization.LocalizedUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: TemplateSaveDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComposableSingletons$TemplateSaveDialogKt {
    public static final ComposableSingletons$TemplateSaveDialogKt INSTANCE = new ComposableSingletons$TemplateSaveDialogKt();
    private static Function2<Composer, Integer, Unit> lambda$641698474 = ComposableLambdaKt.composableLambdaInstance(641698474, false, new Function2() { // from class: com.example.xie.workbench.ComposableSingletons$TemplateSaveDialogKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TemplateSaveDialogKt.lambda_641698474$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1842839817 = ComposableLambdaKt.composableLambdaInstance(1842839817, false, new Function2() { // from class: com.example.xie.workbench.ComposableSingletons$TemplateSaveDialogKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TemplateSaveDialogKt.lambda_1842839817$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1842839817$app() {
        return lambda$1842839817;
    }

    public final Function2<Composer, Integer, Unit> getLambda$641698474$app() {
        return lambda$641698474;
    }

    static final Unit lambda_1842839817$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C56@2780L15:TemplateSaveDialog.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1842839817, i, -1, "com.example.xie.workbench.ComposableSingletons$TemplateSaveDialogKt.lambda$1842839817.<anonymous> (TemplateSaveDialog.kt:56)");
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

    static final Unit lambda_641698474$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C56@2748L12:TemplateSaveDialog.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(641698474, i, -1, "com.example.xie.workbench.ComposableSingletons$TemplateSaveDialogKt.lambda$641698474.<anonymous> (TemplateSaveDialog.kt:56)");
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
}
