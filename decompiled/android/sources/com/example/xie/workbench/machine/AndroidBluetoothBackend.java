package com.example.xie.workbench.machine;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.BluetoothSocket;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.os.Build;
import com.tom_roush.pdfbox.pdmodel.interactive.action.PDWindowsLaunchParams;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: compiled from: AndroidBluetoothBackend.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 12\u00060\u0001j\u0002`\u0002:\u00011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u001b\u001a\u00020\nH\u0002J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dJ.\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0018\u0010 \u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0004\u0012\u00020\"0!H\u0086@¢\u0006\u0002\u0010#J\u0018\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\nH\u0002J$\u0010(\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u001e2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0*H\u0086@¢\u0006\u0002\u0010+J\u001c\u0010,\u001a\u00020-2\u0006\u0010&\u001a\u00020\u001e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0*J\u0006\u0010/\u001a\u00020\"J\b\u00100\u001a\u00020\"H\u0016R\u0016\u0010\u0007\u001a\n \b*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n \b*\u0004\u0018\u00010\u001a0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m444d2 = {"Lcom/example/xie/workbench/machine/AndroidBluetoothBackend;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "app", "kotlin.jvm.PlatformType", "adapter", "Landroid/bluetooth/BluetoothAdapter;", "getAdapter", "()Landroid/bluetooth/BluetoothAdapter;", "supported", "", "getSupported", "()Z", "enabled", "getEnabled", "lock", "", "epoch", "", "active", "Landroid/bluetooth/BluetoothSocket;", "timer", "Ljava/util/concurrent/ScheduledExecutorService;", "readyAdapter", "pairedPorts", "", "Lcom/example/xie/workbench/machine/UsbPortInfo;", "discover", "onFound", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceFor", "Landroid/bluetooth/BluetoothDevice;", "port", "radio", "prepareConnection", "onPairingRequired", "Lkotlin/Function0;", "(Lcom/example/xie/workbench/machine/UsbPortInfo;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PDWindowsLaunchParams.OPERATION_OPEN, "Lcom/example/xie/workbench/machine/SerialBytes;", "isCurrent", "closePort", "close", "Companion"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class AndroidBluetoothBackend implements AutoCloseable {
    private BluetoothSocket active;
    private final Context app;
    private int epoch;
    private final Object lock;
    private final ScheduledExecutorService timer;
    public static final int $stable = 8;
    private static final UUID SPP_UUID = UUID.fromString("00001101-0000-1000-8000-00805f9b34fb");

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.AndroidBluetoothBackend$discover$1 */
    /* JADX INFO: compiled from: AndroidBluetoothBackend.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.AndroidBluetoothBackend", m455f = "AndroidBluetoothBackend.kt", m456i = {0, 0, 0}, m457l = {Imgproc.COLOR_RGB2YUV}, m458m = "discover", m459n = {"onFound", "radio", "found"}, m460s = {"L$0", "L$1", "L$2"})
    static final class C20921 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C20921(Continuation<? super C20921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidBluetoothBackend.this.discover(null, this);
        }
    }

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

    private final BluetoothAdapter readyAdapter() throws IOException {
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

    /* JADX WARN: Code duplicated, block: B:22:0x0084  */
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
            if (name == null) {
                name = bluetoothDevice.getAddress();
            } else {
                if (StringsKt.isBlank(name)) {
                    name = null;
                }
                if (name == null) {
                    name = bluetoothDevice.getAddress();
                }
            }
            String str2 = name;
            Intrinsics.checkNotNull(str2);
            arrayList3.add(new UsbPortInfo(str, 0, 0, str2, 0, 0, "SPP", true, DeviceTransport.BLUETOOTH, null, 512, null));
        }
        return arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object discover(Function1<? super List<UsbPortInfo>, Unit> function1, Continuation<? super List<UsbPortInfo>> continuation) throws IOException {
        C20921 c20921;
        LinkedHashMap linkedHashMap;
        if (continuation instanceof C20921) {
            c20921 = (C20921) continuation;
            if ((c20921.label & Integer.MIN_VALUE) != 0) {
                c20921.label -= Integer.MIN_VALUE;
            } else {
                c20921 = new C20921(continuation);
            }
        } else {
            c20921 = new C20921(continuation);
        }
        Object objWithTimeoutOrNull = c20921.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c20921.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            BluetoothAdapter bluetoothAdapter = readyAdapter();
            if (Build.VERSION.SDK_INT <= 30) {
                Object systemService = this.app.getSystemService("location");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
                if (!((LocationManager) systemService).isLocationEnabled()) {
                    throw new IOException("请开启手机定位后搜索蓝牙");
                }
            }
            if (bluetoothAdapter.isDiscovering()) {
                throw new IOException("蓝牙正在搜索，请稍后重试");
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Set<BluetoothDevice> bondedDevices = bluetoothAdapter.getBondedDevices();
            Intrinsics.checkNotNullExpressionValue(bondedDevices, "getBondedDevices(...)");
            for (BluetoothDevice bluetoothDevice : bondedDevices) {
                Intrinsics.checkNotNull(bluetoothDevice);
                discover$add$default(linkedHashMap2, bluetoothDevice, null, 4, null);
            }
            Collection collectionValues = linkedHashMap2.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            function1.invoke(CollectionsKt.toList(collectionValues));
            C20933 c20933 = new C20933(bluetoothAdapter, function1, linkedHashMap2, null);
            c20921.L$0 = SpillingKt.nullOutSpilledVariable(function1);
            c20921.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothAdapter);
            c20921.L$2 = linkedHashMap2;
            c20921.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(15000L, c20933, c20921);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
            linkedHashMap = linkedHashMap2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            linkedHashMap = (LinkedHashMap) c20921.L$2;
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        List list = (List) objWithTimeoutOrNull;
        if (list != null) {
            return list;
        }
        Collection collectionValues2 = linkedHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues2);
    }

    static /* synthetic */ void discover$add$default(LinkedHashMap linkedHashMap, BluetoothDevice bluetoothDevice, Integer num, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        discover$add(linkedHashMap, bluetoothDevice, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    public static final void discover$add(LinkedHashMap<String, UsbPortInfo> linkedHashMap, BluetoothDevice bluetoothDevice, Integer num) {
        String str;
        Integer rssiDbm;
        String address = bluetoothDevice.getAddress();
        if (BluetoothAdapter.checkBluetoothAddress(address)) {
            boolean z = bluetoothDevice.getType() != 2;
            LinkedHashMap<String, UsbPortInfo> linkedHashMap2 = linkedHashMap;
            String str2 = "bluetooth:" + address;
            int i = z ? 0 : -1;
            String name = bluetoothDevice.getName();
            if (name == null) {
                str = address;
            } else {
                if (StringsKt.isBlank(name)) {
                    name = null;
                }
                if (name == null) {
                    str = address;
                } else {
                    str = name;
                }
            }
            Intrinsics.checkNotNull(str);
            String str3 = z ? "SPP" : null;
            boolean z2 = bluetoothDevice.getBondState() == 12;
            DeviceTransport deviceTransport = DeviceTransport.BLUETOOTH;
            if (num == null) {
                UsbPortInfo usbPortInfo = linkedHashMap.get(address);
                rssiDbm = usbPortInfo != null ? usbPortInfo.getRssiDbm() : null;
            } else {
                rssiDbm = num;
            }
            linkedHashMap2.put(address, new UsbPortInfo(str2, 0, i, str, 0, 0, str3, z2, deviceTransport, rssiDbm));
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.AndroidBluetoothBackend$discover$3 */
    /* JADX INFO: compiled from: AndroidBluetoothBackend.kt */
    @Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "", "Lcom/example/xie/workbench/machine/UsbPortInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.AndroidBluetoothBackend$discover$3", m455f = "AndroidBluetoothBackend.kt", m456i = {0, 0}, m457l = {247}, m458m = "invokeSuspend", m459n = {"$this$withTimeoutOrNull", "$i$f$suspendCancellableCoroutine"}, m460s = {"L$0", "I$0"})
    static final class C20933 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends UsbPortInfo>>, Object> {
        final /* synthetic */ LinkedHashMap<String, UsbPortInfo> $found;
        final /* synthetic */ Function1<List<UsbPortInfo>, Unit> $onFound;
        final /* synthetic */ BluetoothAdapter $radio;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C20933(BluetoothAdapter bluetoothAdapter, Function1<? super List<UsbPortInfo>, Unit> function1, LinkedHashMap<String, UsbPortInfo> linkedHashMap, Continuation<? super C20933> continuation) {
            super(2, continuation);
            this.$radio = bluetoothAdapter;
            this.$onFound = function1;
            this.$found = linkedHashMap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C20933 c20933 = AndroidBluetoothBackend.this.new C20933(this.$radio, this.$onFound, this.$found, continuation);
            c20933.L$0 = obj;
            return c20933;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends UsbPortInfo>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<UsbPortInfo>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<UsbPortInfo>> continuation) {
            return ((C20933) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:49:0x0136  */
        /* JADX WARN: Code duplicated, block: B:51:0x013b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:52:0x013c A[RETURN] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v2, types: [T, com.example.xie.workbench.machine.AndroidBluetoothBackend$discover$3$1$1] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Exception exc;
            BluetoothAdapter bluetoothAdapter;
            Object result;
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            final AndroidBluetoothBackend androidBluetoothBackend = AndroidBluetoothBackend.this;
            final BluetoothAdapter bluetoothAdapter2 = this.$radio;
            final Function1<List<UsbPortInfo>, Unit> function1 = this.$onFound;
            final LinkedHashMap<String, UsbPortInfo> linkedHashMap = this.$found;
            this.L$0 = coroutineScope;
            this.L$1 = androidBluetoothBackend;
            this.L$2 = bluetoothAdapter2;
            this.L$3 = function1;
            this.L$4 = linkedHashMap;
            this.I$0 = 0;
            this.label = 1;
            C20933 c20933 = this;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(c20933), 1);
            cancellableContinuationImpl.initCancellability();
            final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? r2 = new BroadcastReceiver() { // from class: com.example.xie.workbench.machine.AndroidBluetoothBackend$discover$3$1$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(intent, "intent");
                    if (atomicBoolean.get()) {
                        return;
                    }
                    try {
                        String action = intent.getAction();
                        if (action != null) {
                            int iHashCode = action.hashCode();
                            if (iHashCode == -1780914469) {
                                if (action.equals("android.bluetooth.adapter.action.DISCOVERY_FINISHED")) {
                                    AndroidBluetoothBackend.C20933.invokeSuspend$lambda$3$finish(atomicBoolean, cancellableContinuationImpl2, linkedHashMap, booleanRef, coroutineScope, booleanRef2, androidBluetoothBackend, objectRef, bluetoothAdapter2, (512 & 512) != 0 ? null : null);
                                    return;
                                }
                                return;
                            }
                            if (iHashCode == -1530327060) {
                                if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED") && !bluetoothAdapter2.isEnabled()) {
                                    AndroidBluetoothBackend.C20933.invokeSuspend$lambda$3$finish(atomicBoolean, cancellableContinuationImpl2, linkedHashMap, booleanRef, coroutineScope, booleanRef2, androidBluetoothBackend, objectRef, bluetoothAdapter2, new IOException("蓝牙已关闭"));
                                    return;
                                }
                                return;
                            }
                            if (iHashCode == 1167529923 && action.equals("android.bluetooth.device.action.FOUND")) {
                                BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                                Short shValueOf = Short.valueOf(intent.getShortExtra("android.bluetooth.device.extra.RSSI", ShortCompanionObject.MIN_VALUE));
                                if (shValueOf.shortValue() == Short.MIN_VALUE) {
                                    shValueOf = null;
                                }
                                Integer numValueOf = shValueOf != null ? Integer.valueOf(shValueOf.shortValue()) : null;
                                if (bluetoothDevice != null) {
                                    Function1<List<UsbPortInfo>, Unit> function2 = function1;
                                    LinkedHashMap<String, UsbPortInfo> linkedHashMap2 = linkedHashMap;
                                    AndroidBluetoothBackend.discover$add(linkedHashMap2, bluetoothDevice, numValueOf);
                                    Collection<UsbPortInfo> collectionValues = linkedHashMap2.values();
                                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                                    function2.invoke(CollectionsKt.toList(collectionValues));
                                }
                            }
                        }
                    } catch (Exception e) {
                        AndroidBluetoothBackend.C20933.invokeSuspend$lambda$3$finish(atomicBoolean, cancellableContinuationImpl2, linkedHashMap, booleanRef, coroutineScope, booleanRef2, androidBluetoothBackend, objectRef, bluetoothAdapter2, e);
                    }
                }
            };
            final AtomicBoolean atomicBoolean2 = atomicBoolean;
            final Ref.BooleanRef booleanRef3 = booleanRef;
            final AndroidBluetoothBackend androidBluetoothBackend2 = androidBluetoothBackend;
            CancellableContinuationImpl cancellableContinuationImpl3 = cancellableContinuationImpl2;
            final Ref.BooleanRef booleanRef4 = booleanRef2;
            LinkedHashMap<String, UsbPortInfo> linkedHashMap2 = linkedHashMap;
            final CoroutineScope coroutineScope2 = coroutineScope;
            objectRef.element = r2;
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.bluetooth.device.action.FOUND");
                intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
                intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
                BroadcastReceiver broadcastReceiver = null;
                if (Build.VERSION.SDK_INT >= 33) {
                    Context context = androidBluetoothBackend2.app;
                    if (objectRef.element == 0) {
                        Intrinsics.throwUninitializedPropertyAccessException("receiver");
                    } else {
                        broadcastReceiver = (BroadcastReceiver) objectRef.element;
                    }
                    context.registerReceiver(broadcastReceiver, intentFilter, 2);
                } else {
                    Context context2 = androidBluetoothBackend2.app;
                    if (objectRef.element == 0) {
                        Intrinsics.throwUninitializedPropertyAccessException("receiver");
                    } else {
                        broadcastReceiver = (BroadcastReceiver) objectRef.element;
                    }
                    context2.registerReceiver(broadcastReceiver, intentFilter);
                }
                booleanRef3.element = true;
                try {
                    try {
                        Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: com.example.xie.workbench.machine.AndroidBluetoothBackend$discover$3$1$2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                invoke2(th);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Throwable th) {
                                if (atomicBoolean2.compareAndSet(false, true)) {
                                    AndroidBluetoothBackend.C20933.invokeSuspend$lambda$3$cleanup(booleanRef3, coroutineScope2, booleanRef4, androidBluetoothBackend2, objectRef, bluetoothAdapter2);
                                }
                            }
                        };
                        atomicBoolean2 = atomicBoolean2;
                        objectRef = objectRef;
                        androidBluetoothBackend2 = androidBluetoothBackend2;
                        booleanRef4 = booleanRef4;
                        coroutineScope2 = coroutineScope2;
                        booleanRef3 = booleanRef3;
                        cancellableContinuationImpl3.invokeOnCancellation(function2);
                        if (cancellableContinuationImpl3.isActive()) {
                            booleanRef4.element = true;
                            if (!bluetoothAdapter2.startDiscovery()) {
                                linkedHashMap2 = linkedHashMap2;
                                cancellableContinuationImpl3 = cancellableContinuationImpl3;
                                bluetoothAdapter = bluetoothAdapter2;
                                try {
                                    invokeSuspend$lambda$3$finish(atomicBoolean2, cancellableContinuationImpl3, linkedHashMap2, booleanRef3, coroutineScope2, booleanRef4, androidBluetoothBackend2, objectRef, bluetoothAdapter, new IOException("搜索失败，请重新打开蓝牙后重试"));
                                } catch (Exception e) {
                                    objectRef = objectRef;
                                    exc = e;
                                    invokeSuspend$lambda$3$finish(atomicBoolean2, cancellableContinuationImpl3, linkedHashMap2, booleanRef3, coroutineScope2, booleanRef4, androidBluetoothBackend2, objectRef, bluetoothAdapter, exc);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        atomicBoolean2 = atomicBoolean2;
                        objectRef = objectRef;
                        androidBluetoothBackend2 = androidBluetoothBackend2;
                        booleanRef4 = booleanRef4;
                        coroutineScope2 = coroutineScope2;
                        booleanRef3 = booleanRef3;
                        exc = e;
                        bluetoothAdapter = bluetoothAdapter2;
                        invokeSuspend$lambda$3$finish(atomicBoolean2, cancellableContinuationImpl3, linkedHashMap2, booleanRef3, coroutineScope2, booleanRef4, androidBluetoothBackend2, objectRef, bluetoothAdapter, exc);
                        result = cancellableContinuationImpl.getResult();
                        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended(c20933);
                        }
                        if (result == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return result;
                    }
                } catch (Exception e3) {
                    e = e3;
                    atomicBoolean2 = atomicBoolean2;
                    exc = e;
                    bluetoothAdapter = bluetoothAdapter2;
                    invokeSuspend$lambda$3$finish(atomicBoolean2, cancellableContinuationImpl3, linkedHashMap2, booleanRef3, coroutineScope2, booleanRef4, androidBluetoothBackend2, objectRef, bluetoothAdapter, exc);
                    result = cancellableContinuationImpl.getResult();
                    if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(c20933);
                    }
                    if (result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return result;
                }
            } catch (Exception e4) {
                e = e4;
            }
            result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(c20933);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
            return result;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$3$cleanup(Ref.BooleanRef booleanRef, CoroutineScope coroutineScope, Ref.BooleanRef booleanRef2, AndroidBluetoothBackend androidBluetoothBackend, Ref.ObjectRef<BroadcastReceiver> objectRef, BluetoothAdapter bluetoothAdapter) {
            BroadcastReceiver broadcastReceiver;
            if (booleanRef.element) {
                booleanRef.element = false;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Context context = androidBluetoothBackend.app;
                    if (objectRef.element == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("receiver");
                        broadcastReceiver = null;
                    } else {
                        broadcastReceiver = objectRef.element;
                    }
                    context.unregisterReceiver(broadcastReceiver);
                    Result.m8696constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m8696constructorimpl(ResultKt.createFailure(th));
                }
            }
            if (booleanRef2.element) {
                booleanRef2.element = false;
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    Result.m8696constructorimpl(Boolean.valueOf(bluetoothAdapter.cancelDiscovery()));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m8696constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$3$finish(AtomicBoolean atomicBoolean, CancellableContinuation<? super List<UsbPortInfo>> cancellableContinuation, LinkedHashMap<String, UsbPortInfo> linkedHashMap, Ref.BooleanRef booleanRef, CoroutineScope coroutineScope, Ref.BooleanRef booleanRef2, AndroidBluetoothBackend androidBluetoothBackend, Ref.ObjectRef<BroadcastReceiver> objectRef, BluetoothAdapter bluetoothAdapter, Exception exc) {
            if (atomicBoolean.compareAndSet(false, true)) {
                invokeSuspend$lambda$3$cleanup(booleanRef, coroutineScope, booleanRef2, androidBluetoothBackend, objectRef, bluetoothAdapter);
                if (cancellableContinuation.isActive()) {
                    if (exc == null) {
                        Collection<UsbPortInfo> collectionValues = linkedHashMap.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        List list = CollectionsKt.toList(collectionValues);
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m8696constructorimpl(list));
                        return;
                    }
                    Result.Companion companion2 = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m8696constructorimpl(ResultKt.createFailure(exc)));
                }
            }
        }
    }

    private final BluetoothDevice deviceFor(UsbPortInfo port, BluetoothAdapter radio) throws IOException {
        if (port.getTransport() != DeviceTransport.BLUETOOTH || !port.getSupported()) {
            throw new IllegalStateException("Check failed.");
        }
        String strRemovePrefix = StringsKt.removePrefix(port.getId(), (CharSequence) "bluetooth:");
        if (!BluetoothAdapter.checkBluetoothAddress(strRemovePrefix)) {
            throw new IOException("蓝牙地址无效，请重新搜索");
        }
        BluetoothDevice remoteDevice = radio.getRemoteDevice(strRemovePrefix);
        Intrinsics.checkNotNullExpressionValue(remoteDevice, "getRemoteDevice(...)");
        return remoteDevice;
    }

    public final Object prepareConnection(UsbPortInfo usbPortInfo, Function0<Unit> function0, Continuation<? super Unit> continuation) throws IOException {
        BluetoothAdapter bluetoothAdapter = readyAdapter();
        BluetoothDevice bluetoothDeviceDeviceFor = deviceFor(usbPortInfo, bluetoothAdapter);
        bluetoothAdapter.cancelDiscovery();
        if (bluetoothDeviceDeviceFor.getBondState() != 12) {
            function0.invoke();
            BluetoothPairingRequest bluetoothPairingRequest = BluetoothPairingRequest.INSTANCE;
            Context app = this.app;
            Intrinsics.checkNotNullExpressionValue(app, "app");
            Object objAwait$default = BluetoothPairingRequest.await$default(bluetoothPairingRequest, app, bluetoothAdapter, bluetoothDeviceDeviceFor, 0L, continuation, 8, null);
            return objAwait$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwait$default : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public final SerialBytes open(UsbPortInfo port, Function0<Boolean> isCurrent) throws IOException {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(port, "port");
        Intrinsics.checkNotNullParameter(isCurrent, "isCurrent");
        BluetoothAdapter bluetoothAdapter = readyAdapter();
        BluetoothDevice bluetoothDeviceDeviceFor = deviceFor(port, bluetoothAdapter);
        if (bluetoothDeviceDeviceFor.getBondState() != 12) {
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
        final BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord = bluetoothDeviceDeviceFor.createRfcommSocketToServiceRecord(SPP_UUID);
        synchronized (this.lock) {
            if (this.epoch != i || !isCurrent.invoke().booleanValue()) {
                bluetoothSocketCreateRfcommSocketToServiceRecord.close();
                throw new IOException("连接已取消");
            }
            this.active = bluetoothSocketCreateRfcommSocketToServiceRecord;
            Unit unit = Unit.INSTANCE;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ScheduledFuture<?> scheduledFutureSchedule = this.timer.schedule(new Runnable() { // from class: com.example.xie.workbench.machine.AndroidBluetoothBackend$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AndroidBluetoothBackend.open$lambda$11(atomicBoolean, this, bluetoothSocketCreateRfcommSocketToServiceRecord);
            }
        }, 20L, TimeUnit.SECONDS);
        try {
            try {
                bluetoothAdapter.cancelDiscovery();
                bluetoothSocketCreateRfcommSocketToServiceRecord.connect();
                if (atomicBoolean.get()) {
                    throw new IOException("蓝牙连接超时，请检查写字机");
                }
                if (isCurrent.invoke().booleanValue()) {
                    synchronized (this.lock) {
                        z = (this.epoch == i && this.active == bluetoothSocketCreateRfcommSocketToServiceRecord) ? false : true;
                    }
                    if (!z) {
                        InputStream inputStream = bluetoothSocketCreateRfcommSocketToServiceRecord.getInputStream();
                        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                        OutputStream outputStream = bluetoothSocketCreateRfcommSocketToServiceRecord.getOutputStream();
                        Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
                        Function0 function0 = new Function0() { // from class: com.example.xie.workbench.machine.AndroidBluetoothBackend$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AndroidBluetoothBackend.open$lambda$13(bluetoothSocketCreateRfcommSocketToServiceRecord);
                            }
                        };
                        ScheduledExecutorService timer = this.timer;
                        Intrinsics.checkNotNullExpressionValue(timer, "timer");
                        BluetoothSerialBytes bluetoothSerialBytes = new BluetoothSerialBytes(inputStream, outputStream, function0, timer);
                        scheduledFutureSchedule.cancel(false);
                        return bluetoothSerialBytes;
                    }
                }
                throw new IOException("连接已取消");
            } catch (Exception e) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    bluetoothSocketCreateRfcommSocketToServiceRecord.close();
                    Result.m8696constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m8696constructorimpl(ResultKt.createFailure(th));
                }
                synchronized (this.lock) {
                    if (this.active == bluetoothSocketCreateRfcommSocketToServiceRecord) {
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
        } catch (Throwable th2) {
            scheduledFutureSchedule.cancel(false);
            throw th2;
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

    static final Unit open$lambda$13(BluetoothSocket bluetoothSocket) throws IOException {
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
