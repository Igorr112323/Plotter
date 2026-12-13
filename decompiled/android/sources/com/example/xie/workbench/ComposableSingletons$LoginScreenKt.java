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

/* JADX INFO: compiled from: LoginScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComposableSingletons$LoginScreenKt {
    public static final ComposableSingletons$LoginScreenKt INSTANCE = new ComposableSingletons$LoginScreenKt();

    /* JADX INFO: renamed from: lambda$-38984093, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f2060lambda$38984093 = ComposableLambdaKt.composableLambdaInstance(-38984093, false, new Function2() { // from class: com.example.xie.workbench.ComposableSingletons$LoginScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$LoginScreenKt.lambda__38984093$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1997582580, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f2059lambda$1997582580 = ComposableLambdaKt.composableLambdaInstance(-1997582580, false, new Function2() { // from class: com.example.xie.workbench.ComposableSingletons$LoginScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$LoginScreenKt.lambda__1997582580$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1271092751, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f2058lambda$1271092751 = ComposableLambdaKt.composableLambdaInstance(-1271092751, false, new Function3() { // from class: com.example.xie.workbench.ComposableSingletons$LoginScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$LoginScreenKt.lambda__1271092751$lambda$2((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1349439066 = ComposableLambdaKt.composableLambdaInstance(1349439066, false, new Function3() { // from class: com.example.xie.workbench.ComposableSingletons$LoginScreenKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$LoginScreenKt.lambda_1349439066$lambda$3((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1271092751$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8593getLambda$1271092751$app() {
        return f2058lambda$1271092751;
    }

    /* JADX INFO: renamed from: getLambda$-1997582580$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8594getLambda$1997582580$app() {
        return f2059lambda$1997582580;
    }

    /* JADX INFO: renamed from: getLambda$-38984093$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8595getLambda$38984093$app() {
        return f2060lambda$38984093;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1349439066$app() {
        return lambda$1349439066;
    }

    static final Unit lambda__38984093$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C85@4775L14:LoginScreen.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-38984093, i, -1, "com.example.xie.workbench.ComposableSingletons$LoginScreenKt.lambda$-38984093.<anonymous> (LoginScreen.kt:85)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("请输入用户名", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1997582580$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C95@5856L13:LoginScreen.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1997582580, i, -1, "com.example.xie.workbench.ComposableSingletons$LoginScreenKt.lambda$-1997582580.<anonymous> (LoginScreen.kt:95)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("请输入密码", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1271092751$lambda$2(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C132@9185L10:LoginScreen.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1271092751, i, -1, "com.example.xie.workbench.ComposableSingletons$LoginScreenKt.lambda$-1271092751.<anonymous> (LoginScreen.kt:132)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("注册", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1349439066$lambda$3(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C133@9327L12:LoginScreen.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1349439066, i, -1, "com.example.xie.workbench.ComposableSingletons$LoginScreenKt.lambda$1349439066.<anonymous> (LoginScreen.kt:133)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("忘记密码", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
