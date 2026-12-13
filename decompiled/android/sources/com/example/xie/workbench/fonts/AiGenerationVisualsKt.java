package com.example.xie.workbench.fonts;

import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.Size;
import androidx.compose.p000ui.graphics.AndroidPath_androidKt;
import androidx.compose.p000ui.graphics.Brush;
import androidx.compose.p000ui.graphics.ClipOp;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.Path;
import androidx.compose.p000ui.graphics.StrokeCap;
import androidx.compose.p000ui.graphics.StrokeJoin;
import androidx.compose.p000ui.graphics.drawscope.DrawContext;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.Stroke;
import androidx.compose.p000ui.semantics.ProgressBarRangeInfo;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.core.app.NotificationCompat;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.opencv.videoio.Videoio;

/* compiled from: AiGenerationVisuals.kt */
@Metadata(m443d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a9\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0001¢\u0006\u0002\u0010\u000b\u001a\u0015\u0010\f\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0003¢\u0006\u0002\u0010\r¨\u0006\u000e²\u0006\n\u0010\u000f\u001a\u00020\nX\u008a\u008e\u0002"}, m444d2 = {"AiGenerationProgress", "", "visual", "Lcom/example/xie/workbench/fonts/AiGenerationVisualState;", "styleCount", "", NotificationCompat.CATEGORY_PROGRESS, "modifier", "Landroidx/compose/ui/Modifier;", "cancelling", "", "(Lcom/example/xie/workbench/fonts/AiGenerationVisualState;IILandroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "AiGenerationIcon", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "app", "animationsEnabled"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class AiGenerationVisualsKt {
    static final Unit AiGenerationIcon$lambda$21(Modifier modifier, int i, Composer composer, int i2) {
        AiGenerationIcon(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AiGenerationProgress$lambda$15(AiGenerationVisualState aiGenerationVisualState, int i, int i2, Modifier modifier, boolean z, int i3, int i4, Composer composer, int i5) {
        AiGenerationProgress(aiGenerationVisualState, i, i2, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x029b, code lost:
    
        if (r2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L104;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AiGenerationProgress(final com.example.xie.workbench.fonts.AiGenerationVisualState r35, final int r36, final int r37, androidx.compose.p000ui.Modifier r38, boolean r39, androidx.compose.runtime.Composer r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 1157
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.AiGenerationVisualsKt.AiGenerationProgress(com.example.xie.workbench.fonts.AiGenerationVisualState, int, int, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AiGenerationProgress$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AiGenerationProgress$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.example.xie.workbench.fonts.AiGenerationVisualsKt$AiGenerationProgress$1$1$observer$1] */
    static final DisposableEffectResult AiGenerationProgress$lambda$5$lambda$4(final ContentResolver contentResolver, final MutableState mutableState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final Handler handler = new Handler(Looper.getMainLooper());
        final ?? r0 = new ContentObserver(handler) { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$AiGenerationProgress$1$1$observer$1
            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange) {
                AiGenerationVisualsKt.AiGenerationProgress$lambda$2(mutableState, ValueAnimator.areAnimatorsEnabled());
            }
        };
        contentResolver.registerContentObserver(Settings.Global.getUriFor("animator_duration_scale"), false, (ContentObserver) r0);
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$AiGenerationProgress$lambda$5$lambda$4$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                contentResolver.unregisterContentObserver(r0);
            }
        };
    }

    static final Unit AiGenerationProgress$lambda$14$lambda$8$lambda$7(String str, int i, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        SemanticsPropertiesKt.setProgressBarRangeInfo(semantics, new ProgressBarRangeInfo(RangesKt.coerceIn(i, 0, 100) / 100.0f, RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
        return Unit.INSTANCE;
    }

    /* renamed from: AiGenerationProgress$lambda$14$lambda$12$lambda$11$lambda$10$light */
    private static final void m262x4af609e6(DrawScope drawScope, float f, float f2, float f3, float f4, float f5) {
        DrawScope.m5920drawCircleV9BoPsw$default(drawScope, Brush.Companion.m5317radialGradientP_VxKs$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5356boximpl(Color.m5365copywmQWz5c$default(ColorKt.Color(4285528575L), f5 * 0.8627451f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m5356boximpl(Color.INSTANCE.m5401getTransparent0d7_KjU())}), Offset.m5113constructorimpl((Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f) & BodyPartID.bodyIdMax)), f4, 0, 8, (Object) null), f4, Offset.m5113constructorimpl((Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f) & BodyPartID.bodyIdMax)), 0.0f, null, null, 0, 120, null);
        DrawScope.m5921drawCircleVaOC9Bg$default(drawScope, Color.m5365copywmQWz5c$default(ColorKt.Color(4292607999L), f5, 0.0f, 0.0f, 0.0f, 14, null), Math.max(f2, f4 / 5.0f), Offset.m5113constructorimpl((Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f) & BodyPartID.bodyIdMax)), 0.0f, null, null, 0, 120, null);
    }

    private static final void AiGenerationIcon(final Modifier modifier, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(47744309);
        ComposerKt.sourceInformation(startRestartGroup, "C(AiGenerationIcon)N(modifier)119@6188L971,119@6171L988:AiGenerationVisuals.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(47744309, i2, -1, "com.example.xie.workbench.fonts.AiGenerationIcon (AiGenerationVisuals.kt:118)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1362355680, "CC(remember):AiGenerationVisuals.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AiGenerationVisualsKt.AiGenerationIcon$lambda$20$lambda$19((DrawScope) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            CanvasKt.Canvas(modifier, (Function1) rememberedValue, startRestartGroup, (i2 & 14) | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiGenerationVisualsKt.AiGenerationIcon$lambda$21(Modifier.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit AiGenerationIcon$lambda$20$lambda$19(DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long m5113constructorimpl = Offset.m5113constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) * 0.5f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) * 0.04f) & BodyPartID.bodyIdMax));
        long m5113constructorimpl2 = Offset.m5113constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) * 0.94f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) * 0.27f) & BodyPartID.bodyIdMax));
        int i = (int) (m5113constructorimpl2 >> 32);
        float intBitsToFloat = Float.intBitsToFloat(i);
        long m5113constructorimpl3 = Offset.m5113constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) * 0.73f) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(intBitsToFloat) << 32));
        int i2 = (int) (m5113constructorimpl >> 32);
        float intBitsToFloat2 = Float.intBitsToFloat(i2);
        long m5113constructorimpl4 = Offset.m5113constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) * 0.96f) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(intBitsToFloat2) << 32));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) * 0.06f;
        int i3 = (int) (m5113constructorimpl2 & BodyPartID.bodyIdMax);
        long m5113constructorimpl5 = Offset.m5113constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat(i3)) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(intBitsToFloat3) << 32));
        int i4 = (int) (m5113constructorimpl5 >> 32);
        float intBitsToFloat4 = Float.intBitsToFloat(i4);
        long m5113constructorimpl6 = Offset.m5113constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (m5113constructorimpl3 & BodyPartID.bodyIdMax))) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(intBitsToFloat4) << 32));
        float intBitsToFloat5 = Float.intBitsToFloat(i2);
        long m5113constructorimpl7 = Offset.m5113constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) * 0.5f) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(intBitsToFloat5) << 32));
        DrawScope.m5930drawPathLG529CI$default(Canvas, AiGenerationIcon$lambda$20$lambda$19$face(CollectionsKt.listOf((Object[]) new Offset[]{Offset.m5110boximpl(m5113constructorimpl), Offset.m5110boximpl(m5113constructorimpl2), Offset.m5110boximpl(m5113constructorimpl7), Offset.m5110boximpl(m5113constructorimpl5)})), Color.m5365copywmQWz5c$default(ColorKt.Color(4279322088L), 0.07058824f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, null, null, 0, 60, null);
        DrawScope.m5930drawPathLG529CI$default(Canvas, AiGenerationIcon$lambda$20$lambda$19$face(CollectionsKt.listOf((Object[]) new Offset[]{Offset.m5110boximpl(m5113constructorimpl7), Offset.m5110boximpl(m5113constructorimpl2), Offset.m5110boximpl(m5113constructorimpl3), Offset.m5110boximpl(m5113constructorimpl4)})), Color.m5365copywmQWz5c$default(ColorKt.Color(4278231022L), 0.09411765f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, null, null, 0, 60, null);
        Path AiGenerationIcon$lambda$20$lambda$19$face = AiGenerationIcon$lambda$20$lambda$19$face(CollectionsKt.listOf((Object[]) new Offset[]{Offset.m5110boximpl(m5113constructorimpl), Offset.m5110boximpl(m5113constructorimpl2), Offset.m5110boximpl(m5113constructorimpl3), Offset.m5110boximpl(m5113constructorimpl4), Offset.m5110boximpl(m5113constructorimpl6), Offset.m5110boximpl(m5113constructorimpl5)}));
        AiGenerationIcon$lambda$20$lambda$19$face.moveTo(Float.intBitsToFloat(i4), Float.intBitsToFloat((int) (m5113constructorimpl5 & BodyPartID.bodyIdMax)));
        int i5 = (int) (m5113constructorimpl7 >> 32);
        float intBitsToFloat6 = Float.intBitsToFloat(i5);
        int i6 = (int) (m5113constructorimpl7 & BodyPartID.bodyIdMax);
        AiGenerationIcon$lambda$20$lambda$19$face.lineTo(intBitsToFloat6, Float.intBitsToFloat(i6));
        AiGenerationIcon$lambda$20$lambda$19$face.lineTo(Float.intBitsToFloat(i), Float.intBitsToFloat(i3));
        AiGenerationIcon$lambda$20$lambda$19$face.moveTo(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
        AiGenerationIcon$lambda$20$lambda$19$face.lineTo(Float.intBitsToFloat((int) (m5113constructorimpl4 >> 32)), Float.intBitsToFloat((int) (m5113constructorimpl4 & BodyPartID.bodyIdMax)));
        DrawScope.m5929drawPathGBMwjPU$default(Canvas, AiGenerationIcon$lambda$20$lambda$19$face, Brush.Companion.m5313horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5356boximpl(ColorKt.Color(4279322088L)), Color.m5356boximpl(ColorKt.Color(4278231022L))}), 0.0f, 0.0f, 0, 14, (Object) null), 0.0f, new Stroke(Math.max(Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(1.5f)), Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) / 11.0f), 0.0f, StrokeCap.INSTANCE.m5741getRoundKaPHkGw(), StrokeJoin.INSTANCE.m5752getRoundLxFBmk8(), null, 18, null), null, 0, 52, null);
        return Unit.INSTANCE;
    }

    private static final Path AiGenerationIcon$lambda$20$lambda$19$face(List<Offset> list) {
        Path Path = AndroidPath_androidKt.Path();
        Path.moveTo(Float.intBitsToFloat((int) (list.get(0).m5131unboximpl() >> 32)), Float.intBitsToFloat((int) (list.get(0).m5131unboximpl() & BodyPartID.bodyIdMax)));
        Iterator it = CollectionsKt.drop(list, 1).iterator();
        while (it.hasNext()) {
            long m5131unboximpl = ((Offset) it.next()).m5131unboximpl();
            Path.lineTo(Float.intBitsToFloat((int) (m5131unboximpl >> 32)), Float.intBitsToFloat((int) (m5131unboximpl & BodyPartID.bodyIdMax)));
        }
        Path.close();
        return Path;
    }

    static final Unit AiGenerationProgress$lambda$14$lambda$12$lambda$11(AiGenerationVisualState aiGenerationVisualState, int i, int i2, MutableState mutableState, boolean z, DrawScope Canvas) {
        DrawContext drawContext;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f = Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(1.0f));
        DrawScope.m5934drawRectnJ9OG0$default(Canvas, ColorKt.Color(4293454832L), 0L, 0L, 0.0f, null, null, 0, 126, null);
        DrawScope.m5934drawRectnJ9OG0$default(Canvas, ColorKt.Color(4290100939L), 0L, 0L, 0.0f, new Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, Videoio.CAP_PROP_OPENNI2_SYNC, null);
        float coerceAtLeast = RangesKt.coerceAtLeast(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) - (2.0f * f), 0.0f) * (AiGenerationProgress$lambda$1(mutableState) ? aiGenerationVisualState.fill(i) : RangesKt.coerceIn(i2, 0, 100) / 100.0f);
        if (coerceAtLeast <= 0.0f) {
            return Unit.INSTANCE;
        }
        float f2 = f + coerceAtLeast;
        float intBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) - f;
        int m5355getIntersectrtfAjoo = ClipOp.INSTANCE.m5355getIntersectrtfAjoo();
        DrawContext drawContext2 = Canvas.getDrawContext();
        long mo5861getSizeNHjbRc = drawContext2.mo5861getSizeNHjbRc();
        drawContext2.getCanvas().save();
        long j = mo5861getSizeNHjbRc;
        try {
            try {
                drawContext2.getTransform().mo5864clipRectN_I0leg(f, f, f2, intBitsToFloat, m5355getIntersectrtfAjoo);
                Brush m5313horizontalGradient8A3gB4$default = Brush.Companion.m5313horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5356boximpl(ColorKt.Color(4278735862L)), Color.m5356boximpl(ColorKt.Color(4278225919L))}), f, f2, 0, 8, (Object) null);
                float f3 = f;
                try {
                    DrawScope.m5933drawRectAsUm42w$default(Canvas, m5313horizontalGradient8A3gB4$default, Offset.m5113constructorimpl((Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f3) & BodyPartID.bodyIdMax)), Size.m5181constructorimpl((Float.floatToRawIntBits(coerceAtLeast) << 32) | (Float.floatToRawIntBits(RangesKt.coerceAtLeast(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) - r1, 0.0f)) & BodyPartID.bodyIdMax)), 0.0f, null, null, 0, 120, null);
                    float intBitsToFloat2 = Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) / 2.0f;
                    if (AiGenerationProgress$lambda$1(mutableState) && !z) {
                        float f4 = Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(4.5f));
                        int i3 = 0;
                        while (i3 < 4) {
                            float f5 = f3;
                            m262x4af609e6(Canvas, intBitsToFloat2, f5, ((coerceAtLeast + (2.0f * f4)) * ((aiGenerationVisualState.phase(i) + (i3 / 4.0f)) % 1.0f)) + (f3 - f4), f4, 0.9f);
                            i3++;
                            f3 = f5;
                        }
                        float f6 = f3;
                        m262x4af609e6(Canvas, intBitsToFloat2, f6, f2 - f6, Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(10.0f)), 1.0f);
                        DrawScope.m5926drawLineNGM6Ib0$default(Canvas, ColorKt.Color(4291230719L), Offset.m5113constructorimpl((Float.floatToRawIntBits(r3) << 32) | (Float.floatToRawIntBits(f6) & BodyPartID.bodyIdMax)), Offset.m5113constructorimpl((Float.floatToRawIntBits(r3) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) - f6) & BodyPartID.bodyIdMax)), f6, 0, null, 0.0f, null, 0, 496, null);
                    }
                    drawContext2.getCanvas().restore();
                    drawContext2.mo5862setSizeuvyYCjk(j);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    drawContext = drawContext2;
                    j = j;
                    drawContext.getCanvas().restore();
                    drawContext.mo5862setSizeuvyYCjk(j);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                drawContext = drawContext2;
            }
        } catch (Throwable th3) {
            th = th3;
            drawContext = drawContext2;
        }
    }
}
