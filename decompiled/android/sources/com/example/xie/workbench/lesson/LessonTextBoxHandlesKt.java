package com.example.xie.workbench.lesson;

import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SurfaceKt;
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
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.res.PainterResources_androidKt;
import androidx.compose.p000ui.semantics.Role;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.unit.Constraints;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.unit.IntOffset;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.profileinstaller.ProfileVerifier;
import com.example.xie.C1825R;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.PreviewPaperLayout;
import com.example.xie.workbench.PreviewRulersKt;
import com.example.xie.workbench.PreviewViewportState;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.MotionController;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* JADX INFO: compiled from: LessonTextBoxHandles.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000p\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a,\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000\u001a-\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0010H\u0001¢\u0006\u0002\u0010\u0011\u001aU\u0010\u0012\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\b2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0003¢\u0006\u0002\u0010\u001c\u001a]\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\u00172\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010#2\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010#2\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0#H\u0001¢\u0006\u0002\u0010'\u001a1\u0010(\u001a\u00020\u001b*\u00020\u001b2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010#2\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0#H\u0001¢\u0006\u0002\u0010)¨\u0006*²\u0006\f\u0010+\u001a\u0004\u0018\u00010,X\u008a\u008e\u0002²\u0006\u0012\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0#X\u008a\u0084\u0002²\u0006\u0010\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00010#X\u008a\u0084\u0002"}, m444d2 = {"commitTextBoxDrag", "", "Lcom/example/xie/workbench/WorkbenchState;", "mode", "Lcom/example/xie/workbench/CreationMode;", "pageId", "", "original", "Lcom/example/xie/workbench/lesson/LessonElement;", "bounds", "Lcom/example/xie/workbench/lesson/LessonBoxBounds;", "LessonTextBoxHandles", "state", "draft", "Lcom/example/xie/workbench/EditorDraft;", "preview", "Landroidx/compose/runtime/MutableState;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/EditorDraft;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/Composer;I)V", "TextBoxHandle", "page", "Lcom/example/xie/workbench/lesson/LessonPage;", "element", "resize", "", "scale", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Lcom/example/xie/workbench/lesson/LessonPage;Lcom/example/xie/workbench/lesson/LessonElement;Landroidx/compose/runtime/MutableState;ZFLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "LessonDragHandle", "description", "icon", "", "selected", "onClick", "Lkotlin/Function0;", "accessibilityClick", "onStart", "Lcom/example/xie/workbench/lesson/LessonHandleDrag;", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;IZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "lessonDrag", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "app", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "currentStart", "currentClick"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class LessonTextBoxHandlesKt {
    static final Unit LessonDragHandle$lambda$23(Modifier modifier, String str, int i, boolean z, Function0 function0, Function0 function1, Function0 function2, int i2, int i3, Composer composer, int i4) {
        LessonDragHandle(modifier, str, i, z, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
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
                        return LessonTextBoxHandlesKt.commitTextBoxDrag$lambda$1(original, bounds, (EditorDraft) obj);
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
                return LessonTextBoxHandlesKt.commitTextBoxDrag$lambda$1$lambda$0(lessonBoxBounds, (LessonElement) obj);
            }
        }), 0, null, 6, null);
    }

    static final LessonElement commitTextBoxDrag$lambda$1$lambda$0(LessonBoxBounds lessonBoxBounds, LessonElement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return lessonBoxBounds.apply(it);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00fd  */
    public static final void LessonTextBoxHandles(final WorkbenchState state, final EditorDraft draft, final MutableState<LessonElement> preview, Composer composer, final int i) {
        int i2;
        final MutableState<LessonElement> mutableState;
        Composer composer2;
        Function2<? super Composer, ? super Integer, Unit> function2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        MachineConnectionState machine;
        MotionController motion;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(preview, "preview");
        Composer composerStartRestartGroup = composer.startRestartGroup(-408699149);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LessonTextBoxHandles)N(state,draft,preview)55@3082L7,57@3206L1548,57@3163L1591:LessonTextBoxHandles.kt#l1jo0e");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(draft) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changed(preview) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            mutableState = preview;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-408699149, i2, -1, "com.example.xie.workbench.lesson.LessonTextBoxHandles (LessonTextBoxHandles.kt:50)");
            }
            final LessonElement lessonElementActive = draft.getLesson().active(draft.getPage());
            if (lessonElementActive == null || lessonElementActive.isCell() || !lessonElementActive.getVector().isEmpty() || state.getLessonCellSelection() != null || state.getSheet() != null || ((machine = state.getMachine()) != null && (motion = machine.getMotion()) != null && motion.getBusy())) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return LessonTextBoxHandlesKt.LessonTextBoxHandles$lambda$2(state, draft, preview, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                final LessonPage lessonPagePage = draft.getLesson().page(draft.getPage());
                final PreviewViewportState previewViewportState = (PreviewViewportState) MapsKt.getValue(state.getPreviewViewports$app(), draft.getMode());
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Density density = (Density) objConsume;
                LessonElement value = preview.getValue();
                if (value == null) {
                    value = lessonElementActive;
                } else {
                    if (!Intrinsics.areEqual(value.getId(), lessonElementActive.getId())) {
                        value = null;
                    }
                    if (value == null) {
                        value = lessonElementActive;
                    }
                }
                final LessonElement lessonElement = value;
                mutableState = preview;
                composer2 = composerStartRestartGroup;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(810854345, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return LessonTextBoxHandlesKt.LessonTextBoxHandles$lambda$8(lessonPagePage, density, lessonElement, previewViewportState, draft, state, lessonElementActive, preview, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, 3078, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonTextBoxHandlesKt.LessonTextBoxHandles$lambda$9(state, draft, mutableState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    static final Unit LessonTextBoxHandles$lambda$8(LessonPage lessonPage, Density density, LessonElement lessonElement, PreviewViewportState previewViewportState, EditorDraft editorDraft, WorkbenchState workbenchState, LessonElement lessonElement2, MutableState mutableState, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        final float f;
        Object obj;
        final long j;
        final boolean z;
        final float f2;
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
            float fM8102getMaxWidthimpl = Constraints.m8102getMaxWidthimpl(BoxWithConstraints.mo1341getConstraintsmsEJaDk());
            float fM8101getMaxHeightimpl = Constraints.m8101getMaxHeightimpl(BoxWithConstraints.mo1341getConstraintsmsEJaDk());
            PreviewPaperLayout previewPaperLayout = PreviewRulersKt.previewPaperLayout(fM8102getMaxWidthimpl, fM8101getMaxHeightimpl, lessonPage.getWidth(), lessonPage.getHeight(), density.getDensity(), density.getFontScale(), true, true);
            long jM5113constructorimpl = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(fM8101getMaxHeightimpl / 2.0f)) & BodyPartID.bodyIdMax) | (((long) Float.floatToRawIntBits(fM8102getMaxWidthimpl / 2.0f)) << 32));
            long jLessonTextBoxHandles$lambda$8$screen = LessonTextBoxHandles$lambda$8$screen(jM5113constructorimpl, previewPaperLayout, previewViewportState, lessonElement.getX(), lessonElement.getY());
            long jLessonTextBoxHandles$lambda$8$screen2 = LessonTextBoxHandles$lambda$8$screen(jM5113constructorimpl, previewPaperLayout, previewViewportState, lessonElement.getX() + lessonElement.getWidth(), lessonElement.getY() + lessonElement.getHeight());
            float fMo1034toPx0680j_4 = density.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(48.0f));
            boolean z3 = Math.abs(Float.intBitsToFloat((int) (jLessonTextBoxHandles$lambda$8$screen2 >> 32)) - Float.intBitsToFloat((int) (jLessonTextBoxHandles$lambda$8$screen >> 32))) < fMo1034toPx0680j_4 && Math.abs(Float.intBitsToFloat((int) (jLessonTextBoxHandles$lambda$8$screen2 & BodyPartID.bodyIdMax)) - Float.intBitsToFloat((int) (jLessonTextBoxHandles$lambda$8$screen & BodyPartID.bodyIdMax))) < fMo1034toPx0680j_4;
            Iterator it = CollectionsKt.listOf((Object[]) new Boolean[]{false, true}).iterator();
            while (it.hasNext()) {
                final boolean zBooleanValue = ((Boolean) it.next()).booleanValue();
                String lowerCase = editorDraft.getMode().name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String str = lowerCase + "_textbox_" + (zBooleanValue ? "resize" : "move");
                CreationMode mode = editorDraft.getMode();
                float scale = previewPaperLayout.getScale() * previewViewportState.getZoom();
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1735086008, "CC(remember):LessonTextBoxHandles.kt#9igjgp");
                boolean zChanged = composer2.changed(z3) | composer2.changed(fMo1034toPx0680j_4) | composer2.changed(fM8102getMaxWidthimpl) | composer2.changed(fM8101getMaxHeightimpl) | composer2.changed(zBooleanValue) | composer2.changed(jLessonTextBoxHandles$lambda$8$screen2) | composer2.changed(jLessonTextBoxHandles$lambda$8$screen);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    f = fM8102getMaxWidthimpl;
                    j = jLessonTextBoxHandles$lambda$8$screen;
                    z = z3;
                    f2 = fMo1034toPx0680j_4;
                    final float f3 = fM8101getMaxHeightimpl;
                    j2 = jLessonTextBoxHandles$lambda$8$screen2;
                    obj = new Function1() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonTextBoxHandlesKt.LessonTextBoxHandles$lambda$8$lambda$7$lambda$6$lambda$5(zBooleanValue, j2, j, z, f2, f, f3, (Density) obj2);
                        }
                    };
                    z2 = zBooleanValue;
                    fM8101getMaxHeightimpl = f3;
                    composer2.updateRememberedValue(obj);
                } else {
                    z = z3;
                    f2 = fMo1034toPx0680j_4;
                    f = fM8102getMaxWidthimpl;
                    obj = objRememberedValue;
                    j = jLessonTextBoxHandles$lambda$8$screen;
                    z2 = zBooleanValue;
                    j2 = jLessonTextBoxHandles$lambda$8$screen2;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                TextBoxHandle(workbenchState, mode, lessonPage, lessonElement2, mutableState, z2, scale, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1493size3ABfNKs(OffsetKt.offset(companion, (Function1) obj), C1364Dp.m8149constructorimpl(48.0f)), str), z2 ? "调整文字框大小" : "拖动文字框", composer2, 0), composer2, 0);
                composer2 = composer;
                jLessonTextBoxHandles$lambda$8$screen2 = j2;
                jLessonTextBoxHandles$lambda$8$screen = j;
                z3 = z;
                fMo1034toPx0680j_4 = f2;
                fM8102getMaxWidthimpl = f;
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
        return Offset.m5126plusMKHz9U(Offset.m5126plusMKHz9U(j, Offset.m5128timestuRUvjQ(Offset.m5125minusMKHz9U(Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(previewPaperLayout.getTop() + (f2 * previewPaperLayout.getScale()))) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(left) << 32)), j), previewViewportState.getZoom())), previewViewportState.m8621getPanF1C5BW0());
    }

    static final IntOffset LessonTextBoxHandles$lambda$8$lambda$7$lambda$6$lambda$5(boolean z, long j, long j2, boolean z2, float f, float f2, float f3, Density offset) {
        float f4;
        long j3;
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        if (z) {
            j3 = j;
            f4 = f;
        } else {
            f4 = f;
            j3 = j2;
        }
        return IntOffset.m8268boximpl(LessonTextBoxHandles$lambda$8$position(z2, f4, f2, f3, j3, z));
    }

    private static final void TextBoxHandle(final WorkbenchState workbenchState, final CreationMode creationMode, final LessonPage lessonPage, final LessonElement lessonElement, final MutableState<LessonElement> mutableState, final boolean z, final float f, final Modifier modifier, Composer composer, final int i) {
        int i2;
        final MutableState<LessonElement> mutableState2;
        float f2;
        Modifier modifier2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1287281092);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TextBoxHandle)N(state,mode,page,element,preview,resize,scale,modifier)86@5115L2,86@5137L29,86@5168L429,84@4967L630:LessonTextBoxHandles.kt#l1jo0e");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(creationMode.ordinal()) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(lessonPage) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(lessonElement) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            mutableState2 = mutableState;
            i2 |= composerStartRestartGroup.changed(mutableState2) ? 16384 : 8192;
        } else {
            mutableState2 = mutableState;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            f2 = f;
            i2 |= composerStartRestartGroup.changed(f2) ? 1048576 : 524288;
        } else {
            f2 = f;
        }
        if ((12582912 & i) == 0) {
            modifier2 = modifier;
            i2 |= composerStartRestartGroup.changed(modifier2) ? 8388608 : 4194304;
        } else {
            modifier2 = modifier;
        }
        int i3 = i2;
        if (composerStartRestartGroup.shouldExecute((4793491 & i3) != 4793490, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1287281092, i3, -1, "com.example.xie.workbench.lesson.TextBoxHandle (LessonTextBoxHandles.kt:83)");
            }
            String str = z ? "调整文字框大小" : "拖动文字框";
            int i4 = z ? C1825R.drawable.textbox_resize : C1825R.drawable.textbox_move;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -126536738, "CC(remember):LessonTextBoxHandles.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -126536007, "CC(remember):LessonTextBoxHandles.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(workbenchState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonTextBoxHandlesKt.TextBoxHandle$lambda$13$lambda$12(workbenchState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function0 function1 = (Function0) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -126534615, "CC(remember):LessonTextBoxHandles.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(lessonElement) | ((3670016 & i3) == 1048576) | composerStartRestartGroup.changedInstance(lessonPage) | ((458752 & i3) == 131072) | ((57344 & i3) == 16384) | composerStartRestartGroup.changedInstance(workbenchState) | ((i3 & 112) == 32);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                final float f3 = f2;
                Function0 function2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonTextBoxHandlesKt.TextBoxHandle$lambda$15$lambda$14(lessonElement, f3, lessonPage, z, mutableState2, workbenchState, creationMode);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function2);
                objRememberedValue3 = function2;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            LessonDragHandle(modifier2, str, i4, false, function0, function1, (Function0) objRememberedValue3, composer2, ((i3 >> 21) & 14) | 24576, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonTextBoxHandlesKt.TextBoxHandle$lambda$16(workbenchState, creationMode, lessonPage, lessonElement, mutableState, z, f, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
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
            /* JADX INFO: renamed from: preview-k-4lQ0M */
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

    /* JADX WARN: Code duplicated, block: B:101:0x013f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0147  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:109:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:110:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:113:0x0224  */
    /* JADX WARN: Code duplicated, block: B:114:0x0229  */
    /* JADX WARN: Code duplicated, block: B:117:0x027c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0283  */
    /* JADX WARN: Code duplicated, block: B:122:0x028e  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0080  */
    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    /* JADX WARN: Code duplicated, block: B:44:0x0092  */
    /* JADX WARN: Code duplicated, block: B:46:0x0096  */
    /* JADX WARN: Code duplicated, block: B:48:0x009e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fb A[PHI: r8 r12
      0x00fb: PHI (r8v24 int) = (r8v10 int), (r8v10 int), (r8v25 int) binds: [B:77:0x00f6, B:72:0x00ed, B:73:0x00ef] A[DONT_GENERATE, DONT_INLINE]
      0x00fb: PHI (r12v7 boolean) = (r12v3 boolean), (r12v2 boolean), (r12v2 boolean) binds: [B:77:0x00f6, B:72:0x00ed, B:73:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x0105  */
    /* JADX WARN: Code duplicated, block: B:85:0x0117  */
    /* JADX WARN: Code duplicated, block: B:86:0x0119  */
    /* JADX WARN: Code duplicated, block: B:89:0x011e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0120  */
    /* JADX WARN: Code duplicated, block: B:93:0x012b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0131  */
    public static final void LessonDragHandle(final Modifier modifier, final String description, final int i, boolean z, final Function0<Unit> onClick, Function0<Unit> function0, final Function0<? extends LessonHandleDrag> onStart, Composer composer, final int i2, final int i3) {
        int i4;
        final boolean z2;
        Function0<Unit> function1;
        boolean z3;
        final boolean z4;
        final Function0<Unit> function2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final Function0<Unit> function3;
        boolean z5;
        boolean z6;
        boolean z7;
        Object objRememberedValue;
        Function0<ComposeUiNode> constructor;
        CloudColors cloudColors;
        long jM8567getSurface0d7_KjU;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Composer composerStartRestartGroup = composer.startRestartGroup(1528575416);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LessonDragHandle)N(modifier,description,icon,selected,onClick,accessibilityClick,onStart)106@6033L148,111@6182L28,106@6010L576:LessonTextBoxHandles.kt#l1jo0e");
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(description) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        int i7 = i3 & 8;
        if (i7 == 0) {
            if ((i2 & 3072) == 0) {
                z2 = z;
                i4 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(onClick)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.f218xf2722a21) == 0) {
                if ((i3 & 32) == 0) {
                    function1 = function0;
                    int i8 = composerStartRestartGroup.changedInstance(function1) ? 131072 : 65536;
                    i4 |= i8;
                } else {
                    function1 = function0;
                }
                i4 |= i8;
            } else {
                function1 = function0;
            }
            if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(onStart)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                i4 |= i5;
            }
            if ((i4 & 599187) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if (i7 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                        function3 = onClick;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1528575416, i4, -1, "com.example.xie.workbench.lesson.LessonDragHandle (LessonTextBoxHandles.kt:105)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 82167020, "CC(remember):LessonTextBoxHandles.kt#9igjgp");
                    if ((i4 & 112) == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if ((i4 & 7168) == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z5 | z6 | ((((458752 & i4) ^ ProfileVerifier.CompilationStatus.f218xf2722a21) <= 131072 && composerStartRestartGroup.changed(function3)) || (i4 & ProfileVerifier.CompilationStatus.f218xf2722a21) == 131072);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z7 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LessonTextBoxHandlesKt.LessonDragHandle$lambda$19$lambda$18(description, z2, function3, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierLessonDrag = lessonDrag(SemanticsModifierKt.semantics$default(modifier, false, (Function1) objRememberedValue, 1, null), onClick, onStart, composerStartRestartGroup, ((i4 >> 12) & 896) | ((i4 >> 9) & 112), 0);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierLessonDrag);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composerStartRestartGroup);
                    Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1188796258, "C113@6414L166,112@6257L323:LessonTextBoxHandles.kt#l1jo0e");
                    Modifier modifierM1493size3ABfNKs = SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(30.0f));
                    RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(7.0f));
                    cloudColors = CloudColors.INSTANCE;
                    if (z2) {
                        jM8567getSurface0d7_KjU = cloudColors.m8551getBlueSoft0d7_KjU();
                    } else {
                        jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                    }
                    boolean z8 = z2;
                    Function0<Unit> function4 = function3;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifierM1493size3ABfNKs, roundedCornerShapeM1755RoundedCornerShape0680j_4, jM8567getSurface0d7_KjU, 0L, 0.0f, 0.0f, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(346412313, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return LessonTextBoxHandlesKt.LessonDragHandle$lambda$22$lambda$21(i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 14155782, 56);
                    composerStartRestartGroup = composerStartRestartGroup;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function4;
                    z4 = z8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                    }
                }
                function3 = function1;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1528575416, i4, -1, "com.example.xie.workbench.lesson.LessonDragHandle (LessonTextBoxHandles.kt:105)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 82167020, "CC(remember):LessonTextBoxHandles.kt#9igjgp");
                if ((i4 & 112) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if ((i4 & 7168) == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z5 | z6 | ((((458752 & i4) ^ ProfileVerifier.CompilationStatus.f218xf2722a21) <= 131072 && composerStartRestartGroup.changed(function3)) || (i4 & ProfileVerifier.CompilationStatus.f218xf2722a21) == 131072);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z7) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LessonTextBoxHandlesKt.LessonDragHandle$lambda$19$lambda$18(description, z2, function3, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LessonTextBoxHandlesKt.LessonDragHandle$lambda$19$lambda$18(description, z2, function3, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierLessonDrag2 = lessonDrag(SemanticsModifierKt.semantics$default(modifier, false, (Function1) objRememberedValue, 1, null), onClick, onStart, composerStartRestartGroup, ((i4 >> 12) & 896) | ((i4 >> 9) & 112), 0);
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierLessonDrag2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composerStartRestartGroup);
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1188796258, "C113@6414L166,112@6257L323:LessonTextBoxHandles.kt#l1jo0e");
                Modifier modifierM1493size3ABfNKs2 = SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(30.0f));
                RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(7.0f));
                cloudColors = CloudColors.INSTANCE;
                if (z2) {
                    jM8567getSurface0d7_KjU = cloudColors.m8551getBlueSoft0d7_KjU();
                } else {
                    jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                }
                boolean z9 = z2;
                Function0<Unit> function5 = function3;
                SurfaceKt.m3198SurfaceT9BRK9s(modifierM1493size3ABfNKs2, roundedCornerShapeM1755RoundedCornerShape0680j_5, jM8567getSurface0d7_KjU, 0L, 0.0f, 0.0f, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(346412313, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LessonTextBoxHandlesKt.LessonDragHandle$lambda$22$lambda$21(i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 14155782, 56);
                composerStartRestartGroup = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function5;
                z4 = z9;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z4 = z2;
                function2 = function1;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LessonTextBoxHandlesKt.LessonDragHandle$lambda$23(modifier, description, i, z4, onClick, function2, onStart, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        z2 = z;
        if ((i2 & 24576) == 0) {
            if (composerStartRestartGroup.changedInstance(onClick)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i4 |= i6;
        }
        if ((i2 & ProfileVerifier.CompilationStatus.f218xf2722a21) == 0) {
            if ((i3 & 32) == 0) {
                function1 = function0;
                if (composerStartRestartGroup.changedInstance(function1)) {
                }
                i4 |= i8;
            } else {
                function1 = function0;
            }
            i4 |= i8;
        } else {
            function1 = function0;
        }
        if ((i2 & 1572864) == 0) {
            if (composerStartRestartGroup.changedInstance(onStart)) {
                i5 = 1048576;
            } else {
                i5 = 524288;
            }
            i4 |= i5;
        }
        if ((i4 & 599187) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i4 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i7 != 0) {
                    z2 = false;
                }
                if ((i3 & 32) != 0) {
                    i4 &= -458753;
                    function3 = onClick;
                } else {
                    function3 = function1;
                }
            } else {
                if (i7 != 0) {
                    z2 = false;
                }
                if ((i3 & 32) != 0) {
                    i4 &= -458753;
                    function3 = onClick;
                } else {
                    function3 = function1;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1528575416, i4, -1, "com.example.xie.workbench.lesson.LessonDragHandle (LessonTextBoxHandles.kt:105)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 82167020, "CC(remember):LessonTextBoxHandles.kt#9igjgp");
            if ((i4 & 112) == 32) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((i4 & 7168) == 2048) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = z5 | z6 | ((((458752 & i4) ^ ProfileVerifier.CompilationStatus.f218xf2722a21) <= 131072 && composerStartRestartGroup.changed(function3)) || (i4 & ProfileVerifier.CompilationStatus.f218xf2722a21) == 131072);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z7) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonTextBoxHandlesKt.LessonDragHandle$lambda$19$lambda$18(description, z2, function3, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonTextBoxHandlesKt.LessonDragHandle$lambda$19$lambda$18(description, z2, function3, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierLessonDrag3 = lessonDrag(SemanticsModifierKt.semantics$default(modifier, false, (Function1) objRememberedValue, 1, null), onClick, onStart, composerStartRestartGroup, ((i4 >> 12) & 896) | ((i4 >> 9) & 112), 0);
            Alignment center3 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierLessonDrag3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4636constructorimpl3 = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1188796258, "C113@6414L166,112@6257L323:LessonTextBoxHandles.kt#l1jo0e");
            Modifier modifierM1493size3ABfNKs3 = SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(30.0f));
            RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_6 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(7.0f));
            cloudColors = CloudColors.INSTANCE;
            if (z2) {
                jM8567getSurface0d7_KjU = cloudColors.m8551getBlueSoft0d7_KjU();
            } else {
                jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
            }
            boolean z10 = z2;
            Function0<Unit> function6 = function3;
            SurfaceKt.m3198SurfaceT9BRK9s(modifierM1493size3ABfNKs3, roundedCornerShapeM1755RoundedCornerShape0680j_6, jM8567getSurface0d7_KjU, 0L, 0.0f, 0.0f, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(346412313, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonTextBoxHandlesKt.LessonDragHandle$lambda$22$lambda$21(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 14155782, 56);
            composerStartRestartGroup = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function6;
            z4 = z10;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            z4 = z2;
            function2 = function1;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonTextBoxHandlesKt.LessonDragHandle$lambda$23(modifier, description, i, z4, onClick, function2, onStart, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit LessonDragHandle$lambda$19$lambda$18(String str, boolean z, final Function0 function0, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        SemanticsPropertiesKt.m7387setRolekuIjeqM(semantics, Role.INSTANCE.m7368getButtono7Vup1c());
        SemanticsPropertiesKt.setSelected(semantics, z);
        SemanticsPropertiesKt.onClick$default(semantics, null, new Function0() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(LessonTextBoxHandlesKt.LessonDragHandle$lambda$19$lambda$18$lambda$17(function0));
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
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2007477033, "C115@6490L21,115@6485L71:LessonTextBoxHandles.kt#l1jo0e");
            IconKt.m2788Iconww6aTOc(PainterResources_androidKt.painterResource(i, composer, 0), (String) null, SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(22.0f)), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), composer, Painter.$stable | 3504, 0);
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
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(138110877, i, -1, "com.example.xie.workbench.lesson.lessonDrag (LessonTextBoxHandles.kt:122)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -419428846, "CC(remember):LessonTextBoxHandles.kt#9igjgp");
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            composer.updateRememberedValue(objRememberedValue2);
        }
        final MutableState mutableState = (MutableState) objRememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        final State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(onStart, composer, (i >> 6) & 14);
        final State stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(function0, composer, (i >> 3) & 14);
        ComposerKt.sourceInformationMarkerStart(composer, -419422671, "CC(remember):LessonTextBoxHandles.kt#9igjgp");
        Object objRememberedValue3 = composer.rememberedValue();
        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LessonTextBoxHandlesKt.lessonDrag$lambda$32$lambda$31(mutableState, (LayoutCoordinates) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier, (Function1) objRememberedValue3);
        Unit unit = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, -419420043, "CC(remember):LessonTextBoxHandles.kt#9igjgp");
        boolean zChanged = composer.changed(stateRememberUpdatedState) | composer.changed(stateRememberUpdatedState2);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$lessonDrag$3$1

                /* JADX INFO: renamed from: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$lessonDrag$3$1$1 */
                /* JADX INFO: compiled from: LessonTextBoxHandles.kt */
                @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
                @DebugMetadata(m454c = "com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$lessonDrag$3$1$1", m455f = "LessonTextBoxHandles.kt", m456i = {0, 1, 1, 1, 1, 1, 1}, m457l = {129, 136}, m458m = "invokeSuspend", m459n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down", "drag", "start", "dragging", "cancelled"}, m460s = {"L$0", "L$0", "L$1", "L$2", "J$0", "I$0", "I$1"})
                static final class C20911 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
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
                    C20911(MutableState<LayoutCoordinates> mutableState, State<? extends Function0<? extends LessonHandleDrag>> state, State<? extends Function0<Unit>> state2, Continuation<? super C20911> continuation) {
                        super(2, continuation);
                        this.$coordinates$delegate = mutableState;
                        this.$currentStart$delegate = state;
                        this.$currentClick$delegate = state2;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C20911 c20911 = new C20911(this.$coordinates$delegate, this.$currentStart$delegate, this.$currentClick$delegate, continuation);
                        c20911.L$0 = obj;
                        return c20911;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                        return ((C20911) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX WARN: Code duplicated, block: B:68:0x012c  */
                    /* JADX WARN: Code restructure failed: missing block: B:15:0x004b, code lost:
                    
                        if (r3 == r2) goto L31;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:30:0x009a, code lost:
                    
                        if (r13 == r2) goto L31;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:31:0x009c, code lost:
                    
                        return r2;
                     */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x009a -> B:32:0x009d). Please report as a decompilation issue!!! */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
                        /*
                            Method dump skipped, instruction units count: 381
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.lesson.LessonTextBoxHandlesKt$lessonDrag$3$1.C20911.invokeSuspend(java.lang.Object):java.lang.Object");
                    }
                }

                @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
                public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                    Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new C20911(mutableState, stateRememberUpdatedState, stateRememberUpdatedState2, null), continuation);
                    return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
                }
            };
            composer.updateRememberedValue(objRememberedValue4);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierOnGloballyPositioned, unit, (PointerInputEventHandler) objRememberedValue4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return modifierPointerInput;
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
        long jM5137getZeroF1C5BW0;
        if (!z) {
            jM5137getZeroF1C5BW0 = Offset.INSTANCE.m5137getZeroF1C5BW0();
        } else {
            jM5137getZeroF1C5BW0 = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(z2 ? f / 2.0f : (-f) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(z2 ? f / 2.0f : (-f) / 2.0f)) & BodyPartID.bodyIdMax));
        }
        float f4 = f / 2.0f;
        long jM5125minusMKHz9U = Offset.m5125minusMKHz9U(Offset.m5126plusMKHz9U(j, jM5137getZeroF1C5BW0), Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & BodyPartID.bodyIdMax)));
        return IntOffset.m8271constructorimpl((((long) MathKt.roundToInt(RangesKt.coerceIn(Float.intBitsToFloat((int) (jM5125minusMKHz9U & BodyPartID.bodyIdMax)), 0.0f, RangesKt.coerceAtLeast(f3 - f, 0.0f)))) & BodyPartID.bodyIdMax) | (((long) MathKt.roundToInt(RangesKt.coerceIn(Float.intBitsToFloat((int) (jM5125minusMKHz9U >> 32)), 0.0f, RangesKt.coerceAtLeast(f2 - f, 0.0f)))) << 32));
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
