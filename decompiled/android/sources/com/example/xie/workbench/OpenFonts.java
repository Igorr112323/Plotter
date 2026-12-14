package com.example.xie.workbench;

import android.content.Context;
import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat;
import com.example.xie.C1825R;
import com.example.xie.workbench.writing.GfontData;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;

/* JADX INFO: compiled from: OpenFonts.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001)B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\tJ\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000eH\u0002J\u000e\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u0005J\u000e\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u0005J\u000e\u0010'\u001a\u00020(2\u0006\u0010#\u001a\u00020\u0012J\u000e\u0010\n\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u001a\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b \u0010\u001cR\u0011\u0010!\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001c¨\u0006*"}, m444d2 = {"Lcom/example/xie/workbench/OpenFonts;", "", "<init>", "()V", "WRITING_NAME", "", "SANS_NAME", "MONO_NAME", "context", "Landroid/content/Context;", "data", "", "Lcom/example/xie/workbench/writing/GfontData;", "typefaces", "", "Landroid/graphics/Typeface;", "faces", "", "Lcom/example/xie/workbench/OpenFonts$Face;", "getFaces", "()Ljava/util/List;", "initialize", "", "application", "typeface", "resource", "ui", "getUi", "()Landroid/graphics/Typeface;", "uiBold", "getUiBold", "mono", "getMono", "writing", "getWriting", OptionalModuleUtils.FACE, "id", "faceByName", "name", "file", "Ljava/io/File;", "Face", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class OpenFonts {
    private static Context context;
    public static final OpenFonts INSTANCE = new OpenFonts();
    private static final Map<String, GfontData> data = new LinkedHashMap();
    private static final Map<Integer, Typeface> typefaces = new LinkedHashMap();
    public static final String WRITING_NAME = "霞鹜文楷";
    public static final String SANS_NAME = "Noto Sans SC";
    public static final String MONO_NAME = "金干等宽";
    private static final List<Face> faces = CollectionsKt.listOf((Object[]) new Face[]{new Face("lxgw_wenkai", WRITING_NAME, C1825R.font.lxgw_wenkai_regular, "res/font/lxgw_wenkai_regular.ttf", "39ad71264b588165b469e35e6afb162a378dacd1f95348160240ba9038ac3009"), new Face("noto_sans_sc", SANS_NAME, C1825R.font.noto_sans_sc_regular, "res/font/noto_sans_sc_regular.ttf", "0620230ff4a8c3b49de4a89542d5ad09a0702f9cadcf667780d071296fe57802"), new Face("jingan_ui_mono", MONO_NAME, C1825R.font.jingan_ui_mono_regular, "res/font/jingan_ui_mono_regular.ttf", "28ef77965799f7557471e571dbf1d097d80c9f5f2befd72fceb0238f7ebb6633")});
    public static final int $stable = 8;

    private OpenFonts() {
    }

    /* JADX INFO: compiled from: OpenFonts.kt */
    @Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, m444d2 = {"Lcom/example/xie/workbench/OpenFonts$Face;", "", "id", "", "name", "resource", "", "asset", "sha256", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getResource", "()I", "getAsset", "getSha256", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Face {
        public static final int $stable = 0;
        private final String asset;
        private final String id;
        private final String name;
        private final int resource;
        private final String sha256;

        public static /* synthetic */ Face copy$default(Face face, String str, String str2, int i, String str3, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = face.id;
            }
            if ((i2 & 2) != 0) {
                str2 = face.name;
            }
            if ((i2 & 4) != 0) {
                i = face.resource;
            }
            if ((i2 & 8) != 0) {
                str3 = face.asset;
            }
            if ((i2 & 16) != 0) {
                str4 = face.sha256;
            }
            String str5 = str4;
            int i3 = i;
            return face.copy(str, str2, i3, str3, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getResource() {
            return this.resource;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getAsset() {
            return this.asset;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getSha256() {
            return this.sha256;
        }

        public final Face copy(String id, String name, int resource, String asset, String sha256) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(asset, "asset");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            return new Face(id, name, resource, asset, sha256);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Face)) {
                return false;
            }
            Face face = (Face) other;
            return Intrinsics.areEqual(this.id, face.id) && Intrinsics.areEqual(this.name, face.name) && this.resource == face.resource && Intrinsics.areEqual(this.asset, face.asset) && Intrinsics.areEqual(this.sha256, face.sha256);
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.resource)) * 31) + this.asset.hashCode()) * 31) + this.sha256.hashCode();
        }

        public String toString() {
            return "Face(id=" + this.id + ", name=" + this.name + ", resource=" + this.resource + ", asset=" + this.asset + ", sha256=" + this.sha256 + ")";
        }

        public Face(String id, String name, int i, String asset, String sha256) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(asset, "asset");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            this.id = id;
            this.name = name;
            this.resource = i;
            this.asset = asset;
            this.sha256 = sha256;
        }

        public final String getAsset() {
            return this.asset;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final int getResource() {
            return this.resource;
        }

        public final String getSha256() {
            return this.sha256;
        }
    }

    public final List<Face> getFaces() {
        return faces;
    }

    public final synchronized void initialize(Context application) {
        Intrinsics.checkNotNullParameter(application, "application");
        Context applicationContext = application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        context = applicationContext;
        data.clear();
        typefaces.clear();
    }

    private final synchronized Typeface typeface(int resource) {
        Typeface font;
        Map<Integer, Typeface> map = typefaces;
        Integer numValueOf = Integer.valueOf(resource);
        font = map.get(numValueOf);
        if (font == null) {
            Context context2 = context;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            font = ResourcesCompat.getFont(context2, resource);
            if (font == null) {
                throw new IllegalArgumentException("随附开源字体无法加载".toString());
            }
            map.put(numValueOf, font);
        }
        return font;
    }

    public final Typeface getUi() {
        return typeface(C1825R.font.noto_sans_sc_regular);
    }

    public final Typeface getUiBold() {
        return typeface(C1825R.font.noto_sans_sc_bold);
    }

    public final Typeface getMono() {
        return typeface(C1825R.font.jingan_ui_mono_regular);
    }

    public final Typeface getWriting() {
        return typeface(C1825R.font.lxgw_wenkai_regular);
    }

    public final Face face(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        for (Face face : faces) {
            if (Intrinsics.areEqual(face.getId(), id)) {
                return face;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final Face faceByName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        for (Face face : faces) {
            if (Intrinsics.areEqual(face.getName(), name)) {
                return face;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final synchronized File file(Face face) {
        Intrinsics.checkNotNullParameter(face, "face");
        Context context2 = context;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        File file = new File(context2.getCacheDir(), "open-fonts");
        if (!file.isDirectory() && !file.mkdirs()) {
            throw new IllegalStateException("Check failed.");
        }
        File file2 = new File(file, face.getSha256() + ".ttf");
        if (file2.isFile()) {
            return file2;
        }
        File fileCreateTempFile = File.createTempFile("font-", ".tmp", file);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            Context context3 = context;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            InputStream inputStreamOpenRawResource = context3.getResources().openRawResource(face.getResource());
            try {
                InputStream inputStream = inputStreamOpenRawResource;
                Intrinsics.checkNotNull(fileCreateTempFile);
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    FileOutputStream fileOutputStream2 = fileOutputStream;
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i < 0) {
                            break;
                        }
                        messageDigest.update(bArr, 0, i);
                        fileOutputStream2.write(bArr, 0, i);
                        try {
                            throw th;
                        } catch (Throwable th) {
                            CloseableKt.closeFinally(inputStreamOpenRawResource, th);
                            throw th;
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileOutputStream, null);
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(inputStreamOpenRawResource, null);
                    byte[] bArrDigest = messageDigest.digest();
                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                    if (!Intrinsics.areEqual(ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.xie.workbench.OpenFonts$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OpenFonts.file$lambda$7(((Byte) obj).byteValue());
                        }
                    }, 30, (Object) null), face.getSha256())) {
                        throw new IllegalStateException("随附开源字体校验失败".toString());
                    }
                    if (!fileCreateTempFile.renameTo(file2)) {
                        throw new IllegalStateException("随附开源字体无法准备".toString());
                    }
                    fileCreateTempFile.delete();
                    return file2;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        } catch (Throwable th5) {
            fileCreateTempFile.delete();
            throw th5;
        }
    }

    static final CharSequence file$lambda$7(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final synchronized GfontData data(String name) {
        GfontData gfontDataData;
        Intrinsics.checkNotNullParameter(name, "name");
        Map<String, GfontData> map = data;
        gfontDataData = map.get(name);
        if (gfontDataData == null) {
            OpenFonts openFonts = INSTANCE;
            Face faceFaceByName = openFonts.faceByName(name);
            gfontDataData = new AndroidTypefaceFont(name, openFonts.file(faceFaceByName), 0, faceFaceByName.getSha256(), 256).data();
            map.put(name, gfontDataData);
        }
        return gfontDataData;
    }
}
