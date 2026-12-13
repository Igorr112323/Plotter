package com.example.xie.workbench;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.p003ui.theme.ThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: WorkbenchPreviews.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0004\u001a\r\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0006\u001a\r\u0010\b\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0006\u001a\r\u0010\t\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0006\u001a\r\u0010\n\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u000b\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0006\u001a\r\u0010\f\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0006\u001a\r\u0010\r\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u000e\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0006¨\u0006\u0011"}, m444d2 = {"WorkbenchPreview", "", "route", "Lcom/example/xie/workbench/Route;", "(Lcom/example/xie/workbench/Route;Landroidx/compose/runtime/Composer;I)V", "HomePreview", "(Landroidx/compose/runtime/Composer;I)V", "LoginPreview", "TasksPreview", "MachinePreview", "DevicesPreview", "AccountPreview", "NotePreview", "GridPreview", "FondantPreview", "LargeTextPreview", "LandscapePreview", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class WorkbenchPreviewsKt {
    static final Unit AccountPreview$lambda$9(int i, Composer composer, int i2) {
        AccountPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit DevicesPreview$lambda$8(int i, Composer composer, int i2) {
        DevicesPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FondantPreview$lambda$12(int i, Composer composer, int i2) {
        FondantPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit GridPreview$lambda$11(int i, Composer composer, int i2) {
        GridPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit HomePreview$lambda$4(int i, Composer composer, int i2) {
        HomePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LandscapePreview$lambda$14(int i, Composer composer, int i2) {
        LandscapePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LargeTextPreview$lambda$13(int i, Composer composer, int i2) {
        LargeTextPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LoginPreview$lambda$5(int i, Composer composer, int i2) {
        LoginPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MachinePreview$lambda$7(int i, Composer composer, int i2) {
        MachinePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit NotePreview$lambda$10(int i, Composer composer, int i2) {
        NotePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TasksPreview$lambda$6(int i, Composer composer, int i2) {
        TasksPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchPreview$lambda$3(Route route, int i, Composer composer, int i2) {
        WorkbenchPreview(route, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final void WorkbenchPreview(final Route route, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1129436616);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WorkbenchPreview)N(route)9@285L55,10@354L23,10@345L32:WorkbenchPreviews.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(route.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1129436616, i2, -1, "com.example.xie.workbench.WorkbenchPreview (WorkbenchPreviews.kt:8)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1238135521, "CC(remember):WorkbenchPreviews.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Object obj = objRememberedValue;
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                WorkbenchState workbenchState = new WorkbenchState();
                workbenchState.navigate(route);
                composerStartRestartGroup.updateRememberedValue(workbenchState);
                obj = workbenchState;
            }
            final WorkbenchState workbenchState2 = (WorkbenchState) obj;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ThemeKt.XieTheme(ComposableLambdaKt.rememberComposableLambda(-892908054, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchPreviewsKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return WorkbenchPreviewsKt.WorkbenchPreview$lambda$2(workbenchState2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchPreviewsKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return WorkbenchPreviewsKt.WorkbenchPreview$lambda$3(route, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    static final Unit WorkbenchPreview$lambda$2(WorkbenchState workbenchState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C10@356L19:WorkbenchPreviews.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-892908054, i, -1, "com.example.xie.workbench.WorkbenchPreview.<anonymous> (WorkbenchPreviews.kt:10)");
            }
            WorkbenchAppKt.WorkbenchApp(workbenchState, null, null, false, null, composer, 0, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final void HomePreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1062176339);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(HomePreview)14@514L28:WorkbenchPreviews.kt#o00eoc");
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1062176339, i, -1, "com.example.xie.workbench.HomePreview (WorkbenchPreviews.kt:14)");
            }
            WorkbenchPreview(Route.HOME, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchPreviewsKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchPreviewsKt.HomePreview$lambda$4(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void LoginPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(997304869);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LoginPreview)17@678L29:WorkbenchPreviews.kt#o00eoc");
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(997304869, i, -1, "com.example.xie.workbench.LoginPreview (WorkbenchPreviews.kt:17)");
            }
            WorkbenchPreview(Route.LOGIN, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchPreviewsKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchPreviewsKt.LoginPreview$lambda$5(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void TasksPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(713856288);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TasksPreview)20@843L29:WorkbenchPreviews.kt#o00eoc");
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(713856288, i, -1, "com.example.xie.workbench.TasksPreview (WorkbenchPreviews.kt:20)");
            }
            WorkbenchPreview(Route.TASKS, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchPreviewsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchPreviewsKt.TasksPreview$lambda$6(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void MachinePreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-606729081);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MachinePreview)23@1010L31:WorkbenchPreviews.kt#o00eoc");
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-606729081, i, -1, "com.example.xie.workbench.MachinePreview (WorkbenchPreviews.kt:23)");
            }
            WorkbenchPreview(Route.MACHINE, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchPreviewsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchPreviewsKt.MachinePreview$lambda$7(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void DevicesPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(656949681);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DevicesPreview)26@1179L31:WorkbenchPreviews.kt#o00eoc");
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(656949681, i, -1, "com.example.xie.workbench.DevicesPreview (WorkbenchPreviews.kt:26)");
            }
            WorkbenchPreview(Route.DEVICES, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchPreviewsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchPreviewsKt.DevicesPreview$lambda$8(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void AccountPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(202749537);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AccountPreview)29@1348L31:WorkbenchPreviews.kt#o00eoc");
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(202749537, i, -1, "com.example.xie.workbench.AccountPreview (WorkbenchPreviews.kt:29)");
            }
            WorkbenchPreview(Route.ACCOUNT, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchPreviewsKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchPreviewsKt.AccountPreview$lambda$9(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void NotePreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(533255968);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NotePreview)32@1514L28:WorkbenchPreviews.kt#o00eoc");
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(533255968, i, -1, "com.example.xie.workbench.NotePreview (WorkbenchPreviews.kt:32)");
            }
            WorkbenchPreview(Route.NOTE, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchPreviewsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchPreviewsKt.NotePreview$lambda$10(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void GridPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(966037580);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(GridPreview)35@1677L28:WorkbenchPreviews.kt#o00eoc");
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(966037580, i, -1, "com.example.xie.workbench.GridPreview (WorkbenchPreviews.kt:35)");
            }
            WorkbenchPreview(Route.GRID, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchPreviewsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchPreviewsKt.GridPreview$lambda$11(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void FondantPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(708132902);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FondantPreview)38@1843L31:WorkbenchPreviews.kt#o00eoc");
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(708132902, i, -1, "com.example.xie.workbench.FondantPreview (WorkbenchPreviews.kt:38)");
            }
            WorkbenchPreview(Route.FONDANT, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchPreviewsKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchPreviewsKt.FondantPreview$lambda$12(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void LargeTextPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1760384742);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LargeTextPreview)41@2030L28:WorkbenchPreviews.kt#o00eoc");
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1760384742, i, -1, "com.example.xie.workbench.LargeTextPreview (WorkbenchPreviews.kt:41)");
            }
            WorkbenchPreview(Route.NOTE, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchPreviewsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchPreviewsKt.LargeTextPreview$lambda$13(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void LandscapePreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1773679379);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LandscapePreview)44@2197L28:WorkbenchPreviews.kt#o00eoc");
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1773679379, i, -1, "com.example.xie.workbench.LandscapePreview (WorkbenchPreviews.kt:44)");
            }
            WorkbenchPreview(Route.GRID, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchPreviewsKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchPreviewsKt.LandscapePreview$lambda$14(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
