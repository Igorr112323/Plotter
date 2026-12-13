package com.example.xie.workbench.machine;

import androidx.core.app.NotificationCompat;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: compiled from: GrblProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003J\t\u00100\u001a\u00020\u000eHÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010 Jv\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u00020\f2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0005HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0011\u0010\"\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b#\u0010\u001cR\u0011\u0010$\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b%\u0010\u0013R\u0011\u0010&\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b'\u0010\u0013¨\u00068"}, m444d2 = {"Lcom/example/xie/workbench/machine/UsbPortInfo;", "", "id", "", "deviceId", "", "portIndex", AnnotatedPrivateKey.LABEL, "vendorId", "productId", "driver", "permission", "", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/example/xie/workbench/machine/DeviceTransport;", "rssiDbm", "<init>", "(Ljava/lang/String;IILjava/lang/String;IILjava/lang/String;ZLcom/example/xie/workbench/machine/DeviceTransport;Ljava/lang/Integer;)V", "getId", "()Ljava/lang/String;", "getDeviceId", "()I", "getPortIndex", "getLabel", "getVendorId", "getProductId", "getDriver", "getPermission", "()Z", "getTransport", "()Lcom/example/xie/workbench/machine/DeviceTransport;", "getRssiDbm", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "supported", "getSupported", "identity", "getIdentity", "automaticIdentity", "getAutomaticIdentity", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;IILjava/lang/String;IILjava/lang/String;ZLcom/example/xie/workbench/machine/DeviceTransport;Ljava/lang/Integer;)Lcom/example/xie/workbench/machine/UsbPortInfo;", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class UsbPortInfo {
    public static final int $stable = 0;
    private final int deviceId;
    private final String driver;
    private final String id;
    private final String label;
    private final boolean permission;
    private final int portIndex;
    private final int productId;
    private final Integer rssiDbm;
    private final DeviceTransport transport;
    private final int vendorId;

    public static /* synthetic */ UsbPortInfo copy$default(UsbPortInfo usbPortInfo, String str, int i, int i2, String str2, int i3, int i4, String str3, boolean z, DeviceTransport deviceTransport, Integer num, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = usbPortInfo.id;
        }
        if ((i5 & 2) != 0) {
            i = usbPortInfo.deviceId;
        }
        if ((i5 & 4) != 0) {
            i2 = usbPortInfo.portIndex;
        }
        if ((i5 & 8) != 0) {
            str2 = usbPortInfo.label;
        }
        if ((i5 & 16) != 0) {
            i3 = usbPortInfo.vendorId;
        }
        if ((i5 & 32) != 0) {
            i4 = usbPortInfo.productId;
        }
        if ((i5 & 64) != 0) {
            str3 = usbPortInfo.driver;
        }
        if ((i5 & 128) != 0) {
            z = usbPortInfo.permission;
        }
        if ((i5 & 256) != 0) {
            deviceTransport = usbPortInfo.transport;
        }
        if ((i5 & 512) != 0) {
            num = usbPortInfo.rssiDbm;
        }
        DeviceTransport deviceTransport2 = deviceTransport;
        Integer num2 = num;
        String str4 = str3;
        boolean z2 = z;
        int i6 = i3;
        int i7 = i4;
        return usbPortInfo.copy(str, i, i2, str2, i6, i7, str4, z2, deviceTransport2, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getRssiDbm() {
        return this.rssiDbm;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPortIndex() {
        return this.portIndex;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getVendorId() {
        return this.vendorId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDriver() {
        return this.driver;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getPermission() {
        return this.permission;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final DeviceTransport getTransport() {
        return this.transport;
    }

    public final UsbPortInfo copy(String id, int deviceId, int portIndex, String label, int vendorId, int productId, String driver, boolean permission, DeviceTransport transport, Integer rssiDbm) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(transport, "transport");
        return new UsbPortInfo(id, deviceId, portIndex, label, vendorId, productId, driver, permission, transport, rssiDbm);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsbPortInfo)) {
            return false;
        }
        UsbPortInfo usbPortInfo = (UsbPortInfo) other;
        return Intrinsics.areEqual(this.id, usbPortInfo.id) && this.deviceId == usbPortInfo.deviceId && this.portIndex == usbPortInfo.portIndex && Intrinsics.areEqual(this.label, usbPortInfo.label) && this.vendorId == usbPortInfo.vendorId && this.productId == usbPortInfo.productId && Intrinsics.areEqual(this.driver, usbPortInfo.driver) && this.permission == usbPortInfo.permission && this.transport == usbPortInfo.transport && Intrinsics.areEqual(this.rssiDbm, usbPortInfo.rssiDbm);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.id.hashCode() * 31) + Integer.hashCode(this.deviceId)) * 31) + Integer.hashCode(this.portIndex)) * 31) + this.label.hashCode()) * 31) + Integer.hashCode(this.vendorId)) * 31) + Integer.hashCode(this.productId)) * 31;
        String str = this.driver;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.permission)) * 31) + this.transport.hashCode()) * 31;
        Integer num = this.rssiDbm;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "UsbPortInfo(id=" + this.id + ", deviceId=" + this.deviceId + ", portIndex=" + this.portIndex + ", label=" + this.label + ", vendorId=" + this.vendorId + ", productId=" + this.productId + ", driver=" + this.driver + ", permission=" + this.permission + ", transport=" + this.transport + ", rssiDbm=" + this.rssiDbm + ")";
    }

    public UsbPortInfo(String id, int i, int i2, String label, int i3, int i4, String str, boolean z, DeviceTransport transport, Integer num) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(transport, "transport");
        this.id = id;
        this.deviceId = i;
        this.portIndex = i2;
        this.label = label;
        this.vendorId = i3;
        this.productId = i4;
        this.driver = str;
        this.permission = z;
        this.transport = transport;
        this.rssiDbm = num;
    }

    public final int getDeviceId() {
        return this.deviceId;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getPortIndex() {
        return this.portIndex;
    }

    public final String getDriver() {
        return this.driver;
    }

    public final boolean getPermission() {
        return this.permission;
    }

    public final int getProductId() {
        return this.productId;
    }

    public final int getVendorId() {
        return this.vendorId;
    }

    public /* synthetic */ UsbPortInfo(String str, int i, int i2, String str2, int i3, int i4, String str3, boolean z, DeviceTransport deviceTransport, Integer num, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, str2, i3, i4, str3, z, (i5 & 256) != 0 ? DeviceTransport.USB : deviceTransport, (i5 & 512) != 0 ? null : num);
    }

    public final DeviceTransport getTransport() {
        return this.transport;
    }

    public final Integer getRssiDbm() {
        return this.rssiDbm;
    }

    public final boolean getSupported() {
        return this.driver != null && this.portIndex >= 0;
    }

    public final String getIdentity() {
        String str;
        String str2 = String.format("VID %04X · PID %04X", Arrays.copyOf(new Object[]{Integer.valueOf(this.vendorId), Integer.valueOf(this.productId)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        int i = this.portIndex;
        if (i >= 0) {
            str = " · 端口 " + (i + 1);
        } else {
            str = " · 未识别串口";
        }
        return str2 + str;
    }

    public final String getAutomaticIdentity() {
        if (this.transport == DeviceTransport.BLUETOOTH) {
            return this.id;
        }
        return "usb:" + this.vendorId + ":" + this.productId + ":" + this.portIndex;
    }
}
