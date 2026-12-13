package com.example.xie.workbench.table;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.pdf.PdfRenderer;
import android.os.ParcelFileDescriptor;
import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.PageParameters;
import com.example.xie.workbench.lesson.LessonElement;
import com.example.xie.workbench.lesson.LessonPage;
import com.tom_roush.pdfbox.pdmodel.PDDocument;
import com.tom_roush.pdfbox.pdmodel.PDPage;
import com.tom_roush.pdfbox.pdmodel.interactive.action.PDWindowsLaunchParams;
import java.io.Closeable;
import java.io.File;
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

/* compiled from: TablePdfImport.kt */
@Metadata(m443d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005JP\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\r0\u0019H\u0086@¢\u0006\u0002\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, m444d2 = {"Lcom/example/xie/workbench/table/TablePdfSource;", "Ljava/io/Closeable;", "file", "Ljava/io/File;", "pageCount", "", "<init>", "(Ljava/io/File;I)V", "getFile", "()Ljava/io/File;", "getPageCount", "()I", "close", "", "render", "Landroid/graphics/Bitmap;", "index", "read", "", "Lcom/example/xie/workbench/lesson/LessonPage;", "pages", "options", "Lcom/example/xie/workbench/table/PdfImportOptions;", "contentTargets", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function1;", "", "(Ljava/util/List;Lcom/example/xie/workbench/table/PdfImportOptions;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class TablePdfSource implements Closeable {
    private final File file;
    private final int pageCount;

    /* renamed from: Companion, reason: from kotlin metadata */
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

    public final Bitmap render(int index) {
        PdfRenderer.Page pdfRenderer = new PdfRenderer(ParcelFileDescriptor.open(this.file, 268435456));
        try {
            pdfRenderer = pdfRenderer.openPage(index);
            try {
                PdfRenderer.Page page = pdfRenderer;
                float max = 1800.0f / Math.max(page.getWidth(), page.getHeight());
                Bitmap createBitmap = Bitmap.createBitmap(RangesKt.coerceAtLeast(MathKt.roundToInt(page.getWidth() * max), 1), RangesKt.coerceAtLeast(MathKt.roundToInt(page.getHeight() * max), 1), Bitmap.Config.ARGB_8888);
                try {
                    createBitmap.eraseColor(-1);
                    page.render(createBitmap, null, null, 1);
                    Intrinsics.checkNotNullExpressionValue(createBitmap, "also(...)");
                    AutoCloseableKt.closeFinally(pdfRenderer, null);
                    AutoCloseableKt.closeFinally(pdfRenderer, null);
                    Intrinsics.checkNotNullExpressionValue(createBitmap, "use(...)");
                    return createBitmap;
                } catch (Exception e) {
                    createBitmap.recycle();
                    throw e;
                }
            } finally {
            }
        } finally {
        }
    }

    public static /* synthetic */ Object read$default(TablePdfSource tablePdfSource, List list, PdfImportOptions pdfImportOptions, List list2, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            list2 = null;
        }
        return tablePdfSource.read(list, pdfImportOptions, list2, function1, continuation);
    }

    public final Object read(List<Integer> list, PdfImportOptions pdfImportOptions, List<LessonPage> list2, Function1<? super String, Unit> function1, Continuation<? super List<LessonPage>> continuation) {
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
                    int intValue = ((Number) it2.next()).intValue();
                    if (intValue >= 0 && intValue < tablePdfSource.pageCount) {
                    }
                }
            }
            if (list3 != null && list3.size() != list.size()) {
                throw new IllegalArgumentException("当前表格剩余页数不足".toString());
            }
            PDDocument load = PDDocument.load(tablePdfSource.file);
            try {
                PDDocument pDDocument2 = load;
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
                    int intValue2 = ((Number) next).intValue();
                    JobKt.ensureActive(continuation.get$context());
                    function1.invoke("正在导入 " + i5 + " / " + list.size());
                    PDPage page = pDDocument2.getPage(intValue2);
                    if (page.getRotation() % 90 != 0) {
                        throw new IllegalArgumentException("不支持此页面旋转角度".toString());
                    }
                    boolean z = page.getRotation() % 180 != 0;
                    float height = (z ? page.getCropBox().getHeight() : page.getCropBox().getWidth()) * 0.35277778f;
                    float width = (z ? page.getCropBox().getWidth() : page.getCropBox().getHeight()) * 0.35277778f;
                    if (1.0f > height || height > 1000.0f || 1.0f > width || width > 1000.0f) {
                        throw new IllegalArgumentException("PDF页面尺寸需在1–1000mm之间".toString());
                    }
                    int i6 = intValue2 + 1;
                    PdfCharacters pdfCharacters = new PdfCharacters(i6);
                    if (pdfImportOptions.getExtractText()) {
                        pdfCharacters.getText(pDDocument2);
                    }
                    List<PdfCharacter> characters = pdfCharacters.getCharacters();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : characters) {
                        PdfCharacter pdfCharacter = (PdfCharacter) obj;
                        if (pdfImportOptions.getRedOnly() && !pdfCharacter.getRed()) {
                            pDDocument = pDDocument2;
                            it = it3;
                            i2 = i4;
                            i4 = i2;
                            pDDocument2 = pDDocument;
                            it3 = it;
                        }
                        pDDocument = pDDocument2;
                        RectF selection = pdfImportOptions.getSelection();
                        if (selection != null) {
                            it = it3;
                            i2 = i4;
                            if (!selection.contains(pdfCharacter.getX() / height, pdfCharacter.getY() / width)) {
                                i4 = i2;
                                pDDocument2 = pDDocument;
                                it3 = it;
                            }
                        } else {
                            it = it3;
                            i2 = i4;
                        }
                        arrayList2.add(obj);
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
                                while (it6.hasNext()) {
                                    if (!StringsKt.isBlank(((PdfCharacter) it6.next()).getText())) {
                                    }
                                }
                            }
                            throw new IllegalArgumentException(("第" + i6 + "页没有可读取文字，扫描件需先识别文字").toString());
                        }
                        lessonPage = TablePdfImportKt.withPdfContent(lessonPage2, arrayList3, height, width, pdfImportOptions.getRedOnly(), pdfImportOptions.getOriginalLines(), i6);
                    } else {
                        float f = height;
                        Intrinsics.checkNotNull(page);
                        PdfRules pdfRules = new PdfRules(page);
                        pdfRules.processPage(page);
                        List<LessonElement> cells = pdfImportOptions.getTable() ? PdfGrid.INSTANCE.cells(pdfRules.getRules(), f, width) : CollectionsKt.emptyList();
                        if (pdfImportOptions.getTable() && cells.isEmpty()) {
                            Bitmap render = tablePdfSource.render(intValue2);
                            try {
                                List<LessonElement> cells2 = PdfGrid.INSTANCE.cells(PdfGrid.INSTANCE.rasterRules(render, f, width), f, width);
                                render.recycle();
                                cells = cells2;
                            } catch (Throwable th) {
                                render.recycle();
                                throw th;
                            }
                        }
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        List<LessonElement> list6 = cells;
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
                            float coerceIn = RangesKt.coerceIn(x, 0.0f, f2 - 0.1f);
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
                            float coerceIn2 = RangesKt.coerceIn(y, 0.0f, width - 0.1f);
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
                            float coerceIn3 = RangesKt.coerceIn((x2 - coerceIn) + 2.0f, 0.1f, f2 - coerceIn);
                            Iterator it10 = list7.iterator();
                            if (it10.hasNext()) {
                                float height2 = ((PdfCharacter) it10.next()).getHeight();
                                while (it10.hasNext()) {
                                    height2 = Math.max(height2, ((PdfCharacter) it10.next()).getHeight());
                                }
                                mutableList.add(new LessonElement(null, coerceIn, coerceIn2, coerceIn3, RangesKt.coerceIn(height2 + 2.0f, 0.1f, width - coerceIn2), 0, 0, 0, 0, 0, 0.0f, pdfImportOptions.getAutoFit(), PdfGrid.INSTANCE.populate(new EditorDraft(CreationMode.NOTE, "", new PageParameters(0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4192191, null), 0, null, null, false, null, null, null, null, null, null, null, 16376, null), list7, true, pdfImportOptions.getRedOnly()), null, null, null, null, 0, 254945, null));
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
                CloseableKt.closeFinally(load, null);
                if (list2 == null || !pdfImportOptions.getRedOnly() || i8 > 0) {
                    return arrayList10;
                }
                throw new IllegalArgumentException("所选范围没有红色文字".toString());
            } finally {
            }
        }
        throw new IllegalArgumentException("每次最多导入50页".toString());
    }

    /* compiled from: TablePdfImport.kt */
    @Metadata(m443d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r¨\u0006\u0011"}, m444d2 = {"Lcom/example/xie/workbench/table/TablePdfSource$Companion;", "", "<init>", "()V", PDWindowsLaunchParams.OPERATION_OPEN, "Lcom/example/xie/workbench/table/TablePdfSource;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "(Landroid/content/Context;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pageRange", "", "", "value", "", "count", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
        
            r10 = kotlin.Unit.INSTANCE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
        
            r10 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
        
            kotlin.p010io.CloseableKt.closeFinally(r0, null);
            r11 = kotlin.Unit.INSTANCE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
        
            kotlin.p010io.CloseableKt.closeFinally(r9, null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x006c, code lost:
        
            if (com.example.xie.workbench.PdfHeaderKt.hasPdfHeader(r8) == false) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x006e, code lost:
        
            r9 = com.tom_roush.pdfbox.pdmodel.PDDocument.load(r8);
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0074, code lost:
        
            r11 = r9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
        
            if (r11.getCurrentAccessPermission().canExtractContent() == false) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0081, code lost:
        
            r11 = r11.getNumberOfPages();
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0085, code lost:
        
            kotlin.p010io.CloseableKt.closeFinally(r9, null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0088, code lost:
        
            if (r11 <= 0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x008f, code lost:
        
            return new com.example.xie.workbench.table.TablePdfSource(r8, r11, r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x009b, code lost:
        
            throw new java.lang.IllegalArgumentException("PDF没有页面".toString());
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00a7, code lost:
        
            throw new java.lang.IllegalArgumentException("PDF禁止提取，请选择可编辑文件".toString());
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00a8, code lost:
        
            r10 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00bb, code lost:
        
            throw new java.lang.IllegalArgumentException("请选择PDF文件".toString());
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object open(android.content.Context r9, android.net.Uri r10, kotlin.coroutines.Continuation<? super com.example.xie.workbench.table.TablePdfSource> r11) {
            /*
                r8 = this;
                android.content.Context r8 = r9.getApplicationContext()
                com.tom_roush.pdfbox.android.PDFBoxResourceLoader.init(r8)
                java.lang.String r8 = ".pdf"
                java.io.File r0 = r9.getCacheDir()
                java.lang.String r1 = "table-pdf-"
                java.io.File r8 = java.io.File.createTempFile(r1, r8, r0)
                android.content.ContentResolver r9 = r9.getContentResolver()     // Catch: java.lang.Exception -> Ld7
                java.io.InputStream r9 = r9.openInputStream(r10)     // Catch: java.lang.Exception -> Ld7
                if (r9 == 0) goto Lca
                java.io.Closeable r9 = (java.io.Closeable) r9     // Catch: java.lang.Exception -> Ld7
                r10 = r9
                java.io.InputStream r10 = (java.io.InputStream) r10     // Catch: java.lang.Throwable -> Lc3
                java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> Lc3
                kotlin.jvm.internal.Intrinsics.checkNotNull(r8)     // Catch: java.lang.Throwable -> Lc3
                r0.<init>(r8)     // Catch: java.lang.Throwable -> Lc3
                java.io.Closeable r0 = (java.io.Closeable) r0     // Catch: java.lang.Throwable -> Lc3
                r1 = r0
                java.io.FileOutputStream r1 = (java.io.FileOutputStream) r1     // Catch: java.lang.Throwable -> Lbc
                r2 = 65536(0x10000, float:9.1835E-41)
                byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> Lbc
                r3 = 0
            L36:
                kotlin.coroutines.CoroutineContext r5 = r11.get$context()     // Catch: java.lang.Throwable -> Lbc
                kotlinx.coroutines.JobKt.ensureActive(r5)     // Catch: java.lang.Throwable -> Lbc
                int r5 = r10.read(r2)     // Catch: java.lang.Throwable -> Lbc
                if (r5 < 0) goto L5d
                long r6 = (long) r5     // Catch: java.lang.Throwable -> Lbc
                long r3 = r3 + r6
                r6 = 67108864(0x4000000, double:3.3156184E-316)
                int r6 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                if (r6 > 0) goto L51
                r6 = 0
                r1.write(r2, r6, r5)     // Catch: java.lang.Throwable -> Lbc
                goto L36
            L51:
                java.lang.String r10 = "PDF不能超过64MB"
                java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> Lbc
                java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> Lbc
                r11.<init>(r10)     // Catch: java.lang.Throwable -> Lbc
                throw r11     // Catch: java.lang.Throwable -> Lbc
            L5d:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lbc
                r10 = 0
                kotlin.p010io.CloseableKt.closeFinally(r0, r10)     // Catch: java.lang.Throwable -> Lc3
                kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lc3
                kotlin.p010io.CloseableKt.closeFinally(r9, r10)     // Catch: java.lang.Exception -> Ld7
                boolean r9 = com.example.xie.workbench.PdfHeaderKt.hasPdfHeader(r8)     // Catch: java.lang.Exception -> Ld7
                if (r9 == 0) goto Laf
                com.tom_roush.pdfbox.pdmodel.PDDocument r9 = com.tom_roush.pdfbox.pdmodel.PDDocument.load(r8)     // Catch: java.lang.Exception -> Ld7
                java.io.Closeable r9 = (java.io.Closeable) r9     // Catch: java.lang.Exception -> Ld7
                r11 = r9
                com.tom_roush.pdfbox.pdmodel.PDDocument r11 = (com.tom_roush.pdfbox.pdmodel.PDDocument) r11     // Catch: java.lang.Throwable -> La8
                com.tom_roush.pdfbox.pdmodel.encryption.AccessPermission r0 = r11.getCurrentAccessPermission()     // Catch: java.lang.Throwable -> La8
                boolean r0 = r0.canExtractContent()     // Catch: java.lang.Throwable -> La8
                if (r0 == 0) goto L9c
                int r11 = r11.getNumberOfPages()     // Catch: java.lang.Throwable -> La8
                kotlin.p010io.CloseableKt.closeFinally(r9, r10)     // Catch: java.lang.Exception -> Ld7
                if (r11 <= 0) goto L90
                com.example.xie.workbench.table.TablePdfSource r9 = new com.example.xie.workbench.table.TablePdfSource     // Catch: java.lang.Exception -> Ld7
                r9.<init>(r8, r11, r10)     // Catch: java.lang.Exception -> Ld7
                return r9
            L90:
                java.lang.String r9 = "PDF没有页面"
                java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException     // Catch: java.lang.Exception -> Ld7
                java.lang.String r9 = r9.toString()     // Catch: java.lang.Exception -> Ld7
                r10.<init>(r9)     // Catch: java.lang.Exception -> Ld7
                throw r10     // Catch: java.lang.Exception -> Ld7
            L9c:
                java.lang.String r10 = "PDF禁止提取，请选择可编辑文件"
                java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> La8
                java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> La8
                r11.<init>(r10)     // Catch: java.lang.Throwable -> La8
                throw r11     // Catch: java.lang.Throwable -> La8
            La8:
                r10 = move-exception
                throw r10     // Catch: java.lang.Throwable -> Laa
            Laa:
                r11 = move-exception
                kotlin.p010io.CloseableKt.closeFinally(r9, r10)     // Catch: java.lang.Exception -> Ld7
                throw r11     // Catch: java.lang.Exception -> Ld7
            Laf:
                java.lang.String r9 = "请选择PDF文件"
                java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException     // Catch: java.lang.Exception -> Ld7
                java.lang.String r9 = r9.toString()     // Catch: java.lang.Exception -> Ld7
                r10.<init>(r9)     // Catch: java.lang.Exception -> Ld7
                throw r10     // Catch: java.lang.Exception -> Ld7
            Lbc:
                r10 = move-exception
                throw r10     // Catch: java.lang.Throwable -> Lbe
            Lbe:
                r11 = move-exception
                kotlin.p010io.CloseableKt.closeFinally(r0, r10)     // Catch: java.lang.Throwable -> Lc3
                throw r11     // Catch: java.lang.Throwable -> Lc3
            Lc3:
                r10 = move-exception
                throw r10     // Catch: java.lang.Throwable -> Lc5
            Lc5:
                r11 = move-exception
                kotlin.p010io.CloseableKt.closeFinally(r9, r10)     // Catch: java.lang.Exception -> Ld7
                throw r11     // Catch: java.lang.Exception -> Ld7
            Lca:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> Ld7
                java.lang.String r10 = "无法读取PDF，请重新选择"
                java.lang.String r10 = r10.toString()     // Catch: java.lang.Exception -> Ld7
                r9.<init>(r10)     // Catch: java.lang.Exception -> Ld7
                throw r9     // Catch: java.lang.Exception -> Ld7
            Ld7:
                r9 = move-exception
                r8.delete()
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.table.TablePdfSource.Companion.open(android.content.Context, android.net.Uri, kotlin.coroutines.Continuation):java.lang.Object");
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
            TreeSet sortedSetOf = SetsKt.sortedSetOf(new Integer[0]);
            List<String> split = new Regex("[,\\s]+").split(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(value, (char) 65292, ',', false, 4, (Object) null), (char) 12289, ',', false, 4, (Object) null), (char) 65307, ',', false, 4, (Object) null), ';', ',', false, 4, (Object) null), Typography.ndash, '-', false, 4, (Object) null), Typography.mdash, '-', false, 4, (Object) null), 0);
            ArrayList arrayList = new ArrayList();
            for (Object obj : split) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                MatchResult matchEntire = new Regex("(\\d+)(?:[-~～](\\d+))?").matchEntire((String) it.next());
                if (matchEntire == null) {
                    throw new IllegalStateException("页码格式如：1、3-5".toString());
                }
                Integer intOrNull2 = StringsKt.toIntOrNull(matchEntire.getGroupValues().get(1));
                if (intOrNull2 == null) {
                    throw new IllegalStateException("页码无效".toString());
                }
                int intValue = intOrNull2.intValue();
                String str = matchEntire.getGroupValues().get(2);
                if (str.length() <= 0) {
                    str = null;
                }
                String str2 = str;
                int intValue2 = (str2 == null || (intOrNull = StringsKt.toIntOrNull(str2)) == null) ? intValue : intOrNull.intValue();
                if (1 > intValue || intValue > count || 1 > intValue2 || intValue2 > count) {
                    throw new IllegalArgumentException(("页码需在1–" + count + "之间").toString());
                }
                if (Math.abs(intValue2 - intValue) >= 50) {
                    throw new IllegalArgumentException("每次最多导入50页".toString());
                }
                Iterator<Integer> it2 = new IntRange(Math.min(intValue, intValue2), Math.max(intValue, intValue2)).iterator();
                while (it2.hasNext()) {
                    sortedSetOf.add(Integer.valueOf(((IntIterator) it2).nextInt() - 1));
                }
            }
            int size = sortedSetOf.size();
            if (1 > size || size >= 51) {
                throw new IllegalArgumentException("每次最多导入50页".toString());
            }
            return CollectionsKt.toList(sortedSetOf);
        }
    }
}
