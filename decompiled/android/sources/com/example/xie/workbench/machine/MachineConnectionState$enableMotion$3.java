package com.example.xie.workbench.machine;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: MachineConnectionState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000e\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0003H\u0016R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, m444d2 = {"com/example/xie/workbench/machine/MachineConnectionState$enableMotion$3", "Lcom/example/xie/workbench/machine/MotionController$Endpoint;", "connectionKey", "", "getConnectionKey", "()Ljava/lang/String;", "dialect", "Lcom/example/xie/workbench/machine/ControllerDialect;", "getDialect", "()Lcom/example/xie/workbench/machine/ControllerDialect;", NotificationCompat.CATEGORY_STATUS, "Lcom/example/xie/workbench/machine/GrblStatus;", "getStatus", "()Lcom/example/xie/workbench/machine/GrblStatus;", "acquire", "Lcom/example/xie/workbench/machine/GrblReadGateway;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateStatus", "", "release", "invalidate", "reason", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class MachineConnectionState$enableMotion$3 implements MotionController.Endpoint {
    final /* synthetic */ MachineConnectionState this$0;

    MachineConnectionState$enableMotion$3(MachineConnectionState machineConnectionState) {
        this.this$0 = machineConnectionState;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r0.getCanKeepRunningInBackground$app() == true) goto L24;
     */
    @Override // com.example.xie.workbench.machine.MotionController.Endpoint
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getConnectionKey() {
        /*
            r3 = this;
            com.example.xie.workbench.machine.MachineConnectionState r0 = r3.this$0
            boolean r0 = r0.getConnected()
            r1 = 0
            if (r0 == 0) goto L75
            com.example.xie.workbench.machine.MachineConnectionState r0 = r3.this$0
            boolean r0 = com.example.xie.workbench.machine.MachineConnectionState.access$getInspectionReady(r0)
            if (r0 == 0) goto L75
            com.example.xie.workbench.machine.MachineConnectionState r0 = r3.this$0
            boolean r0 = r0.getBusy()
            if (r0 != 0) goto L75
            com.example.xie.workbench.machine.MachineConnectionState r0 = r3.this$0
            kotlinx.coroutines.flow.MutableStateFlow r0 = com.example.xie.workbench.machine.MachineConnectionState.access$getForeground$p(r0)
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L6e
            com.example.xie.workbench.machine.MachineConnectionState r0 = r3.this$0
            java.lang.String r0 = com.example.xie.workbench.machine.MachineConnectionState.access$getBackgroundJobId$p(r0)
            if (r0 == 0) goto L4d
            com.example.xie.workbench.machine.MachineConnectionState r0 = r3.this$0
            java.lang.String r0 = com.example.xie.workbench.machine.MachineConnectionState.access$getBackgroundJobId$p(r0)
            com.example.xie.workbench.machine.MachineConnectionState r2 = r3.this$0
            com.example.xie.workbench.machine.MotionController r2 = r2.getMotion()
            if (r2 == 0) goto L46
            java.lang.String r2 = r2.getActiveJobId$app()
            goto L47
        L46:
            r2 = r1
        L47:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L6e
        L4d:
            com.example.xie.workbench.machine.MachineConnectionState r0 = r3.this$0
            java.lang.String r0 = com.example.xie.workbench.machine.MachineConnectionState.access$getRetainedBluetooth$p(r0)
            com.example.xie.workbench.machine.MachineConnectionState r2 = r3.this$0
            java.lang.String r2 = r2.getConnectionIdentity$app()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L75
            com.example.xie.workbench.machine.MachineConnectionState r0 = r3.this$0
            com.example.xie.workbench.machine.MotionController r0 = r0.getMotion()
            if (r0 == 0) goto L75
            boolean r0 = r0.getCanKeepRunningInBackground$app()
            r2 = 1
            if (r0 != r2) goto L75
        L6e:
            com.example.xie.workbench.machine.MachineConnectionState r3 = r3.this$0
            java.lang.String r3 = r3.getConnectionIdentity$app()
            return r3
        L75:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MachineConnectionState$enableMotion$3.getConnectionKey():java.lang.String");
    }

    @Override // com.example.xie.workbench.machine.MotionController.Endpoint
    public ControllerDialect getDialect() {
        ControllerDialect dialect;
        GrblReadGateway grblReadGateway = this.this$0.gateway;
        return (grblReadGateway == null || (dialect = grblReadGateway.getDialect()) == null) ? ControllerDialect.GRBL : dialect;
    }

    @Override // com.example.xie.workbench.machine.MotionController.Endpoint
    public GrblStatus getStatus() {
        return this.this$0.getStatus();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.example.xie.workbench.machine.MotionController.Endpoint
    public Object acquire(Continuation<? super GrblReadGateway> continuation) {
        MachineConnectionState$enableMotion$3$acquire$1 machineConnectionState$enableMotion$3$acquire$1;
        if (continuation instanceof MachineConnectionState$enableMotion$3$acquire$1) {
            machineConnectionState$enableMotion$3$acquire$1 = (MachineConnectionState$enableMotion$3$acquire$1) continuation;
            if ((machineConnectionState$enableMotion$3$acquire$1.label & Integer.MIN_VALUE) != 0) {
                machineConnectionState$enableMotion$3$acquire$1.label -= Integer.MIN_VALUE;
            } else {
                machineConnectionState$enableMotion$3$acquire$1 = new MachineConnectionState$enableMotion$3$acquire$1(this, continuation);
            }
        } else {
            machineConnectionState$enableMotion$3$acquire$1 = new MachineConnectionState$enableMotion$3$acquire$1(this, continuation);
        }
        Object obj = machineConnectionState$enableMotion$3$acquire$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = machineConnectionState$enableMotion$3$acquire$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.getConnected() || this.this$0.getBusy()) {
                throw new IllegalStateException("设备尚未完成连接".toString());
            }
            Job job = this.this$0.poller;
            if (job != null) {
                machineConnectionState$enableMotion$3$acquire$1.label = 1;
                if (JobKt.cancelAndJoin(job, machineConnectionState$enableMotion$3$acquire$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.poller = null;
        GrblReadGateway grblReadGateway = this.this$0.gateway;
        if (grblReadGateway != null) {
            return grblReadGateway;
        }
        throw new IllegalStateException("设备连接失效".toString());
    }

    @Override // com.example.xie.workbench.machine.MotionController.Endpoint
    public void updateStatus(GrblStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.this$0.setStatus(status);
    }

    @Override // com.example.xie.workbench.machine.MotionController.Endpoint
    public void release() {
        if (!this.this$0.getConnected() || this.this$0.getBoardBusy() || this.this$0.getAlarmBusy() || this.this$0.getModeBusy()) {
            return;
        }
        MachineConnectionState machineConnectionState = this.this$0;
        GrblReadGateway grblReadGateway = machineConnectionState.gateway;
        Intrinsics.checkNotNull(grblReadGateway);
        machineConnectionState.startPolling(grblReadGateway, this.this$0.generation);
    }

    @Override // com.example.xie.workbench.machine.MotionController.Endpoint
    public void invalidate(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.this$0.disconnect(reason);
    }
}
