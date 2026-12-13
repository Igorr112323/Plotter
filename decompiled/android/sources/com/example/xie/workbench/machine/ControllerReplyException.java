package com.example.xie.workbench.machine;

import java.io.IOException;
import kotlin.Metadata;

/* compiled from: GrblProtocol.kt */
@Metadata(m443d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m444d2 = {"Lcom/example/xie/workbench/machine/ControllerReplyException;", "Ljava/io/IOException;", "reply", "", "command", "observedStatus", "Lcom/example/xie/workbench/machine/GrblStatus;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/example/xie/workbench/machine/GrblStatus;)V", "getReply", "()Ljava/lang/String;", "getCommand", "getObservedStatus", "()Lcom/example/xie/workbench/machine/GrblStatus;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class ControllerReplyException extends IOException {
    public static final int $stable = 8;
    private final String command;
    private final GrblStatus observedStatus;
    private final String reply;

    public final String getCommand() {
        return this.command;
    }

    public final GrblStatus getObservedStatus() {
        return this.observedStatus;
    }

    public final String getReply() {
        return this.reply;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0052, code lost:
    
        if (r0 == null) goto L19;
     */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ControllerReplyException(java.lang.String r4, java.lang.String r5, com.example.xie.workbench.machine.GrblStatus r6) {
        /*
            r3 = this;
            java.lang.String r0 = "reply"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "command"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "error:9"
            r1 = 1
            boolean r0 = kotlin.text.StringsKt.equals(r4, r0, r1)
            if (r0 == 0) goto L7b
            if (r6 == 0) goto L54
            java.lang.String r0 = r6.getState()
            java.lang.String r1 = "Sleep"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L26
            java.lang.String r0 = r6.getIdleBlockReason()
            goto L52
        L26:
            java.lang.String r0 = r6.getRecoveryBlockReason()
            if (r0 == 0) goto L31
            java.lang.String r0 = r6.getRecoveryBlockReason()
            goto L52
        L31:
            java.lang.String r0 = r6.getState()
            java.lang.String r1 = "Alarm"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L41
            java.lang.String r0 = "设备报警锁定，请排除故障后解除警报"
            goto L52
        L41:
            java.lang.String r0 = r6.getState()
            java.lang.String r1 = "Jog"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L51
            java.lang.String r0 = "设备正在点动，请等待停止后重试"
            goto L52
        L51:
            r0 = 0
        L52:
            if (r0 != 0) goto L57
        L54:
            java.lang.String r0 = "控制器拒绝指令，未报告明确的锁定原因"
        L57:
            r1 = r5
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.CharSequence r1 = kotlin.text.StringsKt.trim(r1)
            java.lang.String r1 = r1.toString()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r2 = "（error:9）\n失败指令："
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            goto La8
        L7b:
            r0 = r5
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "控制器回复："
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r2 = "（指令："
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = "）"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
        La8:
            r3.<init>(r0)
            r3.reply = r4
            r3.command = r5
            r3.observedStatus = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.ControllerReplyException.<init>(java.lang.String, java.lang.String, com.example.xie.workbench.machine.GrblStatus):void");
    }
}
