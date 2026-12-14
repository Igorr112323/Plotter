package com.example.xie.workbench;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.RotateKt;
import androidx.compose.p000ui.focus.FocusRequester;
import androidx.compose.p000ui.focus.FocusRequesterModifierKt;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.platform.WindowInfo;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.text.style.TextOverflow;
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
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: TemplateManagerDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0006\u001a\u001d\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001d\u0010\t\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0006¨\u0006\n²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\fX\u008a\u008e\u0002²\u0006\f\u0010\u0010\u001a\u0004\u0018\u00010\u000eX\u008a\u008e\u0002"}, m444d2 = {"TemplateManagerDialog", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "mode", "Lcom/example/xie/workbench/CreationMode;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Landroidx/compose/runtime/Composer;I)V", "TemplateSelection", "TemplateNewNameDialog", "TemplateNewNameForm", "app", "expanded", "", "name", "", "submitted", "saveError"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class TemplateManagerDialogKt {
    static final Unit TemplateManagerDialog$lambda$15(WorkbenchState workbenchState, CreationMode creationMode, int i, Composer composer, int i2) {
        TemplateManagerDialog(workbenchState, creationMode, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TemplateNewNameDialog$lambda$41(WorkbenchState workbenchState, CreationMode creationMode, int i, Composer composer, int i2) {
        TemplateNewNameDialog(workbenchState, creationMode, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TemplateNewNameForm$lambda$65(WorkbenchState workbenchState, CreationMode creationMode, int i, Composer composer, int i2) {
        TemplateNewNameForm(workbenchState, creationMode, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TemplateSelection$lambda$34(WorkbenchState workbenchState, CreationMode creationMode, int i, Composer composer, int i2) {
        TemplateSelection(workbenchState, creationMode, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TemplateManagerDialog(final WorkbenchState state, final CreationMode mode, Composer composer, final int i) {
        int i2;
        Object next;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1398779410);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TemplateManagerDialog)N(state,mode)51@2397L7,53@2516L32,55@2628L1608,52@2473L1763:TemplateManagerDialog.kt#o00eoc");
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
                ComposerKt.traceEventStart(-1398779410, i2, -1, "com.example.xie.workbench.TemplateManagerDialog (TemplateManagerDialog.kt:49)");
            }
            Iterator<T> it = state.templateOptions(mode).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                int id = ((DemoTask) next).getId();
                Integer selectedTemplateId = state.getSelectedTemplateId();
                if (selectedTemplateId != null && id == selectedTemplateId.intValue()) {
                    break;
                }
            }
            final DemoTask demoTask = (DemoTask) next;
            composerStartRestartGroup.startReplaceGroup(97757127);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*51@2424L7");
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<WindowInfo> localWindowInfo = CompositionLocalsKt.getLocalWindowInfo();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localWindowInfo);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final float fM8149constructorimpl = C1364Dp.m8149constructorimpl(((Density) objConsume).mo1031toDpu2uoSUM((int) (((WindowInfo) objConsume2).mo7315getContainerSizeYbymL2g() & BodyPartID.bodyIdMax)) * 0.85f);
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 97761454, "CC(remember):TemplateManagerDialog.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(state);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TemplateManagerDialogKt.TemplateManagerDialog$lambda$3$lambda$2(state);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            NoteDemoControlsKt.NoteDemoDialog((Function0) objRememberedValue, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(2042771522, true, new Function2() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TemplateManagerDialogKt.TemplateManagerDialog$lambda$14(fM8149constructorimpl, state, mode, demoTask, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TemplateManagerDialogKt.TemplateManagerDialog$lambda$15(state, mode, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit TemplateManagerDialog$lambda$3$lambda$2(WorkbenchState workbenchState) {
        workbenchState.closeTemplateManager();
        return Unit.INSTANCE;
    }

    static final Unit TemplateManagerDialog$lambda$14(float f, final WorkbenchState workbenchState, final CreationMode creationMode, final DemoTask demoTask, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C60@2859L1371,56@2638L1592:TemplateManagerDialog.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2042771522, i, -1, "com.example.xie.workbench.TemplateManagerDialog.<anonymous> (TemplateManagerDialog.kt:56)");
            }
            SurfaceKt.m3198SurfaceT9BRK9s(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth(SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C1364Dp.m8149constructorimpl(440.0f), 1, null), 0.92f), 0.0f, f, 1, null), "template_manager_dialog"), RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(24.0f)), CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1606112505, true, new Function2() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TemplateManagerDialogKt.TemplateManagerDialog$lambda$14$lambda$13(workbenchState, creationMode, demoTask, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12583296, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TemplateManagerDialog$lambda$14$lambda$13(final WorkbenchState workbenchState, CreationMode creationMode, DemoTask demoTask, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C62@2921L21,61@2873L1347:TemplateManagerDialog.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1606112505, i, -1, "com.example.xie.workbench.TemplateManagerDialog.<anonymous>.<anonymous> (TemplateManagerDialog.kt:61)");
            }
            Modifier modifierM1447padding3ABfNKs = PaddingKt.m1447padding3ABfNKs(ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), C1364Dp.m8149constructorimpl(20.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(14.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -1892195445, "C65@3059L408,71@3484L30,72@3531L511:TemplateManagerDialog.kt#o00eoc");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 595563903, "C66@3212L10,66@3158L76,67@3266L32,67@3255L194:TemplateManagerDialog.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ("模版", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleLarge(), false, composer, 6, 0, 196604);
            ComposerKt.sourceInformationMarkerStart(composer, 1404688257, "CC(remember):TemplateManagerDialog.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TemplateManagerDialogKt.m225xfbfcdc30(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "close_template_manager"), false, null, null, null, ComposableSingletons$TemplateManagerDialogKt.INSTANCE.getLambda$1152188799$app(), composer, 1572912, 60);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TemplateSelection(workbenchState, creationMode, composer, 0);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default2);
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
            Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1181591333, "C73@3708L20,73@3730L74,73@3634L170,76@3946L78,76@3825L199:TemplateManagerDialog.kt#o00eoc");
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "template_manager_new"), "新建", composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, 730855266, "CC(remember):TemplateManagerDialog.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(workbenchState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TemplateManagerDialogKt.m224x51f5ba64(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("新建", modifierNoteDemoTarget, false, false, (Function0) objRememberedValue2, composer, 6, 12);
            Modifier modifierTestTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "template_manager_delete");
            boolean z = demoTask != null;
            ComposerKt.sourceInformationMarkerStart(composer, 730862182, "CC(remember):TemplateManagerDialog.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(workbenchState);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TemplateManagerDialogKt.m223xa9404a63(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Composer composer2 = composer;
            ComponentsKt.SecondaryButton("删除", modifierTestTag, true, z, (Function0) objRememberedValue3, composer2, 390, 0);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (workbenchState.getStorageError() != null) {
                composer2.startReplaceGroup(-1891203694);
                ComposerKt.sourceInformation(composer2, "81@4167L10,81@4113L75");
                LocalizedUiKt.m8673UiTextIbK3jfQ("保存失败，请重试", null, CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, 390, 0, 196602);
                composer2 = composer;
            } else {
                composer2.startReplaceGroup(-1895266523);
            }
            composer2.endReplaceGroup();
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
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: TemplateManagerDialog$lambda$14$lambda$13$lambda$12$lambda$6$lambda$5$lambda$4 */
    static final Unit m225xfbfcdc30(WorkbenchState workbenchState) {
        workbenchState.closeTemplateManager();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: TemplateManagerDialog$lambda$14$lambda$13$lambda$12$lambda$11$lambda$8$lambda$7 */
    static final Unit m224x51f5ba64(WorkbenchState workbenchState) {
        workbenchState.requestNewTemplate();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: TemplateManagerDialog$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9 */
    static final Unit m223xa9404a63(WorkbenchState workbenchState) {
        workbenchState.deleteSelectedTemplate();
        return Unit.INSTANCE;
    }

    private static final void TemplateSelection(final WorkbenchState workbenchState, final CreationMode creationMode, Composer composer, final int i) {
        int i2;
        Object next;
        Composer composerStartRestartGroup = composer.startRestartGroup(2117820183);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TemplateSelection)N(state,mode)92@4470L40,93@4550L10,93@4515L57,94@4577L2081:TemplateManagerDialog.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(creationMode.ordinal()) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2117820183, i2, -1, "com.example.xie.workbench.TemplateSelection (TemplateManagerDialog.kt:89)");
            }
            final List<DemoTask> listTemplateOptions = workbenchState.templateOptions(creationMode);
            Iterator<T> it = listTemplateOptions.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                int id = ((DemoTask) next).getId();
                Integer selectedTemplateId = workbenchState.getSelectedTemplateId();
                if (selectedTemplateId != null && id == selectedTemplateId.intValue()) {
                    break;
                }
            }
            final DemoTask demoTask = (DemoTask) next;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -589295041, "CC(remember):TemplateManagerDialog.kt#9igjgp");
            boolean z = (i2 & 112) == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            LocalizedUiKt.m8673UiTextIbK3jfQ("选择模版", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleSmall(), false, composerStartRestartGroup, 6, 0, 196606);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1244458720, "C95@4716L1506,122@6261L36,123@6389L20,121@6231L421:TemplateManagerDialog.kt#o00eoc");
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -72997851, "C99@5000L22,103@5253L42,97@4797L45,104@5311L238,96@4755L794,108@5615L20,108@5703L509,108@5562L650:TemplateManagerDialog.kt#o00eoc");
            boolean z2 = !listTemplateOptions.isEmpty();
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(52.0f), 0.0f, 2, null), "template_manager_select"), "已有模版", composerStartRestartGroup, 54);
            PaddingValues paddingValuesM1441PaddingValuesYgX7TsA = PaddingKt.m1441PaddingValuesYgX7TsA(C1364Dp.m8149constructorimpl(12.0f), C1364Dp.m8149constructorimpl(8.0f));
            RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(13.0f));
            BorderStroke borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
            ButtonColors buttonColorsM2402outlinedButtonColorsro_MJ88 = ButtonDefaults.INSTANCE.m2402outlinedButtonColorsro_MJ88(0L, CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 48, 13);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -556544166, "CC(remember):TemplateManagerDialog.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(listTemplateOptions) | composerStartRestartGroup.changed(mutableState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TemplateManagerDialogKt.TemplateSelection$lambda$33$lambda$30$lambda$21$lambda$20(listTemplateOptions, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierNoteDemoTarget, z2, roundedCornerShapeM1755RoundedCornerShape0680j_4, buttonColorsM2402outlinedButtonColorsro_MJ88, null, borderStrokeM919BorderStrokecXLIe8U, paddingValuesM1441PaddingValuesYgX7TsA, null, ComposableLambdaKt.rememberComposableLambda(-1049384133, true, new Function3() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TemplateManagerDialogKt.TemplateSelection$lambda$33$lambda$30$lambda$22(demoTask, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 819462144, 288);
            boolean zTemplateSelection$lambda$18 = TemplateSelection$lambda$18(mutableState);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -556518015, "CC(remember):TemplateManagerDialog.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(mutableState);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TemplateManagerDialogKt.TemplateSelection$lambda$33$lambda$30$lambda$24$lambda$23(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            AndroidMenu_androidKt.m2337DropdownMenuIlH_yew(zTemplateSelection$lambda$18, (Function0) objRememberedValue3, SizeKt.m1500widthInVpY3zN4$default(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C1364Dp.m8149constructorimpl(280.0f), 1, null), 0.0f, C1364Dp.m8149constructorimpl(320.0f), 1, null), 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-149064344, true, new Function3() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TemplateManagerDialogKt.TemplateSelection$lambda$33$lambda$30$lambda$29(listTemplateOptions, workbenchState, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, KyberEngine.KyberPolyBytes, 48, 2040);
            composerStartRestartGroup = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 791187703, "CC(remember):TemplateManagerDialog.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(workbenchState);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TemplateManagerDialogKt.TemplateSelection$lambda$33$lambda$32$lambda$31(workbenchState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            Function0 function0 = (Function0) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ButtonKt.Button(function0, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(52.0f), 0.0f, 2, null), "template_manager_confirm"), "确认", composerStartRestartGroup, 54), demoTask != null, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(13.0f)), null, null, null, PaddingKt.m1440PaddingValues0680j_4(C1364Dp.m8149constructorimpl(12.0f)), null, ComposableSingletons$TemplateManagerDialogKt.INSTANCE.m8602getLambda$1472333501$app(), composerStartRestartGroup, 817889280, 368);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TemplateManagerDialogKt.TemplateSelection$lambda$34(workbenchState, creationMode, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean TemplateSelection$lambda$18(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TemplateSelection$lambda$19(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit TemplateSelection$lambda$33$lambda$30$lambda$21$lambda$20(List list, MutableState mutableState) {
        if (!list.isEmpty()) {
            TemplateSelection$lambda$19(mutableState, true);
        }
        return Unit.INSTANCE;
    }

    static final Unit TemplateSelection$lambda$33$lambda$30$lambda$22(DemoTask demoTask, RowScope OutlinedButton, Composer composer, int i) {
        int i2;
        String title;
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C105@5329L125,106@5471L64:TemplateManagerDialog.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(OutlinedButton) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1049384133, i2, -1, "com.example.xie.workbench.TemplateSelection.<anonymous>.<anonymous>.<anonymous> (TemplateManagerDialog.kt:105)");
            }
            if (demoTask == null || (title = demoTask.getTitle()) == null) {
                title = "暂无模版";
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(title, RowScope.weight$default(OutlinedButton, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8085getEllipsisgIe3tQ8(), false, 1, 0, null, null, demoTask == null, composer, 0, 3120, 120828);
            ComponentsKt.m8572Symbolcf5BqRc(Glyph.CHEVRON, RotateKt.rotate(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(18.0f)), 90.0f), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), null, composer, 438, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TemplateSelection$lambda$33$lambda$30$lambda$24$lambda$23(MutableState mutableState) {
        TemplateSelection$lambda$19(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit TemplateSelection$lambda$33$lambda$30$lambda$29(List list, final WorkbenchState workbenchState, final MutableState mutableState, ColumnScope DropdownMenu, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(DropdownMenu, "$this$DropdownMenu");
        ComposerKt.sourceInformation(composer2, "C*111@5818L86,112@5940L132,110@5769L411:TemplateManagerDialog.kt#o00eoc");
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-149064344, i, -1, "com.example.xie.workbench.TemplateSelection.<anonymous>.<anonymous>.<anonymous> (TemplateManagerDialog.kt:109)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final DemoTask demoTask = (DemoTask) it.next();
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1803750751, true, new Function2() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TemplateManagerDialogKt.m226x8857869c(demoTask, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, 2106432851, "CC(remember):TemplateManagerDialog.kt#9igjgp");
                boolean zChangedInstance = composer2.changedInstance(workbenchState) | composer2.changedInstance(demoTask) | composer2.changed(mutableState);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TemplateManagerDialogKt.m227x58c311bb(workbenchState, demoTask, mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                AndroidMenu_androidKt.DropdownMenuItem(composableLambdaRememberComposableLambda, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "template_option_" + demoTask.getId()), null, null, false, null, null, null, composer2, 6, 504);
                composer2 = composer;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: TemplateSelection$lambda$33$lambda$30$lambda$29$lambda$28$lambda$25 */
    static final Unit m226x8857869c(DemoTask demoTask, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C111@5820L82:TemplateManagerDialog.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1803750751, i, -1, "com.example.xie.workbench.TemplateSelection.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TemplateManagerDialog.kt:111)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(demoTask.getTitle(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8085getEllipsisgIe3tQ8(), false, 2, 0, null, null, false, composer, 0, 12586032, 120830);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: TemplateSelection$lambda$33$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26 */
    static final Unit m227x58c311bb(WorkbenchState workbenchState, DemoTask demoTask, MutableState mutableState) {
        workbenchState.selectTemplate(Integer.valueOf(demoTask.getId()));
        TemplateSelection$lambda$19(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit TemplateSelection$lambda$33$lambda$32$lambda$31(WorkbenchState workbenchState) {
        workbenchState.confirmTemplateSelection();
        return Unit.INSTANCE;
    }

    public static final void TemplateNewNameDialog(final WorkbenchState state, final CreationMode mode, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Composer composerStartRestartGroup = composer.startRestartGroup(1395938448);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TemplateNewNameDialog)N(state,mode)135@6784L7,137@6903L29,139@7012L396,136@6860L548:TemplateManagerDialog.kt#o00eoc");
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
                ComposerKt.traceEventStart(1395938448, i2, -1, "com.example.xie.workbench.TemplateNewNameDialog (TemplateManagerDialog.kt:134)");
            }
            composerStartRestartGroup.startReplaceGroup(1467055561);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*135@6811L7");
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<WindowInfo> localWindowInfo = CompositionLocalsKt.getLocalWindowInfo();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localWindowInfo);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final float fM8149constructorimpl = C1364Dp.m8149constructorimpl(((Density) objConsume).mo1031toDpu2uoSUM((int) (((WindowInfo) objConsume2).mo7315getContainerSizeYbymL2g() & BodyPartID.bodyIdMax)) * 0.85f);
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1467059885, "CC(remember):TemplateManagerDialog.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(state);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TemplateManagerDialogKt.TemplateNewNameDialog$lambda$37$lambda$36(state);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            NoteDemoControlsKt.NoteDemoDialog((Function0) objRememberedValue, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(542522084, true, new Function2() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TemplateManagerDialogKt.TemplateNewNameDialog$lambda$40(fM8149constructorimpl, state, mode, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TemplateManagerDialogKt.TemplateNewNameDialog$lambda$41(state, mode, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit TemplateNewNameDialog$lambda$37$lambda$36(WorkbenchState workbenchState) {
        workbenchState.cancelNewTemplate();
        return Unit.INSTANCE;
    }

    static final Unit TemplateNewNameDialog$lambda$40(float f, final WorkbenchState workbenchState, final CreationMode creationMode, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C144@7244L158,140@7022L380:TemplateManagerDialog.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(542522084, i, -1, "com.example.xie.workbench.TemplateNewNameDialog.<anonymous> (TemplateManagerDialog.kt:140)");
            }
            SurfaceKt.m3198SurfaceT9BRK9s(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth(SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C1364Dp.m8149constructorimpl(440.0f), 1, null), 0.92f), 0.0f, f, 1, null), "template_new_name_dialog"), RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(24.0f)), CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1188605353, true, new Function2() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TemplateManagerDialogKt.TemplateNewNameDialog$lambda$40$lambda$39(workbenchState, creationMode, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12583296, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TemplateNewNameDialog$lambda$40$lambda$39(WorkbenchState workbenchState, CreationMode creationMode, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C145@7289L21,145@7258L134:TemplateManagerDialog.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1188605353, i, -1, "com.example.xie.workbench.TemplateNewNameDialog.<anonymous>.<anonymous> (TemplateManagerDialog.kt:145)");
            }
            Modifier modifierM1447padding3ABfNKs = PaddingKt.m1447padding3ABfNKs(ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), C1364Dp.m8149constructorimpl(24.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1901412004, "C146@7346L32:TemplateManagerDialog.kt#o00eoc");
            TemplateNewNameForm(workbenchState, creationMode, composer, 0);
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

    private static final void TemplateNewNameForm(final WorkbenchState workbenchState, final CreationMode creationMode, Composer composer, final int i) {
        int i2;
        String strTemplateNewNameForm$lambda$52;
        Composer composerStartRestartGroup = composer.startRestartGroup(1781940692);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TemplateNewNameForm)N(state,mode)154@7540L22,154@7517L45,155@7607L25,155@7584L48,156@7677L33,156@7654L56,157@7727L29,160@7892L1296:TemplateManagerDialog.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(creationMode.ordinal()) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1781940692, i2, -1, "com.example.xie.workbench.TemplateNewNameForm (TemplateManagerDialog.kt:153)");
            }
            Object[] objArr = {creationMode};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1246941974, "CC(remember):TemplateManagerDialog.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, composerStartRestartGroup, 48);
            Object[] objArr2 = {creationMode};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1246939827, "CC(remember):TemplateManagerDialog.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue2, composerStartRestartGroup, 48);
            Object[] objArr3 = {creationMode};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1246937579, "CC(remember):TemplateManagerDialog.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) objRememberedValue3, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1246935983, "CC(remember):TemplateManagerDialog.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new FocusRequester();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final FocusRequester focusRequester = (FocusRequester) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final String strError = TemplateNameValidation.INSTANCE.error(TemplateNewNameForm$lambda$44(mutableState));
            if (TemplateNewNameForm$lambda$48(mutableState2)) {
                strTemplateNewNameForm$lambda$52 = strError == null ? TemplateNewNameForm$lambda$52(mutableState3) : strError;
            } else {
                strTemplateNewNameForm$lambda$52 = null;
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(14.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            final String str = strTemplateNewNameForm$lambda$52;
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1620791135, "C161@7995L10,161@7960L57,164@8099L31,162@8026L561,175@8596L586:TemplateManagerDialog.kt#o00eoc");
            ComposableLambda composableLambdaRememberComposableLambda = null;
            LocalizedUiKt.m8673UiTextIbK3jfQ("新建模版", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleLarge(), false, composerStartRestartGroup, 6, 0, 196606);
            String strTemplateNewNameForm$lambda$44 = TemplateNewNameForm$lambda$44(mutableState);
            Modifier modifierTestTag = TestTagKt.testTag(FocusRequesterModifierKt.focusRequester(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), focusRequester), "template_new_name");
            RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(13.0f));
            boolean z = str != null;
            if (str == null) {
                composerStartRestartGroup.startReplaceGroup(1621259574);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1621259575);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*172@8500L62");
                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1414625600, true, new Function2() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TemplateManagerDialogKt.TemplateNewNameForm$lambda$64$lambda$56$lambda$55(str, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                composerStartRestartGroup.endReplaceGroup();
            }
            ComposableLambda composableLambda = composableLambdaRememberComposableLambda;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -917544483, "CC(remember):TemplateManagerDialog.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState3);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TemplateManagerDialogKt.TemplateNewNameForm$lambda$64$lambda$58$lambda$57(mutableState, mutableState3, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(strTemplateNewNameForm$lambda$44, (Function1<? super String, Unit>) objRememberedValue5, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$TemplateManagerDialogKt.INSTANCE.m8603getLambda$248160956$app(), (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$TemplateManagerDialogKt.INSTANCE.m8601getLambda$1288452795$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) composableLambda, z, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1755RoundedCornerShape0680j_4, (TextFieldColors) null, composerStartRestartGroup, 14155776, 12582912, 0, 6147896);
            composerStartRestartGroup = composerStartRestartGroup;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -123462551, "C176@8766L57,176@8692L131,179@8909L263,179@8836L336:TemplateManagerDialog.kt#o00eoc");
            Modifier modifierTestTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "cancel_new_template");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1104397939, "CC(remember):TemplateManagerDialog.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(workbenchState);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TemplateManagerDialogKt.TemplateNewNameForm$lambda$64$lambda$63$lambda$60$lambda$59(workbenchState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComponentsKt.SecondaryButton("取消", modifierTestTag2, false, false, (Function0) objRememberedValue6, composerStartRestartGroup, 6, 12);
            Modifier modifierTestTag3 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "confirm_new_template");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1104402721, "CC(remember):TemplateManagerDialog.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(strError) | composerStartRestartGroup.changedInstance(workbenchState) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState3);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TemplateManagerDialogKt.TemplateNewNameForm$lambda$64$lambda$63$lambda$62$lambda$61(strError, focusRequester, workbenchState, mutableState2, mutableState, mutableState3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function0);
                objRememberedValue7 = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComponentsKt.PrimaryButton("确定", modifierTestTag3, false, null, (Function0) objRememberedValue7, composerStartRestartGroup, 6, 12);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.TemplateManagerDialogKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TemplateManagerDialogKt.TemplateNewNameForm$lambda$65(workbenchState, creationMode, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String TemplateNewNameForm$lambda$44(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean TemplateNewNameForm$lambda$48(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TemplateNewNameForm$lambda$49(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String TemplateNewNameForm$lambda$52(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    static final Unit TemplateNewNameForm$lambda$64$lambda$58$lambda$57(MutableState mutableState, MutableState mutableState2, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        mutableState2.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit TemplateNewNameForm$lambda$64$lambda$56$lambda$55(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C172@8502L58:TemplateManagerDialog.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1414625600, i, -1, "com.example.xie.workbench.TemplateNewNameForm.<anonymous>.<anonymous>.<anonymous> (TemplateManagerDialog.kt:172)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, TestTagKt.testTag(Modifier.INSTANCE, "template_new_name_error"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 48, 0, 262140);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit TemplateNewNameForm$lambda$64$lambda$63$lambda$60$lambda$59(WorkbenchState workbenchState) {
        workbenchState.cancelNewTemplate();
        return Unit.INSTANCE;
    }

    static final Unit TemplateNewNameForm$lambda$64$lambda$63$lambda$62$lambda$61(String str, FocusRequester focusRequester, WorkbenchState workbenchState, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        TemplateNewNameForm$lambda$49(mutableState, true);
        if (str != null) {
            FocusRequester.m5026requestFocus3ESFkO8$default(focusRequester, 0, 1, null);
        } else if (!workbenchState.confirmNewTemplate(TemplateNewNameForm$lambda$44(mutableState2))) {
            mutableState3.setValue("请先输入内容，再新建模版");
        }
        return Unit.INSTANCE;
    }
}
