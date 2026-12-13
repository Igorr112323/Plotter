package com.example.xie.workbench;

import androidx.compose.runtime.SnapshotStateKt;
import com.example.xie.workbench.machine.MachineConnectionState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: WorkbenchState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchState$observeMachineSettings$2", m455f = "WorkbenchState.kt", m456i = {}, m457l = {203}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class WorkbenchState$observeMachineSettings$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ WorkbenchState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkbenchState$observeMachineSettings$2(WorkbenchState workbenchState, Continuation<? super WorkbenchState$observeMachineSettings$2> continuation) {
        super(2, continuation);
        this.this$0 = workbenchState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkbenchState$observeMachineSettings$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkbenchState$observeMachineSettings$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final WorkbenchState workbenchState = this.this$0;
            Flow snapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.example.xie.workbench.WorkbenchState$observeMachineSettings$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WorkbenchState$observeMachineSettings$2.invokeSuspend$lambda$0(WorkbenchState.this);
                }
            });
            final WorkbenchState workbenchState2 = this.this$0;
            this.label = 1;
            if (snapshotFlow.collect(new FlowCollector() { // from class: com.example.xie.workbench.WorkbenchState$observeMachineSettings$2.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Triple<Boolean, Boolean, String>) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(Triple<Boolean, Boolean, String> triple, Continuation<? super Unit> continuation) {
                    boolean booleanValue = triple.component1().booleanValue();
                    boolean booleanValue2 = triple.component2().booleanValue();
                    String component3 = triple.component3();
                    MachineConnectionState machine = WorkbenchState.this.getMachine();
                    if (machine != null) {
                        machine.configureAutomaticConnection$app(booleanValue && booleanValue2, component3);
                    }
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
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

    static final Triple invokeSuspend$lambda$0(WorkbenchState workbenchState) {
        return new Triple(Boolean.valueOf(!workbenchState.getHasLocalStore() || workbenchState.getStorageReady()), Boolean.valueOf(Intrinsics.areEqual((Object) workbenchState.getToggles().get("autoConnect"), (Object) true)), workbenchState.getValues().get("lastConnectedDevice"));
    }
}
