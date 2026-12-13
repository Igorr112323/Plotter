package com.example.xie.workbench.writing;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.IconButtonDefaults;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.InteractiveComponentSizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.RotateKt;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.LiveRegionMode;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.KeyboardType;
import androidx.compose.p000ui.text.input.PlatformImeOptions;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.text.intl.LocaleList;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.EditorSheetsKt;
import com.example.xie.workbench.Glyph;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.Route;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiRuntime;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* JADX INFO: compiled from: FontDeformationSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000@\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\u001a\u001d\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t\u001aK\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\u0013H\u0003¢\u0006\u0002\u0010\u0014\"\u001a\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015²\u0006\u0016\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0017X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u008e\u0002"}, m444d2 = {"deformationGroups", "", "Lcom/example/xie/workbench/writing/FontDeformationParameter;", "FontDeformationSheet", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "mode", "Lcom/example/xie/workbench/CreationMode;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Landroidx/compose/runtime/Composer;I)V", "DeformationValue", "parameter", "end", "", "value", "error", "modifier", "Landroidx/compose/ui/Modifier;", "onChange", "Lkotlin/Function1;", "(Lcom/example/xie/workbench/writing/FontDeformationParameter;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app", "values", "", "submitted", ""}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class FontDeformationSheetKt {
    private static final List<List<FontDeformationParameter>> deformationGroups = CollectionsKt.listOf((Object[]) new List[]{CollectionsKt.listOf(FontDeformationParameter.Size), CollectionsKt.listOf(FontDeformationParameter.Spacing), CollectionsKt.listOf((Object[]) new FontDeformationParameter[]{FontDeformationParameter.Horizontal, FontDeformationParameter.Vertical}), CollectionsKt.listOf(FontDeformationParameter.Rotation)});

    static final Unit DeformationValue$lambda$49(FontDeformationParameter fontDeformationParameter, String str, String str2, String str3, Modifier modifier, Function1 function1, int i, Composer composer, int i2) {
        DeformationValue(fontDeformationParameter, str, str2, str3, modifier, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FontDeformationSheet$lambda$36(WorkbenchState workbenchState, CreationMode creationMode, int i, Composer composer, int i2) {
        FontDeformationSheet(workbenchState, creationMode, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FontDeformationSheet(final WorkbenchState state, final CreationMode mode, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Composer composerStartRestartGroup = composer.startRestartGroup(766303064);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FontDeformationSheet)N(state,mode)32@1270L114,33@1420L83,33@1403L100,34@1542L23,34@1525L40,37@1752L18,37@1778L939,52@2719L2008,37@1734L2993:FontDeformationSheet.kt#ccbhr6");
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
                ComposerKt.traceEventStart(766303064, i2, -1, "com.example.xie.workbench.writing.FontDeformationSheet (FontDeformationSheet.kt:31)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1977840042, "CC(remember):FontDeformationSheet.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = state.getRoute() == Route.CHARACTER ? state.characterEffects() : ((EditorDraft) MapsKt.getValue(state.getDrafts(), mode)).getWritingEffects();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final WritingEffects writingEffects = (WritingEffects) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1977844811, "CC(remember):FontDeformationSheet.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(writingEffects);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new HashMap(FontDeformationForm.INSTANCE.initial(writingEffects)), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue2, composerStartRestartGroup, 0);
            Object[] objArr2 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1977848655, "CC(remember):FontDeformationSheet.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue3, composerStartRestartGroup, 48);
            final Map<String, String> mapErrors = FontDeformationSheet$lambda$7(mutableState2) ? FontDeformationForm.INSTANCE.errors(FontDeformationSheet$lambda$3(mutableState)) : MapsKt.emptyMap();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1977855370, "CC(remember):FontDeformationSheet.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(state);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontDeformationSheetKt.FontDeformationSheet$lambda$11$lambda$10(state);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EditorSheetsKt.SheetFrame("字体变形", (Function0) objRememberedValue4, ComposableLambdaKt.rememberComposableLambda(-1052352357, true, new Function2() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontDeformationSheetKt.FontDeformationSheet$lambda$19(state, mutableState2, mutableState, mode, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(1445494345, true, new Function3() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontDeformationSheetKt.FontDeformationSheet$lambda$35(mapErrors, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontDeformationSheetKt.FontDeformationSheet$lambda$36(state, mode, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Map<String, String> FontDeformationSheet$lambda$3(MutableState<Map<String, String>> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean FontDeformationSheet$lambda$7(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FontDeformationSheet$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final void FontDeformationSheet$edit(MutableState<Map<String, String>> mutableState, String str, String str2) {
        HashMap map = new HashMap(FontDeformationSheet$lambda$3(mutableState));
        map.put(str, str2);
        mutableState.setValue(map);
    }

    static final Unit FontDeformationSheet$lambda$11$lambda$10(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit FontDeformationSheet$lambda$19(final WorkbenchState workbenchState, final MutableState mutableState, final MutableState mutableState2, final CreationMode creationMode, Composer composer, int i) {
        int i2;
        String str;
        String str2;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C38@1788L923:FontDeformationSheet.kt#ccbhr6");
        if (composer2.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1052352357, i, -1, "com.example.xie.workbench.writing.FontDeformationSheet.<anonymous> (FontDeformationSheet.kt:38)");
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
            ComposerKt.sourceInformationMarkerStart(composer2, 1966103026, "C40@1975L726:FontDeformationSheet.kt#ccbhr6");
            if (workbenchState.getRoute() == Route.CHARACTER) {
                composer2.startReplaceGroup(1966110868);
                ComposerKt.sourceInformation(composer2, "39@1927L10,39@1889L73");
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                i2 = 6;
                str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                LocalizedUiKt.m8673UiTextIbK3jfQ("确定后需保存字符设置", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, 390, 0, 196602);
                composer2 = composer;
            } else {
                i2 = 6;
                str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                composer2.startReplaceGroup(1964233725);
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
            ComposerKt.sourceInformationMarkerStart(composer2, -1147584990, "C41@2123L18,41@2047L94,42@2234L453,42@2158L529:FontDeformationSheet.kt#ccbhr6");
            Modifier modifierTestTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "cancel_font_deformation");
            ComposerKt.sourceInformationMarkerStart(composer2, -314111725, "CC(remember):FontDeformationSheet.kt#9igjgp");
            boolean zChangedInstance = composer2.changedInstance(workbenchState);
            Object objRememberedValue = composer2.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontDeformationSheetKt.m321xbd3eff33(workbenchState);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Composer composer3 = composer2;
            ComponentsKt.SecondaryButton("取消", modifierTestTag, false, false, (Function0) objRememberedValue, composer3, 6, 12);
            Modifier modifierTestTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "confirm_font_deformation");
            ComposerKt.sourceInformationMarkerStart(composer3, -314107738, "CC(remember):FontDeformationSheet.kt#9igjgp");
            boolean zChanged = composer3.changed(mutableState) | composer3.changed(mutableState2) | composer3.changedInstance(workbenchState) | composer3.changed(creationMode.ordinal());
            Object objRememberedValue2 = composer3.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontDeformationSheetKt.m322x7bed1779(workbenchState, creationMode, mutableState, mutableState2);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComponentsKt.PrimaryButton("确定", modifierTestTag2, false, null, (Function0) objRememberedValue2, composer3, 6, 12);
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

    /* JADX INFO: renamed from: FontDeformationSheet$lambda$19$lambda$18$lambda$17$lambda$13$lambda$12 */
    static final Unit m321xbd3eff33(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontDeformationSheet$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15 */
    static final Unit m322x7bed1779(WorkbenchState workbenchState, CreationMode creationMode, MutableState mutableState, final MutableState mutableState2) {
        FontDeformationSheet$lambda$8(mutableState, true);
        if (FontDeformationForm.INSTANCE.errors(FontDeformationSheet$lambda$3(mutableState2)).isEmpty()) {
            if (workbenchState.getRoute() == Route.CHARACTER) {
                workbenchState.updateCharacterEffects(new Function1() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontDeformationSheetKt.m323x9a498cb5(mutableState2, (WritingEffects) obj);
                    }
                });
            } else {
                WorkbenchState.applySharedCharacterEffects$default(workbenchState, FontDeformationForm.INSTANCE.apply(((EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), creationMode)).getWritingEffects(), FontDeformationSheet$lambda$3(mutableState2)), null, 2, null);
            }
            workbenchState.setSheet(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontDeformationSheet$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14 */
    static final WritingEffects m323x9a498cb5(MutableState mutableState, WritingEffects it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return FontDeformationForm.INSTANCE.apply(it, FontDeformationSheet$lambda$3(mutableState));
    }

    static final Unit FontDeformationSheet$lambda$35(final Map map, final MutableState mutableState, ColumnScope SheetFrame, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C53@2729L1992:FontDeformationSheet.kt#ccbhr6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1445494345, i, -1, "com.example.xie.workbench.writing.FontDeformationSheet.<anonymous> (FontDeformationSheet.kt:53)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(6.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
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
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1120766473, "C54@2836L10,54@2798L73,56@3074L1637,56@3036L1675:FontDeformationSheet.kt#ccbhr6");
            LocalizedUiKt.m8673UiTextIbK3jfQ("同值固定，不同值随机", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 390, 0, 196602);
            Composer composer2 = composer;
            if (map.isEmpty()) {
                composer2.startReplaceGroup(-1123602385);
            } else {
                composer2.startReplaceGroup(1349321255);
                ComposerKt.sourceInformation(composer2, "55@2976L34,55@2907L116");
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "font_deformation_errors");
                ComposerKt.sourceInformationMarkerStart(composer2, 1349323381, "CC(remember):FontDeformationSheet.kt#9igjgp");
                Object objRememberedValue = composer2.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FontDeformationSheetKt.FontDeformationSheet$lambda$35$lambda$34$lambda$21$lambda$20((SemanticsPropertyReceiver) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                LocalizedUiKt.m8673UiTextIbK3jfQ("请检查标红数值", SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue, 1, null), CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 390, 0, 262136);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, C1364Dp.m8149constructorimpl(0.0f), C1364Dp.m8149constructorimpl(12.0f), ComposableLambdaKt.rememberComposableLambda(-1849292499, true, new Function3() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontDeformationSheetKt.FontDeformationSheet$lambda$35$lambda$34$lambda$33(map, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, 28032, 3);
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

    static final Unit FontDeformationSheet$lambda$35$lambda$34$lambda$21$lambda$20(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.m7386setLiveRegionhR3wRGc(semantics, LiveRegionMode.INSTANCE.m7360getPolite0phEisY());
        return Unit.INSTANCE;
    }

    static final Unit FontDeformationSheet$lambda$35$lambda$34$lambda$33(final Map map, final MutableState mutableState, ColumnScope CloudCard, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer2, "C*60@3311L26,60@3295L1384:FontDeformationSheet.kt#ccbhr6");
        int i2 = 1;
        int i3 = 0;
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1849292499, i, -1, "com.example.xie.workbench.writing.FontDeformationSheet.<anonymous>.<anonymous>.<anonymous> (FontDeformationSheet.kt:57)");
            }
            int i4 = 0;
            for (Object obj : deformationGroups) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List list = (List) obj;
                if (i4 > 0) {
                    composer2.startReplaceGroup(466916915);
                    ComposerKt.sourceInformation(composer2, "58@3171L13");
                    ComponentsKt.FineDivider(composer2, i3);
                } else {
                    composer2.startReplaceGroup(1586375452);
                }
                composer2.endReplaceGroup();
                Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(Modifier.INSTANCE, list.size() > i2 ? "随机拉伸" : ((FontDeformationParameter) CollectionsKt.single(list)).getLabel(), composer2, 6);
                int i6 = 1341605231;
                String str = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, i3);
                int i7 = -1159599143;
                String str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i3));
                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierNoteDemoTarget);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                String str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
                String str4 = "C89@4557L9:Column.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -347807013, "C:FontDeformationSheet.kt#ccbhr6");
                composer2.startReplaceGroup(1235706594);
                ComposerKt.sourceInformation(composer2, "*63@3499L1132");
                int i8 = i3;
                for (Object obj2 : list) {
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final FontDeformationParameter fontDeformationParameter = (FontDeformationParameter) obj2;
                    if (i8 > 0) {
                        composer2.startReplaceGroup(1244293496);
                        ComposerKt.sourceInformation(composer2, "62@3457L13");
                        ComponentsKt.FineDivider(composer2, i3);
                    } else {
                        composer2.startReplaceGroup(-85038025);
                    }
                    composer2.endReplaceGroup();
                    Modifier modifierM1449paddingVpY3zN4$default = PaddingKt.m1449paddingVpY3zN4$default(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i2, null), "deformation_row_" + fontDeformationParameter.getKey()), 0.0f, C1364Dp.m8149constructorimpl(4.0f), i2, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, i6, str);
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, i3);
                    ComposerKt.sourceInformationMarkerStart(composer2, i7, str2);
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i3));
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM1449paddingVpY3zN4$default);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str3);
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
                    Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, str4);
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1368026937, "C64@3692L10,64@3632L82,65@3766L835,65@3747L854:FontDeformationSheet.kt#ccbhr6");
                    LocalizedUiKt.m8673UiTextIbK3jfQ(StringsKt.removePrefix(fontDeformationParameter.getLabel(), (CharSequence) "随机"), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), false, composer, 0, 0, 196606);
                    BoxWithConstraintsKt.BoxWithConstraints(null, null, false, ComposableLambdaKt.rememberComposableLambda(-44645353, true, new Function3() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return FontDeformationSheetKt.m324x7d44bd50(fontDeformationParameter, map, mutableState, (BoxWithConstraintsScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composer, 54), composer, 3072, 7);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer2 = composer;
                    i2 = 1;
                    i8 = i9;
                    str3 = str3;
                    str = str;
                    str4 = str4;
                    i7 = i7;
                    i6 = 1341605231;
                    str2 = str2;
                    i3 = i3;
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer2 = composer;
                i4 = i5;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontDeformationSheet$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28 */
    static final Unit m324x7d44bd50(FontDeformationParameter fontDeformationParameter, Map map, final MutableState mutableState, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        boolean z;
        final FontDeformationParameter fontDeformationParameter2 = fontDeformationParameter;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer2, "C:FontDeformationSheet.kt#ccbhr6");
        int i2 = (i & 6) == 0 ? i | (composer2.changed(BoxWithConstraints) ? 4 : 2) : i;
        if (!composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-44645353, i2, -1, "com.example.xie.workbench.writing.FontDeformationSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FontDeformationSheet.kt:66)");
            }
            if (C1364Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM(), C1364Dp.m8149constructorimpl(270.0f)) < 0) {
                composer2.startReplaceGroup(1410201833);
                composer2.endReplaceGroup();
                z = true;
            } else {
                composer2.startReplaceGroup(45490906);
                ComposerKt.sourceInformation(composer2, "66@3846L7");
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composer2.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                z = ((Density) objConsume).getFontScale() > 1.3f;
                composer2.endReplaceGroup();
            }
            int i3 = 1;
            if (z) {
                composer2.startReplaceGroup(45493852);
                ComposerKt.sourceInformation(composer2, "67@3916L325");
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
                ComposerKt.sourceInformationMarkerStart(composer2, -658575459, "C:FontDeformationSheet.kt#ccbhr6");
                composer2.startReplaceGroup(-298339034);
                ComposerKt.sourceInformation(composer2, "*68@4170L33,68@4044L159");
                for (final String str : CollectionsKt.listOf((Object[]) new String[]{"Min", "Max"})) {
                    String str2 = (String) MapsKt.getValue(FontDeformationSheet$lambda$3(mutableState), fontDeformationParameter2.getKey() + str);
                    String str3 = (String) map.get(fontDeformationParameter2.getKey() + str);
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i3, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, -298334167, "CC(remember):FontDeformationSheet.kt#9igjgp");
                    boolean zChanged = composer2.changed(mutableState) | composer2.changed(fontDeformationParameter2.ordinal()) | composer2.changed(str);
                    Object objRememberedValue = composer2.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return FontDeformationSheetKt.m325xf656e71e(fontDeformationParameter2, str, mutableState, (String) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    DeformationValue(fontDeformationParameter2, str, str2, str3, modifierFillMaxWidth$default, (Function1) objRememberedValue, composer2, 24576);
                    i3 = 1;
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(45504439);
                ComposerKt.sourceInformation(composer2, "69@4247L320");
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion2);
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
                ComposerKt.sourceInformationMarkerStart(composer2, 2139411402, "C:FontDeformationSheet.kt#ccbhr6");
                composer2.startReplaceGroup(-2009196711);
                ComposerKt.sourceInformation(composer2, "*70@4496L33,70@4374L155");
                for (final String str4 : CollectionsKt.listOf((Object[]) new String[]{"Min", "Max"})) {
                    String str5 = (String) MapsKt.getValue(FontDeformationSheet$lambda$3(mutableState), fontDeformationParameter2.getKey() + str4);
                    String str6 = (String) map.get(fontDeformationParameter2.getKey() + str4);
                    Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, -2009191968, "CC(remember):FontDeformationSheet.kt#9igjgp");
                    boolean zChanged2 = composer2.changed(mutableState) | composer2.changed(fontDeformationParameter2.ordinal()) | composer2.changed(str4);
                    Object objRememberedValue2 = composer2.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return FontDeformationSheetKt.m326xdacfdfe7(fontDeformationParameter2, str4, mutableState, (String) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    DeformationValue(fontDeformationParameter2, str4, str5, str6, modifierWeight$default, (Function1) objRememberedValue2, composer2, 0);
                    fontDeformationParameter2 = fontDeformationParameter;
                    composer2 = composer;
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontDeformationSheet$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$24$lambda$23$lambda$22 */
    static final Unit m325xf656e71e(FontDeformationParameter fontDeformationParameter, String str, MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FontDeformationSheet$edit(mutableState, fontDeformationParameter.getKey() + str, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontDeformationSheet$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25 */
    static final Unit m326xdacfdfe7(FontDeformationParameter fontDeformationParameter, String str, MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FontDeformationSheet$edit(mutableState, fontDeformationParameter.getKey() + str, it);
        return Unit.INSTANCE;
    }

    private static final void DeformationValue(final FontDeformationParameter fontDeformationParameter, final String str, final String str2, final String str3, final Modifier modifier, final Function1<? super String, Unit> function1, Composer composer, final int i) {
        int i2;
        String str4;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(711440236);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DeformationValue)N(parameter,end,value,error,modifier,onChange)85@5059L152,86@5227L35,87@5321L1420,85@4969L1959:FontDeformationSheet.kt#ccbhr6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(fontDeformationParameter.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            str4 = str2;
            i2 |= composerStartRestartGroup.changed(str4) ? 256 : 128;
        } else {
            str4 = str2;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(str3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 131072 : 65536;
        }
        int i3 = i2;
        if (composerStartRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(711440236, i3, -1, "com.example.xie.workbench.writing.DeformationValue (FontDeformationSheet.kt:83)");
            }
            final String str5 = fontDeformationParameter.getKey() + str;
            final String str6 = Intrinsics.areEqual(str, "Min") ? "最小值" : "最大值";
            ComposableLambda composableLambdaRememberComposableLambda = null;
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), "effect_" + str5);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 794277380, "CC(remember):FontDeformationSheet.kt#9igjgp");
            boolean zChanged = ((i3 & 14) == 4) | composerStartRestartGroup.changed(str6);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontDeformationSheetKt.DeformationValue$lambda$38$lambda$37(fontDeformationParameter, str6, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue, 1, null);
            boolean z = str3 != null;
            if (str3 == null) {
                composerStartRestartGroup.startReplaceGroup(-1145517851);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1145517850);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*104@6769L10");
                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-2044734772, true, new Function2() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontDeformationSheetKt.DeformationValue$lambda$40$lambda$39(str3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
            }
            composerStartRestartGroup.endReplaceGroup();
            final String str7 = str4;
            composer2 = composerStartRestartGroup;
            OutlinedTextFieldKt.OutlinedTextField(str2, function1, modifierSemantics$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1967160186, true, new Function2() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontDeformationSheetKt.DeformationValue$lambda$41(str, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(305606755, true, new Function2() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontDeformationSheetKt.DeformationValue$lambda$48(fontDeformationParameter, str5, str7, function1, str6, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda, z, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, fontDeformationParameter == FontDeformationParameter.Rotation ? KeyboardType.INSTANCE.m7832getAsciiPjHm6EE() : KeyboardType.INSTANCE.m7835getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer2, ((i3 >> 6) & 14) | 806879232 | ((i3 >> 12) & 112), 12582912, 0, 8211896);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontDeformationSheetKt.DeformationValue$lambda$49(fontDeformationParameter, str, str2, str3, modifier, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit DeformationValue$lambda$38$lambda$37(FontDeformationParameter fontDeformationParameter, String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text(fontDeformationParameter.getLabel()) + UiRuntime.INSTANCE.text(str));
        return Unit.INSTANCE;
    }

    static final Unit DeformationValue$lambda$41(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C86@5228L33:FontDeformationSheet.kt#ccbhr6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1967160186, i, -1, "com.example.xie.workbench.writing.DeformationValue.<anonymous> (FontDeformationSheet.kt:86)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(Intrinsics.areEqual(str, "Min") ? "最小" : "最大", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit DeformationValue$lambda$48(final FontDeformationParameter fontDeformationParameter, final String str, final String str2, final Function1 function1, final String str3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C88@5335L1396:FontDeformationSheet.kt#ccbhr6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(305606755, i, -1, "com.example.xie.workbench.writing.DeformationValue.<anonymous> (FontDeformationSheet.kt:88)");
            }
            Modifier modifierM1451paddingqDBjuR0$default = PaddingKt.m1451paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, C1364Dp.m8149constructorimpl(12.0f), 0.0f, 11, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(2.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1451paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 836734895, "C89@5558L1034,89@5480L1112,102@6681L10,102@6609L108:FontDeformationSheet.kt#ccbhr6");
            CompositionLocalKt.CompositionLocalProvider(InteractiveComponentSizeKt.getLocalMinimumInteractiveComponentSize().provides(C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(32.0f))), ComposableLambdaKt.rememberComposableLambda(1067166399, true, new Function2() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontDeformationSheetKt.DeformationValue$lambda$48$lambda$47$lambda$46(fontDeformationParameter, str2, function1, str, str3, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, ProvidedValue.$stable | 48);
            LocalizedUiKt.m8673UiTextIbK3jfQ(fontDeformationParameter.getUnit(), TestTagKt.testTag(Modifier.INSTANCE, str + "_unit"), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), false, composer, KyberEngine.KyberPolyBytes, 0, 196600);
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

    static final Unit DeformationValue$lambda$48$lambda$47$lambda$46(final FontDeformationParameter fontDeformationParameter, String str, final Function1 function1, String str2, final String str3, Composer composer, int i) {
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C90@5580L994:FontDeformationSheet.kt#ccbhr6");
        boolean z = false;
        boolean z2 = true;
        if (composer2.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1067166399, i, -1, "com.example.xie.workbench.writing.DeformationValue.<anonymous>.<anonymous>.<anonymous> (FontDeformationSheet.kt:90)");
            }
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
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
            ComposerKt.sourceInformationMarkerStart(composer2, -397976753, "C:FontDeformationSheet.kt#ccbhr6");
            composer2.startReplaceGroup(-151385292);
            ComposerKt.sourceInformation(composer2, "*93@5754L21,95@5990L89,95@6081L445,93@5743L783");
            Iterator it = CollectionsKt.listOf((Object[]) new Integer[]{1, -1}).iterator();
            while (it.hasNext()) {
                final int iIntValue = ((Number) it.next()).intValue();
                final String strStep = fontDeformationParameter.step(str, iIntValue);
                ComposerKt.sourceInformationMarkerStart(composer2, -151381698, "CC(remember):FontDeformationSheet.kt#9igjgp");
                boolean zChanged = composer2.changed(strStep) | composer2.changed(function1);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontDeformationSheetKt.m319xeedf923e(strStep, function1);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                Function0 function0 = (Function0) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                boolean z3 = z2;
                Composer composer3 = composer2;
                IconButtonKt.IconButton(function0, TestTagKt.testTag(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(32.0f)), str2 + "_" + (iIntValue < 0 ? "decrease" : "increase")), (strStep == null || Intrinsics.areEqual(strStep, StringsKt.trim((CharSequence) str).toString())) ? z : z2, IconButtonDefaults.INSTANCE.m2768iconButtonColorsro_MJ88(0L, CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), composer3, (IconButtonDefaults.$stable << 12) | 3120, 5), null, null, ComposableLambdaKt.rememberComposableLambda(-1586121335, z3, new Function2() { // from class: com.example.xie.workbench.writing.FontDeformationSheetKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontDeformationSheetKt.m320x21e11e28(iIntValue, fontDeformationParameter, str3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer3, 54), composer3, 1572864, 48);
                composer2 = composer;
                z2 = z3;
                z = false;
            }
            composer.endReplaceGroup();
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

    /* JADX INFO: renamed from: DeformationValue$lambda$48$lambda$47$lambda$46$lambda$45$lambda$43$lambda$42 */
    static final Unit m319xeedf923e(String str, Function1 function1) {
        if (str != null) {
            function1.invoke(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: DeformationValue$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44 */
    static final Unit m320x21e11e28(int i, FontDeformationParameter fontDeformationParameter, String str, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C96@6217L7,97@6316L23,97@6382L13,97@6438L36,96@6115L381:FontDeformationSheet.kt#ccbhr6");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1586121335, i2, -1, "com.example.xie.workbench.writing.DeformationValue.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FontDeformationSheet.kt:96)");
            }
            Glyph glyph = Glyph.CHEVRON;
            Modifier modifierRotate = RotateKt.rotate(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(18.0f)), i > 0 ? -90.0f : 90.0f);
            ProvidableCompositionLocal<Color> localContentColor = ContentColorKt.getLocalContentColor();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localContentColor);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.m8572Symbolcf5BqRc(glyph, modifierRotate, ((Color) objConsume).m5376unboximpl(), LocalizedUiKt.uiText(fontDeformationParameter.getLabel(), composer, 0) + " " + LocalizedUiKt.uiText(str, composer, 0) + " " + LocalizedUiKt.uiText(i < 0 ? "减少" : "增加", composer, 0) + " 5" + fontDeformationParameter.getUnit(), composer, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit DeformationValue$lambda$40$lambda$39(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C104@6770L8:FontDeformationSheet.kt#ccbhr6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2044734772, i, -1, "com.example.xie.workbench.writing.DeformationValue.<anonymous>.<anonymous> (FontDeformationSheet.kt:104)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
