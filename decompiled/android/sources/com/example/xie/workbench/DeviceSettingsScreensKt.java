package com.example.xie.workbench;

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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.focus.FocusManager;
import androidx.compose.p000ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p000ui.graphics.GraphicsLayerScope;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.ImeAction;
import androidx.compose.p000ui.text.input.KeyboardType;
import androidx.compose.p000ui.text.input.PlatformImeOptions;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.text.intl.LocaleList;
import androidx.compose.p000ui.text.style.TextAlign;
import androidx.compose.p000ui.text.style.TextOverflow;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.profileinstaller.ProfileVerifier;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.fonts.FontManagerScreenKt;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiRuntime;
import com.example.xie.workbench.machine.CoordinateConfig;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.MotionController;
import com.example.xie.workbench.machine.MotionUiKt;
import com.example.xie.workbench.writing.CharacterMeasure;
import com.example.xie.workbench.writing.CursiveLanguage;
import com.example.xie.workbench.writing.CursiveSettingsKt;
import com.example.xie.workbench.writing.FontDeformationParameter;
import com.example.xie.workbench.writing.TextGlyphPathMode;
import com.example.xie.workbench.writing.WritingEffects;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.PDLayoutAttributeObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: DeviceSettingsScreens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0015\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0006\u001a\f\u0010\b\u001a\u00020\u0003*\u00020\u0005H\u0000\u001a\u0015\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0006\u001a\f\u0010\u000b\u001a\u00020\u0003*\u00020\u0005H\u0000\u001a\f\u0010\f\u001a\u00020\u0003*\u00020\u0005H\u0000\u001a\u0015\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010\u0012\u001a\u001d\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010\u0016\u001a\f\u0010\u0017\u001a\u00020\u0003*\u00020\u0005H\u0000\u001aC\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00012\b\b\u0002\u0010\u001b\u001a\u00020\u00012\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0002\u0010\u001f\u001a%\u0010 \u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\"H\u0007¢\u0006\u0002\u0010#\u001a%\u0010$\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\"H\u0001¢\u0006\u0002\u0010#\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006%²\u0006\f\u0010&\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\f\u0010'\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002"}, m444d2 = {"ReturnLiftLabel", "", "DeviceSettingsScreen", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "SoftwareSettings", "showSoftwareSettingsHelp", "ReturnLiftSetting", "ModeSettings", "showModeSettingsHelp", "showCoordinateSettingsHelp", "CoordinateSettings", "CharacterSettings", "BaselineSample", "baseline", "", "(ILandroidx/compose/runtime/Composer;I)V", "CharacterMeasureInput", "field", "Lcom/example/xie/workbench/writing/CharacterMeasure;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/writing/CharacterMeasure;Landroidx/compose/runtime/Composer;I)V", "showCharacterSettingsHelp", "StateToggle", "key", MessageBundle.TITLE_ENTRY, "subtitle", "compact", "", "enabled", "(Lcom/example/xie/workbench/WorkbenchState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLandroidx/compose/runtime/Composer;II)V", "FontsScreen", "onImportFont", "Lkotlin/Function0;", "(Lcom/example/xie/workbench/WorkbenchState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "FontLibraryScreen", "app", "pathError", "previewName"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class DeviceSettingsScreensKt {
    public static final String ReturnLiftLabel = "写完抬笔回起点（mm）";

    /* JADX INFO: compiled from: DeviceSettingsScreens.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Route.values().length];
            try {
                iArr[Route.SPEED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Route.CHARACTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Route.COORDINATES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Route.SOFTWARE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit BaselineSample$lambda$126(int i, int i2, Composer composer, int i3) {
        BaselineSample(i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    static final Unit CharacterMeasureInput$lambda$134(WorkbenchState workbenchState, CharacterMeasure characterMeasure, int i, Composer composer, int i2) {
        CharacterMeasureInput(workbenchState, characterMeasure, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit CharacterSettings$lambda$122(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        CharacterSettings(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit CoordinateSettings$lambda$72(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        CoordinateSettings(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit DeviceSettingsScreen$lambda$11(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        DeviceSettingsScreen(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FontLibraryScreen$lambda$174(WorkbenchState workbenchState, Function0 function0, int i, int i2, Composer composer, int i3) {
        FontLibraryScreen(workbenchState, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit FontsScreen$lambda$140(WorkbenchState workbenchState, Function0 function0, int i, int i2, Composer composer, int i3) {
        FontsScreen(workbenchState, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit ModeSettings$lambda$54(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        ModeSettings(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ReturnLiftSetting$lambda$32$lambda$27(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        ReturnLiftSetting(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ReturnLiftSetting$lambda$33(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        ReturnLiftSetting(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SoftwareSettings$lambda$24(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        SoftwareSettings(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit StateToggle$lambda$137(WorkbenchState workbenchState, String str, String str2, String str3, boolean z, boolean z2, int i, int i2, Composer composer, int i3) {
        StateToggle(workbenchState, str, str2, str3, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void DeviceSettingsScreen(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final WorkbenchState workbenchState;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(728266005);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DeviceSettingsScreen)N(state)30@1233L7,31@1262L42,32@1309L1969:DeviceSettingsScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            workbenchState = state;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(728266005, i2, -1, "com.example.xie.workbench.DeviceSettingsScreen (DeviceSettingsScreens.kt:25)");
            }
            boolean z = state.getRoute() == Route.SPEED;
            final boolean z2 = state.getRoute() == Route.CHARACTER;
            final boolean z3 = state.getRoute() == Route.COORDINATES;
            boolean z4 = state.getRoute() == Route.SOFTWARE;
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final FocusManager focusManager = (FocusManager) objConsume;
            Route route = state.getRoute();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -216028161, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(route.ordinal());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new SaveFeedbackState();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final SaveFeedbackState saveFeedbackState = (SaveFeedbackState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1319608735, "C33@1417L236,33@1349L304,36@1690L1582,36@1662L1610:DeviceSettingsScreens.kt#o00eoc");
            composer2 = composerStartRestartGroup;
            ComponentsKt.m8571ScrollPageuFdPcIQ(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), C1364Dp.m8149constructorimpl(z ? 12.0f : 8.0f), ComposableLambdaKt.rememberComposableLambda(320187300, true, new Function3() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return DeviceSettingsScreensKt.DeviceSettingsScreen$lambda$10$lambda$1(state, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, KyberEngine.KyberPolyBytes, 0);
            final boolean z5 = z;
            final boolean z6 = z4;
            workbenchState = state;
            SaveFeedbackKt.SaveActionArea(saveFeedbackState, null, ComposableLambdaKt.rememberComposableLambda(2124998768, true, new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceSettingsScreensKt.DeviceSettingsScreen$lambda$10$lambda$9(z2, z3, z6, z5, focusManager, state, saveFeedbackState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer2, 54), composer2, KyberEngine.KyberPolyBytes, 2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (z5 && workbenchState.getSpeedDynamicsOpen()) {
                composer2.startReplaceGroup(-215962288);
                ComposerKt.sourceInformation(composer2, "52@3321L27");
                SpeedSettingsScreenKt.StrokeDynamicsDialog(workbenchState, composer2, i2 & 14);
            } else {
                composer2.startReplaceGroup(1891807405);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceSettingsScreensKt.DeviceSettingsScreen$lambda$11(workbenchState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit DeviceSettingsScreen$lambda$10$lambda$1(WorkbenchState workbenchState, ColumnScope ScrollPage, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer, "C:DeviceSettingsScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(320187300, i, -1, "com.example.xie.workbench.DeviceSettingsScreen.<anonymous>.<anonymous> (DeviceSettingsScreens.kt:34)");
            }
            int i2 = WhenMappings.$EnumSwitchMapping$0[workbenchState.getRoute().ordinal()];
            if (i2 == 1) {
                composer.startReplaceGroup(-1537648545);
                ComposerKt.sourceInformation(composer, "34@1462L27");
                SpeedSettingsScreenKt.SpeedSettingsContent(workbenchState, composer, 0);
            } else if (i2 == 2) {
                composer.startReplaceGroup(-1537647108);
                ComposerKt.sourceInformation(composer, "34@1507L24");
                CharacterSettings(workbenchState, composer, 0);
            } else if (i2 == 3) {
                composer.startReplaceGroup(-1537645699);
                ComposerKt.sourceInformation(composer, "34@1551L25");
                CoordinateSettings(workbenchState, composer, 0);
            } else if (i2 != 4) {
                composer.startReplaceGroup(-1537643401);
                ComposerKt.sourceInformation(composer, "34@1623L19");
                ModeSettings(workbenchState, composer, 0);
            } else {
                composer.startReplaceGroup(-1537644357);
                ComposerKt.sourceInformation(composer, "34@1593L23");
                SoftwareSettings(workbenchState, composer, 0);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit DeviceSettingsScreen$lambda$10$lambda$9(final boolean z, final boolean z2, final boolean z3, final boolean z4, final FocusManager focusManager, final WorkbenchState workbenchState, final SaveFeedbackState saveFeedbackState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C36@1718L1553,36@1691L1580:DeviceSettingsScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2124998768, i, -1, "com.example.xie.workbench.DeviceSettingsScreen.<anonymous>.<anonymous> (DeviceSettingsScreens.kt:36)");
            }
            SurfaceKt.m3198SurfaceT9BRK9s(null, null, CloudColors.INSTANCE.m8549getBackground0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-813424779, true, new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceSettingsScreensKt.DeviceSettingsScreen$lambda$10$lambda$9$lambda$8(z, z2, z3, z4, focusManager, workbenchState, saveFeedbackState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12583296, 123);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit DeviceSettingsScreen$lambda$10$lambda$9$lambda$8(final boolean z, final boolean z2, final boolean z3, final boolean z4, final FocusManager focusManager, final WorkbenchState workbenchState, final SaveFeedbackState saveFeedbackState, Composer composer, int i) {
        String str;
        String str2;
        boolean returnLiftInputValid;
        ComposerKt.sourceInformation(composer, "C37@1732L1529:DeviceSettingsScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-813424779, i, -1, "com.example.xie.workbench.DeviceSettingsScreen.<anonymous>.<anonymous>.<anonymous> (DeviceSettingsScreens.kt:37)");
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
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -715009403, "C38@1756L13,39@1786L1461:DeviceSettingsScreens.kt#o00eoc");
            ComponentsKt.FineDivider(composer, 0);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            if (z) {
                str = "character_settings_footer";
            } else if (z2) {
                str = "coordinate_settings_footer";
            } else {
                str = z3 ? "software_settings_footer" : "device_settings_footer";
            }
            Modifier modifierM1448paddingVpY3zN4 = PaddingKt.m1448paddingVpY3zN4(TestTagKt.testTag(modifierFillMaxWidth$default, str), C1364Dp.m8149constructorimpl(18.0f), C1364Dp.m8149constructorimpl(12.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM1448paddingVpY3zN4);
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
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1963836826, "C40@2396L326,40@2147L575,44@3055L174,44@2743L486:DeviceSettingsScreens.kt#o00eoc");
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            if (z4) {
                str2 = "cancel_speed_settings";
            } else if (z) {
                str2 = "cancel_character_settings";
            } else if (z2) {
                str2 = "cancel_coordinate_settings";
            } else {
                str2 = z3 ? "cancel_software_settings" : "cancel_mode_settings";
            }
            Modifier modifierTestTag = TestTagKt.testTag(modifierWeight$default, str2);
            ComposerKt.sourceInformationMarkerStart(composer, -2014853195, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChanged = composer.changed(z) | composer.changedInstance(focusManager) | composer.changed(z4) | composer.changedInstance(workbenchState) | composer.changed(z2) | composer.changed(z3);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceSettingsScreensKt.m103x796f2ba(z, focusManager, z4, workbenchState, z2, z3);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("取消", modifierTestTag, false, false, (Function0) objRememberedValue, composer, 6, 12);
            Modifier modifierTestTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "save_settings");
            if (z4) {
                returnLiftInputValid = workbenchState.getCanEditMotionSettings();
            } else if (z) {
                returnLiftInputValid = workbenchState.getCanEditCharacterSettings() && workbenchState.getCharacterMeasureInputsValid$app();
            } else if (z2) {
                returnLiftInputValid = workbenchState.getCanEditCoordinates();
            } else {
                returnLiftInputValid = z3 ? workbenchState.getReturnLiftInputValid() : workbenchState.getCanEditModeSettings();
            }
            ComposerKt.sourceInformationMarkerStart(composer, -2014832259, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChanged2 = composer.changed(z) | composer.changedInstance(focusManager) | composer.changedInstance(workbenchState) | composer.changed(saveFeedbackState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceSettingsScreensKt.m104xf029d4fa(z, focusManager, workbenchState, saveFeedbackState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("保存", modifierTestTag2, returnLiftInputValid, null, (Function0) objRememberedValue2, composer, 6, 8);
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

    /* JADX INFO: renamed from: DeviceSettingsScreen$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2 */
    static final Unit m103x796f2ba(boolean z, FocusManager focusManager, boolean z2, WorkbenchState workbenchState, boolean z3, boolean z4) {
        if (z) {
            FocusManager.clearFocus$default(focusManager, false, 1, null);
        }
        if (z2) {
            workbenchState.cancelSpeedSettings();
        } else if (z) {
            workbenchState.cancelCharacterSettings();
        } else if (z3) {
            workbenchState.cancelCoordinateSettings();
        } else if (z4) {
            workbenchState.cancelSoftwareSettings();
        } else {
            workbenchState.cancelModeSettings();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: DeviceSettingsScreen$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4 */
    static final Unit m104xf029d4fa(boolean z, FocusManager focusManager, WorkbenchState workbenchState, SaveFeedbackState saveFeedbackState) {
        if (z) {
            FocusManager.clearFocus$default(focusManager, false, 1, null);
        }
        workbenchState.saveSettings(workbenchState.settingsSaveResult$app(saveFeedbackState.begin()));
        return Unit.INSTANCE;
    }

    private static final void SoftwareSettings(final WorkbenchState workbenchState, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(795047578);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SoftwareSettings)N(state)58@3495L10,58@3462L68,59@3578L635,59@3535L678,72@4261L40,72@4218L83:DeviceSettingsScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(795047578, i2, -1, "com.example.xie.workbench.SoftwareSettings (DeviceSettingsScreens.kt:56)");
            }
            final SoftwarePreferences softwareSettings = workbenchState.getSoftwareSettings();
            LocalizedUiKt.m8673UiTextIbK3jfQ("保存后生效", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composerStartRestartGroup, 390, 0, 196602);
            composerStartRestartGroup = composerStartRestartGroup;
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, C1364Dp.m8149constructorimpl(4.0f), C1364Dp.m8149constructorimpl(12.0f), ComposableLambdaKt.rememberComposableLambda(1791021492, true, new Function3() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda62
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return DeviceSettingsScreensKt.SoftwareSettings$lambda$22(softwareSettings, workbenchState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 28032, 3);
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, C1364Dp.m8149constructorimpl(4.0f), C1364Dp.m8149constructorimpl(12.0f), ComposableLambdaKt.rememberComposableLambda(-1588258275, true, new Function3() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda63
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return DeviceSettingsScreensKt.SoftwareSettings$lambda$23(workbenchState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 28032, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda64
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceSettingsScreensKt.SoftwareSettings$lambda$24(workbenchState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit SoftwareSettings$lambda$22(SoftwarePreferences softwarePreferences, final WorkbenchState workbenchState, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C60@3588L20,61@3677L50,61@3617L110,62@3736L13,63@3816L49,63@3758L107,64@3874L13,65@3896L311:DeviceSettingsScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1791021492, i, -1, "com.example.xie.workbench.SoftwareSettings.<anonymous> (DeviceSettingsScreens.kt:60)");
            }
            ComponentsKt.SectionTitle("完成反馈", null, composer, 6, 2);
            boolean prompt = softwarePreferences.getPrompt();
            ComposerKt.sourceInformationMarkerStart(composer, -1110228666, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda69
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.SoftwareSettings$lambda$22$lambda$14$lambda$13(workbenchState, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.ToggleSetting("写完弹出提示", null, prompt, false, true, false, (Function1) objRememberedValue, composer, 24582, 42);
            ComponentsKt.FineDivider(composer, 0);
            boolean sound = softwarePreferences.getSound();
            ComposerKt.sourceInformationMarkerStart(composer, -1110224219, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(workbenchState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda70
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.SoftwareSettings$lambda$22$lambda$17$lambda$16(workbenchState, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.ToggleSetting("写完提示音", null, sound, false, true, false, (Function1) objRememberedValue2, composer, 24582, 42);
            ComponentsKt.FineDivider(composer, 0);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -916087289, "C66@4022L120,66@3939L203,69@4155L42:DeviceSettingsScreens.kt#o00eoc");
            boolean z = (workbenchState.getHasSvip() && softwarePreferences.getReturnHome()) ? false : true;
            ComposerKt.sourceInformationMarkerStart(composer, -1137927342, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(workbenchState);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda71
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.SoftwareSettings$lambda$22$lambda$21$lambda$20$lambda$19(workbenchState, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.ToggleSetting("写完不自动回起点", null, z, false, true, false, (Function1) objRememberedValue3, composer, 24582, 42);
            ComponentsKt.SvipMark(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), composer, 0, 0);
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

    static final Unit SoftwareSettings$lambda$22$lambda$14$lambda$13(WorkbenchState workbenchState, final boolean z) {
        workbenchState.editSoftwareSettings(new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceSettingsScreensKt.SoftwareSettings$lambda$22$lambda$14$lambda$13$lambda$12(z, (SoftwarePreferences) obj);
            }
        });
        return Unit.INSTANCE;
    }

    static final SoftwarePreferences SoftwareSettings$lambda$22$lambda$14$lambda$13$lambda$12(boolean z, SoftwarePreferences it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return SoftwarePreferences.copy$default(it, z, false, false, null, 14, null);
    }

    static final Unit SoftwareSettings$lambda$22$lambda$17$lambda$16(WorkbenchState workbenchState, final boolean z) {
        workbenchState.editSoftwareSettings(new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda72
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceSettingsScreensKt.SoftwareSettings$lambda$22$lambda$17$lambda$16$lambda$15(z, (SoftwarePreferences) obj);
            }
        });
        return Unit.INSTANCE;
    }

    static final SoftwarePreferences SoftwareSettings$lambda$22$lambda$17$lambda$16$lambda$15(boolean z, SoftwarePreferences it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return SoftwarePreferences.copy$default(it, false, z, false, null, 13, null);
    }

    static final Unit SoftwareSettings$lambda$22$lambda$21$lambda$20$lambda$19(WorkbenchState workbenchState, final boolean z) {
        if (workbenchState.requireSvip$app()) {
            workbenchState.editSoftwareSettings(new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda82
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeviceSettingsScreensKt.m107x1ad0ad93(z, (SoftwarePreferences) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: SoftwareSettings$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18 */
    static final SoftwarePreferences m107x1ad0ad93(boolean z, SoftwarePreferences it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return SoftwarePreferences.copy$default(it, false, false, !z, null, 11, null);
    }

    static final Unit SoftwareSettings$lambda$23(WorkbenchState workbenchState, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C73@4271L24:DeviceSettingsScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1588258275, i, -1, "com.example.xie.workbench.SoftwareSettings.<anonymous> (DeviceSettingsScreens.kt:73)");
            }
            ReturnLiftSetting(workbenchState, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void showSoftwareSettingsHelp(WorkbenchState workbenchState) {
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        workbenchState.showInfo("软件设置说明", "写完后可弹出提示、播放提示音。\n开启“不自动回起点”：停止或写完后停在原处。\n关闭时正常抬笔回起点，0 表示不额外抬高。\n回程额外抬笔可选 0–3 mm。\n保存生效，取消放弃修改。");
    }

    private static final void ReturnLiftSetting(final WorkbenchState workbenchState, Composer composer, final int i) {
        int i2;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        String liftText;
        Composer composerStartRestartGroup = composer.startRestartGroup(136996745);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ReturnLiftSetting)N(state)82@4601L31,82@4588L732:DeviceSettingsScreens.kt#o00eoc");
        int currentMarker = composerStartRestartGroup.getCurrentMarker();
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(136996745, i2, -1, "com.example.xie.workbench.ReturnLiftSetting (DeviceSettingsScreens.kt:80)");
            }
            SoftwarePreferences softwareSettings = workbenchState.getSoftwareSettings();
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(Modifier.INSTANCE, ReturnLiftLabel, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(659164662);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C87@4802L42,90@5231L83,88@4853L461:DeviceSettingsScreens.kt#o00eoc");
            if (workbenchState.getHasSvip()) {
                composerStartRestartGroup.startReplaceGroup(654536051);
                composerStartRestartGroup.endReplaceGroup();
                ComponentsKt.SvipMark(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), composerStartRestartGroup, 0, 0);
                Double lift = softwareSettings.getLift();
                if (lift == null || (liftText = EditorScreensKt.measureLabel((float) lift.doubleValue())) == null) {
                    liftText = softwareSettings.getLiftText();
                }
                List listListOf = CollectionsKt.listOf((Object[]) new String[]{PDLayoutAttributeObject.GLYPH_ORIENTATION_VERTICAL_ZERO_DEGREES, "0.5", "1", "1.5", ExifInterface.GPS_MEASUREMENT_2D, "2.5", ExifInterface.GPS_MEASUREMENT_3D});
                int iM8028getEnde0LSkKk = TextAlign.INSTANCE.m8028getEnde0LSkKk();
                float fM8149constructorimpl = C1364Dp.m8149constructorimpl(112.0f);
                boolean returnHome = softwareSettings.getReturnHome();
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "return_lift_height");
                C1364Dp c1364DpM8147boximpl = C1364Dp.m8147boximpl(fM8149constructorimpl);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 991112898, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(workbenchState);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda59
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeviceSettingsScreensKt.ReturnLiftSetting$lambda$32$lambda$31$lambda$30(workbenchState, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                ComponentsKt.m8573ValuePickernXUVpJQ(ReturnLiftLabel, liftText, listListOf, null, returnHome, modifierTestTag, true, false, null, iM8028getEnde0LSkKk, c1364DpM8147boximpl, true, (Function1) objRememberedValue, composer2, 14352774, 54, 264);
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.startReplaceGroup(659166769);
                ComposerKt.sourceInformation(composerStartRestartGroup, "84@4743L21,84@4677L87");
                Glyph glyph = Glyph.SETTINGS;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 991097220, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(workbenchState);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda57
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DeviceSettingsScreensKt.ReturnLiftSetting$lambda$32$lambda$26$lambda$25(workbenchState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComponentsKt.SettingLink(glyph, ReturnLiftLabel, null, null, true, true, (Function0) objRememberedValue2, composerStartRestartGroup, 221238, 12);
                composerStartRestartGroup.endToMarker(currentMarker);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda58
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DeviceSettingsScreensKt.ReturnLiftSetting$lambda$32$lambda$27(workbenchState, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            }
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        composer2 = composerStartRestartGroup;
        composer2.skipToGroupEnd();
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda60
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceSettingsScreensKt.ReturnLiftSetting$lambda$33(workbenchState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    static final Unit ReturnLiftSetting$lambda$32$lambda$26$lambda$25(WorkbenchState workbenchState) {
        workbenchState.requireSvip$app();
        return Unit.INSTANCE;
    }

    static final Unit ReturnLiftSetting$lambda$32$lambda$31$lambda$30(WorkbenchState workbenchState, final String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        workbenchState.editSoftwareSettings(new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda55
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceSettingsScreensKt.ReturnLiftSetting$lambda$32$lambda$31$lambda$30$lambda$29(value, (SoftwarePreferences) obj);
            }
        });
        return Unit.INSTANCE;
    }

    static final SoftwarePreferences ReturnLiftSetting$lambda$32$lambda$31$lambda$30$lambda$29(String str, SoftwarePreferences it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return SoftwarePreferences.copy$default(it, false, false, false, str, 7, null);
    }

    private static final void ModeSettings(final WorkbenchState workbenchState, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-196951658);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ModeSettings)N(state)100@5502L10,100@5469L68,102@5630L299,102@5592L337,107@5972L678,107@5934L716,116@6757L36,116@6655L138:DeviceSettingsScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-196951658, i2, -1, "com.example.xie.workbench.ModeSettings (DeviceSettingsScreens.kt:97)");
            }
            final ModePreferences modeSettings = workbenchState.getModeSettings();
            final boolean canEditModeSettings = workbenchState.getCanEditModeSettings();
            LocalizedUiKt.m8673UiTextIbK3jfQ("保存后生效", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composerStartRestartGroup, 390, 0, 196602);
            if (canEditModeSettings) {
                composerStartRestartGroup.startReplaceGroup(-466799540);
            } else {
                composerStartRestartGroup.startReplaceGroup(-291974890);
                ComposerKt.sourceInformation(composerStartRestartGroup, "101@5555L32");
                ComponentsKt.Notice("请先结束任务并抬笔", null, true, composerStartRestartGroup, 390, 2);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, C1364Dp.m8149constructorimpl(4.0f), C1364Dp.m8149constructorimpl(12.0f), ComposableLambdaKt.rememberComposableLambda(-1402095184, true, new Function3() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda40
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return DeviceSettingsScreensKt.ModeSettings$lambda$37(modeSettings, canEditModeSettings, workbenchState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 28032, 3);
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, C1364Dp.m8149constructorimpl(4.0f), C1364Dp.m8149constructorimpl(12.0f), ComposableLambdaKt.rememberComposableLambda(-2109694311, true, new Function3() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda41
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return DeviceSettingsScreensKt.ModeSettings$lambda$48(modeSettings, canEditModeSettings, workbenchState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 28032, 3);
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "mode_boundary_preview");
            boolean canPreviewModeBoundary = workbenchState.getCanPreviewModeBoundary();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -291936422, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(workbenchState);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceSettingsScreensKt.ModeSettings$lambda$50$lambda$49(workbenchState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComponentsKt.SecondaryButton("边界预览", modifierTestTag, false, canPreviewModeBoundary, (Function0) objRememberedValue, composerStartRestartGroup, 54, 4);
            composerStartRestartGroup = composerStartRestartGroup;
            MachineConnectionState machine = workbenchState.getMachine();
            if (machine == null) {
                composerStartRestartGroup.startReplaceGroup(-460034659);
            } else {
                composerStartRestartGroup.startReplaceGroup(-460034658);
                ComposerKt.sourceInformation(composerStartRestartGroup, "");
                String modeMessage = machine.getModeMessage();
                if (modeMessage == null) {
                    composerStartRestartGroup.startReplaceGroup(-2109479073);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2109479072);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*118@6860L36");
                    ComponentsKt.Notice(modeMessage, null, machine.getModeError(), composerStartRestartGroup, 0, 2);
                }
                composerStartRestartGroup.endReplaceGroup();
                MotionController motion = machine.getMotion();
                if (motion == null) {
                    composerStartRestartGroup.startReplaceGroup(-2109413043);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2109413042);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*119@6960L20");
                    MotionUiKt.MotionStatusCard(motion, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit = Unit.INSTANCE;
                }
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda43
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceSettingsScreensKt.ModeSettings$lambda$54(workbenchState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit ModeSettings$lambda$37(ModePreferences modePreferences, boolean z, final WorkbenchState workbenchState, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C103@5640L20,104@5751L57,104@5669L139,105@5902L10,105@5817L106:DeviceSettingsScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1402095184, i, -1, "com.example.xie.workbench.ModeSettings.<anonymous> (DeviceSettingsScreens.kt:103)");
            }
            ComponentsKt.SectionTitle("工作模式", null, composer, 6, 2);
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{"书写模式", "激光模式"});
            boolean laser = modePreferences.getLaser();
            ComposerKt.sourceInformationMarkerStart(composer, 1206263049, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda77
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.ModeSettings$lambda$37$lambda$36$lambda$35(workbenchState, ((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SegmentBar(listListOf, laser ? 1 : 0, z, (Function1) objRememberedValue, composer, 6, 0);
            LocalizedUiKt.m8673UiTextIbK3jfQ(modePreferences.getLaser() ? "激光加工不移动 Z 轴" : "边界预览全程抬笔", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit ModeSettings$lambda$37$lambda$36$lambda$35(WorkbenchState workbenchState, final int i) {
        workbenchState.editModeSettings(new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda81
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceSettingsScreensKt.ModeSettings$lambda$37$lambda$36$lambda$35$lambda$34(i, (ModePreferences) obj);
            }
        });
        return Unit.INSTANCE;
    }

    static final ModePreferences ModeSettings$lambda$37$lambda$36$lambda$35$lambda$34(int i, ModePreferences it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ModePreferences.copy$default(it, i == 1, 0, 0, 6, null);
    }

    static final Unit ModeSettings$lambda$48(ModePreferences modePreferences, boolean z, final WorkbenchState workbenchState, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C108@5982L20,109@6024L22,109@6011L312,112@6345L24,112@6332L312:DeviceSettingsScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2109694311, i, -1, "com.example.xie.workbench.ModeSettings.<anonymous> (DeviceSettingsScreens.kt:108)");
            }
            ComponentsKt.SectionTitle("激光参数", null, composer, 6, 2);
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(Modifier.INSTANCE, "雕刻功率", composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1786195799, "C110@6251L62,110@6062L251:DeviceSettingsScreens.kt#o00eoc");
            String strValueOf = String.valueOf(modePreferences.getEngravingPower());
            List<Integer> engravingOptions = ModePreferences.INSTANCE.getEngravingOptions();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(engravingOptions, 10));
            Iterator<T> it = engravingOptions.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).intValue()));
            }
            ArrayList arrayList2 = arrayList;
            boolean z2 = z && modePreferences.getLaser();
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "mode_engraving_power");
            ComposerKt.sourceInformationMarkerStart(composer, 1466407293, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.ModeSettings$lambda$48$lambda$42$lambda$41$lambda$40(workbenchState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.m8573ValuePickernXUVpJQ("雕刻功率", strValueOf, arrayList2, null, z2, modifierTestTag, false, false, null, 0, null, false, (Function1) objRememberedValue, composer, 196614, 0, 4040);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierNoteDemoTarget2 = NoteDemoControlsKt.noteDemoTarget(Modifier.INSTANCE, "边界预览功率", composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierNoteDemoTarget2);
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
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1564786220, "C113@6573L61,113@6385L249:DeviceSettingsScreens.kt#o00eoc");
            String strValueOf2 = String.valueOf(modePreferences.getBoundaryPower());
            List<Integer> boundaryOptions = ModePreferences.INSTANCE.getBoundaryOptions();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(boundaryOptions, 10));
            Iterator<T> it2 = boundaryOptions.iterator();
            while (it2.hasNext()) {
                arrayList3.add(String.valueOf(((Number) it2.next()).intValue()));
            }
            ArrayList arrayList4 = arrayList3;
            boolean z3 = z && modePreferences.getLaser();
            Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "mode_boundary_power");
            ComposerKt.sourceInformationMarkerStart(composer, 2027738835, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(workbenchState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.ModeSettings$lambda$48$lambda$47$lambda$46$lambda$45(workbenchState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.m8573ValuePickernXUVpJQ("边界预览功率", strValueOf2, arrayList4, null, z3, modifierTestTag2, false, false, null, 0, null, false, (Function1) objRememberedValue2, composer, 196614, 0, 4040);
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

    static final Unit ModeSettings$lambda$48$lambda$42$lambda$41$lambda$40(WorkbenchState workbenchState, final String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        workbenchState.editModeSettings(new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda61
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceSettingsScreensKt.ModeSettings$lambda$48$lambda$42$lambda$41$lambda$40$lambda$39(v, (ModePreferences) obj);
            }
        });
        return Unit.INSTANCE;
    }

    static final ModePreferences ModeSettings$lambda$48$lambda$42$lambda$41$lambda$40$lambda$39(String str, ModePreferences it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ModePreferences.copy$default(it, false, Integer.parseInt(str), 0, 5, null);
    }

    static final Unit ModeSettings$lambda$48$lambda$47$lambda$46$lambda$45(WorkbenchState workbenchState, final String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        workbenchState.editModeSettings(new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceSettingsScreensKt.ModeSettings$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44(v, (ModePreferences) obj);
            }
        });
        return Unit.INSTANCE;
    }

    static final ModePreferences ModeSettings$lambda$48$lambda$47$lambda$46$lambda$45$lambda$44(String str, ModePreferences it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ModePreferences.copy$default(it, false, 0, Integer.parseInt(str), 3, null);
    }

    static final Unit ModeSettings$lambda$50$lambda$49(WorkbenchState workbenchState) {
        workbenchState.prepareModeBoundaryPreview();
        return Unit.INSTANCE;
    }

    public static final void showModeSettingsHelp(WorkbenchState workbenchState) {
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        workbenchState.showInfo("模式设置说明", "书写用笔，激光按所选功率加工。\n边界预览沿内容外框一圈后回起点。\n切换模式需先保存，书写预览全程抬笔。\n激光预览使用当前所选边界功率。");
    }

    public static final void showCoordinateSettingsHelp(WorkbenchState workbenchState) {
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        workbenchState.showInfo("坐标系说明", "反转改变对应轴方向，对调互换横纵运动。\n起点应与机器所在的纸张角一致。\n保存生效，取消放弃修改。");
    }

    private static final void CoordinateSettings(final WorkbenchState workbenchState, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composer3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1341297685);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CoordinateSettings)N(state)132@7541L10,132@7468L108,133@7619L455,133@7581L493,140@8117L301,140@8079L339,148@8423L370:DeviceSettingsScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1341297685, i2, -1, "com.example.xie.workbench.CoordinateSettings (DeviceSettingsScreens.kt:128)");
            }
            final CoordinateConfig coordinateSettings = workbenchState.getCoordinateSettings();
            final boolean canEditCoordinates = workbenchState.getCanEditCoordinates();
            if (canEditCoordinates) {
                composer3 = composerStartRestartGroup;
                composer3.startReplaceGroup(1769181271);
            } else {
                composerStartRestartGroup.startReplaceGroup(-496881109);
                ComposerKt.sourceInformation(composerStartRestartGroup, "131@7431L32");
                composer3 = composerStartRestartGroup;
                ComponentsKt.Notice("任务中，暂不可修改", null, true, composer3, 390, 2);
            }
            composer3.endReplaceGroup();
            Composer composer4 = composer3;
            LocalizedUiKt.m8673UiTextIbK3jfQ(workbenchState.getCoordinatesChanged() ? "保存后可测试" : "保存后生效", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), false, composer4, KyberEngine.KyberPolyBytes, 0, 196602);
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, C1364Dp.m8149constructorimpl(4.0f), C1364Dp.m8149constructorimpl(12.0f), ComposableLambdaKt.rememberComposableLambda(-1988073339, true, new Function3() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return DeviceSettingsScreensKt.CoordinateSettings$lambda$61(coordinateSettings, canEditCoordinates, workbenchState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer4, 54), composer4, 28032, 3);
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, C1364Dp.m8149constructorimpl(4.0f), C1364Dp.m8149constructorimpl(12.0f), ComposableLambdaKt.rememberComposableLambda(1814313646, true, new Function3() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return DeviceSettingsScreensKt.CoordinateSettings$lambda$65(coordinateSettings, canEditCoordinates, workbenchState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer4, 54), composer4, 28032, 3);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer4, 6);
            ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
            CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer4.startReusableNode();
            if (composer4.getInserting()) {
                composer4.createNode(constructor);
            } else {
                composer4.useNode();
            }
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composer4);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer4, -964258989, "C149@8602L33,149@8490L145,150@8753L34,150@8644L143:DeviceSettingsScreens.kt#o00eoc");
            Modifier modifierTestTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "coordinate_return_origin");
            boolean canReturnToOrigin = workbenchState.getCanReturnToOrigin();
            ComposerKt.sourceInformationMarkerStart(composer4, 800182184, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composer4.changedInstance(workbenchState);
            Object objRememberedValue = composer4.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceSettingsScreensKt.CoordinateSettings$lambda$70$lambda$67$lambda$66(workbenchState);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComponentsKt.SecondaryButton("回起点", modifierTestTag, false, canReturnToOrigin, (Function0) objRememberedValue, composer4, 6, 4);
            Modifier modifierTestTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "coordinate_boundary");
            boolean canPreviewBoundary = workbenchState.getCanPreviewBoundary();
            ComposerKt.sourceInformationMarkerStart(composer4, 800187017, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance2 = composer4.changedInstance(workbenchState);
            Object objRememberedValue2 = composer4.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceSettingsScreensKt.CoordinateSettings$lambda$70$lambda$69$lambda$68(workbenchState);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComponentsKt.SecondaryButton("边界预览", modifierTestTag2, false, canPreviewBoundary, (Function0) objRememberedValue2, composer4, 6, 4);
            composer2 = composer4;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            MachineConnectionState machine = workbenchState.getMachine();
            MotionController motion = machine != null ? machine.getMotion() : null;
            if (motion == null) {
                composer2.startReplaceGroup(1777934554);
            } else {
                composer2.startReplaceGroup(1777934555);
                ComposerKt.sourceInformation(composer2, "*152@8860L20");
                MotionUiKt.MotionStatusCard(motion, composer2, 0);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda44
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceSettingsScreensKt.CoordinateSettings$lambda$72(workbenchState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit CoordinateSettings$lambda$61(final CoordinateConfig coordinateConfig, boolean z, final WorkbenchState workbenchState, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C134@7706L48,134@7629L125,135@7763L13,136@7862L48,136@7785L125,137@7919L13,138@8021L47,138@7941L127:DeviceSettingsScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1988073339, i, -1, "com.example.xie.workbench.CoordinateSettings.<anonymous> (DeviceSettingsScreens.kt:134)");
            }
            boolean invertX = coordinateConfig.getInvertX();
            ComposerKt.sourceInformationMarkerStart(composer, 721970773, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState) | composer.changed(coordinateConfig);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.CoordinateSettings$lambda$61$lambda$56$lambda$55(workbenchState, coordinateConfig, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.ToggleSetting("反转 X 轴", null, invertX, z, true, false, (Function1) objRememberedValue, composer, 24582, 34);
            ComponentsKt.FineDivider(composer, 0);
            boolean invertY = coordinateConfig.getInvertY();
            ComposerKt.sourceInformationMarkerStart(composer, 721975765, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(workbenchState) | composer.changed(coordinateConfig);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.CoordinateSettings$lambda$61$lambda$58$lambda$57(workbenchState, coordinateConfig, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.ToggleSetting("反转 Y 轴", null, invertY, z, true, false, (Function1) objRememberedValue2, composer, 24582, 34);
            ComponentsKt.FineDivider(composer, 0);
            boolean swapXY = coordinateConfig.getSwapXY();
            ComposerKt.sourceInformationMarkerStart(composer, 721980852, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(workbenchState) | composer.changed(coordinateConfig);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.CoordinateSettings$lambda$61$lambda$60$lambda$59(workbenchState, coordinateConfig, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.ToggleSetting("对调 X / Y 轴", null, swapXY, z, true, false, (Function1) objRememberedValue3, composer, 24582, 34);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit CoordinateSettings$lambda$61$lambda$56$lambda$55(WorkbenchState workbenchState, CoordinateConfig coordinateConfig, boolean z) {
        workbenchState.editCoordinates(CoordinateConfig.copy$default(coordinateConfig, null, z, false, false, 13, null));
        return Unit.INSTANCE;
    }

    static final Unit CoordinateSettings$lambda$61$lambda$58$lambda$57(WorkbenchState workbenchState, CoordinateConfig coordinateConfig, boolean z) {
        workbenchState.editCoordinates(CoordinateConfig.copy$default(coordinateConfig, null, false, z, false, 11, null));
        return Unit.INSTANCE;
    }

    static final Unit CoordinateSettings$lambda$61$lambda$60$lambda$59(WorkbenchState workbenchState, CoordinateConfig coordinateConfig, boolean z) {
        workbenchState.editCoordinates(CoordinateConfig.copy$default(coordinateConfig, null, false, false, z, 7, null));
        return Unit.INSTANCE;
    }

    static final Unit CoordinateSettings$lambda$65(final CoordinateConfig coordinateConfig, boolean z, final WorkbenchState workbenchState, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C141@8140L22,141@8127L285:DeviceSettingsScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1814313646, i, -1, "com.example.xie.workbench.CoordinateSettings.<anonymous> (DeviceSettingsScreens.kt:141)");
            }
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(Modifier.INSTANCE, "笔的起点", composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1001712047, "C143@8325L77,142@8178L224:DeviceSettingsScreens.kt#o00eoc");
            String origin = coordinateConfig.getOrigin();
            List<String> origins = CoordinateConfig.INSTANCE.getOrigins();
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "coordinate_origin_picker");
            ComposerKt.sourceInformationMarkerStart(composer, 309412513, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState) | composer.changed(coordinateConfig);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.CoordinateSettings$lambda$65$lambda$64$lambda$63$lambda$62(workbenchState, coordinateConfig, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.m8573ValuePickernXUVpJQ("笔的起点", origin, origins, null, z, modifierTestTag, false, false, null, 0, null, false, (Function1) objRememberedValue, composer, 196614, 0, 4040);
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

    static final Unit CoordinateSettings$lambda$65$lambda$64$lambda$63$lambda$62(WorkbenchState workbenchState, CoordinateConfig coordinateConfig, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        workbenchState.editCoordinates(CoordinateConfig.copy$default(coordinateConfig, it, false, false, false, 14, null));
        return Unit.INSTANCE;
    }

    static final Unit CoordinateSettings$lambda$70$lambda$67$lambda$66(WorkbenchState workbenchState) {
        workbenchState.prepareReturnToOrigin();
        return Unit.INSTANCE;
    }

    static final Unit CoordinateSettings$lambda$70$lambda$69$lambda$68(WorkbenchState workbenchState) {
        WorkbenchState.prepareBoundaryPreview$default(workbenchState, null, 1, null);
        return Unit.INSTANCE;
    }

    private static final void CharacterSettings(final WorkbenchState workbenchState, Composer composer, final int i) {
        int i2;
        boolean z;
        EditorDraft editorDraft;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-701582720);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CharacterSettings)N(state)160@9161L21,160@9211L1158,160@9098L1271,175@10562L439,175@10524L477,185@11044L876,185@11006L914,200@11963L912,200@11925L950,212@12918L963,212@12880L1001:DeviceSettingsScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-701582720, i2, -1, "com.example.xie.workbench.CharacterSettings (DeviceSettingsScreens.kt:156)");
            }
            final WritingEffects writingEffectsCharacterEffects = workbenchState.characterEffects();
            final boolean canEditCharacterSettings = workbenchState.getCanEditCharacterSettings();
            EditorDraft editorDraft2 = (EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), workbenchState.characterMode());
            ComponentsKt.m8569CloudCard3Q90X8A(NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "character_baseline_card"), "基准线", composerStartRestartGroup, 54), 0L, C1364Dp.m8149constructorimpl(4.0f), C1364Dp.m8149constructorimpl(12.0f), ComposableLambdaKt.rememberComposableLambda(108837542, true, new Function3() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda50
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return DeviceSettingsScreensKt.CharacterSettings$lambda$86(writingEffectsCharacterEffects, workbenchState, canEditCharacterSettings, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 28032, 2);
            if (workbenchState.getCharacterSettingsDirty()) {
                composerStartRestartGroup.startReplaceGroup(-1538435886);
                ComposerKt.sourceInformation(composerStartRestartGroup, "174@10484L10,174@10407L112");
                z = canEditCharacterSettings;
                editorDraft = editorDraft2;
                i3 = 54;
                LocalizedUiKt.m8673UiTextIbK3jfQ("未保存 · 保存后生效", TestTagKt.testTag(Modifier.INSTANCE, "character_unsaved"), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composerStartRestartGroup, 438, 0, 196600);
                composerStartRestartGroup = composerStartRestartGroup;
            } else {
                z = canEditCharacterSettings;
                editorDraft = editorDraft2;
                i3 = 54;
                composerStartRestartGroup.startReplaceGroup(-1548764094);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, C1364Dp.m8149constructorimpl(4.0f), C1364Dp.m8149constructorimpl(12.0f), ComposableLambdaKt.rememberComposableLambda(-1569620131, true, new Function3() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda51
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return DeviceSettingsScreensKt.CharacterSettings$lambda$90(writingEffectsCharacterEffects, workbenchState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, i3), composerStartRestartGroup, 28032, 3);
            final boolean z2 = z;
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, C1364Dp.m8149constructorimpl(4.0f), C1364Dp.m8149constructorimpl(12.0f), ComposableLambdaKt.rememberComposableLambda(-438833506, true, new Function3() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return DeviceSettingsScreensKt.CharacterSettings$lambda$97(writingEffectsCharacterEffects, workbenchState, z2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, i3), composerStartRestartGroup, 28032, 3);
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, C1364Dp.m8149constructorimpl(4.0f), C1364Dp.m8149constructorimpl(12.0f), ComposableLambdaKt.rememberComposableLambda(691953119, true, new Function3() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda53
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return DeviceSettingsScreensKt.CharacterSettings$lambda$108(workbenchState, writingEffectsCharacterEffects, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, i3), composerStartRestartGroup, 28032, 3);
            final EditorDraft editorDraft3 = editorDraft;
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, C1364Dp.m8149constructorimpl(4.0f), C1364Dp.m8149constructorimpl(12.0f), ComposableLambdaKt.rememberComposableLambda(1822739744, true, new Function3() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda54
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return DeviceSettingsScreensKt.CharacterSettings$lambda$121(writingEffectsCharacterEffects, z2, workbenchState, editorDraft3, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, i3), composerStartRestartGroup, 28032, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda56
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceSettingsScreensKt.CharacterSettings$lambda$122(workbenchState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit CharacterSettings$lambda$86(WritingEffects writingEffects, final WorkbenchState workbenchState, boolean z, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C161@9221L26,162@9256L41,163@9334L70,163@9306L213,165@9528L835:DeviceSettingsScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(108837542, i, -1, "com.example.xie.workbench.CharacterSettings.<anonymous> (DeviceSettingsScreens.kt:161)");
            }
            BaselineSample(writingEffects.getBaseline(), composer, 0);
            ComponentsKt.SectionTitle("基准线", String.valueOf(writingEffects.getBaseline()), composer, 6, 0);
            float baseline = writingEffects.getBaseline();
            ComposerKt.sourceInformationMarkerStart(composer, 1513666764, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.CharacterSettings$lambda$86$lambda$75$lambda$74(workbenchState, ((Float) obj).floatValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SliderKt.Slider(baseline, (Function1) objRememberedValue, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "character_baseline"), z, RangesKt.rangeTo(0.0f, 200.0f), 199, null, null, null, composer, 196992, Videoio.CAP_PROP_XI_WB_KR);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            boolean z2 = false;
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
            ComposerKt.sourceInformationMarkerStart(composer, 1264784079, "C166@9674L82,166@9663L225,168@9912L75,168@9901L209,170@10134L83,170@10123L230:DeviceSettingsScreens.kt#o00eoc");
            if (z && writingEffects.getBaseline() > 0) {
                z2 = true;
            }
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "character_baseline_up");
            ComposerKt.sourceInformationMarkerStart(composer, 1841914548, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(workbenchState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceSettingsScreensKt.CharacterSettings$lambda$86$lambda$85$lambda$78$lambda$77(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue2, modifierTestTag, z2, null, null, null, null, null, null, ComposableSingletons$DeviceSettingsScreensKt.INSTANCE.getLambda$1105669797$app(), composer, 805306416, 504);
            Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "reset_character_baseline");
            ComposerKt.sourceInformationMarkerStart(composer, 1841922157, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(workbenchState);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceSettingsScreensKt.CharacterSettings$lambda$86$lambda$85$lambda$81$lambda$80(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue3, modifierTestTag2, z, null, null, null, null, null, null, ComposableSingletons$DeviceSettingsScreensKt.INSTANCE.m8580getLambda$2128188914$app(), composer, 805306416, 504);
            boolean z3 = z && writingEffects.getBaseline() < 200;
            Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "character_baseline_down");
            ComposerKt.sourceInformationMarkerStart(composer, 1841929269, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance4 = composer.changedInstance(workbenchState);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceSettingsScreensKt.CharacterSettings$lambda$86$lambda$85$lambda$84$lambda$83(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue4, modifierTestTag3, z3, null, null, null, null, null, null, ComposableSingletons$DeviceSettingsScreensKt.INSTANCE.getLambda$1732814701$app(), composer, 805306416, 504);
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

    static final Unit CharacterSettings$lambda$86$lambda$75$lambda$74(WorkbenchState workbenchState, final float f) {
        workbenchState.updateCharacterEffects(new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda73
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceSettingsScreensKt.CharacterSettings$lambda$86$lambda$75$lambda$74$lambda$73(f, (WritingEffects) obj);
            }
        });
        return Unit.INSTANCE;
    }

    static final WritingEffects CharacterSettings$lambda$86$lambda$75$lambda$74$lambda$73(float f, WritingEffects it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return WritingEffects.copy$default(it, 0, (int) f, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -3, 31, null);
    }

    static final Unit CharacterSettings$lambda$86$lambda$85$lambda$78$lambda$77(WorkbenchState workbenchState) {
        workbenchState.updateCharacterEffects(new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceSettingsScreensKt.m98xa714a3e4((WritingEffects) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CharacterSettings$lambda$86$lambda$85$lambda$78$lambda$77$lambda$76 */
    static final WritingEffects m98xa714a3e4(WritingEffects it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return WritingEffects.copy$default(it, 0, RangesKt.coerceAtLeast(it.getBaseline() - 1, 0), 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -3, 31, null);
    }

    static final Unit CharacterSettings$lambda$86$lambda$85$lambda$81$lambda$80(WorkbenchState workbenchState) {
        workbenchState.updateCharacterEffects(new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceSettingsScreensKt.m99xcadc6a17((WritingEffects) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CharacterSettings$lambda$86$lambda$85$lambda$81$lambda$80$lambda$79 */
    static final WritingEffects m99xcadc6a17(WritingEffects it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return WritingEffects.copy$default(it, 0, new WritingEffects(0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -1, 31, null).getBaseline(), 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -3, 31, null);
    }

    static final Unit CharacterSettings$lambda$86$lambda$85$lambda$84$lambda$83(WorkbenchState workbenchState) {
        workbenchState.updateCharacterEffects(new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda30
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceSettingsScreensKt.m100xaf5562f5((WritingEffects) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CharacterSettings$lambda$86$lambda$85$lambda$84$lambda$83$lambda$82 */
    static final WritingEffects m100xaf5562f5(WritingEffects it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return WritingEffects.copy$default(it, 0, RangesKt.coerceAtMost(it.getBaseline() + 1, 200), 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -3, 31, null);
    }

    static final Unit CharacterSettings$lambda$90(WritingEffects writingEffects, final WorkbenchState workbenchState, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C176@10572L20,177@10682L26,177@10601L107,178@10717L13,179@10755L24,179@10739L256:DeviceSettingsScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1569620131, i, -1, "com.example.xie.workbench.CharacterSettings.<anonymous> (DeviceSettingsScreens.kt:176)");
            }
            ComponentsKt.SectionTitle("字符宽度", null, composer, 6, 2);
            Glyph glyph = Glyph.TYPE;
            String str = writingEffects.getWidthCharacters().length() + " 个";
            ComposerKt.sourceInformationMarkerStart(composer, -871421129, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda83
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceSettingsScreensKt.CharacterSettings$lambda$90$lambda$88$lambda$87(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph, "设置字符", null, str, true, false, (Function0) objRememberedValue, composer, 24630, 36);
            ComponentsKt.FineDivider(composer, 0);
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(Modifier.INSTANCE, "字符两侧留白", composer, 54);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -170020304, "C180@10845L50,181@10908L13,182@10934L51:DeviceSettingsScreens.kt#o00eoc");
            CharacterMeasureInput(workbenchState, CharacterMeasure.Left, composer, 48);
            ComponentsKt.FineDivider(composer, 0);
            CharacterMeasureInput(workbenchState, CharacterMeasure.Right, composer, 48);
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

    static final Unit CharacterSettings$lambda$90$lambda$88$lambda$87(WorkbenchState workbenchState) {
        workbenchState.setSheet("characters");
        return Unit.INSTANCE;
    }

    static final Unit CharacterSettings$lambda$97(WritingEffects writingEffects, final WorkbenchState workbenchState, boolean z, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C186@11054L20,187@11114L22,187@11083L561,194@11669L22,194@11653L261:DeviceSettingsScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-438833506, i, -1, "com.example.xie.workbench.CharacterSettings.<anonymous> (DeviceSettingsScreens.kt:186)");
            }
            ComponentsKt.SectionTitle("随机效果", null, composer, 6, 2);
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "上下浮动", composer, 54);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1665831595, "C188@11237L10,188@11202L57,189@11272L362:DeviceSettingsScreens.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ("上下浮动", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 6, 0, 196606);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1318462334, "C190@11421L61,190@11395L182,191@11594L26:DeviceSettingsScreens.kt#o00eoc");
            float jitter = writingEffects.getJitter();
            ComposerKt.sourceInformationMarkerStart(composer, -2035678271, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.m101x59c26311(workbenchState, ((Float) obj).floatValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SliderKt.Slider(jitter, (Function1) objRememberedValue, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "character_jitter"), z, RangesKt.rangeTo(0.0f, 100.0f), 99, null, null, null, composer, ProfileVerifier.CompilationStatus.f218xf2722a21, Videoio.CAP_PROP_XI_WB_KR);
            ComponentsKt.m8568BadgeRIQooxk(String.valueOf(writingEffects.getJitter()), 0L, 0L, composer, 0, 6);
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
            Modifier modifierNoteDemoTarget2 = NoteDemoControlsKt.noteDemoTarget(Modifier.INSTANCE, "随机留白", composer, 54);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_6 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_6, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierNoteDemoTarget2);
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
            Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1183718495, "C195@11757L55,196@11825L13,197@11851L53:DeviceSettingsScreens.kt#o00eoc");
            CharacterMeasureInput(workbenchState, CharacterMeasure.LineStart, composer, 48);
            ComponentsKt.FineDivider(composer, 0);
            CharacterMeasureInput(workbenchState, CharacterMeasure.LineEnd, composer, 48);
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

    /* JADX INFO: renamed from: CharacterSettings$lambda$97$lambda$95$lambda$94$lambda$93$lambda$92 */
    static final Unit m101x59c26311(WorkbenchState workbenchState, final float f) {
        workbenchState.updateCharacterEffects(new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda66
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceSettingsScreensKt.m102x5a073b42(f, (WritingEffects) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CharacterSettings$lambda$97$lambda$95$lambda$94$lambda$93$lambda$92$lambda$91 */
    static final WritingEffects m102x5a073b42(float f, WritingEffects it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return WritingEffects.copy$default(it, 0, 0, (int) f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -5, 31, null);
    }

    static final Unit CharacterSettings$lambda$108(final WorkbenchState workbenchState, WritingEffects writingEffects, ColumnScope CloudCard, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C201@11973L21,203@12206L27,203@12086L147,204@12242L13,205@12398L33,205@12264L167,206@12440L13,208@12663L35,208@12575L123,209@12707L13,210@12832L37,210@12729L140:DeviceSettingsScreens.kt#o00eoc");
        boolean z = true;
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(691953119, i, -1, "com.example.xie.workbench.CharacterSettings.<anonymous> (DeviceSettingsScreens.kt:201)");
            }
            ComponentsKt.SectionTitle("连笔与变形", null, composer, 6, 2);
            EnumEntries<CursiveLanguage> entries = CursiveLanguage.getEntries();
            if ((entries instanceof Collection) && entries.isEmpty()) {
                i2 = 0;
            } else {
                Iterator<CursiveLanguage> it = entries.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (it.next().setting(writingEffects).getEnabled() && (i2 = i2 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            Glyph glyph = Glyph.PEN;
            String str = i2 == 0 ? "全部关闭" : "已开 " + i2 + " 项";
            ComposerKt.sourceInformationMarkerStart(composer, -752975718, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceSettingsScreensKt.CharacterSettings$lambda$108$lambda$100$lambda$99(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph, "字与字连笔", null, str, true, true, (Function0) objRememberedValue, composer, 221238, 4);
            ComponentsKt.FineDivider(composer, 0);
            Glyph glyph2 = Glyph.PEN;
            String str2 = writingEffects.getStrokeConnections().getEnabled() ? writingEffects.getStrokeConnections().getFrequency() + "%" : "未启用";
            ComposerKt.sourceInformationMarkerStart(composer, -752969568, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(workbenchState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceSettingsScreensKt.CharacterSettings$lambda$108$lambda$102$lambda$101(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph2, "笔画连笔", null, str2, true, true, (Function0) objRememberedValue2, composer, 221238, 4);
            ComponentsKt.FineDivider(composer, 0);
            EnumEntries<FontDeformationParameter> entries2 = FontDeformationParameter.getEntries();
            if (!(entries2 instanceof Collection) || !entries2.isEmpty()) {
                for (FontDeformationParameter fontDeformationParameter : entries2) {
                    if (!Intrinsics.areEqual(fontDeformationParameter.values(writingEffects), TuplesKt.m451to(Integer.valueOf(fontDeformationParameter.getOriginal()), Integer.valueOf(fontDeformationParameter.getOriginal())))) {
                        z = false;
                        break;
                    }
                }
            }
            Glyph glyph3 = Glyph.FONT;
            String str3 = z ? "未启用" : "已设置";
            ComposerKt.sourceInformationMarkerStart(composer, -752961086, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(workbenchState);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceSettingsScreensKt.CharacterSettings$lambda$108$lambda$105$lambda$104(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph3, "字体变形", null, str3, true, false, (Function0) objRememberedValue3, composer, 24630, 36);
            ComponentsKt.FineDivider(composer, 0);
            Glyph glyph4 = Glyph.SLIDERS;
            String str4 = writingEffects.getNaturalness() != 0 ? writingEffects.getNaturalness() + "%" : "未启用";
            ComposerKt.sourceInformationMarkerStart(composer, -752955676, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance4 = composer.changedInstance(workbenchState);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceSettingsScreensKt.CharacterSettings$lambda$108$lambda$107$lambda$106(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph4, "笔画变形", null, str4, true, false, (Function0) objRememberedValue4, composer, 24630, 36);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit CharacterSettings$lambda$108$lambda$100$lambda$99(WorkbenchState workbenchState) {
        workbenchState.setSheet("joining");
        return Unit.INSTANCE;
    }

    static final Unit CharacterSettings$lambda$108$lambda$102$lambda$101(WorkbenchState workbenchState) {
        workbenchState.setSheet("strokeConnections");
        return Unit.INSTANCE;
    }

    static final Unit CharacterSettings$lambda$108$lambda$105$lambda$104(WorkbenchState workbenchState) {
        workbenchState.setSheet("fontDeformation");
        return Unit.INSTANCE;
    }

    static final Unit CharacterSettings$lambda$108$lambda$107$lambda$106(WorkbenchState workbenchState) {
        workbenchState.setSheet("strokeDeformation");
        return Unit.INSTANCE;
    }

    static final Unit CharacterSettings$lambda$121(WritingEffects writingEffects, boolean z, final WorkbenchState workbenchState, final EditorDraft editorDraft, ColumnScope CloudCard, Composer composer, int i) {
        Continuation continuation;
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C213@12928L20,215@13187L22,215@13210L89,215@13068L231:DeviceSettingsScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1822739744, i, -1, "com.example.xie.workbench.CharacterSettings.<anonymous> (DeviceSettingsScreens.kt:213)");
            }
            ComponentsKt.SectionTitle("字形路径", null, composer, 6, 2);
            final List listListOf = CollectionsKt.listOf((Object[]) new TextGlyphPathMode[]{TextGlyphPathMode.Auto, TextGlyphPathMode.CursiveCenterline, TextGlyphPathMode.Outline});
            String label = CursiveSettingsKt.getLabel(writingEffects.getPathMode());
            List list = listListOf;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(CursiveSettingsKt.getLabel((TextGlyphPathMode) it.next()));
            }
            ArrayList arrayList2 = arrayList;
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "character_path_mode"), "字形路径", composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -693753351, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.CharacterSettings$lambda$121$lambda$113$lambda$112(workbenchState, listListOf, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.m8573ValuePickernXUVpJQ("", label, arrayList2, null, z, modifierNoteDemoTarget, false, false, null, 0, null, false, (Function1) objRememberedValue, composer, 6, 0, 4040);
            if (workbenchState.usesRealPath(editorDraft)) {
                if (writingEffects.getPathMode() == TextGlyphPathMode.Outline) {
                    composer.startReplaceGroup(-693744498);
                    ComposerKt.sourceInformation(composer, "219@13508L49,220@13592L215,220@13570L237");
                    ComposerKt.sourceInformationMarkerStart(composer, -693743855, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                    boolean zChanged = composer.changed(editorDraft);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        continuation = null;
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composer.updateRememberedValue(objRememberedValue2);
                    } else {
                        continuation = null;
                    }
                    MutableState mutableState = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, -693741001, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                    boolean zChangedInstance2 = composer.changedInstance(editorDraft) | composer.changed(mutableState) | composer.changedInstance(workbenchState);
                    Object objRememberedValue3 = composer.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = (Function2) new DeviceSettingsScreensKt$CharacterSettings$5$4$1(editorDraft, workbenchState, mutableState, continuation);
                        composer.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    EffectsKt.LaunchedEffect(editorDraft, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue3, composer, 0);
                    String strCharacterSettings$lambda$121$lambda$117 = CharacterSettings$lambda$121$lambda$117(mutableState);
                    if (strCharacterSettings$lambda$121$lambda$117 == null) {
                        composer.startReplaceGroup(-30903073);
                    } else {
                        composer.startReplaceGroup(-30903072);
                        ComposerKt.sourceInformation(composer, "*224@13837L26");
                        ComponentsKt.Notice(strCharacterSettings$lambda$121$lambda$117, null, true, composer, KyberEngine.KyberPolyBytes, 2);
                    }
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-44625470);
                }
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-31388532);
                ComposerKt.sourceInformation(composer, "217@13380L36,217@13354L62");
                ComposerKt.sourceInformationMarkerStart(composer, -693747964, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                boolean zChangedInstance3 = composer.changedInstance(workbenchState) | composer.changedInstance(editorDraft);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DeviceSettingsScreensKt.CharacterSettings$lambda$121$lambda$115$lambda$114(workbenchState, editorDraft);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.SecondaryButton("使用内置字体", null, false, false, (Function0) objRememberedValue4, composer, 6, 14);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit CharacterSettings$lambda$121$lambda$113$lambda$112(WorkbenchState workbenchState, final List list, final String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        workbenchState.updateCharacterEffects(new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda68
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceSettingsScreensKt.CharacterSettings$lambda$121$lambda$113$lambda$112$lambda$111(list, value, (WritingEffects) obj);
            }
        });
        return Unit.INSTANCE;
    }

    static final WritingEffects CharacterSettings$lambda$121$lambda$113$lambda$112$lambda$111(List list, String str, WritingEffects writingEffects) {
        WritingEffects it = writingEffects;
        Intrinsics.checkNotNullParameter(it, "it");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            TextGlyphPathMode textGlyphPathMode = (TextGlyphPathMode) it2.next();
            if (Intrinsics.areEqual(CursiveSettingsKt.getLabel(textGlyphPathMode), str)) {
                return WritingEffects.copy$default(it, 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, textGlyphPathMode, null, -1, 23, null);
            }
            it = writingEffects;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    static final Unit CharacterSettings$lambda$121$lambda$115$lambda$114(WorkbenchState workbenchState, EditorDraft editorDraft) {
        workbenchState.useBundledFont(editorDraft.getMode());
        return Unit.INSTANCE;
    }

    private static final String CharacterSettings$lambda$121$lambda$117(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final void BaselineSample(final int i, Composer composer, final int i2) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-925364232);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(BaselineSample)N(baseline)232@13996L688:DeviceSettingsScreens.kt#o00eoc");
        int i3 = (i2 & 6) == 0 ? (composerStartRestartGroup.changed(i) ? 4 : 2) | i2 : i2;
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-925364232, i3, -1, "com.example.xie.workbench.BaselineSample (DeviceSettingsScreens.kt:230)");
            }
            final float fM8149constructorimpl = C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(16.0f) * ((i - 100) / 100.0f));
            float f = 0.0f;
            Object obj = null;
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "character_effect_preview");
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 103700431, "C236@14160L50:DeviceSettingsScreens.kt#o00eoc");
            DividerKt.m2668HorizontalDivider9IZ8Weo(null, C1364Dp.m8149constructorimpl(2.0f), CloudColors.INSTANCE.m8565getRed0d7_KjU(), composerStartRestartGroup, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 1);
            composerStartRestartGroup.startReplaceGroup(973178329);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*240@14385L32,241@14457L10,238@14280L325,246@14618L50");
            for (String str : CollectionsKt.listOf((Object[]) new String[]{"拖动下方滚动条", "调整书写内容上下位置"})) {
                Modifier modifierM1449paddingVpY3zN4$default = PaddingKt.m1449paddingVpY3zN4$default(Modifier.INSTANCE, f, C1364Dp.m8149constructorimpl(20.0f), i4, obj);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 973183214, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                boolean zChanged = composerStartRestartGroup.changed(fM8149constructorimpl);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return DeviceSettingsScreensKt.BaselineSample$lambda$125$lambda$124$lambda$123(fM8149constructorimpl, (GraphicsLayerScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Composer composer2 = composerStartRestartGroup;
                LocalizedUiKt.m8673UiTextIbK3jfQ(str, GraphicsLayerModifierKt.graphicsLayer(modifierM1449paddingVpY3zN4$default, (Function1) objRememberedValue), CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8085getEllipsisgIe3tQ8(), false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleMedium(), false, composer2, KyberEngine.KyberPolyBytes, 3120, 186360);
                composerStartRestartGroup = composer2;
                DividerKt.m2668HorizontalDivider9IZ8Weo(null, C1364Dp.m8149constructorimpl(2.0f), CloudColors.INSTANCE.m8565getRed0d7_KjU(), composerStartRestartGroup, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 1);
                f = f;
                obj = obj;
                i4 = i4;
            }
            composerStartRestartGroup.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return DeviceSettingsScreensKt.BaselineSample$lambda$126(i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    static final Unit BaselineSample$lambda$125$lambda$124$lambda$123(float f, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setTranslationY(graphicsLayer.mo1034toPx0680j_4(f));
        return Unit.INSTANCE;
    }

    private static final void CharacterMeasureInput(final WorkbenchState workbenchState, final CharacterMeasure characterMeasure, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(895829454);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CharacterMeasureInput)N(state,field)255@14912L7,256@14924L1016:DeviceSettingsScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(characterMeasure.ordinal()) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(895829454, i2, -1, "com.example.xie.workbench.CharacterMeasureInput (DeviceSettingsScreens.kt:252)");
            }
            String strCharacterMeasureInput$app = workbenchState.characterMeasureInput$app(characterMeasure);
            boolean z = CharacterMeasure.INSTANCE.parse(strCharacterMeasureInput$app) != null;
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final FocusManager focusManager = (FocusManager) objConsume;
            Modifier modifierM1481heightInVpY3zN4$default = SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(60.0f), 0.0f, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1481heightInVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -88378303, "C257@15135L10,257@15078L79,259@15322L87,264@15880L20,258@15190L43,258@15166L768:DeviceSettingsScreens.kt#o00eoc");
            int i3 = i2;
            LocalizedUiKt.m8673UiTextIbK3jfQ(characterMeasure.getTitle(), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleSmall(), false, composerStartRestartGroup, 0, 0, 196604);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(128.0f)), "character_measure_" + characterMeasure.name());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -972675199, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            int i4 = i3 & 112;
            boolean z2 = i4 == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.CharacterMeasureInput$lambda$133$lambda$128$lambda$127(characterMeasure, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue, 1, null);
            boolean canEditCharacterSettings = workbenchState.getCanEditCharacterSettings();
            boolean z3 = !z;
            Function2<Composer, Integer, Unit> function2M8575getLambda$1007228869$app = z ? null : ComposableSingletons$DeviceSettingsScreensKt.INSTANCE.m8575getLambda$1007228869$app();
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7833getDecimalPjHm6EE(), ImeAction.INSTANCE.m7779getDoneeUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 115, (DefaultConstructorMarker) null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -972657410, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(focusManager);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.CharacterMeasureInput$lambda$133$lambda$130$lambda$129(focusManager, (KeyboardActionScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            KeyboardActions keyboardActions = new KeyboardActions((Function1) objRememberedValue2, null, null, null, null, null, 62, null);
            RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -972679467, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(workbenchState) | (i4 == 32);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.CharacterMeasureInput$lambda$133$lambda$132$lambda$131(workbenchState, characterMeasure, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(strCharacterMeasureInput$app, (Function1<? super String, Unit>) objRememberedValue3, modifierSemantics$default, canEditCharacterSettings, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$DeviceSettingsScreensKt.INSTANCE.m8577getLambda$1975777054$app(), (Function2<? super Composer, ? super Integer, Unit>) function2M8575getLambda$1007228869$app, z3, (VisualTransformation) null, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1755RoundedCornerShape0680j_4, (TextFieldColors) null, composerStartRestartGroup, 0, 12779568, 0, 6047728);
            composer2 = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceSettingsScreensKt.CharacterMeasureInput$lambda$134(workbenchState, characterMeasure, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit CharacterMeasureInput$lambda$133$lambda$132$lambda$131(WorkbenchState workbenchState, CharacterMeasure characterMeasure, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        workbenchState.editCharacterMeasureInput$app(characterMeasure, it);
        return Unit.INSTANCE;
    }

    static final Unit CharacterMeasureInput$lambda$133$lambda$128$lambda$127(CharacterMeasure characterMeasure, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text(characterMeasure.getTitle()));
        return Unit.INSTANCE;
    }

    static final Unit CharacterMeasureInput$lambda$133$lambda$130$lambda$129(FocusManager focusManager, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        FocusManager.clearFocus$default(focusManager, false, 1, null);
        return Unit.INSTANCE;
    }

    public static final void showCharacterSettingsHelp(WorkbenchState workbenchState) {
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        workbenchState.showInfo("字符设置说明", "左右增加：调整选定字符两侧留白。\n行首、行尾：每行随机留白上限。\n基准线：调整文字上下位置。\n输入范围 0–100 mm，支持小数。\n保存应用，取消丢弃。");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:38:0x007a  */
    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x0089  */
    /* JADX WARN: Code duplicated, block: B:48:0x0095  */
    /* JADX WARN: Code duplicated, block: B:49:0x0097  */
    /* JADX WARN: Code duplicated, block: B:51:0x009a  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00da  */
    /* JADX WARN: Code duplicated, block: B:75:0x0100  */
    /* JADX WARN: Code duplicated, block: B:78:0x010a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0112  */
    /* JADX WARN: Code duplicated, block: B:83:0x0138  */
    /* JADX WARN: Code duplicated, block: B:85:0x013d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0149  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public static final void StateToggle(final WorkbenchState state, final String key, final String title, String str, boolean z, boolean z2, Composer composer, final int i, final int i2) {
        int i3;
        String str2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        boolean z4;
        int i7;
        boolean z5;
        final String str3;
        final boolean z6;
        final boolean z7;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean zChangedInstance;
        Object objRememberedValue;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(title, "title");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1636123286);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(StateToggle)N(state,key,title,subtitle,compact,enabled)273@16358L28,273@16264L122:DeviceSettingsScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(key) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= composerStartRestartGroup.changed(title) ? 256 : 128;
        }
        int i8 = i2 & 8;
        if (i8 == 0) {
            if ((i & 3072) == 0) {
                str2 = str;
                i3 |= composerStartRestartGroup.changed(str2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    z3 = z;
                    if (composerStartRestartGroup.changed(z3)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        z4 = z2;
                        if (composerStartRestartGroup.changed(z4)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    if ((74899 & i3) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
                        composerStartRestartGroup.skipToGroupEnd();
                        str3 = str2;
                        z6 = z3;
                        z7 = z4;
                    } else {
                        if (i8 != 0) {
                            str2 = "";
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if (i6 != 0) {
                            z7 = true;
                        } else {
                            z7 = z4;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1636123286, i3, -1, "com.example.xie.workbench.StateToggle (DeviceSettingsScreens.kt:272)");
                        }
                        boolean zAreEqual = Intrinsics.areEqual((Object) state.getToggles().get(key), (Object) true);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -356439514, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                        zChangedInstance = composerStartRestartGroup.changedInstance(state) | ((i3 & 112) == 32);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda65
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DeviceSettingsScreensKt.StateToggle$lambda$136$lambda$135(state, key, ((Boolean) obj).booleanValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        boolean z8 = z3;
                        str3 = str2;
                        ComponentsKt.ToggleSetting(title, str3, zAreEqual, z7, z8, false, (Function1) objRememberedValue, composerStartRestartGroup, (i3 & 57344) | ((i3 >> 6) & 7294), 32);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z6 = z8;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda67
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return DeviceSettingsScreensKt.StateToggle$lambda$137(state, key, title, str3, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
                z4 = z2;
                if ((74899 & i3) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    str3 = str2;
                    z6 = z3;
                    z7 = z4;
                } else {
                    if (i8 != 0) {
                        str2 = "";
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if (i6 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1636123286, i3, -1, "com.example.xie.workbench.StateToggle (DeviceSettingsScreens.kt:272)");
                    }
                    boolean zAreEqual2 = Intrinsics.areEqual((Object) state.getToggles().get(key), (Object) true);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -356439514, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(state) | ((i3 & 112) == 32);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance) {
                        objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda65
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeviceSettingsScreensKt.StateToggle$lambda$136$lambda$135(state, key, ((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda65
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeviceSettingsScreensKt.StateToggle$lambda$136$lambda$135(state, key, ((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z9 = z3;
                    str3 = str2;
                    ComponentsKt.ToggleSetting(title, str3, zAreEqual2, z7, z9, false, (Function1) objRememberedValue, composerStartRestartGroup, (i3 & 57344) | ((i3 >> 6) & 7294), 32);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z6 = z9;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda67
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DeviceSettingsScreensKt.StateToggle$lambda$137(state, key, title, str3, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            z3 = z;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((74899 & i3) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    str3 = str2;
                    z6 = z3;
                    z7 = z4;
                } else {
                    if (i8 != 0) {
                        str2 = "";
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if (i6 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1636123286, i3, -1, "com.example.xie.workbench.StateToggle (DeviceSettingsScreens.kt:272)");
                    }
                    boolean zAreEqual3 = Intrinsics.areEqual((Object) state.getToggles().get(key), (Object) true);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -356439514, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(state) | ((i3 & 112) == 32);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance) {
                        objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda65
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeviceSettingsScreensKt.StateToggle$lambda$136$lambda$135(state, key, ((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda65
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeviceSettingsScreensKt.StateToggle$lambda$136$lambda$135(state, key, ((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z10 = z3;
                    str3 = str2;
                    ComponentsKt.ToggleSetting(title, str3, zAreEqual3, z7, z10, false, (Function1) objRememberedValue, composerStartRestartGroup, (i3 & 57344) | ((i3 >> 6) & 7294), 32);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z6 = z10;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda67
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DeviceSettingsScreensKt.StateToggle$lambda$137(state, key, title, str3, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
            z4 = z2;
            if ((74899 & i3) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                str3 = str2;
                z6 = z3;
                z7 = z4;
            } else {
                if (i8 != 0) {
                    str2 = "";
                }
                if (i4 != 0) {
                    z3 = false;
                }
                if (i6 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1636123286, i3, -1, "com.example.xie.workbench.StateToggle (DeviceSettingsScreens.kt:272)");
                }
                boolean zAreEqual4 = Intrinsics.areEqual((Object) state.getToggles().get(key), (Object) true);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -356439514, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(state) | ((i3 & 112) == 32);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda65
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeviceSettingsScreensKt.StateToggle$lambda$136$lambda$135(state, key, ((Boolean) obj).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda65
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeviceSettingsScreensKt.StateToggle$lambda$136$lambda$135(state, key, ((Boolean) obj).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                boolean z11 = z3;
                str3 = str2;
                ComponentsKt.ToggleSetting(title, str3, zAreEqual4, z7, z11, false, (Function1) objRememberedValue, composerStartRestartGroup, (i3 & 57344) | ((i3 >> 6) & 7294), 32);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z6 = z11;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda67
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DeviceSettingsScreensKt.StateToggle$lambda$137(state, key, title, str3, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        str2 = str;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                z3 = z;
                if (composerStartRestartGroup.changed(z3)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((74899 & i3) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    str3 = str2;
                    z6 = z3;
                    z7 = z4;
                } else {
                    if (i8 != 0) {
                        str2 = "";
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if (i6 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1636123286, i3, -1, "com.example.xie.workbench.StateToggle (DeviceSettingsScreens.kt:272)");
                    }
                    boolean zAreEqual5 = Intrinsics.areEqual((Object) state.getToggles().get(key), (Object) true);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -356439514, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(state) | ((i3 & 112) == 32);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance) {
                        objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda65
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeviceSettingsScreensKt.StateToggle$lambda$136$lambda$135(state, key, ((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda65
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeviceSettingsScreensKt.StateToggle$lambda$136$lambda$135(state, key, ((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z12 = z3;
                    str3 = str2;
                    ComponentsKt.ToggleSetting(title, str3, zAreEqual5, z7, z12, false, (Function1) objRememberedValue, composerStartRestartGroup, (i3 & 57344) | ((i3 >> 6) & 7294), 32);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z6 = z12;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda67
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DeviceSettingsScreensKt.StateToggle$lambda$137(state, key, title, str3, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
            z4 = z2;
            if ((74899 & i3) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                str3 = str2;
                z6 = z3;
                z7 = z4;
            } else {
                if (i8 != 0) {
                    str2 = "";
                }
                if (i4 != 0) {
                    z3 = false;
                }
                if (i6 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1636123286, i3, -1, "com.example.xie.workbench.StateToggle (DeviceSettingsScreens.kt:272)");
                }
                boolean zAreEqual6 = Intrinsics.areEqual((Object) state.getToggles().get(key), (Object) true);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -356439514, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(state) | ((i3 & 112) == 32);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda65
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeviceSettingsScreensKt.StateToggle$lambda$136$lambda$135(state, key, ((Boolean) obj).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda65
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeviceSettingsScreensKt.StateToggle$lambda$136$lambda$135(state, key, ((Boolean) obj).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                boolean z13 = z3;
                str3 = str2;
                ComponentsKt.ToggleSetting(title, str3, zAreEqual6, z7, z13, false, (Function1) objRememberedValue, composerStartRestartGroup, (i3 & 57344) | ((i3 >> 6) & 7294), 32);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z6 = z13;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda67
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DeviceSettingsScreensKt.StateToggle$lambda$137(state, key, title, str3, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        z3 = z;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                z4 = z2;
                if (composerStartRestartGroup.changed(z4)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((74899 & i3) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                str3 = str2;
                z6 = z3;
                z7 = z4;
            } else {
                if (i8 != 0) {
                    str2 = "";
                }
                if (i4 != 0) {
                    z3 = false;
                }
                if (i6 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1636123286, i3, -1, "com.example.xie.workbench.StateToggle (DeviceSettingsScreens.kt:272)");
                }
                boolean zAreEqual7 = Intrinsics.areEqual((Object) state.getToggles().get(key), (Object) true);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -356439514, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(state) | ((i3 & 112) == 32);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda65
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeviceSettingsScreensKt.StateToggle$lambda$136$lambda$135(state, key, ((Boolean) obj).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda65
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeviceSettingsScreensKt.StateToggle$lambda$136$lambda$135(state, key, ((Boolean) obj).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                boolean z14 = z3;
                str3 = str2;
                ComponentsKt.ToggleSetting(title, str3, zAreEqual7, z7, z14, false, (Function1) objRememberedValue, composerStartRestartGroup, (i3 & 57344) | ((i3 >> 6) & 7294), 32);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z6 = z14;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda67
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DeviceSettingsScreensKt.StateToggle$lambda$137(state, key, title, str3, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
        z4 = z2;
        if ((74899 & i3) != 74898) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            str3 = str2;
            z6 = z3;
            z7 = z4;
        } else {
            if (i8 != 0) {
                str2 = "";
            }
            if (i4 != 0) {
                z3 = false;
            }
            if (i6 != 0) {
                z7 = true;
            } else {
                z7 = z4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1636123286, i3, -1, "com.example.xie.workbench.StateToggle (DeviceSettingsScreens.kt:272)");
            }
            boolean zAreEqual8 = Intrinsics.areEqual((Object) state.getToggles().get(key), (Object) true);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -356439514, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(state) | ((i3 & 112) == 32);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda65
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.StateToggle$lambda$136$lambda$135(state, key, ((Boolean) obj).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda65
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.StateToggle$lambda$136$lambda$135(state, key, ((Boolean) obj).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            boolean z15 = z3;
            str3 = str2;
            ComponentsKt.ToggleSetting(title, str3, zAreEqual8, z7, z15, false, (Function1) objRememberedValue, composerStartRestartGroup, (i3 & 57344) | ((i3 >> 6) & 7294), 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z6 = z15;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda67
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceSettingsScreensKt.StateToggle$lambda$137(state, key, title, str3, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit StateToggle$lambda$136$lambda$135(WorkbenchState workbenchState, String str, boolean z) {
        workbenchState.setToggle(str, z);
        return Unit.INSTANCE;
    }

    public static final void FontsScreen(final WorkbenchState state, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1863998440);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FontsScreen)N(state,onImportFont)277@16461L2,277@16497L37:DeviceSettingsScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -301136134, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                function0 = (Function0) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1863998440, i3, -1, "com.example.xie.workbench.FontsScreen (DeviceSettingsScreens.kt:277)");
            }
            FontManagerScreenKt.FontManagerScreen(state, function0, composerStartRestartGroup, i3 & 126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceSettingsScreensKt.FontsScreen$lambda$140(state, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:105:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:108:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0270 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0082  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:54:0x010a  */
    /* JADX WARN: Code duplicated, block: B:64:0x015d  */
    /* JADX WARN: Code duplicated, block: B:67:0x016e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0181  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d8 A[LOOP:2: B:75:0x01d2->B:77:0x01d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:82:0x0216 A[LOOP:4: B:80:0x0210->B:82:0x0216, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x025a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0275  */
    /* JADX WARN: Code duplicated, block: B:95:0x027f  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a2  */
    public static final void FontLibraryScreen(final WorkbenchState workbenchState, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        final Function0<Unit> function1;
        boolean z;
        final WorkbenchState workbenchState2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final NoteDemoStep noteDemoStep;
        BundledFontCatalog bundledFontCatalog;
        List<BundledFont> fonts;
        final BundledFont bundledFont;
        boolean zChanged;
        Object objRememberedValue;
        final MutableState mutableState;
        List<BundledFont> list;
        ArrayList arrayList;
        Iterator<T> it;
        ArrayList arrayList2;
        Iterator<T> it2;
        Object next;
        final BundledFont bundledFont2;
        boolean zChanged2;
        Object objRememberedValue2;
        ArrayList arrayList3;
        Iterator it3;
        ArrayList arrayList4;
        Iterator it4;
        Object next2;
        FontManager.ImportedFont importedFontEntry;
        Iterator it5;
        BundledFont bundledFont3;
        Object objRememberedValue3;
        WorkbenchState state = workbenchState;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1325467136);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FontLibraryScreen)N(state,onImportFont)280@16629L2,282@16714L7,285@16946L120,285@16929L137,293@17581L2433,293@17554L2460:DeviceSettingsScreens.kt#o00eoc");
        int i3 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i : i;
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                function1 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (i4 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1831372194, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda74
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function1 = (Function0) objRememberedValue3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1325467136, i3, -1, "com.example.xie.workbench.FontLibraryScreen (DeviceSettingsScreens.kt:280)");
                }
                state.getFontCatalogVersion();
                ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localNoteDemo);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                noteDemoStep = (NoteDemoStep) objConsume;
                if (noteDemoStep != null || noteDemoStep.getScene() != NoteDemoScene.FONT_MANAGER) {
                    noteDemoStep = null;
                }
                bundledFontCatalog = BundledFontCatalog.INSTANCE;
                if (noteDemoStep != null) {
                    fonts = bundledFontCatalog.getBundledFonts$app();
                } else {
                    fonts = bundledFontCatalog.getFonts();
                }
                final List<BundledFont> list2 = fonts;
                bundledFont = (BundledFont) CollectionsKt.first((List) list2);
                Object[] objArr = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1831382456, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(bundledFont) | composerStartRestartGroup.changedInstance(noteDemoStep);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda75
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DeviceSettingsScreensKt.FontLibraryScreen$lambda$146$lambda$145(bundledFont, noteDemoStep);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, composerStartRestartGroup, 0);
                list = list2;
                ArrayList arrayList5 = new ArrayList();
                for (Object obj : list) {
                    bundledFont3 = (BundledFont) obj;
                    if (!StringsKt.contains((CharSequence) bundledFont3.getName(), (CharSequence) StringsKt.trim((CharSequence) state.getFontQuery()).toString(), true) && (Intrinsics.areEqual(workbenchState.getFontFilter(), "全部") || Intrinsics.areEqual(bundledFont3.getCategory(), workbenchState.getFontFilter()))) {
                        arrayList5.add(obj);
                    }
                    state = workbenchState;
                }
                final ArrayList arrayList6 = arrayList5;
                if (workbenchState.currentMode() == CreationMode.FONDANT) {
                    arrayList3 = new ArrayList();
                    it3 = list.iterator();
                    while (it3.hasNext()) {
                        next2 = it3.next();
                        importedFontEntry = FontManager.INSTANCE.entry(((BundledFont) next2).getName());
                        if (importedFontEntry != null) {
                            it5 = it3;
                            if (Intrinsics.areEqual(((EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), CreationMode.FONDANT)).getFondant().getFont(), "managed:" + importedFontEntry.getId())) {
                                arrayList3.add(next2);
                            }
                        } else {
                            it5 = it3;
                        }
                        it3 = it5;
                    }
                    ArrayList arrayList7 = arrayList3;
                    arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
                    it4 = arrayList7.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(((BundledFont) it4.next()).getName());
                    }
                    arrayList2 = arrayList4;
                } else {
                    List<FontChoice> fontChoices = ((EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), workbenchState.currentMode())).getFontChoices();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(fontChoices, 10));
                    it = fontChoices.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((FontChoice) it.next()).getName());
                    }
                    arrayList2 = arrayList;
                }
                final ArrayList arrayList8 = arrayList2;
                workbenchState2 = workbenchState;
                Function0<Unit> function2 = function1;
                ComponentsKt.m8571ScrollPageuFdPcIQ(null, C1364Dp.m8149constructorimpl(8.0f), ComposableLambdaKt.rememberComposableLambda(127102747, true, new Function3() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda76
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return DeviceSettingsScreensKt.FontLibraryScreen$lambda$168(workbenchState, arrayList6, list2, function1, mutableState, bundledFont, arrayList8, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 1);
                it2 = list.iterator();
                do {
                    if (it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((BundledFont) next).getName(), FontLibraryScreen$lambda$147(mutableState)));
                bundledFont2 = (BundledFont) next;
                if (bundledFont2 == null) {
                    composerStartRestartGroup.startReplaceGroup(941379863);
                } else {
                    composerStartRestartGroup.startReplaceGroup(941379864);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*321@20108L18,321@20128L104,321@20090L142");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1783299838, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(mutableState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda78
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return DeviceSettingsScreensKt.FontLibraryScreen$lambda$173$lambda$171$lambda$170(mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EditorSheetsKt.SheetFrame("字体预览", (Function0) objRememberedValue2, null, false, ComposableLambdaKt.rememberComposableLambda(-336685541, true, new Function3() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda79
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return DeviceSettingsScreensKt.FontLibraryScreen$lambda$173$lambda$172(bundledFont2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 24582, 12);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function1 = function2;
            } else {
                workbenchState2 = state;
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda80
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return DeviceSettingsScreensKt.FontLibraryScreen$lambda$174(workbenchState2, function1, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function1 = function0;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (i4 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1831372194, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda74
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function1 = (Function0) objRememberedValue3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1325467136, i3, -1, "com.example.xie.workbench.FontLibraryScreen (DeviceSettingsScreens.kt:280)");
            }
            state.getFontCatalogVersion();
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo2 = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localNoteDemo2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            noteDemoStep = (NoteDemoStep) objConsume2;
            if (noteDemoStep != null) {
                noteDemoStep = null;
            } else {
                noteDemoStep = null;
            }
            bundledFontCatalog = BundledFontCatalog.INSTANCE;
            if (noteDemoStep != null) {
                fonts = bundledFontCatalog.getBundledFonts$app();
            } else {
                fonts = bundledFontCatalog.getFonts();
            }
            final List list3 = fonts;
            bundledFont = (BundledFont) CollectionsKt.first((List) list3);
            Object[] objArr2 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1831382456, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(bundledFont) | composerStartRestartGroup.changedInstance(noteDemoStep);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda75
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceSettingsScreensKt.FontLibraryScreen$lambda$146$lambda$145(bundledFont, noteDemoStep);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda75
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceSettingsScreensKt.FontLibraryScreen$lambda$146$lambda$145(bundledFont, noteDemoStep);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue, composerStartRestartGroup, 0);
            list = list3;
            ArrayList arrayList9 = new ArrayList();
            while (r2.hasNext()) {
                bundledFont3 = (BundledFont) obj;
                if (!StringsKt.contains((CharSequence) bundledFont3.getName(), (CharSequence) StringsKt.trim((CharSequence) state.getFontQuery()).toString(), true)) {
                }
                state = workbenchState;
            }
            final List arrayList10 = arrayList9;
            if (workbenchState.currentMode() == CreationMode.FONDANT) {
                arrayList3 = new ArrayList();
                it3 = list.iterator();
                while (it3.hasNext()) {
                    next2 = it3.next();
                    importedFontEntry = FontManager.INSTANCE.entry(((BundledFont) next2).getName());
                    if (importedFontEntry != null) {
                        it5 = it3;
                        if (Intrinsics.areEqual(((EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), CreationMode.FONDANT)).getFondant().getFont(), "managed:" + importedFontEntry.getId())) {
                            arrayList3.add(next2);
                        }
                    } else {
                        it5 = it3;
                    }
                    it3 = it5;
                }
                ArrayList arrayList11 = arrayList3;
                arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList11, 10));
                it4 = arrayList11.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(((BundledFont) it4.next()).getName());
                }
                arrayList2 = arrayList4;
            } else {
                List<FontChoice> fontChoices2 = ((EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), workbenchState.currentMode())).getFontChoices();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(fontChoices2, 10));
                it = fontChoices2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((FontChoice) it.next()).getName());
                }
                arrayList2 = arrayList;
            }
            final List arrayList12 = arrayList2;
            workbenchState2 = workbenchState;
            Function0<Unit> function3 = function1;
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, C1364Dp.m8149constructorimpl(8.0f), ComposableLambdaKt.rememberComposableLambda(127102747, true, new Function3() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda76
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return DeviceSettingsScreensKt.FontLibraryScreen$lambda$168(workbenchState, arrayList10, list3, function1, mutableState, bundledFont, arrayList12, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 1);
            it2 = list.iterator();
            do {
                if (it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((BundledFont) next).getName(), FontLibraryScreen$lambda$147(mutableState)));
            bundledFont2 = (BundledFont) next;
            if (bundledFont2 == null) {
                composerStartRestartGroup.startReplaceGroup(941379863);
            } else {
                composerStartRestartGroup.startReplaceGroup(941379864);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*321@20108L18,321@20128L104,321@20090L142");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1783299838, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(mutableState);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda78
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DeviceSettingsScreensKt.FontLibraryScreen$lambda$173$lambda$171$lambda$170(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda78
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DeviceSettingsScreensKt.FontLibraryScreen$lambda$173$lambda$171$lambda$170(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EditorSheetsKt.SheetFrame("字体预览", (Function0) objRememberedValue2, null, false, ComposableLambdaKt.rememberComposableLambda(-336685541, true, new Function3() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda79
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return DeviceSettingsScreensKt.FontLibraryScreen$lambda$173$lambda$172(bundledFont2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 24582, 12);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function1 = function3;
        } else {
            workbenchState2 = state;
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda80
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return DeviceSettingsScreensKt.FontLibraryScreen$lambda$174(workbenchState2, function1, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final String FontLibraryScreen$lambda$147(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    static final MutableState FontLibraryScreen$lambda$146$lambda$145(BundledFont bundledFont, NoteDemoStep noteDemoStep) {
        String name = bundledFont.getName();
        if (!CollectionsKt.contains(CollectionsKt.listOf((Object[]) new String[]{"font_preview_info", "font_preview_samples"}), noteDemoStep != null ? noteDemoStep.getId() : null)) {
            name = null;
        }
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(name, null, 2, null);
    }

    static final Unit FontLibraryScreen$lambda$168(final WorkbenchState workbenchState, List list, List list2, Function0 function0, final MutableState mutableState, BundledFont bundledFont, List list3, ColumnScope ScrollPage, Composer composer, int i) {
        final List list4;
        boolean z;
        FontManager.ImportedFont importedFontEntry;
        String format;
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer, "C294@17591L509,298@18144L24,298@18225L37,298@18109L288,300@18468L25,300@18406L88,*303@18596L1358,317@19967L31:DeviceSettingsScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(127102747, i, -1, "com.example.xie.workbench.FontLibraryScreen.<anonymous> (DeviceSettingsScreens.kt:294)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 378750080, "C295@17789L10,295@17734L140,296@17976L37,296@17887L203:DeviceSettingsScreens.kt#o00eoc");
            String str = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            int i2 = 0;
            String str2 = "C101@5233L9:Row.kt#2w3rfo";
            String str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            String str4 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            LocalizedUiKt.m8673UiTextIbK3jfQ("字体库 · " + list2.size() + " 款", TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "font_manager_title"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), false, composer, 0, 0, 196604);
            ButtonKt.OutlinedButton(function0, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(50.0f), 0.0f, 2, null), "font_manager_import"), "font_manager_import", composer, 54), workbenchState.getCanManageFonts(), RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(15.0f)), null, null, null, null, null, ComposableSingletons$DeviceSettingsScreensKt.INSTANCE.m8579getLambda$2106599183$app(), composer, 805306368, 496);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            String fontQuery = workbenchState.getFontQuery();
            ComposerKt.sourceInformationMarkerStart(composer, 1886673619, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.FontLibraryScreen$lambda$168$lambda$156$lambda$155(workbenchState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            int i3 = 1;
            OutlinedTextFieldKt.OutlinedTextField(fontQuery, (Function1<? super String, Unit>) objRememberedValue, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "font_manager_search"), "font_manager_search", composer, 54), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$DeviceSettingsScreensKt.INSTANCE.getLambda$1770595253$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$DeviceSettingsScreensKt.INSTANCE.m8578getLambda$2037298317$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(14.0f)), (TextFieldColors) null, composer, 102236160, 12582912, 0, 6160056);
            Composer composer2 = composer;
            int i4 = 2;
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{"全部", "手写", "符号", "个人"});
            String fontFilter = workbenchState.getFontFilter();
            ComposerKt.sourceInformationMarkerStart(composer2, 1886683988, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
            boolean zChangedInstance2 = composer2.changedInstance(workbenchState);
            Object objRememberedValue2 = composer2.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceSettingsScreensKt.FontLibraryScreen$lambda$168$lambda$158$lambda$157(workbenchState, (String) obj);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.ChoiceChips(listListOf, fontFilter, (Function1) objRememberedValue2, null, false, composer2, 6, 24);
            if (list.isEmpty()) {
                composer2.startReplaceGroup(1886685872);
                ComposerKt.sourceInformation(composer2, "301@18527L21");
                ComponentsKt.EmptyState("没有匹配的字体", null, null, null, composer2, 6, 14);
            } else {
                composer2.startReplaceGroup(-1660660537);
            }
            composer2.endReplaceGroup();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final BundledFont bundledFont2 = (BundledFont) it.next();
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i3, null), "managed_font_" + bundledFont2.getName());
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                String str5 = str;
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str5);
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, centerVertically2, composer2, 54);
                String str6 = str4;
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str6);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i2));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierTestTag);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                String str7 = str3;
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str7);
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
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                String str8 = str2;
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str8);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -458191518, "C304@18780L298,309@19216L27,309@19205L247,312@19487L28,315@19889L51,312@19469L471:DeviceSettingsScreens.kt#o00eoc");
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_6 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(4.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_6, Alignment.INSTANCE.getStart(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str6);
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str7);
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
                Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1679784704, "C305@18918L10,305@18880L76,306@19022L10,306@18977L83:DeviceSettingsScreens.kt#o00eoc");
                str2 = str8;
                str = str5;
                str3 = str7;
                int i5 = i3;
                LocalizedUiKt.m8673UiTextIbK3jfQ(bundledFont2.getName(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), false, composer, 0, 12582912, 65534);
                LocalizedUiKt.m8673UiTextIbK3jfQ(bundledFont2.getDescription(), null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, i4, null), "font_manager_preview_" + bundledFont2.getName());
                ComposerKt.sourceInformationMarkerStart(composer, 677969108, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                boolean zChanged = composer.changed(mutableState) | composer.changed(bundledFont2);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda47
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DeviceSettingsScreensKt.m105x5a96d3e0(bundledFont2, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                Function0 function1 = (Function0) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (Intrinsics.areEqual(bundledFont2, bundledFont)) {
                    composer.startReplaceGroup(677971774);
                    ComposerKt.sourceInformation(composer, "310@19299L37");
                    modifierTestTag2 = NoteDemoControlsKt.noteDemoTarget(modifierTestTag2, "font_preview_action", composer, 48);
                } else {
                    composer.startReplaceGroup(677973126);
                }
                composer.endReplaceGroup();
                ButtonKt.TextButton(function1, modifierTestTag2, false, null, null, null, null, PaddingKt.m1441PaddingValuesYgX7TsA(C1364Dp.m8149constructorimpl(8.0f), C1364Dp.m8149constructorimpl(8.0f)), null, ComposableSingletons$DeviceSettingsScreensKt.INSTANCE.m8576getLambda$1549650186$app(), composer, 817889280, 380);
                ComposerKt.sourceInformationMarkerStart(composer, 677977781, "CC(remember):DeviceSettingsScreens.kt#9igjgp");
                boolean zChangedInstance3 = composer.changedInstance(workbenchState) | composer.changed(bundledFont2);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda48
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DeviceSettingsScreensKt.m106x69fa1ea0(workbenchState, bundledFont2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                Function0 function2 = (Function0) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "font_manager_action_" + bundledFont2.getName());
                if (workbenchState.getCanManageFonts()) {
                    list4 = list3;
                    if (!list4.contains(bundledFont2.getName()) && (workbenchState.currentMode() != CreationMode.FONDANT || ((importedFontEntry = FontManager.INSTANCE.entry(bundledFont2.getName())) != null && (format = importedFontEntry.getFormat()) != null && (!Intrinsics.areEqual(format, "gfont") ? 1 : 0) == i5))) {
                        z = true;
                    }
                    i4 = 2;
                    ButtonKt.FilledTonalButton(function2, modifierTestTag3, z, null, null, null, null, PaddingKt.m1441PaddingValuesYgX7TsA(C1364Dp.m8149constructorimpl(12.0f), C1364Dp.m8149constructorimpl(8.0f)), null, ComposableLambdaKt.rememberComposableLambda(-1639823477, true, new Function3() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda49
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return DeviceSettingsScreensKt.FontLibraryScreen$lambda$168$lambda$167$lambda$166$lambda$165(list4, bundledFont2, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composer, 54), composer, 817889280, 376);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    DividerKt.m2668HorizontalDivider9IZ8Weo(null, 0.0f, CloudColors.INSTANCE.m8558getLine0d7_KjU(), composer, KyberEngine.KyberPolyBytes, 3);
                    composer2 = composer;
                    i2 = 0;
                    str4 = str6;
                    i3 = 1;
                } else {
                    list4 = list3;
                }
                z = false;
                i4 = 2;
                ButtonKt.FilledTonalButton(function2, modifierTestTag3, z, null, null, null, null, PaddingKt.m1441PaddingValuesYgX7TsA(C1364Dp.m8149constructorimpl(12.0f), C1364Dp.m8149constructorimpl(8.0f)), null, ComposableLambdaKt.rememberComposableLambda(-1639823477, true, new Function3() { // from class: com.example.xie.workbench.DeviceSettingsScreensKt$$ExternalSyntheticLambda49
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return DeviceSettingsScreensKt.FontLibraryScreen$lambda$168$lambda$167$lambda$166$lambda$165(list4, bundledFont2, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer, 54), composer, 817889280, 376);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                DividerKt.m2668HorizontalDivider9IZ8Weo(null, 0.0f, CloudColors.INSTANCE.m8558getLine0d7_KjU(), composer, KyberEngine.KyberPolyBytes, 3);
                composer2 = composer;
                i2 = 0;
                str4 = str6;
                i3 = 1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FontLibraryScreen$lambda$168$lambda$156$lambda$155(WorkbenchState workbenchState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        workbenchState.setFontQuery(it);
        return Unit.INSTANCE;
    }

    static final Unit FontLibraryScreen$lambda$168$lambda$158$lambda$157(WorkbenchState workbenchState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        workbenchState.setFontFilter(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontLibraryScreen$lambda$168$lambda$167$lambda$166$lambda$161$lambda$160 */
    static final Unit m105x5a96d3e0(BundledFont bundledFont, MutableState mutableState) {
        mutableState.setValue(bundledFont.getName());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontLibraryScreen$lambda$168$lambda$167$lambda$166$lambda$163$lambda$162 */
    static final Unit m106x69fa1ea0(WorkbenchState workbenchState, BundledFont bundledFont) {
        workbenchState.useFont(bundledFont.getName());
        return Unit.INSTANCE;
    }

    static final Unit FontLibraryScreen$lambda$168$lambda$167$lambda$166$lambda$165(List list, BundledFont bundledFont, RowScope FilledTonalButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(FilledTonalButton, "$this$FilledTonalButton");
        ComposerKt.sourceInformation(composer, "C315@19891L47:DeviceSettingsScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1639823477, i, -1, "com.example.xie.workbench.FontLibraryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DeviceSettingsScreens.kt:315)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(list.contains(bundledFont.getName()) ? "已选" : "使用", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FontLibraryScreen$lambda$173$lambda$171$lambda$170(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit FontLibraryScreen$lambda$173$lambda$172(BundledFont bundledFont, ColumnScope SheetFrame, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C322@20142L80:DeviceSettingsScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-336685541, i, -1, "com.example.xie.workbench.FontLibraryScreen.<anonymous>.<anonymous> (DeviceSettingsScreens.kt:322)");
            }
            FontGlyphPreviewKt.FontManagerPreview(bundledFont, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "font_manager_preview"), composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
