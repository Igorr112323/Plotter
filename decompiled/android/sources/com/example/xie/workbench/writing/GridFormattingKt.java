package com.example.xie.workbench.writing;

import com.example.xie.workbench.EditorDraft;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: GridFormatting.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, m444d2 = {"withEditedText", "Lcom/example/xie/workbench/EditorDraft;", "value", "", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class GridFormattingKt {
    public static final EditorDraft withEditedText(EditorDraft editorDraft, String value) {
        Intrinsics.checkNotNullParameter(editorDraft, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(editorDraft.getText(), value)) {
            return editorDraft;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        while (intRef.element < Math.min(editorDraft.getText().length(), value.length()) && editorDraft.getText().charAt(intRef.element) == value.charAt(intRef.element)) {
            intRef.element++;
        }
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = editorDraft.getText().length();
        Ref.IntRef intRef3 = new Ref.IntRef();
        intRef3.element = value.length();
        while (intRef2.element > intRef.element && intRef3.element > intRef.element && editorDraft.getText().charAt(intRef2.element - 1) == value.charAt(intRef3.element - 1)) {
            intRef2.element--;
            intRef3.element--;
        }
        if (intRef.element == 0 && intRef2.element == editorDraft.getText().length()) {
            return editorDraft.copy((12287 & 1) != 0 ? editorDraft.mode : null, (12287 & 2) != 0 ? editorDraft.text : value, (12287 & 4) != 0 ? editorDraft.parameters : null, (12287 & 8) != 0 ? editorDraft.page : 0, (12287 & 16) != 0 ? editorDraft.asset : null, (12287 & 32) != 0 ? editorDraft.fontChoices : null, (12287 & 64) != 0 ? editorDraft.saved : false, (12287 & 128) != 0 ? editorDraft.desktopExtensions : null, (12287 & 256) != 0 ? editorDraft.writingEffects : null, (12287 & 512) != 0 ? editorDraft.baselineOverrides : CollectionsKt.emptyList(), (12287 & 1024) != 0 ? editorDraft.fondant : null, (12287 & 2048) != 0 ? editorDraft.grid : GridFormatting.copy$default(editorDraft.getGrid(), CollectionsKt.emptyList(), null, null, 6, null), (12287 & 4096) != 0 ? editorDraft.note : NoteFormatting.copy$default(editorDraft.getNote(), CollectionsKt.emptyList(), null, null, 0.0f, 0.0f, 0.0f, null, 126, null), (12287 & 8192) != 0 ? editorDraft.lesson : null);
        }
        int i = intRef3.element - intRef2.element;
        List<BaselineOverride> baselineOverrides = editorDraft.getBaselineOverrides();
        ArrayList arrayList = new ArrayList();
        for (BaselineOverride baselineOverride : baselineOverrides) {
            List<Pair<Integer, Integer>> listWithEditedText$remap = withEditedText$remap(intRef, intRef2, i, intRef3, baselineOverride.getStart(), baselineOverride.getEnd());
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listWithEditedText$remap, 10));
            Iterator<T> it = listWithEditedText$remap.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                arrayList2.add(new BaselineOverride(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), baselineOverride.getValue()));
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        ArrayList arrayList3 = arrayList;
        GridFormatting grid = editorDraft.getGrid();
        List<TextSizeOverride> textSizes = editorDraft.getGrid().getTextSizes();
        ArrayList arrayList4 = new ArrayList();
        for (TextSizeOverride textSizeOverride : textSizes) {
            List<Pair<Integer, Integer>> listWithEditedText$remap2 = withEditedText$remap(intRef, intRef2, i, intRef3, textSizeOverride.getStart(), textSizeOverride.getEnd());
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listWithEditedText$remap2, 10));
            Iterator<T> it2 = listWithEditedText$remap2.iterator();
            while (it2.hasNext()) {
                Pair pair2 = (Pair) it2.next();
                arrayList5.add(new TextSizeOverride(((Number) pair2.getFirst()).intValue(), ((Number) pair2.getSecond()).intValue(), textSizeOverride.getPercent()));
            }
            CollectionsKt.addAll(arrayList4, arrayList5);
        }
        GridFormatting gridFormattingCopy$default = GridFormatting.copy$default(grid, arrayList4, null, null, 6, null);
        NoteFormatting note = editorDraft.getNote();
        List<NoteTextStyle> spans = editorDraft.getNote().getSpans();
        ArrayList arrayList6 = new ArrayList();
        for (NoteTextStyle noteTextStyle : spans) {
            List<Pair<Integer, Integer>> listWithEditedText$remap3 = withEditedText$remap(intRef, intRef2, i, intRef3, noteTextStyle.getStart(), noteTextStyle.getEnd());
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listWithEditedText$remap3, 10));
            Iterator<T> it3 = listWithEditedText$remap3.iterator();
            while (it3.hasNext()) {
                Pair pair3 = (Pair) it3.next();
                arrayList7.add(NoteTextStyle.copy$default(noteTextStyle, ((Number) pair3.getFirst()).intValue(), ((Number) pair3.getSecond()).intValue(), null, null, null, null, null, null, null, false, null, 2044, null));
            }
            CollectionsKt.addAll(arrayList6, arrayList7);
        }
        return editorDraft.copy((12287 & 1) != 0 ? editorDraft.mode : null, (12287 & 2) != 0 ? editorDraft.text : value, (12287 & 4) != 0 ? editorDraft.parameters : null, (12287 & 8) != 0 ? editorDraft.page : 0, (12287 & 16) != 0 ? editorDraft.asset : null, (12287 & 32) != 0 ? editorDraft.fontChoices : null, (12287 & 64) != 0 ? editorDraft.saved : false, (12287 & 128) != 0 ? editorDraft.desktopExtensions : null, (12287 & 256) != 0 ? editorDraft.writingEffects : null, (12287 & 512) != 0 ? editorDraft.baselineOverrides : arrayList3, (12287 & 1024) != 0 ? editorDraft.fondant : null, (12287 & 2048) != 0 ? editorDraft.grid : gridFormattingCopy$default, (12287 & 4096) != 0 ? editorDraft.note : NoteFormatting.copy$default(note, arrayList6, null, null, 0.0f, 0.0f, 0.0f, null, 126, null), (12287 & 8192) != 0 ? editorDraft.lesson : null);
    }

    private static final List<Pair<Integer, Integer>> withEditedText$remap(Ref.IntRef intRef, Ref.IntRef intRef2, int i, Ref.IntRef intRef3, int i2, int i3) {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (i2 < intRef.element) {
            listCreateListBuilder.add(TuplesKt.m451to(Integer.valueOf(i2), Integer.valueOf(Math.min(i3, intRef.element))));
        }
        if (i3 > intRef2.element) {
            listCreateListBuilder.add(TuplesKt.m451to(Integer.valueOf(Math.max(i2, intRef2.element) + i), Integer.valueOf(i + i3)));
        }
        if (i2 <= intRef.element && i3 > intRef.element && intRef3.element > intRef.element) {
            listCreateListBuilder.add(TuplesKt.m451to(Integer.valueOf(intRef.element), Integer.valueOf(intRef3.element)));
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listBuild) {
            Pair pair = (Pair) obj;
            if (((Number) pair.getSecond()).intValue() > ((Number) pair.getFirst()).intValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
