package com.example.xie.workbench;

import com.example.xie.workbench.writing.FontGlyphCache;
import com.example.xie.workbench.writing.GfontGlyph;
import com.example.xie.workbench.writing.TextGlyphPathMode;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractMap;
import kotlin.jvm.functions.Function0;

/* compiled from: AndroidTypefaceFont.kt */
@Metadata(m443d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0096\u0002R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R&\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u000e0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m444d2 = {"com/example/xie/workbench/AndroidTypefaceFont$mode$glyphs$1", "Lkotlin/collections/AbstractMap;", "", "Lcom/example/xie/workbench/writing/GfontGlyph;", "size", "", "getSize", "()I", "containsKey", "", "key", "get", "entries", "", "", "getEntries", "()Ljava/util/Set;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class AndroidTypefaceFont$mode$glyphs$1 extends AbstractMap<Character, GfontGlyph> {
    final /* synthetic */ TextGlyphPathMode $mode;
    final /* synthetic */ AndroidTypefaceFont this$0;

    AndroidTypefaceFont$mode$glyphs$1(AndroidTypefaceFont androidTypefaceFont, TextGlyphPathMode textGlyphPathMode) {
        this.this$0 = androidTypefaceFont;
        this.$mode = textGlyphPathMode;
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
        return (GfontGlyph) super.getOrDefault((Object) Character.valueOf(c), (Character) gfontGlyph);
    }

    public final /* bridge */ GfontGlyph getOrDefault(Object obj, GfontGlyph gfontGlyph) {
        return !(obj instanceof Character) ? gfontGlyph : getOrDefault(((Character) obj).charValue(), gfontGlyph);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof Character) ? obj2 : getOrDefault(((Character) obj).charValue(), (GfontGlyph) obj2);
    }

    @Override // kotlin.collections.AbstractMap
    public int getSize() {
        List list;
        list = this.this$0.chars;
        return list.size();
    }

    public boolean containsKey(char key) {
        Set set;
        set = this.this$0.coverage;
        return set.contains(Character.valueOf(key));
    }

    public GfontGlyph get(final char key) {
        Set set;
        String str;
        int i;
        set = this.this$0.coverage;
        if (!set.contains(Character.valueOf(key))) {
            return null;
        }
        FontGlyphCache fontGlyphCache = FontGlyphCache.INSTANCE;
        str = this.this$0.hash;
        TextGlyphPathMode textGlyphPathMode = this.$mode;
        i = this.this$0.skeletonResolution;
        String str2 = str + ":" + textGlyphPathMode + ":" + i + ":" + key;
        final AndroidTypefaceFont androidTypefaceFont = this.this$0;
        final TextGlyphPathMode textGlyphPathMode2 = this.$mode;
        return fontGlyphCache.get(str2, new Function0() { // from class: com.example.xie.workbench.AndroidTypefaceFont$mode$glyphs$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                GfontGlyph glyph;
                glyph = AndroidTypefaceFont.this.glyph(key, textGlyphPathMode2);
                return glyph;
            }
        });
    }

    @Override // kotlin.collections.AbstractMap, androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap
    public Set<Map.Entry<Character, GfontGlyph>> getEntries() {
        return new AndroidTypefaceFont$mode$glyphs$1$entries$1(this.this$0, this);
    }
}
