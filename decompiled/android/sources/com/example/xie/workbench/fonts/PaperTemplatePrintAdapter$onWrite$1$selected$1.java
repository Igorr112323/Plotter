package com.example.xie.workbench.fonts;

import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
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

/* JADX INFO: compiled from: PaperTemplatePrintAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.PaperTemplatePrintAdapter$onWrite$1$selected$1", m455f = "PaperTemplatePrintAdapter.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class PaperTemplatePrintAdapter$onWrite$1$selected$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Integer>>, Object> {
    final /* synthetic */ ParcelFileDescriptor $destination;
    final /* synthetic */ PrintAttributes $layout;
    final /* synthetic */ PageRange[] $pages;
    final /* synthetic */ CancellationSignal $signal;
    int label;
    final /* synthetic */ PaperTemplatePrintAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaperTemplatePrintAdapter$onWrite$1$selected$1(PaperTemplatePrintAdapter paperTemplatePrintAdapter, PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintAttributes printAttributes, Continuation<? super PaperTemplatePrintAdapter$onWrite$1$selected$1> continuation) {
        super(2, continuation);
        this.this$0 = paperTemplatePrintAdapter;
        this.$pages = pageRangeArr;
        this.$destination = parcelFileDescriptor;
        this.$signal = cancellationSignal;
        this.$layout = printAttributes;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaperTemplatePrintAdapter$onWrite$1$selected$1(this.this$0, this.$pages, this.$destination, this.$signal, this.$layout, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Integer>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<Integer>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Integer>> continuation) {
        return ((PaperTemplatePrintAdapter$onWrite$1$selected$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.writePages$app(this.$pages, this.$destination, this.$signal, this.$layout);
    }
}
