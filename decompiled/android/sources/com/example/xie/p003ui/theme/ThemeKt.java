package com.example.xie.p003ui.theme;

import androidx.compose.foundation.OverscrollKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m444d2 = {"CloudSilverScheme", "Landroidx/compose/material3/ColorScheme;", "XieTheme", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class ThemeKt {
    private static final ColorScheme CloudSilverScheme;

    static final Unit XieTheme$lambda$1(Function2 function2, int i, Composer composer, int i2) {
        XieTheme(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static {
        long jM8550getBlue0d7_KjU = CloudColors.INSTANCE.m8550getBlue0d7_KjU();
        long jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8567getSurface0d7_KjU();
        long jM8551getBlueSoft0d7_KjU = CloudColors.INSTANCE.m8551getBlueSoft0d7_KjU();
        long jM8552getBlueStrong0d7_KjU = CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU();
        long jM8559getMuted0d7_KjU = CloudColors.INSTANCE.m8559getMuted0d7_KjU();
        long jM8567getSurface0d7_KjU2 = CloudColors.INSTANCE.m8567getSurface0d7_KjU();
        long jM8551getBlueSoft0d7_KjU2 = CloudColors.INSTANCE.m8551getBlueSoft0d7_KjU();
        long jM8557getInk0d7_KjU = CloudColors.INSTANCE.m8557getInk0d7_KjU();
        long jM8554getGreen0d7_KjU = CloudColors.INSTANCE.m8554getGreen0d7_KjU();
        long jM8549getBackground0d7_KjU = CloudColors.INSTANCE.m8549getBackground0d7_KjU();
        long jM8557getInk0d7_KjU2 = CloudColors.INSTANCE.m8557getInk0d7_KjU();
        long jM8567getSurface0d7_KjU3 = CloudColors.INSTANCE.m8567getSurface0d7_KjU();
        long jM8557getInk0d7_KjU3 = CloudColors.INSTANCE.m8557getInk0d7_KjU();
        long jM8549getBackground0d7_KjU2 = CloudColors.INSTANCE.m8549getBackground0d7_KjU();
        long jM8559getMuted0d7_KjU2 = CloudColors.INSTANCE.m8559getMuted0d7_KjU();
        long jM8559getMuted0d7_KjU3 = CloudColors.INSTANCE.m8559getMuted0d7_KjU();
        long jM8558getLine0d7_KjU = CloudColors.INSTANCE.m8558getLine0d7_KjU();
        CloudSilverScheme = ColorSchemeKt.m2543lightColorScheme_VG5OTI$default(jM8550getBlue0d7_KjU, jM8567getSurface0d7_KjU, jM8551getBlueSoft0d7_KjU, jM8552getBlueStrong0d7_KjU, 0L, jM8559getMuted0d7_KjU, jM8567getSurface0d7_KjU2, jM8551getBlueSoft0d7_KjU2, jM8557getInk0d7_KjU, jM8554getGreen0d7_KjU, 0L, 0L, 0L, jM8549getBackground0d7_KjU, jM8557getInk0d7_KjU2, jM8567getSurface0d7_KjU3, jM8557getInk0d7_KjU3, jM8549getBackground0d7_KjU2, jM8559getMuted0d7_KjU2, CloudColors.INSTANCE.m8550getBlue0d7_KjU(), 0L, 0L, CloudColors.INSTANCE.m8565getRed0d7_KjU(), CloudColors.INSTANCE.m8567getSurface0d7_KjU(), CloudColors.INSTANCE.m8566getRedSoft0d7_KjU(), 0L, jM8559getMuted0d7_KjU3, jM8558getLine0d7_KjU, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -231728112, 65535, null);
    }

    public static final void XieTheme(final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1818386573);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(XieTheme)N(content)37@1538L106,37@1475L169:Theme.kt#vwb4py");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(content) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1818386573, i2, -1, "com.example.xie.ui.theme.XieTheme (Theme.kt:34)");
            }
            CompositionLocalKt.CompositionLocalProvider(OverscrollKt.getLocalOverscrollFactory().provides(null), ComposableLambdaKt.rememberComposableLambda(1426018995, true, new Function2() { // from class: com.example.xie.ui.theme.ThemeKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.XieTheme$lambda$0(content, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.ui.theme.ThemeKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.XieTheme$lambda$1(content, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit XieTheme$lambda$0(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C38@1548L90:Theme.kt#vwb4py");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1426018995, i, -1, "com.example.xie.ui.theme.XieTheme.<anonymous> (Theme.kt:38)");
            }
            MaterialThemeKt.MaterialTheme(CloudSilverScheme, null, TypeKt.getTypography(), function2, composer, 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
