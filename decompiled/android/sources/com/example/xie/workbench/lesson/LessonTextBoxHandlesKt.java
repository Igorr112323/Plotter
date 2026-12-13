package com.example.xie.workbench.lesson;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.graphics.painter.Painter;
import androidx.compose.p000ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.p000ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p000ui.layout.LayoutCoordinates;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.res.PainterResources_androidKt;
import androidx.compose.p000ui.semantics.Role;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.p000ui.unit.Constraints;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.unit.IntOffset;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import com.example.xie.C1129R;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.PreviewPaperLayout;
import com.example.xie.workbench.PreviewRulersKt;
import com.example.xie.workbench.PreviewViewportState;
import com.example.xie.workbench.WorkbenchState;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* compiled from: LessonTextBoxHandles.kt */
@Metadata(m443d1 = {"\u0000p\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a,\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000\u001a-\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0010H\u0001¢\u0006\u0002\u0010\u0011\u001aU\u0010\u0012\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\b2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0003¢\u0006\u0002\u0010\u001c\u001a]\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\u00172\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010#2\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010#2\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0#H\u0001¢\u0006\u0002\u0010'\u001a1\u0010(\u001a\u00020\u001b*\u00020\u001b2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010#2\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0#H\u0001¢\u0006\u0002\u0010)¨\u0006*²\u0006\f\u0010+\u001a\u0004\u0018\u00010,X\u008a\u008e\u0002²\u0006\u0012\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0#X\u008a\u0084\u0002²\u0006\u0010\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00010#X\u008a\u0084\u0002"}, m444d2 = {"commitTextBoxDrag", "", "Lcom/example/xie/workbench/WorkbenchState;", "mode", "Lcom/example/xie/workbench/CreationMode;", "pageId", "", "original", "Lcom/example/xie/workbench/lesson/LessonElement;", "bounds", "Lcom/example/xie/workbench/lesson/LessonBoxBounds;", "LessonTextBoxHandles", "state", "draft", "Lcom/example/xie/workbench/EditorDraft;", "preview", "Landroidx/compose/runtime/MutableState;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/EditorDraft;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/Composer;I)V", "TextBoxHandle", "page", "Lcom/example/xie/workbench/lesson/LessonPage;", "element", "resize", "", "scale", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Lcom/example/xie/workbench/lesson/LessonPage;Lcom/example/xie/workbench/lesson/LessonElement;Landroidx/compose/runtime/MutableState;ZFLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "LessonDragHandle", "description", "icon", "", "selected", "onClick", "Lkotlin/Function0;", "accessibilityClick", "onStart", "Lcom/example/xie/workbench/lesson/LessonHandleDrag;", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;IZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "lessonDrag", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "app", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "currentStart", "currentClick"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class LessonTextBoxHandlesKt {
    static final Unit LessonDragHandle$lambda$23(Modifier modifier, String str, int i, boolean z, Function0 function0, Function0 function02, Function0 function03, int i2, int i3, Composer composer, int i4) {
        LessonDragHandle(modifier, str, i, z, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    static final Unit LessonTextBoxHandles$lambda$2(WorkbenchState workbenchState, EditorDraft editorDraft, MutableState mutableState, int i, Composer composer, int i2) {
        LessonTextBoxHandles(workbenchState, editorDraft, mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LessonTextBoxHandles$lambda$9(WorkbenchState workbenchState, EditorDraft editorDraft, MutableState mutableState, int i, Composer composer, int i2) {
        LessonTextBoxHandles(workbenchState, editorDraft, mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TextBoxHandle$lambda$16(WorkbenchState workbenchState, CreationMode creationMode, LessonPage lessonPage, LessonElement lessonElement, MutableState mutableState, boolean z, float f, Modifier modifier, int i, Composer composer, int i2) {
        TextBoxHandle(workbenchState, creationMode, lessonPage, lessonElement, mutableState, z, f, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void commitTextBoxDrag(WorkbenchState workbenchState, CreationMode mode, String pageId, final LessonElement original, final LessonBoxBounds bounds) {
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        if (workbenchState.currentMode() == mode && mode.isPageEditor()) {
            EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), mode);
            if (Intrinsics.areEqual(editorDraft.getLesson().page(editorDraft.getPage()).getId(), pageId) && Intrinsics.areEqual(editorDraft.getLesson().active(editorDraft.getPage()), original) && !original.isCell() && original.getVector().isEmpty() && !Intrinsics.areEqual(bounds, LessonBoxBounds.INSTANCE.m288of(original))) {
                workbenchState.updateDraft(mode, new Function1() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonTextBoxHandlesKt.commitTextBoxDrag$lambda$1(LessonElement.this, bounds, (EditorDraft) obj);
                    }
                });
            }
        }
    }

    static final EditorDraft commitTextBoxDrag$lambda$1(LessonElement lessonElement, final LessonBoxBounds lessonBoxBounds, EditorDraft d) {
        Intrinsics.checkNotNullParameter(d, "d");
        return LessonDocumentKt.lessonTarget$default(d, d.getLesson().replaceElement(lessonElement.getId(), new Function1() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonTextBoxHandlesKt.commitTextBoxDrag$lambda$1$lambda$0(LessonBoxBounds.this, (LessonElement) obj);
            }
        }), 0, null, 6, null);
    }

    static final LessonElement commitTextBoxDrag$lambda$1$lambda$0(LessonBoxBounds lessonBoxBounds, LessonElement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return lessonBoxBounds.apply(it);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00fb, code lost:
    
        if (r0 == null) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LessonTextBoxHandles(final com.example.xie.workbench.WorkbenchState r14, final com.example.xie.workbench.EditorDraft r15, final androidx.compose.runtime.MutableState<com.example.xie.workbench.lesson.LessonElement> r16, androidx.compose.runtime.Composer r17, final int r18) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt.LessonTextBoxHandles(com.example.xie.workbench.WorkbenchState, com.example.xie.workbench.EditorDraft, androidx.compose.runtime.MutableState, androidx.compose.runtime.Composer, int):void");
    }

    static final Unit LessonTextBoxHandles$lambda$8(LessonPage lessonPage, Density density, LessonElement lessonElement, PreviewViewportState previewViewportState, EditorDraft editorDraft, WorkbenchState workbenchState, LessonElement lessonElement2, MutableState mutableState, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        final float f;
        Object obj;
        final long j;
        final boolean z;
        final float f2;
        Modifier.Companion companion;
        final long j2;
        boolean z2;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer2, "C*75@4594L46,76@4687L50,74@4475L263:LessonTextBoxHandles.kt#l1jo0e");
        if ((i & 6) == 0) {
            i2 = i | (composer2.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(810854345, i2, -1, "com.example.xie.workbench.lesson.LessonTextBoxHandles.<anonymous> (LessonTextBoxHandles.kt:58)");
            }
            float m8102getMaxWidthimpl = Constraints.m8102getMaxWidthimpl(BoxWithConstraints.mo1341getConstraintsmsEJaDk());
            float m8101getMaxHeightimpl = Constraints.m8101getMaxHeightimpl(BoxWithConstraints.mo1341getConstraintsmsEJaDk());
            PreviewPaperLayout previewPaperLayout = PreviewRulersKt.previewPaperLayout(m8102getMaxWidthimpl, m8101getMaxHeightimpl, lessonPage.getWidth(), lessonPage.getHeight(), density.getDensity(), density.getFontScale(), true, true);
            long m5113constructorimpl = Offset.m5113constructorimpl((Float.floatToRawIntBits(m8101getMaxHeightimpl / 2.0f) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(m8102getMaxWidthimpl / 2.0f) << 32));
            long LessonTextBoxHandles$lambda$8$screen = LessonTextBoxHandles$lambda$8$screen(m5113constructorimpl, previewPaperLayout, previewViewportState, lessonElement.getX(), lessonElement.getY());
            long LessonTextBoxHandles$lambda$8$screen2 = LessonTextBoxHandles$lambda$8$screen(m5113constructorimpl, previewPaperLayout, previewViewportState, lessonElement.getX() + lessonElement.getWidth(), lessonElement.getY() + lessonElement.getHeight());
            float mo1034toPx0680j_4 = density.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(48.0f));
            boolean z3 = Math.abs(Float.intBitsToFloat((int) (LessonTextBoxHandles$lambda$8$screen2 >> 32)) - Float.intBitsToFloat((int) (LessonTextBoxHandles$lambda$8$screen >> 32))) < mo1034toPx0680j_4 && Math.abs(Float.intBitsToFloat((int) (LessonTextBoxHandles$lambda$8$screen2 & BodyPartID.bodyIdMax)) - Float.intBitsToFloat((int) (LessonTextBoxHandles$lambda$8$screen & BodyPartID.bodyIdMax))) < mo1034toPx0680j_4;
            Iterator it = CollectionsKt.listOf((Object[]) new Boolean[]{false, true}).iterator();
            while (it.hasNext()) {
                final boolean booleanValue = ((Boolean) it.next()).booleanValue();
                String lowerCase = editorDraft.getMode().name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String str = lowerCase + "_textbox_" + (booleanValue ? "resize" : "move");
                CreationMode mode = editorDraft.getMode();
                float scale = previewPaperLayout.getScale() * previewViewportState.getZoom();
                Modifier.Companion companion2 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1735086008, "CC(remember):LessonTextBoxHandles.kt#9igjgp");
                boolean changed = composer2.changed(z3) | composer2.changed(mo1034toPx0680j_4) | composer2.changed(m8102getMaxWidthimpl) | composer2.changed(m8101getMaxHeightimpl) | composer2.changed(booleanValue) | composer2.changed(LessonTextBoxHandles$lambda$8$screen2) | composer2.changed(LessonTextBoxHandles$lambda$8$screen);
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    f = m8102getMaxWidthimpl;
                    j = LessonTextBoxHandles$lambda$8$screen;
                    z = z3;
                    f2 = mo1034toPx0680j_4;
                    final float f3 = m8101getMaxHeightimpl;
                    companion = companion2;
                    j2 = LessonTextBoxHandles$lambda$8$screen2;
                    obj = new Function1() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonTextBoxHandlesKt.LessonTextBoxHandles$lambda$8$lambda$7$lambda$6$lambda$5(booleanValue, j2, j, z, f2, f, f3, (Density) obj2);
                        }
                    };
                    z2 = booleanValue;
                    m8101getMaxHeightimpl = f3;
                    composer2.updateRememberedValue(obj);
                } else {
                    z = z3;
                    f2 = mo1034toPx0680j_4;
                    f = m8102getMaxWidthimpl;
                    obj = rememberedValue;
                    j = LessonTextBoxHandles$lambda$8$screen;
                    z2 = booleanValue;
                    companion = companion2;
                    j2 = LessonTextBoxHandles$lambda$8$screen2;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                TextBoxHandle(workbenchState, mode, lessonPage, lessonElement2, mutableState, z2, scale, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1493size3ABfNKs(OffsetKt.offset(companion, (Function1) obj), C0747Dp.m8149constructorimpl(48.0f)), str), z2 ? "调整文字框大小" : "拖动文字框", composer2, 0), composer2, 0);
                composer2 = composer;
                LessonTextBoxHandles$lambda$8$screen2 = j2;
                LessonTextBoxHandles$lambda$8$screen = j;
                z3 = z;
                mo1034toPx0680j_4 = f2;
                m8102getMaxWidthimpl = f;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final long LessonTextBoxHandles$lambda$8$screen(long j, PreviewPaperLayout previewPaperLayout, PreviewViewportState previewViewportState, float f, float f2) {
        float left = previewPaperLayout.getLeft() + (f * previewPaperLayout.getScale());
        float top = previewPaperLayout.getTop() + (f2 * previewPaperLayout.getScale());
        return Offset.m5126plusMKHz9U(Offset.m5126plusMKHz9U(j, Offset.m5128timestuRUvjQ(Offset.m5125minusMKHz9U(Offset.m5113constructorimpl((Float.floatToRawIntBits(top) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(left) << 32)), j), previewViewportState.getZoom())), previewViewportState.m8621getPanF1C5BW0());
    }

    static final IntOffset LessonTextBoxHandles$lambda$8$lambda$7$lambda$6$lambda$5(boolean z, long j, long j2, boolean z2, float f, float f2, float f3, Density offset) {
        float f4;
        boolean z3;
        boolean z4;
        long j3;
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        if (z) {
            z3 = z;
            z4 = z2;
            j3 = j;
            f4 = f;
        } else {
            f4 = f;
            z3 = z;
            z4 = z2;
            j3 = j2;
        }
        return IntOffset.m8268boximpl(LessonTextBoxHandles$lambda$8$position(z4, f4, f2, f3, j3, z3));
    }

    private static final void TextBoxHandle(final WorkbenchState workbenchState, final CreationMode creationMode, final LessonPage lessonPage, final LessonElement lessonElement, final MutableState<LessonElement> mutableState, final boolean z, final float f, final Modifier modifier, Composer composer, final int i) {
        int i2;
        final MutableState<LessonElement> mutableState2;
        float f2;
        Modifier modifier2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-1287281092);
        ComposerKt.sourceInformation(startRestartGroup, "C(TextBoxHandle)N(state,mode,page,element,preview,resize,scale,modifier)86@5115L2,86@5137L29,86@5168L429,84@4967L630:LessonTextBoxHandles.kt#l1jo0e");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(creationMode.ordinal()) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= startRestartGroup.changedInstance(lessonPage) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(lessonElement) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            mutableState2 = mutableState;
            i2 |= startRestartGroup.changed(mutableState2) ? 16384 : 8192;
        } else {
            mutableState2 = mutableState;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changed(z) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            f2 = f;
            i2 |= startRestartGroup.changed(f2) ? 1048576 : 524288;
        } else {
            f2 = f;
        }
        if ((12582912 & i) == 0) {
            modifier2 = modifier;
            i2 |= startRestartGroup.changed(modifier2) ? 8388608 : 4194304;
        } else {
            modifier2 = modifier;
        }
        int i3 = i2;
        if (startRestartGroup.shouldExecute((4793491 & i3) != 4793490, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1287281092, i3, -1, "com.example.xie.workbench.lesson.TextBoxHandle (LessonTextBoxHandles.kt:83)");
            }
            String str = z ? "调整文字框大小" : "拖动文字框";
            int i4 = z ? C1129R.drawable.textbox_resize : C1129R.drawable.textbox_move;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -126536738, "CC(remember):LessonTextBoxHandles.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -126536007, "CC(remember):LessonTextBoxHandles.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(workbenchState);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonTextBoxHandlesKt.TextBoxHandle$lambda$13$lambda$12(WorkbenchState.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function0 function02 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -126534615, "CC(remember):LessonTextBoxHandles.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(lessonElement) | ((3670016 & i3) == 1048576) | startRestartGroup.changedInstance(lessonPage) | ((458752 & i3) == 131072) | ((57344 & i3) == 16384) | startRestartGroup.changedInstance(workbenchState) | ((i3 & 112) == 32);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                final float f3 = f2;
                Function0 function03 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonTextBoxHandlesKt.TextBoxHandle$lambda$15$lambda$14(LessonElement.this, f3, lessonPage, z, mutableState2, workbenchState, creationMode);
                    }
                };
                startRestartGroup.updateRememberedValue(function03);
                rememberedValue3 = function03;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            composer2 = startRestartGroup;
            LessonDragHandle(modifier2, str, i4, false, function0, function02, (Function0) rememberedValue3, composer2, ((i3 >> 21) & 14) | 24576, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonTextBoxHandlesKt.TextBoxHandle$lambda$16(WorkbenchState.this, creationMode, lessonPage, lessonElement, mutableState, z, f, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit TextBoxHandle$lambda$13$lambda$12(WorkbenchState workbenchState) {
        workbenchState.setSheet("lessonElement");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.example.xie.workbench.lesson.LessonBoxBounds] */
    static final LessonHandleDrag TextBoxHandle$lambda$15$lambda$14(final LessonElement lessonElement, final float f, final LessonPage lessonPage, final boolean z, final MutableState mutableState, final WorkbenchState workbenchState, final CreationMode creationMode) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = LessonBoxBounds.INSTANCE.m288of(lessonElement);
        return new LessonHandleDrag() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$TextBoxHandle$3$1$1
            /* JADX WARN: Type inference failed for: r6v5, types: [T, com.example.xie.workbench.lesson.LessonBoxBounds] */
            @Override // com.example.xie.workbench.lesson.LessonHandleDrag
            /* renamed from: preview-k-4lQ0M */
            public void mo8669previewk4lQ0M(long delta) {
                objectRef.element = LessonBoxBounds.INSTANCE.m288of(lessonElement).drag(Float.intBitsToFloat((int) (delta >> 32)) / f, Float.intBitsToFloat((int) (delta & BodyPartID.bodyIdMax)) / f, lessonPage, z);
                mutableState.setValue(objectRef.element.apply(lessonElement));
            }

            @Override // com.example.xie.workbench.lesson.LessonHandleDrag
            public void finish() {
                LessonTextBoxHandlesKt.commitTextBoxDrag(workbenchState, creationMode, lessonPage.getId(), lessonElement, objectRef.element);
            }

            @Override // com.example.xie.workbench.lesson.LessonHandleDrag
            public void cancel() {
                mutableState.setValue(null);
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LessonDragHandle(final androidx.compose.p000ui.Modifier r20, final java.lang.String r21, final int r22, boolean r23, final kotlin.jvm.functions.Function0<kotlin.Unit> r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, final kotlin.jvm.functions.Function0<? extends com.example.xie.workbench.lesson.LessonHandleDrag> r26, androidx.compose.runtime.Composer r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 671
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt.LessonDragHandle(androidx.compose.ui.Modifier, java.lang.String, int, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit LessonDragHandle$lambda$19$lambda$18(String str, boolean z, final Function0 function0, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        SemanticsPropertiesKt.m7387setRolekuIjeqM(semantics, Role.INSTANCE.m7368getButtono7Vup1c());
        SemanticsPropertiesKt.setSelected(semantics, z);
        SemanticsPropertiesKt.onClick$default(semantics, null, new Function0() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(LessonTextBoxHandlesKt.LessonDragHandle$lambda$19$lambda$18$lambda$17(Function0.this));
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    static final boolean LessonDragHandle$lambda$19$lambda$18$lambda$17(Function0 function0) {
        function0.invoke();
        return true;
    }

    static final Unit LessonDragHandle$lambda$22$lambda$21(int i, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C114@6428L142:LessonTextBoxHandles.kt#l1jo0e");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(346412313, i2, -1, "com.example.xie.workbench.lesson.LessonDragHandle.<anonymous>.<anonymous> (LessonTextBoxHandles.kt:114)");
            }
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m4636constructorimpl = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2007477033, "C115@6490L21,115@6485L71:LessonTextBoxHandles.kt#l1jo0e");
            IconKt.m2788Iconww6aTOc(PainterResources_androidKt.painterResource(i, composer, 0), (String) null, SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(22.0f)), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), composer, Painter.$stable | 3504, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Modifier lessonDrag(Modifier modifier, Function0<Unit> function0, Function0<? extends LessonHandleDrag> onStart, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        ComposerKt.sourceInformationMarkerStart(composer, 138110877, "C(lessonDrag)N(onClick,onStart)122@6657L2,123@6730L53,124@6808L29,125@6862L29,126@6924L20,126@6964L1368:LessonTextBoxHandles.kt#l1jo0e");
        if ((i2 & 1) != 0) {
            ComposerKt.sourceInformationMarkerStart(composer, -419431233, "CC(remember):LessonTextBoxHandles.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(138110877, i, -1, "com.example.xie.workbench.lesson.lessonDrag (LessonTextBoxHandles.kt:122)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -419428846, "CC(remember):LessonTextBoxHandles.kt#9igjgp");
        Object rememberedValue2 = composer.rememberedValue();
        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            composer.updateRememberedValue(rememberedValue2);
        }
        final MutableState mutableState = (MutableState) rememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        final State rememberUpdatedState = SnapshotStateKt.rememberUpdatedState(onStart, composer, (i >> 6) & 14);
        final State rememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(function0, composer, (i >> 3) & 14);
        ComposerKt.sourceInformationMarkerStart(composer, -419422671, "CC(remember):LessonTextBoxHandles.kt#9igjgp");
        Object rememberedValue3 = composer.rememberedValue();
        if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LessonTextBoxHandlesKt.lessonDrag$lambda$32$lambda$31(MutableState.this, (LayoutCoordinates) obj);
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier onGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier, (Function1) rememberedValue3);
        Unit unit = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, -419420043, "CC(remember):LessonTextBoxHandles.kt#9igjgp");
        boolean changed = composer.changed(rememberUpdatedState) | composer.changed(rememberUpdatedState2);
        Object rememberedValue4 = composer.rememberedValue();
        if (changed || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$lessonDrag$3$1

                /* compiled from: LessonTextBoxHandles.kt */
                @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
                @DebugMetadata(m454c = "com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$lessonDrag$3$1$1", m455f = "LessonTextBoxHandles.kt", m456i = {0, 1, 1, 1, 1, 1, 1}, m457l = {129, 136}, m458m = "invokeSuspend", m459n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down", "drag", "start", "dragging", "cancelled"}, m460s = {"L$0", "L$0", "L$1", "L$2", "J$0", "I$0", "I$1"})
                /* renamed from: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$lessonDrag$3$1$1 */
                static final class C13551 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ MutableState<LayoutCoordinates> $coordinates$delegate;
                    final /* synthetic */ State<Function0<Unit>> $currentClick$delegate;
                    final /* synthetic */ State<Function0<LessonHandleDrag>> $currentStart$delegate;
                    int I$0;
                    int I$1;
                    long J$0;
                    private /* synthetic */ Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C13551(MutableState<LayoutCoordinates> mutableState, State<? extends Function0<? extends LessonHandleDrag>> state, State<? extends Function0<Unit>> state2, Continuation<? super C13551> continuation) {
                        super(2, continuation);
                        this.$coordinates$delegate = mutableState;
                        this.$currentStart$delegate = state;
                        this.$currentClick$delegate = state2;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C13551 c13551 = new C13551(this.$coordinates$delegate, this.$currentStart$delegate, this.$currentClick$delegate, continuation);
                        c13551.L$0 = obj;
                        return c13551;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                        return ((C13551) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:55:0x009a, code lost:
                    
                        if (r13 != r2) goto L32;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:56:0x009c, code lost:
                    
                        return r2;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:97:0x004b, code lost:
                    
                        if (r3 == r2) goto L31;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:44:0x012f  */
                    /* JADX WARN: Removed duplicated region for block: B:45:0x0130 A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:7:0x0023, B:9:0x009d, B:11:0x00a9, B:18:0x0163, B:19:0x0167, B:23:0x00d7, B:24:0x00e1, B:26:0x00e7, B:31:0x0102, B:33:0x0106, B:36:0x010d, B:38:0x0115, B:42:0x011f, B:45:0x0130, B:49:0x014b, B:50:0x014e, B:54:0x0083, B:62:0x00b4, B:63:0x00b9, B:65:0x00bf, B:68:0x00cb, B:71:0x00cf), top: B:6:0x0023 }] */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x009a -> B:9:0x009d). Please report as a decompilation issue!!! */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
                        /*
                            Method dump skipped, instructions count: 381
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$lessonDrag$3$1.C13551.invokeSuspend(java.lang.Object):java.lang.Object");
                    }
                }

                @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
                public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                    Object awaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new C13551(mutableState, rememberUpdatedState, rememberUpdatedState2, null), continuation);
                    return awaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? awaitEachGesture : Unit.INSTANCE;
                }
            };
            composer.updateRememberedValue(rememberedValue4);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(onGloballyPositioned, unit, (PointerInputEventHandler) rememberedValue4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return pointerInput;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LayoutCoordinates lessonDrag$lambda$27(MutableState<LayoutCoordinates> mutableState) {
        return mutableState.getValue();
    }

    static final Unit lessonDrag$lambda$32$lambda$31(MutableState mutableState, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    private static final long LessonTextBoxHandles$lambda$8$position(boolean z, float f, float f2, float f3, long j, boolean z2) {
        long m5137getZeroF1C5BW0;
        if (!z) {
            m5137getZeroF1C5BW0 = Offset.INSTANCE.m5137getZeroF1C5BW0();
        } else {
            m5137getZeroF1C5BW0 = Offset.m5113constructorimpl((Float.floatToRawIntBits(z2 ? f / 2.0f : (-f) / 2.0f) << 32) | (Float.floatToRawIntBits(z2 ? f / 2.0f : (-f) / 2.0f) & BodyPartID.bodyIdMax));
        }
        float f4 = f / 2.0f;
        long m5125minusMKHz9U = Offset.m5125minusMKHz9U(Offset.m5126plusMKHz9U(j, m5137getZeroF1C5BW0), Offset.m5113constructorimpl((Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f4) & BodyPartID.bodyIdMax)));
        return IntOffset.m8271constructorimpl((MathKt.roundToInt(RangesKt.coerceIn(Float.intBitsToFloat((int) (m5125minusMKHz9U & BodyPartID.bodyIdMax)), 0.0f, RangesKt.coerceAtLeast(f3 - f, 0.0f))) & BodyPartID.bodyIdMax) | (MathKt.roundToInt(RangesKt.coerceIn(Float.intBitsToFloat((int) (m5125minusMKHz9U >> 32)), 0.0f, RangesKt.coerceAtLeast(f2 - f, 0.0f))) << 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<LessonHandleDrag> lessonDrag$lambda$29(State<? extends Function0<? extends LessonHandleDrag>> state) {
        return (Function0) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> lessonDrag$lambda$30(State<? extends Function0<Unit>> state) {
        return state.getValue();
    }
}
