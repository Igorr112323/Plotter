package com.example.xie.workbench;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.example.xie.C1825R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MachineOperationDemo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0001¢\u0006\u0002\u0010\u000e\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000f"}, m444d2 = {"DemoMachineName", "", "MachineDemoOverview", "MachineDemoSearch", "MachineDemoUsbConnect", "machineDemoSteps", "", "Lcom/example/xie/workbench/NoteDemoStep;", "getMachineDemoSteps", "()Ljava/util/List;", "MachineOperationDemo", "", "onFinish", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class MachineOperationDemoKt {
    public static final String DemoMachineName = "BtWriter";
    public static final String MachineDemoOverview = "machine_overview";
    public static final String MachineDemoSearch = "machine_search";
    public static final String MachineDemoUsbConnect = "machine_usb_connect";
    private static final List<NoteDemoStep> machineDemoSteps;

    /* JADX INFO: compiled from: MachineOperationDemo.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NoteDemoScene.values().length];
            try {
                iArr[NoteDemoScene.MACHINE_PAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NoteDemoScene.CONNECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NoteDemoScene.CONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit MachineOperationDemo$lambda$5(Function0 function0, int i, Composer composer, int i2) {
        MachineOperationDemo(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final List<NoteDemoStep> getMachineDemoSteps() {
        return machineDemoSteps;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        NoteDemoStep[] noteDemoStepArr = new NoteDemoStep[13];
        noteDemoStepArr[0] = new NoteDemoStep(Route.MACHINE_DEMO.getTitle(), "连接写字机，手动移动或抬落笔。", MachineDemoOverview, NoteDemoScene.MACHINE_PAGE, C1825R.raw.machine_demo_voice_overview, CollectionsKt.listOf(MachineDemoOverview), null, 64, null);
        noteDemoStepArr[1] = new NoteDemoStep("打开机器页面", "点底部的「机器」。", "machine_open", NoteDemoScene.MACHINE_PAGE, C1825R.raw.machine_demo_voice_open, CollectionsKt.listOf("机器"), null, 64, null);
        noteDemoStepArr[2] = new NoteDemoStep("打开设备连接", "点页面顶部的「连接写字机」。", "machine_open_connection", NoteDemoScene.MACHINE_PAGE, C1825R.raw.machine_demo_voice_open_connection, CollectionsKt.listOf("连接写字机"), null, 64, null);
        noteDemoStepArr[3] = new NoteDemoStep("搜索设备", "接通写字机电源。\n点「搜索设备」，查找 USB 或蓝牙设备。", MachineDemoSearch, NoteDemoScene.CONNECTION, C1825R.raw.machine_demo_voice_search, CollectionsKt.listOf("搜索设备"), null, 64, null);
        noteDemoStepArr[4] = new NoteDemoStep("蓝牙连接写字机", "找到自己的设备后，点旁边的「连接」。", "machine_connect", NoteDemoScene.CONNECTION, C1825R.raw.machine_demo_voice_connect, CollectionsKt.listOf((Object[]) new String[]{"连接", "蓝牙设备名称"}), null, 64, null);
        noteDemoStepArr[5] = new NoteDemoStep("USB连接写字机", "用 USB 数据线接写字机。\n点「搜索设备」。\n在 USB 列表点「连接」。\n如有提示，允许 USB 访问。", MachineDemoUsbConnect, NoteDemoScene.CONNECTION, C1825R.raw.machine_demo_voice_usb_connect, CollectionsKt.listOf((Object[]) new String[]{"搜索设备", "USB列表", "连接"}), null, 64, null);
        noteDemoStepArr[6] = new NoteDemoStep("确认连接状态", "看到「已连接」后，返回「机器」页面。", "machine_connected", NoteDemoScene.CONNECTED, C1825R.raw.machine_demo_voice_connected, CollectionsKt.listOf((Object[]) new String[]{"已连接", "返回"}), null, 64, null);
        noteDemoStepArr[7] = new NoteDemoStep("自动连接", "开启后，软件发现可自动连接的设备时，会尝试连接。", "machine_auto_connect", NoteDemoScene.MACHINE_PAGE, C1825R.raw.machine_demo_voice_auto_connect, CollectionsKt.listOf("自动连接"), null, 64, null);
        noteDemoStepArr[8] = new NoteDemoStep("设置点动距离", "点下拉框，选择每次移动的距离。\n这里以 10 毫米为例。", "machine_distance", NoteDemoScene.MACHINE_PAGE, C1825R.raw.machine_demo_voice_distance, CollectionsKt.listOf("点动距离"), null, 64, null);
        NoteDemoScene noteDemoScene = NoteDemoScene.MACHINE_PAGE;
        int i = C1825R.raw.machine_demo_voice_jog;
        EnumEntries<JogDirection> entries = JogDirection.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        Iterator<JogDirection> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add("jog_" + it.next().name());
        }
        noteDemoStepArr[9] = new NoteDemoStep("按方向移动", "点一个方向箭头，笔尖移动10mm。\n注意：移动前留出足够空间。", "machine_jog", noteDemoScene, i, arrayList, null, 64, null);
        noteDemoStepArr[10] = new NoteDemoStep("抬笔和落笔", "点「抬笔」抬起笔尖。\n点「落笔」放下笔尖。\n注意：每次点落笔前，需要先点下抬笔。", "machine_pen", NoteDemoScene.MACHINE_PAGE, C1825R.raw.machine_demo_voice_pen, CollectionsKt.listOf((Object[]) new String[]{"抬笔", "落笔"}), null, 64, null);
        noteDemoStepArr[11] = new NoteDemoStep("断开设备", "点机器页面顶部的设备卡片。\n进入后，点「断开连接」。", "machine_disconnect", NoteDemoScene.CONNECTED, C1825R.raw.machine_demo_voice_disconnect, CollectionsKt.listOf("断开连接"), null, 64, null);
        noteDemoStepArr[12] = CollectionsKt.last((List) NoteDemoStepsKt.getNoteDemoSteps());
        machineDemoSteps = CollectionsKt.listOf((Object[]) noteDemoStepArr);
    }

    public static final void MachineOperationDemo(Function0<Unit> onFinish, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Composer composerStartRestartGroup = composer.startRestartGroup(638656994);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MachineOperationDemo)N(onFinish)78@2951L8,78@2961L596,78@2854L703:MachineOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onFinish) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(638656994, i2, -1, "com.example.xie.workbench.MachineOperationDemo (MachineOperationDemo.kt:76)");
            }
            final CreationMode creationMode = CreationMode.NOTE;
            List<NoteDemoStep> list = machineDemoSteps;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -430945558, "CC(remember):MachineOperationDemo.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.MachineOperationDemoKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MachineOperationDemoKt.MachineOperationDemo$lambda$2$lambda$1((NoteDemoStep) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -430944650, "CC(remember):MachineOperationDemo.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function2() { // from class: com.example.xie.workbench.MachineOperationDemoKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MachineOperationDemoKt.MachineOperationDemo$lambda$4$lambda$3(creationMode, (WorkbenchState) obj, (NoteDemoStep) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            function0 = onFinish;
            NoteOperationDemoKt.OperationDemo(list, creationMode, "machine_operation_demo", function0, function1, null, (Function2) objRememberedValue2, composerStartRestartGroup, ((i2 << 9) & 7168) | 1597872, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function0 = onFinish;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.MachineOperationDemoKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MachineOperationDemoKt.MachineOperationDemo$lambda$5(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Float MachineOperationDemo$lambda$2$lambda$1(NoteDemoStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(0.54f);
    }

    static final Unit MachineOperationDemo$lambda$4$lambda$3(CreationMode creationMode, WorkbenchState OperationDemo, NoteDemoStep step) {
        Intrinsics.checkNotNullParameter(OperationDemo, "$this$OperationDemo");
        Intrinsics.checkNotNullParameter(step, "step");
        int i = WhenMappings.$EnumSwitchMapping$0[step.getScene().ordinal()];
        if (i == 1) {
            OperationDemo.navigate(Route.MACHINE);
            OperationDemo.setConnection(SetsKt.setOf((Object[]) new String[]{"machine_auto_connect", "machine_distance", "machine_jog", "machine_pen"}).contains(step.getId()));
            OperationDemo.setToggle("autoConnect", Intrinsics.areEqual(step.getId(), "machine_auto_connect"));
            OperationDemo.setJogDistance(10);
        } else if (i == 2 || i == 3) {
            OperationDemo.navigate(Route.DEVICE_DETAIL);
        } else {
            OperationDemo.navigate(Route.HOME);
            NoteOperationDemoKt.prepareTextDemo(OperationDemo, creationMode, step);
        }
        return Unit.INSTANCE;
    }
}
