package com.example.xie.workbench;

import androidx.compose.runtime.SnapshotStateKt;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.WorkbenchState$initializeFondant$1;
import com.example.xie.workbench.fondant.FondantEngine;
import com.example.xie.workbench.fondant.FondantRecognition;
import com.example.xie.workbench.fondant.FondantWorkspace;
import com.example.xie.workbench.fondant.ThresholdMethod;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import org.opencv.imgcodecs.Imgcodecs;

/* compiled from: WorkbenchState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchState$initializeFondant$1", m455f = "WorkbenchState.kt", m456i = {0, 0}, m457l = {274}, m458m = "invokeSuspend", m459n = {"$this$launch", "completedRevision"}, m460s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
final class WorkbenchState$initializeFondant$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FondantEngine $engine;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ WorkbenchState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkbenchState$initializeFondant$1(WorkbenchState workbenchState, FondantEngine fondantEngine, Continuation<? super WorkbenchState$initializeFondant$1> continuation) {
        super(2, continuation);
        this.this$0 = workbenchState;
        this.$engine = fondantEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WorkbenchState$initializeFondant$1 workbenchState$initializeFondant$1 = new WorkbenchState$initializeFondant$1(this.this$0, this.$engine, continuation);
        workbenchState$initializeFondant$1.L$0 = obj;
        return workbenchState$initializeFondant$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkbenchState$initializeFondant$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = -1;
            final WorkbenchState workbenchState = this.this$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(intRef);
            this.label = 1;
            if (FlowKt.collectLatest(SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.example.xie.workbench.WorkbenchState$initializeFondant$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WorkbenchState$initializeFondant$1.invokeSuspend$lambda$0(WorkbenchState.this);
                }
            }), new C12272(intRef, this.this$0, coroutineScope, this.$engine, null), this) == coroutine_suspended) {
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

    /* compiled from: WorkbenchState.kt */
    @Metadata(m443d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\n"}, m444d2 = {"<anonymous>", "", "entry", "Lkotlin/Pair;", "Lcom/example/xie/workbench/EditorDraft;", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchState$initializeFondant$1$2", m455f = "WorkbenchState.kt", m456i = {0, 0}, m457l = {Imgcodecs.IMWRITE_TIFF_ROWSPERSTRIP}, m458m = "invokeSuspend", m459n = {"entry", "input"}, m460s = {"L$0", "L$1"})
    /* renamed from: com.example.xie.workbench.WorkbenchState$initializeFondant$1$2 */
    static final class C12272 extends SuspendLambda implements Function2<Pair<? extends EditorDraft, ? extends Integer>, Continuation<? super Unit>, Object> {
        final /* synthetic */ CoroutineScope $$this$launch;
        final /* synthetic */ Ref.IntRef $completedRevision;
        final /* synthetic */ FondantEngine $engine;
        /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ WorkbenchState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12272(Ref.IntRef intRef, WorkbenchState workbenchState, CoroutineScope coroutineScope, FondantEngine fondantEngine, Continuation<? super C12272> continuation) {
            super(2, continuation);
            this.$completedRevision = intRef;
            this.this$0 = workbenchState;
            this.$$this$launch = coroutineScope;
            this.$engine = fondantEngine;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12272 c12272 = new C12272(this.$completedRevision, this.this$0, this.$$this$launch, this.$engine, continuation);
            c12272.L$0 = obj;
            return c12272;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends EditorDraft, ? extends Integer> pair, Continuation<? super Unit> continuation) {
            return invoke2((Pair<EditorDraft, Integer>) pair, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<EditorDraft, Integer> pair, Continuation<? super Unit> continuation) {
            return ((C12272) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            EditorDraft editorDraft;
            Object withContext;
            EditorDraft editorDraft2;
            EditorDraft copy;
            Pair pair = (Pair) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (pair == null || (editorDraft = (EditorDraft) pair.getFirst()) == null) {
                    return Unit.INSTANCE;
                }
                if (this.$completedRevision.element == ((Number) pair.getSecond()).intValue()) {
                    WorkbenchState.FondantResult fondantResult = this.this$0.getFondantResult();
                    if (Intrinsics.areEqual(fondantResult != null ? fondantResult.getInput() : null, editorDraft)) {
                        return Unit.INSTANCE;
                    }
                }
                this.this$0.setFondantResult(null);
                this.L$0 = pair;
                this.L$1 = editorDraft;
                this.label = 1;
                withContext = BuildersKt.withContext(Dispatchers.getDefault(), new WorkbenchState$initializeFondant$1$2$outcome$1(this.$engine, editorDraft, null), this);
                if (withContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                editorDraft2 = editorDraft;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                editorDraft2 = (EditorDraft) this.L$1;
                ResultKt.throwOnFailure(obj);
                withContext = obj;
            }
            Object value = ((Result) withContext).getValue();
            CoroutineScopeKt.ensureActive(this.$$this$launch);
            FondantRecognition fondantRecognition = (FondantRecognition) (Result.m8702isFailureimpl(value) ? null : value);
            if (fondantRecognition != null && !editorDraft2.getFondant().getEmpty()) {
                EditorDraft editorDraft3 = (EditorDraft) MapsKt.getValue(this.this$0.getDrafts(), CreationMode.FONDANT);
                FondantWorkspace fondant = editorDraft3.getFondant();
                boolean z = (fondant.getSelected() == null || Intrinsics.areEqual(fondant.getSelectionHash(), fondantRecognition.getGeometryHash())) ? false : true;
                copy = editorDraft3.copy((r29 & 1) != 0 ? editorDraft3.mode : null, (r29 & 2) != 0 ? editorDraft3.text : null, (r29 & 4) != 0 ? editorDraft3.parameters : null, (r29 & 8) != 0 ? editorDraft3.page : 0, (r29 & 16) != 0 ? editorDraft3.asset : null, (r29 & 32) != 0 ? editorDraft3.fontChoices : null, (r29 & 64) != 0 ? editorDraft3.saved : false, (r29 & 128) != 0 ? editorDraft3.desktopExtensions : null, (r29 & 256) != 0 ? editorDraft3.writingEffects : null, (r29 & 512) != 0 ? editorDraft3.baselineOverrides : null, (r29 & 1024) != 0 ? editorDraft3.fondant : FondantWorkspace.copy$default(fondant, null, null, false, 0, 0, false, null, null, 0.0f, 0.0f, false, editorDraft2.getFondant().getEstimate() ? ThresholdMethod.MANUAL : fondant.getMethod(), fondantRecognition.getEffectiveThreshold(), 0, 0.0f, 0.0f, 0.0f, false, false, z ? CollectionsKt.emptyList() : fondant.getSelected(), z ? fondantRecognition.getGeometryHash() : fondant.getSelectionHash(), z ? 0.0f : fondant.getOriginX(), z ? 0.0f : fondant.getOriginY(), false, 0.0f, 25421823, null), (r29 & 2048) != 0 ? editorDraft3.grid : null, (r29 & 4096) != 0 ? editorDraft3.note : null, (r29 & 8192) != 0 ? editorDraft3.lesson : null);
                if (!Intrinsics.areEqual(copy, editorDraft3)) {
                    this.this$0.getDrafts().put(CreationMode.FONDANT, copy);
                    WorkbenchState.persistChanges$default(this.this$0, null, null, 3, null);
                }
                editorDraft2 = this.this$0.fondantInput(copy);
            }
            this.$completedRevision.element = ((Number) pair.getSecond()).intValue();
            WorkbenchState workbenchState = this.this$0;
            Throwable m8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(value);
            workbenchState.setFondantResult(new WorkbenchState.FondantResult(editorDraft2, fondantRecognition, m8699exceptionOrNullimpl != null ? m8699exceptionOrNullimpl.getMessage() : null));
            if (Result.m8702isFailureimpl(value)) {
                this.this$0.getSessionLog().recordDiagnostic$app("翻糖识别", new Function0() { // from class: com.example.xie.workbench.WorkbenchState$initializeFondant$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkbenchState$initializeFondant$1.C12272.invokeSuspend$lambda$0();
                    }
                });
            }
            return Unit.INSTANCE;
        }

        static final String invokeSuspend$lambda$0() {
            return "识别失败";
        }
    }

    static final Pair invokeSuspend$lambda$0(WorkbenchState workbenchState) {
        EditorDraft fondantInput;
        int fondantRevision;
        if (workbenchState.getHasLocalStore() && !workbenchState.getStorageReady()) {
            return null;
        }
        fondantInput = workbenchState.fondantInput((EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), CreationMode.FONDANT));
        fondantRevision = workbenchState.getFondantRevision();
        return TuplesKt.m451to(fondantInput, Integer.valueOf(fondantRevision));
    }
}
