package com.example.xie.workbench;

import android.content.Context;
import android.util.AtomicFile;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import com.example.xie.workbench.writing.GfontData;
import com.example.xie.workbench.writing.GfontGlyph;
import com.example.xie.workbench.writing.GfontReader;
import com.example.xie.workbench.writing.GfontWriter;
import com.example.xie.workbench.writing.GlyphGeometry;
import com.example.xie.workbench.writing.PenStroke;
import com.example.xie.workbench.writing.UserCursiveProfile;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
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

/* compiled from: FontManager.kt */
@Metadata(m443d1 = {"\u0000\u0089\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f*\u0001\f\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001HB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u001cJ\u000e\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001f\u001a\u00020\bJ\u000e\u0010 \u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\tJ)\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001c0\"2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u001c2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\bJ\u0010\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010\u001f\u001a\u00020\bJ\u000e\u0010,\u001a\u00020-2\u0006\u0010\u001f\u001a\u00020\bJ\u0016\u0010.\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010/\u001a\u00020-J\u000e\u00100\u001a\u0002012\u0006\u0010\u001f\u001a\u00020\bJL\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\b2\u0018\u00105\u001a\u0014\u0012\u0004\u0012\u000207\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u001c062\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u00109\u001a\b\u0012\u0004\u0012\u00020\u00180:J7\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\b2\u0006\u0010=\u001a\u00020\b2\u0018\u00105\u001a\u0014\u0012\u0004\u0012\u000207\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u001c06H\u0000¢\u0006\u0002\b>JZ\u0010?\u001a\u00020\t2\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\b2\u0018\u00105\u001a\u0014\u0012\u0004\u0012\u000207\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u001c062\b\u0010@\u001a\u0004\u0018\u00010\t2\u0006\u0010A\u001a\u00020\b2\u0006\u0010B\u001a\u0002012\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00180:H\u0002J \u0010C\u001a\u0014\u0012\u0004\u0012\u000207\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u001c062\u0006\u0010\u001f\u001a\u00020\bJ\u0010\u0010D\u001a\u00020\b2\u0006\u0010E\u001a\u00020\bH\u0002J\b\u0010F\u001a\u00020\u0018H\u0002J\u0010\u0010G\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u0005H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006I"}, m444d2 = {"Lcom/example/xie/workbench/FontManager;", "", "<init>", "()V", "root", "Ljava/io/File;", "imported", "Ljava/util/LinkedHashMap;", "", "Lcom/example/xie/workbench/FontManager$ImportedFont;", "Lkotlin/collections/LinkedHashMap;", "cache", "com/example/xie/workbench/FontManager$cache$1", "Lcom/example/xie/workbench/FontManager$cache$1;", "<set-?>", "", "revision", "getRevision", "()I", "setRevision", "(I)V", "revision$delegate", "Landroidx/compose/runtime/MutableIntState;", "initialize", "", "context", "Landroid/content/Context;", "entries", "", "reload", "entry", "name", "file", "import", "Lkotlin/Result;", "uri", "Landroid/net/Uri;", "import-gIAlu-s", "(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/Object;", "input", "Ljava/io/InputStream;", "originalName", "data", "Lcom/example/xie/workbench/writing/GfontData;", "cursiveSamples", "Lorg/json/JSONArray;", "saveCursive", "samples", "remove", "", "saveRecorded", "fontName", "author", "glyphs", "", "", "Lcom/example/xie/workbench/writing/PenStroke;", "cancelCheck", "Lkotlin/Function0;", "saveFormula", "projectId", "profileName", "saveFormula$app", "saveGfont", "previous", "id", "editable", "recordedGlyphs", "uniqueName", "base", "persist", "hash", "ImportedFont", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class FontManager {
    private static File root;
    public static final FontManager INSTANCE = new FontManager();
    private static final LinkedHashMap<String, ImportedFont> imported = new LinkedHashMap<>();
    private static final FontManager$cache$1 cache = new FontManager$cache$1();

    /* renamed from: revision$delegate, reason: from kotlin metadata */
    private static final MutableIntState revision = SnapshotIntStateKt.mutableIntStateOf(0);
    public static final int $stable = 8;

    private FontManager() {
    }

    /* compiled from: FontManager.kt */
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

        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component10, reason: from getter */
        public final boolean getEditable() {
            return this.editable;
        }

        /* renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component3, reason: from getter */
        public final String getFileName() {
            return this.fileName;
        }

        /* renamed from: component4, reason: from getter */
        public final String getFormat() {
            return this.format;
        }

        /* renamed from: component5, reason: from getter */
        public final int getGlyphCount() {
            return this.glyphCount;
        }

        /* renamed from: component6, reason: from getter */
        public final String getFontName() {
            return this.fontName;
        }

        /* renamed from: component7, reason: from getter */
        public final String getAuthor() {
            return this.author;
        }

        /* renamed from: component8, reason: from getter */
        public final int getFaceIndex() {
            return this.faceIndex;
        }

        /* renamed from: component9, reason: from getter */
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
    /* JADX WARN: Removed duplicated region for block: B:21:0x016f A[Catch: Exception -> 0x01fe, all -> 0x021a, TryCatch #1 {Exception -> 0x01fe, blocks: (B:19:0x0169, B:21:0x016f, B:22:0x0176, B:24:0x0181, B:26:0x019b, B:28:0x01ac, B:31:0x01d5, B:34:0x01b6, B:35:0x01ba, B:37:0x01c0, B:33:0x01d8, B:46:0x01db, B:47:0x01e3, B:49:0x01e9, B:51:0x01f3, B:65:0x00d7, B:67:0x011e, B:69:0x0143, B:71:0x014f, B:73:0x0156, B:76:0x015c, B:77:0x0168, B:88:0x0206, B:89:0x0209), top: B:13:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0181 A[Catch: Exception -> 0x01fe, all -> 0x021a, TryCatch #1 {Exception -> 0x01fe, blocks: (B:19:0x0169, B:21:0x016f, B:22:0x0176, B:24:0x0181, B:26:0x019b, B:28:0x01ac, B:31:0x01d5, B:34:0x01b6, B:35:0x01ba, B:37:0x01c0, B:33:0x01d8, B:46:0x01db, B:47:0x01e3, B:49:0x01e9, B:51:0x01f3, B:65:0x00d7, B:67:0x011e, B:69:0x0143, B:71:0x014f, B:73:0x0156, B:76:0x015c, B:77:0x0168, B:88:0x0206, B:89:0x0209), top: B:13:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01e9 A[Catch: Exception -> 0x01fe, all -> 0x021a, LOOP:2: B:47:0x01e3->B:49:0x01e9, LOOP_END, TryCatch #1 {Exception -> 0x01fe, blocks: (B:19:0x0169, B:21:0x016f, B:22:0x0176, B:24:0x0181, B:26:0x019b, B:28:0x01ac, B:31:0x01d5, B:34:0x01b6, B:35:0x01ba, B:37:0x01c0, B:33:0x01d8, B:46:0x01db, B:47:0x01e3, B:49:0x01e9, B:51:0x01f3, B:65:0x00d7, B:67:0x011e, B:69:0x0143, B:71:0x014f, B:73:0x0156, B:76:0x015c, B:77:0x0168, B:88:0x0206, B:89:0x0209), top: B:13:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0174  */
    /* JADX WARN: Type inference failed for: r24v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void initialize(android.content.Context r24) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.FontManager.initialize(android.content.Context):void");
    }

    public final synchronized List<ImportedFont> entries() {
        Collection<ImportedFont> values;
        values = imported.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        return CollectionsKt.toList(values);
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

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
    
        if (r1 == null) goto L21;
     */
    /* renamed from: import-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m8613importgIAlus(android.content.Context r9, android.net.Uri r10) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L95
            r0 = r8
            com.example.xie.workbench.FontManager r0 = (com.example.xie.workbench.FontManager) r0     // Catch: java.lang.Throwable -> L95
            r8.initialize(r9)     // Catch: java.lang.Throwable -> L95
            android.content.ContentResolver r1 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L95
            r0 = 1
            java.lang.String[] r3 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L95
            java.lang.String r0 = "_display_name"
            r7 = 0
            r3[r7] = r0     // Catch: java.lang.Throwable -> L95
            r5 = 0
            r6 = 0
            r4 = 0
            r2 = r10
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L95
            r0 = 0
            if (r10 == 0) goto L4a
            java.io.Closeable r10 = (java.io.Closeable) r10     // Catch: java.lang.Throwable -> L95
            r1 = r10
            android.database.Cursor r1 = (android.database.Cursor) r1     // Catch: java.lang.Throwable -> L41
            boolean r3 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L41
            if (r3 == 0) goto L3a
            java.lang.String r1 = r1.getString(r7)     // Catch: java.lang.Throwable -> L41
            goto L3b
        L3a:
            r1 = r0
        L3b:
            kotlin.p010io.CloseableKt.closeFinally(r10, r0)     // Catch: java.lang.Throwable -> L95
            if (r1 != 0) goto L57
            goto L4a
        L41:
            r0 = move-exception
            r8 = r0
            throw r8     // Catch: java.lang.Throwable -> L44
        L44:
            r0 = move-exception
            r9 = r0
            kotlin.p010io.CloseableKt.closeFinally(r10, r8)     // Catch: java.lang.Throwable -> L95
            throw r9     // Catch: java.lang.Throwable -> L95
        L4a:
            java.lang.String r10 = r2.getLastPathSegment()     // Catch: java.lang.Throwable -> L95
            if (r10 == 0) goto L88
            r1 = 47
            r3 = 2
            java.lang.String r1 = kotlin.text.StringsKt.substringAfterLast$default(r10, r1, r0, r3, r0)     // Catch: java.lang.Throwable -> L95
        L57:
            android.content.ContentResolver r9 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L95
            java.io.InputStream r9 = r9.openInputStream(r2)     // Catch: java.lang.Throwable -> L95
            java.io.Closeable r9 = (java.io.Closeable) r9     // Catch: java.lang.Throwable -> L95
            r10 = r9
            java.io.InputStream r10 = (java.io.InputStream) r10     // Catch: java.lang.Throwable -> L7f
            if (r10 == 0) goto L72
            java.util.List r8 = r8.m8612import(r10, r1)     // Catch: java.lang.Throwable -> L7f
            kotlin.p010io.CloseableKt.closeFinally(r9, r0)     // Catch: java.lang.Throwable -> L95
            java.lang.Object r8 = kotlin.Result.m8696constructorimpl(r8)     // Catch: java.lang.Throwable -> L95
            return r8
        L72:
            java.lang.String r8 = "无法读取字体文件"
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L7f
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L7f
            r10.<init>(r8)     // Catch: java.lang.Throwable -> L7f
            throw r10     // Catch: java.lang.Throwable -> L7f
        L7f:
            r0 = move-exception
            r8 = r0
            throw r8     // Catch: java.lang.Throwable -> L82
        L82:
            r0 = move-exception
            r10 = r0
            kotlin.p010io.CloseableKt.closeFinally(r9, r8)     // Catch: java.lang.Throwable -> L95
            throw r10     // Catch: java.lang.Throwable -> L95
        L88:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L95
            java.lang.String r9 = "无法读取文件名"
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L95
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L95
            throw r8     // Catch: java.lang.Throwable -> L95
        L95:
            r0 = move-exception
            r8 = r0
            kotlin.Result$Companion r9 = kotlin.Result.INSTANCE
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m8696constructorimpl(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.FontManager.m8613importgIAlus(android.content.Context, android.net.Uri):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ff, code lost:
    
        if (r5.hasNext() == false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0201, code lost:
    
        r6 = (com.example.xie.workbench.writing.SfntFontInfo) r5.next();
        r7 = r6.characters();
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0212, code lost:
    
        if (r7.isEmpty() != false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0214, code lost:
    
        r9 = com.example.xie.workbench.FontManager.INSTANCE.uniqueName(r6.getFamilyName());
        r10 = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, "toString(...)");
        r0.add(new com.example.xie.workbench.FontManager.ImportedFont(r9, kotlin.text.StringsKt.replace$default(r10, "-", "", false, 4, (java.lang.Object) null), "", r11, r7.size(), r6.getFamilyName(), null, r6.getFaceIndex(), r5, false, 576, null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x026a, code lost:
    
        throw new java.lang.IllegalArgumentException("字体没有可用字形".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x026b, code lost:
    
        r5 = new java.util.HashSet();
        r6 = new java.util.ArrayList();
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0281, code lost:
    
        if (r0.hasNext() == false) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0283, code lost:
    
        r7 = r0.next();
        r8 = ((com.example.xie.workbench.FontManager.ImportedFont) r7).getName().toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, "toLowerCase(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x029e, code lost:
    
        if (r5.add(r8) == false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x02a0, code lost:
    
        r6.add(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x02a4, code lost:
    
        r0 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x037d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x037e, code lost:
    
        r6 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0382, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b6, code lost:
    
        r16 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b8, code lost:
    
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00bd, code lost:
    
        kotlin.p010io.CloseableKt.closeFinally(r16, null);
        r5 = hash(r3);
        r6 = com.example.xie.workbench.FontManager.imported.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, "<get-values>(...)");
        r9 = new java.util.ArrayList();
        r6 = r6.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e0, code lost:
    
        if (r6.hasNext() == false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e2, code lost:
    
        r10 = r6.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f1, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.example.xie.workbench.FontManager.ImportedFont) r10).getSha256(), r5) == false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f3, code lost:
    
        r9.add(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f7, code lost:
    
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0100, code lost:
    
        if (r9.isEmpty() != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0103, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0104, code lost:
    
        if (r9 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x010a, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0113, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r11, "gfont") == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0115, code lost:
    
        r0 = com.example.xie.workbench.writing.GfontReader.read$default(com.example.xie.workbench.writing.GfontReader.INSTANCE, kotlin.p010io.FilesKt.readBytes(r3), kotlin.text.StringsKt.substringBeforeLast$default(r29, '.', (java.lang.String) null, 2, (java.lang.Object) null), null, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0135, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r0.getAuthor()) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0137, code lost:
    
        r2 = r0.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0163, code lost:
    
        r8 = uniqueName(r2);
        r12 = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, "toString(...)");
        r2 = 10;
        r0 = kotlin.collections.CollectionsKt.listOf(new com.example.xie.workbench.FontManager.ImportedFont(r8, kotlin.text.StringsKt.replace$default(r12, "-", "", false, 4, (java.lang.Object) null), "", r11, r0.getGlyphs().size(), r0.getName(), r0.getAuthor(), 0, r5, false, org.opencv.imgcodecs.Imgcodecs.IMWRITE_JPEGXL_QUALITY, null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x02a7, code lost:
    
        r12 = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, "toString(...)");
        r5 = new java.io.File(r4, kotlin.text.StringsKt.replace$default(r12, "-", "", false, 4, (java.lang.Object) null) + "." + r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x02e2, code lost:
    
        if (r3.renameTo(r5) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x02e4, code lost:
    
        r0 = r0;
        r4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(r0, r2));
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x02f9, code lost:
    
        if (r0.hasNext() == false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x02fb, code lost:
    
        r6 = (com.example.xie.workbench.FontManager.ImportedFont) r0.next();
        r9 = r5.getName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, "getName(...)");
        r4.add(com.example.xie.workbench.FontManager.ImportedFont.copy$default(r6, null, null, r9, null, 0, null, null, 0, null, false, androidx.core.view.PointerIconCompat.TYPE_ZOOM_OUT, null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0321, code lost:
    
        r4 = r4;
        r2 = new java.util.LinkedHashMap(com.example.xie.workbench.FontManager.imported);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x032c, code lost:
    
        r0 = r4.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0337, code lost:
    
        if (r0.hasNext() == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0339, code lost:
    
        r6 = (com.example.xie.workbench.FontManager.ImportedFont) r0.next();
        com.example.xie.workbench.FontManager.imported.put(r6.getName(), r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x034b, code lost:
    
        persist();
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x034e, code lost:
    
        com.example.xie.workbench.FontManager.cache.clear();
        setRevision(getRevision() + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0360, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0361, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0362, code lost:
    
        r4 = com.example.xie.workbench.FontManager.imported;
        r4.clear();
        r4.putAll(r2);
        r5.delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x036f, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x037c, code lost:
    
        throw new java.lang.IllegalStateException("字体文件保存失败".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x013c, code lost:
    
        r2 = r0.getName() + "（" + r0.getAuthor() + "）";
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01ad, code lost:
    
        r2 = 10;
        r5 = kotlin.p010io.FilesKt.readBytes(r3);
        r0 = kotlin.ranges.RangesKt.until(0, new com.example.xie.workbench.writing.SfntFontInfo(r5, 0, 2, (kotlin.jvm.internal.DefaultConstructorMarker) null).getFaceCount());
        r6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(r0, 10));
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01d6, code lost:
    
        if (r0.hasNext() == false) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01d8, code lost:
    
        r6.add(new com.example.xie.workbench.writing.SfntFontInfo(r5, ((kotlin.collections.IntIterator) r0).nextInt()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01e8, code lost:
    
        r6 = r6;
        r0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(r6, 10));
        r5 = r6.iterator();
     */
    /* renamed from: import, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.util.List<com.example.xie.workbench.FontManager.ImportedFont> m8612import(java.io.InputStream r28, java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 939
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.FontManager.m8612import(java.io.InputStream, java.lang.String):java.util.List");
    }

    public final synchronized GfontData data(String name) {
        GfontData data;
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
                GfontData read$default = GfontReader.read$default(gfontReader, FilesKt.readBytes(fontManager.file(importedFont)), importedFont.getFontName(), null, 4, null);
                String name2 = importedFont.getName();
                JSONArray cursiveSamples = fontManager.cursiveSamples(name);
                if (cursiveSamples.length() <= 0) {
                    cursiveSamples = null;
                }
                data = GfontData.copy$default(read$default, name2, null, 0.0f, 0.0f, null, null, cursiveSamples != null ? new UserCursiveProfile(cursiveSamples) : null, false, null, null, 958, null);
            } else {
                data = new AndroidTypefaceFont(importedFont.getName(), INSTANCE.file(importedFont), importedFont.getFaceIndex(), importedFont.getSha256(), 0, 16, null).data();
            }
            gfontData = data;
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
            FileInputStream openRead = atomicFile.openRead();
            Intrinsics.checkNotNullExpressionValue(openRead, "openRead(...)");
            Reader inputStreamReader = new InputStreamReader(openRead, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                String readText = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                jSONArray = new JSONArray(readText);
            } finally {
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
        JSONArray cursiveSamples = cursiveSamples(name);
        IntRange until = RangesKt.until(0, cursiveSamples.length());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
        Iterator<Integer> it = until.iterator();
        while (it.hasNext()) {
            arrayList.add(cursiveSamples.getJSONObject(((IntIterator) it).nextInt()));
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
        FileOutputStream startWrite = atomicFile.startWrite();
        try {
            String jSONArray2 = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(jSONArray2, "toString(...)");
            byte[] bytes = jSONArray2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            startWrite.write(bytes);
            atomicFile.finishWrite(startWrite);
            cache.remove((Object) name);
            setRevision(getRevision() + 1);
        } catch (Exception e) {
            atomicFile.failWrite(startWrite);
            throw e;
        }
    }

    public final synchronized boolean remove(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        LinkedHashMap<String, ImportedFont> linkedHashMap = imported;
        ImportedFont remove = linkedHashMap.remove(name);
        if (remove == null) {
            return false;
        }
        try {
            persist();
            cache.remove((Object) name);
            setRevision(getRevision() + 1);
            File file = root;
            if (file != null) {
                new File(file, remove.getId() + "-cursive.json").delete();
                Collection<ImportedFont> values = linkedHashMap.values();
                Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
                Collection<ImportedFont> collection = values;
                if (!collection.isEmpty()) {
                    Iterator<T> it = collection.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((ImportedFont) it.next()).getFileName(), remove.getFileName())) {
                            break;
                        }
                    }
                }
                file(remove).delete();
                return true;
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        } catch (Exception e) {
            imported.put(name, remove);
            throw e;
        }
    }

    public static /* synthetic */ ImportedFont saveRecorded$default(FontManager fontManager, String str, String str2, Map map, String str3, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        String str4 = str3;
        if ((i & 16) != 0) {
            function0 = new Function0() { // from class: com.example.xie.workbench.FontManager$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            };
        }
        return fontManager.saveRecorded(str, str2, map, str4, function0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x009c, code lost:
    
        r0 = r5.getId();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a0, code lost:
    
        if (r0 != null) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized com.example.xie.workbench.FontManager.ImportedFont saveRecorded(java.lang.String r16, java.lang.String r17, java.util.Map<java.lang.Character, ? extends java.util.List<com.example.xie.workbench.writing.PenStroke>> r18, java.lang.String r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.FontManager.saveRecorded(java.lang.String, java.lang.String, java.util.Map, java.lang.String, kotlin.jvm.functions.Function0):com.example.xie.workbench.FontManager$ImportedFont");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x007a, code lost:
    
        if (r10 == null) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized com.example.xie.workbench.FontManager.ImportedFont saveFormula$app(java.lang.String r10, java.lang.String r11, java.util.Map<java.lang.Character, ? extends java.util.List<com.example.xie.workbench.writing.PenStroke>> r12) {
        /*
            r9 = this;
            java.lang.String r0 = "formula-"
            monitor-enter(r9)
            java.lang.String r1 = "projectId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)     // Catch: java.lang.Throwable -> Laf
            java.lang.String r1 = "profileName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)     // Catch: java.lang.Throwable -> Laf
            java.lang.String r1 = "glyphs"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r1)     // Catch: java.lang.Throwable -> Laf
            java.nio.charset.Charset r1 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Throwable -> Laf
            byte[] r10 = r10.getBytes(r1)     // Catch: java.lang.Throwable -> Laf
            java.lang.String r1 = "getBytes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r1)     // Catch: java.lang.Throwable -> Laf
            java.util.UUID r10 = java.util.UUID.nameUUIDFromBytes(r10)     // Catch: java.lang.Throwable -> Laf
            java.lang.String r1 = r10.toString()     // Catch: java.lang.Throwable -> Laf
            java.lang.String r10 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r10)     // Catch: java.lang.Throwable -> Laf
            java.lang.String r2 = "-"
            java.lang.String r3 = ""
            r5 = 4
            r6 = 0
            r4 = 0
            java.lang.String r10 = kotlin.text.StringsKt.replace$default(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Laf
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Laf
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Laf
            java.lang.StringBuilder r10 = r1.append(r10)     // Catch: java.lang.Throwable -> Laf
            java.lang.String r6 = r10.toString()     // Catch: java.lang.Throwable -> Laf
            java.util.LinkedHashMap<java.lang.String, com.example.xie.workbench.FontManager$ImportedFont> r10 = com.example.xie.workbench.FontManager.imported     // Catch: java.lang.Throwable -> Laf
            java.util.Collection r10 = r10.values()     // Catch: java.lang.Throwable -> Laf
            java.lang.String r0 = "<get-values>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)     // Catch: java.lang.Throwable -> Laf
            java.lang.Iterable r10 = (java.lang.Iterable) r10     // Catch: java.lang.Throwable -> Laf
            java.util.Iterator r10 = r10.iterator()     // Catch: java.lang.Throwable -> Laf
        L54:
            boolean r0 = r10.hasNext()     // Catch: java.lang.Throwable -> Laf
            if (r0 == 0) goto L70
            java.lang.Object r0 = r10.next()     // Catch: java.lang.Throwable -> L6c
            r1 = r0
            com.example.xie.workbench.FontManager$ImportedFont r1 = (com.example.xie.workbench.FontManager.ImportedFont) r1     // Catch: java.lang.Throwable -> L6c
            java.lang.String r1 = r1.getId()     // Catch: java.lang.Throwable -> L6c
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L54
            goto L71
        L6c:
            r0 = move-exception
            r10 = r0
            r1 = r9
            goto Lb2
        L70:
            r0 = 0
        L71:
            r5 = r0
            com.example.xie.workbench.FontManager$ImportedFont r5 = (com.example.xie.workbench.FontManager.ImportedFont) r5     // Catch: java.lang.Throwable -> Laf
            if (r5 == 0) goto L7f
            java.lang.String r10 = r5.getFontName()     // Catch: java.lang.Throwable -> L6c
            if (r10 != 0) goto L7d
            goto L7f
        L7d:
            r2 = r10
            goto L9e
        L7f:
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11     // Catch: java.lang.Throwable -> Laf
            java.lang.CharSequence r10 = kotlin.text.StringsKt.trim(r11)     // Catch: java.lang.Throwable -> Laf
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> Laf
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Laf
            r11.<init>()     // Catch: java.lang.Throwable -> Laf
            java.lang.String r0 = "公式字形 · "
            java.lang.StringBuilder r11 = r11.append(r0)     // Catch: java.lang.Throwable -> Laf
            java.lang.StringBuilder r10 = r11.append(r10)     // Catch: java.lang.Throwable -> Laf
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> Laf
            goto L7d
        L9e:
            java.lang.String r3 = "手写"
            com.example.xie.workbench.FontManager$$ExternalSyntheticLambda1 r8 = new com.example.xie.workbench.FontManager$$ExternalSyntheticLambda1     // Catch: java.lang.Throwable -> Laf
            r8.<init>()     // Catch: java.lang.Throwable -> Laf
            r7 = 0
            r1 = r9
            r4 = r12
            com.example.xie.workbench.FontManager$ImportedFont r9 = r1.saveGfont(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> Lb4
            monitor-exit(r1)
            return r9
        Laf:
            r0 = move-exception
            r1 = r9
        Lb1:
            r10 = r0
        Lb2:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb4
            throw r10
        Lb4:
            r0 = move-exception
            goto Lb1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.FontManager.saveFormula$app(java.lang.String, java.lang.String, java.util.Map):com.example.xie.workbench.FontManager$ImportedFont");
    }

    private final ImportedFont saveGfont(String fontName, String author, Map<Character, ? extends List<PenStroke>> glyphs, ImportedFont previous, String id, boolean editable, Function0<Unit> cancelCheck) {
        String uniqueName;
        cancelCheck.invoke();
        String str = fontName;
        String str2 = author;
        byte[] encode = GfontWriter.INSTANCE.encode(StringsKt.trim((CharSequence) str).toString(), StringsKt.trim((CharSequence) str2).toString(), glyphs, cancelCheck);
        GfontData read$default = GfontReader.read$default(GfontReader.INSTANCE, encode, null, cancelCheck, 2, null);
        File file = root;
        if (file != null) {
            String uuid = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
            File file2 = new File(file, StringsKt.replace$default(uuid, "-", "", false, 4, (Object) null) + ".gfont");
            cancelCheck.invoke();
            File parentFile = file2.getParentFile();
            Intrinsics.checkNotNull(parentFile);
            parentFile.mkdirs();
            FilesKt.writeBytes(file2, encode);
            if (previous == null || (uniqueName = previous.getName()) == null) {
                uniqueName = uniqueName(StringsKt.trim((CharSequence) str).toString() + "（" + StringsKt.trim((CharSequence) str2).toString() + "）");
            }
            String name = file2.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            ImportedFont importedFont = new ImportedFont(uniqueName, id, name, "gfont", read$default.getGlyphs().size(), StringsKt.trim((CharSequence) str).toString(), StringsKt.trim((CharSequence) str2).toString(), 0, hash(file2), editable, 128, null);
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
        GfontData data = data(name);
        if (data == null) {
            throw new IllegalArgumentException("字体不存在".toString());
        }
        Map<Character, GfontGlyph> glyphs = data.getGlyphs();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(glyphs.size()));
        Iterator<T> it = glyphs.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), GlyphGeometry.build$default(GlyphGeometry.INSTANCE, (GfontGlyph) entry.getValue(), 0.0f, 1.0f, 1.0f, data.getSourceSize(), false, null, null, 192, null));
        }
        return linkedHashMap;
    }

    private final synchronized String uniqueName(String base) {
        String str;
        String obj = StringsKt.trim((CharSequence) base).toString();
        if (StringsKt.isBlank(obj)) {
            obj = "导入字体";
        }
        String str2 = obj;
        int i = 2;
        str = str2;
        loop0: while (true) {
            Set<String> builtinNames = BundledFontCatalog.INSTANCE.getBuiltinNames();
            if (!(builtinNames instanceof Collection) || !builtinNames.isEmpty()) {
                Iterator<T> it = builtinNames.iterator();
                while (it.hasNext()) {
                    if (StringsKt.equals((String) it.next(), str, true)) {
                        break;
                    }
                }
            }
            Set<String> keySet = imported.keySet();
            Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
            Set<String> set = keySet;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator<T> it2 = set.iterator();
                while (it2.hasNext()) {
                    if (StringsKt.equals((String) it2.next(), str, true)) {
                        str = str2 + " (" + i + ")";
                        i++;
                    }
                }
                break loop0;
            }
            break;
        }
        return str;
    }

    private final void persist() {
        File file = root;
        if (file != null) {
            AtomicFile atomicFile = new AtomicFile(new File(file, "fonts.json"));
            FileOutputStream startWrite = atomicFile.startWrite();
            try {
                JSONArray jSONArray = new JSONArray();
                Collection<ImportedFont> values = imported.values();
                Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
                Iterator<T> it = values.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((ImportedFont) it.next()).json());
                }
                String jSONArray2 = jSONArray.toString();
                Intrinsics.checkNotNullExpressionValue(jSONArray2, "toString(...)");
                byte[] bytes = jSONArray2.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                startWrite.write(bytes);
                atomicFile.finishWrite(startWrite);
                return;
            } catch (Exception e) {
                atomicFile.failWrite(startWrite);
                throw e;
            }
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    private final String hash(File file) {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileInputStream fileInputStream2 = fileInputStream;
            byte[] bArr = new byte[65536];
            while (true) {
                int read = fileInputStream2.read(bArr);
                if (read < 0) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileInputStream, null);
                    byte[] digest = messageDigest.digest();
                    Intrinsics.checkNotNullExpressionValue(digest, "digest(...)");
                    return ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.xie.workbench.FontManager$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FontManager.hash$lambda$52(((Byte) obj).byteValue());
                        }
                    }, 30, (Object) null);
                }
                messageDigest.update(bArr, 0, read);
            }
        } finally {
        }
    }

    static final CharSequence hash$lambda$52(byte b) {
        String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }
}
