package com.example.xie.workbench.fonts;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.input.pointer.PointerInputChange;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* compiled from: PhotoPanels.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
final class PhotoPanelsKt$PhotoReviewPanel$3$1$1 implements PointerInputEventHandler {
    final /* synthetic */ State<PhotoSample> $current$delegate;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ MutableIntState $index$delegate;
    final /* synthetic */ MutableState<List<PenPoint>> $live$delegate;

    /* renamed from: $w */
    final /* synthetic */ FontWorkspace f304$w;

    PhotoPanelsKt$PhotoReviewPanel$3$1$1(boolean z, MutableState<List<PenPoint>> mutableState, FontWorkspace fontWorkspace, MutableIntState mutableIntState, State<PhotoSample> state) {
        this.$enabled = z;
        this.$live$delegate = mutableState;
        this.f304$w = fontWorkspace;
        this.$index$delegate = mutableIntState;
        this.$current$delegate = state;
    }

    @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
    public final Object invoke(final PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        if (!this.$enabled) {
            return Unit.INSTANCE;
        }
        final MutableState<List<PenPoint>> mutableState = this.$live$delegate;
        Function1 function1 = new Function1() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$PhotoReviewPanel$3$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhotoPanelsKt$PhotoReviewPanel$3$1$1.invoke$lambda$0(PointerInputScope.this, mutableState, (Offset) obj);
            }
        };
        final FontWorkspace fontWorkspace = this.f304$w;
        final MutableState<List<PenPoint>> mutableState2 = this.$live$delegate;
        final MutableIntState mutableIntState = this.$index$delegate;
        final State<PhotoSample> state = this.$current$delegate;
        Function0 function0 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$PhotoReviewPanel$3$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhotoPanelsKt$PhotoReviewPanel$3$1$1.invoke$lambda$1(FontWorkspace.this, mutableState2, mutableIntState, state);
            }
        };
        final MutableState<List<PenPoint>> mutableState3 = this.$live$delegate;
        Function0 function02 = new Function0() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$PhotoReviewPanel$3$1$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhotoPanelsKt$PhotoReviewPanel$3$1$1.invoke$lambda$2(MutableState.this);
            }
        };
        final MutableState<List<PenPoint>> mutableState4 = this.$live$delegate;
        Object detectDragGestures = DragGestureDetectorKt.detectDragGestures(pointerInputScope, function1, function0, function02, new Function2() { // from class: com.example.xie.workbench.fonts.PhotoPanelsKt$PhotoReviewPanel$3$1$1$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PhotoPanelsKt$PhotoReviewPanel$3$1$1.invoke$lambda$3(PointerInputScope.this, mutableState4, (PointerInputChange) obj, (Offset) obj2);
            }
        }, continuation);
        return detectDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? detectDragGestures : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$0(PointerInputScope pointerInputScope, MutableState mutableState, Offset offset) {
        mutableState.setValue(CollectionsKt.listOf(new PenPoint(RangesKt.coerceIn(Float.intBitsToFloat((int) (offset.m5131unboximpl() >> 32)) / ((int) (pointerInputScope.getBoundsSize() >> 32)), 0.0f, 1.0f), RangesKt.coerceIn(Float.intBitsToFloat((int) (offset.m5131unboximpl() & BodyPartID.bodyIdMax)) / ((int) (pointerInputScope.getBoundsSize() & BodyPartID.bodyIdMax)), 0.0f, 1.0f))));
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$1(FontWorkspace fontWorkspace, MutableState mutableState, MutableIntState mutableIntState, State state) {
        List PhotoReviewPanel$lambda$67;
        int PhotoReviewPanel$lambda$51;
        PhotoSample PhotoReviewPanel$lambda$65;
        PhotoSample PhotoReviewPanel$lambda$652;
        List PhotoReviewPanel$lambda$672;
        PhotoReviewPanel$lambda$67 = PhotoPanelsKt.PhotoReviewPanel$lambda$67(mutableState);
        if (PhotoReviewPanel$lambda$67.size() > 1) {
            PhotoReviewPanel$lambda$51 = PhotoPanelsKt.PhotoReviewPanel$lambda$51(mutableIntState);
            PhotoReviewPanel$lambda$65 = PhotoPanelsKt.PhotoReviewPanel$lambda$65(state);
            PhotoReviewPanel$lambda$652 = PhotoPanelsKt.PhotoReviewPanel$lambda$65(state);
            List<PenStroke> strokes = PhotoReviewPanel$lambda$652.getStrokes();
            PhotoReviewPanel$lambda$672 = PhotoPanelsKt.PhotoReviewPanel$lambda$67(mutableState);
            fontWorkspace.updatePhoto$app(PhotoReviewPanel$lambda$51, PhotoSample.copy$default(PhotoReviewPanel$lambda$65, (char) 0, CollectionsKt.plus((Collection<? extends PenStroke>) strokes, new PenStroke(PhotoReviewPanel$lambda$672, null, null, 0, 14, null)), 0.0f, null, false, false, (char) 0, 93, null));
        }
        mutableState.setValue(CollectionsKt.emptyList());
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$2(MutableState mutableState) {
        mutableState.setValue(CollectionsKt.emptyList());
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$3(PointerInputScope pointerInputScope, MutableState mutableState, PointerInputChange change, Offset offset) {
        List PhotoReviewPanel$lambda$67;
        Intrinsics.checkNotNullParameter(change, "change");
        change.consume();
        PhotoReviewPanel$lambda$67 = PhotoPanelsKt.PhotoReviewPanel$lambda$67(mutableState);
        mutableState.setValue(CollectionsKt.plus((Collection<? extends PenPoint>) PhotoReviewPanel$lambda$67, new PenPoint(RangesKt.coerceIn(Float.intBitsToFloat((int) (change.getPosition() >> 32)) / ((int) (pointerInputScope.getBoundsSize() >> 32)), 0.0f, 1.0f), RangesKt.coerceIn(Float.intBitsToFloat((int) (change.getPosition() & BodyPartID.bodyIdMax)) / ((int) (pointerInputScope.getBoundsSize() & BodyPartID.bodyIdMax)), 0.0f, 1.0f))));
        return Unit.INSTANCE;
    }
}
