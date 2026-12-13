package com.example.xie.workbench.machine;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GrblProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m444d2 = {"Lcom/example/xie/workbench/machine/ControllerReplyException;", "Ljava/io/IOException;", "reply", "", "command", "observedStatus", "Lcom/example/xie/workbench/machine/GrblStatus;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/example/xie/workbench/machine/GrblStatus;)V", "getReply", "()Ljava/lang/String;", "getCommand", "getObservedStatus", "()Lcom/example/xie/workbench/machine/GrblStatus;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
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

    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX WARN: Illegal instructions before constructor call */
    public ControllerReplyException(String reply, String command, GrblStatus grblStatus) {
        String str;
        String recoveryBlockReason;
        Intrinsics.checkNotNullParameter(reply, "reply");
        Intrinsics.checkNotNullParameter(command, "command");
        if (StringsKt.equals(reply, "error:9", true)) {
            if (grblStatus != null) {
                if (Intrinsics.areEqual(grblStatus.getState(), "Sleep")) {
                    recoveryBlockReason = grblStatus.getIdleBlockReason();
                } else if (grblStatus.getRecoveryBlockReason() != null) {
                    recoveryBlockReason = grblStatus.getRecoveryBlockReason();
                } else if (Intrinsics.areEqual(grblStatus.getState(), "Alarm")) {
                    recoveryBlockReason = "设备报警锁定，请排除故障后解除警报";
                } else {
                    recoveryBlockReason = Intrinsics.areEqual(grblStatus.getState(), "Jog") ? "设备正在点动，请等待停止后重试" : null;
                }
                recoveryBlockReason = recoveryBlockReason == null ? "控制器拒绝指令，未报告明确的锁定原因" : recoveryBlockReason;
            }
            str = recoveryBlockReason + "（error:9）\n失败指令：" + StringsKt.trim((CharSequence) command).toString();
        } else {
            str = "控制器回复：" + reply + "（指令：" + StringsKt.trim((CharSequence) command).toString() + "）";
        }
        super(str);
        this.reply = reply;
        this.command = command;
        this.observedStatus = grblStatus;
    }
}
