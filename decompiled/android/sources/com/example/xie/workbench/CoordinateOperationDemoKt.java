package com.example.xie.workbench;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.example.xie.C1825R;
import com.example.xie.workbench.machine.CoordinateConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoordinateOperationDemo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0001¢\u0006\u0002\u0010\t\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\n"}, m444d2 = {"coordinateDemoSteps", "", "Lcom/example/xie/workbench/NoteDemoStep;", "getCoordinateDemoSteps", "()Ljava/util/List;", "CoordinateOperationDemo", "", "onFinish", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class CoordinateOperationDemoKt {
    private static final List<NoteDemoStep> coordinateDemoSteps = CollectionsKt.listOf((Object[]) new NoteDemoStep[]{new NoteDemoStep(Route.COORDINATE_DEMO.getTitle(), "设置设备的轴方向和笔的起点。", "coordinate_overview", NoteDemoScene.COORDINATE_SETTINGS, C1825R.raw.coordinate_demo_voice_overview, CollectionsKt.listOf(NoteOperationDemoKt.SettingsDemoOverview), null, 64, null), new NoteDemoStep("打开坐标系", "在「设置」页面点「坐标系」。", "coordinate_open", NoteDemoScene.SETTINGS, C1825R.raw.coordinate_demo_voice_open, CollectionsKt.listOf((Object[]) new String[]{Route.COORDINATES.getTitle(), Route.DEVICES.getTitle()}), null, 64, null), new NoteDemoStep("反转 X 轴", "开启后，X 轴朝相反方向移动。", "coordinate_invert_x", NoteDemoScene.COORDINATE_SETTINGS, C1825R.raw.coordinate_demo_voice_invert_x, CollectionsKt.listOf("反转 X 轴"), null, 64, null), new NoteDemoStep("反转 Y 轴", "开启后，Y 轴朝相反方向移动。", "coordinate_invert_y", NoteDemoScene.COORDINATE_SETTINGS, C1825R.raw.coordinate_demo_voice_invert_y, CollectionsKt.listOf("反转 Y 轴"), null, 64, null), new NoteDemoStep("对调 X / Y 轴", "开启后，横向和纵向运动互换。\n请按设备实际方向设置。", "coordinate_swap", NoteDemoScene.COORDINATE_SETTINGS, C1825R.raw.coordinate_demo_voice_swap, CollectionsKt.listOf("对调 X / Y 轴"), null, 64, null), new NoteDemoStep("设置笔的起点", "左上、左下、右上、右下。\n这里以左上为例。\n笔尖对准所选角。", "coordinate_origin", NoteDemoScene.COORDINATE_SETTINGS, C1825R.raw.coordinate_demo_voice_origin, CollectionsKt.listOf("笔的起点"), null, 64, null), new NoteDemoStep("保存或取消", "点「保存」应用设置。\n点「取消」放弃修改。", "coordinate_save", NoteDemoScene.COORDINATE_SETTINGS, C1825R.raw.coordinate_demo_voice_save, CollectionsKt.listOf((Object[]) new String[]{"取消", "保存"}), null, 64, null), CollectionsKt.last((List) NoteDemoStepsKt.getNoteDemoSteps())});

    /* JADX INFO: compiled from: CoordinateOperationDemo.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NoteDemoScene.values().length];
            try {
                iArr[NoteDemoScene.COORDINATE_SETTINGS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NoteDemoScene.SETTINGS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit CoordinateOperationDemo$lambda$4(Function0 function0, int i, Composer composer, int i2) {
        CoordinateOperationDemo(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final List<NoteDemoStep> getCoordinateDemoSteps() {
        return coordinateDemoSteps;
    }

    public static final void CoordinateOperationDemo(Function0<Unit> onFinish, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Composer composerStartRestartGroup = composer.startRestartGroup(1425336772);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CoordinateOperationDemo)N(onFinish)48@1859L8,48@1869L629,48@1756L742:CoordinateOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onFinish) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1425336772, i2, -1, "com.example.xie.workbench.CoordinateOperationDemo (CoordinateOperationDemo.kt:46)");
            }
            final CreationMode creationMode = CreationMode.NOTE;
            List<NoteDemoStep> list = coordinateDemoSteps;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -345922708, "CC(remember):CoordinateOperationDemo.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.CoordinateOperationDemoKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CoordinateOperationDemoKt.CoordinateOperationDemo$lambda$1$lambda$0((NoteDemoStep) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -345921767, "CC(remember):CoordinateOperationDemo.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function2() { // from class: com.example.xie.workbench.CoordinateOperationDemoKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CoordinateOperationDemoKt.CoordinateOperationDemo$lambda$3$lambda$2(creationMode, (WorkbenchState) obj, (NoteDemoStep) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            function0 = onFinish;
            NoteOperationDemoKt.OperationDemo(list, creationMode, "coordinate_operation_demo", function0, function1, null, (Function2) objRememberedValue2, composerStartRestartGroup, ((i2 << 9) & 7168) | 1597872, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function0 = onFinish;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.CoordinateOperationDemoKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CoordinateOperationDemoKt.CoordinateOperationDemo$lambda$4(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Float CoordinateOperationDemo$lambda$1$lambda$0(NoteDemoStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(0.54f);
    }

    static final Unit CoordinateOperationDemo$lambda$3$lambda$2(CreationMode creationMode, WorkbenchState OperationDemo, NoteDemoStep step) {
        Intrinsics.checkNotNullParameter(OperationDemo, "$this$OperationDemo");
        Intrinsics.checkNotNullParameter(step, "step");
        int i = WhenMappings.$EnumSwitchMapping$0[step.getScene().ordinal()];
        boolean z = true;
        if (i == 1) {
            OperationDemo.navigate(Route.COORDINATES);
            if (!Intrinsics.areEqual(step.getId(), "coordinate_invert_x") && !Intrinsics.areEqual(step.getId(), "coordinate_save")) {
                z = false;
            }
            OperationDemo.editCoordinates(new CoordinateConfig(null, z, Intrinsics.areEqual(step.getId(), "coordinate_invert_y"), Intrinsics.areEqual(step.getId(), "coordinate_swap"), 1, null));
        } else if (i == 2) {
            OperationDemo.navigate(Route.DEVICES);
        } else {
            OperationDemo.navigate(Route.HOME);
            NoteOperationDemoKt.prepareTextDemo(OperationDemo, creationMode, step);
        }
        return Unit.INSTANCE;
    }
}
