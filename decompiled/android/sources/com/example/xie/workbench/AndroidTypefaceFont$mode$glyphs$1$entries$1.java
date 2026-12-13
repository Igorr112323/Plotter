package com.example.xie.workbench;

import com.example.xie.workbench.writing.GfontGlyph;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.AbstractSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* compiled from: AndroidTypefaceFont.kt */
@Metadata(m443d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0002*\u0002\u0000\u000b\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096\u0002R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, m444d2 = {"com/example/xie/workbench/AndroidTypefaceFont$mode$glyphs$1$entries$1", "Lkotlin/collections/AbstractSet;", "", "", "Lcom/example/xie/workbench/writing/GfontGlyph;", "size", "", "getSize", "()I", "iterator", "", "com/example/xie/workbench/AndroidTypefaceFont$mode$glyphs$1$entries$1$iterator$1$1", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class AndroidTypefaceFont$mode$glyphs$1$entries$1 extends AbstractSet<Map.Entry<? extends Character, ? extends GfontGlyph>> {
    final /* synthetic */ AndroidTypefaceFont this$0;
    final /* synthetic */ AndroidTypefaceFont$mode$glyphs$1 this$1;

    AndroidTypefaceFont$mode$glyphs$1$entries$1(AndroidTypefaceFont androidTypefaceFont, AndroidTypefaceFont$mode$glyphs$1 androidTypefaceFont$mode$glyphs$1) {
        this.this$0 = androidTypefaceFont;
        this.this$1 = androidTypefaceFont$mode$glyphs$1;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return contains((Map.Entry<Character, GfontGlyph>) obj);
        }
        return false;
    }

    public /* bridge */ boolean contains(Map.Entry<Character, GfontGlyph> entry) {
        return super.contains((Object) entry);
    }

    @Override // kotlin.collections.AbstractCollection
    public int getSize() {
        List list;
        list = this.this$0.chars;
        return list.size();
    }

    static final AndroidTypefaceFont$mode$glyphs$1$entries$1$iterator$1$1 iterator$lambda$0(AndroidTypefaceFont$mode$glyphs$1 androidTypefaceFont$mode$glyphs$1, char c) {
        return new AndroidTypefaceFont$mode$glyphs$1$entries$1$iterator$1$1(c, androidTypefaceFont$mode$glyphs$1);
    }

    @Override // kotlin.collections.AbstractSet, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<AndroidTypefaceFont$mode$glyphs$1$entries$1$iterator$1$1> iterator() {
        List list;
        list = this.this$0.chars;
        Sequence asSequence = CollectionsKt.asSequence(list);
        final AndroidTypefaceFont$mode$glyphs$1 androidTypefaceFont$mode$glyphs$1 = this.this$1;
        return SequencesKt.map(asSequence, new Function1() { // from class: com.example.xie.workbench.AndroidTypefaceFont$mode$glyphs$1$entries$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidTypefaceFont$mode$glyphs$1$entries$1.iterator$lambda$0(AndroidTypefaceFont$mode$glyphs$1.this, ((Character) obj).charValue());
            }
        }).iterator();
    }
}
