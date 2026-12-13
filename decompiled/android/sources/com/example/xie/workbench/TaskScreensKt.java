package com.example.xie.workbench;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStrokeKt;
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
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.ClipKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.profileinstaller.ProfileVerifier;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.writing.PathDocument;
import com.example.xie.workbench.writing.PathPreviewKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* JADX INFO: compiled from: TaskScreens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001aQ\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0011H\u0003¢\u0006\u0002\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0015\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0015"}, m444d2 = {"RunScreen", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "RunControl", AnnotatedPrivateKey.LABEL, "", "glyph", "Lcom/example/xie/workbench/Glyph;", "modifier", "Landroidx/compose/ui/Modifier;", "primary", "", "danger", "enabled", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;Lcom/example/xie/workbench/Glyph;Landroidx/compose/ui/Modifier;ZZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "CompleteScreen", "LogsScreen", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class TaskScreensKt {
    static final Unit CompleteScreen$lambda$39(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        CompleteScreen(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LogsScreen$lambda$48(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        LogsScreen(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit RunControl$lambda$27(String str, Glyph glyph, Modifier modifier, boolean z, boolean z2, boolean z3, Function0 function0, int i, int i2, Composer composer, int i3) {
        RunControl(str, glyph, modifier, z, z2, z3, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit RunScreen$lambda$24(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        RunScreen(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RunScreen(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1391835305);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RunScreen)N(state)23@860L2595,23@849L2606:TaskScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1391835305, i2, -1, "com.example.xie.workbench.RunScreen (TaskScreens.kt:21)");
            }
            final DemoTask activeTask = state.getActiveTask();
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1734730482, true, new Function3() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TaskScreensKt.RunScreen$lambda$23(activeTask, state, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, KyberEngine.KyberPolyBytes, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TaskScreensKt.RunScreen$lambda$24(state, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit RunScreen$lambda$23(final DemoTask demoTask, final WorkbenchState workbenchState, ColumnScope ScrollPage, Composer composer, int i) {
        Object obj;
        float f;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer2, "C:TaskScreens.kt#o00eoc");
        if (composer2.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1734730482, i, -1, "com.example.xie.workbench.RunScreen.<anonymous> (TaskScreens.kt:24)");
            }
            if (demoTask == null) {
                composer2.startReplaceGroup(-1985652783);
                ComposerKt.sourceInformation(composer2, "25@942L31,25@902L71");
                ComposerKt.sourceInformationMarkerStart(composer2, 628685009, "CC(remember):TaskScreens.kt#9igjgp");
                boolean zChangedInstance = composer2.changedInstance(workbenchState);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TaskScreensKt.RunScreen$lambda$23$lambda$1$lambda$0(workbenchState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.EmptyState("没有运行中的任务", null, "任务记录", (Function0) objRememberedValue, composer2, 390, 2);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1985479276);
                ComposerKt.sourceInformation(composer2, "27@1013L497,27@1003L507,40@1782L284,43@2114L24,43@2079L146,44@2248L107,44@2238L117,47@2368L648,55@3029L29,56@3071L368");
                ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1854227908, true, new Function3() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return TaskScreensKt.RunScreen$lambda$23$lambda$4(demoTask, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer2, 54), composer2, 24576, 15);
                PathDocument pathDocumentTaskDocument = workbenchState.taskDocument(demoTask);
                if (pathDocumentTaskDocument != null) {
                    composer2.startReplaceGroup(628705858);
                    ComposerKt.sourceInformation(composer2, "38@1592L80");
                    obj = null;
                    f = 0.0f;
                    PathPreviewKt.RealPathPreview(demoTask.getDraft(), pathDocumentTaskDocument, null, SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(220.0f)), false, false, false, null, 0.0f, composer, 3456, 496);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                } else {
                    obj = null;
                    f = 0.0f;
                    composer2.startReplaceGroup(628708993);
                    ComposerKt.sourceInformation(composer2, "39@1690L79");
                    EditorScreensKt.PaperPreview(demoTask.getDraft(), SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(220.0f)), Integer.valueOf(demoTask.getProgress()), false, false, false, composer2, 48, 56);
                    composer2.endReplaceGroup();
                }
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, 1, obj);
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(5.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerHorizontally, composer2, 54);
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
                Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1915516415, "C41@1982L10,41@1934L118:TaskScreens.kt#o00eoc");
                LocalizedUiKt.m8673UiTextIbK3jfQ(demoTask.getProgress() + "%", TestTagKt.testTag(Modifier.INSTANCE, "run_progress"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getHeadlineLarge(), false, composer, 48, 0, 196604);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 628722506, "CC(remember):TaskScreens.kt#9igjgp");
                boolean zChangedInstance2 = composer.changedInstance(demoTask);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(TaskScreensKt.RunScreen$lambda$23$lambda$7$lambda$6(demoTask));
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ProgressIndicatorKt.m3004LinearProgressIndicatorGJbTh5U((Function0) objRememberedValue2, SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, 1, null), C1364Dp.m8149constructorimpl(8.0f)), CloudColors.INSTANCE.m8550getBlue0d7_KjU(), CloudColors.INSTANCE.m8558getLine0d7_KjU(), 0, 0.0f, null, composer, 3504, 112);
                ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-502671693, true, new Function3() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return TaskScreensKt.RunScreen$lambda$23$lambda$10(workbenchState, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer, 54), composer, 24576, 15);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(9.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer, 6);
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
                ComposerKt.sourceInformationMarkerStart(composer, -102512807, "C48@2537L77,48@2442L172,52@2846L25,51@2631L240,53@2974L28,53@2888L114:TaskScreens.kt#o00eoc");
                Glyph glyph = Glyph.HOME;
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                boolean z = demoTask.getStatus() == TaskStatus.PAUSED;
                ComposerKt.sourceInformationMarkerStart(composer, -1250230297, "CC(remember):TaskScreens.kt#9igjgp");
                boolean zChangedInstance3 = composer.changedInstance(workbenchState);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TaskScreensKt.RunScreen$lambda$23$lambda$17$lambda$12$lambda$11(workbenchState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                RunControl("回起点", glyph, modifierWeight$default, false, false, z, (Function0) objRememberedValue3, composer, 54, 24);
                String str = demoTask.getStatus() == TaskStatus.PAUSED ? "恢复" : "暂停";
                Glyph glyph2 = demoTask.getStatus() == TaskStatus.PAUSED ? Glyph.PLAY : Glyph.PAUSE;
                Modifier modifierTestTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.2f, false, 2, null), "pause_resume");
                ComposerKt.sourceInformationMarkerStart(composer, -1250220461, "CC(remember):TaskScreens.kt#9igjgp");
                boolean zChangedInstance4 = composer.changedInstance(workbenchState);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TaskScreensKt.RunScreen$lambda$23$lambda$17$lambda$14$lambda$13(workbenchState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                RunControl(str, glyph2, modifierTestTag, true, false, false, (Function0) objRememberedValue4, composer, 3072, 48);
                Glyph glyph3 = Glyph.STOP;
                Modifier modifierTestTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "stop_demo");
                ComposerKt.sourceInformationMarkerStart(composer, -1250216362, "CC(remember):TaskScreens.kt#9igjgp");
                boolean zChangedInstance5 = composer.changedInstance(workbenchState);
                Object objRememberedValue5 = composer.rememberedValue();
                if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TaskScreensKt.RunScreen$lambda$23$lambda$17$lambda$16$lambda$15(workbenchState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                RunControl("停止", glyph3, modifierTestTag2, false, true, false, (Function0) objRememberedValue5, composer, 24630, 40);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.SectionTitle("演示控制", "不控制机器", composer, 54, 0);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_6 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer, 6);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion2);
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
                ComposerKt.sourceInformationMarkerStart(composer, 1315883259, "C57@3236L23,57@3146L113,58@3389L36,58@3276L149:TaskScreens.kt#o00eoc");
                Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
                boolean z2 = demoTask.getStatus() == TaskStatus.RUNNING;
                ComposerKt.sourceInformationMarkerStart(composer, 1150829128, "CC(remember):TaskScreens.kt#9igjgp");
                boolean zChangedInstance6 = composer.changedInstance(workbenchState);
                Object objRememberedValue6 = composer.rememberedValue();
                if (zChangedInstance6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TaskScreensKt.RunScreen$lambda$23$lambda$22$lambda$19$lambda$18(workbenchState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.SecondaryButton("推进进度", modifierWeight$default2, false, z2, (Function0) objRememberedValue6, composer, 6, 4);
                Modifier modifierTestTag3 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "finish_demo");
                boolean z3 = demoTask.getStatus() == TaskStatus.RUNNING;
                ComposerKt.sourceInformationMarkerStart(composer, 1150834037, "CC(remember):TaskScreens.kt#9igjgp");
                boolean zChangedInstance7 = composer.changedInstance(workbenchState);
                Object objRememberedValue7 = composer.rememberedValue();
                if (zChangedInstance7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TaskScreensKt.RunScreen$lambda$23$lambda$22$lambda$21$lambda$20(workbenchState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.SecondaryButton("模拟完成", modifierTestTag3, false, z3, (Function0) objRememberedValue7, composer, 6, 4);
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
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit RunScreen$lambda$23$lambda$1$lambda$0(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.TASKS);
        return Unit.INSTANCE;
    }

    static final Unit RunScreen$lambda$23$lambda$4(DemoTask demoTask, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C28@1031L465:TaskScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1854227908, i, -1, "com.example.xie.workbench.RunScreen.<anonymous>.<anonymous> (TaskScreens.kt:28)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1801648469, "C29@1158L22,30@1201L232,34@1454L24:TaskScreens.kt#o00eoc");
            ComponentsKt.m8570IconTileFNF3uiM(Glyph.DEVICE, null, 0L, composer, 6, 6);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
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
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2056998469, "C31@1291L10,31@1255L58,32@1373L10,32@1338L73:TaskScreens.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ("写字机 A", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 6, 0, 196606);
            LocalizedUiKt.m8673UiTextIbK3jfQ("演示设备", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 390, 0, 196602);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.StatusBadge(demoTask.getStatus(), composer, 0);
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

    static final float RunScreen$lambda$23$lambda$7$lambda$6(DemoTask demoTask) {
        return demoTask.getProgress() / 100.0f;
    }

    static final Unit RunScreen$lambda$23$lambda$10(final WorkbenchState workbenchState, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C45@2317L24,45@2266L75:TaskScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-502671693, i, -1, "com.example.xie.workbench.RunScreen.<anonymous>.<anonymous> (TaskScreens.kt:45)");
            }
            boolean keepAwake = workbenchState.getKeepAwake();
            ComposerKt.sourceInformationMarkerStart(composer, -2031157589, "CC(remember):TaskScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TaskScreensKt.RunScreen$lambda$23$lambda$10$lambda$9$lambda$8(workbenchState, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.ToggleSetting("保持屏幕常亮", null, keepAwake, false, false, false, (Function1) objRememberedValue, composer, 6, 58);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit RunScreen$lambda$23$lambda$10$lambda$9$lambda$8(WorkbenchState workbenchState, boolean z) {
        workbenchState.setKeepAwake(z);
        return Unit.INSTANCE;
    }

    static final Unit RunScreen$lambda$23$lambda$17$lambda$12$lambda$11(WorkbenchState workbenchState) {
        workbenchState.showInfo("演示回起点", "仅演示，不控制机器。");
        return Unit.INSTANCE;
    }

    static final Unit RunScreen$lambda$23$lambda$17$lambda$14$lambda$13(WorkbenchState workbenchState) {
        workbenchState.pauseOrResume();
        return Unit.INSTANCE;
    }

    static final Unit RunScreen$lambda$23$lambda$17$lambda$16$lambda$15(WorkbenchState workbenchState) {
        workbenchState.setConfirmStop(true);
        return Unit.INSTANCE;
    }

    static final Unit RunScreen$lambda$23$lambda$22$lambda$19$lambda$18(WorkbenchState workbenchState) {
        WorkbenchState.advanceDemo$default(workbenchState, false, 1, null);
        return Unit.INSTANCE;
    }

    static final Unit RunScreen$lambda$23$lambda$22$lambda$21$lambda$20(WorkbenchState workbenchState) {
        workbenchState.advanceDemo(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0189  */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00da  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0100  */
    /* JADX WARN: Code duplicated, block: B:89:0x0105  */
    /* JADX WARN: Code duplicated, block: B:92:0x011a  */
    /* JADX WARN: Code duplicated, block: B:93:0x011f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0175  */
    /* JADX WARN: Code duplicated, block: B:98:0x017b  */
    private static final void RunControl(String str, final Glyph glyph, final Modifier modifier, boolean z, boolean z2, boolean z3, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        boolean z4;
        int i4;
        boolean z5;
        int i5;
        int i6;
        boolean z6;
        int i7;
        boolean z7;
        Composer composer2;
        final boolean z8;
        final boolean z9;
        final boolean z10;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z11;
        CloudColors cloudColors;
        final long jM8557getInk0d7_KjU;
        CloudColors cloudColors2;
        long jM8567getSurface0d7_KjU;
        int i8;
        final String str2 = str;
        Composer composerStartRestartGroup = composer.startRestartGroup(1784934302);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RunControl)N(label,glyph,modifier,primary,danger,enabled,onClick)67@3907L307,67@3745L469:TaskScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(glyph.ordinal()) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        int i9 = i2 & 8;
        if (i9 == 0) {
            if ((i & 3072) == 0) {
                z4 = z;
                i3 |= composerStartRestartGroup.changed(z4) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    z5 = z2;
                    if (composerStartRestartGroup.changed(z5)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        z6 = z3;
                        if (composerStartRestartGroup.changed(z6)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    if ((1572864 & i) != 0) {
                        if (composerStartRestartGroup.changedInstance(function0)) {
                            i8 = 1048576;
                        } else {
                            i8 = 524288;
                        }
                        i3 |= i8;
                    }
                    if ((599187 & i3) != 599186) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i3 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        z8 = z4;
                        z9 = z5;
                        z10 = z6;
                    } else {
                        if (i9 != 0) {
                            z4 = false;
                        }
                        if (i4 != 0) {
                            z9 = false;
                        } else {
                            z9 = z5;
                        }
                        if (i6 != 0) {
                            z11 = true;
                        } else {
                            z11 = z6;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1784934302, i3, -1, "com.example.xie.workbench.RunControl (TaskScreens.kt:65)");
                        }
                        if (z11) {
                            cloudColors = CloudColors.INSTANCE;
                            if (z4) {
                                jM8557getInk0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                            } else if (z9) {
                                jM8557getInk0d7_KjU = cloudColors.m8565getRed0d7_KjU();
                            } else {
                                jM8557getInk0d7_KjU = cloudColors.m8557getInk0d7_KjU();
                            }
                        } else {
                            jM8557getInk0d7_KjU = CloudColors.INSTANCE.m8559getMuted0d7_KjU();
                        }
                        RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(17.0f));
                        cloudColors2 = CloudColors.INSTANCE;
                        if (z4) {
                            jM8567getSurface0d7_KjU = cloudColors2.m8550getBlue0d7_KjU();
                        } else {
                            jM8567getSurface0d7_KjU = cloudColors2.m8567getSurface0d7_KjU();
                        }
                        str2 = str;
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m3201Surfaceo_FOJdg(function0, modifier, z11, roundedCornerShapeM1755RoundedCornerShape0680j_4, jM8567getSurface0d7_KjU, 0L, 0.0f, 0.0f, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), null, ComposableLambdaKt.rememberComposableLambda(-1561447191, true, new Function2() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TaskScreensKt.RunControl$lambda$26(glyph, jM8557getInk0d7_KjU, str2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composer2, ((i3 >> 18) & 14) | 100663296 | ((i3 >> 3) & 112) | ((i3 >> 9) & 896), 6, 736);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z8 = z4;
                        z10 = z11;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TaskScreensKt.RunControl$lambda$27(str2, glyph, modifier, z8, z9, z10, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
                z6 = z3;
                if ((1572864 & i) != 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i3 |= i8;
                }
                if ((599187 & i3) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                } else {
                    if (i9 != 0) {
                        z4 = false;
                    }
                    if (i4 != 0) {
                        z9 = false;
                    } else {
                        z9 = z5;
                    }
                    if (i6 != 0) {
                        z11 = true;
                    } else {
                        z11 = z6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1784934302, i3, -1, "com.example.xie.workbench.RunControl (TaskScreens.kt:65)");
                    }
                    if (z11) {
                        jM8557getInk0d7_KjU = CloudColors.INSTANCE.m8559getMuted0d7_KjU();
                    } else {
                        cloudColors = CloudColors.INSTANCE;
                        if (z4) {
                            jM8557getInk0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                        } else if (z9) {
                            jM8557getInk0d7_KjU = cloudColors.m8565getRed0d7_KjU();
                        } else {
                            jM8557getInk0d7_KjU = cloudColors.m8557getInk0d7_KjU();
                        }
                    }
                    RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(17.0f));
                    cloudColors2 = CloudColors.INSTANCE;
                    if (z4) {
                        jM8567getSurface0d7_KjU = cloudColors2.m8550getBlue0d7_KjU();
                    } else {
                        jM8567getSurface0d7_KjU = cloudColors2.m8567getSurface0d7_KjU();
                    }
                    str2 = str;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m3201Surfaceo_FOJdg(function0, modifier, z11, roundedCornerShapeM1755RoundedCornerShape0680j_5, jM8567getSurface0d7_KjU, 0L, 0.0f, 0.0f, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), null, ComposableLambdaKt.rememberComposableLambda(-1561447191, true, new Function2() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TaskScreensKt.RunControl$lambda$26(glyph, jM8557getInk0d7_KjU, str2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i3 >> 18) & 14) | 100663296 | ((i3 >> 3) & 112) | ((i3 >> 9) & 896), 6, 736);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z8 = z4;
                    z10 = z11;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TaskScreensKt.RunControl$lambda$27(str2, glyph, modifier, z8, z9, z10, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            z5 = z2;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    z6 = z3;
                    if (composerStartRestartGroup.changed(z6)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((1572864 & i) != 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i3 |= i8;
                }
                if ((599187 & i3) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                } else {
                    if (i9 != 0) {
                        z4 = false;
                    }
                    if (i4 != 0) {
                        z9 = false;
                    } else {
                        z9 = z5;
                    }
                    if (i6 != 0) {
                        z11 = true;
                    } else {
                        z11 = z6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1784934302, i3, -1, "com.example.xie.workbench.RunControl (TaskScreens.kt:65)");
                    }
                    if (z11) {
                        jM8557getInk0d7_KjU = CloudColors.INSTANCE.m8559getMuted0d7_KjU();
                    } else {
                        cloudColors = CloudColors.INSTANCE;
                        if (z4) {
                            jM8557getInk0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                        } else if (z9) {
                            jM8557getInk0d7_KjU = cloudColors.m8565getRed0d7_KjU();
                        } else {
                            jM8557getInk0d7_KjU = cloudColors.m8557getInk0d7_KjU();
                        }
                    }
                    RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_6 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(17.0f));
                    cloudColors2 = CloudColors.INSTANCE;
                    if (z4) {
                        jM8567getSurface0d7_KjU = cloudColors2.m8550getBlue0d7_KjU();
                    } else {
                        jM8567getSurface0d7_KjU = cloudColors2.m8567getSurface0d7_KjU();
                    }
                    str2 = str;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m3201Surfaceo_FOJdg(function0, modifier, z11, roundedCornerShapeM1755RoundedCornerShape0680j_6, jM8567getSurface0d7_KjU, 0L, 0.0f, 0.0f, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), null, ComposableLambdaKt.rememberComposableLambda(-1561447191, true, new Function2() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TaskScreensKt.RunControl$lambda$26(glyph, jM8557getInk0d7_KjU, str2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i3 >> 18) & 14) | 100663296 | ((i3 >> 3) & 112) | ((i3 >> 9) & 896), 6, 736);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z8 = z4;
                    z10 = z11;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TaskScreensKt.RunControl$lambda$27(str2, glyph, modifier, z8, z9, z10, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
            z6 = z3;
            if ((1572864 & i) != 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            }
            if ((599187 & i3) != 599186) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                z8 = z4;
                z9 = z5;
                z10 = z6;
            } else {
                if (i9 != 0) {
                    z4 = false;
                }
                if (i4 != 0) {
                    z9 = false;
                } else {
                    z9 = z5;
                }
                if (i6 != 0) {
                    z11 = true;
                } else {
                    z11 = z6;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1784934302, i3, -1, "com.example.xie.workbench.RunControl (TaskScreens.kt:65)");
                }
                if (z11) {
                    jM8557getInk0d7_KjU = CloudColors.INSTANCE.m8559getMuted0d7_KjU();
                } else {
                    cloudColors = CloudColors.INSTANCE;
                    if (z4) {
                        jM8557getInk0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                    } else if (z9) {
                        jM8557getInk0d7_KjU = cloudColors.m8565getRed0d7_KjU();
                    } else {
                        jM8557getInk0d7_KjU = cloudColors.m8557getInk0d7_KjU();
                    }
                }
                RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_7 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(17.0f));
                cloudColors2 = CloudColors.INSTANCE;
                if (z4) {
                    jM8567getSurface0d7_KjU = cloudColors2.m8550getBlue0d7_KjU();
                } else {
                    jM8567getSurface0d7_KjU = cloudColors2.m8567getSurface0d7_KjU();
                }
                str2 = str;
                composer2 = composerStartRestartGroup;
                SurfaceKt.m3201Surfaceo_FOJdg(function0, modifier, z11, roundedCornerShapeM1755RoundedCornerShape0680j_7, jM8567getSurface0d7_KjU, 0L, 0.0f, 0.0f, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), null, ComposableLambdaKt.rememberComposableLambda(-1561447191, true, new Function2() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TaskScreensKt.RunControl$lambda$26(glyph, jM8557getInk0d7_KjU, str2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, ((i3 >> 18) & 14) | 100663296 | ((i3 >> 3) & 112) | ((i3 >> 9) & 896), 6, 736);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z8 = z4;
                z10 = z11;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TaskScreensKt.RunControl$lambda$27(str2, glyph, modifier, z8, z9, z10, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z4 = z;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                z5 = z2;
                if (composerStartRestartGroup.changed(z5)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    z6 = z3;
                    if (composerStartRestartGroup.changed(z6)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((1572864 & i) != 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i3 |= i8;
                }
                if ((599187 & i3) != 599186) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                } else {
                    if (i9 != 0) {
                        z4 = false;
                    }
                    if (i4 != 0) {
                        z9 = false;
                    } else {
                        z9 = z5;
                    }
                    if (i6 != 0) {
                        z11 = true;
                    } else {
                        z11 = z6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1784934302, i3, -1, "com.example.xie.workbench.RunControl (TaskScreens.kt:65)");
                    }
                    if (z11) {
                        jM8557getInk0d7_KjU = CloudColors.INSTANCE.m8559getMuted0d7_KjU();
                    } else {
                        cloudColors = CloudColors.INSTANCE;
                        if (z4) {
                            jM8557getInk0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                        } else if (z9) {
                            jM8557getInk0d7_KjU = cloudColors.m8565getRed0d7_KjU();
                        } else {
                            jM8557getInk0d7_KjU = cloudColors.m8557getInk0d7_KjU();
                        }
                    }
                    RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_8 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(17.0f));
                    cloudColors2 = CloudColors.INSTANCE;
                    if (z4) {
                        jM8567getSurface0d7_KjU = cloudColors2.m8550getBlue0d7_KjU();
                    } else {
                        jM8567getSurface0d7_KjU = cloudColors2.m8567getSurface0d7_KjU();
                    }
                    str2 = str;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m3201Surfaceo_FOJdg(function0, modifier, z11, roundedCornerShapeM1755RoundedCornerShape0680j_8, jM8567getSurface0d7_KjU, 0L, 0.0f, 0.0f, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), null, ComposableLambdaKt.rememberComposableLambda(-1561447191, true, new Function2() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TaskScreensKt.RunControl$lambda$26(glyph, jM8557getInk0d7_KjU, str2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i3 >> 18) & 14) | 100663296 | ((i3 >> 3) & 112) | ((i3 >> 9) & 896), 6, 736);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z8 = z4;
                    z10 = z11;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TaskScreensKt.RunControl$lambda$27(str2, glyph, modifier, z8, z9, z10, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
            z6 = z3;
            if ((1572864 & i) != 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            }
            if ((599187 & i3) != 599186) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                z8 = z4;
                z9 = z5;
                z10 = z6;
            } else {
                if (i9 != 0) {
                    z4 = false;
                }
                if (i4 != 0) {
                    z9 = false;
                } else {
                    z9 = z5;
                }
                if (i6 != 0) {
                    z11 = true;
                } else {
                    z11 = z6;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1784934302, i3, -1, "com.example.xie.workbench.RunControl (TaskScreens.kt:65)");
                }
                if (z11) {
                    jM8557getInk0d7_KjU = CloudColors.INSTANCE.m8559getMuted0d7_KjU();
                } else {
                    cloudColors = CloudColors.INSTANCE;
                    if (z4) {
                        jM8557getInk0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                    } else if (z9) {
                        jM8557getInk0d7_KjU = cloudColors.m8565getRed0d7_KjU();
                    } else {
                        jM8557getInk0d7_KjU = cloudColors.m8557getInk0d7_KjU();
                    }
                }
                RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_9 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(17.0f));
                cloudColors2 = CloudColors.INSTANCE;
                if (z4) {
                    jM8567getSurface0d7_KjU = cloudColors2.m8550getBlue0d7_KjU();
                } else {
                    jM8567getSurface0d7_KjU = cloudColors2.m8567getSurface0d7_KjU();
                }
                str2 = str;
                composer2 = composerStartRestartGroup;
                SurfaceKt.m3201Surfaceo_FOJdg(function0, modifier, z11, roundedCornerShapeM1755RoundedCornerShape0680j_9, jM8567getSurface0d7_KjU, 0L, 0.0f, 0.0f, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), null, ComposableLambdaKt.rememberComposableLambda(-1561447191, true, new Function2() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TaskScreensKt.RunControl$lambda$26(glyph, jM8557getInk0d7_KjU, str2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, ((i3 >> 18) & 14) | 100663296 | ((i3 >> 3) & 112) | ((i3 >> 9) & 896), 6, 736);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z8 = z4;
                z10 = z11;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TaskScreensKt.RunControl$lambda$27(str2, glyph, modifier, z8, z9, z10, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        z5 = z2;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                z6 = z3;
                if (composerStartRestartGroup.changed(z6)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((1572864 & i) != 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            }
            if ((599187 & i3) != 599186) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                z8 = z4;
                z9 = z5;
                z10 = z6;
            } else {
                if (i9 != 0) {
                    z4 = false;
                }
                if (i4 != 0) {
                    z9 = false;
                } else {
                    z9 = z5;
                }
                if (i6 != 0) {
                    z11 = true;
                } else {
                    z11 = z6;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1784934302, i3, -1, "com.example.xie.workbench.RunControl (TaskScreens.kt:65)");
                }
                if (z11) {
                    jM8557getInk0d7_KjU = CloudColors.INSTANCE.m8559getMuted0d7_KjU();
                } else {
                    cloudColors = CloudColors.INSTANCE;
                    if (z4) {
                        jM8557getInk0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                    } else if (z9) {
                        jM8557getInk0d7_KjU = cloudColors.m8565getRed0d7_KjU();
                    } else {
                        jM8557getInk0d7_KjU = cloudColors.m8557getInk0d7_KjU();
                    }
                }
                RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_10 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(17.0f));
                cloudColors2 = CloudColors.INSTANCE;
                if (z4) {
                    jM8567getSurface0d7_KjU = cloudColors2.m8550getBlue0d7_KjU();
                } else {
                    jM8567getSurface0d7_KjU = cloudColors2.m8567getSurface0d7_KjU();
                }
                str2 = str;
                composer2 = composerStartRestartGroup;
                SurfaceKt.m3201Surfaceo_FOJdg(function0, modifier, z11, roundedCornerShapeM1755RoundedCornerShape0680j_10, jM8567getSurface0d7_KjU, 0L, 0.0f, 0.0f, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), null, ComposableLambdaKt.rememberComposableLambda(-1561447191, true, new Function2() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TaskScreensKt.RunControl$lambda$26(glyph, jM8557getInk0d7_KjU, str2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, ((i3 >> 18) & 14) | 100663296 | ((i3 >> 3) & 112) | ((i3 >> 9) & 896), 6, 736);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z8 = z4;
                z10 = z11;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TaskScreensKt.RunControl$lambda$27(str2, glyph, modifier, z8, z9, z10, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
        z6 = z3;
        if ((1572864 & i) != 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i8 = 1048576;
            } else {
                i8 = 524288;
            }
            i3 |= i8;
        }
        if ((599187 & i3) != 599186) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z7, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            z8 = z4;
            z9 = z5;
            z10 = z6;
        } else {
            if (i9 != 0) {
                z4 = false;
            }
            if (i4 != 0) {
                z9 = false;
            } else {
                z9 = z5;
            }
            if (i6 != 0) {
                z11 = true;
            } else {
                z11 = z6;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1784934302, i3, -1, "com.example.xie.workbench.RunControl (TaskScreens.kt:65)");
            }
            if (z11) {
                jM8557getInk0d7_KjU = CloudColors.INSTANCE.m8559getMuted0d7_KjU();
            } else {
                cloudColors = CloudColors.INSTANCE;
                if (z4) {
                    jM8557getInk0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                } else if (z9) {
                    jM8557getInk0d7_KjU = cloudColors.m8565getRed0d7_KjU();
                } else {
                    jM8557getInk0d7_KjU = cloudColors.m8557getInk0d7_KjU();
                }
            }
            RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_11 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(17.0f));
            cloudColors2 = CloudColors.INSTANCE;
            if (z4) {
                jM8567getSurface0d7_KjU = cloudColors2.m8550getBlue0d7_KjU();
            } else {
                jM8567getSurface0d7_KjU = cloudColors2.m8567getSurface0d7_KjU();
            }
            str2 = str;
            composer2 = composerStartRestartGroup;
            SurfaceKt.m3201Surfaceo_FOJdg(function0, modifier, z11, roundedCornerShapeM1755RoundedCornerShape0680j_11, jM8567getSurface0d7_KjU, 0L, 0.0f, 0.0f, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), null, ComposableLambdaKt.rememberComposableLambda(-1561447191, true, new Function2() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TaskScreensKt.RunControl$lambda$26(glyph, jM8557getInk0d7_KjU, str2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, ((i3 >> 18) & 14) | 100663296 | ((i3 >> 3) & 112) | ((i3 >> 9) & 896), 6, 736);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z8 = z4;
            z10 = z11;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TaskScreensKt.RunControl$lambda$27(str2, glyph, modifier, z8, z9, z10, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit RunControl$lambda$26(Glyph glyph, long j, String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C68@3917L291:TaskScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1561447191, i, -1, "com.example.xie.workbench.RunControl.<anonymous> (TaskScreens.kt:68)");
            }
            Modifier modifierM1447padding3ABfNKs = PaddingKt.m1447padding3ABfNKs(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(68.0f), 0.0f, 2, null), C1364Dp.m8149constructorimpl(10.0f));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(6.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerHorizontally, composer, 54);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1767638155, "C69@4087L27,70@4161L10,70@4127L71:TaskScreens.kt#o00eoc");
            ComponentsKt.m8572Symbolcf5BqRc(glyph, null, j, null, composer, 0, 10);
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), false, composer, 0, 0, 196602);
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

    public static final void CompleteScreen(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1372785375);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CompleteScreen)N(state)78@4323L1473,78@4312L1484:TaskScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1372785375, i2, -1, "com.example.xie.workbench.CompleteScreen (TaskScreens.kt:76)");
            }
            final DemoTask selectedTask = state.getSelectedTask();
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1134992794, true, new Function3() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TaskScreensKt.CompleteScreen$lambda$38(selectedTask, state, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, KyberEngine.KyberPolyBytes, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TaskScreensKt.CompleteScreen$lambda$39(state, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit CompleteScreen$lambda$38(final DemoTask demoTask, final WorkbenchState workbenchState, ColumnScope ScrollPage, Composer composer, int i) {
        String str;
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer, "C:TaskScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1134992794, i, -1, "com.example.xie.workbench.CompleteScreen.<anonymous> (TaskScreens.kt:79)");
            }
            if (demoTask == null || demoTask.getStatus() != TaskStatus.COMPLETED) {
                composer.startReplaceGroup(1707264703);
                ComposerKt.sourceInformation(composer, "80@4442L31,80@4404L69");
                ComposerKt.sourceInformationMarkerStart(composer, 193621989, "CC(remember):TaskScreens.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(workbenchState);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TaskScreensKt.CompleteScreen$lambda$38$lambda$29$lambda$28(workbenchState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.EmptyState("暂无完成结果", null, "任务记录", (Function0) objRememberedValue, composer, 390, 2);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1707400359);
                ComposerKt.sourceInformation(composer, "82@4503L559,88@5085L231,88@5075L241,93@5588L75,93@5329L334,96@5749L31,96@5676L104");
                Modifier modifierM1449paddingVpY3zN4$default = PaddingKt.m1449paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C1364Dp.m8149constructorimpl(24.0f), 1, null);
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerHorizontally, composer, 54);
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
                ComposerKt.sourceInformationMarkerStart(composer, -806240871, "C84@4698L159,85@4911L10,85@4874L63,86@4993L10,86@4954L94:TaskScreens.kt#o00eoc");
                Modifier modifierM893backgroundbw27NRU$default = BackgroundKt.m893backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(76.0f)), RoundedCornerShapeKt.getCircleShape()), CloudColors.INSTANCE.m8556getGreenSoft0d7_KjU(), null, 2, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM893backgroundbw27NRU$default);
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
                ComposerKt.sourceInformationMarkerStart(composer, 599975883, "C84@4805L50:TaskScreens.kt#o00eoc");
                ComponentsKt.m8572Symbolcf5BqRc(Glyph.CHECK, SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(38.0f)), CloudColors.INSTANCE.m8554getGreen0d7_KjU(), null, composer, 438, 8);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                LocalizedUiKt.m8673UiTextIbK3jfQ("演示书写完成", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getHeadlineMedium(), false, composer, 6, 0, 196606);
                LocalizedUiKt.m8673UiTextIbK3jfQ(demoTask.getTitle(), null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), false, composer, KyberEngine.KyberPolyBytes, 12582912, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(519670108, true, new Function3() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return TaskScreensKt.CompleteScreen$lambda$38$lambda$33(demoTask, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer, 54), composer, 24576, 15);
                if (!workbenchState.getTemplateTaskIds().contains(Integer.valueOf(demoTask.getId()))) {
                    str = "保存模版";
                } else if (workbenchState.getStorageError() != null) {
                    str = "模版保存失败";
                } else {
                    str = workbenchState.getStorageBusy() ? "正在保存模版…" : "已保存模版";
                }
                String str2 = str;
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "save_completed_template");
                boolean z = !workbenchState.getTemplateTaskIds().contains(Integer.valueOf(demoTask.getId()));
                ComposerKt.sourceInformationMarkerStart(composer, 193658705, "CC(remember):TaskScreens.kt#9igjgp");
                boolean zChangedInstance2 = composer.changedInstance(workbenchState) | composer.changedInstance(demoTask);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TaskScreensKt.CompleteScreen$lambda$38$lambda$35$lambda$34(workbenchState, demoTask);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.PrimaryButton(str2, modifierTestTag, z, null, (Function0) objRememberedValue2, composer, 48, 8);
                Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "confirm_completion");
                ComposerKt.sourceInformationMarkerStart(composer, 193663813, "CC(remember):TaskScreens.kt#9igjgp");
                boolean zChangedInstance3 = composer.changedInstance(workbenchState);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TaskScreensKt.CompleteScreen$lambda$38$lambda$37$lambda$36(workbenchState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.SecondaryButton("确认", modifierTestTag2, false, false, (Function0) objRememberedValue3, composer, 54, 12);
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

    static final Unit CompleteScreen$lambda$38$lambda$29$lambda$28(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.TASKS);
        return Unit.INSTANCE;
    }

    static final Unit CompleteScreen$lambda$38$lambda$33(DemoTask demoTask, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C89@5103L199:TaskScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(519670108, i, -1, "com.example.xie.workbench.CompleteScreen.<anonymous>.<anonymous> (TaskScreens.kt:89)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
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
            ComposerKt.sourceInformationMarkerStart(composer, 688204509, "C90@5182L58,90@5242L42:TaskScreens.kt#o00eoc");
            ComponentsKt.Metric("任务类型", demoTask.getDraft().getMode().getLabel(), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 6, 0);
            ComponentsKt.Metric("最终状态", "已完成", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 54, 0);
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

    static final Unit CompleteScreen$lambda$38$lambda$35$lambda$34(WorkbenchState workbenchState, DemoTask demoTask) {
        workbenchState.requestCompletedTemplateSave(demoTask.getId());
        return Unit.INSTANCE;
    }

    static final Unit CompleteScreen$lambda$38$lambda$37$lambda$36(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.TASKS);
        return Unit.INSTANCE;
    }

    public static final void LogsScreen(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(1031004055);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LogsScreen)N(state)104@5901L1455,104@5890L1466:TaskScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1031004055, i2, -1, "com.example.xie.workbench.LogsScreen (TaskScreens.kt:102)");
            }
            final DemoTask selectedTask = state.getSelectedTask();
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-829704356, true, new Function3() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TaskScreensKt.LogsScreen$lambda$47(selectedTask, state, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, KyberEngine.KyberPolyBytes, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TaskScreensKt.LogsScreen$lambda$48(state, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit LogsScreen$lambda$47(final DemoTask demoTask, final WorkbenchState workbenchState, ColumnScope ScrollPage, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer2, "C:TaskScreens.kt#o00eoc");
        if (composer2.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-829704356, i, -1, "com.example.xie.workbench.LogsScreen.<anonymous> (TaskScreens.kt:105)");
            }
            if (demoTask == null) {
                composer2.startReplaceGroup(1518031856);
                ComposerKt.sourceInformation(composer2, "105@5929L20");
                ComponentsKt.EmptyState("暂无任务日志", null, null, null, composer2, 6, 14);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-185576613);
                ComposerKt.sourceInformation(composer2, "107@5987L404,107@5977L414,114@6404L20,115@6447L491,115@6437L501");
                ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-418264750, true, new Function3() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return TaskScreensKt.LogsScreen$lambda$47$lambda$41(demoTask, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer2, 24576, 15);
                ComponentsKt.SectionTitle("演示记录", null, composer2, 6, 2);
                ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1469695045, true, new Function3() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return TaskScreensKt.LogsScreen$lambda$47$lambda$44(demoTask, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer2, 24576, 15);
                if (demoTask.getStatus() != TaskStatus.INTERRUPTED) {
                    composer2.startReplaceGroup(-191535898);
                } else {
                    composer2.startReplaceGroup(-184586132);
                    ComposerKt.sourceInformation(composer2, "125@7050L10,125@7012L73,126@7124L202,126@7102L224");
                    LocalizedUiKt.m8673UiTextIbK3jfQ("任务已中断，无法续写", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, 390, 0, 196602);
                    composer2 = composer;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1518070278, "CC(remember):TaskScreens.kt#9igjgp");
                    boolean zChangedInstance = composer2.changedInstance(workbenchState) | composer2.changedInstance(demoTask);
                    Object objRememberedValue = composer2.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.example.xie.workbench.TaskScreensKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TaskScreensKt.LogsScreen$lambda$47$lambda$46$lambda$45(workbenchState, demoTask);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComponentsKt.PrimaryButton("重新编辑", null, false, null, (Function0) objRememberedValue, composer2, 6, 14);
                }
                composer2.endReplaceGroup();
                composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit LogsScreen$lambda$47$lambda$41(DemoTask demoTask, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C108@6005L236,112@6355L10,112@6258L119:TaskScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-418264750, i, -1, "com.example.xie.workbench.LogsScreen.<anonymous>.<anonymous> (TaskScreens.kt:108)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1223479869, "C109@6139L10,109@6079L99,110@6199L24:TaskScreens.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ(demoTask.getTitle(), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), false, composer, 0, 12582912, 65532);
            ComponentsKt.StatusBadge(demoTask.getStatus(), composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            LocalizedUiKt.m8673UiTextIbK3jfQ(demoTask.getDraft().getMode().getLabel() + " · 演示进度 " + demoTask.getProgress() + "%", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit LogsScreen$lambda$47$lambda$44(DemoTask demoTask, ColumnScope CloudCard, Composer composer, int i) {
        int i2;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer2, "C*117@6526L312:TaskScreens.kt#o00eoc");
        int i3 = 0;
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1469695045, i, -1, "com.example.xie.workbench.LogsScreen.<anonymous>.<anonymous> (TaskScreens.kt:116)");
            }
            int i4 = 0;
            for (Object obj : demoTask.getLogs()) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i3));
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
                Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -101209041, "C118@6677L10,118@6609L112,119@6778L10,119@6746L70:TaskScreens.kt#o00eoc");
                int i6 = i4;
                LocalizedUiKt.m8673UiTextIbK3jfQ(StringsKt.padStart(String.valueOf(i5), 2, '0'), null, CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
                LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), false, composer, 0, 12582912, 65534);
                composer2 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (i6 != CollectionsKt.getLastIndex(demoTask.getLogs())) {
                    composer2.startReplaceGroup(302799950);
                    ComposerKt.sourceInformation(composer2, "121@6893L13");
                    i2 = 0;
                    ComponentsKt.FineDivider(composer2, 0);
                } else {
                    i2 = 0;
                    composer2.startReplaceGroup(790024609);
                }
                composer2.endReplaceGroup();
                i3 = i2;
                i4 = i5;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit LogsScreen$lambda$47$lambda$46$lambda$45(WorkbenchState workbenchState, DemoTask demoTask) {
        EditorDraft draft = demoTask.getDraft();
        workbenchState.loadDraft(draft.copy((12287 & 1) != 0 ? draft.mode : null, (12287 & 2) != 0 ? draft.text : null, (12287 & 4) != 0 ? draft.parameters : null, (12287 & 8) != 0 ? draft.page : 0, (12287 & 16) != 0 ? draft.asset : null, (12287 & 32) != 0 ? draft.fontChoices : null, (12287 & 64) != 0 ? draft.saved : false, (12287 & 128) != 0 ? draft.desktopExtensions : null, (12287 & 256) != 0 ? draft.writingEffects : null, (12287 & 512) != 0 ? draft.baselineOverrides : null, (12287 & 1024) != 0 ? draft.fondant : null, (12287 & 2048) != 0 ? draft.grid : null, (12287 & 4096) != 0 ? draft.note : null, (12287 & 8192) != 0 ? draft.lesson : null));
        workbenchState.setEditingTaskId(null);
        workbenchState.navigate(demoTask.getDraft().getMode().getRoute());
        return Unit.INSTANCE;
    }
}
