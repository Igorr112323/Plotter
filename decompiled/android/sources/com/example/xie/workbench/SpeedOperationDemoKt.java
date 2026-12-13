package com.example.xie.workbench;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.example.xie.C1825R;
import com.example.xie.workbench.machine.MotionSettings;
import com.example.xie.workbench.machine.WritingProfile;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeedOperationDemo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0001¢\u0006\u0002\u0010\t\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\n"}, m444d2 = {"speedDemoSteps", "", "Lcom/example/xie/workbench/NoteDemoStep;", "getSpeedDemoSteps", "()Ljava/util/List;", "SpeedOperationDemo", "", "onFinish", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class SpeedOperationDemoKt {
    private static final List<NoteDemoStep> speedDemoSteps = CollectionsKt.listOf((Object[]) new NoteDemoStep[]{new NoteDemoStep(Route.SPEED_DEMO.getTitle(), "设置移动速度和落笔方式。", "speed_overview", NoteDemoScene.SPEED_SETTINGS, C1825R.raw.speed_demo_voice_overview, CollectionsKt.listOf(NoteOperationDemoKt.SettingsDemoOverview), null, 64, null), new NoteDemoStep("打开速度设置", "在「设置」页面点「速度设置」。", "speed_open", NoteDemoScene.SETTINGS, C1825R.raw.speed_demo_voice_open, CollectionsKt.listOf((Object[]) new String[]{"速度设置", "设置"}), null, 64, null), new NoteDemoStep("切换速度模式", "默认是「标准」。\n切换档位会同步调整三项速度。\n也可单独调整下方数值。", "speed_presets", NoteDemoScene.SPEED_SETTINGS, C1825R.raw.speed_demo_voice_presets, CollectionsKt.listOf((Object[]) new String[]{"精细", WritingProfile.DEFAULT_PRESET, "快速"}), null, 64, null), new NoteDemoStep("抬笔移动速度", "设置抬笔后移到下一笔的速度。\n单位是毫米每分钟。", "speed_travel", NoteDemoScene.SPEED_SETTINGS, C1825R.raw.speed_demo_voice_travel, CollectionsKt.listOf("travelSpeed"), null, 64, null), new NoteDemoStep("书写速度", "设置笔尖落下后的书写速度。\n单位是毫米每分钟。", "speed_write", NoteDemoScene.SPEED_SETTINGS, C1825R.raw.speed_demo_voice_write, CollectionsKt.listOf("writeSpeed"), null, 64, null), new NoteDemoStep("落笔速度", "设置笔尖上下抬落的速度。\n单位是毫米每分钟。", "speed_drop", NoteDemoScene.SPEED_SETTINGS, C1825R.raw.speed_demo_voice_drop, CollectionsKt.listOf("dropSpeed"), null, 64, null), new NoteDemoStep("三种落笔方式只能选一种", "固定落笔高度；\n选中后，整笔使用同一高度。", "speed_fixed", NoteDemoScene.SPEED_SETTINGS, C1825R.raw.speed_demo_voice_fixed, CollectionsKt.listOf("固定落笔高度"), null, 64, null), new NoteDemoStep("单笔渐变落笔高度", "分别设置起笔力度和收笔力度。\n每笔的落笔深度会平滑过渡。", "speed_gradient", NoteDemoScene.SPEED_SETTINGS, C1825R.raw.speed_demo_voice_gradient, CollectionsKt.listOf("单笔渐变落笔高度"), null, 64, null), new NoteDemoStep("三阶段笔触", "选中后，点「设置笔触」。", "speed_stroke", NoteDemoScene.SPEED_SETTINGS, C1825R.raw.speed_demo_voice_stroke, CollectionsKt.listOf("三阶段笔触"), null, 64, null), new NoteDemoStep("选择笔触预设", "点一个预设，快速填入一组参数。", "speed_stroke_presets", NoteDemoScene.STROKE_DYNAMICS, C1825R.raw.speed_demo_voice_stroke_presets, CollectionsKt.listOf("笔触预设"), null, 64, null), new NoteDemoStep("调整三阶段参数", "设置各阶段深度和速度。\n速度按书写速度的比例。\n行笔是整笔减去首尾。", "speed_stroke_values", NoteDemoScene.STROKE_DYNAMICS, C1825R.raw.speed_demo_voice_stroke_values, CollectionsKt.listOf("笔触参数"), null, 64, null), new NoteDemoStep("查看笔触预览", "曲线随参数改变。\n实际粗细取决于笔尖和纸张。", "speed_stroke_preview", NoteDemoScene.STROKE_DYNAMICS, C1825R.raw.speed_demo_voice_stroke_preview, CollectionsKt.listOf("笔触预览"), null, 64, null), new NoteDemoStep("确认或取消", "点「确定」应用笔触参数。\n点「取消」放弃本次笔触修改。", "speed_stroke_confirm", NoteDemoScene.STROKE_DYNAMICS, C1825R.raw.speed_demo_voice_stroke_confirm, CollectionsKt.listOf((Object[]) new String[]{"笔触取消", "笔触确定"}), null, 64, null), new NoteDemoStep("保存或取消", "点「保存」应用速度和落笔设置。\n点「取消」放弃修改。", "speed_save", NoteDemoScene.SPEED_SETTINGS, C1825R.raw.speed_demo_voice_save, CollectionsKt.listOf((Object[]) new String[]{"取消", "保存"}), null, 64, null), CollectionsKt.last((List) NoteDemoStepsKt.getNoteDemoSteps())});

    /* JADX INFO: compiled from: SpeedOperationDemo.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NoteDemoScene.values().length];
            try {
                iArr[NoteDemoScene.SPEED_SETTINGS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NoteDemoScene.STROKE_DYNAMICS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NoteDemoScene.SETTINGS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit SpeedOperationDemo$lambda$5(Function0 function0, int i, Composer composer, int i2) {
        SpeedOperationDemo(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final List<NoteDemoStep> getSpeedDemoSteps() {
        return speedDemoSteps;
    }

    public static final void SpeedOperationDemo(Function0<Unit> onFinish, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1258733342);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SpeedOperationDemo)N(onFinish)88@3101L8,88@3111L984,88@3008L1087:SpeedOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onFinish) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1258733342, i2, -1, "com.example.xie.workbench.SpeedOperationDemo (SpeedOperationDemo.kt:86)");
            }
            final CreationMode creationMode = CreationMode.NOTE;
            List<NoteDemoStep> list = speedDemoSteps;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1538042154, "CC(remember):SpeedOperationDemo.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.SpeedOperationDemoKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SpeedOperationDemoKt.SpeedOperationDemo$lambda$1$lambda$0((NoteDemoStep) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1538043450, "CC(remember):SpeedOperationDemo.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function2() { // from class: com.example.xie.workbench.SpeedOperationDemoKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SpeedOperationDemoKt.SpeedOperationDemo$lambda$4$lambda$3(creationMode, (WorkbenchState) obj, (NoteDemoStep) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            function0 = onFinish;
            NoteOperationDemoKt.OperationDemo(list, creationMode, "speed_operation_demo", function0, function1, null, (Function2) objRememberedValue2, composerStartRestartGroup, ((i2 << 9) & 7168) | 1597872, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function0 = onFinish;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.SpeedOperationDemoKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeedOperationDemoKt.SpeedOperationDemo$lambda$5(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Float SpeedOperationDemo$lambda$1$lambda$0(NoteDemoStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(0.54f);
    }

    static final Unit SpeedOperationDemo$lambda$4$lambda$3(CreationMode creationMode, WorkbenchState OperationDemo, NoteDemoStep step) {
        Intrinsics.checkNotNullParameter(OperationDemo, "$this$OperationDemo");
        Intrinsics.checkNotNullParameter(step, "step");
        int i = WhenMappings.$EnumSwitchMapping$0[step.getScene().ordinal()];
        final int i2 = 2;
        if (i == 1 || i == 2) {
            OperationDemo.navigate(Route.SPEED);
            if (Intrinsics.areEqual(step.getId(), "speed_gradient")) {
                i2 = 1;
            } else if (!CollectionsKt.listOf((Object[]) new String[]{"speed_stroke", "speed_save"}).contains(step.getId()) && step.getScene() != NoteDemoScene.STROKE_DYNAMICS) {
                i2 = 0;
            }
            OperationDemo.editSpeedSettings(new Function1() { // from class: com.example.xie.workbench.SpeedOperationDemoKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SpeedOperationDemoKt.SpeedOperationDemo$lambda$4$lambda$3$lambda$2(i2, (SpeedPreferences) obj);
                }
            });
        } else if (i == 3) {
            OperationDemo.navigate(Route.DEVICES);
        } else {
            OperationDemo.navigate(Route.HOME);
            NoteOperationDemoKt.prepareTextDemo(OperationDemo, creationMode, step);
        }
        return Unit.INSTANCE;
    }

    static final SpeedPreferences SpeedOperationDemo$lambda$4$lambda$3$lambda$2(int i, SpeedPreferences it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SpeedPreferences speedPreferencesMode = it.mode(i);
        if (i != 2) {
            return speedPreferencesMode;
        }
        MotionSettings motion = speedPreferencesMode.getMotion();
        return SpeedPreferences.copy$default(speedPreferencesMode, motion.copy((151 & 1) != 0 ? motion.travelFeed : 0.0d, (151 & 2) != 0 ? motion.writeFeed : 0.0d, (151 & 4) != 0 ? motion.zFeed : 0.0d, (151 & 8) != 0 ? motion.penDown : 0.0d, (151 & 16) != 0 ? motion.variationEnabled : false, (151 & 32) != 0 ? motion.startZ : 0.0d, (151 & 64) != 0 ? motion.endZ : 0.0d, (151 & 128) != 0 ? motion.dynamics : motion.getDynamics().preset(0, motion.getPenDown())), null, 2, null);
    }
}
