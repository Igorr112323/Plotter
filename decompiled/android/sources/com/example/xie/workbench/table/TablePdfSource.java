package com.example.xie.workbench.table;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.pdf.PdfRenderer;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.PageParameters;
import com.example.xie.workbench.PdfHeaderKt;
import com.example.xie.workbench.lesson.LessonElement;
import com.example.xie.workbench.lesson.LessonPage;
import com.tom_roush.pdfbox.android.PDFBoxResourceLoader;
import com.tom_roush.pdfbox.pdmodel.PDDocument;
import com.tom_roush.pdfbox.pdmodel.PDPage;
import com.tom_roush.pdfbox.pdmodel.interactive.action.PDWindowsLaunchParams;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.p010io.CloseableKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: TablePdfImport.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005JP\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\r0\u0019H\u0086@¢\u0006\u0002\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, m444d2 = {"Lcom/example/xie/workbench/table/TablePdfSource;", "Ljava/io/Closeable;", "file", "Ljava/io/File;", "pageCount", "", "<init>", "(Ljava/io/File;I)V", "getFile", "()Ljava/io/File;", "getPageCount", "()I", "close", "", "render", "Landroid/graphics/Bitmap;", "index", "read", "", "Lcom/example/xie/workbench/lesson/LessonPage;", "pages", "options", "Lcom/example/xie/workbench/table/PdfImportOptions;", "contentTargets", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function1;", "", "(Ljava/util/List;Lcom/example/xie/workbench/table/PdfImportOptions;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class TablePdfSource implements Closeable {
    private final File file;
    private final int pageCount;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ TablePdfSource(File file, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, i);
    }

    private TablePdfSource(File file, int i) {
        this.file = file;
        this.pageCount = i;
    }

    public final File getFile() {
        return this.file;
    }

    public final int getPageCount() {
        return this.pageCount;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.file.delete();
    }

    public final Bitmap render(int index) throws Exception {
        PdfRenderer pdfRenderer = new PdfRenderer(ParcelFileDescriptor.open(this.file, 268435456));
        try {
            PdfRenderer.Page pageOpenPage = pdfRenderer.openPage(index);
            try {
                PdfRenderer.Page page = pageOpenPage;
                float fMax = 1800.0f / Math.max(page.getWidth(), page.getHeight());
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(RangesKt.coerceAtLeast(MathKt.roundToInt(page.getWidth() * fMax), 1), RangesKt.coerceAtLeast(MathKt.roundToInt(page.getHeight() * fMax), 1), Bitmap.Config.ARGB_8888);
                try {
                    bitmapCreateBitmap.eraseColor(-1);
                    page.render(bitmapCreateBitmap, null, null, 1);
                    Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "also(...)");
                    AutoCloseableKt.closeFinally(pageOpenPage, null);
                    AutoCloseableKt.closeFinally(pdfRenderer, null);
                    Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "use(...)");
                    return bitmapCreateBitmap;
                } catch (Exception e) {
                    bitmapCreateBitmap.recycle();
                    throw e;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.closeFinally(pageOpenPage, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AutoCloseableKt.closeFinally(pdfRenderer, th3);
                throw th4;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object read$default(TablePdfSource tablePdfSource, List list, PdfImportOptions pdfImportOptions, List list2, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            list2 = null;
        }
        return tablePdfSource.read(list, pdfImportOptions, list2, function1, continuation);
    }

    public final Object read(List<Integer> list, PdfImportOptions pdfImportOptions, List<LessonPage> list2, Function1<? super String, Unit> function1, Continuation<? super List<LessonPage>> continuation) throws IOException {
        int i;
        LessonPage lessonPage;
        LessonPage lessonPage2;
        PDDocument pDDocument;
        Iterator it;
        int i2;
        TablePdfSource tablePdfSource = this;
        List<LessonPage> list3 = list2;
        if (!pdfImportOptions.getTable() && !pdfImportOptions.getExtractText()) {
            throw new IllegalArgumentException("请至少选择表格或一种文字提取方式".toString());
        }
        if (!list.isEmpty() && list.size() <= 50) {
            List<Integer> list4 = list;
            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                Iterator<T> it2 = list4.iterator();
                while (it2.hasNext()) {
                    int iIntValue = ((Number) it2.next()).intValue();
                    if (iIntValue < 0 || iIntValue >= tablePdfSource.pageCount) {
                    }
                }
            }
            if (list3 != null && list3.size() != list.size()) {
                throw new IllegalArgumentException("当前表格剩余页数不足".toString());
            }
            PDDocument pDDocumentLoad = PDDocument.load(tablePdfSource.file);
            try {
                PDDocument pDDocument2 = pDDocumentLoad;
                List<Integer> list5 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                Iterator it3 = list5.iterator();
                int i3 = 0;
                int i4 = 0;
                while (it3.hasNext()) {
                    Object next = it3.next();
                    int i5 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    int iIntValue2 = ((Number) next).intValue();
                    JobKt.ensureActive(continuation.get$context());
                    function1.invoke("正在导入 " + i5 + " / " + list.size());
                    PDPage page = pDDocument2.getPage(iIntValue2);
                    if (page.getRotation() % 90 != 0) {
                        throw new IllegalArgumentException("不支持此页面旋转角度".toString());
                    }
                    boolean z = page.getRotation() % 180 != 0;
                    float height = (z ? page.getCropBox().getHeight() : page.getCropBox().getWidth()) * 0.35277778f;
                    float width = (z ? page.getCropBox().getWidth() : page.getCropBox().getHeight()) * 0.35277778f;
                    if (1.0f > height || height > 1000.0f || 1.0f > width || width > 1000.0f) {
                        throw new IllegalArgumentException("PDF页面尺寸需在1–1000mm之间".toString());
                    }
                    int i6 = iIntValue2 + 1;
                    PdfCharacters pdfCharacters = new PdfCharacters(i6);
                    if (pdfImportOptions.getExtractText()) {
                        pdfCharacters.getText(pDDocument2);
                    }
                    List<PdfCharacter> characters = pdfCharacters.getCharacters();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : characters) {
                        PdfCharacter pdfCharacter = (PdfCharacter) obj;
                        if (!pdfImportOptions.getRedOnly() || pdfCharacter.getRed()) {
                            pDDocument = pDDocument2;
                            RectF selection = pdfImportOptions.getSelection();
                            if (selection != null) {
                                it = it3;
                                i2 = i4;
                                if (!selection.contains(pdfCharacter.getX() / height, pdfCharacter.getY() / width)) {
                                }
                            } else {
                                it = it3;
                                i2 = i4;
                            }
                            arrayList2.add(obj);
                        } else {
                            pDDocument = pDDocument2;
                            it = it3;
                            i2 = i4;
                        }
                        i4 = i2;
                        pDDocument2 = pDDocument;
                        it3 = it;
                    }
                    PDDocument pDDocument3 = pDDocument2;
                    Iterator it4 = it3;
                    int i7 = i4;
                    ArrayList arrayList3 = arrayList2;
                    ArrayList arrayList4 = arrayList3;
                    if ((arrayList4 instanceof Collection) && arrayList4.isEmpty()) {
                        i = 0;
                    } else {
                        Iterator it5 = arrayList4.iterator();
                        i = 0;
                        while (it5.hasNext()) {
                            if (!StringsKt.isBlank(((PdfCharacter) it5.next()).getText()) && (i = i + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    i4 = i7 + i;
                    if (list3 != null && (lessonPage2 = list3.get(i3)) != null) {
                        if (!pdfImportOptions.getRedOnly()) {
                            ArrayList arrayList5 = arrayList3;
                            if (!(arrayList5 instanceof Collection) || !arrayList5.isEmpty()) {
                                Iterator it6 = arrayList5.iterator();
                                do {
                                    if (it6.hasNext()) {
                                    }
                                } while (StringsKt.isBlank(((PdfCharacter) it6.next()).getText()));
                            }
                            throw new IllegalArgumentException(("第" + i6 + "页没有可读取文字，扫描件需先识别文字").toString());
                        }
                        lessonPage = TablePdfImportKt.withPdfContent(lessonPage2, arrayList3, height, width, pdfImportOptions.getRedOnly(), pdfImportOptions.getOriginalLines(), i6);
                    } else {
                        float f = height;
                        Intrinsics.checkNotNull(page);
                        PdfRules pdfRules = new PdfRules(page);
                        pdfRules.processPage(page);
                        List<LessonElement> listCells = pdfImportOptions.getTable() ? PdfGrid.INSTANCE.cells(pdfRules.getRules(), f, width) : CollectionsKt.emptyList();
                        if (pdfImportOptions.getTable() && listCells.isEmpty()) {
                            Bitmap bitmapRender = tablePdfSource.render(iIntValue2);
                            try {
                                List<LessonElement> listCells2 = PdfGrid.INSTANCE.cells(PdfGrid.INSTANCE.rasterRules(bitmapRender, f, width), f, width);
                                bitmapRender.recycle();
                                listCells = listCells2;
                            } catch (Throwable th) {
                                bitmapRender.recycle();
                                throw th;
                            }
                        }
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        List<LessonElement> list6 = listCells;
                        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                        for (LessonElement lessonElement : list6) {
                            ArrayList arrayList7 = new ArrayList();
                            for (Object obj2 : arrayList3) {
                                PdfCharacter pdfCharacter2 = (PdfCharacter) obj2;
                                if (pdfCharacter2.getX() >= lessonElement.getX() - 0.15f && pdfCharacter2.getX() < lessonElement.getX() + lessonElement.getWidth() && pdfCharacter2.getY() >= lessonElement.getY() - 0.15f && pdfCharacter2.getY() < lessonElement.getY() + lessonElement.getHeight()) {
                                    arrayList7.add(obj2);
                                }
                            }
                            ArrayList arrayList8 = arrayList7;
                            linkedHashSet.addAll(arrayList8);
                            arrayList6.add(LessonElement.copy$default(lessonElement, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, pdfImportOptions.getAutoFit(), PdfGrid.INSTANCE.populate(lessonElement.getDraft(), arrayList8, pdfImportOptions.getOriginalLines(), pdfImportOptions.getRedOnly()), null, null, null, null, 0, 255999, null));
                            f = f;
                        }
                        float f2 = f;
                        List mutableList = CollectionsKt.toMutableList((Collection) arrayList6);
                        PdfGrid pdfGrid = PdfGrid.INSTANCE;
                        ArrayList arrayList9 = new ArrayList();
                        for (Object obj3 : arrayList3) {
                            if (!linkedHashSet.contains((PdfCharacter) obj3)) {
                                arrayList9.add(obj3);
                            }
                        }
                        for (List<PdfCharacter> list7 : pdfGrid.lines(arrayList9)) {
                            Iterator it7 = list7.iterator();
                            if (!it7.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            float x = ((PdfCharacter) it7.next()).getX();
                            while (it7.hasNext()) {
                                x = Math.min(x, ((PdfCharacter) it7.next()).getX());
                            }
                            float fCoerceIn = RangesKt.coerceIn(x, 0.0f, f2 - 0.1f);
                            Iterator it8 = list7.iterator();
                            if (!it8.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            PdfCharacter pdfCharacter3 = (PdfCharacter) it8.next();
                            float y = pdfCharacter3.getY() - pdfCharacter3.getHeight();
                            while (it8.hasNext()) {
                                PdfCharacter pdfCharacter4 = (PdfCharacter) it8.next();
                                y = Math.min(y, pdfCharacter4.getY() - pdfCharacter4.getHeight());
                            }
                            float fCoerceIn2 = RangesKt.coerceIn(y, 0.0f, width - 0.1f);
                            Iterator it9 = list7.iterator();
                            if (!it9.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            PdfCharacter pdfCharacter5 = (PdfCharacter) it9.next();
                            float x2 = pdfCharacter5.getX() + pdfCharacter5.getWidth();
                            while (it9.hasNext()) {
                                PdfCharacter pdfCharacter6 = (PdfCharacter) it9.next();
                                x2 = Math.max(x2, pdfCharacter6.getX() + pdfCharacter6.getWidth());
                            }
                            float fCoerceIn3 = RangesKt.coerceIn((x2 - fCoerceIn) + 2.0f, 0.1f, f2 - fCoerceIn);
                            Iterator it10 = list7.iterator();
                            if (it10.hasNext()) {
                                float height2 = ((PdfCharacter) it10.next()).getHeight();
                                while (it10.hasNext()) {
                                    height2 = Math.max(height2, ((PdfCharacter) it10.next()).getHeight());
                                }
                                mutableList.add(new LessonElement(null, fCoerceIn, fCoerceIn2, fCoerceIn3, RangesKt.coerceIn(height2 + 2.0f, 0.1f, width - fCoerceIn2), 0, 0, 0, 0, 0, 0.0f, pdfImportOptions.getAutoFit(), PdfGrid.INSTANCE.populate(new EditorDraft(CreationMode.NOTE, "", new PageParameters(0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4192191, null), 0, null, null, false, null, null, null, null, null, null, null, 16376, null), list7, true, pdfImportOptions.getRedOnly()), null, null, null, null, 0, 254945, null));
                            } else {
                                throw new NoSuchElementException();
                            }
                        }
                        if (mutableList.size() > 3000) {
                            throw new IllegalArgumentException("单页区域不能超过3000个".toString());
                        }
                        if (mutableList.isEmpty()) {
                            throw new IllegalArgumentException(("第" + i6 + "页未找到格子或可提取文字；扫描件可先导入格子后双击填写").toString());
                        }
                        lessonPage = new LessonPage(null, "第 " + i6 + " 页", f2, width, null, 0.0f, mutableList, false, null, 0, 945, null);
                    }
                    arrayList.add(lessonPage);
                    tablePdfSource = this;
                    list3 = list2;
                    i3 = i5;
                    pDDocument2 = pDDocument3;
                    it3 = it4;
                }
                int i8 = i4;
                ArrayList arrayList10 = arrayList;
                CloseableKt.closeFinally(pDDocumentLoad, null);
                if (list2 == null || !pdfImportOptions.getRedOnly() || i8 > 0) {
                    return arrayList10;
                }
                throw new IllegalArgumentException("所选范围没有红色文字".toString());
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(pDDocumentLoad, th2);
                    throw th3;
                }
            }
        }
        throw new IllegalArgumentException("每次最多导入50页".toString());
    }

    /* JADX INFO: compiled from: TablePdfImport.kt */
    @Metadata(m443d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r¨\u0006\u0011"}, m444d2 = {"Lcom/example/xie/workbench/table/TablePdfSource$Companion;", "", "<init>", "()V", PDWindowsLaunchParams.OPERATION_OPEN, "Lcom/example/xie/workbench/table/TablePdfSource;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "(Landroid/content/Context;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pageRange", "", "", "value", "", "count", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Object open(Context context, Uri uri, Continuation<? super TablePdfSource> continuation) throws Exception {
            PDFBoxResourceLoader.init(context.getApplicationContext());
            File fileCreateTempFile = File.createTempFile("table-pdf-", ".pdf", context.getCacheDir());
            try {
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream == null) {
                    throw new IllegalStateException("无法读取PDF，请重新选择".toString());
                }
                InputStream inputStream = inputStreamOpenInputStream;
                try {
                    InputStream inputStream2 = inputStream;
                    Intrinsics.checkNotNull(fileCreateTempFile);
                    FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                    try {
                        FileOutputStream fileOutputStream2 = fileOutputStream;
                        byte[] bArr = new byte[65536];
                        long j = 0;
                        while (true) {
                            JobKt.ensureActive(continuation.get$context());
                            int i = inputStream2.read(bArr);
                            if (i < 0) {
                                Unit unit = Unit.INSTANCE;
                                DefaultConstructorMarker defaultConstructorMarker = null;
                                CloseableKt.closeFinally(fileOutputStream, null);
                                Unit unit2 = Unit.INSTANCE;
                                CloseableKt.closeFinally(inputStream, null);
                                if (!PdfHeaderKt.hasPdfHeader(fileCreateTempFile)) {
                                    throw new IllegalArgumentException("请选择PDF文件".toString());
                                }
                                PDDocument pDDocumentLoad = PDDocument.load(fileCreateTempFile);
                                try {
                                    PDDocument pDDocument = pDDocumentLoad;
                                    if (!pDDocument.getCurrentAccessPermission().canExtractContent()) {
                                        throw new IllegalArgumentException("PDF禁止提取，请选择可编辑文件".toString());
                                    }
                                    int numberOfPages = pDDocument.getNumberOfPages();
                                    CloseableKt.closeFinally(pDDocumentLoad, null);
                                    if (numberOfPages > 0) {
                                        return new TablePdfSource(fileCreateTempFile, numberOfPages, defaultConstructorMarker);
                                    }
                                    throw new IllegalArgumentException("PDF没有页面".toString());
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        CloseableKt.closeFinally(pDDocumentLoad, th);
                                        throw th2;
                                    }
                                }
                            }
                            j += (long) i;
                            if (j > 67108864) {
                                throw new IllegalArgumentException("PDF不能超过64MB".toString());
                            }
                            fileOutputStream2.write(bArr, 0, i);
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(fileOutputStream, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        CloseableKt.closeFinally(inputStream, th5);
                        throw th6;
                    }
                }
            } catch (Exception e) {
                fileCreateTempFile.delete();
                throw e;
            }
        }

        public final List<Integer> pageRange(String value, int count) {
            Integer intOrNull;
            Intrinsics.checkNotNullParameter(value, "value");
            if (StringsKt.isBlank(value)) {
                if (count <= 50) {
                    return CollectionsKt.toList(RangesKt.until(0, count));
                }
                throw new IllegalArgumentException("超过50页，请填写页码范围".toString());
            }
            TreeSet treeSetSortedSetOf = SetsKt.sortedSetOf(new Integer[0]);
            List<String> listSplit = new Regex("[,\\s]+").split(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(value, (char) 65292, ',', false, 4, (Object) null), (char) 12289, ',', false, 4, (Object) null), (char) 65307, ',', false, 4, (Object) null), ';', ',', false, 4, (Object) null), Typography.ndash, '-', false, 4, (Object) null), Typography.mdash, '-', false, 4, (Object) null), 0);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                MatchResult matchResultMatchEntire = new Regex("(\\d+)(?:[-~～](\\d+))?").matchEntire((String) it.next());
                if (matchResultMatchEntire == null) {
                    throw new IllegalStateException("页码格式如：1、3-5".toString());
                }
                Integer intOrNull2 = StringsKt.toIntOrNull(matchResultMatchEntire.getGroupValues().get(1));
                if (intOrNull2 == null) {
                    throw new IllegalStateException("页码无效".toString());
                }
                int iIntValue = intOrNull2.intValue();
                String str = matchResultMatchEntire.getGroupValues().get(2);
                if (str.length() <= 0) {
                    str = null;
                }
                String str2 = str;
                int iIntValue2 = (str2 == null || (intOrNull = StringsKt.toIntOrNull(str2)) == null) ? iIntValue : intOrNull.intValue();
                if (1 > iIntValue || iIntValue > count || 1 > iIntValue2 || iIntValue2 > count) {
                    throw new IllegalArgumentException(("页码需在1–" + count + "之间").toString());
                }
                if (Math.abs(iIntValue2 - iIntValue) >= 50) {
                    throw new IllegalArgumentException("每次最多导入50页".toString());
                }
                Iterator<Integer> it2 = new IntRange(Math.min(iIntValue, iIntValue2), Math.max(iIntValue, iIntValue2)).iterator();
                while (it2.hasNext()) {
                    treeSetSortedSetOf.add(Integer.valueOf(((IntIterator) it2).nextInt() - 1));
                }
            }
            int size = treeSetSortedSetOf.size();
            if (1 > size || size >= 51) {
                throw new IllegalArgumentException("每次最多导入50页".toString());
            }
            return CollectionsKt.toList(treeSetSortedSetOf);
        }
    }
}
