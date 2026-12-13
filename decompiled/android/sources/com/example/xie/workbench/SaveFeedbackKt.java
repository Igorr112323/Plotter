package com.example.xie.workbench;

import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.LiveRegionMode;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.SaveFeedbackState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.opencv.videoio.Videoio;

/* compiled from: SaveFeedback.kt */
@Metadata(m443d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u001a2\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\bH\u0001¢\u0006\u0002\u0010\t¨\u0006\n²\u0006\f\u0010\u000b\u001a\u0004\u0018\u00010\fX\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u008e\u0002"}, m444d2 = {"SaveActionArea", "", "feedback", "Lcom/example/xie/workbench/SaveFeedbackState;", "successText", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lcom/example/xie/workbench/SaveFeedbackState;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "app", "shown", "Lcom/example/xie/workbench/SaveFeedbackState$Notice;", "visible", ""}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class SaveFeedbackKt {
    static final Unit SaveActionArea$lambda$13(SaveFeedbackState saveFeedbackState, String str, Function2 function2, int i, int i2, Composer composer, int i3) {
        SaveActionArea(saveFeedbackState, str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SaveActionArea(final com.example.xie.workbench.SaveFeedbackState r28, java.lang.String r29, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.runtime.Composer r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 808
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.SaveFeedbackKt.SaveActionArea(com.example.xie.workbench.SaveFeedbackState, java.lang.String, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final SaveFeedbackState.Notice SaveActionArea$lambda$1(MutableState<SaveFeedbackState.Notice> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean SaveActionArea$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SaveActionArea$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit SaveActionArea$lambda$12$lambda$11$lambda$10(final String str, final MutableState mutableState, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C60@2716L38,60@2756L259,59@2555L460:SaveFeedback.kt#o00eoc");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2143470088, i, -1, "com.example.xie.workbench.SaveActionArea.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SaveFeedback.kt:59)");
        }
        long m8567getSurface0d7_KjU = CloudColors.INSTANCE.m8567getSurface0d7_KjU();
        RoundedCornerShape m1755RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C0747Dp.m8149constructorimpl(12.0f));
        float m8149constructorimpl = C0747Dp.m8149constructorimpl(2.0f);
        Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "save_feedback");
        ComposerKt.sourceInformationMarkerStart(composer, 1709553278, "CC(remember):SaveFeedback.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.example.xie.workbench.SaveFeedbackKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SaveFeedbackKt.SaveActionArea$lambda$12$lambda$11$lambda$10$lambda$8$lambda$7((SemanticsPropertyReceiver) obj);
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        SurfaceKt.m3198SurfaceT9BRK9s(SemanticsModifierKt.semantics$default(testTag, false, (Function1) rememberedValue, 1, null), m1755RoundedCornerShape0680j_4, m8567getSurface0d7_KjU, 0L, 0.0f, m8149constructorimpl, null, ComposableLambdaKt.rememberComposableLambda(-309790211, true, new Function2() { // from class: com.example.xie.workbench.SaveFeedbackKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SaveFeedbackKt.SaveActionArea$lambda$12$lambda$11$lambda$10$lambda$9(str, mutableState, (Composer) obj, ((Integer) obj2).intValue());
            }
        }, composer, 54), composer, 12779904, 88);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit SaveActionArea$lambda$12$lambda$11$lambda$10$lambda$8$lambda$7(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.m7386setLiveRegionhR3wRGc(semantics, LiveRegionMode.INSTANCE.m7360getPolite0phEisY());
        return Unit.INSTANCE;
    }

    static final Unit SaveActionArea$lambda$12$lambda$11$lambda$10$lambda$9(String str, MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C63@2975L10,61@2778L219:SaveFeedback.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-309790211, i, -1, "com.example.xie.workbench.SaveActionArea.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SaveFeedback.kt:61)");
            }
            SaveFeedbackState.Notice SaveActionArea$lambda$1 = SaveActionArea$lambda$1(mutableState);
            LocalizedUiKt.m8673UiTextIbK3jfQ((SaveActionArea$lambda$1 == null || !SaveActionArea$lambda$1.getSaved()) ? "保存失败" : str, PaddingKt.m1448paddingVpY3zN4(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(20.0f), C0747Dp.m8149constructorimpl(10.0f)), CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), false, composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
