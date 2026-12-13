package com.example.xie.workbench.table;

import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.input.pointer.PointerInputChange;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import com.example.xie.workbench.PreviewPaperLayout;
import com.example.xie.workbench.PreviewRulersKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* JADX INFO: compiled from: TableOpenSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
final class TableOpenSheetKt$PdfSelectionPreview$2$1 implements PointerInputEventHandler {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function1<RectF, Unit> $onChange;

    /* JADX WARN: Multi-variable type inference failed */
    TableOpenSheetKt$PdfSelectionPreview$2$1(boolean z, Bitmap bitmap, Function1<? super RectF, Unit> function1) {
        this.$enabled = z;
        this.$bitmap = bitmap;
        this.$onChange = function1;
    }

    @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        if (!this.$enabled) {
            return Unit.INSTANCE;
        }
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = Offset.INSTANCE.m5137getZeroF1C5BW0();
        final PreviewPaperLayout previewPaperLayout = PreviewRulersKt.previewPaperLayout((int) (pointerInputScope.getBoundsSize() >> 32), (int) (pointerInputScope.getBoundsSize() & BodyPartID.bodyIdMax), this.$bitmap.getWidth(), this.$bitmap.getHeight(), pointerInputScope.getDensity(), 1.0f, false, (128 & 128) != 0 ? false : false);
        Function1 function1 = new Function1() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$PdfSelectionPreview$2$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TableOpenSheetKt$PdfSelectionPreview$2$1.invoke$lambda$0(longRef, previewPaperLayout, (Offset) obj);
            }
        };
        Function0 function0 = new Function0() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$PdfSelectionPreview$2$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        final Function1<RectF, Unit> function2 = this.$onChange;
        Object objDetectDragGestures$default = DragGestureDetectorKt.detectDragGestures$default(pointerInputScope, function1, function0, null, new Function2() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$PdfSelectionPreview$2$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TableOpenSheetKt$PdfSelectionPreview$2$1.invoke$lambda$2(function2, longRef, previewPaperLayout, (PointerInputChange) obj, (Offset) obj2);
            }
        }, continuation, 4, null);
        return objDetectDragGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectDragGestures$default : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$0(Ref.LongRef longRef, PreviewPaperLayout previewPaperLayout, Offset offset) {
        longRef.element = invoke$point(previewPaperLayout, offset.m5131unboximpl());
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$2(Function1 function1, Ref.LongRef longRef, PreviewPaperLayout previewPaperLayout, PointerInputChange change, Offset offset) {
        Intrinsics.checkNotNullParameter(change, "change");
        change.consume();
        long jInvoke$point = invoke$point(previewPaperLayout, change.getPosition());
        int i = (int) (jInvoke$point >> 32);
        float fMin = Math.min(Float.intBitsToFloat((int) (longRef.element >> 32)), Float.intBitsToFloat(i));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (longRef.element & BodyPartID.bodyIdMax));
        int i2 = (int) (jInvoke$point & BodyPartID.bodyIdMax);
        function1.invoke(new RectF(fMin, Math.min(fIntBitsToFloat, Float.intBitsToFloat(i2)), Math.max(Float.intBitsToFloat((int) (longRef.element >> 32)), Float.intBitsToFloat(i)), Math.max(Float.intBitsToFloat((int) (longRef.element & BodyPartID.bodyIdMax)), Float.intBitsToFloat(i2))));
        return Unit.INSTANCE;
    }

    private static final long invoke$point(PreviewPaperLayout previewPaperLayout, long j) {
        float fCoerceIn = RangesKt.coerceIn((Float.intBitsToFloat((int) (j >> 32)) - previewPaperLayout.getLeft()) / (previewPaperLayout.getRight() - previewPaperLayout.getLeft()), 0.0f, 1.0f);
        float fCoerceIn2 = RangesKt.coerceIn((Float.intBitsToFloat((int) (j & BodyPartID.bodyIdMax)) - previewPaperLayout.getTop()) / (previewPaperLayout.getBottom() - previewPaperLayout.getTop()), 0.0f, 1.0f);
        return Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(fCoerceIn)) << 32) | (((long) Float.floatToRawIntBits(fCoerceIn2)) & BodyPartID.bodyIdMax));
    }
}
