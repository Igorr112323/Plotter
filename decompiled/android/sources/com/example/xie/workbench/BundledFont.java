package com.example.xie.workbench;

import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FontSelection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003JO\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010$\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u000bHÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u0011\u0010\u001a\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000f¨\u0006("}, m444d2 = {"Lcom/example/xie/workbench/BundledFont;", "", "name", "", "id", "category", "sample", "imported", "", "format", "glyphCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)V", "getName", "()Ljava/lang/String;", "getId", "getCategory", "getSample", "getImported", "()Z", "getFormat", "getGlyphCount", "()I", "asset", "getAsset", "description", "getDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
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

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSample() {
        return this.sample;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getImported() {
        return this.imported;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFormat() {
        return this.format;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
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

    public /* synthetic */ BundledFont(String str, String str2, String str3, String str4, boolean z, String str5, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? "永" : str4, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? "wfont" : str5, (i2 & 64) != 0 ? 0 : i);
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
        Object next;
        String asset;
        if (this.imported) {
            return "";
        }
        Iterator<T> it = DefaultFontPack.INSTANCE.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DefaultFontPack.Entry) next).getId(), this.id));
        DefaultFontPack.Entry entry = (DefaultFontPack.Entry) next;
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
