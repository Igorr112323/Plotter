package com.example.xie.workbench.fonts;

import com.example.xie.workbench.fonts.FontWorkspace;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$removeGenerationResults$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {1042}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class FontWorkspace$removeGenerationResults$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ List<FontWorkspace.GeneratedStyle> $next;
    final /* synthetic */ List<FontWorkspace.GeneratedStyle> $removed;
    final /* synthetic */ Set<String> $selected;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$removeGenerationResults$1(FontWorkspace fontWorkspace, List<FontWorkspace.GeneratedStyle> list, List<FontWorkspace.GeneratedStyle> list2, Set<String> set, Continuation<? super FontWorkspace$removeGenerationResults$1> continuation) {
        super(1, continuation);
        this.this$0 = fontWorkspace;
        this.$next = list;
        this.$removed = list2;
        this.$selected = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new FontWorkspace$removeGenerationResults$1(this.this$0, this.$next, this.$removed, this.$selected, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((FontWorkspace$removeGenerationResults$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$removeGenerationResults$1$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.fonts.FontWorkspace$removeGenerationResults$1$1 */
    static final class C13241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<FontWorkspace.GeneratedStyle> $next;
        final /* synthetic */ List<FontWorkspace.GeneratedStyle> $removed;
        int label;
        final /* synthetic */ FontWorkspace this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13241(FontWorkspace fontWorkspace, List<FontWorkspace.GeneratedStyle> list, List<FontWorkspace.GeneratedStyle> list2, Continuation<? super C13241> continuation) {
            super(2, continuation);
            this.this$0 = fontWorkspace;
            this.$next = list;
            this.$removed = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13241(this.this$0, this.$next, this.$removed, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AiGenerationHistory aiGenerationHistory;
            AiGenerationHistory aiGenerationHistory2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            aiGenerationHistory = this.this$0.resultStore;
            aiGenerationHistory.save(this.$next);
            aiGenerationHistory2 = this.this$0.resultStore;
            aiGenerationHistory2.removeFiles(this.$removed);
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (BuildersKt.withContext(Dispatchers.getIO(), new C13241(this.this$0, this.$next, this.$removed, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.closeStylePreview();
        this.this$0.setGeneratedStyles(this.$next);
        FontWorkspace fontWorkspace = this.this$0;
        IntRange indices = CollectionsKt.getIndices(this.$next);
        Set<String> set = this.$selected;
        List<FontWorkspace.GeneratedStyle> list = this.$next;
        ArrayList arrayList = new ArrayList();
        for (Integer num : indices) {
            if (set.contains(list.get(num.intValue()).getId())) {
                arrayList.add(num);
            }
        }
        fontWorkspace.setSelectedStyles(CollectionsKt.toSet(arrayList));
        if (this.this$0.getVisibleGenerationResults$app().isEmpty()) {
            this.this$0.setResultsView(null);
        }
        this.this$0.setStatus("已删除生成记录");
        return Unit.INSTANCE;
    }
}
