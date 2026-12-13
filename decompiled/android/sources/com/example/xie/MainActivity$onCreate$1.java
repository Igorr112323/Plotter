package com.example.xie;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.core.content.ContextCompat;
import com.example.xie.MainActivity$onCreate$1;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.machine.BluetoothConnectionService;
import com.example.xie.workbench.machine.DeviceTransport;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.UsbPortInfo;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: MainActivity.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.MainActivity$onCreate$1", m455f = "MainActivity.kt", m456i = {0}, m457l = {86}, m458m = "invokeSuspend", m459n = {"$this$launch"}, m460s = {"L$0"})
/* loaded from: classes2.dex */
final class MainActivity$onCreate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WorkbenchState $state;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivity$onCreate$1(WorkbenchState workbenchState, MainActivity mainActivity, Continuation<? super MainActivity$onCreate$1> continuation) {
        super(2, continuation);
        this.$state = workbenchState;
        this.this$0 = mainActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MainActivity$onCreate$1 mainActivity$onCreate$1 = new MainActivity$onCreate$1(this.$state, this.this$0, continuation);
        mainActivity$onCreate$1.L$0 = obj;
        return mainActivity$onCreate$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivity$onCreate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final WorkbenchState workbenchState = this.$state;
            final MainActivity mainActivity = this.this$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.label = 1;
            if (SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.example.xie.MainActivity$onCreate$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivity$onCreate$1.invokeSuspend$lambda$2(WorkbenchState.this, mainActivity);
                }
            }).collect(new C11282(coroutineScope, this.this$0, this.$state), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    static final String invokeSuspend$lambda$2(WorkbenchState workbenchState, MainActivity mainActivity) {
        String connectionIdentity$app;
        MachineConnectionState machine = workbenchState.getMachine();
        if (machine != null && (connectionIdentity$app = machine.getConnectionIdentity$app()) != null && machine.isForeground$app()) {
            UsbPortInfo selected = machine.getSelected();
            if ((selected != null ? selected.getTransport() : null) == DeviceTransport.BLUETOOTH && !mainActivity.getWorkbenchSession$app().getBluetoothServiceActive()) {
                return connectionIdentity$app;
            }
        }
        return null;
    }

    /* compiled from: MainActivity.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    /* renamed from: com.example.xie.MainActivity$onCreate$1$2 */
    static final class C11282<T> implements FlowCollector {
        final /* synthetic */ CoroutineScope $$this$launch;
        final /* synthetic */ WorkbenchState $state;
        final /* synthetic */ MainActivity this$0;

        C11282(CoroutineScope coroutineScope, MainActivity mainActivity, WorkbenchState workbenchState) {
            this.$$this$launch = coroutineScope;
            this.this$0 = mainActivity;
            this.$state = workbenchState;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((String) obj, (Continuation<? super Unit>) continuation);
        }

        public final Object emit(String str, Continuation<? super Unit> continuation) {
            Object m8696constructorimpl;
            if (str != null) {
                MainActivity mainActivity = this.this$0;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ContextCompat.startForegroundService(mainActivity, BluetoothConnectionService.INSTANCE.startIntent$app(mainActivity, mainActivity.getWorkbenchSession$app().getId(), str));
                    m8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                }
                WorkbenchState workbenchState = this.$state;
                final Throwable m8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(m8696constructorimpl);
                if (m8699exceptionOrNullimpl != null) {
                    workbenchState.getSessionLog().recordDiagnostic$app("设备异常", new Function0() { // from class: com.example.xie.MainActivity$onCreate$1$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivity$onCreate$1.C11282.emit$lambda$2$lambda$1(m8699exceptionOrNullimpl);
                        }
                    });
                }
            }
            return Unit.INSTANCE;
        }

        static final String emit$lambda$2$lambda$1(Throwable th) {
            return "无法保持后台蓝牙：" + th.getMessage();
        }
    }
}
