package com.example.xie.workbench;

import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.unit.IntSize;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* JADX INFO: compiled from: PreviewViewport.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0001\u0018\u0000 -2\u00020\u0001:\u0001-B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b \u0010\u0018J%\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010*J\u0006\u0010+\u001a\u00020\tJ\u0006\u0010,\u001a\u00020\tR\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00038F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R+\u0010\u0014\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001d¨\u0006."}, m444d2 = {"Lcom/example/xie/workbench/PreviewViewportState;", "", "initialZoom", "", "initialPan", "Landroidx/compose/ui/geometry/Offset;", "record", "Lkotlin/Function1;", "", "", "<init>", "(FJLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "<set-?>", "zoom", "getZoom", "()F", "setZoom", "(F)V", "zoom$delegate", "Landroidx/compose/runtime/MutableFloatState;", "pan", "getPan-F1C5BW0", "()J", "setPan-k-4lQ0M", "(J)V", "pan$delegate", "Landroidx/compose/runtime/MutableState;", "viewportSize", "Landroidx/compose/ui/unit/IntSize;", OperatorName.SET_LINE_CAPSTYLE, "resize", "size", "resize-ozmzZPI", "transform", "factor", "movement", "focus", "transform-2x9bVx0", "(FJJ)V", "constrain", "value", "constrain-MK-Hz9U", "(J)J", "reset", "finishInteraction", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class PreviewViewportState {
    public static final int $stable = 0;
    public static final float MAX_ZOOM = 5.0f;
    public static final float MIN_ZOOM = 0.5f;

    /* JADX INFO: renamed from: pan$delegate, reason: from kotlin metadata */
    private final MutableState pan;
    private final Function1<String, Unit> record;
    private long viewportSize;

    /* JADX INFO: renamed from: zoom$delegate, reason: from kotlin metadata */
    private final MutableFloatState zoom;

    public /* synthetic */ PreviewViewportState(float f, long j, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, j, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private PreviewViewportState(float f, long j, Function1<? super String, Unit> record) {
        Intrinsics.checkNotNullParameter(record, "record");
        this.record = record;
        this.zoom = PrimitiveSnapshotStateKt.mutableFloatStateOf(RangesKt.coerceIn(f, 0.5f, 5.0f));
        this.pan = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m5110boximpl(j), null, 2, null);
        this.viewportSize = IntSize.INSTANCE.m8325getZeroYbymL2g();
    }

    public /* synthetic */ PreviewViewportState(float f, long j, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 1.0f : f, (i & 2) != 0 ? Offset.INSTANCE.m5137getZeroF1C5BW0() : j, (i & 4) != 0 ? new Function1() { // from class: com.example.xie.workbench.PreviewViewportState$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PreviewViewportState._init_$lambda$0((String) obj);
            }
        } : function1, null);
    }

    static final Unit _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private final void setZoom(float f) {
        this.zoom.setFloatValue(f);
    }

    public final float getZoom() {
        return this.zoom.getFloatValue();
    }

    /* JADX INFO: renamed from: setPan-k-4lQ0M, reason: not valid java name */
    private final void m8620setPank4lQ0M(long j) {
        this.pan.setValue(Offset.m5110boximpl(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getPan-F1C5BW0, reason: not valid java name */
    public final long m8621getPanF1C5BW0() {
        return ((Offset) this.pan.getValue()).m5131unboximpl();
    }

    /* JADX INFO: renamed from: resize-ozmzZPI, reason: not valid java name */
    public final void m8622resizeozmzZPI(long size) {
        this.viewportSize = size;
        m8620setPank4lQ0M(m8619constrainMKHz9U(m8621getPanF1C5BW0()));
    }

    /* JADX INFO: renamed from: transform-2x9bVx0, reason: not valid java name */
    public final void m8623transform2x9bVx0(float factor, long movement, long focus) {
        if (Math.abs(factor) > Float.MAX_VALUE || factor <= 0.0f || Math.abs(Float.intBitsToFloat((int) (movement >> 32))) > Float.MAX_VALUE || Math.abs(Float.intBitsToFloat((int) (movement & BodyPartID.bodyIdMax))) > Float.MAX_VALUE || Math.abs(Float.intBitsToFloat((int) (focus >> 32))) > Float.MAX_VALUE || Math.abs(Float.intBitsToFloat((int) (focus & BodyPartID.bodyIdMax))) > Float.MAX_VALUE) {
            return;
        }
        long j = this.viewportSize;
        if (((int) (j >> 32)) <= 0 || ((int) (j & BodyPartID.bodyIdMax)) <= 0) {
            return;
        }
        float fCoerceIn = RangesKt.coerceIn(getZoom() * factor, 0.5f, 5.0f);
        float zoom = fCoerceIn / getZoom();
        long j2 = this.viewportSize;
        float f = ((int) (j2 >> 32)) / 2.0f;
        long jM5113constructorimpl = Offset.m5113constructorimpl((BodyPartID.bodyIdMax & ((long) Float.floatToRawIntBits(((int) (j2 & BodyPartID.bodyIdMax)) / 2.0f))) | (Float.floatToRawIntBits(f) << 32));
        long jM5126plusMKHz9U = Offset.m5126plusMKHz9U(Offset.m5125minusMKHz9U(Offset.m5125minusMKHz9U(focus, jM5113constructorimpl), Offset.m5128timestuRUvjQ(Offset.m5125minusMKHz9U(Offset.m5125minusMKHz9U(focus, jM5113constructorimpl), m8621getPanF1C5BW0()), zoom)), movement);
        setZoom(fCoerceIn);
        m8620setPank4lQ0M(m8619constrainMKHz9U(jM5126plusMKHz9U));
    }

    /* JADX INFO: renamed from: constrain-MK-Hz9U, reason: not valid java name */
    private final long m8619constrainMKHz9U(long value) {
        if (getZoom() <= 1.0f) {
            return Offset.INSTANCE.m5137getZeroF1C5BW0();
        }
        float fCoerceAtLeast = (((int) (this.viewportSize >> 32)) * RangesKt.coerceAtLeast(getZoom() - 1.0f, 0.0f)) / 2.0f;
        float fCoerceAtLeast2 = (((int) (this.viewportSize & BodyPartID.bodyIdMax)) * RangesKt.coerceAtLeast(getZoom() - 1.0f, 0.0f)) / 2.0f;
        float fCoerceIn = RangesKt.coerceIn(Float.intBitsToFloat((int) (value >> 32)), -fCoerceAtLeast, fCoerceAtLeast);
        return Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(RangesKt.coerceIn(Float.intBitsToFloat((int) (value & BodyPartID.bodyIdMax)), -fCoerceAtLeast2, fCoerceAtLeast2))) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(fCoerceIn) << 32));
    }

    public final void reset() {
        setZoom(1.0f);
        m8620setPank4lQ0M(Offset.INSTANCE.m5137getZeroF1C5BW0());
        this.record.invoke("还原预览至100%");
    }

    public final void finishInteraction() {
        this.record.invoke("缩放=" + MathKt.roundToInt(getZoom() * 100.0f) + "%，画面平移=(" + MathKt.roundToInt(Float.intBitsToFloat((int) (m8621getPanF1C5BW0() >> 32))) + ", " + MathKt.roundToInt(Float.intBitsToFloat((int) (m8621getPanF1C5BW0() & BodyPartID.bodyIdMax))) + ")px");
    }
}
