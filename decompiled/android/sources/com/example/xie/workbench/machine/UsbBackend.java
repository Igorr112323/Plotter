package com.example.xie.workbench.machine;

import androidx.core.app.NotificationCompat;
import com.tom_roush.pdfbox.pdmodel.interactive.action.PDWindowsLaunchParams;
import java.io.Closeable;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: GrblProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J6\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0018\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\u00130\u0012H\u0096@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\fH¦@¢\u0006\u0002\u0010\u0017J$\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001aH&J\b\u0010\u001f\u001a\u00020\u0013H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R&\u0010 \u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006&À\u0006\u0003"}, m444d2 = {"Lcom/example/xie/workbench/machine/UsbBackend;", "Ljava/io/Closeable;", "hostSupported", "", "getHostSupported", "()Z", "bluetoothSupported", "getBluetoothSupported", "bluetoothEnabled", "getBluetoothEnabled", "listPorts", "", "Lcom/example/xie/workbench/machine/UsbPortInfo;", "automaticPorts", "discover", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/example/xie/workbench/machine/DeviceTransport;", "onFound", "Lkotlin/Function1;", "", "(Lcom/example/xie/workbench/machine/DeviceTransport;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestPermission", "port", "(Lcom/example/xie/workbench/machine/UsbPortInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareConnection", "onPairingRequired", "Lkotlin/Function0;", "(Lcom/example/xie/workbench/machine/UsbPortInfo;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PDWindowsLaunchParams.OPERATION_OPEN, "Lcom/example/xie/workbench/machine/SerialBytes;", "isCurrent", "closePort", "onDetached", "", "getOnDetached", "()Lkotlin/jvm/functions/Function1;", "setOnDetached", "(Lkotlin/jvm/functions/Function1;)V", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public interface UsbBackend extends Closeable {
    void closePort();

    default Object discover(DeviceTransport deviceTransport, Function1<? super List<UsbPortInfo>, Unit> function1, Continuation<? super List<UsbPortInfo>> continuation) {
        return discover$suspendImpl(this, deviceTransport, function1, continuation);
    }

    default boolean getBluetoothEnabled() {
        return false;
    }

    default boolean getBluetoothSupported() {
        return false;
    }

    boolean getHostSupported();

    Function1<Integer, Unit> getOnDetached();

    List<UsbPortInfo> listPorts();

    SerialBytes open(UsbPortInfo port, Function0<Boolean> isCurrent);

    default Object prepareConnection(UsbPortInfo usbPortInfo, Function0<Unit> function0, Continuation<? super Unit> continuation) {
        return prepareConnection$suspendImpl(this, usbPortInfo, function0, continuation);
    }

    Object requestPermission(UsbPortInfo usbPortInfo, Continuation<? super Boolean> continuation);

    void setOnDetached(Function1<? super Integer, Unit> function1);

    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean getBluetoothSupported(UsbBackend usbBackend) {
            return UsbBackend.super.getBluetoothSupported();
        }

        @Deprecated
        public static boolean getBluetoothEnabled(UsbBackend usbBackend) {
            return UsbBackend.super.getBluetoothEnabled();
        }

        @Deprecated
        public static List<UsbPortInfo> automaticPorts(UsbBackend usbBackend) {
            return UsbBackend.super.automaticPorts();
        }

        @Deprecated
        public static Object discover(UsbBackend usbBackend, DeviceTransport deviceTransport, Function1<? super List<UsbPortInfo>, Unit> function1, Continuation<? super List<UsbPortInfo>> continuation) {
            return UsbBackend.super.discover(deviceTransport, function1, continuation);
        }

        @Deprecated
        public static Object prepareConnection(UsbBackend usbBackend, UsbPortInfo usbPortInfo, Function0<Unit> function0, Continuation<? super Unit> continuation) {
            return UsbBackend.super.prepareConnection(usbPortInfo, function0, continuation);
        }
    }

    default List<UsbPortInfo> automaticPorts() {
        return listPorts();
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.UsbBackend$discover$3 */
    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "", "Lcom/example/xie/workbench/machine/UsbPortInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.UsbBackend$discover$3", m455f = "GrblProtocol.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C21803 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends UsbPortInfo>>, Object> {
        int label;

        C21803(Continuation<? super C21803> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UsbBackend.this.new C21803(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends UsbPortInfo>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<UsbPortInfo>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<UsbPortInfo>> continuation) {
            return ((C21803) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return UsbBackend.this.getHostSupported() ? UsbBackend.this.listPorts() : CollectionsKt.emptyList();
        }
    }

    static /* synthetic */ Object discover$suspendImpl(UsbBackend usbBackend, DeviceTransport deviceTransport, Function1<? super List<UsbPortInfo>, Unit> function1, Continuation<? super List<UsbPortInfo>> continuation) {
        if (deviceTransport != DeviceTransport.USB) {
            throw new IllegalStateException("手机不支持蓝牙".toString());
        }
        return BuildersKt.withContext(Dispatchers.getIO(), usbBackend.new C21803(null), continuation);
    }

    static /* synthetic */ Object prepareConnection$suspendImpl(UsbBackend usbBackend, UsbPortInfo usbPortInfo, Function0<Unit> function0, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }
}
