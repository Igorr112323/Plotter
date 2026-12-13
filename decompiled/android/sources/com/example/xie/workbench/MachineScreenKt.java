package com.example.xie.workbench;

import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.RotateKt;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiRuntime;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.MachineFrame;
import com.example.xie.workbench.machine.MotionController;
import com.example.xie.workbench.machine.MotionUiKt;
import com.example.xie.workbench.machine.UsbPortInfo;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* compiled from: MachineScreen.kt */
@Metadata(m443d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\b\u001a5\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0003¢\u0006\u0002\u0010\u0011\u001a\u0015\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\b\u001a\u0015\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\b¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u008e\u0002"}, m444d2 = {"DeviceConnectionCard", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "MachineScreen", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "JogButton", "direction", "Lcom/example/xie/workbench/JogDirection;", "glyph", "Lcom/example/xie/workbench/Glyph;", "allow", "Lkotlin/Function0;", "", "(Lcom/example/xie/workbench/JogDirection;Lcom/example/xie/workbench/Glyph;Lcom/example/xie/workbench/WorkbenchState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "JogDistancePicker", "WritingAreaMeasurementSheet", "app", "expanded", "recording", "message", ""}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class MachineScreenKt {
    static final Unit DeviceConnectionCard$lambda$4(WorkbenchState workbenchState, Modifier modifier, int i, int i2, Composer composer, int i3) {
        DeviceConnectionCard(workbenchState, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final boolean JogButton$lambda$26$lambda$25() {
        return true;
    }

    static final Unit JogButton$lambda$32(JogDirection jogDirection, Glyph glyph, WorkbenchState workbenchState, Function0 function0, int i, int i2, Composer composer, int i3) {
        JogButton(jogDirection, glyph, workbenchState, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit JogDistancePicker$lambda$48(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        JogDistancePicker(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MachineScreen$lambda$24(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        MachineScreen(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit WritingAreaMeasurementSheet$lambda$49(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        WritingAreaMeasurementSheet(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit WritingAreaMeasurementSheet$lambda$79(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        WritingAreaMeasurementSheet(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DeviceConnectionCard(final com.example.xie.workbench.WorkbenchState r19, androidx.compose.p000ui.Modifier r20, androidx.compose.runtime.Composer r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.MachineScreenKt.DeviceConnectionCard(com.example.xie.workbench.WorkbenchState, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit DeviceConnectionCard$lambda$1$lambda$0(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.DEVICE_DETAIL);
        return Unit.INSTANCE;
    }

    static final Unit DeviceConnectionCard$lambda$3(WorkbenchState workbenchState, ColumnScope CloudCard, Composer composer, int i) {
        String str;
        String str2;
        UsbPortInfo selected;
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C27@1105L1085:MachineScreen.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1008948510, i, -1, "com.example.xie.workbench.DeviceConnectionCard.<anonymous> (MachineScreen.kt:27)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, composer, 54);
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
            Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 344667977, "C28@1224L22,29@1285L7,36@1708L10,36@1653L141,43@1988L127,45@2128L52:MachineScreen.kt#o00eoc");
            ComponentsKt.m8570IconTileFNF3uiM(Glyph.DEVICE, null, 0L, composer, 6, 6);
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localNoteDemo);
            ComposerKt.sourceInformationMarkerEnd(composer);
            NoteDemoStep noteDemoStep = (NoteDemoStep) consume;
            NoteDemoScene scene = noteDemoStep != null ? noteDemoStep.getScene() : null;
            boolean z = scene == NoteDemoScene.MACHINE_PAGE;
            MachineConnectionState machine = workbenchState.getMachine();
            if (machine == null || (selected = machine.getSelected()) == null || (str = selected.getLabel()) == null) {
                if (z && workbenchState.getConnected()) {
                    str = MachineOperationDemoKt.DemoMachineName;
                } else if (workbenchState.getMachine() != null || z || scene == NoteDemoScene.MACHINE) {
                    str = "连接写字机";
                } else {
                    str = "写字机 A";
                }
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), (z && workbenchState.getConnected()) ? false : true, composer, 0, 0, 65532);
            if (!workbenchState.getConnected()) {
                str2 = "未连接";
            } else if (workbenchState.getMachine() != null || z) {
                str2 = "已连接";
            } else {
                str2 = "演示连接";
            }
            ComponentsKt.m8568BadgeRIQooxk(str2, workbenchState.getConnected() ? CloudColors.INSTANCE.m8555getGreenInk0d7_KjU() : CloudColors.INSTANCE.m8559getMuted0d7_KjU(), workbenchState.getConnected() ? CloudColors.INSTANCE.m8556getGreenSoft0d7_KjU() : CloudColors.INSTANCE.m8549getBackground0d7_KjU(), composer, 0, 0);
            ComponentsKt.m8572Symbolcf5BqRc(Glyph.CHEVRON, SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(18.0f)), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), null, composer, 438, 8);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    public static final void MachineScreen(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(70035874);
        ComposerKt.sourceInformation(startRestartGroup, "C(MachineScreen)N(state)54@2339L3405,54@2328L3416:MachineScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(70035874, i2, -1, "com.example.xie.workbench.MachineScreen (MachineScreen.kt:51)");
            }
            final DemoTask activeTask = state.getActiveTask();
            MachineConnectionState machine = state.getMachine();
            final MotionController motion = machine != null ? machine.getMotion() : null;
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1148328707, true, new Function3() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MachineScreenKt.MachineScreen$lambda$23(WorkbenchState.this, motion, activeTask, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, KyberEngine.KyberPolyBytes, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MachineScreenKt.MachineScreen$lambda$24(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit MachineScreen$lambda$23(final WorkbenchState workbenchState, MotionController motionController, final DemoTask demoTask, ColumnScope ScrollPage, Composer composer, int i) {
        int i2;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer2, "C55@2416L23,55@2349L91,56@2537L268,56@2449L356,67@3375L1592,67@3276L1691:MachineScreen.kt#o00eoc");
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1148328707, i, -1, "com.example.xie.workbench.MachineScreen.<anonymous> (MachineScreen.kt:55)");
            }
            DeviceConnectionCard(workbenchState, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "machine_connection"), "连接写字机", composer2, 54), composer2, 0, 0);
            ComponentsKt.m8569CloudCard3Q90X8A(TestTagKt.testTag(Modifier.INSTANCE, "machine_auto_connect"), 0L, C0747Dp.m8149constructorimpl(4.0f), C0747Dp.m8149constructorimpl(12.0f), ComposableLambdaKt.rememberComposableLambda(684510243, true, new Function3() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MachineScreenKt.MachineScreen$lambda$23$lambda$7(WorkbenchState.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, 28038, 2);
            if (motionController != null) {
                composer2.startReplaceGroup(-445496976);
                ComposerKt.sourceInformation(composer2, "63@2878L24");
                MotionUiKt.MotionStatusCard(motionController, composer2, 0);
                if (workbenchState.getTrialMode() || motionController.getBusy() || CollectionsKt.listOf((Object[]) new MotionController.WritingStep[]{MotionController.WritingStep.READY, MotionController.WritingStep.LOGIN}).contains(motionController.getWritingStep())) {
                    i2 = -448318875;
                    composer2.startReplaceGroup(-448318875);
                } else {
                    composer2.startReplaceGroup(-445203220);
                    ComposerKt.sourceInformation(composer2, "65@3221L10,65@3136L121");
                    i2 = -448318875;
                    LocalizedUiKt.m8673UiTextIbK3jfQ(motionController.getWritingHint(), TestTagKt.testTag(Modifier.INSTANCE, "machine_writing_step"), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), false, composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                    composer2 = composer;
                }
                composer2.endReplaceGroup();
            } else {
                i2 = -448318875;
                composer2.startReplaceGroup(-448318875);
            }
            composer2.endReplaceGroup();
            ComponentsKt.m8569CloudCard3Q90X8A(TestTagKt.testTag(Modifier.INSTANCE, "machine_manual_controls"), 0L, C0747Dp.m8149constructorimpl(8.0f), C0747Dp.m8149constructorimpl(14.0f), ComposableLambdaKt.rememberComposableLambda(1150720602, true, new Function3() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MachineScreenKt.MachineScreen$lambda$23$lambda$16(WorkbenchState.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, 28038, 2);
            if (workbenchState.currentMode() == CreationMode.FONDANT) {
                composer2.startReplaceGroup(i2);
            } else {
                composer2.startReplaceGroup(-443322760);
                ComposerKt.sourceInformation(composer2, "91@5037L373");
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor);
                } else {
                    composer2.useNode();
                }
                Composer m4636constructorimpl = Updater.m4636constructorimpl(composer2);
                Updater.m4644setimpl(m4636constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 1096290710, "C93@5249L88,92@5084L253,96@5354L42:MachineScreen.kt#o00eoc");
                Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "writing_area_measure");
                boolean z = !workbenchState.getHasSvip() || (motionController != null && motionController.getCanStartManualControl());
                ComposerKt.sourceInformationMarkerStart(composer2, 728105933, "CC(remember):MachineScreen.kt#9igjgp");
                boolean changedInstance = composer2.changedInstance(workbenchState);
                Object rememberedValue = composer2.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MachineScreenKt.MachineScreen$lambda$23$lambda$19$lambda$18$lambda$17(WorkbenchState.this);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("书写区域测量", testTag, false, z, (Function0) rememberedValue, composer, 54, 4);
                composer2 = composer;
                ComponentsKt.SvipMark(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), composer2, 0, 0);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            }
            composer2.endReplaceGroup();
            if (demoTask != null) {
                composer2.startReplaceGroup(-442905438);
                ComposerKt.sourceInformation(composer2, "100@5472L61,100@5602L126,100@5461L267");
                ComposerKt.sourceInformationMarkerStart(composer2, 262807962, "CC(remember):MachineScreen.kt#9igjgp");
                boolean changedInstance2 = composer2.changedInstance(workbenchState) | composer2.changedInstance(demoTask);
                Object rememberedValue2 = composer2.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MachineScreenKt.MachineScreen$lambda$23$lambda$21$lambda$20(WorkbenchState.this, demoTask);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.TextButton((Function0) rememberedValue2, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "machine_run_details"), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1471602125, true, new Function3() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MachineScreenKt.MachineScreen$lambda$23$lambda$22(DemoTask.this, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
                composer2 = composer;
            } else {
                composer2.startReplaceGroup(i2);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit MachineScreen$lambda$23$lambda$7(final WorkbenchState workbenchState, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C57@2677L118,57@2551L244:MachineScreen.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(684510243, i, -1, "com.example.xie.workbench.MachineScreen.<anonymous>.<anonymous> (MachineScreen.kt:57)");
            }
            boolean areEqual = Intrinsics.areEqual((Object) workbenchState.getToggles().get("autoConnect"), (Object) true);
            boolean z = !workbenchState.getHasLocalStore() || workbenchState.getStorageReady();
            ComposerKt.sourceInformationMarkerStart(composer, 684351833, "CC(remember):MachineScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MachineScreenKt.MachineScreen$lambda$23$lambda$7$lambda$6$lambda$5(WorkbenchState.this, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.ToggleSetting("自动连接", null, areEqual, z, true, false, (Function1) rememberedValue, composer, 24582, 34);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit MachineScreen$lambda$23$lambda$7$lambda$6$lambda$5(WorkbenchState workbenchState, boolean z) {
        workbenchState.setToggle("autoConnect", z);
        WorkbenchState.persistChanges$default(workbenchState, null, null, 3, null);
        return Unit.INSTANCE;
    }

    static final Unit MachineScreen$lambda$23$lambda$16(final WorkbenchState workbenchState, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C68@3389L418,74@3820L674,84@4507L24,85@4544L413:MachineScreen.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1150720602, i, -1, "com.example.xie.workbench.MachineScreen.<anonymous>.<anonymous> (MachineScreen.kt:68)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1383943508, "C69@3592L10,69@3536L78:MachineScreen.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ("手动控制", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 6, 0, 196604);
            Composer composer2 = composer;
            if (workbenchState.getMachine() == null) {
                composer2.startReplaceGroup(-1383829150);
                ComposerKt.sourceInformation(composer2, "71@3740L10,71@3677L98");
                LocalizedUiKt.m8673UiTextIbK3jfQ(workbenchState.getDemoPenRaised() ? "已抬笔" : "已落笔", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
                composer2 = composer;
            } else {
                composer2.startReplaceGroup(-1387460180);
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "machine_direction_pad");
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_42, centerHorizontally, composer2, 54);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, testTag);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor2);
            } else {
                composer2.useNode();
            }
            Composer m4636constructorimpl2 = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(m4636constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -255936716, "C76@4021L49,77@4087L323,82@4427L53:MachineScreen.kt#o00eoc");
            JogButton(JogDirection.f231UP, Glyph.ARROW_UP, workbenchState, null, composer2, 54, 8);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_43 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(16.0f));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_43, centerVertically2, composer2, 54);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, companion);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor3);
            } else {
                composer2.useNode();
            }
            Composer m4636constructorimpl3 = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(m4636constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1935096081, "C78@4214L53,79@4288L28,80@4337L55:MachineScreen.kt#o00eoc");
            JogButton(JogDirection.LEFT, Glyph.ARROW_LEFT, workbenchState, null, composer2, 54, 8);
            SpacerKt.Spacer(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(52.0f)), composer2, 6);
            JogButton(JogDirection.RIGHT, Glyph.ARROW_RIGHT, workbenchState, null, composer2, 54, 8);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            JogButton(JogDirection.DOWN, Glyph.ARROW_DOWN, workbenchState, null, composer, 54, 8);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            JogDistancePicker(workbenchState, composer, 0);
            Modifier testTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "machine_pen_controls");
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_44 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_44, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, testTag2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer m4636constructorimpl4 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl4, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 315155993, "C86@4773L26,86@4676L123,87@4916L27,87@4816L127:MachineScreen.kt#o00eoc");
            Modifier testTag3 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), "machine_pen_up");
            boolean canMovePen = workbenchState.getCanMovePen();
            ComposerKt.sourceInformationMarkerStart(composer, -266925479, "CC(remember):MachineScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MachineScreenKt.MachineScreen$lambda$23$lambda$16$lambda$15$lambda$12$lambda$11(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("抬笔", testTag3, false, canMovePen, (Function0) rememberedValue, composer, 6, 4);
            Modifier testTag4 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), "machine_pen_down");
            boolean canLowerPen = workbenchState.getCanLowerPen();
            ComposerKt.sourceInformationMarkerStart(composer, -266920902, "CC(remember):MachineScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(workbenchState);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MachineScreenKt.MachineScreen$lambda$23$lambda$16$lambda$15$lambda$14$lambda$13(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("落笔", testTag4, false, canLowerPen, (Function0) rememberedValue2, composer, 6, 4);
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

    static final Unit MachineScreen$lambda$23$lambda$16$lambda$15$lambda$12$lambda$11(WorkbenchState workbenchState) {
        workbenchState.setDemoPen(true);
        return Unit.INSTANCE;
    }

    static final Unit MachineScreen$lambda$23$lambda$16$lambda$15$lambda$14$lambda$13(WorkbenchState workbenchState) {
        workbenchState.setDemoPen(false);
        return Unit.INSTANCE;
    }

    static final Unit MachineScreen$lambda$23$lambda$19$lambda$18$lambda$17(WorkbenchState workbenchState) {
        if (workbenchState.requireSvip$app()) {
            workbenchState.setSheet("writingArea");
        }
        return Unit.INSTANCE;
    }

    static final Unit MachineScreen$lambda$23$lambda$21$lambda$20(WorkbenchState workbenchState, DemoTask demoTask) {
        workbenchState.setSelectedTaskId(Integer.valueOf(demoTask.getId()));
        workbenchState.navigate(Route.RUN);
        return Unit.INSTANCE;
    }

    static final Unit MachineScreen$lambda$23$lambda$22(DemoTask demoTask, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C101@5691L10,101@5620L94:MachineScreen.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1471602125, i, -1, "com.example.xie.workbench.MachineScreen.<anonymous>.<anonymous> (MachineScreen.kt:101)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(demoTask.getStatus().getLabel() + " · " + demoTask.getProgress() + "%", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelMedium(), false, composer, 0, 0, 196606);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void JogButton(final com.example.xie.workbench.JogDirection r30, com.example.xie.workbench.Glyph r31, final com.example.xie.workbench.WorkbenchState r32, kotlin.jvm.functions.Function0<java.lang.Boolean> r33, androidx.compose.runtime.Composer r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.MachineScreenKt.JogButton(com.example.xie.workbench.JogDirection, com.example.xie.workbench.Glyph, com.example.xie.workbench.WorkbenchState, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit JogButton$lambda$30$lambda$29(Function0 function0, WorkbenchState workbenchState, JogDirection jogDirection) {
        if (((Boolean) function0.invoke()).booleanValue()) {
            workbenchState.jog(jogDirection);
        }
        return Unit.INSTANCE;
    }

    static final Unit JogButton$lambda$28$lambda$27(JogDirection jogDirection, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text("向" + jogDirection.getLabel() + "移动"));
        return Unit.INSTANCE;
    }

    static final Unit JogButton$lambda$31(Glyph glyph, WorkbenchState workbenchState, RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C114@6429L84:MachineScreen.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(675567194, i, -1, "com.example.xie.workbench.JogButton.<anonymous> (MachineScreen.kt:114)");
            }
            ComponentsKt.m8572Symbolcf5BqRc(glyph, null, workbenchState.getCanJog() ? CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU() : Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, null), null, composer, 0, 10);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void JogDistancePicker(final WorkbenchState workbenchState, Composer composer, final int i) {
        int i2;
        boolean canJog;
        Composer startRestartGroup = composer.startRestartGroup(-1688915884);
        ComposerKt.sourceInformation(startRestartGroup, "C(JogDistancePicker)N(state)120@6610L34,121@6709L22,121@6649L1254:MachineScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changedInstance(workbenchState) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1688915884, i2, -1, "com.example.xie.workbench.JogDistancePicker (MachineScreen.kt:119)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 449476182, "CC(remember):MachineScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "machine_jog_distance"), "点动距离", startRestartGroup, 54);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, startRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, noteDemoTarget);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m4636constructorimpl = Updater.m4636constructorimpl(startRestartGroup);
            Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1128670102, "C123@6908L10,123@6852L78,124@6939L958:MachineScreen.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ("点动距离", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getTitleSmall(), false, startRestartGroup, 6, 0, 196604);
            Modifier m1498width3ABfNKs = SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(140.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m1498width3ABfNKs);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m4636constructorimpl2 = Updater.m4636constructorimpl(startRestartGroup);
            Updater.m4644setimpl(m4636constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 958446843, "C125@6996L19,127@7290L240,125@6981L549,131@7585L20,131@7607L280,131@7543L344:MachineScreen.kt#o00eoc");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 30917233, "CC(remember):MachineScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MachineScreenKt.JogDistancePicker$lambda$47$lambda$46$lambda$37$lambda$36(MutableState.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function0 function0 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier testTag = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "jog_distance_picker");
            MachineConnectionState machine = workbenchState.getMachine();
            if ((machine != null ? machine.getMotion() : null) != null) {
                MachineConnectionState machine2 = workbenchState.getMachine();
                Intrinsics.checkNotNull(machine2);
                MotionController motion = machine2.getMotion();
                Intrinsics.checkNotNull(motion);
                canJog = !motion.getBusy();
            } else {
                canJog = workbenchState.getCanJog();
            }
            ButtonKt.OutlinedButton(function0, testTag, canJog, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C0747Dp.m8149constructorimpl(12.0f)), null, null, BorderStrokeKt.m919BorderStrokecXLIe8U(C0747Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), null, null, ComposableLambdaKt.rememberComposableLambda(-1635969616, true, new Function3() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MachineScreenKt.JogDistancePicker$lambda$47$lambda$46$lambda$38(WorkbenchState.this, mutableState, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 806879286, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL);
            boolean JogDistancePicker$lambda$34 = JogDistancePicker$lambda$34(mutableState);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 30936082, "CC(remember):MachineScreen.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MachineScreenKt.JogDistancePicker$lambda$47$lambda$46$lambda$40$lambda$39(MutableState.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            AndroidMenu_androidKt.m2337DropdownMenuIlH_yew(JogDistancePicker$lambda$34, (Function0) rememberedValue3, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-518084253, true, new Function3() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MachineScreenKt.JogDistancePicker$lambda$47$lambda$46$lambda$45(WorkbenchState.this, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 48, 48, 2044);
            startRestartGroup = startRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MachineScreenKt.JogDistancePicker$lambda$48(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean JogDistancePicker$lambda$34(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void JogDistancePicker$lambda$35(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit JogDistancePicker$lambda$47$lambda$46$lambda$37$lambda$36(MutableState mutableState) {
        JogDistancePicker$lambda$35(mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit JogDistancePicker$lambda$47$lambda$46$lambda$38(WorkbenchState workbenchState, MutableState mutableState, RowScope OutlinedButton, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C128@7385L10,128@7308L99,129@7424L92:MachineScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(OutlinedButton) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1635969616, i2, -1, "com.example.xie.workbench.JogDistancePicker.<anonymous>.<anonymous>.<anonymous> (MachineScreen.kt:128)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(workbenchState.getJogDistanceMm() + " mm", RowScope.weight$default(OutlinedButton, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), false, composer, 0, 0, 196604);
            ComponentsKt.m8572Symbolcf5BqRc(Glyph.CHEVRON_DOWN, RotateKt.rotate(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(16.0f)), JogDistancePicker$lambda$34(mutableState) ? 180.0f : 0.0f), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), null, composer, 390, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit JogDistancePicker$lambda$47$lambda$46$lambda$40$lambda$39(MutableState mutableState) {
        JogDistancePicker$lambda$35(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit JogDistancePicker$lambda$47$lambda$46$lambda$45(final WorkbenchState workbenchState, final MutableState mutableState, ColumnScope DropdownMenu, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(DropdownMenu, "$this$DropdownMenu");
        ComposerKt.sourceInformation(composer2, "C*133@7706L29,133@7802L52,133@7682L173:MachineScreen.kt#o00eoc");
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-518084253, i, -1, "com.example.xie.workbench.JogDistancePicker.<anonymous>.<anonymous>.<anonymous> (MachineScreen.kt:132)");
            }
            Iterator<T> it = WorkbenchStateKt.getJogDistancesMm().iterator();
            while (it.hasNext()) {
                final int intValue = ((Number) it.next()).intValue();
                Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "jog_distance_" + intValue);
                ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1160317307, true, new Function2() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MachineScreenKt.m178x4760a5(intValue, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, -1723883521, "CC(remember):MachineScreen.kt#9igjgp");
                boolean changedInstance = composer2.changedInstance(workbenchState) | composer2.changed(intValue);
                Object rememberedValue = composer2.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MachineScreenKt.m179xee34b4be(WorkbenchState.this, intValue, mutableState);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                AndroidMenu_androidKt.DropdownMenuItem(rememberComposableLambda, (Function0) rememberedValue, testTag, null, null, false, null, null, null, composer2, 6, 504);
                composer2 = composer;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: JogDistancePicker$lambda$47$lambda$46$lambda$45$lambda$44$lambda$41 */
    static final Unit m178x4760a5(int i, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C133@7708L25:MachineScreen.kt#o00eoc");
        if (composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1160317307, i2, -1, "com.example.xie.workbench.JogDistancePicker.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MachineScreen.kt:133)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(String.valueOf(i), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: JogDistancePicker$lambda$47$lambda$46$lambda$45$lambda$44$lambda$43$lambda$42 */
    static final Unit m179xee34b4be(WorkbenchState workbenchState, int i, MutableState mutableState) {
        workbenchState.setJogDistance(i);
        JogDistancePicker$lambda$35(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x023f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void WritingAreaMeasurementSheet(final com.example.xie.workbench.WorkbenchState r25, androidx.compose.runtime.Composer r26, final int r27) {
        /*
            Method dump skipped, instructions count: 623
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.MachineScreenKt.WritingAreaMeasurementSheet(com.example.xie.workbench.WorkbenchState, androidx.compose.runtime.Composer, int):void");
    }

    private static final boolean WritingAreaMeasurementSheet$lambda$55(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WritingAreaMeasurementSheet$lambda$56(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String WritingAreaMeasurementSheet$lambda$58(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final double WritingAreaMeasurementSheet$delta(MachineFrame machineFrame, MachineFrame machineFrame2, int i) {
        return Math.abs(machineFrame2.getWork().get(i).doubleValue() - machineFrame.getWork().get(i).doubleValue());
    }

    static final Unit WritingAreaMeasurementSheet$lambda$62$lambda$61(WorkbenchState workbenchState, MutableState mutableState) {
        if (!WritingAreaMeasurementSheet$lambda$55(mutableState)) {
            workbenchState.setSheet(null);
        }
        return Unit.INSTANCE;
    }

    static final Unit WritingAreaMeasurementSheet$lambda$68(final SnapshotStateList snapshotStateList, final Pair pair, MotionController motionController, final WorkbenchState workbenchState, MutableState mutableState, final MutableState mutableState2, final CreationMode creationMode, final int i, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C161@8947L532:MachineScreen.kt#o00eoc");
        boolean z = false;
        if (composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-586206952, i2, -1, "com.example.xie.workbench.WritingAreaMeasurementSheet.<anonymous> (MachineScreen.kt:161)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -441904039, "C162@9122L75,162@9039L158,166@9310L159,166@9210L259:MachineScreen.kt#o00eoc");
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            boolean z2 = (WritingAreaMeasurementSheet$lambda$55(mutableState) || snapshotStateList.isEmpty()) ? false : true;
            ComposerKt.sourceInformationMarkerStart(composer, -984083993, "CC(remember):MachineScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MachineScreenKt.m180x2caff5ee(SnapshotStateList.this, mutableState2);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("重测", weight$default, false, z2, (Function0) rememberedValue, composer, 24582, 4);
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            if (pair != null && !WritingAreaMeasurementSheet$lambda$55(mutableState) && motionController.getCanStartManualControl()) {
                z = true;
            }
            ComposerKt.sourceInformationMarkerStart(composer, -984077893, "CC(remember):MachineScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState) | composer.changed(pair);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MachineScreenKt.m181x56795b72(WorkbenchState.this, creationMode, i, pair);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("应用", weight$default2, z, null, (Function0) rememberedValue2, composer, 6, 8);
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

    /* renamed from: WritingAreaMeasurementSheet$lambda$68$lambda$67$lambda$64$lambda$63 */
    static final Unit m180x2caff5ee(SnapshotStateList snapshotStateList, MutableState mutableState) {
        snapshotStateList.clear();
        mutableState.setValue("");
        return Unit.INSTANCE;
    }

    /* renamed from: WritingAreaMeasurementSheet$lambda$68$lambda$67$lambda$66$lambda$65 */
    static final Unit m181x56795b72(WorkbenchState workbenchState, CreationMode creationMode, int i, Pair pair) {
        if (workbenchState.requireSvip$app()) {
            Intrinsics.checkNotNull(pair);
            if (workbenchState.applyMeasuredWritingArea$app(creationMode, i, (float) ((Number) pair.getFirst()).doubleValue(), (float) ((Number) pair.getSecond()).doubleValue())) {
                workbenchState.setSheet(null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x009e, code lost:
    
        if (r1 == null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit WritingAreaMeasurementSheet$lambda$78(final androidx.compose.runtime.snapshots.SnapshotStateList r30, java.util.List r31, kotlin.Pair r32, final com.example.xie.workbench.WorkbenchState r33, final com.example.xie.workbench.machine.MotionController r34, final kotlinx.coroutines.CoroutineScope r35, final androidx.compose.runtime.MutableState r36, final androidx.compose.runtime.MutableState r37, androidx.compose.foundation.layout.ColumnScope r38, androidx.compose.runtime.Composer r39, int r40) {
        /*
            Method dump skipped, instructions count: 866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.MachineScreenKt.WritingAreaMeasurementSheet$lambda$78(androidx.compose.runtime.snapshots.SnapshotStateList, java.util.List, kotlin.Pair, com.example.xie.workbench.WorkbenchState, com.example.xie.workbench.machine.MotionController, kotlinx.coroutines.CoroutineScope, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    static final Unit WritingAreaMeasurementSheet$lambda$78$lambda$77$lambda$76(WorkbenchState workbenchState, CoroutineScope coroutineScope, MotionController motionController, SnapshotStateList snapshotStateList, MutableState mutableState, MutableState mutableState2) {
        if (workbenchState.requireSvip$app()) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new MachineScreenKt$WritingAreaMeasurementSheet$3$4$1$1(motionController, snapshotStateList, mutableState, mutableState2, null), 3, null);
        }
        return Unit.INSTANCE;
    }
}
