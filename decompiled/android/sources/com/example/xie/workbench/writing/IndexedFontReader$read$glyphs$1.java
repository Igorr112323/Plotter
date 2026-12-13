package com.example.xie.workbench.writing;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import kotlin.Metadata;
import kotlin.collections.AbstractMap;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.p010io.CloseableKt;

/* JADX INFO: compiled from: IndexedFontReader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0096\u0002R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R&\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u000e0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m444d2 = {"com/example/xie/workbench/writing/IndexedFontReader$read$glyphs$1", "Lkotlin/collections/AbstractMap;", "", "Lcom/example/xie/workbench/writing/GfontGlyph;", "size", "", "getSize", "()I", "containsKey", "", "key", "get", "entries", "", "", "getEntries", "()Ljava/util/Set;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class IndexedFontReader$read$glyphs$1 extends AbstractMap<Character, GfontGlyph> {
    final /* synthetic */ char[] $chars;
    final /* synthetic */ int $count;
    final /* synthetic */ String $hash;
    final /* synthetic */ int[] $lengths;
    final /* synthetic */ String $name;
    final /* synthetic */ int[] $offsets;
    final /* synthetic */ Function2<Long, Integer, byte[]> $readAt;

    /* JADX WARN: Multi-variable type inference failed */
    IndexedFontReader$read$glyphs$1(int i, char[] cArr, String str, Function2<? super Long, ? super Integer, byte[]> function2, int[] iArr, int[] iArr2, String str2) {
        this.$count = i;
        this.$chars = cArr;
        this.$hash = str;
        this.$readAt = function2;
        this.$offsets = iArr;
        this.$lengths = iArr2;
        this.$name = str2;
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof Character) {
            return containsKey(((Character) obj).charValue());
        }
        return false;
    }

    public /* bridge */ boolean containsValue(GfontGlyph gfontGlyph) {
        return super.containsValue((Object) gfontGlyph);
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof GfontGlyph) {
            return containsValue((GfontGlyph) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ GfontGlyph get(Object obj) {
        if (obj instanceof Character) {
            return get(((Character) obj).charValue());
        }
        return null;
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (obj instanceof Character) {
            return get(((Character) obj).charValue());
        }
        return null;
    }

    public /* bridge */ GfontGlyph getOrDefault(char c, GfontGlyph gfontGlyph) {
        return (GfontGlyph) super.getOrDefault((Object) Character.valueOf(c), gfontGlyph);
    }

    public final /* bridge */ GfontGlyph getOrDefault(Object obj, GfontGlyph gfontGlyph) {
        return !(obj instanceof Character) ? gfontGlyph : getOrDefault(((Character) obj).charValue(), gfontGlyph);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof Character) ? obj2 : getOrDefault(((Character) obj).charValue(), (GfontGlyph) obj2);
    }

    @Override // kotlin.collections.AbstractMap
    /* JADX INFO: renamed from: getSize, reason: from getter */
    public int get$count() {
        return this.$count;
    }

    public boolean containsKey(char key) {
        return ArraysKt.binarySearch$default(this.$chars, key, 0, 0, 6, (Object) null) >= 0;
    }

    public GfontGlyph get(final char key) {
        FontWorkCancellationKt.checkFontWorkCancellation();
        final int iBinarySearch$default = ArraysKt.binarySearch$default(this.$chars, key, 0, 0, 6, (Object) null);
        if (iBinarySearch$default < 0) {
            return null;
        }
        FontGlyphCache fontGlyphCache = FontGlyphCache.INSTANCE;
        String str = this.$hash + ":" + key;
        final Function2<Long, Integer, byte[]> function2 = this.$readAt;
        final int[] iArr = this.$offsets;
        final int[] iArr2 = this.$lengths;
        final String str2 = this.$name;
        return fontGlyphCache.get(str, new Function0() { // from class: com.example.xie.workbench.writing.IndexedFontReader$read$glyphs$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return IndexedFontReader$read$glyphs$1.get$lambda$6(function2, iArr, iBinarySearch$default, iArr2, str2, key);
            }
        });
    }

    static final GfontGlyph get$lambda$6(Function2 function2, int[] iArr, int i, int[] iArr2, String str, char c) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new GZIPInputStream(new ByteArrayInputStream((byte[]) function2.invoke(Long.valueOf(iArr[i]), Integer.valueOf(iArr2[i])))));
        try {
            DataInputStream dataInputStream2 = dataInputStream;
            int i2 = dataInputStream2.readInt();
            if (2 > i2 || i2 >= 100001) {
                throw new IllegalArgumentException(("字形点数无效：" + str + "/" + c).toString());
            }
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 < i2; i3++) {
                if (i3 % 256 == 0) {
                    FontWorkCancellationKt.checkFontWorkCancellation();
                }
                arrayList.add(new PenPoint(dataInputStream2.readFloat(), dataInputStream2.readFloat()));
            }
            ArrayList arrayList2 = arrayList;
            ArrayList<PenPoint> arrayList3 = arrayList2;
            if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                for (PenPoint penPoint : arrayList3) {
                    if (Math.abs(penPoint.getX()) > Float.MAX_VALUE || Math.abs(penPoint.getY()) > Float.MAX_VALUE) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList(i2);
            for (int i4 = 0; i4 < i2; i4++) {
                arrayList4.add(Integer.valueOf(dataInputStream2.readUnsignedByte()));
            }
            ArrayList arrayList5 = arrayList4;
            if (dataInputStream2.read() != -1) {
                throw new IllegalArgumentException(("字形长度无效：" + str + "/" + c).toString());
            }
            GfontGlyph gfontGlyph = new GfontGlyph(arrayList2, arrayList5, null, null, 12, null);
            CloseableKt.closeFinally(dataInputStream, null);
            return gfontGlyph;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(dataInputStream, th);
                throw th2;
            }
        }
    }

    @Override // kotlin.collections.AbstractMap, androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap
    public Set<Map.Entry<Character, GfontGlyph>> getEntries() {
        return new IndexedFontReader$read$glyphs$1$entries$1(this.$count, this.$chars, this);
    }
}
