package com.example.xie.workbench.machine;

import androidx.compose.animation.core.AnimationKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: GrblProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/machine/GrblReadGateway$MotionConfiguration;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway$readMotionConfiguration$2$1", m455f = "GrblProtocol.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class GrblReadGateway$readMotionConfiguration$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GrblReadGateway.MotionConfiguration>, Object> {
    final /* synthetic */ Function0<Boolean> $stillCurrent;
    final /* synthetic */ long $timeoutMs;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$readMotionConfiguration$2$1(GrblReadGateway grblReadGateway, long j, Function0<Boolean> function0, Continuation<? super GrblReadGateway$readMotionConfiguration$2$1> continuation) {
        super(2, continuation);
        this.this$0 = grblReadGateway;
        this.$timeoutMs = j;
        this.$stillCurrent = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GrblReadGateway$readMotionConfiguration$2$1 grblReadGateway$readMotionConfiguration$2$1 = new GrblReadGateway$readMotionConfiguration$2$1(this.this$0, this.$timeoutMs, this.$stillCurrent, continuation);
        grblReadGateway$readMotionConfiguration$2$1.L$0 = obj;
        return grblReadGateway$readMotionConfiguration$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GrblReadGateway.MotionConfiguration> continuation) {
        return ((GrblReadGateway$readMotionConfiguration$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.this$0.writeLock;
            GrblReadGateway grblReadGateway = this.this$0;
            Function0<Boolean> function0 = this.$stillCurrent;
            synchronized (obj2) {
                if (grblReadGateway.plan != null || grblReadGateway.maintenanceActive || !grblReadGateway.getRequiresCommandBoundaryStop() || !function0.invoke().booleanValue()) {
                    throw new IllegalStateException("当前不能读取书写配置".toString());
                }
                Unit unit = Unit.INSTANCE;
            }
            long controllerGeneration = this.this$0.getControllerGeneration();
            boolean z = true;
            List<GrblReadGateway.Query> listListOf = CollectionsKt.listOf((Object[]) new GrblReadGateway.Query[]{GrblReadGateway.Query.SETTINGS, GrblReadGateway.Query.INFORMATION, GrblReadGateway.Query.MODAL});
            this.this$0.lines.clear();
            StringsKt.clear(this.this$0.pending);
            Object obj3 = this.this$0.writeLock;
            Function0<Boolean> function1 = this.$stillCurrent;
            GrblReadGateway grblReadGateway2 = this.this$0;
            synchronized (obj3) {
                if (!function1.invoke().booleanValue()) {
                    throw new IllegalStateException("连接已改变".toString());
                }
                for (GrblReadGateway.Query query : listListOf) {
                    Long l = (Long) grblReadGateway2.diagnosticSession.invoke();
                    if (l != null) {
                        long jLongValue = l.longValue();
                        synchronized (grblReadGateway2.diagnosticLock) {
                            Long l2 = (Long) grblReadGateway2.diagnosticSession.invoke();
                            if (l2 != null && l2.longValue() == jLongValue) {
                                Long l3 = grblReadGateway2.traceSession;
                                if (l3 == null || l3.longValue() != jLongValue) {
                                    grblReadGateway2.traceSession = Boxing.boxLong(jLongValue);
                                    grblReadGateway2.recentCommunication.clear();
                                    grblReadGateway2.lastMotionSent = "未发送";
                                    grblReadGateway2.tracedStatus = null;
                                }
                                if (grblReadGateway2.recentCommunication.size() == 64) {
                                    grblReadGateway2.recentCommunication.removeFirst();
                                }
                                grblReadGateway2.recentCommunication.addLast((System.nanoTime() / AnimationKt.MillisToNanos) + "ms " + ((Object) ("查询 " + query.name() + "（连续预检）")));
                                Unit unit2 = Unit.INSTANCE;
                            }
                        }
                    }
                    grblReadGateway2.writeSerial(query.bytes(), 1000);
                }
                Unit unit3 = Unit.INSTANCE;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            long jNanoTime = System.nanoTime() + (this.$timeoutMs * AnimationKt.MillisToNanos);
            byte[] bArr = new byte[2048];
            ControllerReplyException controllerReplyException = null;
            while (arrayList.size() < listListOf.size()) {
                JobKt.ensureActive(coroutineScope.getCoroutineContext());
                if (this.$stillCurrent.invoke().booleanValue()) {
                    while (!this.this$0.lines.isEmpty() && arrayList.size() < listListOf.size()) {
                        String str = (String) this.this$0.lines.removeFirst();
                        if (Intrinsics.areEqual(str, "ok") || StringsKt.startsWith(str, "error:", z)) {
                            if (!Intrinsics.areEqual(str, "ok") && controllerReplyException == null) {
                                String str2 = new String(((GrblReadGateway.Query) listListOf.get(arrayList.size())).bytes(), Charsets.US_ASCII);
                                GrblReadGateway grblReadGateway3 = this.this$0;
                                controllerReplyException = new ControllerReplyException(str, str2, grblReadGateway3.parseStatus(grblReadGateway3.latestRawStatus));
                            }
                            arrayList.add(CollectionsKt.toList(arrayList2));
                            arrayList2.clear();
                        } else {
                            if (StringsKt.startsWith(str, "ALARM:", z) || StringsKt.startsWith(str, "Grbl", z)) {
                                throw new IOException("预检期间主板状态改变：" + str);
                            }
                            if (this.this$0.parseStatus(str) != null) {
                                Function1<GrblStatus, Unit> onStatus = this.this$0.getOnStatus();
                                if (onStatus != null) {
                                    GrblStatus status = this.this$0.parseStatus(str);
                                    Intrinsics.checkNotNull(status);
                                    onStatus.invoke(status);
                                }
                            } else if (StringsKt.startsWith$default(str, "[", false, 2, (Object) null) || StringsKt.startsWith$default(str, "$", false, 2, (Object) null)) {
                                arrayList2.add(StringsKt.take(str, 256));
                            }
                        }
                        if (arrayList2.size() > 128) {
                            throw new IllegalStateException("控制器配置回复超出限制".toString());
                        }
                        z = true;
                    }
                    if (arrayList.size() == listListOf.size()) {
                        break;
                    }
                    if (System.nanoTime() >= jNanoTime) {
                        throw new IOException("等待书写配置超时，请检查连接");
                    }
                    GrblReadGateway grblReadGateway4 = this.this$0;
                    grblReadGateway4.appendBytes(bArr, grblReadGateway4.readSerial(bArr, 100));
                    z = true;
                } else {
                    throw new IllegalStateException("连接或任务已改变".toString());
                }
            }
            if (controllerReplyException != null) {
                throw new IOException(controllerReplyException.getMessage(), controllerReplyException);
            }
            if (this.this$0.getControllerGeneration() != controllerGeneration) {
                throw new IllegalStateException("主板已重启，请重新连接后操作".toString());
            }
            GrblMotionModal grblMotionModal = GrblMotionModal.INSTANCE.parse((List) arrayList.get(2));
            this.this$0.settingsSnapshot = (List) arrayList.get(0);
            this.this$0.modalSnapshot = grblMotionModal;
            return new GrblReadGateway.MotionConfiguration((List) arrayList.get(0), (List) arrayList.get(1), grblMotionModal);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
