package com.example.xie.workbench.fonts;

import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: PaperTemplatePrintAdapter.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.PaperTemplatePrintAdapter$onWrite$1", m455f = "PaperTemplatePrintAdapter.kt", m456i = {}, m457l = {31}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class PaperTemplatePrintAdapter$onWrite$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PrintDocumentAdapter.WriteResultCallback $callback;
    final /* synthetic */ ParcelFileDescriptor $destination;
    final /* synthetic */ PrintAttributes $layout;
    final /* synthetic */ PageRange[] $pages;
    final /* synthetic */ CancellationSignal $signal;
    int label;
    final /* synthetic */ PaperTemplatePrintAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaperTemplatePrintAdapter$onWrite$1(PrintDocumentAdapter.WriteResultCallback writeResultCallback, CancellationSignal cancellationSignal, PaperTemplatePrintAdapter paperTemplatePrintAdapter, PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, PrintAttributes printAttributes, Continuation<? super PaperTemplatePrintAdapter$onWrite$1> continuation) {
        super(2, continuation);
        this.$callback = writeResultCallback;
        this.$signal = cancellationSignal;
        this.this$0 = paperTemplatePrintAdapter;
        this.$pages = pageRangeArr;
        this.$destination = parcelFileDescriptor;
        this.$layout = printAttributes;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaperTemplatePrintAdapter$onWrite$1(this.$callback, this.$signal, this.this$0, this.$pages, this.$destination, this.$layout, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaperTemplatePrintAdapter$onWrite$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new PaperTemplatePrintAdapter$onWrite$1$selected$1(this.this$0, this.$pages, this.$destination, this.$signal, this.$layout, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            PrintDocumentAdapter.WriteResultCallback writeResultCallback = this.$callback;
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                arrayList.add(new PageRange(intValue, intValue));
            }
            writeResultCallback.onWriteFinished((PageRange[]) arrayList.toArray(new PageRange[0]));
        } catch (Exception e) {
            if ((e instanceof CancellationException) || this.$signal.isCanceled()) {
                this.$callback.onWriteCancelled();
            } else {
                this.$callback.onWriteFailed(e.getMessage());
            }
        }
        return Unit.INSTANCE;
    }
}
