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
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: PaperTemplatePrintAdapter.kt */
@Metadata(m443d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J6\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J5\u0010\u0018\u001a\u00020\u000f2\u000e\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u001eH\u0016¢\u0006\u0002\u0010\u001fJ\b\u0010 \u001a\u00020\u000fH\u0016J=\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\u000e\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\tH\u0000¢\u0006\u0004\b%\u0010&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, m444d2 = {"Lcom/example/xie/workbench/fonts/PaperTemplatePrintAdapter;", "Landroid/print/PrintDocumentAdapter;", "context", "Landroid/content/Context;", "source", "Ljava/io/File;", "<init>", "(Landroid/content/Context;Ljava/io/File;)V", "attributes", "Landroid/print/PrintAttributes;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "writing", "Lkotlinx/coroutines/Job;", "onLayout", "", "old", "new", "signal", "Landroid/os/CancellationSignal;", "callback", "Landroid/print/PrintDocumentAdapter$LayoutResultCallback;", "extras", "Landroid/os/Bundle;", "onWrite", "pages", "", "Landroid/print/PageRange;", "destination", "Landroid/os/ParcelFileDescriptor;", "Landroid/print/PrintDocumentAdapter$WriteResultCallback;", "([Landroid/print/PageRange;Landroid/os/ParcelFileDescriptor;Landroid/os/CancellationSignal;Landroid/print/PrintDocumentAdapter$WriteResultCallback;)V", "onFinish", "writePages", "", "", WindowExtensionsConstants.LAYOUT_PACKAGE, "writePages$app", "([Landroid/print/PageRange;Landroid/os/ParcelFileDescriptor;Landroid/os/CancellationSignal;Landroid/print/PrintAttributes;)Ljava/util/List;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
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
    public void onLayout(PrintAttributes old, PrintAttributes r2, CancellationSignal signal, PrintDocumentAdapter.LayoutResultCallback callback, Bundle extras) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.attributes = r2;
        if (signal.isCanceled()) {
            callback.onLayoutCancelled();
        } else {
            callback.onLayoutFinished(new PrintDocumentInfo.Builder("纸笔采集模板.pdf").setContentType(0).setPageCount(5).build(), !Intrinsics.areEqual(r2, old));
        }
    }

    @Override // android.print.PrintDocumentAdapter
    public void onWrite(PageRange[] pages, ParcelFileDescriptor destination, CancellationSignal signal, PrintDocumentAdapter.WriteResultCallback callback) {
        Job launch$default;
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
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new PaperTemplatePrintAdapter$onWrite$1(callback, signal, this, pages, destination, printAttributes, null), 3, null);
        this.writing = launch$default;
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
            int intValue = num.intValue();
            int length = pages.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    PageRange pageRange = pages[i2];
                    int start = pageRange.getStart();
                    if (intValue <= pageRange.getEnd() && start <= intValue) {
                        arrayList.add(num);
                        break;
                    }
                    i2++;
                }
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            throw new IllegalArgumentException("请选择打印页码".toString());
        }
        PrintedPdfDocument printedPdfDocument = new PrintedPdfDocument(this.context, layout);
        try {
            PdfRenderer.Page pdfRenderer = new PdfRenderer(ParcelFileDescriptor.open(this.source, 268435456));
            try {
                PdfRenderer pdfRenderer2 = pdfRenderer;
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    int intValue2 = ((Number) it.next()).intValue();
                    signal.throwIfCanceled();
                    pdfRenderer = pdfRenderer2.openPage(intValue2);
                    try {
                        PdfRenderer.Page page = pdfRenderer;
                        Bitmap createBitmap = Bitmap.createBitmap(page.getWidth() * i, page.getHeight() * i, Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
                        try {
                            createBitmap.eraseColor(-1);
                            page.render(createBitmap, null, null, 2);
                            PdfDocument.Page startPage = printedPdfDocument.startPage(intValue2);
                            Intrinsics.checkNotNullExpressionValue(startPage, "startPage(...)");
                            startPage.getCanvas().drawBitmap(createBitmap, (Rect) null, new Rect(0, 0, startPage.getInfo().getPageWidth(), startPage.getInfo().getPageHeight()), (Paint) null);
                            printedPdfDocument.finishPage(startPage);
                            createBitmap.recycle();
                            Unit unit = Unit.INSTANCE;
                            AutoCloseableKt.closeFinally(pdfRenderer, null);
                            i = 4;
                        } finally {
                        }
                    } finally {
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
                    return arrayList2;
                } finally {
                }
            } finally {
            }
        } finally {
            printedPdfDocument.close();
        }
    }
}
