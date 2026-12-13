package com.example.xie.workbench;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.Size;
import androidx.compose.p000ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p000ui.graphics.ColorFilter;
import androidx.compose.p000ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p000ui.graphics.GraphicsLayerScope;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.painter.Painter;
import androidx.compose.p000ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.p000ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.platform.ViewConfiguration;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.unit.DpKt;
import androidx.compose.p000ui.unit.DpSize;
import androidx.compose.p000ui.unit.IntOffset;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.core.app.NotificationCompat;
import androidx.window.reflection.WindowExtensionsConstants;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.fondant.FondantWorkspace;
import com.example.xie.workbench.lesson.LessonHandleDrag;
import com.example.xie.workbench.lesson.LessonTextBoxHandlesKt;
import com.example.xie.workbench.localization.UiRuntime;
import com.example.xie.workbench.writing.PenPoint;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.opencv.imgproc.Imgproc;

/* compiled from: PreviewCoordinates.kt */
@Metadata(m443d1 = {"\u0000l\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¢\u0006\u0002\u0010\u0006\u001a\u009d\u0001\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0018\b\u0002\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u001dH\u0001¢\u0006\u0004\b\u001f\u0010 \u001a+\u0010!\u001a\u00020\b*\u00020\"2\u0006\u0010#\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'¨\u0006(²\u0006\n\u0010)\u001a\u00020\u0001X\u008a\u008e\u0002"}, m444d2 = {"previewCoordinateOrigin", "Landroidx/compose/ui/geometry/Offset;", WindowExtensionsConstants.LAYOUT_PACKAGE, "Lcom/example/xie/workbench/PreviewPaperLayout;", "coordinates", "Lcom/example/xie/workbench/PreviewCoordinates;", "(Lcom/example/xie/workbench/PreviewPaperLayout;Lcom/example/xie/workbench/PreviewCoordinates;)J", "PreviewCoordinateControl", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "paperWidthMm", "", "paperHeightMm", "modifier", "Landroidx/compose/ui/Modifier;", "anchor", "Lcom/example/xie/workbench/writing/PenPoint;", "interactive", "", "showAxes", "showPencil", "dragOffset", "Landroidx/compose/runtime/MutableState;", "protectedActions", "Landroidx/compose/ui/unit/DpSize;", "viewport", "Lcom/example/xie/workbench/PreviewViewportState;", "originDrag", "Lkotlin/Function1;", "Lcom/example/xie/workbench/lesson/LessonHandleDrag;", "PreviewCoordinateControl-Ih1dARg", "(Lcom/example/xie/workbench/WorkbenchState;FFLandroidx/compose/ui/Modifier;Lcom/example/xie/workbench/writing/PenPoint;ZZZLandroidx/compose/runtime/MutableState;JLcom/example/xie/workbench/PreviewViewportState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "drawPreviewCoordinates", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "tip", "paint", "Landroid/graphics/Paint;", "drawPreviewCoordinates-ubNVwUQ", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JLcom/example/xie/workbench/PreviewCoordinates;Landroid/graphics/Paint;)V", "app", "drag"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class PreviewCoordinatesKt {
    static final Unit PreviewCoordinateControl_Ih1dARg$lambda$27(WorkbenchState workbenchState, float f, float f2, Modifier modifier, PenPoint penPoint, boolean z, boolean z2, boolean z3, MutableState mutableState, long j, PreviewViewportState previewViewportState, Function1 function1, int i, int i2, int i3, Composer composer, int i4) {
        m8615PreviewCoordinateControlIh1dARg(workbenchState, f, f2, modifier, penPoint, z, z2, z3, mutableState, j, previewViewportState, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    public static final long previewCoordinateOrigin(PreviewPaperLayout layout, PreviewCoordinates coordinates) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        float right = coordinates.getRight() ? layout.getRight() : layout.getLeft();
        return Offset.m5113constructorimpl((Float.floatToRawIntBits(coordinates.getBottom() ? layout.getBottom() : layout.getTop()) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(right) << 32));
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* renamed from: PreviewCoordinateControl-Ih1dARg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8615PreviewCoordinateControlIh1dARg(final com.example.xie.workbench.WorkbenchState r27, final float r28, final float r29, androidx.compose.p000ui.Modifier r30, com.example.xie.workbench.writing.PenPoint r31, boolean r32, boolean r33, boolean r34, androidx.compose.runtime.MutableState<androidx.compose.p000ui.geometry.Offset> r35, long r36, com.example.xie.workbench.PreviewViewportState r38, kotlin.jvm.functions.Function1<? super java.lang.Float, ? extends com.example.xie.workbench.lesson.LessonHandleDrag> r39, androidx.compose.runtime.Composer r40, final int r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 755
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.PreviewCoordinatesKt.m8615PreviewCoordinateControlIh1dARg(com.example.xie.workbench.WorkbenchState, float, float, androidx.compose.ui.Modifier, com.example.xie.workbench.writing.PenPoint, boolean, boolean, boolean, androidx.compose.runtime.MutableState, long, com.example.xie.workbench.PreviewViewportState, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int, int):void");
    }

    static final Unit PreviewCoordinateControl_Ih1dARg$lambda$26(final Density density, final PreviewCoordinates previewCoordinates, final WorkbenchState workbenchState, PenPoint penPoint, MutableState mutableState, final boolean z, final Paint paint, final boolean z2, final Painter painter, boolean z3, Function1 function1, float f, float f2, PreviewViewportState previewViewportState, long j, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        long j2;
        char c;
        long m5137getZeroF1C5BW0;
        FondantWorkspace fondant;
        MutableState mutableState2;
        PreviewPaperLayout previewPaperLayout;
        long j3;
        ViewConfiguration viewConfiguration;
        PreviewPaperLayout previewPaperLayout2;
        Modifier.Companion companion;
        long j4;
        String str;
        final MutableState mutableState3;
        Modifier.Companion companion2;
        final Function1 function12;
        Modifier pointerInput;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C105@5756L7,108@6002L429,106@5772L659:PreviewCoordinates.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1080283058, i2, -1, "com.example.xie.workbench.PreviewCoordinateControl.<anonymous> (PreviewCoordinates.kt:80)");
            }
            PreviewPaperLayout previewPaperLayout3 = PreviewRulersKt.previewPaperLayout(density.mo1034toPx0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM()), density.mo1034toPx0680j_4(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM()), f, f2, density.getDensity(), density.getFontScale(), true, true);
            long previewCoordinateOrigin = previewCoordinateOrigin(previewPaperLayout3, previewCoordinates);
            Object value = MapsKt.getValue(workbenchState.getDrafts(), CreationMode.FONDANT);
            if (workbenchState.currentMode() != CreationMode.FONDANT || !workbenchState.getFondantEnabled()) {
                value = null;
            }
            EditorDraft editorDraft = (EditorDraft) value;
            if (penPoint != null) {
                float left = previewPaperLayout3.getLeft() + (penPoint.getX() * previewPaperLayout3.getScale());
                float top = previewPaperLayout3.getTop() + (penPoint.getY() * previewPaperLayout3.getScale());
                int floatToRawIntBits = Float.floatToRawIntBits(left);
                j2 = BodyPartID.bodyIdMax;
                previewCoordinateOrigin = Offset.m5113constructorimpl((Float.floatToRawIntBits(top) & BodyPartID.bodyIdMax) | (floatToRawIntBits << 32));
            } else {
                j2 = BodyPartID.bodyIdMax;
                if (editorDraft != null) {
                    previewCoordinateOrigin = Offset.m5113constructorimpl((Float.floatToRawIntBits(previewPaperLayout3.getTop()) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(previewPaperLayout3.getLeft()) << 32));
                }
            }
            if (penPoint != null) {
                m5137getZeroF1C5BW0 = Offset.INSTANCE.m5137getZeroF1C5BW0();
                c = ' ';
            } else if (editorDraft == null || (fondant = editorDraft.getFondant()) == null) {
                c = ' ';
                m5137getZeroF1C5BW0 = Offset.INSTANCE.m5137getZeroF1C5BW0();
            } else {
                c = ' ';
                m5137getZeroF1C5BW0 = Offset.m5113constructorimpl((Float.floatToRawIntBits(fondant.getOriginX() * previewPaperLayout3.getScale()) << 32) | (Float.floatToRawIntBits(fondant.getOriginY() * previewPaperLayout3.getScale()) & j2));
            }
            if (mutableState == null) {
                composer.startReplaceGroup(523453483);
                ComposerKt.sourceInformation(composer, "89@4711L37");
                ComposerKt.sourceInformationMarkerStart(composer, -1230040393, "CC(remember):PreviewCoordinates.kt#9igjgp");
                Object rememberedValue = composer.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m5110boximpl(Offset.INSTANCE.m5137getZeroF1C5BW0()), null, 2, null);
                    composer.updateRememberedValue(rememberedValue);
                }
                mutableState2 = (MutableState) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1230040765);
                composer.endReplaceGroup();
                mutableState2 = mutableState;
            }
            final long m5126plusMKHz9U = Offset.m5126plusMKHz9U(previewCoordinateOrigin, m5137getZeroF1C5BW0);
            if (editorDraft == null) {
                previewPaperLayout = previewPaperLayout3;
                j3 = Offset.m5126plusMKHz9U(m5126plusMKHz9U, Offset.m5113constructorimpl((Float.floatToRawIntBits(-density.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(10.0f))) & j2) | (Float.floatToRawIntBits(density.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(10.0f))) << c)));
            } else {
                previewPaperLayout = previewPaperLayout3;
                j3 = m5126plusMKHz9U;
            }
            long m5113constructorimpl = Offset.m5113constructorimpl((Float.floatToRawIntBits(density.mo1034toPx0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM()) / 2.0f) << c) | (Float.floatToRawIntBits(density.mo1034toPx0680j_4(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM()) / 2.0f) & j2));
            float zoom = previewViewportState != null ? previewViewportState.getZoom() : 1.0f;
            long m5126plusMKHz9U2 = Offset.m5126plusMKHz9U(Offset.m5126plusMKHz9U(m5113constructorimpl, Offset.m5128timestuRUvjQ(Offset.m5125minusMKHz9U(j3, m5113constructorimpl), zoom)), previewViewportState != null ? previewViewportState.m8621getPanF1C5BW0() : Offset.INSTANCE.m5137getZeroF1C5BW0());
            float mo1034toPx0680j_4 = density.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(24.0f)) * zoom;
            boolean z4 = !DpSize.m8244equalsimpl0(j, DpSize.INSTANCE.m8257getZeroMYxV2XQ()) && editorDraft == null && Float.intBitsToFloat((int) (m5126plusMKHz9U2 >> c)) + mo1034toPx0680j_4 > density.mo1034toPx0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM()) - density.mo1034toPx0680j_4(DpSize.m8247getWidthD9Ej5fM(j)) && Float.intBitsToFloat((int) (m5126plusMKHz9U2 & j2)) + mo1034toPx0680j_4 > density.mo1034toPx0680j_4(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM()) - density.mo1034toPx0680j_4(DpSize.m8245getHeightD9Ej5fM(j));
            long m8171DpSizeYgX7TsA = z4 ? DpKt.m8171DpSizeYgX7TsA(C0747Dp.m8149constructorimpl(24.0f), C0747Dp.m8149constructorimpl(12.0f)) : DpKt.m8171DpSizeYgX7TsA(C0747Dp.m8149constructorimpl(48.0f), C0747Dp.m8149constructorimpl(48.0f));
            ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
            long j5 = m8171DpSizeYgX7TsA;
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localViewConfiguration);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ViewConfiguration viewConfiguration2 = (ViewConfiguration) consume;
            boolean z5 = z4;
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            if (z) {
                composer.startReplaceGroup(-1230003723);
                ComposerKt.sourceInformation(composer, "106@5864L121");
                Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "preview_axes");
                ComposerKt.sourceInformationMarkerStart(composer, -1230003413, "CC(remember):PreviewCoordinates.kt#9igjgp");
                boolean changed = composer.changed(previewCoordinates);
                Object rememberedValue2 = composer.rememberedValue();
                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$10$lambda$9(PreviewCoordinates.this, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                viewConfiguration = viewConfiguration2;
                previewPaperLayout2 = previewPaperLayout;
                companion = SemanticsModifierKt.semantics$default(testTag, false, (Function1) rememberedValue2, 1, null);
                composer.endReplaceGroup();
            } else {
                viewConfiguration = viewConfiguration2;
                previewPaperLayout2 = previewPaperLayout;
                composer.startReplaceGroup(-1229999462);
                composer.endReplaceGroup();
                companion = Modifier.INSTANCE;
            }
            Modifier then = fillMaxSize$default.then(companion);
            ComposerKt.sourceInformationMarkerStart(composer, -1229998689, "CC(remember):PreviewCoordinates.kt#9igjgp");
            boolean changed2 = composer.changed(m5126plusMKHz9U) | composer.changed(mutableState2) | composer.changed(z) | composer.changed(previewCoordinates) | composer.changedInstance(paint) | composer.changed(z2) | composer.changedInstance(painter);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                j4 = j5;
                str = "CC(remember):PreviewCoordinates.kt#9igjgp";
                mutableState3 = mutableState2;
                Object obj = new Function1() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$14$lambda$13(m5126plusMKHz9U, z, previewCoordinates, paint, z2, mutableState3, painter, (DrawScope) obj2);
                    }
                };
                composer.updateRememberedValue(obj);
                rememberedValue3 = obj;
            } else {
                j4 = j5;
                str = "CC(remember):PreviewCoordinates.kt#9igjgp";
                mutableState3 = mutableState2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CanvasKt.Canvas(then, (Function1) rememberedValue3, composer, 0);
            if (z3) {
                composer.startReplaceGroup(-1229979805);
                ComposerKt.sourceInformation(composer, "117@6530L157,120@6836L59,153@9312L254,117@6510L3057");
                Modifier.Companion companion3 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1229982065, str);
                final long j6 = j4;
                boolean changed3 = composer.changed(density) | composer.changed(j3) | composer.changed(j6);
                Object rememberedValue4 = composer.rememberedValue();
                if (changed3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    final long j7 = j3;
                    rememberedValue4 = new Function1() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$17$lambda$16(Density.this, j7, j6, (Density) obj2);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier m1494size6HolHcs = SizeKt.m1494size6HolHcs(OffsetKt.offset(companion3, (Function1) rememberedValue4), j6);
                if (z5) {
                    composer.startReplaceGroup(-1229975217);
                    ComposerKt.sourceInformation(composer, "119@6761L16");
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer, -1229974814, str);
                    Object rememberedValue5 = composer.rememberedValue();
                    if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue5 = new Function1() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$19$lambda$18((GraphicsLayerScope) obj2);
                            }
                        };
                        composer.updateRememberedValue(rememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    companion2 = GraphicsLayerModifierKt.graphicsLayer(companion4, (Function1) rememberedValue5);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-1229974150);
                    composer.endReplaceGroup();
                    companion2 = Modifier.INSTANCE;
                }
                Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(m1494size6HolHcs.then(companion2), "preview_coordinates"), editorDraft == null ? "教案笔尖起点" : "翻糖笔尖起点", composer, 0);
                if (function1 != null) {
                    composer.startReplaceGroup(-1229968839);
                    ComposerKt.sourceInformation(composer, "121@6958L28,121@6947L39");
                    Modifier.Companion companion5 = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer, -1229968498, str);
                    function12 = function1;
                    final PreviewPaperLayout previewPaperLayout4 = previewPaperLayout2;
                    boolean changed4 = composer.changed(function12) | composer.changed(previewPaperLayout4);
                    Object rememberedValue6 = composer.rememberedValue();
                    if (changed4 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue6 = new Function0() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$21$lambda$20(Function1.this, previewPaperLayout4);
                            }
                        };
                        composer.updateRememberedValue(rememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    pointerInput = LessonTextBoxHandlesKt.lessonDrag(companion5, null, (Function0) rememberedValue6, composer, 6, 1);
                    composer.endReplaceGroup();
                } else {
                    function12 = function1;
                    final PreviewPaperLayout previewPaperLayout5 = previewPaperLayout2;
                    if (editorDraft == null) {
                        composer.startReplaceGroup(-1229966175);
                        ComposerKt.sourceInformation(composer, "122@7048L29");
                        Modifier.Companion companion6 = Modifier.INSTANCE;
                        Unit unit = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer, -1229965617, str);
                        Object rememberedValue7 = composer.rememberedValue();
                        if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue7 = (PointerInputEventHandler) PreviewCoordinatesKt$PreviewCoordinateControl$1$6$1.INSTANCE;
                            composer.updateRememberedValue(rememberedValue7);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        pointerInput = SuspendingPointerInputFilterKt.pointerInput(companion6, unit, (PointerInputEventHandler) rememberedValue7);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(-1229961671);
                        ComposerKt.sourceInformation(composer, "123@7178L2109");
                        Modifier.Companion companion7 = Modifier.INSTANCE;
                        Object[] objArr = {Float.valueOf(editorDraft.getFondant().getOriginX()), Float.valueOf(editorDraft.getFondant().getOriginY()), Float.valueOf(previewPaperLayout5.getScale())};
                        ComposerKt.sourceInformationMarkerStart(composer, -1229959377, str);
                        final ViewConfiguration viewConfiguration3 = viewConfiguration;
                        boolean changedInstance = composer.changedInstance(workbenchState) | composer.changedInstance(viewConfiguration3) | composer.changed(mutableState3) | composer.changed(previewPaperLayout5);
                        Object rememberedValue8 = composer.rememberedValue();
                        if (changedInstance || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue8 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$PreviewCoordinateControl$1$7$1

                                /* compiled from: PreviewCoordinates.kt */
                                @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
                                @DebugMetadata(m454c = "com.example.xie.workbench.PreviewCoordinatesKt$PreviewCoordinateControl$1$7$1$1", m455f = "PreviewCoordinates.kt", m456i = {0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, m457l = {126, Imgproc.COLOR_BGR2YUV_YV12, 140}, m458m = "invokeSuspend", m459n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down", "gestureViewport", "initialZoom", "initialPan", "movement", "moved", "cancelled", "$this$awaitEachGesture", "down", "gestureViewport", NotificationCompat.CATEGORY_EVENT, "change", "initialZoom", "initialPan", "movement", "moved", "cancelled"}, m460s = {"L$0", "L$0", "L$1", "L$2", "F$0", "J$0", "J$1", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "F$0", "J$0", "J$1", "I$0", "I$1"})
                                /* renamed from: com.example.xie.workbench.PreviewCoordinatesKt$PreviewCoordinateControl$1$7$1$1 */
                                static final class C12171 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                    final /* synthetic */ MutableState<Offset> $drag$delegate;
                                    final /* synthetic */ PreviewPaperLayout $layout;
                                    final /* synthetic */ WorkbenchState $state;
                                    final /* synthetic */ ViewConfiguration $viewConfiguration;
                                    float F$0;
                                    int I$0;
                                    int I$1;
                                    long J$0;
                                    long J$1;
                                    private /* synthetic */ Object L$0;
                                    Object L$1;
                                    Object L$2;
                                    Object L$3;
                                    Object L$4;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    C12171(WorkbenchState workbenchState, ViewConfiguration viewConfiguration, PreviewPaperLayout previewPaperLayout, MutableState<Offset> mutableState, Continuation<? super C12171> continuation) {
                                        super(2, continuation);
                                        this.$state = workbenchState;
                                        this.$viewConfiguration = viewConfiguration;
                                        this.$layout = previewPaperLayout;
                                        this.$drag$delegate = mutableState;
                                    }

                                    static final FondantWorkspace invokeSuspend$lambda$4(FondantWorkspace fondantWorkspace, FondantWorkspace fondantWorkspace2) {
                                        return fondantWorkspace;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                        C12171 c12171 = new C12171(this.$state, this.$viewConfiguration, this.$layout, this.$drag$delegate, continuation);
                                        c12171.L$0 = obj;
                                        return c12171;
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                                        return ((C12171) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                    }

                                    /* JADX WARN: Code restructure failed: missing block: B:94:0x007b, code lost:
                                    
                                        if (r3 == r2) goto L54;
                                     */
                                    /* JADX WARN: Removed duplicated region for block: B:15:0x01d6 A[ADDED_TO_REGION] */
                                    /* JADX WARN: Removed duplicated region for block: B:18:0x0234  */
                                    /* JADX WARN: Removed duplicated region for block: B:23:0x0275 A[Catch: all -> 0x0299, TryCatch #0 {all -> 0x0299, blocks: (B:21:0x0271, B:23:0x0275, B:32:0x028c, B:33:0x0298), top: B:20:0x0271 }] */
                                    /* JADX WARN: Removed duplicated region for block: B:32:0x028c A[Catch: all -> 0x0299, TryCatch #0 {all -> 0x0299, blocks: (B:21:0x0271, B:23:0x0275, B:32:0x028c, B:33:0x0298), top: B:20:0x0271 }] */
                                    /* JADX WARN: Removed duplicated region for block: B:37:0x0239  */
                                    /* JADX WARN: Removed duplicated region for block: B:43:0x00c9  */
                                    /* JADX WARN: Removed duplicated region for block: B:50:0x0110  */
                                    /* JADX WARN: Removed duplicated region for block: B:74:0x00f8  */
                                    /* JADX WARN: Removed duplicated region for block: B:9:0x01b1  */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01a3 -> B:7:0x01a9). Please report as a decompilation issue!!! */
                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final java.lang.Object invokeSuspend(java.lang.Object r48) {
                                        /*
                                            Method dump skipped, instructions count: 722
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.PreviewCoordinatesKt$PreviewCoordinateControl$1$7$1.C12171.invokeSuspend(java.lang.Object):java.lang.Object");
                                    }
                                }

                                @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
                                public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                                    Object awaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new C12171(WorkbenchState.this, viewConfiguration3, previewPaperLayout5, mutableState3, null), continuation);
                                    return awaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? awaitEachGesture : Unit.INSTANCE;
                                }
                            };
                            composer.updateRememberedValue(rememberedValue8);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        pointerInput = SuspendingPointerInputFilterKt.pointerInput((Modifier) companion7, objArr, (PointerInputEventHandler) rememberedValue8);
                        composer.endReplaceGroup();
                    }
                }
                Modifier then2 = noteDemoTarget.then(pointerInput);
                ComposerKt.sourceInformationMarkerStart(composer, -1229892944, str);
                boolean changed5 = composer.changed(function12) | composer.changed(previewCoordinates);
                Object rememberedValue9 = composer.rememberedValue();
                if (changed5 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue9 = new Function1() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$25$lambda$24(Function1.this, previewCoordinates, (SemanticsPropertyReceiver) obj2);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                BoxKt.Box(SemanticsModifierKt.semantics$default(then2, false, (Function1) rememberedValue9, 1, null), composer, 0);
            } else {
                composer.startReplaceGroup(518778032);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$5(MutableState<Offset> mutableState) {
        return mutableState.getValue().m5131unboximpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$6(MutableState<Offset> mutableState, long j) {
        mutableState.setValue(Offset.m5110boximpl(j));
    }

    static final Unit PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$10$lambda$9(PreviewCoordinates previewCoordinates, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setStateDescription(semantics, UiRuntime.INSTANCE.text(previewCoordinates.getDescription()));
        return Unit.INSTANCE;
    }

    static final Unit PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$14$lambda$13(long j, boolean z, PreviewCoordinates previewCoordinates, Paint paint, boolean z2, MutableState mutableState, Painter painter, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long m5126plusMKHz9U = Offset.m5126plusMKHz9U(j, PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$5(mutableState));
        if (z) {
            m8616drawPreviewCoordinatesubNVwUQ(Canvas, m5126plusMKHz9U, previewCoordinates, paint);
        }
        if (z2) {
            float intBitsToFloat = Float.intBitsToFloat((int) (m5126plusMKHz9U >> 32)) - Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(2.0f));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (m5126plusMKHz9U & BodyPartID.bodyIdMax)) - Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(22.0f));
            Canvas.getDrawContext().getTransform().translate(intBitsToFloat, intBitsToFloat2);
            try {
                float f = Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(24.0f));
                float f2 = Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(24.0f));
                Painter.m6065drawx_KDEd0$default(painter, Canvas, Size.m5181constructorimpl((Float.floatToRawIntBits(f) << 32) | (BodyPartID.bodyIdMax & Float.floatToRawIntBits(f2))), 0.0f, ColorFilter.Companion.m5407tintxETnrds$default(ColorFilter.INSTANCE, CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0, 2, null), 2, null);
            } finally {
                Canvas.getDrawContext().getTransform().translate(-intBitsToFloat, -intBitsToFloat2);
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$19$lambda$18(GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setRotationZ(-45.0f);
        return Unit.INSTANCE;
    }

    static final LessonHandleDrag PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$21$lambda$20(Function1 function1, PreviewPaperLayout previewPaperLayout) {
        return (LessonHandleDrag) function1.invoke(Float.valueOf(previewPaperLayout.getScale()));
    }

    static final Unit PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$25$lambda$24(Function1 function1, PreviewCoordinates previewCoordinates, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (function1 != null) {
            SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text("拖动书写起点"));
        }
        SemanticsPropertiesKt.setStateDescription(semantics, UiRuntime.INSTANCE.text(previewCoordinates.getDescription()));
        return Unit.INSTANCE;
    }

    /* renamed from: drawPreviewCoordinates-ubNVwUQ, reason: not valid java name */
    private static final void m8616drawPreviewCoordinatesubNVwUQ(DrawScope drawScope, long j, PreviewCoordinates previewCoordinates, Paint paint) {
        Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(drawScope.getDrawContext().getCanvas());
        nativeCanvas.save();
        nativeCanvas.translate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & BodyPartID.bodyIdMax)));
        nativeCanvas.scale(drawScope.getDensity(), drawScope.getDensity());
        paint.reset();
        paint.setAntiAlias(true);
        drawPreviewCoordinates_ubNVwUQ$axis(paint, nativeCanvas, previewCoordinates.getXAxis(), "X", Color.argb(230, 230, 30, 35));
        drawPreviewCoordinates_ubNVwUQ$axis(paint, nativeCanvas, previewCoordinates.getYAxis(), "Y", Color.argb(235, 30, 80, 230));
        nativeCanvas.restore();
    }

    private static final void drawPreviewCoordinates_ubNVwUQ$axis(Paint paint, Canvas canvas, PreviewAxis previewAxis, String str, int i) {
        float x = previewAxis.getX() * 44.0f;
        float y = previewAxis.getY() * 44.0f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.6f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(i);
        canvas.drawLine(0.0f, 0.0f, x, y, paint);
        canvas.drawLine(x, y, (x - (previewAxis.getX() * 6.0f)) - (previewAxis.getY() * 3.0f), (y - (previewAxis.getY() * 6.0f)) + (previewAxis.getX() * 3.0f), paint);
        canvas.drawLine(x, y, (x - (previewAxis.getX() * 6.0f)) + (previewAxis.getY() * 3.0f), (y - (previewAxis.getY() * 6.0f)) - (previewAxis.getX() * 3.0f), paint);
        paint.setStyle(Paint.Style.FILL);
        paint.setTextSize(10.0f);
        paint.setTypeface(OpenFonts.INSTANCE.getUiBold());
        paint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(str, previewAxis.getX() * 52.0f, (previewAxis.getY() * 52.0f) - ((paint.ascent() + paint.descent()) / 2.0f), paint);
    }

    static final IntOffset PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$17$lambda$16(Density density, long j, long j2, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m8268boximpl(IntOffset.m8271constructorimpl((MathKt.roundToInt(Float.intBitsToFloat((int) (j >> 32)) - (density.mo1034toPx0680j_4(DpSize.m8247getWidthD9Ej5fM(j2)) / 2.0f)) << 32) | (MathKt.roundToInt(Float.intBitsToFloat((int) (j & BodyPartID.bodyIdMax)) - (density.mo1034toPx0680j_4(DpSize.m8245getHeightD9Ej5fM(j2)) / 2.0f)) & BodyPartID.bodyIdMax)));
    }
}
