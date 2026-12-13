package com.example.xie.workbench.machine;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import com.tom_roush.pdfbox.pdmodel.interactive.action.PDWindowsLaunchParams;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: AndroidBluetoothBackend.kt */
@Metadata(m443d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 12\u00060\u0001j\u0002`\u0002:\u00011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u001b\u001a\u00020\nH\u0002J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dJ.\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0018\u0010 \u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0004\u0012\u00020\"0!H\u0086@¢\u0006\u0002\u0010#J\u0018\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\nH\u0002J$\u0010(\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u001e2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0*H\u0086@¢\u0006\u0002\u0010+J\u001c\u0010,\u001a\u00020-2\u0006\u0010&\u001a\u00020\u001e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0*J\u0006\u0010/\u001a\u00020\"J\b\u00100\u001a\u00020\"H\u0016R\u0016\u0010\u0007\u001a\n \b*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n \b*\u0004\u0018\u00010\u001a0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m444d2 = {"Lcom/example/xie/workbench/machine/AndroidBluetoothBackend;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "app", "kotlin.jvm.PlatformType", "adapter", "Landroid/bluetooth/BluetoothAdapter;", "getAdapter", "()Landroid/bluetooth/BluetoothAdapter;", "supported", "", "getSupported", "()Z", "enabled", "getEnabled", "lock", "", "epoch", "", "active", "Landroid/bluetooth/BluetoothSocket;", "timer", "Ljava/util/concurrent/ScheduledExecutorService;", "readyAdapter", "pairedPorts", "", "Lcom/example/xie/workbench/machine/UsbPortInfo;", "discover", "onFound", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceFor", "Landroid/bluetooth/BluetoothDevice;", "port", "radio", "prepareConnection", "onPairingRequired", "Lkotlin/Function0;", "(Lcom/example/xie/workbench/machine/UsbPortInfo;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PDWindowsLaunchParams.OPERATION_OPEN, "Lcom/example/xie/workbench/machine/SerialBytes;", "isCurrent", "closePort", "close", "Companion"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class AndroidBluetoothBackend implements AutoCloseable {
    private BluetoothSocket active;
    private final Context app;
    private int epoch;
    private final Object lock;
    private final ScheduledExecutorService timer;
    public static final int $stable = 8;
    private static final UUID SPP_UUID = UUID.fromString("00001101-0000-1000-8000-00805f9b34fb");

    public AndroidBluetoothBackend(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.app = context.getApplicationContext();
        this.lock = new Object();
        this.timer = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.example.xie.workbench.machine.AndroidBluetoothBackend$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return AndroidBluetoothBackend.timer$lambda$1(runnable);
            }
        });
    }

    private final BluetoothAdapter getAdapter() {
        Object systemService = this.app.getSystemService("bluetooth");
        BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
        if (bluetoothManager != null) {
            return bluetoothManager.getAdapter();
        }
        return null;
    }

    public final boolean getSupported() {
        return getAdapter() != null;
    }

    public final boolean getEnabled() {
        BluetoothAdapter adapter;
        BluetoothAccess bluetoothAccess = BluetoothAccess.INSTANCE;
        Context app = this.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return bluetoothAccess.granted(app) && (adapter = getAdapter()) != null && adapter.isEnabled();
    }

    static final Thread timer$lambda$1(Runnable runnable) {
        Thread thread = new Thread(runnable, "writing-bluetooth-timeouts");
        thread.setDaemon(true);
        return thread;
    }

    private final BluetoothAdapter readyAdapter() {
        BluetoothAccess bluetoothAccess = BluetoothAccess.INSTANCE;
        Context app = this.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        if (!bluetoothAccess.granted(app)) {
            throw new SecurityException("请允许蓝牙权限后重试");
        }
        BluetoothAdapter adapter = getAdapter();
        if (adapter == null) {
            throw new IOException("手机不支持蓝牙");
        }
        if (adapter.isEnabled()) {
            return adapter;
        }
        throw new IOException("请先打开手机蓝牙");
    }

    public final List<UsbPortInfo> pairedPorts() {
        if (!getEnabled()) {
            return CollectionsKt.emptyList();
        }
        Set<BluetoothDevice> bondedDevices = readyAdapter().getBondedDevices();
        Intrinsics.checkNotNullExpressionValue(bondedDevices, "getBondedDevices(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : bondedDevices) {
            if (((BluetoothDevice) obj).getType() != 2) {
                arrayList.add(obj);
            }
        }
        ArrayList<BluetoothDevice> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (BluetoothDevice bluetoothDevice : arrayList2) {
            String str = "bluetooth:" + bluetoothDevice.getAddress();
            String name = bluetoothDevice.getName();
            if (name != null) {
                if (StringsKt.isBlank(name)) {
                    name = null;
                }
                if (name != null) {
                    String str2 = name;
                    Intrinsics.checkNotNull(str2);
                    arrayList3.add(new UsbPortInfo(str, 0, 0, str2, 0, 0, "SPP", true, DeviceTransport.BLUETOOTH, null, 512, null));
                }
            }
            name = bluetoothDevice.getAddress();
            String str22 = name;
            Intrinsics.checkNotNull(str22);
            arrayList3.add(new UsbPortInfo(str, 0, 0, str22, 0, 0, "SPP", true, DeviceTransport.BLUETOOTH, null, 512, null));
        }
        return arrayList3;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00e2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object discover(kotlin.jvm.functions.Function1<? super java.util.List<com.example.xie.workbench.machine.UsbPortInfo>, kotlin.Unit> r12, kotlin.coroutines.Continuation<? super java.util.List<com.example.xie.workbench.machine.UsbPortInfo>> r13) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.AndroidBluetoothBackend.discover(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ void discover$add$default(LinkedHashMap linkedHashMap, BluetoothDevice bluetoothDevice, Integer num, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        discover$add(linkedHashMap, bluetoothDevice, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void discover$add(java.util.LinkedHashMap<java.lang.String, com.example.xie.workbench.machine.UsbPortInfo> r18, android.bluetooth.BluetoothDevice r19, java.lang.Integer r20) {
        /*
            r0 = r18
            java.lang.String r1 = r19.getAddress()
            boolean r2 = android.bluetooth.BluetoothAdapter.checkBluetoothAddress(r1)
            if (r2 != 0) goto Ld
            return
        Ld:
            int r2 = r19.getType()
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == r3) goto L18
            r2 = r4
            goto L19
        L18:
            r2 = r5
        L19:
            r3 = r0
            java.util.Map r3 = (java.util.Map) r3
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "bluetooth:"
            r6.<init>(r7)
            java.lang.StringBuilder r6 = r6.append(r1)
            java.lang.String r8 = r6.toString()
            if (r2 == 0) goto L2f
            r10 = r5
            goto L31
        L2f:
            r6 = -1
            r10 = r6
        L31:
            java.lang.String r6 = r19.getName()
            r7 = 0
            if (r6 == 0) goto L48
            r9 = r6
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            boolean r9 = kotlin.text.StringsKt.isBlank(r9)
            if (r9 != 0) goto L42
            goto L43
        L42:
            r6 = r7
        L43:
            if (r6 != 0) goto L46
            goto L48
        L46:
            r11 = r6
            goto L49
        L48:
            r11 = r1
        L49:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
            if (r2 == 0) goto L52
            java.lang.String r2 = "SPP"
            r14 = r2
            goto L53
        L52:
            r14 = r7
        L53:
            int r2 = r19.getBondState()
            r6 = 12
            if (r2 != r6) goto L5d
            r15 = r4
            goto L5e
        L5d:
            r15 = r5
        L5e:
            com.example.xie.workbench.machine.DeviceTransport r16 = com.example.xie.workbench.machine.DeviceTransport.BLUETOOTH
            if (r20 != 0) goto L74
            java.lang.Object r0 = r0.get(r1)
            com.example.xie.workbench.machine.UsbPortInfo r0 = (com.example.xie.workbench.machine.UsbPortInfo) r0
            if (r0 == 0) goto L71
            java.lang.Integer r0 = r0.getRssiDbm()
            r17 = r0
            goto L76
        L71:
            r17 = r7
            goto L76
        L74:
            r17 = r20
        L76:
            com.example.xie.workbench.machine.UsbPortInfo r7 = new com.example.xie.workbench.machine.UsbPortInfo
            r9 = 0
            r12 = 0
            r13 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r3.put(r1, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.AndroidBluetoothBackend.discover$add(java.util.LinkedHashMap, android.bluetooth.BluetoothDevice, java.lang.Integer):void");
    }

    private final BluetoothDevice deviceFor(UsbPortInfo port, BluetoothAdapter radio) {
        if (port.getTransport() != DeviceTransport.BLUETOOTH || !port.getSupported()) {
            throw new IllegalStateException("Check failed.");
        }
        String removePrefix = StringsKt.removePrefix(port.getId(), (CharSequence) "bluetooth:");
        if (!BluetoothAdapter.checkBluetoothAddress(removePrefix)) {
            throw new IOException("蓝牙地址无效，请重新搜索");
        }
        BluetoothDevice remoteDevice = radio.getRemoteDevice(removePrefix);
        Intrinsics.checkNotNullExpressionValue(remoteDevice, "getRemoteDevice(...)");
        return remoteDevice;
    }

    public final Object prepareConnection(UsbPortInfo usbPortInfo, Function0<Unit> function0, Continuation<? super Unit> continuation) {
        BluetoothAdapter readyAdapter = readyAdapter();
        BluetoothDevice deviceFor = deviceFor(usbPortInfo, readyAdapter);
        readyAdapter.cancelDiscovery();
        if (deviceFor.getBondState() != 12) {
            function0.invoke();
            BluetoothPairingRequest bluetoothPairingRequest = BluetoothPairingRequest.INSTANCE;
            Context app = this.app;
            Intrinsics.checkNotNullExpressionValue(app, "app");
            Object await$default = BluetoothPairingRequest.await$default(bluetoothPairingRequest, app, readyAdapter, deviceFor, 0L, continuation, 8, null);
            return await$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? await$default : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public final SerialBytes open(UsbPortInfo port, Function0<Boolean> isCurrent) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(port, "port");
        Intrinsics.checkNotNullParameter(isCurrent, "isCurrent");
        BluetoothAdapter readyAdapter = readyAdapter();
        BluetoothDevice deviceFor = deviceFor(port, readyAdapter);
        if (deviceFor.getBondState() != 12) {
            throw new IOException("蓝牙尚未完成配对，请重新连接");
        }
        synchronized (this.lock) {
            if (this.active != null) {
                throw new IllegalStateException("请先断开当前蓝牙连接".toString());
            }
            i = this.epoch;
        }
        if (!isCurrent.invoke().booleanValue()) {
            throw new IOException("连接已取消");
        }
        final BluetoothSocket createRfcommSocketToServiceRecord = deviceFor.createRfcommSocketToServiceRecord(SPP_UUID);
        synchronized (this.lock) {
            if (this.epoch != i || !isCurrent.invoke().booleanValue()) {
                createRfcommSocketToServiceRecord.close();
                throw new IOException("连接已取消");
            }
            this.active = createRfcommSocketToServiceRecord;
            Unit unit = Unit.INSTANCE;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ScheduledFuture<?> schedule = this.timer.schedule(new Runnable() { // from class: com.example.xie.workbench.machine.AndroidBluetoothBackend$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AndroidBluetoothBackend.open$lambda$11(atomicBoolean, this, createRfcommSocketToServiceRecord);
            }
        }, 20L, TimeUnit.SECONDS);
        try {
            try {
                readyAdapter.cancelDiscovery();
                createRfcommSocketToServiceRecord.connect();
                if (atomicBoolean.get()) {
                    throw new IOException("蓝牙连接超时，请检查写字机");
                }
                if (isCurrent.invoke().booleanValue()) {
                    synchronized (this.lock) {
                        if (this.epoch == i) {
                            z = this.active != createRfcommSocketToServiceRecord;
                        }
                    }
                    if (!z) {
                        InputStream inputStream = createRfcommSocketToServiceRecord.getInputStream();
                        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                        OutputStream outputStream = createRfcommSocketToServiceRecord.getOutputStream();
                        Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
                        Function0 function0 = new Function0() { // from class: com.example.xie.workbench.machine.AndroidBluetoothBackend$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AndroidBluetoothBackend.open$lambda$13(createRfcommSocketToServiceRecord);
                            }
                        };
                        ScheduledExecutorService timer = this.timer;
                        Intrinsics.checkNotNullExpressionValue(timer, "timer");
                        return new BluetoothSerialBytes(inputStream, outputStream, function0, timer);
                    }
                }
                throw new IOException("连接已取消");
            } catch (Exception e) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    createRfcommSocketToServiceRecord.close();
                    Result.m8696constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m8696constructorimpl(ResultKt.createFailure(th));
                }
                synchronized (this.lock) {
                    if (this.active == createRfcommSocketToServiceRecord) {
                        this.active = null;
                    }
                    Unit unit2 = Unit.INSTANCE;
                    if (atomicBoolean.get()) {
                        throw new IOException("蓝牙连接超时，请检查写字机", e);
                    }
                    if (e instanceof SecurityException) {
                        throw e;
                    }
                    throw new IOException("蓝牙连接失败，请确认设备支持串口蓝牙并重新连接", e);
                }
            }
        } finally {
            schedule.cancel(false);
        }
    }

    static final void open$lambda$11(AtomicBoolean atomicBoolean, AndroidBluetoothBackend androidBluetoothBackend, BluetoothSocket bluetoothSocket) {
        atomicBoolean.set(true);
        try {
            Result.Companion companion = Result.INSTANCE;
            bluetoothSocket.close();
            Result.m8696constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
    }

    static final Unit open$lambda$13(BluetoothSocket bluetoothSocket) {
        bluetoothSocket.close();
        return Unit.INSTANCE;
    }

    public final void closePort() {
        BluetoothSocket bluetoothSocket;
        Unit unit;
        synchronized (this.lock) {
            this.epoch++;
            bluetoothSocket = this.active;
            unit = null;
            this.active = null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidBluetoothBackend androidBluetoothBackend = this;
            if (bluetoothSocket != null) {
                bluetoothSocket.close();
                unit = Unit.INSTANCE;
            }
            Result.m8696constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        closePort();
        this.timer.shutdownNow();
    }
}
