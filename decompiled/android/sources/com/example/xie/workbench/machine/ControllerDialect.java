package com.example.xie.workbench.machine;

import com.example.xie.workbench.MachineOperationDemoKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: GrblProtocol.kt */
@Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m444d2 = {"Lcom/example/xie/workbench/machine/ControllerDialect;", "", AnnotatedPrivateKey.LABEL, "", "supportsRealtimeControl", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "getLabel", "()Ljava/lang/String;", "getSupportsRealtimeControl", "()Z", "GRBL", "BTWRITER", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class ControllerDialect {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ControllerDialect[] $VALUES;
    private final String label;
    private final boolean supportsRealtimeControl;
    public static final ControllerDialect GRBL = new ControllerDialect("GRBL", 0, "GRBL", true);
    public static final ControllerDialect BTWRITER = new ControllerDialect("BTWRITER", 1, MachineOperationDemoKt.DemoMachineName, false);

    private static final /* synthetic */ ControllerDialect[] $values() {
        return new ControllerDialect[]{GRBL, BTWRITER};
    }

    public static EnumEntries<ControllerDialect> getEntries() {
        return $ENTRIES;
    }

    public static ControllerDialect valueOf(String str) {
        return (ControllerDialect) Enum.valueOf(ControllerDialect.class, str);
    }

    public static ControllerDialect[] values() {
        return (ControllerDialect[]) $VALUES.clone();
    }

    private ControllerDialect(String str, int i, String str2, boolean z) {
        this.label = str2;
        this.supportsRealtimeControl = z;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean getSupportsRealtimeControl() {
        return this.supportsRealtimeControl;
    }

    static {
        ControllerDialect[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
