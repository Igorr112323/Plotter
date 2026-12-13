package com.example.xie.workbench.machine;

import android.content.Context;
import android.content.Intent;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.core.app.NotificationCompat;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.Glyph;
import com.example.xie.workbench.MachineOperationDemoKt;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.NoteDemoScene;
import com.example.xie.workbench.NoteDemoStep;
import com.example.xie.workbench.Route;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* compiled from: UsbMachineScreens.kt */
@Metadata(m443d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001aW\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u0011H\u0003¢\u0006\u0002\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0014¨\u0006\u0015²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002"}, m444d2 = {"MachineConnectionContent", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "machine", "Lcom/example/xie/workbench/machine/MachineConnectionState;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/machine/MachineConnectionState;Landroidx/compose/runtime/Composer;I)V", "DevicePortList", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/example/xie/workbench/machine/DeviceTransport;", "ports", "", "Lcom/example/xie/workbench/machine/UsbPortInfo;", "actionsEnabled", "", "demoConnected", "onConnect", "Lkotlin/Function1;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/machine/MachineConnectionState;Lcom/example/xie/workbench/machine/DeviceTransport;Ljava/util/List;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "LocalMachineSettings", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "app", "pendingBluetoothAction", ""}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class UsbMachineScreensKt {
    static final Unit DevicePortList$lambda$40(WorkbenchState workbenchState, MachineConnectionState machineConnectionState, DeviceTransport deviceTransport, List list, boolean z, boolean z2, Function1 function1, int i, Composer composer, int i2) {
        DevicePortList(workbenchState, machineConnectionState, deviceTransport, list, z, z2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LocalMachineSettings$lambda$45(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        LocalMachineSettings(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MachineConnectionContent$lambda$24(WorkbenchState workbenchState, MachineConnectionState machineConnectionState, int i, Composer composer, int i2) {
        MachineConnectionContent(workbenchState, machineConnectionState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MachineConnectionContent(final WorkbenchState state, final MachineConnectionState machine, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final Context context;
        final MutableState mutableState;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(machine, "machine");
        Composer startRestartGroup = composer.startRestartGroup(-1940754785);
        ComposerKt.sourceInformation(startRestartGroup, "C(MachineConnectionContent)N(state,machine)24@996L7,25@1037L7,29@1288L33,29@1271L50,40@1922L274,40@1838L358,52@2622L283,52@2534L371,73@3681L2569,73@3670L2580:UsbMachineScreens.kt#ip8mr");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(machine) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1940754785, i2, -1, "com.example.xie.workbench.machine.MachineConnectionContent (UsbMachineScreens.kt:23)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context2 = (Context) consume;
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localNoteDemo);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final NoteDemoStep noteDemoStep = (NoteDemoStep) consume2;
            NoteDemoScene scene = noteDemoStep != null ? noteDemoStep.getScene() : null;
            final boolean contains = CollectionsKt.contains(CollectionsKt.listOf((Object[]) new NoteDemoScene[]{NoteDemoScene.CONNECTION, NoteDemoScene.CONNECTED}), scene);
            boolean z = scene == NoteDemoScene.CONNECTED;
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1049528384, "CC(remember):UsbMachineScreens.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 48);
            ActivityResultContracts.StartActivityForResult startActivityForResult = new ActivityResultContracts.StartActivityForResult();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1049507855, "CC(remember):UsbMachineScreens.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(state) | startRestartGroup.changedInstance(machine) | startRestartGroup.changed(mutableState2);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UsbMachineScreensKt.MachineConnectionContent$lambda$6$lambda$5(WorkbenchState.this, machine, mutableState2, (ActivityResult) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final ManagedActivityResultLauncher rememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(startActivityForResult, (Function1) rememberedValue2, startRestartGroup, 0);
            ActivityResultContracts.RequestMultiplePermissions requestMultiplePermissions = new ActivityResultContracts.RequestMultiplePermissions();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1049485446, "CC(remember):UsbMachineScreens.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(state) | startRestartGroup.changedInstance(context2) | startRestartGroup.changed(mutableState2) | startRestartGroup.changedInstance(machine) | startRestartGroup.changedInstance(rememberLauncherForActivityResult);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                context = context2;
                mutableState = mutableState2;
                Function1 function1 = new Function1() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UsbMachineScreensKt.MachineConnectionContent$lambda$8$lambda$7(WorkbenchState.this, context, mutableState, machine, rememberLauncherForActivityResult, (Map) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(function1);
                rememberedValue3 = function1;
            } else {
                context = context2;
                mutableState = mutableState2;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final ManagedActivityResultLauncher rememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestMultiplePermissions, (Function1) rememberedValue3, startRestartGroup, 0);
            final boolean z2 = z;
            final Context context3 = context;
            final MutableState mutableState3 = mutableState;
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1798308538, true, new Function3() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return UsbMachineScreensKt.MachineConnectionContent$lambda$23(NoteDemoStep.this, contains, machine, z2, state, context3, mutableState3, rememberLauncherForActivityResult, rememberLauncherForActivityResult2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54);
            composer2 = startRestartGroup;
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, rememberComposableLambda, composer2, KyberEngine.KyberPolyBytes, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsbMachineScreensKt.MachineConnectionContent$lambda$24(WorkbenchState.this, machine, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String MachineConnectionContent$lambda$2(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final void MachineConnectionContent$performBluetoothAction(MachineConnectionState machineConnectionState, MutableState<String> mutableState) {
        String MachineConnectionContent$lambda$2 = MachineConnectionContent$lambda$2(mutableState);
        if (MachineConnectionContent$lambda$2 == null) {
            return;
        }
        Object obj = null;
        mutableState.setValue(null);
        if (Intrinsics.areEqual(MachineConnectionContent$lambda$2, "search")) {
            machineConnectionState.continueBluetoothSearch();
            return;
        }
        Iterator<T> it = machineConnectionState.getPorts().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            UsbPortInfo usbPortInfo = (UsbPortInfo) next;
            if (Intrinsics.areEqual(usbPortInfo.getId(), MachineConnectionContent$lambda$2) && usbPortInfo.getTransport() == DeviceTransport.BLUETOOTH) {
                obj = next;
                break;
            }
        }
        UsbPortInfo usbPortInfo2 = (UsbPortInfo) obj;
        if (usbPortInfo2 != null) {
            machineConnectionState.connect(usbPortInfo2);
        }
    }

    private static final void MachineConnectionContent$bluetoothUnavailable(MachineConnectionState machineConnectionState, MutableState<String> mutableState, String str) {
        mutableState.setValue(null);
        machineConnectionState.reportConnectionError(DeviceTransport.BLUETOOTH, str);
    }

    static final Unit MachineConnectionContent$lambda$6$lambda$5(WorkbenchState workbenchState, MachineConnectionState machineConnectionState, MutableState mutableState, ActivityResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        workbenchState.getSessionLog().record("权限", "蓝牙开关结果：".concat(machineConnectionState.getBluetoothEnabled() ? "已开启" : "未开启"));
        if (MachineConnectionContent$lambda$2(mutableState) != null) {
            if (machineConnectionState.getBluetoothEnabled()) {
                MachineConnectionContent$performBluetoothAction(machineConnectionState, mutableState);
            } else {
                MachineConnectionContent$bluetoothUnavailable(machineConnectionState, mutableState, "请打开蓝牙后重试");
            }
        }
        return Unit.INSTANCE;
    }

    private static final void MachineConnectionContent$enableOrPerform(MachineConnectionState machineConnectionState, WorkbenchState workbenchState, ManagedActivityResultLauncher<Intent, ActivityResult> managedActivityResultLauncher, MutableState<String> mutableState) {
        if (machineConnectionState.getBluetoothEnabled()) {
            MachineConnectionContent$performBluetoothAction(machineConnectionState, mutableState);
            return;
        }
        try {
            workbenchState.getSessionLog().record("权限", "请求打开手机蓝牙");
            managedActivityResultLauncher.launch(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
        } catch (Exception unused) {
            MachineConnectionContent$bluetoothUnavailable(machineConnectionState, mutableState, "请打开手机蓝牙后重试");
        }
    }

    static final Unit MachineConnectionContent$lambda$8$lambda$7(WorkbenchState workbenchState, Context context, MutableState mutableState, MachineConnectionState machineConnectionState, ManagedActivityResultLauncher managedActivityResultLauncher, Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        workbenchState.getSessionLog().record("权限", "蓝牙权限结果：".concat(BluetoothAccess.INSTANCE.granted(context) ? "允许" : "拒绝"));
        if (MachineConnectionContent$lambda$2(mutableState) != null) {
            if (BluetoothAccess.INSTANCE.granted(context)) {
                MachineConnectionContent$enableOrPerform(machineConnectionState, workbenchState, managedActivityResultLauncher, mutableState);
            } else {
                MachineConnectionContent$bluetoothUnavailable(machineConnectionState, mutableState, "请允许蓝牙权限后重试");
            }
        }
        return Unit.INSTANCE;
    }

    static /* synthetic */ void MachineConnectionContent$bluetoothAction$default(Context context, WorkbenchState workbenchState, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, MachineConnectionState machineConnectionState, ManagedActivityResultLauncher managedActivityResultLauncher2, UsbPortInfo usbPortInfo, int i, Object obj) {
        if ((i & 64) != 0) {
            usbPortInfo = null;
        }
        MachineConnectionContent$bluetoothAction(context, workbenchState, managedActivityResultLauncher, mutableState, machineConnectionState, managedActivityResultLauncher2, usbPortInfo);
    }

    private static final void MachineConnectionContent$bluetoothAction(Context context, WorkbenchState workbenchState, ManagedActivityResultLauncher<String[], Map<String, Boolean>> managedActivityResultLauncher, MutableState<String> mutableState, MachineConnectionState machineConnectionState, ManagedActivityResultLauncher<Intent, ActivityResult> managedActivityResultLauncher2, UsbPortInfo usbPortInfo) {
        String str;
        if (usbPortInfo == null || (str = usbPortInfo.getId()) == null) {
            str = "search";
        }
        mutableState.setValue(str);
        if (BluetoothAccess.INSTANCE.granted(context)) {
            MachineConnectionContent$enableOrPerform(machineConnectionState, workbenchState, managedActivityResultLauncher2, mutableState);
        } else {
            workbenchState.getSessionLog().record("权限", "请求蓝牙搜索/连接权限");
            managedActivityResultLauncher.launch(BluetoothAccess.INSTANCE.getPermissions());
        }
    }

    private static final void MachineConnectionContent$searchAllDevices(WorkbenchState workbenchState, MachineConnectionState machineConnectionState, Context context, ManagedActivityResultLauncher<String[], Map<String, Boolean>> managedActivityResultLauncher, MutableState<String> mutableState, ManagedActivityResultLauncher<Intent, ActivityResult> managedActivityResultLauncher2) {
        workbenchState.getSessionLog().record("操作", "点击搜索设备（USB和蓝牙）；USB支持=" + machineConnectionState.getHostSupported() + "，蓝牙支持=" + machineConnectionState.getBluetoothSupported() + "，蓝牙开启=" + machineConnectionState.getBluetoothEnabled());
        if (!machineConnectionState.getBluetoothSupported()) {
            machineConnectionState.searchAll(false);
        } else if (!BluetoothAccess.INSTANCE.granted(context) || !machineConnectionState.getBluetoothEnabled()) {
            machineConnectionState.searchAll(false);
            MachineConnectionContent$bluetoothAction$default(context, workbenchState, managedActivityResultLauncher, mutableState, machineConnectionState, managedActivityResultLauncher2, null, 64, null);
        } else {
            MachineConnectionState.searchAll$default(machineConnectionState, false, 1, null);
        }
    }

    static final Unit MachineConnectionContent$lambda$23(NoteDemoStep noteDemoStep, final boolean z, final MachineConnectionState machineConnectionState, final boolean z2, final WorkbenchState workbenchState, final Context context, final MutableState mutableState, final ManagedActivityResultLauncher managedActivityResultLauncher, final ManagedActivityResultLauncher managedActivityResultLauncher2, ColumnScope ScrollPage, Composer composer, int i) {
        ArrayList arrayList;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer2, "C74@3752L708,74@3691L769,94@5036L20:UsbMachineScreens.kt#ip8mr");
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1798308538, i, -1, "com.example.xie.workbench.machine.MachineConnectionContent.<anonymous> (UsbMachineScreens.kt:74)");
            }
            boolean z3 = z;
            ComponentsKt.m8569CloudCard3Q90X8A(TestTagKt.testTag(Modifier.INSTANCE, "device_search_card"), 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(76830560, true, new Function3() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return UsbMachineScreensKt.MachineConnectionContent$lambda$23$lambda$14(MachineConnectionState.this, z2, z, workbenchState, context, mutableState, managedActivityResultLauncher, managedActivityResultLauncher2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, 24582, 14);
            if (Intrinsics.areEqual(noteDemoStep != null ? noteDemoStep.getId() : null, MachineOperationDemoKt.MachineDemoSearch)) {
                arrayList = CollectionsKt.emptyList();
            } else if (Intrinsics.areEqual(noteDemoStep != null ? noteDemoStep.getId() : null, MachineOperationDemoKt.MachineDemoUsbConnect)) {
                arrayList = CollectionsKt.listOf(new UsbPortInfo("note-demo-usb", -1, 0, "USB Serial", 0, 0, "CH34x", false, null, null, 768, null));
            } else if (z3) {
                arrayList = CollectionsKt.listOf(new UsbPortInfo("note-demo-bluetooth", -1, 0, MachineOperationDemoKt.DemoMachineName, 0, 0, "Bluetooth", true, DeviceTransport.BLUETOOTH, null, 512, null));
            } else {
                List plus = CollectionsKt.plus((Collection) machineConnectionState.getPorts(), (Iterable) CollectionsKt.listOfNotNull(machineConnectionState.getSelected()));
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : plus) {
                    if (hashSet.add(((UsbPortInfo) obj).getId())) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = arrayList2;
            }
            List list = arrayList;
            ComponentsKt.SectionTitle("设备列表", null, composer2, 6, 2);
            composer2.startReplaceGroup(1597698919);
            ComposerKt.sourceInformation(composer2, "");
            for (final DeviceTransport deviceTransport : CollectionsKt.listOf((Object[]) new DeviceTransport[]{DeviceTransport.USB, DeviceTransport.BLUETOOTH})) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : list) {
                    if (((UsbPortInfo) obj2).getTransport() == deviceTransport) {
                        arrayList3.add(obj2);
                    }
                }
                ArrayList arrayList4 = arrayList3;
                if (deviceTransport == DeviceTransport.BLUETOOTH) {
                    final Comparator comparator = new Comparator() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$MachineConnectionContent$lambda$23$lambda$22$$inlined$compareByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Boolean.valueOf(StringsKt.equals(StringsKt.trim((CharSequence) ((UsbPortInfo) t2).getLabel()).toString(), MachineOperationDemoKt.DemoMachineName, true)), Boolean.valueOf(StringsKt.equals(StringsKt.trim((CharSequence) ((UsbPortInfo) t).getLabel()).toString(), MachineOperationDemoKt.DemoMachineName, true)));
                        }
                    };
                    final Comparator comparator2 = new Comparator() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$MachineConnectionContent$lambda$23$lambda$22$$inlined$thenByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            int compare = comparator.compare(t, t2);
                            if (compare != 0) {
                                return compare;
                            }
                            int rssiDbm = ((UsbPortInfo) t2).getRssiDbm();
                            if (rssiDbm == null) {
                                rssiDbm = Integer.MIN_VALUE;
                            }
                            Integer num = rssiDbm;
                            int rssiDbm2 = ((UsbPortInfo) t).getRssiDbm();
                            if (rssiDbm2 == null) {
                                rssiDbm2 = Integer.MIN_VALUE;
                            }
                            return ComparisonsKt.compareValues(num, rssiDbm2);
                        }
                    };
                    arrayList4 = CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$MachineConnectionContent$lambda$23$lambda$22$$inlined$thenBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            int compare = comparator2.compare(t, t2);
                            return compare != 0 ? compare : ComparisonsKt.compareValues(((UsbPortInfo) t).getId(), ((UsbPortInfo) t2).getId());
                        }
                    });
                }
                List list2 = arrayList4;
                if (list2.isEmpty()) {
                    composer2.startReplaceGroup(188942220);
                } else {
                    composer2.startReplaceGroup(-270818586);
                    ComposerKt.sourceInformation(composer2, "105@5763L192,104@5651L304");
                    boolean z4 = MachineConnectionContent$lambda$2(mutableState) == null;
                    ComposerKt.sourceInformationMarkerStart(composer2, -270815114, "CC(remember):UsbMachineScreens.kt#9igjgp");
                    boolean changed = composer2.changed(z3) | composer2.changed(deviceTransport.ordinal()) | composer2.changed(mutableState) | composer2.changedInstance(context) | composer2.changedInstance(machineConnectionState) | composer2.changedInstance(workbenchState) | composer2.changedInstance(managedActivityResultLauncher) | composer2.changedInstance(managedActivityResultLauncher2);
                    Object rememberedValue = composer2.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        final boolean z5 = z3;
                        Function1 function1 = new Function1() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return UsbMachineScreensKt.MachineConnectionContent$lambda$23$lambda$22$lambda$21$lambda$20(z5, deviceTransport, machineConnectionState, context, workbenchState, managedActivityResultLauncher2, mutableState, managedActivityResultLauncher, (UsbPortInfo) obj3);
                            }
                        };
                        composer2.updateRememberedValue(function1);
                        rememberedValue = function1;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    DevicePortList(workbenchState, machineConnectionState, deviceTransport, list2, z4, z2, (Function1) rememberedValue, composer2, 0);
                }
                composer2.endReplaceGroup();
                z3 = z;
            }
            composer2.endReplaceGroup();
            if (list.isEmpty() && !machineConnectionState.getBusy() && MachineConnectionContent$lambda$2(mutableState) == null && !machineConnectionState.getSearchedTransports().isEmpty() && machineConnectionState.getError() == null) {
                composer2.startReplaceGroup(-2009958919);
                ComposerKt.sourceInformation(composer2, "112@6167L10,112@6133L111");
                LocalizedUiKt.m8673UiTextIbK3jfQ("未发现设备", TestTagKt.testTag(Modifier.INSTANCE, "no_devices"), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, 438, 0, 196600);
                composer2 = composer;
            } else {
                composer2.startReplaceGroup(-2016047288);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit MachineConnectionContent$lambda$23$lambda$14(final MachineConnectionState machineConnectionState, boolean z, final boolean z2, final WorkbenchState workbenchState, final Context context, final MutableState mutableState, final ManagedActivityResultLauncher managedActivityResultLauncher, final ManagedActivityResultLauncher managedActivityResultLauncher2, ColumnScope CloudCard, Composer composer, int i) {
        String str;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer2, "C77@4073L70,76@3873L270:UsbMachineScreens.kt#ip8mr");
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(76830560, i, -1, "com.example.xie.workbench.machine.MachineConnectionContent.<anonymous>.<anonymous> (UsbMachineScreens.kt:75)");
            }
            boolean z3 = !machineConnectionState.getSearchingTransports().isEmpty() || Intrinsics.areEqual(MachineConnectionContent$lambda$2(mutableState), "search");
            String str2 = z3 ? "搜索中…" : "搜索设备";
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "search_devices");
            boolean z4 = (machineConnectionState.getBusy() || z || machineConnectionState.getConnected() || MachineConnectionContent$lambda$2(mutableState) != null) ? false : true;
            ComposerKt.sourceInformationMarkerStart(composer2, 819734470, "CC(remember):UsbMachineScreens.kt#9igjgp");
            boolean changed = composer2.changed(z2) | composer2.changedInstance(workbenchState) | composer2.changedInstance(machineConnectionState) | composer2.changedInstance(context) | composer2.changed(mutableState) | composer2.changedInstance(managedActivityResultLauncher) | composer2.changedInstance(managedActivityResultLauncher2);
            Object rememberedValue = composer2.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UsbMachineScreensKt.MachineConnectionContent$lambda$23$lambda$14$lambda$10$lambda$9(z2, workbenchState, machineConnectionState, context, managedActivityResultLauncher2, mutableState, managedActivityResultLauncher);
                    }
                };
                composer2.updateRememberedValue(function0);
                rememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.PrimaryButton(str2, testTag, z4, null, (Function0) rememberedValue, composer2, 48, 8);
            String error = machineConnectionState.getError();
            if (error == null) {
                composer2.startReplaceGroup(-357936346);
                composer2.endReplaceGroup();
                str = "CC(remember):UsbMachineScreens.kt#9igjgp";
            } else {
                composer2.startReplaceGroup(-357936345);
                ComposerKt.sourceInformation(composer2, "*80@4206L10,80@4177L115");
                str = "CC(remember):UsbMachineScreens.kt#9igjgp";
                LocalizedUiKt.m8673UiTextIbK3jfQ(error, TestTagKt.testTag(Modifier.INSTANCE, "device_search_message"), CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                composer2 = composer;
                composer2.endReplaceGroup();
            }
            if (z3) {
                composer2.startReplaceGroup(819742496);
                ComposerKt.sourceInformation(composer2, "81@4333L57,81@4322L128");
                ComposerKt.sourceInformationMarkerStart(composer2, 819742777, str);
                boolean changed2 = composer2.changed(mutableState) | composer2.changedInstance(machineConnectionState);
                Object rememberedValue2 = composer2.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UsbMachineScreensKt.MachineConnectionContent$lambda$23$lambda$14$lambda$13$lambda$12(MachineConnectionState.this, mutableState);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.TextButton((Function0) rememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "cancel_device_search"), false, null, null, null, null, null, null, ComposableSingletons$UsbMachineScreensKt.INSTANCE.getLambda$1463841032$app(), composer2, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
            } else {
                composer2.startReplaceGroup(-362078782);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit MachineConnectionContent$lambda$23$lambda$14$lambda$10$lambda$9(boolean z, WorkbenchState workbenchState, MachineConnectionState machineConnectionState, Context context, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, ManagedActivityResultLauncher managedActivityResultLauncher2) {
        if (!z) {
            MachineConnectionContent$searchAllDevices(workbenchState, machineConnectionState, context, managedActivityResultLauncher, mutableState, managedActivityResultLauncher2);
        }
        return Unit.INSTANCE;
    }

    static final Unit MachineConnectionContent$lambda$23$lambda$14$lambda$13$lambda$12(MachineConnectionState machineConnectionState, MutableState mutableState) {
        mutableState.setValue(null);
        machineConnectionState.cancelSearch();
        return Unit.INSTANCE;
    }

    static final Unit MachineConnectionContent$lambda$23$lambda$22$lambda$21$lambda$20(boolean z, DeviceTransport deviceTransport, MachineConnectionState machineConnectionState, Context context, WorkbenchState workbenchState, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, ManagedActivityResultLauncher managedActivityResultLauncher2, UsbPortInfo port) {
        Intrinsics.checkNotNullParameter(port, "port");
        if (!z) {
            if (deviceTransport == DeviceTransport.BLUETOOTH) {
                MachineConnectionContent$bluetoothAction(context, workbenchState, managedActivityResultLauncher, mutableState, machineConnectionState, managedActivityResultLauncher2, port);
            } else {
                machineConnectionState.connect(port);
            }
        }
        return Unit.INSTANCE;
    }

    private static final void DevicePortList(final WorkbenchState workbenchState, final MachineConnectionState machineConnectionState, final DeviceTransport deviceTransport, final List<UsbPortInfo> list, final boolean z, final boolean z2, final Function1<? super UsbPortInfo, Unit> function1, Composer composer, final int i) {
        int i2;
        List<UsbPortInfo> list2;
        final boolean z3;
        boolean z4;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(462320632);
        ComposerKt.sourceInformation(startRestartGroup, "C(DevicePortList)N(state,machine,transport,ports,actionsEnabled,demoConnected,onConnect)121@6722L2677,121@6628L2771:UsbMachineScreens.kt#ip8mr");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(machineConnectionState) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= startRestartGroup.changed(deviceTransport.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            list2 = list;
            i2 |= startRestartGroup.changedInstance(list2) ? 2048 : 1024;
        } else {
            list2 = list;
        }
        if ((i & 24576) == 0) {
            z3 = z;
            i2 |= startRestartGroup.changed(z3) ? 16384 : 8192;
        } else {
            z3 = z;
        }
        if ((196608 & i) == 0) {
            z4 = z2;
            i2 |= startRestartGroup.changed(z4) ? 131072 : 65536;
        } else {
            z4 = z2;
        }
        if ((1572864 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 1048576 : 524288;
        }
        if (!startRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(462320632, i2, -1, "com.example.xie.workbench.machine.DevicePortList (UsbMachineScreens.kt:118)");
            }
            String str = deviceTransport == DeviceTransport.USB ? "usb" : "bluetooth";
            boolean z5 = deviceTransport == DeviceTransport.BLUETOOTH;
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, str.concat("_list"));
            float m8149constructorimpl = C0747Dp.m8149constructorimpl(z5 ? 4.0f : 12.0f);
            final String str2 = str;
            final List<UsbPortInfo> list3 = list2;
            final boolean z6 = z4;
            final boolean z7 = z5;
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1270987502, true, new Function3() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return UsbMachineScreensKt.DevicePortList$lambda$39(DeviceTransport.this, list3, z6, machineConnectionState, z3, z7, str2, workbenchState, function1, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54);
            composer2 = startRestartGroup;
            ComponentsKt.m8569CloudCard3Q90X8A(testTag, 0L, m8149constructorimpl, 0.0f, rememberComposableLambda, composer2, 24576, 10);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsbMachineScreensKt.DevicePortList$lambda$40(WorkbenchState.this, machineConnectionState, deviceTransport, list, z, z2, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0225 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0631  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit DevicePortList$lambda$39(com.example.xie.workbench.machine.DeviceTransport r43, java.util.List r44, final boolean r45, final com.example.xie.workbench.machine.MachineConnectionState r46, boolean r47, boolean r48, java.lang.String r49, final com.example.xie.workbench.WorkbenchState r50, final kotlin.jvm.functions.Function1 r51, androidx.compose.foundation.layout.ColumnScope r52, androidx.compose.runtime.Composer r53, int r54) {
        /*
            Method dump skipped, instructions count: 1785
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.UsbMachineScreensKt.DevicePortList$lambda$39(com.example.xie.workbench.machine.DeviceTransport, java.util.List, boolean, com.example.xie.workbench.machine.MachineConnectionState, boolean, boolean, java.lang.String, com.example.xie.workbench.WorkbenchState, kotlin.jvm.functions.Function1, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* renamed from: DevicePortList$lambda$39$lambda$38$lambda$37$lambda$27$lambda$26$lambda$25 */
    static final Unit m308x6b496426(Function1 function1, UsbPortInfo usbPortInfo) {
        function1.invoke(usbPortInfo);
        return Unit.INSTANCE;
    }

    static final Unit DevicePortList$lambda$39$lambda$38$lambda$37$lambda$30$lambda$29(WorkbenchState workbenchState) {
        workbenchState.openEditor(CreationMode.NOTE);
        return Unit.INSTANCE;
    }

    static final Unit DevicePortList$lambda$39$lambda$38$lambda$37$lambda$32$lambda$31(boolean z, MachineConnectionState machineConnectionState) {
        if (!z) {
            MachineConnectionState.disconnect$default(machineConnectionState, null, 1, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit DevicePortList$lambda$39$lambda$38$lambda$37$lambda$36$lambda$35(Function1 function1, UsbPortInfo usbPortInfo) {
        function1.invoke(usbPortInfo);
        return Unit.INSTANCE;
    }

    public static final void LocalMachineSettings(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(420571250);
        ComposerKt.sourceInformation(startRestartGroup, "C(LocalMachineSettings)N(state)159@9550L483,159@9473L560:UsbMachineScreens.kt#ip8mr");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(420571250, i2, -1, "com.example.xie.workbench.machine.LocalMachineSettings (UsbMachineScreens.kt:158)");
            }
            ComponentsKt.m8569CloudCard3Q90X8A(TestTagKt.testTag(Modifier.INSTANCE, "local_machine_settings"), 0L, C0747Dp.m8149constructorimpl(0.0f), 0.0f, ComposableLambdaKt.rememberComposableLambda(165087628, true, new Function3() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return UsbMachineScreensKt.LocalMachineSettings$lambda$44(WorkbenchState.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 24966, 10);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsbMachineScreensKt.LocalMachineSettings$lambda$45(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit LocalMachineSettings$lambda$44(final WorkbenchState workbenchState, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C*169@9986L23,169@9955L54:UsbMachineScreens.kt#ip8mr");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(165087628, i, -1, "com.example.xie.workbench.machine.LocalMachineSettings.<anonymous> (UsbMachineScreens.kt:160)");
            }
            for (Pair pair : CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m451to(Route.SOFTWARE, Glyph.SETTINGS), TuplesKt.m451to(Route.SPEED, Glyph.GAUGE), TuplesKt.m451to(Route.CHARACTER, Glyph.TYPE), TuplesKt.m451to(Route.FONTS, Glyph.FONT), TuplesKt.m451to(Route.MODE, Glyph.SLIDERS), TuplesKt.m451to(Route.COORDINATES, Glyph.AXES), TuplesKt.m451to(Route.LANGUAGE, Glyph.GLOBE)})) {
                final Route route = (Route) pair.component1();
                Glyph glyph = (Glyph) pair.component2();
                String title = route.getTitle();
                ComposerKt.sourceInformationMarkerStart(composer, 1333314332, "CC(remember):UsbMachineScreens.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(workbenchState) | composer.changed(route.ordinal());
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UsbMachineScreensKt.LocalMachineSettings$lambda$44$lambda$43$lambda$42$lambda$41(WorkbenchState.this, route);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.SettingLink(glyph, title, null, null, false, false, (Function0) rememberedValue, composer, 0, 60);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit LocalMachineSettings$lambda$44$lambda$43$lambda$42$lambda$41(WorkbenchState workbenchState, Route route) {
        workbenchState.navigate(route);
        return Unit.INSTANCE;
    }
}
