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
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.profileinstaller.ProfileVerifier;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.EditorSheetsKt;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.Route;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONException;
import org.json.JSONObject;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: StrokeConnectionsSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u008e\u0002"}, m444d2 = {"StrokeConnectionsSheet", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "app", "json", ""}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class StrokeConnectionsSheetKt {
    static final Unit StrokeConnectionsSheet$lambda$26(WorkbenchState workbenchState, int i, Composer composer, int i2) throws JSONException {
        StrokeConnectionsSheet(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void StrokeConnectionsSheet(final WorkbenchState state, Composer composer, final int i) throws JSONException {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-951736066);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(StrokeConnectionsSheet)N(state)17@600L80,17@583L97,20@924L18,20@950L647,30@1599L1320,20@906L2013:StrokeConnectionsSheet.kt#ccbhr6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-951736066, i2, -1, "com.example.xie.workbench.writing.StrokeConnectionsSheet (StrokeConnectionsSheet.kt:16)");
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 209677774, "CC(remember):StrokeConnectionsSheet.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(state);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.StrokeConnectionsSheetKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(WritingEffectsJson.INSTANCE.encode(state.characterEffects()).toString(), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, composerStartRestartGroup, 0);
            final WritingEffects writingEffectsDecode = WritingEffectsJson.INSTANCE.decode(new JSONObject(StrokeConnectionsSheet$lambda$2(mutableState)));
            final StrokeConnections strokeConnections = writingEffectsDecode.getStrokeConnections();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 209688080, "CC(remember):StrokeConnectionsSheet.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(state);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.writing.StrokeConnectionsSheetKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StrokeConnectionsSheetKt.StrokeConnectionsSheet$lambda$5$lambda$4(state);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EditorSheetsKt.SheetFrame("笔画连笔", (Function0) objRememberedValue2, ComposableLambdaKt.rememberComposableLambda(274439259, true, new Function2() { // from class: com.example.xie.workbench.writing.StrokeConnectionsSheetKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StrokeConnectionsSheetKt.StrokeConnectionsSheet$lambda$13(state, strokeConnections, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(881246957, true, new Function3() { // from class: com.example.xie.workbench.writing.StrokeConnectionsSheetKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return StrokeConnectionsSheetKt.StrokeConnectionsSheet$lambda$25(strokeConnections, state, mutableState, writingEffectsDecode, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.StrokeConnectionsSheetKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StrokeConnectionsSheetKt.StrokeConnectionsSheet$lambda$26(state, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String StrokeConnectionsSheet$lambda$2(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final void StrokeConnectionsSheet$change(WritingEffects writingEffects, MutableState<String> mutableState, StrokeConnections strokeConnections) {
        mutableState.setValue(WritingEffectsJson.INSTANCE.encode(WritingEffects.copy$default(writingEffects, 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, strokeConnections, -1, 15, null)).toString());
    }

    static final Unit StrokeConnectionsSheet$lambda$5$lambda$4(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit StrokeConnectionsSheet$lambda$13(final WorkbenchState workbenchState, final StrokeConnections strokeConnections, Composer composer, int i) {
        int i2;
        String str;
        String str2;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C21@960L631:StrokeConnectionsSheet.kt#ccbhr6");
        if (composer2.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(274439259, i, -1, "com.example.xie.workbench.writing.StrokeConnectionsSheet.<anonymous> (StrokeConnectionsSheet.kt:21)");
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
            ComposerKt.sourceInformationMarkerStart(composer2, 1441801770, "C23@1147L434:StrokeConnectionsSheet.kt#ccbhr6");
            if (workbenchState.getRoute() == Route.CHARACTER) {
                composer2.startReplaceGroup(1441818664);
                ComposerKt.sourceInformation(composer2, "22@1099L10,22@1061L73");
                str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                i2 = 6;
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                LocalizedUiKt.m8673UiTextIbK3jfQ("确定后需保存字符设置", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, 390, 0, 196602);
                composer2 = composer;
            } else {
                i2 = 6;
                str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                composer2.startReplaceGroup(1440762897);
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
            ComposerKt.sourceInformationMarkerStart(composer2, -736637166, "C24@1297L18,24@1219L96,25@1445L122,25@1332L235:StrokeConnectionsSheet.kt#ccbhr6");
            Modifier modifierTestTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "cancel_stroke_connections");
            ComposerKt.sourceInformationMarkerStart(composer2, -1824875641, "CC(remember):StrokeConnectionsSheet.kt#9igjgp");
            boolean zChangedInstance = composer2.changedInstance(workbenchState);
            Object objRememberedValue = composer2.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.StrokeConnectionsSheetKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StrokeConnectionsSheetKt.m330xbf8a0b2f(workbenchState);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.SecondaryButton("取消", modifierTestTag, false, false, (Function0) objRememberedValue, composer, 6, 12);
            Modifier modifierTestTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "save_stroke_connections");
            boolean canEditCharacterSettings = workbenchState.getCanEditCharacterSettings();
            ComposerKt.sourceInformationMarkerStart(composer, -1824870801, "CC(remember):StrokeConnectionsSheet.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(workbenchState) | composer.changedInstance(strokeConnections);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.writing.StrokeConnectionsSheetKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StrokeConnectionsSheetKt.m328x831ac5d8(workbenchState, strokeConnections);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("确定", modifierTestTag2, canEditCharacterSettings, null, (Function0) objRememberedValue2, composer, 6, 8);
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

    /* JADX INFO: renamed from: StrokeConnectionsSheet$lambda$13$lambda$12$lambda$11$lambda$7$lambda$6 */
    static final Unit m330xbf8a0b2f(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: StrokeConnectionsSheet$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9 */
    static final Unit m328x831ac5d8(WorkbenchState workbenchState, final StrokeConnections strokeConnections) {
        workbenchState.updateCharacterEffects(new Function1() { // from class: com.example.xie.workbench.writing.StrokeConnectionsSheetKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StrokeConnectionsSheetKt.m329x73996be7(strokeConnections, (WritingEffects) obj);
            }
        });
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: StrokeConnectionsSheet$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8 */
    static final WritingEffects m329x73996be7(StrokeConnections strokeConnections, WritingEffects it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return WritingEffects.copy$default(it, 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, strokeConnections, -1, 15, null);
    }

    static final Unit StrokeConnectionsSheet$lambda$25(StrokeConnections strokeConnections, WorkbenchState workbenchState, MutableState mutableState, WritingEffects writingEffects, ColumnScope SheetFrame, Composer composer, int i) {
        final StrokeConnections strokeConnections2 = strokeConnections;
        final MutableState mutableState2 = mutableState;
        final WritingEffects writingEffects2 = writingEffects;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C31@1709L35,31@1609L135,32@1863L30,32@1753L140,33@1957L10,33@1902L77,34@2024L45,34@2133L24,34@1988L269,42@2685L24,42@2669L156,*45@2897L14:StrokeConnectionsSheet.kt#ccbhr6");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(881246957, i, -1, "com.example.xie.workbench.writing.StrokeConnectionsSheet.<anonymous> (StrokeConnectionsSheet.kt:31)");
            }
            boolean enabled = strokeConnections2.getEnabled();
            boolean canEditCharacterSettings = workbenchState.getCanEditCharacterSettings();
            ComposerKt.sourceInformationMarkerStart(composer, 769771920, "CC(remember):StrokeConnectionsSheet.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState2) | composer.changedInstance(writingEffects2) | composer.changedInstance(strokeConnections2);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.writing.StrokeConnectionsSheetKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return StrokeConnectionsSheetKt.StrokeConnectionsSheet$lambda$25$lambda$15$lambda$14(strokeConnections2, writingEffects2, mutableState2, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.ToggleSetting("启用字内连笔", null, enabled, canEditCharacterSettings, true, false, (Function1) objRememberedValue, composer, 24582, 34);
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "select_all_stroke_connections");
            boolean canEditCharacterSettings2 = workbenchState.getCanEditCharacterSettings();
            ComposerKt.sourceInformationMarkerStart(composer, 769776843, "CC(remember):StrokeConnectionsSheet.kt#9igjgp");
            boolean zChanged2 = composer.changed(mutableState2) | composer.changedInstance(writingEffects2) | composer.changedInstance(strokeConnections2);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.writing.StrokeConnectionsSheetKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StrokeConnectionsSheetKt.StrokeConnectionsSheet$lambda$25$lambda$17$lambda$16(strokeConnections2, writingEffects2, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("全选", modifierTestTag, false, canEditCharacterSettings2, (Function0) objRememberedValue2, composer, 54, 4);
            LocalizedUiKt.m8673UiTextIbK3jfQ("连笔频率 " + strokeConnections2.getFrequency() + "%", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 0, 0, 196606);
            float frequency = strokeConnections2.getFrequency();
            ComposerKt.sourceInformationMarkerStart(composer, 769782010, "CC(remember):StrokeConnectionsSheet.kt#9igjgp");
            boolean zChanged3 = composer.changed(mutableState2) | composer.changedInstance(writingEffects2) | composer.changedInstance(strokeConnections2);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.writing.StrokeConnectionsSheetKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return StrokeConnectionsSheetKt.StrokeConnectionsSheet$lambda$25$lambda$19$lambda$18(strokeConnections2, writingEffects2, mutableState2, ((Float) obj).floatValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            Function1 function1 = (Function1) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            SliderKt.Slider(frequency, function1, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "stroke_connection_frequency"), "字内连笔频率", composer, 54), strokeConnections2.getEnabled() && workbenchState.getCanEditCharacterSettings(), RangesKt.rangeTo(0.0f, 100.0f), 99, null, null, null, composer, ProfileVerifier.CompilationStatus.f218xf2722a21, Videoio.CAP_PROP_XI_WB_KR);
            Composer composer2 = composer;
            List listTake = CollectionsKt.take(StrokeConnectionRule.getEntries(), 3);
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(Modifier.INSTANCE, "笔画连笔方案", composer2, 54);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(14.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierNoteDemoTarget);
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
            ComposerKt.sourceInformationMarkerStart(composer2, 444907833, "C:StrokeConnectionsSheet.kt#ccbhr6");
            composer2.startReplaceGroup(568541597);
            ComposerKt.sourceInformation(composer2, "*43@2799L14");
            Iterator it = listTake.iterator();
            while (it.hasNext()) {
                StrokeConnectionsSheet$lambda$25$RuleToggle(strokeConnections2, workbenchState, mutableState2, writingEffects2, (StrokeConnectionRule) it.next(), composer2, 0);
                strokeConnections2 = strokeConnections;
                mutableState2 = mutableState;
                writingEffects2 = writingEffects;
                composer2 = composer;
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Iterator it2 = CollectionsKt.drop(StrokeConnectionRule.getEntries(), listTake.size()).iterator();
            while (it2.hasNext()) {
                StrokeConnectionsSheet$lambda$25$RuleToggle(strokeConnections, workbenchState, mutableState, writingEffects, (StrokeConnectionRule) it2.next(), composer, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit StrokeConnectionsSheet$lambda$25$lambda$15$lambda$14(StrokeConnections strokeConnections, WritingEffects writingEffects, MutableState mutableState, boolean z) {
        StrokeConnectionsSheet$change(writingEffects, mutableState, StrokeConnections.copy$default(strokeConnections, z, 0, null, 6, null));
        return Unit.INSTANCE;
    }

    static final Unit StrokeConnectionsSheet$lambda$25$lambda$17$lambda$16(StrokeConnections strokeConnections, WritingEffects writingEffects, MutableState mutableState) {
        StrokeConnectionsSheet$change(writingEffects, mutableState, strokeConnections.selectAll());
        return Unit.INSTANCE;
    }

    static final Unit StrokeConnectionsSheet$lambda$25$lambda$19$lambda$18(StrokeConnections strokeConnections, WritingEffects writingEffects, MutableState mutableState, float f) {
        StrokeConnectionsSheet$change(writingEffects, mutableState, StrokeConnections.copy$default(strokeConnections, false, (int) f, null, 5, null));
        return Unit.INSTANCE;
    }

    private static final void StrokeConnectionsSheet$lambda$25$RuleToggle(final StrokeConnections strokeConnections, WorkbenchState workbenchState, final MutableState<String> mutableState, final WritingEffects writingEffects, final StrokeConnectionRule strokeConnectionRule, Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -1254442769, "C(RuleToggle)N(rule)38@2525L125,38@2399L251:StrokeConnectionsSheet.kt#ccbhr6");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1254442769, i, -1, "com.example.xie.workbench.writing.StrokeConnectionsSheet.<anonymous>.RuleToggle (StrokeConnectionsSheet.kt:37)");
        }
        String label = strokeConnectionRule.getLabel();
        boolean zContains = strokeConnections.getRules().contains(strokeConnectionRule);
        boolean z = true;
        boolean z2 = strokeConnections.getEnabled() && workbenchState.getCanEditCharacterSettings();
        ComposerKt.sourceInformationMarkerStart(composer, 1366315532, "CC(remember):StrokeConnectionsSheet.kt#9igjgp");
        boolean zChanged = composer.changed(mutableState) | composer.changedInstance(writingEffects) | composer.changedInstance(strokeConnections);
        if ((((i & 14) ^ 6) <= 4 || !composer.changed(strokeConnectionRule.ordinal())) && (i & 6) != 4) {
            z = false;
        }
        boolean z3 = zChanged | z;
        Object objRememberedValue = composer.rememberedValue();
        if (z3 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.example.xie.workbench.writing.StrokeConnectionsSheetKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StrokeConnectionsSheetKt.StrokeConnectionsSheet$lambda$25$RuleToggle$lambda$21$lambda$20(strokeConnections, strokeConnectionRule, writingEffects, mutableState, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComponentsKt.ToggleSetting(label, null, zContains, z2, true, false, (Function1) objRememberedValue, composer, 24576, 34);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
    }

    static final Unit StrokeConnectionsSheet$lambda$25$RuleToggle$lambda$21$lambda$20(StrokeConnections strokeConnections, StrokeConnectionRule strokeConnectionRule, WritingEffects writingEffects, MutableState mutableState, boolean z) {
        StrokeConnectionsSheet$change(writingEffects, mutableState, StrokeConnections.copy$default(strokeConnections, false, 0, z ? SetsKt.plus(strokeConnections.getRules(), strokeConnectionRule) : SetsKt.minus(strokeConnections.getRules(), strokeConnectionRule), 3, null));
        return Unit.INSTANCE;
    }
}
