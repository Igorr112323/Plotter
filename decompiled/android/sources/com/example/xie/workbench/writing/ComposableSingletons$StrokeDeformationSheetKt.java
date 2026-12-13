package com.example.xie.workbench.writing;

import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.material3.SliderState;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* JADX INFO: compiled from: StrokeDeformationSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComposableSingletons$StrokeDeformationSheetKt {
    public static final ComposableSingletons$StrokeDeformationSheetKt INSTANCE = new ComposableSingletons$StrokeDeformationSheetKt();
    private static Function3<SliderState, Composer, Integer, Unit> lambda$788173824 = ComposableLambdaKt.composableLambdaInstance(788173824, false, new Function3() { // from class: com.example.xie.workbench.writing.ComposableSingletons$StrokeDeformationSheetKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$StrokeDeformationSheetKt.lambda_788173824$lambda$1((SliderState) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    public final Function3<SliderState, Composer, Integer, Unit> getLambda$788173824$app() {
        return lambda$788173824;
    }

    static final Unit lambda_788173824$lambda$1(SliderState sliderState, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(sliderState, "sliderState");
        ComposerKt.sourceInformation(composer, "CN(sliderState)50@2934L398,50@2907L426:StrokeDeformationSheet.kt#ccbhr6");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composer.changed(sliderState) : composer.changedInstance(sliderState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(788173824, i2, -1, "com.example.xie.workbench.writing.ComposableSingletons$StrokeDeformationSheetKt.lambda$788173824.<anonymous> (StrokeDeformationSheet.kt:50)");
            }
            int i3 = i2;
            SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1520803630, "CC(remember):StrokeDeformationSheet.kt#9igjgp");
            C2199x76658ff3 c2199x76658ff3RememberedValue = composer.rememberedValue();
            if (c2199x76658ff3RememberedValue == Composer.INSTANCE.getEmpty()) {
                c2199x76658ff3RememberedValue = new Function3<DrawScope, Offset, Color, Unit>() { // from class: com.example.xie.workbench.writing.ComposableSingletons$StrokeDeformationSheetKt$lambda$788173824$1$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope, Offset offset, Color color) {
                        m8680invokewPWG1Vc(drawScope, offset.m5131unboximpl(), color.m5376unboximpl());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke-wPWG1Vc, reason: not valid java name */
                    public final void m8680invokewPWG1Vc(DrawScope Track, long j, long j2) {
                        Intrinsics.checkNotNullParameter(Track, "$this$Track");
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (Track.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) / 2.0f;
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (Track.mo5940getSizeNHjbRc() >> 32)) - (2.0f * fIntBitsToFloat);
                        if (fIntBitsToFloat2 <= 0.0f || MathKt.roundToInt(((Float.intBitsToFloat((int) (j >> 32)) - fIntBitsToFloat) / fIntBitsToFloat2) * 100.0f) % 10 != 0) {
                            return;
                        }
                        DrawScope.m5921drawCircleVaOC9Bg$default(Track, j2, Track.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(1.0f)), j, 0.0f, null, null, 0, 120, null);
                    }
                };
                composer.updateRememberedValue(c2199x76658ff3RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            sliderDefaults.m3149Track4EFweAY(sliderState, (Modifier) null, false, (SliderColors) null, (Function2<? super DrawScope, ? super Offset, Unit>) null, (Function3<? super DrawScope, ? super Offset, ? super Color, Unit>) c2199x76658ff3RememberedValue, 0.0f, 0.0f, composer, 100859904 | SliderState.$stable | (i3 & 14), 222);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
