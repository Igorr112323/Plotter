package com.example.xie.workbench.writing;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.Rect;
import androidx.compose.p000ui.input.pointer.PointerInputChange;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.runtime.MutableState;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.PreviewPaperLayout;
import com.example.xie.workbench.PreviewRulersKt;
import com.example.xie.workbench.WorkbenchState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* compiled from: NoteEditor.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
final class NoteEditorKt$TextPreviewSelection$2$3$1 implements PointerInputEventHandler {
    final /* synthetic */ MutableState<Offset> $cursor$delegate;
    final /* synthetic */ Density $density;
    final /* synthetic */ PathDocument $document;
    final /* synthetic */ EditorDraft $draft;
    final /* synthetic */ List<Pair<GlyphPlacement, Rect>> $glyphBounds;
    final /* synthetic */ CreationMode $mode;
    final /* synthetic */ MutableState<Offset> $origin$delegate;
    final /* synthetic */ WorkbenchState $state;

    NoteEditorKt$TextPreviewSelection$2$3$1(PathDocument pathDocument, Density density, MutableState<Offset> mutableState, MutableState<Offset> mutableState2, WorkbenchState workbenchState, CreationMode creationMode, List<Pair<GlyphPlacement, Rect>> list, EditorDraft editorDraft) {
        this.$document = pathDocument;
        this.$density = density;
        this.$origin$delegate = mutableState;
        this.$cursor$delegate = mutableState2;
        this.$state = workbenchState;
        this.$mode = creationMode;
        this.$glyphBounds = list;
        this.$draft = editorDraft;
    }

    private static final long invoke$paper(PointerInputScope pointerInputScope, PathDocument pathDocument, Density density, long j) {
        PreviewPaperLayout previewPaperLayout = PreviewRulersKt.previewPaperLayout((int) (pointerInputScope.getBoundsSize() >> 32), (int) (pointerInputScope.getBoundsSize() & BodyPartID.bodyIdMax), pathDocument.getPaperWidthMm(), pathDocument.getPaperHeightMm(), density.getDensity(), density.getFontScale(), true, true);
        float intBitsToFloat = ((Float.intBitsToFloat((int) (j >> 32)) - previewPaperLayout.getLeft()) / previewPaperLayout.getScale()) + pathDocument.getViewportLeftMm();
        float intBitsToFloat2 = ((Float.intBitsToFloat((int) (j & BodyPartID.bodyIdMax)) - previewPaperLayout.getTop()) / previewPaperLayout.getScale()) + pathDocument.getViewportTopMm();
        return Offset.m5113constructorimpl((Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & BodyPartID.bodyIdMax));
    }

