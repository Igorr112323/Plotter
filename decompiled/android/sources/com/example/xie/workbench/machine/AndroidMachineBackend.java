package com.example.xie.workbench.machine;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.tom_roush.pdfbox.pdmodel.interactive.action.PDWindowsLaunchParams;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidBluetoothBackend.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016J6\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010 \u001a\u00020!2\u0018\u0010\"\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0012\u0004\u0012\u00020\u00150\u0013H\u0096@¢\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010&J$\u0010'\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u001d2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00150)H\u0096@¢\u0006\u0002\u0010*J\u001e\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\u001d2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0)H\u0016J\b\u0010.\u001a\u00020\u0015H\u0016J\b\u0010/\u001a\u00020\u0015H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR@\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00132\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00138V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u00060"}, m444d2 = {"Lcom/example/xie/workbench/machine/AndroidMachineBackend;", "Lcom/example/xie/workbench/machine/UsbBackend;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "usb", "Lcom/example/xie/workbench/machine/AndroidUsbBackend;", "bluetooth", "Lcom/example/xie/workbench/machine/AndroidBluetoothBackend;", "hostSupported", "", "getHostSupported", "()Z", "bluetoothSupported", "getBluetoothSupported", "bluetoothEnabled", "getBluetoothEnabled", "value", "Lkotlin/Function1;", "", "", "onDetached", "getOnDetached", "()Lkotlin/jvm/functions/Function1;", "setOnDetached", "(Lkotlin/jvm/functions/Function1;)V", "listPorts", "", "Lcom/example/xie/workbench/machine/UsbPortInfo;", "automaticPorts", "discover", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/example/xie/workbench/machine/DeviceTransport;", "onFound", "(Lcom/example/xie/workbench/machine/DeviceTransport;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestPermission", "port", "(Lcom/example/xie/workbench/machine/UsbPortInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareConnection", "onPairingRequired", "Lkotlin/Function0;", "(Lcom/example/xie/workbench/machine/UsbPortInfo;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PDWindowsLaunchParams.OPERATION_OPEN, "Lcom/example/xie/workbench/machine/SerialBytes;", "isCurrent", "closePort", "close", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class AndroidMachineBackend implements UsbBackend {
    public static final int $stable = 8;
    private final AndroidBluetoothBackend bluetooth;
    private final AndroidUsbBackend usb;

    public AndroidMachineBackend(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.usb = new AndroidUsbBackend(context);
        this.bluetooth = new AndroidBluetoothBackend(context);
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public boolean getHostSupported() {
        return this.usb.getHostSupported();
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public boolean getBluetoothSupported() {
        return this.bluetooth.getSupported();
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public boolean getBluetoothEnabled() {
        return this.bluetooth.getEnabled();
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public Function1<Integer, Unit> getOnDetached() {
        return this.usb.getOnDetached();
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public void setOnDetached(Function1<? super Integer, Unit> function1) {
        this.usb.setOnDetached(function1);
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public List<UsbPortInfo> listPorts() {
        return this.usb.listPorts();
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public List<UsbPortInfo> automaticPorts() {
        Object objM8696constructorimpl;
        List<UsbPortInfo> listListPorts = this.usb.listPorts();
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidMachineBackend androidMachineBackend = this;
            objM8696constructorimpl = Result.m8696constructorimpl(this.bluetooth.pairedPorts());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m8702isFailureimpl(objM8696constructorimpl)) {
            objM8696constructorimpl = listEmptyList;
        }
        return CollectionsKt.plus((Collection) listListPorts, (Iterable) objM8696constructorimpl);
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public Object discover(DeviceTransport deviceTransport, Function1<? super List<UsbPortInfo>, Unit> function1, Continuation<? super List<UsbPortInfo>> continuation) {
        return deviceTransport == DeviceTransport.BLUETOOTH ? this.bluetooth.discover(function1, continuation) : this.usb.discover(deviceTransport, function1, continuation);
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public Object requestPermission(UsbPortInfo usbPortInfo, Continuation<? super Boolean> continuation) {
        return usbPortInfo.getTransport() == DeviceTransport.BLUETOOTH ? Boxing.boxBoolean(this.bluetooth.getEnabled()) : this.usb.requestPermission(usbPortInfo, continuation);
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public Object prepareConnection(UsbPortInfo usbPortInfo, Function0<Unit> function0, Continuation<? super Unit> continuation) throws IOException {
        if (usbPortInfo.getTransport() != DeviceTransport.BLUETOOTH) {
            return Unit.INSTANCE;
        }
        Object objPrepareConnection = this.bluetooth.prepareConnection(usbPortInfo, function0, continuation);
        return objPrepareConnection == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPrepareConnection : Unit.INSTANCE;
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public SerialBytes open(UsbPortInfo port, Function0<Boolean> isCurrent) {
        Intrinsics.checkNotNullParameter(port, "port");
        Intrinsics.checkNotNullParameter(isCurrent, "isCurrent");
        return port.getTransport() == DeviceTransport.BLUETOOTH ? this.bluetooth.open(port, isCurrent) : this.usb.open(port, isCurrent);
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public void closePort() {
        this.usb.closePort();
        this.bluetooth.closePort();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.usb.close();
        this.bluetooth.close();
    }
}
