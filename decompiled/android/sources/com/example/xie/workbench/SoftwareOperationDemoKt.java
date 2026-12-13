package com.example.xie.workbench;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.example.xie.C1825R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.PDLayoutAttributeObject;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SoftwareOperationDemo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0001¢\u0006\u0002\u0010\t\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\n"}, m444d2 = {"softwareDemoSteps", "", "Lcom/example/xie/workbench/NoteDemoStep;", "getSoftwareDemoSteps", "()Ljava/util/List;", "SoftwareOperationDemo", "", "onFinish", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class SoftwareOperationDemoKt {
    private static final List<NoteDemoStep> softwareDemoSteps = CollectionsKt.listOf((Object[]) new NoteDemoStep[]{new NoteDemoStep(Route.SOFTWARE_DEMO.getTitle(), "设置书写完成后的提示和回程动作。", "software_overview", NoteDemoScene.SOFTWARE_SETTINGS, C1825R.raw.software_demo_voice_overview, CollectionsKt.listOf(NoteOperationDemoKt.SettingsDemoOverview), null, 64, null), new NoteDemoStep("打开软件设置", "在「设置」页面点「软件设置」。", "software_open", NoteDemoScene.SETTINGS, C1825R.raw.software_demo_voice_open, CollectionsKt.listOf((Object[]) new String[]{"软件设置", "设置"}), null, 64, null), new NoteDemoStep("写完弹出提示", "开启后，写完会显示完成消息。", "software_prompt", NoteDemoScene.SOFTWARE_SETTINGS, C1825R.raw.software_demo_voice_prompt, CollectionsKt.listOf("写完弹出提示"), null, 64, null), new NoteDemoStep("写完提示音", "开启后，写完会播放提示音。", "software_sound", NoteDemoScene.SOFTWARE_SETTINGS, C1825R.raw.software_demo_voice_sound, CollectionsKt.listOf("写完提示音"), null, 64, null), new NoteDemoStep("写完不自动回起点", "开启后，写完会停在原处。\n此时不能调整回程抬笔高度。", "software_return", NoteDemoScene.SOFTWARE_SETTINGS, C1825R.raw.software_demo_voice_return, CollectionsKt.listOf((Object[]) new String[]{"写完不自动回起点", DeviceSettingsScreensKt.ReturnLiftLabel}), null, 64, null), new NoteDemoStep("设置回程抬笔高度", "关闭上方开关后可调整。\n选 0，正常抬笔回起点。\n选 1，回程多抬高 1 毫米。", "software_lift", NoteDemoScene.SOFTWARE_SETTINGS, C1825R.raw.software_demo_voice_lift, CollectionsKt.listOf((Object[]) new String[]{"写完不自动回起点", DeviceSettingsScreensKt.ReturnLiftLabel}), null, 64, null), new NoteDemoStep("保存或取消", "点「保存」应用设置。\n点「取消」放弃修改。", "software_save", NoteDemoScene.SOFTWARE_SETTINGS, C1825R.raw.software_demo_voice_save, CollectionsKt.listOf((Object[]) new String[]{"取消", "保存"}), null, 64, null), CollectionsKt.last((List) NoteDemoStepsKt.getNoteDemoSteps())});

    /* JADX INFO: compiled from: SoftwareOperationDemo.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NoteDemoScene.values().length];
            try {
                iArr[NoteDemoScene.SOFTWARE_SETTINGS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NoteDemoScene.SETTINGS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit SoftwareOperationDemo$lambda$5(Function0 function0, int i, Composer composer, int i2) {
        SoftwareOperationDemo(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final List<NoteDemoStep> getSoftwareDemoSteps() {
        return softwareDemoSteps;
    }

    public static final void SoftwareOperationDemo(Function0<Unit> onFinish, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Composer composerStartRestartGroup = composer.startRestartGroup(1144792674);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SoftwareOperationDemo)N(onFinish)50@1796L8,50@1806L786,50@1697L895:SoftwareOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onFinish) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1144792674, i2, -1, "com.example.xie.workbench.SoftwareOperationDemo (SoftwareOperationDemo.kt:48)");
            }
            final CreationMode creationMode = CreationMode.NOTE;
            List<NoteDemoStep> list = softwareDemoSteps;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 634138570, "CC(remember):SoftwareOperationDemo.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.SoftwareOperationDemoKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SoftwareOperationDemoKt.SoftwareOperationDemo$lambda$1$lambda$0((NoteDemoStep) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 634139668, "CC(remember):SoftwareOperationDemo.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function2() { // from class: com.example.xie.workbench.SoftwareOperationDemoKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SoftwareOperationDemoKt.SoftwareOperationDemo$lambda$4$lambda$3(creationMode, (WorkbenchState) obj, (NoteDemoStep) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            function0 = onFinish;
            NoteOperationDemoKt.OperationDemo(list, creationMode, "software_operation_demo", function0, function1, null, (Function2) objRememberedValue2, composerStartRestartGroup, ((i2 << 9) & 7168) | 1597872, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function0 = onFinish;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.SoftwareOperationDemoKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SoftwareOperationDemoKt.SoftwareOperationDemo$lambda$5(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Float SoftwareOperationDemo$lambda$1$lambda$0(NoteDemoStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(0.54f);
    }

    static final Unit SoftwareOperationDemo$lambda$4$lambda$3(CreationMode creationMode, WorkbenchState OperationDemo, final NoteDemoStep step) {
        Intrinsics.checkNotNullParameter(OperationDemo, "$this$OperationDemo");
        Intrinsics.checkNotNullParameter(step, "step");
        int i = WhenMappings.$EnumSwitchMapping$0[step.getScene().ordinal()];
        if (i == 1) {
            OperationDemo.navigate(Route.SOFTWARE);
            OperationDemo.editSoftwareSettings(new Function1() { // from class: com.example.xie.workbench.SoftwareOperationDemoKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SoftwareOperationDemoKt.SoftwareOperationDemo$lambda$4$lambda$3$lambda$2(step, (SoftwarePreferences) obj);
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

    static final SoftwarePreferences SoftwareOperationDemo$lambda$4$lambda$3$lambda$2(NoteDemoStep noteDemoStep, SoftwarePreferences it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new SoftwarePreferences(!Intrinsics.areEqual(noteDemoStep.getId(), "software_overview"), !CollectionsKt.listOf((Object[]) new String[]{"software_overview", "software_prompt"}).contains(noteDemoStep.getId()), !Intrinsics.areEqual(noteDemoStep.getId(), "software_return"), CollectionsKt.listOf((Object[]) new String[]{"software_lift", "software_save"}).contains(noteDemoStep.getId()) ? "1" : PDLayoutAttributeObject.GLYPH_ORIENTATION_VERTICAL_ZERO_DEGREES);
    }
}
