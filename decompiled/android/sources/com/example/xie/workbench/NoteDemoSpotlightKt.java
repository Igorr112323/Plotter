package com.example.xie.workbench;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.DrawModifierKt;
import androidx.compose.p000ui.geometry.CornerRadius;
import androidx.compose.p000ui.geometry.Rect;
import androidx.compose.p000ui.geometry.RoundRectKt;
import androidx.compose.p000ui.graphics.AndroidPath_androidKt;
import androidx.compose.p000ui.graphics.ClipOp;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorFilter;
import androidx.compose.p000ui.graphics.ColorMatrix;
import androidx.compose.p000ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.p000ui.graphics.Path;
import androidx.compose.p000ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p000ui.graphics.drawscope.DrawContext;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.Stroke;
import androidx.compose.p000ui.graphics.layer.GraphicsLayer;
import androidx.compose.p000ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.p000ui.layout.LayoutCoordinates;
import androidx.compose.p000ui.layout.LayoutCoordinatesKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.p003ui.theme.CloudColors;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* compiled from: NoteDemoSpotlight.kt */
@Metadata(m443d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a3\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u001c\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0002\b\f¢\u0006\u0002\b\rH\u0001¢\u0006\u0002\u0010\u000e\"\u001c\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u000f"}, m444d2 = {"LocalNoteDemoFocus", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/example/xie/workbench/NoteDemoFocus;", "getLocalNoteDemoFocus", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "NoteDemoSpotlight", "", "enabled", "", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class NoteDemoSpotlightKt {
    private static final ProvidableCompositionLocal<NoteDemoFocus> LocalNoteDemoFocus = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.example.xie.workbench.NoteDemoSpotlightKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NoteDemoSpotlightKt.LocalNoteDemoFocus$lambda$0();
        }
    });

    static final NoteDemoFocus LocalNoteDemoFocus$lambda$0() {
        return null;
    }

    static final Unit NoteDemoSpotlight$lambda$15(boolean z, Function3 function3, int i, Composer composer, int i2) {
        NoteDemoSpotlight(z, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final ProvidableCompositionLocal<NoteDemoFocus> getLocalNoteDemoFocus() {
        return LocalNoteDemoFocus;
    }

    public static final void NoteDemoSpotlight(final boolean z, final Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-1387520230);
        ComposerKt.sourceInformation(startRestartGroup, "C(NoteDemoSpotlight)N(enabled,content)39@1588L28,40@1636L23,41@1676L23,42@1720L81,43@1866L1190,43@1806L1250:NoteDemoSpotlight.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(content) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1387520230, i2, -1, "com.example.xie.workbench.NoteDemoSpotlight (NoteDemoSpotlight.kt:38)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1967075370, "CC(remember):NoteDemoSpotlight.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new NoteDemoFocus();
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final NoteDemoFocus noteDemoFocus = (NoteDemoFocus) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final GraphicsLayer rememberGraphicsLayer = GraphicsLayerScopeKt.rememberGraphicsLayer(startRestartGroup, 0);
            final GraphicsLayer rememberGraphicsLayer2 = GraphicsLayerScopeKt.rememberGraphicsLayer(startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1967071093, "CC(remember):NoteDemoSpotlight.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                ColorFilter.Companion companion = ColorFilter.INSTANCE;
                float[] m5423constructorimpl$default = ColorMatrix.m5423constructorimpl$default(null, 1, null);
                ColorMatrix.m5437setToSaturationimpl(m5423constructorimpl$default, 0.0f);
                rememberedValue2 = companion.m5408colorMatrixjHGOpc(m5423constructorimpl$default);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final ColorFilter colorFilter = (ColorFilter) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            CompositionLocalKt.CompositionLocalProvider(LocalNoteDemoFocus.provides(noteDemoFocus), ComposableLambdaKt.rememberComposableLambda(-1926978982, true, new Function2() { // from class: com.example.xie.workbench.NoteDemoSpotlightKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteDemoSpotlightKt.NoteDemoSpotlight$lambda$14(z, rememberGraphicsLayer, rememberGraphicsLayer2, content, noteDemoFocus, colorFilter, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteDemoSpotlightKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteDemoSpotlightKt.NoteDemoSpotlight$lambda$15(z, content, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit NoteDemoSpotlight$lambda$14(final boolean z, final GraphicsLayer graphicsLayer, final GraphicsLayer graphicsLayer2, Function3 function3, NoteDemoFocus noteDemoFocus, final ColorFilter colorFilter, Composer composer, int i) {
        final NoteDemoFocus noteDemoFocus2;
        ComposerKt.sourceInformation(composer, "C45@1968L38,46@2036L994,44@1876L1174:NoteDemoSpotlight.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1926978982, i, -1, "com.example.xie.workbench.NoteDemoSpotlight.<anonymous> (NoteDemoSpotlight.kt:44)");
            }
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "note_demo_spotlight");
            ComposerKt.sourceInformationMarkerStart(composer, -695893824, "CC(remember):NoteDemoSpotlight.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                noteDemoFocus2 = noteDemoFocus;
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.NoteDemoSpotlightKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NoteDemoSpotlightKt.NoteDemoSpotlight$lambda$14$lambda$5$lambda$4(NoteDemoFocus.this, (LayoutCoordinates) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            } else {
                noteDemoFocus2 = noteDemoFocus;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier onGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(testTag, (Function1) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, -695890692, "CC(remember):NoteDemoSpotlight.kt#9igjgp");
            boolean changed = composer.changed(z) | composer.changedInstance(graphicsLayer) | composer.changedInstance(graphicsLayer2);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.example.xie.workbench.NoteDemoSpotlightKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NoteDemoSpotlightKt.NoteDemoSpotlight$lambda$14$lambda$13$lambda$12(z, graphicsLayer, graphicsLayer2, colorFilter, noteDemoFocus2, (ContentDrawScope) obj);
                    }
                };
                composer.updateRememberedValue(function1);
                rememberedValue2 = function1;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier drawWithContent = DrawModifierKt.drawWithContent(onGloballyPositioned, (Function1) rememberedValue2);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, drawWithContent);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m4636constructorimpl = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            function3.invoke(BoxScopeInstance.INSTANCE, composer, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit NoteDemoSpotlight$lambda$14$lambda$5$lambda$4(NoteDemoFocus noteDemoFocus, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        noteDemoFocus.setViewport(LayoutCoordinatesKt.boundsInRoot(it));
        return Unit.INSTANCE;
    }

    static final Unit NoteDemoSpotlight$lambda$14$lambda$13$lambda$12(boolean z, final GraphicsLayer graphicsLayer, GraphicsLayer graphicsLayer2, ColorFilter colorFilter, NoteDemoFocus noteDemoFocus, final ContentDrawScope drawWithContent) {
        long j;
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        if (!z) {
            drawWithContent.drawContent();
            return Unit.INSTANCE;
        }
        ContentDrawScope contentDrawScope = drawWithContent;
        DrawScope.m5938recordJVtK1S4$default(contentDrawScope, graphicsLayer, 0L, new Function1() { // from class: com.example.xie.workbench.NoteDemoSpotlightKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NoteDemoSpotlightKt.NoteDemoSpotlight$lambda$14$lambda$13$lambda$12$lambda$6(ContentDrawScope.this, (DrawScope) obj);
            }
        }, 1, null);
        graphicsLayer2.setColorFilter(colorFilter);
        DrawScope.m5938recordJVtK1S4$default(contentDrawScope, graphicsLayer2, 0L, new Function1() { // from class: com.example.xie.workbench.NoteDemoSpotlightKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NoteDemoSpotlightKt.NoteDemoSpotlight$lambda$14$lambda$13$lambda$12$lambda$7(GraphicsLayer.this, (DrawScope) obj);
            }
        }, 1, null);
        List<Rect> regions = noteDemoFocus.regions(drawWithContent.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(2.0f)));
        Path Path = AndroidPath_androidKt.Path();
        List<Rect> list = regions;
        for (Rect rect : list) {
            float f = drawWithContent.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            Path.addRoundRect$default(Path, RoundRectKt.m5176RoundRectsniSvfs(rect, CornerRadius.m5075constructorimpl((Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & BodyPartID.bodyIdMax))), null, 2, null);
        }
        GraphicsLayerKt.drawLayer(contentDrawScope, graphicsLayer);
        int m5354getDifferencertfAjoo = ClipOp.INSTANCE.m5354getDifferencertfAjoo();
        DrawContext drawContext = contentDrawScope.getDrawContext();
        long mo5861getSizeNHjbRc = drawContext.mo5861getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo5863clipPathmtrdDE(Path, m5354getDifferencertfAjoo);
            j = mo5861getSizeNHjbRc;
            try {
                DrawScope.m5934drawRectnJ9OG0$default(contentDrawScope, Color.INSTANCE.m5398getLightGray0d7_KjU(), 0L, 0L, 0.0f, null, null, 0, 126, null);
                GraphicsLayerKt.drawLayer(contentDrawScope, graphicsLayer2);
                DrawScope.m5934drawRectnJ9OG0$default(contentDrawScope, Color.m5365copywmQWz5c$default(Color.INSTANCE.m5392getBlack0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 0.0f, null, null, 0, 126, null);
                drawContext.getCanvas().restore();
                drawContext.mo5862setSizeuvyYCjk(j);
                for (Rect rect2 : list) {
                    long m8565getRed0d7_KjU = CloudColors.INSTANCE.m8565getRed0d7_KjU();
                    long m5156getTopLeftF1C5BW0 = rect2.m5156getTopLeftF1C5BW0();
                    long m5154getSizeNHjbRc = rect2.m5154getSizeNHjbRc();
                    float f2 = drawWithContent.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(8.0f));
                    DrawScope.m5936drawRoundRectuAw5IA$default(contentDrawScope, m8565getRed0d7_KjU, m5156getTopLeftF1C5BW0, m5154getSizeNHjbRc, CornerRadius.m5075constructorimpl((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f2) & BodyPartID.bodyIdMax)), new Stroke(drawWithContent.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(2.0f)), 0.0f, 0, 0, null, 30, null), 0.0f, null, 0, BERTags.FLAGS, null);
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                drawContext.getCanvas().restore();
                drawContext.mo5862setSizeuvyYCjk(j);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            j = mo5861getSizeNHjbRc;
        }
    }

    static final Unit NoteDemoSpotlight$lambda$14$lambda$13$lambda$12$lambda$6(ContentDrawScope contentDrawScope, DrawScope record) {
        Intrinsics.checkNotNullParameter(record, "$this$record");
        contentDrawScope.drawContent();
        return Unit.INSTANCE;
    }

    static final Unit NoteDemoSpotlight$lambda$14$lambda$13$lambda$12$lambda$7(GraphicsLayer graphicsLayer, DrawScope record) {
        Intrinsics.checkNotNullParameter(record, "$this$record");
        GraphicsLayerKt.drawLayer(record, graphicsLayer);
        return Unit.INSTANCE;
    }
}
