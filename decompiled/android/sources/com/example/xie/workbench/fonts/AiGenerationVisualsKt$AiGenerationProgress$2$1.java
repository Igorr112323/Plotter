package com.example.xie.workbench.fonts;

import androidx.compose.runtime.MutableState;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AiGenerationVisuals.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.AiGenerationVisualsKt$AiGenerationProgress$2$1", m455f = "AiGenerationVisuals.kt", m456i = {}, m457l = {71}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class AiGenerationVisualsKt$AiGenerationProgress$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $animationsEnabled$delegate;
    final /* synthetic */ boolean $cancelling;
    final /* synthetic */ Lifecycle $lifecycle;
    final /* synthetic */ AiGenerationVisualState $visual;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AiGenerationVisualsKt$AiGenerationProgress$2$1(boolean z, Lifecycle lifecycle, MutableState<Boolean> mutableState, AiGenerationVisualState aiGenerationVisualState, Continuation<? super AiGenerationVisualsKt$AiGenerationProgress$2$1> continuation) {
        super(2, continuation);
        this.$cancelling = z;
        this.$lifecycle = lifecycle;
        this.$animationsEnabled$delegate = mutableState;
        this.$visual = aiGenerationVisualState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiGenerationVisualsKt$AiGenerationProgress$2$1(this.$cancelling, this.$lifecycle, this.$animationsEnabled$delegate, this.$visual, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AiGenerationVisualsKt$AiGenerationProgress$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: AiGenerationVisuals.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.AiGenerationVisualsKt$AiGenerationProgress$2$1$1", m455f = "AiGenerationVisuals.kt", m456i = {0, 1, 1}, m457l = {72, 74}, m458m = "invokeSuspend", m459n = {"$this$repeatOnLifecycle", "$this$repeatOnLifecycle", "previous"}, m460s = {"L$0", "L$0", "J$0"})
    /* renamed from: com.example.xie.workbench.fonts.AiGenerationVisualsKt$AiGenerationProgress$2$1$1 */
    static final class C12541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AiGenerationVisualState $visual;
        long J$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12541(AiGenerationVisualState aiGenerationVisualState, Continuation<? super C12541> continuation) {
            super(2, continuation);
            this.$visual = aiGenerationVisualState;
        }

        static final long invokeSuspend$lambda$0(long j) {
            return j;
        }

        static final long invokeSuspend$lambda$1(long j) {
            return j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12541 c12541 = new C12541(this.$visual, continuation);
            c12541.L$0 = obj;
            return c12541;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12541) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0058, code lost:
        
            if (r9 == r1) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x005a, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0037, code lost:
        
            if (r9 == r1) goto L18;
         */
        /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0046  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0058 -> B:6:0x005b). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = r8.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r8.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L24
                if (r2 == r4) goto L20
                if (r2 != r3) goto L18
                long r4 = r8.J$0
                kotlin.ResultKt.throwOnFailure(r9)
                goto L5b
            L18:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L20:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L3a
            L24:
                kotlin.ResultKt.throwOnFailure(r9)
                com.example.xie.workbench.fonts.AiGenerationVisualsKt$AiGenerationProgress$2$1$1$$ExternalSyntheticLambda0 r9 = new com.example.xie.workbench.fonts.AiGenerationVisualsKt$AiGenerationProgress$2$1$1$$ExternalSyntheticLambda0
                r9.<init>()
                r2 = r8
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                r8.L$0 = r0
                r8.label = r4
                java.lang.Object r9 = androidx.compose.animation.core.InfiniteAnimationPolicyKt.withInfiniteAnimationFrameNanos(r9, r2)
                if (r9 != r1) goto L3a
                goto L5a
            L3a:
                java.lang.Number r9 = (java.lang.Number) r9
                long r4 = r9.longValue()
            L40:
                boolean r9 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
                if (r9 == 0) goto L6a
                com.example.xie.workbench.fonts.AiGenerationVisualsKt$AiGenerationProgress$2$1$1$$ExternalSyntheticLambda1 r9 = new com.example.xie.workbench.fonts.AiGenerationVisualsKt$AiGenerationProgress$2$1$1$$ExternalSyntheticLambda1
                r9.<init>()
                r2 = r8
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                r8.L$0 = r0
                r8.J$0 = r4
                r8.label = r3
                java.lang.Object r9 = androidx.compose.animation.core.InfiniteAnimationPolicyKt.withInfiniteAnimationFrameNanos(r9, r2)
                if (r9 != r1) goto L5b
            L5a:
                return r1
            L5b:
                java.lang.Number r9 = (java.lang.Number) r9
                long r6 = r9.longValue()
                com.example.xie.workbench.fonts.AiGenerationVisualState r9 = r8.$visual
                long r4 = r6 - r4
                r9.advance(r4)
                r4 = r6
                goto L40
            L6a:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.AiGenerationVisualsKt$AiGenerationProgress$2$1.C12541.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean AiGenerationProgress$lambda$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AiGenerationProgress$lambda$1 = AiGenerationVisualsKt.AiGenerationProgress$lambda$1(this.$animationsEnabled$delegate);
            if (AiGenerationProgress$lambda$1 && !this.$cancelling) {
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(this.$lifecycle, Lifecycle.State.RESUMED, new C12541(this.$visual, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
