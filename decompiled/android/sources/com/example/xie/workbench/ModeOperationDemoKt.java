package com.example.xie.workbench;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.example.xie.C1825R;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModeOperationDemo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0001¢\u0006\u0002\u0010\t\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\n"}, m444d2 = {"modeDemoSteps", "", "Lcom/example/xie/workbench/NoteDemoStep;", "getModeDemoSteps", "()Ljava/util/List;", "ModeOperationDemo", "", "onFinish", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class ModeOperationDemoKt {
    private static final List<NoteDemoStep> modeDemoSteps = CollectionsKt.listOf((Object[]) new NoteDemoStep[]{new NoteDemoStep(Route.MODE_DEMO.getTitle(), "切换书写或激光模式，设置激光功率。", "mode_overview", NoteDemoScene.MODE_SETTINGS, C1825R.raw.mode_demo_voice_overview, CollectionsKt.listOf(NoteOperationDemoKt.SettingsDemoOverview), null, 64, null), new NoteDemoStep("打开模式设置", "在「设置」页面点「模式设置」。", "mode_open", NoteDemoScene.SETTINGS, C1825R.raw.mode_demo_voice_open, CollectionsKt.listOf((Object[]) new String[]{"模式设置", "设置"}), null, 64, null), new NoteDemoStep("书写模式", "用笔书写时选择「书写模式」。", "mode_writing", NoteDemoScene.MODE_SETTINGS, C1825R.raw.mode_demo_voice_writing, CollectionsKt.listOf("书写模式"), null, 64, null), new NoteDemoStep("书写边界预览", "先生成路径并连接设备。\n点「边界预览」，全程抬笔绕外框一圈后回起点。", "mode_writing_boundary", NoteDemoScene.MODE_SETTINGS, C1825R.raw.mode_demo_voice_writing_boundary, CollectionsKt.listOf("边界预览"), null, 64, null), new NoteDemoStep("激光模式", "用激光加工时选择「激光模式」。\n此时可调整下方两项功率。", "mode_laser", NoteDemoScene.MODE_SETTINGS, C1825R.raw.mode_demo_voice_laser, CollectionsKt.listOf("激光模式"), null, 64, null), new NoteDemoStep("设置雕刻功率", "范围为 10 到 1000。\n根据设备和材料选择，示例为 600。", "mode_engraving", NoteDemoScene.MODE_SETTINGS, C1825R.raw.mode_demo_voice_engraving, CollectionsKt.listOf("雕刻功率"), null, 64, null), new NoteDemoStep("设置边界预览功率", "范围为 10 到 100。\n只用于预览，示例为 30。", "mode_boundary_power", NoteDemoScene.MODE_SETTINGS, C1825R.raw.mode_demo_voice_boundary_power, CollectionsKt.listOf("边界预览功率"), null, 64, null), new NoteDemoStep("激光边界预览", "先保存激光模式，再点「边界预览」。\n设备按预览功率绕外框一圈后回起点。", "mode_laser_boundary", NoteDemoScene.MODE_SETTINGS, C1825R.raw.mode_demo_voice_laser_boundary, CollectionsKt.listOf((Object[]) new String[]{"边界预览", "边界预览功率"}), null, 64, null), new NoteDemoStep("保存或取消", "点「保存」应用设置。\n点「取消」放弃修改。", "mode_save", NoteDemoScene.MODE_SETTINGS, C1825R.raw.software_demo_voice_save, CollectionsKt.listOf((Object[]) new String[]{"取消", "保存"}), null, 64, null), CollectionsKt.last((List) NoteDemoStepsKt.getNoteDemoSteps())});

    /* JADX INFO: compiled from: ModeOperationDemo.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NoteDemoScene.values().length];
            try {
                iArr[NoteDemoScene.MODE_SETTINGS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NoteDemoScene.SETTINGS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit ModeOperationDemo$lambda$5(Function0 function0, int i, Composer composer, int i2) {
        ModeOperationDemo(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final List<NoteDemoStep> getModeDemoSteps() {
        return modeDemoSteps;
    }

    public static final void ModeOperationDemo(Function0<Unit> onFinish, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Composer composerStartRestartGroup = composer.startRestartGroup(-878168486);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ModeOperationDemo)N(onFinish)57@2071L8,57@2081L772,57@1980L873:ModeOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onFinish) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-878168486, i2, -1, "com.example.xie.workbench.ModeOperationDemo (ModeOperationDemo.kt:55)");
            }
            final CreationMode creationMode = CreationMode.NOTE;
            List<NoteDemoStep> list = modeDemoSteps;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2106318782, "CC(remember):ModeOperationDemo.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.ModeOperationDemoKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ModeOperationDemoKt.ModeOperationDemo$lambda$1$lambda$0((NoteDemoStep) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2106317698, "CC(remember):ModeOperationDemo.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function2() { // from class: com.example.xie.workbench.ModeOperationDemoKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ModeOperationDemoKt.ModeOperationDemo$lambda$4$lambda$3(creationMode, (WorkbenchState) obj, (NoteDemoStep) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            function0 = onFinish;
            NoteOperationDemoKt.OperationDemo(list, creationMode, "mode_operation_demo", function0, function1, null, (Function2) objRememberedValue2, composerStartRestartGroup, ((i2 << 9) & 7168) | 1597872, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function0 = onFinish;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.ModeOperationDemoKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModeOperationDemoKt.ModeOperationDemo$lambda$5(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Float ModeOperationDemo$lambda$1$lambda$0(NoteDemoStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(0.54f);
    }

    static final Unit ModeOperationDemo$lambda$4$lambda$3(CreationMode creationMode, WorkbenchState OperationDemo, final NoteDemoStep step) {
        Intrinsics.checkNotNullParameter(OperationDemo, "$this$OperationDemo");
        Intrinsics.checkNotNullParameter(step, "step");
        int i = WhenMappings.$EnumSwitchMapping$0[step.getScene().ordinal()];
        if (i == 1) {
            OperationDemo.navigate(Route.MODE);
            OperationDemo.editModeSettings(new Function1() { // from class: com.example.xie.workbench.ModeOperationDemoKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ModeOperationDemoKt.ModeOperationDemo$lambda$4$lambda$3$lambda$2(step, (ModePreferences) obj);
                }
            });
        } else if (i == 2) {
            OperationDemo.navigate(Route.DEVICES);
        } else {
            OperationDemo.navigate(Route.HOME);
            NoteOperationDemoKt.prepareTextDemo(OperationDemo, creationMode, step);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
    
        if (r8.equals("mode_laser_boundary") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (r8.equals("mode_boundary_power") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        if (r8.equals("mode_save") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        return new com.example.xie.workbench.ModePreferences(true, 600, 30);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final com.example.xie.workbench.ModePreferences ModeOperationDemo$lambda$4$lambda$3$lambda$2(com.example.xie.workbench.NoteDemoStep r8, com.example.xie.workbench.ModePreferences r9) {
        /*
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r8 = r8.getId()
            int r9 = r8.hashCode()
            switch(r9) {
                case -2021732711: goto L4c;
                case -1937905972: goto L43;
                case -765253318: goto L3a;
                case 798509341: goto L25;
                case 1744327983: goto L11;
                default: goto L10;
            }
        L10:
            goto L60
        L11:
            java.lang.String r9 = "mode_laser"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L1a
            goto L60
        L1a:
            com.example.xie.workbench.ModePreferences r0 = new com.example.xie.workbench.ModePreferences
            r4 = 6
            r5 = 0
            r1 = 1
            r2 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        L25:
            java.lang.String r9 = "mode_engraving"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L2e
            goto L60
        L2e:
            com.example.xie.workbench.ModePreferences r0 = new com.example.xie.workbench.ModePreferences
            r4 = 4
            r5 = 0
            r1 = 1
            r2 = 600(0x258, float:8.41E-43)
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        L3a:
            java.lang.String r9 = "mode_laser_boundary"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L55
            goto L60
        L43:
            java.lang.String r9 = "mode_boundary_power"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L55
            goto L60
        L4c:
            java.lang.String r9 = "mode_save"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L55
            goto L60
        L55:
            com.example.xie.workbench.ModePreferences r8 = new com.example.xie.workbench.ModePreferences
            r9 = 600(0x258, float:8.41E-43)
            r0 = 30
            r1 = 1
            r8.<init>(r1, r9, r0)
            return r8
        L60:
            com.example.xie.workbench.ModePreferences r2 = new com.example.xie.workbench.ModePreferences
            r6 = 7
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.ModeOperationDemoKt.ModeOperationDemo$lambda$4$lambda$3$lambda$2(com.example.xie.workbench.NoteDemoStep, com.example.xie.workbench.ModePreferences):com.example.xie.workbench.ModePreferences");
    }
}
