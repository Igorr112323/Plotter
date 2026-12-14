package com.example.xie.workbench.writing;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: GfontReader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00120\t\u0012\u001a\b\u0002\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00150\t¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\u0015\u00100\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tHÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u00103\u001a\u00020\u0010HÆ\u0003J\u001b\u00104\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00120\tHÆ\u0003J\u001b\u00105\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00150\tHÆ\u0003J\u009f\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00120\t2\u001a\b\u0002\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00150\tHÆ\u0001J\u0013\u00107\u001a\u00020\u00102\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R#\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00120\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR#\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00150\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR\u001d\u0010'\u001a\u0004\u0018\u00010\u00068@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b(\u0010)¨\u0006<"}, m444d2 = {"Lcom/example/xie/workbench/writing/GfontData;", "", "name", "", "author", "sourceSize", "", "visibleHeight", "glyphs", "", "", "Lcom/example/xie/workbench/writing/GfontGlyph;", "sha256", "cursiveProfile", "Lcom/example/xie/workbench/writing/UserCursiveProfile;", "native", "", "variants", "", "modeVariants", "Lcom/example/xie/workbench/writing/TextGlyphPathMode;", "Lkotlin/Function0;", "<init>", "(Ljava/lang/String;Ljava/lang/String;FFLjava/util/Map;Ljava/lang/String;Lcom/example/xie/workbench/writing/UserCursiveProfile;ZLjava/util/Map;Ljava/util/Map;)V", "getName", "()Ljava/lang/String;", "getAuthor", "getSourceSize", "()F", "getVisibleHeight", "getGlyphs", "()Ljava/util/Map;", "getSha256", "getCursiveProfile", "()Lcom/example/xie/workbench/writing/UserCursiveProfile;", "getNative", "()Z", "getVariants", "getModeVariants", "textCenterY", "getTextCenterY$app", "()Ljava/lang/Float;", "textCenterY$delegate", "Lkotlin/Lazy;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class GfontData {
    public static final int $stable = 8;
    private final String author;
    private final UserCursiveProfile cursiveProfile;
    private final Map<Character, GfontGlyph> glyphs;
    private final Map<TextGlyphPathMode, Function0<GfontData>> modeVariants;
    private final String name;
    private final boolean native;
    private final String sha256;
    private final float sourceSize;

    /* JADX INFO: renamed from: textCenterY$delegate, reason: from kotlin metadata */
    private final Lazy textCenterY;
    private final Map<Character, List<GfontGlyph>> variants;
    private final float visibleHeight;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GfontData copy$default(GfontData gfontData, String str, String str2, float f, float f2, Map map, String str3, UserCursiveProfile userCursiveProfile, boolean z, Map map2, Map map3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = gfontData.name;
        }
        if ((i & 2) != 0) {
            str2 = gfontData.author;
        }
        if ((i & 4) != 0) {
            f = gfontData.sourceSize;
        }
        if ((i & 8) != 0) {
            f2 = gfontData.visibleHeight;
        }
        if ((i & 16) != 0) {
            map = gfontData.glyphs;
        }
        if ((i & 32) != 0) {
            str3 = gfontData.sha256;
        }
        if ((i & 64) != 0) {
            userCursiveProfile = gfontData.cursiveProfile;
        }
        if ((i & 128) != 0) {
            z = gfontData.native;
        }
        if ((i & 256) != 0) {
            map2 = gfontData.variants;
        }
        if ((i & 512) != 0) {
            map3 = gfontData.modeVariants;
        }
        Map map4 = map2;
        Map map5 = map3;
        UserCursiveProfile userCursiveProfile2 = userCursiveProfile;
        boolean z2 = z;
        Map map6 = map;
        String str4 = str3;
        return gfontData.copy(str, str2, f, f2, map6, str4, userCursiveProfile2, z2, map4, map5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final Map<TextGlyphPathMode, Function0<GfontData>> component10() {
        return this.modeVariants;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getSourceSize() {
        return this.sourceSize;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getVisibleHeight() {
        return this.visibleHeight;
    }

    public final Map<Character, GfontGlyph> component5() {
        return this.glyphs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSha256() {
        return this.sha256;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final UserCursiveProfile getCursiveProfile() {
        return this.cursiveProfile;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getNative() {
        return this.native;
    }

    public final Map<Character, List<GfontGlyph>> component9() {
        return this.variants;
    }

    public final GfontData copy(String name, String author, float sourceSize, float visibleHeight, Map<Character, GfontGlyph> glyphs, String sha256, UserCursiveProfile cursiveProfile, boolean z, Map<Character, ? extends List<GfontGlyph>> variants, Map<TextGlyphPathMode, ? extends Function0<GfontData>> modeVariants) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(glyphs, "glyphs");
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Intrinsics.checkNotNullParameter(variants, "variants");
        Intrinsics.checkNotNullParameter(modeVariants, "modeVariants");
        return new GfontData(name, author, sourceSize, visibleHeight, glyphs, sha256, cursiveProfile, z, variants, modeVariants);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GfontData)) {
            return false;
        }
        GfontData gfontData = (GfontData) other;
        return Intrinsics.areEqual(this.name, gfontData.name) && Intrinsics.areEqual(this.author, gfontData.author) && Float.compare(this.sourceSize, gfontData.sourceSize) == 0 && Float.compare(this.visibleHeight, gfontData.visibleHeight) == 0 && Intrinsics.areEqual(this.glyphs, gfontData.glyphs) && Intrinsics.areEqual(this.sha256, gfontData.sha256) && Intrinsics.areEqual(this.cursiveProfile, gfontData.cursiveProfile) && this.native == gfontData.native && Intrinsics.areEqual(this.variants, gfontData.variants) && Intrinsics.areEqual(this.modeVariants, gfontData.modeVariants);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.name.hashCode() * 31) + this.author.hashCode()) * 31) + Float.hashCode(this.sourceSize)) * 31) + Float.hashCode(this.visibleHeight)) * 31) + this.glyphs.hashCode()) * 31) + this.sha256.hashCode()) * 31;
        UserCursiveProfile userCursiveProfile = this.cursiveProfile;
        return ((((((iHashCode + (userCursiveProfile == null ? 0 : userCursiveProfile.hashCode())) * 31) + Boolean.hashCode(this.native)) * 31) + this.variants.hashCode()) * 31) + this.modeVariants.hashCode();
    }

    public String toString() {
        return "GfontData(name=" + this.name + ", author=" + this.author + ", sourceSize=" + this.sourceSize + ", visibleHeight=" + this.visibleHeight + ", glyphs=" + this.glyphs + ", sha256=" + this.sha256 + ", cursiveProfile=" + this.cursiveProfile + ", native=" + this.native + ", variants=" + this.variants + ", modeVariants=" + this.modeVariants + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GfontData(String name, String author, float f, float f2, Map<Character, GfontGlyph> glyphs, String sha256, UserCursiveProfile userCursiveProfile, boolean z, Map<Character, ? extends List<GfontGlyph>> variants, Map<TextGlyphPathMode, ? extends Function0<GfontData>> modeVariants) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(glyphs, "glyphs");
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Intrinsics.checkNotNullParameter(variants, "variants");
        Intrinsics.checkNotNullParameter(modeVariants, "modeVariants");
        this.name = name;
        this.author = author;
        this.sourceSize = f;
        this.visibleHeight = f2;
        this.glyphs = glyphs;
        this.sha256 = sha256;
        this.cursiveProfile = userCursiveProfile;
        this.native = z;
        this.variants = variants;
        this.modeVariants = modeVariants;
        this.textCenterY = LazyKt.lazy(new Function0() { // from class: com.example.xie.workbench.writing.GfontData$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GfontData.textCenterY_delegate$lambda$8(this.f$0);
            }
        });
    }

    public final String getAuthor() {
        return this.author;
    }

    public final String getName() {
        return this.name;
    }

    public final float getSourceSize() {
        return this.sourceSize;
    }

    public final Map<Character, GfontGlyph> getGlyphs() {
        return this.glyphs;
    }

    public final String getSha256() {
        return this.sha256;
    }

    public final float getVisibleHeight() {
        return this.visibleHeight;
    }

    public final UserCursiveProfile getCursiveProfile() {
        return this.cursiveProfile;
    }

    public final boolean getNative() {
        return this.native;
    }

    public /* synthetic */ GfontData(String str, String str2, float f, float f2, Map map, String str3, UserCursiveProfile userCursiveProfile, boolean z, Map map2, Map map3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, f, f2, map, str3, (i & 64) != 0 ? null : userCursiveProfile, (i & 128) != 0 ? true : z, (i & 256) != 0 ? MapsKt.emptyMap() : map2, (i & 512) != 0 ? MapsKt.emptyMap() : map3);
    }

    public final Map<Character, List<GfontGlyph>> getVariants() {
        return this.variants;
    }

    public final Map<TextGlyphPathMode, Function0<GfontData>> getModeVariants() {
        return this.modeVariants;
    }

    public final Float getTextCenterY$app() {
        return (Float) this.textCenterY.getValue();
    }

    static final Float textCenterY_delegate$lambda$8(final GfontData gfontData) {
        Object next;
        if (!gfontData.native) {
            return null;
        }
        Iterator it = SequencesKt.map(SequencesKt.sequenceOf((Object[]) new String[]{"中国文字永田日月", "HIMNOX0123456789"}), new Function1() { // from class: com.example.xie.workbench.writing.GfontData$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GfontData.textCenterY_delegate$lambda$8$lambda$5(this.f$0, (String) obj);
            }
        }).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((List) next).isEmpty());
        List list = (List) next;
        if (list != null) {
            return Float.valueOf((((Number) list.get((list.size() - 1) / 2)).floatValue() + ((Number) list.get(list.size() / 2)).floatValue()) * 0.5f);
        }
        return null;
    }

    static final List textCenterY_delegate$lambda$8$lambda$5(GfontData gfontData, String sample) {
        List<PenPoint> points;
        Intrinsics.checkNotNullParameter(sample, "sample");
        String str = sample;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < str.length(); i++) {
            GfontGlyph gfontGlyph = gfontData.glyphs.get(Character.valueOf(str.charAt(i)));
            Float fValueOf = null;
            if (gfontGlyph != null && (points = gfontGlyph.getPoints()) != null) {
                if (points.size() < 2) {
                    points = null;
                }
                if (points != null) {
                    List<PenPoint> list = points;
                    Iterator<T> it = list.iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    float y = ((PenPoint) it.next()).getY();
                    while (it.hasNext()) {
                        y = Math.min(y, ((PenPoint) it.next()).getY());
                    }
                    Iterator<T> it2 = list.iterator();
                    if (!it2.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    float y2 = ((PenPoint) it2.next()).getY();
                    while (it2.hasNext()) {
                        y2 = Math.max(y2, ((PenPoint) it2.next()).getY());
                    }
                    fValueOf = Float.valueOf((y + y2) * 0.5f);
                }
            }
            if (fValueOf != null) {
                arrayList.add(fValueOf);
            }
        }
        return CollectionsKt.sorted(arrayList);
    }
}
