package com.example.xie.workbench.fondant;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.pdf.PdfRenderer;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.FontManager;
import com.example.xie.workbench.OpenFonts;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.p010io.FilesKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: FondantFiles.kt */
@Metadata(m443d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0002!\"B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\bH\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\bJ\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u000e\u0010\u0013\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\bJ \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, m444d2 = {"Lcom/example/xie/workbench/fondant/FondantFiles;", "", "directory", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "cachedCoverage", "Lkotlin/Pair;", "", "Lcom/example/xie/workbench/fondant/FondantFontCoverage;", "managed", "Lcom/example/xie/workbench/FontManager$ImportedFont;", "reference", "fontFile", "typeface", "Landroid/graphics/Typeface;", "fonts", "", "Lcom/example/xie/workbench/fondant/FondantFiles$FontEntry;", "file", "import", "Lcom/example/xie/workbench/fondant/FondantFiles$Imported;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "font", "", "bitmap", "Landroid/graphics/Bitmap;", "draft", "Lcom/example/xie/workbench/EditorDraft;", "renderText", "FontEntry", "Imported", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class FondantFiles {
    public static final int $stable = 8;
    private Pair<String, FondantFontCoverage> cachedCoverage;
    private final File directory;

    public FondantFiles(File directory) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        this.directory = directory;
    }

    private final FontManager.ImportedFont managed(String reference) {
        Object obj;
        Iterator<T> it = FontManager.INSTANCE.entries().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            FontManager.ImportedFont importedFont = (FontManager.ImportedFont) obj;
            if (Intrinsics.areEqual(reference, "managed:" + importedFont.getId()) && !Intrinsics.areEqual(importedFont.getFormat(), "gfont")) {
                break;
            }
        }
        return (FontManager.ImportedFont) obj;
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
        FontManager.ImportedFont managed = managed(reference);
        if (managed != null) {
            return fontManager.file(managed);
        }
        throw new IllegalArgumentException("字体已删除，请重新选择".toString());
    }

    /* compiled from: FondantFiles.kt */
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

        /* renamed from: component1, reason: from getter */
        public final String getReference() {
            return this.reference;
        }

        /* renamed from: component2, reason: from getter */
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
        FontManager.ImportedFont managed = managed(reference);
        Typeface build = builder.setTtcIndex(managed != null ? managed.getFaceIndex() : 0).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    public final List<FontEntry> fonts() {
        String str;
        File[] listFiles = this.directory.listFiles();
        if (listFiles == null) {
            listFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : listFiles) {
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
            if (file3 == null || (str = FilesKt.readText$default(file3, null, 1, null)) == null) {
                String name2 = file2.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                str = "导入字体 " + StringsKt.take(name2, 6);
            }
            arrayList3.add(new FontEntry(name, str));
        }
        ArrayList arrayList4 = arrayList3;
        List<OpenFonts.Face> faces = OpenFonts.INSTANCE.getFaces();
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(faces, 10));
        for (OpenFonts.Face face : faces) {
            arrayList5.add(new FontEntry("open:" + face.getId(), face.getName()));
        }
        ArrayList arrayList6 = arrayList5;
        List<FontManager.ImportedFont> entries = FontManager.INSTANCE.entries();
        ArrayList arrayList7 = new ArrayList();
        for (Object obj : entries) {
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

    /* compiled from: FondantFiles.kt */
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

        /* renamed from: component1, reason: from getter */
        public final String getReference() {
            return this.reference;
        }

        /* renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getPdf() {
            return this.pdf;
        }

        /* renamed from: component4, reason: from getter */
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

    /* JADX WARN: Code restructure failed: missing block: B:100:0x015e, code lost:
    
        if (r11.outWidth <= 0) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0162, code lost:
    
        if (r11.outHeight <= 0) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0229, code lost:
    
        throw new java.lang.IllegalArgumentException("无法读取图片，请选择图片或 PDF".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00dd, code lost:
    
        if (r2 == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x00df, code lost:
    
        r3 = "pdf";
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x00e2, code lost:
    
        r3 = "img";
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x022a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x022c, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x022d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0231, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a5, code lost:
    
        r16 = r4;
        r3 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00aa, code lost:
    
        kotlin.p010io.CloseableKt.closeFinally(r6, null);
        r3 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00af, code lost:
    
        kotlin.p010io.CloseableKt.closeFinally(r2, null);
        r2 = new byte[4];
        r3 = new java.io.FileInputStream(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bc, code lost:
    
        r3.read(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c3, code lost:
    
        kotlin.p010io.CloseableKt.closeFinally(r3, null);
        r3 = "%PDF".getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "getBytes(...)");
        r2 = java.util.Arrays.equals(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d7, code lost:
    
        if (r28 == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d9, code lost:
    
        r3 = "ttf";
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e4, code lost:
    
        r4 = new kotlin.jvm.internal.Ref.IntRef();
        r4.element = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ee, code lost:
    
        if (r28 == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f0, code lost:
    
        r7 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f6, code lost:
    
        if (kotlin.text.StringsKt.endsWith(r7, ".ttf", true) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f8, code lost:
    
        new com.example.xie.workbench.fondant.FondantFontCoverage(r1, 0, 2, null);
        android.graphics.Typeface.createFromFile(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0164, code lost:
    
        r8 = java.security.MessageDigest.getInstance("SHA-256");
        r11 = new java.io.FileInputStream(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0171, code lost:
    
        r12 = r11;
        r10 = new byte[65536];
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0176, code lost:
    
        r13 = r12.read(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x017a, code lost:
    
        if (r13 < 0) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x017c, code lost:
    
        r8.update(r10, 0, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0180, code lost:
    
        r9 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0183, code lost:
    
        kotlin.p010io.CloseableKt.closeFinally(r11, null);
        r8 = r8.digest();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, "digest(...)");
        r3 = kotlin.collections.ArraysKt.joinToString$default(r8, (java.lang.CharSequence) "", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new com.example.xie.workbench.fondant.FondantFiles$$ExternalSyntheticLambda1(), 30, (java.lang.Object) null) + "." + r3;
        r8 = new java.io.File(r25.directory, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01ce, code lost:
    
        if (r8.exists() != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01d4, code lost:
    
        if (r1.renameTo(r8) == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01e3, code lost:
    
        throw new java.lang.IllegalStateException("无法保存原素材".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01e4, code lost:
    
        if (r28 == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01e6, code lost:
    
        kotlin.p010io.FilesKt.writeText$default(new java.io.File(r25.directory, r3 + ".name"), kotlin.text.StringsKt.removeSuffix(r7, (java.lang.CharSequence) ".ttf"), null, 2, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0214, code lost:
    
        return new com.example.xie.workbench.fondant.FondantFiles.Imported(r3, r7, r2, r4.element);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0215, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x010e, code lost:
    
        throw new java.lang.IllegalArgumentException("请选择 TTF 字体".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x010f, code lost:
    
        r7 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0111, code lost:
    
        if (r2 == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0113, code lost:
    
        r11 = new android.graphics.pdf.PdfRenderer(android.os.ParcelFileDescriptor.open(r1, 268435456));
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0120, code lost:
    
        r4.element = r11.getPageCount();
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x012b, code lost:
    
        if (1 > r4.element) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0131, code lost:
    
        if (r4.element >= 10001) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0133, code lost:
    
        r8 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0136, code lost:
    
        kotlin.jdk7.AutoCloseableKt.closeFinally(r11, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0145, code lost:
    
        throw new java.lang.IllegalArgumentException("PDF 页数无效".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0146, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x014e, code lost:
    
        r11 = new android.graphics.BitmapFactory.Options();
        r11.inJustDecodeBounds = true;
        android.graphics.BitmapFactory.decodeFile(r1.getPath(), r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0040, code lost:
    
        if (r4 == null) goto L19;
     */
    /* renamed from: import, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.example.xie.workbench.fondant.FondantFiles.Imported m8628import(android.content.Context r26, android.net.Uri r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fondant.FondantFiles.m8628import(android.content.Context, android.net.Uri, boolean):com.example.xie.workbench.fondant.FondantFiles$Imported");
    }

    static final CharSequence import$lambda$22(byte b) {
        String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final Bitmap bitmap(EditorDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        FondantWorkspace fondant = draft.getFondant();
        if (fondant.getSource().length() == 0) {
            return renderText(draft);
        }
        File file = file(fondant.getSource());
        if (fondant.getPdf()) {
            PdfRenderer.Page pdfRenderer = new PdfRenderer(ParcelFileDescriptor.open(file, 268435456));
            try {
                PdfRenderer pdfRenderer2 = pdfRenderer;
                int pageCount = pdfRenderer2.getPageCount();
                int sourcePage = fondant.getSourcePage();
                if (sourcePage < 0 || sourcePage >= pageCount) {
                    throw new IllegalArgumentException("PDF 页码无效".toString());
                }
                pdfRenderer = pdfRenderer2.openPage(fondant.getSourcePage());
                try {
                    float coerceAtLeast = RangesKt.coerceAtLeast(Math.min(4096.0f / Math.max(r0.getWidth(), r0.getHeight()), Math.min((draft.getParameters().getWidth() * 10.0f) / r0.getWidth(), (draft.getParameters().getHeight() * 10.0f) / r0.getHeight())), 0.01f);
                    Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, MathKt.roundToInt(r0.getWidth() * coerceAtLeast)), Math.max(1, MathKt.roundToInt(r0.getHeight() * coerceAtLeast)), Bitmap.Config.ARGB_8888);
                    createBitmap.eraseColor(-1);
                    pdfRenderer.render(createBitmap, null, null, 2);
                    Intrinsics.checkNotNullExpressionValue(createBitmap, "apply(...)");
                    AutoCloseableKt.closeFinally(pdfRenderer, null);
                    AutoCloseableKt.closeFinally(pdfRenderer, null);
                    Intrinsics.checkNotNullExpressionValue(createBitmap, "use(...)");
                    return createBitmap;
                } finally {
                }
            } finally {
            }
        } else {
            Bitmap decodeBitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(file), new ImageDecoder.OnHeaderDecodedListener() { // from class: com.example.xie.workbench.fondant.FondantFiles$$ExternalSyntheticLambda2
                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    FondantFiles.bitmap$lambda$28(imageDecoder, imageInfo, source);
                }
            });
            Intrinsics.checkNotNullExpressionValue(decodeBitmap, "decodeBitmap(...)");
            try {
                Bitmap createBitmap2 = Bitmap.createBitmap(decodeBitmap.getWidth(), decodeBitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap2);
                canvas.drawColor(-1);
                canvas.drawBitmap(decodeBitmap, 0.0f, 0.0f, (Paint) null);
                Intrinsics.checkNotNull(createBitmap2);
                return createBitmap2;
            } finally {
                decodeBitmap.recycle();
            }
        }
    }

    static final void bitmap$lambda$28(ImageDecoder decoder, ImageDecoder.ImageInfo info, ImageDecoder.Source source) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(source, "<unused var>");
        decoder.setAllocator(1);
        float min = Math.min(1.0f, 4096.0f / Math.max(info.getSize().getWidth(), info.getSize().getHeight()));
        decoder.setTargetSize(Math.max(1, MathKt.roundToInt(info.getSize().getWidth() * min)), Math.max(1, MathKt.roundToInt(info.getSize().getHeight() * min)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x007e, code lost:
    
        if (r7 != null) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap renderText(com.example.xie.workbench.EditorDraft r28) {
        /*
            Method dump skipped, instructions count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fondant.FondantFiles.renderText(com.example.xie.workbench.EditorDraft):android.graphics.Bitmap");
    }

    static final CharSequence renderText$lambda$36$lambda$35(int i) {
        char[] chars = Character.toChars(i);
        Intrinsics.checkNotNullExpressionValue(chars, "toChars(...)");
        return new String(chars);
    }
}
