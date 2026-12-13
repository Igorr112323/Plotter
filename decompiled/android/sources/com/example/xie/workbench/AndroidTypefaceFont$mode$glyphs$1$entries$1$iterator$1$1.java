package com.example.xie.workbench;

import com.example.xie.workbench.writing.GfontGlyph;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: AndroidTypefaceFont.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010&\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m444d2 = {"com/example/xie/workbench/AndroidTypefaceFont$mode$glyphs$1$entries$1$iterator$1$1", "", "", "Lcom/example/xie/workbench/writing/GfontGlyph;", "key", "getKey", "()Ljava/lang/Character;", "value", "getValue", "()Lcom/example/xie/workbench/writing/GfontGlyph;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class AndroidTypefaceFont$mode$glyphs$1$entries$1$iterator$1$1 implements Map.Entry<Character, GfontGlyph>, KMappedMarker {

    /* JADX INFO: renamed from: $c */
    final /* synthetic */ char f227$c;
    private final char key;
    final /* synthetic */ AndroidTypefaceFont$mode$glyphs$1 this$0;

    /* JADX INFO: renamed from: setValue, reason: avoid collision after fix types in other method */
    public GfontGlyph setValue2(GfontGlyph gfontGlyph) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map.Entry
    public /* bridge */ /* synthetic */ GfontGlyph setValue(GfontGlyph gfontGlyph) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    AndroidTypefaceFont$mode$glyphs$1$entries$1$iterator$1$1(char c, AndroidTypefaceFont$mode$glyphs$1 androidTypefaceFont$mode$glyphs$1) {
        this.f227$c = c;
        this.this$0 = androidTypefaceFont$mode$glyphs$1;
        this.key = c;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Map.Entry
    public Character getKey() {
        return Character.valueOf(this.key);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Map.Entry
    public GfontGlyph getValue() {
        Object obj = this.this$0.get((Object) Character.valueOf(this.f227$c));
        Intrinsics.checkNotNull(obj);
        return (GfontGlyph) obj;
    }
}
