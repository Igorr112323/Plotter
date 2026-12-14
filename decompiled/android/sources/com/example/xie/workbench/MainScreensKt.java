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
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.Role;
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
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.example.xie.BuildConfig;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.auth.AuthenticationState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.MotionController;
import com.example.xie.workbench.machine.MotionUiKt;
import com.example.xie.workbench.machine.UsbMachineScreensKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* JADX INFO: compiled from: MainScreens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a#\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\n\u001a\u0015\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0015\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0004\u001a\u0015\u0010\r\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0015\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0011X\u008a\u008e\u0002"}, m444d2 = {"TasksScreen", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "TaskCard", "task", "Lcom/example/xie/workbench/DemoTask;", "onClick", "Lkotlin/Function0;", "(Lcom/example/xie/workbench/DemoTask;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DevicesScreen", "DemoConnectionContent", "DeviceDetailScreen", "AccountScreen", "app", "showVersion", "", "showAccount", "showFeedback"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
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
        Composer composerStartRestartGroup = composer.startRestartGroup(2063107726);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TasksScreen)N(state)31@1225L797,31@1214L808:MainScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2063107726, i2, -1, "com.example.xie.workbench.TasksScreen (MainScreens.kt:30)");
            }
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(215721833, true, new Function3() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainScreensKt.TasksScreen$lambda$9(state, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, KyberEngine.KyberPolyBytes, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda38
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainScreensKt.TasksScreen$lambda$10(state, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0136  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    static final Unit TasksScreen$lambda$9(final WorkbenchState workbenchState, ColumnScope ScrollPage, Composer composer, int i) {
        boolean zContains;
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer, "C33@1394L25,33@1324L96,*42@1990L24,42@1975L39:MainScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(215721833, i, -1, "com.example.xie.workbench.TasksScreen.<anonymous> (MainScreens.kt:32)");
            }
            MachineConnectionState machine = workbenchState.getMachine();
            MotionController motion = machine != null ? machine.getMotion() : null;
            if (motion == null) {
                composer.startReplaceGroup(1298086591);
            } else {
                composer.startReplaceGroup(1298086592);
                ComposerKt.sourceInformation(composer, "*32@1297L17");
                MotionUiKt.MotionHistory(motion, composer, 0);
            }
            composer.endReplaceGroup();
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{"全部", "草稿", "进行中", "已完成", "异常"});
            String taskFilter = workbenchState.getTaskFilter();
            ComposerKt.sourceInformationMarkerStart(composer, 1150256738, "CC(remember):MainScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainScreensKt.TasksScreen$lambda$9$lambda$2$lambda$1(workbenchState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.ChoiceChips(listListOf, taskFilter, (Function1) objRememberedValue, null, false, composer, 6, 24);
            SnapshotStateList<DemoTask> tasks = workbenchState.getTasks();
            ArrayList arrayList = new ArrayList();
            for (DemoTask demoTask : tasks) {
                DemoTask demoTask2 = demoTask;
                String taskFilter2 = workbenchState.getTaskFilter();
                switch (taskFilter2.hashCode()) {
                    case 778102:
                        if (taskFilter2.equals("异常") && demoTask2.getStatus() != TaskStatus.INTERRUPTED) {
                            zContains = false;
                        } else {
                            zContains = true;
                        }
                        break;
                    case 1073174:
                        if (taskFilter2.equals("草稿") && demoTask2.getStatus() != TaskStatus.DRAFT) {
                            zContains = false;
                        } else {
                            zContains = true;
                        }
                        break;
                    case 23863670:
                        if (taskFilter2.equals("已完成") && demoTask2.getStatus() != TaskStatus.COMPLETED) {
                            zContains = false;
                        } else {
                            zContains = true;
                        }
                        break;
                    case 36492412:
                        zContains = taskFilter2.equals("进行中") ? CollectionsKt.listOf((Object[]) new TaskStatus[]{TaskStatus.RUNNING, TaskStatus.PAUSED}).contains(demoTask2.getStatus()) : true;
                        break;
                    default:
                        zContains = true;
                        break;
                }
                if (zContains) {
                    arrayList.add(demoTask);
                }
            }
            ArrayList<DemoTask> arrayList2 = arrayList;
            if (arrayList2.isEmpty()) {
                composer.startReplaceGroup(1150270371);
                ComposerKt.sourceInformation(composer, "41@1909L30,41@1817L122");
                String str = "暂无" + (Intrinsics.areEqual(workbenchState.getTaskFilter(), "全部") ? "" : workbenchState.getTaskFilter()) + "任务";
                ComposerKt.sourceInformationMarkerStart(composer, 1150273223, "CC(remember):MainScreens.kt#9igjgp");
                boolean zChangedInstance2 = composer.changedInstance(workbenchState);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainScreensKt.TasksScreen$lambda$9$lambda$5$lambda$4(workbenchState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.EmptyState(str, null, "去创作", (Function0) objRememberedValue2, composer, KyberEngine.KyberPolyBytes, 2);
            } else {
                composer.startReplaceGroup(1296835897);
            }
            composer.endReplaceGroup();
            for (final DemoTask demoTask3 : arrayList2) {
                ComposerKt.sourceInformationMarkerStart(composer, 1809141992, "CC(remember):MainScreens.kt#9igjgp");
                boolean zChangedInstance3 = composer.changedInstance(workbenchState) | composer.changedInstance(demoTask3);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainScreensKt.TasksScreen$lambda$9$lambda$8$lambda$7$lambda$6(workbenchState, demoTask3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                TaskCard(demoTask3, (Function0) objRememberedValue3, composer, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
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
        Composer composerStartRestartGroup = composer.startRestartGroup(87056323);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TaskCard)N(task,onClick)48@2254L964,48@2094L1124:MainScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(task) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onClick) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(87056323, i2, -1, "com.example.xie.workbench.TaskCard (MainScreens.kt:47)");
            }
            SurfaceKt.m3201Surfaceo_FOJdg(onClick, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "task_" + task.getId()), false, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(17.0f)), CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0.0f, 0.0f, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), null, ComposableLambdaKt.rememberComposableLambda(1722563800, true, new Function2() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainScreensKt.TaskCard$lambda$15(task, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 3) & 14) | 100687872, 6, 740);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainScreensKt.TaskCard$lambda$16(task, onClick, i, (Composer) obj, ((Integer) obj2).intValue());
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
            Modifier modifierM1447padding3ABfNKs = PaddingKt.m1447padding3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(14.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composer, 54);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1834767861, "C50@2408L33,51@2454L711,59@3178L24:MainScreens.kt#o00eoc");
            ComponentsKt.m8570IconTileFNF3uiM(ComponentsKt.glyph(demoTask.getDraft().getMode()), null, 0L, composer, 0, 6);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(5.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer, 6);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1488214644, "C52@2589L10,52@2550L77,53@2714L10,53@2644L108:MainScreens.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ(demoTask.getTitle(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 0, 12582912, 65534);
            LocalizedUiKt.m8673UiTextIbK3jfQ(demoTask.getDraft().getMode().getLabel() + " · " + demoTask.getTime(), null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
            Composer composer2 = composer;
            if (demoTask.getStatus() == TaskStatus.RUNNING || demoTask.getStatus() == TaskStatus.PAUSED) {
                composer2.startReplaceGroup(-1487932111);
                ComposerKt.sourceInformation(composer2, "55@2901L24,55@2866L150,56@3090L10,56@3037L96");
                ComposerKt.sourceInformationMarkerStart(composer2, -1017827594, "CC(remember):MainScreens.kt#9igjgp");
                boolean zChangedInstance = composer2.changedInstance(demoTask);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda39
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(MainScreensKt.TaskCard$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11(demoTask));
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ProgressIndicatorKt.m3004LinearProgressIndicatorGJbTh5U((Function0) objRememberedValue, SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(5.0f)), CloudColors.INSTANCE.m8550getBlue0d7_KjU(), CloudColors.INSTANCE.m8551getBlueSoft0d7_KjU(), 0, 0.0f, null, composer, 3504, 112);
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
        Composer composerStartRestartGroup = composer.startRestartGroup(1252902109);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DevicesScreen)N(state)67@3376L77,67@3365L88:MainScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1252902109, i2, -1, "com.example.xie.workbench.DevicesScreen (MainScreens.kt:65)");
            }
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-263447816, true, new Function3() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainScreensKt.DevicesScreen$lambda$17(state, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, KyberEngine.KyberPolyBytes, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainScreensKt.DevicesScreen$lambda$18(state, i, (Composer) obj, ((Integer) obj2).intValue());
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
        Composer composerStartRestartGroup = composer.startRestartGroup(135407628);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DemoConnectionContent)N(state)74@3564L103,74@3532L135,77@3683L710,77@3672L721:MainScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(135407628, i2, -1, "com.example.xie.workbench.DemoConnectionContent (MainScreens.kt:73)");
            }
            Boolean boolValueOf = Boolean.valueOf(workbenchState.getSearching());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1277715155, "CC(remember):MainScreens.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(workbenchState);
            MainScreensKt$DemoConnectionContent$1$1 mainScreensKt$DemoConnectionContent$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || mainScreensKt$DemoConnectionContent$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                mainScreensKt$DemoConnectionContent$1$1RememberedValue = new MainScreensKt$DemoConnectionContent$1$1(workbenchState, null);
                composerStartRestartGroup.updateRememberedValue(mainScreensKt$DemoConnectionContent$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) mainScreensKt$DemoConnectionContent$1$1RememberedValue, composerStartRestartGroup, 0);
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-802016473, true, new Function3() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda35
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainScreensKt.DemoConnectionContent$lambda$26(workbenchState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, KyberEngine.KyberPolyBytes, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda36
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainScreensKt.DemoConnectionContent$lambda$27(workbenchState, i, (Composer) obj, ((Integer) obj2).intValue());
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
                    return MainScreensKt.DemoConnectionContent$lambda$26$lambda$22(workbenchState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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
                        return MainScreensKt.DemoConnectionContent$lambda$26$lambda$25(workbenchState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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
            ComponentsKt.m8570IconTileFNF3uiM(Glyph.DEVICE, SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(64.0f)), 0L, composer, 54, 4);
            LocalizedUiKt.m8673UiTextIbK3jfQ("演示设备", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), false, composer, 6, 0, 196606);
            String str = workbenchState.getSearching() ? "正在搜索演示设备…" : "搜索演示设备";
            boolean z = !workbenchState.getSearching();
            ComposerKt.sourceInformationMarkerStart(composer, -1644001981, "CC(remember):MainScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainScreensKt.DemoConnectionContent$lambda$26$lambda$22$lambda$21$lambda$20(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton(str, null, z, null, (Function0) objRememberedValue, composer, 0, 10);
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
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainScreensKt.DemoConnectionContent$lambda$26$lambda$25$lambda$24$lambda$23(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("连接演示设备", null, false, false, (Function0) objRememberedValue, composer, 6, 14);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1737469597);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DeviceDetailScreen)N(state)97@4642L568,97@4631L579:MainScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1737469597, i2, -1, "com.example.xie.workbench.DeviceDetailScreen (MainScreens.kt:94)");
            }
            MachineConnectionState machine = state.getMachine();
            if (machine != null) {
                composerStartRestartGroup.startReplaceGroup(1989168108);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*95@4516L34");
                UsbMachineScreensKt.MachineConnectionContent(state, machine, composerStartRestartGroup, i2 & 14);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MainScreensKt.DeviceDetailScreen$lambda$29$lambda$28(state, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                composerStartRestartGroup.startReplaceGroup(1989168107);
                composerStartRestartGroup.endReplaceGroup();
                if (state.getConnected()) {
                    composerStartRestartGroup.startReplaceGroup(1984724351);
                    composerStartRestartGroup.endReplaceGroup();
                    ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1268083672, true, new Function3() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return MainScreensKt.DeviceDetailScreen$lambda$37(state, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, KyberEngine.KyberPolyBytes, 3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composerStartRestartGroup.startReplaceGroup(1989275895);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "96@4588L28");
                    DemoConnectionContent(state, composerStartRestartGroup, i2 & 14);
                    composerStartRestartGroup.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    } else {
                        function2 = new Function2() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return MainScreensKt.DeviceDetailScreen$lambda$30(state, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                    }
                }
            }
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainScreensKt.DeviceDetailScreen$lambda$38(state, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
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
                    return MainScreensKt.DeviceDetailScreen$lambda$37$lambda$36(workbenchState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "start_creation");
            ComposerKt.sourceInformationMarkerStart(composer, -572000249, "CC(remember):MainScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainScreensKt.DeviceDetailScreen$lambda$37$lambda$36$lambda$33$lambda$32(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("开始创作", modifierTestTag, false, null, (Function0) objRememberedValue, composer, 54, 12);
            ComposerKt.sourceInformationMarkerStart(composer, -571997387, "CC(remember):MainScreens.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(workbenchState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda41
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainScreensKt.DeviceDetailScreen$lambda$37$lambda$36$lambda$35$lambda$34(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("断开演示设备", null, true, false, (Function0) objRememberedValue2, composer, 390, 10);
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

    /* JADX WARN: Code duplicated, block: B:69:0x0238  */
    public static final void AccountScreen(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Composer composer2;
        int i3;
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-465262035);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AccountScreen)N(state)115@5332L7,116@5363L34,117@5472L25,117@5455L42,118@5532L19,118@5502L49,119@5627L25,119@5610L42,120@5668L2084,120@5657L2095:MainScreens.kt#o00eoc");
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
                ComposerKt.traceEventStart(-465262035, i2, -1, "com.example.xie.workbench.AccountScreen (MainScreens.kt:113)");
            }
            final AuthenticationState authentication = state.getAuthentication();
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -440212049, "CC(remember):MainScreens.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -440208570, "CC(remember):MainScreens.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue2, composerStartRestartGroup, 48);
            String username = authentication != null ? authentication.getUsername() : null;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -440206656, "CC(remember):MainScreens.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(mutableState2);
            MainScreensKt$AccountScreen$1$1 mainScreensKt$AccountScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || mainScreensKt$AccountScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                mainScreensKt$AccountScreen$1$1RememberedValue = new MainScreensKt$AccountScreen$1$1(mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(mainScreensKt$AccountScreen$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(username, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) mainScreensKt$AccountScreen$1$1RememberedValue, composerStartRestartGroup, 0);
            Object[] objArr2 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -440203610, "CC(remember):MainScreens.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue3, composerStartRestartGroup, 48);
            composer2 = composerStartRestartGroup;
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1981611960, true, new Function3() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainScreensKt.AccountScreen$lambda$67(authentication, mutableState2, state, mutableState3, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, KyberEngine.KyberPolyBytes, 3);
            if (AccountScreen$lambda$44(mutableState2)) {
                if ((authentication != null ? authentication.getUsername() : null) != null) {
                    composer2.startReplaceGroup(-440133859);
                    ComposerKt.sourceInformation(composer2, "152@7892L22,153@7938L121,154@8079L19,155@8116L52,156@8187L33,150@7794L432");
                    String username2 = authentication.getUsername();
                    Intrinsics.checkNotNull(username2);
                    boolean canWrite = authentication.getCanWrite();
                    ComposerKt.sourceInformationMarkerStart(composer2, -440131133, "CC(remember):MainScreens.kt#9igjgp");
                    boolean zChangedInstance = composer2.changedInstance(authentication);
                    MainScreensKt$AccountScreen$3$1 mainScreensKt$AccountScreen$3$1RememberedValue = composer2.rememberedValue();
                    if (zChangedInstance || mainScreensKt$AccountScreen$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        mainScreensKt$AccountScreen$3$1RememberedValue = new MainScreensKt$AccountScreen$3$1(authentication, null);
                        composer2.updateRememberedValue(mainScreensKt$AccountScreen$3$1RememberedValue);
                    }
                    Function1 function1 = (Function1) mainScreensKt$AccountScreen$3$1RememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerStart(composer2, -440129562, "CC(remember):MainScreens.kt#9igjgp");
                    boolean zChangedInstance2 = composer2.changedInstance(authentication);
                    MainScreensKt$AccountScreen$4$1 mainScreensKt$AccountScreen$4$1RememberedValue = composer2.rememberedValue();
                    if (zChangedInstance2 || mainScreensKt$AccountScreen$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        mainScreensKt$AccountScreen$4$1RememberedValue = new MainScreensKt$AccountScreen$4$1(authentication, null);
                        composer2.updateRememberedValue(mainScreensKt$AccountScreen$4$1RememberedValue);
                    }
                    Function1 function2 = (Function1) mainScreensKt$AccountScreen$4$1RememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerStart(composer2, -440125152, "CC(remember):MainScreens.kt#9igjgp");
                    boolean zChanged2 = composer2.changed(mutableState2);
                    Object objRememberedValue4 = composer2.rememberedValue();
                    if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainScreensKt.AccountScreen$lambda$71$lambda$70(mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue4);
                    }
                    Function0 function0 = (Function0) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerStart(composer2, -440123935, "CC(remember):MainScreens.kt#9igjgp");
                    boolean zChanged3 = composer2.changed(mutableState2) | composer2.changedInstance(state);
                    Object objRememberedValue5 = composer2.rememberedValue();
                    if (zChanged3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainScreensKt.AccountScreen$lambda$73$lambda$72(state, mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue5);
                    }
                    Function0 function3 = (Function0) objRememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerStart(composer2, -440121682, "CC(remember):MainScreens.kt#9igjgp");
                    boolean zChanged4 = composer2.changed(mutableState2) | composer2.changedInstance(authentication);
                    Object objRememberedValue6 = composer2.rememberedValue();
                    if (zChanged4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainScreensKt.AccountScreen$lambda$75$lambda$74(authentication, mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    i3 = -766993771;
                    AccountScreensKt.AccountDetailsDialog(username2, canWrite, function1, function2, function0, function3, (Function0) objRememberedValue6, composer2, 0);
                    composer2 = composer2;
                } else {
                    i3 = -766993771;
                    composer2.startReplaceGroup(-766993771);
                }
            } else {
                i3 = -766993771;
                composer2.startReplaceGroup(-766993771);
            }
            composer2.endReplaceGroup();
            if (AccountScreen$lambda$49(mutableState3)) {
                composer2.startReplaceGroup(-440119369);
                ComposerKt.sourceInformation(composer2, "159@8281L20,160@8318L276,165@8616L51,158@8247L426");
                str = "CC(remember):MainScreens.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composer2, -440118687, str);
                boolean zChanged5 = composer2.changed(mutableState3);
                Object objRememberedValue7 = composer2.rememberedValue();
                if (zChanged5 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainScreensKt.AccountScreen$lambda$77$lambda$76(mutableState3);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue7);
                }
                Function0 function4 = (Function0) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, -440117247, str);
                boolean zChangedInstance3 = composer2.changedInstance(authentication) | composer2.changedInstance(context);
                MainScreensKt$AccountScreen$9$1 mainScreensKt$AccountScreen$9$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance3 || mainScreensKt$AccountScreen$9$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    mainScreensKt$AccountScreen$9$1RememberedValue = new MainScreensKt$AccountScreen$9$1(authentication, context, null);
                    composer2.updateRememberedValue(mainScreensKt$AccountScreen$9$1RememberedValue);
                }
                Function3 function5 = (Function3) mainScreensKt$AccountScreen$9$1RememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, -440107936, str);
                boolean zChanged6 = composer2.changed(mutableState3) | composer2.changedInstance(state);
                Object objRememberedValue8 = composer2.rememberedValue();
                if (zChanged6 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainScreensKt.AccountScreen$lambda$80$lambda$79(state, mutableState3);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                FeedbackDialogKt.FeedbackDialog(function4, function5, (Function0) objRememberedValue8, composer2, 0);
            } else {
                str = r14;
                composer2.startReplaceGroup(i3);
            }
            composer2.endReplaceGroup();
            if (AccountScreen$lambda$40(mutableState)) {
                composer2.startReplaceGroup(-440103893);
                ComposerKt.sourceInformation(composer2, "168@8726L19,170@8822L239,174@9081L170,175@9269L1048,169@8769L37,167@8693L1630");
                ComposerKt.sourceInformationMarkerStart(composer2, -440104448, str);
                Object objRememberedValue9 = composer2.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainScreensKt.AccountScreen$lambda$82$lambda$81(mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue9);
                }
                Function0 function6 = (Function0) objRememberedValue9;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, -440101156, str);
                boolean zChangedInstance4 = composer2.changedInstance(authentication) | composer2.changedInstance(context);
                MainScreensKt$AccountScreen$12$1 mainScreensKt$AccountScreen$12$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance4 || mainScreensKt$AccountScreen$12$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    mainScreensKt$AccountScreen$12$1RememberedValue = new MainScreensKt$AccountScreen$12$1(authentication, context, null);
                    composer2.updateRememberedValue(mainScreensKt$AccountScreen$12$1RememberedValue);
                }
                Function1 function7 = (Function1) mainScreensKt$AccountScreen$12$1RememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, -440092937, str);
                boolean zChangedInstance5 = composer2.changedInstance(context);
                Object objRememberedValue10 = composer2.rememberedValue();
                if (zChangedInstance5 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function1() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainScreensKt.AccountScreen$lambda$85$lambda$84(context, (String) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                }
                Function1 function8 = (Function1) objRememberedValue10;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, -440086043, str);
                boolean zChangedInstance6 = composer2.changedInstance(state) | composer2.changedInstance(authentication) | composer2.changedInstance(context);
                MainScreensKt$AccountScreen$14$1 mainScreensKt$AccountScreen$14$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance6 || mainScreensKt$AccountScreen$14$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    mainScreensKt$AccountScreen$14$1RememberedValue = new MainScreensKt$AccountScreen$14$1(state, authentication, context, null);
                    composer2.updateRememberedValue(mainScreensKt$AccountScreen$14$1RememberedValue);
                }
                Function3 function9 = (Function3) mainScreensKt$AccountScreen$14$1RememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, -440103054, str);
                boolean zChangedInstance7 = composer2.changedInstance(state);
                Object objRememberedValue11 = composer2.rememberedValue();
                if (zChangedInstance7 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainScreensKt.AccountScreen$lambda$88$lambda$87(state);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue11);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Composer composer3 = composer2;
                VersionDialogKt.VersionDialog(function6, function7, function8, function9, (Function0) objRememberedValue11, composer3, 6, 0);
                composer2 = composer3;
            } else {
                composer2.startReplaceGroup(i3);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainScreensKt.AccountScreen$lambda$89(state, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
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
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "account_card");
            Role roleM7361boximpl = Role.m7361boximpl(Role.INSTANCE.m7368getButtono7Vup1c());
            ComposerKt.sourceInformationMarkerStart(composer, -1658578724, "CC(remember):MainScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(authenticationState) | composer.changed(mutableState) | composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainScreensKt.AccountScreen$lambda$67$lambda$52$lambda$51(authenticationState, workbenchState, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.m8569CloudCard3Q90X8A(ClickableKt.m928clickableoSLSa3U$default(modifierTestTag, false, null, roleM7361boximpl, null, (Function0) objRememberedValue, 11, null), 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1948419858, true, new Function3() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainScreensKt.AccountScreen$lambda$67$lambda$57(authenticationState, workbenchState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 24576, 14);
            RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(18.0f));
            long jM8551getBlueSoft0d7_KjU = CloudColors.INSTANCE.m8551getBlueSoft0d7_KjU();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1658542132, "CC(remember):MainScreens.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(workbenchState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainScreensKt.AccountScreen$lambda$67$lambda$59$lambda$58(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SurfaceKt.m3201Surfaceo_FOJdg((Function0) objRememberedValue2, modifierFillMaxWidth$default, false, roundedCornerShapeM1755RoundedCornerShape0680j_4, jM8551getBlueSoft0d7_KjU, 0L, 0.0f, 0.0f, null, null, ComposableSingletons$MainScreensKt.INSTANCE.m8596getLambda$1590646573$app(), composer, 24624, 6, 996);
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, C1364Dp.m8149constructorimpl(0.0f), 0.0f, ComposableLambdaKt.rememberComposableLambda(-245143323, true, new Function3() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainScreensKt.AccountScreen$lambda$67$lambda$66(mutableState2, workbenchState, mutableState3, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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
        String str;
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C124@5881L871:MainScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1948419858, i, -1, "com.example.xie.workbench.AccountScreen.<anonymous>.<anonymous> (MainScreens.kt:124)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(14.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -114202789, "C125@6004L239,128@6260L478:MainScreens.kt#o00eoc");
            SurfaceKt.m3198SurfaceT9BRK9s(TestTagKt.testTag(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(62.0f)), "account_avatar"), RoundedCornerShapeKt.getCircleShape(), CloudColors.INSTANCE.m8551getBlueSoft0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableSingletons$MainScreensKt.INSTANCE.getLambda$1371402511$app(), composer, 12583302, 120);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(5.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer, 6);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1542455431, "C129@6457L10,129@6360L168,130@6682L10,130@6549L171:MainScreens.kt#o00eoc");
            if (authenticationState == null || (demoName = authenticationState.getUsername()) == null) {
                demoName = workbenchState.getSignedIn() ? workbenchState.getDemoName() : "欢迎使用金干书写";
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(demoName, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), (authenticationState != null ? authenticationState.getUsername() : null) == null && !workbenchState.getSignedIn(), composer, 0, 0, 65534);
            if ((authenticationState != null ? authenticationState.getUsername() : null) != null) {
                str = authenticationState.getCanWrite() ? "已登录" : "书写权限受限";
            } else {
                str = workbenchState.getSignedIn() ? "演示账户" : "未登录";
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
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
                boolean zChangedInstance = composer.changedInstance(workbenchState);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainScreensKt.AccountScreen$lambda$67$lambda$57$lambda$56$lambda$55(workbenchState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.PrimaryButton("登录", null, false, null, (Function0) objRememberedValue, composer, 6, 14);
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
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainScreensKt.AccountScreen$lambda$67$lambda$66$lambda$61$lambda$60(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph, "反馈问题", null, null, false, false, (Function0) objRememberedValue, composer, 54, 60);
            ComponentsKt.FineDivider(composer, 0);
            Glyph glyph2 = Glyph.LOGS;
            ComposerKt.sourceInformationMarkerStart(composer, 640472234, "CC(remember):MainScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainScreensKt.AccountScreen$lambda$67$lambda$66$lambda$63$lambda$62(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph2, "日志", null, null, false, false, (Function0) objRememberedValue2, composer, 54, 60);
            ComponentsKt.FineDivider(composer, 0);
            Glyph glyph3 = Glyph.INFO;
            ComposerKt.sourceInformationMarkerStart(composer, 640476697, "CC(remember):MainScreens.kt#9igjgp");
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.MainScreensKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainScreensKt.AccountScreen$lambda$67$lambda$66$lambda$65$lambda$64(mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph3, "版本", null, BuildConfig.VERSION_NAME, false, false, (Function0) objRememberedValue3, composer, 1575990, 52);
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