    private static final void invoke$select(WorkbenchState workbenchState, CreationMode creationMode, List<Pair<GlyphPlacement, Rect>> list, EditorDraft editorDraft, MutableState<Offset> mutableState, MutableState<Offset> mutableState2) {
        Offset TextPreviewSelection$lambda$46;
        Offset TextPreviewSelection$lambda$49;
        TextPreviewSelection$lambda$46 = NoteEditorKt.TextPreviewSelection$lambda$46(mutableState);
        if (TextPreviewSelection$lambda$46 != null) {
            long m5131unboximpl = TextPreviewSelection$lambda$46.m5131unboximpl();
            TextPreviewSelection$lambda$49 = NoteEditorKt.TextPreviewSelection$lambda$49(mutableState2);
            if (TextPreviewSelection$lambda$49 != null) {
                long m5131unboximpl2 = TextPreviewSelection$lambda$49.m5131unboximpl();
                int i = (int) (m5131unboximpl >> 32);
                int i2 = (int) (m5131unboximpl2 >> 32);
                float min = Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
                int i3 = (int) (m5131unboximpl & BodyPartID.bodyIdMax);
                float intBitsToFloat = Float.intBitsToFloat(i3);
                int i4 = (int) (m5131unboximpl2 & BodyPartID.bodyIdMax);
                Rect inflate = new Rect(min, Math.min(intBitsToFloat, Float.intBitsToFloat(i4)), Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)), Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))).inflate(0.8f);
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((Rect) ((Pair) obj).getSecond()).overlaps(inflate)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add((GlyphPlacement) ((Pair) it.next()).getFirst());
                }
                workbenchState.selectText(creationMode, NoteEditorKt.noteGlyphRanges(arrayList3, editorDraft.getText().length()));
            }
        }
    }

    static final Unit invoke$lambda$2(PointerInputScope pointerInputScope, PathDocument pathDocument, Density density, MutableState mutableState, MutableState mutableState2, WorkbenchState workbenchState, CreationMode creationMode, List list, EditorDraft editorDraft, Offset offset) {
        Offset TextPreviewSelection$lambda$46;
        mutableState.setValue(Offset.m5110boximpl(invoke$paper(pointerInputScope, pathDocument, density, offset.m5131unboximpl())));
        TextPreviewSelection$lambda$46 = NoteEditorKt.TextPreviewSelection$lambda$46(mutableState);
        mutableState2.setValue(TextPreviewSelection$lambda$46);
        invoke$select(workbenchState, creationMode, list, editorDraft, mutableState, mutableState2);
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
    public final Object invoke(final PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final PathDocument pathDocument = this.$document;
        final Density density = this.$density;
        final MutableState<Offset> mutableState = this.$origin$delegate;
        final MutableState<Offset> mutableState2 = this.$cursor$delegate;
        final WorkbenchState workbenchState = this.$state;
        final CreationMode creationMode = this.$mode;
        final List<Pair<GlyphPlacement, Rect>> list = this.$glyphBounds;
        final EditorDraft editorDraft = this.$draft;
        Function1 function1 = new Function1() { // from class: com.example.xie.workbench.writing.NoteEditorKt$TextPreviewSelection$2$3$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NoteEditorKt$TextPreviewSelection$2$3$1.invoke$lambda$2(PointerInputScope.this, pathDocument, density, mutableState, mutableState2, workbenchState, creationMode, list, editorDraft, (Offset) obj);
            }
        };
        final MutableState<Offset> mutableState3 = this.$origin$delegate;
        final MutableState<Offset> mutableState4 = this.$cursor$delegate;
        Function0 function0 = new Function0() { // from class: com.example.xie.workbench.writing.NoteEditorKt$TextPreviewSelection$2$3$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NoteEditorKt$TextPreviewSelection$2$3$1.invoke$lambda$3(MutableState.this, mutableState4);
            }
        };
        final MutableState<Offset> mutableState5 = this.$origin$delegate;
        final MutableState<Offset> mutableState6 = this.$cursor$delegate;
        Function0 function02 = new Function0() { // from class: com.example.xie.workbench.writing.NoteEditorKt$TextPreviewSelection$2$3$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NoteEditorKt$TextPreviewSelection$2$3$1.invoke$lambda$4(MutableState.this, mutableState6);
            }
        };
        final PathDocument pathDocument2 = this.$document;
        final Density density2 = this.$density;
        final MutableState<Offset> mutableState7 = this.$cursor$delegate;
        final WorkbenchState workbenchState2 = this.$state;
        final CreationMode creationMode2 = this.$mode;
        final List<Pair<GlyphPlacement, Rect>> list2 = this.$glyphBounds;
        final EditorDraft editorDraft2 = this.$draft;
        final MutableState<Offset> mutableState8 = this.$origin$delegate;
        Object detectDragGesturesAfterLongPress = DragGestureDetectorKt.detectDragGesturesAfterLongPress(pointerInputScope, function1, function0, function02, new Function2() { // from class: com.example.xie.workbench.writing.NoteEditorKt$TextPreviewSelection$2$3$1$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return NoteEditorKt$TextPreviewSelection$2$3$1.invoke$lambda$5(PointerInputScope.this, pathDocument2, density2, mutableState7, workbenchState2, creationMode2, list2, editorDraft2, mutableState8, (PointerInputChange) obj, (Offset) obj2);
            }
        }, continuation);
        return detectDragGesturesAfterLongPress == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? detectDragGesturesAfterLongPress : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$3(MutableState mutableState, MutableState mutableState2) {
        mutableState.setValue(null);
        mutableState2.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$4(MutableState mutableState, MutableState mutableState2) {
        mutableState.setValue(null);
        mutableState2.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$5(PointerInputScope pointerInputScope, PathDocument pathDocument, Density density, MutableState mutableState, WorkbenchState workbenchState, CreationMode creationMode, List list, EditorDraft editorDraft, MutableState mutableState2, PointerInputChange change, Offset offset) {
        Intrinsics.checkNotNullParameter(change, "change");
        change.consume();
        mutableState.setValue(Offset.m5110boximpl(invoke$paper(pointerInputScope, pathDocument, density, change.getPosition())));
        invoke$select(workbenchState, creationMode, list, editorDraft, mutableState2, mutableState);
        return Unit.INSTANCE;
    }
}
