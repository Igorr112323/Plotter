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

/* JADX INFO: compiled from: SpeedSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComposableSingletons$SpeedSettingsScreenKt {
    public static final ComposableSingletons$SpeedSettingsScreenKt INSTANCE = new ComposableSingletons$SpeedSettingsScreenKt();

    /* JADX INFO: renamed from: lambda$-1120099588, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f2063lambda$1120099588 = ComposableLambdaKt.composableLambdaInstance(-1120099588, false, new Function2() { // from class: com.example.xie.workbench.ComposableSingletons$SpeedSettingsScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$SpeedSettingsScreenKt.lambda__1120099588$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-589165979, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f2065lambda$589165979 = ComposableLambdaKt.composableLambdaInstance(-589165979, false, new Function3() { // from class: com.example.xie.workbench.ComposableSingletons$SpeedSettingsScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$SpeedSettingsScreenKt.lambda__589165979$lambda$1((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-562811173, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f2064lambda$562811173 = ComposableLambdaKt.composableLambdaInstance(-562811173, false, new Function3() { // from class: com.example.xie.workbench.ComposableSingletons$SpeedSettingsScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$SpeedSettingsScreenKt.lambda__562811173$lambda$2((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1120099588$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8598getLambda$1120099588$app() {
        return f2063lambda$1120099588;
    }

    /* JADX INFO: renamed from: getLambda$-562811173$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8599getLambda$562811173$app() {
        return f2064lambda$562811173;
    }

    /* JADX INFO: renamed from: getLambda$-589165979$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8600getLambda$589165979$app() {
        return f2065lambda$589165979;
    }

    static final Unit lambda__1120099588$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C96@5964L20:SpeedSettingsScreen.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1120099588, i, -1, "com.example.xie.workbench.ComposableSingletons$SpeedSettingsScreenKt.lambda$-1120099588.<anonymous> (SpeedSettingsScreen.kt:96)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("起笔 · 行笔 · 收笔", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__589165979$lambda$1(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C133@8598L10:SpeedSettingsScreen.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-589165979, i, -1, "com.example.xie.workbench.ComposableSingletons$SpeedSettingsScreenKt.lambda$-589165979.<anonymous> (SpeedSettingsScreen.kt:133)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("确定", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__562811173$lambda$2(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C136@8764L10:SpeedSettingsScreen.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-562811173, i, -1, "com.example.xie.workbench.ComposableSingletons$SpeedSettingsScreenKt.lambda$-562811173.<anonymous> (SpeedSettingsScreen.kt:136)");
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
