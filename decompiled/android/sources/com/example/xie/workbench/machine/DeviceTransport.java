package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: GrblProtocol.kt */
@Metadata(m443d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m444d2 = {"Lcom/example/xie/workbench/machine/DeviceTransport;", "", AnnotatedPrivateKey.LABEL, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "USB", "BLUETOOTH", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class DeviceTransport {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DeviceTransport[] $VALUES;
    private final String label;
    public static final DeviceTransport USB = new DeviceTransport("USB", 0, "USB");
    public static final DeviceTransport BLUETOOTH = new DeviceTransport("BLUETOOTH", 1, "蓝牙");

    private static final /* synthetic */ DeviceTransport[] $values() {
        return new DeviceTransport[]{USB, BLUETOOTH};
    }

    public static EnumEntries<DeviceTransport> getEntries() {
        return $ENTRIES;
    }

    public static DeviceTransport valueOf(String str) {
        return (DeviceTransport) Enum.valueOf(DeviceTransport.class, str);
    }

    public static DeviceTransport[] values() {
        return (DeviceTransport[]) $VALUES.clone();
    }

    static {
        DeviceTransport[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DeviceTransport(String str, int i, String str2) {
        this.label = str2;
    }

    public final String getLabel() {
        return this.label;
    }
}
