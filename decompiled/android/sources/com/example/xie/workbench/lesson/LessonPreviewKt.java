package com.example.xie.workbench.lesson;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.Size;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.Stroke;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.p000ui.unit.Constraints;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.unit.IntOffset;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.EditorScreensKt;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.PreviewLineStyle;
import com.example.xie.workbench.PreviewPaperLayout;
import com.example.xie.workbench.PreviewRulersKt;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.table.TableActionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* compiled from: LessonPreview.kt */
@Metadata(m443d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\u001a\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001a(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a7\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0001¢\u0006\u0002\u0010\u001a¨\u0006\u001b²\u0006\f\u0010\t\u001a\u0004\u0018\u00010\u0001X\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002"}, m444d2 = {"lessonBackground", "Landroid/graphics/Bitmap;", "encoded", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroid/graphics/Bitmap;", "drawLessonBackground", "", "canvas", "Landroid/graphics/Canvas;", "bitmap", "page", "Lcom/example/xie/workbench/lesson/LessonPage;", "paint", "Landroid/graphics/Paint;", "LessonPreviewOverlay", "state", "Lcom/example/xie/workbench/WorkbenchState;", "draft", "Lcom/example/xie/workbench/EditorDraft;", "boxPreview", "Lcom/example/xie/workbench/lesson/LessonElement;", "tablePreview", "Landroidx/compose/ui/geometry/Offset;", "LessonPreviewOverlay-M8183LM", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/EditorDraft;Lcom/example/xie/workbench/lesson/LessonElement;Landroidx/compose/ui/geometry/Offset;Landroidx/compose/runtime/Composer;II)V", "LessonPreviewActions", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/EditorDraft;Landroidx/compose/runtime/Composer;I)V", "app", "selectingNow", ""}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class LessonPreviewKt {
    static final Unit LessonPreviewActions$lambda$55(WorkbenchState workbenchState, EditorDraft editorDraft, int i, Composer composer, int i2) {
        LessonPreviewActions(workbenchState, editorDraft, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LessonPreviewOverlay_M8183LM$lambda$36(WorkbenchState workbenchState, EditorDraft editorDraft, LessonElement lessonElement, Offset offset, int i, int i2, Composer composer, int i3) {
        m8670LessonPreviewOverlayM8183LM(workbenchState, editorDraft, lessonElement, offset, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Bitmap lessonBackground(String encoded, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(encoded, "encoded");
        ComposerKt.sourceInformationMarkerStart(composer, 109823928, "C(lessonBackground)N(encoded)33@1355L245,33@1318L282,38@1630L58,38@1605L83:LessonPreview.kt#l1jo0e");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(109823928, i, -1, "com.example.xie.workbench.lesson.lessonBackground (LessonPreview.kt:32)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -1833383347, "CC(remember):LessonPreview.kt#9igjgp");
        boolean z = (((i & 14) ^ 6) > 4 && composer.changed(encoded)) || (i & 6) == 4;
        Object rememberedValue = composer.rememberedValue();
        if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = (Function2) new LessonPreviewKt$lessonBackground$bitmap$2$1(encoded, null);
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        final State produceState = SnapshotStateKt.produceState((Object) null, encoded, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, composer, ((i << 3) & 112) | 6);
        Bitmap lessonBackground$lambda$1 = lessonBackground$lambda$1(produceState);
        ComposerKt.sourceInformationMarkerStart(composer, -1833374734, "CC(remember):LessonPreview.kt#9igjgp");
        boolean changed = composer.changed(produceState);
        Object rememberedValue2 = composer.rememberedValue();
        if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LessonPreviewKt.lessonBackground$lambda$4$lambda$3(State.this, (DisposableEffectScope) obj);
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.DisposableEffect(lessonBackground$lambda$1, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue2, composer, 0);
        Bitmap lessonBackground$lambda$12 = lessonBackground$lambda$1(produceState);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return lessonBackground$lambda$12;
    }

    static final DisposableEffectResult lessonBackground$lambda$4$lambda$3(State state, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final Bitmap lessonBackground$lambda$1 = lessonBackground$lambda$1(state);
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$lessonBackground$lambda$4$lambda$3$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                Bitmap bitmap = lessonBackground$lambda$1;
                if (bitmap != null) {
                    bitmap.recycle();
                }
            }
        };
    }

    public static final void drawLessonBackground(Canvas canvas, Bitmap bitmap, LessonPage page, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(paint, "paint");
        canvas.save();
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (page.getBackgroundOpacity() * 255.0f));
        int rotation = page.getRotation();
        if (rotation == 90) {
            canvas.translate(page.getWidth(), 0.0f);
            canvas.rotate(90.0f);
        } else if (rotation == 180) {
            canvas.translate(page.getWidth(), page.getHeight());
            canvas.rotate(180.0f);
        }
        boolean z = page.getRotation() == 90;
        canvas.drawBitmap(bitmap, (Rect) null, new RectF(0.0f, 0.0f, z ? page.getHeight() : page.getWidth(), z ? page.getWidth() : page.getHeight()), paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x01ce, code lost:
    
        if (r5 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L93;
     */
    /* JADX WARN: Removed duplicated region for block: B:140:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
    /* renamed from: LessonPreviewOverlay-M8183LM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8670LessonPreviewOverlayM8183LM(final com.example.xie.workbench.WorkbenchState r28, final com.example.xie.workbench.EditorDraft r29, com.example.xie.workbench.lesson.LessonElement r30, androidx.compose.p000ui.geometry.Offset r31, androidx.compose.runtime.Composer r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 1374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.lesson.LessonPreviewKt.m8670LessonPreviewOverlayM8183LM(com.example.xie.workbench.WorkbenchState, com.example.xie.workbench.EditorDraft, com.example.xie.workbench.lesson.LessonElement, androidx.compose.ui.geometry.Offset, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit LessonPreviewOverlay_M8183LM$lambda$14$lambda$13(WorkbenchState workbenchState) {
        workbenchState.setLessonCellSelection(null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21(com.example.xie.workbench.EditorDraft r5, com.example.xie.workbench.lesson.LessonPage r6, boolean r7, java.util.Set r8, boolean r9, com.example.xie.workbench.lesson.LessonElement r10, java.util.List r11, final com.example.xie.workbench.WorkbenchState r12, androidx.compose.p000ui.semantics.SemanticsPropertyReceiver r13) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.lesson.LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21(com.example.xie.workbench.EditorDraft, com.example.xie.workbench.lesson.LessonPage, boolean, java.util.Set, boolean, com.example.xie.workbench.lesson.LessonElement, java.util.List, com.example.xie.workbench.WorkbenchState, androidx.compose.ui.semantics.SemanticsPropertyReceiver):kotlin.Unit");
    }

    /* renamed from: LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21$lambda$18$lambda$17 */
    static final boolean m289xd204e3ce(WorkbenchState workbenchState, LessonElement lessonElement) {
        LessonDocumentKt.toggleLessonCellSelection(workbenchState, lessonElement.getId());
        return true;
    }

    /* renamed from: LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21$lambda$20$lambda$19 */
    static final boolean m290x3290f327(WorkbenchState workbenchState, LessonElement lessonElement) {
        LessonDocumentKt.selectLessonElement(workbenchState, lessonElement.getId(), true);
        return true;
    }

    static final Unit LessonPreviewOverlay_M8183LM$lambda$35$lambda$27$lambda$26(LessonPage lessonPage, Density density, Offset offset, LessonElement lessonElement, boolean z, boolean z2, Set set, LessonElement lessonElement2, EditorDraft editorDraft, DrawScope drawScope) {
        DrawScope Canvas = drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        PreviewPaperLayout previewPaperLayout = PreviewRulersKt.previewPaperLayout(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)), lessonPage.getWidth(), lessonPage.getHeight(), density.getDensity(), density.getFontScale(), true, true);
        for (LessonElement lessonElement3 : lessonPage.getElements()) {
            if (lessonElement3.isCell() && offset != null) {
                lessonElement3 = LessonElement.copy$default(lessonElement3, null, lessonElement3.getX() + Float.intBitsToFloat((int) (offset.m5131unboximpl() >> 32)), lessonElement3.getY() + Float.intBitsToFloat((int) (offset.m5131unboximpl() & BodyPartID.bodyIdMax)), 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, false, null, null, null, null, null, 0, 262137, null);
            } else if (lessonElement != null) {
                LessonElement lessonElement4 = Intrinsics.areEqual(lessonElement.getId(), lessonElement3.getId()) ? lessonElement : null;
                if (lessonElement4 != null) {
                    lessonElement3 = lessonElement4;
                }
            }
            long m5113constructorimpl = Offset.m5113constructorimpl((Float.floatToRawIntBits(previewPaperLayout.getLeft() + (lessonElement3.getX() * previewPaperLayout.getScale())) << 32) | (Float.floatToRawIntBits(previewPaperLayout.getTop() + (lessonElement3.getY() * previewPaperLayout.getScale())) & BodyPartID.bodyIdMax));
            long m5181constructorimpl = Size.m5181constructorimpl((Float.floatToRawIntBits(lessonElement3.getWidth() * previewPaperLayout.getScale()) << 32) | (Float.floatToRawIntBits(lessonElement3.getHeight() * previewPaperLayout.getScale()) & BodyPartID.bodyIdMax));
            boolean contains = (z || z2) ? set.contains(lessonElement3.getId()) : Intrinsics.areEqual(lessonElement3.getId(), lessonElement2 != null ? lessonElement2.getId() : null);
            float gridWidthPx = PreviewLineStyle.INSTANCE.gridWidthPx(density.getDensity(), previewPaperLayout.getScale());
            if (contains) {
                DrawScope.m5934drawRectnJ9OG0$default(Canvas, Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8550getBlue0d7_KjU(), 0.18f, 0.0f, 0.0f, 0.0f, 14, null), m5113constructorimpl, m5181constructorimpl, 0.0f, null, null, 0, 120, null);
            }
            CloudColors cloudColors = CloudColors.INSTANCE;
            DrawScope.m5934drawRectnJ9OG0$default(drawScope, contains ? cloudColors.m8552getBlueStrong0d7_KjU() : cloudColors.m8563getPaperLine0d7_KjU(), m5113constructorimpl, m5181constructorimpl, 0.0f, new Stroke(gridWidthPx * (contains ? 1.5f : 1.0f), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
            if (editorDraft.getLesson().getFlowIds().contains(lessonElement3.getId())) {
                DrawScope.m5921drawCircleVaOC9Bg$default(drawScope, CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), drawScope.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(3.0f)), Offset.m5126plusMKHz9U(m5113constructorimpl, Offset.m5113constructorimpl((Float.floatToRawIntBits(drawScope.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(5.0f))) << 32) | (Float.floatToRawIntBits(drawScope.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(5.0f))) & BodyPartID.bodyIdMax))), 0.0f, null, null, 0, 120, null);
            }
            Canvas = drawScope;
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonPreviewOverlay_M8183LM$lambda$35$lambda$34(LessonPage lessonPage, Density density, List list, LessonElement lessonElement, List list2, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C*130@8054L188,134@8381L22,130@8034L370:LessonPreview.kt#l1jo0e");
        int i2 = (i & 6) == 0 ? i | (composer.changed(BoxWithConstraints) ? 4 : 2) : i;
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-76470561, i2, -1, "com.example.xie.workbench.lesson.LessonPreviewOverlay.<anonymous>.<anonymous> (LessonPreview.kt:122)");
            }
            final PreviewPaperLayout previewPaperLayout = PreviewRulersKt.previewPaperLayout(Constraints.m8102getMaxWidthimpl(BoxWithConstraints.mo1341getConstraintsmsEJaDk()), Constraints.m8101getMaxHeightimpl(BoxWithConstraints.mo1341getConstraintsmsEJaDk()), lessonPage.getWidth(), lessonPage.getHeight(), density.getDensity(), density.getFontScale(), true, true);
            LessonElement lessonElement2 = (LessonElement) CollectionsKt.getOrNull(list, 1);
            List createListBuilder = CollectionsKt.createListBuilder();
            createListBuilder.add(TuplesKt.m451to("教案选中格子", lessonElement));
            if (lessonElement2 != null && list2.contains("教案相邻格子")) {
                createListBuilder.add(TuplesKt.m451to("教案相邻格子", lessonElement2));
            }
            for (Pair pair : CollectionsKt.build(createListBuilder)) {
                String str = (String) pair.component1();
                final LessonElement lessonElement3 = (LessonElement) pair.component2();
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -473747237, "CC(remember):LessonPreview.kt#9igjgp");
                boolean changed = composer.changed(previewPaperLayout) | composer.changedInstance(lessonElement3);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LessonPreviewKt.m291xaea97d45(PreviewPaperLayout.this, lessonElement3, (Density) obj);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                BoxKt.Box(NoteDemoControlsKt.noteDemoTarget(SizeKt.m1495sizeVpY3zN4(OffsetKt.offset(companion, (Function1) rememberedValue), density.mo1030toDpu2uoSUM(lessonElement3.getWidth() * previewPaperLayout.getScale()), density.mo1030toDpu2uoSUM(lessonElement3.getHeight() * previewPaperLayout.getScale())), str, composer, 0), composer, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: LessonPreviewOverlay_M8183LM$lambda$35$lambda$34$lambda$31$lambda$30 */
    static final IntOffset m291xaea97d45(PreviewPaperLayout previewPaperLayout, LessonElement lessonElement, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m8268boximpl(IntOffset.m8271constructorimpl((MathKt.roundToInt(previewPaperLayout.getLeft() + (lessonElement.getX() * previewPaperLayout.getScale())) << 32) | (MathKt.roundToInt(previewPaperLayout.getTop() + (lessonElement.getY() * previewPaperLayout.getScale())) & BodyPartID.bodyIdMax)));
    }

    public static final void LessonPreviewActions(final WorkbenchState state, final EditorDraft draft, Composer composer, final int i) {
        final WorkbenchState workbenchState;
        Composer composer2;
        final EditorDraft editorDraft;
        StringBuilder append;
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Composer startRestartGroup = composer.startRestartGroup(2115295813);
        ComposerKt.sourceInformation(startRestartGroup, "C(LessonPreviewActions)N(state,draft)154@9477L1758,153@9254L1981:LessonPreview.kt#l1jo0e");
        int i2 = (i & 6) == 0 ? (startRestartGroup.changedInstance(state) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(draft) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            workbenchState = state;
            composer2 = startRestartGroup;
            editorDraft = draft;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2115295813, i2, -1, "com.example.xie.workbench.lesson.LessonPreviewActions (LessonPreview.kt:143)");
            }
            final LessonPage page = draft.getLesson().page(draft.getPage());
            final LessonElement active = draft.getLesson().active(draft.getPage());
            final String lowerCase = draft.getMode().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            List<LessonElement> elements = page.getElements();
            ArrayList arrayList = new ArrayList();
            for (Object obj : elements) {
                if (((LessonElement) obj).isCell()) {
                    arrayList.add(obj);
                }
            }
            final ArrayList arrayList2 = arrayList;
            LessonCellSelection lessonCellSelection = state.getLessonCellSelection();
            if (lessonCellSelection == null || lessonCellSelection.getMode() != draft.getMode() || !Intrinsics.areEqual(lessonCellSelection.getPageId(), page.getId())) {
                lessonCellSelection = null;
            }
            final boolean z = (lessonCellSelection == null || lessonCellSelection.getWholeTable()) ? false : true;
            Set<String> ids = lessonCellSelection != null ? lessonCellSelection.getIds() : null;
            if (ids == null) {
                ids = SetsKt.emptySet();
            }
            Set<String> set = ids;
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add(((LessonElement) it.next()).getId());
            }
            final Set intersect = CollectionsKt.intersect(set, CollectionsKt.toSet(arrayList4));
            final boolean z2 = draft.getMode() == CreationMode.TABLE;
            if (lessonCellSelection == null || !lessonCellSelection.getWholeTable()) {
                append = new StringBuilder().append(lowerCase);
                str = "_selection_actions";
            } else {
                append = new StringBuilder().append(lowerCase);
                str = "_whole_table_selected";
            }
            final LessonCellSelection lessonCellSelection2 = lessonCellSelection;
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), append.append(str).toString());
            Arrangement.Horizontal m1318spacedByD5KLDUw = Arrangement.INSTANCE.m1318spacedByD5KLDUw(C0747Dp.m8149constructorimpl(8.0f), Alignment.INSTANCE.getEnd());
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            workbenchState = state;
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1083123734, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return LessonPreviewKt.LessonPreviewActions$lambda$54(LessonCellSelection.this, lowerCase, state, z, intersect, active, arrayList2, z2, draft, page, (FlowRowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, startRestartGroup, 54);
            composer2 = startRestartGroup;
            editorDraft = draft;
            FlowLayoutKt.FlowRow(testTag, m1318spacedByD5KLDUw, m1317spacedBy0680j_4, centerVertically, 0, 0, rememberComposableLambda, composer2, 1576368, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return LessonPreviewKt.LessonPreviewActions$lambda$55(WorkbenchState.this, editorDraft, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final Unit LessonPreviewActions$lambda$54(LessonCellSelection lessonCellSelection, String str, WorkbenchState workbenchState, boolean z, Set set, LessonElement lessonElement, List list, boolean z2, EditorDraft editorDraft, LessonPage lessonPage, FlowRowScope FlowRow, Composer composer, int i) {
        String str2;
        final WorkbenchState workbenchState2;
        String str3;
        Object obj;
        int i2;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer2, "C:LessonPreview.kt#l1jo0e");
        int i7 = 0;
        if (composer2.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1083123734, i, -1, "com.example.xie.workbench.lesson.LessonPreviewActions.<anonymous> (LessonPreview.kt:155)");
            }
            if (lessonCellSelection == null || !lessonCellSelection.getWholeTable()) {
                str2 = str;
                workbenchState2 = workbenchState;
                str3 = "CC(remember):LessonPreview.kt#9igjgp";
                obj = null;
                i2 = 2;
                f = 0.0f;
                if (z) {
                    composer2.startReplaceGroup(750456044);
                    ComposerKt.sourceInformation(composer2, "159@9913L22,160@10009L36,159@9801L244,161@10169L36,161@10058L147");
                    String str4 = "合并（" + set.size() + "）";
                    i3 = 48;
                    Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), str2 + "_merge_confirm"), "合并格子", composer2, 48);
                    float m8149constructorimpl = C0747Dp.m8149constructorimpl(76.0f);
                    i4 = 1;
                    boolean z3 = set.size() > 1;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1499805682, str3);
                    boolean changedInstance = composer2.changedInstance(workbenchState2);
                    Object rememberedValue = composer2.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LessonPreviewKt.LessonPreviewActions$lambda$54$lambda$43$lambda$42(WorkbenchState.this);
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    EditorScreensKt.m8610EditorMenuButtonhGBTI10(str4, noteDemoTarget, z3, m8149constructorimpl, (Function0) rememberedValue, composer2, 3072, 0);
                    Modifier testTag = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), str2 + "_merge_cancel");
                    float m8149constructorimpl2 = C0747Dp.m8149constructorimpl(48.0f);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1499800562, str3);
                    boolean changedInstance2 = composer2.changedInstance(workbenchState2);
                    Object rememberedValue2 = composer2.rememberedValue();
                    if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LessonPreviewKt.LessonPreviewActions$lambda$54$lambda$45$lambda$44(WorkbenchState.this);
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    EditorScreensKt.m8610EditorMenuButtonhGBTI10("取消", testTag, false, m8149constructorimpl2, (Function0) rememberedValue2, composer2, 3078, 4);
                    composer2.endReplaceGroup();
                } else {
                    i3 = 48;
                    i4 = 1;
                    if (lessonElement != null) {
                        composer2.startReplaceGroup(750900491);
                        ComposerKt.sourceInformation(composer2, "163@10373L33,163@10257L149");
                        Modifier testTag2 = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), str2 + "_selected_settings");
                        float m8149constructorimpl3 = C0747Dp.m8149constructorimpl(48.0f);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1499794037, str3);
                        boolean changedInstance3 = composer2.changedInstance(workbenchState2);
                        Object rememberedValue3 = composer2.rememberedValue();
                        if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return LessonPreviewKt.LessonPreviewActions$lambda$54$lambda$47$lambda$46(WorkbenchState.this);
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        EditorScreensKt.m8610EditorMenuButtonhGBTI10("设置", testTag2, false, m8149constructorimpl3, (Function0) rememberedValue3, composer2, 3078, 4);
                        composer2.endReplaceGroup();
                    } else {
                        i5 = 740733080;
                        composer2.startReplaceGroup(740733080);
                        composer2.endReplaceGroup();
                    }
                }
                i5 = 740733080;
            } else {
                composer2.startReplaceGroup(750184577);
                ComposerKt.sourceInformation(composer2, "156@9584L10,156@9533L74,157@9724L32,157@9620L136");
                obj = null;
                i2 = 2;
                LocalizedUiKt.m8673UiTextIbK3jfQ("已选整表", null, CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelMedium(), false, composer, 390, 0, 196602);
                composer2 = composer;
                f = 0.0f;
                str2 = str;
                Modifier testTag3 = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), str2 + "_table_cancel");
                float m8149constructorimpl4 = C0747Dp.m8149constructorimpl(48.0f);
                str3 = "CC(remember):LessonPreview.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composer2, -1499814806, str3);
                workbenchState2 = workbenchState;
                boolean changedInstance4 = composer2.changedInstance(workbenchState2);
                Object rememberedValue4 = composer2.rememberedValue();
                if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonPreviewKt.LessonPreviewActions$lambda$54$lambda$41$lambda$40(WorkbenchState.this);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EditorScreensKt.m8610EditorMenuButtonhGBTI10("取消", testTag3, false, m8149constructorimpl4, (Function0) rememberedValue4, composer2, 3078, 4);
                composer2.endReplaceGroup();
                i5 = 740733080;
                i3 = 48;
                i4 = 1;
            }
            if (lessonCellSelection != null || list.size() <= i4) {
                i6 = i5;
                composer2.startReplaceGroup(i6);
            } else {
                composer2.startReplaceGroup(-1499790907);
                ComposerKt.sourceInformation(composer2, "165@10553L20,165@10597L56,165@10466L187");
                Modifier noteDemoTarget2 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f), f, i2, obj), str2 + "_multiselect"), "多选", composer2, i3);
                float m8149constructorimpl5 = C0747Dp.m8149constructorimpl(48.0f);
                ComposerKt.sourceInformationMarkerStart(composer2, -1499786846, str3);
                boolean changedInstance5 = composer2.changedInstance(workbenchState2);
                Object rememberedValue5 = composer2.rememberedValue();
                if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonPreviewKt.LessonPreviewActions$lambda$54$lambda$49$lambda$48(WorkbenchState.this);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                i6 = i5;
                EditorScreensKt.m8610EditorMenuButtonhGBTI10("多选", noteDemoTarget2, false, m8149constructorimpl5, (Function0) rememberedValue5, composer2, 3078, 4);
            }
            composer2.endReplaceGroup();
            if (z2) {
                composer2.startReplaceGroup(i6);
            } else {
                composer2.startReplaceGroup(751330151);
                ComposerKt.sourceInformation(composer2, "169@10865L50,168@10674L241");
                Modifier testTag4 = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f), f, i2, obj), "lesson_clear_preview");
                float m8149constructorimpl6 = C0747Dp.m8149constructorimpl(48.0f);
                boolean z4 = (workbenchState2.getCanEditCoordinates() && editorDraft.getLesson().getHasPreviewToClear$app()) ? i4 : 0;
                ComposerKt.sourceInformationMarkerStart(composer2, -1499778276, str3);
                boolean changedInstance6 = composer2.changedInstance(workbenchState2);
                Object rememberedValue6 = composer2.rememberedValue();
                if (changedInstance6 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue6 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonPreviewKt.LessonPreviewActions$lambda$54$lambda$51$lambda$50(WorkbenchState.this);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EditorScreensKt.m8610EditorMenuButtonhGBTI10("清除", testTag4, z4, m8149constructorimpl6, (Function0) rememberedValue6, composer2, 3126, 0);
            }
            composer2.endReplaceGroup();
            if (z2) {
                composer2.startReplaceGroup(751590706);
                ComposerKt.sourceInformation(composer2, "172@11020L20,173@11176L53,172@10935L294");
                Modifier noteDemoTarget3 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f), f, i2, obj), "table_clear_preview"), "清除", composer2, 54);
                float m8149constructorimpl7 = C0747Dp.m8149constructorimpl(48.0f);
                if (workbenchState2.getCanEditCoordinates() && (!lessonPage.getElements().isEmpty() || lessonPage.getBackground().length() > 0)) {
                    i7 = i4;
                }
                ComposerKt.sourceInformationMarkerStart(composer2, -1499768321, str3);
                boolean changedInstance7 = composer2.changedInstance(workbenchState2);
                Object rememberedValue7 = composer2.rememberedValue();
                if (changedInstance7 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue7 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonPreviewKt.LessonPreviewActions$lambda$54$lambda$53$lambda$52(WorkbenchState.this);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EditorScreensKt.m8610EditorMenuButtonhGBTI10("清除", noteDemoTarget3, i7, m8149constructorimpl7, (Function0) rememberedValue7, composer2, 3078, 0);
            } else {
                composer2.startReplaceGroup(i6);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonPreviewActions$lambda$54$lambda$41$lambda$40(WorkbenchState workbenchState) {
        workbenchState.setLessonCellSelection(null);
        return Unit.INSTANCE;
    }

    static final Unit LessonPreviewActions$lambda$54$lambda$43$lambda$42(WorkbenchState workbenchState) {
        LessonDocumentKt.mergeLessonCellSelection(workbenchState);
        return Unit.INSTANCE;
    }

    static final Unit LessonPreviewActions$lambda$54$lambda$45$lambda$44(WorkbenchState workbenchState) {
        workbenchState.setLessonCellSelection(null);
        return Unit.INSTANCE;
    }

    static final Unit LessonPreviewActions$lambda$54$lambda$47$lambda$46(WorkbenchState workbenchState) {
        workbenchState.setSheet("lessonElement");
        return Unit.INSTANCE;
    }

    static final Unit LessonPreviewActions$lambda$54$lambda$49$lambda$48(WorkbenchState workbenchState) {
        LessonDocumentKt.startLessonCellSelection(workbenchState);
        return Unit.INSTANCE;
    }

    static final Unit LessonPreviewActions$lambda$54$lambda$51$lambda$50(WorkbenchState workbenchState) {
        LessonDocumentKt.clearLessonPreview(workbenchState);
        return Unit.INSTANCE;
    }

    static final Unit LessonPreviewActions$lambda$54$lambda$53$lambda$52(WorkbenchState workbenchState) {
        TableActionsKt.clearCurrentTablePage(workbenchState);
        return Unit.INSTANCE;
    }

    private static final Bitmap lessonBackground$lambda$1(State<Bitmap> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LessonPreviewOverlay_M8183LM$lambda$8(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    static final DisposableEffectResult LessonPreviewOverlay_M8183LM$lambda$11$lambda$10(final WorkbenchState workbenchState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$LessonPreviewOverlay_M8183LM$lambda$11$lambda$10$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                WorkbenchState.this.setLessonCellSelection(null);
            }
        };
    }
}
