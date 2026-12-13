package com.example.xie.workbench.writing;

import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.AbstractSet;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: IndexedFontReader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010(\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001J\u001b\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\nH\u0096\u0002R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m444d2 = {"com/example/xie/workbench/writing/IndexedFontReader$read$glyphs$1$entries$1", "Lkotlin/collections/AbstractSet;", "", "", "Lcom/example/xie/workbench/writing/GfontGlyph;", "size", "", "getSize", "()I", "iterator", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class IndexedFontReader$read$glyphs$1$entries$1 extends AbstractSet<Map.Entry<? extends Character, ? extends GfontGlyph>> {
    final /* synthetic */ char[] $chars;
    final /* synthetic */ int $count;
    final /* synthetic */ IndexedFontReader$read$glyphs$1 this$0;

    IndexedFontReader$read$glyphs$1$entries$1(int i, char[] cArr, IndexedFontReader$read$glyphs$1 indexedFontReader$read$glyphs$1) {
        this.$count = i;
        this.$chars = cArr;
        this.this$0 = indexedFontReader$read$glyphs$1;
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
        return this.$count;
    }

    @Override // kotlin.collections.AbstractSet, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<Map.Entry<Character, GfontGlyph>> iterator() {
        Sequence<Character> sequenceAsSequence = ArraysKt.asSequence(this.$chars);
        final IndexedFontReader$read$glyphs$1 indexedFontReader$read$glyphs$1 = this.this$0;
        return SequencesKt.map(sequenceAsSequence, new Function1() { // from class: com.example.xie.workbench.writing.IndexedFontReader$read$glyphs$1$entries$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IndexedFontReader$read$glyphs$1$entries$1.iterator$lambda$0(indexedFontReader$read$glyphs$1, ((Character) obj).charValue());
            }
        }).iterator();
    }

    static final IndexedFontReader$read$glyphs$1$entries$1$iterator$1$1 iterator$lambda$0(IndexedFontReader$read$glyphs$1 indexedFontReader$read$glyphs$1, char c) {
        return new IndexedFontReader$read$glyphs$1$entries$1$iterator$1$1(c, indexedFontReader$read$glyphs$1);
    }
}
