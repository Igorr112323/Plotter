package com.example.xie.workbench;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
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
import androidx.compose.p000ui.semantics.Role;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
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
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: MachineScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\b\u001a5\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0003¢\u0006\u0002\u0010\u0011\u001a\u0015\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\b\u001a\u0015\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\b¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u008e\u0002"}, m444d2 = {"DeviceConnectionCard", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "MachineScreen", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "JogButton", "direction", "Lcom/example/xie/workbench/JogDirection;", "glyph", "Lcom/example/xie/workbench/Glyph;", "allow", "Lkotlin/Function0;", "", "(Lcom/example/xie/workbench/JogDirection;Lcom/example/xie/workbench/Glyph;Lcom/example/xie/workbench/WorkbenchState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "JogDistancePicker", "WritingAreaMeasurementSheet", "app", "expanded", "recording", "message", ""}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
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

    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00db  */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    public static final void DeviceConnectionCard(final WorkbenchState state, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier4;
        boolean zChangedInstance;
        Object objRememberedValue;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-138730052);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DeviceConnectionCard)N(state,modifier)26@1054L39,26@1095L1101,26@1005L1191:MachineScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                if (i4 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-138730052, i3, -1, "com.example.xie.workbench.DeviceConnectionCard (MachineScreen.kt:25)");
                }
                Role roleM7361boximpl = Role.m7361boximpl(Role.INSTANCE.m7368getButtono7Vup1c());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -175589085, "CC(remember):MachineScreen.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(state);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MachineScreenKt.DeviceConnectionCard$lambda$1$lambda$0(state);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                modifier3 = modifier4;
                ComponentsKt.m8569CloudCard3Q90X8A(ClickableKt.m928clickableoSLSa3U$default(modifier4, false, null, roleM7361boximpl, null, (Function0) objRememberedValue, 11, null), 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1008948510, true, new Function3() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MachineScreenKt.DeviceConnectionCard$lambda$3(state, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 24576, 14);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MachineScreenKt.DeviceConnectionCard$lambda$4(state, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            if (i4 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-138730052, i3, -1, "com.example.xie.workbench.DeviceConnectionCard (MachineScreen.kt:25)");
            }
            Role roleM7361boximpl2 = Role.m7361boximpl(Role.INSTANCE.m7368getButtono7Vup1c());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -175589085, "CC(remember):MachineScreen.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(state);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MachineScreenKt.DeviceConnectionCard$lambda$1$lambda$0(state);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MachineScreenKt.DeviceConnectionCard$lambda$1$lambda$0(state);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            modifier3 = modifier4;
            ComponentsKt.m8569CloudCard3Q90X8A(ClickableKt.m928clickableoSLSa3U$default(modifier4, false, null, roleM7361boximpl2, null, (Function0) objRememberedValue, 11, null), 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1008948510, true, new Function3() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MachineScreenKt.DeviceConnectionCard$lambda$3(state, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MachineScreenKt.DeviceConnectionCard$lambda$4(state, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit DeviceConnectionCard$lambda$1$lambda$0(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.DEVICE_DETAIL);
        return Unit.INSTANCE;
    }

    static final Unit DeviceConnectionCard$lambda$3(WorkbenchState workbenchState, ColumnScope CloudCard, Composer composer, int i) {
        String label;
        String str;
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
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composer, 54);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 344667977, "C28@1224L22,29@1285L7,36@1708L10,36@1653L141,43@1988L127,45@2128L52:MachineScreen.kt#o00eoc");
            ComponentsKt.m8570IconTileFNF3uiM(Glyph.DEVICE, null, 0L, composer, 6, 6);
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localNoteDemo);
            ComposerKt.sourceInformationMarkerEnd(composer);
            NoteDemoStep noteDemoStep = (NoteDemoStep) objConsume;
            NoteDemoScene scene = noteDemoStep != null ? noteDemoStep.getScene() : null;
            boolean z = scene == NoteDemoScene.MACHINE_PAGE;
            MachineConnectionState machine = workbenchState.getMachine();
            if (machine == null || (selected = machine.getSelected()) == null || (label = selected.getLabel()) == null) {
                if (z && workbenchState.getConnected()) {
                    label = MachineOperationDemoKt.DemoMachineName;
                } else if (workbenchState.getMachine() != null || z || scene == NoteDemoScene.MACHINE) {
                    label = "连接写字机";
                } else {
                    label = "写字机 A";
                }
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(label, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), (z && workbenchState.getConnected()) ? false : true, composer, 0, 0, 65532);
            if (!workbenchState.getConnected()) {
                str = "未连接";
            } else if (workbenchState.getMachine() != null || z) {
                str = "已连接";
            } else {
                str = "演示连接";
            }
            ComponentsKt.m8568BadgeRIQooxk(str, workbenchState.getConnected() ? CloudColors.INSTANCE.m8555getGreenInk0d7_KjU() : CloudColors.INSTANCE.m8559getMuted0d7_KjU(), workbenchState.getConnected() ? CloudColors.INSTANCE.m8556getGreenSoft0d7_KjU() : CloudColors.INSTANCE.m8549getBackground0d7_KjU(), composer, 0, 0);
            ComponentsKt.m8572Symbolcf5BqRc(Glyph.CHEVRON, SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(18.0f)), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), null, composer, 438, 8);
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
        Composer composerStartRestartGroup = composer.startRestartGroup(70035874);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MachineScreen)N(state)54@2339L3405,54@2328L3416:MachineScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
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
                    return MachineScreenKt.MachineScreen$lambda$23(state, motion, activeTask, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, KyberEngine.KyberPolyBytes, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MachineScreenKt.MachineScreen$lambda$24(state, i, (Composer) obj, ((Integer) obj2).intValue());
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
            ComponentsKt.m8569CloudCard3Q90X8A(TestTagKt.testTag(Modifier.INSTANCE, "machine_auto_connect"), 0L, C1364Dp.m8149constructorimpl(4.0f), C1364Dp.m8149constructorimpl(12.0f), ComposableLambdaKt.rememberComposableLambda(684510243, true, new Function3() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MachineScreenKt.MachineScreen$lambda$23$lambda$7(workbenchState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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
            ComponentsKt.m8569CloudCard3Q90X8A(TestTagKt.testTag(Modifier.INSTANCE, "machine_manual_controls"), 0L, C1364Dp.m8149constructorimpl(8.0f), C1364Dp.m8149constructorimpl(14.0f), ComposableLambdaKt.rememberComposableLambda(1150720602, true, new Function3() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MachineScreenKt.MachineScreen$lambda$23$lambda$16(workbenchState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, 28038, 2);
            if (workbenchState.currentMode() == CreationMode.FONDANT) {
                composer2.startReplaceGroup(i2);
            } else {
                composer2.startReplaceGroup(-443322760);
                ComposerKt.sourceInformation(composer2, "91@5037L373");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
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
                Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composer2);
                Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 1096290710, "C93@5249L88,92@5084L253,96@5354L42:MachineScreen.kt#o00eoc");
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "writing_area_measure");
                boolean z = !workbenchState.getHasSvip() || (motionController != null && motionController.getCanStartManualControl());
                ComposerKt.sourceInformationMarkerStart(composer2, 728105933, "CC(remember):MachineScreen.kt#9igjgp");
                boolean zChangedInstance = composer2.changedInstance(workbenchState);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MachineScreenKt.MachineScreen$lambda$23$lambda$19$lambda$18$lambda$17(workbenchState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("书写区域测量", modifierTestTag, false, z, (Function0) objRememberedValue, composer, 54, 4);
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
                boolean zChangedInstance2 = composer2.changedInstance(workbenchState) | composer2.changedInstance(demoTask);
                Object objRememberedValue2 = composer2.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MachineScreenKt.MachineScreen$lambda$23$lambda$21$lambda$20(workbenchState, demoTask);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.TextButton((Function0) objRememberedValue2, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "machine_run_details"), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1471602125, true, new Function3() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MachineScreenKt.MachineScreen$lambda$23$lambda$22(demoTask, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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
            boolean zAreEqual = Intrinsics.areEqual((Object) workbenchState.getToggles().get("autoConnect"), (Object) true);
            boolean z = !workbenchState.getHasLocalStore() || workbenchState.getStorageReady();
            ComposerKt.sourceInformationMarkerStart(composer, 684351833, "CC(remember):MachineScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MachineScreenKt.MachineScreen$lambda$23$lambda$7$lambda$6$lambda$5(workbenchState, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.ToggleSetting("自动连接", null, zAreEqual, z, true, false, (Function1) objRememberedValue, composer, 24582, 34);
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
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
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
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "machine_direction_pad");
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, centerHorizontally, composer2, 54);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierTestTag);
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
            Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -255936716, "C76@4021L49,77@4087L323,82@4427L53:MachineScreen.kt#o00eoc");
            JogButton(JogDirection.UP, Glyph.ARROW_UP, workbenchState, null, composer2, 54, 8);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_6 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(16.0f));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_6, centerVertically2, composer2, 54);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, companion);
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
            Composer composerM4636constructorimpl3 = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1935096081, "C78@4214L53,79@4288L28,80@4337L55:MachineScreen.kt#o00eoc");
            JogButton(JogDirection.LEFT, Glyph.ARROW_LEFT, workbenchState, null, composer2, 54, 8);
            SpacerKt.Spacer(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(52.0f)), composer2, 6);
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
            Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "machine_pen_controls");
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_7 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_7, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierTestTag2);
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
            Composer composerM4636constructorimpl4 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(composerM4636constructorimpl4, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 315155993, "C86@4773L26,86@4676L123,87@4916L27,87@4816L127:MachineScreen.kt#o00eoc");
            Modifier modifierTestTag3 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), "machine_pen_up");
            boolean canMovePen = workbenchState.getCanMovePen();
            ComposerKt.sourceInformationMarkerStart(composer, -266925479, "CC(remember):MachineScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MachineScreenKt.MachineScreen$lambda$23$lambda$16$lambda$15$lambda$12$lambda$11(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("抬笔", modifierTestTag3, false, canMovePen, (Function0) objRememberedValue, composer, 6, 4);
            Modifier modifierTestTag4 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), "machine_pen_down");
            boolean canLowerPen = workbenchState.getCanLowerPen();
            ComposerKt.sourceInformationMarkerStart(composer, -266920902, "CC(remember):MachineScreen.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(workbenchState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MachineScreenKt.MachineScreen$lambda$23$lambda$16$lambda$15$lambda$14$lambda$13(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("落笔", modifierTestTag4, false, canLowerPen, (Function0) objRememberedValue2, composer, 6, 4);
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

    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:45:0x009a  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:61:0x0178  */
    /* JADX WARN: Code duplicated, block: B:62:0x017a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0183  */
    /* JADX WARN: Code duplicated, block: B:66:0x0185  */
    /* JADX WARN: Code duplicated, block: B:73:0x019b  */
    /* JADX WARN: Code duplicated, block: B:76:0x01de  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    private static final void JogButton(final JogDirection jogDirection, Glyph glyph, final WorkbenchState workbenchState, Function0<Boolean> function0, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Boolean> function1;
        boolean z;
        final Glyph glyph2;
        final Function0<Boolean> function2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i4;
        boolean z2;
        Object objRememberedValue;
        final Function0<Boolean> function3;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objRememberedValue2;
        Object objRememberedValue3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1724053108);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(JogButton)N(direction,glyph,state,allow)108@5862L6,110@6017L22,111@6059L103,113@6339L78,110@5932L35,113@6419L100,110@5917L602:MachineScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(jogDirection.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(glyph.ordinal()) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(workbenchState) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                function1 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (i5 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042343122, "CC(remember):MachineScreen.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(MachineScreenKt.JogButton$lambda$26$lambda$25());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function1 = (Function0) objRememberedValue3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1724053108, i3, -1, "com.example.xie.workbench.JogButton (MachineScreen.kt:108)");
                }
                String str = "jog_" + jogDirection.name();
                Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(52.0f)), str), str, composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042349523, "CC(remember):MachineScreen.kt#9igjgp");
                i4 = i3 & 14;
                if (i4 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda29
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MachineScreenKt.JogButton$lambda$28$lambda$27(jogDirection, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierNoteDemoTarget, false, (Function1) objRememberedValue, 1, null);
                boolean canJog = workbenchState.getCanJog();
                PaddingValues paddingValuesM1440PaddingValues0680j_4 = PaddingKt.m1440PaddingValues0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(16.0f));
                BorderStroke borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                function3 = function1;
                ButtonColors buttonColorsM2402outlinedButtonColorsro_MJ88 = ButtonDefaults.INSTANCE.m2402outlinedButtonColorsro_MJ88(CloudColors.INSTANCE.m8551getBlueSoft0d7_KjU(), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042345391, "CC(remember):MachineScreen.kt#9igjgp");
                if ((i3 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(workbenchState) | z3;
                if (i4 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = zChangedInstance | z4;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z5 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MachineScreenKt.JogButton$lambda$30$lambda$29(function3, workbenchState, jogDirection);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                glyph2 = glyph;
                ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierSemantics$default, canJog, roundedCornerShapeM1755RoundedCornerShape0680j_4, buttonColorsM2402outlinedButtonColorsro_MJ88, null, borderStrokeM919BorderStrokecXLIe8U, paddingValuesM1440PaddingValues0680j_4, null, ComposableLambdaKt.rememberComposableLambda(675567194, true, new Function3() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MachineScreenKt.JogButton$lambda$31(glyph2, workbenchState, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 819462144, 288);
                composerStartRestartGroup = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function3;
            } else {
                glyph2 = glyph;
                composerStartRestartGroup.skipToGroupEnd();
                function2 = function1;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MachineScreenKt.JogButton$lambda$32(jogDirection, glyph2, workbenchState, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function1 = function0;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (i5 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042343122, "CC(remember):MachineScreen.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(MachineScreenKt.JogButton$lambda$26$lambda$25());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function1 = (Function0) objRememberedValue3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1724053108, i3, -1, "com.example.xie.workbench.JogButton (MachineScreen.kt:108)");
            }
            String str2 = "jog_" + jogDirection.name();
            Modifier modifierNoteDemoTarget2 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(52.0f)), str2), str2, composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042349523, "CC(remember):MachineScreen.kt#9igjgp");
            i4 = i3 & 14;
            if (i4 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MachineScreenKt.JogButton$lambda$28$lambda$27(jogDirection, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MachineScreenKt.JogButton$lambda$28$lambda$27(jogDirection, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierSemantics$default2 = SemanticsModifierKt.semantics$default(modifierNoteDemoTarget2, false, (Function1) objRememberedValue, 1, null);
            boolean canJog2 = workbenchState.getCanJog();
            PaddingValues paddingValuesM1440PaddingValues0680j_5 = PaddingKt.m1440PaddingValues0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(16.0f));
            BorderStroke borderStrokeM919BorderStrokecXLIe8U2 = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
            function3 = function1;
            ButtonColors buttonColorsM2402outlinedButtonColorsro_MJ89 = ButtonDefaults.INSTANCE.m2402outlinedButtonColorsro_MJ88(CloudColors.INSTANCE.m8551getBlueSoft0d7_KjU(), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042345391, "CC(remember):MachineScreen.kt#9igjgp");
            if ((i3 & 7168) == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(workbenchState) | z3;
            if (i4 == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = zChangedInstance2 | z4;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z5) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MachineScreenKt.JogButton$lambda$30$lambda$29(function3, workbenchState, jogDirection);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MachineScreenKt.JogButton$lambda$30$lambda$29(function3, workbenchState, jogDirection);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            glyph2 = glyph;
            ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierSemantics$default2, canJog2, roundedCornerShapeM1755RoundedCornerShape0680j_5, buttonColorsM2402outlinedButtonColorsro_MJ89, null, borderStrokeM919BorderStrokecXLIe8U2, paddingValuesM1440PaddingValues0680j_5, null, ComposableLambdaKt.rememberComposableLambda(675567194, true, new Function3() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MachineScreenKt.JogButton$lambda$31(glyph2, workbenchState, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 819462144, 288);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function3;
        } else {
            glyph2 = glyph;
            composerStartRestartGroup.skipToGroupEnd();
            function2 = function1;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MachineScreenKt.JogButton$lambda$32(jogDirection, glyph2, workbenchState, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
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
        Composer composerStartRestartGroup = composer.startRestartGroup(-1688915884);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(JogDistancePicker)N(state)120@6610L34,121@6709L22,121@6649L1254:MachineScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1688915884, i2, -1, "com.example.xie.workbench.JogDistancePicker (MachineScreen.kt:119)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 449476182, "CC(remember):MachineScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "machine_jog_distance"), "点动距离", composerStartRestartGroup, 54);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierNoteDemoTarget);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1128670102, "C123@6908L10,123@6852L78,124@6939L958:MachineScreen.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ("点动距离", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleSmall(), false, composerStartRestartGroup, 6, 0, 196604);
            Modifier modifierM1498width3ABfNKs = SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(140.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1498width3ABfNKs);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 958446843, "C125@6996L19,127@7290L240,125@6981L549,131@7585L20,131@7607L280,131@7543L344:MachineScreen.kt#o00eoc");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 30917233, "CC(remember):MachineScreen.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MachineScreenKt.JogDistancePicker$lambda$47$lambda$46$lambda$37$lambda$36(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function0 function0 = (Function0) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "jog_distance_picker");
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
            ButtonKt.OutlinedButton(function0, modifierTestTag, canJog, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(12.0f)), null, null, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), null, null, ComposableLambdaKt.rememberComposableLambda(-1635969616, true, new Function3() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MachineScreenKt.JogDistancePicker$lambda$47$lambda$46$lambda$38(workbenchState, mutableState, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 806879286, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL);
            boolean zJogDistancePicker$lambda$34 = JogDistancePicker$lambda$34(mutableState);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 30936082, "CC(remember):MachineScreen.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MachineScreenKt.JogDistancePicker$lambda$47$lambda$46$lambda$40$lambda$39(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            AndroidMenu_androidKt.m2337DropdownMenuIlH_yew(zJogDistancePicker$lambda$34, (Function0) objRememberedValue3, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-518084253, true, new Function3() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MachineScreenKt.JogDistancePicker$lambda$47$lambda$46$lambda$45(workbenchState, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 48, 2044);
            composerStartRestartGroup = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MachineScreenKt.JogDistancePicker$lambda$48(workbenchState, i, (Composer) obj, ((Integer) obj2).intValue());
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
            ComponentsKt.m8572Symbolcf5BqRc(Glyph.CHEVRON_DOWN, RotateKt.rotate(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(16.0f)), JogDistancePicker$lambda$34(mutableState) ? 180.0f : 0.0f), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), null, composer, 390, 8);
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
                final int iIntValue = ((Number) it.next()).intValue();
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "jog_distance_" + iIntValue);
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1160317307, true, new Function2() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MachineScreenKt.m178x4760a5(iIntValue, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, -1723883521, "CC(remember):MachineScreen.kt#9igjgp");
                boolean zChangedInstance = composer2.changedInstance(workbenchState) | composer2.changed(iIntValue);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MachineScreenKt.m179xee34b4be(workbenchState, iIntValue, mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                AndroidMenu_androidKt.DropdownMenuItem(composableLambdaRememberComposableLambda, (Function0) objRememberedValue, modifierTestTag, null, null, false, null, null, null, composer2, 6, 504);
                composer2 = composer;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: JogDistancePicker$lambda$47$lambda$46$lambda$45$lambda$44$lambda$41 */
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

    /* JADX INFO: renamed from: JogDistancePicker$lambda$47$lambda$46$lambda$45$lambda$44$lambda$43$lambda$42 */
    static final Unit m179xee34b4be(WorkbenchState workbenchState, int i, MutableState mutableState) {
        workbenchState.setJogDistance(i);
        JogDistancePicker$lambda$35(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x01d4  */
    public static final void WritingAreaMeasurementSheet(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        final WorkbenchState workbenchState;
        Composer composer2;
        Function2<? super Composer, ? super Integer, Unit> function2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final MotionController motion;
        final Pair pair;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1606100421);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WritingAreaMeasurementSheet)N(state)143@8045L24,144@8083L32,145@8129L45,146@8188L42,147@8248L60,148@8330L34,149@8384L31,160@8897L32,160@8937L548,170@9487L1752,160@8877L2362:MachineScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1606100421, i2, -1, "com.example.xie.workbench.WritingAreaMeasurementSheet (MachineScreen.kt:141)");
            }
            MachineConnectionState machine = state.getMachine();
            if (machine == null || (motion = machine.getMotion()) == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MachineScreenKt.WritingAreaMeasurementSheet$lambda$49(state, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1569239653, "CC(remember):MachineScreen.kt#9igjgp");
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = state.currentMode();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final CreationMode creationMode = (CreationMode) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1569238168, "CC(remember):MachineScreen.kt#9igjgp");
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = Integer.valueOf(((EditorDraft) MapsKt.getValue(state.getDrafts(), creationMode)).getPage());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final int iIntValue = ((Number) objRememberedValue3).intValue();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1569236283, "CC(remember):MachineScreen.kt#9igjgp");
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = Boolean.valueOf(state.getCoordinateConfig().getSwapXY());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                boolean zBooleanValue = ((Boolean) objRememberedValue4).booleanValue();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1569234345, "CC(remember):MachineScreen.kt#9igjgp");
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt.mutableStateListOf();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                final SnapshotStateList snapshotStateList = (SnapshotStateList) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1569231747, "CC(remember):MachineScreen.kt#9igjgp");
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                final MutableState mutableState = (MutableState) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1569230022, "CC(remember):MachineScreen.kt#9igjgp");
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                final MutableState mutableState2 = (MutableState) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final List listListOf = CollectionsKt.listOf((Object[]) new String[]{"左上", "左下", "右下"});
                if (snapshotStateList.size() == 3) {
                    MachineFrame machineFrame = (MachineFrame) ((Pair) snapshotStateList.get(0)).getSecond();
                    MachineFrame machineFrame2 = (MachineFrame) ((Pair) snapshotStateList.get(1)).getSecond();
                    double dWritingAreaMeasurementSheet$delta = WritingAreaMeasurementSheet$delta(machineFrame2, (MachineFrame) ((Pair) snapshotStateList.get(2)).getSecond(), zBooleanValue ? 1 : 0);
                    double dWritingAreaMeasurementSheet$delta2 = WritingAreaMeasurementSheet$delta(machineFrame, machineFrame2, !zBooleanValue ? 1 : 0);
                    Pair pairM451to = TuplesKt.m451to(Double.valueOf(dWritingAreaMeasurementSheet$delta), Double.valueOf(dWritingAreaMeasurementSheet$delta2));
                    if (10.0d > dWritingAreaMeasurementSheet$delta || dWritingAreaMeasurementSheet$delta > 500.0d || 10.0d > dWritingAreaMeasurementSheet$delta2 || dWritingAreaMeasurementSheet$delta2 > 500.0d) {
                        pair = null;
                    } else {
                        pair = pairM451to;
                    }
                } else {
                    pair = null;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1569213605, "CC(remember):MachineScreen.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(state);
                Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MachineScreenKt.WritingAreaMeasurementSheet$lambda$62$lambda$61(state, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-586206952, true, new Function2() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MachineScreenKt.WritingAreaMeasurementSheet$lambda$68(snapshotStateList, pair, motion, state, mutableState, mutableState2, creationMode, iIntValue, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                final Pair pair2 = pair;
                workbenchState = state;
                ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(207757994, true, new Function3() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MachineScreenKt.WritingAreaMeasurementSheet$lambda$78(snapshotStateList, listListOf, pair2, state, motion, coroutineScope, mutableState2, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                composer2 = composerStartRestartGroup;
                EditorSheetsKt.SheetFrame("书写区域测量", (Function0) objRememberedValue8, composableLambdaRememberComposableLambda, false, composableLambdaRememberComposableLambda2, composer2, 24966, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        workbenchState = state;
        composer2 = composerStartRestartGroup;
        composer2.skipToGroupEnd();
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MachineScreenKt.WritingAreaMeasurementSheet$lambda$79(workbenchState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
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
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -441904039, "C162@9122L75,162@9039L158,166@9310L159,166@9210L259:MachineScreen.kt#o00eoc");
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            boolean z2 = (WritingAreaMeasurementSheet$lambda$55(mutableState) || snapshotStateList.isEmpty()) ? false : true;
            ComposerKt.sourceInformationMarkerStart(composer, -984083993, "CC(remember):MachineScreen.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MachineScreenKt.m180x2caff5ee(snapshotStateList, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("重测", modifierWeight$default, false, z2, (Function0) objRememberedValue, composer, 24582, 4);
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            if (pair != null && !WritingAreaMeasurementSheet$lambda$55(mutableState) && motionController.getCanStartManualControl()) {
                z = true;
            }
            ComposerKt.sourceInformationMarkerStart(composer, -984077893, "CC(remember):MachineScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState) | composer.changed(pair);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MachineScreenKt.m181x56795b72(workbenchState, creationMode, i, pair);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("应用", modifierWeight$default2, z, null, (Function0) objRememberedValue2, composer, 6, 8);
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

    /* JADX INFO: renamed from: WritingAreaMeasurementSheet$lambda$68$lambda$67$lambda$64$lambda$63 */
    static final Unit m180x2caff5ee(SnapshotStateList snapshotStateList, MutableState mutableState) {
        snapshotStateList.clear();
        mutableState.setValue("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: WritingAreaMeasurementSheet$lambda$68$lambda$67$lambda$66$lambda$65 */
    static final Unit m181x56795b72(WorkbenchState workbenchState, CreationMode creationMode, int i, Pair pair) {
        if (workbenchState.requireSvip$app()) {
            Intrinsics.checkNotNull(pair);
            if (workbenchState.applyMeasuredWritingArea$app(creationMode, i, (float) ((Number) pair.getFirst()).doubleValue(), (float) ((Number) pair.getSecond()).doubleValue())) {
                workbenchState.setSheet(null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00a0  */
    static final Unit WritingAreaMeasurementSheet$lambda$78(final SnapshotStateList snapshotStateList, List list, Pair pair, final WorkbenchState workbenchState, final MotionController motionController, final CoroutineScope coroutineScope, final MutableState mutableState, final MutableState mutableState2, ColumnScope SheetFrame, Composer composer, int i) {
        String str;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C171@9497L219,175@9786L411,181@10206L24,183@10401L832,182@10239L994:MachineScreen.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(207757994, i, -1, "com.example.xie.workbench.WritingAreaMeasurementSheet.<anonymous> (MachineScreen.kt:171)");
            }
            if (snapshotStateList.size() < 3) {
                str = "点动对准" + list.get(snapshotStateList.size()) + "，停稳后记录位置。";
            } else if (pair != null) {
                str = "测得 " + EditorScreensKt.measureLabel((float) ((Number) pair.getFirst()).doubleValue()) + " × " + EditorScreensKt.measureLabel((float) ((Number) pair.getSecond()).doubleValue()) + " 毫米";
                if (str == null) {
                    str = "尺寸超出 10–500 毫米，请重测。";
                }
            } else {
                str = "尺寸超出 10–500 毫米，请重测。";
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            Composer composer2 = composer;
            if (WritingAreaMeasurementSheet$lambda$58(mutableState).length() > 0) {
                composer2.startReplaceGroup(2086945030);
                ComposerKt.sourceInformation(composer2, "174@9749L28");
                ComponentsKt.Notice(WritingAreaMeasurementSheet$lambda$58(mutableState), null, true, composer, KyberEngine.KyberPolyBytes, 2);
                composer2 = composer;
            } else {
                composer2.startReplaceGroup(261113624);
            }
            composer2.endReplaceGroup();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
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
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -504329768, "C176@9921L18,176@9870L70,177@10000L18,177@9953L66,178@10083L18,178@10032L70,179@10168L18,179@10115L72:MachineScreen.kt#o00eoc");
            JogDirection jogDirection = JogDirection.LEFT;
            Glyph glyph = Glyph.ARROW_LEFT;
            ComposerKt.sourceInformationMarkerStart(composer2, 1369205952, "CC(remember):MachineScreen.kt#9igjgp");
            boolean zChangedInstance = composer2.changedInstance(workbenchState);
            MachineScreenKt$WritingAreaMeasurementSheet$3$2$1$1 machineScreenKt$WritingAreaMeasurementSheet$3$2$1$1RememberedValue = composer2.rememberedValue();
            if (zChangedInstance || machineScreenKt$WritingAreaMeasurementSheet$3$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                machineScreenKt$WritingAreaMeasurementSheet$3$2$1$1RememberedValue = new MachineScreenKt$WritingAreaMeasurementSheet$3$2$1$1(workbenchState);
                composer2.updateRememberedValue(machineScreenKt$WritingAreaMeasurementSheet$3$2$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            boolean z = false;
            JogButton(jogDirection, glyph, workbenchState, (Function0) ((KFunction) machineScreenKt$WritingAreaMeasurementSheet$3$2$1$1RememberedValue), composer2, 54, 0);
            JogDirection jogDirection2 = JogDirection.UP;
            Glyph glyph2 = Glyph.ARROW_UP;
            ComposerKt.sourceInformationMarkerStart(composer2, 1369208480, "CC(remember):MachineScreen.kt#9igjgp");
            boolean zChangedInstance2 = composer2.changedInstance(workbenchState);
            MachineScreenKt$WritingAreaMeasurementSheet$3$2$2$1 machineScreenKt$WritingAreaMeasurementSheet$3$2$2$1RememberedValue = composer2.rememberedValue();
            if (zChangedInstance2 || machineScreenKt$WritingAreaMeasurementSheet$3$2$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                machineScreenKt$WritingAreaMeasurementSheet$3$2$2$1RememberedValue = new MachineScreenKt$WritingAreaMeasurementSheet$3$2$2$1(workbenchState);
                composer2.updateRememberedValue(machineScreenKt$WritingAreaMeasurementSheet$3$2$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            JogButton(jogDirection2, glyph2, workbenchState, (Function0) ((KFunction) machineScreenKt$WritingAreaMeasurementSheet$3$2$2$1RememberedValue), composer2, 54, 0);
            JogDirection jogDirection3 = JogDirection.DOWN;
            Glyph glyph3 = Glyph.ARROW_DOWN;
            ComposerKt.sourceInformationMarkerStart(composer2, 1369211136, "CC(remember):MachineScreen.kt#9igjgp");
            boolean zChangedInstance3 = composer2.changedInstance(workbenchState);
            MachineScreenKt$WritingAreaMeasurementSheet$3$2$3$1 machineScreenKt$WritingAreaMeasurementSheet$3$2$3$1RememberedValue = composer2.rememberedValue();
            if (zChangedInstance3 || machineScreenKt$WritingAreaMeasurementSheet$3$2$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                machineScreenKt$WritingAreaMeasurementSheet$3$2$3$1RememberedValue = new MachineScreenKt$WritingAreaMeasurementSheet$3$2$3$1(workbenchState);
                composer2.updateRememberedValue(machineScreenKt$WritingAreaMeasurementSheet$3$2$3$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            JogButton(jogDirection3, glyph3, workbenchState, (Function0) ((KFunction) machineScreenKt$WritingAreaMeasurementSheet$3$2$3$1RememberedValue), composer2, 54, 0);
            JogDirection jogDirection4 = JogDirection.RIGHT;
            Glyph glyph4 = Glyph.ARROW_RIGHT;
            ComposerKt.sourceInformationMarkerStart(composer2, 1369213856, "CC(remember):MachineScreen.kt#9igjgp");
            boolean zChangedInstance4 = composer2.changedInstance(workbenchState);
            MachineScreenKt$WritingAreaMeasurementSheet$3$2$4$1 machineScreenKt$WritingAreaMeasurementSheet$3$2$4$1RememberedValue = composer2.rememberedValue();
            if (zChangedInstance4 || machineScreenKt$WritingAreaMeasurementSheet$3$2$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                machineScreenKt$WritingAreaMeasurementSheet$3$2$4$1RememberedValue = new MachineScreenKt$WritingAreaMeasurementSheet$3$2$4$1(workbenchState);
                composer2.updateRememberedValue(machineScreenKt$WritingAreaMeasurementSheet$3$2$4$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            JogButton(jogDirection4, glyph4, workbenchState, (Function0) ((KFunction) machineScreenKt$WritingAreaMeasurementSheet$3$2$4$1RememberedValue), composer2, 54, 0);
            Composer composer3 = composer2;
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            JogDistancePicker(workbenchState, composer3, 0);
            int size = snapshotStateList.size();
            String str2 = "记录" + ((size < 0 || size >= list.size()) ? "" : list.get(size));
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            if (snapshotStateList.size() < 3 && !WritingAreaMeasurementSheet$lambda$55(mutableState2) && motionController.getCanStartManualControl()) {
                z = true;
            }
            ComposerKt.sourceInformationMarkerStart(composer3, 2086966698, "CC(remember):MachineScreen.kt#9igjgp");
            boolean zChangedInstance5 = composer3.changedInstance(workbenchState) | composer3.changedInstance(coroutineScope) | composer3.changedInstance(motionController);
            Object objRememberedValue = composer3.rememberedValue();
            if (zChangedInstance5 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.MachineScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MachineScreenKt.WritingAreaMeasurementSheet$lambda$78$lambda$77$lambda$76(workbenchState, coroutineScope, motionController, snapshotStateList, mutableState2, mutableState);
                    }
                };
                composer3.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComponentsKt.SecondaryButton(str2, modifierFillMaxWidth$default2, false, z, (Function0) objRememberedValue, composer3, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit WritingAreaMeasurementSheet$lambda$78$lambda$77$lambda$76(WorkbenchState workbenchState, CoroutineScope coroutineScope, MotionController motionController, SnapshotStateList snapshotStateList, MutableState mutableState, MutableState mutableState2) {
        if (workbenchState.requireSvip$app()) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new MachineScreenKt$WritingAreaMeasurementSheet$3$4$1$1(motionController, snapshotStateList, mutableState, mutableState2, null), 3, null);
        }
        return Unit.INSTANCE;
    }
}
