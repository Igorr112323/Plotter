package com.example.xie.workbench.table;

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

/* JADX INFO: compiled from: TableOpenSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComposableSingletons$TableOpenSheetKt {
    public static final ComposableSingletons$TableOpenSheetKt INSTANCE = new ComposableSingletons$TableOpenSheetKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$183163984 = ComposableLambdaKt.composableLambdaInstance(183163984, false, new Function3() { // from class: com.example.xie.workbench.table.ComposableSingletons$TableOpenSheetKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$TableOpenSheetKt.lambda_183163984$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$927307079 = ComposableLambdaKt.composableLambdaInstance(927307079, false, new Function3() { // from class: com.example.xie.workbench.table.ComposableSingletons$TableOpenSheetKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$TableOpenSheetKt.lambda_927307079$lambda$1((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1756550583, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f2118lambda$1756550583 = ComposableLambdaKt.composableLambdaInstance(-1756550583, false, new Function2() { // from class: com.example.xie.workbench.table.ComposableSingletons$TableOpenSheetKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TableOpenSheetKt.lambda__1756550583$lambda$2((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1513013720, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f2117lambda$1513013720 = ComposableLambdaKt.composableLambdaInstance(-1513013720, false, new Function2() { // from class: com.example.xie.workbench.table.ComposableSingletons$TableOpenSheetKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TableOpenSheetKt.lambda__1513013720$lambda$3((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-490274553, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f2119lambda$490274553 = ComposableLambdaKt.composableLambdaInstance(-490274553, false, new Function3() { // from class: com.example.xie.workbench.table.ComposableSingletons$TableOpenSheetKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$TableOpenSheetKt.lambda__490274553$lambda$4((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1513013720$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8676getLambda$1513013720$app() {
        return f2117lambda$1513013720;
    }

    /* JADX INFO: renamed from: getLambda$-1756550583$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8677getLambda$1756550583$app() {
        return f2118lambda$1756550583;
    }

    /* JADX INFO: renamed from: getLambda$-490274553$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8678getLambda$490274553$app() {
        return f2119lambda$490274553;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$183163984$app() {
        return lambda$183163984;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$927307079$app() {
        return lambda$927307079;
    }

    static final Unit lambda_183163984$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C192@9790L11:TableOpenSheet.kt#yxfje4");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(183163984, i, -1, "com.example.xie.workbench.table.ComposableSingletons$TableOpenSheetKt.lambda$183163984.<anonymous> (TableOpenSheet.kt:192)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("上一页", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_927307079$lambda$1(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C194@9965L11:TableOpenSheet.kt#yxfje4");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(927307079, i, -1, "com.example.xie.workbench.table.ComposableSingletons$TableOpenSheetKt.lambda$927307079.<anonymous> (TableOpenSheet.kt:194)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("下一页", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1513013720$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C197@10195L22:TableOpenSheet.kt#yxfje4");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1513013720, i, -1, "com.example.xie.workbench.table.ComposableSingletons$TableOpenSheetKt.lambda$-1513013720.<anonymous> (TableOpenSheet.kt:197)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("留空导入全部，如 1、3-5", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1756550583$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C197@10168L12:TableOpenSheet.kt#yxfje4");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1756550583, i, -1, "com.example.xie.workbench.table.ComposableSingletons$TableOpenSheetKt.lambda$-1756550583.<anonymous> (TableOpenSheet.kt:197)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("页码范围", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__490274553$lambda$4(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C198@10393L12:TableOpenSheet.kt#yxfje4");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-490274553, i, -1, "com.example.xie.workbench.table.ComposableSingletons$TableOpenSheetKt.lambda$-490274553.<anonymous> (TableOpenSheet.kt:198)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("取消框选", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
