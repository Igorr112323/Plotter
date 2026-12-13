package com.example.xie.workbench.machine;

import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.machine.MotionController;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MachineConnectionState.kt */
@Metadata(m443d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000e\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0003H\u0016R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, m444d2 = {"com/example/xie/workbench/machine/MachineConnectionState$enableMotion$3", "Lcom/example/xie/workbench/machine/MotionController$Endpoint;", "connectionKey", "", "getConnectionKey", "()Ljava/lang/String;", "dialect", "Lcom/example/xie/workbench/machine/ControllerDialect;", "getDialect", "()Lcom/example/xie/workbench/machine/ControllerDialect;", NotificationCompat.CATEGORY_STATUS, "Lcom/example/xie/workbench/machine/GrblStatus;", "getStatus", "()Lcom/example/xie/workbench/machine/GrblStatus;", "acquire", "Lcom/example/xie/workbench/machine/GrblReadGateway;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateStatus", "", "release", "invalidate", "reason", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class MachineConnectionState$enableMotion$3 implements MotionController.Endpoint {
    final /* synthetic */ MachineConnectionState this$0;

    MachineConnectionState$enableMotion$3(MachineConnectionState machineConnectionState) {
        this.this$0 = machineConnectionState;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0, r2 != null ? r2.getActiveJobId$app() : null) == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006c, code lost:
    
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
        GrblReadGateway grblReadGateway;
        ControllerDialect dialect;
        grblReadGateway = this.this$0.gateway;
        return (grblReadGateway == null || (dialect = grblReadGateway.getDialect()) == null) ? ControllerDialect.GRBL : dialect;
    }

    @Override // com.example.xie.workbench.machine.MotionController.Endpoint
    public GrblStatus getStatus() {
        return this.this$0.getStatus();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0064 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.example.xie.workbench.machine.MotionController.Endpoint
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object acquire(kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.GrblReadGateway> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.example.xie.workbench.machine.MachineConnectionState$enableMotion$3$acquire$1
            if (r0 == 0) goto L14
            r0 = r5
            com.example.xie.workbench.machine.MachineConnectionState$enableMotion$3$acquire$1 r0 = (com.example.xie.workbench.machine.MachineConnectionState$enableMotion$3$acquire$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.example.xie.workbench.machine.MachineConnectionState$enableMotion$3$acquire$1 r0 = new com.example.xie.workbench.machine.MachineConnectionState$enableMotion$3$acquire$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)
            goto L56
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.example.xie.workbench.machine.MachineConnectionState r5 = r4.this$0
            boolean r5 = r5.getConnected()
            if (r5 == 0) goto L72
            com.example.xie.workbench.machine.MachineConnectionState r5 = r4.this$0
            boolean r5 = r5.getBusy()
            if (r5 != 0) goto L72
            com.example.xie.workbench.machine.MachineConnectionState r5 = r4.this$0
            kotlinx.coroutines.Job r5 = com.example.xie.workbench.machine.MachineConnectionState.access$getPoller$p(r5)
            if (r5 == 0) goto L56
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.JobKt.cancelAndJoin(r5, r0)
            if (r5 != r1) goto L56
            return r1
        L56:
            com.example.xie.workbench.machine.MachineConnectionState r5 = r4.this$0
            r0 = 0
            com.example.xie.workbench.machine.MachineConnectionState.access$setPoller$p(r5, r0)
            com.example.xie.workbench.machine.MachineConnectionState r4 = r4.this$0
            com.example.xie.workbench.machine.GrblReadGateway r4 = com.example.xie.workbench.machine.MachineConnectionState.access$getGateway$p(r4)
            if (r4 == 0) goto L65
            return r4
        L65:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "设备连接失效"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L72:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "设备尚未完成连接"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MachineConnectionState$enableMotion$3.acquire(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.example.xie.workbench.machine.MotionController.Endpoint
    public void updateStatus(GrblStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.this$0.setStatus(status);
    }

    @Override // com.example.xie.workbench.machine.MotionController.Endpoint
    public void release() {
        GrblReadGateway grblReadGateway;
        int i;
        if (!this.this$0.getConnected() || this.this$0.getBoardBusy() || this.this$0.getAlarmBusy() || this.this$0.getModeBusy()) {
            return;
        }
        MachineConnectionState machineConnectionState = this.this$0;
        grblReadGateway = machineConnectionState.gateway;
        Intrinsics.checkNotNull(grblReadGateway);
        i = this.this$0.generation;
        machineConnectionState.startPolling(grblReadGateway, i);
    }

    @Override // com.example.xie.workbench.machine.MotionController.Endpoint
    public void invalidate(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.this$0.disconnect(reason);
    }
}
