package com.example.xie.workbench.machine;

import android.content.Context;
import android.content.Intent;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.text.style.TextAlign;
import androidx.compose.p000ui.text.style.TextOverflow;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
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

/* JADX INFO: compiled from: UsbMachineScreens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001aW\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u0011H\u0003¢\u0006\u0002\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0014¨\u0006\u0015²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002"}, m444d2 = {"MachineConnectionContent", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "machine", "Lcom/example/xie/workbench/machine/MachineConnectionState;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/machine/MachineConnectionState;Landroidx/compose/runtime/Composer;I)V", "DevicePortList", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/example/xie/workbench/machine/DeviceTransport;", "ports", "", "Lcom/example/xie/workbench/machine/UsbPortInfo;", "actionsEnabled", "", "demoConnected", "onConnect", "Lkotlin/Function1;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/machine/MachineConnectionState;Lcom/example/xie/workbench/machine/DeviceTransport;Ljava/util/List;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "LocalMachineSettings", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "app", "pendingBluetoothAction", ""}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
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
        Composer composerStartRestartGroup = composer.startRestartGroup(-1940754785);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MachineConnectionContent)N(state,machine)24@996L7,25@1037L7,29@1288L33,29@1271L50,40@1922L274,40@1838L358,52@2622L283,52@2534L371,73@3681L2569,73@3670L2580:UsbMachineScreens.kt#ip8mr");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(machine) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1940754785, i2, -1, "com.example.xie.workbench.machine.MachineConnectionContent (UsbMachineScreens.kt:23)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context2 = (Context) objConsume;
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localNoteDemo);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final NoteDemoStep noteDemoStep = (NoteDemoStep) objConsume2;
            NoteDemoScene scene = noteDemoStep != null ? noteDemoStep.getScene() : null;
            final boolean zContains = CollectionsKt.contains(CollectionsKt.listOf((Object[]) new NoteDemoScene[]{NoteDemoScene.CONNECTION, NoteDemoScene.CONNECTED}), scene);
            boolean z = scene == NoteDemoScene.CONNECTED;
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1049528384, "CC(remember):UsbMachineScreens.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, composerStartRestartGroup, 48);
            ActivityResultContracts.StartActivityForResult startActivityForResult = new ActivityResultContracts.StartActivityForResult();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1049507855, "CC(remember):UsbMachineScreens.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changedInstance(machine) | composerStartRestartGroup.changed(mutableState2);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UsbMachineScreensKt.MachineConnectionContent$lambda$6$lambda$5(state, machine, mutableState2, (ActivityResult) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(startActivityForResult, (Function1) objRememberedValue2, composerStartRestartGroup, 0);
            ActivityResultContracts.RequestMultiplePermissions requestMultiplePermissions = new ActivityResultContracts.RequestMultiplePermissions();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1049485446, "CC(remember):UsbMachineScreens.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changedInstance(context2) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(machine) | composerStartRestartGroup.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                context = context2;
                mutableState = mutableState2;
                Function1 function1 = new Function1() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UsbMachineScreensKt.MachineConnectionContent$lambda$8$lambda$7(state, context, mutableState, machine, managedActivityResultLauncherRememberLauncherForActivityResult, (Map) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function1);
                objRememberedValue3 = function1;
            } else {
                context = context2;
                mutableState = mutableState2;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestMultiplePermissions, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
            final boolean z2 = z;
            final Context context3 = context;
            final MutableState mutableState3 = mutableState;
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1798308538, true, new Function3() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return UsbMachineScreensKt.MachineConnectionContent$lambda$23(noteDemoStep, zContains, machine, z2, state, context3, mutableState3, managedActivityResultLauncherRememberLauncherForActivityResult, managedActivityResultLauncherRememberLauncherForActivityResult2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54);
            composer2 = composerStartRestartGroup;
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, composableLambdaRememberComposableLambda, composer2, KyberEngine.KyberPolyBytes, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsbMachineScreensKt.MachineConnectionContent$lambda$24(state, machine, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String MachineConnectionContent$lambda$2(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final void MachineConnectionContent$performBluetoothAction(MachineConnectionState machineConnectionState, MutableState<String> mutableState) {
        String strMachineConnectionContent$lambda$2 = MachineConnectionContent$lambda$2(mutableState);
        if (strMachineConnectionContent$lambda$2 == null) {
            return;
        }
        Object obj = null;
        mutableState.setValue(null);
        if (Intrinsics.areEqual(strMachineConnectionContent$lambda$2, "search")) {
            machineConnectionState.continueBluetoothSearch();
            return;
        }
        for (Object obj2 : machineConnectionState.getPorts()) {
            UsbPortInfo usbPortInfo = (UsbPortInfo) obj2;
            if (Intrinsics.areEqual(usbPortInfo.getId(), strMachineConnectionContent$lambda$2) && usbPortInfo.getTransport() == DeviceTransport.BLUETOOTH) {
                obj = obj2;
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
        String id;
        if (usbPortInfo == null || (id = usbPortInfo.getId()) == null) {
            id = "search";
        }
        mutableState.setValue(id);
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
        ArrayList arrayListListOf;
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
                    return UsbMachineScreensKt.MachineConnectionContent$lambda$23$lambda$14(machineConnectionState, z2, z, workbenchState, context, mutableState, managedActivityResultLauncher, managedActivityResultLauncher2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, 24582, 14);
            if (Intrinsics.areEqual(noteDemoStep != null ? noteDemoStep.getId() : null, MachineOperationDemoKt.MachineDemoSearch)) {
                arrayListListOf = CollectionsKt.emptyList();
            } else if (Intrinsics.areEqual(noteDemoStep != null ? noteDemoStep.getId() : null, MachineOperationDemoKt.MachineDemoUsbConnect)) {
                arrayListListOf = CollectionsKt.listOf(new UsbPortInfo("note-demo-usb", -1, 0, "USB Serial", 0, 0, "CH34x", false, null, null, 768, null));
            } else if (z3) {
                arrayListListOf = CollectionsKt.listOf(new UsbPortInfo("note-demo-bluetooth", -1, 0, MachineOperationDemoKt.DemoMachineName, 0, 0, "Bluetooth", true, DeviceTransport.BLUETOOTH, null, 512, null));
            } else {
                List listPlus = CollectionsKt.plus((Collection) machineConnectionState.getPorts(), (Iterable) CollectionsKt.listOfNotNull(machineConnectionState.getSelected()));
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listPlus) {
                    if (hashSet.add(((UsbPortInfo) obj).getId())) {
                        arrayList.add(obj);
                    }
                }
                arrayListListOf = arrayList;
            }
            List list = arrayListListOf;
            ComponentsKt.SectionTitle("设备列表", null, composer2, 6, 2);
            composer2.startReplaceGroup(1597698919);
            ComposerKt.sourceInformation(composer2, "");
            for (final DeviceTransport deviceTransport : CollectionsKt.listOf((Object[]) new DeviceTransport[]{DeviceTransport.USB, DeviceTransport.BLUETOOTH})) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (((UsbPortInfo) obj2).getTransport() == deviceTransport) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayListSortedWith = arrayList2;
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
                            int iCompare = comparator.compare(t, t2);
                            if (iCompare != 0) {
                                return iCompare;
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
                    arrayListSortedWith = CollectionsKt.sortedWith(arrayListSortedWith, new Comparator() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$MachineConnectionContent$lambda$23$lambda$22$$inlined$thenBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            int iCompare = comparator2.compare(t, t2);
                            return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((UsbPortInfo) t).getId(), ((UsbPortInfo) t2).getId());
                        }
                    });
                }
                List list2 = arrayListSortedWith;
                if (list2.isEmpty()) {
                    composer2.startReplaceGroup(188942220);
                } else {
                    composer2.startReplaceGroup(-270818586);
                    ComposerKt.sourceInformation(composer2, "105@5763L192,104@5651L304");
                    boolean z4 = MachineConnectionContent$lambda$2(mutableState) == null;
                    ComposerKt.sourceInformationMarkerStart(composer2, -270815114, "CC(remember):UsbMachineScreens.kt#9igjgp");
                    boolean zChanged = composer2.changed(z3) | composer2.changed(deviceTransport.ordinal()) | composer2.changed(mutableState) | composer2.changedInstance(context) | composer2.changedInstance(machineConnectionState) | composer2.changedInstance(workbenchState) | composer2.changedInstance(managedActivityResultLauncher) | composer2.changedInstance(managedActivityResultLauncher2);
                    Object objRememberedValue = composer2.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        final boolean z5 = z3;
                        Function1 function1 = new Function1() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return UsbMachineScreensKt.MachineConnectionContent$lambda$23$lambda$22$lambda$21$lambda$20(z5, deviceTransport, machineConnectionState, context, workbenchState, managedActivityResultLauncher2, mutableState, managedActivityResultLauncher, (UsbPortInfo) obj3);
                            }
                        };
                        composer2.updateRememberedValue(function1);
                        objRememberedValue = function1;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    DevicePortList(workbenchState, machineConnectionState, deviceTransport, list2, z4, z2, (Function1) objRememberedValue, composer2, 0);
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
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "search_devices");
            boolean z4 = (machineConnectionState.getBusy() || z || machineConnectionState.getConnected() || MachineConnectionContent$lambda$2(mutableState) != null) ? false : true;
            ComposerKt.sourceInformationMarkerStart(composer2, 819734470, "CC(remember):UsbMachineScreens.kt#9igjgp");
            boolean zChanged = composer2.changed(z2) | composer2.changedInstance(workbenchState) | composer2.changedInstance(machineConnectionState) | composer2.changedInstance(context) | composer2.changed(mutableState) | composer2.changedInstance(managedActivityResultLauncher) | composer2.changedInstance(managedActivityResultLauncher2);
            Object objRememberedValue = composer2.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UsbMachineScreensKt.MachineConnectionContent$lambda$23$lambda$14$lambda$10$lambda$9(z2, workbenchState, machineConnectionState, context, managedActivityResultLauncher2, mutableState, managedActivityResultLauncher);
                    }
                };
                composer2.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.PrimaryButton(str2, modifierTestTag, z4, null, (Function0) objRememberedValue, composer2, 48, 8);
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
                boolean zChanged2 = composer2.changed(mutableState) | composer2.changedInstance(machineConnectionState);
                Object objRememberedValue2 = composer2.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UsbMachineScreensKt.MachineConnectionContent$lambda$23$lambda$14$lambda$13$lambda$12(machineConnectionState, mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.TextButton((Function0) objRememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "cancel_device_search"), false, null, null, null, null, null, null, ComposableSingletons$UsbMachineScreensKt.INSTANCE.getLambda$1463841032$app(), composer2, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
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
        Composer composerStartRestartGroup = composer.startRestartGroup(462320632);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DevicePortList)N(state,machine,transport,ports,actionsEnabled,demoConnected,onConnect)121@6722L2677,121@6628L2771:UsbMachineScreens.kt#ip8mr");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(machineConnectionState) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changed(deviceTransport.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            list2 = list;
            i2 |= composerStartRestartGroup.changedInstance(list2) ? 2048 : 1024;
        } else {
            list2 = list;
        }
        if ((i & 24576) == 0) {
            z3 = z;
            i2 |= composerStartRestartGroup.changed(z3) ? 16384 : 8192;
        } else {
            z3 = z;
        }
        if ((196608 & i) == 0) {
            z4 = z2;
            i2 |= composerStartRestartGroup.changed(z4) ? 131072 : 65536;
        } else {
            z4 = z2;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 1048576 : 524288;
        }
        if (!composerStartRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(462320632, i2, -1, "com.example.xie.workbench.machine.DevicePortList (UsbMachineScreens.kt:118)");
            }
            String str = deviceTransport == DeviceTransport.USB ? "usb" : "bluetooth";
            boolean z5 = deviceTransport == DeviceTransport.BLUETOOTH;
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, str.concat("_list"));
            float fM8149constructorimpl = C1364Dp.m8149constructorimpl(z5 ? 4.0f : 12.0f);
            final String str2 = str;
            final List<UsbPortInfo> list3 = list2;
            final boolean z6 = z4;
            final boolean z7 = z5;
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1270987502, true, new Function3() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return UsbMachineScreensKt.DevicePortList$lambda$39(deviceTransport, list3, z6, machineConnectionState, z3, z7, str2, workbenchState, function1, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54);
            composer2 = composerStartRestartGroup;
            ComponentsKt.m8569CloudCard3Q90X8A(modifierTestTag, 0L, fM8149constructorimpl, 0.0f, composableLambdaRememberComposableLambda, composer2, 24576, 10);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsbMachineScreensKt.DevicePortList$lambda$40(workbenchState, machineConnectionState, deviceTransport, list, z, z2, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0584  */
    /* JADX WARN: Code duplicated, block: B:105:0x059f  */
    /* JADX WARN: Code duplicated, block: B:112:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:114:0x05be  */
    /* JADX WARN: Code duplicated, block: B:115:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:120:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:126:0x0622  */
    /* JADX WARN: Code duplicated, block: B:128:0x0626  */
    /* JADX WARN: Code duplicated, block: B:129:0x0631  */
    /* JADX WARN: Code duplicated, block: B:24:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:49:0x013a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0555  */
    /* JADX WARN: Multi-variable type inference failed */
    static final Unit DevicePortList$lambda$39(DeviceTransport deviceTransport, List list, final boolean z, final MachineConnectionState machineConnectionState, boolean z2, boolean z3, String str, final WorkbenchState workbenchState, final Function1 function1, ColumnScope CloudCard, Composer composer, int i) {
        int i2;
        String str2;
        String str3;
        String str4;
        UsbPortInfo usbPortInfo;
        int i3;
        boolean z4;
        MotionController motion;
        String str5;
        boolean zChanged;
        Object objRememberedValue;
        MotionController motion2;
        int i4;
        boolean zChangedInstance;
        Object objRememberedValue2;
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C123@6796L21,123@6841L10,123@6775L89,*129@7265L2118:UsbMachineScreens.kt#ip8mr");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1270987502, i, -1, "com.example.xie.workbench.machine.DevicePortList.<anonymous> (UsbMachineScreens.kt:122)");
            }
            String str6 = deviceTransport.getLabel() + "列表";
            int i5 = 0;
            LocalizedUiKt.m8673UiTextIbK3jfQ(str6, NoteDemoControlsKt.noteDemoTarget(Modifier.INSTANCE, str6, composer, 6), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), false, composer, 0, 0, 196604);
            Composer composer2 = composer;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final UsbPortInfo usbPortInfo2 = (UsbPortInfo) it.next();
                if (z) {
                    i2 = 1;
                } else {
                    UsbPortInfo selected = machineConnectionState.getSelected();
                    if (Intrinsics.areEqual(selected != null ? selected.getId() : null, usbPortInfo2.getId())) {
                        i2 = 1;
                    } else {
                        i2 = i5;
                    }
                }
                int i6 = (z || machineConnectionState.getConnected()) ? 1 : i5;
                int i7 = (usbPortInfo2.getSupported() && (!machineConnectionState.getBusy() || !machineConnectionState.getSearchingTransports().isEmpty()) && i6 == 0 && z2) ? 1 : i5;
                if (z3) {
                    composer2.startReplaceGroup(-29399916);
                } else {
                    UsbPortInfo usbPortInfo3 = (UsbPortInfo) CollectionsKt.firstOrNull(list);
                    if (Intrinsics.areEqual(usbPortInfo3 != null ? usbPortInfo3.getId() : null, usbPortInfo2.getId())) {
                        composer2.startReplaceGroup(-29399916);
                    } else {
                        composer2.startReplaceGroup(-1663284677);
                        ComposerKt.sourceInformation(composer2, "128@7239L13");
                        ComponentsKt.FineDivider(composer2, i5);
                    }
                }
                composer2.endReplaceGroup();
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str + "_port_" + usbPortInfo2.getId());
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i5));
                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierTestTag);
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
                ComposerKt.sourceInformationMarkerStart(composer2, -637628053, "C:UsbMachineScreens.kt#ip8mr");
                if (z3 && i2 == 0) {
                    composer2.startReplaceGroup(-637642190);
                    ComposerKt.sourceInformation(composer2, "131@7445L644");
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                    ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, centerVertically, composer2, 54);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor2);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composer2);
                    Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1606666542, "C132@7638L24,133@7712L10,132@7601L249,136@8048L19,135@7875L192:UsbMachineScreens.kt#ip8mr");
                    str3 = "CC(remember):UsbMachineScreens.kt#9igjgp";
                    str2 = "connect_";
                    str4 = null;
                    LocalizedUiKt.m8673UiTextIbK3jfQ(usbPortInfo2.getLabel(), NoteDemoControlsKt.noteDemoTarget(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "蓝牙设备名称", composer2, 48), 0L, 0L, null, null, null, 0L, null, TextAlign.m8020boximpl(TextAlign.INSTANCE.m8032getStarte0LSkKk()), 0L, TextOverflow.INSTANCE.m8085getEllipsisgIe3tQ8(), false, 2, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), false, composer, 0, 12586032, 54780);
                    composer2 = composer;
                    String str7 = usbPortInfo2.getSupported() ? "连接" : "暂不支持";
                    Modifier modifierTestTag2 = TestTagKt.testTag(IntrinsicKt.width(Modifier.INSTANCE, IntrinsicSize.Max), str2 + str + "_" + usbPortInfo2.getId());
                    ComposerKt.sourceInformationMarkerStart(composer2, 190389142, str3);
                    boolean zChanged2 = composer2.changed(function1) | composer2.changed(usbPortInfo2);
                    Object objRememberedValue3 = composer2.rememberedValue();
                    if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UsbMachineScreensKt.m308x6b496426(function1, usbPortInfo2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComponentsKt.SecondaryButton(str7, modifierTestTag2, false, i7, (Function0) objRememberedValue3, composer2, 0, 4);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endReplaceGroup();
                    usbPortInfo = usbPortInfo2;
                } else {
                    str2 = "connect_";
                    str3 = "CC(remember):UsbMachineScreens.kt#9igjgp";
                    str4 = null;
                    composer2.startReplaceGroup(-1128926289);
                    ComposerKt.sourceInformation(composer2, "138@8150L10,138@8113L75");
                    usbPortInfo = usbPortInfo2;
                    LocalizedUiKt.m8673UiTextIbK3jfQ(usbPortInfo2.getLabel(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), false, composer, 0, 12582912, 65534);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                }
                if (i2 != 0) {
                    composer2.startReplaceGroup(-1128922045);
                    ComposerKt.sourceInformation(composer2, "141@8365L21,142@8432L10,140@8241L232,146@8999L44,145@8823L220");
                    LocalizedUiKt.m8673UiTextIbK3jfQ(z ? "已连接" : machineConnectionState.getConnectionStatusLabel(), NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, str + "_status"), "已连接", composer2, 48), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196600);
                    composer2 = composer;
                    MotionController motion3 = machineConnectionState.getMotion();
                    if (motion3 != null) {
                        z4 = true;
                        if (motion3.getBusy()) {
                            composer2.startReplaceGroup(-645028002);
                            composer2.endReplaceGroup();
                            z4 = true;
                        }
                        if (i6 != 0) {
                            composer2.startReplaceGroup(-1128907323);
                            ComposerKt.sourceInformation(composer2, "144@8763L39,144@8705L97");
                            Modifier modifierTestTag3 = TestTagKt.testTag(Modifier.INSTANCE, "start_creation");
                            ComposerKt.sourceInformationMarkerStart(composer2, -1128905525, str3);
                            zChangedInstance = composer2.changedInstance(workbenchState);
                            objRememberedValue2 = composer2.rememberedValue();
                            if (!zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda9
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return UsbMachineScreensKt.DevicePortList$lambda$39$lambda$38$lambda$37$lambda$30$lambda$29(workbenchState);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComponentsKt.PrimaryButton("开始创作", modifierTestTag3, false, null, (Function0) objRememberedValue2, composer2, 54, 12);
                        } else {
                            composer2.startReplaceGroup(-645028002);
                        }
                        composer2.endReplaceGroup();
                        motion = machineConnectionState.getMotion();
                        if (motion == null && motion.getBusy() == z4) {
                            str5 = "停止并断开";
                        } else if (machineConnectionState.getBusy()) {
                            str5 = "取消连接";
                        } else {
                            str5 = "断开连接";
                        }
                        String str8 = str5;
                        Modifier modifierTestTag4 = TestTagKt.testTag(Modifier.INSTANCE, "disconnect_" + str);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1128897968, str3);
                        zChanged = composer2.changed(z) | composer2.changedInstance(machineConnectionState);
                        objRememberedValue = composer2.rememberedValue();
                        if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UsbMachineScreensKt.DevicePortList$lambda$39$lambda$38$lambda$37$lambda$32$lambda$31(z, machineConnectionState);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComponentsKt.SecondaryButton(str8, modifierTestTag4, i6, false, (Function0) objRememberedValue, composer2, 0, 8);
                        motion2 = machineConnectionState.getMotion();
                        if (motion2 != null || !motion2.getBusy()) {
                            motion2 = str4;
                        }
                        if (motion2 == null) {
                            composer2.startReplaceGroup(-635998943);
                            composer2.endReplaceGroup();
                            i4 = 0;
                        } else {
                            composer2.startReplaceGroup(-635998942);
                            ComposerKt.sourceInformation(composer2, "*147@9106L20");
                            i4 = 0;
                            MotionUiKt.MotionStatusCard(motion2, composer2, 0);
                            Unit unit = Unit.INSTANCE;
                            composer2.endReplaceGroup();
                            Unit unit2 = Unit.INSTANCE;
                        }
                        composer2.endReplaceGroup();
                        i3 = i4;
                    } else {
                        z4 = true;
                    }
                    composer2.startReplaceGroup(-1128912044);
                    ComposerKt.sourceInformation(composer2, "");
                    GrblStatus status = machineConnectionState.getStatus();
                    String idleBlockReason = status != null ? status.getIdleBlockReason() : str4;
                    if (idleBlockReason == null) {
                        composer2.startReplaceGroup(-636534995);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(-636534994);
                        ComposerKt.sourceInformation(composer2, "*143@8633L10,143@8563L104");
                        LocalizedUiKt.m8673UiTextIbK3jfQ(idleBlockReason, TestTagKt.testTag(Modifier.INSTANCE, "machine_state_issue"), CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                        composer2 = composer;
                        Unit unit3 = Unit.INSTANCE;
                        composer2.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    if (i6 != 0) {
                        composer2.startReplaceGroup(-1128907323);
                        ComposerKt.sourceInformation(composer2, "144@8763L39,144@8705L97");
                        Modifier modifierTestTag5 = TestTagKt.testTag(Modifier.INSTANCE, "start_creation");
                        ComposerKt.sourceInformationMarkerStart(composer2, -1128905525, str3);
                        zChangedInstance = composer2.changedInstance(workbenchState);
                        objRememberedValue2 = composer2.rememberedValue();
                        if (!zChangedInstance) {
                            objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UsbMachineScreensKt.DevicePortList$lambda$39$lambda$38$lambda$37$lambda$30$lambda$29(workbenchState);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UsbMachineScreensKt.DevicePortList$lambda$39$lambda$38$lambda$37$lambda$30$lambda$29(workbenchState);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComponentsKt.PrimaryButton("开始创作", modifierTestTag5, false, null, (Function0) objRememberedValue2, composer2, 54, 12);
                    } else {
                        composer2.startReplaceGroup(-645028002);
                    }
                    composer2.endReplaceGroup();
                    motion = machineConnectionState.getMotion();
                    if (motion == null) {
                        if (machineConnectionState.getBusy()) {
                            str5 = "取消连接";
                        } else {
                            str5 = "断开连接";
                        }
                    } else if (machineConnectionState.getBusy()) {
                        str5 = "取消连接";
                    } else {
                        str5 = "断开连接";
                    }
                    String str9 = str5;
                    Modifier modifierTestTag6 = TestTagKt.testTag(Modifier.INSTANCE, "disconnect_" + str);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1128897968, str3);
                    zChanged = composer2.changed(z) | composer2.changedInstance(machineConnectionState);
                    objRememberedValue = composer2.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = new Function0() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UsbMachineScreensKt.DevicePortList$lambda$39$lambda$38$lambda$37$lambda$32$lambda$31(z, machineConnectionState);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function0() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UsbMachineScreensKt.DevicePortList$lambda$39$lambda$38$lambda$37$lambda$32$lambda$31(z, machineConnectionState);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComponentsKt.SecondaryButton(str9, modifierTestTag6, i6, false, (Function0) objRememberedValue, composer2, 0, 8);
                    motion2 = machineConnectionState.getMotion();
                    if (motion2 != null) {
                        motion2 = str4;
                    } else {
                        motion2 = str4;
                    }
                    if (motion2 == null) {
                        composer2.startReplaceGroup(-635998943);
                        composer2.endReplaceGroup();
                        i4 = 0;
                    } else {
                        composer2.startReplaceGroup(-635998942);
                        ComposerKt.sourceInformation(composer2, "*147@9106L20");
                        i4 = 0;
                        MotionUiKt.MotionStatusCard(motion2, composer2, 0);
                        Unit unit5 = Unit.INSTANCE;
                        composer2.endReplaceGroup();
                        Unit unit6 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    i3 = i4;
                } else {
                    i3 = 0;
                    if (!z3) {
                        composer2.startReplaceGroup(-635928045);
                        ComposerKt.sourceInformation(composer2, "150@9332L19,149@9188L163");
                        String str10 = usbPortInfo.getSupported() ? "连接" : "暂不支持";
                        Modifier modifierTestTag7 = TestTagKt.testTag(Modifier.INSTANCE, str2 + str + "_" + usbPortInfo.getId());
                        ComposerKt.sourceInformationMarkerStart(composer2, -1128887337, str3);
                        final UsbPortInfo usbPortInfo4 = usbPortInfo;
                        boolean zChanged3 = composer2.changed(function1) | composer2.changed(usbPortInfo4);
                        Object objRememberedValue4 = composer2.rememberedValue();
                        if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UsbMachineScreensKt.DevicePortList$lambda$39$lambda$38$lambda$37$lambda$36$lambda$35(function1, usbPortInfo4);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComponentsKt.SecondaryButton(str10, modifierTestTag7, false, i7, (Function0) objRememberedValue4, composer2, 0, 4);
                    } else {
                        composer2.startReplaceGroup(-645028002);
                    }
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                i5 = i3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: DevicePortList$lambda$39$lambda$38$lambda$37$lambda$27$lambda$26$lambda$25 */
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
        Composer composerStartRestartGroup = composer.startRestartGroup(420571250);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LocalMachineSettings)N(state)159@9550L483,159@9473L560:UsbMachineScreens.kt#ip8mr");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(420571250, i2, -1, "com.example.xie.workbench.machine.LocalMachineSettings (UsbMachineScreens.kt:158)");
            }
            ComponentsKt.m8569CloudCard3Q90X8A(TestTagKt.testTag(Modifier.INSTANCE, "local_machine_settings"), 0L, C1364Dp.m8149constructorimpl(0.0f), 0.0f, ComposableLambdaKt.rememberComposableLambda(165087628, true, new Function3() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return UsbMachineScreensKt.LocalMachineSettings$lambda$44(state, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 24966, 10);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsbMachineScreensKt.LocalMachineSettings$lambda$45(state, i, (Composer) obj, ((Integer) obj2).intValue());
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
                boolean zChangedInstance = composer.changedInstance(workbenchState) | composer.changed(route.ordinal());
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.machine.UsbMachineScreensKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UsbMachineScreensKt.LocalMachineSettings$lambda$44$lambda$43$lambda$42$lambda$41(workbenchState, route);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.SettingLink(glyph, title, null, null, false, false, (Function0) objRememberedValue, composer, 0, 60);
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
