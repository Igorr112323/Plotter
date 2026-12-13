package com.example.xie.workbench.machine;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.SystemClock;
import androidx.compose.runtime.SnapshotStateKt;
import com.example.xie.WorkbenchSession;
import com.example.xie.workbench.localization.UiLanguage;
import com.example.xie.workbench.localization.UiRuntime;
import com.example.xie.workbench.machine.MotionController;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: WritingBackgroundService.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.WritingBackgroundService$startWritingService$3", m455f = "WritingBackgroundService.kt", m456i = {0, 0, 0}, m457l = {71}, m458m = "invokeSuspend", m459n = {"previousPhase", "lastUpdate", "previousLanguage"}, m460s = {"L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
final class WritingBackgroundService$startWritingService$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MotionController $motion;
    final /* synthetic */ WorkbenchSession $owner;
    final /* synthetic */ String $requestedJob;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ WritingBackgroundService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WritingBackgroundService$startWritingService$3(WorkbenchSession workbenchSession, WritingBackgroundService writingBackgroundService, MotionController motionController, String str, Continuation<? super WritingBackgroundService$startWritingService$3> continuation) {
        super(2, continuation);
        this.$owner = workbenchSession;
        this.this$0 = writingBackgroundService;
        this.$motion = motionController;
        this.$requestedJob = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WritingBackgroundService$startWritingService$3(this.$owner, this.this$0, this.$motion, this.$requestedJob, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WritingBackgroundService$startWritingService$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r12v6, types: [T, com.example.xie.workbench.localization.UiLanguage] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final Ref.LongRef longRef = new Ref.LongRef();
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = UiRuntime.INSTANCE.getLanguage();
                final MotionController motionController = this.$motion;
                final WritingBackgroundService writingBackgroundService = this.this$0;
                final String str = this.$requestedJob;
                Flow snapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.example.xie.workbench.machine.WritingBackgroundService$startWritingService$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WritingBackgroundService$startWritingService$3.invokeSuspend$lambda$0(MotionController.this, writingBackgroundService, str);
                    }
                });
                final WritingBackgroundService writingBackgroundService2 = this.this$0;
                final WorkbenchSession workbenchSession = this.$owner;
                final String str2 = this.$requestedJob;
                final MotionController motionController2 = this.$motion;
                this.L$0 = SpillingKt.nullOutSpilledVariable(objectRef);
                this.L$1 = SpillingKt.nullOutSpilledVariable(longRef);
                this.L$2 = SpillingKt.nullOutSpilledVariable(objectRef2);
                this.label = 1;
                Object collect = snapshotFlow.collect(new FlowCollector() { // from class: com.example.xie.workbench.machine.WritingBackgroundService$startWritingService$3.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Pair<? extends Triple<? extends MotionController.Phase, Integer, Boolean>, ? extends UiLanguage>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Pair<? extends Triple<? extends MotionController.Phase, Integer, Boolean>, ? extends UiLanguage> pair, Continuation<? super Unit> continuation) {
                        NotificationManager notifications;
                        NotificationManager notifications2;
                        Triple<? extends MotionController.Phase, Integer, Boolean> component1 = pair.component1();
                        T t = (T) ((UiLanguage) pair.component2());
                        T t2 = (T) ((MotionController.Phase) component1.component1());
                        if (!component1.component3().booleanValue()) {
                            WritingBackgroundService.this.finishWritingService(workbenchSession, str2, motionController2);
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (t2 != objectRef.element || t != objectRef2.element || elapsedRealtime - longRef.element >= 500) {
                                if (t != objectRef2.element) {
                                    notifications2 = WritingBackgroundService.this.getNotifications();
                                    notifications2.createNotificationChannel(new NotificationChannel(WritingBackgroundService.CHANNEL, UiRuntime.INSTANCE.text("书写任务"), 2));
                                }
                                notifications = WritingBackgroundService.this.getNotifications();
                                notifications.notify(WritingBackgroundService.NOTIFICATION_ID, WritingBackgroundService.notification$default(WritingBackgroundService.this, workbenchSession, str2, motionController2, false, 8, null));
                                objectRef.element = t2;
                                objectRef2.element = t;
                                longRef.element = elapsedRealtime;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, this);
                this = collect;
                if (collect == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this = this;
            }
        } catch (Exception e) {
            if (e instanceof CancellationException) {
                throw e;
            }
            this.$owner.getState().getSessionLog().recordDiagnostic$app("后台运行异常", new Function0() { // from class: com.example.xie.workbench.machine.WritingBackgroundService$startWritingService$3$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WritingBackgroundService$startWritingService$3.invokeSuspend$lambda$1(e);
                }
            });
            this.this$0.releaseResources();
            this.this$0.stopForeground(1);
            this.this$0.stopSelf();
        }
        return Unit.INSTANCE;
    }

    static final Pair invokeSuspend$lambda$0(MotionController motionController, WritingBackgroundService writingBackgroundService, String str) {
        int progress;
        MotionController.Phase phase = motionController.getPhase();
        progress = writingBackgroundService.progress(motionController);
        return TuplesKt.m451to(new Triple(phase, Integer.valueOf(progress), Boolean.valueOf(Intrinsics.areEqual(motionController.getActiveJobId$app(), str) && motionController.getBusy())), UiRuntime.INSTANCE.getLanguage());
    }

    static final String invokeSuspend$lambda$1(Exception exc) {
        String message = exc.getMessage();
        return message == null ? "后台服务异常" : message;
    }
}
