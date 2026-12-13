package com.example.xie.workbench.fondant;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.pdf.PdfRenderer;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.FontManager;
import com.example.xie.workbench.OpenFonts;
import com.example.xie.workbench.PageParameters;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.p010io.CloseableKt;
import kotlin.p010io.FilesKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FondantFiles.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0002!\"B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\bH\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\bJ\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u000e\u0010\u0013\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\bJ \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, m444d2 = {"Lcom/example/xie/workbench/fondant/FondantFiles;", "", "directory", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "cachedCoverage", "Lkotlin/Pair;", "", "Lcom/example/xie/workbench/fondant/FondantFontCoverage;", "managed", "Lcom/example/xie/workbench/FontManager$ImportedFont;", "reference", "fontFile", "typeface", "Landroid/graphics/Typeface;", "fonts", "", "Lcom/example/xie/workbench/fondant/FondantFiles$FontEntry;", "file", "import", "Lcom/example/xie/workbench/fondant/FondantFiles$Imported;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "font", "", "bitmap", "Landroid/graphics/Bitmap;", "draft", "Lcom/example/xie/workbench/EditorDraft;", "renderText", "FontEntry", "Imported", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class FondantFiles {
    public static final int $stable = 8;
    private Pair<String, FondantFontCoverage> cachedCoverage;
    private final File directory;

    public FondantFiles(File directory) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        this.directory = directory;
    }

    private final FontManager.ImportedFont managed(String reference) {
        Object next;
        Iterator<T> it = FontManager.INSTANCE.entries().iterator();
        while (it.hasNext()) {
            next = it.next();
            FontManager.ImportedFont importedFont = (FontManager.ImportedFont) next;
            if (Intrinsics.areEqual(reference, "managed:" + importedFont.getId()) && !Intrinsics.areEqual(importedFont.getFormat(), "gfont")) {
                return (FontManager.ImportedFont) next;
            }
        }
        next = null;
        return (FontManager.ImportedFont) next;
    }

    private final File fontFile(String reference) {
        if (Intrinsics.areEqual(reference, "serif")) {
            reference = "open:lxgw_wenkai";
        } else if (Intrinsics.areEqual(reference, "sans-serif") || StringsKt.startsWith$default(reference, "system:", false, 2, (Object) null)) {
            reference = "open:noto_sans_sc";
        }
        if (StringsKt.startsWith$default(reference, "open:", false, 2, (Object) null)) {
            return OpenFonts.INSTANCE.file(OpenFonts.INSTANCE.face(StringsKt.removePrefix(reference, (CharSequence) "open:")));
        }
        if (!StringsKt.startsWith$default(reference, "managed:", false, 2, (Object) null)) {
            return file(reference);
        }
        FontManager fontManager = FontManager.INSTANCE;
        FontManager.ImportedFont importedFontManaged = managed(reference);
        if (importedFontManaged != null) {
            return fontManager.file(importedFontManaged);
        }
        throw new IllegalArgumentException("字体已删除，请重新选择".toString());
    }

    /* JADX INFO: compiled from: FondantFiles.kt */
    @Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m444d2 = {"Lcom/example/xie/workbench/fondant/FondantFiles$FontEntry;", "", "reference", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReference", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class FontEntry {
        public static final int $stable = 0;
        private final String name;
        private final String reference;

        public static /* synthetic */ FontEntry copy$default(FontEntry fontEntry, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fontEntry.reference;
            }
            if ((i & 2) != 0) {
                str2 = fontEntry.name;
            }
            return fontEntry.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReference() {
            return this.reference;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final FontEntry copy(String reference, String name) {
            Intrinsics.checkNotNullParameter(reference, "reference");
            Intrinsics.checkNotNullParameter(name, "name");
            return new FontEntry(reference, name);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FontEntry)) {
                return false;
            }
            FontEntry fontEntry = (FontEntry) other;
            return Intrinsics.areEqual(this.reference, fontEntry.reference) && Intrinsics.areEqual(this.name, fontEntry.name);
        }

        public int hashCode() {
            return (this.reference.hashCode() * 31) + this.name.hashCode();
        }

        public String toString() {
            return "FontEntry(reference=" + this.reference + ", name=" + this.name + ")";
        }

        public FontEntry(String reference, String name) {
            Intrinsics.checkNotNullParameter(reference, "reference");
            Intrinsics.checkNotNullParameter(name, "name");
            this.reference = reference;
            this.name = name;
        }

        public final String getName() {
            return this.name;
        }

        public final String getReference() {
            return this.reference;
        }
    }

    public final Typeface typeface(String reference) {
        Intrinsics.checkNotNullParameter(reference, "reference");
        Typeface.Builder builder = new Typeface.Builder(fontFile(reference));
        FontManager.ImportedFont importedFontManaged = managed(reference);
        Typeface typefaceBuild = builder.setTtcIndex(importedFontManaged != null ? importedFontManaged.getFaceIndex() : 0).build();
        Intrinsics.checkNotNullExpressionValue(typefaceBuild, "build(...)");
        return typefaceBuild;
    }

    public final List<FontEntry> fonts() {
        String text$default;
        File[] fileArrListFiles = this.directory.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            Intrinsics.checkNotNull(file);
            if (Intrinsics.areEqual(FilesKt.getExtension(file), "ttf")) {
                arrayList.add(file);
            }
        }
        ArrayList<File> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (File file2 : arrayList2) {
            String name = file2.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            File file3 = new File(this.directory, file2.getName() + ".name");
            if (!file3.isFile()) {
                file3 = null;
            }
            if (file3 == null || (text$default = FilesKt.readText$default(file3, null, 1, null)) == null) {
                String name2 = file2.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                text$default = "导入字体 " + StringsKt.take(name2, 6);
            }
            arrayList3.add(new FontEntry(name, text$default));
        }
        ArrayList arrayList4 = arrayList3;
        List<OpenFonts.Face> faces = OpenFonts.INSTANCE.getFaces();
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(faces, 10));
        for (OpenFonts.Face face : faces) {
            arrayList5.add(new FontEntry("open:" + face.getId(), face.getName()));
        }
        ArrayList arrayList6 = arrayList5;
        List<FontManager.ImportedFont> listEntries = FontManager.INSTANCE.entries();
        ArrayList arrayList7 = new ArrayList();
        for (Object obj : listEntries) {
            if (!Intrinsics.areEqual(((FontManager.ImportedFont) obj).getFormat(), "gfont")) {
                arrayList7.add(obj);
            }
        }
        ArrayList<FontManager.ImportedFont> arrayList8 = arrayList7;
        ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList8, 10));
        for (FontManager.ImportedFont importedFont : arrayList8) {
            arrayList9.add(new FontEntry("managed:" + importedFont.getId(), importedFont.getName()));
        }
        return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) arrayList6, (Iterable) arrayList9), (Iterable) arrayList4);
    }

    /* JADX INFO: compiled from: FondantFiles.kt */
    @Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\bHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, m444d2 = {"Lcom/example/xie/workbench/fondant/FondantFiles$Imported;", "", "reference", "", "name", "pdf", "", "pages", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZI)V", "getReference", "()Ljava/lang/String;", "getName", "getPdf", "()Z", "getPages", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Imported {
        public static final int $stable = 0;
        private final String name;
        private final int pages;
        private final boolean pdf;
        private final String reference;

        public static /* synthetic */ Imported copy$default(Imported imported, String str, String str2, boolean z, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = imported.reference;
            }
            if ((i2 & 2) != 0) {
                str2 = imported.name;
            }
            if ((i2 & 4) != 0) {
                z = imported.pdf;
            }
            if ((i2 & 8) != 0) {
                i = imported.pages;
            }
            return imported.copy(str, str2, z, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReference() {
            return this.reference;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getPdf() {
            return this.pdf;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getPages() {
            return this.pages;
        }

        public final Imported copy(String reference, String name, boolean pdf, int pages) {
            Intrinsics.checkNotNullParameter(reference, "reference");
            Intrinsics.checkNotNullParameter(name, "name");
            return new Imported(reference, name, pdf, pages);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Imported)) {
                return false;
            }
            Imported imported = (Imported) other;
            return Intrinsics.areEqual(this.reference, imported.reference) && Intrinsics.areEqual(this.name, imported.name) && this.pdf == imported.pdf && this.pages == imported.pages;
        }

        public int hashCode() {
            return (((((this.reference.hashCode() * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.pdf)) * 31) + Integer.hashCode(this.pages);
        }

        public String toString() {
            return "Imported(reference=" + this.reference + ", name=" + this.name + ", pdf=" + this.pdf + ", pages=" + this.pages + ")";
        }

        public Imported(String reference, String name, boolean z, int i) {
            Intrinsics.checkNotNullParameter(reference, "reference");
            Intrinsics.checkNotNullParameter(name, "name");
            this.reference = reference;
            this.name = name;
            this.pdf = z;
            this.pages = i;
        }

        public final String getName() {
            return this.name;
        }

        public final int getPages() {
            return this.pages;
        }

        public final boolean getPdf() {
            return this.pdf;
        }

        public final String getReference() {
            return this.reference;
        }
    }

    public final File file(String reference) {
        Intrinsics.checkNotNullParameter(reference, "reference");
        if (!new Regex("[a-f0-9]{64}\\.(img|pdf|ttf)").matches(reference)) {
            throw new IllegalArgumentException("素材引用无效".toString());
        }
        File file = new File(this.directory, reference);
        if (file.isFile()) {
            return file;
        }
        throw new IllegalArgumentException("原素材已丢失，请重新导入".toString());
    }

    public static /* synthetic */ Imported import$default(FondantFiles fondantFiles, Context context, Uri uri, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return fondantFiles.m8628import(context, uri, z);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX INFO: renamed from: import, reason: not valid java name */
    public final Imported m8628import(Context context, Uri uri, boolean font) throws IOException {
        String lastPathSegment;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.directory.mkdirs();
        Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                lastPathSegment = cursor2.moveToFirst() ? cursor2.getString(0) : null;
                CloseableKt.closeFinally(cursor, null);
                if (lastPathSegment == null) {
                    lastPathSegment = uri.getLastPathSegment();
                    if (lastPathSegment == null) {
                        lastPathSegment = "导入素材";
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        } else {
            lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment == null) {
                lastPathSegment = "导入素材";
            }
        }
        File fileCreateTempFile = File.createTempFile("import-", ".tmp", this.directory);
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException("无法读取文件，请重新选择".toString());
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
                        int i = inputStream2.read(bArr);
                        if (i < 0) {
                            String str3 = lastPathSegment;
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(fileOutputStream, null);
                            Unit unit2 = Unit.INSTANCE;
                            CloseableKt.closeFinally(inputStream, null);
                            byte[] bArr2 = new byte[4];
                            FileInputStream fileInputStream = new FileInputStream(fileCreateTempFile);
                            try {
                                fileInputStream.read(bArr2);
                                CloseableKt.closeFinally(fileInputStream, null);
                                byte[] bytes = "%PDF".getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                boolean zEquals = Arrays.equals(bArr2, bytes);
                                if (font) {
                                    str = "ttf";
                                } else {
                                    str = zEquals ? "pdf" : "img";
                                }
                                Ref.IntRef intRef = new Ref.IntRef();
                                intRef.element = 1;
                                if (font) {
                                    str2 = str3;
                                    if (!StringsKt.endsWith(str2, ".ttf", true)) {
                                        throw new IllegalArgumentException("请选择 TTF 字体".toString());
                                    }
                                    new FondantFontCoverage(fileCreateTempFile, 0, 2, null);
                                    Typeface.createFromFile(fileCreateTempFile);
                                } else {
                                    str2 = str3;
                                    if (zEquals) {
                                        PdfRenderer pdfRenderer = new PdfRenderer(ParcelFileDescriptor.open(fileCreateTempFile, 268435456));
                                        try {
                                            intRef.element = pdfRenderer.getPageCount();
                                            if (1 > intRef.element || intRef.element >= 10001) {
                                                throw new IllegalArgumentException("PDF 页数无效".toString());
                                            }
                                            Unit unit3 = Unit.INSTANCE;
                                            AutoCloseableKt.closeFinally(pdfRenderer, null);
                                        } catch (Throwable th3) {
                                            try {
                                                throw th3;
                                            } catch (Throwable th4) {
                                                AutoCloseableKt.closeFinally(pdfRenderer, th3);
                                                throw th4;
                                            }
                                        }
                                    } else {
                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                        options.inJustDecodeBounds = true;
                                        BitmapFactory.decodeFile(fileCreateTempFile.getPath(), options);
                                        if (options.outWidth <= 0 || options.outHeight <= 0) {
                                            throw new IllegalArgumentException("无法读取图片，请选择图片或 PDF".toString());
                                        }
                                    }
                                }
                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                FileInputStream fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                try {
                                    FileInputStream fileInputStream3 = fileInputStream2;
                                    byte[] bArr3 = new byte[65536];
                                    while (true) {
                                        int i2 = fileInputStream3.read(bArr3);
                                        if (i2 < 0) {
                                            break;
                                        }
                                        messageDigest.update(bArr3, 0, i2);
                                        fileCreateTempFile.delete();
                                        throw th;
                                    }
                                    Unit unit4 = Unit.INSTANCE;
                                    CloseableKt.closeFinally(fileInputStream2, null);
                                    byte[] bArrDigest = messageDigest.digest();
                                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                                    String str4 = ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.xie.workbench.fondant.FondantFiles$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return FondantFiles.import$lambda$22(((Byte) obj).byteValue());
                                        }
                                    }, 30, (Object) null) + "." + str;
                                    File file = new File(this.directory, str4);
                                    if (!file.exists() && !fileCreateTempFile.renameTo(file)) {
                                        throw new IllegalStateException("无法保存原素材".toString());
                                    }
                                    if (font) {
                                        FilesKt.writeText$default(new File(this.directory, str4 + ".name"), StringsKt.removeSuffix(str2, (CharSequence) ".ttf"), null, 2, null);
                                    }
                                    Imported imported = new Imported(str4, str2, zEquals, intRef.element);
                                    fileCreateTempFile.delete();
                                    return imported;
                                } catch (Throwable th5) {
                                    try {
                                        throw th5;
                                    } catch (Throwable th6) {
                                        CloseableKt.closeFinally(fileInputStream2, th5);
                                        throw th6;
                                    }
                                }
                            } catch (Throwable th7) {
                                try {
                                    throw th7;
                                } catch (Throwable th8) {
                                    CloseableKt.closeFinally(fileInputStream, th7);
                                    throw th8;
                                }
                            }
                        }
                        String str5 = lastPathSegment;
                        j += (long) i;
                        if (j > 67108864) {
                            throw new IllegalArgumentException("文件不能超过64 MB".toString());
                        }
                        fileOutputStream2.write(bArr, 0, i);
                        lastPathSegment = str5;
                    }
                } catch (Throwable th9) {
                    try {
                        throw th9;
                    } catch (Throwable th10) {
                        CloseableKt.closeFinally(fileOutputStream, th9);
                        throw th10;
                    }
                }
            } catch (Throwable th11) {
                try {
                    throw th11;
                } catch (Throwable th12) {
                    CloseableKt.closeFinally(inputStream, th11);
                    throw th12;
                }
            }
        } catch (Throwable th13) {
            fileCreateTempFile.delete();
            throw th13;
        }
    }

    static final CharSequence import$lambda$22(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final Bitmap bitmap(EditorDraft draft) throws Exception {
        Intrinsics.checkNotNullParameter(draft, "draft");
        FondantWorkspace fondant = draft.getFondant();
        if (fondant.getSource().length() == 0) {
            return renderText(draft);
        }
        File file = file(fondant.getSource());
        if (fondant.getPdf()) {
            PdfRenderer pdfRenderer = new PdfRenderer(ParcelFileDescriptor.open(file, 268435456));
            try {
                PdfRenderer pdfRenderer2 = pdfRenderer;
                int pageCount = pdfRenderer2.getPageCount();
                int sourcePage = fondant.getSourcePage();
                if (sourcePage < 0 || sourcePage >= pageCount) {
                    throw new IllegalArgumentException("PDF 页码无效".toString());
                }
                PdfRenderer.Page pageOpenPage = pdfRenderer2.openPage(fondant.getSourcePage());
                try {
                    PdfRenderer.Page page = pageOpenPage;
                    float fCoerceAtLeast = RangesKt.coerceAtLeast(Math.min(4096.0f / Math.max(page.getWidth(), page.getHeight()), Math.min((draft.getParameters().getWidth() * 10.0f) / page.getWidth(), (draft.getParameters().getHeight() * 10.0f) / page.getHeight())), 0.01f);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(1, MathKt.roundToInt(page.getWidth() * fCoerceAtLeast)), Math.max(1, MathKt.roundToInt(page.getHeight() * fCoerceAtLeast)), Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.eraseColor(-1);
                    page.render(bitmapCreateBitmap, null, null, 2);
                    Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "apply(...)");
                    AutoCloseableKt.closeFinally(pageOpenPage, null);
                    AutoCloseableKt.closeFinally(pdfRenderer, null);
                    Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "use(...)");
                    return bitmapCreateBitmap;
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
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(file), new ImageDecoder.OnHeaderDecodedListener() { // from class: com.example.xie.workbench.fondant.FondantFiles$$ExternalSyntheticLambda2
            @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
            public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                FondantFiles.bitmap$lambda$28(imageDecoder, imageInfo, source);
            }
        });
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeBitmap, "decodeBitmap(...)");
        try {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapDecodeBitmap.getWidth(), bitmapDecodeBitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap2);
            canvas.drawColor(-1);
            canvas.drawBitmap(bitmapDecodeBitmap, 0.0f, 0.0f, (Paint) null);
            Intrinsics.checkNotNull(bitmapCreateBitmap2);
            return bitmapCreateBitmap2;
        } finally {
            bitmapDecodeBitmap.recycle();
        }
    }

    static final void bitmap$lambda$28(ImageDecoder decoder, ImageDecoder.ImageInfo info, ImageDecoder.Source source) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(source, "<unused var>");
        decoder.setAllocator(1);
        float fMin = Math.min(1.0f, 4096.0f / Math.max(info.getSize().getWidth(), info.getSize().getHeight()));
        decoder.setTargetSize(Math.max(1, MathKt.roundToInt(info.getSize().getWidth() * fMin)), Math.max(1, MathKt.roundToInt(info.getSize().getHeight() * fMin)));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0080  */
    /* JADX WARN: Code duplicated, block: B:18:0x0094  */
    /* JADX WARN: Code duplicated, block: B:19:0x0099  */
    public final Bitmap renderText(EditorDraft draft) {
        FondantFontCoverage fondantFontCoverage;
        FontManager.ImportedFont importedFontManaged;
        int faceIndex;
        Intrinsics.checkNotNullParameter(draft, "draft");
        FondantWorkspace fondantWorkspaceValidate = draft.getFondant().validate();
        if (StringsKt.isBlank(draft.getText())) {
            throw new IllegalArgumentException("请输入要生成的文字".toString());
        }
        PageParameters parameters = draft.getParameters();
        float fMin = Math.min(10.0f, 4096.0f / Math.max(parameters.getWidth(), parameters.getHeight()));
        Paint paint = new Paint(1);
        paint.setTypeface(typeface(fondantWorkspaceValidate.getFont()));
        paint.setTextSize((fondantWorkspaceValidate.getFontSize() * fMin) / 10.0f);
        paint.setColor(-16777216);
        if (fondantWorkspaceValidate.getItalic()) {
            paint.setTextSkewX(-0.22f);
        }
        Pair<String, FondantFontCoverage> pair = this.cachedCoverage;
        int i = 0;
        if (pair == null) {
            File fileFontFile = fontFile(fondantWorkspaceValidate.getFont());
            importedFontManaged = managed(fondantWorkspaceValidate.getFont());
            if (importedFontManaged != null) {
                faceIndex = importedFontManaged.getFaceIndex();
            } else {
                faceIndex = 0;
            }
            fondantFontCoverage = new FondantFontCoverage(fileFontFile, faceIndex);
            this.cachedCoverage = TuplesKt.m451to(fondantWorkspaceValidate.getFont(), fondantFontCoverage);
        } else {
            if (!Intrinsics.areEqual(pair.getFirst(), fondantWorkspaceValidate.getFont())) {
                pair = null;
            }
            if (pair == null || (fondantFontCoverage = pair.getSecond()) == null) {
                File fileFontFile2 = fontFile(fondantWorkspaceValidate.getFont());
                importedFontManaged = managed(fondantWorkspaceValidate.getFont());
                if (importedFontManaged != null) {
                    faceIndex = importedFontManaged.getFaceIndex();
                } else {
                    faceIndex = 0;
                }
                fondantFontCoverage = new FondantFontCoverage(fileFontFile2, faceIndex);
                this.cachedCoverage = TuplesKt.m451to(fondantWorkspaceValidate.getFont(), fondantFontCoverage);
            }
        }
        List<Integer> listMissing = fondantFontCoverage.missing(draft.getText());
        if (!listMissing.isEmpty()) {
            throw new IllegalArgumentException(("字体缺字：" + CollectionsKt.joinToString$default(CollectionsKt.take(CollectionsKt.distinct(listMissing), 20), "", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.fondant.FondantFiles$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FondantFiles.renderText$lambda$36$lambda$35(((Integer) obj).intValue());
                }
            }, 30, null)).toString());
        }
        Path path = new Path();
        float fMax = Math.max(0.1f * fMin, Math.max(paint.getTextSize(), paint.getFontSpacing()) + (fondantWorkspaceValidate.getLineSpacing() * fMin));
        for (Object obj : StringsKt.split$default((CharSequence) StringsKt.replace$default(StringsKt.replace$default(draft.getText(), "\r\n", "\n", false, 4, (Object) null), '\r', '\n', false, 4, (Object) null), new char[]{'\n'}, false, 0, 6, (Object) null)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            if (str.length() > 0) {
                Path path2 = new Path();
                paint.getTextPath(str, 0, str.length(), 0.0f, i * fMax, path2);
                path.addPath(path2);
            }
            i = i2;
        }
        if (fondantWorkspaceValidate.getBold() && fondantWorkspaceValidate.getBoldAmount() > 0.0f) {
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            paint.setStrokeWidth(fondantWorkspaceValidate.getBoldAmount() * fMin);
            paint.setStrokeJoin(Paint.Join.ROUND);
            Path path3 = new Path();
            paint.getFillPath(path, path3);
            path.set(path3);
            paint.setStyle(Paint.Style.FILL);
        }
        if (path.isEmpty()) {
            throw new IllegalArgumentException("文字没有可用轮廓".toString());
        }
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        float f = 10.0f * fMin;
        if (rectF.width() > (parameters.getWidth() * fMin) - f || rectF.height() > (parameters.getHeight() * fMin) - f) {
            throw new IllegalArgumentException("文字超出页面，请减小字号或减少文字".toString());
        }
        int iCeil = (int) Math.ceil(parameters.getWidth() * fMin);
        int iCeil2 = (int) Math.ceil(parameters.getHeight() * fMin);
        path.offset(((iCeil - rectF.width()) / 2.0f) - rectF.left, ((iCeil2 - rectF.height()) / 2.0f) - rectF.top);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        canvas.drawPath(path, paint);
        return bitmapCreateBitmap;
    }

    static final CharSequence renderText$lambda$36$lambda$35(int i) {
        char[] chars = Character.toChars(i);
        Intrinsics.checkNotNullExpressionValue(chars, "toChars(...)");
        return new String(chars);
    }
}
