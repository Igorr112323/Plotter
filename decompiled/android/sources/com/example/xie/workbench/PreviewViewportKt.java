package com.example.xie.workbench;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.ClipKt;
import androidx.compose.p000ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p000ui.graphics.GraphicsLayerScope;
import androidx.compose.p000ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.p000ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.layout.OnRemeasuredModifierKt;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.CustomAccessibilityAction;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import com.example.xie.workbench.localization.UiRuntime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* compiled from: PreviewViewport.kt */
@Metadata(m443d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001as\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u001e\b\u0002\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\u000e¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u00112\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\u000e¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001c\u0010\u0015\u001a\u00020\b*\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0002¨\u0006\u0016"}, m444d2 = {"previewWheelZoom", "", "delta", "ZoomablePreview", "", "viewport", "Lcom/example/xie/workbench/PreviewViewportState;", "modifier", "Landroidx/compose/ui/Modifier;", "background", "Landroidx/compose/ui/graphics/Color;", "selectionMode", "", "foreground", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", "ZoomablePreview-FU0evQE", "(Lcom/example/xie/workbench/PreviewViewportState;Landroidx/compose/ui/Modifier;JZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "previewGestures", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class PreviewViewportKt {
    static final Unit ZoomablePreview_FU0evQE$lambda$8(PreviewViewportState previewViewportState, Modifier modifier, long j, boolean z, Function3 function3, Function3 function32, int i, int i2, Composer composer, int i3) {
        m8617ZoomablePreviewFU0evQE(previewViewportState, modifier, j, z, function3, function32, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final float previewWheelZoom(float f) {
        return (float) Math.exp((-RangesKt.coerceIn(f, -20.0f, 20.0f)) * 0.12f);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0052  */
    /* renamed from: ZoomablePreview-FU0evQE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8617ZoomablePreviewFU0evQE(final com.example.xie.workbench.PreviewViewportState r22, androidx.compose.p000ui.Modifier r23, long r24, boolean r26, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.BoxScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r27, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.BoxScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.Composer r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.PreviewViewportKt.m8617ZoomablePreviewFU0evQE(com.example.xie.workbench.PreviewViewportState, androidx.compose.ui.Modifier, long, boolean, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit ZoomablePreview_FU0evQE$lambda$7(final PreviewViewportState previewViewportState, boolean z, Function3 function3, Function3 function32, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C90@4063L16,91@4104L307,89@3966L793:PreviewViewport.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1087777993, i, -1, "com.example.xie.workbench.ZoomablePreview.<anonymous> (PreviewViewport.kt:89)");
            }
            Modifier testTag = TestTagKt.testTag(ClipKt.clipToBounds(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null)), "preview_viewport");
            ComposerKt.sourceInformationMarkerStart(composer, 1677601785, "CC(remember):PreviewViewport.kt#9igjgp");
            boolean changed = composer.changed(previewViewportState);
            PreviewViewportKt$ZoomablePreview$1$1$1 rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new PreviewViewportKt$ZoomablePreview$1$1$1(previewViewportState);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier onSizeChanged = OnRemeasuredModifierKt.onSizeChanged(testTag, (Function1) ((KFunction) rememberedValue));
            ComposerKt.sourceInformationMarkerStart(composer, 1677603388, "CC(remember):PreviewViewport.kt#9igjgp");
            boolean changed2 = composer.changed(previewViewportState);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7$lambda$3$lambda$2(PreviewViewportState.this, (SemanticsPropertyReceiver) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier previewGestures = previewGestures(SemanticsModifierKt.semantics$default(onSizeChanged, false, (Function1) rememberedValue2, 1, null), previewViewportState, z);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, previewGestures);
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
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -319958008, "C96@4522L155,96@4481L243,100@4737L12:PreviewViewport.kt#o00eoc");
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1236605962, "CC(remember):PreviewViewport.kt#9igjgp");
            boolean changed3 = composer.changed(previewViewportState);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7$lambda$6$lambda$5$lambda$4(PreviewViewportState.this, (GraphicsLayerScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier testTag2 = TestTagKt.testTag(GraphicsLayerModifierKt.graphicsLayer(fillMaxSize$default, (Function1) rememberedValue3), "preview_content");
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, testTag2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer m4636constructorimpl2 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl2, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            function3.invoke(BoxScopeInstance.INSTANCE, composer, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            function32.invoke(boxScopeInstance, composer, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit ZoomablePreview_FU0evQE$lambda$7$lambda$3$lambda$2(final PreviewViewportState previewViewportState, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setStateDescription(semantics, UiRuntime.INSTANCE.text("预览缩放 " + MathKt.roundToInt(previewViewportState.getZoom() * 100.0f) + "%"));
        SemanticsPropertiesKt.setCustomActions(semantics, CollectionsKt.listOf(new CustomAccessibilityAction(UiRuntime.INSTANCE.text("还原预览"), new Function0() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7$lambda$3$lambda$2$lambda$1(PreviewViewportState.this));
            }
        })));
        return Unit.INSTANCE;
    }

    static final boolean ZoomablePreview_FU0evQE$lambda$7$lambda$3$lambda$2$lambda$1(PreviewViewportState previewViewportState) {
        previewViewportState.reset();
        return true;
    }

    static final Unit ZoomablePreview_FU0evQE$lambda$7$lambda$6$lambda$5$lambda$4(PreviewViewportState previewViewportState, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(previewViewportState.getZoom());
        graphicsLayer.setScaleY(previewViewportState.getZoom());
        graphicsLayer.setTranslationX(Float.intBitsToFloat((int) (previewViewportState.m8621getPanF1C5BW0() >> 32)));
        graphicsLayer.setTranslationY(Float.intBitsToFloat((int) (previewViewportState.m8621getPanF1C5BW0() & BodyPartID.bodyIdMax)));
        return Unit.INSTANCE;
    }

    private static final Modifier previewGestures(Modifier modifier, final PreviewViewportState previewViewportState, final boolean z) {
        return SuspendingPointerInputFilterKt.pointerInput(SuspendingPointerInputFilterKt.pointerInput(SuspendingPointerInputFilterKt.pointerInput(modifier, previewViewportState, Boolean.valueOf(z), new PreviewViewportKt$previewGestures$1(z, previewViewportState)), previewViewportState, Boolean.valueOf(z), new PointerInputEventHandler() { // from class: com.example.xie.workbench.PreviewViewportKt$previewGestures$2

            /* compiled from: PreviewViewport.kt */
            @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
            @DebugMetadata(m454c = "com.example.xie.workbench.PreviewViewportKt$previewGestures$2$1", m455f = "PreviewViewport.kt", m456i = {0, 0, 1, 1, 1, 1, 1}, m457l = {114, 119}, m458m = "invokeSuspend", m459n = {"$this$awaitEachGesture", "pass", "$this$awaitEachGesture", "pass", "multiTouch", "dragging", "accumulatedPan"}, m460s = {"L$0", "L$1", "L$0", "L$1", "I$0", "I$1", "J$0"})
            /* renamed from: com.example.xie.workbench.PreviewViewportKt$previewGestures$2$1 */
            static final class C12181 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ boolean $selectionMode;
                final /* synthetic */ PreviewViewportState $viewport;
                int I$0;
                int I$1;
                long J$0;
                private /* synthetic */ Object L$0;
                Object L$1;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C12181(boolean z, PreviewViewportState previewViewportState, Continuation<? super C12181> continuation) {
                    super(2, continuation);
                    this.$selectionMode = z;
                    this.$viewport = previewViewportState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C12181 c12181 = new C12181(this.$selectionMode, this.$viewport, continuation);
                    c12181.L$0 = obj;
                    return c12181;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                    return ((C12181) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code restructure failed: missing block: B:104:0x004e, code lost:
                
                    if (androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown(r1, false, r3, r22) == r2) goto L20;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:40:0x006d, code lost:
                
                    if (r11 != r2) goto L21;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:41:0x006f, code lost:
                
                    return r2;
                 */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x006d -> B:6:0x0070). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r23) {
                    /*
                        Method dump skipped, instructions count: 428
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.PreviewViewportKt$previewGestures$2.C12181.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
            public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                Object awaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new C12181(z, previewViewportState, null), continuation);
                return awaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? awaitEachGesture : Unit.INSTANCE;
            }
        }), previewViewportState, new PointerInputEventHandler() { // from class: com.example.xie.workbench.PreviewViewportKt$previewGestures$3

            /* compiled from: PreviewViewport.kt */
            @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
            @DebugMetadata(m454c = "com.example.xie.workbench.PreviewViewportKt$previewGestures$3$1", m455f = "PreviewViewport.kt", m456i = {0}, m457l = {151}, m458m = "invokeSuspend", m459n = {"$this$awaitPointerEventScope"}, m460s = {"L$0"})
            /* renamed from: com.example.xie.workbench.PreviewViewportKt$previewGestures$3$1 */
            static final class C12191 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ PreviewViewportState $viewport;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C12191(PreviewViewportState previewViewportState, Continuation<? super C12191> continuation) {
                    super(2, continuation);
                    this.$viewport = previewViewportState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C12191 c12191 = new C12191(this.$viewport, continuation);
                    c12191.L$0 = obj;
                    return c12191;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                    return ((C12191) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
                /* JADX WARN: Removed duplicated region for block: B:9:0x002d A[RETURN] */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x002b -> B:5:0x002e). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                    /*
                        r13 = this;
                        java.lang.Object r0 = r13.L$0
                        androidx.compose.ui.input.pointer.AwaitPointerEventScope r0 = (androidx.compose.p000ui.input.pointer.AwaitPointerEventScope) r0
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r13.label
                        r3 = 1
                        if (r2 == 0) goto L1b
                        if (r2 != r3) goto L13
                        kotlin.ResultKt.throwOnFailure(r14)
                        goto L2e
                    L13:
                        java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                        java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                        r13.<init>(r14)
                        throw r13
                    L1b:
                        kotlin.ResultKt.throwOnFailure(r14)
                    L1e:
                        androidx.compose.ui.input.pointer.PointerEventPass r14 = androidx.compose.p000ui.input.pointer.PointerEventPass.Initial
                        r2 = r13
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        r13.L$0 = r0
                        r13.label = r3
                        java.lang.Object r14 = r0.awaitPointerEvent(r14, r2)
                        if (r14 != r1) goto L2e
                        return r1
                    L2e:
                        androidx.compose.ui.input.pointer.PointerEvent r14 = (androidx.compose.p000ui.input.pointer.PointerEvent) r14
                        int r2 = r14.getType()
                        androidx.compose.ui.input.pointer.PointerEventType$Companion r4 = androidx.compose.p000ui.input.pointer.PointerEventType.INSTANCE
                        int r4 = r4.m6637getScroll7fucELk()
                        boolean r2 = androidx.compose.p000ui.input.pointer.PointerEventType.m6628equalsimpl0(r2, r4)
                        if (r2 == 0) goto L1e
                        java.util.List r2 = r14.getChanges()
                        java.lang.Iterable r2 = (java.lang.Iterable) r2
                        java.util.Iterator r2 = r2.iterator()
                    L4a:
                        boolean r4 = r2.hasNext()
                        r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
                        if (r4 == 0) goto L71
                        java.lang.Object r4 = r2.next()
                        r7 = r4
                        androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.p000ui.input.pointer.PointerInputChange) r7
                        long r7 = r7.getScrollDelta()
                        long r7 = r7 & r5
                        int r7 = (int) r7
                        float r7 = java.lang.Float.intBitsToFloat(r7)
                        r8 = 0
                        int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
                        if (r7 != 0) goto L6d
                        r7 = r3
                        goto L6e
                    L6d:
                        r7 = 0
                    L6e:
                        if (r7 != 0) goto L4a
                        goto L72
                    L71:
                        r4 = 0
                    L72:
                        androidx.compose.ui.input.pointer.PointerInputChange r4 = (androidx.compose.p000ui.input.pointer.PointerInputChange) r4
                        if (r4 == 0) goto L1e
                        com.example.xie.workbench.PreviewViewportState r7 = r13.$viewport
                        long r8 = r4.getScrollDelta()
                        long r5 = r5 & r8
                        int r2 = (int) r5
                        float r2 = java.lang.Float.intBitsToFloat(r2)
                        float r8 = com.example.xie.workbench.PreviewViewportKt.previewWheelZoom(r2)
                        androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.p000ui.geometry.Offset.INSTANCE
                        long r9 = r2.m5137getZeroF1C5BW0()
                        long r11 = r4.getPosition()
                        r7.m8623transform2x9bVx0(r8, r9, r11)
                        com.example.xie.workbench.PreviewViewportState r2 = r13.$viewport
                        r2.finishInteraction()
                        java.util.List r14 = r14.getChanges()
                        java.lang.Iterable r14 = (java.lang.Iterable) r14
                        java.util.Iterator r14 = r14.iterator()
                    La2:
                        boolean r2 = r14.hasNext()
                        if (r2 == 0) goto L1e
                        java.lang.Object r2 = r14.next()
                        androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.p000ui.input.pointer.PointerInputChange) r2
                        r2.consume()
                        goto La2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.PreviewViewportKt$previewGestures$3.C12191.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
            public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                Object awaitPointerEventScope = pointerInputScope.awaitPointerEventScope(new C12191(PreviewViewportState.this, null), continuation);
                return awaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? awaitPointerEventScope : Unit.INSTANCE;
            }
        });
    }
}
