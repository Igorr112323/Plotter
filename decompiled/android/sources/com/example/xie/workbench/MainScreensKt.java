package com.example.xie.workbench;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.Role;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.BuildConfig;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.auth.AuthenticationState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.UsbMachineScreensKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* compiled from: MainScreens.kt */
@Metadata(m443d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a#\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\n\u001a\u0015\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0015\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0004\u001a\u0015\u0010\r\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0015\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0011X\u008a\u008e\u0002"}, m444d2 = {"TasksScreen", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "TaskCard", "task", "Lcom/example/xie/workbench/DemoTask;", "onClick", "Lkotlin/Function0;", "(Lcom/example/xie/workbench/DemoTask;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DevicesScreen", "DemoConnectionContent", "DeviceDetailScreen", "AccountScreen", "app", "showVersion", "", "showAccount", "showFeedback"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class MainScreensKt {
    static final Unit AccountScreen$lambda$89(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        AccountScreen(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit DemoConnectionContent$lambda$27(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        DemoConnectionContent(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit DeviceDetailScreen$lambda$29$lambda$28(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        DeviceDetailScreen(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit DeviceDetailScreen$lambda$30(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        DeviceDetailScreen(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit DeviceDetailScreen$lambda$38(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        DeviceDetailScreen(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit DevicesScreen$lambda$18(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        DevicesScreen(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TaskCard$lambda$16(DemoTask demoTask, Function0 function0, int i, Composer composer, int i2) {
        TaskCard(demoTask, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TasksScreen$lambda$10(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        TasksScreen(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TasksScreen(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(2063107726);
        ComposerKt.sourceInformation(startRestartGroup, "C(TasksScreen)N(state)31@1225L797,31@1214L808:MainScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2063107726, i2, -1, "com.example.xie.workbench.TasksScreen (MainScreens.kt:30)");
            }
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(215721833, true, new Function3() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainScreensKt.TasksScreen$lambda$9(WorkbenchState.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, KyberEngine.KyberPolyBytes, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda38
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainScreensKt.TasksScreen$lambda$10(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0113, code lost:
    
        if (r4.getStatus() == com.example.xie.workbench.TaskStatus.COMPLETED) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0136, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0123, code lost:
    
        if (r4.getStatus() == com.example.xie.workbench.TaskStatus.DRAFT) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0133, code lost:
    
        if (r4.getStatus() == com.example.xie.workbench.TaskStatus.INTERRUPTED) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit TasksScreen$lambda$9(final com.example.xie.workbench.WorkbenchState r17, androidx.compose.foundation.layout.ColumnScope r18, androidx.compose.runtime.Composer r19, int r20) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.MainScreensKt.TasksScreen$lambda$9(com.example.xie.workbench.WorkbenchState, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    static final Unit TasksScreen$lambda$9$lambda$2$lambda$1(WorkbenchState workbenchState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        workbenchState.setTaskFilter(it);
        return Unit.INSTANCE;
    }

    static final Unit TasksScreen$lambda$9$lambda$5$lambda$4(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.HOME);
        return Unit.INSTANCE;
    }

    static final Unit TasksScreen$lambda$9$lambda$8$lambda$7$lambda$6(WorkbenchState workbenchState, DemoTask demoTask) {
        workbenchState.openTask(demoTask);
        return Unit.INSTANCE;
    }

    public static final void TaskCard(final DemoTask task, final Function0<Unit> onClick, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(87056323);
        ComposerKt.sourceInformation(startRestartGroup, "C(TaskCard)N(task,onClick)48@2254L964,48@2094L1124:MainScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changedInstance(task) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onClick) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(87056323, i2, -1, "com.example.xie.workbench.TaskCard (MainScreens.kt:47)");
            }
            SurfaceKt.m3201Surfaceo_FOJdg(onClick, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "task_" + task.getId()), false, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C0747Dp.m8149constructorimpl(17.0f)), CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0.0f, 0.0f, BorderStrokeKt.m919BorderStrokecXLIe8U(C0747Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), null, ComposableLambdaKt.rememberComposableLambda(1722563800, true, new Function2() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainScreensKt.TaskCard$lambda$15(DemoTask.this, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, ((i2 >> 3) & 14) | 100687872, 6, 740);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainScreensKt.TaskCard$lambda$16(DemoTask.this, onClick, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit TaskCard$lambda$15(final DemoTask demoTask, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C49@2264L948:MainScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1722563800, i, -1, "com.example.xie.workbench.TaskCard.<anonymous> (MainScreens.kt:49)");
            }
            Modifier m1447padding3ABfNKs = PaddingKt.m1447padding3ABfNKs(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(14.0f));
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1447padding3ABfNKs);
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
            Composer m4636constructorimpl = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1834767861, "C50@2408L33,51@2454L711,59@3178L24:MainScreens.kt#o00eoc");
            ComponentsKt.m8570IconTileFNF3uiM(ComponentsKt.glyph(demoTask.getDraft().getMode()), null, 0L, composer, 0, 6);
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(5.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, weight$default);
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
            Composer m4636constructorimpl2 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1488214644, "C52@2589L10,52@2550L77,53@2714L10,53@2644L108:MainScreens.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ(demoTask.getTitle(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 0, 12582912, 65534);
            LocalizedUiKt.m8673UiTextIbK3jfQ(demoTask.getDraft().getMode().getLabel() + " · " + demoTask.getTime(), null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
            Composer composer2 = composer;
            if (demoTask.getStatus() == TaskStatus.RUNNING || demoTask.getStatus() == TaskStatus.PAUSED) {
                composer2.startReplaceGroup(-1487932111);
                ComposerKt.sourceInformation(composer2, "55@2901L24,55@2866L150,56@3090L10,56@3037L96");
                ComposerKt.sourceInformationMarkerStart(composer2, -1017827594, "CC(remember):MainScreens.kt#9igjgp");
                boolean changedInstance = composer2.changedInstance(demoTask);
                Object rememberedValue = composer2.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda39
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(MainScreensKt.TaskCard$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11(DemoTask.this));
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ProgressIndicatorKt.m3004LinearProgressIndicatorGJbTh5U((Function0) rememberedValue, SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(5.0f)), CloudColors.INSTANCE.m8550getBlue0d7_KjU(), CloudColors.INSTANCE.m8551getBlueSoft0d7_KjU(), 0, 0.0f, null, composer, 3504, 112);
                LocalizedUiKt.m8673UiTextIbK3jfQ("演示进度 " + demoTask.getProgress() + "%", null, CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
                composer2 = composer;
            } else {
                composer2.startReplaceGroup(-1490763868);
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.StatusBadge(demoTask.getStatus(), composer2, 0);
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

    static final float TaskCard$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11(DemoTask demoTask) {
        return demoTask.getProgress() / 100.0f;
    }

    public static final void DevicesScreen(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(1252902109);
        ComposerKt.sourceInformation(startRestartGroup, "C(DevicesScreen)N(state)67@3376L77,67@3365L88:MainScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1252902109, i2, -1, "com.example.xie.workbench.DevicesScreen (MainScreens.kt:65)");
            }
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-263447816, true, new Function3() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainScreensKt.DevicesScreen$lambda$17(WorkbenchState.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, KyberEngine.KyberPolyBytes, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainScreensKt.DevicesScreen$lambda$18(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit DevicesScreen$lambda$17(WorkbenchState workbenchState, ColumnScope ScrollPage, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer, "C68@3420L27:MainScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-263447816, i, -1, "com.example.xie.workbench.DevicesScreen.<anonymous> (MainScreens.kt:68)");
            }
            UsbMachineScreensKt.LocalMachineSettings(workbenchState, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void DemoConnectionContent(final WorkbenchState workbenchState, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(135407628);
        ComposerKt.sourceInformation(startRestartGroup, "C(DemoConnectionContent)N(state)74@3564L103,74@3532L135,77@3683L710,77@3672L721:MainScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(135407628, i2, -1, "com.example.xie.workbench.DemoConnectionContent (MainScreens.kt:73)");
            }
            Boolean valueOf = Boolean.valueOf(workbenchState.getSearching());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1277715155, "CC(remember):MainScreens.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(workbenchState);
            MainScreensKt$DemoConnectionContent$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new MainScreensKt$DemoConnectionContent$1$1(workbenchState, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, startRestartGroup, 0);
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-802016473, true, new Function3() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda35
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainScreensKt.DemoConnectionContent$lambda$26(WorkbenchState.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, KyberEngine.KyberPolyBytes, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda36
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainScreensKt.DemoConnectionContent$lambda$27(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit DemoConnectionContent$lambda$26(final WorkbenchState workbenchState, ColumnScope ScrollPage, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer, "C78@3707L398,78@3697L408:MainScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-802016473, i, -1, "com.example.xie.workbench.DemoConnectionContent.<anonymous> (MainScreens.kt:78)");
            }
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(1888789965, true, new Function3() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainScreensKt.DemoConnectionContent$lambda$26$lambda$22(WorkbenchState.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 24576, 15);
            if (!workbenchState.getDevicesFound()) {
                composer.startReplaceGroup(26665979);
            } else {
                composer.startReplaceGroup(30783430);
                ComposerKt.sourceInformation(composer, "85@4170L203,85@4160L213");
                ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(618321896, true, new Function3() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MainScreensKt.DemoConnectionContent$lambda$26$lambda$25(WorkbenchState.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer, 54), composer, 24576, 15);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit DemoConnectionContent$lambda$26$lambda$22(final WorkbenchState workbenchState, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C79@3725L44,80@3821L10,80@3786L58,81@3951L54,81@3861L144:MainScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1888789965, i, -1, "com.example.xie.workbench.DemoConnectionContent.<anonymous>.<anonymous> (MainScreens.kt:79)");
            }
            ComponentsKt.m8570IconTileFNF3uiM(Glyph.DEVICE, SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(64.0f)), 0L, composer, 54, 4);
            LocalizedUiKt.m8673UiTextIbK3jfQ("演示设备", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), false, composer, 6, 0, 196606);
            String str = workbenchState.getSearching() ? "正在搜索演示设备…" : "搜索演示设备";
            boolean z = !workbenchState.getSearching();
            ComposerKt.sourceInformationMarkerStart(composer, -1644001981, "CC(remember):MainScreens.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainScreensKt.DemoConnectionContent$lambda$26$lambda$22$lambda$21$lambda$20(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton(str, null, z, null, (Function0) rememberedValue, composer, 0, 10);
            Composer composer2 = composer;
            if (workbenchState.getSearching()) {
                composer2.startReplaceGroup(-1643999043);
                ComposerKt.sourceInformation(composer2, "82@4043L48");
                ProgressIndicatorKt.m3009LinearProgressIndicatorrIrjwxo(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0L, 0, 0.0f, composer, 6, 30);
                composer2 = composer;
            } else {
                composer2.startReplaceGroup(571624085);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit DemoConnectionContent$lambda$26$lambda$22$lambda$21$lambda$20(WorkbenchState workbenchState) {
        workbenchState.setDevicesFound(false);
        workbenchState.setSearching(true);
        return Unit.INSTANCE;
    }

    static final Unit DemoConnectionContent$lambda$26$lambda$25(final WorkbenchState workbenchState, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C86@4228L10,86@4192L59,87@4298L57,87@4272L83:MainScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(618321896, i, -1, "com.example.xie.workbench.DemoConnectionContent.<anonymous>.<anonymous> (MainScreens.kt:86)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("写字机 A", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), false, composer, 6, 0, 196606);
            ComposerKt.sourceInformationMarkerStart(composer, 1501859361, "CC(remember):MainScreens.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainScreensKt.DemoConnectionContent$lambda$26$lambda$25$lambda$24$lambda$23(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("连接演示设备", null, false, false, (Function0) rememberedValue, composer, 6, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit DemoConnectionContent$lambda$26$lambda$25$lambda$24$lambda$23(WorkbenchState workbenchState) {
        workbenchState.setConnection(true);
        workbenchState.setSnackbar("已连接演示设备");
        return Unit.INSTANCE;
    }

    public static final void DeviceDetailScreen(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope endRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(-1737469597);
        ComposerKt.sourceInformation(startRestartGroup, "C(DeviceDetailScreen)N(state)97@4642L568,97@4631L579:MainScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1737469597, i2, -1, "com.example.xie.workbench.DeviceDetailScreen (MainScreens.kt:94)");
            }
            MachineConnectionState machine = state.getMachine();
            if (machine != null) {
                startRestartGroup.startReplaceGroup(1989168108);
                ComposerKt.sourceInformation(startRestartGroup, "*95@4516L34");
                UsbMachineScreensKt.MachineConnectionContent(state, machine, startRestartGroup, i2 & 14);
                startRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MainScreensKt.DeviceDetailScreen$lambda$29$lambda$28(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                startRestartGroup.startReplaceGroup(1989168107);
                startRestartGroup.endReplaceGroup();
                if (state.getConnected()) {
                    startRestartGroup.startReplaceGroup(1984724351);
                    startRestartGroup.endReplaceGroup();
                    ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1268083672, true, new Function3() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return MainScreensKt.DeviceDetailScreen$lambda$37(WorkbenchState.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, startRestartGroup, 54), startRestartGroup, KyberEngine.KyberPolyBytes, 3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    startRestartGroup.startReplaceGroup(1989275895);
                    ComposerKt.sourceInformation(startRestartGroup, "96@4588L28");
                    DemoConnectionContent(state, startRestartGroup, i2 & 14);
                    startRestartGroup.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup == null) {
                        return;
                    } else {
                        function2 = new Function2() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return MainScreensKt.DeviceDetailScreen$lambda$30(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                    }
                }
            }
            endRestartGroup.updateScope(function2);
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            function2 = new Function2() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainScreensKt.DeviceDetailScreen$lambda$38(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            endRestartGroup.updateScope(function2);
        }
    }

    static final Unit DeviceDetailScreen$lambda$37(final WorkbenchState workbenchState, ColumnScope ScrollPage, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer, "C98@4662L542,98@4652L552:MainScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1268083672, i, -1, "com.example.xie.workbench.DeviceDetailScreen.<anonymous> (MainScreens.kt:98)");
            }
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1082158270, true, new Function3() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda34
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainScreensKt.DeviceDetailScreen$lambda$37$lambda$36(WorkbenchState.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit DeviceDetailScreen$lambda$37$lambda$36(final WorkbenchState workbenchState, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C99@4676L277,104@5023L37,104@4966L94,105@5111L83,105@5073L121:MainScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1082158270, i, -1, "com.example.xie.workbench.DeviceDetailScreen.<anonymous>.<anonymous> (MainScreens.kt:99)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            Composer m4636constructorimpl = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1496019692, "C100@4794L22,101@4886L10,101@4833L76,102@4926L13:MainScreens.kt#o00eoc");
            ComponentsKt.m8570IconTileFNF3uiM(Glyph.DEVICE, null, 0L, composer, 6, 6);
            LocalizedUiKt.m8673UiTextIbK3jfQ("写字机 A", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), false, composer, 6, 0, 196604);
            ComponentsKt.m8568BadgeRIQooxk("演示连接", 0L, 0L, composer, 6, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "start_creation");
            ComposerKt.sourceInformationMarkerStart(composer, -572000249, "CC(remember):MainScreens.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainScreensKt.DeviceDetailScreen$lambda$37$lambda$36$lambda$33$lambda$32(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("开始创作", testTag, false, null, (Function0) rememberedValue, composer, 54, 12);
            ComposerKt.sourceInformationMarkerStart(composer, -571997387, "CC(remember):MainScreens.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(workbenchState);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda41
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainScreensKt.DeviceDetailScreen$lambda$37$lambda$36$lambda$35$lambda$34(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("断开演示设备", null, true, false, (Function0) rememberedValue2, composer, 390, 10);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit DeviceDetailScreen$lambda$37$lambda$36$lambda$33$lambda$32(WorkbenchState workbenchState) {
        workbenchState.openEditor(CreationMode.NOTE);
        return Unit.INSTANCE;
    }

    static final Unit DeviceDetailScreen$lambda$37$lambda$36$lambda$35$lambda$34(WorkbenchState workbenchState) {
        workbenchState.setConnection(false);
        workbenchState.setSnackbar("演示设备已断开");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x03d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AccountScreen(final com.example.xie.workbench.WorkbenchState r20, androidx.compose.runtime.Composer r21, final int r22) {
        /*
            Method dump skipped, instructions count: 1002
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.MainScreensKt.AccountScreen(com.example.xie.workbench.WorkbenchState, androidx.compose.runtime.Composer, int):void");
    }

    private static final boolean AccountScreen$lambda$40(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AccountScreen$lambda$41(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean AccountScreen$lambda$44(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AccountScreen$lambda$45(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean AccountScreen$lambda$49(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AccountScreen$lambda$50(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit AccountScreen$lambda$67(final AuthenticationState authenticationState, final MutableState mutableState, final WorkbenchState workbenchState, final MutableState mutableState2, final MutableState mutableState3, ColumnScope ScrollPage, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer, "C121@5749L116,123@5867L1001,121@5678L1190,135@6895L36,135@6877L529,142@7441L305,142@7415L331:MainScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1981611960, i, -1, "com.example.xie.workbench.AccountScreen.<anonymous> (MainScreens.kt:121)");
            }
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "account_card");
            Role m7361boximpl = Role.m7361boximpl(Role.INSTANCE.m7368getButtono7Vup1c());
            ComposerKt.sourceInformationMarkerStart(composer, -1658578724, "CC(remember):MainScreens.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(authenticationState) | composer.changed(mutableState) | composer.changedInstance(workbenchState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainScreensKt.AccountScreen$lambda$67$lambda$52$lambda$51(AuthenticationState.this, workbenchState, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.m8569CloudCard3Q90X8A(ClickableKt.m928clickableoSLSa3U$default(testTag, false, null, m7361boximpl, null, (Function0) rememberedValue, 11, null), 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1948419858, true, new Function3() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainScreensKt.AccountScreen$lambda$67$lambda$57(AuthenticationState.this, workbenchState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 24576, 14);
            RoundedCornerShape m1755RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C0747Dp.m8149constructorimpl(18.0f));
            long m8551getBlueSoft0d7_KjU = CloudColors.INSTANCE.m8551getBlueSoft0d7_KjU();
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1658542132, "CC(remember):MainScreens.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(workbenchState);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainScreensKt.AccountScreen$lambda$67$lambda$59$lambda$58(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SurfaceKt.m3201Surfaceo_FOJdg((Function0) rememberedValue2, fillMaxWidth$default, false, m1755RoundedCornerShape0680j_4, m8551getBlueSoft0d7_KjU, 0L, 0.0f, 0.0f, null, null, ComposableSingletons$MainScreensKt.INSTANCE.m8596getLambda$1590646573$app(), composer, 24624, 6, 996);
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, C0747Dp.m8149constructorimpl(0.0f), 0.0f, ComposableLambdaKt.rememberComposableLambda(-245143323, true, new Function3() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainScreensKt.AccountScreen$lambda$67$lambda$66(MutableState.this, workbenchState, mutableState3, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 24960, 11);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit AccountScreen$lambda$67$lambda$52$lambda$51(AuthenticationState authenticationState, WorkbenchState workbenchState, MutableState mutableState) {
        if ((authenticationState != null ? authenticationState.getUsername() : null) != null) {
            AccountScreen$lambda$45(mutableState, true);
        } else if (!workbenchState.getSignedIn()) {
            workbenchState.navigate(Route.LOGIN);
        }
        return Unit.INSTANCE;
    }

    static final Unit AccountScreen$lambda$67$lambda$57(AuthenticationState authenticationState, final WorkbenchState workbenchState, ColumnScope CloudCard, Composer composer, int i) {
        String demoName;
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C124@5881L871:MainScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1948419858, i, -1, "com.example.xie.workbench.AccountScreen.<anonymous>.<anonymous> (MainScreens.kt:124)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(14.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            Composer m4636constructorimpl = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -114202789, "C125@6004L239,128@6260L478:MainScreens.kt#o00eoc");
            SurfaceKt.m3198SurfaceT9BRK9s(TestTagKt.testTag(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(62.0f)), "account_avatar"), RoundedCornerShapeKt.getCircleShape(), CloudColors.INSTANCE.m8551getBlueSoft0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableSingletons$MainScreensKt.INSTANCE.getLambda$1371402511$app(), composer, 12583302, 120);
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(5.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, weight$default);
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
            Composer m4636constructorimpl2 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1542455431, "C129@6457L10,129@6360L168,130@6682L10,130@6549L171:MainScreens.kt#o00eoc");
            if (authenticationState == null || (demoName = authenticationState.getUsername()) == null) {
                demoName = workbenchState.getSignedIn() ? workbenchState.getDemoName() : "欢迎使用金干书写";
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(demoName, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), (authenticationState != null ? authenticationState.getUsername() : null) == null && !workbenchState.getSignedIn(), composer, 0, 0, 65534);
            LocalizedUiKt.m8673UiTextIbK3jfQ((authenticationState != null ? authenticationState.getUsername() : null) != null ? authenticationState.getCanWrite() ? "已登录" : "书写权限受限" : workbenchState.getSignedIn() ? "演示账户" : "未登录", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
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
            if ((authenticationState != null ? authenticationState.getUsername() : null) != null || workbenchState.getSignedIn()) {
                composer.startReplaceGroup(1101194708);
            } else {
                composer.startReplaceGroup(174287649);
                ComposerKt.sourceInformation(composer, "133@6827L31,133@6807L51");
                ComposerKt.sourceInformationMarkerStart(composer, 174288269, "CC(remember):MainScreens.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(workbenchState);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainScreensKt.AccountScreen$lambda$67$lambda$57$lambda$56$lambda$55(WorkbenchState.this);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.PrimaryButton("登录", null, false, null, (Function0) rememberedValue, composer, 6, 14);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit AccountScreen$lambda$67$lambda$57$lambda$56$lambda$55(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.LOGIN);
        return Unit.INSTANCE;
    }

    static final Unit AccountScreen$lambda$67$lambda$59$lambda$58(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.MEMBERSHIP);
        return Unit.INSTANCE;
    }

    static final Unit AccountScreen$lambda$67$lambda$66(final MutableState mutableState, final WorkbenchState workbenchState, final MutableState mutableState2, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C143@7486L21,143@7455L52,144@7520L13,145@7576L37,145@7546L67,146@7626L13,147@7716L20,147@7652L84:MainScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-245143323, i, -1, "com.example.xie.workbench.AccountScreen.<anonymous>.<anonymous> (MainScreens.kt:143)");
            }
            Glyph glyph = Glyph.PEN;
            ComposerKt.sourceInformationMarkerStart(composer, 640469338, "CC(remember):MainScreens.kt#9igjgp");
            boolean changed = composer.changed(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainScreensKt.AccountScreen$lambda$67$lambda$66$lambda$61$lambda$60(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph, "反馈问题", null, null, false, false, (Function0) rememberedValue, composer, 54, 60);
            ComponentsKt.FineDivider(composer, 0);
            Glyph glyph2 = Glyph.LOGS;
            ComposerKt.sourceInformationMarkerStart(composer, 640472234, "CC(remember):MainScreens.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainScreensKt.AccountScreen$lambda$67$lambda$66$lambda$63$lambda$62(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph2, "日志", null, null, false, false, (Function0) rememberedValue2, composer, 54, 60);
            ComponentsKt.FineDivider(composer, 0);
            Glyph glyph3 = Glyph.INFO;
            ComposerKt.sourceInformationMarkerStart(composer, 640476697, "CC(remember):MainScreens.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainScreensKt.AccountScreen$lambda$67$lambda$66$lambda$65$lambda$64(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph3, "版本", null, BuildConfig.VERSION_NAME, false, false, (Function0) rememberedValue3, composer, 1575990, 52);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit AccountScreen$lambda$67$lambda$66$lambda$61$lambda$60(MutableState mutableState) {
        AccountScreen$lambda$50(mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit AccountScreen$lambda$67$lambda$66$lambda$63$lambda$62(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.SESSION_LOG);
        return Unit.INSTANCE;
    }

    static final Unit AccountScreen$lambda$67$lambda$66$lambda$65$lambda$64(MutableState mutableState) {
        AccountScreen$lambda$41(mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit AccountScreen$lambda$71$lambda$70(MutableState mutableState) {
        AccountScreen$lambda$45(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit AccountScreen$lambda$73$lambda$72(WorkbenchState workbenchState, MutableState mutableState) {
        AccountScreen$lambda$45(mutableState, false);
        workbenchState.navigate(Route.MEMBERSHIP);
        return Unit.INSTANCE;
    }

    static final Unit AccountScreen$lambda$75$lambda$74(AuthenticationState authenticationState, MutableState mutableState) {
        AccountScreen$lambda$45(mutableState, false);
        authenticationState.logout();
        return Unit.INSTANCE;
    }

    static final Unit AccountScreen$lambda$77$lambda$76(MutableState mutableState) {
        AccountScreen$lambda$50(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit AccountScreen$lambda$80$lambda$79(WorkbenchState workbenchState, MutableState mutableState) {
        AccountScreen$lambda$50(mutableState, false);
        workbenchState.setSnackbar("反馈已提交，感谢你的建议。");
        return Unit.INSTANCE;
    }

    static final Unit AccountScreen$lambda$82$lambda$81(MutableState mutableState) {
        AccountScreen$lambda$41(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit AccountScreen$lambda$88$lambda$87(WorkbenchState workbenchState) {
        workbenchState.getSessionLog().startDiagnostics$app();
        return Unit.INSTANCE;
    }

    static final Unit AccountScreen$lambda$85$lambda$84(Context context, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)).addCategory("android.intent.category.BROWSABLE"));
        return Unit.INSTANCE;
    }
}
