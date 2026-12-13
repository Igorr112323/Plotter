package com.example.xie.workbench.fonts;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.pdf.PdfDocument;
import android.graphics.pdf.PdfRenderer;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.print.pdf.PrintedPdfDocument;
import androidx.window.reflection.WindowExtensionsConstants;
import java.io.File;
import java.io.FileOutputStream;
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
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: PaperTemplatePrintAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J6\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J5\u0010\u0018\u001a\u00020\u000f2\u000e\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u001eH\u0016¢\u0006\u0002\u0010\u001fJ\b\u0010 \u001a\u00020\u000fH\u0016J=\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\u000e\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\tH\u0000¢\u0006\u0004\b%\u0010&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, m444d2 = {"Lcom/example/xie/workbench/fonts/PaperTemplatePrintAdapter;", "Landroid/print/PrintDocumentAdapter;", "context", "Landroid/content/Context;", "source", "Ljava/io/File;", "<init>", "(Landroid/content/Context;Ljava/io/File;)V", "attributes", "Landroid/print/PrintAttributes;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "writing", "Lkotlinx/coroutines/Job;", "onLayout", "", "old", "new", "signal", "Landroid/os/CancellationSignal;", "callback", "Landroid/print/PrintDocumentAdapter$LayoutResultCallback;", "extras", "Landroid/os/Bundle;", "onWrite", "pages", "", "Landroid/print/PageRange;", "destination", "Landroid/os/ParcelFileDescriptor;", "Landroid/print/PrintDocumentAdapter$WriteResultCallback;", "([Landroid/print/PageRange;Landroid/os/ParcelFileDescriptor;Landroid/os/CancellationSignal;Landroid/print/PrintDocumentAdapter$WriteResultCallback;)V", "onFinish", "writePages", "", "", WindowExtensionsConstants.LAYOUT_PACKAGE, "writePages$app", "([Landroid/print/PageRange;Landroid/os/ParcelFileDescriptor;Landroid/os/CancellationSignal;Landroid/print/PrintAttributes;)Ljava/util/List;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class PaperTemplatePrintAdapter extends PrintDocumentAdapter {
    public static final int $stable = 8;
    private PrintAttributes attributes;
    private final Context context;
    private final CoroutineScope scope;
    private final File source;
    private Job writing;

    public PaperTemplatePrintAdapter(Context context, File source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        this.context = context;
        this.source = source;
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
    }

    @Override // android.print.PrintDocumentAdapter
    public void onLayout(PrintAttributes old, PrintAttributes printAttributes, CancellationSignal signal, PrintDocumentAdapter.LayoutResultCallback callback, Bundle extras) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.attributes = printAttributes;
        if (signal.isCanceled()) {
            callback.onLayoutCancelled();
        } else {
            callback.onLayoutFinished(new PrintDocumentInfo.Builder("纸笔采集模板.pdf").setContentType(0).setPageCount(5).build(), !Intrinsics.areEqual(printAttributes, old));
        }
    }

    @Override // android.print.PrintDocumentAdapter
    public void onWrite(PageRange[] pages, ParcelFileDescriptor destination, CancellationSignal signal, PrintDocumentAdapter.WriteResultCallback callback) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(callback, "callback");
        PrintAttributes printAttributes = this.attributes;
        if (printAttributes == null) {
            callback.onWriteFailed("请先选择纸张");
            return;
        }
        Job job = this.writing;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.writing = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C20621(callback, signal, this, pages, destination, printAttributes, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.PaperTemplatePrintAdapter$onWrite$1 */
    /* JADX INFO: compiled from: PaperTemplatePrintAdapter.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.PaperTemplatePrintAdapter$onWrite$1", m455f = "PaperTemplatePrintAdapter.kt", m456i = {}, m457l = {31}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C20621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PrintDocumentAdapter.WriteResultCallback $callback;
        final /* synthetic */ ParcelFileDescriptor $destination;
        final /* synthetic */ PrintAttributes $layout;
        final /* synthetic */ PageRange[] $pages;
        final /* synthetic */ CancellationSignal $signal;
        int label;
        final /* synthetic */ PaperTemplatePrintAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20621(PrintDocumentAdapter.WriteResultCallback writeResultCallback, CancellationSignal cancellationSignal, PaperTemplatePrintAdapter paperTemplatePrintAdapter, PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, PrintAttributes printAttributes, Continuation<? super C20621> continuation) {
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
            return new C20621(this.$callback, this.$signal, this.this$0, this.$pages, this.$destination, this.$layout, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20621) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                    int iIntValue = ((Number) it.next()).intValue();
                    arrayList.add(new PageRange(iIntValue, iIntValue));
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

    @Override // android.print.PrintDocumentAdapter
    public void onFinish() {
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
    }

    public final List<Integer> writePages$app(PageRange[] pages, ParcelFileDescriptor destination, CancellationSignal signal, PrintAttributes layout) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(layout, "layout");
        int i = 4;
        IntRange intRange = new IntRange(0, 4);
        ArrayList arrayList = new ArrayList();
        for (Integer num : intRange) {
            int iIntValue = num.intValue();
            for (PageRange pageRange : pages) {
                int start = pageRange.getStart();
                if (iIntValue <= pageRange.getEnd() && start <= iIntValue) {
                    arrayList.add(num);
                    break;
                }
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            throw new IllegalArgumentException("请选择打印页码".toString());
        }
        PrintedPdfDocument printedPdfDocument = new PrintedPdfDocument(this.context, layout);
        try {
            PdfRenderer pdfRenderer = new PdfRenderer(ParcelFileDescriptor.open(this.source, 268435456));
            try {
                PdfRenderer pdfRenderer2 = pdfRenderer;
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    int iIntValue2 = ((Number) it.next()).intValue();
                    signal.throwIfCanceled();
                    PdfRenderer.Page pageOpenPage = pdfRenderer2.openPage(iIntValue2);
                    try {
                        PdfRenderer.Page page = pageOpenPage;
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(page.getWidth() * i, page.getHeight() * i, Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                        try {
                            bitmapCreateBitmap.eraseColor(-1);
                            page.render(bitmapCreateBitmap, null, null, 2);
                            PdfDocument.Page pageStartPage = printedPdfDocument.startPage(iIntValue2);
                            Intrinsics.checkNotNullExpressionValue(pageStartPage, "startPage(...)");
                            pageStartPage.getCanvas().drawBitmap(bitmapCreateBitmap, (Rect) null, new Rect(0, 0, pageStartPage.getInfo().getPageWidth(), pageStartPage.getInfo().getPageHeight()), (Paint) null);
                            printedPdfDocument.finishPage(pageStartPage);
                            bitmapCreateBitmap.recycle();
                            Unit unit = Unit.INSTANCE;
                            AutoCloseableKt.closeFinally(pageOpenPage, null);
                            i = 4;
                        } catch (Throwable th) {
                            bitmapCreateBitmap.recycle();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            AutoCloseableKt.closeFinally(pageOpenPage, th2);
                            throw th3;
                        }
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                AutoCloseableKt.closeFinally(pdfRenderer, null);
                signal.throwIfCanceled();
                FileOutputStream fileOutputStream = new FileOutputStream(destination.getFileDescriptor());
                try {
                    printedPdfDocument.writeTo(fileOutputStream);
                    Unit unit3 = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileOutputStream, null);
                    printedPdfDocument.close();
                    return arrayList2;
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        CloseableKt.closeFinally(fileOutputStream, th4);
                        throw th5;
                    }
                }
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    AutoCloseableKt.closeFinally(pdfRenderer, th6);
                    throw th7;
                }
            }
        } catch (Throwable th8) {
            printedPdfDocument.close();
            throw th8;
        }
    }
}
