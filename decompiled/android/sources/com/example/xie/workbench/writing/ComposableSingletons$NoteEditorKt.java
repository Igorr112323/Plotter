package com.example.xie.workbench.writing;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.workbench.localization.LocalizedUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: NoteEditor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComposableSingletons$NoteEditorKt {
    public static final ComposableSingletons$NoteEditorKt INSTANCE = new ComposableSingletons$NoteEditorKt();
    private static Function2<Composer, Integer, Unit> lambda$1100791244 = ComposableLambdaKt.composableLambdaInstance(1100791244, false, new Function2() { // from class: com.example.xie.workbench.writing.ComposableSingletons$NoteEditorKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$NoteEditorKt.lambda_1100791244$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1100791244$app() {
        return lambda$1100791244;
    }

    static final Unit lambda_1100791244$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C46@2216L10:NoteEditor.kt#ccbhr6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1100791244, i, -1, "com.example.xie.workbench.writing.ComposableSingletons$NoteEditorKt.lambda$1100791244.<anonymous> (NoteEditor.kt:46)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("缩进", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
