package com.example.xie.workbench;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.AtomicFile;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.core.view.PointerIconCompat;
import com.example.xie.workbench.writing.GfontData;
import com.example.xie.workbench.writing.GfontGlyph;
import com.example.xie.workbench.writing.GfontReader;
import com.example.xie.workbench.writing.GfontWriter;
import com.example.xie.workbench.writing.GlyphGeometry;
import com.example.xie.workbench.writing.PenStroke;
import com.example.xie.workbench.writing.SfntFontInfo;
import com.example.xie.workbench.writing.UserCursiveProfile;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.p010io.FilesKt;
import kotlin.p010io.TextStreamsKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;
import org.opencv.imgcodecs.Imgcodecs;

/* JADX INFO: compiled from: FontManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0089\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f*\u0001\f\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001HB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u001cJ\u000e\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001f\u001a\u00020\bJ\u000e\u0010 \u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\tJ)\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001c0\"2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u001c2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\bJ\u0010\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010\u001f\u001a\u00020\bJ\u000e\u0010,\u001a\u00020-2\u0006\u0010\u001f\u001a\u00020\bJ\u0016\u0010.\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010/\u001a\u00020-J\u000e\u00100\u001a\u0002012\u0006\u0010\u001f\u001a\u00020\bJL\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\b2\u0018\u00105\u001a\u0014\u0012\u0004\u0012\u000207\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u001c062\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u00109\u001a\b\u0012\u0004\u0012\u00020\u00180:J7\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\b2\u0006\u0010=\u001a\u00020\b2\u0018\u00105\u001a\u0014\u0012\u0004\u0012\u000207\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u001c06H\u0000¢\u0006\u0002\b>JZ\u0010?\u001a\u00020\t2\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\b2\u0018\u00105\u001a\u0014\u0012\u0004\u0012\u000207\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u001c062\b\u0010@\u001a\u0004\u0018\u00010\t2\u0006\u0010A\u001a\u00020\b2\u0006\u0010B\u001a\u0002012\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00180:H\u0002J \u0010C\u001a\u0014\u0012\u0004\u0012\u000207\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u001c062\u0006\u0010\u001f\u001a\u00020\bJ\u0010\u0010D\u001a\u00020\b2\u0006\u0010E\u001a\u00020\bH\u0002J\b\u0010F\u001a\u00020\u0018H\u0002J\u0010\u0010G\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u0005H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006I"}, m444d2 = {"Lcom/example/xie/workbench/FontManager;", "", "<init>", "()V", "root", "Ljava/io/File;", "imported", "Ljava/util/LinkedHashMap;", "", "Lcom/example/xie/workbench/FontManager$ImportedFont;", "Lkotlin/collections/LinkedHashMap;", "cache", "com/example/xie/workbench/FontManager$cache$1", "Lcom/example/xie/workbench/FontManager$cache$1;", "<set-?>", "", "revision", "getRevision", "()I", "setRevision", "(I)V", "revision$delegate", "Landroidx/compose/runtime/MutableIntState;", "initialize", "", "context", "Landroid/content/Context;", "entries", "", "reload", "entry", "name", "file", "import", "Lkotlin/Result;", "uri", "Landroid/net/Uri;", "import-gIAlu-s", "(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/Object;", "input", "Ljava/io/InputStream;", "originalName", "data", "Lcom/example/xie/workbench/writing/GfontData;", "cursiveSamples", "Lorg/json/JSONArray;", "saveCursive", "samples", "remove", "", "saveRecorded", "fontName", "author", "glyphs", "", "", "Lcom/example/xie/workbench/writing/PenStroke;", "cancelCheck", "Lkotlin/Function0;", "saveFormula", "projectId", "profileName", "saveFormula$app", "saveGfont", "previous", "id", "editable", "recordedGlyphs", "uniqueName", "base", "persist", "hash", "ImportedFont", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class FontManager {
    private static File root;
    public static final FontManager INSTANCE = new FontManager();
    private static final LinkedHashMap<String, ImportedFont> imported = new LinkedHashMap<>();
    private static final FontManager$cache$1 cache = new FontManager$cache$1();

    /* JADX INFO: renamed from: revision$delegate, reason: from kotlin metadata */
    private static final MutableIntState revision = SnapshotIntStateKt.mutableIntStateOf(0);
    public static final int $stable = 8;

    private FontManager() {
    }

    /* JADX INFO: compiled from: FontManager.kt */
    @Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u001e\u001a\n  *\u0004\u0018\u00010\u001f0\u001fJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003Jm\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010,\u001a\u00020\u000e2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\bHÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00060"}, m444d2 = {"Lcom/example/xie/workbench/FontManager$ImportedFont;", "", "name", "", "id", "fileName", "format", "glyphCount", "", "fontName", "author", "faceIndex", "sha256", "editable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Z)V", "getName", "()Ljava/lang/String;", "getId", "getFileName", "getFormat", "getGlyphCount", "()I", "getFontName", "getAuthor", "getFaceIndex", "getSha256", "getEditable", "()Z", "json", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class ImportedFont {
        public static final int $stable = 0;
        private final String author;
        private final boolean editable;
        private final int faceIndex;
        private final String fileName;
        private final String fontName;
        private final String format;
        private final int glyphCount;
        private final String id;
        private final String name;
        private final String sha256;

        public static /* synthetic */ ImportedFont copy$default(ImportedFont importedFont, String str, String str2, String str3, String str4, int i, String str5, String str6, int i2, String str7, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = importedFont.name;
            }
            if ((i3 & 2) != 0) {
                str2 = importedFont.id;
            }
            if ((i3 & 4) != 0) {
                str3 = importedFont.fileName;
            }
            if ((i3 & 8) != 0) {
                str4 = importedFont.format;
            }
            if ((i3 & 16) != 0) {
                i = importedFont.glyphCount;
            }
            if ((i3 & 32) != 0) {
                str5 = importedFont.fontName;
            }
            if ((i3 & 64) != 0) {
                str6 = importedFont.author;
            }
            if ((i3 & 128) != 0) {
                i2 = importedFont.faceIndex;
            }
            if ((i3 & 256) != 0) {
                str7 = importedFont.sha256;
            }
            if ((i3 & 512) != 0) {
                z = importedFont.editable;
            }
            String str8 = str7;
            boolean z2 = z;
            String str9 = str6;
            int i4 = i2;
            int i5 = i;
            String str10 = str5;
            return importedFont.copy(str, str2, str3, str4, i5, str10, str9, i4, str8, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getEditable() {
            return this.editable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFileName() {
            return this.fileName;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getFormat() {
            return this.format;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getGlyphCount() {
            return this.glyphCount;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getFontName() {
            return this.fontName;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getAuthor() {
            return this.author;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getFaceIndex() {
            return this.faceIndex;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getSha256() {
            return this.sha256;
        }

        public final ImportedFont copy(String name, String id, String fileName, String format, int glyphCount, String fontName, String author, int faceIndex, String sha256, boolean editable) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(fontName, "fontName");
            Intrinsics.checkNotNullParameter(author, "author");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            return new ImportedFont(name, id, fileName, format, glyphCount, fontName, author, faceIndex, sha256, editable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImportedFont)) {
                return false;
            }
            ImportedFont importedFont = (ImportedFont) other;
            return Intrinsics.areEqual(this.name, importedFont.name) && Intrinsics.areEqual(this.id, importedFont.id) && Intrinsics.areEqual(this.fileName, importedFont.fileName) && Intrinsics.areEqual(this.format, importedFont.format) && this.glyphCount == importedFont.glyphCount && Intrinsics.areEqual(this.fontName, importedFont.fontName) && Intrinsics.areEqual(this.author, importedFont.author) && this.faceIndex == importedFont.faceIndex && Intrinsics.areEqual(this.sha256, importedFont.sha256) && this.editable == importedFont.editable;
        }

        public int hashCode() {
            return (((((((((((((((((this.name.hashCode() * 31) + this.id.hashCode()) * 31) + this.fileName.hashCode()) * 31) + this.format.hashCode()) * 31) + Integer.hashCode(this.glyphCount)) * 31) + this.fontName.hashCode()) * 31) + this.author.hashCode()) * 31) + Integer.hashCode(this.faceIndex)) * 31) + this.sha256.hashCode()) * 31) + Boolean.hashCode(this.editable);
        }

        public String toString() {
            return "ImportedFont(name=" + this.name + ", id=" + this.id + ", fileName=" + this.fileName + ", format=" + this.format + ", glyphCount=" + this.glyphCount + ", fontName=" + this.fontName + ", author=" + this.author + ", faceIndex=" + this.faceIndex + ", sha256=" + this.sha256 + ", editable=" + this.editable + ")";
        }

        public ImportedFont(String name, String id, String fileName, String format, int i, String fontName, String author, int i2, String sha256, boolean z) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(fontName, "fontName");
            Intrinsics.checkNotNullParameter(author, "author");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            this.name = name;
            this.id = id;
            this.fileName = fileName;
            this.format = format;
            this.glyphCount = i;
            this.fontName = fontName;
            this.author = author;
            this.faceIndex = i2;
            this.sha256 = sha256;
            this.editable = z;
        }

        public /* synthetic */ ImportedFont(String str, String str2, String str3, String str4, int i, String str5, String str6, int i2, String str7, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, (i3 & 16) != 0 ? 0 : i, (i3 & 32) != 0 ? str : str5, (i3 & 64) != 0 ? "" : str6, (i3 & 128) != 0 ? 0 : i2, (i3 & 256) != 0 ? "" : str7, (i3 & 512) != 0 ? false : z);
        }

        public final String getFileName() {
            return this.fileName;
        }

        public final String getFormat() {
            return this.format;
        }

        public final int getGlyphCount() {
            return this.glyphCount;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getAuthor() {
            return this.author;
        }

        public final boolean getEditable() {
            return this.editable;
        }

        public final int getFaceIndex() {
            return this.faceIndex;
        }

        public final String getFontName() {
            return this.fontName;
        }

        public final String getSha256() {
            return this.sha256;
        }

        public final JSONObject json() {
            return new JSONObject().put("name", this.name).put("id", this.id).put("fileName", this.fileName).put("format", this.format).put("glyphCount", this.glyphCount).put("fontName", this.fontName).put("author", this.author).put("faceIndex", this.faceIndex).put("sha256", this.sha256).put("editable", this.editable);
        }
    }

    private final void setRevision(int i) {
        revision.setIntValue(i);
    }

    public final int getRevision() {
        return revision.getIntValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v1 */
    public final synchronized void initialize(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        File canonicalFile = new File(context.getFilesDir(), "font-manager").getCanonicalFile();
        if (Intrinsics.areEqual(root, canonicalFile)) {
            return;
        }
        root = canonicalFile;
        imported.clear();
        cache.clear();
        Object obj = null;
        try {
            AtomicFile atomicFile = new AtomicFile(new File(canonicalFile, "fonts.json"));
            try {
                if (atomicFile.getBaseFile().exists() || new File(canonicalFile, "fonts.json.bak").exists()) {
                    FileInputStream fileInputStreamOpenRead = atomicFile.openRead();
                    Intrinsics.checkNotNullExpressionValue(fileInputStreamOpenRead, "openRead(...)");
                    Reader inputStreamReader = new InputStreamReader(fileInputStreamOpenRead, Charsets.UTF_8);
                    BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                    try {
                        String text = TextStreamsKt.readText(bufferedReader);
                        CloseableKt.closeFinally(bufferedReader, null);
                        JSONArray jSONArray = new JSONArray(text);
                        int length = jSONArray.length();
                        int i2 = 0;
                        while (i2 < length) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i2);
                            String string = jSONObject.getString("name");
                            Intrinsics.checkNotNull(string);
                            String string2 = jSONObject.getString("id");
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            String string3 = jSONObject.getString("fileName");
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            String string4 = jSONObject.getString("format");
                            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                            int iOptInt = jSONObject.optInt("glyphCount");
                            String strOptString = jSONObject.optString("fontName", string);
                            Object obj2 = obj;
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            String strOptString2 = jSONObject.optString("author");
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                            int iOptInt2 = jSONObject.optInt("faceIndex");
                            String strOptString3 = jSONObject.optString("sha256");
                            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                            ImportedFont importedFont = new ImportedFont(string, string2, string3, string4, iOptInt, strOptString, strOptString2, iOptInt2, strOptString3, jSONObject.optBoolean("editable"));
                            if (!new Regex("[A-Za-z0-9_-]{1,64}").matches(importedFont.getId()) || !SetsKt.setOf((Object[]) new String[]{"ttf", "otf", "ttc", "gfont"}).contains(importedFont.getFormat())) {
                                throw new IllegalArgumentException("字体库记录损坏".toString());
                            }
                            if (INSTANCE.file(importedFont).isFile()) {
                                imported.put(string, importedFont);
                            }
                            i2++;
                            obj = obj2;
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(bufferedReader, th);
                            throw th2;
                        }
                    }
                }
                File[] fileArrListFiles = canonicalFile.listFiles();
                if (fileArrListFiles == null) {
                    i = 0;
                    fileArrListFiles = new File[0];
                } else {
                    i = 0;
                }
                ArrayList arrayList = new ArrayList();
                int length2 = fileArrListFiles.length;
                for (int i3 = i; i3 < length2; i3++) {
                    File file = fileArrListFiles[i3];
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (new Regex("[a-f0-9]{32}\\.(gfont|ttf|otf|ttc)").matches(name)) {
                        Collection<ImportedFont> collectionValues = imported.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        Collection<ImportedFont> collection = collectionValues;
                        if (!(collection instanceof Collection) || !collection.isEmpty()) {
                            Iterator<T> it = collection.iterator();
                            do {
                                if (it.hasNext()) {
                                }
                            } while (!Intrinsics.areEqual(((ImportedFont) it.next()).getFileName(), file.getName()));
                        }
                        arrayList.add(file);
                        break;
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((File) it2.next()).delete();
                }
                setRevision(getRevision() + 1);
            } catch (Exception e) {
                e = e;
                root = context;
                imported.clear();
                cache.clear();
                throw e;
            }
        } catch (Exception e2) {
            e = e2;
            context = obj;
        }
    }

    public final synchronized List<ImportedFont> entries() {
        Collection<ImportedFont> collectionValues;
        collectionValues = imported.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues);
    }

    public final synchronized void reload(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        root = null;
        initialize(context);
    }

    public final synchronized ImportedFont entry(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return imported.get(name);
    }

    public final synchronized File file(ImportedFont entry) {
        File file;
        Intrinsics.checkNotNullParameter(entry, "entry");
        file = root;
        if (file == null) {
            throw new IllegalArgumentException("字体库尚未初始化".toString());
        }
        if (!new Regex("[A-Za-z0-9_-]+\\.(gfont|ttf|otf|ttc)").matches(entry.getFileName())) {
            throw new IllegalArgumentException("字体文件引用无效".toString());
        }
        return new File(file, entry.getFileName());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a A[Catch: all -> 0x0095, TryCatch #3 {all -> 0x0095, blocks: (B:3:0x000b, B:5:0x002a, B:11:0x003b, B:24:0x0057, B:28:0x006a, B:37:0x0084, B:38:0x0087, B:19:0x0046, B:20:0x0049, B:21:0x004a, B:23:0x0050, B:39:0x0088, B:40:0x0094, B:6:0x002c, B:8:0x0035, B:34:0x0081, B:16:0x0043, B:25:0x0061, B:27:0x0066, B:30:0x0072, B:31:0x007e), top: B:50:0x000b, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0050 A[Catch: all -> 0x0095, TryCatch #3 {all -> 0x0095, blocks: (B:3:0x000b, B:5:0x002a, B:11:0x003b, B:24:0x0057, B:28:0x006a, B:37:0x0084, B:38:0x0087, B:19:0x0046, B:20:0x0049, B:21:0x004a, B:23:0x0050, B:39:0x0088, B:40:0x0094, B:6:0x002c, B:8:0x0035, B:34:0x0081, B:16:0x0043, B:25:0x0061, B:27:0x0066, B:30:0x0072, B:31:0x007e), top: B:50:0x000b, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0088 A[Catch: all -> 0x0095, TryCatch #3 {all -> 0x0095, blocks: (B:3:0x000b, B:5:0x002a, B:11:0x003b, B:24:0x0057, B:28:0x006a, B:37:0x0084, B:38:0x0087, B:19:0x0046, B:20:0x0049, B:21:0x004a, B:23:0x0050, B:39:0x0088, B:40:0x0094, B:6:0x002c, B:8:0x0035, B:34:0x0081, B:16:0x0043, B:25:0x0061, B:27:0x0066, B:30:0x0072, B:31:0x007e), top: B:50:0x000b, inners: #0, #1, #2, #4 }] */
    /* JADX INFO: renamed from: import-gIAlu-s, reason: not valid java name */
    public final Object m8613importgIAlus(Context context, Uri uri) {
        String lastPathSegment;
        String strSubstringAfterLast$default;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Result.Companion companion = Result.INSTANCE;
            FontManager fontManager = this;
            initialize(context);
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor cursor2 = cursor;
                    strSubstringAfterLast$default = cursor2.moveToFirst() ? cursor2.getString(0) : null;
                    CloseableKt.closeFinally(cursor, null);
                    if (strSubstringAfterLast$default == null) {
                        lastPathSegment = uri.getLastPathSegment();
                        if (lastPathSegment != null) {
                            throw new IllegalStateException("无法读取文件名".toString());
                        }
                        strSubstringAfterLast$default = StringsKt.substringAfterLast$default(lastPathSegment, '/', (String) null, 2, (Object) null);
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
                if (lastPathSegment != null) {
                    throw new IllegalStateException("无法读取文件名".toString());
                }
                strSubstringAfterLast$default = StringsKt.substringAfterLast$default(lastPathSegment, '/', (String) null, 2, (Object) null);
            }
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                InputStream inputStream = inputStreamOpenInputStream;
                if (inputStream != null) {
                    List<ImportedFont> listM8612import = m8612import(inputStream, strSubstringAfterLast$default);
                    CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                    return Result.m8696constructorimpl(listM8612import);
                }
                throw new IllegalArgumentException("无法读取字体文件".toString());
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(inputStreamOpenInputStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m8696constructorimpl(ResultKt.createFailure(th5));
        }
    }

    /* JADX INFO: renamed from: import, reason: not valid java name */
    public final synchronized List<ImportedFont> m8612import(InputStream input, String originalName) {
        Throwable th;
        int i;
        ArrayList arrayListListOf;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(originalName, "originalName");
        String lowerCase = StringsKt.substringAfterLast(originalName, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!SetsKt.setOf((Object[]) new String[]{"ttf", "otf", "ttc", "gfont"}).contains(lowerCase)) {
            throw new IllegalArgumentException("仅支持 TTF、OTF、TTC、GFONT 字体文件".toString());
        }
        File file = root;
        if (file == null) {
            throw new IllegalArgumentException("字体库尚未初始化".toString());
        }
        if (!file.exists() && !file.mkdirs()) {
            throw new IllegalStateException("Check failed.");
        }
        File fileCreateTempFile = File.createTempFile("import-", "." + lowerCase, file);
        try {
            Intrinsics.checkNotNull(fileCreateTempFile);
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            try {
                FileOutputStream fileOutputStream2 = fileOutputStream;
                byte[] bArr = new byte[65536];
                long j = 0;
                while (true) {
                    int i2 = input.read(bArr);
                    if (i2 >= 0) {
                        FileOutputStream fileOutputStream3 = fileOutputStream;
                        j += (long) i2;
                        if (j > 67108864) {
                            throw new IllegalArgumentException("字体文件超过64MB".toString());
                        }
                        try {
                            fileOutputStream2.write(bArr, 0, i2);
                            fileOutputStream = fileOutputStream3;
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream3;
                        }
                        th = th2;
                        fileOutputStream = fileOutputStream3;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th3;
                        }
                    }
                    FileOutputStream fileOutputStream4 = fileOutputStream;
                    try {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileOutputStream4, null);
                        String strHash = hash(fileCreateTempFile);
                        Collection<ImportedFont> collectionValues = imported.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : collectionValues) {
                            if (Intrinsics.areEqual(((ImportedFont) obj).getSha256(), strHash)) {
                                arrayList.add(obj);
                            }
                        }
                        ArrayList arrayList2 = arrayList;
                        if (arrayList2.isEmpty()) {
                            arrayList2 = null;
                        }
                        if (arrayList2 == null) {
                            if (Intrinsics.areEqual(lowerCase, "gfont")) {
                                GfontData gfontData = GfontReader.read$default(GfontReader.INSTANCE, FilesKt.readBytes(fileCreateTempFile), StringsKt.substringBeforeLast$default(originalName, '.', (String) null, 2, (Object) null), null, 4, null);
                                String strUniqueName = uniqueName(StringsKt.isBlank(gfontData.getAuthor()) ? gfontData.getName() : gfontData.getName() + "（" + gfontData.getAuthor() + "）");
                                String string = UUID.randomUUID().toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                i = 10;
                                arrayListListOf = CollectionsKt.listOf(new ImportedFont(strUniqueName, StringsKt.replace$default(string, "-", "", false, 4, (Object) null), "", lowerCase, gfontData.getGlyphs().size(), gfontData.getName(), gfontData.getAuthor(), 0, strHash, false, Imgcodecs.IMWRITE_JPEGXL_QUALITY, null));
                            } else {
                                i = 10;
                                byte[] bytes = FilesKt.readBytes(fileCreateTempFile);
                                IntRange intRangeUntil = RangesKt.until(0, new SfntFontInfo(bytes, 0, 2, (DefaultConstructorMarker) null).getFaceCount());
                                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                                Iterator<Integer> it = intRangeUntil.iterator();
                                while (it.hasNext()) {
                                    arrayList3.add(new SfntFontInfo(bytes, ((IntIterator) it).nextInt()));
                                }
                                ArrayList<SfntFontInfo> arrayList4 = arrayList3;
                                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                                for (SfntFontInfo sfntFontInfo : arrayList4) {
                                    List<Character> listCharacters = sfntFontInfo.characters();
                                    if (listCharacters.isEmpty()) {
                                        throw new IllegalArgumentException("字体没有可用字形".toString());
                                    }
                                    String strUniqueName2 = INSTANCE.uniqueName(sfntFontInfo.getFamilyName());
                                    String string2 = UUID.randomUUID().toString();
                                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                    arrayList5.add(new ImportedFont(strUniqueName2, StringsKt.replace$default(string2, "-", "", false, 4, (Object) null), "", lowerCase, listCharacters.size(), sfntFontInfo.getFamilyName(), null, sfntFontInfo.getFaceIndex(), strHash, false, 576, null));
                                }
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList6 = new ArrayList();
                                for (Object obj2 : arrayList5) {
                                    String lowerCase2 = ((ImportedFont) obj2).getName().toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                    if (hashSet.add(lowerCase2)) {
                                        arrayList6.add(obj2);
                                    }
                                }
                                arrayListListOf = arrayList6;
                            }
                            String string3 = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                            File file2 = new File(file, StringsKt.replace$default(string3, "-", "", false, 4, (Object) null) + "." + lowerCase);
                            if (!fileCreateTempFile.renameTo(file2)) {
                                throw new IllegalStateException("字体文件保存失败".toString());
                            }
                            Iterable<ImportedFont> iterable = arrayListListOf;
                            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, i));
                            for (ImportedFont importedFont : iterable) {
                                String name = file2.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                arrayList7.add(ImportedFont.copy$default(importedFont, null, null, name, null, 0, null, null, 0, null, false, PointerIconCompat.TYPE_ZOOM_OUT, null));
                            }
                            ArrayList<ImportedFont> arrayList8 = arrayList7;
                            LinkedHashMap linkedHashMap = new LinkedHashMap(imported);
                            try {
                                for (ImportedFont importedFont2 : arrayList8) {
                                    imported.put(importedFont2.getName(), importedFont2);
                                }
                                persist();
                                cache.clear();
                                setRevision(getRevision() + 1);
                                fileCreateTempFile.delete();
                                return arrayList8;
                            } catch (Exception e) {
                                LinkedHashMap<String, ImportedFont> linkedHashMap2 = imported;
                                linkedHashMap2.clear();
                                linkedHashMap2.putAll(linkedHashMap);
                                file2.delete();
                                throw e;
                            }
                        }
                        fileCreateTempFile.delete();
                        return arrayList2;
                    } catch (Throwable th4) {
                        th = th4;
                        fileOutputStream = fileOutputStream4;
                        th = th;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            fileCreateTempFile.delete();
            throw th6;
        }
    }

    public final synchronized GfontData data(String name) {
        GfontData gfontDataData;
        Intrinsics.checkNotNullParameter(name, "name");
        ImportedFont importedFont = imported.get(name);
        if (importedFont == null) {
            return null;
        }
        FontManager$cache$1 fontManager$cache$1 = cache;
        GfontData gfontData = fontManager$cache$1.get((Object) name);
        if (gfontData == null) {
            if (Intrinsics.areEqual(importedFont.getFormat(), "gfont")) {
                GfontReader gfontReader = GfontReader.INSTANCE;
                FontManager fontManager = INSTANCE;
                GfontData gfontData2 = GfontReader.read$default(gfontReader, FilesKt.readBytes(fontManager.file(importedFont)), importedFont.getFontName(), null, 4, null);
                String name2 = importedFont.getName();
                JSONArray jSONArrayCursiveSamples = fontManager.cursiveSamples(name);
                if (jSONArrayCursiveSamples.length() <= 0) {
                    jSONArrayCursiveSamples = null;
                }
                gfontDataData = GfontData.copy$default(gfontData2, name2, null, 0.0f, 0.0f, null, null, jSONArrayCursiveSamples != null ? new UserCursiveProfile(jSONArrayCursiveSamples) : null, false, null, null, 958, null);
            } else {
                gfontDataData = new AndroidTypefaceFont(importedFont.getName(), INSTANCE.file(importedFont), importedFont.getFaceIndex(), importedFont.getSha256(), 0, 16, null).data();
            }
            gfontData = gfontDataData;
            fontManager$cache$1.put(name, gfontData);
        }
        return gfontData;
    }

    public final synchronized JSONArray cursiveSamples(String name) {
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(name, "name");
        ImportedFont importedFont = imported.get(name);
        if (importedFont == null) {
            return new JSONArray();
        }
        File file = root;
        if (file == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        AtomicFile atomicFile = new AtomicFile(new File(file, importedFont.getId() + "-cursive.json"));
        if (atomicFile.getBaseFile().exists()) {
            FileInputStream fileInputStreamOpenRead = atomicFile.openRead();
            Intrinsics.checkNotNullExpressionValue(fileInputStreamOpenRead, "openRead(...)");
            Reader inputStreamReader = new InputStreamReader(fileInputStreamOpenRead, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                jSONArray = new JSONArray(text);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } else {
            jSONArray = new JSONArray();
        }
        return jSONArray;
    }

    public final synchronized void saveCursive(String name, JSONArray samples) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(samples, "samples");
        ImportedFont importedFont = imported.get(name);
        if (importedFont == null) {
            throw new IllegalStateException("请先保存个人字体".toString());
        }
        JSONArray jSONArrayCursiveSamples = cursiveSamples(name);
        IntRange intRangeUntil = RangesKt.until(0, jSONArrayCursiveSamples.length());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(jSONArrayCursiveSamples.getJSONObject(((IntIterator) it).nextInt()));
        }
        ArrayList arrayList2 = arrayList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
        for (Object obj : arrayList2) {
            linkedHashMap.put(((JSONObject) obj).getString("Id"), obj);
        }
        Map mutableMap = MapsKt.toMutableMap(linkedHashMap);
        int length = samples.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = samples.getJSONObject(i);
            mutableMap.put(jSONObject.getString("Id"), jSONObject);
        }
        JSONArray jSONArray = new JSONArray((Collection) CollectionsKt.takeLast(CollectionsKt.toList(mutableMap.values()), 64));
        new UserCursiveProfile(jSONArray);
        File file = root;
        if (file == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        AtomicFile atomicFile = new AtomicFile(new File(file, importedFont.getId() + "-cursive.json"));
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            fileOutputStreamStartWrite.write(bytes);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
            cache.remove((Object) name);
            setRevision(getRevision() + 1);
        } catch (Exception e) {
            atomicFile.failWrite(fileOutputStreamStartWrite);
            throw e;
        }
    }

    public final synchronized boolean remove(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        LinkedHashMap<String, ImportedFont> linkedHashMap = imported;
        ImportedFont importedFontRemove = linkedHashMap.remove(name);
        if (importedFontRemove == null) {
            return false;
        }
        try {
            persist();
            cache.remove((Object) name);
            setRevision(getRevision() + 1);
            File file = root;
            if (file != null) {
                new File(file, importedFontRemove.getId() + "-cursive.json").delete();
                Collection<ImportedFont> collectionValues = linkedHashMap.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Collection<ImportedFont> collection = collectionValues;
                if (!collection.isEmpty()) {
                    Iterator<T> it = collection.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((ImportedFont) it.next()).getFileName(), importedFontRemove.getFileName())) {
                            return true;
                        }
                    }
                }
                file(importedFontRemove).delete();
                return true;
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        } catch (Exception e) {
            imported.put(name, importedFontRemove);
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImportedFont saveRecorded$default(FontManager fontManager, String str, String str2, Map map, String str3, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        String str4 = str3;
        if ((i & 16) != 0) {
            function0 = new Function0() { // from class: com.example.xie.workbench.FontManager$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        return fontManager.saveRecorded(str, str2, map, str4, function0);
    }

    public final synchronized ImportedFont saveRecorded(String fontName, String author, Map<Character, ? extends List<PenStroke>> glyphs, String name, Function0<Unit> cancelCheck) {
        ImportedFont importedFont;
        String strReplace$default;
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(glyphs, "glyphs");
        Intrinsics.checkNotNullParameter(cancelCheck, "cancelCheck");
        int length = StringsKt.trim((CharSequence) fontName).toString().length();
        if (1 <= length && length < 33) {
            String str = fontName;
            for (int i = 0; i < str.length(); i++) {
                if (!Character.isISOControl(str.charAt(i))) {
                }
            }
            int length2 = StringsKt.trim((CharSequence) author).toString().length();
            if (1 <= length2 && length2 < 5) {
                String str2 = author;
                for (int i2 = 0; i2 < str2.length(); i2++) {
                    if (!Character.isISOControl(str2.charAt(i2))) {
                    }
                }
                importedFont = name != null ? imported.get(name) : null;
                if (importedFont != null && !importedFont.getEditable()) {
                    throw new IllegalArgumentException("只能编辑录入字体".toString());
                }
                if (importedFont == null || (strReplace$default = importedFont.getId()) == null) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    strReplace$default = StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
                }
            }
            throw new IllegalArgumentException("作者需1–4字".toString());
        }
        throw new IllegalArgumentException("字体名称需1–32字".toString());
        return saveGfont(fontName, author, glyphs, importedFont, strReplace$default, true, cancelCheck);
    }

    public final synchronized ImportedFont saveFormula$app(String projectId, String profileName, Map<Character, ? extends List<PenStroke>> glyphs) throws Throwable {
        Throwable th;
        Object next;
        String fontName;
        try {
            try {
                Intrinsics.checkNotNullParameter(projectId, "projectId");
                Intrinsics.checkNotNullParameter(profileName, "profileName");
                Intrinsics.checkNotNullParameter(glyphs, "glyphs");
                byte[] bytes = projectId.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                String string = UUID.nameUUIDFromBytes(bytes).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String str = "formula-" + StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
                Collection<ImportedFont> collectionValues = imported.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Iterator<T> it = collectionValues.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    try {
                        next = it.next();
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } while (!Intrinsics.areEqual(((ImportedFont) next).getId(), str));
                ImportedFont importedFont = (ImportedFont) next;
                if (importedFont == null || (fontName = importedFont.getFontName()) == null) {
                    fontName = "公式字形 · " + StringsKt.trim((CharSequence) profileName).toString();
                }
                return saveGfont(fontName, "手写", glyphs, importedFont, str, false, new Function0() { // from class: com.example.xie.workbench.FontManager$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                });
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    private final ImportedFont saveGfont(String fontName, String author, Map<Character, ? extends List<PenStroke>> glyphs, ImportedFont previous, String id, boolean editable, Function0<Unit> cancelCheck) throws Exception {
        String strUniqueName;
        cancelCheck.invoke();
        String str = fontName;
        String str2 = author;
        byte[] bArrEncode = GfontWriter.INSTANCE.encode(StringsKt.trim((CharSequence) str).toString(), StringsKt.trim((CharSequence) str2).toString(), glyphs, cancelCheck);
        GfontData gfontData = GfontReader.read$default(GfontReader.INSTANCE, bArrEncode, null, cancelCheck, 2, null);
        File file = root;
        if (file != null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            File file2 = new File(file, StringsKt.replace$default(string, "-", "", false, 4, (Object) null) + ".gfont");
            cancelCheck.invoke();
            File parentFile = file2.getParentFile();
            Intrinsics.checkNotNull(parentFile);
            parentFile.mkdirs();
            FilesKt.writeBytes(file2, bArrEncode);
            if (previous == null || (strUniqueName = previous.getName()) == null) {
                strUniqueName = uniqueName(StringsKt.trim((CharSequence) str).toString() + "（" + StringsKt.trim((CharSequence) str2).toString() + "）");
            }
            String name = file2.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            ImportedFont importedFont = new ImportedFont(strUniqueName, id, name, "gfont", gfontData.getGlyphs().size(), StringsKt.trim((CharSequence) str).toString(), StringsKt.trim((CharSequence) str2).toString(), 0, hash(file2), editable, 128, null);
            try {
                cancelCheck.invoke();
                imported.put(importedFont.getName(), importedFont);
                persist();
                if (previous != null) {
                    INSTANCE.file(previous).delete();
                }
                cache.remove((Object) importedFont.getName());
                setRevision(getRevision() + 1);
                return importedFont;
            } catch (Exception e) {
                if (previous == null) {
                    imported.remove(importedFont.getName());
                } else {
                    imported.put(importedFont.getName(), previous);
                }
                file2.delete();
                throw e;
            }
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public final Map<Character, List<PenStroke>> recordedGlyphs(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        GfontData gfontDataData = data(name);
        if (gfontDataData == null) {
            throw new IllegalArgumentException("字体不存在".toString());
        }
        Map<Character, GfontGlyph> glyphs = gfontDataData.getGlyphs();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(glyphs.size()));
        Iterator<T> it = glyphs.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), GlyphGeometry.INSTANCE.build((GfontGlyph) entry.getValue(), 0.0f, 1.0f, 1.0f, gfontDataData.getSourceSize(), (192 & 32) != 0, (192 & 64) != 0 ? null : null, (192 & 128) != 0 ? null : null));
        }
        return linkedHashMap;
    }

    private final synchronized String uniqueName(String base) {
        String str;
        String string = StringsKt.trim((CharSequence) base).toString();
        if (StringsKt.isBlank(string)) {
            string = "导入字体";
        }
        String str2 = string;
        int i = 2;
        str = str2;
        loop0: while (true) {
            Set<String> builtinNames = BundledFontCatalog.INSTANCE.getBuiltinNames();
            if (!(builtinNames instanceof Collection) || !builtinNames.isEmpty()) {
                Iterator<T> it = builtinNames.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (StringsKt.equals((String) it.next(), str, true)) {
                        }
                    }
                    str = str2 + " (" + i + ")";
                    i++;
                }
            }
            Set<String> setKeySet = imported.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            Set<String> set = setKeySet;
            if ((set instanceof Collection) && set.isEmpty()) {
                break;
            }
            Iterator<T> it2 = set.iterator();
            do {
                if (!it2.hasNext()) {
                    break loop0;
                }
            } while (!StringsKt.equals((String) it2.next(), str, true));
            str = str2 + " (" + i + ")";
            i++;
        }
        return str;
    }

    private final void persist() throws Exception {
        File file = root;
        if (file != null) {
            AtomicFile atomicFile = new AtomicFile(new File(file, "fonts.json"));
            FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
            try {
                JSONArray jSONArray = new JSONArray();
                Collection<ImportedFont> collectionValues = imported.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Iterator<T> it = collectionValues.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((ImportedFont) it.next()).json());
                }
                String string = jSONArray.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                byte[] bytes = string.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                fileOutputStreamStartWrite.write(bytes);
                atomicFile.finishWrite(fileOutputStreamStartWrite);
                return;
            } catch (Exception e) {
                atomicFile.failWrite(fileOutputStreamStartWrite);
                throw e;
            }
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    private final String hash(File file) throws NoSuchAlgorithmException, IOException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileInputStream fileInputStream2 = fileInputStream;
            byte[] bArr = new byte[65536];
            while (true) {
                int i = fileInputStream2.read(bArr);
                if (i < 0) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileInputStream, null);
                    byte[] bArrDigest = messageDigest.digest();
                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                    return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.xie.workbench.FontManager$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FontManager.hash$lambda$52(((Byte) obj).byteValue());
                        }
                    }, 30, (Object) null);
                }
                messageDigest.update(bArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    static final CharSequence hash$lambda$52(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
