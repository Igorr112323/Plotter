package com.example.xie.workbench.fondant;

import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.RadioButtonKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.RotateKt;
import androidx.compose.p000ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.Role;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.Glyph;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.tom_roush.pdfbox.pdmodel.interactive.action.PDWindowsLaunchParams;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: FondantFontPicker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\u001aG\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u000bH\u0001¢\u0006\u0002\u0010\f¨\u0006\r²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\bX\u008a\u008e\u0002²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u008a\u0084\u0002"}, m444d2 = {"FondantFontPicker", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "catalog", "", "Lcom/example/xie/workbench/fondant/FondantFiles$FontEntry;", "reference", "", "name", "onSelect", "Lkotlin/Function1;", "(Lcom/example/xie/workbench/WorkbenchState;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app", PDWindowsLaunchParams.OPERATION_OPEN, "", "search", "typeface", "Landroid/graphics/Typeface;"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class FondantFontPickerKt {
    static final Unit FondantFontPicker$lambda$30(WorkbenchState workbenchState, List list, String str, String str2, Function1 function1, int i, Composer composer, int i2) {
        FondantFontPicker(workbenchState, list, str, str2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FondantFontPicker(final WorkbenchState state, final List<FondantFiles.FontEntry> catalog, final String reference, final String name, final Function1<? super FondantFiles.FontEntry, Unit> onSelect, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        Intrinsics.checkNotNullParameter(reference, "reference");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Composer composerStartRestartGroup = composer.startRestartGroup(-285790293);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FondantFontPicker)N(state,catalog,reference,name,onSelect)31@1306L23,31@1290L39,32@1364L20,32@1348L36,33@1389L2523:FondantFontPicker.kt#pfrg1e");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(catalog) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changed(reference) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(name) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onSelect) ? 16384 : 8192;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-285790293, i2, -1, "com.example.xie.workbench.fondant.FondantFontPicker (FondantFontPicker.kt:30)");
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 233441954, "CC(remember):FondantFontPicker.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fondant.FondantFontPickerKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, composerStartRestartGroup, 48);
            Object[] objArr2 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 233443807, "CC(remember):FondantFontPicker.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fondant.FondantFontPickerKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue2, composerStartRestartGroup, 48);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1899996205, "C34@1555L10,34@1523L102,35@1634L2272:FondantFontPicker.kt#pfrg1e");
            LocalizedUiKt.m8673UiTextIbK3jfQ("选择字体", TestTagKt.testTag(Modifier.INSTANCE, "fondant_font_label"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleSmall(), false, composerStartRestartGroup, 54, 0, 196604);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1708994609, "C36@1684L12,36@1772L24,36@1797L195,36@1669L323,40@2045L12,40@2112L1784,40@2001L1895:FondantFontPicker.kt#pfrg1e");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1717698579, "CC(remember):FondantFontPicker.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(mutableState);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fondant.FondantFontPickerKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FondantFontPickerKt.FondantFontPicker$lambda$29$lambda$28$lambda$9$lambda$8(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ButtonKt.OutlinedButton((Function0) objRememberedValue3, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "fondant_choose_font"), "翻糖字体按钮", composerStartRestartGroup, 54), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1802239537, true, new Function3() { // from class: com.example.xie.workbench.fondant.FondantFontPickerKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FondantFontPickerKt.FondantFontPicker$lambda$29$lambda$28$lambda$10(name, mutableState, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
            boolean zFondantFontPicker$lambda$2 = FondantFontPicker$lambda$2(mutableState);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1717687027, "CC(remember):FondantFontPicker.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(mutableState);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.fondant.FondantFontPickerKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FondantFontPickerKt.FondantFontPicker$lambda$29$lambda$28$lambda$12$lambda$11(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            AndroidMenu_androidKt.m2337DropdownMenuIlH_yew(zFondantFontPicker$lambda$2, (Function0) objRememberedValue4, SizeKt.m1481heightInVpY3zN4$default(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(320.0f)), 0.0f, C1364Dp.m8149constructorimpl(420.0f), 1, null), 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1146614652, true, new Function3() { // from class: com.example.xie.workbench.fondant.FondantFontPickerKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FondantFontPickerKt.FondantFontPicker$lambda$29$lambda$28$lambda$27(mutableState2, catalog, state, onSelect, mutableState, reference, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, KyberEngine.KyberPolyBytes, 48, 2040);
            composer2 = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fondant.FondantFontPickerKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FondantFontPickerKt.FondantFontPicker$lambda$30(state, catalog, reference, name, onSelect, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean FondantFontPicker$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FondantFontPicker$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String FondantFontPicker$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    static final Unit FondantFontPicker$lambda$29$lambda$28$lambda$9$lambda$8(MutableState mutableState) {
        FondantFontPicker$lambda$3(mutableState, !FondantFontPicker$lambda$2(mutableState));
        return Unit.INSTANCE;
    }

    static final Unit FondantFontPicker$lambda$29$lambda$28$lambda$10(String str, MutableState mutableState, RowScope OutlinedButton, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C37@1811L57,38@1974L7,38@1881L101:FondantFontPicker.kt#pfrg1e");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(OutlinedButton) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1802239537, i2, -1, "com.example.xie.workbench.fondant.FondantFontPicker.<anonymous>.<anonymous>.<anonymous> (FondantFontPicker.kt:37)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, RowScope.weight$default(OutlinedButton, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, null, false, composer, 0, 12585984, 122876);
            Glyph glyph = Glyph.CHEVRON_DOWN;
            Modifier modifierRotate = RotateKt.rotate(Modifier.INSTANCE, FondantFontPicker$lambda$2(mutableState) ? 180.0f : 0.0f);
            ProvidableCompositionLocal<Color> localContentColor = ContentColorKt.getLocalContentColor();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localContentColor);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.m8572Symbolcf5BqRc(glyph, modifierRotate, ((Color) objConsume).m5376unboximpl(), null, composer, 6, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit FondantFontPicker$lambda$29$lambda$28$lambda$12$lambda$11(MutableState mutableState) {
        FondantFontPicker$lambda$3(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit FondantFontPicker$lambda$29$lambda$28$lambda$27(final MutableState mutableState, List list, final WorkbenchState workbenchState, final Function1 function1, final MutableState mutableState2, final String str, ColumnScope DropdownMenu, Composer composer, int i) {
        ArrayList arrayList;
        Composer composer2;
        Intrinsics.checkNotNullParameter(DropdownMenu, "$this$DropdownMenu");
        ComposerKt.sourceInformation(composer, "C41@2122L1764:FondantFontPicker.kt#pfrg1e");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1146614652, i, -1, "com.example.xie.workbench.fondant.FondantFontPicker.<anonymous>.<anonymous>.<anonymous> (FondantFontPicker.kt:41)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -1862294787, "C42@2217L11,42@2192L155,45@2563L1313,45@2481L1395:FondantFontPicker.kt#pfrg1e");
            String strFondantFontPicker$lambda$6 = FondantFontPicker$lambda$6(mutableState);
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m1449paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(12.0f), 0.0f, 2, null), "fondant_font_search");
            ComposerKt.sourceInformationMarkerStart(composer, -614264227, "CC(remember):FondantFontPicker.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.fondant.FondantFontPickerKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FondantFontPickerKt.m238x4301fbf6(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(strFondantFontPicker$lambda$6, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$FondantFontPickerKt.INSTANCE.getLambda$1113683468$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573248, 12582912, 0, 8257464);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (StringsKt.contains((CharSequence) ((FondantFiles.FontEntry) obj).getName(), (CharSequence) FondantFontPicker$lambda$6(mutableState), true)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = arrayList2;
            if (arrayList3.isEmpty()) {
                composer.startReplaceGroup(-614256671);
                ComposerKt.sourceInformation(composer, "44@2453L15");
                arrayList = arrayList3;
                LocalizedUiKt.m8673UiTextIbK3jfQ("没有匹配的字体", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
                composer2 = composer;
            } else {
                arrayList = arrayList3;
                composer2 = composer;
                composer2.startReplaceGroup(-1864522448);
            }
            composer2.endReplaceGroup();
            Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(320.0f)), C1364Dp.m8149constructorimpl(280.0f)), "fondant_font_gallery");
            ComposerKt.sourceInformationMarkerStart(composer2, -614251853, "CC(remember):FondantFontPicker.kt#9igjgp");
            final ArrayList arrayList4 = arrayList;
            boolean zChangedInstance = composer2.changedInstance(arrayList4) | composer2.changedInstance(workbenchState) | composer2.changed(function1) | composer2.changed(mutableState2) | composer2.changed(str);
            Object objRememberedValue2 = composer2.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Function1 function2 = new Function1() { // from class: com.example.xie.workbench.fondant.FondantFontPickerKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return FondantFontPickerKt.m239xdf985436(arrayList4, workbenchState, function1, mutableState2, str, (LazyListScope) obj2);
                    }
                };
                composer2.updateRememberedValue(function2);
                objRememberedValue2 = function2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            LazyDslKt.LazyColumn(modifierTestTag2, null, null, false, null, null, null, false, null, (Function1) objRememberedValue2, composer, 6, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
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

    /* JADX INFO: renamed from: FondantFontPicker$lambda$29$lambda$28$lambda$27$lambda$26$lambda$14$lambda$13 */
    static final Unit m238x4301fbf6(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FondantFontPicker$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24 */
    static final Unit m239xdf985436(final List list, final WorkbenchState workbenchState, final Function1 function1, final MutableState mutableState, final String str, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final Function1 function2 = new Function1() { // from class: com.example.xie.workbench.fondant.FondantFontPickerKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FondantFontPickerKt.m240x2af1c134((FondantFiles.FontEntry) obj);
            }
        };
        final C1957x8843d11 c1957x8843d11 = new Function1() { // from class: com.example.xie.workbench.fondant.FondantFontPickerKt$FondantFontPicker$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(FondantFiles.FontEntry fontEntry) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((FondantFiles.FontEntry) obj);
            }
        };
        LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.example.xie.workbench.fondant.FondantFontPickerKt$FondantFontPicker$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function2.invoke(list.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.xie.workbench.fondant.FondantFontPickerKt$FondantFontPicker$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return c1957x8843d11.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.xie.workbench.fondant.FondantFontPickerKt$FondantFontPicker$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final FondantFiles.FontEntry fontEntry = (FondantFiles.FontEntry) list.get(i);
                composer.startReplaceGroup(-1427926865);
                ComposerKt.sourceInformation(composer, "CN(entry)*47@2705L100,47@2660L145,48@2889L28,48@2826L978,59@3825L19:FondantFontPicker.kt#pfrg1e");
                String reference = fontEntry.getReference();
                ComposerKt.sourceInformationMarkerStart(composer, 1062317352, "CC(remember):FondantFontPicker.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(workbenchState) | composer.changed(fontEntry);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = (Function2) new FondantFontPickerKt$FondantFontPicker$1$1$4$1$2$1$2$typeface$2$1(workbenchState, fontEntry, null);
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                final State stateProduceState = SnapshotStateKt.produceState((Object) null, reference, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue, composer, 6);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Role roleM7361boximpl = Role.m7361boximpl(Role.INSTANCE.m7373getRadioButtono7Vup1c());
                ComposerKt.sourceInformationMarkerStart(composer, 1062323168, "CC(remember):FondantFontPicker.kt#9igjgp");
                boolean zChanged = composer.changed(function1) | composer.changed(fontEntry) | composer.changed(mutableState);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    final Function1 function3 = function1;
                    final MutableState mutableState2 = mutableState;
                    objRememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.example.xie.workbench.fondant.FondantFontPickerKt$FondantFontPicker$1$1$4$1$2$1$2$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            function3.invoke(fontEntry);
                            FondantFontPickerKt.FondantFontPicker$lambda$3(mutableState2, false);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierM1449paddingVpY3zN4$default = PaddingKt.m1449paddingVpY3zN4$default(ClickableKt.m928clickableoSLSa3U$default(modifierFillMaxWidth$default, false, null, roleM7361boximpl, null, (Function0) objRememberedValue2, 11, null), 0.0f, C1364Dp.m8149constructorimpl(10.0f), 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1449paddingVpY3zN4$default);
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
                ComposerKt.sourceInformationMarkerStart(composer, 1593951484, "C49@2969L152,50@3168L11,51@3269L513,51@3223L559:FondantFontPicker.kt#pfrg1e");
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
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
                ComposerKt.sourceInformationMarkerStart(composer, -193535342, "C49@2973L52,49@3082L10,49@3026L94:FondantFontPicker.kt#pfrg1e");
                RadioButtonKt.RadioButton(Intrinsics.areEqual(str, fontEntry.getReference()), null, null, false, null, null, composer, 48, 60);
                LocalizedUiKt.m8673UiTextIbK3jfQ(fontEntry.getName(), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), false, composer, 0, 12582912, 65532);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                final int iM5420toArgb8_81llA = ColorKt.m5420toArgb8_81llA(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface());
                Modifier modifierM1479height3ABfNKs = SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(44.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 1436900411, "CC(remember):FondantFontPicker.kt#9igjgp");
                boolean zChanged2 = composer.changed(stateProduceState) | composer.changed(iM5420toArgb8_81llA);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = (Function1) new Function1<DrawScope, Unit>() { // from class: com.example.xie.workbench.fondant.FondantFontPickerKt$FondantFontPicker$1$1$4$1$2$1$2$2$2$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                            invoke2(drawScope);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(DrawScope Canvas) {
                            Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
                            Typeface typefaceM241x5a6115d0 = FondantFontPickerKt.m241x5a6115d0(stateProduceState);
                            if (typefaceM241x5a6115d0 == null) {
                                return;
                            }
                            Paint paint = new Paint(1);
                            int i4 = iM5420toArgb8_81llA;
                            paint.setTypeface(typefaceM241x5a6115d0);
                            paint.setColor(i4);
                            paint.setTextSize(Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(28.0f)));
                            float fMeasureText = paint.measureText("12AB你好！");
                            if (fMeasureText > Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32))) {
                                paint.setTextSize(paint.getTextSize() * (Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) / fMeasureText));
                            }
                            AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas()).drawText("12AB你好！", 0.0f, ((Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) - paint.ascent()) - paint.descent()) / 2.0f, paint);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                CanvasKt.Canvas(modifierM1479height3ABfNKs, (Function1) objRememberedValue3, composer, 6);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                DividerKt.m2668HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composer, 0, 7);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FondantFontPicker$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$lambda$16 */
    static final Object m240x2af1c134(FondantFiles.FontEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getReference();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: FondantFontPicker$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$18 */
    public static final Typeface m241x5a6115d0(State<? extends Typeface> state) {
        return state.getValue();
    }
}
