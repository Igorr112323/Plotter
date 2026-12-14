package com.example.xie.workbench.fondant;

import com.example.xie.workbench.writing.PenStroke;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FondantPreview.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fondant.FondantPreviewKt$FondantPreview$2$2$1$1$4$connected$1", m455f = "FondantPreview.kt", m456i = {}, m457l = {107}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class FondantPreviewKt$FondantPreview$2$2$1$1$4$connected$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Integer>>, Object> {
    final /* synthetic */ List<PenStroke> $all;
    final /* synthetic */ List<Integer> $hits;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FondantPreviewKt$FondantPreview$2$2$1$1$4$connected$1(List<PenStroke> list, List<Integer> list2, Continuation<? super FondantPreviewKt$FondantPreview$2$2$1$1$4$connected$1> continuation) {
        super(2, continuation);
        this.$all = list;
        this.$hits = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FondantPreviewKt$FondantPreview$2$2$1$1$4$connected$1(this.$all, this.$hits, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Integer>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<Integer>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Integer>> continuation) {
        return ((FondantPreviewKt$FondantPreview$2$2$1$1$4$connected$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        this.label = 1;
        Object objConnected = FondantSelection.INSTANCE.connected(this.$all, this.$hits, this);
        return objConnected == coroutine_suspended ? coroutine_suspended : objConnected;
    }
}
