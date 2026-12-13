package com.example.xie.workbench.machine;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbManager;
import android.os.Build;
import com.hoho.android.usbserial.driver.UsbSerialDriver;
import com.hoho.android.usbserial.driver.UsbSerialPort;
import com.hoho.android.usbserial.driver.UsbSerialProber;
import com.tom_roush.pdfbox.pdmodel.interactive.action.PDWindowsLaunchParams;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AndroidUsbBackend.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000k\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u001c\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$H\u0016J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020%H\u0002J\u0016\u0010)\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020%H\u0096@¢\u0006\u0002\u0010*J\u001e\u0010+\u001a\u00020\u00172\u0006\u0010(\u001a\u00020%2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000b0-H\u0016J\b\u0010.\u001a\u00020\u0011H\u0016J\b\u0010/\u001a\u00020\u0011H\u0016R\u0016\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR(\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001d¨\u0006\u0006"}, m444d2 = {"Lcom/example/xie/workbench/machine/AndroidUsbBackend;", "Lcom/example/xie/workbench/machine/UsbBackend;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "app", "kotlin.jvm.PlatformType", "manager", "Landroid/hardware/usb/UsbManager;", "hostSupported", "", "getHostSupported", "()Z", "onDetached", "Lkotlin/Function1;", "", "", "getOnDetached", "()Lkotlin/jvm/functions/Function1;", "setOnDetached", "(Lkotlin/jvm/functions/Function1;)V", "active", "Lcom/example/xie/workbench/machine/SerialBytes;", "connectionLock", "", "epoch", "detachedReceiver", "com/example/xie/workbench/machine/AndroidUsbBackend$detachedReceiver$1", "Lcom/example/xie/workbench/machine/AndroidUsbBackend$detachedReceiver$1;", "register", "receiver", "Landroid/content/BroadcastReceiver;", "filter", "Landroid/content/IntentFilter;", "listPorts", "", "Lcom/example/xie/workbench/machine/UsbPortInfo;", "device", "Landroid/hardware/usb/UsbDevice;", "port", "requestPermission", "(Lcom/example/xie/workbench/machine/UsbPortInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PDWindowsLaunchParams.OPERATION_OPEN, "isCurrent", "Lkotlin/Function0;", "closePort", "close"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class AndroidUsbBackend implements UsbBackend {
    public static final int $stable = 8;
    private volatile SerialBytes active;
    private final Context app;
    private final Object connectionLock;
    private final AndroidUsbBackend$detachedReceiver$1 detachedReceiver;
    private int epoch;
    private final UsbManager manager;
    private Function1<? super Integer, Unit> onDetached;

    /* JADX WARN: Type inference failed for: r3v5, types: [com.example.xie.workbench.machine.AndroidUsbBackend$detachedReceiver$1] */
    public AndroidUsbBackend(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        this.app = applicationContext;
        Object systemService = applicationContext.getSystemService("usb");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.usb.UsbManager");
        this.manager = (UsbManager) systemService;
        this.connectionLock = new Object();
        ?? r3 = new BroadcastReceiver() { // from class: com.example.xie.workbench.machine.AndroidUsbBackend$detachedReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                UsbDevice usbDevice;
                Function1<Integer, Unit> onDetached;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (!Intrinsics.areEqual(intent.getAction(), "android.hardware.usb.action.USB_DEVICE_DETACHED") || (usbDevice = (UsbDevice) intent.getParcelableExtra("device")) == null || (onDetached = this.this$0.getOnDetached()) == null) {
                    return;
                }
                onDetached.invoke(Integer.valueOf(usbDevice.getDeviceId()));
            }
        };
        this.detachedReceiver = r3;
        register((BroadcastReceiver) r3, new IntentFilter("android.hardware.usb.action.USB_DEVICE_DETACHED"));
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public List<UsbPortInfo> automaticPorts() {
        return super.automaticPorts();
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public Object discover(DeviceTransport deviceTransport, Function1<? super List<UsbPortInfo>, Unit> function1, Continuation<? super List<UsbPortInfo>> continuation) {
        return super.discover(deviceTransport, function1, continuation);
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public boolean getBluetoothEnabled() {
        return super.getBluetoothEnabled();
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public boolean getBluetoothSupported() {
        return super.getBluetoothSupported();
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public Object prepareConnection(UsbPortInfo usbPortInfo, Function0<Unit> function0, Continuation<? super Unit> continuation) {
        return super.prepareConnection(usbPortInfo, function0, continuation);
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public boolean getHostSupported() {
        return this.app.getPackageManager().hasSystemFeature("android.hardware.usb.host");
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public Function1<Integer, Unit> getOnDetached() {
        return this.onDetached;
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public void setOnDetached(Function1<? super Integer, Unit> function1) {
        this.onDetached = function1;
    }

    private final void register(BroadcastReceiver receiver, IntentFilter filter) {
        int i = Build.VERSION.SDK_INT;
        Context context = this.app;
        if (i >= 33) {
            context.registerReceiver(receiver, filter, 4);
        } else {
            context.registerReceiver(receiver, filter);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0071  */
    @Override // com.example.xie.workbench.machine.UsbBackend
    public List<UsbPortInfo> listPorts() {
        Object objM8696constructorimpl;
        String str;
        ArrayList arrayListListOf;
        Collection<UsbDevice> collectionValues = this.manager.getDeviceList().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List<UsbDevice> listSortedWith = CollectionsKt.sortedWith(collectionValues, new Comparator() { // from class: com.example.xie.workbench.machine.AndroidUsbBackend$listPorts$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((UsbDevice) t).getDeviceId()), Integer.valueOf(((UsbDevice) t2).getDeviceId()));
            }
        });
        ArrayList arrayList = new ArrayList();
        for (UsbDevice usbDevice : listSortedWith) {
            UsbSerialDriver usbSerialDriverProbeDevice = UsbSerialProber.getDefaultProber().probeDevice(usbDevice);
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidUsbBackend androidUsbBackend = this;
                objM8696constructorimpl = Result.m8696constructorimpl(usbDevice.getProductName());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m8702isFailureimpl(objM8696constructorimpl)) {
                objM8696constructorimpl = null;
            }
            String str2 = (String) objM8696constructorimpl;
            if (str2 == null) {
                str = "USB设备";
            } else {
                str = StringsKt.isBlank(str2) ? null : str2;
                if (str == null) {
                    str = "USB设备";
                }
            }
            String str3 = str;
            if (usbSerialDriverProbeDevice == null) {
                String deviceName = usbDevice.getDeviceName();
                Intrinsics.checkNotNullExpressionValue(deviceName, "getDeviceName(...)");
                arrayListListOf = CollectionsKt.listOf(new UsbPortInfo(deviceName, usbDevice.getDeviceId(), -1, str3, usbDevice.getVendorId(), usbDevice.getProductId(), null, this.manager.hasPermission(usbDevice), null, null, 768, null));
            } else {
                List<UsbSerialPort> ports = usbSerialDriverProbeDevice.getPorts();
                Intrinsics.checkNotNullExpressionValue(ports, "getPorts(...)");
                List<UsbSerialPort> list = ports;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String str4 = usbDevice.getDeviceName() + ":" + i;
                    int deviceId = usbDevice.getDeviceId();
                    int vendorId = usbDevice.getVendorId();
                    int productId = usbDevice.getProductId();
                    String simpleName = usbSerialDriverProbeDevice.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    arrayList2.add(new UsbPortInfo(str4, deviceId, i, str3, vendorId, productId, StringsKt.removeSuffix(simpleName, (CharSequence) "SerialDriver"), this.manager.hasPermission(usbDevice), null, null, 768, null));
                    i = i2;
                }
                arrayListListOf = arrayList2;
            }
            CollectionsKt.addAll(arrayList, arrayListListOf);
        }
        return arrayList;
    }

    private final UsbDevice device(UsbPortInfo port) throws IOException {
        Object next;
        Collection<UsbDevice> collectionValues = this.manager.getDeviceList().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            UsbDevice usbDevice = (UsbDevice) next;
            if (usbDevice.getDeviceId() == port.getDeviceId() && usbDevice.getVendorId() == port.getVendorId() && usbDevice.getProductId() == port.getProductId()) {
                if (Intrinsics.areEqual(usbDevice.getDeviceName() + ":" + port.getPortIndex(), port.getId())) {
                    break;
                }
            }
        }
        UsbDevice usbDevice2 = (UsbDevice) next;
        if (usbDevice2 != null) {
            return usbDevice2;
        }
        throw new IOException("该USB设备已移除，请重新搜索");
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public Object requestPermission(final UsbPortInfo usbPortInfo, Continuation<? super Boolean> continuation) throws IOException {
        final UsbDevice usbDeviceDevice = device(usbPortInfo);
        if (this.manager.hasPermission(usbDeviceDevice)) {
            return Boxing.boxBoolean(true);
        }
        UsbPermissionRequest usbPermissionRequest = UsbPermissionRequest.INSTANCE;
        Context app = this.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return usbPermissionRequest.await(app, usbDeviceDevice.getDeviceId(), new Function0() { // from class: com.example.xie.workbench.machine.AndroidUsbBackend$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                AndroidUsbBackend androidUsbBackend = this.f$0;
                return Boolean.valueOf(androidUsbBackend.manager.hasPermission(androidUsbBackend.device(usbPortInfo)));
            }
        }, new Function1() { // from class: com.example.xie.workbench.machine.AndroidUsbBackend$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidUsbBackend.requestPermission$lambda$7(this.f$0, usbDeviceDevice, (PendingIntent) obj);
            }
        }, continuation);
    }

    static final Unit requestPermission$lambda$7(AndroidUsbBackend androidUsbBackend, UsbDevice usbDevice, PendingIntent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        androidUsbBackend.manager.requestPermission(usbDevice, it);
        return Unit.INSTANCE;
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public SerialBytes open(UsbPortInfo port, Function0<Boolean> isCurrent) throws Exception {
        int i;
        Intrinsics.checkNotNullParameter(port, "port");
        Intrinsics.checkNotNullParameter(isCurrent, "isCurrent");
        if (!isCurrent.invoke().booleanValue()) {
            throw new IOException("该连接请求已取消");
        }
        synchronized (this.connectionLock) {
            if (this.active != null) {
                throw new IllegalStateException("已有USB连接，请先断开".toString());
            }
            i = this.epoch;
        }
        UsbDevice usbDeviceDevice = device(port);
        if (!this.manager.hasPermission(usbDeviceDevice)) {
            throw new SecurityException("未获得USB访问权限");
        }
        UsbSerialDriver usbSerialDriverProbeDevice = UsbSerialProber.getDefaultProber().probeDevice(usbDeviceDevice);
        if (usbSerialDriverProbeDevice == null) {
            throw new IOException("暂不支持此USB串口芯片");
        }
        List<UsbSerialPort> ports = usbSerialDriverProbeDevice.getPorts();
        Intrinsics.checkNotNullExpressionValue(ports, "getPorts(...)");
        final UsbSerialPort usbSerialPort = (UsbSerialPort) CollectionsKt.getOrNull(ports, port.getPortIndex());
        if (usbSerialPort == null) {
            throw new IOException("串口接口不存在");
        }
        final UsbDeviceConnection usbDeviceConnectionOpenDevice = this.manager.openDevice(usbDeviceDevice);
        if (usbDeviceConnectionOpenDevice == null) {
            throw new IOException("无法打开USB设备，请检查OTG及权限");
        }
        try {
            usbSerialPort.open(usbDeviceConnectionOpenDevice);
            usbSerialPort.setParameters(115200, 8, 1, 0);
            SerialBytes serialBytes = new SerialBytes() { // from class: com.example.xie.workbench.machine.AndroidUsbBackend$open$transport$1
                @Override // com.example.xie.workbench.machine.SerialBytes
                public void write(byte[] bytes, int timeoutMs) throws IOException {
                    Intrinsics.checkNotNullParameter(bytes, "bytes");
                    usbSerialPort.write(bytes, timeoutMs);
                }

                @Override // com.example.xie.workbench.machine.SerialBytes
                public int read(byte[] buffer, int timeoutMs) {
                    Intrinsics.checkNotNullParameter(buffer, "buffer");
                    return usbSerialPort.read(buffer, timeoutMs);
                }

                @Override // java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                    UsbSerialPort usbSerialPort2 = usbSerialPort;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        AndroidUsbBackend$open$transport$1 androidUsbBackend$open$transport$1 = this;
                        usbSerialPort2.close();
                        Result.m8696constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m8696constructorimpl(ResultKt.createFailure(th));
                    }
                    usbDeviceConnectionOpenDevice.close();
                }
            };
            synchronized (this.connectionLock) {
                if (i != this.epoch || !isCurrent.invoke().booleanValue()) {
                    serialBytes.close();
                    throw new IOException("该连接请求已取消");
                }
                this.active = serialBytes;
                Unit unit = Unit.INSTANCE;
            }
            return serialBytes;
        } catch (Exception e) {
            try {
                Result.Companion companion = Result.INSTANCE;
                usbSerialPort.close();
                Result.m8696constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            usbDeviceConnectionOpenDevice.close();
            throw e;
        }
    }

    @Override // com.example.xie.workbench.machine.UsbBackend
    public void closePort() {
        SerialBytes serialBytes;
        synchronized (this.connectionLock) {
            this.epoch++;
            serialBytes = this.active;
            this.active = null;
        }
        if (serialBytes != null) {
            serialBytes.close();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        closePort();
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidUsbBackend androidUsbBackend = this;
            this.app.unregisterReceiver(this.detachedReceiver);
            Result.m8696constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        setOnDetached(null);
    }
}
