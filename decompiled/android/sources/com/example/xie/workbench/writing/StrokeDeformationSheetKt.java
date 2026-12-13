package com.example.xie.workbench.writing;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SliderKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.EditorSheetsKt;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.Route;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiRuntime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: StrokeDeformationSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u008e\u0002"}, m444d2 = {"StrokeDeformationSheet", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "mode", "Lcom/example/xie/workbench/CreationMode;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Landroidx/compose/runtime/Composer;I)V", "app", "naturalness", ""}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class StrokeDeformationSheetKt {
    static final Unit StrokeDeformationSheet$lambda$22(WorkbenchState workbenchState, CreationMode creationMode, int i, Composer composer, int i2) {
        StrokeDeformationSheet(workbenchState, creationMode, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void StrokeDeformationSheet(final WorkbenchState state, final CreationMode mode, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Composer composerStartRestartGroup = composer.startRestartGroup(1977137336);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(StrokeDeformationSheet)N(state,mode)22@862L168,22@845L185,25@1053L18,25@1079L795,37@1876L1761,25@1035L2602:StrokeDeformationSheet.kt#ccbhr6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(mode.ordinal()) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1977137336, i2, -1, "com.example.xie.workbench.writing.StrokeDeformationSheet (StrokeDeformationSheet.kt:21)");
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1653440384, "CC(remember):StrokeDeformationSheet.kt#9igjgp");
            boolean zChangedInstance = ((i2 & 112) == 32) | composerStartRestartGroup.changedInstance(state);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.StrokeDeformationSheetKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        WorkbenchState workbenchState = state;
                        return SnapshotIntStateKt.mutableIntStateOf(RangesKt.coerceIn((workbenchState.getRoute() == Route.CHARACTER ? workbenchState.characterEffects() : ((EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), mode)).getWritingEffects()).getNaturalness(), 0, 100));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableIntState mutableIntState = (MutableIntState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1653446346, "CC(remember):StrokeDeformationSheet.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(state);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.writing.StrokeDeformationSheetKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StrokeDeformationSheetKt.StrokeDeformationSheet$lambda$5$lambda$4(state);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EditorSheetsKt.SheetFrame("笔画变形", (Function0) objRememberedValue2, ComposableLambdaKt.rememberComposableLambda(-354950021, true, new Function2() { // from class: com.example.xie.workbench.writing.StrokeDeformationSheetKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StrokeDeformationSheetKt.StrokeDeformationSheet$lambda$13(state, mutableIntState, mode, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(-520651991, true, new Function3() { // from class: com.example.xie.workbench.writing.StrokeDeformationSheetKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return StrokeDeformationSheetKt.StrokeDeformationSheet$lambda$21(mutableIntState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 24966, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.StrokeDeformationSheetKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StrokeDeformationSheetKt.StrokeDeformationSheet$lambda$22(state, mode, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int StrokeDeformationSheet$lambda$2(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    static final Unit StrokeDeformationSheet$lambda$5$lambda$4(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit StrokeDeformationSheet$lambda$13(final WorkbenchState workbenchState, final MutableIntState mutableIntState, final CreationMode creationMode, Composer composer, int i) {
        int i2;
        String str;
        String str2;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C26@1089L779:StrokeDeformationSheet.kt#ccbhr6");
        if (composer2.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-354950021, i, -1, "com.example.xie.workbench.writing.StrokeDeformationSheet.<anonymous> (StrokeDeformationSheet.kt:26)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -212808286, "C28@1276L582:StrokeDeformationSheet.kt#ccbhr6");
            if (workbenchState.getRoute() == Route.CHARACTER) {
                composer2.startReplaceGroup(-212795980);
                ComposerKt.sourceInformation(composer2, "27@1228L10,27@1190L73");
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                i2 = 6;
                LocalizedUiKt.m8673UiTextIbK3jfQ("确定后需保存字符设置", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, 390, 0, 196602);
                composer2 = composer;
            } else {
                i2 = 6;
                str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                composer2.startReplaceGroup(-213979715);
            }
            composer2.endReplaceGroup();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer2, i2);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str2);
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
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -688103470, "C29@1426L18,29@1348L96,30@1539L305,30@1461L383:StrokeDeformationSheet.kt#ccbhr6");
            Modifier modifierTestTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "cancel_stroke_deformation");
            ComposerKt.sourceInformationMarkerStart(composer2, -853478861, "CC(remember):StrokeDeformationSheet.kt#9igjgp");
            boolean zChangedInstance = composer2.changedInstance(workbenchState);
            Object objRememberedValue = composer2.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.StrokeDeformationSheetKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StrokeDeformationSheetKt.m333x8f65f214(workbenchState);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.SecondaryButton("取消", modifierTestTag, false, false, (Function0) objRememberedValue, composer, 6, 12);
            Modifier modifierTestTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "confirm_stroke_deformation");
            ComposerKt.sourceInformationMarkerStart(composer, -853474958, "CC(remember):StrokeDeformationSheet.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(workbenchState) | composer.changed(mutableIntState) | composer.changed(creationMode.ordinal());
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.writing.StrokeDeformationSheetKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StrokeDeformationSheetKt.m331xaebbbb93(workbenchState, creationMode, mutableIntState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("确定", modifierTestTag2, false, null, (Function0) objRememberedValue2, composer, 6, 12);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    /* JADX INFO: renamed from: StrokeDeformationSheet$lambda$13$lambda$12$lambda$11$lambda$7$lambda$6 */
    static final Unit m333x8f65f214(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: StrokeDeformationSheet$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9 */
    static final Unit m331xaebbbb93(WorkbenchState workbenchState, CreationMode creationMode, final MutableIntState mutableIntState) {
        if (workbenchState.getRoute() == Route.CHARACTER) {
            workbenchState.updateCharacterEffects(new Function1() { // from class: com.example.xie.workbench.writing.StrokeDeformationSheetKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StrokeDeformationSheetKt.m332x16e1b88c(mutableIntState, (WritingEffects) obj);
                }
            });
        } else {
            WorkbenchState.applySharedCharacterEffects$default(workbenchState, WritingEffects.copy$default(((EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), creationMode)).getWritingEffects(), 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, StrokeDeformationSheet$lambda$2(mutableIntState), null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -32769, 31, null), null, 2, null);
        }
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: StrokeDeformationSheet$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8 */
    static final WritingEffects m332x16e1b88c(MutableIntState mutableIntState, WritingEffects it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return WritingEffects.copy$default(it, 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, StrokeDeformationSheet$lambda$2(mutableIntState), null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -32769, 31, null);
    }

    static final Unit StrokeDeformationSheet$lambda$21(final MutableIntState mutableIntState, ColumnScope SheetFrame, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C38@1905L23,38@1957L1674,38@1886L1745:StrokeDeformationSheet.kt#ccbhr6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-520651991, i, -1, "com.example.xie.workbench.writing.StrokeDeformationSheet.<anonymous> (StrokeDeformationSheet.kt:38)");
            }
            ComponentsKt.m8569CloudCard3Q90X8A(NoteDemoControlsKt.noteDemoTarget(Modifier.INSTANCE, "笔画自然度", composer, 54), 0L, C1364Dp.m8149constructorimpl(0.0f), C1364Dp.m8149constructorimpl(12.0f), ComposableLambdaKt.rememberComposableLambda(482637123, true, new Function3() { // from class: com.example.xie.workbench.writing.StrokeDeformationSheetKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return StrokeDeformationSheetKt.StrokeDeformationSheet$lambda$21$lambda$20(mutableIntState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 28032, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit StrokeDeformationSheet$lambda$21$lambda$20(final MutableIntState mutableIntState, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C39@1971L323,46@2647L157,45@2513L45,45@2484L868,58@3365L256:StrokeDeformationSheet.kt#ccbhr6");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(482637123, i, -1, "com.example.xie.workbench.writing.StrokeDeformationSheet.<anonymous>.<anonymous> (StrokeDeformationSheet.kt:39)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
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
            ComposerKt.sourceInformationMarkerStart(composer, 290451459, "C40@2114L10,40@2063L73,41@2239L10,41@2153L127:StrokeDeformationSheet.kt#ccbhr6");
            LocalizedUiKt.m8673UiTextIbK3jfQ("自然度", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 6, 0, 196604);
            LocalizedUiKt.m8673UiTextIbK3jfQ(StrokeDeformationSheet$lambda$2(mutableIntState) + "%", TestTagKt.testTag(Modifier.INSTANCE, "stroke_naturalness_value"), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            float fStrokeDeformationSheet$lambda$2 = StrokeDeformationSheet$lambda$2(mutableIntState);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "stroke_naturalness_slider");
            ComposerKt.sourceInformationMarkerStart(composer, -42170528, "CC(remember):StrokeDeformationSheet.kt#9igjgp");
            boolean zChanged = composer.changed(mutableIntState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.writing.StrokeDeformationSheetKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return StrokeDeformationSheetKt.StrokeDeformationSheet$lambda$21$lambda$20$lambda$16$lambda$15(mutableIntState, (SemanticsPropertyReceiver) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue, 1, null);
            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 100.0f);
            ComposerKt.sourceInformationMarkerStart(composer, -42174928, "CC(remember):StrokeDeformationSheet.kt#9igjgp");
            boolean zChanged2 = composer.changed(mutableIntState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.writing.StrokeDeformationSheetKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return StrokeDeformationSheetKt.StrokeDeformationSheet$lambda$21$lambda$20$lambda$18$lambda$17(mutableIntState, ((Float) obj).floatValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SliderKt.Slider(fStrokeDeformationSheet$lambda$2, (Function1) objRememberedValue2, modifierSemantics$default, false, null, null, null, 99, null, ComposableSingletons$StrokeDeformationSheetKt.INSTANCE.getLambda$788173824$app(), closedFloatingPointRangeRangeTo, composer, 817889280, 0, 376);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default2);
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
            Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1423926319, "C59@3489L10,59@3459L65,60@3572L10,60@3541L66:StrokeDeformationSheet.kt#ccbhr6");
            LocalizedUiKt.m8673UiTextIbK3jfQ("原样", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 390, 0, 196602);
            LocalizedUiKt.m8673UiTextIbK3jfQ("更自然", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 390, 0, 196602);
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

    static final Unit StrokeDeformationSheet$lambda$21$lambda$20$lambda$18$lambda$17(MutableIntState mutableIntState, float f) {
        mutableIntState.setIntValue(RangesKt.coerceIn(MathKt.roundToInt(f), 0, 100));
        return Unit.INSTANCE;
    }

    static final Unit StrokeDeformationSheet$lambda$21$lambda$20$lambda$16$lambda$15(MutableIntState mutableIntState, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text("笔画自然度滑动条"));
        SemanticsPropertiesKt.setStateDescription(semantics, StrokeDeformationSheet$lambda$2(mutableIntState) + "%");
        return Unit.INSTANCE;
    }
}
