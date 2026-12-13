package com.example.xie.workbench;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.RadioButtonKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.graphics.AndroidPath_androidKt;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.Path;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.Stroke;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.Role;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.KeyboardType;
import androidx.compose.p000ui.text.input.PlatformImeOptions;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.text.intl.LocaleList;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.window.DialogProperties;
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
import androidx.compose.runtime.saveable.RememberSaveableKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.machine.MotionSettings;
import com.example.xie.workbench.machine.StrokeDynamics;
import com.example.xie.workbench.machine.WritingProfile;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: SpeedSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001a\f\u0010\u0005\u001a\u00020\u0001*\u00020\u0003H\u0000\u001a\u0015\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001aI\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u0011H\u0003¢\u0006\u0002\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010\u0016¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006*\u0010\u0019\u001a\"\u0012\f\u0012\n \u001b*\u0004\u0018\u00010\t0\t0\u001aj\u0010\u0012\f\u0012\n \u001b*\u0004\u0018\u00010\t0\t`\u001cX\u008a\u008e\u0002"}, m444d2 = {"SpeedSettingsContent", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "showSpeedSettingsHelp", "StrokeDynamicsDialog", "DynamicsNumber", AnnotatedPrivateKey.LABEL, "", "value", "unit", "modifier", "Landroidx/compose/ui/Modifier;", "valid", "", "onChange", "Lkotlin/Function1;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "DynamicsPreview", "settings", "Lcom/example/xie/workbench/machine/StrokeDynamics;", "(Lcom/example/xie/workbench/machine/StrokeDynamics;Landroidx/compose/runtime/Composer;I)V", "app", "boardVisible", "fields", "Ljava/util/ArrayList;", "kotlin.jvm.PlatformType", "Lkotlin/collections/ArrayList;"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class SpeedSettingsScreenKt {
    static final Unit DynamicsNumber$lambda$82(String str, String str2, String str3, Modifier modifier, boolean z, Function1 function1, int i, Composer composer, int i2) {
        DynamicsNumber(str, str2, str3, modifier, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit DynamicsPreview$lambda$85(StrokeDynamics strokeDynamics, int i, Composer composer, int i2) {
        DynamicsPreview(strokeDynamics, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SpeedSettingsContent$lambda$28(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        SpeedSettingsContent(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit StrokeDynamicsDialog$lambda$77(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        StrokeDynamicsDialog(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SpeedSettingsContent(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-183971113);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SpeedSettingsContent)N(state)30@1341L34,31@1428L7,32@1533L10,32@1472L96,34@1668L51,34@1612L107,47@2719L263,47@2682L300,53@3072L1550,53@2987L1635:SpeedSettingsScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(state) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-183971113, i2, -1, "com.example.xie.workbench.SpeedSettingsContent (SpeedSettingsScreen.kt:28)");
            }
            final SpeedPreferences speedSettings = state.getSpeedSettings();
            final boolean canEditMotionSettings = state.getCanEditMotionSettings();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -702575111, "CC(remember):SpeedSettingsScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            float fM8149constructorimpl = C1364Dp.m8149constructorimpl(112.0f);
            float fM8149constructorimpl2 = C1364Dp.m8149constructorimpl(40.0f);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final float fM8149constructorimpl3 = C1364Dp.m8149constructorimpl(fM8149constructorimpl + C1364Dp.m8149constructorimpl(fM8149constructorimpl2 * (RangesKt.coerceAtLeast(((Density) objConsume).getFontScale(), 1.0f) - 1.0f)));
            LocalizedUiKt.m8673UiTextIbK3jfQ(canEditMotionSettings ? "保存后生效" : "设备操作中，暂不可修改", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composerStartRestartGroup, KyberEngine.KyberPolyBytes, 0, 196602);
            final List listListOf = CollectionsKt.listOf((Object[]) new String[]{"精细", WritingProfile.DEFAULT_PRESET, "快速"});
            int iIndexOf = listListOf.indexOf(speedSettings.getPreset());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -702564630, "CC(remember):SpeedSettingsScreen.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(state);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SpeedSettingsScreenKt.SpeedSettingsContent$lambda$5$lambda$4(state, listListOf, ((Integer) obj).intValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComponentsKt.SegmentBar(listListOf, iIndexOf, canEditMotionSettings, (Function1) objRememberedValue2, composerStartRestartGroup, 6, 0);
            composerStartRestartGroup = composerStartRestartGroup;
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, C1364Dp.m8149constructorimpl(8.0f), C1364Dp.m8149constructorimpl(12.0f), ComposableLambdaKt.rememberComposableLambda(-830746767, true, new Function3() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SpeedSettingsScreenKt.SpeedSettingsContent$lambda$13(speedSettings, canEditMotionSettings, state, fM8149constructorimpl3, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 28032, 3);
            ComponentsKt.m8569CloudCard3Q90X8A(TestTagKt.testTag(SelectableGroupKt.selectableGroup(Modifier.INSTANCE), "pen_modes"), 0L, C1364Dp.m8149constructorimpl(8.0f), C1364Dp.m8149constructorimpl(12.0f), ComposableLambdaKt.rememberComposableLambda(-1323327078, true, new Function3() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SpeedSettingsScreenKt.SpeedSettingsContent$lambda$24(state, speedSettings, canEditMotionSettings, fM8149constructorimpl3, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 28038, 2);
            if (SpeedSettingsContent$lambda$1(mutableState)) {
                composerStartRestartGroup.startReplaceGroup(-301713802);
                ComposerKt.sourceInformation(composerStartRestartGroup, "78@4725L29,78@4653L101");
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "open_board_settings");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -702466828, "CC(remember):SpeedSettingsScreen.kt#9igjgp");
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(state);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SpeedSettingsScreenKt.SpeedSettingsContent$lambda$26$lambda$25(state);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComponentsKt.SecondaryButton("主板参数", modifierTestTag, false, false, (Function0) objRememberedValue3, composerStartRestartGroup, 54, 12);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-301591972);
                ComposerKt.sourceInformation(composerStartRestartGroup, "81@4880L52,80@4774L159");
                Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(52.0f)), "board_settings_reveal");
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -702461845, "CC(remember):SpeedSettingsScreen.kt#9igjgp");
                SpeedSettingsScreenKt$SpeedSettingsContent$5$1 speedSettingsScreenKt$SpeedSettingsContent$5$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (speedSettingsScreenKt$SpeedSettingsContent$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    speedSettingsScreenKt$SpeedSettingsContent$5$1RememberedValue = new SpeedSettingsScreenKt$SpeedSettingsContent$5$1(mutableState);
                    composerStartRestartGroup.updateRememberedValue(speedSettingsScreenKt$SpeedSettingsContent$5$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BoxKt.Box(SuspendingPointerInputFilterKt.pointerInput(modifierTestTag2, unit, (PointerInputEventHandler) speedSettingsScreenKt$SpeedSettingsContent$5$1RememberedValue), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeedSettingsScreenKt.SpeedSettingsContent$lambda$28(state, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean SpeedSettingsContent$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SpeedSettingsContent$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit SpeedSettingsContent$lambda$5$lambda$4(WorkbenchState workbenchState, final List list, final int i) {
        workbenchState.editSpeedSettings(new Function1() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SpeedSettingsScreenKt.SpeedSettingsContent$lambda$5$lambda$4$lambda$3(list, i, (SpeedPreferences) obj);
            }
        });
        return Unit.INSTANCE;
    }

    static final SpeedPreferences SpeedSettingsContent$lambda$5$lambda$4$lambda$3(List list, int i, SpeedPreferences it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.preset((String) list.get(i));
    }

    private static final void SpeedSettingsContent$field(WorkbenchState workbenchState, final String str, final String str2) {
        workbenchState.editSpeedSettings(new Function1() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SpeedSettingsScreenKt.SpeedSettingsContent$field$lambda$6(str, str2, (SpeedPreferences) obj);
            }
        });
    }

    static final SpeedPreferences SpeedSettingsContent$field$lambda$6(String str, String str2, SpeedPreferences it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.field(str, str2);
    }

    private static final void SpeedSettingsContent$picker(SpeedPreferences speedPreferences, boolean z, final WorkbenchState workbenchState, float f, final String str, String str2, List<String> list, String str3, boolean z2, Composer composer, int i, int i2) {
        ComposerKt.sourceInformationMarkerStart(composer, -2108584344, "C(picker)N(key,label,options,unit,active):SpeedSettingsScreen.kt#o00eoc");
        boolean z3 = (i2 & 16) != 0 ? true : z2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2108584344, i, -1, "com.example.xie.workbench.SpeedSettingsContent.picker (SpeedSettingsScreen.kt:36)");
        }
        String str4 = (String) MapsKt.getValue(speedPreferences.values(), str);
        if (Intrinsics.areEqual(str3, "mm/min")) {
            composer.startReplaceGroup(1355668790);
            ComposerKt.sourceInformation(composer, "39@2025L19,39@1997L524");
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str, composer, ((i << 3) & 112) | 6);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierNoteDemoTarget);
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
            ComposerKt.sourceInformationMarkerStart(composer, 429874973, "C40@2219L10,40@2158L119,41@2294L213:SpeedSettingsScreen.kt#o00eoc");
            String str5 = str2 + "（" + str3 + "）";
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            TextStyle titleSmall = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall();
            CloudColors cloudColors = CloudColors.INSTANCE;
            LocalizedUiKt.m8673UiTextIbK3jfQ(str5, modifierWeight$default, z ? cloudColors.m8557getInk0d7_KjU() : cloudColors.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, titleSmall, false, composer, 0, 0, 196600);
            Modifier modifierM1498width3ABfNKs = SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, f);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM1498width3ABfNKs);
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
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -651481512, "C42@2474L15,42@2353L136:SpeedSettingsScreen.kt#o00eoc");
            Intrinsics.checkNotNull(str4);
            List listDistinct = CollectionsKt.distinct(CollectionsKt.plus((Collection<? extends String>) list, str4));
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "speed_" + str);
            ComposerKt.sourceInformationMarkerStart(composer, -298106446, "CC(remember):SpeedSettingsScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState) | ((((i & 14) ^ 6) > 4 && composer.changed(str)) || (i & 6) == 4);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SpeedSettingsScreenKt.SpeedSettingsContent$picker$lambda$10$lambda$9$lambda$8$lambda$7(str, workbenchState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.m8573ValuePickernXUVpJQ("", str4, listDistinct, null, z, modifierTestTag, true, false, null, 0, null, false, (Function1) objRememberedValue, composer, 1572870, 0, 3976);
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
            composer.endReplaceGroup();
        } else {
            boolean z4 = true;
            composer.startReplaceGroup(875032527);
            ComposerKt.sourceInformation(composer, "45@2656L15,45@2536L135");
            Intrinsics.checkNotNull(str4);
            List listDistinct2 = CollectionsKt.distinct(CollectionsKt.plus((Collection<? extends String>) list, str4));
            boolean z5 = z && z3;
            Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "speed_" + str);
            ComposerKt.sourceInformationMarkerStart(composer, 875036247, "CC(remember):SpeedSettingsScreen.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(workbenchState);
            if ((((i & 14) ^ 6) <= 4 || !composer.changed(str)) && (i & 6) != 4) {
                z4 = false;
            }
            boolean z6 = zChangedInstance2 | z4;
            Object objRememberedValue2 = composer.rememberedValue();
            if (z6 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SpeedSettingsScreenKt.SpeedSettingsContent$picker$lambda$12$lambda$11(str, workbenchState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.m8573ValuePickernXUVpJQ(str2, str4, listDistinct2, str3, z5, modifierTestTag2, true, false, null, 0, null, false, (Function1) objRememberedValue2, composer, ((i >> 3) & 14) | 1572864 | (i & 7168), 0, 3968);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
    }

    static final Unit SpeedSettingsContent$picker$lambda$10$lambda$9$lambda$8$lambda$7(String str, WorkbenchState workbenchState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SpeedSettingsContent$field(workbenchState, str, it);
        return Unit.INSTANCE;
    }

    static final Unit SpeedSettingsContent$picker$lambda$12$lambda$11(String str, WorkbenchState workbenchState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SpeedSettingsContent$field(workbenchState, str, it);
        return Unit.INSTANCE;
    }

    static final Unit SpeedSettingsContent$lambda$13(SpeedPreferences speedPreferences, boolean z, WorkbenchState workbenchState, float f, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C49@2799L46,49@2846L13,50@2868L43,50@2912L13,51@2934L42:SpeedSettingsScreen.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-830746767, i, -1, "com.example.xie.workbench.SpeedSettingsContent.<anonymous> (SpeedSettingsScreen.kt:48)");
            }
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{"1000", "2000", "3000", "5000", "8000", "10000"});
            SpeedSettingsContent$picker(speedPreferences, z, workbenchState, f, "travelSpeed", "抬笔移动速度", listListOf, "mm/min", false, composer, 3510, 16);
            ComponentsKt.FineDivider(composer, 0);
            SpeedSettingsContent$picker(speedPreferences, z, workbenchState, f, "writeSpeed", "书写速度", listListOf, "mm/min", false, composer, 3510, 16);
            ComponentsKt.FineDivider(composer, 0);
            SpeedSettingsContent$picker(speedPreferences, z, workbenchState, f, "dropSpeed", "落笔速度", listListOf, "mm/min", false, composer, 3510, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final Unit SpeedSettingsContent$lambda$24(final WorkbenchState workbenchState, SpeedPreferences speedPreferences, boolean z, float f, ColumnScope CloudCard, Composer composer, int i) {
        int i2;
        ArrayList arrayList;
        int i3;
        Object obj;
        int i4;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer2, "C54@3082L20,*58@3287L21,58@3271L1335:SpeedSettingsScreen.kt#o00eoc");
        int i5 = 1;
        int i6 = 0;
        if (composer2.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1323327078, i, -1, "com.example.xie.workbench.SpeedSettingsContent.<anonymous> (SpeedSettingsScreen.kt:54)");
            }
            Object obj2 = null;
            int i7 = 6;
            int i8 = 2;
            ComponentsKt.SectionTitle("落笔方式", null, composer2, 6, 2);
            IntRange intRange = new IntRange(3, 10);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
            Iterator<Integer> it = intRange.iterator();
            while (it.hasNext()) {
                arrayList2.add(String.valueOf(((IntIterator) it).nextInt()));
            }
            ArrayList arrayList3 = arrayList2;
            final int i9 = 0;
            for (Object obj3 : CollectionsKt.listOf((Object[]) new String[]{"固定落笔高度", "单笔渐变落笔高度", "三阶段笔触"})) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj3;
                if (i9 > 0) {
                    composer2.startReplaceGroup(1279892301);
                    ComposerKt.sourceInformation(composer2, "57@3245L13");
                    ComponentsKt.FineDivider(composer2, i6);
                } else {
                    composer2.startReplaceGroup(1018735234);
                }
                composer2.endReplaceGroup();
                Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(Modifier.INSTANCE, str, composer2, i7);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(4.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, i7);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i6));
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
                ComposerKt.sourceInformationMarkerStart(composer2, -194843253, "C60@3525L221,60@3441L685:SpeedSettingsScreen.kt#o00eoc");
                int mode = workbenchState.getHasSvip() ? speedPreferences.getMode() : 0;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i5, obj2);
                boolean z2 = mode == i9 ? i5 : 0;
                Role roleM7361boximpl = Role.m7361boximpl(Role.INSTANCE.m7373getRadioButtono7Vup1c());
                ComposerKt.sourceInformationMarkerStart(composer2, -1807396749, "CC(remember):SpeedSettingsScreen.kt#9igjgp");
                boolean zChanged = composer2.changed(i9) | composer2.changedInstance(workbenchState);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SpeedSettingsScreenKt.m212xce01f1bc(i9, workbenchState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierM1481heightInVpY3zN4$default = SizeKt.m1481heightInVpY3zN4$default(TestTagKt.testTag(SelectableKt.m1722selectableoSLSa3U$default(modifierFillMaxWidth$default, z2, z, roleM7361boximpl, null, (Function0) objRememberedValue, 8, null), "pen_mode_" + i9), C1364Dp.m8149constructorimpl(48.0f), 0.0f, i8, obj2);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM1481heightInVpY3zN4$default);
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
                ComposerKt.sourceInformationMarkerStart(composer2, 1611275922, "C65@3861L61,66@4014L10,66@3943L93:SpeedSettingsScreen.kt#o00eoc");
                int i11 = i9;
                RadioButtonKt.RadioButton(mode == i9 ? i5 : 0, null, null, z, null, null, composer2, 48, 52);
                int i12 = mode;
                ArrayList arrayList4 = arrayList3;
                LocalizedUiKt.m8673UiTextIbK3jfQ(str, PaddingKt.m1451paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), C1364Dp.m8149constructorimpl(8.0f), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), false, composer, 0, 0, 196604);
                Composer composer3 = composer;
                if (i11 != 0) {
                    composer3.startReplaceGroup(-1610584895);
                    ComposerKt.sourceInformation(composer3, "67@4069L39");
                    ComponentsKt.SvipMark(rowScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTop()), composer3, 0, 0);
                } else {
                    composer3.startReplaceGroup(1607437160);
                }
                composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (i11 == 0) {
                    i2 = 0;
                    arrayList = arrayList4;
                    i3 = 2;
                    obj = null;
                    i4 = 1;
                    composer3.startReplaceGroup(-1807375987);
                    ComposerKt.sourceInformation(composer3, "70@4179L55");
                    SpeedSettingsContent$picker(speedPreferences, z, workbenchState, f, "dropHeight", "落笔高度", arrayList, "mm", i12 == 0, composer3, 3126, 0);
                    composer.endReplaceGroup();
                    Unit unit = Unit.INSTANCE;
                } else if (i11 != 1) {
                    i3 = 2;
                    if (i11 != 2) {
                        composer3.startReplaceGroup(-198229012);
                    } else {
                        composer3.startReplaceGroup(-1807368889);
                        ComposerKt.sourceInformation(composer3, "72@4521L53,72@4397L177");
                        Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "open_stroke_dynamics");
                        boolean z3 = z && (i12 == 2 || !workbenchState.getHasSvip());
                        ComposerKt.sourceInformationMarkerStart(composer3, -1807365045, "CC(remember):SpeedSettingsScreen.kt#9igjgp");
                        boolean zChangedInstance = composer3.changedInstance(workbenchState);
                        Object objRememberedValue2 = composer3.rememberedValue();
                        if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SpeedSettingsScreenKt.m215xc372b3ec(workbenchState);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComponentsKt.SecondaryButton("设置笔触", modifierTestTag, false, z3, (Function0) objRememberedValue2, composer, 54, 4);
                        composer3 = composer;
                    }
                    composer3.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                    i2 = 0;
                    arrayList = arrayList4;
                    obj = null;
                    i4 = 1;
                } else {
                    i3 = 2;
                    composer3.startReplaceGroup(-194000519);
                    ComposerKt.sourceInformation(composer3, "71@4259L57,71@4317L55");
                    i2 = 0;
                    i4 = 1;
                    arrayList = arrayList4;
                    obj = null;
                    SpeedSettingsContent$picker(speedPreferences, z, workbenchState, f, "penDownStart", "起笔力度", arrayList, "mm", i12 == 1, composer3, 3126, 0);
                    SpeedSettingsContent$picker(speedPreferences, z, workbenchState, f, "penDownEnd", "收笔力度", arrayList, "mm", i12 == 1, composer, 3126, 0);
                    composer.endReplaceGroup();
                    Unit unit3 = Unit.INSTANCE;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                int i13 = i4;
                i8 = i3;
                i5 = i13;
                composer2 = composer;
                arrayList3 = arrayList;
                obj2 = obj;
                i6 = i2;
                i9 = i10;
                i7 = 6;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: SpeedSettingsContent$lambda$24$lambda$23$lambda$22$lambda$18$lambda$17 */
    static final Unit m212xce01f1bc(final int i, WorkbenchState workbenchState) {
        if (i == 0) {
            if (workbenchState.getHasSvip()) {
                workbenchState.editSpeedSettings(new Function1() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SpeedSettingsScreenKt.m213x1b70af39((SpeedPreferences) obj);
                    }
                });
            }
        } else if (workbenchState.requireSvip$app()) {
            workbenchState.editSpeedSettings(new Function1() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SpeedSettingsScreenKt.m214x1b70af3a(i, (SpeedPreferences) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: SpeedSettingsContent$lambda$24$lambda$23$lambda$22$lambda$18$lambda$17$lambda$15 */
    static final SpeedPreferences m213x1b70af39(SpeedPreferences it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mode(0);
    }

    /* JADX INFO: renamed from: SpeedSettingsContent$lambda$24$lambda$23$lambda$22$lambda$18$lambda$17$lambda$16 */
    static final SpeedPreferences m214x1b70af3a(int i, SpeedPreferences it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mode(i);
    }

    /* JADX INFO: renamed from: SpeedSettingsContent$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20 */
    static final Unit m215xc372b3ec(WorkbenchState workbenchState) {
        if (workbenchState.requireSvip$app()) {
            workbenchState.setSpeedDynamicsOpen(true);
        }
        return Unit.INSTANCE;
    }

    static final Unit SpeedSettingsContent$lambda$26$lambda$25(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.BOARD);
        return Unit.INSTANCE;
    }

    public static final void showSpeedSettingsHelp(WorkbenchState workbenchState) {
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        workbenchState.showInfo("速度设置说明", "固定：整笔使用同一深度。\n渐变：从起笔深度过渡到收笔深度。\n三阶段：分别控制深度、速度和长度。\n保存应用，取消丢弃。");
    }

    public static final void StrokeDynamicsDialog(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final boolean z;
        Double doubleOrNull;
        final boolean z2;
        Double doubleOrNull2;
        final boolean z3;
        Double doubleOrNull3;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(1361825116);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(StrokeDynamicsDialog)N(state)89@5234L52,89@5218L68,95@5874L7,97@6026L2096,125@8141L35,126@8225L391,135@8665L117:SpeedSettingsScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1361825116, i2, -1, "com.example.xie.workbench.StrokeDynamicsDialog (SpeedSettingsScreen.kt:87)");
            }
            final StrokeDynamics dynamics = state.getSpeedSettings().getMotion().getDynamics();
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1251083792, "CC(remember):SpeedSettingsScreen.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(dynamics);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new ArrayList(dynamics.values().values()), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, composerStartRestartGroup, 0);
            List listTake = CollectionsKt.take(StrokeDynamicsDialog$lambda$31(mutableState), 3);
            if ((listTake instanceof Collection) && listTake.isEmpty()) {
                z = true;
            } else {
                Iterator it = listTake.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String str = (String) it.next();
                        Intrinsics.checkNotNull(str);
                        if (new Regex("\\d+(?:\\.\\d)?").matches(str) && (doubleOrNull = StringsKt.toDoubleOrNull(str)) != null) {
                            double dDoubleValue = doubleOrNull.doubleValue();
                            if (3.0d > dDoubleValue || dDoubleValue > 10.0d) {
                            }
                        }
                        z = false;
                    } else {
                        z = true;
                    }
                }
            }
            List listTake2 = CollectionsKt.take(CollectionsKt.drop(StrokeDynamicsDialog$lambda$31(mutableState), 3), 3);
            if ((listTake2 instanceof Collection) && listTake2.isEmpty()) {
                z2 = true;
            } else {
                Iterator it2 = listTake2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str2 = (String) it2.next();
                        Intrinsics.checkNotNull(str2);
                        if (new Regex("\\d+").matches(str2) && (doubleOrNull2 = StringsKt.toDoubleOrNull(str2)) != null) {
                            double dDoubleValue2 = doubleOrNull2.doubleValue();
                            if (4621819117588971520 > dDoubleValue2 || dDoubleValue2 > 100.0d) {
                            }
                        }
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                }
            }
            List listTakeLast = CollectionsKt.takeLast(StrokeDynamicsDialog$lambda$31(mutableState), 2);
            if ((listTakeLast instanceof Collection) && listTakeLast.isEmpty()) {
                z3 = true;
            } else {
                Iterator it3 = listTakeLast.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        String str3 = (String) it3.next();
                        Intrinsics.checkNotNull(str3);
                        if (new Regex("\\d+").matches(str3) && (doubleOrNull3 = StringsKt.toDoubleOrNull(str3)) != null) {
                            double dDoubleValue3 = doubleOrNull3.doubleValue();
                            if (5.0d > dDoubleValue3 || dDoubleValue3 > 40.0d) {
                            }
                        }
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                }
            }
            final boolean z4 = z && z2 && z3;
            final StrokeDynamics strokeDynamics = z4 ? StrokeDynamics.INSTANCE.read(MapsKt.toMap(CollectionsKt.zip(StrokeDynamics.INSTANCE.getKeys(), StrokeDynamicsDialog$lambda$31(mutableState))), MapsKt.mapOf(TuplesKt.m451to("strokeDynamics", true))) : null;
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNoteDemo);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            NoteDemoStep noteDemoStep = (NoteDemoStep) objConsume;
            final boolean z5 = (noteDemoStep != null ? noteDemoStep.getScene() : null) == NoteDemoScene.STROKE_DYNAMICS;
            final Function2<Composer, Integer, Unit> function2M8598getLambda$1120099588$app = ComposableSingletons$SpeedSettingsScreenKt.INSTANCE.m8598getLambda$1120099588$app();
            final ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1250006494, true, new Function2() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeedSettingsScreenKt.StrokeDynamicsDialog$lambda$63(z5, strokeDynamics, z4, mutableState, dynamics, state, z3, z, z2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1250990785, "CC(remember):SpeedSettingsScreen.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(state);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SpeedSettingsScreenKt.StrokeDynamicsDialog$lambda$65$lambda$64(state);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final Function0 function0 = (Function0) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-2114013950, true, new Function2() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeedSettingsScreenKt.StrokeDynamicsDialog$lambda$70(z4, state, strokeDynamics, function0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            final ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-2087659144, true, new Function2() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeedSettingsScreenKt.StrokeDynamicsDialog$lambda$71(function0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            final Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "stroke_dynamics_dialog");
            if (z5) {
                composerStartRestartGroup.startReplaceGroup(-125272016);
                ComposerKt.sourceInformation(composerStartRestartGroup, "140@8913L762,140@8869L806");
                NoteDemoControlsKt.NoteDemoDialog(function0, new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-535947339, true, new Function2() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SpeedSettingsScreenKt.StrokeDynamicsDialog$lambda$76(modifierTestTag, function2M8598getLambda$1120099588$app, composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda3, composableLambdaRememberComposableLambda2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL);
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
            } else {
                composerStartRestartGroup.startReplaceGroup(-124472092);
                ComposerKt.sourceInformation(composerStartRestartGroup, "156@9697L114");
                composer2 = composerStartRestartGroup;
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0(function0, composableLambdaRememberComposableLambda2, modifierTestTag, composableLambdaRememberComposableLambda3, null, function2M8598getLambda$1120099588$app, composableLambdaRememberComposableLambda, null, CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0L, 0L, 0.0f, null, composer2, 102436272, 0, 16016);
                composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeedSettingsScreenKt.StrokeDynamicsDialog$lambda$77(state, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ArrayList<String> StrokeDynamicsDialog$lambda$31(MutableState<ArrayList<String>> mutableState) {
        return mutableState.getValue();
    }

    static final Unit StrokeDynamicsDialog$lambda$63(boolean z, StrokeDynamics strokeDynamics, boolean z2, final MutableState mutableState, final StrokeDynamics strokeDynamics2, final WorkbenchState workbenchState, boolean z3, boolean z4, boolean z5, Composer composer, int i) {
        String str;
        String str2;
        int i2;
        String str3;
        int i3;
        String str4;
        String str5;
        int i4;
        String strNumber;
        final MutableState mutableState2 = mutableState;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C99@6152L21,99@6119L1997:SpeedSettingsScreen.kt#o00eoc");
        if (composer2.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1250006494, i, -1, "com.example.xie.workbench.StrokeDynamicsDialog.<anonymous> (SpeedSettingsScreen.kt:98)");
            }
            Modifier.Companion companionM1481heightInVpY3zN4$default = Modifier.INSTANCE;
            if (!z) {
                companionM1481heightInVpY3zN4$default = SizeKt.m1481heightInVpY3zN4$default(companionM1481heightInVpY3zN4$default, 0.0f, C1364Dp.m8149constructorimpl(560.0f), 1, null);
            }
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(companionM1481heightInVpY3zN4$default, ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            String str6 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
            char c = 2;
            String str7 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierVerticalScroll$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            boolean z6 = true;
            String str8 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            String str9 = "C89@4557L9:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1199194438, "C100@6257L22,100@6241L380,110@6857L22,110@6841L1109,122@8051L10,122@7963L143:SpeedSettingsScreen.kt#o00eoc");
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(Modifier.INSTANCE, "笔触预设", composer2, 54);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierNoteDemoTarget);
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
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1119874856, "C:SpeedSettingsScreen.kt#o00eoc");
            composer2.startReplaceGroup(-1698692082);
            ComposerKt.sourceInformation(composer2, "*102@6434L88,102@6577L12,102@6423L166");
            Iterator it = CollectionsKt.listOf((Object[]) new String[]{"轻入轻收", "顿笔收锋", "均匀书写"}).iterator();
            final int i5 = 0;
            while (true) {
                str = "CC(remember):SpeedSettingsScreen.kt#9igjgp";
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final String str10 = (String) next;
                ComposerKt.sourceInformationMarkerStart(composer2, -2129077336, "CC(remember):SpeedSettingsScreen.kt#9igjgp");
                boolean zChanged = composer2.changed(mutableState2) | composer2.changed(strokeDynamics2) | composer2.changed(i5) | composer2.changedInstance(workbenchState);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SpeedSettingsScreenKt.m216xe0f96a22(strokeDynamics2, i5, workbenchState, mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                boolean z7 = z6;
                ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, z7 ? 1 : 0, null), "dynamics_preset_" + i5), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(345850413, z7, new Function3() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return SpeedSettingsScreenKt.m217xf56d8124(str10, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
                composer2 = composer;
                z6 = z7 ? 1 : 0;
                i5 = i6;
                c = c;
                str9 = str9;
                str6 = str6;
                str8 = str8;
                str7 = str7;
            }
            String str11 = str9;
            String str12 = str8;
            String str13 = str7;
            String str14 = str6;
            char c2 = c;
            boolean z8 = z6;
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (strokeDynamics == null) {
                composer2.startReplaceGroup(1199540179);
                composer2.endReplaceGroup();
                str5 = str11;
                str2 = str14;
                str4 = str12;
                str3 = str13;
                i4 = 2093002350;
                i2 = 1341605231;
                i3 = -1159599143;
            } else {
                composer2.startReplaceGroup(1199540180);
                ComposerKt.sourceInformation(composer2, "*106@6680L22,106@6664L150");
                Modifier modifierNoteDemoTarget2 = NoteDemoControlsKt.noteDemoTarget(Modifier.INSTANCE, "笔触预览", composer2, 54);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_6 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                str2 = str14;
                i2 = 1341605231;
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, str2);
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_6, Alignment.INSTANCE.getStart(), composer2, 6);
                str3 = str13;
                i3 = -1159599143;
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str3);
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierNoteDemoTarget2);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                str4 = str12;
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str4);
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
                Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                str5 = str11;
                i4 = 2093002350;
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, str5);
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -635216971, "C107@6777L19:SpeedSettingsScreen.kt#o00eoc");
                DynamicsPreview(strokeDynamics, composer2, 0);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Unit unit = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            Modifier modifierNoteDemoTarget3 = NoteDemoControlsKt.noteDemoTarget(Modifier.INSTANCE, "笔触参数", composer2, 54);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_7 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, i2, str2);
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_7, Alignment.INSTANCE.getStart(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, i3, str3);
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierNoteDemoTarget3);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            byte b = -553112988;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str4);
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor4);
            } else {
                composer2.useNode();
            }
            Composer composerM4636constructorimpl4 = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(composerM4636constructorimpl4, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, i4, str5);
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 368693896, "C118@7604L43,118@7524L123,119@7775L10,119@7664L132,120@7893L43,120@7813L123:SpeedSettingsScreen.kt#o00eoc");
            composer2.startReplaceGroup(-403748361);
            ComposerKt.sourceInformation(composer2, "*112@7047L10,112@7017L52,113@7090L399");
            String[] strArr = new String[3];
            boolean z9 = false;
            strArr[0] = "起笔";
            strArr[z8 ? 1 : 0] = "行笔";
            strArr[c2] = "收笔";
            int i7 = 0;
            for (Object obj : CollectionsKt.listOf((Object[]) strArr)) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final int i9 = i7;
                String str15 = str3;
                String str16 = str;
                LocalizedUiKt.m8673UiTextIbK3jfQ((String) obj, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), false, composer, 0, 0, 196606);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_8 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_8, Alignment.INSTANCE.getTop(), composer, 6);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str15);
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, companion);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                str4 = str4;
                b = -553112988;
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, str4);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor5);
                } else {
                    composer.useNode();
                }
                Composer composerM4636constructorimpl5 = Updater.m4636constructorimpl(composer);
                Updater.m4644setimpl(composerM4636constructorimpl5, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 1927702702, "C114@7259L43,114@7169L133,115@7422L45,115@7327L140:SpeedSettingsScreen.kt#o00eoc");
                String str17 = StrokeDynamicsDialog$lambda$31(mutableState).get(i9);
                Intrinsics.checkNotNullExpressionValue(str17, "get(...)");
                String str18 = str17;
                Modifier modifierTestTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "dynamics_" + i9);
                ComposerKt.sourceInformationMarkerStart(composer, -1046192074, str16);
                boolean zChanged2 = composer.changed(mutableState) | composer.changed(i9);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return SpeedSettingsScreenKt.m218x51b91519(mutableState, i9, (String) obj2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                str = str16;
                DynamicsNumber("深度", str18, "mm", modifierTestTag, z4, (Function1) objRememberedValue2, composer, 390);
                int i10 = i9 + 3;
                String str19 = StrokeDynamicsDialog$lambda$31(mutableState).get(i10);
                Intrinsics.checkNotNullExpressionValue(str19, "get(...)");
                String str20 = str19;
                Modifier modifierTestTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "dynamics_" + i10);
                ComposerKt.sourceInformationMarkerStart(composer, -1046186856, str);
                boolean zChanged3 = composer.changed(mutableState) | composer.changed(i9);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return SpeedSettingsScreenKt.m219x4729d749(mutableState, i9, (String) obj2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer2 = composer;
                DynamicsNumber("速度", str20, "%", modifierTestTag2, z5, (Function1) objRememberedValue3, composer2, 390);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                mutableState2 = mutableState;
                i7 = i8;
                str3 = str15;
                i3 = -1159599143;
                z9 = false;
            }
            final MutableState mutableState3 = mutableState2;
            composer2.endReplaceGroup();
            String str21 = StrokeDynamicsDialog$lambda$31(mutableState3).get(6);
            Intrinsics.checkNotNullExpressionValue(str21, "get(...)");
            String str22 = str21;
            Modifier modifierTestTag3 = TestTagKt.testTag(Modifier.INSTANCE, "dynamics_6");
            ComposerKt.sourceInformationMarkerStart(composer2, -403728660, str);
            boolean zChanged4 = composer2.changed(mutableState3);
            Object objRememberedValue4 = composer2.rememberedValue();
            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SpeedSettingsScreenKt.m220x448b7be6(mutableState3, (String) obj2);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            DynamicsNumber("起笔长度", str22, "%", modifierTestTag3, z3, (Function1) objRememberedValue4, composer2, 3462);
            if (strokeDynamics == null || (strNumber = SpeedPreferences.INSTANCE.number((100.0d - strokeDynamics.getStartLength()) - strokeDynamics.getEndLength())) == null) {
                strNumber = "—";
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("行笔长度 " + strNumber + "%", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, 0, 0, 196606);
            String str23 = StrokeDynamicsDialog$lambda$31(mutableState).get(7);
            Intrinsics.checkNotNullExpressionValue(str23, "get(...)");
            String str24 = str23;
            Modifier modifierTestTag4 = TestTagKt.testTag(Modifier.INSTANCE, "dynamics_7");
            ComposerKt.sourceInformationMarkerStart(composer, -403719412, str);
            boolean zChanged5 = composer.changed(mutableState);
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SpeedSettingsScreenKt.m221xcee0f0c3(mutableState, (String) obj2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            DynamicsNumber("收笔长度", str24, "%", modifierTestTag4, z3, (Function1) objRememberedValue5, composer, 3462);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            String str25 = z2 ? "沿笔画长度平滑变化，粗细仅为示意。" : "深度 3–10；速度 10–100%；长度 5–40%。";
            TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall();
            CloudColors cloudColors = CloudColors.INSTANCE;
            LocalizedUiKt.m8673UiTextIbK3jfQ(str25, null, z2 ? cloudColors.m8559getMuted0d7_KjU() : cloudColors.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bodySmall, false, composer, 0, 0, 196602);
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

    /* JADX INFO: renamed from: StrokeDynamicsDialog$lambda$63$lambda$62$lambda$43$lambda$42$lambda$40$lambda$39 */
    static final Unit m216xe0f96a22(StrokeDynamics strokeDynamics, int i, WorkbenchState workbenchState, MutableState mutableState) {
        mutableState.setValue(new ArrayList(strokeDynamics.preset(i, workbenchState.getSpeedSettings().getMotion().getPenDown()).values().values()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: StrokeDynamicsDialog$lambda$63$lambda$62$lambda$43$lambda$42$lambda$41 */
    static final Unit m217xf56d8124(String str, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C102@6578L10:SpeedSettingsScreen.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(345850413, i, -1, "com.example.xie.workbench.StrokeDynamicsDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SpeedSettingsScreen.kt:102)");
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

    /* JADX INFO: renamed from: StrokeDynamicsDialog$lambda$63$lambda$62$lambda$61$lambda$53$lambda$52$lambda$48$lambda$47 */
    static final Unit m218x51b91519(MutableState mutableState, int i, String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ArrayList arrayList = new ArrayList(StrokeDynamicsDialog$lambda$31(mutableState));
        arrayList.set(i, v);
        mutableState.setValue(arrayList);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: StrokeDynamicsDialog$lambda$63$lambda$62$lambda$61$lambda$53$lambda$52$lambda$51$lambda$50 */
    static final Unit m219x4729d749(MutableState mutableState, int i, String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ArrayList arrayList = new ArrayList(StrokeDynamicsDialog$lambda$31(mutableState));
        arrayList.set(i + 3, v);
        mutableState.setValue(arrayList);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: StrokeDynamicsDialog$lambda$63$lambda$62$lambda$61$lambda$56$lambda$55 */
    static final Unit m220x448b7be6(MutableState mutableState, String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ArrayList arrayList = new ArrayList(StrokeDynamicsDialog$lambda$31(mutableState));
        arrayList.set(6, v);
        mutableState.setValue(arrayList);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: StrokeDynamicsDialog$lambda$63$lambda$62$lambda$61$lambda$60$lambda$59 */
    static final Unit m221xcee0f0c3(MutableState mutableState, String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ArrayList arrayList = new ArrayList(StrokeDynamicsDialog$lambda$31(mutableState));
        arrayList.set(7, v);
        mutableState.setValue(arrayList);
        return Unit.INSTANCE;
    }

    static final Unit StrokeDynamicsDialog$lambda$65$lambda$64(WorkbenchState workbenchState) {
        workbenchState.setSpeedDynamicsOpen(false);
        return Unit.INSTANCE;
    }

    static final Unit StrokeDynamicsDialog$lambda$70$lambda$69$lambda$68(final StrokeDynamics strokeDynamics, Function0 function0, WorkbenchState workbenchState) {
        if (strokeDynamics != null) {
            workbenchState.editSpeedSettings(new Function1() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SpeedSettingsScreenKt.m222x2d32b890(strokeDynamics, (SpeedPreferences) obj);
                }
            });
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: StrokeDynamicsDialog$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66 */
    static final SpeedPreferences m222x2d32b890(StrokeDynamics strokeDynamics, SpeedPreferences it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MotionSettings motion = it.getMotion();
        return SpeedPreferences.copy$default(it, motion.copy((151 & 1) != 0 ? motion.travelFeed : 0.0d, (151 & 2) != 0 ? motion.writeFeed : 0.0d, (151 & 4) != 0 ? motion.zFeed : 0.0d, (151 & 8) != 0 ? motion.penDown : 0.0d, (151 & 16) != 0 ? motion.variationEnabled : false, (151 & 32) != 0 ? motion.startZ : 0.0d, (151 & 64) != 0 ? motion.endZ : 0.0d, (151 & 128) != 0 ? motion.dynamics : strokeDynamics), null, 2, null);
    }

    static final Unit StrokeDynamicsDialog$lambda$70(boolean z, final WorkbenchState workbenchState, final StrokeDynamics strokeDynamics, final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C133@8572L22,127@8246L209,127@8235L375:SpeedSettingsScreen.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2114013950, i, -1, "com.example.xie.workbench.StrokeDynamicsDialog.<anonymous> (SpeedSettingsScreen.kt:127)");
            }
            boolean z2 = z && workbenchState.getCanEditMotionSettings();
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "confirm_stroke_dynamics"), "笔触确定", composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -47874061, "CC(remember):SpeedSettingsScreen.kt#9igjgp");
            boolean zChanged = composer.changed(strokeDynamics) | composer.changedInstance(workbenchState) | composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SpeedSettingsScreenKt.StrokeDynamicsDialog$lambda$70$lambda$69$lambda$68(strokeDynamics, function0, workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, modifierNoteDemoTarget, z2, null, null, null, null, null, null, ComposableSingletons$SpeedSettingsScreenKt.INSTANCE.m8600getLambda$589165979$app(), composer, 805306368, 504);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit StrokeDynamicsDialog$lambda$71(Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C136@8738L22,136@8675L101:SpeedSettingsScreen.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2087659144, i, -1, "com.example.xie.workbench.StrokeDynamicsDialog.<anonymous> (SpeedSettingsScreen.kt:136)");
            }
            ButtonKt.TextButton(function0, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "cancel_stroke_dynamics"), "笔触取消", composer, 54), false, null, null, null, null, null, null, ComposableSingletons$SpeedSettingsScreenKt.INSTANCE.m8599getLambda$562811173$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit StrokeDynamicsDialog$lambda$76$lambda$75(Function2 function2, Function2 function3, Function2 function4, Function2 function5, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C143@9078L573:SpeedSettingsScreen.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1794851386, i, -1, "com.example.xie.workbench.StrokeDynamicsDialog.<anonymous>.<anonymous> (SpeedSettingsScreen.kt:143)");
            }
            Modifier modifierM1447padding3ABfNKs = PaddingKt.m1447padding3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(24.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1447padding3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1614014959, "C144@9214L10,144@9183L63,145@9267L146,148@9434L199:SpeedSettingsScreen.kt#o00eoc");
            TextKt.ProvideTextStyle(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getHeadlineSmall(), function2, composer, 48);
            Modifier modifierWeight = columnScopeInstance.weight(Modifier.INSTANCE, 1.0f, false);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierWeight);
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
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1849631118, "C146@9363L10,146@9332L59:SpeedSettingsScreen.kt#o00eoc");
            TextKt.ProvideTextStyle(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), function3, composer, 48);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalM1318spacedByD5KLDUw = Arrangement.INSTANCE.m1318spacedByD5KLDUw(C1364Dp.m8149constructorimpl(8.0f), Alignment.INSTANCE.getEnd());
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalM1318spacedByD5KLDUw, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composerM4636constructorimpl3 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 257770712, "C149@9556L15,150@9596L15:SpeedSettingsScreen.kt#o00eoc");
            function4.invoke(composer, 6);
            function5.invoke(composer, 6);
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
        }
        return Unit.INSTANCE;
    }

    private static final void DynamicsNumber(final String str, final String str2, final String str3, final Modifier modifier, final boolean z, final Function1<? super String, Unit> function1, Composer composer, final int i) {
        int i2;
        String str4;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(336804054);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DynamicsNumber)N(label,value,unit,modifier,valid,onChange)161@9984L23,161@10038L13,161@10059L12,161@9960L283:SpeedSettingsScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            str4 = str2;
            i2 |= composerStartRestartGroup.changed(str4) ? 32 : 16;
        } else {
            str4 = str2;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changed(str3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 131072 : 65536;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(336804054, i2, -1, "com.example.xie.workbench.DynamicsNumber (SpeedSettingsScreen.kt:160)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null);
            boolean z2 = !z;
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7833getDecimalPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1546153933, "CC(remember):SpeedSettingsScreen.kt#9igjgp");
            boolean z3 = (458752 & i2) == 131072;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SpeedSettingsScreenKt.DynamicsNumber$lambda$79$lambda$78(function1, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            OutlinedTextFieldKt.OutlinedTextField(str4, (Function1<? super String, Unit>) objRememberedValue, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1818111760, true, new Function2() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeedSettingsScreenKt.DynamicsNumber$lambda$80(str, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1674088670, true, new Function2() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeedSettingsScreenKt.DynamicsNumber$lambda$81(str3, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, z2, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer2, ((i2 >> 3) & 14) | 1572864, 12779568, 0, 8214456);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeedSettingsScreenKt.DynamicsNumber$lambda$82(str, str2, str3, modifier, z, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit DynamicsNumber$lambda$79$lambda$78(Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(StringsKt.take(it, 12));
        return Unit.INSTANCE;
    }

    static final Unit DynamicsNumber$lambda$80(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C161@10039L11:SpeedSettingsScreen.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1818111760, i, -1, "com.example.xie.workbench.DynamicsNumber.<anonymous> (SpeedSettingsScreen.kt:161)");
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

    static final Unit DynamicsNumber$lambda$81(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C161@10060L10:SpeedSettingsScreen.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1674088670, i, -1, "com.example.xie.workbench.DynamicsNumber.<anonymous> (SpeedSettingsScreen.kt:161)");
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

    private static final void DynamicsPreview(final StrokeDynamics strokeDynamics, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-883147546);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DynamicsPreview)N(settings)167@10442L10,167@10407L71,168@10557L1155,168@10483L1229:SpeedSettingsScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(strokeDynamics) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-883147546, i2, -1, "com.example.xie.workbench.DynamicsPreview (SpeedSettingsScreen.kt:165)");
            }
            final long jM8550getBlue0d7_KjU = CloudColors.INSTANCE.m8550getBlue0d7_KjU();
            final long jColor = ColorKt.Color(4288241664L);
            final long jM8558getLine0d7_KjU = CloudColors.INSTANCE.m8558getLine0d7_KjU();
            final long jM8557getInk0d7_KjU = CloudColors.INSTANCE.m8557getInk0d7_KjU();
            LocalizedUiKt.m8673UiTextIbK3jfQ("深度 / 速度", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelSmall(), false, composerStartRestartGroup, 390, 0, 196602);
            composer2 = composerStartRestartGroup;
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(130.0f)), "dynamics_preview");
            ComposerKt.sourceInformationMarkerStart(composer2, 1698743977, "CC(remember):SpeedSettingsScreen.kt#9igjgp");
            boolean z = (i2 & 14) == 4;
            Object objRememberedValue = composer2.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SpeedSettingsScreenKt.DynamicsPreview$lambda$84$lambda$83(strokeDynamics, jM8557getInk0d7_KjU, jM8550getBlue0d7_KjU, jColor, jM8558getLine0d7_KjU, (DrawScope) obj);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            CanvasKt.Canvas(modifierTestTag, (Function1) objRememberedValue, composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeedSettingsScreenKt.DynamicsPreview$lambda$85(strokeDynamics, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit DynamicsPreview$lambda$84$lambda$83(StrokeDynamics strokeDynamics, long j, long j2, long j3, long j4, DrawScope drawScope) {
        DrawScope Canvas = drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        Path Path = AndroidPath_androidKt.Path();
        Path Path2 = AndroidPath_androidKt.Path();
        Path Path3 = AndroidPath_androidKt.Path();
        for (int i = 0; i < 121; i++) {
            double d = ((double) i) / 120.0d;
            Pair<Double, Double> pairEvaluate = strokeDynamics.evaluate(d);
            float fIntBitsToFloat = (Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) * i) / 120.0f;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) * (0.66f - (((((float) pairEvaluate.getFirst().doubleValue()) - 3.0f) / 7.0f) * 0.25f));
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) * (0.99f - (((((float) pairEvaluate.getSecond().doubleValue()) - 10.0f) / 90.0f) * 0.25f));
            if (i == 0) {
                Path.moveTo(fIntBitsToFloat, fIntBitsToFloat2);
                Path2.moveTo(fIntBitsToFloat, fIntBitsToFloat3);
                Path3.moveTo(fIntBitsToFloat, DynamicsPreview$lambda$84$lambda$83$y(Canvas, d) - Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl((float) (1.0d + ((pairEvaluate.getFirst().doubleValue() - 3.0d) * 0.7d)))));
            } else {
                Path.lineTo(fIntBitsToFloat, fIntBitsToFloat2);
                Path2.lineTo(fIntBitsToFloat, fIntBitsToFloat3);
                Path3.lineTo(fIntBitsToFloat, DynamicsPreview$lambda$84$lambda$83$y(Canvas, d) - Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl((float) (1.0d + ((pairEvaluate.getFirst().doubleValue() - 3.0d) * 0.7d)))));
            }
        }
        for (int i2 = 120; -1 < i2; i2--) {
            double d2 = ((double) i2) / 120.0d;
            Path3.lineTo((Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) * i2) / 120.0f, DynamicsPreview$lambda$84$lambda$83$y(Canvas, d2) + Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl((float) (1.0d + ((strokeDynamics.evaluate(d2).getFirst().doubleValue() - 3.0d) * 0.7d)))));
        }
        Path3.close();
        DrawScope.m5930drawPathLG529CI$default(Canvas, Path3, j, 0.0f, null, null, 0, 60, null);
        DrawScope.m5930drawPathLG529CI$default(Canvas, Path, j2, 0.0f, new Stroke(Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(2.0f)), 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
        DrawScope.m5930drawPathLG529CI$default(Canvas, Path2, j3, 0.0f, new Stroke(Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(2.0f)), 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
        Iterator it = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(strokeDynamics.getStartLength() / 100.0d), Double.valueOf(1.0d - (strokeDynamics.getEndLength() / 100.0d))}).iterator();
        while (it.hasNext()) {
            float fDoubleValue = (float) ((Number) it.next()).doubleValue();
            DrawScope.m5926drawLineNGM6Ib0$default(Canvas, j4, Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) * fDoubleValue)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & BodyPartID.bodyIdMax)), Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) * fDoubleValue)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)))) & BodyPartID.bodyIdMax)), Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(1.0f)), 0, null, 0.0f, null, 0, 496, null);
            Canvas = drawScope;
        }
        return Unit.INSTANCE;
    }

    private static final float DynamicsPreview$lambda$84$lambda$83$y(DrawScope drawScope, double d) {
        return (Float.intBitsToFloat((int) (drawScope.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) * 0.18f) + (((float) Math.sin(d * 3.141592653589793d * 2.0d)) * drawScope.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(5.0f)));
    }

    static final Unit StrokeDynamicsDialog$lambda$76(Modifier modifier, final Function2 function2, final Function2 function3, final Function2 function4, final Function2 function5, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C142@9022L6,142@9060L605,141@8927L738:SpeedSettingsScreen.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-535947339, i, -1, "com.example.xie.workbench.StrokeDynamicsDialog.<anonymous> (SpeedSettingsScreen.kt:141)");
            }
            SurfaceKt.m3198SurfaceT9BRK9s(SizeKt.fillMaxWidth(SizeKt.m1500widthInVpY3zN4$default(modifier, 0.0f, C1364Dp.m8149constructorimpl(520.0f), 1, null), 0.92f), MaterialTheme.INSTANCE.getShapes(composer, MaterialTheme.$stable).getExtraLarge(), CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1794851386, true, new Function2() { // from class: com.example.xie.workbench.SpeedSettingsScreenKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeedSettingsScreenKt.StrokeDynamicsDialog$lambda$76$lambda$75(function2, function3, function4, function5, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12583302, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
