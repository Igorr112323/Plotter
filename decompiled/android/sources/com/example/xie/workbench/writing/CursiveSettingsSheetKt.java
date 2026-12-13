package com.example.xie.workbench.writing;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SliderKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.text.style.TextAlign;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.unit.Density;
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
import com.example.xie.workbench.localization.UiRuntime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CursiveSettingsSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u008e\u0002"}, m444d2 = {"CursiveSettingsSheet", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "app", "json", ""}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class CursiveSettingsSheetKt {
    /* JADX INFO: renamed from: CursiveSettingsSheet$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10 */
    static final WritingEffects m312x461524f6(WritingEffects writingEffects, WritingEffects it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return writingEffects;
    }

    static final Unit CursiveSettingsSheet$lambda$32(WorkbenchState workbenchState, int i, Composer composer, int i2) throws JSONException {
        CursiveSettingsSheet(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CursiveSettingsSheet(final WorkbenchState state, Composer composer, final int i) throws JSONException {
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1154141100);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CursiveSettingsSheet)N(state)22@835L80,22@818L97,26@1189L18,26@1215L686,38@1903L2117,26@1170L2850:CursiveSettingsSheet.kt#ccbhr6");
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i : i;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1154141100, i2, -1, "com.example.xie.workbench.writing.CursiveSettingsSheet (CursiveSettingsSheet.kt:21)");
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1028031644, "CC(remember):CursiveSettingsSheet.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(state);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.CursiveSettingsSheetKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(WritingEffectsJson.INSTANCE.encode(state.characterEffects()).toString(), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, composerStartRestartGroup, 0);
            final WritingEffects writingEffectsDecode = WritingEffectsJson.INSTANCE.decode(new JSONObject(CursiveSettingsSheet$lambda$2(mutableState)));
            List listListOf = CollectionsKt.listOf(CursiveLanguage.Chinese);
            EnumEntries<CursiveLanguage> entries = CursiveLanguage.getEntries();
            ArrayList arrayList = new ArrayList();
            for (CursiveLanguage cursiveLanguage : entries) {
                if (cursiveLanguage != CursiveLanguage.Chinese) {
                    arrayList.add(cursiveLanguage);
                }
            }
            final List listPlus = CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1028020378, "CC(remember):CursiveSettingsSheet.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(state);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.writing.CursiveSettingsSheetKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CursiveSettingsSheetKt.CursiveSettingsSheet$lambda$6$lambda$5(state);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EditorSheetsKt.SheetFrame("字与字连笔", (Function0) objRememberedValue2, ComposableLambdaKt.rememberComposableLambda(-1973592527, true, new Function2() { // from class: com.example.xie.workbench.writing.CursiveSettingsSheetKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CursiveSettingsSheetKt.CursiveSettingsSheet$lambda$15(state, mutableState, writingEffectsDecode, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(1127652803, true, new Function3() { // from class: com.example.xie.workbench.writing.CursiveSettingsSheetKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CursiveSettingsSheetKt.CursiveSettingsSheet$lambda$31(listPlus, writingEffectsDecode, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.CursiveSettingsSheetKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CursiveSettingsSheetKt.CursiveSettingsSheet$lambda$32(state, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String CursiveSettingsSheet$lambda$2(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final void CursiveSettingsSheet$change(MutableState<String> mutableState, WritingEffects writingEffects) {
        mutableState.setValue(WritingEffectsJson.INSTANCE.encode(writingEffects).toString());
    }

    static final Unit CursiveSettingsSheet$lambda$6$lambda$5(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit CursiveSettingsSheet$lambda$15(final WorkbenchState workbenchState, final MutableState mutableState, final WritingEffects writingEffects, Composer composer, int i) {
        int i2;
        String str;
        String str2;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C27@1225L670:CursiveSettingsSheet.kt#ccbhr6");
        if (composer2.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1973592527, i, -1, "com.example.xie.workbench.writing.CursiveSettingsSheet.<anonymous> (CursiveSettingsSheet.kt:27)");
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
            ComposerKt.sourceInformationMarkerStart(composer2, -542554547, "C29@1412L473:CursiveSettingsSheet.kt#ccbhr6");
            if (workbenchState.getRoute() == Route.CHARACTER) {
                composer2.startReplaceGroup(-542538862);
                ComposerKt.sourceInformation(composer2, "28@1364L10,28@1326L73");
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                i2 = 6;
                LocalizedUiKt.m8673UiTextIbK3jfQ("确定后需保存字符设置", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, 390, 0, 196602);
                composer2 = composer;
            } else {
                i2 = 6;
                str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                composer2.startReplaceGroup(-543857509);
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
            ComposerKt.sourceInformationMarkerStart(composer2, 2010537269, "C30@1559L136,30@1484L211,33@1776L95,33@1712L159:CursiveSettingsSheet.kt#ccbhr6");
            Modifier modifierTestTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "disable_all_cursive");
            ComposerKt.sourceInformationMarkerStart(composer2, 1311784179, "CC(remember):CursiveSettingsSheet.kt#9igjgp");
            boolean zChanged = composer2.changed(mutableState) | composer2.changedInstance(writingEffects);
            Object objRememberedValue = composer2.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.CursiveSettingsSheetKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CursiveSettingsSheetKt.m313x78c3304a(writingEffects, mutableState);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.SecondaryButton("全部关闭", modifierTestTag, false, false, (Function0) objRememberedValue, composer, 6, 12);
            Modifier modifierTestTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "save_cursive");
            ComposerKt.sourceInformationMarkerStart(composer, 1311791082, "CC(remember):CursiveSettingsSheet.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState) | composer.changedInstance(writingEffects);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.writing.CursiveSettingsSheetKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CursiveSettingsSheetKt.m311x4a2851fe(workbenchState, writingEffects);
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

    /* JADX INFO: renamed from: CursiveSettingsSheet$lambda$15$lambda$14$lambda$13$lambda$9$lambda$8 */
    static final Unit m313x78c3304a(WritingEffects writingEffects, MutableState mutableState) {
        for (CursiveLanguage cursiveLanguage : CursiveLanguage.getEntries()) {
            writingEffects = cursiveLanguage.update(writingEffects, CursiveSetting.copy$default(cursiveLanguage.setting(writingEffects), false, 0, 2, null));
        }
        CursiveSettingsSheet$change(mutableState, writingEffects);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CursiveSettingsSheet$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11 */
    static final Unit m311x4a2851fe(WorkbenchState workbenchState, final WritingEffects writingEffects) {
        workbenchState.updateCharacterEffects(new Function1() { // from class: com.example.xie.workbench.writing.CursiveSettingsSheetKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CursiveSettingsSheetKt.m312x461524f6(writingEffects, (WritingEffects) obj);
            }
        });
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit CursiveSettingsSheet$lambda$31$lambda$30(List list, WritingEffects writingEffects, final MutableState mutableState, ColumnScope CloudCard, Composer composer, int i) {
        final WritingEffects writingEffects2;
        int i2;
        final CursiveLanguage cursiveLanguage;
        final WritingEffects writingEffects3 = writingEffects;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer2, "C*43@2117L1873:CursiveSettingsSheet.kt#ccbhr6");
        int i3 = 1;
        int i4 = 0;
        if (composer2.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-761592727, i, -1, "com.example.xie.workbench.writing.CursiveSettingsSheet.<anonymous>.<anonymous> (CursiveSettingsSheet.kt:40)");
            }
            int i5 = 0;
            for (Object obj : list) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final CursiveLanguage cursiveLanguage2 = (CursiveLanguage) obj;
                if (i5 > 0) {
                    composer2.startReplaceGroup(1272715244);
                    ComposerKt.sourceInformation(composer2, "41@2035L13");
                    ComponentsKt.FineDivider(composer2, i4);
                } else {
                    composer2.startReplaceGroup(797446787);
                }
                composer2.endReplaceGroup();
                final CursiveSetting cursiveSetting = cursiveLanguage2.setting(writingEffects3);
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i3, null), "cursive_" + cursiveLanguage2.getKey() + "_row");
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, i4);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i4));
                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierTestTag);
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
                ComposerKt.sourceInformationMarkerStart(composer2, 1631224076, "C44@2281L57,44@2210L128:CursiveSettingsSheet.kt#ccbhr6");
                String str = cursiveLanguage2.getLabel() + "连笔";
                boolean enabled = cursiveSetting.getEnabled();
                ComposerKt.sourceInformationMarkerStart(composer2, -363021298, "CC(remember):CursiveSettingsSheet.kt#9igjgp");
                CursiveLanguage cursiveLanguage3 = cursiveLanguage2;
                boolean zChanged = composer2.changed(mutableState) | composer2.changed(cursiveLanguage3.ordinal()) | composer2.changedInstance(writingEffects3) | composer2.changed(cursiveSetting);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.writing.CursiveSettingsSheetKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return CursiveSettingsSheetKt.m314xc5003e80(cursiveLanguage2, writingEffects3, cursiveSetting, mutableState, ((Boolean) obj2).booleanValue());
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.ToggleSetting(str, null, enabled, false, true, false, (Function1) objRememberedValue, composer, 24576, 42);
                composer2 = composer;
                if (cursiveSetting.getEnabled()) {
                    composer2.startReplaceGroup(1631384562);
                    ComposerKt.sourceInformation(composer2, "46@2403L906,60@3921L29");
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                    ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composer2, 54);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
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
                    Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1388592280, "C47@2586L10,47@2556L65,48@2683L67,49@2849L38,49@2898L99,48@2650L410,52@3238L10,51@3089L194:CursiveSettingsSheet.kt#ccbhr6");
                    LocalizedUiKt.m8673UiTextIbK3jfQ("频率", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, 390, 0, 196602);
                    float frequency = cursiveSetting.getFrequency();
                    ComposerKt.sourceInformationMarkerStart(composer, -232297961, "CC(remember):CursiveSettingsSheet.kt#9igjgp");
                    boolean zChanged2 = composer.changed(mutableState) | composer.changed(cursiveLanguage3.ordinal()) | composer.changedInstance(writingEffects3) | composer.changed(cursiveSetting);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        cursiveLanguage = cursiveLanguage2;
                        objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.writing.CursiveSettingsSheetKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return CursiveSettingsSheetKt.m315xd74fde5d(cursiveLanguage, writingEffects3, cursiveSetting, mutableState, ((Float) obj2).floatValue());
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    } else {
                        cursiveLanguage = cursiveLanguage2;
                    }
                    Function1 function1 = (Function1) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "cursive_" + cursiveLanguage.getKey() + "_frequency"), "连笔频率_" + cursiveLanguage.getKey(), composer, 0);
                    ComposerKt.sourceInformationMarkerStart(composer, -232291049, "CC(remember):CursiveSettingsSheet.kt#9igjgp");
                    boolean zChanged3 = composer.changed(cursiveLanguage3.ordinal());
                    Object objRememberedValue3 = composer.rememberedValue();
                    if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.writing.CursiveSettingsSheetKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return CursiveSettingsSheetKt.m316x37dbedcb(cursiveLanguage, (SemanticsPropertyReceiver) obj2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    i2 = 0;
                    CursiveLanguage cursiveLanguage4 = cursiveLanguage;
                    SliderKt.Slider(frequency, function1, SemanticsModifierKt.semantics$default(modifierNoteDemoTarget, false, (Function1) objRememberedValue3, 1, null), false, RangesKt.rangeTo(0.0f, 100.0f), 99, null, null, null, composer, ProfileVerifier.CompilationStatus.f218xf2722a21, 456);
                    LocalizedUiKt.m8673UiTextIbK3jfQ(cursiveSetting.getFrequency() + "%", TestTagKt.testTag(SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(40.0f), 0.0f, 2, null), "cursive_" + cursiveLanguage4.getKey() + "_value"), 0L, 0L, null, null, null, 0L, null, TextAlign.m8020boximpl(TextAlign.INSTANCE.m8028getEnde0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 0, 0, 196092);
                    composer2 = composer;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (cursiveLanguage4 == CursiveLanguage.Chinese) {
                        composer2.startReplaceGroup(-362985950);
                        ComposerKt.sourceInformation(composer2, "54@3390L506,54@3371L525");
                        writingEffects2 = writingEffects;
                        i3 = 1;
                        BoxWithConstraintsKt.BoxWithConstraints(null, null, false, ComposableLambdaKt.rememberComposableLambda(1762049985, true, new Function3() { // from class: com.example.xie.workbench.writing.CursiveSettingsSheetKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return CursiveSettingsSheetKt.m317x3a58c0a1(writingEffects2, mutableState, (BoxWithConstraintsScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer2, 54), composer2, 3072, 7);
                    } else {
                        writingEffects2 = writingEffects;
                        i3 = 1;
                        composer2.startReplaceGroup(1628976141);
                    }
                    composer2.endReplaceGroup();
                    SpacerKt.Spacer(SizeKt.m1479height3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(8.0f)), composer2, 6);
                } else {
                    writingEffects2 = writingEffects3;
                    i3 = 1;
                    i2 = 0;
                    composer2.startReplaceGroup(1628976141);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                writingEffects3 = writingEffects2;
                i5 = i6;
                i4 = i2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CursiveSettingsSheet$lambda$31$lambda$30$lambda$29$lambda$28$lambda$17$lambda$16 */
    static final Unit m314xc5003e80(CursiveLanguage cursiveLanguage, WritingEffects writingEffects, CursiveSetting cursiveSetting, MutableState mutableState, boolean z) {
        CursiveSettingsSheet$change(mutableState, cursiveLanguage.update(writingEffects, CursiveSetting.copy$default(cursiveSetting, z, 0, 2, null)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CursiveSettingsSheet$lambda$31$lambda$30$lambda$29$lambda$28$lambda$22$lambda$19$lambda$18 */
    static final Unit m315xd74fde5d(CursiveLanguage cursiveLanguage, WritingEffects writingEffects, CursiveSetting cursiveSetting, MutableState mutableState, float f) {
        CursiveSettingsSheet$change(mutableState, cursiveLanguage.update(writingEffects, CursiveSetting.copy$default(cursiveSetting, false, (int) f, 1, null)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CursiveSettingsSheet$lambda$31$lambda$30$lambda$29$lambda$28$lambda$22$lambda$21$lambda$20 */
    static final Unit m316x37dbedcb(CursiveLanguage cursiveLanguage, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text(cursiveLanguage.getLabel() + "连笔频率"));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CursiveSettingsSheet$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27 */
    static final Unit m317x3a58c0a1(final WritingEffects writingEffects, final MutableState mutableState, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        boolean z;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C56@3608L20,56@3696L174,55@3420L450:CursiveSettingsSheet.kt#ccbhr6");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1762049985, i2, -1, "com.example.xie.workbench.writing.CursiveSettingsSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CursiveSettingsSheet.kt:55)");
            }
            String label = CursiveSettingsKt.getLabel(writingEffects.getChineseCursiveStyle());
            EnumEntries<ChineseCursiveConnectionStyle> entries = ChineseCursiveConnectionStyle.getEntries();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
            Iterator<ChineseCursiveConnectionStyle> it = entries.iterator();
            while (it.hasNext()) {
                arrayList.add(CursiveSettingsKt.getLabel(it.next()));
            }
            ArrayList arrayList2 = arrayList;
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "cursive_chinese_style"), "笔势", composer, 54);
            if (C1364Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM(), C1364Dp.m8149constructorimpl(300.0f)) >= 0) {
                composer.startReplaceGroup(1112929605);
                ComposerKt.sourceInformation(composer, "56@3672L7");
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composer.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composer);
                z = ((Density) objConsume).getFontScale() <= 1.3f;
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(141080624);
                composer.endReplaceGroup();
                z = false;
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1112930927, "CC(remember):CursiveSettingsSheet.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState) | composer.changedInstance(writingEffects);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.writing.CursiveSettingsSheetKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CursiveSettingsSheetKt.m318x5f50371a(writingEffects, mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.m8573ValuePickernXUVpJQ("笔势", label, arrayList2, null, false, modifierNoteDemoTarget, z, false, null, 0, null, false, (Function1) objRememberedValue, composer, 6, 0, 3992);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CursiveSettingsSheet$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25 */
    static final Unit m318x5f50371a(WritingEffects writingEffects, MutableState mutableState, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        for (ChineseCursiveConnectionStyle chineseCursiveConnectionStyle : ChineseCursiveConnectionStyle.getEntries()) {
            if (Intrinsics.areEqual(CursiveSettingsKt.getLabel(chineseCursiveConnectionStyle), label)) {
                CursiveSettingsSheet$change(mutableState, WritingEffects.copy$default(writingEffects, 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, chineseCursiveConnectionStyle, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -16777217, 31, null));
                return Unit.INSTANCE;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    static final Unit CursiveSettingsSheet$lambda$31(final List list, final WritingEffects writingEffects, final MutableState mutableState, ColumnScope SheetFrame, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C39@1951L2063,39@1913L2101:CursiveSettingsSheet.kt#ccbhr6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1127652803, i, -1, "com.example.xie.workbench.writing.CursiveSettingsSheet.<anonymous> (CursiveSettingsSheet.kt:39)");
            }
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, C1364Dp.m8149constructorimpl(0.0f), C1364Dp.m8149constructorimpl(12.0f), ComposableLambdaKt.rememberComposableLambda(-761592727, true, new Function3() { // from class: com.example.xie.workbench.writing.CursiveSettingsSheetKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CursiveSettingsSheetKt.CursiveSettingsSheet$lambda$31$lambda$30(list, writingEffects, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 28032, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
