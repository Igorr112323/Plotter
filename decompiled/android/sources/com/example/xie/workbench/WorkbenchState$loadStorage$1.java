package com.example.xie.workbench;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.lifecycle.ViewModelKt;
import com.example.xie.workbench.storage.StoreLoad;
import com.example.xie.workbench.storage.WorkbenchSnapshot;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: WorkbenchState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchState$loadStorage$1", m455f = "WorkbenchState.kt", m456i = {}, m457l = {631}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class WorkbenchState$loadStorage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Deferred<Result<StoreLoad>> $pending;
    int label;
    final /* synthetic */ WorkbenchState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkbenchState$loadStorage$1(Deferred<Result<StoreLoad>> deferred, WorkbenchState workbenchState, Continuation<? super WorkbenchState$loadStorage$1> continuation) {
        super(2, continuation);
        this.$pending = deferred;
        this.this$0 = workbenchState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkbenchState$loadStorage$1(this.$pending, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkbenchState$loadStorage$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Job job;
        Job launch$default;
        WorkbenchSnapshot safeAfterRestart;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$pending.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Object value = ((Result) obj).getValue();
        if (Result.m8702isFailureimpl(value)) {
            this.this$0.loadFailed = true;
            WorkbenchState workbenchState = this.this$0;
            Throwable m8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(value);
            if (m8699exceptionOrNullimpl == null || (str = m8699exceptionOrNullimpl.getMessage()) == null) {
                str = "本地数据无法读取；原文件未改动";
            }
            workbenchState.setStorageError(str);
            this.this$0.setStorageBusy(false);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(value);
        StoreLoad storeLoad = (StoreLoad) value;
        WorkbenchSnapshot snapshot = storeLoad.getSnapshot();
        if (snapshot != null && (safeAfterRestart = snapshot.safeAfterRestart()) != null) {
            this.this$0.restoreSnapshot(safeAfterRestart);
        }
        this.this$0.setDemoConnected(false);
        this.this$0.loadFailed = false;
        this.this$0.setStorageError(null);
        this.this$0.setStorageWarning(storeLoad.getWarning());
        this.this$0.setStorageReady(true);
        WorkbenchState.persistChanges$default(this.this$0, null, null, 3, null);
        job = this.this$0.observer;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        WorkbenchState workbenchState2 = this.this$0;
        launch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(workbenchState2), null, null, new C12292(this.this$0, null), 3, null);
        workbenchState2.observer = launch$default;
        return Unit.INSTANCE;
    }

    /* compiled from: WorkbenchState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchState$loadStorage$1$2", m455f = "WorkbenchState.kt", m456i = {}, m457l = {649}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.WorkbenchState$loadStorage$1$2 */
    static final class C12292 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ WorkbenchState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12292(WorkbenchState workbenchState, Continuation<? super C12292> continuation) {
            super(2, continuation);
            this.this$0 = workbenchState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12292(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12292) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final WorkbenchState workbenchState = this.this$0;
                Flow snapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.example.xie.workbench.WorkbenchState$loadStorage$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        WorkbenchSnapshot snapshot;
                        snapshot = WorkbenchState.this.snapshot();
                        return snapshot;
                    }
                });
                final WorkbenchState workbenchState2 = this.this$0;
                this.label = 1;
                if (snapshotFlow.collect(new FlowCollector() { // from class: com.example.xie.workbench.WorkbenchState.loadStorage.1.2.2
                    public final Object emit(WorkbenchSnapshot workbenchSnapshot, Continuation<? super Unit> continuation) {
                        WorkbenchState.persistChanges$default(WorkbenchState.this, null, null, 3, null);
                        return Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((WorkbenchSnapshot) obj2, (Continuation<? super Unit>) continuation);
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
    }
}
