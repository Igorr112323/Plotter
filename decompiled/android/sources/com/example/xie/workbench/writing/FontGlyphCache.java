package com.example.xie.workbench.writing;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IndexedFontReader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eR*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m444d2 = {"Lcom/example/xie/workbench/writing/FontGlyphCache;", "", "<init>", "()V", "cache", "Ljava/util/LinkedHashMap;", "", "Lcom/example/xie/workbench/writing/GfontGlyph;", "Lkotlin/collections/LinkedHashMap;", "points", "", "get", "key", "load", "Lkotlin/Function0;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class FontGlyphCache {
    private static int points;
    public static final FontGlyphCache INSTANCE = new FontGlyphCache();
    private static final LinkedHashMap<String, GfontGlyph> cache = new LinkedHashMap<>(128, 0.75f, true);
    public static final int $stable = 8;

    private FontGlyphCache() {
    }

    public final synchronized GfontGlyph get(String key, Function0<GfontGlyph> load) {
        LinkedHashMap<String, GfontGlyph> linkedHashMap;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(load, "load");
        GfontGlyph gfontGlyph = cache.get(key);
        if (gfontGlyph != null) {
            return gfontGlyph;
        }
        GfontGlyph gfontGlyphInvoke = load.invoke();
        while (true) {
            linkedHashMap = cache;
            if (linkedHashMap.isEmpty() || (linkedHashMap.size() < 512 && points + gfontGlyphInvoke.getPoints().size() <= 100000)) {
                break;
            }
            Iterator<Map.Entry<String, GfontGlyph>> it = linkedHashMap.entrySet().iterator();
            points -= it.next().getValue().getPoints().size();
            it.remove();
        }
        linkedHashMap.put(key, gfontGlyphInvoke);
        points += gfontGlyphInvoke.getPoints().size();
        return gfontGlyphInvoke;
    }
}
