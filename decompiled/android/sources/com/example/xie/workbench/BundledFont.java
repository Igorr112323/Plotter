package com.example.xie.workbench;

import com.example.xie.workbench.DefaultFontPack;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FontSelection.kt */
@Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003JO\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010$\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u000bHÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u0011\u0010\u001a\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000f¨\u0006("}, m444d2 = {"Lcom/example/xie/workbench/BundledFont;", "", "name", "", "id", "category", "sample", "imported", "", "format", "glyphCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)V", "getName", "()Ljava/lang/String;", "getId", "getCategory", "getSample", "getImported", "()Z", "getFormat", "getGlyphCount", "()I", "asset", "getAsset", "description", "getDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class BundledFont {
    public static final int $stable = 0;
    private final String category;
    private final String format;
    private final int glyphCount;
    private final String id;
    private final boolean imported;
    private final String name;
    private final String sample;

    public static /* synthetic */ BundledFont copy$default(BundledFont bundledFont, String str, String str2, String str3, String str4, boolean z, String str5, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = bundledFont.name;
        }
        if ((i2 & 2) != 0) {
            str2 = bundledFont.id;
        }
        if ((i2 & 4) != 0) {
            str3 = bundledFont.category;
        }
        if ((i2 & 8) != 0) {
            str4 = bundledFont.sample;
        }
        if ((i2 & 16) != 0) {
            z = bundledFont.imported;
        }
        if ((i2 & 32) != 0) {
            str5 = bundledFont.format;
        }
        if ((i2 & 64) != 0) {
            i = bundledFont.glyphCount;
        }
        String str6 = str5;
        int i3 = i;
        boolean z2 = z;
        String str7 = str3;
        return bundledFont.copy(str, str2, str7, str4, z2, str6, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSample() {
        return this.sample;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getImported() {
        return this.imported;
    }

    /* renamed from: component6, reason: from getter */
    public final String getFormat() {
        return this.format;
    }

    /* renamed from: component7, reason: from getter */
    public final int getGlyphCount() {
        return this.glyphCount;
    }

    public final BundledFont copy(String name, String id, String category, String sample, boolean imported, String format, int glyphCount) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(sample, "sample");
        Intrinsics.checkNotNullParameter(format, "format");
        return new BundledFont(name, id, category, sample, imported, format, glyphCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BundledFont)) {
            return false;
        }
        BundledFont bundledFont = (BundledFont) other;
        return Intrinsics.areEqual(this.name, bundledFont.name) && Intrinsics.areEqual(this.id, bundledFont.id) && Intrinsics.areEqual(this.category, bundledFont.category) && Intrinsics.areEqual(this.sample, bundledFont.sample) && this.imported == bundledFont.imported && Intrinsics.areEqual(this.format, bundledFont.format) && this.glyphCount == bundledFont.glyphCount;
    }

    public int hashCode() {
        return (((((((((((this.name.hashCode() * 31) + this.id.hashCode()) * 31) + this.category.hashCode()) * 31) + this.sample.hashCode()) * 31) + Boolean.hashCode(this.imported)) * 31) + this.format.hashCode()) * 31) + Integer.hashCode(this.glyphCount);
    }

    public String toString() {
        return "BundledFont(name=" + this.name + ", id=" + this.id + ", category=" + this.category + ", sample=" + this.sample + ", imported=" + this.imported + ", format=" + this.format + ", glyphCount=" + this.glyphCount + ")";
    }

    public BundledFont(String name, String id, String category, String sample, boolean z, String format, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(sample, "sample");
        Intrinsics.checkNotNullParameter(format, "format");
        this.name = name;
        this.id = id;
        this.category = category;
        this.sample = sample;
        this.imported = z;
        this.format = format;
        this.glyphCount = i;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ BundledFont(java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, boolean r13, java.lang.String r14, int r15, int r16, kotlin.jvm.internal.DefaultConstructorMarker r17) {
        /*
            r8 = this;
            r0 = r16 & 8
            if (r0 == 0) goto L7
            java.lang.String r12 = "永"
        L7:
            r4 = r12
            r12 = r16 & 16
            r0 = 0
            if (r12 == 0) goto Lf
            r5 = r0
            goto L10
        Lf:
            r5 = r13
        L10:
            r12 = r16 & 32
            if (r12 == 0) goto L17
            java.lang.String r14 = "wfont"
        L17:
            r6 = r14
            r12 = r16 & 64
            if (r12 == 0) goto L22
            r7 = r0
            r1 = r9
            r2 = r10
            r3 = r11
            r0 = r8
            goto L27
        L22:
            r7 = r15
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
        L27:
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.BundledFont.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final String getCategory() {
        return this.category;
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

    public final boolean getImported() {
        return this.imported;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSample() {
        return this.sample;
    }

    public final String getAsset() {
        Object obj;
        String asset;
        if (this.imported) {
            return "";
        }
        Iterator<T> it = DefaultFontPack.INSTANCE.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((DefaultFontPack.Entry) obj).getId(), this.id)) {
                break;
            }
        }
        DefaultFontPack.Entry entry = (DefaultFontPack.Entry) obj;
        return (entry == null || (asset = entry.getAsset()) == null) ? OpenFonts.INSTANCE.face(this.id).getAsset() : asset;
    }

    public final String getDescription() {
        if (!this.imported) {
            return this.category;
        }
        String upperCase = this.format.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        int i = this.glyphCount;
        return "个人 · " + upperCase + (i > 0 ? " · " + i + " 字" : "");
    }
}
