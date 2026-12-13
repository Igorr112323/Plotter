package com.example.xie.workbench.lesson;

import android.graphics.Bitmap;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.Rect;
import androidx.compose.p000ui.input.pointer.PointerInputChange;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.runtime.State;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* compiled from: LessonScanDialog.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
final class LessonScanDialogKt$PaperCropView$1$1$1 implements PointerInputEventHandler {
    final /* synthetic */ State<float[]> $latestCorners$delegate;
    final /* synthetic */ Bitmap $photo;
    final /* synthetic */ State<Function1<float[], Unit>> $updateCorners$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    LessonScanDialogKt$PaperCropView$1$1$1(Bitmap bitmap, State<float[]> state, State<? extends Function1<? super float[], Unit>> state2) {
        this.$photo = bitmap;
        this.$latestCorners$delegate = state;
        this.$updateCorners$delegate = state2;
    }

    private static final Rect invoke$bounds(Bitmap bitmap, PointerInputScope pointerInputScope) {
        Rect fittedPhoto;
        fittedPhoto = LessonScanDialogKt.fittedPhoto(bitmap, (int) (pointerInputScope.getBoundsSize() >> 32), (int) (pointerInputScope.getBoundsSize() & BodyPartID.bodyIdMax));
        return fittedPhoto;
    }

    @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
    public final Object invoke(final PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = Offset.INSTANCE.m5137getZeroF1C5BW0();
        final Bitmap bitmap = this.$photo;
        final State<float[]> state = this.$latestCorners$delegate;
        Function1 function1 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$PaperCropView$1$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonScanDialogKt$PaperCropView$1$1$1.invoke$lambda$1(Ref.IntRef.this, longRef, pointerInputScope, bitmap, state, (Offset) obj);
            }
        };
        final Bitmap bitmap2 = this.$photo;
        final State<float[]> state2 = this.$latestCorners$delegate;
        final State<Function1<float[], Unit>> state3 = this.$updateCorners$delegate;
        Object detectDragGestures$default = DragGestureDetectorKt.detectDragGestures$default(pointerInputScope, function1, null, null, new Function2() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$PaperCropView$1$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return LessonScanDialogKt$PaperCropView$1$1$1.invoke$lambda$2(Ref.IntRef.this, longRef, bitmap2, pointerInputScope, state2, state3, (PointerInputChange) obj, (Offset) obj2);
            }
        }, continuation, 6, null);
        return detectDragGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? detectDragGestures$default : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$1(Ref.IntRef intRef, Ref.LongRef longRef, PointerInputScope pointerInputScope, Bitmap bitmap, State state, Offset offset) {
        float[] PaperCropView$lambda$46;
        List corners;
        Rect invoke$bounds = invoke$bounds(bitmap, pointerInputScope);
        PaperCropView$lambda$46 = LessonScanDialogKt.PaperCropView$lambda$46(state);
        corners = LessonScanDialogKt.corners(invoke$bounds, PaperCropView$lambda$46);
        Iterator<Integer> it = CollectionsKt.getIndices(corners).iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        IntIterator intIterator = (IntIterator) it;
        int nextInt = intIterator.nextInt();
        if (it.hasNext()) {
            float m5120getDistanceSquaredimpl = Offset.m5120getDistanceSquaredimpl(Offset.m5125minusMKHz9U(((Offset) corners.get(nextInt)).m5131unboximpl(), offset.m5131unboximpl()));
            do {
                int nextInt2 = intIterator.nextInt();
                float m5120getDistanceSquaredimpl2 = Offset.m5120getDistanceSquaredimpl(Offset.m5125minusMKHz9U(((Offset) corners.get(nextInt2)).m5131unboximpl(), offset.m5131unboximpl()));
                if (Float.compare(m5120getDistanceSquaredimpl, m5120getDistanceSquaredimpl2) > 0) {
                    nextInt = nextInt2;
                    m5120getDistanceSquaredimpl = m5120getDistanceSquaredimpl2;
                }
            } while (it.hasNext());
        }
        intRef.element = nextInt;
        longRef.element = ((Offset) corners.get(intRef.element)).m5131unboximpl();
        if (Offset.m5119getDistanceimpl(Offset.m5125minusMKHz9U(longRef.element, offset.m5131unboximpl())) > pointerInputScope.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(28.0f))) {
            intRef.element = -1;
        }
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$2(Ref.IntRef intRef, Ref.LongRef longRef, Bitmap bitmap, PointerInputScope pointerInputScope, State state, State state2, PointerInputChange change, Offset offset) {
        float[] PaperCropView$lambda$46;
        Function1 PaperCropView$lambda$47;
        Intrinsics.checkNotNullParameter(change, "change");
        if (intRef.element < 0) {
            return Unit.INSTANCE;
        }
        change.consume();
        Rect invoke$bounds = invoke$bounds(bitmap, pointerInputScope);
        float coerceIn = RangesKt.coerceIn(Float.intBitsToFloat((int) (longRef.element >> 32)) + Float.intBitsToFloat((int) (offset.m5131unboximpl() >> 32)), invoke$bounds.getLeft(), invoke$bounds.getRight());
        float coerceIn2 = RangesKt.coerceIn(Float.intBitsToFloat((int) (longRef.element & BodyPartID.bodyIdMax)) + Float.intBitsToFloat((int) (offset.m5131unboximpl() & BodyPartID.bodyIdMax)), invoke$bounds.getTop(), invoke$bounds.getBottom());
        longRef.element = Offset.m5113constructorimpl((Float.floatToRawIntBits(coerceIn2) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(coerceIn) << 32));
        PaperCropView$lambda$46 = LessonScanDialogKt.PaperCropView$lambda$46(state);
        float[] copyOf = Arrays.copyOf(PaperCropView$lambda$46, PaperCropView$lambda$46.length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        copyOf[intRef.element * 2] = (Float.intBitsToFloat((int) (longRef.element >> 32)) - invoke$bounds.getLeft()) / (invoke$bounds.getRight() - invoke$bounds.getLeft());
        copyOf[(intRef.element * 2) + 1] = (Float.intBitsToFloat((int) (longRef.element & BodyPartID.bodyIdMax)) - invoke$bounds.getTop()) / (invoke$bounds.getBottom() - invoke$bounds.getTop());
        if (LessonPaperScan.INSTANCE.valid(copyOf)) {
            PaperCropView$lambda$47 = LessonScanDialogKt.PaperCropView$lambda$47(state2);
            PaperCropView$lambda$47.invoke(copyOf);
        }
        return Unit.INSTANCE;
    }
}
