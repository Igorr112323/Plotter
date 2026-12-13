package com.example.xie.workbench;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.layout.LayoutCoordinates;
import androidx.compose.p000ui.layout.LayoutCoordinatesKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyKey;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.unit.DensityKt;
import androidx.compose.p000ui.window.DialogProperties;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import com.example.xie.workbench.NoteDemoFocus;
import com.example.xie.workbench.machine.DeviceTransport;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.SerialBytes;
import com.example.xie.workbench.machine.UsbBackend;
import com.example.xie.workbench.machine.UsbMachineScreensKt;
import com.example.xie.workbench.machine.UsbPortInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: NoteDemoControls.kt */
@Metadata(m443d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\n\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\r\u001aE\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000f0\u0015¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u0018H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a6\u0010\u001b\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u0006\u0010\u001c\u001a\u00020\u001d2\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\u0002\b\u0017H\u0001¢\u0006\u0002\u0010\u001e\u001a\u0015\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\u0010\"\"\u001c\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006#"}, m444d2 = {"LocalNoteDemo", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/example/xie/workbench/NoteDemoStep;", "getLocalNoteDemo", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "NoteDemoTargetId", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "", "getNoteDemoTargetId", "()Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "noteDemoTarget", "Landroidx/compose/ui/Modifier;", "id", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "WorkbenchModalSheet", "", "onDismissRequest", "Lkotlin/Function0;", "maxWidth", "Landroidx/compose/ui/unit/Dp;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "WorkbenchModalSheet-uFdPcIQ", "(Lkotlin/jvm/functions/Function0;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "NoteDemoDialog", "properties", "Landroidx/compose/ui/window/DialogProperties;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/DialogProperties;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "NoteDemoConnection", "state", "Lcom/example/xie/workbench/WorkbenchState;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class NoteDemoControlsKt {
    private static final ProvidableCompositionLocal<NoteDemoStep> LocalNoteDemo = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda12
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NoteDemoControlsKt.LocalNoteDemo$lambda$0();
        }
    });
    private static final SemanticsPropertyKey<String> NoteDemoTargetId = new SemanticsPropertyKey<>("NoteDemoTarget", (Function2) null, 2, (DefaultConstructorMarker) null);

    /* compiled from: NoteDemoControls.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NoteDemoScene.values().length];
            try {
                iArr[NoteDemoScene.CHECK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final NoteDemoStep LocalNoteDemo$lambda$0() {
        return null;
    }

    static final Unit NoteDemoConnection$lambda$26(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        NoteDemoConnection(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit NoteDemoDialog$lambda$15(Function0 function0, DialogProperties dialogProperties, Function2 function2, int i, Composer composer, int i2) {
        NoteDemoDialog(function0, dialogProperties, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit NoteDemoDialog$lambda$18(Function0 function0, DialogProperties dialogProperties, Function2 function2, int i, Composer composer, int i2) {
        NoteDemoDialog(function0, dialogProperties, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit NoteDemoDialog$lambda$21(Function0 function0, DialogProperties dialogProperties, Function2 function2, int i, Composer composer, int i2) {
        NoteDemoDialog(function0, dialogProperties, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchModalSheet_uFdPcIQ$lambda$14(Function0 function0, float f, Function3 function3, int i, int i2, Composer composer, int i3) {
        m8614WorkbenchModalSheetuFdPcIQ(function0, f, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final ProvidableCompositionLocal<NoteDemoStep> getLocalNoteDemo() {
        return LocalNoteDemo;
    }

    public static final SemanticsPropertyKey<String> getNoteDemoTargetId() {
        return NoteDemoTargetId;
    }

    public static final Modifier noteDemoTarget(Modifier modifier, final String id, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        composer.startReplaceGroup(-481778960);
        ComposerKt.sourceInformation(composer, "C(noteDemoTarget)N(id)30@1293L7,32@1377L37,33@1450L7,34@1474L18,35@1528L59,35@1497L90,38@1617L151,38@1592L176,45@1824L31,46@1886L75:NoteDemoControls.kt#o00eoc");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-481778960, i, -1, "com.example.xie.workbench.noteDemoTarget (NoteDemoControls.kt:29)");
        }
        ProvidableCompositionLocal<NoteDemoStep> providableCompositionLocal = LocalNoteDemo;
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(providableCompositionLocal);
        ComposerKt.sourceInformationMarkerEnd(composer);
        NoteDemoStep noteDemoStep = (NoteDemoStep) consume;
        if (noteDemoStep == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return modifier;
        }
        if (!noteDemoStep.getTargets().contains(id)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return modifier;
        }
        ComposerKt.sourceInformationMarkerStart(composer, 866893397, "CC(remember):NoteDemoControls.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = BringIntoViewRequesterKt.BringIntoViewRequester();
            composer.updateRememberedValue(rememberedValue);
        }
        BringIntoViewRequester bringIntoViewRequester = (BringIntoViewRequester) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ProvidableCompositionLocal<NoteDemoFocus> localNoteDemoFocus = NoteDemoSpotlightKt.getLocalNoteDemoFocus();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume2 = composer.consume(localNoteDemoFocus);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final NoteDemoFocus noteDemoFocus = (NoteDemoFocus) consume2;
        ComposerKt.sourceInformationMarkerStart(composer, 866896482, "CC(remember):NoteDemoControls.kt#9igjgp");
        final Object rememberedValue2 = composer.rememberedValue();
        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Object();
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 866898251, "CC(remember):NoteDemoControls.kt#9igjgp");
        boolean changed = composer.changed(noteDemoFocus) | composer.changedInstance(rememberedValue2);
        Object rememberedValue3 = composer.rememberedValue();
        if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NoteDemoControlsKt.noteDemoTarget$lambda$5$lambda$4(NoteDemoFocus.this, rememberedValue2, (DisposableEffectScope) obj);
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.DisposableEffect(noteDemoFocus, rememberedValue2, (Function1) rememberedValue3, composer, 0);
        ComposerKt.sourceInformationMarkerStart(composer, 866901191, "CC(remember):NoteDemoControls.kt#9igjgp");
        int i2 = i & 112;
        int i3 = i2 ^ 48;
        boolean changedInstance = ((i3 > 32 && composer.changed(id)) || (i & 48) == 32) | composer.changedInstance(noteDemoStep) | composer.changedInstance(bringIntoViewRequester);
        Object rememberedValue4 = composer.rememberedValue();
        if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = (Function2) new NoteDemoControlsKt$noteDemoTarget$2$1(id, noteDemoStep, bringIntoViewRequester, null);
            composer.updateRememberedValue(rememberedValue4);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(noteDemoStep, id, (Function2) rememberedValue4, composer, i2);
        Modifier bringIntoViewRequester2 = BringIntoViewRequesterKt.bringIntoViewRequester(modifier, bringIntoViewRequester);
        ComposerKt.sourceInformationMarkerStart(composer, 866907695, "CC(remember):NoteDemoControls.kt#9igjgp");
        boolean z = (i3 > 32 && composer.changed(id)) || (i & 48) == 32;
        Object rememberedValue5 = composer.rememberedValue();
        if (z || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
            rememberedValue5 = new Function1() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NoteDemoControlsKt.noteDemoTarget$lambda$8$lambda$7(id, (SemanticsPropertyReceiver) obj);
                }
            };
            composer.updateRememberedValue(rememberedValue5);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier semantics$default = SemanticsModifierKt.semantics$default(bringIntoViewRequester2, false, (Function1) rememberedValue5, 1, null);
        ComposerKt.sourceInformationMarkerStart(composer, 866909723, "CC(remember):NoteDemoControls.kt#9igjgp");
        boolean changed2 = composer.changed(noteDemoFocus) | composer.changedInstance(rememberedValue2) | ((i3 > 32 && composer.changed(id)) || (i & 48) == 32);
        Object rememberedValue6 = composer.rememberedValue();
        if (changed2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
            rememberedValue6 = new Function1() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NoteDemoControlsKt.noteDemoTarget$lambda$10$lambda$9(NoteDemoFocus.this, rememberedValue2, id, (LayoutCoordinates) obj);
                }
            };
            composer.updateRememberedValue(rememberedValue6);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier onGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(semantics$default, (Function1) rememberedValue6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return onGloballyPositioned;
    }

    static final Unit noteDemoTarget$lambda$8$lambda$7(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        semantics.set(NoteDemoTargetId, str);
        return Unit.INSTANCE;
    }

    static final Unit noteDemoTarget$lambda$10$lambda$9(NoteDemoFocus noteDemoFocus, Object obj, String str, LayoutCoordinates it) {
        SnapshotStateMap<Object, NoteDemoFocus.Target> targets;
        Intrinsics.checkNotNullParameter(it, "it");
        if (noteDemoFocus != null && (targets = noteDemoFocus.getTargets()) != null) {
            targets.put(obj, new NoteDemoFocus.Target(str, LayoutCoordinatesKt.boundsInRoot(it)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0065  */
    /* renamed from: WorkbenchModalSheet-uFdPcIQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8614WorkbenchModalSheetuFdPcIQ(final kotlin.jvm.functions.Function0<kotlin.Unit> r22, float r23, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.Composer r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.NoteDemoControlsKt.m8614WorkbenchModalSheetuFdPcIQ(kotlin.jvm.functions.Function0, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit WorkbenchModalSheet_uFdPcIQ$lambda$12$lambda$11(Function3 function3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C60@2580L25:NoteDemoControls.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1521194779, i, -1, "com.example.xie.workbench.WorkbenchModalSheet.<anonymous>.<anonymous> (NoteDemoControls.kt:60)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m4644setimpl(m4636constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            function3.invoke(ColumnScopeInstance.INSTANCE, composer, 6);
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

    static final Unit WorkbenchModalSheet_uFdPcIQ$lambda$13(Function3 function3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C66@2976L25:NoteDemoControls.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1156869246, i, -1, "com.example.xie.workbench.WorkbenchModalSheet.<anonymous> (NoteDemoControls.kt:66)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m4644setimpl(m4636constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            function3.invoke(ColumnScopeInstance.INSTANCE, composer, 6);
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

    /* JADX WARN: Removed duplicated region for block: B:62:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0236  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void NoteDemoDialog(final kotlin.jvm.functions.Function0<kotlin.Unit> r28, final androidx.compose.p000ui.window.DialogProperties r29, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.runtime.Composer r31, final int r32) {
        /*
            Method dump skipped, instructions count: 703
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.NoteDemoControlsKt.NoteDemoDialog(kotlin.jvm.functions.Function0, androidx.compose.ui.window.DialogProperties, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    static final Unit NoteDemoDialog$lambda$20(Density density, Function2 function2, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C95@4241L118:NoteDemoControls.kt#o00eoc");
        if ((i & 6) == 0) {
            i |= composer.changed(BoxWithConstraints) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1730143770, i, -1, "com.example.xie.workbench.NoteDemoDialog.<anonymous> (NoteDemoControls.kt:93)");
            }
            CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalDensity().provides(DensityKt.Density(density.getDensity() * RangesKt.coerceIn(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM() / C0747Dp.m8149constructorimpl(density.getFontScale() > 1.3f ? 290.0f : 270.0f), 0.5f, 1.0f), density.getFontScale())), (Function2<? super Composer, ? super Integer, Unit>) function2, composer, ProvidedValue.$stable);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void NoteDemoConnection(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(-1011292174);
        ComposerKt.sourceInformation(startRestartGroup, "C(NoteDemoConnection)N(state)101@4454L24,102@4500L611,114@5145L36,114@5116L65,115@5186L43:NoteDemoControls.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1011292174, i2, -1, "com.example.xie.workbench.NoteDemoConnection (NoteDemoControls.kt:100)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            CoroutineScope coroutineScope = (CoroutineScope) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1189165515, "CC(remember):NoteDemoControls.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                MachineConnectionState machineConnectionState = new MachineConnectionState(coroutineScope, new UsbBackend() { // from class: com.example.xie.workbench.NoteDemoControlsKt$NoteDemoConnection$connection$1$1
                    private final boolean hostSupported = true;
                    private Function1<? super Integer, Unit> onDetached;

                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public void close() {
                    }

                    @Override // com.example.xie.workbench.machine.UsbBackend
                    public void closePort() {
                    }

                    @Override // com.example.xie.workbench.machine.UsbBackend
                    public List<UsbPortInfo> automaticPorts() {
                        return super.automaticPorts();
                    }

                    @Override // com.example.xie.workbench.machine.UsbBackend
                    public Object discover(DeviceTransport deviceTransport, Function1<? super List<UsbPortInfo>, Unit> function1, Continuation<? super List<UsbPortInfo>> continuation) {
                        return super.discover(deviceTransport, function1, continuation);
                    }

                    @Override // com.example.xie.workbench.machine.UsbBackend
                    public boolean getBluetoothEnabled() {
                        return super.getBluetoothEnabled();
                    }

                    @Override // com.example.xie.workbench.machine.UsbBackend
                    public boolean getBluetoothSupported() {
                        return super.getBluetoothSupported();
                    }

                    @Override // com.example.xie.workbench.machine.UsbBackend
                    public Object prepareConnection(UsbPortInfo usbPortInfo, Function0<Unit> function0, Continuation<? super Unit> continuation) {
                        return super.prepareConnection(usbPortInfo, function0, continuation);
                    }

                    @Override // com.example.xie.workbench.machine.UsbBackend
                    public boolean getHostSupported() {
                        return this.hostSupported;
                    }

                    @Override // com.example.xie.workbench.machine.UsbBackend
                    public List<UsbPortInfo> listPorts() {
                        return CollectionsKt.emptyList();
                    }

                    @Override // com.example.xie.workbench.machine.UsbBackend
                    public Object requestPermission(UsbPortInfo usbPortInfo, Continuation<? super Boolean> continuation) {
                        return Boxing.boxBoolean(false);
                    }

                    @Override // com.example.xie.workbench.machine.UsbBackend
                    public SerialBytes open(UsbPortInfo port, Function0<Boolean> isCurrent) {
                        Intrinsics.checkNotNullParameter(port, "port");
                        Intrinsics.checkNotNullParameter(isCurrent, "isCurrent");
                        throw new IllegalStateException("演示设备".toString());
                    }

                    @Override // com.example.xie.workbench.machine.UsbBackend
                    public Function1<Integer, Unit> getOnDetached() {
                        return this.onDetached;
                    }

                    @Override // com.example.xie.workbench.machine.UsbBackend
                    public void setOnDetached(Function1<? super Integer, Unit> function1) {
                        this.onDetached = function1;
                    }
                }, null, null, null, null, 60, null);
                startRestartGroup.updateRememberedValue(machineConnectionState);
                rememberedValue2 = machineConnectionState;
            }
            final MachineConnectionState machineConnectionState2 = (MachineConnectionState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1189145450, "CC(remember):NoteDemoControls.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(machineConnectionState2);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NoteDemoControlsKt.NoteDemoConnection$lambda$25$lambda$24(MachineConnectionState.this, (DisposableEffectScope) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.DisposableEffect(machineConnectionState2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue3, startRestartGroup, 0);
            UsbMachineScreensKt.MachineConnectionContent(state, machineConnectionState2, startRestartGroup, i2 & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteDemoControlsKt.NoteDemoConnection$lambda$26(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final DisposableEffectResult noteDemoTarget$lambda$5$lambda$4(final NoteDemoFocus noteDemoFocus, final Object obj, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.NoteDemoControlsKt$noteDemoTarget$lambda$5$lambda$4$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                SnapshotStateMap<Object, NoteDemoFocus.Target> targets;
                NoteDemoFocus noteDemoFocus2 = NoteDemoFocus.this;
                if (noteDemoFocus2 == null || (targets = noteDemoFocus2.getTargets()) == null) {
                    return;
                }
                targets.remove(obj);
            }
        };
    }

    static final DisposableEffectResult NoteDemoConnection$lambda$25$lambda$24(final MachineConnectionState machineConnectionState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.NoteDemoControlsKt$NoteDemoConnection$lambda$25$lambda$24$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                MachineConnectionState.this.close();
            }
        };
    }
}
