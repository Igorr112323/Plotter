package com.example.xie.workbench.machine;

import com.example.xie.workbench.MachineOperationDemoKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: compiled from: GrblProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m444d2 = {"Lcom/example/xie/workbench/machine/ControllerDialect;", "", AnnotatedPrivateKey.LABEL, "", "supportsRealtimeControl", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "getLabel", "()Ljava/lang/String;", "getSupportsRealtimeControl", "()Z", "GRBL", "BTWRITER", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public enum ControllerDialect {
    GRBL("GRBL", true),
    BTWRITER(MachineOperationDemoKt.DemoMachineName, false);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String label;
    private final boolean supportsRealtimeControl;

    public static EnumEntries<ControllerDialect> getEntries() {
        return $ENTRIES;
    }

    ControllerDialect(String str, boolean z) {
        this.label = str;
        this.supportsRealtimeControl = z;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean getSupportsRealtimeControl() {
        return this.supportsRealtimeControl;
    }
}
