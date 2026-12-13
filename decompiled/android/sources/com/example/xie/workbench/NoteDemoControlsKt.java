package com.example.xie.workbench;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.material3.BottomSheetDefaults;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.Rect;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.layout.LayoutCoordinates;
import androidx.compose.p000ui.layout.LayoutCoordinatesKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyKey;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.unit.DensityKt;
import androidx.compose.p000ui.window.AndroidDialog_androidKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.machine.DeviceTransport;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.SerialBytes;
import com.example.xie.workbench.machine.UsbBackend;
import com.example.xie.workbench.machine.UsbMachineScreensKt;
import com.example.xie.workbench.machine.UsbPortInfo;
import java.util.Collection;
import java.util.Iterator;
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
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: compiled from: NoteDemoControls.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\n\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\r\u001aE\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000f0\u0015¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u0018H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a6\u0010\u001b\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u0006\u0010\u001c\u001a\u00020\u001d2\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\u0002\b\u0017H\u0001¢\u0006\u0002\u0010\u001e\u001a\u0015\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\u0010\"\"\u001c\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006#"}, m444d2 = {"LocalNoteDemo", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/example/xie/workbench/NoteDemoStep;", "getLocalNoteDemo", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "NoteDemoTargetId", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "", "getNoteDemoTargetId", "()Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "noteDemoTarget", "Landroidx/compose/ui/Modifier;", "id", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "WorkbenchModalSheet", "", "onDismissRequest", "Lkotlin/Function0;", "maxWidth", "Landroidx/compose/ui/unit/Dp;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "WorkbenchModalSheet-uFdPcIQ", "(Lkotlin/jvm/functions/Function0;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "NoteDemoDialog", "properties", "Landroidx/compose/ui/window/DialogProperties;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/DialogProperties;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "NoteDemoConnection", "state", "Lcom/example/xie/workbench/WorkbenchState;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class NoteDemoControlsKt {
    private static final ProvidableCompositionLocal<NoteDemoStep> LocalNoteDemo = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda12
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NoteDemoControlsKt.LocalNoteDemo$lambda$0();
        }
    });
    private static final SemanticsPropertyKey<String> NoteDemoTargetId = new SemanticsPropertyKey<>("NoteDemoTarget", (Function2) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: compiled from: NoteDemoControls.kt */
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
        Object objConsume = composer.consume(providableCompositionLocal);
        ComposerKt.sourceInformationMarkerEnd(composer);
        NoteDemoStep noteDemoStep = (NoteDemoStep) objConsume;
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
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = BringIntoViewRequesterKt.BringIntoViewRequester();
            composer.updateRememberedValue(objRememberedValue);
        }
        BringIntoViewRequester bringIntoViewRequester = (BringIntoViewRequester) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ProvidableCompositionLocal<NoteDemoFocus> localNoteDemoFocus = NoteDemoSpotlightKt.getLocalNoteDemoFocus();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume2 = composer.consume(localNoteDemoFocus);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final NoteDemoFocus noteDemoFocus = (NoteDemoFocus) objConsume2;
        ComposerKt.sourceInformationMarkerStart(composer, 866896482, "CC(remember):NoteDemoControls.kt#9igjgp");
        final Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Object();
            composer.updateRememberedValue(objRememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 866898251, "CC(remember):NoteDemoControls.kt#9igjgp");
        boolean zChanged = composer.changed(noteDemoFocus) | composer.changedInstance(objRememberedValue2);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NoteDemoControlsKt.noteDemoTarget$lambda$5$lambda$4(noteDemoFocus, objRememberedValue2, (DisposableEffectScope) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.DisposableEffect(noteDemoFocus, objRememberedValue2, (Function1) objRememberedValue3, composer, 0);
        ComposerKt.sourceInformationMarkerStart(composer, 866901191, "CC(remember):NoteDemoControls.kt#9igjgp");
        int i2 = i & 112;
        int i3 = i2 ^ 48;
        boolean zChangedInstance = ((i3 > 32 && composer.changed(id)) || (i & 48) == 32) | composer.changedInstance(noteDemoStep) | composer.changedInstance(bringIntoViewRequester);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = (Function2) new NoteDemoControlsKt$noteDemoTarget$2$1(id, noteDemoStep, bringIntoViewRequester, null);
            composer.updateRememberedValue(objRememberedValue4);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(noteDemoStep, id, (Function2) objRememberedValue4, composer, i2);
        Modifier modifierBringIntoViewRequester = BringIntoViewRequesterKt.bringIntoViewRequester(modifier, bringIntoViewRequester);
        ComposerKt.sourceInformationMarkerStart(composer, 866907695, "CC(remember):NoteDemoControls.kt#9igjgp");
        boolean z = (i3 > 32 && composer.changed(id)) || (i & 48) == 32;
        Object objRememberedValue5 = composer.rememberedValue();
        if (z || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NoteDemoControlsKt.noteDemoTarget$lambda$8$lambda$7(id, (SemanticsPropertyReceiver) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue5);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierBringIntoViewRequester, false, (Function1) objRememberedValue5, 1, null);
        ComposerKt.sourceInformationMarkerStart(composer, 866909723, "CC(remember):NoteDemoControls.kt#9igjgp");
        boolean zChanged2 = composer.changed(noteDemoFocus) | composer.changedInstance(objRememberedValue2) | ((i3 > 32 && composer.changed(id)) || (i & 48) == 32);
        Object objRememberedValue6 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue6 = new Function1() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NoteDemoControlsKt.noteDemoTarget$lambda$10$lambda$9(noteDemoFocus, objRememberedValue2, id, (LayoutCoordinates) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue6);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierSemantics$default, (Function1) objRememberedValue6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return modifierOnGloballyPositioned;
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

    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:34:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:55:0x015d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0169  */
    /* JADX WARN: Code duplicated, block: B:59:0x016d  */
    /* JADX WARN: Code duplicated, block: B:61:0x020c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0255  */
    /* JADX WARN: Code duplicated, block: B:66:0x025a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0264  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: WorkbenchModalSheet-uFdPcIQ, reason: not valid java name */
    public static final void m8614WorkbenchModalSheetuFdPcIQ(final Function0<Unit> onDismissRequest, float f, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        float f2;
        boolean z;
        final float f3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        float fM8149constructorimpl;
        NoteDemoStep noteDemoStep;
        NoteDemoScene scene;
        int i4;
        float f4;
        float f5;
        Function0<ComposeUiNode> constructor;
        int i5;
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-905965218);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WorkbenchModalSheet)N(onDismissRequest,maxWidth:c#ui.unit.Dp,content)53@2178L7:NoteDemoControls.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(onDismissRequest) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                f2 = f;
                i3 |= composerStartRestartGroup.changed(f2) ? 32 : 16;
            }
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                if (composerStartRestartGroup.changedInstance(content)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                f3 = f2;
            } else {
                if (i6 != 0) {
                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(640.0f);
                } else {
                    fM8149constructorimpl = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-905965218, i3, -1, "com.example.xie.workbench.WorkbenchModalSheet (NoteDemoControls.kt:52)");
                }
                ProvidableCompositionLocal<NoteDemoStep> providableCompositionLocal = LocalNoteDemo;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(providableCompositionLocal);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                noteDemoStep = (NoteDemoStep) objConsume;
                if (noteDemoStep != null) {
                    scene = noteDemoStep.getScene();
                } else {
                    scene = null;
                }
                if (scene == null) {
                    i4 = -1;
                } else {
                    i4 = WhenMappings.$EnumSwitchMapping$0[scene.ordinal()];
                }
                if (i4 != -1) {
                    if (i4 != 1) {
                        f5 = fM8149constructorimpl;
                        composerStartRestartGroup.startReplaceGroup(1245795376);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "55@2298L10,54@2227L402");
                        Modifier modifierM893backgroundbw27NRU$default = BackgroundKt.m893backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), BottomSheetDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6), null, 2, null);
                        Alignment bottomCenter = Alignment.INSTANCE.getBottomCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(bottomCenter, false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM893backgroundbw27NRU$default);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composerStartRestartGroup);
                        Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2118415070, "C59@2525L13,59@2562L57,58@2390L229:NoteDemoControls.kt#o00eoc");
                        SurfaceKt.m3198SurfaceT9BRK9s(TestTagKt.testTag(SizeKt.fillMaxWidth$default(SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, f5, 1, null), 0.0f, 1, null), "note_demo_bottom_sheet"), BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6), CloudColors.INSTANCE.m8549getBackground0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1521194779, true, new Function2() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return NoteDemoControlsKt.WorkbenchModalSheet_uFdPcIQ$lambda$12$lambda$11(content, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 12583296, 120);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1245817233);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "66@2974L29,66@2920L83");
                        f5 = fM8149constructorimpl;
                        SurfaceKt.m3198SurfaceT9BRK9s(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, CloudColors.INSTANCE.m8549getBackground0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1156869246, true, new Function2() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return NoteDemoControlsKt.WorkbenchModalSheet_uFdPcIQ$lambda$13(content, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 12583302, Imgproc.COLOR_YUV2BGRA_YVYU);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    f4 = f5;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-34637853);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "63@2694L59,63@2646L257");
                    f4 = fM8149constructorimpl;
                    ModalBottomSheetKt.m2879ModalBottomSheetYbuCTN8(onDismissRequest, null, ModalBottomSheetKt.rememberModalBottomSheetState(true, null, composerStartRestartGroup, 6, 2), f4, false, null, CloudColors.INSTANCE.m8549getBackground0d7_KjU(), 0L, 0.0f, 0L, null, null, null, content, composerStartRestartGroup, (i3 & 14) | 1597440 | ((i3 << 6) & 7168), ((i3 << 3) & 7168) | 6, 7074);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f3 = f4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NoteDemoControlsKt.WorkbenchModalSheet_uFdPcIQ$lambda$14(onDismissRequest, f3, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        f2 = f;
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            if (composerStartRestartGroup.changedInstance(content)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i3 |= i5;
        }
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            f3 = f2;
        } else {
            if (i6 != 0) {
                fM8149constructorimpl = C1364Dp.m8149constructorimpl(640.0f);
            } else {
                fM8149constructorimpl = f2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-905965218, i3, -1, "com.example.xie.workbench.WorkbenchModalSheet (NoteDemoControls.kt:52)");
            }
            ProvidableCompositionLocal<NoteDemoStep> providableCompositionLocal2 = LocalNoteDemo;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(providableCompositionLocal2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            noteDemoStep = (NoteDemoStep) objConsume2;
            if (noteDemoStep != null) {
                scene = noteDemoStep.getScene();
            } else {
                scene = null;
            }
            if (scene == null) {
                i4 = -1;
            } else {
                i4 = WhenMappings.$EnumSwitchMapping$0[scene.ordinal()];
            }
            if (i4 != -1) {
                if (i4 != 1) {
                    f5 = fM8149constructorimpl;
                    composerStartRestartGroup.startReplaceGroup(1245795376);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "55@2298L10,54@2227L402");
                    Modifier modifierM893backgroundbw27NRU$default2 = BackgroundKt.m893backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), BottomSheetDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6), null, 2, null);
                    Alignment bottomCenter2 = Alignment.INSTANCE.getBottomCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(bottomCenter2, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM893backgroundbw27NRU$default2);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composerStartRestartGroup);
                    Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2118415070, "C59@2525L13,59@2562L57,58@2390L229:NoteDemoControls.kt#o00eoc");
                    SurfaceKt.m3198SurfaceT9BRK9s(TestTagKt.testTag(SizeKt.fillMaxWidth$default(SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, f5, 1, null), 0.0f, 1, null), "note_demo_bottom_sheet"), BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6), CloudColors.INSTANCE.m8549getBackground0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1521194779, true, new Function2() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NoteDemoControlsKt.WorkbenchModalSheet_uFdPcIQ$lambda$12$lambda$11(content, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 12583296, 120);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1245817233);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "66@2974L29,66@2920L83");
                    f5 = fM8149constructorimpl;
                    SurfaceKt.m3198SurfaceT9BRK9s(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, CloudColors.INSTANCE.m8549getBackground0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1156869246, true, new Function2() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NoteDemoControlsKt.WorkbenchModalSheet_uFdPcIQ$lambda$13(content, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 12583302, Imgproc.COLOR_YUV2BGRA_YVYU);
                    composerStartRestartGroup.endReplaceGroup();
                }
                f4 = f5;
            } else {
                composerStartRestartGroup.startReplaceGroup(-34637853);
                ComposerKt.sourceInformation(composerStartRestartGroup, "63@2694L59,63@2646L257");
                f4 = fM8149constructorimpl;
                ModalBottomSheetKt.m2879ModalBottomSheetYbuCTN8(onDismissRequest, null, ModalBottomSheetKt.rememberModalBottomSheetState(true, null, composerStartRestartGroup, 6, 2), f4, false, null, CloudColors.INSTANCE.m8549getBackground0d7_KjU(), 0L, 0.0f, 0L, null, null, null, content, composerStartRestartGroup, (i3 & 14) | 1597440 | ((i3 << 6) & 7168), ((i3 << 3) & 7168) | 6, 7074);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            f3 = f4;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteDemoControlsKt.WorkbenchModalSheet_uFdPcIQ$lambda$14(onDismissRequest, f3, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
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
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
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
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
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

    /* JADX WARN: Code duplicated, block: B:65:0x0156  */
    public static final void NoteDemoDialog(final Function0<Unit> onDismissRequest, final DialogProperties properties, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Rect bounds;
        Rect viewport;
        SnapshotStateMap<Object, NoteDemoFocus.Target> targets;
        Collection<NoteDemoFocus.Target> collectionValues;
        Object next;
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1172305468);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NoteDemoDialog)N(onDismissRequest,properties,content)73@3181L7,80@3403L7,89@3772L7,91@3998L367,91@3901L464:NoteDemoControls.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onDismissRequest) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(properties) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(content) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1172305468, i2, -1, "com.example.xie.workbench.NoteDemoDialog (NoteDemoControls.kt:72)");
            }
            ProvidableCompositionLocal<NoteDemoStep> providableCompositionLocal = LocalNoteDemo;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(providableCompositionLocal);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            NoteDemoStep noteDemoStep = (NoteDemoStep) objConsume;
            if (noteDemoStep == null) {
                composerStartRestartGroup.startReplaceGroup(-1772914638);
                ComposerKt.sourceInformation(composerStartRestartGroup, "75@3221L45");
                AndroidDialog_androidKt.Dialog(onDismissRequest, properties, content, composerStartRestartGroup, i2 & 1022, 0);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NoteDemoControlsKt.NoteDemoDialog$lambda$15(onDismissRequest, properties, content, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                composerStartRestartGroup.startReplaceGroup(-1776103298);
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM893backgroundbw27NRU$default = BackgroundKt.m893backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0.15f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                ProvidableCompositionLocal<NoteDemoFocus> localNoteDemoFocus = NoteDemoSpotlightKt.getLocalNoteDemoFocus();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localNoteDemoFocus);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                NoteDemoFocus noteDemoFocus = (NoteDemoFocus) objConsume2;
                if (noteDemoStep.getScene() != NoteDemoScene.TEMPLATE || !noteDemoStep.getTargets().contains("模版") || noteDemoFocus == null || (targets = noteDemoFocus.getTargets()) == null || (collectionValues = targets.values()) == null) {
                    bounds = null;
                } else {
                    Iterator<T> it = collectionValues.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        NoteDemoFocus.Target target = (NoteDemoFocus.Target) next;
                        if (Intrinsics.areEqual(target.getId(), "模版") && !target.getBounds().isEmpty()) {
                            break;
                        }
                    }
                    NoteDemoFocus.Target target2 = (NoteDemoFocus.Target) next;
                    if (target2 != null) {
                        bounds = target2.getBounds();
                    } else {
                        bounds = null;
                    }
                }
                if (bounds == null) {
                    composerStartRestartGroup.startReplaceGroup(-1772484513);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "85@3654L64");
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM893backgroundbw27NRU$default);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composerStartRestartGroup);
                    Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2023414594, "C85@3707L9:NoteDemoControls.kt#o00eoc");
                    content.invoke(composerStartRestartGroup, Integer.valueOf((i2 >> 6) & 14));
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    } else {
                        function2 = new Function2() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return NoteDemoControlsKt.NoteDemoDialog$lambda$18(onDismissRequest, properties, content, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                    }
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1776103298);
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume3 = composerStartRestartGroup.consume(localDensity);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final Density density = (Density) objConsume3;
                    BoxWithConstraintsKt.BoxWithConstraints(PaddingKt.m1451paddingqDBjuR0$default(modifierM893backgroundbw27NRU$default, 0.0f, C1364Dp.m8149constructorimpl(density.mo1030toDpu2uoSUM(RangesKt.coerceAtLeast(bounds.getBottom() - ((noteDemoFocus == null || (viewport = noteDemoFocus.getViewport()) == null) ? 0.0f : viewport.getTop()), 0.0f)) + C1364Dp.m8149constructorimpl(8.0f)), 0.0f, 0.0f, 13, null), Alignment.INSTANCE.getCenter(), false, ComposableLambdaKt.rememberComposableLambda(1730143770, true, new Function3() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return NoteDemoControlsKt.NoteDemoDialog$lambda$20(density, content, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 3120, 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteDemoControlsKt.NoteDemoDialog$lambda$21(onDismissRequest, properties, content, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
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
            CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalDensity().provides(DensityKt.Density(density.getDensity() * RangesKt.coerceIn(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM() / C1364Dp.m8149constructorimpl(density.getFontScale() > 1.3f ? 290.0f : 270.0f), 0.5f, 1.0f), density.getFontScale())), (Function2<? super Composer, ? super Integer, Unit>) function2, composer, ProvidedValue.$stable);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void NoteDemoConnection(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1011292174);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NoteDemoConnection)N(state)101@4454L24,102@4500L611,114@5145L36,114@5116L65,115@5186L43:NoteDemoControls.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1011292174, i2, -1, "com.example.xie.workbench.NoteDemoConnection (NoteDemoControls.kt:100)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1189165515, "CC(remember):NoteDemoControls.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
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
                composerStartRestartGroup.updateRememberedValue(machineConnectionState);
                objRememberedValue2 = machineConnectionState;
            }
            final MachineConnectionState machineConnectionState2 = (MachineConnectionState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1189145450, "CC(remember):NoteDemoControls.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(machineConnectionState2);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NoteDemoControlsKt.NoteDemoConnection$lambda$25$lambda$24(machineConnectionState2, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.DisposableEffect(machineConnectionState2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue3, composerStartRestartGroup, 0);
            UsbMachineScreensKt.MachineConnectionContent(state, machineConnectionState2, composerStartRestartGroup, i2 & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteDemoControlsKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteDemoControlsKt.NoteDemoConnection$lambda$26(state, i, (Composer) obj, ((Integer) obj2).intValue());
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
                NoteDemoFocus noteDemoFocus2 = noteDemoFocus;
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
                machineConnectionState.close();
            }
        };
    }
}
