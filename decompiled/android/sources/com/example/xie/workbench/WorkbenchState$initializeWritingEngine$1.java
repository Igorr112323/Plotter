package com.example.xie.workbench;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import com.example.xie.workbench.writing.WritingEngine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.opencv.videoio.Videoio;

/* compiled from: WorkbenchState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchState$initializeWritingEngine$1", m455f = "WorkbenchState.kt", m456i = {0, 1, 1, 1}, m457l = {378, 382}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", "loaded", "engine"}, m460s = {"L$0", "L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
final class WorkbenchState$initializeWritingEngine$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<WritingEngine> $loadEngine;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ WorkbenchState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkbenchState$initializeWritingEngine$1(WorkbenchState workbenchState, Function0<WritingEngine> function0, Continuation<? super WorkbenchState$initializeWritingEngine$1> continuation) {
        super(2, continuation);
        this.this$0 = workbenchState;
        this.$loadEngine = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WorkbenchState$initializeWritingEngine$1 workbenchState$initializeWritingEngine$1 = new WorkbenchState$initializeWritingEngine$1(this.this$0, this.$loadEngine, continuation);
        workbenchState$initializeWritingEngine$1.L$0 = obj;
        return workbenchState$initializeWritingEngine$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkbenchState$initializeWritingEngine$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x008f, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.collectLatest(androidx.compose.runtime.SnapshotStateKt.snapshotFlow(new com.example.xie.workbench.C1224x41621138(r9)), new com.example.xie.workbench.WorkbenchState$initializeWritingEngine$1.C12282(r8.this$0, r3, r4, r5, null), r8) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0091, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        if (r9 == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            r3 = r0
            kotlinx.coroutines.CoroutineScope r3 = (kotlinx.coroutines.CoroutineScope) r3
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 0
            r7 = 2
            r4 = 1
            if (r1 == 0) goto L29
            if (r1 == r4) goto L25
            if (r1 != r7) goto L1d
            java.lang.Object r8 = r8.L$2
            com.example.xie.workbench.writing.WritingEngine r8 = (com.example.xie.workbench.writing.WritingEngine) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L92
        L1d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L25:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L49
        L29:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.CoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9
            com.example.xie.workbench.WorkbenchState$initializeWritingEngine$1$loaded$1 r1 = new com.example.xie.workbench.WorkbenchState$initializeWritingEngine$1$loaded$1
            kotlin.jvm.functions.Function0<com.example.xie.workbench.writing.WritingEngine> r5 = r8.$loadEngine
            r1.<init>(r5, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r5 = r8
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r8.L$0 = r3
            r8.label = r4
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r1, r5)
            if (r9 != r0) goto L49
            goto L91
        L49:
            kotlin.Result r9 = (kotlin.Result) r9
            java.lang.Object r5 = r9.getValue()
            boolean r9 = kotlin.Result.m8702isFailureimpl(r5)
            if (r9 == 0) goto L56
            goto L57
        L56:
            r2 = r5
        L57:
            r4 = r2
            com.example.xie.workbench.writing.WritingEngine r4 = (com.example.xie.workbench.writing.WritingEngine) r4
            com.example.xie.workbench.WorkbenchState r9 = r8.this$0
            com.example.xie.workbench.WorkbenchState.access$setEditorEngine$p(r9, r4)
            com.example.xie.workbench.WorkbenchState r9 = r8.this$0
            com.example.xie.workbench.WorkbenchState$initializeWritingEngine$1$$ExternalSyntheticLambda0 r1 = new com.example.xie.workbench.WorkbenchState$initializeWritingEngine$1$$ExternalSyntheticLambda0
            r1.<init>()
            kotlinx.coroutines.flow.Flow r9 = androidx.compose.runtime.SnapshotStateKt.snapshotFlow(r1)
            com.example.xie.workbench.WorkbenchState$initializeWritingEngine$1$2 r1 = new com.example.xie.workbench.WorkbenchState$initializeWritingEngine$1$2
            com.example.xie.workbench.WorkbenchState r2 = r8.this$0
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r2 = r8
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
            r8.L$0 = r3
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r8.L$1 = r3
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r8.L$2 = r3
            r8.label = r7
            java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.collectLatest(r9, r1, r2)
            if (r8 != r0) goto L92
        L91:
            return r0
        L92:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.WorkbenchState$initializeWritingEngine$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: WorkbenchState.kt */
    @Metadata(m443d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0003H\n"}, m444d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", "", "", "Lcom/example/xie/workbench/CreationMode;", "Lcom/example/xie/workbench/EditorDraft;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchState$initializeWritingEngine$1$2", m455f = "WorkbenchState.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, m457l = {385, Videoio.CAP_PROP_XI_TRG_SOURCE}, m458m = "invokeSuspend", m459n = {"<destruct>", "inputs", "mode", "draft", "<destruct>", "inputs", "mode", "draft", "trialDraft"}, m460s = {"L$0", "L$1", "L$3", "L$4", "L$0", "L$1", "L$3", "L$4", "L$5"})
    /* renamed from: com.example.xie.workbench.WorkbenchState$initializeWritingEngine$1$2 */
    static final class C12282 extends SuspendLambda implements Function2<Pair<? extends Integer, ? extends Map<CreationMode, ? extends EditorDraft>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ CoroutineScope $$this$launch;
        final /* synthetic */ WritingEngine $engine;
        final /* synthetic */ Object $loaded;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        final /* synthetic */ WorkbenchState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12282(WorkbenchState workbenchState, CoroutineScope coroutineScope, WritingEngine writingEngine, Object obj, Continuation<? super C12282> continuation) {
            super(2, continuation);
            this.this$0 = workbenchState;
            this.$$this$launch = coroutineScope;
            this.$engine = writingEngine;
            this.$loaded = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12282 c12282 = new C12282(this.this$0, this.$$this$launch, this.$engine, this.$loaded, continuation);
            c12282.L$0 = obj;
            return c12282;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends Integer, ? extends Map<CreationMode, ? extends EditorDraft>> pair, Continuation<? super Unit> continuation) {
            return invoke2((Pair<Integer, ? extends Map<CreationMode, EditorDraft>>) pair, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<Integer, ? extends Map<CreationMode, EditorDraft>> pair, Continuation<? super Unit> continuation) {
            return ((C12282) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x00c4, code lost:
        
            if (r10 == r2) goto L60;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x0200, code lost:
        
            return r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x01fe, code lost:
        
            if (r3 == r2) goto L60;
         */
        /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x01c0  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x01cc  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x01c5  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0246  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x01ca -> B:19:0x0064). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01fe -> B:6:0x0201). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r31) {
            /*
                Method dump skipped, instructions count: 585
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.WorkbenchState$initializeWritingEngine$1.C12282.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final Pair invokeSuspend$lambda$2(WorkbenchState workbenchState) {
        Map map;
        EditorDraft pathInput;
        Integer valueOf = Integer.valueOf(workbenchState.getFontCatalogVersion());
        if (!workbenchState.getHasLocalStore() || workbenchState.getStorageReady()) {
            SnapshotStateMap<CreationMode, EditorDraft> drafts = workbenchState.getDrafts();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<CreationMode, EditorDraft> entry : drafts.entrySet()) {
                if (entry.getKey() != CreationMode.FONDANT) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap2.size()));
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                Object key = entry2.getKey();
                pathInput = workbenchState.pathInput((EditorDraft) entry2.getValue());
                linkedHashMap3.put(key, pathInput);
            }
            map = linkedHashMap3;
        } else {
            map = MapsKt.emptyMap();
        }
        return TuplesKt.m451to(valueOf, map);
    }
}
