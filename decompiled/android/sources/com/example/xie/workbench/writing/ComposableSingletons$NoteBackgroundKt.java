package com.example.xie.workbench.writing;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.Glyph;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: NoteBackground.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComposableSingletons$NoteBackgroundKt {
    public static final ComposableSingletons$NoteBackgroundKt INSTANCE = new ComposableSingletons$NoteBackgroundKt();

    /* JADX INFO: renamed from: lambda$-521582482, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f2121lambda$521582482 = ComposableLambdaKt.composableLambdaInstance(-521582482, false, new Function2() { // from class: com.example.xie.workbench.writing.ComposableSingletons$NoteBackgroundKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$NoteBackgroundKt.lambda__521582482$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-521582482$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8679getLambda$521582482$app() {
        return f2121lambda$521582482;
    }

    static final Unit lambda__521582482$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C65@4130L38:NoteBackground.kt#ccbhr6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-521582482, i, -1, "com.example.xie.workbench.writing.ComposableSingletons$NoteBackgroundKt.lambda$-521582482.<anonymous> (NoteBackground.kt:65)");
            }
            ComponentsKt.m8572Symbolcf5BqRc(Glyph.CLOSE, null, 0L, "清除背景", composer, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
